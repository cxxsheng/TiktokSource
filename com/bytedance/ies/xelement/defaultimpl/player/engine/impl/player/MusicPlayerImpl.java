package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player;

import X.C1GZA;
import X.C2349611GrU;
import X.C2350001Gs7;
import X.C2350071GsE;
import X.InterfaceC2349921Grz;
import X.InterfaceC2349961Gs3;
import X.InterfaceC2350011Gs8;
import X.InterfaceC2350101GsH;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.PlayModel;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttvideoengine.Resolution;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MusicPlayerImpl implements InterfaceC2350101GsH {
    public static final String LJIIIIZZ = MusicPlayerImpl.class.getSimpleName();
    public final Context LIZ;
    public final InterfaceC2349921Grz LIZIZ;
    public final C1GZA LIZJ;
    public final Lazy LIZLLL;
    public ResourcesType LJ;
    public C2349611GrU LJFF;
    public long LJI;
    public InterfaceC2350011Gs8 LJII;

    public enum ResourcesType {
        AFD(3000),
        LOCAL_FILE(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL),
        PRELOAD_CACHE(1000),
        VIDEO_MODEL(LivePhotoEditExperiments.DEFAULT),
        PLAY_URL(0),
        INIT(-1);

        public final int priority;

        public final int getPriority() {
            return this.priority;
        }

        ResourcesType(int i) {
            this.priority = i;
        }
    }

    public final InterfaceC2349961Gs3 LIZIZ() {
        return (InterfaceC2349961Gs3) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJ(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJI(C2350071GsE engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJII(InterfaceC2349961Gs3 engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJIIIIZZ(C2350071GsE engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJIIL(InterfaceC2349961Gs3 engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJIILIIL(C2350071GsE engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJIILJJIL(InterfaceC2349961Gs3 engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    public final boolean LIZ(ResourcesType resourcesType) {
        ResourcesType resourcesType2 = this.LJ;
        if (resourcesType2 == ResourcesType.INIT) {
            this.LJ = resourcesType;
            return true;
        }
        if (resourcesType2.getPriority() > resourcesType.getPriority()) {
            this.LJ = resourcesType;
            return true;
        }
        return false;
    }

    public final void LIZJ(ErrorCode errorCode) {
        String str;
        C2349611GrU c2349611GrU = this.LJFF;
        if (c2349611GrU == null) {
            return;
        }
        if (c2349611GrU.LIZLLL != null && LIZ(ResourcesType.AFD)) {
            AssetFileDescriptor assetFileDescriptor = c2349611GrU.LIZLLL;
            if (assetFileDescriptor != null) {
                LIZIZ().setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getDeclaredLength());
                return;
            }
            return;
        }
        String str2 = c2349611GrU.LIZIZ;
        if (str2 != null && str2.length() > 0 && LIZ(ResourcesType.LOCAL_FILE)) {
            LIZIZ().setLocalURL(c2349611GrU.LIZIZ);
            return;
        }
        String str3 = c2349611GrU.LIZJ;
        if (str3 != null && str3.length() > 0 && (str = c2349611GrU.LIZ) != null && str.length() != 0 && LIZ(ResourcesType.PRELOAD_CACHE)) {
            LIZIZ().setDirectUrlUseDataLoader(c2349611GrU.LIZ, c2349611GrU.LIZJ);
            return;
        }
        PlayModel playModel = c2349611GrU.LJ;
        if (playModel != null && playModel.getVideoModelJsonObj() != null && LIZ(ResourcesType.VIDEO_MODEL)) {
            PlayModel playModel2 = c2349611GrU.LJ;
            if (playModel2 == null) {
                return;
            }
            InterfaceC2349961Gs3 interfaceC2349961Gs3LIZIZ = LIZIZ();
            Resolution resolution = playModel2.getResolution();
            playModel2.getEncryptType();
            interfaceC2349961Gs3LIZIZ.LIZIZ(resolution, playModel2.getVideoModel());
            return;
        }
        String str4 = c2349611GrU.LIZ;
        if (str4 != null && str4.length() != 0 && LIZ(ResourcesType.PLAY_URL)) {
            LIZIZ().setDirectURL(c2349611GrU.LIZ);
        } else {
            this.LJ = ResourcesType.INIT;
            this.LIZIZ.LJ(errorCode);
        }
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJFF(InterfaceC2349961Gs3 engine, long j) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJIIJJI(InterfaceC2349961Gs3 engine, long j) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJIIIZ(C2350071GsE engine, LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2350101GsH
    public final void LJIIJ(InterfaceC2349961Gs3 engine, PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
    }

    public MusicPlayerImpl(Context mContext, AudioPlayerListenerDispatcher mListener, C1GZA mAudioErrorMonitor) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mAudioErrorMonitor, "mAudioErrorMonitor");
        this.LIZ = mContext;
        this.LIZIZ = mListener;
        this.LIZJ = mAudioErrorMonitor;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 186));
        this.LJ = ResourcesType.INIT;
        this.LJII = new C2350001Gs7();
    }
}
