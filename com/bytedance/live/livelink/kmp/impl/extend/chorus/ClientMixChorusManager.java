package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P1E;
import X.C0P1M;
import X.C0P2S;
import X.C0P33;
import X.C0P3F;
import X.C0P4R;
import X.C0P9S;
import X.C642490P1w;
import X.C642820P3d;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class ClientMixChorusManager implements C0P4R {
    public final ExtendContext LIZ;
    public final C0P2S LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final CompositeDisposable LJ;
    public CustomWorkThread LJFF;
    public long LJI;
    public long LJII;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZ() {
        C0P1M c0p1mLIZIZ;
        if (Intrinsics.areEqual(this.LIZIZ.LJIIIIZZ(), C642820P3d.LIZIZ) || (c0p1mLIZIZ = C642490P1w.LIZIZ(this)) == null || c0p1mLIZIZ.LIZJ()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        C0P9S.LIZJ("ClientMixChorusManager", "call stopChorus");
        C0P33 c0p33LIZJ = C642490P1w.LIZJ(this);
        boolean z = this.LIZLLL;
        AudioDeviceModule.AudioRenderSink audioRenderSink = c0p33LIZJ.LIZIZ;
        if (audioRenderSink != null) {
            audioRenderSink.release();
        }
        c0p33LIZJ.LIZIZ = null;
        C0P1E c0p1e = c0p33LIZJ.LIZ;
        if (c0p1e != null) {
            c0p1e.onInteractEvent(8, 0, new Object[0]);
            IAudioFilterManager audioFilterMgr = c0p1e.getAudioFilterMgr();
            if (audioFilterMgr != null) {
                audioFilterMgr.setChorusMode(false);
            }
            if (z) {
                AudioDeviceModule audioDeviceModuleLIZ = c0p1e.LIZ();
                if (audioDeviceModuleLIZ != null) {
                    audioDeviceModuleLIZ.enableRemoteAudio(true);
                }
                AudioDeviceModule audioDeviceModuleLIZ2 = c0p1e.LIZ();
                if (audioDeviceModuleLIZ2 != null) {
                    audioDeviceModuleLIZ2.enableLocalRecord(true);
                }
                IFilterManager videoFilterMgr = c0p1e.getVideoFilterMgr();
                if (videoFilterMgr != null) {
                    videoFilterMgr.setRenderSinkOnlyMixWithRTC(false);
                }
                IAudioFilterManager audioFilterMgr2 = c0p1e.getAudioFilterMgr();
                if (audioFilterMgr2 != null) {
                    audioFilterMgr2.setOnlyMixWithRTC(false);
                }
            }
        }
        this.LIZLLL = false;
        C642490P1w.LJIIL(this, this.LJFF);
        this.LJFF = null;
    }

    public final void LIZIZ() {
        CustomWorkThread customWorkThreadLIZLLL;
        C0P9S.LIZJ("ClientMixChorusManager", "startChorus");
        if (this.LIZJ) {
            C0P9S.LIZJ("ClientMixChorusManager", "chorus has call start");
            return;
        }
        C0P9S.LIZJ("ClientMixChorusManager", "call startChorus");
        if (!this.LIZLLL && LIZ()) {
            C0P3F c0p3f = LIZJ().LIZIZ;
            CustomWorkThread customWorkThread = null;
            if (c0p3f != null && (customWorkThreadLIZLLL = c0p3f.LIZLLL("ClientMixChorusManager_Mix")) != null) {
                ThreadMethodProxy.start(customWorkThreadLIZLLL.LIZ);
                customWorkThread = customWorkThreadLIZLLL;
            }
            this.LJFF = customWorkThread;
            this.LIZJ = true;
            this.LIZLLL = true;
            C0P33 c0p33LIZJ = C642490P1w.LIZJ(this);
            if (c0p33LIZJ == null) {
                return;
            }
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 550);
            C0P1E c0p1e = c0p33LIZJ.LIZ;
            if (c0p1e != null) {
                c0p1e.onInteractEvent(8, 1, new Object[0]);
                IAudioFilterManager audioFilterMgr = c0p1e.getAudioFilterMgr();
                if (audioFilterMgr != null) {
                    audioFilterMgr.setChorusMode(true);
                }
                AudioDeviceModule audioDeviceModuleLIZ = c0p1e.LIZ();
                if (audioDeviceModuleLIZ != null) {
                    audioDeviceModuleLIZ.enableLocalRecord(false);
                    audioDeviceModuleLIZ.enableRemoteAudio(false);
                    if (c0p33LIZJ.LIZIZ == null) {
                        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink = audioDeviceModuleLIZ.createRenderSink();
                        audioRenderSinkCreateRenderSink.setQuirks(2L);
                        audioRenderSinkCreateRenderSink.enableMix2Output(false);
                        try {
                            Pair pair = (Pair) aLambdaS846S0100000_15.invoke();
                            JSONObject jSONObject = (JSONObject) pair.getFirst();
                            if (((Boolean) pair.getSecond()).booleanValue()) {
                                audioRenderSinkCreateRenderSink.setExhaustMode(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.im.ext4.roomextend.LiveCoreExtend", "startChorus", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        c0p33LIZJ.LIZIZ = audioRenderSinkCreateRenderSink;
                    }
                }
                IFilterManager videoFilterMgr = c0p1e.getVideoFilterMgr();
                if (videoFilterMgr != null) {
                    videoFilterMgr.setRenderSinkOnlyMixWithRTC(true);
                }
                IAudioFilterManager audioFilterMgr2 = c0p1e.getAudioFilterMgr();
                if (audioFilterMgr2 != null) {
                    audioFilterMgr2.setOnlyMixWithRTC(true);
                }
            }
        }
    }

    public ClientMixChorusManager(ExtendContext extendContext, C0P2S chorusScope) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        Intrinsics.checkNotNullParameter(chorusScope, "chorusScope");
        this.LIZ = extendContext;
        this.LIZIZ = chorusScope;
        this.LJ = new CompositeDisposable();
    }
}
