package com.ss.android.ugc.aweme.enterprise.bridge.bullet;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class DownloadOfficeFileMethod extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadOfficeFileMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "downloadOfficeFile";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
            String strOptString = params.optString("download_url");
            if (strOptString == null) {
                strOptString = "";
            }
            iEnterpriseServiceLJJJJLL.LJJJ(activity, strOptString, params.optString("directory"), params.optString("sub_directory"), params.optString("download_loading_title"), params.optJSONObject("download_params"), params.optBoolean("no_toast", false), params.optBoolean("no_process", false), new ALambdaS888S0100000_4(iReturn, 185), new ALambdaS869S0100000_38(iReturn, 177), params.optString("download_host"));
        }
    }
}
