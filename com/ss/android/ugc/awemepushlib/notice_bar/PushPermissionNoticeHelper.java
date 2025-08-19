package com.ss.android.ugc.awemepushlib.notice_bar;

import X.C0HDD;
import Y.ACListenerS2S2300000_2;
import Y.ACListenerS2S2400000_2;
import android.app.Activity;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class PushPermissionNoticeHelper {
    public static final PushPermissionNoticeHelper LIZ = new PushPermissionNoticeHelper();

    @JvmStatic
    public static final boolean LIZ(Activity activity, String title, String subTitle, long j, final Runnable runnable, final Function1<? super Boolean, Unit> clickAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPushPermissionBar() called with: activity = ");
        sb.append(activity);
        sb.append(", title = ");
        sb.append(title);
        sb.append(", subTitle = ");
        sb.append(subTitle);
        CrashlyticsWrapper.log(4, "PushPermissionNoticeHelper", StringBuilderCache.release(sb));
        if (C0HDD.LIZJ(activity)) {
            return false;
        }
        final String str = "feed_back";
        final String str2 = "feed_back_bottom_banner";
        LIZ.getClass();
        final HashMap map = new HashMap();
        map.put("show_reason", "feed_back");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        final DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, NoticeBizProxy.INSTANCE.LJIIJ());
        builder.setLeftTitle(title);
        builder.setLeftSubTitle(subTitle);
        builder.setLeftIconAttrs(AFLambdaS353S0000000_1.get$arr$(452));
        builder.setLeftTextAttrs(AFLambdaS354S0000000_2.get$arr$(186));
        builder.setLeftSubTitleAttrs(AFLambdaS354S0000000_2.get$arr$(187));
        builder.setUseButtonStyleAtEnd(true);
        builder.setRightTitle(R.string.__res_0x7f118bff);
        builder.setRightTextAttrs(new Function1<DuxButton, Unit>() { // from class: com.ss.android.ugc.awemepushlib.notice_bar.PushPermissionNoticeHelper$showPushPermissionBar$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DuxButton duxButton) {
                DuxButton duxButton2 = duxButton;
                Intrinsics.checkNotNullParameter(duxButton2, "<this>");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS2S2300000_2(map, str, str2, clickAction, builder, 4));
                return Unit.INSTANCE;
            }
        });
        builder.setRightIconAttrs(new Function1<ImageView, Unit>() { // from class: com.ss.android.ugc.awemepushlib.notice_bar.PushPermissionNoticeHelper$showPushPermissionBar$1$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
                ImageView imageView2 = imageView;
                Intrinsics.checkNotNullParameter(imageView2, "<this>");
                imageView2.setImageResource(R.drawable.__res_0x7f082ecc);
                imageView2.setImageTintList(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS2S2400000_2(builder, map, clickAction, str, str2, runnable, 1));
                return Unit.INSTANCE;
            }
        });
        builder.setDuration(j);
        builder.build().show();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "feed_back");
            jSONObject.put("guide_type", "feed_back_bottom_banner");
            jSONObject.put("event_type", "show");
            jSONObject.put("notify_type", "default");
            Set<Map.Entry> setEntrySet = map.entrySet();
            if (setEntrySet != null) {
                for (Map.Entry entry : setEntrySet) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportShowDialogEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.ReportUtils", "reportShowDialogEvent", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }
}
