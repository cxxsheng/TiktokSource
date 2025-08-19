package com.ss.android.ugc.aweme.model.router;

import android.view.View;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes28.dex */
public final class RelatedVideoEnterPlayerParams implements Serializable {
    public static final Companion Companion = new Companion();
    public static IPlayerManager sharedPlayer;

    @SerializedName("surface_rect")
    public SurfaceShareConfig outerSurfaceConfig;

    @SerializedName("play_info")
    public RelatedVideoPlaySharedInfo playInfo;

    @JvmStatic
    public static final SurfaceShareConfig createSurfaceConfig(View view, long j, long j2, int i) {
        Companion.getClass();
        return Companion.LIZ(view, j, j2, i);
    }

    public final SurfaceShareConfig getOuterSurfaceConfig() {
        return this.outerSurfaceConfig;
    }

    public final RelatedVideoPlaySharedInfo getPlayInfo() {
        return this.playInfo;
    }

    public static final class Companion {
        public final void setSharedPlayer(IPlayerManager iPlayerManager) {
            RelatedVideoEnterPlayerParams.sharedPlayer = iPlayerManager;
        }

        @JvmStatic
        public static SurfaceShareConfig LIZ(View view, long j, long j2, int i) {
            View view2;
            if (view == null) {
                return null;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                return null;
            }
            return new SurfaceShareConfig(view.getWidth(), view.getHeight(), (int) view.getX(), (int) view.getY(), view2.getWidth(), view2.getHeight(), i, j, j2, false);
        }
    }

    public final void setOuterSurfaceConfig(SurfaceShareConfig surfaceShareConfig) {
        this.outerSurfaceConfig = surfaceShareConfig;
    }

    public final void setPlayInfo(RelatedVideoPlaySharedInfo relatedVideoPlaySharedInfo) {
        this.playInfo = relatedVideoPlaySharedInfo;
    }
}
