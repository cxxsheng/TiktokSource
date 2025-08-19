package com.bytedance.android.shopping.feed.fullproductinflow.view.titleview;

import X.C0DD0;
import X.C0DDJ;
import X.C0XNL;
import X.C1886380z4z;
import X.C321390Cc2;
import X.C337470D4s;
import X.C338910DAg;
import X.C339620DCz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowFullCardTitleView extends FrameLayout {
    public final LinearLayout a;
    public final TextView b;
    public final View c;

    public void setCustomTextSize(float f) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextSize(f);
        }
    }

    public void setCustomTextStyle(int i) {
        TextView textView = this.b;
        if (textView != null) {
            C337470D4s.LJFF(textView, textView.getPaint(), i);
        }
    }

    public void setCustomTextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(companion.getColor(context, i));
        }
    }

    public static BtmModel LIZIZ(C339620DCz c339620DCz) {
        Fragment fragment;
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm(C338910DAg.LIZ(Integer.valueOf(c339620DCz.LIZIZ().LJIL), "c998135.d52782"));
        ProductCardViewModel productCardViewModel = c339620DCz.LIZIZ().LJIJI;
        if (productCardViewModel != null) {
            fragment = productCardViewModel.LJIIJ;
        } else {
            fragment = null;
        }
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        btmModel.setPageFinder(pageFinderVia);
        return btmModel;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.titleview.InflowFullCardTitleView", "com_bytedance_android_shopping_feed_fullproductinflow_view_titleview_InflowFullCardTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final C339620DCz innerFlowProduct) {
        List<C0DDJ> listLJIIIZ;
        int width;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(innerFlowProduct, "innerFlowProduct");
        TextView textView = this.b;
        if (textView != null) {
            C0DD0 c0dd0LIZJ = innerFlowProduct.LIZJ();
            if (c0dd0LIZJ != null) {
                strLIZLLL = c0dd0LIZJ.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            textView.setText(strLIZLLL);
        }
        LinearLayout linearLayout = this.a;
        if (linearLayout != null && (listLJIIIZ = innerFlowProduct.LJIIIZ()) != null) {
            for (C0DDJ c0ddj : listLJIIIZ) {
                ECUrlModel eCUrlModelLIZLLL = c0ddj.LIZLLL();
                int height = 0;
                if (eCUrlModelLIZLLL != null) {
                    width = eCUrlModelLIZLLL.getWidth();
                } else {
                    width = 0;
                }
                ECUrlModel eCUrlModelLIZLLL2 = c0ddj.LIZLLL();
                if (eCUrlModelLIZLLL2 != null) {
                    height = eCUrlModelLIZLLL2.getHeight();
                }
                if (width > 0 && height > 0) {
                    float f = (width * 1.0f) / height;
                    Context context = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) (eCDraweeView.getDp(16) * f), eCDraweeView.getDp(16));
                    layoutParams.setMarginEnd(eCDraweeView.getDp(4));
                    layoutParams.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
                    ImageHelper.LIZIZ(eCDraweeView, c0ddj.LIZLLL(), new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
                    linearLayout.addView(eCDraweeView);
                }
            }
        }
        C321390Cc2.LIZIZ(this, null, null, new ALambdaS480S0200000_7(innerFlowProduct, this, 97));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.06St
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1653606St.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1653606St viewOnLongClickListenerC1653606St, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1653606St.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.titleview.InflowFullCardTitleView$bind$3", "com_bytedance_android_shopping_feed_fullproductinflow_view_titleview_InflowFullCardTitleView$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC1653606St.getClass();
                C0DD4 c0dd4 = new C0DD4(this);
                Context context2 = this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c0dd4.LJFF(context2, innerFlowProduct);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowFullCardTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0de7, this, true);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0py_res_0x7f0aade6);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut3);
        this.b = textView;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut4);
        if (textView != null) {
            textView.setTextColor(ResourceHelper.Companion.getColor(context, R.color.TextReverse));
        }
    }
}
