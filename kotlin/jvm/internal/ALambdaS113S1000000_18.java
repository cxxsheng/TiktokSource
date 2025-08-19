package kotlin.jvm.internal;

import X.C0TT3;
import X.C0TT5;
import X.C0TT8;
import X.C0TTA;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS113S1000000_18 extends Lambda implements Function0 {
    public final int $t;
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
                return this.s0;
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        throw new IllegalStateException(aLambdaS113S1000000_18.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        return Integer.valueOf(Intrinsics.areEqual(aLambdaS113S1000000_18.s0, "flashback") ? 1 : 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        return Integer.valueOf(Intrinsics.areEqual(aLambdaS113S1000000_18.s0, "pub_anniversary_recall") ? 1 : 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        int i;
        if (StringExtKt.isNotNullOrEmpty(aLambdaS113S1000000_18.s0) && !Intrinsics.areEqual(aLambdaS113S1000000_18.s0, "flash_mob")) {
            i = 1;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        int i;
        if (!Intrinsics.areEqual(aLambdaS113S1000000_18.s0, "random_day_recall") && !Intrinsics.areEqual(aLambdaS113S1000000_18.s0, "memories_recall")) {
            i = 0;
        } else {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: ");
        sb.append(aLambdaS113S1000000_18.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop: ");
        sb.append(aLambdaS113S1000000_18.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS113S1000000_18 aLambdaS113S1000000_18) {
        IIMMainProxy imMainProxy;
        C0TT3 c0tt3 = C0TT3.LIZ;
        String innerPushEnterFrom = aLambdaS113S1000000_18.s0;
        if (innerPushEnterFrom == null && ((imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy()) == null || (innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom()) == null)) {
            innerPushEnterFrom = "personal_homepage";
        }
        c0tt3.getClass();
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            validTopActivity = ActivityStack.getResumedActivity();
        }
        C0TT5 c0tt5 = C0TT3.LIZJ;
        if (c0tt5 != null) {
            C0TT3.LIZJ = null;
            C0TTA c0ttaLIZJ = C0TT3.LIZJ(validTopActivity, "已保存至个人主页草稿箱", "save_success", c0tt5, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "save_draft_snack_bar"), TuplesKt.to("shoot_way", "save_draft_snack_bar"), TuplesKt.to("enter_from", innerPushEnterFrom)), null);
            if (c0ttaLIZJ != null) {
                ((C0TT8) c0ttaLIZJ).show();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1000000_18(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
