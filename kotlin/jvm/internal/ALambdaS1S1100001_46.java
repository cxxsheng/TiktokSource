package kotlin.jvm.internal;

import X.C1BVU;
import X.C2207811BMi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS1S1100001_46 extends Lambda implements Function0 {
    public final int $t;
    public float f2;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1100001_46 aLambdaS1S1100001_46) {
        C1BVU c1bvuLLIILZL = ((MFTopTabComponent) aLambdaS1S1100001_46.l1).LLIILZL(aLambdaS1S1100001_46.s0);
        if (c1bvuLLIILZL != null) {
            c1bvuLLIILZL.u4(aLambdaS1S1100001_46.f2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1100001_46 aLambdaS1S1100001_46) {
        Float fValueOf;
        MainBottomTabViewNew mainBottomTabViewNew = ((MPFBottomTabComponent) aLambdaS1S1100001_46.l1).h;
        if (mainBottomTabViewNew != null) {
            fValueOf = Float.valueOf(mainBottomTabViewNew.getAlpha());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, aLambdaS1S1100001_46.f2)) {
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MPFBottomTabComponent caller:");
            sb.append(aLambdaS1S1100001_46.s0);
            sb.append(" setAlpha, alpha: ");
            sb.append(aLambdaS1S1100001_46.f2);
            c2207811BMi.LIZLLL("HsBottomTabVisibility", StringBuilderCache.release(sb));
        }
        MainBottomTabViewNew mainBottomTabViewNew2 = ((MPFBottomTabComponent) aLambdaS1S1100001_46.l1).h;
        if (mainBottomTabViewNew2 != null) {
            mainBottomTabViewNew2.setAlpha(aLambdaS1S1100001_46.f2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1100001_46 aLambdaS1S1100001_46) {
        Float fValueOf;
        MainBottomTabViewNew mainBottomTabViewNew = ((MPFBottomTabComponent) aLambdaS1S1100001_46.l1).h;
        if (mainBottomTabViewNew != null) {
            fValueOf = Float.valueOf(mainBottomTabViewNew.getMaskAlpha());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, aLambdaS1S1100001_46.f2)) {
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MPFBottomTabComponent caller:");
            sb.append(aLambdaS1S1100001_46.s0);
            sb.append(" setMaskAlpha: ");
            sb.append(aLambdaS1S1100001_46.f2);
            c2207811BMi.LIZLLL("HsBottomTabVisibility", StringBuilderCache.release(sb));
        }
        MainBottomTabViewNew mainBottomTabViewNew2 = ((MPFBottomTabComponent) aLambdaS1S1100001_46.l1).h;
        if (mainBottomTabViewNew2 != null) {
            mainBottomTabViewNew2.setMaskAlpha(aLambdaS1S1100001_46.f2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1100001_46(MFTopTabComponent mFTopTabComponent, String str, float f, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
        this.s0 = str;
        this.f2 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1100001_46(MPFBottomTabComponent mPFBottomTabComponent, float f, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = mPFBottomTabComponent;
        this.f2 = f;
        this.s0 = str;
    }
}
