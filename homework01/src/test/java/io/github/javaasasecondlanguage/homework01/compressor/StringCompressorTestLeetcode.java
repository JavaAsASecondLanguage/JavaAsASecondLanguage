package io.github.javaasasecondlanguage.homework01.compressor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class StringCompressorTestLeetcode {
    StringCompressorLeetcode compressor;

    @BeforeEach
    void setup() {
        compressor = new StringCompressorLeetcode();
    }


    @Test
    void noCompressionForSingleChar() {
        var subject = "a".toCharArray();
        assert subject.length == compressor.compress(subject) : "No compression for single char";
    }

    @Test
    void noCompressionForSimpleString() {
        var subject = "abc".toCharArray();
        assert subject.length == compressor.compress(subject) : "No compression for simple string";
    }

    @Test
    void sample1() {
        var subject = "aabbccc".toCharArray();
        assert "a2b2c3".length() == compressor.compress(subject) : "Sample 1";
    }

    @Test
    void sample2() {
        var subject = "mcobtwwwwaokzngssaox".toCharArray();
        assert "mcobtw4aokzngs2aox".length() == compressor.compress(subject) : "Sample 2";
    }

    @Test
    void sample3() {
        var subject = "abbbbbbbbbbbb".toCharArray();
        assert "ab12".length() == compressor.compress(subject) : "Sample 3";
    }

    @Test
    void maxTest500() {

        var subject = (
                "ubejrewmdnujlnrsqfrtrwnscangpjkbocajvsqdevtxifpbdddsxlrggcqhyevuxhrwxfqvjkhwmqoydt"
                + "yuocfvljxiiwsdhuxhryuwnjvckjjowffdusiourttfiiocudlukbyqfnnavbetjtfmlzbcppdjbjhts"
                + "pcaeotbnucazkazzysaxlpsrkpbzxwygksyozmidrpvcdjbvpjkkcgcobhsojawgeozwohwzeglpkveh"
                + "wehepadbzlueayltfdcrayscrcokggdglanvcustfolobekqteqpmabghvkedjaupghhiikdjdizarky"
                + "ndxzlxcmuivxlayajsclfxyzumczqfzsvysquenftinkburtsassumpkghajevjgiqzebrgnhtggfwcf"
                + "qwmokceesaynxetpmaqodzwiulnhnevtlappgpbwxpmyxpnhwmjmzzzpjjzijilltyrnwqosfrqzaytr"
                + "lbgzzoxafianxvwcbl"
        ).toCharArray();

        var result = (
                "ubejrewmdnujlnrsqfrtrwnscangpjkbocajvsqdevtxifpbd3sxlrg2cqhyevuxhrwxfqvjkhwmqoydty"
                + "uocfvljxi2wsdhuxhryuwnjvckj2owf2dusiourt2fi2ocudlukbyqfn2avbetjtfmlzbcp2djbjhtsp"
                + "caeotbnucazkaz2ysaxlpsrkpbzxwygksyozmidrpvcdjbvpjk2cgcobhsojawgeozwohwzeglpkvehw"
                + "ehepadbzlueayltfdcrayscrcokg2dglanvcustfolobekqteqpmabghvkedjaupgh2i2kdjdizarkyn"
                + "dxzlxcmuivxlayajsclfxyzumczqfzsvysquenftinkburtsas2umpkghajevjgiqzebrgnhtg2fwcfq"
                + "wmokce2saynxetpmaqodzwiulnhnevtlap2gpbwxpmyxpnhwmjmz3pj2zijil2tyrnwqosfrqzaytrlb"
                + "gz2oxafianxvwcbl").toCharArray();

        assert result.length == compressor.compress(subject) : "no equal";
    }

    @Test
    void emptyArrayIsAlreadyCompressed() {
        var emptyCharArray = new char[]{};
        var result = compressor.compress(emptyCharArray);
        assert emptyCharArray.length == result : "empty array is already compressed";
    }
}