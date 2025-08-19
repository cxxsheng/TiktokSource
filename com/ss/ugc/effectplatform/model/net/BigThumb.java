package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class BigThumb implements Serializable {
    public Double Duration;
    public String Fext;
    public Long ImgNum;
    public String ImgURI;
    public String ImgURL;
    public Long ImgXLen;
    public Long ImgXSize;
    public Long ImgYLen;
    public Long ImgYSize;
    public Double Interval;

    public BigThumb() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public BigThumb(Long l, String str, String str2, Long l2, Long l3, Long l4, Long l5, Double d, String str3, Double d2) {
        this.ImgNum = l;
        this.ImgURI = str;
        this.ImgURL = str2;
        this.ImgXSize = l2;
        this.ImgYSize = l3;
        this.ImgXLen = l4;
        this.ImgYLen = l5;
        this.Duration = d;
        this.Fext = str3;
        this.Interval = d2;
    }
}
