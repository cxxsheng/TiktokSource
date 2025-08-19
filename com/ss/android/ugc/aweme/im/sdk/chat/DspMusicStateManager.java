package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C1363780lU5;
import X.C1715390udC;
import X.C2194581Ao1;
import X.C2195691Apo;
import X.C559630LqQ;
import X.C579910Mi2;
import X.InterfaceC1714880ucN;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.MusicPlayerControllerProvider;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspMusicStateManager implements InterfaceC1714880ucN {
    public static final Lazy<Boolean> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(315));
    public String LIZIZ;
    public C1363780lU5 LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(357));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(356));

    @Override // X.InterfaceC1714880ucN
    public final void onCreate() {
        MusicPlayerControllerProvider.LIZIZ().addMiniLunaPlayerTracker(this);
    }

    public final C2195691Apo LJFF() {
        return (C2195691Apo) this.LIZLLL.getValue();
    }

    public final DspMusicInstance LJI() {
        return (DspMusicInstance) this.LIZ.getValue();
    }

    public final void LJIIIIZZ() {
        Message message;
        C2195691Apo c2195691ApoLJFF = LJFF();
        if (c2195691ApoLJFF != null && (message = c2195691ApoLJFF.LIZ) != null) {
            EventBusWrapper.post(new C1715390udC(message, "DspUpdateEvent"));
        }
    }

    @Override // X.InterfaceC1714880ucN
    public final void onPause() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            this.LIZIZ = topActivity.getClass().getName();
        }
    }

    @Override // X.InterfaceC1714880ucN
    public final void onDestroy() {
        Object obj;
        try {
            DspMusicInstance dspMusicInstanceLJI = LJI();
            dspMusicInstanceLJI.LJIIJJI();
            dspMusicInstanceLJI.LJIIIIZZ();
            C1363780lU5 c1363780lU5 = this.LIZJ;
            if (c1363780lU5 != null) {
                dspMusicInstanceLJI.LJIIIZ(c1363780lU5);
            }
            Result.m1866constructorimpl(dspMusicInstanceLJI);
            obj = dspMusicInstanceLJI;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.dsp1", "relmu", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
        }
        MusicPlayerControllerProvider.LIZIZ().removeMiniLunaPlayerTracker(this);
    }

    @Override // X.InterfaceC1714880ucN
    public final void onResume() {
        Object objCreateFailure;
        if (!LJI().LIZLLL()) {
            return;
        }
        try {
            LJI().LJ();
            LJ();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.dsp1", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
        }
    }

    @Override // X.InterfaceC1714880ucN
    public final void onStop() {
        String name;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            name = topActivity.getClass().getName();
        } else {
            name = null;
        }
        if (!Intrinsics.areEqual(name, this.LIZIZ) && !C579910Mi2.LJFF(topActivity)) {
            LJI().LJIIJJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:9:0x0011, B:11:0x001f, B:13:0x0025, B:16:0x002c, B:18:0x003a, B:20:0x0044, B:21:0x0048, B:24:0x0055, B:23:0x004e), top: B:32:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r6 = this;
            r5 = 0
            X.1Apo r0 = r6.LJFF()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L5b
            com.bytedance.im.core.model.Message r1 = r0.LIZ     // Catch: java.lang.Throwable -> L5c
            if (r1 == 0) goto L5b
            boolean r0 = r1.isRecalled()     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L2c
            android.util.Pair r0 = X.C1736770vBg.LJIIL(r1)     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r0 = r0.first     // Catch: java.lang.Throwable -> L5c
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L5c
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L2c
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJIJL(r1)     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L2c
            boolean r0 = r1.isDeleted()     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L2c
            return
        L2c:
            java.lang.String r2 = X.C579910Mi2.LIZ(r1)     // Catch: java.lang.Throwable -> L5c
            r6.LJFF()     // Catch: java.lang.Throwable -> L5c
            r1 = 0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L4e
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r6.LJI()     // Catch: java.lang.Throwable -> L5c
            X.1Ao1 r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L48
            java.lang.String r1 = r0.getId()     // Catch: java.lang.Throwable -> L5c
        L48:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L55
        L4e:
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r6.LJI()     // Catch: java.lang.Throwable -> L5c
            r0.LJIIJJI()     // Catch: java.lang.Throwable -> L5c
        L55:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L5c
            goto L6f
        L5b:
            return
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.cha.dsp1"
            java.lang.String r2 = "chstomuwhrec15ordel"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L6f:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r1 == 0) goto L7d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            r0 = 14
            X.C559630LqQ.LJI(r1, r5, r5, r0)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager.LJ():void");
    }

    @Override // X.InterfaceC1714880ucN
    public final void LIZIZ(long j) {
        Message message;
        C2195691Apo c2195691ApoLJFF = LJFF();
        if (c2195691ApoLJFF == null || (message = c2195691ApoLJFF.LIZ) == null || j != message.getMsgId()) {
            return;
        }
        String strLIZ = C579910Mi2.LIZ(message);
        LJFF().getClass();
        String id = null;
        if (!Intrinsics.areEqual(strLIZ, (Object) null)) {
            C2194581Ao1 c2194581Ao1LIZIZ = LJI().LIZIZ();
            if (c2194581Ao1LIZIZ != null) {
                id = c2194581Ao1LIZIZ.getId();
            }
            if (!Intrinsics.areEqual(strLIZ, id)) {
                return;
            }
        }
        LJI().LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PlaybackState LJII(Message message) {
        Message message2;
        C2194581Ao1 current;
        InterfaceC2194661Ao9 interfaceC2194661Ao9;
        Intrinsics.checkNotNullParameter(message, "message");
        PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
        C2195691Apo c2195691ApoLJFF = LJFF();
        if (c2195691ApoLJFF != null && (message2 = c2195691ApoLJFF.LIZ) != null && message.getMsgId() == message2.getMsgId()) {
            try {
                String str = DspMusicInstance.LIZIZ;
                if (str == null) {
                    return playbackState;
                }
                ServiceCenter.LIZ.getClass();
                InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                if (interfaceC2194801AoN != null && (current = interfaceC2194801AoN.getCurrent()) != null && Intrinsics.areEqual(current.getId(), C579910Mi2.LIZ(message)) && (interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str)) != null) {
                    PlaybackState playbackStateLIZ = interfaceC2194661Ao9.LIZ();
                    if (playbackStateLIZ != null) {
                        return playbackStateLIZ;
                    }
                }
                return playbackState;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.dsp1", "gmuplsta1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null) {
                    playbackState = objCreateFailure;
                } else {
                    C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
                }
                return playbackState;
            }
        }
        return playbackState;
    }

    public final void LJIIIZ(Message message) {
        Message message2;
        C2195691Apo c2195691ApoLJFF = LJFF();
        if (c2195691ApoLJFF != null && (message2 = c2195691ApoLJFF.LIZ) != null && message != null && message.getMsgId() == message2.getMsgId()) {
            String strLIZ = C579910Mi2.LIZ(message2);
            LJFF();
            String id = null;
            if (!Intrinsics.areEqual(strLIZ, (Object) null)) {
                C2194581Ao1 c2194581Ao1LIZIZ = LJI().LIZIZ();
                if (c2194581Ao1LIZIZ != null) {
                    id = c2194581Ao1LIZIZ.getId();
                }
                if (!Intrinsics.areEqual(strLIZ, id)) {
                    return;
                }
            }
            LJI().LJII();
        }
    }

    public final void LJIIJ(Message message) {
        Message message2;
        C2195691Apo c2195691ApoLJFF = LJFF();
        if (c2195691ApoLJFF != null && (message2 = c2195691ApoLJFF.LIZ) != null && message != null && message.getMsgId() == message2.getMsgId()) {
            String strLIZ = C579910Mi2.LIZ(message2);
            LJFF();
            String id = null;
            if (!Intrinsics.areEqual(strLIZ, (Object) null)) {
                C2194581Ao1 c2194581Ao1LIZIZ = LJI().LIZIZ();
                if (c2194581Ao1LIZIZ != null) {
                    id = c2194581Ao1LIZIZ.getId();
                }
                if (!Intrinsics.areEqual(strLIZ, id)) {
                    return;
                }
            }
            LJI().LJIIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:3:0x0006, B:6:0x0011, B:8:0x0018, B:10:0x001c, B:12:0x0028, B:14:0x002e, B:15:0x0030, B:21:0x0040, B:23:0x004c, B:25:0x0059, B:27:0x0063, B:28:0x0067, B:31:0x0074, B:30:0x006d), top: B:39:0x0006 }] */
    @Override // X.InterfaceC1714880ucN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C785180UkL r10) {
        /*
            r9 = this;
            java.lang.String r0 = "dspMusicEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r5 = 0
            com.bytedance.im.core.model.Message r8 = r10.LIZ     // Catch: java.lang.Throwable -> L7b
            int r1 = r8.getMsgType()     // Catch: java.lang.Throwable -> L7b
            r0 = 87
            if (r1 == r0) goto L11
            return
        L11:
            X.1Apo r0 = r9.LJFF()     // Catch: java.lang.Throwable -> L7b
            r6 = 0
            if (r0 == 0) goto L3b
            com.bytedance.im.core.model.Message r7 = r0.LIZ     // Catch: java.lang.Throwable -> L7b
            if (r7 == 0) goto L30
            long r3 = r8.getMsgId()     // Catch: java.lang.Throwable -> L7b
            long r1 = r7.getMsgId()     // Catch: java.lang.Throwable -> L7b
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L30
            X.1Apo r0 = r9.LJFF()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L30
            r0.LIZ = r8     // Catch: java.lang.Throwable -> L7b
        L30:
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()     // Catch: java.lang.Throwable -> L7b
            boolean r0 = X.C579910Mi2.LJFF(r0)     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L3e
            goto L3d
        L3b:
            r7 = r6
            goto L30
        L3d:
            return
        L3e:
            if (r7 == 0) goto L7a
            long r3 = r7.getMsgId()     // Catch: java.lang.Throwable -> L7b
            long r1 = r8.getMsgId()     // Catch: java.lang.Throwable -> L7b
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L7a
            java.lang.String r1 = X.C579910Mi2.LIZ(r7)     // Catch: java.lang.Throwable -> L7b
            r9.LJFF()     // Catch: java.lang.Throwable -> L7b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)     // Catch: java.lang.Throwable -> L7b
            if (r0 != 0) goto L6d
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()     // Catch: java.lang.Throwable -> L7b
            X.1Ao1 r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L67
            java.lang.String r6 = r0.getId()     // Catch: java.lang.Throwable -> L7b
        L67:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L74
        L6d:
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()     // Catch: java.lang.Throwable -> L7b
            r0.LJIIJJI()     // Catch: java.lang.Throwable -> L7b
        L74:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7b
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7b
            goto L8e
        L7a:
            return
        L7b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.cha.dsp1"
            java.lang.String r2 = "stomuwhmsdelorrec15"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L8e:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r1 == 0) goto L9c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            r0 = 14
            X.C559630LqQ.LJI(r1, r5, r5, r0)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager.LIZLLL(X.0UkL):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0lU5] */
    @Override // X.InterfaceC1714880ucN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1714900ucP r10, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager r11) {
        /*
            r9 = this;
            java.lang.String r0 = "messageClickEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "messageCardRequestManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r7 = r10.LIZ
            com.bytedance.im.core.model.Message r6 = r10.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = X.C576640Mcl.LIZ(r6)
            int r5 = r0.getType()
            boolean r8 = r10.LIZJ
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()
            r0.LJFF()
        L29:
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()
            r0.LIZJ(r8)
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r1 = r9.LJI()
            X.0lU5 r0 = new X.0lU5
            r0.<init>()
            r9.LIZJ = r0
            r1.LIZ(r0)
            r11.LJII(r6)
            X.1Apo r0 = r9.LJFF()
            if (r0 == 0) goto L78
            com.bytedance.im.core.model.Message r0 = r0.LIZ
            if (r0 == 0) goto L78
            long r3 = r0.getMsgId()
            long r1 = r6.getMsgId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L6e
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()
            X.1Ao1 r0 = r0.LIZIZ()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getId()
        L65:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L6e
            goto L78
        L6c:
            r0 = 0
            goto L65
        L6e:
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()
            r0.LJIIJJI()
            r9.LJIIIIZZ()
        L78:
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()     // Catch: java.lang.Throwable -> L85
            r0.LJFF()     // Catch: java.lang.Throwable -> L85
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L85
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L85
            goto L98
        L85:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.cha.dsp1"
            java.lang.String r0 = "plmu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L98:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto La7
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            r1 = 14
            r0 = 0
            X.C559630LqQ.LJI(r2, r0, r0, r1)
        La7:
            com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance r0 = r9.LJI()
            r0.LJI(r5, r7, r8)
            if (r8 != 0) goto Lb8
            X.1Apo r0 = r9.LJFF()
            if (r0 == 0) goto Lb8
            r0.LIZ = r6
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager.LIZ(X.0ucP, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager):void");
    }

    @Override // X.InterfaceC1714880ucN
    public final boolean LIZJ(long j, DspMusicContent dspMusicContent) {
        Message message;
        C2194581Ao1 current;
        String musicId;
        PlaybackState playbackStateLIZ;
        PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
        if (!(dspMusicContent instanceof DspMusicContent) || (message = LJFF().LIZ) == null || j != message.getMsgId()) {
            return false;
        }
        try {
            String str = DspMusicInstance.LIZIZ;
            if (str == null) {
                return false;
            }
            ServiceCenter.LIZ.getClass();
            InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
            if (interfaceC2194801AoN != null) {
                current = interfaceC2194801AoN.getCurrent();
            } else {
                current = null;
            }
            if ((C579910Mi2.LIZLLL() && dspMusicContent.getType() != 0) || (!C579910Mi2.LIZLLL() && dspMusicContent.getType() == 0)) {
                musicId = dspMusicContent.getMusicId();
            } else {
                musicId = "";
            }
            if (current == null || !Intrinsics.areEqual(current.getId(), musicId)) {
                return false;
            }
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
            if (interfaceC2194661Ao9 != null && (playbackStateLIZ = interfaceC2194661Ao9.LIZ()) != null) {
                playbackState = playbackStateLIZ;
            }
            if (playbackState != PlaybackState.PLAYBACK_STATE_PLAYING) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.dsp1", "getMusicIsPlay", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
                objCreateFailure = Boolean.FALSE;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        }
    }
}
