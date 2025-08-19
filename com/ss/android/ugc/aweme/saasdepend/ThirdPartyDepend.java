package com.ss.android.ugc.aweme.saasdepend;

import X.C0VMG;
import X.C0VPC;
import X.C0VTI;
import X.C0VTJ;
import X.C805030VbG;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class ThirdPartyDepend implements C0VPC {
    public static final ThirdPartyDepend LIZ = new ThirdPartyDepend();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(848));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0VPC
    public final void LIZ(Context context, String platform, boolean z, C805030VbG callback) throws JSONException {
        IActivityResult iActivityResult;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0VTI c0vti = (C0VTI) LIZIZ.getValue();
        c0vti.getClass();
        String str = c0vti.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realOpenThirdPartyAuth, platform is ");
        sb.append(platform);
        sb.append(", needRawData is ");
        sb.append(z);
        AccountLog.LIZJ(str, StringBuilderCache.release(sb));
        c0vti.b = z;
        c0vti.c = callback;
        Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context);
        if (activityLIZIZ != 0 && (activityLIZIZ instanceof IActivityResult) && (iActivityResult = (IActivityResult) activityLIZIZ) != null) {
            if (z && (!Intrinsics.areEqual("weixin", platform) ? !(!Intrinsics.areEqual("qzone_sns", platform) ? !Intrinsics.areEqual("sina_weibo", platform) || ThirdApkUtils.isAppInstall(activityLIZIZ, "com.sina.weibo") : ThirdApkUtils.isAppInstall(activityLIZIZ, "com.tencent.mobileqq")) : !ThirdApkUtils.isAppInstall(activityLIZIZ, "com.tencent.mm"))) {
                C0VTJ c0vtj = new C0VTJ();
                c0vtj.LIZ = false;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("platform", platform);
                jSONObject.put("error_code", "-999");
                c0vtj.LIZIZ = jSONObject;
                callback.LIZ(c0vtj);
            }
            iActivityResult.setActivityResultListener(c0vti);
            Intent intentLJI = ((C0VMG) AccountProxyService.bindService()).LJI(activityLIZIZ);
            Intrinsics.checkNotNullExpressionValue(intentLJI, "getAuthorizeActivityStartIntent(...)");
            intentLJI.putExtra("platform", platform);
            intentLJI.putExtra("is_login", false);
            intentLJI.putExtra("IS_AUTHORIZE_ONLY", true);
            if (z) {
                intentLJI.putExtra("show_toast_or_dialog", false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activityLIZIZ, intentLJI, 1001);
        }
    }
}
