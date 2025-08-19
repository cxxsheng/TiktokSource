package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C0GW1;
import android.os.SystemClock;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationLoadingUIComponent;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS30S0310000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0310000_29 aLambdaS30S0310000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniAICreationLoadingUIComponent infiniAICreationLoadingUIComponent = new InfiniAICreationLoadingUIComponent(it, (AbstractC2274651Dts) aLambdaS30S0310000_29.l1, new ALambdaS66S0010000_29(aLambdaS30S0310000_29.z3, 0));
        ((AlsComponentBuilder) aLambdaS30S0310000_29.l2).getClass();
        infiniAICreationLoadingUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationLoadingUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0310000_29 aLambdaS30S0310000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniAICreationLoadingUIComponent infiniAICreationLoadingUIComponent = new InfiniAICreationLoadingUIComponent(it, (AbstractC2274651Dts) aLambdaS30S0310000_29.l1, new ALambdaS66S0010000_29(aLambdaS30S0310000_29.z3, 1));
        ((AlsComponentBuilder) aLambdaS30S0310000_29.l2).getClass();
        infiniAICreationLoadingUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationLoadingUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0310000_29(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.z3 = z;
    }
}
