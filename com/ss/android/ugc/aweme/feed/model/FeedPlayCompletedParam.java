package com.ss.android.ugc.aweme.feed.model;

/* loaded from: classes28.dex */
public final class FeedPlayCompletedParam extends FeedPlayBaseParam {
    public boolean adHasClickRefresh;
    public int adPlayTimes;
    public long duration;
    public boolean inPIPMode;
    public boolean isAdMaskShow;
    public Boolean isFirstPlayCompleted;
    public boolean isKeepBgPlay;
    public int playCount;
    public String reactSessionId = "";
    public Long currentPosition = 0L;

    public final boolean LIZJ() {
        return this.adHasClickRefresh;
    }

    public final int LIZLLL() {
        return this.adPlayTimes;
    }

    public final Long LJ() {
        return this.currentPosition;
    }

    public final long LJFF() {
        return this.duration;
    }

    public final boolean LJI() {
        return this.inPIPMode;
    }

    public final int LJII() {
        return this.playCount;
    }

    public final String LJIIIIZZ() {
        return this.reactSessionId;
    }

    public final boolean LJIIIZ() {
        return this.isAdMaskShow;
    }

    public final Boolean LJIIJ() {
        return this.isFirstPlayCompleted;
    }

    public final boolean LJIIJJI() {
        return this.isKeepBgPlay;
    }

    public final void LJIIL(boolean z) {
        this.adHasClickRefresh = z;
    }

    public final void LJIILIIL(boolean z) {
        this.isAdMaskShow = z;
    }

    public final void LJIILJJIL(int i) {
        this.adPlayTimes = i;
    }

    public final void LJIILL(Long l) {
        this.currentPosition = l;
    }

    public final void LJIILLIIL(long j) {
        this.duration = j;
    }

    public final void LJIIZILJ(boolean z) {
        this.inPIPMode = z;
    }

    public final void LJIJ(boolean z) {
        this.isKeepBgPlay = z;
    }

    public final void LJIJI(int i) {
        this.playCount = i;
    }

    public final void LJIJJ(String str) {
        this.reactSessionId = str;
    }

    public FeedPlayCompletedParam(String str, Boolean bool) {
        this.isFirstPlayCompleted = bool;
        LIZIZ(str);
    }
}
