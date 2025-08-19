package com.bytedance.ies.nle.mediapublic;

import X.AnonymousClass1826;
import X.C767410Twm;
import X.C767500Twv;
import X.InterfaceC2395541IjN;
import Y.ARunnableS373S0100000_37;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemedia.DefaultNLEExecutor;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS137S0201000_53;
import kotlin.jvm.internal.ALambdaS195S0101000_53;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class DefaultNLEMultiEditorPlayer implements INLEMultiEditorPlayer {
    public INLEMultiEditorDataSourceAdapter LIZ;
    public INLEMultiEditorInfoListener LIZIZ;
    public final AtomicInteger LIZJ = new AtomicInteger(0);
    public final AnonymousClass1826<Integer> LIZLLL = new AnonymousClass1826<>();
    public final AnonymousClass1826<Integer> LJ = new AnonymousClass1826<>();
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(192));
    public final ConcurrentHashMap<Integer, INLEPurePlayer.INLEPurePlayerInfoListener> LJII = new ConcurrentHashMap<>();
    public INLEMultiEditorPlayer.LoopMode LJIIIIZZ = INLEMultiEditorPlayer.LoopMode.LOOP_ALL;
    public boolean LJIIIZ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final InterfaceC2395541IjN LIZIZ() {
        return LJIIIZ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final int LJFF() {
        return this.LIZJ.get();
    }

    public final InterfaceC2395541IjN LJIIIZ() {
        return (DefaultNLEExecutor) this.LJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void destroy() {
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = this.LIZ;
        if (iNLEMultiEditorDataSourceAdapter == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "should set adapater first");
                return;
            }
            return;
        }
        Iterator<Integer> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Integer it2 = it.next();
            try {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                iNLEMultiEditorDataSourceAdapter.LIZ(it2.intValue()).destroy();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.nl.med15.DefaultNLEMultiEditorPlayer", "des", "java/lang/Exception", ProfileManager.VERSION);
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    nLELoggerListener2.onLog(LogLevel.LEVEL_ERROR, "destroy pos " + it2 + " failed!");
                }
            }
        }
        this.LIZLLL.clear();
        ((DefaultNLEExecutor) LJIIIZ()).shutDown();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZJ(C767410Twm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = listener;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZLLL(INLEMultiEditorPlayer.LoopMode loopMode) {
        Intrinsics.checkNotNullParameter(loopMode, "loopMode");
        this.LJIIIIZZ = loopMode;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJII(boolean z) {
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = this.LIZ;
        if (iNLEMultiEditorDataSourceAdapter == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: preloadPos: should set adapater first");
                return;
            }
            return;
        }
        if (z) {
            ((DefaultNLEExecutor) LJIIIZ()).LIZ(new ALambdaS195S0101000_53(this, 0, 3));
            return;
        }
        LJIIJ(iNLEMultiEditorDataSourceAdapter, 0);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJI(boolean z) {
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = this.LIZ;
        if (iNLEMultiEditorDataSourceAdapter == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: should set adapater first");
                return;
            }
            return;
        }
        int i = this.LIZJ.get();
        INLEPlayer iNLEPlayerLIZ = iNLEMultiEditorDataSourceAdapter.LIZ(i);
        iNLEPlayerLIZ.pause();
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = this.LIZIZ;
        if (iNLEMultiEditorInfoListener != null) {
            iNLEMultiEditorInfoListener.LIZ(i, iNLEPlayerLIZ);
        }
        if (z) {
            synchronized (iNLEPlayerLIZ) {
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    LogLevel logLevel = LogLevel.LEVEL_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NLEVEPublic: recycleEngine ");
                    sb.append(i);
                    sb.append(" by endLoop");
                    nLELoggerListener2.onLog(logLevel, StringBuilderCache.release(sb));
                }
                iNLEPlayerLIZ.LLILZ();
                INLEMultiEditorInfoListener iNLEMultiEditorInfoListener2 = this.LIZIZ;
                if (iNLEMultiEditorInfoListener2 != null) {
                    iNLEMultiEditorInfoListener2.LIZJ(i, iNLEPlayerLIZ);
                }
                this.LJ.remove(Integer.valueOf(i));
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZ(int i) {
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = this.LIZ;
        if (iNLEMultiEditorDataSourceAdapter == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: should set adapater first");
                return;
            }
            return;
        }
        if (!this.LJ.contains(Integer.valueOf(i)) && !this.LIZLLL.contains(Integer.valueOf(i))) {
            return;
        }
        if (i == this.LIZJ.get() && this.LJFF.get()) {
            LJIIL(iNLEMultiEditorDataSourceAdapter, i, null, false);
        }
        INLEPlayer iNLEPlayerLIZ = iNLEMultiEditorDataSourceAdapter.LIZ(i);
        synchronized (iNLEPlayerLIZ) {
            if (!this.LJ.contains(Integer.valueOf(i)) && !this.LIZLLL.contains(Integer.valueOf(i))) {
                return;
            }
            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
            if (nLELoggerListener2 != null) {
                nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: releasePos ", Integer.valueOf(i)));
            }
            iNLEPlayerLIZ.LLILZ();
            iNLEPlayerLIZ.destroy();
            this.LJ.remove(Integer.valueOf(i));
            this.LIZLLL.remove(Integer.valueOf(i));
        }
    }

    public final void LJIIJ(INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter, final int i) {
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener;
        if (this.LJ.contains(Integer.valueOf(i))) {
            return;
        }
        final INLEPlayer iNLEPlayerLIZ = iNLEMultiEditorDataSourceAdapter.LIZ(i);
        synchronized (iNLEPlayerLIZ) {
            if (this.LJ.contains(Integer.valueOf(i))) {
                return;
            }
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: preloadPlayer ", Integer.valueOf(i)));
            }
            iNLEPlayerLIZ.LLILLIZIL(new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: X.1IjG
                @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                public final void LIZIZ() {
                    Intrinsics.checkNotNullParameter(this, "this");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                public final void LJI() {
                    Intrinsics.checkNotNullParameter(this, "this");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                public final void onPlayEnd() {
                    Intrinsics.checkNotNullParameter(this, "this");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                public final void onPrepared() {
                    INLEMultiEditorInfoListener iNLEMultiEditorInfoListener2 = this.LIZ.LIZIZ;
                    if (iNLEMultiEditorInfoListener2 != null) {
                        iNLEMultiEditorInfoListener2.LJFF(i, iNLEPlayerLIZ);
                    }
                    iNLEPlayerLIZ.LLILZIL(this);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                public final void LIZ(int i2, long j) {
                    Intrinsics.checkNotNullParameter(this, "this");
                }
            });
            if (!iNLEPlayerLIZ.LLILL() && (iNLEMultiEditorInfoListener = this.LIZIZ) != null) {
                iNLEMultiEditorInfoListener.LJ(i, iNLEPlayerLIZ);
            }
            iNLEPlayerLIZ.preload();
            this.LJ.add(Integer.valueOf(i));
            this.LIZLLL.add(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJ(SurfaceView surfaceView, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = this.LIZ;
        if (iNLEMultiEditorDataSourceAdapter == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "should set adapater first");
                return;
            }
            return;
        }
        if (iNLEMultiEditorDataSourceAdapter.LIZIZ() <= 0) {
            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
            if (nLELoggerListener2 != null) {
                nLELoggerListener2.onLog(LogLevel.LEVEL_ERROR, "itemCount should larger than 0");
                return;
            }
            return;
        }
        NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
        if (nLELoggerListener3 != null) {
            LogLevel logLevel = LogLevel.LEVEL_INFO;
            if (surfaceView == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(surfaceView.hashCode());
            }
            nLELoggerListener3.onLog(logLevel, Intrinsics.stringPlus("NLEVEPublic2: startLoop surface: ", numValueOf));
        }
        LJIIJJI(iNLEMultiEditorDataSourceAdapter, surfaceView, surfaceViewFlag, textureView, textureViewFlag, this.LIZJ.get(), true, -1);
    }

    public final void LJIIL(INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter, int i, INLEPurePlayer iNLEPurePlayer, boolean z) {
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: stopPlayer ", Integer.valueOf(i)));
        }
        if (iNLEPurePlayer == null) {
            iNLEPurePlayer = iNLEMultiEditorDataSourceAdapter.LIZ(i);
        }
        iNLEPurePlayer.LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
        iNLEPurePlayer.LLILIL(NLESurfaceFlag.PREVIEW_EXTERNAL);
        iNLEPurePlayer.pause();
        INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener = this.LJII.get(Integer.valueOf(i));
        if (iNLEPurePlayerInfoListener != null) {
            iNLEPurePlayer.LLILZIL(iNLEPurePlayerInfoListener);
        }
        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = this.LIZIZ;
        if (iNLEMultiEditorInfoListener != null) {
            iNLEMultiEditorInfoListener.LIZIZ(i, iNLEPurePlayer, z);
        }
        this.LJFF.set(false);
    }

    public final void LJIILIIL(int i, SurfaceView surfaceView, boolean z, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = this.LIZ;
        if (iNLEMultiEditorDataSourceAdapter == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: should set adapater first");
                return;
            }
            return;
        }
        if (i >= 0 && i < iNLEMultiEditorDataSourceAdapter.LIZIZ()) {
            synchronized (this.LIZJ) {
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    nLELoggerListener2.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: switch to pos: ", Integer.valueOf(i)));
                }
                int i2 = this.LIZJ.get();
                if (this.LJFF.get()) {
                    LJIIL(iNLEMultiEditorDataSourceAdapter, i2, null, false);
                }
                LJIIJJI(iNLEMultiEditorDataSourceAdapter, surfaceView, surfaceViewFlag, textureView, textureViewFlag, i, z, i2);
            }
            return;
        }
        NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
        if (nLELoggerListener3 != null) {
            nLELoggerListener3.onLog(LogLevel.LEVEL_ERROR, Intrinsics.stringPlus("NLEVEPublic2: invalid pos: ", Integer.valueOf(i)));
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJIIIIZZ(int i, SurfaceView surfaceView, boolean z, Boolean bool, Function0<Unit> function0, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        LJIILIIL(i, surfaceView, z, surfaceViewFlag, textureView, textureViewFlag);
    }

    public final void LJIIJJI(final INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter, final SurfaceView surfaceView, final NLESurfaceFlag nLESurfaceFlag, final TextureView textureView, final NLESurfaceFlag nLESurfaceFlag2, final int i, final boolean z, final int i2) {
        Integer numValueOf;
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            LogLevel logLevel = LogLevel.LEVEL_DEBUG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEVEPublic: start player ");
            sb.append(i);
            sb.append(" autoPlay: ");
            sb.append(z);
            sb.append(", surface: ");
            if (surfaceView == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(surfaceView.hashCode());
            }
            sb.append(numValueOf);
            nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
        }
        ((DefaultNLEExecutor) LJIIIZ()).LIZ(new Function0<Unit>() { // from class: com.bytedance.ies.nle.mediapublic.DefaultNLEMultiEditorPlayer$startPlayer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
                INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter2;
                long j;
                Integer numValueOf2;
                DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer = this.this$0;
                INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter3 = iNLEMultiEditorDataSourceAdapter;
                SurfaceView surfaceView2 = surfaceView;
                NLESurfaceFlag nLESurfaceFlag3 = nLESurfaceFlag;
                TextureView textureView2 = textureView;
                NLESurfaceFlag nLESurfaceFlag4 = nLESurfaceFlag2;
                int i3 = i;
                boolean z2 = z;
                int i4 = i2;
                defaultNLEMultiEditorPlayer.getClass();
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    LogLevel logLevel2 = LogLevel.LEVEL_INFO;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NLEVEPublic: realStart player ");
                    sb2.append(i3);
                    sb2.append(" autoPlay: ");
                    sb2.append(z2);
                    sb2.append(", surface: ");
                    if (surfaceView2 == null) {
                        numValueOf2 = null;
                    } else {
                        numValueOf2 = Integer.valueOf(surfaceView2.hashCode());
                    }
                    sb2.append(numValueOf2);
                    nLELoggerListener2.onLog(logLevel2, StringBuilderCache.release(sb2));
                }
                INLEPlayer iNLEPlayerLIZ = iNLEMultiEditorDataSourceAdapter3.LIZ(i3);
                defaultNLEMultiEditorPlayer.LIZJ.set(i3);
                synchronized (defaultNLEMultiEditorPlayer.LIZJ) {
                    try {
                        INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener = defaultNLEMultiEditorPlayer.LJII.get(Integer.valueOf(i3));
                        if (iNLEPurePlayerInfoListener != null) {
                            iNLEPlayerLIZ.LLILZIL(iNLEPurePlayerInfoListener);
                            defaultNLEMultiEditorPlayer.LJII.remove(Integer.valueOf(i3));
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener2 = new INLEPurePlayer.INLEPurePlayerInfoListener(defaultNLEMultiEditorPlayer, i3, surfaceView2, iNLEMultiEditorDataSourceAdapter3, nLESurfaceFlag3, textureView2, nLESurfaceFlag4, z2) { // from class: com.bytedance.ies.nle.mediapublic.DefaultNLEMultiEditorPlayer$realStartPlayer$1$playerInfoListener$1
                            public final Lazy LIZ;
                            public final Function1<Function0<Unit>, Unit> LIZIZ;
                            public final /* synthetic */ DefaultNLEMultiEditorPlayer LIZLLL;
                            public final /* synthetic */ int LJ;
                            public final /* synthetic */ SurfaceView LJFF;
                            public final /* synthetic */ INLEMultiEditorDataSourceAdapter LJI;
                            public final /* synthetic */ NLESurfaceFlag LJII;
                            public final /* synthetic */ TextureView LJIIIIZZ;
                            public final /* synthetic */ NLESurfaceFlag LJIIIZ;
                            public final /* synthetic */ boolean LJIIJ;

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void LIZIZ() {
                                this.LIZIZ.invoke(new ALambdaS137S0201000_53(this.LIZLLL, this.LJ, this.LIZJ, 3));
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void onPrepared() {
                                this.LIZIZ.invoke(new ALambdaS137S0201000_53(this.LIZLLL, this.LJ, this.LIZJ, 4));
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void LJI() {
                                NLE nle2 = NLE.LIZ;
                                NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                                if (nLELoggerListener3 != null) {
                                    LogLevel logLevel3 = LogLevel.LEVEL_INFO;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("NLEVEPublic: ");
                                    sb3.append(this.LJ);
                                    sb3.append(" onFirstFrameRender");
                                    nLELoggerListener3.onLog(logLevel3, StringBuilderCache.release(sb3));
                                }
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void onPlayEnd() {
                                Integer numValueOf3;
                                final DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer2 = this.LIZLLL;
                                AtomicInteger atomicInteger = defaultNLEMultiEditorPlayer2.LIZJ;
                                final int i5 = this.LJ;
                                final SurfaceView surfaceView3 = this.LJFF;
                                final INLEPurePlayer iNLEPurePlayer = this.LIZJ;
                                final INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter4 = this.LJI;
                                final NLESurfaceFlag nLESurfaceFlag5 = this.LJII;
                                final TextureView textureView3 = this.LJIIIIZZ;
                                final NLESurfaceFlag nLESurfaceFlag6 = this.LJIIIZ;
                                final boolean z3 = this.LJIIJ;
                                synchronized (atomicInteger) {
                                    NLE nle2 = NLE.LIZ;
                                    NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                                    if (nLELoggerListener3 != null) {
                                        LogLevel logLevel3 = LogLevel.LEVEL_INFO;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("NLEVEPublic: ");
                                        sb3.append(i5);
                                        sb3.append(" play end, surface: ");
                                        if (surfaceView3 == null) {
                                            numValueOf3 = null;
                                        } else {
                                            numValueOf3 = Integer.valueOf(surfaceView3.hashCode());
                                        }
                                        sb3.append(numValueOf3);
                                        sb3.append("， loopMode: ");
                                        sb3.append(defaultNLEMultiEditorPlayer2.LJIIIIZZ);
                                        sb3.append(" ,asyncSeekTime:");
                                        sb3.append(false);
                                        sb3.append("asyncVECallBack: ");
                                        sb3.append(defaultNLEMultiEditorPlayer2.LJIIIZ);
                                        nLELoggerListener3.onLog(logLevel3, StringBuilderCache.release(sb3));
                                    }
                                    int i6 = C767500Twv.LIZ[defaultNLEMultiEditorPlayer2.LJIIIIZZ.ordinal()];
                                    if (i6 != 1) {
                                        if (i6 != 2) {
                                            if (i6 != 3) {
                                                if (i6 == 4) {
                                                    this.LIZIZ.invoke(AFLambdaS323S0000000_25.get$arr$(97));
                                                    INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = defaultNLEMultiEditorPlayer2.LIZIZ;
                                                    if (iNLEMultiEditorInfoListener != null) {
                                                        iNLEMultiEditorInfoListener.LIZIZ(i5, iNLEPurePlayer, true);
                                                    }
                                                } else {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            } else {
                                                this.LIZIZ.invoke(new Function0<Unit>() { // from class: com.bytedance.ies.nle.mediapublic.DefaultNLEMultiEditorPlayer$realStartPlayer$1$playerInfoListener$1$onPlayEnd$1$3
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
                                                        if (nLELoggerListener4 != null) {
                                                            nLELoggerListener4.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: loop all, go next player");
                                                        }
                                                        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter5 = defaultNLEMultiEditorPlayer2.LIZ;
                                                        if (iNLEMultiEditorDataSourceAdapter5 != null && iNLEMultiEditorDataSourceAdapter5.LIZIZ() == 1) {
                                                            iNLEPurePlayer.seekTime(0L);
                                                            iNLEPurePlayer.play();
                                                        } else {
                                                            iNLEPurePlayer.LLILZIL(this);
                                                            defaultNLEMultiEditorPlayer2.LJIIL(iNLEMultiEditorDataSourceAdapter4, i5, iNLEPurePlayer, true);
                                                            DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer3 = defaultNLEMultiEditorPlayer2;
                                                            INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter6 = iNLEMultiEditorDataSourceAdapter4;
                                                            int i7 = i5;
                                                            defaultNLEMultiEditorPlayer3.getClass();
                                                            int i8 = i7 + 1;
                                                            if (i8 >= iNLEMultiEditorDataSourceAdapter6.LIZIZ()) {
                                                                i8 = 0;
                                                            }
                                                            NLELoggerListener nLELoggerListener5 = NLE.LIZIZ;
                                                            if (nLELoggerListener5 != null) {
                                                                nLELoggerListener5.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("go next ", Integer.valueOf(i8)));
                                                            }
                                                            defaultNLEMultiEditorPlayer2.LJIIJJI(iNLEMultiEditorDataSourceAdapter4, surfaceView3, nLESurfaceFlag5, textureView3, nLESurfaceFlag6, i8, z3, i5);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                });
                                            }
                                        } else {
                                            NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
                                            if (nLELoggerListener4 != null) {
                                                nLELoggerListener4.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: loop single, asyncVECallBack: ", Boolean.valueOf(defaultNLEMultiEditorPlayer2.LJIIIZ)));
                                            }
                                            if (defaultNLEMultiEditorPlayer2.LJIIIZ) {
                                                ((DefaultNLEExecutor) defaultNLEMultiEditorPlayer2.LJIIIZ()).LIZ(new ALambdaS137S0201000_53(defaultNLEMultiEditorPlayer2, i5, iNLEPurePlayer, 1));
                                            } else {
                                                INLEMultiEditorInfoListener iNLEMultiEditorInfoListener2 = defaultNLEMultiEditorPlayer2.LIZIZ;
                                                if (iNLEMultiEditorInfoListener2 != null) {
                                                    iNLEMultiEditorInfoListener2.LIZIZ(i5, iNLEPurePlayer, true);
                                                }
                                                NLELoggerListener nLELoggerListener5 = NLE.LIZIZ;
                                                if (nLELoggerListener5 != null) {
                                                    nLELoggerListener5.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: loop single, reset player");
                                                }
                                                iNLEPurePlayer.seekTime(0L);
                                                iNLEPurePlayer.play();
                                                INLEMultiEditorInfoListener iNLEMultiEditorInfoListener3 = defaultNLEMultiEditorPlayer2.LIZIZ;
                                                if (iNLEMultiEditorInfoListener3 != null) {
                                                    iNLEMultiEditorInfoListener3.LIZLLL(i5, iNLEPurePlayer);
                                                }
                                            }
                                        }
                                    } else {
                                        this.LIZIZ.invoke(new Function0<Unit>() { // from class: com.bytedance.ies.nle.mediapublic.DefaultNLEMultiEditorPlayer$realStartPlayer$1$playerInfoListener$1$onPlayEnd$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                NLE nle3 = NLE.LIZ;
                                                NLELoggerListener nLELoggerListener6 = NLE.LIZIZ;
                                                if (nLELoggerListener6 != null) {
                                                    nLELoggerListener6.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: loop none, stop player");
                                                }
                                                iNLEPurePlayer.LLILZIL(this);
                                                defaultNLEMultiEditorPlayer2.LJIIL(iNLEMultiEditorDataSourceAdapter4, i5, iNLEPurePlayer, true);
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                }
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
                            public final void LIZ(int i5, long j2) {
                                long jLongValue = ((Number) this.LIZ.getValue()).longValue() - j2;
                                DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer2 = this.LIZLLL;
                                if (defaultNLEMultiEditorPlayer2.LJIIIIZZ == INLEMultiEditorPlayer.LoopMode.LOOP_ALL && jLongValue <= 1000000) {
                                    ((DefaultNLEExecutor) defaultNLEMultiEditorPlayer2.LJIIIZ()).LIZ(new ALambdaS137S0201000_53(this.LIZLLL, this.LJI, this.LJ, 2));
                                }
                            }

                            {
                                this.LIZLLL = defaultNLEMultiEditorPlayer;
                                this.LJ = i3;
                                this.LJFF = surfaceView2;
                                this.LJI = iNLEMultiEditorDataSourceAdapter3;
                                this.LJII = nLESurfaceFlag3;
                                this.LJIIIIZZ = textureView2;
                                this.LJIIIZ = nLESurfaceFlag4;
                                this.LJIIJ = z2;
                                this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this.LIZJ, 72));
                                this.LIZIZ = new ALambdaS936S0100000_52(defaultNLEMultiEditorPlayer, 85);
                            }
                        };
                        defaultNLEMultiEditorPlayer.LJII.put(Integer.valueOf(i3), iNLEPurePlayerInfoListener2);
                        iNLEPlayerLIZ.LLILLIZIL(iNLEPurePlayerInfoListener2);
                        if (surfaceView2 != null) {
                            iNLEPlayerLIZ.LLILII(surfaceView2, nLESurfaceFlag3);
                        }
                        if (textureView2 != null) {
                            iNLEPlayerLIZ.LLILLL(textureView2, nLESurfaceFlag4);
                        }
                        INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = defaultNLEMultiEditorPlayer.LIZIZ;
                        if (iNLEMultiEditorInfoListener != null) {
                            iNLEMultiEditorInfoListener.LJ(i3, iNLEPlayerLIZ);
                        }
                        iNLEPlayerLIZ.prepare();
                        iNLEPlayerLIZ.seekTime(0L);
                        if (!z2) {
                            iNLEPlayerLIZ.LLIL();
                        } else {
                            iNLEPlayerLIZ.play();
                            INLEMultiEditorInfoListener iNLEMultiEditorInfoListener2 = defaultNLEMultiEditorPlayer.LIZIZ;
                            if (iNLEMultiEditorInfoListener2 != null) {
                                iNLEMultiEditorInfoListener2.LIZLLL(i3, iNLEPlayerLIZ);
                            }
                        }
                        defaultNLEMultiEditorPlayer.LJFF.set(true);
                        defaultNLEMultiEditorPlayer.LIZLLL.add(Integer.valueOf(i3));
                        if (i4 != -1 && i4 != defaultNLEMultiEditorPlayer.LIZJ.get() && ((iNLEMultiEditorDataSourceAdapter2 = defaultNLEMultiEditorPlayer.LIZ) == null || iNLEMultiEditorDataSourceAdapter2.LIZIZ() != 1)) {
                            long duration = iNLEPlayerLIZ.getDuration();
                            if (duration >= 1000000) {
                                j = 500;
                            } else {
                                j = duration / Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                            }
                            InterfaceC2395541IjN interfaceC2395541IjNLJIIIZ = defaultNLEMultiEditorPlayer.LJIIIZ();
                            ALambdaS137S0201000_53 aLambdaS137S0201000_53 = new ALambdaS137S0201000_53(defaultNLEMultiEditorPlayer, iNLEMultiEditorDataSourceAdapter3, i4, 0);
                            DefaultNLEExecutor defaultNLEExecutor = (DefaultNLEExecutor) interfaceC2395541IjNLJIIIZ;
                            defaultNLEExecutor.getClass();
                            if (!((ScheduledExecutorService) defaultNLEExecutor.LIZJ.getValue()).isShutdown()) {
                                ((ScheduledExecutorService) defaultNLEExecutor.LIZJ.getValue()).schedule(new ARunnableS373S0100000_37(aLambdaS137S0201000_53, 8), j, TimeUnit.MILLISECONDS);
                            }
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            }
        });
    }
}
