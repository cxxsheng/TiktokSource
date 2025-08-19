package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes18.dex */
public final class MediaLoadData {
    public String duration;
    public Integer loadErrorCode;
    public long loadStartTime;
    public long loadSuccessTime;
    public String size;
    public String loadResult = "fail";
    public String finished = "0";

    public final String LIZ() {
        return this.duration;
    }

    public final String LIZIZ() {
        return this.finished;
    }

    public final Integer LIZJ() {
        return this.loadErrorCode;
    }

    public final String LIZLLL() {
        return this.loadResult;
    }

    public final long LJ() {
        return this.loadStartTime;
    }

    public final long LJFF() {
        return this.loadSuccessTime;
    }

    public final String LJI() {
        return this.size;
    }

    public final void LJII() {
        this.duration = "0";
    }

    public final void LJIIIIZZ() {
        this.finished = ProfileManager.VERSION;
    }

    public final void LJIILIIL() {
        this.size = "";
    }

    public final void LJIIIZ(Integer num) {
        this.loadErrorCode = num;
    }

    public final void LJIIJ(String str) {
        this.loadResult = str;
    }

    public final void LJIIJJI(long j) {
        this.loadStartTime = j;
    }

    public final void LJIIL(long j) {
        this.loadSuccessTime = j;
    }
}
