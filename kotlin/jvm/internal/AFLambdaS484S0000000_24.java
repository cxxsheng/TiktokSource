package kotlin.jvm.internal;

import X.AbstractC1040100d41;
import X.C1082870eB0;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes18.dex */
public class AFLambdaS484S0000000_24 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(2);
    public final int $t;

    public static AFLambdaS484S0000000_24 get$arr$(int i) {
        AFLambdaS484S0000000_24 aFLambdaS484S0000000_24 = (AFLambdaS484S0000000_24) arr$.get(i);
        if (aFLambdaS484S0000000_24 != null) {
            return aFLambdaS484S0000000_24;
        }
        arr$.compareAndSet(i, null, new AFLambdaS484S0000000_24(i));
        return (AFLambdaS484S0000000_24) arr$.get(i);
    }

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
    public AFLambdaS484S0000000_24(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS484S0000000_24 aFLambdaS484S0000000_24, Object obj, Object obj2, Object obj3) {
        AbstractC1040100d41 abstractC1040100d41;
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) holder) != null) {
            abstractC1040100d41.j2();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS484S0000000_24 aFLambdaS484S0000000_24, Object obj, Object obj2, Object obj3) {
        EventMapBuilder setMusicCardAwemeDefaultMob = (EventMapBuilder) obj;
        ((Boolean) obj2).booleanValue();
        Aweme aweme = (Aweme) obj3;
        Intrinsics.checkNotNullParameter(setMusicCardAwemeDefaultMob, "$this$setMusicCardAwemeDefaultMob");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1082870eB0.LIZ(setMusicCardAwemeDefaultMob, aweme);
        return Unit.INSTANCE;
    }
}
