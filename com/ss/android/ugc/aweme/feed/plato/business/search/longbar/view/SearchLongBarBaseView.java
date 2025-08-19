package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view;

import X.C0XNL;
import X.C1225570htA;
import X.C1225600htD;
import X.C2139408Jp;
import X.C8403039y;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS0S0100001_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.search.helper.SearchColdBootHelper;
import com.ss.android.ugc.aweme.search.helper.SearchPoiInfoHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class SearchLongBarBaseView extends FrameLayout {
    public final String a;
    public InterfaceC1659530tB6 b;
    public SearchLongBarViewModel c;
    public boolean d;
    public Animator e;
    public int f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final int k;
    public final AObjectS164S0100000_26 l;

    public abstract void LIZIZ();

    public void LJIIIZ(C2139408Jp event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final InterfaceC1659530tB6 getFeedContext() {
        return this.b;
    }

    public final boolean getFirstShow() {
        return this.d;
    }

    public String getSearchEntranceStyle() {
        return this.i;
    }

    public final int getStatusBarHeight() {
        return this.j;
    }

    @Override // android.view.View
    public String getTag() {
        return this.a;
    }

    public final int getTitleBarHeight() {
        return this.k;
    }

    public final SearchLongBarViewModel getViewModel() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZIZ();
    }

    public final void LJFF() {
        LJIILL(new ALambdaS910S0100000_26(this, 201));
    }

    public void LIZLLL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 2114));
        LJIILL(new ALambdaS910S0100000_26(this, CameraPositionSearchWaitTime.DEFAULT));
    }

    public final Aweme getCurrentAweme() {
        IFeedDataContext iFeedDataContextFeedDataContext;
        int currentPosition;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        IFeedDataContext iFeedDataContextFeedDataContext3;
        Aweme currentItem;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
        if (interfaceC1659530tB6 == null || (iFeedDataContextFeedDataContext3 = interfaceC1659530tB6.feedDataContext()) == null || (currentItem = iFeedDataContextFeedDataContext3.getCurrentItem()) == null) {
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.b;
            if (interfaceC1659530tB62 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB62.feedDataContext()) != null) {
                InterfaceC1659530tB6 interfaceC1659530tB63 = this.b;
                if (interfaceC1659530tB63 != null && (iFeedDataContextFeedDataContext2 = interfaceC1659530tB63.feedDataContext()) != null) {
                    currentPosition = iFeedDataContextFeedDataContext2.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                return iFeedDataContextFeedDataContext.getItem(currentPosition);
            }
            return null;
        }
        return currentItem;
    }

    public void LJ() {
        String aid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.g);
        eventMapBuilder.appendParam("search_entrance_style", getSearchEntranceStyle());
        eventMapBuilder.appendParam("launch_type", SearchColdBootHelper.INSTANCE.getLaunchTypeValue());
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        eventMapBuilder.appendParam("is_first_show", this.d ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "mobEntranceShow", "()V", "0");
        this.d = false;
    }

    public final void LJII() {
        Intrinsics.checkNotNullParameter(this, "view");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        float translationY = getTranslationY();
        valueAnimatorOfFloat.setDuration(Math.abs((long) (2 * translationY)));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(translationY, this, 13));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03d1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.setTranslationY(0.0f);
                this.setAlpha(1.0f);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03d0
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.setTranslationY(0.0f);
                this.setAlpha(1.0f);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void setFeedContext(InterfaceC1659530tB6 interfaceC1659530tB6) {
        this.b = interfaceC1659530tB6;
    }

    public final void setFirstShow(boolean z) {
        this.d = z;
    }

    public final void setViewModel(SearchLongBarViewModel searchLongBarViewModel) {
        this.c = searchLongBarViewModel;
    }

    public final void LJIIL(C2139408Jp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILL(new ALambdaS499S0200000_26(this, event, 37));
    }

    public final void LJIILL(Function1<? super SearchLongBarViewModel, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SearchLongBarViewModel searchLongBarViewModel = this.c;
        if (searchLongBarViewModel != null) {
            block.invoke(searchLongBarViewModel);
        }
    }

    public void LJIILIIL(C2139408Jp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZIZ) {
            LJIIL(event);
        } else {
            LJIIJJI(event);
        }
    }

    public void LJIILJJIL(C1225570htA model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EventBusWrapper.postSticky(new C1225600htD(model.LIZJ, model.LIZLLL, model.LJ));
    }

    public final void LJIIJJI(C2139408Jp event) {
        NextLiveData<C2139408Jp> nextLiveData;
        Animator animator;
        Intrinsics.checkNotNullParameter(event, "event");
        Animator animator2 = this.e;
        if (animator2 != null && animator2.isStarted() && (animator = this.e) != null) {
            animator.end();
        }
        if (getVisibility() == 0) {
            super.setVisibility(4);
            SearchLongBarViewModel searchLongBarViewModel = this.c;
            if (searchLongBarViewModel != null && (nextLiveData = searchLongBarViewModel.k) != null) {
                nextLiveData.setValue(event);
            }
            LJIILL(new ALambdaS499S0200000_26(event, this, 36));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.v.SearchLongBarBaseView", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_view_SearchLongBarBaseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(float f, float f2) {
        Number numberValueOf;
        if (C8403039y.LIZIZ()) {
            numberValueOf = Double.valueOf(f * 0.4d);
        } else {
            numberValueOf = Float.valueOf(f);
        }
        setTranslationY(numberValueOf.floatValue());
        setAlpha(1 - (f2 * 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLongBarBaseView(FragmentActivity context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "SearchLongBarBaseView";
        this.d = true;
        this.g = "homepage_hot";
        this.h = "search_bar_outer";
        this.i = "long_bar";
        this.j = ScreenUtils.getStatusBarHeight();
        this.k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.l = new AObjectS164S0100000_26(this, 76);
    }

    public final void LJIIJ(Animator animator, int i, long j) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Animator animator2 = this.e;
        if (animator2 != null && animator2.isStarted()) {
            if (i == this.f) {
                return;
            }
            Animator animator3 = this.e;
            if (animator3 != null) {
                animator3.end();
            }
        }
        animator.setStartDelay(j);
        this.e = animator;
        this.f = i;
        animator.start();
    }

    public final Map<String, String> LIZJ(String str, String str2, String str3, String str4) {
        String aid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.g);
        eventMapBuilder.appendParam("search_entrance_style", getSearchEntranceStyle());
        eventMapBuilder.appendParam("words_content", str2);
        eventMapBuilder.appendParam("words_source", this.h);
        eventMapBuilder.appendParamIfNotNull("group_id", str);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParamIfNotNull("enter_group_id", aid);
        eventMapBuilder.appendParamIfNotNull(MiPushCommandMessage.KEY_REASON, str4);
        eventMapBuilder.appendParamIfNotNull("impr_id", str3);
        eventMapBuilder.appendParamIfNotNull("box_impr_id", str3);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public static void LJIIIIZZ(SearchLongBarBaseView searchLongBarBaseView, String str, String str2, C1225570htA c1225570htA, Map map, int i) {
        Activity activityP;
        String strLIZ;
        String aid;
        String aid2;
        String authorUid;
        String str3;
        String str4;
        AwemeStatus status;
        String str5;
        String aid3;
        C1225570htA c1225570htA2 = c1225570htA;
        String str6 = str2;
        String str7 = str;
        String str8 = null;
        if ((i & 1) != 0) {
            str7 = null;
        }
        if ((i & 2) != 0) {
            str6 = null;
        }
        if ((i & 4) != 0) {
            c1225570htA2 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = searchLongBarBaseView.b;
        if (interfaceC1659530tB6 != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
            Aweme currentAweme = searchLongBarBaseView.getCurrentAweme();
            String str9 = "";
            if (str7 == null) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", searchLongBarBaseView.g);
                eventMapBuilder.appendParam("search_entrance_style", searchLongBarBaseView.getSearchEntranceStyle());
                eventMapBuilder.appendParam("launch_type", SearchColdBootHelper.INSTANCE.getLaunchTypeValue());
                Aweme currentAweme2 = searchLongBarBaseView.getCurrentAweme();
                if (currentAweme2 == null || (aid3 = currentAweme2.getAid()) == null) {
                    aid3 = "";
                }
                eventMapBuilder.appendParam("group_id", aid3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "mobPullSearch", "()V", "0");
            }
            if (currentAweme != null) {
                SearchPoiInfoHelper.INSTANCE.getClass();
                strLIZ = SearchPoiInfoHelper.LIZ(currentAweme);
            } else {
                strLIZ = null;
            }
            SearchPoiInfoHelper searchPoiInfoHelper = SearchPoiInfoHelper.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            searchPoiInfoHelper.putSearchPoiInfo(jSONObject, strLIZ);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activityP, "//search");
            smartRouteBuildRoute.withParam("enter_from", searchLongBarBaseView.g);
            if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
                aid = "";
            }
            smartRouteBuildRoute.withParam("group_id", aid);
            if (currentAweme == null || (aid2 = currentAweme.getAid()) == null) {
                aid2 = "";
            }
            smartRouteBuildRoute.withParam("enter_group_id", aid2);
            if (currentAweme == null || (authorUid = currentAweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            smartRouteBuildRoute.withParam("author_id", authorUid);
            smartRouteBuildRoute.withParam("tab_status", 1);
            smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
            smartRouteBuildRoute.withParam("search_entrance_style", searchLongBarBaseView.getSearchEntranceStyle());
            smartRouteBuildRoute.withParam("send_pull_search_success", true);
            if (currentAweme != null && (status = currentAweme.getStatus()) != null && (str5 = status.awemeId) != null) {
                str9 = str5;
            }
            smartRouteBuildRoute.withParam("aweme_id", str9);
            if (str7 != null) {
                smartRouteBuildRoute.withParam("keyword", str7);
            }
            if (str6 != null) {
                smartRouteBuildRoute.withParam("video_ph_word", str6);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("word", str6);
                if (c1225570htA2 != null) {
                    str3 = c1225570htA2.LIZLLL;
                } else {
                    str3 = null;
                }
                jSONObject2.put("word_id", str3);
                if (c1225570htA2 != null) {
                    str4 = c1225570htA2.LJ;
                } else {
                    str4 = null;
                }
                jSONObject2.put("word_log_id", str4);
                if (c1225570htA2 != null) {
                    str8 = c1225570htA2.LJ;
                }
                jSONObject2.put("box_impr_id", str8);
                smartRouteBuildRoute.withParam("video_ph_word_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    smartRouteBuildRoute.withParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.toString();
            smartRouteBuildRoute.withParam("video_info_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            smartRouteBuildRoute.open();
        }
    }
}
