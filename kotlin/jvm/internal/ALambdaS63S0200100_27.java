package kotlin.jvm.internal;

import X.C03F6;
import X.C03HC;
import X.C1023200ccl;
import X.C1232400i4B;
import X.C1256520ih5;
import X.C1269800j2V;
import X.C1690690tzM;
import X.C21626919dg;
import X.C788130Up6;
import X.InterfaceC1241480iIp;
import X.InterfaceC1269790j2U;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.squareup.wire.Message;
import com.ss.android.ugc.aweme.ab.TopViewPreRenderOpt;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MABaseOptimizeComponent;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPreCreatePlayerWhenNoRecExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class ALambdaS63S0200100_27 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S0200100_27 aLambdaS63S0200100_27) {
        PerfDataManager.LIZIZ(aLambdaS63S0200100_27.j2, (PerfInfoType) aLambdaS63S0200100_27.l0, (Message) aLambdaS63S0200100_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S0200100_27 aLambdaS63S0200100_27) {
        PerfDataManager.LIZIZ(aLambdaS63S0200100_27.j2, (PerfInfoType) aLambdaS63S0200100_27.l0, (Message) aLambdaS63S0200100_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS63S0200100_27 aLambdaS63S0200100_27) {
        boolean z;
        Intent intent;
        InterfaceC1241480iIp interfaceC1241480iIpLIZ;
        boolean zLIZIZ = ((C21626919dg) ((MABaseOptimizeComponent) aLambdaS63S0200100_27.l1).a.getValue()).b.LIZIZ();
        boolean zLIZ = BootLandingServiceImpl.LJIIIZ().LIZ();
        DefaultHomePageFlavorService.LJIJJ().LJIIJ();
        if (!C1232400i4B.LIZ.checkPreloadValid(false) && (interfaceC1241480iIpLIZ = C1023200ccl.LIZIZ.LIZ()) != null) {
            interfaceC1241480iIpLIZ.reset();
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = ((MABaseOptimizeComponent) aLambdaS63S0200100_27.l1).getActivity();
        c788130Up6.getClass();
        InterfaceC1269790j2U interfaceC1269790j2U = (InterfaceC1269790j2U) C788130Up6.LJFF(InterfaceC1269790j2U.class, activity);
        if (interfaceC1269790j2U != null) {
            interfaceC1269790j2U.QA(zLIZIZ, zLIZ, ((MABaseOptimizeComponent) aLambdaS63S0200100_27.l1).LLFZ(aLambdaS63S0200100_27.j2, ((Ref.BooleanRef) aLambdaS63S0200100_27.l0).element));
        }
        DefaultHomePageFlavorService.LJIJJ().LJIIL();
        final MABaseOptimizeComponent mABaseOptimizeComponent = (MABaseOptimizeComponent) aLambdaS63S0200100_27.l1;
        boolean z2 = ((Ref.BooleanRef) aLambdaS63S0200100_27.l0).element;
        mABaseOptimizeComponent.getClass();
        if (!z2 && !SplashAdServices.getSplashAdService().LIZJ() && (intent = mABaseOptimizeComponent.getActivity().getIntent()) != null && TextUtils.equals(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER")) {
            z = true;
        } else {
            z = false;
        }
        if (zLIZ) {
            C1269800j2V.LIZ.getClass();
            C1269800j2V.LIZLLL = z;
            C1256520ih5.LIZ = z;
            if (SplashService.LJJI().LJIIJ() && ((Boolean) TopViewPreRenderOpt.LIZIZ.getValue()).booleanValue()) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MABaseOptimizeComponent$registerSplashPickEndObserver$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                        C03HC.LIZ().LJ.observe(mABaseOptimizeComponent.getActivity(), new C03F6(new ALambdaS911S0100000_27(mABaseOptimizeComponent, 45)), true);
                    }
                });
            } else {
                mABaseOptimizeComponent.LLII(true);
            }
            if (C1256520ih5.LIZIZ(4) && C1256520ih5.LIZ) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJJL();
            } else if (C1256520ih5.LIZIZ(6) && C1256520ih5.LIZ) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iic
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJJL();
                    }
                });
            }
        } else {
            int iIntValue = ((Number) ColdBootPreCreatePlayerWhenNoRecExp.LIZ.getValue()).intValue();
            if (iIntValue >= 0) {
                if (iIntValue == 0) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJJL();
                } else {
                    MainThreadExecutor.INSTANCE.LIZ(iIntValue, new Runnable() { // from class: X.0iie
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJJL();
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0200100_27(MABaseOptimizeComponent mABaseOptimizeComponent, Ref.BooleanRef booleanRef, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = mABaseOptimizeComponent;
        this.l0 = booleanRef;
        this.j2 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS63S0200100_27) (LINE:67305475) kotlin.jvm.internal.ALambdaS63S0200100_27.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS63S0200100_27) (LINE:67305477) kotlin.jvm.internal.ALambdaS63S0200100_27.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS63S0200100_27, kotlin.jvm.internal.Lambda] */
    public ALambdaS63S0200100_27(long j, long j2, PerfInfoType perfInfoType, Message<?, ?> message) {
        long j3;
        Object obj;
        lambda.$t = message;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = perfInfoType;
        ?? lambda = new Lambda(0);
    }
}
