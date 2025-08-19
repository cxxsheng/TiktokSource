package com.ss.android.ugc.aweme.discover.model;

/* loaded from: classes15.dex */
public final class CommerceVideoLoadMoreMobData implements CommerceVideoLoadMoreProvider {
    public final String mobEnterMethod;
    public final String mobSearchId;
    public final String mobSearchInnerVid;
    public final String mobSearchOuterTokenType;

    public final String LIZ() {
        return this.mobEnterMethod;
    }

    public final String LIZIZ() {
        return this.mobSearchId;
    }

    public final String LIZJ() {
        return this.mobSearchInnerVid;
    }

    public final String LIZLLL() {
        return this.mobSearchOuterTokenType;
    }

    public CommerceVideoLoadMoreMobData() {
        this(null, null, null, null);
    }

    public CommerceVideoLoadMoreMobData(String str, String str2, String str3, String str4) {
        this.mobSearchId = str;
        this.mobEnterMethod = str2;
        this.mobSearchInnerVid = str3;
        this.mobSearchOuterTokenType = str4;
    }
}
