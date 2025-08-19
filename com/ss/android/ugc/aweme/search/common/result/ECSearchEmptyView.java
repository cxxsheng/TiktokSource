package com.ss.android.ugc.aweme.search.common.result;

import X.C0XNL;
import X.C879760YWl;
import X.C938603ev;
import X.InterfaceC879780YWn;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchEmptyView extends ConstraintLayout {
    public static final int h = (int) C938603ev.LIZ(120);
    public static final int i = (int) C938603ev.LIZ(BalanceExecutionNormalLow.ID);
    public ConstraintLayout a;
    public View b;
    public View c;
    public DuxImageView d;
    public DuxTextView e;
    public DuxTextView f;
    public LinearLayout g;

    public final void I1() {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        Object layoutParams3;
        LinearLayout linearLayout = this.g;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.verticalBias = 0.28f;
            }
        } else {
            layoutParams2 = null;
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
        }
        ConstraintLayout constraintLayout = this.a;
        if (constraintLayout != null) {
            layoutParams3 = constraintLayout.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.topMargin = (int) C938603ev.LIZ(6);
        }
        ConstraintLayout constraintLayout2 = this.a;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, marginLayoutParams);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.ECSearchEmptyView", "com_ss_android_ugc_aweme_search_common_result_ECSearchEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static String H1(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1413448802) {
                if (iHashCode != 3529462) {
                    if (iHashCode == 1515551823 && str.equals("ecom_live")) {
                        String string = GlobalContext.getContext().getString(R.string.__res_0x7f1128d2);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                } else if (str.equals("shop")) {
                    String string2 = GlobalContext.getContext().getString(R.string.__res_0x7f1128d3);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
            } else if (str.equals("ecom_instant")) {
                String string3 = GlobalContext.getContext().getString(R.string.__res_0x7f1128d1);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        String string4 = GlobalContext.getContext().getString(R.string.__res_0x7f1128d0);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d2fb7, this);
        this.a = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w73);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7h);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7c);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7e);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7g);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7b);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7f);
    }

    public final void E1(int i2, ECSearchBizScene searchBizScene) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        Object layoutParams;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24;
        Object layoutParams2;
        Intrinsics.checkNotNullParameter(searchBizScene, "searchBizScene");
        ECSearchBizScene eCSearchBizScene = ECSearchBizScene.EC_AI_SEARCH;
        if (searchBizScene == eCSearchBizScene) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent);
        } else if (i2 == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a71);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a70);
        }
        if (searchBizScene == eCSearchBizScene) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent);
        } else if (i2 == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a6f);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a6e);
        }
        float fLIZ = C938603ev.LIZ(20);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
        gradientDrawable.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        ConstraintLayout constraintLayout = this.a;
        if (constraintLayout != null) {
            constraintLayout.setBackground(gradientDrawable);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        gradientDrawable2.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        View view = this.b;
        if (view != null) {
            view.setBackground(gradientDrawable2);
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22});
        gradientDrawable3.setShape(0);
        gradientDrawable3.setGradientType(0);
        View view2 = this.c;
        if (view2 != null) {
            view2.setBackground(gradientDrawable3);
        }
        LinearLayout.LayoutParams layoutParams3 = null;
        if (searchBizScene != ECSearchBizScene.EC_SEARCH && searchBizScene != eCSearchBizScene) {
            DuxImageView duxImageView = this.d;
            if (duxImageView != null) {
                layoutParams2 = duxImageView.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams3.width = (int) C938603ev.LIZ(ReportExperiment.MASK_REPORT);
                layoutParams3.height = i;
            }
            DuxImageView duxImageView2 = this.d;
            if (duxImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, layoutParams3);
            }
            DuxImageView duxImageView3 = this.d;
            if (duxImageView3 != null) {
                duxImageView3.setImageResource(R.drawable.__res_0x7f0840c0);
            }
        } else {
            DuxImageView duxImageView4 = this.d;
            if (duxImageView4 != null) {
                layoutParams = duxImageView4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams) != null) {
                layoutParams3.width = (int) C938603ev.LIZ(120);
                layoutParams3.height = h;
            }
            DuxImageView duxImageView5 = this.d;
            if (duxImageView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView5, layoutParams3);
            }
            DuxImageView duxImageView6 = this.d;
            if (duxImageView6 != null) {
                duxImageView6.setImageResource(R.drawable.__res_0x7f0854db);
            }
        }
        if (i2 == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b21);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b20);
        }
        DuxTextView duxTextView = this.e;
        if (duxTextView != null) {
            duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
        }
        if (i2 == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b1d);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b1c);
        }
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
        }
    }

    public final void D1(SearchClickLinkConfig searchClickLinkConfig, final String str, String str2) {
        String title;
        if (searchClickLinkConfig != null && (title = searchClickLinkConfig.getTitle()) != null && title.length() != 0) {
            DuxTextView duxTextView = this.f;
            if (duxTextView != null) {
                duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            Context context = getContext();
            String string = GlobalContext.getContext().getString(R.string.__res_0x7f1128cf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CharSequence charSequenceLIZ = C879760YWl.LIZ(context, string, searchClickLinkConfig, new InterfaceC879780YWn() { // from class: X.0YWi
                @Override // X.InterfaceC879780YWn
                public final void onClick() {
                    String strLJJJJZ;
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ != null) {
                        strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(this.LIZ.getContext());
                    } else {
                        strLJJJJZ = null;
                    }
                    C0Z0A.LIZIZ(strLJJJJZ, C1171180gTR.LIZIZ(0), str, null);
                }

                @Override // X.InterfaceC879780YWn
                public final void onShow() {
                    String strLJJJJZ;
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ != null) {
                        strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(this.LIZ.getContext());
                    } else {
                        strLJJJJZ = null;
                    }
                    C0Z0A.LJFF(strLJJJJZ, C1171180gTR.LIZIZ(0), str, null);
                }
            });
            DuxTextView duxTextView2 = this.f;
            if (duxTextView2 != null) {
                duxTextView2.setHighlightColor(0);
            }
            DuxTextView duxTextView3 = this.f;
            if (duxTextView3 != null) {
                duxTextView3.setText(charSequenceLIZ);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.f;
        if (duxTextView4 != null) {
            duxTextView4.setText(H1(str2));
        }
    }
}
