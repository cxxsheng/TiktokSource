package kotlin.jvm.internal;

import X.C0OP6;
import X.C1802810wuC;
import X.C1GSN;
import X.C21453918qs;
import X.C2351041Gtn;
import X.InterfaceC2362161HRz;
import Y.AConsumerS138S0100000_51;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController;
import com.bytedance.ies.ugc.aweme.hunter.background_js.BackgroundRuntimeState;
import com.bytedance.ies.ugc.aweme.hunter.background_js.ErrorType;
import com.lynx.tasm.LynxBackgroundRuntime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes48.dex */
public class ALambdaS175S1200000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS175S1200000_51 aLambdaS175S1200000_51) {
        final String str = aLambdaS175S1200000_51.s0;
        final LivePromotionListPageAdapter livePromotionListPageAdapter = (LivePromotionListPageAdapter) aLambdaS175S1200000_51.l2;
        final C0OP6 c0op6 = (C0OP6) aLambdaS175S1200000_51.l1;
        AsyncTaskKt.asyncEventWithoutLibra(str, new Runnable() { // from class: X.1GjU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                new C622230OLy(str, livePromotionListPageAdapter.f.hl1().buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(c0op6))).LJII(null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS175S1200000_51 aLambdaS175S1200000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS175S1200000_51.l2).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onVideoURLRouteFailed((Error) aLambdaS175S1200000_51.l1, aLambdaS175S1200000_51.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS175S1200000_51 aLambdaS175S1200000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS175S1200000_51.l2;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS175S1200000_51.s0;
        FirstFrameEvent firstFrameEvent = (FirstFrameEvent) aLambdaS175S1200000_51.l1;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onVideoRenderStart(ePPlayController.d, str, firstFrameEvent);
        }
        ((EPPlayController) aLambdaS175S1200000_51.l2).LJIIIIZZ();
        ((EPPlayController) aLambdaS175S1200000_51.l2).l.LJIJJ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS175S1200000_51 aLambdaS175S1200000_51) {
        LynxBackgroundRuntime lynxBackgroundRuntime = ((C1GSN) aLambdaS175S1200000_51.l2).a;
        if (lynxBackgroundRuntime != null) {
            lynxBackgroundRuntime.evaluateJavaScript((String) ((Ref.ObjectRef) aLambdaS175S1200000_51.l1).element, aLambdaS175S1200000_51.s0);
        }
        final C1GSN c1gsn = (C1GSN) aLambdaS175S1200000_51.l2;
        C1802810wuC.LIZ().postDelayed(new Runnable() { // from class: X.1GSK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GSN c1gsn2 = c1gsn;
                if (c1gsn2.k == BackgroundRuntimeState.LOADING) {
                    c1gsn2.LIZ(ErrorType.JS_RUNTIME_READY_TIMEOUT, "客户端超过5秒未收到前端发送的__runtime_ready事件");
                }
            }
        }, 5000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS175S1200000_51 aLambdaS175S1200000_51) {
        LivePromotionListCacheCenter livePromotionListCacheCenter = (LivePromotionListCacheCenter) aLambdaS175S1200000_51.l2;
        Disposable disposableSubscribe = livePromotionListCacheCenter.LJII.LJI(livePromotionListCacheCenter.LIZLLL, aLambdaS175S1200000_51.s0, (Map) aLambdaS175S1200000_51.l1, 22).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51((LivePromotionListCacheCenter) aLambdaS175S1200000_51.l2, 89), 17), new AConsumerS138S0100000_51((Function1) AFLambdaS383S0000000_25.get$arr$(175), 17));
        LivePromotionListCacheCenter livePromotionListCacheCenter2 = (LivePromotionListCacheCenter) aLambdaS175S1200000_51.l2;
        if (EComABUtils.isLiveListMemoryLeakSwitchForDisposable()) {
            Disposable disposable = livePromotionListCacheCenter2.LJIIJ;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            livePromotionListCacheCenter2.LJIIJ = disposableSubscribe;
        } else {
            Intrinsics.checkNotNull(disposableSubscribe);
            DisposableScopeKt.addTo(disposableSubscribe, livePromotionListCacheCenter2.LJIIIIZZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS175S1200000_51(LivePromotionListCacheCenter livePromotionListCacheCenter, LivePromotionListCacheCenter livePromotionListCacheCenter2, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = livePromotionListCacheCenter;
        this.s0 = livePromotionListCacheCenter2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1200000_51(C21453918qs c21453918qs, Error error, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = c21453918qs;
        this.l1 = error;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS175S1200000_51(C1GSN c1gsn, C1GSN c1gsn2, Ref.ObjectRef<String> objectRef, String str) {
        super(0);
        this.$t = str;
        this.l2 = c1gsn;
        this.l1 = c1gsn2;
        this.s0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1200000_51(EPPlayController ePPlayController, String str, FirstFrameEvent firstFrameEvent, int i) {
        super(0);
        this.$t = i;
        this.l2 = ePPlayController;
        this.s0 = str;
        this.l1 = firstFrameEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1200000_51(String str, LivePromotionListPageAdapter livePromotionListPageAdapter, C0OP6 c0op6, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = livePromotionListPageAdapter;
        this.l1 = c0op6;
    }
}
