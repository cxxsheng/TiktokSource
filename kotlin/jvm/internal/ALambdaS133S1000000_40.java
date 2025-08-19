package kotlin.jvm.internal;

import X.C01QE;
import X.C1027390cjW;
import X.InterfaceC1146810fq8;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.player.ab.abs.EnableSurfaceViewExp;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS133S1000000_40 extends Lambda implements Function0 {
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
                return this.s0;
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS133S1000000_40 aLambdaS133S1000000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS133S1000000_40.s0);
        sb.append(" is null");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS133S1000000_40 aLambdaS133S1000000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS133S1000000_40.s0);
        sb.append(" is null");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS133S1000000_40 aLambdaS133S1000000_40) {
        EzHomePage ezHomePage;
        LifecycleOwner mainActivityLifecycleOwner;
        if (C1027390cjW.LIZ(aLambdaS133S1000000_40.s0) && (mainActivityLifecycleOwner = (ezHomePage = EzHomePage.INSTANCE).getMainActivityLifecycleOwner()) != null) {
            String str = aLambdaS133S1000000_40.s0;
            InterfaceC1146810fq8 homeRouteAbility = ezHomePage.getHomeRouteAbility();
            if (homeRouteAbility != null) {
                Bundle bundle = new Bundle();
                bundle.putString("tabid", str);
                bundle.putString("route_cid", "ECBackViewMethod_openSchema_no_schema");
                homeRouteAbility.z81(bundle, mainActivityLifecycleOwner);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS133S1000000_40 aLambdaS133S1000000_40) {
        List<String> listLIZ;
        boolean zContains = false;
        if (!TextUtils.isEmpty(aLambdaS133S1000000_40.s0)) {
            C01QE c01qe = EnableSurfaceViewExp.LIZ;
            C01QE c01qe2 = (C01QE) EnableSurfaceViewExp.LIZIZ.getValue();
            if (c01qe2 != null && (listLIZ = c01qe2.LIZ()) != null) {
                zContains = CollectionsKt___CollectionsKt.contains(listLIZ, aLambdaS133S1000000_40.s0);
            }
        }
        return Boolean.valueOf(zContains);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1000000_40(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
