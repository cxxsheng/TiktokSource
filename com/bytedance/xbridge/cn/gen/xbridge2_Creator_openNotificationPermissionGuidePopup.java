package com.bytedance.xbridge.cn.gen;

import X.C0L3J;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_openNotificationPermissionGuidePopup {
    public static IDLXBridgeMethod create() {
        return new C0L3J() { // from class: X.0L3I
            public final String c = "openNotificationPermissionGuidePopup";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final boolean canRunInBackground() {
                return false;
            }

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            public final Keva LIZJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission_popup_");
                sb.append(AccountProxyService.userService().getCurUserId());
                Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                return repo;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                XContextProviderFactory contextProviderFactory;
                Context context;
                ContextProviderFactory contextProviderFactory2;
                C0L3K params = (C0L3K) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String key = params.getKey();
                if (key == null) {
                    key = "";
                }
                Keva kevaLIZJ = LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(key);
                sb.append("_time");
                long j = kevaLIZJ.getLong(StringBuilderCache.release(sb), 0L);
                int i = 0;
                if (j != 0 && System.currentTimeMillis() - j < 86400000 && (i = LIZJ().getInt(key, 0)) == 3) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 2, "already popup 3 times", null, 4, null);
                    return;
                }
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if ((contextProviderFactory3 != null && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory2.provideInstance(Context.class)) != null) || ((contextProviderFactory = getContextProviderFactory()) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null)) {
                    C2397761Imx.LIZIZ.showNoticeSettingWhenChangeDialog(context);
                    if (i == 0) {
                        Keva kevaLIZJ2 = LIZJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(key);
                        sb2.append("_time");
                        kevaLIZJ2.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
                    }
                    LIZJ().storeInt(key, i + 1);
                    callback.onSuccess(new XBaseResultModel() { // from class: X.01Zr
                        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return new LinkedHashMap();
                        }

                        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject();
                        }
                    }, "Success");
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
            }
        };
    }
}
