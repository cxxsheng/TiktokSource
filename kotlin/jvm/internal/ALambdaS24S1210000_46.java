package kotlin.jvm.internal;

import X.C1BTG;
import X.C1BVV;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS24S1210000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S1210000_46 aLambdaS24S1210000_46) {
        ((MPFBottomTabComponent) aLambdaS24S1210000_46.l2).LLILLIZIL(1, (Integer) aLambdaS24S1210000_46.l1, aLambdaS24S1210000_46.s0, aLambdaS24S1210000_46.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S1210000_46 aLambdaS24S1210000_46) {
        ((MFTopTabComponent) aLambdaS24S1210000_46.l2).LLIL(1, (Integer) aLambdaS24S1210000_46.l1, aLambdaS24S1210000_46.s0, aLambdaS24S1210000_46.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S1210000_46 aLambdaS24S1210000_46) {
        Object tag;
        C1BVV c1bvv = ((MFTopTabComponent) aLambdaS24S1210000_46.l2).g;
        if (c1bvv != null) {
            String str = aLambdaS24S1210000_46.s0;
            boolean z = aLambdaS24S1210000_46.z3;
            View view = (View) aLambdaS24S1210000_46.l1;
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTabLoadingStatus() called with: tabId = ");
            sb.append(str);
            sb.append(", loadingViewVisible = ");
            sb.append(z);
            sb.append(", loadingView = ");
            sb.append(view);
            c1btg.LIZLLL("TopTabViewManager", StringBuilderCache.release(sb));
            View tabView = c1bvv.getTabView(str);
            if (tabView != null) {
                if (z) {
                    tabView.setVisibility(4);
                    if (view != null) {
                        ViewExtensionsKt.LJIIIZ(view);
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(tabView.getWidth(), tabView.getHeight());
                    layoutParams.addRule(5, tabView.getId());
                    layoutParams.addRule(7, tabView.getId());
                    layoutParams.addRule(6, tabView.getId());
                    layoutParams.addRule(8, tabView.getId());
                    c1bvv.LIZIZ.addView(view, layoutParams);
                } else {
                    if (view != null) {
                        tag = view.getTag();
                    } else {
                        tag = null;
                    }
                    if (Intrinsics.areEqual(tag, str) && view != null) {
                        ViewExtensionsKt.LJIIIZ(view);
                    }
                    tabView.setVisibility(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1210000_46(MFTopTabComponent mFTopTabComponent, String str, Integer num, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = mFTopTabComponent;
        this.s0 = str;
        this.l1 = num;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1210000_46(MFTopTabComponent mFTopTabComponent, String str, boolean z, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = mFTopTabComponent;
        this.s0 = str;
        this.z3 = z;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1210000_46(MPFBottomTabComponent mPFBottomTabComponent, String str, Integer num, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = mPFBottomTabComponent;
        this.s0 = str;
        this.l1 = num;
        this.z3 = z;
    }
}
