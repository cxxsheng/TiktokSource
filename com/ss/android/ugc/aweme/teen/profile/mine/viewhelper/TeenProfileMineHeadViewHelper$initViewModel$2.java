package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.C10K4;
import X.C1307800k1n;
import X.C1307820k1p;
import X.C1314160kC3;
import X.C2227308hI;
import X.C874400YBv;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import com.ss.android.ugc.aweme.teen.profile.ui.TeenProfileTabView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class TeenProfileMineHeadViewHelper$initViewModel$2 extends FunctionReferenceImpl implements Function1<TeenUserSelf, Unit> {
    public TeenProfileMineHeadViewHelper$initViewModel$2(Object obj) {
        super(1, obj, TeenProfileMineHeadViewHelper.class, "updateUser", "updateUser(Lcom/ss/android/ugc/aweme/teen/profile/api/model/TeenUserSelf;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TeenUserSelf teenUserSelf) {
        invoke2(teenUserSelf);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TeenUserSelf p0) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view;
        View view2;
        List<C1307820k1p> list;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DmtTabLayout.Tab tabAt;
        TeenProfileTabView teenProfileTabView;
        View view3;
        View view4;
        Intrinsics.checkNotNullParameter(p0, "p0");
        TeenProfileMineHeadViewHelper teenProfileMineHeadViewHelper = (TeenProfileMineHeadViewHelper) this.receiver;
        TeenAmeBaseFragment teenAmeBaseFragment = teenProfileMineHeadViewHelper.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (teenAmeBaseFragment != null && (view4 = teenAmeBaseFragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.z3_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(p0.getNickname());
        }
        teenProfileMineHeadViewHelper.LJI();
        TeenProfileMineViewModel teenProfileMineViewModel = teenProfileMineHeadViewHelper.c;
        if (teenProfileMineViewModel != null && (list = teenProfileMineViewModel.c) != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1307820k1p c1307820k1p = (C1307820k1p) next;
                TeenAmeBaseFragment teenAmeBaseFragment2 = teenProfileMineHeadViewHelper.a;
                if (teenAmeBaseFragment2 != null && (view3 = teenAmeBaseFragment2.getView()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z4_);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                }
                DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                if (dmtTabLayout != null && (tabAt = dmtTabLayout.getTabAt(i)) != null && tabAt.getCustomView() != null && (teenProfileTabView = (TeenProfileTabView) tabAt.getCustomView()) != null) {
                    C1307800k1n c1307800k1n = c1307820k1p.LIZIZ;
                    teenProfileTabView.setText(c1307800k1n.LIZLLL);
                    Integer num = c1307800k1n.LJ;
                    if (num != null) {
                        teenProfileTabView.setIcon(UiExtKt.LJIIIZ(num.intValue()));
                    }
                }
                i = i2;
            }
        }
        UrlModel urlModelLIZJ = ModelExtKt.LIZJ(C1314160kC3.LIZLLL(p0));
        TeenAmeBaseFragment teenAmeBaseFragment3 = teenProfileMineHeadViewHelper.a;
        if (teenAmeBaseFragment3 != null && (view2 = teenAmeBaseFragment3.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z35);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (smartImageView != null && urlModelLIZJ != null && !Intrinsics.areEqual(teenProfileMineHeadViewHelper.g, urlModelLIZJ.getUri())) {
            teenProfileMineHeadViewHelper.g = urlModelLIZJ.getUri();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZJ));
            lightenImageRequestBuilderLoad.callerId("TeenProfileMineFragment");
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.display();
        }
        teenProfileMineHeadViewHelper.LJ(p0);
        teenProfileMineHeadViewHelper.LIZLLL(p0);
        TeenAmeBaseFragment teenAmeBaseFragment4 = teenProfileMineHeadViewHelper.a;
        if (teenAmeBaseFragment4 != null && (view = teenAmeBaseFragment4.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4__res_0x7f0aaa00);
        }
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (textView2 != null) {
            textView2.setText(C874400YBv.LIZ(p0.getMinorSubscribingCount()));
        }
    }
}
