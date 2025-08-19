package com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.jsb;

import X.AbstractC528510KhK;
import X.C1316200kFL;
import X.C1985107jK;
import X.C961710b1a;
import X.InterfaceC528520KhL;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.TimeManagementSchemaSetting;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenagerProtectionToolsItemClickMethod extends AbstractC528510KhK implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 164));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        String strLIZIZ;
        InterfaceC528520KhL params = (InterfaceC528520KhL) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Number item = params.getItem();
        if (Intrinsics.areEqual(item, Integer.valueOf(ToolsItemType.TEEN_MODE.getType()))) {
            C1316200kFL.LIZJ((Context) this.d.getValue());
            return;
        }
        if (Intrinsics.areEqual(item, Integer.valueOf(ToolsItemType.TIME_MANAGEMENT.getType()))) {
            Context contextLIZJ = (Context) this.d.getValue();
            if (contextLIZJ == null && (contextLIZJ = ActivityUtil.INSTANCE.LIZJ()) == null) {
                return;
            }
            C961710b1a c961710b1a = (C961710b1a) TimeManagementSchemaSetting.LIZIZ.getValue();
            if (c961710b1a == null || (strLIZIZ = c961710b1a.LIZIZ()) == null) {
                strLIZIZ = "sslocal://webcast_redirect?entry=usage_management&scheme_query=enter_from%3Dteen_mode_setting&url_query=enter_from%3Dteen_mode_setting";
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
                C1985107jK.LIZ(contextLIZJ, "teen_mode_setting", new ALambdaS178S1100000_1(strLIZIZ, contextLIZJ, 21));
                return;
            } else {
                AntiAddictionServiceImpl.LIZIZ().LJJJJIZL(contextLIZJ, "teen_mode_setting");
                return;
            }
        }
        Activity activity = null;
        if (Intrinsics.areEqual(item, Integer.valueOf(ToolsItemType.PARENTAL_PROTECTION.getType()))) {
            C1316200kFL.LIZIZ((Context) this.d.getValue(), null);
            return;
        }
        if (!Intrinsics.areEqual(item, Integer.valueOf(ToolsItemType.GET_MONEY_BACK.getType()))) {
            return;
        }
        if (this.d.getValue() instanceof Activity) {
            Context context = (Context) this.d.getValue();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            activity = (Activity) context;
        }
        C1316200kFL.LIZ(activity);
    }
}
