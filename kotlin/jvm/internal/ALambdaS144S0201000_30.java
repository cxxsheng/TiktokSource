package kotlin.jvm.internal;

import X.C1440900nUT;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes25.dex */
public class ALambdaS144S0201000_30 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS144S0201000_30 aLambdaS144S0201000_30, Object obj, Object obj2) {
        Integer numValueOf;
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            C1440900nUT c1440900nUT = (C1440900nUT) aLambdaS144S0201000_30.l0;
            StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) aLambdaS144S0201000_30.l1;
            c1440900nUT.LIZJ.addAll(list);
            if (startLiveVisibilityContext.N == c1440900nUT.LIZ) {
                ((ArrayList) startLiveVisibilityContext.G).addAll(list);
            }
        }
        ((StartLiveVisibilityContext) aLambdaS144S0201000_30.l1).el1(CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1440900nUT) aLambdaS144S0201000_30.l0).LIZJ), zBooleanValue);
        String str = ((StartLiveVisibilityContext) aLambdaS144S0201000_30.l1).h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore OneLimitList for ");
        sb.append(aLambdaS144S0201000_30.i2);
        sb.append(" success -- dataSize:");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" hasMore:");
        sb.append(zBooleanValue);
        ALogger.d(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS144S0201000_30 aLambdaS144S0201000_30, Object obj, Object obj2) {
        Integer numValueOf;
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            C1440900nUT c1440900nUT = (C1440900nUT) aLambdaS144S0201000_30.l0;
            c1440900nUT.LIZJ.clear();
            c1440900nUT.LIZJ.addAll(list);
        }
        ((StartLiveVisibilityContext) aLambdaS144S0201000_30.l1).gl1(CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1440900nUT) aLambdaS144S0201000_30.l0).LIZJ), zBooleanValue);
        String str = ((StartLiveVisibilityContext) aLambdaS144S0201000_30.l1).h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh OneLimitList for ");
        sb.append(aLambdaS144S0201000_30.i2);
        sb.append(" success -- dataSize:");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" hasMore:");
        sb.append(zBooleanValue);
        ALogger.d(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0201000_30(StartLiveVisibilityContext startLiveVisibilityContext, C1440900nUT c1440900nUT, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = startLiveVisibilityContext;
        this.l0 = c1440900nUT;
        this.i2 = i;
    }
}
