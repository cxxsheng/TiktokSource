package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0SK3;
import X.C1473905j4;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioItemViewHolderNew;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS61S0010000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class AudioItemViewHolderNew extends RecyclerView.ViewHolder {
    public final C0SK3 a;
    public final ImageView b;
    public final ImageView c;
    public final AppCompatTextView d;
    public ObjectAnimator e;
    public int f;
    public long g;

    public final void j2() {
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

    public final void k2(boolean z) {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1473905j4.LIZLLL(itemView, new ALambdaS61S0010000_17(z, 0), new ALambdaS848S0100000_17(this, 174), false);
        this.itemView.setSelected(z);
    }

    public final void h2(Effect effect) {
        boolean z;
        int i = 1;
        if (getAdapterPosition() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            AppCompatTextView appCompatTextView = this.d;
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            k2(false);
            i2(1);
            return;
        }
        if (effect == null) {
            return;
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        AppCompatTextView appCompatTextView2 = this.d;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setVisibility(0);
        }
        AppCompatTextView appCompatTextView3 = this.d;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(effect.getName());
        }
        k2(false);
        VEApiComponentProxy vEApiComponentProxy = VEApiComponentProxy.a;
        if (!vEApiComponentProxy.LLZZ(effect)) {
            if (vEApiComponentProxy.Yb(effect)) {
                i = 2;
            } else {
                i = 0;
            }
        }
        i2(i);
    }

    public final void i2(int i) {
        int i2;
        AppCompatTextView appCompatTextView;
        if (getAdapterPosition() != 0 && i != (i2 = this.f)) {
            this.f = i;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                    } else {
                        this.g = System.currentTimeMillis();
                        ImageView imageView = this.b;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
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
                    if (2 == i2 && this.g > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
                        if (jCurrentTimeMillis >= 100) {
                            j2();
                            return;
                        } else {
                            TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.0SKE
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.j2();
                                }
                            }, 100 - jCurrentTimeMillis);
                            return;
                        }
                    }
                    j2();
                    return;
                }
            }
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            AppCompatTextView appCompatTextView2 = this.d;
            if (appCompatTextView2 == null) {
                return;
            }
            appCompatTextView2.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioItemViewHolderNew(ConstraintLayout parent, C0SK3 c0sk3) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = c0sk3;
        this.f = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0SKC
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                AudioItemViewHolderNew audioItemViewHolderNew = this.d;
                C0SK3 c0sk32 = audioItemViewHolderNew.a;
                if (c0sk32 != null) {
                    c0sk32.LIZ(audioItemViewHolderNew.getAdapterPosition(), v);
                }
            }
        });
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z0_res_0x7f0ac8bf);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_l_res_0x7f0a78b7);
        this.d = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4z3_res_0x7f0ac8c2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40k_res_0x7f0ac8d7);
    }
}
