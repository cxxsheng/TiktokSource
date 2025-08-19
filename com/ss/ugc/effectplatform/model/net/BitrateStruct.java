package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;

/* loaded from: classes12.dex */
public final class BitrateStruct implements Serializable {
    public Integer Bitrate;
    public String CodecType;
    public Long FPS;
    public String GearName;
    public String HdrBit;
    public String HdrType;
    public UrlStruct PlayAddr;
    public UrlStruct PlayAddrByteVC1;
    public UrlStruct PlayAddrH265;
    public Integer QualityType;

    public BitrateStruct() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public BitrateStruct(String str, Integer num, Integer num2, UrlStruct urlStruct, UrlStruct urlStruct2, String str2, UrlStruct urlStruct3, String str3, String str4, Long l) {
        this.GearName = str;
        this.Bitrate = num;
        this.QualityType = num2;
        this.PlayAddr = urlStruct;
        this.PlayAddrH265 = urlStruct2;
        this.CodecType = str2;
        this.PlayAddrByteVC1 = urlStruct3;
        this.HdrType = str3;
        this.HdrBit = str4;
        this.FPS = l;
    }
}
