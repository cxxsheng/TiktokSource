package com.ss.android.ugc.aweme.compliance.protection.parentalplatform;

import X.C858660XfZ;
import android.app.Activity;
import android.content.ClipData;
import android.text.TextUtils;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ParentalPlatformShareManager {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        boolean zBooleanValue = ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(161), AFLambdaS326S0000000_28.get$arr$(162))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(163), AFLambdaS326S0000000_28.get$arr$(164))).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Experiment open status: teen mode open status: ");
        sb.append(zBooleanValue);
        sb.append(", teen mode is opened by self: ");
        sb.append(zBooleanValue2);
        ALog.i("parental_platform_share", StringBuilderCache.release(sb));
        if (zBooleanValue && zBooleanValue2) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(int i, String url) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "qq";
            }
        } else {
            str = "weixin";
        }
        if (!TextUtils.isEmpty(str)) {
            UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
            ClipData clipDataNewPlainText = ClipData.newPlainText(url, url);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, null, 6);
            ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(str), ActivityStack.getTopActivity());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder r0 = new com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder
            r0.<init>(r4)
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.build()
            if (r0 == 0) goto L4b
            java.lang.String r3 = r0.getStartPagePath()
            java.util.Map r0 = r0.getStartPageQuery()
            if (r0 == 0) goto L25
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r0)
            if (r2 != 0) goto L2a
        L25:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
        L2a:
            java.lang.String r0 = "enter_from"
            r2.put(r0, r5)
            if (r3 == 0) goto L4d
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder r1 = new com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder
            r1.<init>(r4)
            java.lang.String r0 = "start_page"
            r1.removeCustomField(r0)
            r1.startPageAndQuery(r3, r2)
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r1.build()
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.toSchema()
            if (r0 == 0) goto L4d
            return r0
        L4b:
            r3 = 0
            goto L25
        L4d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager.LIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static void LIZJ(Activity activity, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        if (((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(165), AFLambdaS326S0000000_28.get$arr$(166))).booleanValue()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111e14).show();
            return;
        }
        sharePackage.getExtras().putString("enter_method", "kid_platform_share");
        ComplianceServiceProvider.settingsService().LIZJ("ParentalPlatformShareManager shareByIM");
        ComplianceServiceProvider.parentalService().checkBeforeShareByIM(new C858660XfZ(TokenEnum.PARENT_PLATFORM_IM_SHARE_CHECK).LIZJ(), new ALambdaS564S0200000_39(activity, sharePackage, 86));
    }
}
