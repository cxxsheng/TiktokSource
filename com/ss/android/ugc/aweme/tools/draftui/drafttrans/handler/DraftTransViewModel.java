package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C0MDT;
import X.C0TOX;
import X.C1382390ly6;
import X.C1382410ly8;
import X.C1382450lyC;
import X.C1382470lyE;
import X.C1382480lyF;
import X.C1382510lyI;
import X.C1DRD;
import X.C421540GYb;
import X.C693630R2o;
import X.C755520Tdb;
import X.C765970TuS;
import X.C960860b0D;
import X.InterfaceC1382460lyD;
import X.InterfaceC1382700lyb;
import Y.ACListenerS552S0100000_28;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediFloatEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.ugc.aweme.creative.PublishModel;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes24.dex */
public final class DraftTransViewModel extends BaseJediViewModel<DraftTransState> {
    public final CopyOnWriteArrayList<AwemeDraft> A;
    public final CopyOnWriteArrayList<C1382510lyI> B;
    public final CopyOnWriteArrayList<AwemeDraft> C;
    public final CopyOnWriteArrayList<String> D;
    public DraftTransQrCodeContent E;
    public DraftReceiverTransDataHandler F;
    public volatile DraftDuplicateStatus G;
    public final CopyOnWriteArrayList<C421540GYb> H;
    public volatile Channel<Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public long f13106J;
    public int K;
    public long L;
    public int M;
    public volatile boolean N;
    public final CoroutineScope a = C0MDT.LIZ();
    public final String b;
    public boolean c;
    public final Lazy d;
    public boolean e;
    public boolean f;
    public boolean g;
    public volatile C1382410ly8 h;
    public volatile int i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public final AtomicInteger l;

    /* renamed from: m, reason: collision with root package name */
    public volatile AwemeDraft f13107m;
    public final AtomicInteger n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile boolean q;
    public volatile boolean r;
    public List<? extends AwemeDraft> s;

    /* renamed from: t, reason: collision with root package name */
    public List<C1382510lyI> f13108t;
    public ServerSocket u;
    public Cipher v;
    public Cipher w;
    public DraftSenderTransDataHandler x;
    public volatile ReceiveChannel<Unit> y;
    public volatile C1382470lyE z;

    public final String il1() {
        if (this.e) {
            return "sender";
        }
        return "receiver";
    }

    public final void jl1() {
        if (this.r) {
            return;
        }
        setState(new ALambdaS913S0100000_29(this, 601));
    }

    public final void kl1() {
        setState(AFLambdaS387S0000000_29.get$arr$(221));
    }

