package com.ss.android.excitingvideo.video;

import X.C19898512ma;
import X.C21473818u5;
import X.C21474118u8;
import X.C21475018uH;
import X.C21475718uO;
import X.C21476318uU;
import X.InterfaceC20264014Ap;
import X.InterfaceC21476218uT;
import android.content.Context;
import com.bytedance.android.ad.rewarded.settings.PlayerConfig;
import com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener;
import com.bytedance.android.ad.sdk.api.video.IAdVideoView;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoInfoModel;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class AbsAdVideoAgent implements InterfaceC21476218uT {
    public final VideoAd LIZ;
    public final InterfaceC21476218uT LIZIZ;
    public final String LIZJ;
    public final C21474118u8 LIZLLL;
    public VideoBusinessContext LJ;
    public C21475018uH LJFF;
    public VideoPlayerEvent LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final C21473818u5 LJIIJ;

    @Override // X.InterfaceC21476218uT
    public final IAdVideoView LIZ(Context context, C19898512ma initConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        return this.LIZIZ.LIZ(context, initConfig);
    }

    @Override // X.InterfaceC21476218uT
    public final InterfaceC20264014Ap LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC21476218uT
    public final void LIZJ(C21475718uO preloadEntity, C21476318uU c21476318uU) {
        Intrinsics.checkNotNullParameter(preloadEntity, "preloadEntity");
        this.LIZIZ.LIZJ(preloadEntity, c21476318uU);
    }

    public abstract VideoPlayerEvent LIZLLL();

    public abstract VideoBusinessContext LJ();

    @Override // X.InterfaceC21476218uT
    public void addListener(IAdVideoStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.addListener(listener);
    }

    @Override // X.InterfaceC21476218uT
    public IAdVideoView getAdVideoView() {
        return this.LIZIZ.getAdVideoView();
    }

    public final VideoAd getAd() {
        return this.LIZ;
    }

    public final String getScene() {
        return this.LIZJ;
    }

    public final void release() {
        IAdVideoView adVideoView = getAdVideoView();
        if (adVideoView != null) {
            adVideoView.release();
        }
        this.LJIIIZ = true;
    }

    public final void setEventTag(String str) {
        VideoPlayerEvent videoPlayerEvent;
        if (str != null && (videoPlayerEvent = this.LJI) != null) {
            videoPlayerEvent.setEventTag(str);
        }
    }

    public final void bindContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC21476218uT interfaceC21476218uT = this.LIZIZ;
        VideoConfigFactory videoConfigFactory = VideoConfigFactory.INSTANCE;
        String scene = this.LIZJ;
        videoConfigFactory.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        PlayerConfig playerConfigLIZ = VideoConfigFactory.LIZ(scene);
        interfaceC21476218uT.LIZ(context, new C19898512ma(playerConfigLIZ.LJIIIZ(), playerConfigLIZ.LJIIJJI(), playerConfigLIZ.LJIJ()));
        this.LJ = LJ();
        this.LJI = LIZLLL();
        this.LIZIZ.addListener(this.LJIIJ);
        RewardLogUtils.debug("init RewardAdVideoAgent.");
    }

    public final void setSrc(VideoInfoModel videoInfoModel) {
        String str;
        if (videoInfoModel == null) {
            RewardLogUtils.error("video src is null.");
            return;
        }
        String strLIZLLL = videoInfoModel.LIZLLL();
        String strLJ = videoInfoModel.LJ();
        VideoBusinessContext videoBusinessContext = this.LJ;
        if (videoBusinessContext == null || (str = videoBusinessContext.LIZ) == null) {
            str = "unknown";
        }
        C21475018uH c21475018uH = new C21475018uH(strLIZLLL, strLJ, "reward_ad", str, videoInfoModel.LIZ(), false, this.LIZLLL, videoInfoModel.LJFF(), videoInfoModel.LIZJ(), 4);
        this.LJFF = c21475018uH;
        VideoPlayerEvent videoPlayerEvent = this.LJI;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.setCalledPlay(true);
        }
        IAdVideoView adVideoView = getAdVideoView();
        if (adVideoView != null) {
            adVideoView.setEntity(c21475018uH);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015b  */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.18u5] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.18uU] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbsAdVideoAgent(com.ss.android.excitingvideo.model.VideoAd r34, X.InterfaceC21476218uT r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.video.AbsAdVideoAgent.<init>(com.ss.android.excitingvideo.model.VideoAd, X.18uT, java.lang.String):void");
    }
}
