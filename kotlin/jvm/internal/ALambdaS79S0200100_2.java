package kotlin.jvm.internal;

import X.C1854550yFe;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ALambdaS79S0200100_2 extends Lambda implements Function3 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0200100_2(long j, ChatCleanStorageActivity chatCleanStorageActivity, Bundle bundle, int i) {
        super(3);
        this.$t = i;
        this.j2 = j;
        this.l1 = chatCleanStorageActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0200100_2(Ref.LongRef longRef, CountDownLatch countDownLatch, long j, int i) {
        super(3);
        this.$t = i;
        this.l1 = longRef;
        this.l0 = countDownLatch;
        this.j2 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S0200100_2 aLambdaS79S0200100_2, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj2).longValue();
        long jLongValue2 = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((List) obj, "<unused var>");
        ((Ref.LongRef) aLambdaS79S0200100_2.l1).element = jLongValue;
        ((CountDownLatch) aLambdaS79S0200100_2.l0).countDown();
        C1854550yFe.LJJJJJL(System.currentTimeMillis() - aLambdaS79S0200100_2.j2, jLongValue, jLongValue2, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S0200100_2 aLambdaS79S0200100_2, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        long jLongValue = ((Number) obj2).longValue();
        long jLongValue2 = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(list, "list");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS79S0200100_2.j2;
        C1854550yFe.LJJJJJL(jCurrentTimeMillis, jLongValue, jLongValue2, true);
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the totalSize ");
        sb.append(jLongValue);
        sb.append(" duration ");
        sb.append(jCurrentTimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((ChatCleanStorageActivity) aLambdaS79S0200100_2.l1).c4("initData", list);
        ((ChatCleanStorageActivity) aLambdaS79S0200100_2.l1).Z3(jLongValue);
        ChatCleanStorageActivity chatCleanStorageActivity = (ChatCleanStorageActivity) aLambdaS79S0200100_2.l1;
        chatCleanStorageActivity.r = true;
        chatCleanStorageActivity.d4((Bundle) aLambdaS79S0200100_2.l0);
        return Unit.INSTANCE;
    }
}
