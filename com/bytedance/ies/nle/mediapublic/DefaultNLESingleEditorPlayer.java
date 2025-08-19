package com.bytedance.ies.nle.mediapublic;

import X.AbstractC2395501IjJ;
import X.C767410Twm;
import X.InterfaceC2395541IjN;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.mediapublic.nlesession.ExecutorType;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS195S0101000_53;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class DefaultNLESingleEditorPlayer implements INLEMultiEditorPlayer {
    public final NLEEditor LIZ;
    public final AtomicInteger LIZIZ;
    public AbstractC2395501IjJ LIZJ;
    public INLEMultiEditorInfoListener LIZLLL;
    public DefaultNLESingleEditorPlayer$setPlayerInfoListenerToPlayer$1 LJ;
    public final Lazy LJFF;
    public INLEMultiEditorPlayer.LoopMode LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public NLEModel LJIIIZ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZ(int i) {
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final InterfaceC2395541IjN LIZIZ() {
        return LJIIJ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final int LJFF() {
        return this.LIZIZ.get();
    }

    public final InterfaceC2395541IjN LJIIJ() {
        return (InterfaceC2395541IjN) this.LJFF.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void destroy() {
        AbstractC2395501IjJ abstractC2395501IjJ = this.LIZJ;
        if (!LJIIIZ(abstractC2395501IjJ, "should set adapter first")) {
            return;
        }
        if (abstractC2395501IjJ != null) {
            try {
                INLEPlayer iNLEPlayerLIZ = abstractC2395501IjJ.LIZ(0);
                if (iNLEPlayerLIZ != null) {
                    DefaultNLESingleEditorPlayer$setPlayerInfoListenerToPlayer$1 defaultNLESingleEditorPlayer$setPlayerInfoListenerToPlayer$1 = this.LJ;
                    iNLEPlayerLIZ.LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
                    iNLEPlayerLIZ.LLILIL(NLESurfaceFlag.PREVIEW_EXTERNAL);
                    iNLEPlayerLIZ.pause();
                    if (defaultNLESingleEditorPlayer$setPlayerInfoListenerToPlayer$1 != null) {
                        iNLEPlayerLIZ.LLILZIL(defaultNLESingleEditorPlayer$setPlayerInfoListenerToPlayer$1);
                    }
                    iNLEPlayerLIZ.destroy();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.nl.med15.DefaultNLESingleEditorPlayer", "des", "java/lang/Exception", ProfileManager.VERSION);
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener != null) {
                    nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "destroy player failed!");
                }
            }
        }
        LJIIJ().shutDown();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZJ(C767410Twm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZLLL(INLEMultiEditorPlayer.LoopMode loopMode) {
        Intrinsics.checkNotNullParameter(loopMode, "loopMode");
        this.LJI = loopMode;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJI(boolean z) {
        INLEPlayer iNLEPlayerLIZ;
        AbstractC2395501IjJ abstractC2395501IjJ = this.LIZJ;
        if (!LJIIIZ(abstractC2395501IjJ, "single ins NLEVEPublic2: should set adapter first")) {
            return;
        }
        int i = this.LIZIZ.get();
        if (abstractC2395501IjJ != null && (iNLEPlayerLIZ = abstractC2395501IjJ.LIZ(0)) != null) {
            iNLEPlayerLIZ.pause();
            INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = this.LIZLLL;
            if (iNLEMultiEditorInfoListener != null) {
                iNLEMultiEditorInfoListener.LIZ(i, iNLEPlayerLIZ);
            }
            if (z) {
                iNLEPlayerLIZ.LLILZ();
                INLEMultiEditorInfoListener iNLEMultiEditorInfoListener2 = this.LIZLLL;
                if (iNLEMultiEditorInfoListener2 != null) {
                    iNLEMultiEditorInfoListener2.LIZJ(i, iNLEPlayerLIZ);
                }
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJII(boolean z) {
        AbstractC2395501IjJ abstractC2395501IjJ = this.LIZJ;
        if (abstractC2395501IjJ == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: preloadPos: should set adapater first");
                return;
            }
            return;
        }
        if (z) {
            LJIIJ().LIZ(new ALambdaS195S0101000_53(abstractC2395501IjJ, 0, 4));
        } else {
            abstractC2395501IjJ.LIZ(0).preload();
        }
    }

    public static boolean LJIIIZ(AbstractC2395501IjJ abstractC2395501IjJ, String str) {
        if (abstractC2395501IjJ == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, str);
                return false;
            }
            return false;
        }
        return true;
    }

    public DefaultNLESingleEditorPlayer(NLEEditor innerEditor, ExecutorType executorType) {
        Intrinsics.checkNotNullParameter(innerEditor, "innerEditor");
        Intrinsics.checkNotNullParameter(executorType, "executorType");
        this.LIZ = innerEditor;
        this.LIZIZ = new AtomicInteger(0);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(executorType, 33));
        this.LJI = INLEMultiEditorPlayer.LoopMode.LOOP_ALL;
    }

    public final void LJIIJJI(AbstractC2395501IjJ abstractC2395501IjJ, int i, boolean z) {
        if (abstractC2395501IjJ == null) {
            return;
        }
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession = abstractC2395501IjJ.LIZJ;
        INLEPlayer iNLEPlayerLIZ = abstractC2395501IjJ.LIZ(0);
        NLEModel nLEModelLIZLLL = abstractC2395501IjJ.LIZLLL(i);
        NLEEditor nLEEditorLIZJ = abstractC2395501IjJ.LIZJ(i);
        INLEMediaSession iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(-1);
        if (iNLEMediaSessionLJIIIZ != null) {
            iNLEMediaSessionLJIIIZ.LJII(nLEEditorLIZJ);
        }
        if (z) {
            iNLEPlayerLIZ.stop();
        }
        this.LIZ.LJIILLIIL(nLEModelLIZLLL);
        this.LIZ.LIZJ();
        this.LJIIIZ = nLEModelLIZLLL;
        if (z) {
            iNLEPlayerLIZ.prepare();
            iNLEPlayerLIZ.seekTime(0L);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJ(SurfaceView surfaceView, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "start loop...");
        }
        AbstractC2395501IjJ abstractC2395501IjJ = this.LIZJ;
        if (abstractC2395501IjJ == null) {
            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
            if (nLELoggerListener2 != null) {
                nLELoggerListener2.onLog(LogLevel.LEVEL_ERROR, "should set adapater first");
                return;
            }
            return;
        }
        if (abstractC2395501IjJ.LIZIZ() <= 0) {
            NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
            if (nLELoggerListener3 != null) {
                nLELoggerListener3.onLog(LogLevel.LEVEL_ERROR, "itemCount should larger than 0");
                return;
            }
            return;
        }
        int i = this.LIZIZ.get();
        if (i == -1) {
            i = 0;
        }
        LJIIJJI(abstractC2395501IjJ, i, true);
        INLEMediaSession iNLEMediaSessionLJIIIZ = abstractC2395501IjJ.LIZJ.LJIIIZ(0);
        if (iNLEMediaSessionLJIIIZ != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSessionLJIIIZ.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.play();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.AbstractC2395501IjJ r5, int r6, android.view.SurfaceView r7, com.bytedance.ies.nlemedia.NLESurfaceFlag r8, android.view.TextureView r9, com.bytedance.ies.nlemedia.NLESurfaceFlag r10, boolean r11) {
        /*
            r4 = this;
            r3 = 0
            com.bytedance.ies.nle.editor_jni.INLEPlayer r2 = r5.LIZ(r3)
            java.util.concurrent.atomic.AtomicInteger r0 = r4.LIZIZ
            int r1 = r0.get()
            if (r1 == r6) goto L14
            com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener r0 = r4.LIZLLL
            if (r0 == 0) goto L14
            r0.LIZIZ(r1, r2, r3)
        L14:
            if (r7 == 0) goto L1e
            com.bytedance.ies.nlemedia.NLESurfaceFlag r0 = com.bytedance.ies.nlemedia.NLESurfaceFlag.PREVIEW_DEFAULT
            r2.LLILLJJLI(r0)
            r2.LLILII(r7, r8)
        L1e:
            if (r9 == 0) goto L28
            com.bytedance.ies.nlemedia.NLESurfaceFlag r0 = com.bytedance.ies.nlemedia.NLESurfaceFlag.PREVIEW_EXTERNAL
            r2.LLILIL(r0)
            r2.LLILLL(r9, r10)
        L28:
            java.util.concurrent.atomic.AtomicInteger r0 = r4.LIZIZ
            r0.set(r6)
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = r4.LJIIIZ
            if (r0 != 0) goto L56
            com.ss.android.vesdk.VEConfigCenter r1 = com.ss.android.vesdk.VEConfigCenter.getInstance()
            java.lang.String r0 = "veabtest_preload_gl_resource_for_editor"
            java.lang.Boolean r1 = r1.getValue(r0, r3)
            java.lang.String r0 = "getInstance().getValue(V…SOURCE_FOR_EDITOR, false)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L56
        L46:
            r4.LJIIJJI(r5, r6, r3)
            if (r11 == 0) goto L58
            r2.play()
            com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener r0 = r4.LIZLLL
            if (r0 == 0) goto L55
            r0.LIZLLL(r6, r2)
        L55:
            return
        L56:
            r3 = 1
            goto L46
        L58:
            r0 = 0
            r2.seekTime(r0)
            r2.LLIL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer.LJIIL(X.1IjJ, int, android.view.SurfaceView, com.bytedance.ies.nlemedia.NLESurfaceFlag, android.view.TextureView, com.bytedance.ies.nlemedia.NLESurfaceFlag, boolean):void");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJIIIIZZ(final int i, final SurfaceView surfaceView, final boolean z, Boolean bool, final Function0<Unit> function0, final NLESurfaceFlag surfaceViewFlag, final TextureView textureView, final NLESurfaceFlag textureViewFlag) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        System.currentTimeMillis();
        final AbstractC2395501IjJ abstractC2395501IjJ = this.LIZJ;
        if (!LJIIIZ(abstractC2395501IjJ, "NLEVEPublic2: should set adapter first")) {
            return;
        }
        if (i >= 0) {
            Intrinsics.checkNotNull(abstractC2395501IjJ);
            if (i < abstractC2395501IjJ.LIZIZ()) {
                if (bool == null) {
                    zBooleanValue = this.LJII;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                if (zBooleanValue) {
                    LJIIJ().LIZ(new Function0<Unit>() { // from class: com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer$switchToPos$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            abstractC2395501IjJ.LIZ(0).seekTime(0L);
                            this.LJIIL(abstractC2395501IjJ, i, surfaceView, surfaceViewFlag, textureView, textureViewFlag, z);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                abstractC2395501IjJ.LIZ(0).seekTime(0L);
                LJIIL(abstractC2395501IjJ, i, surfaceView, surfaceViewFlag, textureView, textureViewFlag, z);
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            }
        }
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, Intrinsics.stringPlus("NLEVEPublic2: invalid pos: ", Integer.valueOf(i)));
        }
    }
}
