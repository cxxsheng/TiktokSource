package com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui;

import X.C1517130pTQ;
import X.C1809540x53;
import X.C1C36;
import X.C1C39;
import X.InterfaceC1809530x52;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS15S0600000_35;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShowActionSheetApi extends C1C39 {
    @Override // X.C1C39
    public final String LIZ(String str) {
        return "async";
    }

    public ShowActionSheetApi(C1C36 c1c36) {
        super(CollectionsKt__CollectionsJVMKt.listOf("showActionSheet"), c1c36);
    }

    @Override // X.C1C39
    public final void LIZJ(Map<String, ? extends Object> map, InterfaceC1809530x52 interfaceC1809530x52) throws JSONException {
        JSONArray jSONArrayLIZ;
        BaseOperateResult baseOperateResultCreateInternalError;
        JSONObject jSONObject = new JSONObject();
        C1517130pTQ c1517130pTQ = new C1517130pTQ(map);
        if (map != null) {
            try {
                Object obj = map.get("itemList");
                if (obj instanceof JSONArray) {
                    jSONArrayLIZ = (JSONArray) obj;
                } else if (obj instanceof List) {
                    jSONArrayLIZ = C1517130pTQ.LIZ((List) obj);
                }
                if (jSONArrayLIZ != null && jSONArrayLIZ.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayLIZ.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayLIZ.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(strOptString);
                        }
                    }
                    if (arrayList.size() <= 0) {
                        C1C39.LIZIZ(20000, "showActionSheet", "Action item list can't be empty, or no valid content.", jSONObject);
                        if (interfaceC1809530x52 != null) {
                            interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            return;
                        }
                        return;
                    }
                    if (arrayList.size() > 6) {
                        C1C39.LIZIZ(20000, "showActionSheet", "Action item list can't be empty, or no valid content.", jSONObject);
                        if (interfaceC1809530x52 != null) {
                            interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            return;
                        }
                        return;
                    }
                    Object[] array = arrayList.toArray(new Object[0]);
                    if (array != null) {
                        String[] strArr = (String[]) Arrays.copyOf(array, array.length, String[].class);
                        Activity activity = ((C1809540x53) this.LIZIZ.LIZIZ(C1809540x53.class)).LIZ;
                        if (activity != null) {
                            BdpPool.runOnMain(new ALambdaS15S0600000_35(this, activity, c1517130pTQ, strArr, jSONObject, interfaceC1809530x52, 0));
                            baseOperateResultCreateInternalError = BaseOperateResult.Companion.createOK();
                        } else {
                            baseOperateResultCreateInternalError = BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity");
                        }
                        if (!baseOperateResultCreateInternalError.isSuccess()) {
                            C1C39.LIZIZ(0, "showActionSheet", baseOperateResultCreateInternalError.getErrMsg(), jSONObject);
                            if (interfaceC1809530x52 != null) {
                                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.extents.api.bui5.im.ui.ShowActionSheetApi", "invokeAsync", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("params ");
                sb.append("itemList");
                sb.append(" type is not JSONArray type");
                C1C39.LIZIZ(20000, "showActionSheet", StringBuilderCache.release(sb), jSONObject);
                if (interfaceC1809530x52 != null) {
                    interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("params ");
        sb2.append("itemList");
        sb2.append(" is required");
        C1C39.LIZIZ(20000, "showActionSheet", StringBuilderCache.release(sb2), jSONObject);
        if (interfaceC1809530x52 != null) {
            interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
