package com.tt.miniapp.permission.ui;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SubscribeMsgLynxView extends BaseLynxAuthView {
    public static final Companion Companion = new Companion();
    public static final Lazy<String> schemaPrefix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(587));

    @Override // com.tt.miniapp.permission.ui.BaseLynxAuthView
    public String getTag() {
        return "SubscribeMsgLynxView";
    }

    public static final class Companion {
        public final String getSchemaPrefix() {
            return SubscribeMsgLynxView.schemaPrefix$delegate.getValue();
        }
    }

    @Override // com.tt.miniapp.permission.ui.BaseLynxAuthView
    public String generateSchema() {
        Object obj;
        String string;
        try {
            SandboxJsonObject sandboxJsonObject = this.property.permissionInfo.get(0).extraData;
            String string2 = null;
            if (sandboxJsonObject != null) {
                obj = sandboxJsonObject.get("subscribe_entity");
            } else {
                obj = null;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) obj;
            Uri.Builder builderAppendQueryParameter = Uri.parse(Companion.getSchemaPrefix()).buildUpon().appendQueryParameter(Constants.APP_ID, this.appContext.getAppInfo().getAppId()).appendQueryParameter("app_name", Uri.encode(this.appContext.getAppInfo().getAppName())).appendQueryParameter("icon_url", this.appContext.getAppInfo().getIcon()).appendQueryParameter("privacy_configured", String.valueOf(jSONObject.optBoolean("privacy_configured"))).appendQueryParameter("enable_educate_tip", String.valueOf(jSONObject.optBoolean("enable_educate_tip")));
            Object objOpt = jSONObject.opt("tpl_data");
            if (objOpt != null) {
                string = objOpt.toString();
            } else {
                string = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("tpl_data", string);
            Object objOpt2 = jSONObject.opt("dialog_data");
            if (objOpt2 != null) {
                string2 = objOpt2.toString();
            }
            String string3 = builderAppendQueryParameter2.appendQueryParameter("dialog_data", string2).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "parse(schemaPrefix).buil…)\n            .toString()");
            return string3;
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.sub22", "gesc", "java/lang/ClassCastException", ProfileManager.VERSION);
            throw new RuntimeException("subscribe message request is null");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeMsgLynxView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
