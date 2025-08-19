package kotlin.jvm.internal;

import X.AbstractC2210621BXd;
import X.AbstractC2383301IBh;
import X.C1FJM;
import X.C2210701BXl;
import X.C2313031FZa;
import android.content.res.Resources;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS3S2110100_50 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2110100_50 aLambdaS3S2110100_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AbstractC2383301IBh) aLambdaS3S2110100_50.l2).LIZIZ());
        creativeMobEvent.appendParam("data_type", ((AbstractC2383301IBh) aLambdaS3S2110100_50.l2).LJIILIIL());
        creativeMobEvent.appendParam("tag", aLambdaS3S2110100_50.s1);
        creativeMobEvent.appendParam("duration", aLambdaS3S2110100_50.j4);
        creativeMobEvent.appendParam("is_success", ObjectExtKt.toInt(aLambdaS3S2110100_50.z3));
        creativeMobEvent.appendParam("error_reason", aLambdaS3S2110100_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2110100_50 aLambdaS3S2110100_50, Object obj) {
        long jLongValue;
        String stickerId;
        int iIntValue;
        AwemeDraftModel awemeDraftModelLJJIJ;
        Long createdTime;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AIGCStickerModel aigcStickerModel = null;
        IAVDraftService iAVDraftServiceDraftService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService();
        Keva keva = C2313031FZa.LIZ;
        AwemeDraft awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(1, C2313031FZa.LIZIZ(aLambdaS3S2110100_50.s1));
        if (awemeDraftQueryDraft != null && (awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ()) != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null && (createdTime = aigcStickerModel.getCreatedTime()) != null) {
            jLongValue = createdTime.longValue();
        } else {
            jLongValue = 0;
        }
        long j = 1000;
        long jCurrentTimeMillis = (System.currentTimeMillis() - jLongValue) / j;
        long jCurrentTimeMillis2 = (System.currentTimeMillis() - aLambdaS3S2110100_50.j4) / j;
        creativeMobEvent.appendParam("status_code", !aLambdaS3S2110100_50.z3 ? 1 : 0);
        creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
        creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
        String str = "";
        if (aigcStickerModel == null || (stickerId = aigcStickerModel.getStickerId()) == null) {
            stickerId = "";
        }
        creativeMobEvent.appendParam("sticker_id", stickerId);
        creativeMobEvent.appendParam("task_id", aLambdaS3S2110100_50.s1);
        Integer num = (Integer) aLambdaS3S2110100_50.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        creativeMobEvent.appendParam("errorCode", iIntValue);
        String str2 = aLambdaS3S2110100_50.s0;
        if (str2 != null) {
            str = str2;
        }
        creativeMobEvent.appendParam("errorMsg", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2110100_50 aLambdaS3S2110100_50, Object obj) throws Resources.NotFoundException, NumberFormatException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S2110100_50.j4;
        C2210701BXl c2210701BXl = C2210701BXl.LIZJ;
        String str = ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).r;
        String str2 = aLambdaS3S2110100_50.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play lottie failed, tab selected:");
        sb.append(aLambdaS3S2110100_50.z3);
        sb.append(". error:");
        sb.append(throwable.getMessage());
        AbstractC2210621BXd.LJFF(c2210701BXl, str, jCurrentTimeMillis, str2, StringBuilderCache.release(sb), true);
        ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).LJJIIJZLJL(HomeTabLottieMobHelper.LottieError.PLAY_FAILED);
        ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).LJIJ(-1);
        if (aLambdaS3S2110100_50.z3) {
            ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).H.put(aLambdaS3S2110100_50.s1, Boolean.FALSE);
            C1FJM c1fjm = ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).z;
            if (c1fjm != null) {
                c1fjm.LJIIIZ(2, throwable, aLambdaS3S2110100_50.s0, false);
            }
        } else {
            ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).I.put(aLambdaS3S2110100_50.s1, Boolean.FALSE);
            C1FJM c1fjm2 = ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).z;
            if (c1fjm2 != null) {
                c1fjm2.LJIIIZ(3, throwable, aLambdaS3S2110100_50.s0, false);
            }
        }
        ((HomeTopTabItemViewDelegate) aLambdaS3S2110100_50.l2).LJJIJLIJ(0, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2110100_50(boolean z, long j, HomeTopTabItemViewDelegate homeTopTabItemViewDelegate, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.j4 = j;
        this.l2 = homeTopTabItemViewDelegate;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2110100_50(AbstractC2383301IBh abstractC2383301IBh, String str, long j, boolean z, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = abstractC2383301IBh;
        this.s1 = str;
        this.j4 = j;
        this.z3 = z;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2110100_50(String str, long j, boolean z, Integer num, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.j4 = j;
        this.z3 = z;
        this.l2 = num;
        this.s0 = str2;
    }
}
