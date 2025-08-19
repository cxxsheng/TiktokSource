package com.bytedance.android.shopping.store.hybridproduct.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.store.hybridproduct.dto.Position;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopEmptyModuleNew extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopEmptyModuleNew";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final ViewGroup viewGroup = this.a;
        return new QPresenter(viewGroup) { // from class: X.1Gnm
            public final ViewGroup a;

            {
                Intrinsics.checkNotNullParameter(viewGroup, "rootViewGroup");
                this.a = viewGroup;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C2347341Gnp c2347341Gnp;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                boolean z;
                int i;
                float fIntValue;
                int dp;
                int dp2;
                Integer numValueOf5;
                Integer numValueOf6;
                Integer numValueOf7;
                int dp3;
                int dp4;
                int dp5;
                Integer numLIZ;
                String strLIZIZ;
                Integer numLIZIZ;
                int dp6;
                Integer numLIZ2;
                Integer numLIZLLL;
                List<String> urlList;
                Integer numLIZ3;
                Integer numLIZJ;
                Integer numLIZLLL2;
                Integer numLIZIZ2;
                if ((qModel instanceof C2347341Gnp) && (c2347341Gnp = (C2347341Gnp) qModel) != null) {
                    ViewGroup viewGroup2 = this.a;
                    C2347351Gnq c2347351Gnq = c2347341Gnp.k;
                    if (c2347351Gnq != null && (numLIZIZ2 = c2347351Gnq.LIZIZ()) != null) {
                        numValueOf = Integer.valueOf(ECDensityUtil.INSTANCE.getDp(numLIZIZ2));
                    } else {
                        numValueOf = null;
                    }
                    int iLJI = C337620D5h.LJI(numValueOf);
                    C2347351Gnq c2347351Gnq2 = c2347341Gnp.k;
                    if (c2347351Gnq2 != null && (numLIZLLL2 = c2347351Gnq2.LIZLLL()) != null) {
                        numValueOf2 = Integer.valueOf(ECDensityUtil.INSTANCE.getDp(numLIZLLL2));
                    } else {
                        numValueOf2 = null;
                    }
                    int iLJI2 = C337620D5h.LJI(numValueOf2);
                    C2347351Gnq c2347351Gnq3 = c2347341Gnp.k;
                    if (c2347351Gnq3 != null && (numLIZJ = c2347351Gnq3.LIZJ()) != null) {
                        numValueOf3 = Integer.valueOf(ECDensityUtil.INSTANCE.getDp(numLIZJ));
                    } else {
                        numValueOf3 = null;
                    }
                    int iLJI3 = C337620D5h.LJI(numValueOf3);
                    C2347351Gnq c2347351Gnq4 = c2347341Gnp.k;
                    if (c2347351Gnq4 != null && (numLIZ3 = c2347351Gnq4.LIZ()) != null) {
                        numValueOf4 = Integer.valueOf(ECDensityUtil.INSTANCE.getDp(numLIZ3));
                    } else {
                        numValueOf4 = null;
                    }
                    viewGroup2.setPadding(iLJI, iLJI2, iLJI3, C337620D5h.LJI(numValueOf4));
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.r___res_0x7f0a78aa);
                    GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.r___res_0x7f0a78a8);
                    String str = c2347341Gnp.b;
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int i2 = 8;
                    if (z) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    textView.setVisibility(i);
                    ECUrlModel eCUrlModel = c2347341Gnp.e;
                    if (eCUrlModel != null && (urlList = eCUrlModel.getUrlList()) != null && !urlList.isEmpty()) {
                        i2 = 0;
                    }
                    genericDraweeView.setVisibility(i2);
                    textView.setText(c2347341Gnp.b);
                    Integer num = c2347341Gnp.d;
                    if (num != null) {
                        fIntValue = num.intValue();
                    } else {
                        fIntValue = 0.0f;
                    }
                    textView.setTextSize(fIntValue);
                    ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                    String str2 = c2347341Gnp.c;
                    eCColorUtils.getClass();
                    textView.setTextColor(ECColorUtils.LIZ(str2, ViewCompat.MEASURED_STATE_MASK));
                    Intrinsics.checkNotNull(genericDraweeView);
                    ImageHelper.LIZIZ(genericDraweeView, c2347341Gnp.e, null, null, null, null, null);
                    ViewGroup.LayoutParams layoutParams = genericDraweeView.getLayoutParams();
                    ECUrlModel eCUrlModel2 = c2347341Gnp.e;
                    if (eCUrlModel2 != null) {
                        dp = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(eCUrlModel2.getHeight()));
                    } else {
                        dp = 0;
                    }
                    layoutParams.height = dp;
                    ViewGroup.LayoutParams layoutParams2 = genericDraweeView.getLayoutParams();
                    ECUrlModel eCUrlModel3 = c2347341Gnp.e;
                    if (eCUrlModel3 != null) {
                        dp2 = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(eCUrlModel3.getWidth()));
                    } else {
                        dp2 = 0;
                    }
                    layoutParams2.width = dp2;
                    ViewGroup viewGroup3 = this.a;
                    Double d = c2347341Gnp.a;
                    if (d != null) {
                        numValueOf5 = Integer.valueOf(ECDensityUtil.INSTANCE.getDp(d));
                    } else {
                        numValueOf5 = null;
                    }
                    int iLJI4 = C337620D5h.LJI(numValueOf5);
                    C2347351Gnq c2347351Gnq5 = c2347341Gnp.k;
                    if (c2347351Gnq5 != null && (numLIZLLL = c2347351Gnq5.LIZLLL()) != null) {
                        numValueOf6 = Integer.valueOf(ECDensityUtil.INSTANCE.getDp(numLIZLLL));
                    } else {
                        numValueOf6 = null;
                    }
                    int iLJI5 = iLJI4 + C337620D5h.LJI(numValueOf6);
                    C2347351Gnq c2347351Gnq6 = c2347341Gnp.k;
                    if (c2347351Gnq6 != null && (numLIZ2 = c2347351Gnq6.LIZ()) != null) {
                        numValueOf7 = Integer.valueOf(ECDensityUtil.INSTANCE.getDp(numLIZ2));
                    } else {
                        numValueOf7 = null;
                    }
                    C0DU9.LIZLLL(viewGroup3, iLJI5 + C337620D5h.LJI(numValueOf7));
                    ConstraintSet constraintSet = new ConstraintSet();
                    ViewGroup viewGroup4 = this.a;
                    Intrinsics.checkNotNull(viewGroup4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                    constraintSet.clone((ConstraintLayout) viewGroup4);
                    Position position = c2347341Gnp.f;
                    if (position == Position.LEFT) {
                        constraintSet.connect(R.id.r___res_0x7f0a78aa, 6, 0, 6);
                        constraintSet.connect(R.id.r___res_0x7f0a78aa, 7, R.id.r___res_0x7f0a78a8, 6);
                        constraintSet.connect(R.id.r___res_0x7f0a78a8, 6, R.id.r___res_0x7f0a78aa, 7);
                        constraintSet.connect(R.id.r___res_0x7f0a78a8, 7, 0, 7);
                        constraintSet.setHorizontalChainStyle(R.id.r___res_0x7f0a78aa, 2);
                        constraintSet.LIZLLL(R.id.r___res_0x7f0a78aa, 0);
                        constraintSet.LIZLLL(R.id.r___res_0x7f0a78a8, 0);
                        Double d2 = c2347341Gnp.g;
                        if (d2 != null) {
                            dp6 = ECDensityUtil.INSTANCE.getDp(d2);
                        } else {
                            dp6 = 0;
                        }
                        constraintSet.setMargin(R.id.r___res_0x7f0a78a8, 6, dp6);
                    } else if (position == Position.RIGHT) {
                        constraintSet.connect(R.id.r___res_0x7f0a78a8, 6, 0, 6);
                        constraintSet.connect(R.id.r___res_0x7f0a78a8, 7, R.id.r___res_0x7f0a78aa, 6);
                        constraintSet.connect(R.id.r___res_0x7f0a78aa, 6, R.id.r___res_0x7f0a78a8, 7);
                        constraintSet.connect(R.id.r___res_0x7f0a78aa, 7, 0, 7);
                        constraintSet.setHorizontalChainStyle(R.id.r___res_0x7f0a78a8, 2);
                        constraintSet.LIZLLL(R.id.r___res_0x7f0a78aa, 0);
                        constraintSet.LIZLLL(R.id.r___res_0x7f0a78a8, 0);
                        Double d3 = c2347341Gnp.g;
                        if (d3 != null) {
                            dp5 = ECDensityUtil.INSTANCE.getDp(d3);
                        } else {
                            dp5 = 0;
                        }
                        constraintSet.setMargin(R.id.r___res_0x7f0a78aa, 6, dp5);
                    } else if (position == Position.TOP) {
                        constraintSet.connect(R.id.r___res_0x7f0a78aa, 3, 0, 3);
                        constraintSet.connect(R.id.r___res_0x7f0a78aa, 4, R.id.r___res_0x7f0a78a8, 3);
                        constraintSet.connect(R.id.r___res_0x7f0a78a8, 3, R.id.r___res_0x7f0a78aa, 4);
                        constraintSet.connect(R.id.r___res_0x7f0a78a8, 4, 0, 4);
                        constraintSet.setVerticalChainStyle(R.id.r___res_0x7f0a78aa, 2);
                        constraintSet.centerHorizontally(R.id.r___res_0x7f0a78aa, 0);
                        constraintSet.centerHorizontally(R.id.r___res_0x7f0a78a8, 0);
                        Double d4 = c2347341Gnp.g;
                        if (d4 != null) {
                            dp4 = ECDensityUtil.INSTANCE.getDp(d4);
                        } else {
                            dp4 = 0;
                        }
                        constraintSet.setMargin(R.id.r___res_0x7f0a78a8, 3, dp4);
                    } else if (position == Position.BOTTOM) {
                        constraintSet.connect(R.id.r___res_0x7f0a78a8, 3, 0, 3);
                        constraintSet.connect(R.id.r___res_0x7f0a78aa, 3, R.id.r___res_0x7f0a78a8, 4);
                        constraintSet.centerHorizontally(R.id.r___res_0x7f0a78aa, 0);
                        constraintSet.centerHorizontally(R.id.r___res_0x7f0a78a8, 0);
                        Double d5 = c2347341Gnp.g;
                        if (d5 != null) {
                            dp3 = ECDensityUtil.INSTANCE.getDp(d5);
                        } else {
                            dp3 = 0;
                        }
                        constraintSet.setMargin(R.id.r___res_0x7f0a78aa, 3, dp3);
                    }
                    constraintSet.applyTo((ConstraintLayout) this.a);
                    String str3 = c2347341Gnp.h;
                    if (str3 != null && str3.length() > 0 && c2347341Gnp.f == Position.BOTTOM) {
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.r__);
                        textView2.setText(c2347341Gnp.h);
                        Intrinsics.checkNotNull(textView2);
                        ExtensionsKt.visible(textView2);
                        C1GNF c1gnf = c2347341Gnp.j;
                        if (c1gnf != null && (strLIZIZ = c1gnf.LIZIZ()) != null && (numLIZIZ = ECColorUtils.LIZIZ(strLIZIZ)) != null) {
                            textView2.setTextColor(numLIZIZ.intValue());
                        }
                        C1GNF c1gnf2 = c2347341Gnp.j;
                        if (c1gnf2 != null && (numLIZ = c1gnf2.LIZ()) != null) {
                            textView2.setTextSize(numLIZ.intValue());
                        }
                        Integer num2 = c2347341Gnp.i;
                        if (num2 != null && num2.intValue() > 0) {
                            int iIntValue = num2.intValue();
                            Intrinsics.checkNotNull(textView2);
                            C333070Cus.LJFF(textView2, ECDensityUtil.INSTANCE.getDp(Integer.valueOf(iIntValue)));
                        }
                    }
                    ((ConstraintLayout) this.a).requestLayout();
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopEmptyModuleNew(ViewGroup rootView) {
        super(-1);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
