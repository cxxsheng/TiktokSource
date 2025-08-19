package com.bytedance.android.shopping.anchorv3.commentv2.floatwindow;

import X.C15PC;
import X.C15PS;
import X.C15PT;
import X.C15PU;
import X.C15PW;
import X.C15RA;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;

/* loaded from: classes38.dex */
public final class FloatWindowUI extends BaseCommentUI<C15PU, C15PW> implements C15PT {
    public ImageView j;
    public ImageView k;
    public int n;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 28));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7012m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 27));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 29));

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C15PU(false, false);
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        ImageView imageView;
        super.onCreate();
        View view = this.d;
        ImageView imageView2 = null;
        if ((view instanceof ViewGroup) && view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0r0_res_0x7f0aae39);
        } else {
            imageView = null;
        }
        this.j = imageView;
        View view2 = this.d;
        if ((view2 instanceof ViewGroup) && view2 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rhf);
        }
        this.k = imageView2;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS79S0100000_42(this, 9));
        }
        ImageView imageView3 = this.j;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS79S0100000_42(this, 10));
        }
        C15PS c15ps = (C15PS) this.f7012m.getValue();
        if (c15ps != null) {
            c15ps.LJJIFFI(new C15RA() { // from class: X.15PR
                @Override // X.C15RA
                public final void LIZJ(boolean z) {
                }

                @Override // X.C15RA
                public final void LIZIZ(int i) {
                    CommentParams commentParams;
                    boolean z;
                    ImageView imageView4;
                    ImageView imageView5;
                    CommentViewModelV2 commentViewModelV2 = this.LIZ.f;
                    if (commentViewModelV2 != null && (commentParams = commentViewModelV2.u) != null && commentParams.enableTagRevision()) {
                        ImageView imageView6 = this.LIZ.j;
                        if (imageView6 != null && imageView6.getVisibility() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (i != 0) {
                                if (i == 1 && (imageView5 = this.LIZ.j) != null) {
                                    imageView5.setAlpha(0.5f);
                                }
                            } else {
                                ImageView imageView7 = this.LIZ.j;
                                if (imageView7 != null) {
                                    imageView7.setAlpha(1.0f);
                                }
                            }
                        }
                        ImageView imageView8 = this.LIZ.k;
                        if (imageView8 != null && imageView8.getVisibility() == 0) {
                            if (i != 0) {
                                if (i == 1 && (imageView4 = this.LIZ.k) != null) {
                                    imageView4.setAlpha(0.5f);
                                    return;
                                }
                                return;
                            }
                            ImageView imageView9 = this.LIZ.k;
                            if (imageView9 == null) {
                                return;
                            }
                            imageView9.setAlpha(1.0f);
                        }
                    }
                }

                @Override // X.C15RA
                public final void LIZ(int i) {
                    CommentParams commentParams;
                    ImageView imageView4;
                    ImageView imageView5;
                    String productId;
                    FloatWindowUI floatWindowUI = this.LIZ;
                    floatWindowUI.n = i;
                    CommentViewModelV2 commentViewModelV2 = floatWindowUI.f;
                    if (commentViewModelV2 != null && (commentParams = commentViewModelV2.u) != null && commentParams.enableTagRevision()) {
                        FloatWindowUI floatWindowUI2 = this.LIZ;
                        if (floatWindowUI2.n > ((Number) floatWindowUI2.o.getValue()).intValue() && ((imageView5 = this.LIZ.j) == null || imageView5.getVisibility() != 0)) {
                            ImageView imageView6 = this.LIZ.j;
                            if (imageView6 != null) {
                                imageView6.setAlpha(0.5f);
                            }
                            ImageView imageView7 = this.LIZ.j;
                            if (imageView7 != null) {
                                ExtensionsKt.visible(imageView7);
                            }
                            FloatWindowUI floatWindowUI3 = this.LIZ;
                            Context context = floatWindowUI3.e;
                            if (context != null) {
                                C15UM c15um = C15UM.LIZ;
                                CommentViewModelV2 commentViewModelV22 = floatWindowUI3.f;
                                if (commentViewModelV22 != null) {
                                    productId = commentViewModelV22.getProductId();
                                } else {
                                    productId = null;
                                }
                                c15um.getClass();
                                C15UM.LJIIJ(context, productId, true);
                            }
                        }
                        FloatWindowUI floatWindowUI4 = this.LIZ;
                        if (floatWindowUI4.n <= ((Number) floatWindowUI4.o.getValue()).intValue()) {
                            ImageView imageView8 = this.LIZ.j;
                            if ((imageView8 != null && imageView8.getVisibility() == 8) || (imageView4 = this.LIZ.j) == null) {
                                return;
                            }
                            ExtensionsKt.gone(imageView4);
                        }
                    }
                }
            });
        }
        this.c.observe(this, new AObjectS179S0100000_42(this, 29));
    }

    @Override // X.C15PT
    public final void LIZIZ(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.d;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += i;
            View view2 = this.d;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }
}
