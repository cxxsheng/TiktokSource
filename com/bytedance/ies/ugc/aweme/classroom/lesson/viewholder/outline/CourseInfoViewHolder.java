package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline;

import X.C0XNL;
import X.C842370WuO;
import X.C842420WuT;
import X.C844120WxD;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.UserInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CourseInfoViewHolder extends C842420WuT<C842370WuO> implements View.OnClickListener {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public C842370WuO g;

    public final TextView i2() {
        return (TextView) this.f.getValue();
    }

    public CourseInfoViewHolder() {
        super(R.layout.__res_0x7f0d06a4);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 149));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 152));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 150));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 151));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, CourseInfoViewHolder.class.getName());
            h2(this, view);
        }
    }

    public static void h2(CourseInfoViewHolder courseInfoViewHolder, View view) {
        Course course;
        List<UserInfo> teacherList;
        UserInfo userInfo;
        String teacherProfileSchema;
        String simpleName;
        if (Intrinsics.areEqual(view, courseInfoViewHolder.d.getValue()) || Intrinsics.areEqual(view, courseInfoViewHolder.c.getValue())) {
            C842370WuO c842370WuO = courseInfoViewHolder.g;
            if (c842370WuO != null && (course = c842370WuO.LIZ) != null && (teacherList = course.getTeacherList()) != null && (userInfo = (UserInfo) CollectionsKt___CollectionsKt.firstOrNull((List) teacherList)) != null && (teacherProfileSchema = userInfo.getTeacherProfileSchema()) != null) {
                Uri.Builder builderBuildUpon = Uri.parse(teacherProfileSchema).buildUpon();
                HashMap<String, String> mapZk1 = courseInfoViewHolder.getRootViewModel().Zk1();
                String str = mapZk1.get("path_tab");
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                builderBuildUpon.appendQueryParameter("path_tab", str);
                String str3 = mapZk1.get("path_entrance");
                if (str3 == null) {
                    str3 = "";
                }
                builderBuildUpon.appendQueryParameter("path_entrance", str3);
                String str4 = mapZk1.get("course_play_detail_page");
                if (str4 != null) {
                    str2 = str4;
                }
                builderBuildUpon.appendQueryParameter("enter_from", str2);
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (SmartRouter.canOpen(string)) {
                    SmartRouter.buildRoute(courseInfoViewHolder.getContext(), string).open();
                }
            }
            C844120WxD.LJIILIIL(courseInfoViewHolder.getRootViewModel().Zk1());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(courseInfoViewHolder.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.vie.out9.CourseInfoViewHolder", "com_bytedance_ies_ugc_aweme_classroom_lesson_viewholder_outline_CourseInfoViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        boolean z;
        UserInfo userInfo;
        C842370WuO item = (C842370WuO) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        this.g = item;
        super.onBind(item, i, list);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.c.getValue(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.d.getValue(), this);
        List<UserInfo> teacherList = item.LIZ.getTeacherList();
        if (teacherList != null && (userInfo = (UserInfo) CollectionsKt___CollectionsKt.firstOrNull((List) teacherList)) != null) {
            View view = (View) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-ivTeacherAvatar>(...)");
            ViewExtensionsKt.LJIIIIZZ(view);
            View view2 = (View) this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-tvTeacherName>(...)");
            ViewExtensionsKt.LJIIIIZZ(view2);
            String avatarUrl = userInfo.getAvatarUrl();
            if (avatarUrl != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(avatarUrl);
                lightenImageRequestBuilderLoad.into((SmartImageView) this.c.getValue());
                lightenImageRequestBuilderLoad.display();
            }
            ((TextView) this.d.getValue()).setText(userInfo.getUserName());
        } else {
            View view3 = (View) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "<get-ivTeacherAvatar>(...)");
            ViewExtensionsKt.makeGone(view3);
            View view4 = (View) this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(view4, "<get-tvTeacherName>(...)");
            ViewExtensionsKt.makeGone(view4);
        }
        String title = item.LIZ.getTitle();
        if (title != null) {
            ((TextView) this.e.getValue()).setText(title);
        }
        String studyExpireTimeCopywriterPlans = item.LIZ.getStudyExpireTimeCopywriterPlans();
        if (studyExpireTimeCopywriterPlans != null && studyExpireTimeCopywriterPlans.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            TextView textViewI2 = i2();
            Intrinsics.checkNotNullExpressionValue(textViewI2, "<get-tvExpireTime>(...)");
            textViewI2.setVisibility(8);
            return;
        }
        i2().setText(studyExpireTimeCopywriterPlans);
        long expireTime = (item.LIZ.getExpireTime() * 1000) - System.currentTimeMillis();
        if (expireTime <= 0) {
            i2().setTextColor(-119723);
            TextView textViewI22 = i2();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable.setColor(268315733);
            textViewI22.setBackground(gradientDrawable);
        } else if (expireTime <= 604800000) {
            i2().setTextColor(-119723);
            TextView textViewI23 = i2();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable2.setColor(268315733);
            textViewI23.setBackground(gradientDrawable2);
        } else {
            i2().setTextColor(-1726605277);
            TextView textViewI24 = i2();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable3.setColor(219551779);
            textViewI24.setBackground(gradientDrawable3);
        }
        TextView textViewI25 = i2();
        Intrinsics.checkNotNullExpressionValue(textViewI25, "<get-tvExpireTime>(...)");
        textViewI25.setVisibility(0);
    }
}
