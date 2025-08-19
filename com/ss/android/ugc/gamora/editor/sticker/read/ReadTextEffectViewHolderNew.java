package com.ss.android.ugc.gamora.editor.sticker.read;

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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectViewHolderNew;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS72S0010000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ReadTextEffectViewHolderNew extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int i = 0;
    public final C1FG5 a;
    public final ImageView b;
    public final ImageView c;
    public final AppCompatTextView d;
    public ObjectAnimator e;
    public int f;
    public long g;
    public Function2<? super String, ? super String, Integer> h;

    public final void i2() {
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
    }

    public final void j2(boolean z) {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1473905j4.LIZLLL(itemView, new ALambdaS72S0010000_50(z, 0), new ALambdaS881S0100000_50(this, 421), false);
        this.itemView.setSelected(z);
    }

    public final void h2(int i2) {
        int i3;
        AppCompatTextView appCompatTextView;
        ImageView imageView;
        if (getAdapterPosition() != 0 && i2 != (i3 = this.f)) {
            this.f = i2;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4 && (imageView = this.b) != null) {
                                imageView.setVisibility(8);
                                return;
                            }
                            return;
                        }
                    } else {
                        this.g = System.currentTimeMillis();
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
                        if (getAdapterPosition() == 0 || (appCompatTextView = this.d) == null) {
                            return;
                        }
                        appCompatTextView.setVisibility(8);
                        return;
                    }
                } else {
                    if (2 == i3 && this.g > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
                        if (jCurrentTimeMillis >= 100) {
                            i2();
                            return;
                        } else {
                            TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.1FG7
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
            ImageView imageView3 = this.b;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            AppCompatTextView appCompatTextView2 = this.d;
            if (appCompatTextView2 == null) {
                return;
            }
            appCompatTextView2.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadTextEffectViewHolderNew(ConstraintLayout parent, C1FG5 c1fg5) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = c1fg5;
        this.f = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FG6
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ReadTextEffectViewHolderNew readTextEffectViewHolderNew = this.d;
                C1FG5 c1fg52 = readTextEffectViewHolderNew.a;
                if (c1fg52 != null) {
                    c1fg52.LIZ(readTextEffectViewHolderNew.getAdapterPosition(), v);
                }
            }
        });
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z0_res_0x7f0ac8bf);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_l_res_0x7f0a78b7);
        this.d = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z3_res_0x7f0ac8c2);
    }
}
