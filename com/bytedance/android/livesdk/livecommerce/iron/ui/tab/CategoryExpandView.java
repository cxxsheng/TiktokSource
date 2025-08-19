package com.bytedance.android.livesdk.livecommerce.iron.ui.tab;

import X.C0XNL;
import X.C2345921GlX;
import X.C321390Cc2;
import X.C622090OLk;
import X.C622230OLy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryLineaLayoutManager;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryRecyclerView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS46S0500000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class CategoryExpandView extends ConstraintLayout {
    public final View a;
    public final View b;
    public final TextView c;
    public final ConstraintLayout d;
    public final FrameLayout e;
    public State f;
    public Integer g;
    public Pair<Integer, Integer> h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State STATE_COLLAPSED;
        public static final State STATE_EXPANDED;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("STATE_COLLAPSED", 0);
            STATE_COLLAPSED = state;
            State state2 = new State("STATE_EXPANDED", 1);
            STATE_EXPANDED = state2;
            State[] stateArr = {state, state2};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final boolean H1() {
        if (this.f == State.STATE_EXPANDED) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.tab.CategoryExpandView", "com_bytedance_android_livesdk_livecommerce_iron_ui_tab_CategoryExpandView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CategoryExpandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryExpandView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = State.STATE_COLLAPSED;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3476, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-2, -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h2e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h_0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h2b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c78);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u3y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    public final void E1(CategoryRecyclerView categoryRecyclerView, FrameLayout categoryRecyclerViewContainer, RelativeLayout relativeLayout) {
        int iIntValue;
        Object objCreateFailure;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(categoryRecyclerView, "categoryRecyclerView");
        Intrinsics.checkNotNullParameter(categoryRecyclerViewContainer, "categoryRecyclerViewContainer");
        if (relativeLayout == null) {
            return;
        }
        if (relativeLayout.indexOfChild(this) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(relativeLayout, this);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 53;
        categoryRecyclerViewContainer.addView(this, layoutParams);
        this.d.setBackgroundColor(0);
        setBackgroundColor(0);
        this.b.setBackgroundResource(R.drawable.__res_0x7f081a31);
        View view = this.b;
        int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(16);
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
        this.c.setVisibility(8);
        if (this.e.indexOfChild(categoryRecyclerView) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.e, categoryRecyclerView);
        }
        Integer num = this.g;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        categoryRecyclerViewContainer.addView(categoryRecyclerView, iIntValue, new FrameLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.LIZJ(42)));
        this.g = null;
        this.e.setVisibility(8);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CategoryLineaLayoutManager categoryLineaLayoutManager = new CategoryLineaLayoutManager(context);
        categoryLineaLayoutManager.setOrientation(0);
        categoryRecyclerView.setLayoutManager(categoryLineaLayoutManager);
        C2345921GlX c2345921GlX = C2345921GlX.LIZ;
        int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(8);
        int iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(0);
        c2345921GlX.getClass();
        RecyclerView.ItemDecoration decoration = C2345921GlX.LIZIZ(3, iLIZJ2, iLIZJ3, false, true);
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        categoryRecyclerView.LJJ();
        categoryRecyclerView.addItemDecoration(decoration);
        Pair<Integer, Integer> pair = this.h;
        if (pair != null) {
            int iIntValue2 = pair.getFirst().intValue();
            int iIntValue3 = pair.getSecond().intValue();
            try {
                RecyclerView.LayoutManager layoutManager = categoryRecyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iIntValue2, iIntValue3);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ir.cat.cat17", "scr1tposwoff1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        this.f = State.STATE_COLLAPSED;
    }

    public final void D1(CategoryRecyclerView categoryRecyclerView, FrameLayout categoryRecyclerViewContainer, RelativeLayout relativeLayout, C622090OLk promotionListParams) {
        Intrinsics.checkNotNullParameter(categoryRecyclerView, "categoryRecyclerView");
        Intrinsics.checkNotNullParameter(categoryRecyclerViewContainer, "categoryRecyclerViewContainer");
        Intrinsics.checkNotNullParameter(promotionListParams, "promotionListParams");
        if (relativeLayout == null) {
            return;
        }
        C321390Cc2.LIZIZ(this.a, null, null, new ALambdaS46S0500000_51(this, promotionListParams, categoryRecyclerView, categoryRecyclerViewContainer, relativeLayout, 0));
        new C622230OLy("livesdk_list_tab_more_show", promotionListParams).LJII("c19983.d324484");
    }
}
