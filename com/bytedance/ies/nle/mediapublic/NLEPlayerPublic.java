package com.bytedance.ies.nle.mediapublic;

import X.C1097570eYi;
import X.C1097590eYk;
import X.C1098540eaH;
import X.C1099150ebG;
import X.C1114650f0G;
import X.C2125408Ef;
import X.C764430Try;
import X.InterfaceC1099160ebH;
import X.SurfaceHolderCallbackC1114410ezs;
import Y.ARunnableS361S0100000_25;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEListenerSurfaceStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEModelChangeListener;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.INLEResourceDownloadStatusListener;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEListenerGetImageWrapper;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESetRangeMode;
import com.bytedance.ies.nle.editor_jni.NLEVEEditorMode;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS25S0410000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NLEPlayerPublic extends C1097570eYi implements INLEPlayer {
    public final NLEMediaConfig LJ;
    public NLEEditor LJFF;
    public C1099150ebG LJI;
    public C1097590eYk LJII;
    public final List<INLEListenerCommon> LJIIIIZZ;
    public final List<INLEPurePlayer.INLEPurePlayerInfoListener> LJIIIZ;
    public INLEListenerCommon LJIIJ;
    public final ConcurrentHashMap<Long, INLEListenerSeek> LJIIJJI;
    public C764430Try LJIIL;
    public INLEListenerFirstFrame LJIILIIL;
    public C1098540eaH LJIILJJIL;
    public INLEListenerPlayerStatus LJIILL;
    public SurfaceHolderCallbackC1114410ezs LJIILLIIL;
    public SurfaceView LJIIZILJ;
    public TextureView LJIJ;
    public INLEListenerSurfaceStatus LJIJI;
    public final AtomicBoolean LJIJJ;
    public final AtomicBoolean LJIJJLI;
    public final Lazy LJIL;
    public final AtomicBoolean LJJ;
    public INLEModelChangeListener LJJI;
    public boolean LJJIFFI;
    public final List<INLEResourceDownloadStatusListener> LJJII;
    public NLEPlayerPublic$innerRegisterResourceDownloadListener$1 LJJIII;
    public final WeakReference<NLEPlayerPublic> LJJIIJ;
    public INLEListenerVideoOutput LJJIIJZLJL;

    public final NLEPlayer LLD() {
        return this.LIZ.LIZJ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final boolean LLILL() {
        return this.LJIJJ.get();
    }

    public final String LJZI() {
        String strLJ;
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD == null || (strLJ = nLEPlayerLLD.LJ()) == null) {
            return "";
        }
        return strLJ;
    }

    public final String LJZL() {
        String strLJFF;
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD == null || (strLJFF = nLEPlayerLLD.LJFF()) == null) {
            return "";
        }
        return strLJFF;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void V0() {
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD != null) {
            nLEPlayerLLD.LJIILJJIL();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final long getCurrentPosition() {
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD == null) {
            return 0L;
        }
        return nLEPlayerLLD.LJI();
    }

    public final void LL() {
        if (this.LJI == null) {
            C1099150ebG c1099150ebG = new C1099150ebG(this.LJ.LIZIZ());
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD != null) {
                nLEPlayerLLD.LIZ(c1099150ebG);
            }
            c1099150ebG.delete();
            this.LJI = c1099150ebG;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0eYk, java.lang.Object] */
    public final void LLF() {
        if (this.LJII == null) {
            ?? r1 = new InterfaceC1099160ebH() { // from class: X.0eYk
                public AsyncContext _async_context;

                @Override // X.InterfaceC1099160ebH
                public final void LIZJ(int i, long j, float f, String str) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZLLL(i, j, f, str);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // X.InterfaceC1099160ebH
                public final void LIZ() {
                    this.LIZ.getClass();
                }

                @Override // X.InterfaceC1099160ebH
                public final void LIZIZ(int i, int i2, float f, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    INLEListenerCommon iNLEListenerCommon = this.LIZ.LJIIJ;
                    if (iNLEListenerCommon != null) {
                        iNLEListenerCommon.LLIIIL(i, i2, f, msg);
                    }
                }

                public final void LIZLLL(int i, final long j, final float f, String str) {
                    String str2;
                    if (i != 4097) {
                        if (i != 4101) {
                            if (i != 4133) {
                                if (i == 4144 || i == 4145) {
                                    this.LIZ.getClass();
                                    this.LIZ.getClass();
                                }
                            } else {
                                final NLEPlayerPublic nLEPlayerPublic = this.LIZ;
                                if (nLEPlayerPublic.LJJIIJZLJL != null) {
                                    nLEPlayerPublic.LJLZ().post(new Runnable() { // from class: X.0eYl
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            NLEPlayerPublic this$0 = nLEPlayerPublic;
                                            long j2 = j;
                                            float f2 = f;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            INLEListenerVideoOutput iNLEListenerVideoOutput = this$0.LJJIIJZLJL;
                                            if (iNLEListenerVideoOutput != null) {
                                                iNLEListenerVideoOutput.LLLILZLLLI((int) j2, C724850SOq.LIZJ((long) f2));
                                            }
                                        }
                                    });
                                }
                            }
                        } else {
                            NLEPlayerPublic nLEPlayerPublic2 = this.LIZ;
                            for (Map.Entry<Long, INLEListenerSeek> entry : nLEPlayerPublic2.LJIIJJI.entrySet()) {
                                if (Math.abs(entry.getKey().longValue() - (1000 * f)) <= 1.0f) {
                                    nLEPlayerPublic2.LJIIJJI.remove(entry.getKey());
                                    nLEPlayerPublic2.LJLZ().post(new ARunnableS361S0100000_25(entry, 1));
                                }
                            }
                        }
                    } else {
                        INLEListenerFirstFrame iNLEListenerFirstFrame = this.LIZ.LJIILIIL;
                        if (iNLEListenerFirstFrame != null) {
                            iNLEListenerFirstFrame.LJIILLIIL();
                        }
                    }
                    Iterator it = ((CopyOnWriteArrayList) this.LIZ.LJIIIIZZ).iterator();
                    while (it.hasNext()) {
                        INLEListenerCommon iNLEListenerCommon = (INLEListenerCommon) it.next();
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        iNLEListenerCommon.LLIIIL(i, j, f, str2);
                    }
                }
            };
            C1099150ebG c1099150ebG = this.LJI;
            if (c1099150ebG != null) {
                CallbackContextCarrier.captureAndSet(r1);
                ((ArrayList) c1099150ebG.LIZIZ).add(r1);
            }
            this.LJII = r1;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int LLIL() {
        int iLJIIJJI;
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD != null) {
                iLJIIJJI = nLEPlayerLLD.LJIIJJI(0L);
            } else {
                iLJIIJJI = -1;
            }
        }
        return iLJIIJJI;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int LLILZ() {
        synchronized (this.LIZ) {
            this.LJIJJ.set(false);
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD == null) {
                return -1;
            }
            nLEPlayerLLD.LJJIII();
            return nLEPlayerLLD.LJIILIIL();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int S0() {
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD == null) {
                return -1;
            }
            int iLJIILL = nLEPlayerLLD.LJIILL();
            LJZ();
            return iLJIILL;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final long getDuration() {
        long jLJII;
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD != null) {
                jLJII = nLEPlayerLLD.LJII();
            } else {
                jLJII = 0;
            }
        }
        return jLJII;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int prepare() {
        int iLJIIJ;
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD != null) {
                iLJIIJ = nLEPlayerLLD.LJIIJ();
            } else {
                iLJIIJ = -1;
            }
        }
        return iLJIIJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final NLEPlayerState state() {
        NLEPlayerState nLEPlayerStateLJJII;
        if (this.LJIJJLI.get()) {
            return NLEPlayerState.DESTROYING;
        }
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD == null || (nLEPlayerStateLJJII = nLEPlayerLLD.LJJII()) == null) {
            return NLEPlayerState.ENGINE_NOT_CRATED;
        }
        return nLEPlayerStateLJJII;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int pause() {
        synchronized (this.LIZ) {
            this.LJIJJ.set(false);
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD == null) {
                return -1;
            }
            int iLJIIIIZZ = nLEPlayerLLD.LJIIIIZZ();
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this.LJIILL;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onPause();
            }
            Iterator<INLEPurePlayer.INLEPurePlayerInfoListener> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
            return iLJIIIIZZ;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int play() {
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD == null) {
                return -1;
            }
            this.LJIJJ.set(true);
            int iLJIIIZ = nLEPlayerLLD.LJIIIZ();
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this.LJIILL;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onPlay();
            }
            return iLJIIIZ;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int preload() {
        synchronized (this.LIZ) {
            if (!this.LJIJJ.get() && !LLILL()) {
                NLEPlayer nLEPlayerLLD = LLD();
                if (nLEPlayerLLD != null) {
                    nLEPlayerLLD.LJIJJ(NLEVEEditorMode.PREVIEW_ONLY);
                }
                int iPrepare = prepare();
                seekTime(0L);
                return iPrepare;
            }
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEPlayerPublic#preload(), isPlaying! skip preload!");
            }
            return 0;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int stop() {
        synchronized (this.LIZ) {
            this.LJIJJ.set(false);
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD == null) {
                return -1;
            }
            int iLJJIII = nLEPlayerLLD.LJJIII();
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this.LJIILL;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onStop();
            }
            return iLJJIII;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int destroy() {
        Integer numValueOf;
        NLEMediaRuntimeController nLEMediaRuntimeController;
        SurfaceHolder holder;
        synchronized (this.LIZ) {
            int iIntValue = -1;
            if (this.LJJ.get()) {
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener != null) {
                    nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "has already destroyed!");
                }
                return -1;
            }
            this.LJIJJLI.set(true);
            this.LJIJJ.set(false);
            ((CopyOnWriteArrayList) this.LJIIIZ).clear();
            ((CopyOnWriteArrayList) this.LJIIIIZZ).clear();
            this.LJIIL = null;
            this.LJIIJ = null;
            this.LJIILIIL = null;
            this.LJJIIJZLJL = null;
            ((CopyOnWriteArrayList) this.LJJII).clear();
            this.LJJI = null;
            this.LJJIII = null;
            SurfaceView surfaceView = this.LJIIZILJ;
            if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
                holder.removeCallback(this.LJIILLIIL);
            }
            this.LJIIZILJ = null;
            TextureView textureView = this.LJIJ;
            if (textureView != null) {
                textureView.setSurfaceTextureListener(null);
            }
            this.LJIJ = null;
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(nLEPlayerLLD.LIZLLL());
            }
            LJZ();
            this.LIZ.LIZ();
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this.LJIILL;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onDestroy();
            }
            this.LJIILL = null;
            this.LJIJJLI.set(false);
            this.LJJ.set(true);
            NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
            if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get() && (nLEMediaRuntimeController = (NLEMediaRuntimeController) nLEMediaSessionWrapper.LJ.getValue()) != null) {
                nLEMediaRuntimeController.LIZJ();
            }
            this.LJJIIJ.clear();
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            return iIntValue;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void U0(INLEListenerPlayerStatus iNLEListenerPlayerStatus) {
        this.LJIILL = iNLEListenerPlayerStatus;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void L0(INLEListenerCommon iNLEListenerCommon) {
        this.LJIIIIZZ.remove(iNLEListenerCommon);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer, com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int seekTime(long j) {
        return M0(j, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
    }

    public final void LLFII(INLEListenerCommon iNLEListenerCommon) {
        if (iNLEListenerCommon != null) {
            LL();
            this.LJIIJ = iNLEListenerCommon;
            LLF();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILIL(NLESurfaceFlag which) {
        Intrinsics.checkNotNullParameter(which, "which");
        LLFF(which, 1);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void N0(Object surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD != null) {
            nLEPlayerLLD.LJJ(surface);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void P0(INLEListenerCommon iNLEListenerCommon) {
        if (iNLEListenerCommon != null) {
            LL();
            ((CopyOnWriteArrayList) this.LJIIIIZZ).add(iNLEListenerCommon);
            LLF();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void W0(INLEListenerVideoOutput iNLEListenerVideoOutput) {
        if (iNLEListenerVideoOutput != null) {
            LL();
            this.LJJIIJZLJL = iNLEListenerVideoOutput;
            LLF();
            return;
        }
        this.LJJIIJZLJL = null;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void X0(INLEListenerFirstFrame iNLEListenerFirstFrame) {
        if (iNLEListenerFirstFrame != null) {
            LL();
            this.LJIILIIL = iNLEListenerFirstFrame;
            LLF();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILLJJLI(NLESurfaceFlag which) {
        Intrinsics.checkNotNullParameter(which, "which");
        if (this.LJ.LIZJ()) {
            synchronized (this.LIZ) {
                LLFF(which, 0);
            }
            return;
        }
        LLFF(which, 0);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int T0(long j) {
        int iLJIIJJI;
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD != null) {
                iLJIIJJI = nLEPlayerLLD.LJIIJJI(j);
            } else {
                iLJIIJJI = -1;
            }
        }
        return iLJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Try, com.bytedance.ies.nle.editor_jni.INLEListenerCommon] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILLIZIL(INLEPurePlayer.INLEPurePlayerInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((CopyOnWriteArrayList) this.LJIIIZ).contains(listener)) {
            ((CopyOnWriteArrayList) this.LJIIIZ).add(listener);
        }
        if ((!((CopyOnWriteArrayList) this.LJIIIZ).isEmpty()) && this.LJIIL == null) {
            ?? r0 = new INLEListenerCommon() { // from class: X.0Try
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                public final void LLIIIL(int i, long j, float f, String str) {
                    NLEPlayerPublic this$0 = this.a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (i != 4097) {
                        if (i != 4098) {
                            if (i != 4116) {
                                if (i == 4133 && this$0.LJIJJ.get()) {
                                    Iterator it = ((CopyOnWriteArrayList) this$0.LJIIIZ).iterator();
                                    while (it.hasNext()) {
                                        ((INLEPurePlayer.INLEPurePlayerInfoListener) it.next()).LIZ((int) j, C724850SOq.LIZJ((long) f));
                                    }
                                    return;
                                }
                                return;
                            }
                            Iterator it2 = ((CopyOnWriteArrayList) this$0.LJIIIZ).iterator();
                            while (it2.hasNext()) {
                                ((INLEPurePlayer.INLEPurePlayerInfoListener) it2.next()).onPrepared();
                            }
                            return;
                        }
                        Iterator it3 = ((CopyOnWriteArrayList) this$0.LJIIIZ).iterator();
                        while (it3.hasNext()) {
                            ((INLEPurePlayer.INLEPurePlayerInfoListener) it3.next()).onPlayEnd();
                        }
                        return;
                    }
                    Iterator it4 = ((CopyOnWriteArrayList) this$0.LJIIIZ).iterator();
                    while (it4.hasNext()) {
                        ((INLEPurePlayer.INLEPurePlayerInfoListener) it4.next()).LJI();
                    }
                }
            };
            this.LJIIL = r0;
            P0(r0);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILZIL(INLEPurePlayer.INLEPurePlayerInfoListener listener) {
        C764430Try c764430Try;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.LJIIIZ).remove(listener);
        if (((CopyOnWriteArrayList) this.LJIIIZ).isEmpty() && (c764430Try = this.LJIIL) != null) {
            L0(c764430Try);
            this.LJIIL = null;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void Q0(INLEModelChangeListener iNLEModelChangeListener) {
        NLEEditor nLEEditor;
        NLEModel nLEModelLJIIIZ;
        this.LJJI = iNLEModelChangeListener;
        if (this.LJJIFFI && (nLEEditor = this.LJFF) != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEModelChangeListener sticky callback");
            }
            INLEModelChangeListener iNLEModelChangeListener2 = this.LJJI;
            if (iNLEModelChangeListener2 != null) {
                iNLEModelChangeListener2.LIZ(nLEModelLJIIIZ);
            }
            this.LJJIFFI = false;
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int J0(long j, long j2) {
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD == null) {
            return -1;
        }
        return nLEPlayerLLD.LJIJJLI(j, j2);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void O0(int i, int i2) {
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD != null) {
            nLEPlayerLLD.LJJI(i, i2);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int M0(long j, NLESeekFlag nLESeekFlag) {
        int iLJIILLIIL;
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD != null) {
                iLJIILLIIL = nLEPlayerLLD.LJIILLIIL(j, nLESeekFlag);
            } else {
                iLJIILLIIL = -1;
            }
        }
        return iLJIILLIIL;
    }

    public final void LLFF(NLESurfaceFlag nLESurfaceFlag, int i) {
        SurfaceHolder holder;
        if (i == 0) {
            if (this.LJIIZILJ == null) {
                return;
            }
        } else if (i == 1 && this.LJIJ == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD != null) {
            nLEPlayerLLD.LJIIL(nLESurfaceFlag.getValue());
        }
        if (i == 0) {
            SurfaceView surfaceView = this.LJIIZILJ;
            if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
                holder.removeCallback(this.LJIILLIIL);
            }
            this.LJIIZILJ = null;
        } else {
            TextureView textureView = this.LJIJ;
            if (textureView != null) {
                textureView.setSurfaceTextureListener(null);
            }
            this.LJIJ = null;
        }
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            LogLevel logLevel = LogLevel.LEVEL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEVEPublic2: unbindSurface ");
            sb.append(hashCode());
            sb.append(" cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(" ms, type:");
            sb.append(i);
            nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0ezs, android.view.SurfaceHolder$Callback, java.lang.Object] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILII(SurfaceView surfaceView, final NLESurfaceFlag flag) {
        SurfaceHolder holder;
        int iHashCode;
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (Intrinsics.areEqual(surfaceView, this.LJIIZILJ)) {
            return;
        }
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            LogLevel logLevel = LogLevel.LEVEL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEVEPublic2: ");
            sb.append(hashCode());
            sb.append(" bindSurfaceView ");
            if (surfaceView == null) {
                iHashCode = 0;
            } else {
                iHashCode = surfaceView.hashCode();
            }
            sb.append(iHashCode);
            nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
        }
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD != null) {
            nLEPlayerLLD.LJIJJ(NLEVEEditorMode.PREVIEW_ONLY);
        }
        ?? r1 = new SurfaceHolder.Callback() { // from class: X.0ezs
            public AsyncContext _async_context;
            public long a;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(SurfaceHolder holder2) {
                NLEPlayerState nLEPlayerStateLJJII;
                NLEPlayer nLEPlayerLLD2;
                Intrinsics.checkNotNullParameter(holder2, "holder");
                NLEPlayerPublic nLEPlayerPublic = this.b;
                NLESurfaceFlag nLESurfaceFlag = flag;
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: surfaceCreated");
                }
                NLEPlayer nLEPlayerLLD3 = nLEPlayerPublic.LLD();
                if (nLEPlayerLLD3 != null) {
                    nLEPlayerLLD3.LJIJI(nLESurfaceFlag.getValue(), holder2.getSurface());
                }
                NLEPlayer nLEPlayerLLD4 = nLEPlayerPublic.LLD();
                if (nLEPlayerLLD4 == null) {
                    nLEPlayerStateLJJII = null;
                } else {
                    nLEPlayerStateLJJII = nLEPlayerLLD4.LJJII();
                }
                if (nLEPlayerStateLJJII == NLEPlayerState.STOPPED) {
                    NLEPlayer nLEPlayerLLD5 = nLEPlayerPublic.LLD();
                    if (nLEPlayerLLD5 != null) {
                        nLEPlayerLLD5.LJIIJ();
                    }
                    NLEPlayer nLEPlayerLLD6 = nLEPlayerPublic.LLD();
                    if (nLEPlayerLLD6 != null) {
                        nLEPlayerLLD6.LJIILLIIL(this.a, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
                    }
                } else if (nLEPlayerStateLJJII == NLEPlayerState.PREPARED && (nLEPlayerLLD2 = nLEPlayerPublic.LLD()) != null) {
                    nLEPlayerLLD2.LJIIJJI(0L);
                }
                INLEListenerSurfaceStatus iNLEListenerSurfaceStatus = nLEPlayerPublic.LJIJI;
                if (iNLEListenerSurfaceStatus != null) {
                    iNLEListenerSurfaceStatus.LIZ();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder p0) {
                long jLJI;
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (this.b.LJIJJLI.get()) {
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                    if (nLELoggerListener2 != null) {
                        nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: surfaceDestroyed skip. is destroying");
                        return;
                    }
                    return;
                }
                NLEPlayerPublic nLEPlayerPublic = this.b;
                NLEMediaSessionWrapper nLEMediaSessionWrapper = nLEPlayerPublic.LIZ;
                NLESurfaceFlag nLESurfaceFlag = flag;
                synchronized (nLEMediaSessionWrapper) {
                    if (nLEPlayerPublic.LJIJJLI.get()) {
                        NLE nle2 = NLE.LIZ;
                        NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                        if (nLELoggerListener3 != null) {
                            nLELoggerListener3.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: surfaceDestroyed skip. is destroying");
                        }
                        return;
                    }
                    NLE nle3 = NLE.LIZ;
                    NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
                    if (nLELoggerListener4 != null) {
                        nLELoggerListener4.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: surfaceDestroyed");
                    }
                    NLEPlayer nLEPlayerLLD2 = nLEPlayerPublic.LLD();
                    if (nLEPlayerLLD2 == null) {
                        jLJI = 0;
                    } else {
                        jLJI = nLEPlayerLLD2.LJI();
                    }
                    this.a = jLJI;
                    NLEPlayer nLEPlayerLLD3 = nLEPlayerPublic.LLD();
                    if (nLEPlayerLLD3 != null) {
                        nLEPlayerLLD3.LJIIL(nLESurfaceFlag.getValue());
                    }
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    LogLevel logLevel2 = LogLevel.LEVEL_INFO;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NLEVEPublic2: surfaceChanged, size: width: ");
                    sb2.append(i2);
                    sb2.append(", height: ");
                    sb2.append(i3);
                    nLELoggerListener2.onLog(logLevel2, StringBuilderCache.release(sb2));
                }
                if (i2 != 0 && i3 != 0) {
                    NLEPlayer nLEPlayerLLD2 = this.b.LLD();
                    if (nLEPlayerLLD2 != null) {
                        nLEPlayerLLD2.LJJIFFI(i2, i3);
                    }
                    NLEMediaPublicJniJNI.NLEImageTemplateEffectUtil_setSurfaceSize(i2, i3);
                }
            }
        };
        if (surfaceView != null && (holder = surfaceView.getHolder()) != 0) {
            CallbackContextCarrier.captureAndSet(r1);
            holder.addCallback(r1);
        }
        this.LJIIZILJ = surfaceView;
        this.LJIILLIIL = r1;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILLL(TextureView textureView, final NLESurfaceFlag flag) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (Intrinsics.areEqual(this.LJIJ, textureView)) {
            return;
        }
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            LogLevel logLevel = LogLevel.LEVEL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEVEPublic2: ");
            sb.append(hashCode());
            sb.append(" bindTextureView");
            nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
        }
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD != null) {
            nLEPlayerLLD.LJIJJ(NLEVEEditorMode.PREVIEW_ONLY);
        }
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ezr
            public long a;
            public SurfaceTexture b;
            public Surface c;

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                NLE nle = NLE.LIZ;
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic2: onSurfaceTextureUpdated, SurfaceTexture", Integer.valueOf(p0.hashCode())));
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture p0) {
                long jLJI;
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (this.d.LJIJJLI.get()) {
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                    if (nLELoggerListener2 != null) {
                        nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: onSurfaceTextureDestroyed skip. is destroying");
                    }
                    return true;
                }
                NLEPlayerPublic nLEPlayerPublic = this.d;
                NLEMediaSessionWrapper nLEMediaSessionWrapper = nLEPlayerPublic.LIZ;
                NLESurfaceFlag nLESurfaceFlag = flag;
                synchronized (nLEMediaSessionWrapper) {
                    if (nLEPlayerPublic.LJIJJLI.get()) {
                        NLE nle2 = NLE.LIZ;
                        NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                        if (nLELoggerListener3 != null) {
                            nLELoggerListener3.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: onSurfaceTextureDestroyed skip. is destroying");
                        }
                        return true;
                    }
                    NLE nle3 = NLE.LIZ;
                    NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
                    if (nLELoggerListener4 != null) {
                        nLELoggerListener4.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic2: onSurfaceTextureDestroyed");
                    }
                    NLEPlayer nLEPlayerLLD2 = nLEPlayerPublic.LLD();
                    if (nLEPlayerLLD2 == null) {
                        jLJI = 0;
                    } else {
                        jLJI = nLEPlayerLLD2.LJI();
                    }
                    this.a = jLJI;
                    NLEPlayer nLEPlayerLLD3 = nLEPlayerPublic.LLD();
                    if (nLEPlayerLLD3 != null) {
                        nLEPlayerLLD3.LJIIL(nLESurfaceFlag.getValue());
                    }
                    this.c = null;
                    this.b = null;
                    return true;
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture p0, int i, int i2) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    LogLevel logLevel2 = LogLevel.LEVEL_INFO;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NLEVEPublic2: onSurfaceTextureSizeChanged, size: width: ");
                    sb2.append(i);
                    sb2.append(", height: ");
                    sb2.append(i2);
                    nLELoggerListener2.onLog(logLevel2, StringBuilderCache.release(sb2));
                }
                if (i != 0 && i2 != 0) {
                    NLEPlayer nLEPlayerLLD2 = this.d.LLD();
                    if (nLEPlayerLLD2 != null) {
                        nLEPlayerLLD2.LJJIFFI(i, i2);
                    }
                    NLEMediaPublicJniJNI.NLEImageTemplateEffectUtil_setSurfaceSize(i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture p0, int i, int i2) {
                NLEPlayerState nLEPlayerStateLJJII;
                NLEPlayer nLEPlayerLLD2;
                int iHashCode;
                Intrinsics.checkNotNullParameter(p0, "p0");
                SurfaceTexture surfaceTexture = this.b;
                if (surfaceTexture == null || !Intrinsics.areEqual(surfaceTexture, p0)) {
                    this.c = new Surface(p0);
                }
                this.b = p0;
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    LogLevel logLevel2 = LogLevel.LEVEL_INFO;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NLEVEPublic2: onSurfaceTextureAvailable, SurfaceTexture:");
                    sb2.append(p0.hashCode());
                    sb2.append(", Surface: ");
                    Surface surface = this.c;
                    if (surface == null) {
                        iHashCode = 0;
                    } else {
                        iHashCode = surface.hashCode();
                    }
                    sb2.append(iHashCode);
                    nLELoggerListener2.onLog(logLevel2, StringBuilderCache.release(sb2));
                }
                if (this.c == null) {
                    NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                    if (nLELoggerListener3 != null) {
                        nLELoggerListener3.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: onSurfaceTextureAvailable cannot set null surface");
                        return;
                    }
                    return;
                }
                NLEPlayer nLEPlayerLLD3 = this.d.LLD();
                if (nLEPlayerLLD3 != null) {
                    nLEPlayerLLD3.LJIJI(flag.getValue(), this.c);
                }
                NLEPlayer nLEPlayerLLD4 = this.d.LLD();
                if (nLEPlayerLLD4 == null) {
                    nLEPlayerStateLJJII = null;
                } else {
                    nLEPlayerStateLJJII = nLEPlayerLLD4.LJJII();
                }
                if (nLEPlayerStateLJJII == NLEPlayerState.STOPPED) {
                    NLEPlayer nLEPlayerLLD5 = this.d.LLD();
                    if (nLEPlayerLLD5 != null) {
                        nLEPlayerLLD5.LJIIJ();
                    }
                    NLEPlayer nLEPlayerLLD6 = this.d.LLD();
                    if (nLEPlayerLLD6 != null) {
                        nLEPlayerLLD6.LJIILLIIL(this.a, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
                    }
                } else if (nLEPlayerStateLJJII == NLEPlayerState.PREPARED && (nLEPlayerLLD2 = this.d.LLD()) != null) {
                    nLEPlayerLLD2.LJIIJJI(0L);
                }
                INLEListenerSurfaceStatus iNLEListenerSurfaceStatus = this.d.LJIJI;
                if (iNLEListenerSurfaceStatus != null) {
                    iNLEListenerSurfaceStatus.LIZ();
                }
            }
        });
        this.LJIJ = textureView;
    }

    public final int LLFZ(long j, long j2, NLESetRangeMode nLESetRangeMode) {
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD == null) {
            return -1;
        }
        return nLEPlayerLLD.LJIL(j, j2, nLESetRangeMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eaH] */
    public final int LLFFF(long j, int i, final C1114650f0G c1114650f0G) {
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD == 0) {
                return -1;
            }
            ?? r0 = new NLEListenerGetImageWrapper() { // from class: X.0eaH
                @Override // com.bytedance.ies.nle.editor_jni.NLEListenerGetImageWrapper
                public final int onGetImageDataCalled(byte[] bArr, int i2, int i3, int i4, float f) {
                    NLEPlayerPublic nLEPlayerPublic = this.LIZ.LJJIIJ.get();
                    int iLIZ = 0;
                    if (nLEPlayerPublic == null) {
                        return 0;
                    }
                    if (nLEPlayerPublic.LJ.LIZIZ()) {
                        try {
                            INLEListenerGetImage iNLEListenerGetImage = c1114650f0G;
                            if (iNLEListenerGetImage != null) {
                                iLIZ = iNLEListenerGetImage.LIZ(bArr, i2, i3, i4, f);
                                return iLIZ;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.NLEPlayerPublic$seekWithFrame$1$1", "onGetImageDataCalled", "java/lang/Throwable", ProfileManager.VERSION);
                            String strLIZJ = C1146840fqB.LIZJ(th);
                            NLE nle = NLE.LIZ;
                            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                            if (nLELoggerListener != null) {
                                LogLevel logLevel = LogLevel.LEVEL_ERROR;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NLEVEPublic2: onGetImageDataCalled exception! errorMsg: ");
                                sb.append((Object) th.getMessage());
                                sb.append(" stack: ");
                                sb.append(strLIZJ);
                                nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
                            }
                        }
                        return iLIZ;
                    }
                    INLEListenerGetImage iNLEListenerGetImage2 = c1114650f0G;
                    if (iNLEListenerGetImage2 == null) {
                        return 0;
                    }
                    return iNLEListenerGetImage2.LIZ(bArr, i2, i3, i4, f);
                }
            };
            this.LJIILJJIL = r0;
            return nLEPlayerLLD.LJIIZILJ(j, i, r0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.ies.nle.mediapublic.NLEPlayerPublic$innerRegisterResourceDownloadListener$1] */
    public NLEPlayerPublic(NLEMediaSessionWrapper session, NLEMediaConfig mediaConfig, NLEEditor nLEEditor) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        this.LJ = mediaConfig;
        this.LJFF = nLEEditor;
        this.LJIIIIZZ = new CopyOnWriteArrayList();
        this.LJIIIZ = new CopyOnWriteArrayList();
        this.LJIIJJI = new ConcurrentHashMap<>();
        this.LJIJJ = new AtomicBoolean(false);
        this.LJIJJLI = new AtomicBoolean(false);
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(99));
        this.LJJ = new AtomicBoolean(false);
        this.LJJII = new CopyOnWriteArrayList();
        this.LJJIIJ = new WeakReference<>(this);
        if (this.LJJIII == null) {
            this.LJJIII = new INLEResourceDownloadStatusListener() { // from class: com.bytedance.ies.nle.mediapublic.NLEPlayerPublic$innerRegisterResourceDownloadListener$1
                @Override // com.bytedance.ies.nle.editor_jni.INLEResourceDownloadStatusListener
                public final void onAllResourceDownloadFinished() {
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEResourceDownloadStatusListener onAllResourceDownloadFinished");
                    }
                    C2125408Ef.LIZ(new ALambdaS856S0100000_25(this.LIZ, 34));
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEResourceDownloadStatusListener
                public final void onStart(NLEResourceNode nLEResourceNode) {
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEResourceDownloadStatusListener onStart");
                    }
                    C2125408Ef.LIZ(new ALambdaS550S0200000_25(this.LIZ, nLEResourceNode, 12));
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEResourceDownloadStatusListener
                public final void onSuccess(NLEResourceNode nLEResourceNode, boolean z) {
                    String strLJFF;
                    String strLJFF2;
                    String strLJ;
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEResourceDownloadStatusListener onSuccess");
                    }
                    if (this.LIZ.LJJ.get()) {
                        NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                        if (nLELoggerListener2 != null) {
                            nLELoggerListener2.onLog(LogLevel.LEVEL_WARNING, "player has been destroyed");
                            return;
                        }
                        return;
                    }
                    NLEEditor nLEEditor2 = this.LIZ.LJFF;
                    if (nLEEditor2 == null) {
                        NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                        if (nLELoggerListener3 != null) {
                            nLELoggerListener3.onLog(LogLevel.LEVEL_WARNING, "editor is null");
                            return;
                        }
                        return;
                    }
                    NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
                    NLEResourceNode nLEResourceNode2 = null;
                    if (nLELoggerListener4 != null) {
                        LogLevel logLevel = LogLevel.LEVEL_DEBUG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("NLEResourceDownloadStatusListener onSuccess: resourceId: ");
                        if (nLEResourceNode == null) {
                            strLJFF2 = null;
                        } else {
                            strLJFF2 = nLEResourceNode.LJFF();
                        }
                        sb.append((Object) strLJFF2);
                        sb.append(", resourceFile: ");
                        if (nLEResourceNode == null) {
                            strLJ = null;
                        } else {
                            strLJ = nLEResourceNode.LJ();
                        }
                        sb.append((Object) strLJ);
                        sb.append(", isFromCache: ");
                        sb.append(z);
                        nLELoggerListener4.onLog(logLevel, StringBuilderCache.release(sb));
                    }
                    ArrayList<NLEResourceNode> arrayListLJJJJJL = nLEEditor2.LJIIIZ().LJJJJJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJJJJL, "nleEditor.model.allResources");
                    Iterator<NLEResourceNode> it = arrayListLJJJJJL.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        NLEResourceNode next = it.next();
                        String strLJFF3 = next.LJFF();
                        if (nLEResourceNode == null) {
                            strLJFF = null;
                        } else {
                            strLJFF = nLEResourceNode.LJFF();
                        }
                        if (Intrinsics.areEqual(strLJFF3, strLJFF)) {
                            nLEResourceNode2 = next;
                            break;
                        }
                    }
                    C2125408Ef.LIZ(new ALambdaS25S0410000_25(nLEResourceNode2, nLEResourceNode, this.LIZ, nLEEditor2, z, 0));
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEResourceDownloadStatusListener
                public final void onFail(final NLEResourceNode nLEResourceNode, final int i, final String str) {
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEResourceDownloadStatusListener onFailed");
                    }
                    final NLEPlayerPublic nLEPlayerPublic = this.LIZ;
                    C2125408Ef.LIZ(new Function0<Unit>() { // from class: com.bytedance.ies.nle.mediapublic.NLEPlayerPublic$innerRegisterResourceDownloadListener$1$onFail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            List<INLEResourceDownloadStatusListener> list = nLEPlayerPublic.LJJII;
                            NLEResourceNode nLEResourceNode2 = nLEResourceNode;
                            int i2 = i;
                            String str2 = str;
                            for (INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener : list) {
                                if (iNLEResourceDownloadStatusListener != null) {
                                    iNLEResourceDownloadStatusListener.onFail(nLEResourceNode2, i2, str2);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            };
        }
        NLEPlayer nLEPlayerLLD = LLD();
        if (nLEPlayerLLD != null) {
            nLEPlayerLLD.LIZIZ(this.LJJIII);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020 A[Catch: all -> 0x004e, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x0014, B:8:0x0020, B:10:0x0026, B:11:0x0043), top: B:17:0x0005 }] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int R0(long r7, com.bytedance.ies.nle.editor_jni.NLESeekFlag r9, com.bytedance.ies.nle.editor_jni.INLEListenerSeek r10) {
        /*
            r6 = this;
            com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper r4 = r6.LIZ
            monitor-enter(r4)
            if (r10 == 0) goto L14
            r6.LL()     // Catch: java.lang.Throwable -> L4e
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, com.bytedance.ies.nle.editor_jni.INLEListenerSeek> r1 = r6.LJIIJJI     // Catch: java.lang.Throwable -> L4e
            java.lang.Long r0 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L4e
            r1.put(r0, r10)     // Catch: java.lang.Throwable -> L4e
            r6.LLF()     // Catch: java.lang.Throwable -> L4e
        L14:
            int r5 = r6.M0(r7, r9)     // Catch: java.lang.Throwable -> L4e
            com.bytedance.ies.nle.editor_jni.NLEError r0 = com.bytedance.ies.nle.editor_jni.NLEError.SUCCESS     // Catch: java.lang.Throwable -> L4e
            int r0 = r0.swigValue()     // Catch: java.lang.Throwable -> L4e
            if (r5 == r0) goto L4c
            com.bytedance.ies.nleeditor.NLE r0 = com.bytedance.ies.nleeditor.NLE.LIZ     // Catch: java.lang.Throwable -> L4e
            com.bytedance.ies.nle.editor_jni.NLELoggerListener r3 = com.bytedance.ies.nleeditor.NLE.LIZIZ     // Catch: java.lang.Throwable -> L4e
            if (r3 == 0) goto L43
            com.bytedance.ies.nle.editor_jni.LogLevel r2 = com.bytedance.ies.nle.editor_jni.LogLevel.LEVEL_WARNING     // Catch: java.lang.Throwable -> L4e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "NLEVEPublic2: seekTime "
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            r1.append(r7)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = " failed! veResult: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            r1.append(r5)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4e
            r3.onLog(r2, r0)     // Catch: java.lang.Throwable -> L4e
        L43:
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, com.bytedance.ies.nle.editor_jni.INLEListenerSeek> r1 = r6.LJIIJJI     // Catch: java.lang.Throwable -> L4e
            java.lang.Long r0 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L4e
            r1.remove(r0)     // Catch: java.lang.Throwable -> L4e
        L4c:
            monitor-exit(r4)
            return r5
        L4e:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.nle.mediapublic.NLEPlayerPublic.R0(long, com.bytedance.ies.nle.editor_jni.NLESeekFlag, com.bytedance.ies.nle.editor_jni.INLEListenerSeek):int");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int K0(long j, NLESeekFlag nLESeekFlag, float f, float f2) {
        int iLJIJ;
        synchronized (this.LIZ) {
            NLEPlayer nLEPlayerLLD = LLD();
            if (nLEPlayerLLD != null) {
                iLJIJ = nLEPlayerLLD.LJIJ(j, nLESeekFlag, f, f2);
            } else {
                iLJIJ = -1;
            }
        }
        return iLJIJ;
    }
}
