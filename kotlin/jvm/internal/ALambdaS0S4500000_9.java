package kotlin.jvm.internal;

import android.app.Activity;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.servicimpl.inspire.RecordInspireDetailServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS0S4500000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4500000_9 aLambdaS0S4500000_9) {
        ((RecordInspireDetailServiceImpl) aLambdaS0S4500000_9.l8).LJJJJI(aLambdaS0S4500000_9.s1, (ICategory) aLambdaS0S4500000_9.l5, aLambdaS0S4500000_9.s2, (Activity) aLambdaS0S4500000_9.l4, (RecordConfig) aLambdaS0S4500000_9.l7, aLambdaS0S4500000_9.s0, aLambdaS0S4500000_9.s3);
        ((RecordInspireDetailServiceImpl) aLambdaS0S4500000_9.l8).LIZ(false, (AiPortraitModelListResponse) aLambdaS0S4500000_9.l6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4500000_9 aLambdaS0S4500000_9) {
        ((RecordInspireDetailServiceImpl) aLambdaS0S4500000_9.l8).LJJJJI(aLambdaS0S4500000_9.s1, (ICategory) aLambdaS0S4500000_9.l5, aLambdaS0S4500000_9.s2, (Activity) aLambdaS0S4500000_9.l4, (RecordConfig) aLambdaS0S4500000_9.l7, aLambdaS0S4500000_9.s0, aLambdaS0S4500000_9.s3);
        ((RecordInspireDetailServiceImpl) aLambdaS0S4500000_9.l8).LIZ(true, (AiPortraitModelListResponse) aLambdaS0S4500000_9.l6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4500000_9(RecordInspireDetailServiceImpl recordInspireDetailServiceImpl, String str, ICategory iCategory, String str2, Activity activity, RecordConfig recordConfig, String str3, String str4, AiPortraitModelListResponse aiPortraitModelListResponse, int i) {
        super(0);
        this.$t = i;
        this.l8 = recordInspireDetailServiceImpl;
        this.s1 = str;
        this.l5 = iCategory;
        this.s2 = str2;
        this.l4 = activity;
        this.l7 = recordConfig;
        this.s0 = str3;
        this.s3 = str4;
        this.l6 = aiPortraitModelListResponse;
    }
}
