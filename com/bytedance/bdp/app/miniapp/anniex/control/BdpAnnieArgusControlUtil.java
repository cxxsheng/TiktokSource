package com.bytedance.bdp.app.miniapp.anniex.control;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.Behavior;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class BdpAnnieArgusControlUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BdpAnnieArgusControlUtil$config$2) new Function0<JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.anniex.control.BdpAnnieArgusControlUtil$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_annie_argus_config");
            if (settingJson == null) {
                settingJson = MiniAppSettingsHelper.getSettings("bdp_annie_argus_config");
            }
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("config: ");
                sb.append(settingJson);
                BdpLogger.d("BdpAnnieArgusControlUtil", StringBuilderCache.release(sb));
            }
            return settingJson;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(12));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(11));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(10));

    public static List LIZIZ(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if ((obj instanceof String) && obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static List LIZ(String str, List originalList) {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        Intrinsics.checkNotNullParameter(originalList, "originalList");
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            BdpLogger.i("BdpAnnieArgusControlUtil", "disabled");
            return originalList;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Lazy lazy = LIZ;
            JSONObject jSONObject = (JSONObject) lazy.getValue();
            if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject(str)) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("lynx_ui_components")) != null) {
                arrayList.addAll(LIZIZ(jSONArrayOptJSONArray2));
            }
            JSONObject jSONObject2 = (JSONObject) lazy.getValue();
            if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(str)) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("lynx_shadow_nodes")) != null) {
                arrayList2.addAll(LIZIZ(jSONArrayOptJSONArray));
            }
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        Iterator it = originalList.iterator();
        while (it.hasNext()) {
            Behavior behavior = (Behavior) it.next();
            if (behavior.createShadowNode() == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (!((List) LIZJ.getValue()).contains(behavior.getName()) && !arrayList.contains(behavior.getName())) {
                    if (DebugUtil.DEBUG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(behavior.getName());
                        sb.append(" removed for appId ");
                        sb.append(str);
                        sb.append(", isUiComponent=");
                        sb.append(z);
                        BdpLogger.d("BdpAnnieArgusControlUtil", StringBuilderCache.release(sb));
                    }
                } else {
                    listCreateListBuilder.add(behavior);
                }
            } else if (!((List) LIZLLL.getValue()).contains(behavior.getName()) && !arrayList2.contains(behavior.getName())) {
                if (DebugUtil.DEBUG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(behavior.getName());
                    sb2.append(" removed for appId ");
                    sb2.append(str);
                    sb2.append(", isUiComponent=");
                    sb2.append(z);
                    BdpLogger.d("BdpAnnieArgusControlUtil", StringBuilderCache.release(sb2));
                }
            } else {
                listCreateListBuilder.add(behavior);
            }
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("lynx control process done for appId ");
        sb3.append(str);
        sb3.append(", ");
        sb3.append(listBuild.size());
        sb3.append(" filtered / ");
        sb3.append(originalList.size());
        sb3.append(" original");
        BdpLogger.i("BdpAnnieArgusControlUtil", StringBuilderCache.release(sb3));
        return listBuild;
    }
}
