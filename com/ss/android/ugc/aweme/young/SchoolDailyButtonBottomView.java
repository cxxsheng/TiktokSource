package com.ss.android.ugc.aweme.young;

import X.AbstractC550300LbN;
import X.C0XNL;
import X.C1318760kJT;
import X.C1994307ko;
import X.C2025607pr;
import X.C2025707ps;
import X.C562730LvQ;
import X.InterfaceC296260Bcb;
import X.InterfaceC550250LbI;
import Y.AObjectS151S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.social.SocialData;
import defpackage.v2;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SchoolDailyButtonBottomView extends AbstractC550300LbN implements View.OnClickListener {
    public String q;
    public String r;
    public String s;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    public static String LJJII(String str) {
        if (Intrinsics.areEqual(str, "school_detail_player")) {
            return "school_detail_player_shoot_button";
        }
        if (!Intrinsics.areEqual(str, "school_detail")) {
            return str;
        }
        return "school_detail_shoot_button";
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.i.getViewModel().j.observe(owner, new AObjectS151S0100000_13(this, 116));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIFFI(this, view);
        } else {
            OperateMonitor.onClick(view, SchoolDailyButtonBottomView.class.getName());
            LJJIFFI(this, view);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        ImageView imageView;
        Drawable drawable;
        if (view == null) {
            return;
        }
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context mContext = this.d;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        c562730LvQ.getClass();
        String schoolId = C562730LvQ.LIZ(mContext).getSchoolId();
        String str = "";
        if (schoolId == null) {
            schoolId = "";
        }
        this.q = schoolId;
        Context mContext2 = this.d;
        Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
        String previousPage = C562730LvQ.LIZ(mContext2).getPreviousPage();
        if (previousPage != null) {
            str = previousPage;
        }
        this.r = str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), this);
        String str2 = this.r;
        String str3 = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previousPage");
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, "school_daily")) {
            SchoolService schoolService = SchoolService.INSTANCE;
            Context context = this.d;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            String str4 = this.q;
            if (str4 != null) {
                str3 = str4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("schoolId");
            }
            schoolService.LIZJ(new InterfaceC296260Bcb() { // from class: X.0e6O
                @Override // X.InterfaceC296260Bcb
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC296260Bcb
                public final void LIZJ() {
                }

                @Override // X.InterfaceC296260Bcb
                public final void LIZ(String schoolName, String schoolId2) {
                    Intrinsics.checkNotNullParameter(schoolName, "schoolName");
                    Intrinsics.checkNotNullParameter(schoolId2, "schoolId");
                    C562730LvQ c562730LvQ2 = C1994307ko.b;
                    Context context2 = this.LIZ.d;
                    Intrinsics.checkNotNullExpressionValue(context2, "access$getMContext$p$s-1110670009(...)");
                    c562730LvQ2.getClass();
                    C562730LvQ.LIZ(context2).setSchoolId(schoolId2);
                    this.LIZ.i.onInternalEvent(new C21629419e5(63));
                }
            }, "school_daily", activity, str3);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vpt);
        if (textView != null) {
            textView.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f113025));
        }
        SchoolService schoolService2 = SchoolService.INSTANCE;
        if (schoolService2.LJIILL()) {
            Context mContext3 = this.d;
            Intrinsics.checkNotNullExpressionValue(mContext3, "mContext");
            if (TextUtils.equals(C562730LvQ.LIZ(mContext3).getFrom(), "school_detail_player") && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.voc)) != null && (drawable = ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f082b6c)) != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                if (drawableMutate != null) {
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.white));
                    imageView.setImageDrawable(drawableMutate);
                }
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vpt);
            if (textView2 != null) {
                textView2.setText(BrandService.INSTANCE.getString(schoolService2.getSchoolConfig().getSchoolCircleShootBtnTitle()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolDailyButtonBottomView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.s = "";
    }

    public static void LJJIFFI(SchoolDailyButtonBottomView schoolDailyButtonBottomView, View view) {
        Context context;
        String aid;
        schoolDailyButtonBottomView.getClass();
        String simpleName = null;
        if (view != null && (context = view.getContext()) != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String str = schoolDailyButtonBottomView.q;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("schoolId");
                str = null;
            }
            SocialData socialData = new SocialData(null, null, 0, null, null, str, null, null);
            C562730LvQ c562730LvQ = C1994307ko.b;
            Context mContext = schoolDailyButtonBottomView.d;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            c562730LvQ.getClass();
            String from = C562730LvQ.LIZ(mContext).getFrom();
            Intrinsics.checkNotNullExpressionValue(from, "getFrom(...)");
            schoolDailyButtonBottomView.s = from;
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay(LJJII(schoolDailyButtonBottomView.s));
            builder.shootEnterFrom(schoolDailyButtonBottomView.s);
            builder.socialData(socialData);
            builder.creationId(string);
            builder.translationType(3);
            IExternalService.Companion companion = IExternalService.Companion;
            companion.loadPluginWithDouyinOS().then(new ALambdaS232S0300000_9(schoolDailyButtonBottomView, context, builder, 101));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("creation_id", string);
            eventMapBuilderNewBuilder.appendParam("shoot_way", LJJII(schoolDailyButtonBottomView.s));
            Aweme aweme = schoolDailyButtonBottomView.a;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("enter_from", schoolDailyButtonBottomView.s);
            SchoolService schoolService = SchoolService.INSTANCE;
            Aweme aweme2 = schoolDailyButtonBottomView.a;
            C2025607pr c2025607pr = new C2025607pr();
            c2025607pr.LIZ = schoolDailyButtonBottomView.s;
            schoolService.LJ(aweme2, new C2025707ps(c2025607pr), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 110));
            eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideMobService().onEventV3("shoot", eventMapBuilderNewBuilder.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(schoolDailyButtonBottomView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.young.SchoolDailyButtonBottomView", "com_ss_android_ugc_aweme_young_SchoolDailyButtonBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
