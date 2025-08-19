package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class bullet_Creator_bindThirdPart {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0VdF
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
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "bindThirdPart";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("platform");
                if (strOptString != null && strOptString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    iReturn.onFailed(2, "Invalid params, there is no platform");
                    AccountLog.LIZJ("bindThirdPart", "Invalid params, there is no platform");
                    return;
                }
                Context context = getContext();
                if (context instanceof IActivityResult) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set activity result with platform:");
                    sb.append(strOptString);
                    sb.append(" context is ");
                    sb.append(Reflection.getOrCreateKotlinClass(context.getClass()).getQualifiedName());
                    AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb));
                    ((IActivityResult) context).setActivityResultListener(new ActivityResultListener() { // from class: X.0VdH
                        @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                        public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
                            InterfaceC537170KvI interfaceC537170KvI = iReturn;
                            JSONObject jSONObject = new JSONObject();
                            if (i2 == -1) {
                                jSONObject.put("err_code", 0);
                            } else if (intent != null && intent.hasExtra("error_code")) {
                                jSONObject.put("err_code", intent.getIntExtra("error_code", 3));
                            } else {
                                jSONObject.put("err_code", 3);
                            }
                            if (intent != null && intent.hasExtra("show_tip")) {
                                jSONObject.put("err_msg", intent.getStringExtra("show_tip"));
                            }
                            interfaceC537170KvI.onSuccess(jSONObject, 1, "JSB_SUCCESS");
                            return true;
                        }
                    });
                    if (context instanceof Activity) {
                        Intent intentLJI = ((C0VMG) AccountProxyService.bindService()).LJI(context);
                        intentLJI.putExtra("platform", strOptString);
                        intentLJI.putExtra("is_login", false);
                        intentLJI.putExtra("is_only_fetch_token", false);
                        intentLJI.putExtra("show_toast_or_dialog", false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start activity with platform:");
                        sb2.append(strOptString);
                        AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intentLJI, 10000);
                        return;
                    }
                    AccountLog.LIZJ("bindThirdPart", "start activity failed with not activity");
                    return;
                }
                if (context != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("JSB_FAIL with platform:");
                    sb3.append(strOptString);
                    sb3.append(" context is ");
                    sb3.append(Reflection.getOrCreateKotlinClass(context.getClass()).getQualifiedName());
                    AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("JSB_FAIL with platform:");
                    sb4.append(strOptString);
                    sb4.append(" context is null");
                    AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb4));
                }
                iReturn.onFailed(0, "JSB_FAIL");
            }
        };
    }
}
