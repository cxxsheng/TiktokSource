package kotlin.jvm.internal;

import X.C0GE0;
import X.C1G59;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageParam;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationSlotState;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class ALambdaS103S0201000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS103S0201000_9 aLambdaS103S0201000_9) {
        ((Function2) aLambdaS103S0201000_9.l1).invoke((GenericEffectCategoryModel) aLambdaS103S0201000_9.l0, Integer.valueOf(aLambdaS103S0201000_9.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS103S0201000_9 aLambdaS103S0201000_9) {
        InfiniAICreationComponent infiniAICreationComponent = (InfiniAICreationComponent) aLambdaS103S0201000_9.l1;
        infiniAICreationComponent.D1(new ALambdaS103S0201000_9(infiniAICreationComponent, (Effect) aLambdaS103S0201000_9.l0, aLambdaS103S0201000_9.i2, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS103S0201000_9 aLambdaS103S0201000_9) {
        Intent intent = new Intent((FragmentActivity) aLambdaS103S0201000_9.l0, (Class<?>) CoCreatorEditActivity.class);
        intent.putExtra("param_content", (ICoCreatorEditActivityLauncher$PageParam) aLambdaS103S0201000_9.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((FragmentActivity) aLambdaS103S0201000_9.l0, intent, aLambdaS103S0201000_9.i2);
        ((FragmentActivity) aLambdaS103S0201000_9.l0).overridePendingTransition(R.anim.bottom_in, R.anim.activity_no_anim);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS103S0201000_9 aLambdaS103S0201000_9) throws JSONException {
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).t0((Effect) aLambdaS103S0201000_9.l0, false);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).O1(aLambdaS103S0201000_9.i2);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).A1(aLambdaS103S0201000_9.i2, true, AICreationSlotState.LOADING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS103S0201000_9 aLambdaS103S0201000_9) {
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).Q.compareAndSet(false, true);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).dq0(null, false, "", "", false, false);
        InfiniAICreationComponent infiniAICreationComponent = (InfiniAICreationComponent) aLambdaS103S0201000_9.l1;
        infiniAICreationComponent.D1(new ALambdaS103S0201000_9(infiniAICreationComponent, (Effect) aLambdaS103S0201000_9.l0, aLambdaS103S0201000_9.i2, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS103S0201000_9 aLambdaS103S0201000_9) throws JSONException {
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).Q.compareAndSet(false, true);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).dq0(null, false, "", "", false, false);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).t0((Effect) aLambdaS103S0201000_9.l0, false);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).O1(aLambdaS103S0201000_9.i2);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).A1(aLambdaS103S0201000_9.i2, true, AICreationSlotState.LOADING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS103S0201000_9 aLambdaS103S0201000_9) throws JSONException {
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).t0((Effect) aLambdaS103S0201000_9.l0, false);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).O1(aLambdaS103S0201000_9.i2);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).A1(aLambdaS103S0201000_9.i2, false, AICreationSlotState.LOADING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS103S0201000_9 aLambdaS103S0201000_9) throws JSONException {
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).t0((Effect) aLambdaS103S0201000_9.l0, false);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).O1(aLambdaS103S0201000_9.i2);
        ((InfiniAICreationComponent) aLambdaS103S0201000_9.l1).A1(aLambdaS103S0201000_9.i2, false, AICreationSlotState.LOADING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS103S0201000_9 aLambdaS103S0201000_9) {
        for (AICreationTaskInfo aICreationTaskInfo : (List) aLambdaS103S0201000_9.l1) {
            if (AIGCRetryConfig.LIZ()) {
                if (aICreationTaskInfo.getTaskStatus() == 3) {
                    aICreationTaskInfo.setTaskStatus(4);
                }
                aICreationTaskInfo.LJFF(1, false);
            } else {
                aICreationTaskInfo.setTaskStatus(4);
            }
        }
        AICreationQueueServiceImpl.LIZ.updateTaskInfoStatus(CollectionsKt__CollectionsJVMKt.listOf((AICreationTaskInfo) aLambdaS103S0201000_9.l0));
        AICreationQueueMobHelper.LJIIIIZZ((AICreationTaskInfo) aLambdaS103S0201000_9.l0, true, aLambdaS103S0201000_9.i2);
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inner push onShow, taskId = ");
        sb.append(((AICreationTaskInfo) aLambdaS103S0201000_9.l0).getTaskId());
        sb.append(", taskStatus = ");
        sb.append(((AICreationTaskInfo) aLambdaS103S0201000_9.l0).getTaskStatus());
        C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0201000_9(FragmentActivity fragmentActivity, ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParam, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = fragmentActivity;
        this.l1 = iCoCreatorEditActivityLauncher$PageParam;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0201000_9(Function2 function2, Function2<? super GenericEffectCategoryModel, ? super Integer, Unit> function22, GenericEffectCategoryModel genericEffectCategoryModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = function2;
        this.l0 = function22;
        this.i2 = genericEffectCategoryModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0201000_9(InfiniAICreationComponent infiniAICreationComponent, Effect effect, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = infiniAICreationComponent;
        this.l0 = effect;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S0201000_9(List list, List<AICreationTaskInfo> list2, AICreationTaskInfo aICreationTaskInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = list;
        this.l0 = list2;
        this.i2 = aICreationTaskInfo;
    }
}
