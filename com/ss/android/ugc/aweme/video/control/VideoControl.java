package com.ss.android.ugc.aweme.video.control;

import X.C1902280zUd;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class VideoControl {
    public final OnUIPlayListener LIZ;
    public IPlayerManager LIZIZ;
    public final VideoSurfaceHolderImpl LIZJ;
    public final AVScene LIZLLL;
    public Aweme LJ;
    public String LJFF;
    public final C1902280zUd LJI;

    public final void LJ() {
        IPlayerManager iPlayerManager = this.LIZIZ;
        if (iPlayerManager != null) {
            iPlayerManager.LJFF();
        }
    }

    public final void LJFF() {
        IPlayerManager iPlayerManager = this.LIZIZ;
        if (iPlayerManager != null) {
            iPlayerManager.LJIIIZ();
        }
    }

    public final String LIZLLL() {
        String str = this.LJFF;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return this.LJFF;
        }
        return null;
    }

    public final Video LIZ() {
        Video videoLIZ;
        String strLIZLLL = LIZLLL();
        if (strLIZLLL == null || (videoLIZ = this.LJI.LIZ(String.class, strLIZLLL)) == null) {
            Aweme aweme = this.LJ;
            if (aweme != null) {
                return this.LJI.LIZ(Aweme.class, aweme);
            }
            return null;
        }
        return videoLIZ;
    }

    public final void LIZJ() {
        IPlayerManager iPlayerManager = this.LIZIZ;
        if (iPlayerManager != null && iPlayerManager.LJIL(this.LIZ) && 1 != 0) {
            iPlayerManager.setOnUIPlayListener(null);
        }
    }

    public final boolean LJIIJ() {
        Aweme aweme;
        Aweme aweme2;
        AwemeStatus status;
        if (!this.LIZJ.isTextureAvailable() || ((aweme = this.LJ) != null && aweme.getStatus() != null && (aweme2 = this.LJ) != null && (status = aweme2.getStatus()) != null && status.isDelete())) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ(VideoControl videoControl) {
        if (!videoControl.LJIIJ()) {
            videoControl.LJIIIZ(0);
        }
    }

    public final boolean LIZIZ(int i) {
        if (LJIIJ()) {
            return false;
        }
        LJIIIZ(i);
        return true;
    }

    public final void LJIIIZ(int i) {
        Video videoLIZ;
        if ((this.LJ != null || LIZLLL() != null) && (videoLIZ = LIZ()) != null) {
            IPlayerManager iPlayerManager = this.LIZIZ;
            if (iPlayerManager != null) {
                iPlayerManager.setOnUIPlayListener(this.LIZ);
            }
            IPlayerManager iPlayerManager2 = this.LIZIZ;
            if (iPlayerManager2 != null) {
                iPlayerManager2.setSurface(this.LIZJ.getSurface());
            }
            LJII(videoLIZ, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(int r8) {
        /*
            r7 = this;
            boolean r0 = r7.LJIIJ()
            r6 = 0
            if (r0 == 0) goto L8
            return r6
        L8:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJ
            r3 = 1
            if (r0 != 0) goto L14
            java.lang.String r0 = r7.LIZLLL()
            if (r0 != 0) goto L14
        L13:
            return r3
        L14:
            com.ss.android.ugc.aweme.feed.model.Video r5 = r7.LIZ()
            if (r5 == 0) goto L13
            com.ss.android.ugc.aweme.video.IPlayerManager r1 = r7.LIZIZ
            if (r1 == 0) goto L23
            com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener r0 = r7.LIZ
            r1.setOnUIPlayListener(r0)
        L23:
            com.ss.android.ugc.aweme.video.IPlayerManager r1 = r7.LIZIZ
            if (r1 == 0) goto L30
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r0 = r7.LIZJ
            android.view.Surface r0 = r0.getSurface()
            r1.setSurface(r0)
        L30:
            com.ss.android.ugc.playerkit.session.SessionManager r0 = com.ss.android.ugc.playerkit.session.SessionManager.LJJIIZ
            com.ss.android.ugc.playerkit.session.Session r2 = r0.LJI()
            java.lang.String r1 = r7.LIZLLL()
            if (r1 == 0) goto L48
            java.lang.String r0 = r2.sourceId
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
        L42:
            if (r0 == 0) goto L57
            r7.LJII(r5, r8)
            return r3
        L48:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJ
            if (r0 == 0) goto L57
            java.lang.String r1 = r2.sourceId
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            goto L42
        L57:
            com.ss.android.ugc.aweme.video.IPlayerManager r2 = r7.LIZIZ
            if (r2 == 0) goto L13
            X.13Zg r4 = new X.13Zg
            r4.<init>()
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideo r0 = X.C20055213Sh.LJIIIZ(r5)
            java.lang.String r0 = X.C13NU.LIZIZ(r0)
            r4.LIZJ(r0)
            com.ss.android.ugc.aweme.video.PlayRequest r0 = r4.LIZ
            r0.LJII = r3
            r0.setLoop(r6)
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideo r1 = X.C20055213Sh.LJIIIZ(r5)
            com.ss.android.ugc.aweme.video.PlayRequest r0 = r4.LIZ
            r0.LIZJ = r1
            r0.LJIIIZ = r3
            r0.setInitialStartTimeMs(r8)
            com.ss.android.ugc.aweme.video.control.AVScene r0 = r7.LIZLLL
            java.lang.String r0 = r0.getTag()
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.video.control.AVScene r0 = r7.LIZLLL
            java.lang.String r0 = r0.getTag()
            r4.LJFF(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "VideoControl: startInternalOnce, set tag: "
            r1.append(r0)
            com.ss.android.ugc.aweme.video.control.AVScene r0 = r7.LIZLLL
            java.lang.String r0 = r0.getTag()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.LIZ(r0)
        Laf:
            com.ss.android.ugc.aweme.video.control.AVScene r0 = r7.LIZLLL
            java.lang.String r0 = r0.getSubTag()
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Ldf
            com.ss.android.ugc.aweme.video.control.AVScene r0 = r7.LIZLLL
            java.lang.String r0 = r0.getSubTag()
            r4.LJ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "VideoControl: startInternalOnce, set subtag: "
            r1.append(r0)
            com.ss.android.ugc.aweme.video.control.AVScene r0 = r7.LIZLLL
            java.lang.String r0 = r0.getSubTag()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.LIZ(r0)
        Ldf:
            com.ss.android.ugc.aweme.video.PlayRequest r0 = r4.LIZ()
            r2.LJLJLLL(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.control.VideoControl.LJI(int):boolean");
    }

    public VideoControl(KeepSurfaceTextureView keepSurfaceTextureView, OnUIPlayListener mPlayListener) {
        Intrinsics.checkNotNullParameter(mPlayListener, "mPlayListener");
        this.LIZ = mPlayListener;
        this.LIZJ = VideoSurfaceHolderImpl.LJJIIJ(keepSurfaceTextureView);
        this.LIZLLL = AVScene.DEFAULT;
        IPlayerManager iPlayerManager = this.LIZIZ;
        if (iPlayerManager != null) {
            iPlayerManager.getDuration();
        }
        IPlayerManager iPlayerManager2 = this.LIZIZ;
        if (iPlayerManager2 != null) {
            iPlayerManager2.getCurrentPosition();
        }
        C1902280zUd c1902280zUd = new C1902280zUd();
        AFLambdaS386S0000000_28 videoProvider = AFLambdaS386S0000000_28.get$arr$(214);
        Intrinsics.checkNotNullParameter(videoProvider, "videoProvider");
        c1902280zUd.LIZ.put(String.class, videoProvider);
        AFLambdaS386S0000000_28 videoProvider2 = AFLambdaS386S0000000_28.get$arr$(215);
        Intrinsics.checkNotNullParameter(videoProvider2, "videoProvider");
        c1902280zUd.LIZ.put(Aweme.class, videoProvider2);
        this.LJI = c1902280zUd;
    }

    public final void LJII(Video video, int i) {
        if (!StringsKt__StringsKt.isBlank(this.LIZLLL.getTag())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoControl: resumeWithTag, set tag: ");
            sb.append(this.LIZLLL.getTag());
            sb.append(", set subtag: ");
            sb.append(this.LIZLLL.getSubTag());
            ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
            IPlayerManager iPlayerManager = this.LIZIZ;
            if (iPlayerManager != null) {
                iPlayerManager.LJLLI(video, this.LIZ, i, this.LIZLLL.getSubTag(), this.LIZLLL.getTag());
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VideoControl: resumeWithTag, set subTag: ");
        sb2.append(this.LIZLLL.getSubTag());
        ToolsLogUtil.LIZ(StringBuilderCache.release(sb2));
        IPlayerManager iPlayerManager2 = this.LIZIZ;
        if (iPlayerManager2 == null) {
            return;
        }
        iPlayerManager2.LLD(video, this.LIZ, i, this.LIZLLL.getSubTag());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoControl(KeepSurfaceTextureView keepSurfaceTextureView, OnUIPlayListener playListener, AVScene avScene) {
        this(keepSurfaceTextureView, playListener);
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        Intrinsics.checkNotNullParameter(avScene, "avScene");
        this.LIZLLL = avScene;
    }
}
