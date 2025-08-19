package com.bytedance.android.shopping.anchorv3.commentv2.title;

import X.C15PA;
import X.C15PC;
import X.C15PM;
import X.C357840Dtj;
import X.InterfaceC20558415Pv;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS146S0100000_6;
import Y.AObjectS179S0100000_42;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class CommentTitleUI extends BaseCommentUI<C15PM, CommentTitleLogic> implements InterfaceC20558415Pv {
    public FrameLayout j;
    public View k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f7021m;
    public TextView n;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 47));

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI
    public final int LJJJJZI() {
        return R.layout.__res_0x7f0d0c8f;
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C15PM("", null, null, "");
    }

    @Override // X.C15QJ, X.C15QK
    public final void onDestroy() {
        FrameLayout frameLayout;
        super.onDestroy();
        View view = this.k;
        if (view != null && (frameLayout = this.j) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
        }
        this.k = null;
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        LinearLayout linearLayout;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onCreate();
        View view = this.d;
        TextView textView = null;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhw);
        } else {
            linearLayout = null;
        }
        this.l = linearLayout;
        View view2 = this.d;
        if (view2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yid);
        } else {
            imageView = null;
        }
        this.f7021m = imageView;
        View view3 = this.d;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yie);
        }
        this.n = textView;
        View view4 = this.d;
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._0m0_res_0x7f0aad70)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS79S0100000_42(this, 12));
        }
        LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI.onCreate.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15PM) obj).LIZ;
            }
        }).observe(this, new AObjectS179S0100000_42(this, 43));
        LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI.onCreate.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15PM) obj).LIZIZ;
            }
        }).observe(this, new AObjectS179S0100000_42(this, 44));
        LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI.onCreate.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15PM) obj).LIZJ;
            }
        }).observe(this, new AObjectS179S0100000_42(this, 45));
        LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI.onCreate.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15PM) obj).LIZLLL;
            }
        }).observe(this, new AObjectS146S0100000_6(this, 106));
    }

    @Override // X.InterfaceC20558415Pv
    public final boolean LJIIJ(C15PA c15pa) {
        CommentTitleLogic commentTitleLogic = this.b;
        if (commentTitleLogic != null) {
            return commentTitleLogic.LJII(c15pa);
        }
        return false;
    }

    public final void LJJLIIIIJ(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZIZ;
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (z) {
                    iLIZIZ = 0;
                } else {
                    iLIZIZ = C357840Dtj.LIZIZ(16);
                }
                marginLayoutParams.setMarginEnd(iLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
            }
        }
    }
}
