package com.ss.android.ugc.aweme.familiar.friends_story.ui.view;

import X.C0FGY;
import X.C0XNL;
import X.C104P;
import X.C118D;
import X.C119Z;
import X.C391270FFq;
import X.C783010Ugq;
import X.InterfaceC19329010cv;
import android.content.Context;
import android.content.res.Configuration;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.WaterfallNewFriendNoticeView;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.recuser.decoupling.GridLayoutInfoGroup;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class StoryFlowEmptyView extends FrameLayout {
    public final C783010Ugq a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final View g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9744m;

    public final C783010Ugq getPageParam() {
        return this.a;
    }

    private final C0FGY getFindMateChannelAdapter() {
        return (C0FGY) this.j.getValue();
    }

    private final C0FGY getNewFriendNoticeAdapter() {
        return (C0FGY) this.i.getValue();
    }

    private final WaterfallNewFriendNoticeView getNewFriendNoticeView() {
        return (WaterfallNewFriendNoticeView) this.h.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.b.getValue();
    }

    private final C0FGY getTopEmptyViewAdapter() {
        return (C0FGY) this.e.getValue();
    }

    public final ConcatAdapter getConcatAdapter() {
        return (ConcatAdapter) this.d.getValue();
    }

    public final GridLayoutInfoGroup getGridLayoutInfoGroup() {
        return (GridLayoutInfoGroup) this.c.getValue();
    }

    public final C104P getRecUserConfig() {
        return (C104P) this.f9744m.getValue();
    }

    public final InterfaceC19329010cv getRecUserModule() {
        return (InterfaceC19329010cv) this.l.getValue();
    }

    public final View getTopEmptyView() {
        return (View) this.f.getValue();
    }

    public final void LIZ() {
        addView(getRecyclerView(), new ViewGroup.LayoutParams(-1, -1));
        FamiliarTabService.INSTANCE.getNewFriendDotHelper().LIZLLL().observe(this.a.LIZ, new C391270FFq(new ALambdaS907S0100000_23(this, 368)));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        GridLayoutManager gridLayoutManager;
        super.onConfigurationChanged(configuration);
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            gridLayoutManager.setSpanCount(getGridLayoutInfoGroup().getSpanCount());
        }
        getRecyclerView().invalidateItemDecorations();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.ui.v.StoryFlowEmptyView", "com_ss_android_ugc_aweme_familiar_friends_story_ui_view_StoryFlowEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFlowEmptyView(Context context, C783010Ugq pageParam) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        this.a = pageParam;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS533S0200000_8(context, this, 26));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 129));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(228));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 185));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(context, 172));
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1090, null, false);
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 183));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 182));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(context, 181));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(context, this, 14));
        this.f9744m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 184));
    }

    public final void LIZIZ(boolean z, boolean z2) {
        TextView textView;
        boolean z3 = true;
        if (z2) {
            ConcatAdapter concatAdapter = getConcatAdapter();
            C0FGY adapter = getNewFriendNoticeAdapter();
            concatAdapter.getClass();
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            concatAdapter.a.LIZ(0, adapter);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getTopEmptyView(), R.id.hpj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionFunctionsKt.setMarginCompat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1);
            }
            WaterfallNewFriendNoticeView newFriendNoticeView = getNewFriendNoticeView();
            if (newFriendNoticeView != null) {
                C119Z c119z = C119Z.LIZ;
                if (C119Z.LJII() <= 0) {
                    z3 = false;
                }
                newFriendNoticeView.LJI(new C118D(z3, FamiliarTabService.INSTANCE.baseService().LLILZIL()));
            }
        } else {
            getConcatAdapter().LLLLLIL(getNewFriendNoticeAdapter());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getTopEmptyView(), R.id.hpj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionFunctionsKt.setMarginCompat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1);
            }
        }
        getConcatAdapter().LLLLIL(getTopEmptyViewAdapter());
        View topEmptyView = getTopEmptyView();
        if (topEmptyView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(topEmptyView, R.id.hph)) != null) {
            textView.setText(BrandService.INSTANCE.getString("你可以发布新{social_brand}或添加朋友"));
        }
        if (z) {
            getConcatAdapter().LLLLLIL(getFindMateChannelAdapter());
            getConcatAdapter().LLLLIL(getRecUserModule().adapter());
        } else {
            getConcatAdapter().LLLLLIL(getRecUserModule().adapter());
            getConcatAdapter().LLLLIL(getFindMateChannelAdapter());
        }
    }
}
