package com.ss.android.ugc.aweme.dylite_assistant.trigger;

import X.C016T;
import X.C016Y;
import X.C1107940epR;
import X.C1137800fbb;
import X.C1137810fbc;
import X.C1137840fbf;
import X.C1137850fbg;
import X.C1137860fbh;
import X.C1690660tzJ;
import X.C852603Er;
import X.C964640b6J;
import X.InterfaceC1659530tB6;
import X.InterfaceC19956812vz;
import Y.ACallableS120S0200000_25;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dylite_assistant.DyTriggerGuideType;
import com.ss.android.ugc.aweme.dylite_assistant.conflict.AssistantConflictImpl;
import com.ss.android.ugc.aweme.dylite_assistant.model.DyliteAssistantViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lite.dylite_assistant.exp.DyAssistantQueryShowExperiment;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.pendant.ability.PendantAreaListenerManage;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS95S0110000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AssistantComponent extends AbsFeedComponent implements CountDownTimer.CountDownTimerListener {
    public static final /* synthetic */ int D = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public AssistantConflictImpl j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9649m;
    public final Lazy n;
    public DyliteAssistantViewModel o;
    public CountDownTimer p;
    public QArchLiveData<Boolean> q;
    public volatile boolean r;
    public volatile long s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9650t;
    public volatile boolean u;
    public volatile boolean v;
    public final Lazy w;
    public final Lazy x;
    public final C1137800fbb y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AssistantComponent";
    }

    public final C1137860fbh LJLJI() {
        return (C1137860fbh) this.w.getValue();
    }

    public final boolean LJLJL() {
        boolean zLIZ;
        AssistantConflictImpl assistantConflictImpl = this.j;
        if (assistantConflictImpl != null) {
            zLIZ = assistantConflictImpl.LIZ();
        } else {
            zLIZ = false;
        }
        if (!Intrinsics.areEqual(getEventType(), "homepage_hot") || !zLIZ) {
            return false;
        }
        return true;
    }

    public final void LJL() {
        int andIncrement = ((AtomicInteger) this.C.getValue()).getAndIncrement();
        int i = C016T.LIZ;
        if (andIncrement > i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doOnFailed is called, failedMaxTime = ");
            sb.append(andIncrement);
            sb.append(" lt retryTime = ");
            sb.append(i);
            sb.append('.');
            ALog.i("AssistantComponent", StringBuilderCache.release(sb));
            return;
        }
        LJLLI();
    }

    public final boolean LJLJJLL() {
        boolean z;
        QArchLiveData<C964640b6J> qArchLiveDataYk1;
        C964640b6J value;
        Integer numLIZIZ;
        boolean z2 = !C016Y.LIZ();
        DyliteAssistantViewModel dyliteAssistantViewModel = this.o;
        if (dyliteAssistantViewModel != null && (qArchLiveDataYk1 = dyliteAssistantViewModel.Yk1()) != null && (value = qArchLiveDataYk1.getValue()) != null && (numLIZIZ = value.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z2 && z && this.u) {
            return true;
        }
        return false;
    }

    public final void LJLLJ() {
        Pair<Boolean, String> pairLIZLLL = null;
        if (LJLJJLL()) {
            LJLIL(null, false);
            return;
        }
        boolean zLIZ = DyAssistantQueryShowExperiment.LIZ();
        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 72);
        if (zLIZ) {
            Task.callInBackground(new ACallableS120S0200000_25(aLambdaS909S0100000_25, this, 1));
            return;
        }
        AssistantConflictImpl assistantConflictImpl = this.j;
        if (assistantConflictImpl != null) {
            pairLIZLLL = assistantConflictImpl.LIZLLL(this.a);
        }
        aLambdaS909S0100000_25.invoke(pairLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        CountDownTimer countDownTimer = this.p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.p = null;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.n.getValue();
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Disposable disposable = (Disposable) it.next();
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        if (LJLJI().LIZLLL() == 2) {
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_assistant_service");
            if (service != null && service.enable()) {
                service.LIZIZ(this.y);
                this.r = true;
                return;
            } else {
                LJLLJ();
                return;
            }
        }
        LJLLJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        AssistantConflictImpl assistantConflictImpl = this.j;
        if (assistantConflictImpl != null) {
            EventBusWrapper.unregister(assistantConflictImpl);
            ((IInnerPushService) assistantConflictImpl.LIZLLL.getValue()).unregisterOnInnerPushStateChangeListener((C1137840fbf) assistantConflictImpl.LJFF.getValue());
            ((IPendantGrayService) assistantConflictImpl.LJI.getValue()).removeListener((C1137810fbc) assistantConflictImpl.LJIILIIL.getValue());
            Lazy lazy = PendantAreaListenerManage.LIZ;
            Object listener = assistantConflictImpl.LJIIL.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((CopyOnWriteArrayList) PendantAreaListenerManage.LIZ.getValue()).remove(listener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLI() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dylite_assistant.trigger.AssistantComponent.LJLLI():void");
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        CountDownTimer countDownTimer;
        if (!LJLJL() && (countDownTimer = this.p) != null) {
            countDownTimer.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        ALog.i("AssistantComponent", "handlePauseP is called.");
        CountDownTimer countDownTimer = this.p;
        if (countDownTimer != null) {
            countDownTimer.pause();
        }
        if (this.j != null) {
            PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        FragmentActivity fragmentActivity;
        super.onCreate(bundle);
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            AssistantConflictImpl assistantConflictImpl = new AssistantConflictImpl(fragmentActivity);
            this.j = assistantConflictImpl;
            assistantConflictImpl.LIZJ();
        }
    }

    public static boolean LJJZ(C964640b6J c964640b6J) {
        int iIntValue;
        int iIntValue2 = -1;
        if (c964640b6J != null) {
            Integer numLIZ = c964640b6J.LIZ();
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = -1;
                if (c964640b6J != null) {
                }
                if (iIntValue < 0 && iIntValue2 >= 0) {
                    return true;
                }
            }
            Integer numLIZIZ = c964640b6J.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue2 = numLIZIZ.intValue();
            }
            return iIntValue < 0 ? false : false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        ALog.i("AssistantComponent", "handleResumeP is called.");
        CountDownTimer countDownTimer = this.p;
        if (countDownTimer != null && countDownTimer.isFinished()) {
            LJLLI();
            return;
        }
        CountDownTimer countDownTimer2 = this.p;
        if (countDownTimer2 == null) {
            return;
        }
        countDownTimer2.resume();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        QArchLiveData<C964640b6J> qArchLiveDataYk1;
        super.onPageSelected(i);
        AssistantConflictImpl assistantConflictImpl = this.j;
        if (assistantConflictImpl != null) {
            InterfaceC1659530tB6 feedContext = this.a;
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            if (!assistantConflictImpl.LJ(feedContext).getFirst().booleanValue()) {
                PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
            }
        }
        if (!this.k) {
            this.k = true;
            C1107940epR c1107940epR = C1107940epR.LIZIZ;
            C964640b6J currentLuckyBagGuideTime = c1107940epR.getCurrentLuckyBagGuideTime();
            if (currentLuckyBagGuideTime == null) {
                Disposable disposableSubscribe = c1107940epR.getCurrentLuckyBagGuideBehavior().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 68), 40));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                ((CopyOnWriteArrayList) this.n.getValue()).add(disposableSubscribe);
                return;
            }
            QArchLiveData<Boolean> qArchLiveData = this.q;
            if (qArchLiveData != null) {
                qArchLiveData.setValue(Boolean.TRUE);
            }
            DyliteAssistantViewModel dyliteAssistantViewModel = this.o;
            if (dyliteAssistantViewModel == null || (qArchLiveDataYk1 = dyliteAssistantViewModel.Yk1()) == null) {
                return;
            }
            qArchLiveDataYk1.setValue(currentLuckyBagGuideTime);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0fbb] */
    public AssistantComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(595));
        this.f9649m = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(219));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(226));
        this.s = -1L;
        this.f9650t = LazyKt__LazyJVMKt.lazy((AssistantComponent$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.dylite_assistant.trigger.AssistantComponent$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AssistantComponent$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.v = true;
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(217));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(220));
        this.y = new InterfaceC19956812vz() { // from class: X.0fbb
            @Override // X.InterfaceC19956812vz
            public final void LJIIZILJ(SmartOutputData smartOutputData) {
                SmartService service = SmartServiceManager.Companion.instance().getService("smart_assistant_service");
                if (service != null && service.enable()) {
                    this.a.LJLLJ();
                }
            }
        };
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 173));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 171));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 172));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(218));
    }

    public final void LJLIL(String str, boolean z) {
        float fFloatValue;
        if (LJLJI().LIZLLL() > 0) {
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_assistant_service");
            if (service != null && service.enable()) {
                SmartOutputData smartOutputDataLJII = service.LJII();
                if (smartOutputDataLJII != null && smartOutputDataLJII.success()) {
                    Float value = smartOutputDataLJII.getValue();
                    if (value != null) {
                        fFloatValue = value.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    if (fFloatValue < LJLJI().LIZIZ()) {
                        LJLL(str, z);
                    } else if (LJLJI().LIZLLL() == 1) {
                        LJLLI();
                    }
                    C1137850fbg.LIZ = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doRequest, curFocusValue=");
                    sb.append(fFloatValue);
                    sb.append(", configFocusValue=");
                    sb.append(LJLJI().LIZIZ());
                    ALog.i("AssistantComponent", StringBuilderCache.release(sb));
                    return;
                }
                LJLL(str, z);
                C1137850fbg.LIZ = false;
                ALog.i("AssistantComponent", "doRequest, output failed");
                return;
            }
            LJLL(str, z);
            ALog.i("AssistantComponent", "doRequest, service disable");
            return;
        }
        LJLL(str, z);
    }

    public final void LJLL(String str, boolean z) {
        C964640b6J value;
        QArchLiveData<C964640b6J> qArchLiveDataYk1;
        if (LJLJI().LIZLLL() > 0 && this.s != -1 && System.currentTimeMillis() - this.s < LJLJI().LJI() * 1000) {
            if (LJLJI().LIZLLL() == 1) {
                LJLLI();
                ALog.i("AssistantComponent", "ifMeetRequestCondition, loop, in interval");
                return;
            } else if (LJLJI().LIZLLL() == 2 && this.r) {
                ALog.i("AssistantComponent", "ifMeetRequestCondition, push, in interval");
                return;
            }
        }
        if (LJLJI().LIZLLL() == 2 && this.r) {
            DyliteAssistantViewModel dyliteAssistantViewModel = this.o;
            if (dyliteAssistantViewModel != null && (qArchLiveDataYk1 = dyliteAssistantViewModel.Yk1()) != null) {
                value = qArchLiveDataYk1.getValue();
            } else {
                value = null;
            }
            if (!LJJZ(value)) {
                SmartService service = SmartServiceManager.Companion.instance().getService("smart_assistant_service");
                if (service != null) {
                    service.LJIIJ(this.y);
                }
                ALog.i("AssistantComponent", "ifMeetRequestCondition, show counts limit");
                return;
            }
        }
        this.s = System.currentTimeMillis();
        C1107940epR c1107940epR = C1107940epR.LIZIZ;
        ALambdaS95S0110000_25 aLambdaS95S0110000_25 = new ALambdaS95S0110000_25(z, this, 2);
        ALambdaS95S0110000_25 aLambdaS95S0110000_252 = new ALambdaS95S0110000_25(this, z, 3);
        if (!C016Y.LIZ()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("trigger_guide_type", DyTriggerGuideType.TIMING_PENDANT_GUIDE.getType());
            str = jsonObject.toString();
        }
        Disposable disposableDoRequest = c1107940epR.doRequest(aLambdaS95S0110000_25, aLambdaS95S0110000_252, str);
        if (disposableDoRequest != null) {
            ((CopyOnWriteArrayList) this.n.getValue()).add(disposableDoRequest);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        QArchLiveData<C964640b6J> qArchLiveDataYk1;
        Activity activityP = this.a.getActivityP();
        QArchLiveData<Boolean> qArchLiveData = null;
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            DyliteAssistantViewModel dyliteAssistantViewModel = (DyliteAssistantViewModel) ViewModelProviders.of(fragmentActivity).get(DyliteAssistantViewModel.class);
            this.o = dyliteAssistantViewModel;
            if (dyliteAssistantViewModel != null) {
                qArchLiveData = (QArchLiveData) dyliteAssistantViewModel.b.getValue();
            }
            this.q = qArchLiveData;
            DyliteAssistantViewModel dyliteAssistantViewModel2 = this.o;
            if (dyliteAssistantViewModel2 != null && (qArchLiveDataYk1 = dyliteAssistantViewModel2.Yk1()) != null) {
                qArchLiveDataYk1.observe(fragmentActivity, new C852603Er(new ALambdaS909S0100000_25(this, 69)));
            }
        }
        Disposable disposableSubscribe = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 70), 40));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((CopyOnWriteArrayList) this.n.getValue()).add(disposableSubscribe);
        Disposable disposableSubscribe2 = ((IGoldBoosterService) this.f9649m.getValue()).luckyCatVisibleChange().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 71), 40));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        ((CopyOnWriteArrayList) this.n.getValue()).add(disposableSubscribe2);
    }
}
