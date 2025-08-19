package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedPlayCacheBean {
    public String aid;
    public int playStartTime;
    public Video preRenderVideo;
    public SimVideo simVideo;
    public boolean useSurfaceView;
    public String videoTag = "";
    public String useSurfaceViewId = "";

    public final String LIZ() {
        return this.aid;
    }

    public final int LIZIZ() {
        return this.playStartTime;
    }

    public final Video LIZJ() {
        return this.preRenderVideo;
    }

    public final SimVideo LIZLLL() {
        return this.simVideo;
    }

    public final boolean LJ() {
        return this.useSurfaceView;
    }

    public final String LJFF() {
        return this.useSurfaceViewId;
    }

    public final String LJI() {
        return this.videoTag;
    }

    public final void LJII(String str) {
        this.aid = str;
    }

    public final void LJIIIIZZ(int i) {
        this.playStartTime = i;
    }

    public final void LJIIIZ(Video video) {
        this.preRenderVideo = video;
    }

    public final void LJIIJ(SimVideo simVideo) {
        this.simVideo = simVideo;
    }

    public final void LJIIJJI(boolean z) {
        this.useSurfaceView = z;
    }

    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.useSurfaceViewId = str;
    }

    public final void LJIILIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoTag = str;
    }
}
