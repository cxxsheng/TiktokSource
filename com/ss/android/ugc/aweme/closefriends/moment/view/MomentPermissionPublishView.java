package com.ss.android.ugc.aweme.closefriends.moment.view;

import X.C0XNL;
import X.C1044620dBJ;
import X.C1404750mYA;
import X.C1405120mYl;
import X.C2219308g0;
import X.InterfaceC1774060w9p;
import android.content.Context;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MomentPermissionPublishView extends FrameLayout implements InterfaceC1774060w9p {
    public static final /* synthetic */ int d = 0;
    public String a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.InterfaceC1774060w9p
    public View getView() {
        return this;
    }

    public String getDefaultPublishText() {
        return this.a;
    }

    private final View getPublishRootView() {
        return (View) this.b.getValue();
    }

    private final DuxTextView getPublishTv() {
        return (DuxTextView) this.c.getValue();
    }

    @Override // X.InterfaceC1774060w9p
    public void setDefaultPublishText(String str) {
        this.a = str;
    }

    @Override // X.InterfaceC1774060w9p
    public void setOnClickListener(Function1<? super String, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        View publishRootView = getPublishRootView();
        if (publishRootView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, publishRootView, new ALambdaS885S0100000_1(block, (Function1<? super Boolean, Unit>) 73));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.v.MomentPermissionPublishView", "com_ss_android_ugc_aweme_closefriends_moment_view_MomentPermissionPublishView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPermissionPublishView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 129));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 130));
        View.inflate(context, R.layout.__res_0x7f0d2627, this);
        View publishRootView = getPublishRootView();
        if (publishRootView != null) {
            C1044620dBJ.LJJJLL(publishRootView, MomentService.INSTANCE.LJJJJLL().LIZ(44));
        }
        LIZIZ(C1404750mYA.LIZ(getDefaultPublishText(), null, context));
    }

    @Override // X.InterfaceC1774060w9p
    public final void LIZ(int i) {
        Context context;
        if (!FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() || (context = getContext()) == null) {
            return;
        }
        if (i == 5) {
            View publishRootView = getPublishRootView();
            if (publishRootView != null) {
                publishRootView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0848f5));
            }
        } else if (i == C1405120mYl.LIZIZ.LIZJ()) {
            View publishRootView2 = getPublishRootView();
            if (publishRootView2 != null) {
                publishRootView2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0848f7));
            }
        } else {
            View publishRootView3 = getPublishRootView();
            if (publishRootView3 != null) {
                publishRootView3.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f085c26));
            }
        }
        LIZIZ(C1404750mYA.LIZ(getDefaultPublishText(), Integer.valueOf(i), context));
    }

    public final void LIZIZ(CharSequence charSequence) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("  ");
        BrandService brandService = BrandService.INSTANCE;
        String string = charSequence.toString();
        brandService.getClass();
        sb.append(brandService.getString(string, BrandService.LIZIZ));
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2219308g0(getContext(), R.drawable.__res_0x7f081da0), 0, 1, 33);
        DuxTextView publishTv = getPublishTv();
        if (publishTv != null) {
            publishTv.setText(spannableString);
        }
    }
}
