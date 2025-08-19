package com.ss.android.ugc.aweme.horizon.horizonplayer;

import X.AbstractC20120213hF;
import X.C09DR;
import X.C13TW;
import X.C13ZU;
import X.C13ZW;
import X.C20070313Yc;
import X.C20072213Yv;
import X.C20112113fw;
import X.C20119913hC;
import X.C20120413hH;
import X.InterfaceC1685040tqF;
import X.InterfaceC20076613aD;
import X.InterfaceC20176913qO;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import com.ss.android.ugc.aweme.horizon.ab.HorizonReleaseSurfaceOpt;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayVideoManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.WeakHashMap;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DHorizonPlayVideoManager extends AbstractC20120213hF {
    public final boolean LIZJ;
    public boolean LIZLLL;
    public final C20112113fw LJ;
    public final C20119913hC LJFF;

    public final void LIZLLL(C13ZW c13zw) {
        if (c13zw != null && c13zw.LJJIJL) {
            this.LIZIZ.getPlayer().mute();
        } else {
            this.LIZIZ.getPlayer().unMute();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.13hC] */
    public DHorizonPlayVideoManager(final C20120413hH varHolder) {
        boolean z;
        super(varHolder);
        Intrinsics.checkNotNullParameter(varHolder, "varHolder");
        if (!HorizonReleaseSurfaceOpt.LIZ() && !SlidesSurfaceViewExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        C20112113fw c20112113fw = new C20112113fw();
        this.LJ = c20112113fw;
        this.LIZIZ.getPlayer().LJLZ(c20112113fw);
        this.LJFF = new InterfaceC20176913qO() { // from class: X.13hC
            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                InterfaceC20076613aD interfaceC20076613aD;
                View view;
                Surface surface2 = null;
                if (this.a.LIZJ) {
                    C20120413hH c20120413hH = varHolder;
                    WeakHashMap<View, String> weakHashMap = c20120413hH.LIZLLL;
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = c20120413hH.LJFF;
                    if (videoSurfaceHolderImpl != null) {
                        view = videoSurfaceHolderImpl.getView();
                    } else {
                        view = null;
                    }
                    weakHashMap.put(view, "");
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = varHolder.LJFF;
                    if (videoSurfaceHolderImpl2 != null) {
                        videoSurfaceHolderImpl2.LIZJ();
                    }
                }
                C09DR player = this.a.LIZIZ.getPlayer();
                VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = varHolder.LJFF;
                if (videoSurfaceHolderImpl3 != null) {
                    surface2 = videoSurfaceHolderImpl3.getSurface();
                }
                player.setSurface(surface2);
                DHorizonPlayVideoManager dHorizonPlayVideoManager = this.a;
                if (dHorizonPlayVideoManager.LIZLLL && (interfaceC20076613aD = varHolder.LJ) != null) {
                    dHorizonPlayVideoManager.LJ(interfaceC20076613aD);
                }
                this.a.LIZLLL = false;
            }
        };
    }

    public final boolean LIZJ(InterfaceC20076613aD interfaceC20076613aD) {
        Object objExecCommand = this.LIZIZ.getPlayer().execCommand(new C20070313Yc(interfaceC20076613aD.getKey()));
        Object objExecCommand2 = this.LIZIZ.getPlayer().execCommand(new C20072213Yv(interfaceC20076613aD.getKey()));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(objExecCommand2, bool) && PlayerSettingCenter.isSamePlayRequestPrepareReturn().booleanValue()) {
            LIZLLL(interfaceC20076613aD.LJ());
            return true;
        }
        if (Intrinsics.areEqual(objExecCommand, bool) && PlayerSettingCenter.isSamePlayRequestPrepareResume().booleanValue()) {
            this.LIZIZ.getPlayer().resume();
            LIZLLL(interfaceC20076613aD.LJ());
            return true;
        }
        return false;
    }

    public final void LJ(InterfaceC20076613aD interfaceC20076613aD) {
        Surface surface;
        C20120413hH c20120413hH = this.LIZ;
        Surface surface2 = null;
        if (c20120413hH.LIZIZ && (interfaceC20076613aD instanceof C13TW)) {
            if (c20120413hH.LIZJ && LIZJ(interfaceC20076613aD)) {
                return;
            }
            C13TW c13tw = (C13TW) interfaceC20076613aD;
            InterfaceC1685040tqF interfaceC1685040tqFLIZJ = InterfaceC1685040tqF.LIZIZ.LIZJ(c13tw.getKey(), c13tw.a, new ALambdaS924S0100000_40(interfaceC20076613aD, 149));
            if (this.LIZ.LIZJ) {
                C09DR player = this.LIZIZ.getPlayer();
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LIZ.LJFF;
                if (videoSurfaceHolderImpl != null) {
                    surface2 = videoSurfaceHolderImpl.getSurface();
                }
                player.setSurface(surface2);
                this.LIZIZ.getPlayer().LJJI();
            }
            this.LIZIZ.getPlayer().LJJLJ(interfaceC1685040tqFLIZJ);
        } else {
            if (LIZJ(interfaceC20076613aD)) {
                return;
            }
            C09DR player2 = this.LIZIZ.getPlayer();
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.LIZ.LJFF;
            if (videoSurfaceHolderImpl2 != null) {
                surface = videoSurfaceHolderImpl2.getSurface();
            } else {
                surface = null;
            }
            player2.setSurface(surface);
            this.LIZIZ.getPlayer().LJJI();
            C09DR player3 = this.LIZIZ.getPlayer();
            PlayRequest playRequestLIZ = C13ZU.LIZ(interfaceC20076613aD, null);
            Intrinsics.checkNotNullExpressionValue(playRequestLIZ, "convertPlayRequest(...)");
            player3.LJJZ(playRequestLIZ);
        }
        LIZLLL(interfaceC20076613aD.LJ());
    }
}
