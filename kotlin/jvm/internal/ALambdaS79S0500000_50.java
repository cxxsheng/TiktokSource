package kotlin.jvm.internal;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.rts.foundation.Promise;
import com.bytedance.rts.foundation.PromiseStates;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes47.dex */
public class ALambdaS79S0500000_50 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S0500000_50 aLambdaS79S0500000_50, Object obj, Object obj2, Object obj3) {
        String checkType = (String) obj;
        ((Number) obj2).longValue();
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        BaseLibDependImpl baseLibDependImpl = (BaseLibDependImpl) aLambdaS79S0500000_50.l4;
        Activity activity = (Activity) aLambdaS79S0500000_50.l0;
        Intent intent = (Intent) aLambdaS79S0500000_50.l2;
        VideoComposer videoComposer = (VideoComposer) aLambdaS79S0500000_50.l3;
        IExternalService iExternalService = (IExternalService) aLambdaS79S0500000_50.l1;
        baseLibDependImpl.getClass();
        BaseLibDependImpl.LIZLLL(activity, intent, videoComposer, iExternalService);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S0500000_50 aLambdaS79S0500000_50, Object obj, Object obj2, Object obj3) {
        String checkType = (String) obj;
        ((Number) obj2).longValue();
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = (MiniGameBaseLibDependImpl) aLambdaS79S0500000_50.l4;
        Activity activity = (Activity) aLambdaS79S0500000_50.l0;
        Intent intent = (Intent) aLambdaS79S0500000_50.l2;
        VideoComposer videoComposer = (VideoComposer) aLambdaS79S0500000_50.l3;
        IExternalService iExternalService = (IExternalService) aLambdaS79S0500000_50.l1;
        miniGameBaseLibDependImpl.getClass();
        MiniGameBaseLibDependImpl.LIZJ(activity, intent, videoComposer, iExternalService);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S0500000_50 aLambdaS79S0500000_50, Object obj, Object obj2, Object obj3) {
        PromiseStates state = (PromiseStates) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            PromiseStates promiseStates = PromiseStates.RESOLVED;
            if (state == promiseStates) {
                if (obj2 == null) {
                    ((Function1) aLambdaS79S0500000_50.l4).invoke(null);
                } else {
                    ((Function1) aLambdaS79S0500000_50.l4).invoke(obj2);
                }
            } else {
                Function1 function1 = (Function1) aLambdaS79S0500000_50.l1;
                if (function1 != null) {
                    Function1 function12 = (Function1) aLambdaS79S0500000_50.l4;
                    Intrinsics.checkNotNull(obj3);
                    function12.invoke(function1.invoke(obj3));
                }
                Function1 function13 = (Function1) aLambdaS79S0500000_50.l2;
                if (function13 != null) {
                    Intrinsics.checkNotNull(obj3);
                    ((Promise) function13.invoke(obj3)).then((Function1) aLambdaS79S0500000_50.l4, (Function1) aLambdaS79S0500000_50.l3);
                }
                Promise promise = (Promise) aLambdaS79S0500000_50.l0;
                if (promise.LIZ == PromiseStates.REJECTED) {
                    promise.LIZ = promiseStates;
                }
            }
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.b.rts.fou.Promise$catchInside$1$1", "inv1", "java/lang/Error", ProfileManager.VERSION);
            ((Function1) aLambdaS79S0500000_50.l3).invoke(e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0500000_50(MiniGameBaseLibDependImpl miniGameBaseLibDependImpl, Activity activity, Intent intent, VideoComposer videoComposer, IExternalService iExternalService, int i) {
        super(3);
        this.$t = i;
        this.l4 = miniGameBaseLibDependImpl;
        this.l0 = activity;
        this.l2 = intent;
        this.l3 = videoComposer;
        this.l1 = iExternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0500000_50(BaseLibDependImpl baseLibDependImpl, Activity activity, Intent intent, VideoComposer videoComposer, IExternalService iExternalService, int i) {
        super(3);
        this.$t = i;
        this.l4 = baseLibDependImpl;
        this.l0 = activity;
        this.l2 = intent;
        this.l3 = videoComposer;
        this.l1 = iExternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S0500000_50(Function1 function1, Function1<? super T, Unit> function12, Function1<Object, ? extends T> function13, Function1<Object, ? extends Promise<? extends T>> function14, Function1<Object, Unit> function15, Promise<? extends T> promise) {
        super(3);
        this.$t = promise;
        this.l4 = function1;
        this.l1 = function12;
        this.l2 = function13;
        this.l3 = function14;
        this.l0 = function15;
    }
}
