package kotlin.jvm.internal;

import X.C18NV;
import X.C18NX;
import X.C18NY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class ALambdaS48S0010000_44 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0010000_44(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S0010000_44 aLambdaS48S0010000_44, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("if_remind_open", aLambdaS48S0010000_44.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S0010000_44 aLambdaS48S0010000_44, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("if_remind_open", aLambdaS48S0010000_44.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS48S0010000_44 aLambdaS48S0010000_44, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("if_remind_open", aLambdaS48S0010000_44.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS48S0010000_44 aLambdaS48S0010000_44, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("if_remind_open", aLambdaS48S0010000_44.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0010000_44 aLambdaS48S0010000_44, Object obj) {
        Integer numValueOf;
        boolean z = aLambdaS48S0010000_44.z0;
        C18NY c18nyLIZ = ((C18NX) obj).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Switch basic mode: ");
        sb.append(z);
        sb.append(" result: ");
        String strLIZIZ = null;
        if (c18nyLIZ != null) {
            numValueOf = Integer.valueOf(c18nyLIZ.LIZ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        if (c18nyLIZ != null) {
            strLIZIZ = c18nyLIZ.LIZIZ();
        }
        sb.append(strLIZIZ);
        CrashlyticsWrapper.log(4, "GuestModeUtils", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0010000_44 aLambdaS48S0010000_44, Object obj) {
        C18NX it = (C18NX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C18NV c18nv = RecommendSwitchManager.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post success ");
        sb.append(it.LIZIZ());
        sb.append(' ');
        sb.append(it.LIZJ());
        String strRelease = StringBuilderCache.release(sb);
        c18nv.getClass();
        C18NV.LIZIZ(strRelease);
        if (it.LIZIZ() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("result err ");
            sb2.append(it.LIZIZ());
            return Observable.error(new IllegalStateException(StringBuilderCache.release(sb2)));
        }
        return Observable.just(Boolean.valueOf(aLambdaS48S0010000_44.z0));
    }
}
