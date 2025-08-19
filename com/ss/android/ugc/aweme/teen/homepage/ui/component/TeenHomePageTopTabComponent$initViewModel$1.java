package com.ss.android.ugc.aweme.teen.homepage.ui.component;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.TabConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class TeenHomePageTopTabComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<List<? extends TabConfig>, Unit> {
    public TeenHomePageTopTabComponent$initViewModel$1(Object obj) {
        super(1, obj, TeenHomePageTopTabComponent.class, "configTabLayout", "configTabLayout(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabConfig> list) {
        invoke2((List<TabConfig>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<TabConfig> p0) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLJIIL;
        TextView textView;
        View view;
        DmtTabLayout.Tab tabAt;
        View view2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        TeenBaseFragmentComponent teenBaseFragmentComponent = (TeenBaseFragmentComponent) this.receiver;
        teenBaseFragmentComponent.getClass();
        int i = 0;
        for (Object obj : p0) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String tabText = ((TabConfig) obj).getTabText();
            if (tabText == null) {
                tabText = "";
            }
            TeenAmeBaseFragment safeViewFragment = teenBaseFragmentComponent.getSafeViewFragment();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            if (safeViewFragment != null && (view2 = safeViewFragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z3r);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (dmtTabLayout != null && (tabAt = dmtTabLayout.getTabAt(i)) != null) {
                tabAt.LIZJ(tabText);
            }
            TeenAmeBaseFragment safeViewFragment2 = teenBaseFragmentComponent.getSafeViewFragment();
            if (safeViewFragment2 != null && (view = safeViewFragment2.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z3r);
            }
            DmtTabLayout dmtTabLayout2 = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (dmtTabLayout2 != null && (viewLJIIL = dmtTabLayout2.LJIIL(i)) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, android.R.id.text1)) != null) {
                textView.setText(tabText);
            }
            i = i2;
        }
    }
}
