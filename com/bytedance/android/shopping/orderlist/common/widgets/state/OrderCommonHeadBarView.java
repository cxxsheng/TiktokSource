package com.bytedance.android.shopping.orderlist.common.widgets.state;

import X.C0XNL;
import X.C333640Cvn;
import X.C346730Dbo;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.utils.InflaterPriority;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonViewUtils;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.base.utils.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonHeadBarView extends ConstraintLayout {
    public static final /* synthetic */ int e = 0;
    public Map<Integer, View> a;
    public final View b;
    public final View c;
    public HeadBarStyle d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HeadBarStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HeadBarStyle[] $VALUES;
        public static final HeadBarStyle ORDER_LIST;
        public static final HeadBarStyle ORDER_SEARCH_RESULT;

        public static EnumEntries<HeadBarStyle> getEntries() {
            return $ENTRIES;
        }

        public static HeadBarStyle[] values() {
            return (HeadBarStyle[]) $VALUES.clone();
        }

        static {
            HeadBarStyle headBarStyle = new HeadBarStyle("ORDER_LIST", 0);
            ORDER_LIST = headBarStyle;
            HeadBarStyle headBarStyle2 = new HeadBarStyle("ORDER_SEARCH_RESULT", 1);
            ORDER_SEARCH_RESULT = headBarStyle2;
            HeadBarStyle[] headBarStyleArr = {headBarStyle, headBarStyle2};
            $VALUES = headBarStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(headBarStyleArr);
        }

        public static HeadBarStyle valueOf(String str) {
            return (HeadBarStyle) Enum.valueOf(HeadBarStyle.class, str);
        }

        public HeadBarStyle(String str, int i) {
        }
    }

    public final void setClickIconBackListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.w4v), new ACListenerS40S0100000_2(action, 904));
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.com.wid.sta3.OrderCommonHeadBarView", "com_bytedance_android_shopping_orderlist_common_widgets_state_OrderCommonHeadBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStyle(HeadBarStyle headBarStyle) {
        ImageView imageView;
        this.d = headBarStyle;
        if (headBarStyle != null) {
            int i = C346730Dbo.LIZ[headBarStyle.ordinal()];
            if (i != 1) {
                if (i == 2 && (imageView = (ImageView) D1(R.id.w4s)) != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f084b09);
                    return;
                }
                return;
            }
            ImageView imageView2 = (ImageView) D1(R.id.w4s);
            if (imageView2 == null) {
                return;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f084b08);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderCommonHeadBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderCommonHeadBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        OrderCommonViewUtils.LIZIZ(InflaterPriority.ORIGIN_ASYNC_CONTEXT, "OrderCommonHeadBarView", context, R.layout.__res_0x7f0d275f, this);
        View viewD1 = D1(R.id.kju);
        if (viewD1 != null) {
            viewD1.setPadding(0, StatusBarUtils.INSTANCE.getStatusBarHeight(context), 0, 0);
        }
        this.b = D1(R.id.w4v);
        this.c = D1(R.id.w4s);
    }

    public final void E1(boolean z, ShowBarType showBarType, String str, boolean z2, boolean z3, SlcRenderContext slcRenderContext) {
        int i;
        int i2;
        int i3;
        if (slcRenderContext != null) {
            View view = this.b;
            View view2 = this.c;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = SlcDimensExtensionsKt.slcDp((Number) 44, slcRenderContext);
                layoutParams.width = SlcDimensExtensionsKt.slcDp((Number) 44, slcRenderContext);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                layoutParams2.height = SlcDimensExtensionsKt.slcDp((Number) 44, slcRenderContext);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
            }
        }
        View viewD1 = D1(R.id.sps);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewD1.setVisibility(i);
        View viewD12 = D1(R.id.ztb);
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewD12.setVisibility(i2);
        if (showBarType == null) {
            i3 = -1;
        } else {
            i3 = C346730Dbo.LIZIZ[showBarType.ordinal()];
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        ((ImageView) D1(R.id.w4v)).setVisibility(0);
                        ((ImageView) D1(R.id.w4s)).setVisibility(0);
                        View viewD13 = D1(R.id.kju);
                        StatusBarUtils statusBarUtils = StatusBarUtils.INSTANCE;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        viewD13.setPadding(0, statusBarUtils.getStatusBarHeight(context), 0, 0);
                        setStyle(this.d);
                    } else {
                        ((ImageView) D1(R.id.w4v)).setVisibility(8);
                        ((ImageView) D1(R.id.w4s)).setVisibility(8);
                        D1(R.id.kju).setPadding(0, 0, 0, 0);
                        ((ImageView) D1(R.id.w4s)).setImageResource(R.drawable.__res_0x7f084b10);
                    }
                } else {
                    ((ImageView) D1(R.id.w4v)).setVisibility(8);
                    if (Intrinsics.areEqual(str, BarTheme.DARK.getValue())) {
                        ((ImageView) D1(R.id.w4s)).setImageResource(R.drawable.__res_0x7f084b0a);
                    } else if (Intrinsics.areEqual(str, BarTheme.LIGHT.getValue())) {
                        ((ImageView) D1(R.id.w4s)).setImageResource(R.drawable.__res_0x7f084b0b);
                    } else {
                        ((ImageView) D1(R.id.w4s)).setImageResource(R.drawable.__res_0x7f084b10);
                    }
                    if (z3) {
                        D1(R.id.ztb).setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(250)));
                    } else {
                        D1(R.id.ztb).setBackgroundColor(C333640Cvn.LIZIZ(R.color.__res_0x7f061553));
                    }
                    D1(R.id.kju).setPadding(0, 0, 0, 0);
                    ((ImageView) D1(R.id.w4s)).setVisibility(0);
                }
            } else {
                ((ImageView) D1(R.id.w4v)).setVisibility(0);
                ((ImageView) D1(R.id.w4s)).setVisibility(0);
                View viewD14 = D1(R.id.kju);
                StatusBarUtils statusBarUtils2 = StatusBarUtils.INSTANCE;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                viewD14.setPadding(0, statusBarUtils2.getStatusBarHeight(context2), 0, 0);
                setStyle(this.d);
            }
        } else {
            ((ImageView) D1(R.id.w4v)).setVisibility(0);
            ((ImageView) D1(R.id.w4s)).setVisibility(8);
            View viewD15 = D1(R.id.kju);
            StatusBarUtils statusBarUtils3 = StatusBarUtils.INSTANCE;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            viewD15.setPadding(0, statusBarUtils3.getStatusBarHeight(context3), 0, 0);
            setStyle(this.d);
        }
        if (!z && !z2) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }
}
