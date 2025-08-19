package kotlin.jvm.internal;

import X.C412490Fzg;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.ad.feed.twist.FeedTwistComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.TwistInfo;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendantManager;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class ALambdaS67S0210000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S0210000_44 aLambdaS67S0210000_44, Object obj) {
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            ((FeedTwistComponent) aLambdaS67S0210000_44.l1).LJJLJ();
        } else {
            FeedTwistComponent feedTwistComponent = (FeedTwistComponent) aLambdaS67S0210000_44.l1;
            String liveGuideText = ((TwistInfo) aLambdaS67S0210000_44.l0).getLiveGuideText();
            if (liveGuideText != null) {
                str = liveGuideText;
            }
            feedTwistComponent.f8505O = str;
            ((FeedTwistComponent) aLambdaS67S0210000_44.l1).LJJLIL(aLambdaS67S0210000_44.z2, (TwistInfo) aLambdaS67S0210000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS67S0210000_44 aLambdaS67S0210000_44, Object obj) {
        FeedAdRewardLynxPendant.State state;
        String aid;
        Integer numValueOf;
        FeedAdRewardLynxPendant it = (FeedAdRewardLynxPendant) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((FeedAdRewardLynxPendantManager) aLambdaS67S0210000_44.l1).a;
        boolean z = aLambdaS67S0210000_44.z2;
        C412490Fzg c412490Fzg = (C412490Fzg) aLambdaS67S0210000_44.l0;
        it.getClass();
        if (z) {
            state = FeedAdRewardLynxPendant.State.SUCCESS;
        } else {
            state = FeedAdRewardLynxPendant.State.FAIL;
        }
        String strLIZIZ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (c412490Fzg != null) {
            numValueOf = Integer.valueOf(c412490Fzg.LIZ());
            strLIZIZ = c412490Fzg.LIZIZ();
        } else {
            numValueOf = null;
        }
        it.LJFF(state, aid, numValueOf, strLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S0210000_44 aLambdaS67S0210000_44, Object obj) {
        int iIntValue;
        String stickerId;
        String taskId;
        int iIntValue2;
        String errorMsg;
        Integer errorCode;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", !aLambdaS67S0210000_44.z2 ? 1 : 0);
        Integer num = (Integer) aLambdaS67S0210000_44.l1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 2;
        }
        creativeMobEvent.appendParam("complete", iIntValue);
        AIGCStickerModel aIGCStickerModel = (AIGCStickerModel) aLambdaS67S0210000_44.l0;
        String str = "";
        if (aIGCStickerModel == null || (stickerId = aIGCStickerModel.getStickerId()) == null) {
            stickerId = "";
        }
        creativeMobEvent.appendParam("sticker_id", stickerId);
        AIGCStickerModel aIGCStickerModel2 = (AIGCStickerModel) aLambdaS67S0210000_44.l0;
        if (aIGCStickerModel2 == null || (taskId = aIGCStickerModel2.getTaskId()) == null) {
            taskId = "";
        }
        creativeMobEvent.appendParam("task_id", taskId);
        AIGCStickerModel aIGCStickerModel3 = (AIGCStickerModel) aLambdaS67S0210000_44.l0;
        if (aIGCStickerModel3 != null && (errorCode = aIGCStickerModel3.getErrorCode()) != null) {
            iIntValue2 = errorCode.intValue();
        } else {
            iIntValue2 = -1;
        }
        creativeMobEvent.appendParam("errorCode", iIntValue2);
        AIGCStickerModel aIGCStickerModel4 = (AIGCStickerModel) aLambdaS67S0210000_44.l0;
        if (aIGCStickerModel4 != null && (errorMsg = aIGCStickerModel4.getErrorMsg()) != null) {
            str = errorMsg;
        }
        creativeMobEvent.appendParam("errorMsg", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0210000_44(FeedAdRewardLynxPendantManager feedAdRewardLynxPendantManager, boolean z, C412490Fzg c412490Fzg, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedAdRewardLynxPendantManager;
        this.z2 = z;
        this.l0 = c412490Fzg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0210000_44(FeedTwistComponent feedTwistComponent, TwistInfo twistInfo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedTwistComponent;
        this.l0 = twistInfo;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0210000_44(boolean z, Integer num, AIGCStickerModel aIGCStickerModel, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = num;
        this.l0 = aIGCStickerModel;
    }
}
