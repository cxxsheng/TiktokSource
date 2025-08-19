package com.ss.android.ugc.aweme.shortvideo.uikit.factory;

import X.C1257840ijD;
import X.C1386130m48;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386240m4J;
import android.animation.Animator;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class CreativeStylePopoverFactory {
    public static final CreativeStylePopoverFactory LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeStylePopoverFactory.class, "popoverService", "getPopoverService()Lcom/ss/android/ugc/aweme/shortvideo/uikit/ICreativeStylePopoverService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeStylePopoverFactory();
        LIZJ = new C1257840ijD(AFLambdaS327S0000000_29.get$arr$(539));
    }

    @JvmStatic
    public static final InterfaceC1386040m3z LIZ(Activity activity, int i, C1386130m48 builder) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LIZ.LJJIFFI = i;
        CreativeStylePopoverFactory creativeStylePopoverFactory = LIZ;
        creativeStylePopoverFactory.getClass();
        InterfaceC1386240m4J interfaceC1386240m4J = (InterfaceC1386240m4J) LIZJ.getValue(creativeStylePopoverFactory, LIZIZ[0]);
        if (interfaceC1386240m4J == null) {
            interfaceC1386240m4J = new InterfaceC1386240m4J() { // from class: X.0m47
                @Override // X.InterfaceC1386240m4J
                public final InterfaceC1386040m3z LIZ(Activity activity2, C1386130m48 builder2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(builder2, "builder");
                    PopupWindow popupWindow = new PopupWindow(activity2);
                    popupWindow.setWidth(builder2.LIZ.LJIIJ);
                    popupWindow.setHeight(builder2.LIZ.LJIIJJI);
                    popupWindow.setFocusable(builder2.LIZ.LJIJI);
                    popupWindow.setTouchable(builder2.LIZ.LJIJJ);
                    popupWindow.setOutsideTouchable(builder2.LIZ.LJIJJLI);
                    popupWindow.setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF")));
                    View view = builder2.LIZ.LIZ;
                    if (view == null) {
                        TextView textView = new TextView(activity2);
                        String str = builder2.LIZ.LJIIL;
                        if (str != null) {
                            textView.setText(str);
                        }
                        Integer num = builder2.LIZ.LJIILJJIL;
                        if (num != null) {
                            textView.setTextColor(num.intValue());
                        }
                        Float f = builder2.LIZ.LJIILIIL;
                        if (f != null) {
                            textView.setTextSize(f.floatValue());
                        }
                        Float f2 = builder2.LIZ.LJIILL;
                        if (f2 != null) {
                            int iFloatValue = (int) f2.floatValue();
                            textView.setPadding(iFloatValue, iFloatValue, iFloatValue, iFloatValue);
                        }
                        popupWindow.setContentView(textView);
                    } else {
                        popupWindow.setContentView(view);
                    }
                    return new InterfaceC1386040m3z(popupWindow) { // from class: X.0hnS
                        public final PopupWindow LIZ;
                        public final /* synthetic */ PopupWindow LIZIZ;

                        @Override // X.InterfaceC1386040m3z
                        public final void LIZIZ(View parent, int i2, boolean z, Rect position) {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(position, "position");
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LIZJ() {
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LJFF(ViewGroup anchor) {
                            Intrinsics.checkNotNullParameter(anchor, "anchor");
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final int LJI() {
                            return 0;
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LJIIIIZZ(View anchor) {
                            Intrinsics.checkNotNullParameter(anchor, "anchor");
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LJIIJ(View anchor, boolean z, float f3, int i2, int i3, boolean z2) {
                            Intrinsics.checkNotNullParameter(anchor, "anchor");
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LJIIJJI(Animator inAnimator, Animator outAnimator) {
                            Intrinsics.checkNotNullParameter(inAnimator, "inAnimator");
                            Intrinsics.checkNotNullParameter(outAnimator, "outAnimator");
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final PopupWindow LJIIIZ() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LIZ() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LIZIZ);
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final int LJ() {
                            return this.LIZIZ.getWidth();
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final int LJIIL() {
                            return this.LIZIZ.getHeight();
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void dismiss() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LIZIZ);
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final int getMeasuredHeight() {
                            return this.LIZIZ.getHeight();
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final int getMeasuredWidth() {
                            return this.LIZIZ.getWidth();
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final boolean isShowing() {
                            return this.LIZIZ.isShowing();
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final View getContentView() {
                            View contentView = this.LIZIZ.getContentView();
                            Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
                            return contentView;
                        }

                        {
                            this.LIZIZ = popupWindow;
                            this.LIZ = popupWindow;
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LJIILIIL(View view2, int i2, boolean z) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.LIZIZ, view2, i2, 0, 0);
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LIZLLL(View view2, int i2, float f3, int i3) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this.LIZIZ, view2, i3, i3, i2);
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LJIILJJIL(float f3, int i2, int i3, int i4, View anchor) {
                            Intrinsics.checkNotNullParameter(anchor, "anchor");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.LIZIZ, anchor, i2, i3, i4);
                        }

                        @Override // X.InterfaceC1386040m3z
                        public final void LJII(View view2, int i2, boolean z, float f3, int i3, int i4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this.LIZIZ, view2, i3, i4, i2);
                        }
                    };
                }
            };
        }
        return interfaceC1386240m4J.LIZ(activity, builder);
    }
}
