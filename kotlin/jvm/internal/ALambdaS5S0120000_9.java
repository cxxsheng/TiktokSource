package kotlin.jvm.internal;

import X.C676260QXt;
import X.C677850Qbc;
import X.C817760Vvn;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS5S0120000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0120000_9 aLambdaS5S0120000_9, Object obj) {
        String strLJFF;
        Function0 dismissCallback = (Function0) obj;
        Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
        Integer taskStatus = ((IAIGCLoraService.MultiPortraitTaskDetail) aLambdaS5S0120000_9.l0).getTaskStatus();
        int value = AiGenerationTaskStatusEnum.AiMultiPortraitTaskStatusInitiated.getValue();
        if (taskStatus != null && taskStatus.intValue() == value) {
            if (aLambdaS5S0120000_9.z2 && aLambdaS5S0120000_9.z1) {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11039d);
            } else {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11039c);
            }
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = strLJFF;
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(validTopActivity, c677850Qbc).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0120000_9 aLambdaS5S0120000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((PublishData) aLambdaS5S0120000_9.l0).getCreationId());
        creativeMobEvent.appendParam("content_source", ((PublishData) aLambdaS5S0120000_9.l0).getMobData().getContentSource());
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS5S0120000_9.l0).getMobData().getContentType());
        creativeMobEvent.appendParam("shoot_way", ((PublishData) aLambdaS5S0120000_9.l0).getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("file_exist", aLambdaS5S0120000_9.z1 ? 1 : 0);
        creativeMobEvent.appendParam("draft_from", aLambdaS5S0120000_9.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0120000_9(PublishData publishData, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishData;
        this.z1 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0120000_9(IAIGCLoraService.MultiPortraitTaskDetail multiPortraitTaskDetail, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiPortraitTaskDetail;
        this.z2 = z;
        this.z1 = z2;
    }
}
