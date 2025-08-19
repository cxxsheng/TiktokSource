package kotlin.jvm.internal;

import X.C21561819Jt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class ALambdaS49S0200100_44 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0200100_44 aLambdaS49S0200100_44, Object obj) {
        String stickerId;
        String strValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("task_id", ((C21561819Jt) aLambdaS49S0200100_44.l1).LIZJ());
        AIGCStickerModel aIGCStickerModel = (AIGCStickerModel) aLambdaS49S0200100_44.l0;
        if (aIGCStickerModel != null) {
            stickerId = aIGCStickerModel.getStickerId();
        } else {
            stickerId = null;
        }
        creativeMobEvent.appendParam("prop_id", stickerId);
        creativeMobEvent.appendParam("duration", aLambdaS49S0200100_44.j2);
        if (Intrinsics.areEqual(((C21561819Jt) aLambdaS49S0200100_44.l1).LIZLLL(), Boolean.TRUE)) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(((C21561819Jt) aLambdaS49S0200100_44.l1).LIZ());
        }
        creativeMobEvent.appendParam("status_code", strValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0200100_44 aLambdaS49S0200100_44, Object obj) {
        String stickerId;
        int iIntValue;
        String errorMsg;
        Integer errorCode;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", !Intrinsics.areEqual(((C21561819Jt) aLambdaS49S0200100_44.l1).LIZLLL(), Boolean.TRUE) ? 1 : 0);
        AIGCStickerModel aIGCStickerModel = (AIGCStickerModel) aLambdaS49S0200100_44.l0;
        String str = "";
        if (aIGCStickerModel == null || (stickerId = aIGCStickerModel.getStickerId()) == null) {
            stickerId = "";
        }
        creativeMobEvent.appendParam("sticker_id", stickerId);
        creativeMobEvent.appendParam("task_id", ((C21561819Jt) aLambdaS49S0200100_44.l1).LIZJ());
        creativeMobEvent.appendParam("total_duration", aLambdaS49S0200100_44.j2);
        AIGCStickerModel aIGCStickerModel2 = (AIGCStickerModel) aLambdaS49S0200100_44.l0;
        if (aIGCStickerModel2 != null && (errorCode = aIGCStickerModel2.getErrorCode()) != null) {
            iIntValue = errorCode.intValue();
        } else {
            iIntValue = -1;
        }
        creativeMobEvent.appendParam("errorCode", iIntValue);
        AIGCStickerModel aIGCStickerModel3 = (AIGCStickerModel) aLambdaS49S0200100_44.l0;
        if (aIGCStickerModel3 != null && (errorMsg = aIGCStickerModel3.getErrorMsg()) != null) {
            str = errorMsg;
        }
        creativeMobEvent.appendParam("errorMsg", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0200100_44(C21561819Jt c21561819Jt, AIGCStickerModel aIGCStickerModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c21561819Jt;
        this.l0 = aIGCStickerModel;
        this.j2 = j;
    }
}
