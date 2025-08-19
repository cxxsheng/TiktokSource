package com.ss.android.ugc.aweme.verify;

import X.C803530VXg;
import Y.ACListenerS48S1000000_13;
import Y.ACListenerS73S1100000_19;
import android.app.Activity;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IRealNameService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class RealNameServiceImpl implements IRealNameService {
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRealNameService
    public Map<String, BridgeMethod> getBridges(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("realNameAuth", new C803530VXg(contextProviderFactory)));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRealNameService
    public boolean showRealNameDialogWithIcon(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString(MiPushMessage.KEY_TITLE);
        String strOptString2 = params.optString("desc");
        String strOptString3 = params.optString("button_text");
        String strOptString4 = params.optString("position");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return false;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(topActivity);
        builder.setIcon(R.drawable.__res_0x7f08245a);
        builder.setTitle(strOptString);
        builder.setMessage(strOptString2);
        builder.setPositiveButton(strOptString3, new ACListenerS73S1100000_19(topActivity, strOptString4, 6));
        builder.setNegativeButton("取消", new ACListenerS48S1000000_13(strOptString4, 1));
        DmtDialog dmtDialogCreate = builder.create();
        if (dmtDialogCreate != null) {
            dmtDialogCreate.showDmtDialog();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", strOptString4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("realname_verify_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.verify.RealNameServiceImpl", "com.ss.android.ugc.aweme.verify.RealNameServiceImpl", "showRealNameDialogWithIcon", "(Lorg/json/JSONObject;)Z", "0");
        return true;
    }
}
