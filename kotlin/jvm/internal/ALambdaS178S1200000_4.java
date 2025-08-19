package kotlin.jvm.internal;

import X.C1977507i6;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes45.dex */
public class ALambdaS178S1200000_4 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS178S1200000_4 aLambdaS178S1200000_4, Object obj, Object obj2) {
        ((Map) aLambdaS178S1200000_4.l1).put(aLambdaS178S1200000_4.s0, (Bitmap) obj);
        ((CountDownLatch) aLambdaS178S1200000_4.l2).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS178S1200000_4 aLambdaS178S1200000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Context context = (Context) aLambdaS178S1200000_4.l2;
        Aweme aweme = (Aweme) aLambdaS178S1200000_4.l1;
        String eventType = aLambdaS178S1200000_4.s0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1977507i6.LIZ(context, aweme, "co_publish_statement_popup_click", eventType);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS178S1200000_4(Map map, Map<String, Bitmap> map2, String str, CountDownLatch countDownLatch) {
        super(2);
        this.$t = countDownLatch;
        this.l1 = map;
        this.s0 = map2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1200000_4(Context context, Aweme aweme, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = context;
        this.l1 = aweme;
        this.s0 = str;
    }
}
