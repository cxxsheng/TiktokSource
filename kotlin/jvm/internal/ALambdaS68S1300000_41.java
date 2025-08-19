package kotlin.jvm.internal;

import X.C0X2F;
import X.C1745020vOz;
import X.C20461814vF;
import android.widget.LinearLayout;
import com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.ss.android.ugc.aweme.notification.general.view.GeneralNotificationButtonView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public class ALambdaS68S1300000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S1300000_41 aLambdaS68S1300000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        LuckyDogLogger.i(ActionTaskManager.b, "发生unique冲突, 忽略新任务, 继续老任务");
        String str = aLambdaS68S1300000_41.s0;
        if (str == null) {
            str = "host";
        }
        ActionTaskModel actionTaskModel = (ActionTaskModel) aLambdaS68S1300000_41.l3;
        actionTaskManager.getClass();
        ActionTaskManager.LJJIIZI(str, "unique_conflict", actionTaskModel);
        ((Ref.BooleanRef) aLambdaS68S1300000_41.l1).element = true;
        ((BaseActionTaskExecutor) aLambdaS68S1300000_41.l2).onNewTaskIgnoredByUniqueConflict((ActionTaskModel) aLambdaS68S1300000_41.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS68S1300000_41 aLambdaS68S1300000_41, Object obj) {
        int iLIZIZ;
        C20461814vF c20461814vF = (C20461814vF) obj;
        if (c20461814vF.LIZJ() == 0) {
            iLIZIZ = c20461814vF.LIZIZ();
        } else {
            LinearLayout linearLayout = (LinearLayout) aLambdaS68S1300000_41.l2;
            String strLJI = c20461814vF.LJI();
            if (strLJI != null && StringExtKt.isNotNullOrEmpty(strLJI)) {
                C1745020vOz.LIZJ(linearLayout.getContext(), strLJI, 12);
            }
            iLIZIZ = 2;
        }
        ((GeneralNotificationButtonView) aLambdaS68S1300000_41.l3).LIZJ(iLIZIZ, (C0X2F) aLambdaS68S1300000_41.l1, aLambdaS68S1300000_41.s0, c20461814vF.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S1300000_41 aLambdaS68S1300000_41, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            RestoreDeletedConvListHandler restoreDeletedConvListHandler = (RestoreDeletedConvListHandler) aLambdaS68S1300000_41.l3;
            String str = RestoreDeletedConvListHandler.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("恢复失败_step_cid=");
            sb.append(aLambdaS68S1300000_41.s0);
            sb.append("_cursor=");
            sb.append(((RestoreDeletedConvListHandler) aLambdaS68S1300000_41.l3).g);
            sb.append("_本地会话消息为空、单链拉取失败");
            restoreDeletedConvListHandler.logi(str, StringBuilderCache.release(sb));
            ((Function1) aLambdaS68S1300000_41.l1).invoke(Boolean.FALSE);
        } else {
            ((Runnable) aLambdaS68S1300000_41.l2).run();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S1300000_41(String str, ActionTaskModel actionTaskModel, Ref.BooleanRef booleanRef, BaseActionTaskExecutor baseActionTaskExecutor, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = actionTaskModel;
        this.l1 = booleanRef;
        this.l2 = baseActionTaskExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S1300000_41(GeneralNotificationButtonView generalNotificationButtonView, C0X2F c0x2f, String str, LinearLayout linearLayout, int i) {
        super(1);
        this.$t = i;
        this.l3 = generalNotificationButtonView;
        this.l1 = c0x2f;
        this.s0 = str;
        this.l2 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S1300000_41(RestoreDeletedConvListHandler restoreDeletedConvListHandler, RestoreDeletedConvListHandler restoreDeletedConvListHandler2, String str, Function1<? super Boolean, Unit> function1, Runnable runnable) {
        super(1);
        this.$t = runnable;
        this.l3 = restoreDeletedConvListHandler;
        this.s0 = restoreDeletedConvListHandler2;
        this.l1 = str;
        this.l2 = function1;
    }
}