    public final void onActivityStart() {
        if (!this.g || this.e) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void ol1() {
        if (this.N) {
            return;
        }
        this.N = true;
        if (this.q) {
            InterfaceC1382460lyD interfaceC1382460lyDLIZIZ = DraftTransManager.LIZIZ();
            String strIl1 = il1();
            boolean z = this.c;
            interfaceC1382460lyDLIZIZ.LIZLLL(this.M, this.K, strIl1, z, C755520Tdb.LIZ(Long.valueOf(this.f13106J)));
        }
    }

    public final synchronized void rl1() {
        try {
            ServerSocket serverSocket = this.u;
            if (serverSocket != null) {
                serverSocket.close();
            }
            this.u = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.dra8", "relser1soc", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.w = null;
        this.v = null;
        C765970TuS.LIZJ().d("releaseServerSocket ... ");
    }

    public final synchronized void sl1() {
        try {
            ReceiveChannel<Unit> receiveChannel = this.y;
            if (receiveChannel != null) {
                ReceiveChannel.DefaultImpls.cancel$default(receiveChannel, null, 1, null);
            }
            this.y = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.dra8", "relsoc", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            DraftSenderTransDataHandler draftSenderTransDataHandler = this.x;
            if (draftSenderTransDataHandler != null) {
                draftSenderTransDataHandler.LJFF();
            }
            this.x = null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dra.dra2.ha.dra8", "relsoc", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            DraftReceiverTransDataHandler draftReceiverTransDataHandler = this.F;
            if (draftReceiverTransDataHandler != null) {
                draftReceiverTransDataHandler.LJI();
            }
            this.F = null;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.dra.dra2.ha.dra8", "relsoc", "java/lang/Exception", ProfileManager.VERSION);
        }
        C765970TuS.LIZJ().d("releaseSocket ... ");
    }

    public DraftTransViewModel() {
        String str = Build.MODEL;
        this.b = str == null ? "" : str;
        this.c = true;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(603));
        this.h = new C1382410ly8("", -1, "android");
        this.j = new AtomicInteger(0);
        this.k = new AtomicInteger(0);
        this.l = new AtomicInteger(0);
        this.n = new AtomicInteger(0);
        this.o = true;
        this.s = new ArrayList();
        this.f13108t = new ArrayList();
        this.A = new CopyOnWriteArrayList<>();
        this.B = new CopyOnWriteArrayList<>();
        this.C = new CopyOnWriteArrayList<>();
        this.D = new CopyOnWriteArrayList<>();
        this.G = DraftDuplicateStatus.NO;
        this.H = new CopyOnWriteArrayList<>();
    }

    public final void El1() {
        this.q = true;
        if (this.l.get() > 0) {
            if (this.e) {
                this.A.clear();
                this.B.clear();
                this.A.addAll(this.C);
                this.C.clear();
                CopyOnWriteArrayList<AwemeDraft> copyOnWriteArrayList = this.A;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                Iterator<AwemeDraft> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().LJJIII());
                }
                CopyOnWriteArrayList<C1382510lyI> copyOnWriteArrayList2 = this.B;
                List<C1382510lyI> list = this.f13108t;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (arrayList.contains(((C1382510lyI) next).LIZIZ())) {
                        arrayList2.add(next);
                    }
                }
                copyOnWriteArrayList2.addAll(arrayList2);
            }
        } else {
            this.o = false;
            this.p = true;
            ol1();
            sl1();
            rl1();
        }
        setState(AFLambdaS387S0000000_29.get$arr$(232));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new DraftTransState(new JediBooleanEvent(false), new JediIntEvent(0), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new C693630R2o(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_4444)), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new C693630R2o(new C1382410ly8("", -1, "android")), new JediBooleanEvent(false), new JediUnitEvent(), new JediUnitEvent(), new JediPairEvent(new Pair(null, DraftTransStatus.IDLE)), new JediUnitEvent(), new JediFloatEvent(0.0f), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent());
    }

    public final void ml1() {
        List<C1382510lyI> list;
        List<AwemeDraft> list2 = C1382450lyC.LIZ;
        if (list2 != null && !((ArrayList) list2).isEmpty() && (list = C1382450lyC.LIZIZ) != null && !((ArrayList) list).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                AwemeDraft awemeDraft = (AwemeDraft) next;
                if (!awemeDraft.LLILZLL() && !awemeDraft.LJIILL) {
                    arrayList.add(next);
                }
            }
            this.s = arrayList;
            List<C1382510lyI> list3 = C1382450lyC.LIZIZ;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) list3).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                C1382510lyI c1382510lyI = (C1382510lyI) next2;
                if (!c1382510lyI.LJFF() && !c1382510lyI.LIZJ()) {
                    arrayList2.add(next2);
                }
            }
            this.f13108t = arrayList2;
            ((ArrayList) C1382450lyC.LIZ).clear();
            ((ArrayList) C1382450lyC.LIZIZ).clear();
            return;
        }
        setState(AFLambdaS387S0000000_29.get$arr$(224));
    }

    public final void Al1(int i) {
        if (i != 0) {
            if (i == 1) {
                this.r = true;
            }
        } else {
            this.r = false;
        }
        setState(new ALambdaS43S0001000_29(i, 17));
    }

    public final void Fl1(int i) {
        BuildersKt__Builders_commonKt.launch$default(this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new DraftTransViewModel$updateQRCode$1(this, i, null), 2, null);
    }

    public final synchronized void Jl1(DraftTransStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.e) {
            Hl1(status);
        } else {
            Gl1(status);
        }
    }

    public final void gl1(boolean z) {
        DraftReceiverTransDataHandler draftReceiverTransDataHandler = this.F;
        if (draftReceiverTransDataHandler != null) {
            draftReceiverTransDataHandler.LJIILIIL(this.H);
        }
        if (z) {
            setState(AFLambdaS387S0000000_29.get$arr$(222));
        }
    }

    public final void hl1(boolean z) {
        this.o = false;
        sl1();
        rl1();
        setState(new ALambdaS37S0010000_29(z, 7));
    }

    public final void yl1(C1382410ly8 initBundle) {
        Intrinsics.checkNotNullParameter(initBundle, "initBundle");
        this.h = initBundle;
        this.k.set(0);
        this.l.set(0);
        setStateImmediate(AFLambdaS387S0000000_29.get$arr$(231));
        C765970TuS.LIZJ().d("connectSuccess ....");
    }

    public final void zl1(boolean z) {
        if (this.e) {
            return;
        }
        if (z) {
            ((C1382480lyF) this.d.getValue()).LIZ.storeInt("key_draft_trans_count", 0);
        }
        ((C1382480lyF) this.d.getValue()).LIZ.storeBoolean("keva_key_intercepted", z);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$onActivityStart$1", f = "DraftTransViewModel.kt", i = {}, l = {1013}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$onActivityStart$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DraftTransViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Channel<Unit> channel = DraftTransViewModel.this.I;
                    if (channel != null) {
                        Unit unit = Unit.INSTANCE;
                        this.label = 1;
                        if (channel.send(unit, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.DraftTransViewModel$onActivityStart$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C765970TuS.LIZJ().LIZ(e);
            }
            return Unit.INSTANCE;
        }
    }

    public static final void Il1(DraftTransViewModel draftTransViewModel) {
        long jLIZJ;
        draftTransViewModel.K++;
        long j = draftTransViewModel.f13106J;
        AwemeDraft awemeDraft = draftTransViewModel.f13107m;
        if (awemeDraft != null) {
            jLIZJ = awemeDraft.LIZJ();
        } else {
            jLIZJ = 0;
        }
        draftTransViewModel.f13106J = j + jLIZJ;
        draftTransViewModel.M += (int) ((System.currentTimeMillis() - draftTransViewModel.L) / 1000);
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMonitorEndTime, monitorTransTime : ");
        sb.append(draftTransViewModel.M);
        sb.append(", monitorDraftCount : ");
        sb.append(draftTransViewModel.K);
        sb.append(", monitorDraftSize : ");
        sb.append(C755520Tdb.LIZ(Long.valueOf(draftTransViewModel.f13106J)));
        interfaceC1382700lybLIZJ.w(StringBuilderCache.release(sb));
        draftTransViewModel.L = 0L;
    }

    public static void wl1(DraftTransViewModel draftTransViewModel) {
        AwemeDraft next;
        C1382470lyE c1382470lyE = draftTransViewModel.z;
        String strLJJIII = null;
        if (c1382470lyE != null) {
            synchronized (c1382470lyE) {
                if (c1382470lyE.LIZ.hasNext()) {
                    next = c1382470lyE.LIZ.next();
                } else {
                    next = null;
                }
            }
        } else {
            next = null;
        }
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendDraftData : curTransDraftId : ");
        if (next != null) {
            strLJJIII = next.LJJIII();
        }
        sb.append(strLJJIII);
        interfaceC1382700lybLIZJ.i(StringBuilderCache.release(sb));
        draftTransViewModel.f13107m = next;
        draftTransViewModel.Jl1(DraftTransStatus.RUNNING);
        DraftSenderTransDataHandler draftSenderTransDataHandler = draftTransViewModel.x;
        if (draftSenderTransDataHandler != null) {
            draftSenderTransDataHandler.LJIIIZ(next, new ALambdaS502S0200000_29(draftTransViewModel, next, 98));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Cl1(kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, java.lang.String>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$1
            if (r0 == 0) goto L20
            r5 = r7
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$1 r5 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L26
            goto L44
        L20:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$1 r5 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$1
            r5.<init>(r6, r7)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r2)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L4a
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$2 r1 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$2     // Catch: java.lang.Exception -> L4a
            r0 = 0
            r1.<init>(r6, r0)     // Catch: java.lang.Exception -> L4a
            r5.label = r3     // Catch: java.lang.Exception -> L4a
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)     // Catch: java.lang.Exception -> L4a
            if (r2 != r4) goto L47
            return r4
        L44:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L4a
        L47:
            kotlin.Pair r2 = (kotlin.Pair) r2     // Catch: java.lang.Exception -> L4a
            return r2
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.t.dra.dra2.ha.dra8"
            java.lang.String r0 = "stser1soc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            kotlin.Pair r2 = new kotlin.Pair
            r0 = -1
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r0 = ""
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel.Cl1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Gl1(DraftTransStatus draftTransStatus) {
        C1382510lyI c1382510lyI;
        String string;
        AwemeDraft awemeDraft = this.f13107m;
        if (awemeDraft != null) {
            Application context = C765970TuS.LIZ;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("app");
                context = null;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            String strLIZ = C0TOX.LIZ(awemeDraft);
            PublishModel publish = awemeDraft.LJJIJ().getPublish();
            if (publish == null || (string = publish.getText()) == null || string.length() == 0) {
                string = context.getString(R.string.__res_0x7f112687);
                Intrinsics.checkNotNullExpressionValue(string, "run(...)");
            }
            String strLJJIII = awemeDraft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
            c1382510lyI = new C1382510lyI(strLJJIII, string, strLIZ, awemeDraft.LIZLLL(), awemeDraft.LLILZLL(), awemeDraft.LJIILL);
        } else {
            c1382510lyI = null;
        }
        int i = C1382390ly6.LIZ[draftTransStatus.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    this.l.incrementAndGet();
                }
            } else {
                AwemeDraft awemeDraft2 = this.f13107m;
                Intrinsics.checkNotNull(awemeDraft2);
                awemeDraft2.LJIILL = true;
                this.l.incrementAndGet();
            }
        } else {
            this.k.incrementAndGet();
            this.j.incrementAndGet();
            ((C1382480lyF) this.d.getValue()).LIZ.storeInt("key_draft_trans_count", this.j.get());
        }
        if (draftTransStatus.isCompleted()) {
            this.f13107m = null;
        }
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTransStatus : draftDesc : ");
        sb.append(c1382510lyI);
        sb.append(", status : ");
        sb.append(draftTransStatus);
        interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
        setStateImmediate(new ALambdaS502S0200000_29(c1382510lyI, draftTransStatus, 99));
    }

    public final void Hl1(DraftTransStatus draftTransStatus) {
        C1382510lyI c1382510lyI;
        AwemeDraft awemeDraft = this.f13107m;
        if (awemeDraft != null) {
            String strLJJIII = awemeDraft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
            c1382510lyI = new C1382510lyI(strLJJIII, "", "", 0L, false, false);
            int i = C1382390ly6.LIZ[draftTransStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            CopyOnWriteArrayList<AwemeDraft> copyOnWriteArrayList = this.C;
                            AwemeDraft awemeDraft2 = this.f13107m;
                            Intrinsics.checkNotNull(awemeDraft2);
                            copyOnWriteArrayList.add(awemeDraft2);
                            this.l.incrementAndGet();
                            Il1(this);
                        }
                    } else {
                        AwemeDraft awemeDraft3 = this.f13107m;
                        Intrinsics.checkNotNull(awemeDraft3);
                        awemeDraft3.LJIILL = true;
                        CopyOnWriteArrayList<AwemeDraft> copyOnWriteArrayList2 = this.C;
                        AwemeDraft awemeDraft4 = this.f13107m;
                        Intrinsics.checkNotNull(awemeDraft4);
                        copyOnWriteArrayList2.add(awemeDraft4);
                        CopyOnWriteArrayList<String> copyOnWriteArrayList3 = this.D;
                        AwemeDraft awemeDraft5 = this.f13107m;
                        Intrinsics.checkNotNull(awemeDraft5);
                        copyOnWriteArrayList3.add(awemeDraft5.LJJIII());
                        this.l.incrementAndGet();
                        Il1(this);
                    }
                } else {
                    this.k.incrementAndGet();
                    this.j.incrementAndGet();
                    ((C1382480lyF) this.d.getValue()).LIZ.storeInt("key_draft_trans_count", this.j.get());
                    Il1(this);
                }
            } else {
                this.L = System.currentTimeMillis();
            }
        } else {
            c1382510lyI = null;
        }
        if (draftTransStatus.isCompleted()) {
            this.f13107m = null;
        }
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTransStatus : draftDesc : ");
        sb.append(c1382510lyI);
        sb.append(", status : ");
        sb.append(draftTransStatus);
        interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
        setStateImmediate(new ALambdaS502S0200000_29(c1382510lyI, draftTransStatus, 100));
    }

    public final void Kl1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.k.set(0);
        this.l.set(0);
        CopyOnWriteArrayList<AwemeDraft> copyOnWriteArrayList = this.A;
        ArrayList arrayList = new ArrayList();
        Iterator<AwemeDraft> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            AwemeDraft next = it.next();
            if (next.LJIILL) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        int size2 = this.A.size();
        if (size == 0) {
            Ll1(this, arrayList);
            return;
        }
        if (size < size2) {
            ALambdaS554S0200000_29 aLambdaS554S0200000_29 = new ALambdaS554S0200000_29(this, (DraftTransViewModel) arrayList, (List<? extends AwemeDraft>) 81);
            DraftTransManager.LIZ().LIZ("draft_damage", "sender");
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = context.getString(R.string.__res_0x7f11204c);
            c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f11204b);
            c1drd.LIZIZ(context.getString(R.string.__res_0x7f11206d), new ACListenerS552S0100000_28(aLambdaS554S0200000_29, 20));
            CreativeStyleDialogFactory.LIZ(context, 1507, c1drd).show();
            return;
        }
        if (size != size2) {
            return;
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11200a, context);
        hl1(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ql1(kotlin.coroutines.Continuation<? super kotlin.Unit> r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel.ql1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object Dl1(Throwable th, Continuation<? super Unit> continuation) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transDraftStageError : sender : ");
        sb.append(this.e);
        interfaceC1382700lybLIZJ.i(StringBuilderCache.release(sb));
        Jl1(DraftTransStatus.FAILED);
        Object objTl1 = tl1(DraftTransStage.TRANSFER, th, new ALambdaS860S0100000_29(this, 785), null, continuation);
        if (objTl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTl1;
        }
        return Unit.INSTANCE;
    }

    public final void dl1(DraftTransStage draftTransStage, Throwable th) {
        InterfaceC1382460lyD interfaceC1382460lyDLIZIZ = DraftTransManager.LIZIZ();
        String strIl1 = il1();
        boolean z = this.c;
        String lowerCase = draftTransStage.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        interfaceC1382460lyDLIZIZ.LIZ(strIl1, lowerCase, th, z);
        this.o = false;
        sl1();
        rl1();
        Al1(0);
        setState(AFLambdaS387S0000000_29.get$arr$(217));
    }

    public final Object el1(Throwable th, Continuation<? super Unit> continuation) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("endMsgStageError : sender : ");
        sb.append(this.e);
        interfaceC1382700lybLIZJ.i(StringBuilderCache.release(sb));
        Object objTl1 = tl1(DraftTransStage.END, th, new ALambdaS860S0100000_29(this, 778), null, continuation);
        if (objTl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTl1;
        }
        return Unit.INSTANCE;
    }

    public final Object fl1(Throwable th, Continuation<? super Unit> continuation) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureMsgStageError : sender : ");
        sb.append(this.e);
        interfaceC1382700lybLIZJ.i(StringBuilderCache.release(sb));
        Object objTl1 = tl1(DraftTransStage.ENSURE, th, new ALambdaS860S0100000_29(this, 779), new ALambdaS860S0100000_29(this, 780), continuation);
        if (objTl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTl1;
        }
        return Unit.INSTANCE;
    }

    public final Object ll1(Throwable th, Continuation<? super Unit> continuation) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("idleMsgStageError : sender : ");
        sb.append(this.e);
        interfaceC1382700lybLIZJ.i(StringBuilderCache.release(sb));
        Object objTl1 = tl1(DraftTransStage.IDLE, th, new ALambdaS860S0100000_29(this, 781), null, continuation);
        if (objTl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTl1;
        }
        return Unit.INSTANCE;
    }

    public final Object nl1(Throwable th, Continuation<? super Unit> continuation) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMsgStageError : sender : ");
        sb.append(this.e);
        interfaceC1382700lybLIZJ.i(StringBuilderCache.release(sb));
        Object objTl1 = tl1(DraftTransStage.INIT, th, new ALambdaS860S0100000_29(this, 782), null, continuation);
        if (objTl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTl1;
        }
        return Unit.INSTANCE;
    }

    public final Object vl1(Throwable th, Continuation<? super Unit> continuation) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retryDraftMsgStageError : sender : ");
        sb.append(this.e);
        interfaceC1382700lybLIZJ.i(StringBuilderCache.release(sb));
        Object objTl1 = tl1(DraftTransStage.RETRY, th, new ALambdaS860S0100000_29(this, 783), null, continuation);
        if (objTl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTl1;
        }
        return Unit.INSTANCE;
    }

    public static final void Ll1(DraftTransViewModel draftTransViewModel, List<? extends AwemeDraft> list) {
        draftTransViewModel.A.removeAll(list);
        draftTransViewModel.i = draftTransViewModel.A.size();
        draftTransViewModel.B.clear();
        CopyOnWriteArrayList<AwemeDraft> copyOnWriteArrayList = draftTransViewModel.A;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<AwemeDraft> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LJJIII());
        }
        CopyOnWriteArrayList<C1382510lyI> copyOnWriteArrayList2 = draftTransViewModel.B;
        List<C1382510lyI> list2 = draftTransViewModel.f13108t;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((ArrayList) list2).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (arrayList.contains(((C1382510lyI) next).LIZIZ())) {
                arrayList2.add(next);
            }
        }
        copyOnWriteArrayList2.addAll(arrayList2);
        Iterator<AwemeDraft> it3 = draftTransViewModel.A.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        draftTransViewModel.z = new C1382470lyE(it3);
        DraftSenderTransDataHandler draftSenderTransDataHandler = draftTransViewModel.x;
        if (draftSenderTransDataHandler != null) {
            draftSenderTransDataHandler.LJIIL(new C960860b0D(draftTransViewModel.i));
        }
        draftTransViewModel.setState(AFLambdaS387S0000000_29.get$arr$(229));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object pl1(java.util.List<X.C421540GYb> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$receiverHandleDuplicateDraft$1
            if (r0 == 0) goto L99
            r4 = r15
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$receiverHandleDuplicateDraft$1 r4 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$receiverHandleDuplicateDraft$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L99
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r10 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L7d
            if (r1 != r0) goto Ld6
            java.lang.Object r14 = r4.L$1
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r3 = r4.L$0
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r3 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L2a:
            java.util.List r10 = (java.util.List) r10
            java.util.concurrent.CopyOnWriteArrayList<X.0GYb> r0 = r3.H
            r0.clear()
            java.util.concurrent.CopyOnWriteArrayList<X.0GYb> r9 = r3.H
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r12 = r14.iterator()
        L3c:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r7 = r12.next()
            r6 = r7
            X.0GYb r6 = (X.C421540GYb) r6
            java.util.Iterator r11 = r10.iterator()
        L4d:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r2 = r11.next()
            X.0GYb r2 = (X.C421540GYb) r2
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r0 != 0) goto L79
            java.lang.String r1 = r6.LIZ()
            java.lang.String r0 = r2.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
            long r4 = r6.LIZJ()
            long r1 = r2.LIZJ()
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4d
        L79:
            r8.add(r7)
            goto L3c
        L7d:
            kotlin.ResultKt.throwOnFailure(r10)
            r4.L$0 = r13
            r4.L$1 = r14
            r4.label = r0
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt$getReceiverDraftIdentityList$2 r1 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt$getReceiverDraftIdentityList$2
            r0 = 0
            r1.<init>(r0)
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r4)
            if (r10 != r3) goto L97
            return r3
        L97:
            r3 = r13
            goto L2a
        L99:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$receiverHandleDuplicateDraft$1 r4 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$receiverHandleDuplicateDraft$1
            r4.<init>(r13, r15)
            goto L12
        La0:
            r9.addAll(r8)
            int r1 = r14.size()
            java.util.concurrent.CopyOnWriteArrayList<X.0GYb> r0 = r3.H
            int r0 = r0.size()
            int r1 = r1 - r0
            r3.i = r1
            java.util.concurrent.CopyOnWriteArrayList<X.0GYb> r0 = r3.H
            int r1 = r0.size()
            if (r1 != 0) goto Lca
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftDuplicateStatus r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftDuplicateStatus.NO
        Lba:
            r3.G = r0
            r0 = 226(0xe2, float:3.17E-43)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = kotlin.jvm.internal.AFLambdaS387S0000000_29.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = (kotlin.jvm.internal.AFLambdaS387S0000000_29) r0
            r3.setState(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lca:
            int r0 = r14.size()
            if (r1 != r0) goto Ld3
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftDuplicateStatus r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftDuplicateStatus.ALL
            goto Lba
        Ld3:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftDuplicateStatus r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftDuplicateStatus.PART
            goto Lba
        Ld6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel.pl1(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void cl1(DraftTransStage stage, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new DraftTransViewModel$connectServerSocket$1(this, z, stage, function0, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Bl1(com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransQrCodeContent r15, com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r16, boolean r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            r14 = this;
            r3 = r19
            r10 = r16
            r7 = r17
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$1
            r6 = r14
            if (r0 == 0) goto L31
            r4 = r3
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$1 r4 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L31
            int r2 = r2 - r1
            r4.label = r2
        L19:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L43
            if (r0 != r2) goto L3b
            boolean r7 = r4.Z$0
            java.lang.Object r10 = r4.L$1
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r10 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage) r10
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r5 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel) r5
            goto L37
        L31:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$1 r4 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$1
            r4.<init>(r6, r3)
            goto L19
        L37:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L7a
            goto L92
        L3b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L43:
            kotlin.ResultKt.throwOnFailure(r1)
            r12 = r15
            java.lang.String r0 = r12.LJI()     // Catch: java.lang.Exception -> L75
            javax.crypto.SecretKey r1 = X.C0HOR.LIZ(r0)     // Catch: java.lang.Exception -> L75
            javax.crypto.Cipher r8 = X.C0HOR.LIZIZ(r1, r2)     // Catch: java.lang.Exception -> L75
            r0 = 0
            javax.crypto.Cipher r9 = X.C0HOR.LIZIZ(r1, r0)     // Catch: java.lang.Exception -> L75
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$2 r5 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$2     // Catch: java.lang.Exception -> L75
            r13 = 0
            r11 = r18
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L75
            r4.L$0 = r6     // Catch: java.lang.Exception -> L75
            r4.L$1 = r10     // Catch: java.lang.Exception -> L77
            r4.Z$0 = r7     // Catch: java.lang.Exception -> L73
            r4.label = r2     // Catch: java.lang.Exception -> L73
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)     // Catch: java.lang.Exception -> L73
            if (r0 != r3) goto L92
            return r3
        L73:
            r4 = move-exception
            goto L78
        L75:
            r4 = move-exception
            goto L78
        L77:
            r4 = move-exception
        L78:
            r5 = r6
            goto L7b
        L7a:
            r4 = move-exception
        L7b:
            java.lang.String r3 = "c.s.a.u.aw.t.dra.dra2.ha.dra8"
            java.lang.String r2 = "stclisoc"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            if (r7 == 0) goto L95
            r5.dl1(r10, r4)
        L8b:
            X.0lyb r0 = X.C765970TuS.LIZJ()
            r0.LIZ(r4)
        L92:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L95:
            r5.getClass()
            r0 = 227(0xe3, float:3.18E-43)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = kotlin.jvm.internal.AFLambdaS387S0000000_29.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = (kotlin.jvm.internal.AFLambdaS387S0000000_29) r0
            r5.setState(r0)
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel.Bl1(com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransQrCodeContent, com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage, boolean, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tl1(com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r15, java.lang.Throwable r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel.tl1(com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage, java.lang.Throwable, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void xl1(ServerSocket serverSocket, Cipher cipher, Cipher cipher2, boolean z, DraftTransStage draftTransStage, Function0<Unit> function0) {
        BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new DraftTransViewModel$senderDataTransStart$1(this, serverSocket, z, function0, draftTransStage, cipher, cipher2, null), 3, null);
    }
}
