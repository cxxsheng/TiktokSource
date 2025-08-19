package com.bytedance.android.shopping.commentv3.uitree.title;

import X.C15QS;
import X.C20556615Pd;
import X.C506130JmK;
import X.C791680Uup;
import X.InterfaceC20556715Pe;
import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.commentv3.base.BaseCommentUI;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class CommentTitleUI extends BaseCommentUI<C20556615Pd, CommentTitleLogic> implements C15QS {
    public TextView i;
    public FrameLayout j;
    public View k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f7101m;
    public TextView n;
    public ImageView o;

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI
    public final int LJIIJ() {
        return R.layout.__res_0x7f0d0c90;
    }

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QT
    public final InterfaceC20556715Pe LJI() {
        return new C20556615Pd("", null, null);
    }

    @Override // X.C15QT, X.C15QV
    public final void onDestroy() {
        FrameLayout frameLayout;
        super.onDestroy();
        View view = this.k;
        if (view != null && (frameLayout = this.j) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
        }
        this.k = null;
    }

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV
    public final void onCreate() {
        TextView textView;
        LinearLayout linearLayout;
        ImageView imageView;
        TextView textView2;
        FrameLayout frameLayout;
        ImageView imageView2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        super.onCreate();
        View view = this.c;
        ViewGroup.LayoutParams layoutParams6 = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        } else {
            textView = null;
        }
        this.i = textView;
        View view2 = this.c;
        if (view2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yhw);
        } else {
            linearLayout = null;
        }
        this.l = linearLayout;
        View view3 = this.c;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yid);
        } else {
            imageView = null;
        }
        this.f7101m = imageView;
        View view4 = this.c;
        if (view4 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.yie);
        } else {
            textView2 = null;
        }
        this.n = textView2;
        View view5 = this.c;
        if (view5 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0p4_res_0x7f0aadec);
        } else {
            frameLayout = null;
        }
        this.j = frameLayout;
        View view6 = this.c;
        if (view6 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0m0_res_0x7f0aad70);
        } else {
            imageView2 = null;
        }
        this.o = imageView2;
        LJIILL("");
        View view7 = this.c;
        if (view7 != null) {
            layoutParams = view7.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.height = LJIILIIL(44);
            View view8 = this.c;
            if (view8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, marginLayoutParams);
            }
        }
        ImageView imageView3 = this.o;
        if (imageView3 != null) {
            layoutParams2 = imageView3.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams2 = null;
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.width = LJIILIIL(24);
            marginLayoutParams2.height = LJIILIIL(24);
            marginLayoutParams2.setMarginStart(LJIILIIL(16));
            ImageView imageView4 = this.o;
            if (imageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, marginLayoutParams2);
            }
        }
        TextView textView3 = this.i;
        if (textView3 != null) {
            textView3.setTextSize(LJIILJJIL(17));
        }
        TextView textView4 = this.i;
        if (textView4 != null) {
            C791680Uup.LIZIZ(textView4, CollectionsKt__CollectionsKt.arrayListOf(0, 0, 0, 8), new CommentTitleUI$initViews$3(this));
        }
        LinearLayout linearLayout2 = this.l;
        if (linearLayout2 != null) {
            layoutParams3 = linearLayout2.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams6.height = LJIILIIL(24);
            LinearLayout linearLayout3 = this.l;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, marginLayoutParams6);
            }
        }
        LinearLayout linearLayout4 = this.l;
        if (linearLayout4 != null) {
            C791680Uup.LIZJ(linearLayout4, CollectionsKt__CollectionsKt.arrayListOf(0, 12, 0, 12), new CommentTitleUI$initViews$5(this));
        }
        ImageView imageView5 = this.f7101m;
        if (imageView5 != null) {
            layoutParams4 = imageView5.getLayoutParams();
        } else {
            layoutParams4 = null;
        }
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            marginLayoutParams5.width = LJIILIIL(14);
            marginLayoutParams5.height = LJIILIIL(14);
            ImageView imageView6 = this.f7101m;
            if (imageView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView6, marginLayoutParams5);
            }
        }
        TextView textView5 = this.n;
        if (textView5 != null) {
            layoutParams5 = textView5.getLayoutParams();
        } else {
            layoutParams5 = null;
        }
        if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
            marginLayoutParams4.height = LJIILIIL(24);
            marginLayoutParams4.setMarginStart(LJIILIIL(4));
            TextView textView6 = this.n;
            if (textView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView6, marginLayoutParams4);
            }
        }
        TextView textView7 = this.n;
        if (textView7 != null) {
            textView7.setTextSize(LJIILJJIL(12));
        }
        FrameLayout frameLayout2 = this.j;
        if (frameLayout2 != null) {
            layoutParams6 = frameLayout2.getLayoutParams();
        }
        if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
            marginLayoutParams3.height = LJIILIIL(44);
            marginLayoutParams3.setMarginEnd(LJIILIIL(8));
            FrameLayout frameLayout3 = this.j;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, marginLayoutParams3);
            }
        }
        FrameLayout frameLayout4 = this.j;
        if (frameLayout4 != null) {
            C791680Uup.LIZJ(frameLayout4, CollectionsKt__CollectionsKt.arrayListOf(0, 0, 0, 9), new CommentTitleUI$initViews$9(this));
        }
        ImageView imageView7 = this.o;
        if (imageView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView7, new ACListenerS79S0100000_42(this, 15));
        }
        LJ(this.b, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleUI.onCreate.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20556615Pd) obj).LIZ;
            }
        }).observe(this, new C506130JmK(new ALambdaS926S0100000_42(this, 80)));
        LJ(this.b, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleUI.onCreate.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20556615Pd) obj).LIZIZ;
            }
        }).observe(this, new C506130JmK(new ALambdaS904S0100000_20(this, 38)));
        LJ(this.b, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleUI.onCreate.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20556615Pd) obj).LIZJ;
            }
        }).observe(this, new C506130JmK(new ALambdaS926S0100000_42(this, 81)));
    }

    public final void LJIILL(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ImageView imageView = this.f7101m;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0818f3);
            }
            TextView textView = this.n;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11276e);
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(companion.getColor(context, R.color.__res_0x7f06081f));
            }
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                linearLayout.setSelected(false);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f7101m;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f0818f2);
        }
        LinearLayout linearLayout2 = this.l;
        if (linearLayout2 != null) {
            linearLayout2.setSelected(true);
        }
        TextView textView2 = this.n;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str);
        ResourceHelper.Companion companion2 = ResourceHelper.Companion;
        Context context2 = textView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setTextColor(companion2.getColor(context2, R.color.__res_0x7f060886));
    }
}
