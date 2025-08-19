package com.ss.android.ugc.aweme.detail.widget;

import X.C0LOJ;
import X.C0M2K;
import X.C0XNL;
import X.C14HE;
import X.C20123413hl;
import X.C20279914Gs;
import X.C2038007rr;
import X.C2227308hI;
import X.C2278308pW;
import X.C551540LdN;
import X.C555640Ljz;
import X.C843403Bd;
import X.C846603Cj;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.widget.HideReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.vm.DetailFeedFakeCoverFirstFrameOpt;
import com.ss.android.ugc.aweme.feed.vm.DetailFeedFakeCoverShowOpt;
import com.ss.android.ugc.aweme.feed.vm.FeedLoadCoverInfo;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class FakeCoverTransitionView extends RelativeLayout {
    public CoverImageView a;
    public String b;
    public C2038007rr c;
    public final C0LOJ d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;
    public long h;
    public String i;

    private final ImageDisplayListener getCoverLoadListener() {
        return (ImageDisplayListener) this.f.getValue();
    }

    private final Observer<FeedLoadCoverInfo> getObserver() {
        return (Observer) this.g.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C2038007rr c2038007rr;
        MutableLiveData<FeedLoadCoverInfo> mutableLiveData;
        TimonTransmit.android_view_View_removeCallbacks(this, this.d);
        if (DetailFeedFakeCoverShowOpt.LIZ()) {
            Context context = getContext();
            if ((context instanceof LifecycleOwner) && context != null && (c2038007rr = this.c) != null && (mutableLiveData = c2038007rr.b) != null) {
                mutableLiveData.removeObserver(getObserver());
            }
        }
        super.onDetachedFromWindow();
    }

    public final void onLoadFakeEvent(int i) {
        MutableLiveData<Integer> mutableLiveData;
        C2038007rr c2038007rr = this.c;
        if (c2038007rr != null && (mutableLiveData = c2038007rr.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.w.FakeCoverTransitionView", "com_ss_android_ugc_aweme_detail_widget_FakeCoverTransitionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(HideReason hideReason) {
        C2038007rr c2038007rr;
        MutableLiveData<FeedLoadCoverInfo> mutableLiveData;
        Intrinsics.checkNotNullParameter(hideReason, "hideReason");
        if (getVisibility() == 8) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.d);
        setVisibility(8);
        C20123413hl.LIZIZ(hideReason.getDesc(), this.b, "fake_cover_gone_reason");
        C20123413hl.LIZIZ(Long.valueOf(System.currentTimeMillis() - this.h), this.b, "fake_cover_show_duration");
        if (hideReason == HideReason.FIRST_FRAME) {
            onLoadFakeEvent(3);
        } else {
            onLoadFakeEvent(2);
        }
        if (DetailFeedFakeCoverShowOpt.LIZ()) {
            Context context = getContext();
            if ((context instanceof LifecycleOwner) && context != null && (c2038007rr = this.c) != null && (mutableLiveData = c2038007rr.b) != null) {
                mutableLiveData.removeObserver(getObserver());
            }
        }
    }

    public final void LIZ(FeedParam param) {
        Intent intent;
        UrlModel urlModel;
        float floatExtra;
        float floatExtra2;
        String aid;
        FragmentActivity fragmentActivity;
        MutableLiveData<C555640Ljz> mutableLiveData;
        LifecycleOwner lifecycleOwner;
        C2038007rr c2038007rr;
        MutableLiveData<FeedLoadCoverInfo> mutableLiveData2;
        Activity activity;
        Activity activity2;
        Lazy lazy;
        Activity activity3;
        Intent intent2;
        Activity activity4;
        Intrinsics.checkNotNullParameter(param, "param");
        Context context = getContext();
        Integer numValueOf = null;
        if ((context instanceof Activity) && (activity4 = (Activity) context) != null) {
            intent = activity4.getIntent();
        } else {
            intent = null;
        }
        this.b = param.getEventType();
        boolean booleanExtra = false;
        if (!TextUtils.equals(param.getFrom(), "from_chat") && !TextUtils.equals(param.getFrom(), "from_profile_other") && !TextUtils.equals(param.getFrom(), "from_profile_self") && (intent == null || (!intent.getBooleanExtra("scale_transition", false) && !intent.getBooleanExtra("fake_cover_transition", false)))) {
            Context context2 = getContext();
            if (!(context2 instanceof Activity) || (activity3 = (Activity) context2) == null || (intent2 = activity3.getIntent()) == null || !intent2.getBooleanExtra("scale_transition", false)) {
                setVisibility(8);
                return;
            }
        }
        Object object = param.getObject();
        if (object == null) {
            if (intent != null) {
                try {
                    object = intent.getSerializableExtra("cover_model_url");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.w.FakeCoverTransitionView", "serializable", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                object = null;
            }
        }
        if ((object instanceof UrlModel) && (urlModel = (UrlModel) object) != null) {
            float coverWidth = param.getCoverWidth();
            if (intent != null) {
                floatExtra = intent.getFloatExtra("cover_model_url_width", 0.0f);
            } else {
                floatExtra = 0.0f;
            }
            float fMax = Math.max(coverWidth, floatExtra);
            float coverHeight = param.getCoverHeight();
            if (intent != null) {
                floatExtra2 = intent.getFloatExtra("cover_model_url_height", 0.0f);
            } else {
                floatExtra2 = 0.0f;
            }
            float fMax2 = Math.max(coverHeight, floatExtra2);
            if (intent != null) {
                aid = intent.getStringExtra("cover_aid");
            } else {
                aid = null;
            }
            if (fMax != 0.0f && fMax2 != 0.0f) {
                this.h = System.currentTimeMillis();
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0b21, this);
                if (aid == null || aid.length() == 0) {
                    aid = param.getAid();
                }
                this.i = aid;
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
                if (awemeById == null) {
                    Context context3 = getContext();
                    if (context3 instanceof Activity) {
                        activity = (Activity) context3;
                    } else {
                        activity = null;
                    }
                    if (activity != null && (lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1(activity, "fake_cover_aweme", 24))) != null) {
                        awemeById = (Aweme) lazy.getValue();
                    } else {
                        awemeById = null;
                    }
                    Context context4 = getContext();
                    if ((context4 instanceof Activity) && (activity2 = (Activity) context4) != null) {
                        C0M2K.LIZIZ(activity2, "fake_cover_aweme");
                    }
                }
                Aweme awemeLIZ = C551540LdN.LIZ(awemeById);
                if (awemeLIZ != null && awemeLIZ.getAwemeType() == -1) {
                    LIZIZ(HideReason.AWEME_BLOCKED);
                    return;
                }
                this.a = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e34);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme type is ");
                if (awemeLIZ != null) {
                    numValueOf = Integer.valueOf(awemeLIZ.getAwemeType());
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                new C20279914Gs().LJIJJLI(getContext(), awemeLIZ, this.a, C14HE.LJIJI, 0, this.b);
                UIUtils.updateLayoutMargin(this, 0, C14HE.LJIIJJI(), 0, C14HE.LJIJ);
                setVisibility(0);
                TimonTransmit.android_view_View_postDelayed(this, this.d, 2000L);
                onLoadFakeEvent(0);
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("fake_cover_place_holder", false);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
                lightenImageRequestBuilderLoad.into(this.a);
                if (booleanExtra) {
                    lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstBGInverse));
                }
                lightenImageRequestBuilderLoad.display(getCoverLoadListener());
                if (DetailFeedFakeCoverShowOpt.LIZ()) {
                    Object context5 = getContext();
                    if ((context5 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context5) != null && (c2038007rr = this.c) != null && (mutableLiveData2 = c2038007rr.b) != null) {
                        mutableLiveData2.observe(lifecycleOwner, getObserver());
                    }
                }
                if (((Boolean) DetailFeedFakeCoverFirstFrameOpt.LIZ.getValue()).booleanValue()) {
                    Context context6 = getContext();
                    if ((context6 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context6) != null) {
                        C846603Cj.b.getClass();
                        C846603Cj c846603CjLIZ = C843403Bd.LIZ(fragmentActivity);
                        if (c846603CjLIZ != null && (mutableLiveData = c846603CjLIZ.a) != null) {
                            mutableLiveData.observe(fragmentActivity, new C2278308pW(new ALambdaS897S0100000_13(this, NitaOptAB.OPEN_ALL)));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0LOJ] */
    public FakeCoverTransitionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new Runnable() { // from class: X.0LOJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ(HideReason.AUTO_DISMISS);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 230));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 174));
    }
}
