package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS17S2000000_1 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S2000000_1 aLambdaS17S2000000_1, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyPendantGuideShow guideName:");
        sb.append(aLambdaS17S2000000_1.s0);
        sb.append(" guideType:");
        sb.append(aLambdaS17S2000000_1.s1);
        sb.append(" success");
        campaignLogger.i("DyDataAssistantService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S2000000_1 aLambdaS17S2000000_1, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyPendantGuideShow guideName:");
        sb.append(aLambdaS17S2000000_1.s0);
        sb.append(" guideType:");
        sb.append(aLambdaS17S2000000_1.s1);
        sb.append(" fail");
        campaignLogger.i("DyDataAssistantService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S2000000_1(String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
