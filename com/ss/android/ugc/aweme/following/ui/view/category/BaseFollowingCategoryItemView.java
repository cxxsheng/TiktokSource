package com.ss.android.ugc.aweme.following.ui.view.category;

import X.C0XNL;
import X.C0XO9;
import X.C19460310y6;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.experiment.FollowingRelationUnfollowManageOpt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseFollowingCategoryItemView extends FrameLayout {
    public Map<Integer, View> a;
    public C0XO9 b;
    public String c;
    public String d;
    public int e;
    public int f;
    public final Lazy g;

    public abstract void LIZIZ();

    public abstract String getCategory();

    public abstract int getIconRes();

    public final String getNotice() {
        return this.d;
    }

    public final int getNoticeCount() {
        return this.e;
    }

    public final String getPosition() {
        return this.c;
    }

    private final Keva getKeva() {
        return (Keva) this.g.getValue();
    }

    public final C0XO9 getMParams() {
        C0XO9 c0xo9 = this.b;
        if (c0xo9 != null) {
            return c0xo9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mParams");
        return null;
    }

    public final void LIZJ() {
        Map<Integer, String> map = C19460310y6.LIZ;
        String category = getCategory();
        int i = this.f;
        Intrinsics.checkNotNullParameter(category, "category");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("name", category);
        eventMapBuilderNewBuilder.appendParam("order", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("grouping_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobCategoryShowV2", "(Ljava/lang/String;I)V", "0");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.alg).getVisibility() == 0) {
            Keva keva = getKeva();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("badge_show_time");
            sb.append(getMParams().LJFF());
            String strRelease = StringBuilderCache.release(sb);
            Keva keva2 = getKeva();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("badge_show_time");
            sb2.append(getMParams().LJFF());
            keva.storeInt(strRelease, keva2.getInt(StringBuilderCache.release(sb2), 0) + 1);
        }
    }

    public final void LIZLLL() {
        String strValueOf;
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460310y6.LJJI("click");
        String category = getCategory();
        String position = this.c;
        String notice = this.d;
        int i = this.e;
        int i2 = this.f;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (Intrinsics.areEqual(notice, "number")) {
            if (i > 99) {
                strValueOf = "99+";
            } else {
                strValueOf = String.valueOf(i);
            }
        } else {
            strValueOf = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("name", category);
        eventMapBuilderNewBuilder.appendParam("position", position);
        eventMapBuilderNewBuilder.appendParam("notice_type", notice);
        eventMapBuilderNewBuilder.appendParam("number_cnt", strValueOf);
        eventMapBuilderNewBuilder.appendParam("order", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_grouping_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobCategoryClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "0");
        LIZIZ();
        this.d = "null";
        ((DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.alg)).hide();
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("badge_click");
        sb.append(getMParams().LJFF());
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void setNoticeCount(int i) {
        this.e = i;
    }

    public final void setOrder(int i) {
        this.f = i;
    }

    public final void setMParams(C0XO9 c0xo9) {
        Intrinsics.checkNotNullParameter(c0xo9, "<set-?>");
        this.b = c0xo9;
    }

    public final void setNotice(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void setPosition(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.cat.BaseFollowingCategoryItemView", "com_ss_android_ugc_aweme_following_ui_view_category_BaseFollowingCategoryItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBadge(C0XO9 c0xo9) {
        if (!c0xo9.LIZJ()) {
            return;
        }
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("badge_click");
        sb.append(c0xo9.LJFF());
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            return;
        }
        Keva keva2 = getKeva();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("badge_show_time");
        sb2.append(c0xo9.LJFF());
        if (keva2.getInt(StringBuilderCache.release(sb2), 0) >= c0xo9.LIZIZ()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.alg).setVisibility(0);
    }

    public void setCount(int i) {
        String strValueOf;
        this.e = i;
        if (i <= 0) {
            LIZ(R.id._3fk_res_0x7f0abf38).setVisibility(8);
            return;
        }
        if (i > 99) {
            strValueOf = "99+";
        } else {
            strValueOf = String.valueOf(i);
        }
        LIZ(R.id._3fk_res_0x7f0abf38).setVisibility(0);
        TextView textView = (TextView) LIZ(R.id._3fk_res_0x7f0abf38);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" (");
        sb.append(strValueOf);
        sb.append(')');
        textView.setText(StringBuilderCache.release(sb));
        this.d = "number";
    }

    public final void setParams(C0XO9 params) {
        String strLJI;
        Intrinsics.checkNotNullParameter(params, "params");
        setMParams(params);
        TextView textView = (TextView) LIZ(R.id.tv_title);
        if (LargeFontModeService.LIZ().isLargeFontMode() && params.LIZ().length() > 0) {
            strLJI = params.LIZ();
        } else {
            strLJI = params.LJI();
        }
        textView.setText(strLJI);
        int iconRes = getIconRes();
        ((ImageView) LIZ(R.id.i7x)).setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconRes);
        lightenImageRequestBuilderLoad.into((ISmartImageView) LIZ(R.id.i7x));
        lightenImageRequestBuilderLoad.display();
        setBadge(params);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 2246));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFollowingCategoryItemView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d11e9, this, true);
        setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f08200b));
        ViewCompat.setElevation(this, DimensUtilKt.getDp(2));
        if (FollowingRelationUnfollowManageOpt.LIZ()) {
            ((TextView) LIZ(R.id.tv_title)).setTextSize(12.0f);
        }
        this.c = "top";
        this.d = "null";
        this.f = -1;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(632));
    }
}
