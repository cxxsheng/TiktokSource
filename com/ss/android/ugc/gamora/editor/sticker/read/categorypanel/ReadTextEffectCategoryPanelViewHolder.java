package com.ss.android.ugc.gamora.editor.sticker.read.categorypanel;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C1473905j4;
import X.C1FG5;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextEffectCategoryPanelViewHolder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS72S0010000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ReadTextEffectCategoryPanelViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int k = 0;
    public final C1FG5 a;
    public final ImageView b;
    public final ImageView c;
    public final AppCompatTextView d;
    public ObjectAnimator e;
    public final ImageView f;
    public int g;
    public long h;
    public Function2<? super String, ? super String, Integer> i;
    public boolean j;

    public final void i2() {
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ImageView imageView = this.b;
        int i = 8;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            if (this.j) {
                i = 0;
            }
            imageView2.setVisibility(i);
        }
    }

    public final void j2(boolean z) {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1473905j4.LIZLLL(itemView, new ALambdaS72S0010000_50(z, 1), AFLambdaS345S0000000_47.get$arr$(124), false);
        this.itemView.setSelected(z);
    }

    public final void h2(int i) {
        ImageView imageView;
        int i2 = this.g;
        if (i == i2) {
            return;
        }
        this.g = i;
        int i3 = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (imageView = this.b) != null) {
                            imageView.setVisibility(8);
                            return;
                        }
                        return;
                    }
                } else {
                    this.h = System.currentTimeMillis();
                    ImageView imageView2 = this.b;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
                        objectAnimatorOfFloat.setRepeatMode(1);
                        objectAnimatorOfFloat.setDuration(800L);
                        objectAnimatorOfFloat.setRepeatCount(-1);
                        objectAnimatorOfFloat.start();
                        this.e = objectAnimatorOfFloat;
                    }
                    AppCompatTextView appCompatTextView = this.d;
                    if (appCompatTextView != null) {
                        appCompatTextView.setVisibility(8);
                    }
                    ImageView imageView3 = this.f;
                    if (imageView3 == null) {
                        return;
                    }
                    imageView3.setVisibility(8);
                    return;
                }
            } else {
                if (2 == i2 && this.h > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
                    if (jCurrentTimeMillis >= 100) {
                        i2();
                        return;
                    } else {
                        TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.1FG3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.i2();
                            }
                        }, 100 - jCurrentTimeMillis);
                        return;
                    }
                }
                i2();
                return;
            }
        }
        ImageView imageView4 = this.b;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
        AppCompatTextView appCompatTextView2 = this.d;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setVisibility(0);
        }
        ImageView imageView5 = this.f;
        if (imageView5 == null) {
            return;
        }
        if (!this.j) {
            i3 = 8;
        }
        imageView5.setVisibility(i3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadTextEffectCategoryPanelViewHolder(ConstraintLayout parent, C1FG5 c1fg5) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = c1fg5;
        this.g = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FG2
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ReadTextEffectCategoryPanelViewHolder readTextEffectCategoryPanelViewHolder = this.d;
                C1FG5 c1fg52 = readTextEffectCategoryPanelViewHolder.a;
                if (c1fg52 != null) {
                    c1fg52.LIZ(readTextEffectCategoryPanelViewHolder.getAdapterPosition(), v);
                }
            }
        });
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z0_res_0x7f0ac8bf);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_l_res_0x7f0a78b7);
        this.d = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z3_res_0x7f0ac8c2);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z1_res_0x7f0ac8c0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40k_res_0x7f0ac8d7);
        if (CameraUIUnifyV1.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z2_res_0x7f0ac8c1).setBackgroundResource(R.drawable.__res_0x7f080512);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4zz_res_0x7f0ac8be);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f080585);
        }
    }
}
