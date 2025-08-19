package kotlin.jvm.internal;

import X.InterfaceC20430614qD;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS134S1000000_41 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS134S1000000_41 aLambdaS134S1000000_41) {
        return new GeneralNoticeDiskCache(aLambdaS134S1000000_41.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS134S1000000_41 aLambdaS134S1000000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChainRecordCallback btm=");
        sb.append(aLambdaS134S1000000_41.s0);
        sb.append(" error");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS134S1000000_41 aLambdaS134S1000000_41) {
        CopyOnWriteArrayList<InterfaceC20430614qD> copyOnWriteArrayList = StreakFakeNewDataSource.LIZIZ;
        String str = aLambdaS134S1000000_41.s0;
        Iterator<InterfaceC20430614qD> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1000000_41(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
