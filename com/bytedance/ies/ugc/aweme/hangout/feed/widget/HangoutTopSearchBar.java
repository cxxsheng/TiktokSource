package com.bytedance.ies.ugc.aweme.hangout.feed.widget;

import X.C0XNL;
import X.C1044620dBJ;
import X.C1351490lAG;
import X.C1BKR;
import X.C2002107m4;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.bean.LSearchEntrance;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class HangoutTopSearchBar extends ConstraintLayout {
    public final Lazy a;
    public final DuxImageView b;
    public final DuxTextView c;
    public final View d;
    public final DuxTextView e;
    public boolean f;
    public Word g;
    public boolean h;

    private final String getEventType() {
        return (String) this.a.getValue();
    }

    private final Word getValidWord() {
        String word;
        Word word2 = this.g;
        if (word2 == null || (word = word2.getWord()) == null || word.length() == 0) {
            return null;
        }
        return this.g;
    }

    public final void L1() {
        Word validWord = getValidWord();
        if (validWord == null) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", E1(validWord), "com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar", "com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar", "mobTrendingWordsClick", "()V", "0");
    }

    public final void H1() {
        String word;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//search");
        Word word2 = this.g;
        if (word2 != null) {
            word = word2.getWord();
        } else {
            word = null;
        }
        smartRouteBuildRoute.withParam("video_ph_word", word);
        smartRouteBuildRoute.withParam("search_from", "Ltab_recom_search");
        D1(smartRouteBuildRoute, false);
        smartRouteBuildRoute.open();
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.w.HangoutTopSearchBar", "com_bytedance_ies_ugc_aweme_hangout_feed_widget_HangoutTopSearchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Map<String, String> E1(Word word) {
        String sarFrom;
        CommentExtraInfo extraInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
        eventMapBuilderNewBuilder.appendParam("search_entrance_style", "input");
        eventMapBuilderNewBuilder.appendParam("words_source", "search_bar_outer");
        eventMapBuilderNewBuilder.appendParam("words_content", word.getWord());
        eventMapBuilderNewBuilder.appendParam("words_position", "0");
        C1044620dBJ.LIZ("group_id", word.getId(), eventMapBuilderNewBuilder);
        C1044620dBJ.LIZ("impr_id", word.getImprId(), eventMapBuilderNewBuilder);
        Params params = word.getParams();
        if (params != null && (extraInfo = params.getExtraInfo()) != null) {
            sarFrom = extraInfo.getSarFrom();
        } else {
            sarFrom = null;
        }
        C1044620dBJ.LIZ("sar_from", sarFrom, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final void I1(boolean z) {
        setDarkMode(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, this, 215));
        DuxTextView duxTextView = this.e;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 216));
        this.e.setContentDescription(getContext().getString(R.string.__res_0x7f11385b, this.e.getText()));
        this.c.setContentDescription(getContext().getString(R.string.__res_0x7f113879, this.c.getText()));
    }

    public final void P1(Word word) {
        String word2;
        this.g = word;
        DuxTextView duxTextView = this.c;
        if (word == null || (word2 = word.getWord()) == null) {
            word2 = "";
        }
        if (StringsKt__StringsKt.isBlank(word2)) {
            word2 = "搜你想看的";
        }
        duxTextView.setText(word2);
        if (!this.f) {
            this.f = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
            eventMapBuilderNewBuilder.appendParam("search_entrance_style", "input");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar", "com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar", "mobShowSearch", "()V", "0");
        }
        Word validWord = getValidWord();
        if (validWord != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", E1(validWord), "com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar", "com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar", "mobTrendingWordsShow", "()V", "0");
        }
    }

    private final void setDarkMode(boolean z) {
        if (this.h ^ z) {
            this.h = z;
            if (z) {
                setBackgroundResource(R.drawable.__res_0x7f0823d4);
                Drawable drawable = this.b.getDrawable();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                DrawableCompat.setTint(drawable, ViewUtilsKt.LIZIZ(R.color.__res_0x7f060dd4, appContextManager.getApplicationContext()));
                ViewUtilsKt.LJI(R.color.__res_0x7f060dd4, this.c);
                View view = this.d;
                Intrinsics.checkNotNullParameter(view, "<this>");
                view.setBackgroundColor(ViewUtilsKt.LIZIZ(R.color.__res_0x7f060dcf, appContextManager.getApplicationContext()));
                ViewUtilsKt.LJI(R.color.__res_0x7f060dd6, this.e);
                return;
            }
            setBackgroundResource(R.drawable.__res_0x7f0823d5);
            Drawable drawable2 = this.b.getDrawable();
            AppContextManager appContextManager2 = AppContextManager.INSTANCE;
            DrawableCompat.setTint(drawable2, ViewUtilsKt.LIZIZ(R.color.__res_0x7f060dc7, appContextManager2.getApplicationContext()));
            ViewUtilsKt.LJI(R.color.__res_0x7f060dc7, this.c);
            View view2 = this.d;
            Intrinsics.checkNotNullParameter(view2, "<this>");
            view2.setBackgroundColor(ViewUtilsKt.LIZIZ(R.color.__res_0x7f060dc4, appContextManager2.getApplicationContext()));
            ViewUtilsKt.LJI(R.color.__res_0x7f060dbf, this.e);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HangoutTopSearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(SmartRoute smartRoute, boolean z) {
        Aweme awemeAl1;
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(getContext());
        if (fragmentActivityTryAsFragmentActivity != null && (awemeAl1 = C2002107m4.al1(fragmentActivityTryAsFragmentActivity)) != null) {
            smartRoute.withParam("group_id", awemeAl1.getAid());
            smartRoute.withParam("enter_group_id", awemeAl1.getAid());
            smartRoute.withParam("author_id", awemeAl1.getAuthorUid());
        }
        smartRoute.withParam("enter_from", getEventType());
        smartRoute.withParam("search_entrance_style", "input");
        smartRoute.withParam("is_search_button", ProfileManager.VERSION);
        smartRoute.withParam("previous_page", getEventType());
        C1BKR.LIZIZ.LJIJI(smartRoute, new C1351490lAG(LSearchEntrance.HangoutTopBar, getEventType(), z, null, null, 48));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HangoutTopSearchBar(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
