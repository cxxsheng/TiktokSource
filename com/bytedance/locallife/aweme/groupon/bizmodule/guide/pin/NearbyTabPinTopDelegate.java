package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C03G4;
import X.C0UVY;
import X.C0UXT;
import X.C1000050c1Q;
import X.C1000070c1S;
import X.C1000080c1T;
import X.C1000090c1U;
import X.C1000120c1X;
import X.C1000140c1Z;
import X.C1002590c5W;
import X.C405760Fop;
import X.C781360UeB;
import X.C787850Uoe;
import X.C787910Uok;
import X.C982170bYa;
import X.C995490bu4;
import X.C997120bwh;
import X.InterfaceC983030bZy;
import Y.AConsumerS110S0100000_23;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.tempo.api.IEventService;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopConfig;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "功能已下线，代码待删除")
/* loaded from: classes17.dex */
public final class NearbyTabPinTopDelegate {
    public final NearbyPageType LIZ;
    public final Fragment LIZIZ;
    public final NearbyContainerViewModel LIZJ;
    public final Lazy LIZLLL;
    public final C1000050c1Q LJ;
    public Disposable LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final List<String> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final C1000080c1T LIZ() {
        return (C1000080c1T) this.LJII.getValue();
    }

    public final void LIZLLL() {
        ((C787910Uok) this.LIZLLL.getValue()).a.observe(this.LJ, new C03G4(new ALambdaS903S0100000_19(this, 60)));
        Disposable disposableSubscribe = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS903S0100000_19(this, 61), 9));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJFF = disposableSubscribe;
        C995490bu4.LIZJ("onLynxActionDone", (C1000070c1S) this.LJI.getValue(), this.LIZ);
    }

    public final void LIZIZ() {
        List<String> listLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[-] dealSubscriber ");
        sb.append(LIZ());
        Log.d("NearbyTabPinTop", StringBuilderCache.release(sb));
        C995490bu4.LJFF("lynx_order_pay_fulfilled", LIZ());
        C0UVY c0uvyLIZ = NearbyTabPinTopConfig.LIZ();
        if (c0uvyLIZ != null && (listLIZJ = c0uvyLIZ.LIZJ()) != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                C995490bu4.LJFF((String) it.next(), LIZ());
            }
        }
        if (C982170bYa.LIZ()) {
            Iterator it2 = ((ArrayList) this.LJIIIIZZ).iterator();
            while (it2.hasNext()) {
                C995490bu4.LJFF((String) it2.next(), LIZ());
            }
            ((ArrayList) this.LJIIIIZZ).clear();
        }
        C1000050c1Q c1000050c1Q = this.LJ;
        c1000050c1Q.getClass();
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "handlePauseP");
        c1000050c1Q.c = false;
        c1000050c1Q.b.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handlePauseP curState : ");
        sb2.append(c1000050c1Q.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb2));
        Object value = this.LJIIJ.getValue();
        Handler handler = (Handler) this.LJIIIZ.getValue();
        value.getClass();
        Intrinsics.checkNotNullParameter(handler, "handler");
        QmiHandler.removeCallbacksAndMessages2(handler, null);
    }

    public final void LIZJ() {
        final C781360UeB c781360UeBLIZJ;
        List<String> listLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[+] dealSubscriber ");
        sb.append(LIZ());
        Log.d("NearbyTabPinTop", StringBuilderCache.release(sb));
        C995490bu4.LIZIZ("lynx_order_pay_fulfilled", LIZ());
        C0UVY c0uvyLIZ = NearbyTabPinTopConfig.LIZ();
        if (c0uvyLIZ != null && (listLIZJ = c0uvyLIZ.LIZJ()) != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                C995490bu4.LIZIZ((String) it.next(), LIZ());
            }
            if (C982170bYa.LIZ()) {
                ((ArrayList) this.LJIIIIZZ).addAll(listLIZJ);
            }
        }
        C1000050c1Q c1000050c1Q = this.LJ;
        c1000050c1Q.getClass();
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "handleResumeP");
        c1000050c1Q.c = true;
        c1000050c1Q.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleResumeP curState : ");
        sb2.append(c1000050c1Q.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb2));
        final C787850Uoe c787850Uoe = (C787850Uoe) this.LJIIJ.getValue();
        Handler handler = (Handler) this.LJIIIZ.getValue();
        c787850Uoe.getClass();
        Intrinsics.checkNotNullParameter(handler, "handler");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("NearbyTabPinTopMgr ; triggerDurationScene ; scene: ");
        sb3.append("enter_nearby");
        CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
        Object obj = ((HashMap) c787850Uoe.LIZJ).get("enter_nearby");
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool)) {
            if (c787850Uoe.LIZ == NearbyPageType.TAB_NEARBY) {
                c781360UeBLIZJ = NearbyTabPinTopConfig.LIZJ(0);
            } else {
                c781360UeBLIZJ = NearbyTabPinTopConfig.LIZJ(1);
            }
            if (c781360UeBLIZJ != null) {
                ((HashMap) c787850Uoe.LIZJ).put("enter_nearby", bool);
                handler.postDelayed(new Runnable() { // from class: X.0Uod
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "enter_nearby";

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(((HashMap) c787850Uoe.LIZJ).get(this.b), Boolean.TRUE)) {
                            C979490bUG.LIZ(new C0UXT(c781360UeBLIZJ), c787850Uoe.LIZ);
                        }
                    }
                }, c781360UeBLIZJ.LIZ() * 1000);
            }
        }
    }

    public final void LJ() {
        List<String> listLIZJ;
        Disposable disposable = this.LJFF;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterBackgroundDispose");
            disposable = null;
        }
        disposable.dispose();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[-] dealSubscriber onDestroy ");
        sb.append(LIZ());
        Log.d("NearbyTabPinTop", StringBuilderCache.release(sb));
        C995490bu4.LJI("onLynxActionDone", (C1000070c1S) this.LJI.getValue());
        C995490bu4.LJFF("lynx_order_pay_fulfilled", LIZ());
        C0UVY c0uvyLIZ = NearbyTabPinTopConfig.LIZ();
        if (c0uvyLIZ != null && (listLIZJ = c0uvyLIZ.LIZJ()) != null) {
            for (String str : listLIZJ) {
                if (C982170bYa.LIZ()) {
                    C995490bu4.LJFF(str, LIZ());
                } else {
                    C995490bu4.LJI(str, LIZ());
                }
            }
        }
        if (C982170bYa.LIZ()) {
            Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
            while (it.hasNext()) {
                C995490bu4.LJFF((String) it.next(), LIZ());
            }
            ((ArrayList) this.LJIIIIZZ).clear();
        }
        C1002590c5W.LIZ(this.LIZ).unregister(this);
        if (!C982170bYa.LIZ()) {
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IEventService.class)).execute(new Function1<IEventService, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopDelegate$onDestroy$$inlined$withTempoEventService$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IEventService iEventService) {
                    IEventService execute = iEventService;
                    Intrinsics.checkNotNullParameter(execute, "$this$execute");
                    execute.LIZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LJFF(final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerCountScene:");
        sb.append(scene);
        Log.d("NearbyTabPinTop", StringBuilderCache.release(sb));
        ((Handler) this.LJIIIZ.getValue()).postDelayed(new Runnable() { // from class: X.0Uoc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C781370UeC c781370UeCLIZIZ;
                C787850Uoe c787850Uoe = (C787850Uoe) this.a.LJIIJ.getValue();
                String scene2 = scene;
                c787850Uoe.getClass();
                Intrinsics.checkNotNullParameter(scene2, "scene");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("triggerCountScene ; scene: ");
                sb2.append(scene2);
                Log.d("NearbyTabPinTopMgr", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NearbyTabPinTopMgr ; triggerCountScene ; scene: ");
                sb3.append(scene2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
                int iIntValue = 1;
                if (c787850Uoe.LIZ == NearbyPageType.TAB_NEARBY) {
                    c781370UeCLIZIZ = NearbyTabPinTopConfig.LIZIZ(0, scene2);
                } else {
                    c781370UeCLIZIZ = NearbyTabPinTopConfig.LIZIZ(1, scene2);
                }
                if (c781370UeCLIZIZ != null) {
                    Integer num = (Integer) ((HashMap) c787850Uoe.LIZIZ).get(scene2);
                    if (num != null) {
                        iIntValue = 1 + num.intValue();
                        ((HashMap) c787850Uoe.LIZIZ).put(scene2, Integer.valueOf(iIntValue));
                    } else {
                        ((HashMap) c787850Uoe.LIZIZ).put(scene2, 1);
                    }
                    Log.d("NearbyTabPinTopMgr", "triggerCountScene ; curCount: " + iIntValue);
                    CrashlyticsWrapper.log("NearbyTabPinTopMgr ; curCount: " + iIntValue);
                    if (iIntValue >= c781370UeCLIZIZ.LIZ()) {
                        C979490bUG.LIZ(new C0UXT(c781370UeCLIZIZ), c787850Uoe.LIZ);
                    }
                }
            }
        }, 1000L);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClickGoodsFeedAnchor(C1000140c1Z event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map mapLIZ = C997120bwh.LIZ(event.LIZ);
        if (mapLIZ != null && Intrinsics.areEqual(((HashMap) mapLIZ).get("enable"), Boolean.TRUE)) {
            LJFF("click_groupon_anchor");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void cleanMode(C405760Fop event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1000050c1Q c1000050c1Q = this.LJ;
        boolean z = event.LIZ;
        c1000050c1Q.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanMode : enter : ");
        sb.append(z);
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
        c1000050c1Q.d = z;
        if (z) {
            c1000050c1Q.onPause(c1000050c1Q.a);
        } else {
            c1000050c1Q.LIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cleanMode ; curState : ");
        sb2.append(c1000050c1Q.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClickPoiAnchor(C1000120c1X event) {
        AnchorInfo anchorInfo;
        Integer type;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Intrinsics.checkNotNullParameter(event, "event");
        Map mapLIZ = C997120bwh.LIZ(event.LIZ);
        if (mapLIZ != null && !Intrinsics.areEqual(((HashMap) mapLIZ).get("enable"), Boolean.FALSE)) {
            if (event.LIZIZ) {
                Aweme aweme = event.LIZ;
                if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                    type = Integer.valueOf(commonAnchorBasicInfoStruct.type);
                } else {
                    return;
                }
            } else {
                Aweme aweme2 = event.LIZ;
                if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null) {
                    return;
                } else {
                    type = anchorInfo.getType();
                }
            }
            if (type != null) {
                int iIntValue = type.intValue();
                if (iIntValue == AnchorType.Poi.getValue() || iIntValue == AnchorType.Goods.getValue()) {
                    LJFF("click_anchor");
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFeedPlayCompletedFirst(C1000090c1U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(event.LIZ.LIZ);
        if (awemeById == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NearbyFeedPlayCompletedFirstEvent, aweme is null, id : ");
            sb.append(event.LIZ.LIZ);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            return;
        }
        Map mapLIZ = C997120bwh.LIZ(awemeById);
        if (mapLIZ == null || !Intrinsics.areEqual(((HashMap) mapLIZ).get("enable"), Boolean.TRUE)) {
            return;
        }
        LJFF("play_finish");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShowPinTop(C0UXT event) {
        int priority;
        InterfaceC983030bZy interfaceC983030bZy;
        Intrinsics.checkNotNullParameter(event, "event");
        C787910Uok c787910Uok = (C787910Uok) this.LIZLLL.getValue();
        boolean zIsAtLeast = this.LJ.b.getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
        c787910Uok.getClass();
        if (zIsAtLeast) {
            c787910Uok.a.setValue(event);
            return;
        }
        C0UXT value = c787910Uok.a.getValue();
        if (value != null && (interfaceC983030bZy = value.LIZ) != null) {
            priority = interfaceC983030bZy.getPriority();
        } else {
            priority = -1;
        }
        if (event.LIZ.getPriority() < priority) {
            return;
        }
        c787910Uok.a.setValue(event);
    }

    public NearbyTabPinTopDelegate(NearbyPageType pageType, Fragment fragment, NearbyContainerViewModel containerVM) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        this.LIZ = pageType;
        this.LIZIZ = fragment;
        this.LIZJ = containerVM;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 73));
        this.LJ = new C1000050c1Q(fragment);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 56));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 55));
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 57));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 72));
        C1002590c5W.LIZ(pageType).register(this);
    }
}
