package kotlin.jvm.internal;

import X.AbstractC2354141Gyn;
import X.C2353921GyR;
import X.C2353931GyS;
import X.C2354121Gyl;
import X.C2354131Gym;
import X.C622090OLk;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class ALambdaS47S1400000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S1400000_51 aLambdaS47S1400000_51) {
        AbstractC2354141Gyn abstractC2354141Gyn = (AbstractC2354141Gyn) aLambdaS47S1400000_51.l4;
        C2353931GyS c2353931GyS = (C2353931GyS) aLambdaS47S1400000_51.l2;
        abstractC2354141Gyn.LIZ(c2353931GyS, new ALambdaS74S1300000_51(c2353931GyS, (C2353931GyS) aLambdaS47S1400000_51.l1, (Function0<Unit>) aLambdaS47S1400000_51.s0, (String) aLambdaS47S1400000_51.l3, (Function1<? super C2354121Gyl, Unit>) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S1400000_51 aLambdaS47S1400000_51) {
        AbstractC2354141Gyn abstractC2354141Gyn = (AbstractC2354141Gyn) aLambdaS47S1400000_51.l2;
        C2353921GyR c2353921GyR = (C2353921GyR) aLambdaS47S1400000_51.l3;
        abstractC2354141Gyn.LIZ(c2353921GyR, new ALambdaS74S1300000_51(c2353921GyR, (C2353921GyR) aLambdaS47S1400000_51.s0, (String) aLambdaS47S1400000_51.l1, (Function0<Unit>) aLambdaS47S1400000_51.l4, (Function1<? super C2354131Gym, Unit>) 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S1400000_51 aLambdaS47S1400000_51) {
        LiveRoomParams liveRoomParams;
        IronPromotionListBackgroundView ironPromotionListBackgroundView = (IronPromotionListBackgroundView) aLambdaS47S1400000_51.l4;
        IPromotionJumpDispatcher iPromotionJumpDispatcher = ironPromotionListBackgroundView.n;
        if (iPromotionJumpDispatcher != null) {
            Context context = ironPromotionListBackgroundView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C622090OLk c622090OLk = (C622090OLk) aLambdaS47S1400000_51.l3;
            if (c622090OLk != null) {
                liveRoomParams = (LiveRoomParams) c622090OLk.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            } else {
                liveRoomParams = null;
            }
            iPromotionJumpDispatcher.openMall(context, liveRoomParams, null, (String) ((Ref.ObjectRef) aLambdaS47S1400000_51.l2).element, (BtmModel) aLambdaS47S1400000_51.l1, null, aLambdaS47S1400000_51.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S1400000_51(IronPromotionListBackgroundView ironPromotionListBackgroundView, IronPromotionListBackgroundView ironPromotionListBackgroundView2, C622090OLk c622090OLk, Ref.ObjectRef<String> objectRef, BtmModel btmModel, String str) {
        super(0);
        this.$t = str;
        this.l4 = ironPromotionListBackgroundView;
        this.l3 = ironPromotionListBackgroundView2;
        this.l2 = c622090OLk;
        this.l1 = objectRef;
        this.s0 = btmModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S1400000_51(AbstractC2354141Gyn abstractC2354141Gyn, AbstractC2354141Gyn<C2353921GyR, C2354131Gym> abstractC2354141Gyn2, C2353921GyR c2353921GyR, String str, Function0<Unit> function0, Function1<? super C2354131Gym, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = abstractC2354141Gyn;
        this.l3 = abstractC2354141Gyn2;
        this.s0 = c2353921GyR;
        this.l1 = str;
        this.l4 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S1400000_51(AbstractC2354141Gyn abstractC2354141Gyn, AbstractC2354141Gyn<C2353931GyS, C2354121Gyl> abstractC2354141Gyn2, C2353931GyS c2353931GyS, Function0<Unit> function0, String str, Function1<? super C2354121Gyl, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l4 = abstractC2354141Gyn;
        this.l2 = abstractC2354141Gyn2;
        this.l1 = c2353931GyS;
        this.s0 = function0;
        this.l3 = str;
    }
}
