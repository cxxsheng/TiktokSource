package com.ss.android.ugc.aweme.hotspot.quick.presenter;

import X.AbstractC1319510kKg;
import X.C1319610kKq;
import X.C1319820kLB;
import X.C509540Jrp;
import X.C895903Vi;
import Y.ACListenerS53S0100000_16;
import Y.AObjectS165S0100000_28;
import Y.AObjectS83S0200000_28;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class HotSpotArticlePresenter extends AbstractC1319510kKg {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 321));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 318));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 319));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 317));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 320));
    public ValueAnimator f;
    public C1319610kKq g;
    public Integer h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public final View W() {
        return (View) this.b.getValue();
    }

    public final void V(final boolean z) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            if (W().getTranslationY() < 10.0f) {
                return;
            }
        } else if (W().getTranslationY() >= W().getHeight() - 1) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0QRz
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                float fFloatValue;
                Float f;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                if (!z) {
                    fFloatValue = 1 - fFloatValue;
                }
                this.W().setAlpha(1 - fFloatValue);
                this.W().setTranslationY(this.W().getHeight() * fFloatValue);
            }
        });
        valueAnimatorOfFloat.start();
        this.f = valueAnimatorOfFloat;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        String strOptString2;
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        String strOptString3 = jSONObject.optString("eventName");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String strOptString4 = null;
        if (TextUtils.equals("setBottomBarColor", strOptString3)) {
            if (jSONObjectOptJSONObject != null) {
                strOptString2 = jSONObjectOptJSONObject.optString("color1");
                strOptString4 = jSONObjectOptJSONObject.optString("color2");
            } else {
                strOptString2 = null;
            }
            ((View) this.c.getValue()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString2));
            ((View) this.d.getValue()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString4));
            return;
        }
        if (!TextUtils.equals("setCommentBottomBarColor", strOptString3)) {
            return;
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("color1");
            strOptString4 = jSONObjectOptJSONObject.optString("color2");
        } else {
            strOptString = null;
        }
        ((View) this.c.getValue()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString));
        ((View) this.d.getValue()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString4));
    }

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) throws Resources.NotFoundException {
        MutableLiveData<Aweme> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        EventBusWrapper.register(this);
        this.g = hotSpotDetailPageContext.h;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(hotSpotDetailPageContext.b.getResources(), R.color.transparent);
        C1319610kKq c1319610kKq = this.g;
        if (c1319610kKq != null && (mutableLiveData2 = c1319610kKq.a) != null) {
            FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
            Intrinsics.checkNotNull(fragmentActivity);
            mutableLiveData2.observe(fragmentActivity, new AObjectS165S0100000_28(this, 68));
        }
        C1319610kKq c1319610kKq2 = this.g;
        if (c1319610kKq2 != null && (mutableLiveData = c1319610kKq2.l) != null) {
            mutableLiveData.observe(hotSpotDetailPageContext.a, new C509540Jrp(new ALambdaS912S0100000_28(this, 162)));
        }
        hotSpotDetailPageContext.i.b.observe(hotSpotDetailPageContext.a, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 18));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.e.getValue(), new ACListenerS53S0100000_16(this, 75));
        ((View) this.a.getValue()).setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), R.color.__res_0x7f060e33)));
        ((ImageView) this.e.getValue()).setImageResource(R.drawable.__res_0x7f082505);
    }
}
