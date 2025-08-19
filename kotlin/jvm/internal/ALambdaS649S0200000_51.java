package kotlin.jvm.internal;

import X.C0OP6;
import X.C2344151Gig;
import X.C2345361Gkd;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.TaskLifecycle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes48.dex */
public class ALambdaS649S0200000_51 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS649S0200000_51(BdpTask bdpTask, BdpTask bdpTask2, Function3<? super TaskLifecycle.LifecycleEvent, ? super TaskLifecycle.State, ? super TaskLifecycle.State, Unit> function3) {
        super(3);
        this.$t = function3;
        this.l1 = bdpTask;
        this.l0 = bdpTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS649S0200000_51(LivePromotionListViewModel livePromotionListViewModel, Context context, int i) {
        super(3);
        this.$t = i;
        this.l1 = livePromotionListViewModel;
        this.l0 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS649S0200000_51 aLambdaS649S0200000_51, Object obj, Object obj2, Object obj3) {
        String productId;
        String str = (String) obj;
        String str2 = (String) obj2;
        BtmModel btmModel = (BtmModel) obj3;
        LivePromotionListViewModel livePromotionListViewModel = (LivePromotionListViewModel) aLambdaS649S0200000_51.l1;
        IPromotionJumpDispatcher iPromotionJumpDispatcher = livePromotionListViewModel.q;
        if (iPromotionJumpDispatcher != null) {
            Context context = (Context) aLambdaS649S0200000_51.l0;
            LiveRoomParams liveRoomParams = (LiveRoomParams) livePromotionListViewModel.hl1().getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            C2345361Gkd c2345361Gkd = ((LivePromotionListViewModel) aLambdaS649S0200000_51.l1).S;
            C0OP6 c0op6Invoke = c2345361Gkd.e.invoke();
            C0OP6 c0op6LJJLJLI = C2344151Gig.LIZJ(c2345361Gkd.h.invoke(), c2345361Gkd.getRoomId()).LJJIIJ().LJJIJL().LJJLJLI();
            if (c0op6LJJLJLI != null) {
                c0op6Invoke = c0op6LJJLJLI;
            }
            List<String> promotionIds = null;
            if (c0op6Invoke != null) {
                productId = c0op6Invoke.getProductId();
            } else {
                productId = null;
            }
            PromotionCategory promotionCategoryCl1 = ((LivePromotionListViewModel) aLambdaS649S0200000_51.l1).cl1();
            if (promotionCategoryCl1 != null) {
                promotionIds = promotionCategoryCl1.getPromotionIds();
            }
            iPromotionJumpDispatcher.openMall(context, liveRoomParams, productId, str, btmModel, promotionIds, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS649S0200000_51 aLambdaS649S0200000_51, Object obj, Object obj2, Object obj3) {
        TaskLifecycle.LifecycleEvent event = (TaskLifecycle.LifecycleEvent) obj;
        TaskLifecycle.State oldState = (TaskLifecycle.State) obj2;
        TaskLifecycle.State newState = (TaskLifecycle.State) obj3;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        String str = ((BdpTask) aLambdaS649S0200000_51.l1).debugTag;
        if (str != null && str.length() != 0 && DebugUtil.DEBUGLOG) {
            String str2 = ((BdpTask) aLambdaS649S0200000_51.l1).debugTag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpTask taskId:");
            sb.append(((BdpTask) aLambdaS649S0200000_51.l1).taskId);
            sb.append(" lifecycle event:");
            sb.append(event.getName());
            BdpLogger.d(str2, StringBuilderCache.release(sb));
        }
        BdpPool.INSTANCE.updateLifecycle$bdp_infrastructure_release(((BdpTask) aLambdaS649S0200000_51.l1).taskId);
        Function3 function3 = (Function3) aLambdaS649S0200000_51.l0;
        if (function3 != null) {
            function3.invoke(event, oldState, newState);
        }
        return Unit.INSTANCE;
    }
}
