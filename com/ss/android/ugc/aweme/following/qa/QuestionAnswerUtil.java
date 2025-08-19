package com.ss.android.ugc.aweme.following.qa;

import X.C841080WsJ;
import X.C841120WsN;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.following.qa.ask.QuestionAskDialog;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class QuestionAnswerUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Function0 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (AccountProxyService.userService().isLogin()) {
            callback.invoke();
            return;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if (activityByContext != null) {
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(activityByContext);
            loginParamBuilder.setEnterFrom("wenda_detail");
            loginParamBuilder.LJFF = true;
            loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.19Ct
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) {
                }
            });
            iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
        }
    }

    public static void LIZIZ(Context context, QuestionInfoModel questionInfo, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(questionInfo, "questionInfo");
        if (!questionInfo.isReply() && StringsKt__StringsKt.isBlank(questionInfo.getQuestionText())) {
            DuxToast.showText(context, R.string.__res_0x7f11324c);
            return;
        }
        if (!questionInfo.isReply() && questionInfo.getQuestionText().length() < C841080WsJ.LIZ.getMin()) {
            DuxToast.showText(context, R.string.__res_0x7f11324e);
            return;
        }
        Hive.INSTANCE.getClass();
        ICommentService iCommentService = (ICommentService) Hive.LIZIZ(ICommentService.class);
        if (iCommentService != null && iCommentService.isRecording()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.finish();
                return;
            }
            return;
        }
        RecordConfig.Builder builder = new RecordConfig.Builder();
        if (questionInfo.isReply()) {
            str3 = UGCMonitor.TYPE_WENDA_ANSWER;
        } else {
            str3 = UGCMonitor.TYPE_WENDA_QUESTION;
        }
        builder.shootWay(str3);
        builder.enterMethod(questionInfo.getEnterMethod());
        builder.enterFrom(str);
        builder.translationType(3);
        builder.questionInfo(questionInfo);
        builder.fromGroupId(str2);
        AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS482S0200000_9(context, builder, 32));
    }

    public static void LIZJ(Context context, Integer num, Long l, String str, String str2, String str3) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if ((activityByContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityByContext) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            QuestionAskDialog.Companion.getClass();
            C841120WsN.LIZ(l, num, str, str2, str3).show(supportFragmentManager, "");
        }
    }
}
