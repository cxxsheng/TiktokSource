package com.ss.android.ugc.aweme.o.oplayer.client;

import X.AbstractC1685710trK;
import X.AbstractC1689480txP;
import X.C09DR;
import X.C0LZ8;
import X.C0Y56;
import X.C1685770trQ;
import X.C1689560txX;
import X.InterfaceC1684010toa;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1684290tp2;
import X.InterfaceC1685690trI;
import X.InterfaceC2291708rg;
import X.InterfaceC2316108vc;
import X.InterfaceC2334408yZ;
import X.InterfaceC909370ZfA;
import android.os.Bundle;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerProgressExperiments;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerResumeCheckExp;
import com.ss.android.ugc.aweme.o.oplayer.experiment.FeedSlidesVideoPreRenderExp;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DVideoClient implements InterfaceC1684230tow {
    public DClientConfig LIZ;
    public C0Y56 LIZIZ;
    public final List<InterfaceC1685690trI> LIZJ;
    public final C1689560txX LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    @Override // X.InterfaceC1684230tow
    public final DClientConfig LJJIII() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1684230tow
    public final C09DR getPlayer() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC2316108vc LIZ() {
        return (InterfaceC2316108vc) this.LJIIJ.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC1684120tol LIZJ() {
        return (InterfaceC1684120tol) this.LJI.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC2291708rg LIZLLL() {
        return (InterfaceC2291708rg) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC1684290tp2 LJFF() {
        return (InterfaceC1684290tp2) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final C0LZ8 LJI() {
        return (C0LZ8) this.LJIIJJI.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC1684010toa getCover() {
        return (InterfaceC1684010toa) this.LJFF.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC2334408yZ getGesture() {
        return (InterfaceC2334408yZ) this.LJII.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC909370ZfA getLive() {
        return (InterfaceC909370ZfA) this.LJ.getValue();
    }

    @Override // X.InterfaceC1684230tow
    public final void LJ() {
        this.LIZIZ = null;
        Iterator<InterfaceC1685690trI> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LJJLJLI();
        }
        this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1684230tow
    public final void release() {
        Iterator<InterfaceC1685690trI> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIZ();
        }
        this.LIZ.LIZJ();
    }

    public final void LJII(AbstractC1685710trK abstractC1685710trK) {
        C0Y56 c0y56 = this.LIZIZ;
        ((ArrayList) this.LIZJ).add(abstractC1685710trK);
    }

    @Override // X.InterfaceC1684230tow
    public final void LJIILL(C0Y56 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZIZ = model;
        Iterator<InterfaceC1685690trI> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LJIILL(model);
        }
    }

    @Override // X.InterfaceC1684230tow
    public final void LIZIZ(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        config.LIZIZ = String.valueOf(hashCode());
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new client_id = ");
        sb.append(config.LIZIZ);
        DPlayerLogger.LJIIIIZZ(config, "DVideoClient", "initClientByReuse", StringBuilderCache.release(sb), null, 48);
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1685690trI) it.next()).LLIIJLIL(config);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0trK, X.0txX] */
    public DVideoClient(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        config.LIZIZ = String.valueOf(hashCode());
        this.LIZJ = new ArrayList();
        C1685770trQ.LIZ(this.LIZ, C09DR.class);
        final DClientConfig dClientConfig = this.LIZ;
        ?? r1 = new AbstractC1689480txP(dClientConfig) { // from class: X.0txX

            /* renamed from: m, reason: collision with root package name */
            public final InterfaceC1689570txY f3649m;
            public C1689620txd n;
            public final C1689590txa o;

            @Override // X.InterfaceC1689570txY
            public final void LJJ() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIIIZZ(this.a, "DPlayAbility", "render", null, null, 56);
                this.f3649m.LJJ();
            }

            @Override // X.InterfaceC1689570txY
            public final void LJJI() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIIIZZ(this.a, "DPlayAbility", "initListener", null, null, 56);
                this.f3649m.LJJI();
            }

            @Override // X.InterfaceC1689570txY
            public final void LJLL() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "pauseWithPlayListener", null, null, 56);
                this.f3649m.LJLL();
            }

            @Override // X.InterfaceC1689570txY
            public final void LLF() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "releaseSimPlayer", null, null, 56);
                this.f3649m.LLF();
            }

            @Override // X.InterfaceC1689570txY
            public final void LLIZ() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "simPause", null, null, 56);
                this.f3649m.LLIZ();
            }

            @Override // X.InterfaceC1689570txY
            public final void mute() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIIIZZ(this.a, "DPlayAbility", "mute", null, null, 56);
                this.f3649m.mute();
            }

            @Override // X.InterfaceC1689570txY
            public final void pause() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "pause", null, null, 56);
                this.f3649m.pause();
            }

            @Override // X.InterfaceC1689570txY
            public final void releaseCurrentPlayerManually() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "releaseCurrentPlayerManually", null, null, 56);
                this.f3649m.releaseCurrentPlayerManually();
            }

            @Override // X.InterfaceC1689570txY
            public final void resume() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "resume", null, null, 56);
                this.f3649m.resume();
            }

            @Override // X.InterfaceC1689570txY
            public final void stop() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "stop", null, null, 56);
                this.f3649m.stop();
            }

            @Override // X.InterfaceC1689570txY
            public final void stopSamplePlayProgress() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIIIZZ(this.a, "DPlayAbility", "stopSamplePlayProgress", null, null, 56);
                this.f3649m.stopSamplePlayProgress();
            }

            @Override // X.InterfaceC1689570txY
            public final void unMute() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIIIZZ(this.a, "DPlayAbility", "unMute", null, null, 56);
                this.f3649m.unMute();
            }

            public final void LLJJI() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("needDefaultIntercept=");
                sb.append(this.a.LJIJJLI.LIZ);
                DPlayerLogger.LJII(dClientConfig2, "DPlayAbility", "initAbility", StringBuilderCache.release(sb), null, 48);
                DClientConfig dClientConfig3 = this.a;
                if (dClientConfig3.LJIJJLI.LIZ) {
                    C1689620txd c1689620txd = this.n;
                    if (c1689620txd == null) {
                        c1689620txd = new C1689620txd(dClientConfig3, this.i, this.f3649m, this.k, this.e);
                    }
                    this.n = c1689620txd;
                    DClientConfig dClientConfig4 = this.a;
                    Intrinsics.checkNotNullParameter(dClientConfig4, "<set-?>");
                    c1689620txd.a = dClientConfig4;
                    C1689680txj c1689680txj = this.g;
                    c1689680txj.getClass();
                    ((ArrayList) c1689680txj.k).add(c1689620txd);
                }
                C1689590txa c1689590txa = this.o;
                DClientConfig dClientConfig5 = this.a;
                c1689590txa.getClass();
                Intrinsics.checkNotNullParameter(dClientConfig5, "<set-?>");
                c1689590txa.c = dClientConfig5;
                this.f.LJLZ(this.o);
            }

            @Override // X.AbstractC1689480txP, X.AbstractC1685710trK, X.InterfaceC1685690trI
            public final void LLIIJLIL(DClientConfig config2) {
                Intrinsics.checkNotNullParameter(config2, "config");
                super.LLIIJLIL(config2);
                LLJJI();
            }

            @Override // X.InterfaceC1689570txY
            public final void LJJLJ(InterfaceC1685040tqF playData) {
                Intrinsics.checkNotNullParameter(playData, "playData");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIJ(this.a, "DPlayAbility", "play", "DIPlayData", playData.getId(), 32);
                this.f3649m.LJJLJ(playData);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJLLL(Bundle bundle) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIIIZZ(this.a, "DPlayAbility", "configGaussianParam", null, null, 56);
                this.f3649m.LJLLL(bundle);
            }

            @Override // X.InterfaceC1689570txY
            public final void LIZIZ(int i) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interval = ");
                sb.append(i);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "startSamplePlayProgress", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LIZIZ(i);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJIIJ(Surface surface) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("surface = ");
                sb.append(surface);
                DPlayerLogger.LJIIJ(dClientConfig2, "DPlayAbility", "setSurfaceDirectly", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LJIIJ(surface);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJIIZILJ(ManualResolution resolution) {
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resolution = ");
                sb.append(resolution);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "setManualResolution", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LJIIZILJ(resolution);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJIJJLI(boolean z) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("require=");
                sb.append(z);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "setRequireSurface", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LJIJJLI(z);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJIL(IResolution resolution) {
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resolution = ");
                sb.append(resolution);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "setResolution", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LJIL(resolution);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJJJJZI(InterfaceC1685040tqF playData) {
                Intrinsics.checkNotNullParameter(playData, "playData");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DIPlayData, aid = ");
                sb.append(playData.getId());
                DPlayerLogger.LJIIJ(dClientConfig2, "DPlayAbility", "preRender", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LJJJJZI(playData);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJJZ(PlayRequest playRequest) {
                String sourceId;
                Intrinsics.checkNotNullParameter(playRequest, "playRequest");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                SimVideo simVideo = playRequest.LIZJ;
                if (simVideo != null) {
                    sourceId = simVideo.getSourceId();
                } else {
                    sourceId = null;
                }
                DPlayerLogger.LJIIJ(dClientConfig2, "DPlayAbility", "play", "PlayRequest", sourceId, 32);
                this.f3649m.LJJZ(playRequest);
            }

            @Override // X.InterfaceC1689570txY
            public final <T> T execCommand(PlayerCommand<T> playerCommand) {
                String strLIZIZ;
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("command=");
                if (playerCommand != null) {
                    strLIZIZ = C878700YSj.LIZIZ(playerCommand.getClass());
                } else {
                    strLIZIZ = null;
                }
                sb.append(strLIZIZ);
                DPlayerLogger.LJII(dClientConfig2, "DPlayAbility", "execCommand", StringBuilderCache.release(sb), null, 48);
                T t2 = (T) this.f3649m.execCommand(playerCommand);
                if (t2 == null) {
                    if (playerCommand == null) {
                        return null;
                    }
                    return (T) playerCommand.LIZ();
                }
                return t2;
            }

            @Override // X.InterfaceC1689570txY
            public final void resume(String str) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("source = ");
                sb.append(str);
                DPlayerLogger.LJIIJ(dClientConfig2, "DPlayAbility", "resume", StringBuilderCache.release(sb), null, 48);
                this.f3649m.resume(str);
            }

            @Override // X.InterfaceC1689570txY
            public final void seek(float f) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("position = ");
                sb.append(f);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "seek", StringBuilderCache.release(sb), null, 48);
                this.f3649m.seek(f);
            }

            @Override // X.InterfaceC1689570txY
            public final void setLoop(boolean z) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loop=");
                sb.append(z);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "setLoop", StringBuilderCache.release(sb), null, 48);
                this.f3649m.setLoop(z);
            }

            @Override // X.InterfaceC1689570txY
            public final void setRadioModeEnable(boolean z) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enable=");
                sb.append(z);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "setRadioModeEnable", StringBuilderCache.release(sb), null, 48);
                this.f3649m.setRadioModeEnable(z);
            }

            @Override // X.InterfaceC1689570txY
            public final void setSpeed(float f) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("speed=");
                sb.append(f);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "setSpeed", StringBuilderCache.release(sb), null, 48);
                this.f3649m.setSpeed(f);
            }

            @Override // X.InterfaceC1689570txY
            public final void setSurface(Surface surface) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("surface = ");
                sb.append(surface);
                DPlayerLogger.LJIIJ(dClientConfig2, "DPlayAbility", "setSurface", StringBuilderCache.release(sb), null, 48);
                this.f3649m.setSurface(surface);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                List<C1689530txU> list;
                Object next;
                Object objNewInstance;
                Object obj;
                Constructor<?> constructor;
                super(dClientConfig);
                Intrinsics.checkNotNullParameter(dClientConfig, "clientConfig");
                C1689520txT c1689520txT = dClientConfig.LJIJJ;
                Object obj2 = null;
                if (c1689520txT != null && (list = c1689520txT.LIZIZ) != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Class<?> cls = ((C1689530txU) next).LIZ;
                            if (cls != null && InterfaceC1689570txY.class.isAssignableFrom(cls)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1689530txU c1689530txU = (C1689530txU) next;
                    if (c1689530txU != null) {
                        Function1<? super DClientConfig, ? extends InterfaceC1685720trL> function1 = c1689530txU.LIZIZ;
                        if (function1 != null) {
                            obj = (InterfaceC1685720trL) function1.invoke(dClientConfig);
                            if (obj instanceof InterfaceC1685720trL) {
                                obj2 = obj;
                            }
                        } else {
                            try {
                                Class<?> cls2 = c1689530txU.LIZ;
                                if (cls2 != null && (constructor = cls2.getConstructor(DClientConfig.class)) != null) {
                                    objNewInstance = constructor.newInstance(dClientConfig);
                                } else {
                                    objNewInstance = null;
                                }
                                if (objNewInstance instanceof InterfaceC1685720trL) {
                                    obj = (InterfaceC1685720trL) objNewInstance;
                                    obj2 = obj;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.opl.uti.opl1", "finpro8bcla", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
                InterfaceC1689570txY interfaceC1689570txY = (InterfaceC1689570txY) obj2;
                interfaceC1689570txY = interfaceC1689570txY == null ? new C1689650txg(dClientConfig) { // from class: X.0txh
                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void LLIZ() {
                        LJJL().LLIIL(DPlayerState.STATE_PAUSED);
                        LJJJLZIJ().pause();
                    }

                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void stop() {
                        if (LJJJJIZL().LLILZIL()) {
                            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                            DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "stop", "interceptStop", null, 48);
                        } else {
                            LJJJLZIJ().stop();
                        }
                    }

                    public final void LJJLIIIJILLIZJL() {
                        InterfaceC1685040tqF interfaceC1685040tqF;
                        C1689600txb c1689600txbLJJLIIIJ = LJJLIIIJ();
                        if (c1689600txbLJJLIIIJ != null && (interfaceC1685040tqF = c1689600txbLJJLIIIJ.p) != null) {
                            LJJJLZIJ().setSpeed(interfaceC1685040tqF.getSpeed());
                            if (interfaceC1685040tqF.isMute()) {
                                LJJJLZIJ().getConfigSetter().mute();
                            } else {
                                LJJJLZIJ().getConfigSetter().unmute();
                            }
                            LJJLIL(interfaceC1685040tqF.getLoop(), TuplesKt.to(Long.valueOf(interfaceC1685040tqF.LJFF()), Long.valueOf(interfaceC1685040tqF.LJJJJLL())));
                        }
                    }

                    public final void LJJLIIIJJI() {
                        Boolean boolValueOf;
                        Surface surface;
                        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                        DClientConfig dClientConfig2 = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("surfaceValid = ");
                        Surface surface2 = LJJLIIIJ().o;
                        Surface surface3 = null;
                        if (surface2 != null) {
                            boolValueOf = Boolean.valueOf(surface2.isValid());
                        } else {
                            boolValueOf = null;
                        }
                        sb.append(boolValueOf);
                        DPlayerLogger.LJIIIIZZ(dClientConfig2, "DOperateSimPlayerProvider", "initSurface", StringBuilderCache.release(sb), null, 48);
                        C1689600txb c1689600txbLJJLIIIJ = LJJLIIIJ();
                        if (c1689600txbLJJLIIIJ != null && (surface = c1689600txbLJJLIIIJ.o) != null && surface.isValid()) {
                            ISimPlayer iSimPlayerLJJJLZIJ = LJJJLZIJ();
                            C1689600txb c1689600txbLJJLIIIJ2 = LJJLIIIJ();
                            if (c1689600txbLJJLIIIJ2 != null) {
                                surface3 = c1689600txbLJJLIIIJ2.o;
                            }
                            iSimPlayerLJJJLZIJ.setSurface(surface3);
                        }
                    }

                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void pause() {
                        InterfaceC1685040tqF interfaceC1685040tqF;
                        ISimPlayer.IVideoInfoProvider videoInfoProvider;
                        if (LJJJJIZL().LJIILLIIL()) {
                            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                            DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "pause", "interceptPause", null, 48);
                            return;
                        }
                        LJJJLZIJ().pause();
                        if (!((Boolean) DPlayerProgressExperiments.LIZ.getValue()).booleanValue() && (videoInfoProvider = LJJJLZIJ().getVideoInfoProvider()) != null) {
                            videoInfoProvider.stopSamplePlayProgress();
                        }
                        C1689600txb c1689600txbLJJLIIIJ = LJJLIIIJ();
                        if (c1689600txbLJJLIIIJ != null && (interfaceC1685040tqF = c1689600txbLJJLIIIJ.p) != null) {
                            interfaceC1685040tqF.LJJJJL((int) LJJJLIIL().getCurrentPosition());
                            interfaceC1685040tqF.setMute(LJJJLIIL().isMute());
                            interfaceC1685040tqF.setSpeed(LJJJLIIL().getSpeed());
                            interfaceC1685040tqF.setLoop(LJJJLIIL().isLoop());
                        }
                        DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                        DPlayerLogger.LJIIIIZZ(this.a, "DOperateSimPlayerProvider", "recordPlayStatus", "recordPlayStatus", null, 48);
                    }

                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void resume() {
                        boolean z;
                        Boolean boolValueOf;
                        InterfaceC1685040tqF interfaceC1685040tqF;
                        if (LJJJJIZL().LJIIL()) {
                            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                            DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "resume", "interceptResume", null, 48);
                            return;
                        }
                        LJJI();
                        LJJLIIIJJI();
                        C1689600txb c1689600txbLJJLIIIJ = LJJLIIIJ();
                        if (c1689600txbLJJLIIIJ != null && (interfaceC1685040tqF = c1689600txbLJJLIIIJ.p) != null && !Intrinsics.areEqual(interfaceC1685040tqF.getId(), LJJJLIIL().LJZI())) {
                            DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                            DClientConfig dClientConfig2 = this.a;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("id=");
                            sb.append(interfaceC1685040tqF.getId());
                            sb.append(", current=");
                            sb.append(LJJJLIIL().LJZI());
                            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DOperateSimPlayerProvider", "checkPlay", StringBuilderCache.release(sb), null, 48);
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            InterfaceC1685040tqF interfaceC1685040tqF2 = LJJLIIIJ().p;
                            if (interfaceC1685040tqF2 == null) {
                                return;
                            }
                            DPlayerLogger dPlayerLogger3 = DPlayerLogger.LIZ;
                            DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "resume", "real prepare", null, 48);
                            LJJJLZIJ().prepare(((C20106213ez) interfaceC1685040tqF2).LJJLIIIIJ(true));
                            LJJL().LLIIL(DPlayerState.STATE_PREPARE);
                        } else {
                            DPlayerLogger dPlayerLogger4 = DPlayerLogger.LIZ;
                            DClientConfig dClientConfig3 = this.a;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("real resume, config = ");
                            InterfaceC1685040tqF interfaceC1685040tqF3 = LJJLIIIJ().p;
                            if (interfaceC1685040tqF3 != null) {
                                boolValueOf = Boolean.valueOf(interfaceC1685040tqF3.LIZ());
                            } else {
                                boolValueOf = null;
                            }
                            sb2.append(boolValueOf);
                            DPlayerLogger.LJIIJ(dClientConfig3, "DOperateSimPlayerProvider", "resume", StringBuilderCache.release(sb2), null, 48);
                            InterfaceC1685040tqF interfaceC1685040tqF4 = LJJLIIIJ().p;
                            if (interfaceC1685040tqF4 != null && interfaceC1685040tqF4.LIZ()) {
                                LJJLIIIJILLIZJL();
                            }
                            LJJJLZIJ().resume();
                            InterfaceC1689630txe interfaceC1689630txeLJJL = LJJL();
                            if (interfaceC1689630txeLJJL != null) {
                                interfaceC1689630txeLJJL.LLIIL(DPlayerState.STATE_PLAYING);
                            }
                        }
                        LJJJLZIJ().configGaussianParams(null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dClientConfig);
                        Intrinsics.checkNotNullParameter(dClientConfig, "clientConfig");
                    }

                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void LJIL(IResolution resolution) {
                        Intrinsics.checkNotNullParameter(resolution, "resolution");
                        boolean zIsPlaying = LJJJLZIJ().getPlayState().isPlaying();
                        if (LJJJLZIJ().getVideoInfoProvider().getCurrentResolution() == resolution) {
                            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                            DClientConfig dClientConfig2 = this.a;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("return resolution = ");
                            sb.append(resolution);
                            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DOperateSimPlayerProvider", "setResolution", StringBuilderCache.release(sb), null, 48);
                            return;
                        }
                        LJJJLZIJ().getConfigSetter().configResolution(resolution);
                        if (zIsPlaying) {
                            DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                            DClientConfig dClientConfig3 = this.a;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("needResume = ");
                            sb2.append(zIsPlaying);
                            DPlayerLogger.LJIIIIZZ(dClientConfig3, "DOperateSimPlayerProvider", "setResolution", StringBuilderCache.release(sb2), null, 48);
                            LJJJLZIJ().resume();
                        }
                    }

                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void LJJJJZI(InterfaceC1685040tqF playData) {
                        Surface surface;
                        Intrinsics.checkNotNullParameter(playData, "playData");
                        if (FeedSlidesVideoPreRenderExp.LIZ()) {
                            super.LJJJJZI(playData);
                            return;
                        }
                        Surface surface2 = LJJLIIIJ().o;
                        if (surface2 != null && surface2.isValid()) {
                            this.a.LJIIJ.LJII = playData.getId();
                            this.a.LJIIJ.LJIIIIZZ = playData.LIZIZ();
                            ISimPlayer iSimPlayerLJJJLZIJ = LJJJLZIJ();
                            InterfaceC20106313f0 interfaceC20106313f0LJJLIIIIJ = ((C20106213ez) playData).LJJLIIIIJ(true);
                            C1689600txb c1689600txbLJJLIIIJ = LJJLIIIJ();
                            if (c1689600txbLJJLIIIJ != null) {
                                surface = c1689600txbLJJLIIIJ.o;
                            } else {
                                surface = null;
                            }
                            interfaceC20106313f0LJJLIIIIJ.setSurface(surface);
                            interfaceC20106313f0LJJLIIIIJ.LJJIJ(LJJJLL().LJLIIL());
                            iSimPlayerLJJJLZIJ.prepareNext(interfaceC20106313f0LJJLIIIIJ);
                            return;
                        }
                        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                        DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "preRender", "curSurface not valid", null, 48);
                    }

                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void seek(float f) {
                        InterfaceC1685040tqF interfaceC1685040tqF;
                        if (LJJJJIZL().LLILZLL(f)) {
                            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                            DPlayerLogger.LJIIIIZZ(this.a, "DOperateSimPlayerProvider", "seek", "interceptSeek", null, 48);
                            return;
                        }
                        C1689600txb c1689600txbLJJLIIIJ = LJJLIIIJ();
                        if (c1689600txbLJJLIIIJ != null) {
                            interfaceC1685040tqF = c1689600txbLJJLIIIJ.p;
                        } else {
                            interfaceC1685040tqF = null;
                        }
                        if (interfaceC1685040tqF != null && interfaceC1685040tqF.LJJIII() && LJJJLZIJ().getVideoInfoProvider().getCurrentPosition() > 0 && LJJJLZIJ().getVideoInfoProvider().getCurrentPosition() == LJJJLZIJ().getVideoInfoProvider().getDuration() && LJJJLZIJ().getPlayState().getState() == 5) {
                            InterfaceC1689630txe interfaceC1689630txeLJJL = LJJL();
                            int duration = 0;
                            if (interfaceC1689630txeLJJL != null && interfaceC1689630txeLJJL.isPaused() && !AppMonitor.INSTANCE.isAppBackground()) {
                                DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                                DPlayerLogger.LJIIIIZZ(this.a, "DOperateSimPlayerProvider", "seek", "seek to play", null, 48);
                                interfaceC1685040tqF.LJJIIZ(true);
                                interfaceC1685040tqF.LJIILJJIL(false);
                                float f2 = f / 100;
                                SimVideo video = interfaceC1685040tqF.getVideo();
                                if (video != null) {
                                    duration = video.getDuration();
                                }
                                interfaceC1685040tqF.LJJJJL((int) (f2 * duration));
                                LJJLJ(interfaceC1685040tqF);
                                return;
                            }
                        }
                        C1689600txb c1689600txbLJJLIIIJ2 = LJJLIIIJ();
                        if (c1689600txbLJJLIIIJ2 != null) {
                            c1689600txbLJJLIIIJ2.f3650m = true;
                            QmiHandler.removeCallbacks2(c1689600txbLJJLIIIJ2.r, c1689600txbLJJLIIIJ2.s);
                            c1689600txbLJJLIIIJ2.r.postDelayed(c1689600txbLJJLIIIJ2.s, PageSessionHandleDelay.DEFAULT);
                        }
                        LJJJLZIJ().seek(f);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void setSurface(android.view.Surface r9) {
                        /*
                            r8 = this;
                            X.0txk r0 = r8.LJJJJIZL()
                            boolean r0 = r0.LLILII(r9)
                            if (r0 == 0) goto L1b
                            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger r0 = com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ
                            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r8.a
                            java.lang.String r1 = "DOperateSimPlayerProvider"
                            java.lang.String r2 = "setSurface"
                            java.lang.String r3 = "interceptSetSurface"
                            r4 = 0
                            r5 = 48
                            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LJIIJ(r0, r1, r2, r3, r4, r5)
                            return
                        L1b:
                            X.0txb r0 = r8.LJJLIIIJ()
                            if (r0 == 0) goto L23
                            r0.o = r9
                        L23:
                            X.0txb r0 = r8.LJJLIIIJ()
                            r3 = 1
                            r1 = 0
                            if (r0 == 0) goto Lcb
                            android.view.Surface r0 = r0.o
                            if (r0 == 0) goto Lcb
                            boolean r0 = r0.isValid()
                            if (r0 != r3) goto Lcb
                            X.0txi r0 = r8.LJJJLIIL()
                            java.lang.String r2 = r0.LJZI()
                            X.0txb r0 = r8.LJJLIIIJ()
                            r4 = 0
                            if (r0 == 0) goto Lc9
                            X.0tqF r0 = r0.p
                            if (r0 == 0) goto Lc9
                            java.lang.String r0 = r0.getId()
                        L4c:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                            if (r0 != 0) goto L80
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerSetSurfacePlayRequestExp.LIZ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 == 0) goto Lcb
                            X.0txi r0 = r8.LJJJLIIL()
                            java.lang.String r2 = r0.LJZI()
                            X.0txb r0 = r8.LJJLIIIJ()
                            if (r0 == 0) goto L7a
                            com.ss.android.ugc.aweme.video.PlayRequest r0 = r0.q
                            if (r0 == 0) goto L7a
                            com.ss.android.ugc.playerkit.simapicommon.model.SimVideo r0 = r0.LIZJ
                            if (r0 == 0) goto L7a
                            java.lang.String r4 = r0.getSourceId()
                        L7a:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                            if (r0 == 0) goto Lcb
                        L80:
                            X.0txi r0 = r8.LJJJLIIL()
                            boolean r0 = r0.LJJLIIIIJ()
                            if (r0 == 0) goto Lcb
                            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r8.LJJJLZIJ()
                            r0.setSurface(r9, r3)
                            X.0txb r0 = r8.LJJLIIIJ()
                            if (r0 == 0) goto Lc8
                            boolean r0 = r0.l
                            if (r0 != r3) goto Lc8
                            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger r0 = com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ
                            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r2 = r8.a
                            java.lang.String r3 = "DOperateSimPlayerProvider"
                            java.lang.String r4 = "setSurface"
                            java.lang.String r5 = "delayPause"
                            r6 = 0
                            r7 = 48
                            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LJIIIIZZ(r2, r3, r4, r5, r6, r7)
                            X.0txb r0 = r8.LJJLIIIJ()
                            if (r0 == 0) goto Lb6
                            r0.l = r1
                        Lb6:
                            X.0txe r1 = r8.LJJL()
                            if (r1 == 0) goto Lc1
                            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PAUSED
                            r1.LLIIL(r0)
                        Lc1:
                            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r8.LJJJLZIJ()
                            r0.pause()
                        Lc8:
                            return
                        Lc9:
                            r0 = r4
                            goto L4c
                        Lcb:
                            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger r0 = com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ
                            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r8.a
                            java.lang.String r1 = "DOperateSimPlayerProvider"
                            java.lang.String r2 = "setSurface"
                            java.lang.String r3 = "no set surface"
                            r4 = 0
                            r5 = 48
                            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LJIIJ(r0, r1, r2, r3, r4, r5)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1689660txh.setSurface(android.view.Surface):void");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r5v0 */
                    /* JADX WARN: Type inference failed for: r5v1, types: [android.os.Bundle, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r5v3 */
                    @Override // X.C1689650txg, X.InterfaceC1689570txY
                    public final void LJJLJ(InterfaceC1685040tqF playData) {
                        ?? r5;
                        int i;
                        int iLJIILIIL;
                        Intrinsics.checkNotNullParameter(playData, "playData");
                        C20106213ez c20106213ez = (C20106213ez) playData;
                        if (LJJJJIZL().LLIIIZ(c20106213ez)) {
                            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                            DClientConfig dClientConfig2 = this.a;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("interceptPlay, ");
                            sb.append(c20106213ez.LIZJ);
                            DPlayerLogger.LJIIJ(dClientConfig2, "DOperateSimPlayerProvider", "playInternal", StringBuilderCache.release(sb), null, 48);
                            return;
                        }
                        C1682790tmc c1682790tmc = this.a.LJIIJ;
                        c1682790tmc.LJII = c20106213ez.LIZJ;
                        c1682790tmc.LJIIIIZZ = c20106213ez.LIZIZ();
                        LJJI();
                        LJJLIIIJJI();
                        LJJLIIIJ().p = c20106213ez;
                        if (c20106213ez.LJFF) {
                            if (!Intrinsics.areEqual(c20106213ez.LIZJ, LJJJLIIL().LJZI())) {
                                DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                                DClientConfig dClientConfig3 = this.a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("id=");
                                sb2.append(c20106213ez.LIZJ);
                                sb2.append(", current=");
                                sb2.append(LJJJLIIL().LJZI());
                                DPlayerLogger.LJIIIIZZ(dClientConfig3, "DOperateSimPlayerProvider", "checkResume", StringBuilderCache.release(sb2), null, 48);
                            } else if (!DPlayerResumeCheckExp.LIZ() || ((iLJIILIIL = ((InterfaceC20120713hK) this.j.getValue()).LJIILIIL()) != 0 && iLJIILIIL != 7)) {
                                DPlayerLogger dPlayerLogger3 = DPlayerLogger.LIZ;
                                DPlayerLogger.LJII(this.a, "DOperateSimPlayerProvider", "checkResume", "enableResumeWhenPlay", null, 48);
                                DPlayerLogger dPlayerLogger4 = DPlayerLogger.LIZ;
                                r5 = 0;
                                i = 48;
                                DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "playInternal", "real resume", null, 48);
                                LJJLIIIJILLIZJL();
                                LJJJLZIJ().resume();
                                LJJL().LLIIL(DPlayerState.STATE_PLAYING);
                            } else {
                                DPlayerLogger dPlayerLogger5 = DPlayerLogger.LIZ;
                                DClientConfig dClientConfig4 = this.a;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("state error ");
                                sb3.append(iLJIILIIL);
                                DPlayerLogger.LJIIIIZZ(dClientConfig4, "DOperateSimPlayerProvider", "checkResume", StringBuilderCache.release(sb3), null, 48);
                            }
                            DPlayerLogger dPlayerLogger6 = DPlayerLogger.LIZ;
                            r5 = 0;
                            i = 48;
                            DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "playInternal", "real prepare", null, 48);
                            LJJJLZIJ().prepare(c20106213ez.LJJLIIIIJ(true));
                            LJJL().LLIIL(DPlayerState.STATE_PREPARE);
                        } else {
                            DPlayerLogger dPlayerLogger62 = DPlayerLogger.LIZ;
                            r5 = 0;
                            i = 48;
                            DPlayerLogger.LJIIJ(this.a, "DOperateSimPlayerProvider", "playInternal", "real prepare", null, 48);
                            LJJJLZIJ().prepare(c20106213ez.LJJLIIIIJ(true));
                            LJJL().LLIIL(DPlayerState.STATE_PREPARE);
                        }
                        LJJJLZIJ().configGaussianParams(r5);
                        if (!c20106213ez.LJI || c20106213ez.isMute()) {
                            return;
                        }
                        LJJJLZIJ().getConfigSetter().mute();
                        LJJLIIIJ().k = true;
                        DPlayerLogger.LJIIIIZZ(this.a, "DOperateSimPlayerProvider", "playInternal", "enablePauseWhenPlay, mute", r5, i);
                    }
                } : interfaceC1689570txY;
                LLJILLL(interfaceC1689570txY);
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("findProvider = ");
                sb.append(interfaceC1689570txY.getClass().getSimpleName());
                DPlayerLogger.LJII(dClientConfig, "DPlayAbility", "initInnerProvider", StringBuilderCache.release(sb), null, 48);
                this.f3649m = interfaceC1689570txY;
                this.o = new C1689590txa(interfaceC1689570txY, this.k, dClientConfig);
                LLJJI();
            }

            @Override // X.InterfaceC1689570txY
            public final void LJIIJJI(float f, float f2) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("l=");
                sb.append(f);
                sb.append(" r=");
                sb.append(f2);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "changeVolume", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LJIIJJI(f, f2);
            }

            @Override // X.InterfaceC1689570txY
            public final void LJJLIL(boolean z, Pair<Long, Long> pair) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loop=");
                sb.append(z);
                sb.append(",range=");
                sb.append(pair);
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayAbility", "setLoopRange", StringBuilderCache.release(sb), null, 48);
                this.f3649m.LJJLIL(z, pair);
            }
        };
        LJII(r1);
        this.LIZLLL = r1;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 701));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 698));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 703));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 700));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 699));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 702));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 704));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 705));
    }
}
