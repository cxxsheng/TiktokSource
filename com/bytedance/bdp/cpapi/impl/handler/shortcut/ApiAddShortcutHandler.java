package com.bytedance.bdp.cpapi.impl.handler.shortcut;

import X.C0JLX;
import X.C0JLZ;
import X.C614702Le;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.cpapi.impl.handler.shortcut.ApiAddShortcutHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ApiAddShortcutHandler extends C0JLX {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiAddShortcutHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C0JLX
    public final void LIZ(C0JLZ paramParser, ApiInvokeInfo apiInvokeInfo) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ShortcutService shortcutService = (ShortcutService) this.LIZ.getService(ShortcutService.class);
        if (!shortcutService.isSupported()) {
            callbackFeatureNotSupport();
            return;
        }
        final ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = paramParser.LIZ;
        if ((jSONObject instanceof JSONObject) && jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("agreement")) != null) {
            JsonUtils.Companion.forEachJSONObject(jSONArrayOptJSONArray, new Function2<Integer, JSONObject, Unit>() { // from class: com.bytedance.bdp.cpapi.impl.handler.shortcut.ApiAddShortcutHandler$handleApi$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, JSONObject jSONObject2) {
                    num.intValue();
                    JSONObject obj = jSONObject2;
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    try {
                        String name = obj.optString("name");
                        String url = obj.optString("url");
                        Intrinsics.checkNotNullExpressionValue(name, "name");
                        if (!StringsKt__StringsKt.isBlank(name)) {
                            Intrinsics.checkNotNullExpressionValue(url, "url");
                            if (!StringsKt__StringsKt.isBlank(url)) {
                                arrayList.add(new C614702Le(name, url));
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.sho2.ApiAddShortcutHandler$handleApi$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("ApiAddShortcutHandler", e);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        shortcutService.installShortcut(new ShortcutRequest(shortcutService.getShortcutEntityFromContext(), arrayList), new ShortcutResultCallback() { // from class: X.0JLU
            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                this.LIZ.callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onFail(ShortcutResultCallback.ShortcutError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                switch (C442120HFf.LIZ[error.ordinal()]) {
                    case 1:
                        ApiAddShortcutHandler apiAddShortcutHandler = this.LIZ;
                        apiAddShortcutHandler.callbackData(ApiCallbackData.Builder.createFail(apiAddShortcutHandler.getApiName(), "system auth deny", 21301, 89, "U").build());
                        break;
                    case 2:
                        ApiAddShortcutHandler apiAddShortcutHandler2 = this.LIZ;
                        apiAddShortcutHandler2.callbackData(ApiCallbackData.Builder.createFail(apiAddShortcutHandler2.getApiName(), "device unsupported", 21305, 4, "F").build());
                        break;
                    case 3:
                        this.LIZ.callbackFeatureNotSupport();
                        break;
                    case 4:
                        ApiAddShortcutHandler apiAddShortcutHandler3 = this.LIZ;
                        apiAddShortcutHandler3.callbackData(ApiCallbackData.Builder.createFail(apiAddShortcutHandler3.getApiName(), "get results timed out", 21302, 1, "F").build());
                        break;
                    case 5:
                        ApiAddShortcutHandler apiAddShortcutHandler4 = this.LIZ;
                        apiAddShortcutHandler4.callbackData(ApiCallbackData.Builder.createFail(apiAddShortcutHandler4.getApiName(), "update deny", 21304, 3, "U").build());
                        break;
                    case 6:
                        ApiAddShortcutHandler apiAddShortcutHandler5 = this.LIZ;
                        apiAddShortcutHandler5.callbackData(ApiCallbackData.Builder.createFail(apiAddShortcutHandler5.getApiName(), "process finish", 21306, 5, "F").build());
                        break;
                    case 7:
                        ApiAddShortcutHandler apiAddShortcutHandler6 = this.LIZ;
                        apiAddShortcutHandler6.callbackData(ApiCallbackData.Builder.createFail(apiAddShortcutHandler6.getApiName(), "user cancel", 21307, 6, "U").build());
                        break;
                    default:
                        ApiAddShortcutHandler apiAddShortcutHandler7 = this.LIZ;
                        apiAddShortcutHandler7.callbackData(ApiCallbackData.Builder.createFail(apiAddShortcutHandler7.getApiName(), "add shortcut fail", 21303, 2, "U").build());
                        break;
                }
            }
        });
    }
}
