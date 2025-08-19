package com.ss.android.ugc.aweme.national_task_impl.monitor;

import X.C1544500qBZ;
import X.C199F;
import X.C199G;
import X.C199H;
import X.C199I;
import X.C199J;
import X.InterfaceC762820TpN;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommerceMaterialType;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommercePostBusinessType;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommercePostStage;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommerceMaterialService implements ICommerceMaterialService {
    public static volatile CommerceMaterialService singletonServiceImplInstanceOfSPI;

    public static CommerceMaterialService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CommerceMaterialService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CommerceMaterialService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void onDraftRecover() {
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void onDraftStart() {
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public boolean isMaterialToastDebugEnable() {
        return Keva.getRepo("commerce_post_material_debug").getBoolean("debug_enable", true);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void cleanCommerceMaterial() {
        HashMap<CommerceMaterialType, C199G> map = C199H.LIZ;
        C199H.LIZ.clear();
        C199H.LIZIZ.clear();
        C199H.LIZJ = "";
        C199H.LIZLLL = CommercePostBusinessType.NONE;
    }

    public static ICommerceMaterialService createICommerceMaterialServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceMaterialService.class, z);
        if (serviceFromMap != null) {
            return (ICommerceMaterialService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void setCommerceMaterialMonitorParams(C199I params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<CommerceMaterialType, C199G> map = C199H.LIZ;
        C199H.LIZJ = params.LIZ;
        C199H.LIZLLL = params.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void setMaterialToastDebugEnable(boolean z) {
        Keva.getRepo("commerce_post_material_debug").storeBoolean("debug_enable", z);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void checkCommercePostParams(HashMap<String, String> commercePostParams) {
        Intrinsics.checkNotNullParameter(commercePostParams, "commercePostParams");
        HashMap<CommerceMaterialType, C199G> map = C199H.LIZ;
        if (C199F.LIZIZ[C199H.LIZLLL.ordinal()] == 1) {
            TextUtils.isEmpty(commercePostParams.get("mission_id"));
            TextUtils.isEmpty(commercePostParams.get("mission_type"));
        }
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void fillOriginalCommerceMaterial(InterfaceC762820TpN materialProvider) throws JSONException {
        Intrinsics.checkNotNullParameter(materialProvider, "materialProvider");
        HashMap<CommerceMaterialType, C199G> map = C199H.LIZ;
        C199H.LIZ.clear();
        for (C199G c199g : materialProvider.LIZ()) {
            if (!TextUtils.isEmpty(c199g.LIZIZ)) {
                C199H.LIZ.put(c199g.LIZ, c199g);
            }
        }
        HashMap<CommerceMaterialType, C199G> map2 = C199H.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stage", CommercePostStage.ENTRANCE.getValue());
        jSONObject.put("shoot_way", C199H.LIZJ);
        jSONObject.put("business_scene", C199H.LIZLLL.getValue());
        for (Map.Entry<CommerceMaterialType, C199G> entry : C199H.LIZ.entrySet()) {
            String value = entry.getKey().getValue();
            String str = entry.getValue().LIZIZ;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("source_value", str);
            jSONObject2.put("is_correct", true);
            jSONObject2.put("change_by_user", false);
            jSONObject.put(value, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        C199H.LIZIZ.put(CommercePostStage.ENTRANCE, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void onMaterialChangedByUser(CommerceMaterialType materialType, String currentMaterialSourceId) {
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        Intrinsics.checkNotNullParameter(currentMaterialSourceId, "currentMaterialSourceId");
        HashMap<CommerceMaterialType, C199G> map = C199H.LIZ;
        C199G c199g = C199H.LIZ.get(materialType);
        if (c199g != null) {
            c199g.LIZLLL = currentMaterialSourceId;
            c199g.LIZJ = true;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x009b. Please report as an issue. */
    @Override // com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService
    public void onPageReady(CommercePostStage stage, InterfaceC762820TpN materialProvider) throws JSONException {
        String strLIZ;
        boolean z;
        String str;
        String value;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(materialProvider, "materialProvider");
        HashMap<CommerceMaterialType, C199G> map = C199H.LIZ;
        if (!C199H.LIZ.isEmpty()) {
            String value2 = stage.getValue();
            List<C199G> listLIZ = materialProvider.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(value2);
            sb.append(" before");
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(value2);
            sb2.append(" ready");
            StringBuilderCache.release(sb2);
            HashMap map2 = new HashMap(8);
            for (C199G c199g : listLIZ) {
                map2.put(c199g.LIZ, c199g);
            }
            Iterator<Map.Entry<CommerceMaterialType, C199G>> it = C199H.LIZ.entrySet().iterator();
            while (true) {
                String str2 = "";
                if (it.hasNext()) {
                    Map.Entry<CommerceMaterialType, C199G> next = it.next();
                    CommerceMaterialType key = next.getKey();
                    String str3 = next.getValue().LIZIZ;
                    C199J c199j = (C199J) map2.get(key);
                    if (c199j != null) {
                        strLIZ = c199j.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    if (!TextUtils.isEmpty(strLIZ)) {
                        switch (C199F.LIZ[key.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                z = true;
                                if (TextUtils.equals(str3, strLIZ)) {
                                    next.getValue().LIZLLL = strLIZ;
                                    next.getValue().LIZJ = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                            case 6:
                                if (strLIZ == null) {
                                    z = true;
                                    break;
                                } else {
                                    z = true;
                                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{"$$"}, false, 0, 6, (Object) null);
                                    if (listSplit$default != null) {
                                        Iterator it2 = listSplit$default.iterator();
                                        while (it2.hasNext()) {
                                            if (TextUtils.equals((String) it2.next(), str3)) {
                                                next.getValue().LIZLLL = strLIZ;
                                                next.getValue().LIZJ = false;
                                                break;
                                            }
                                        }
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            default:
                                z = true;
                                break;
                        }
                    } else {
                        z = true;
                    }
                    if (next.getValue().LIZJ != z) {
                        if (strLIZ != null) {
                            str2 = strLIZ;
                        }
                        if (Intrinsics.areEqual(value2, CommercePostStage.RECORD.getValue())) {
                            str = "拍摄页";
                        } else if (Intrinsics.areEqual(value2, CommercePostStage.EDIT.getValue())) {
                            str = "编辑页";
                        } else if (Intrinsics.areEqual(value2, CommercePostStage.PUBLISH.getValue())) {
                            str = "发布页";
                        } else if (Intrinsics.areEqual(value2, CommercePostStage.PUBLISH_START.getValue())) {
                            str = "开始发布";
                        } else {
                            str = value2;
                        }
                        String value3 = key.getValue();
                        if (Intrinsics.areEqual(value3, CommerceMaterialType.TASK_INFO.getValue())) {
                            value = "任务ID";
                        } else if (Intrinsics.areEqual(value3, CommerceMaterialType.ANCHOR.getValue())) {
                            value = "锚点";
                        } else if (Intrinsics.areEqual(value3, CommerceMaterialType.MUSIC.getValue())) {
                            value = "音乐";
                        } else if (Intrinsics.areEqual(value3, CommerceMaterialType.STICKER_ID.getValue())) {
                            value = "道具";
                        } else if (Intrinsics.areEqual(value3, CommerceMaterialType.MENTION_USER.getValue())) {
                            value = "提及用户";
                        } else if (Intrinsics.areEqual(value3, CommerceMaterialType.CHALLENGE_NAME.getValue())) {
                            value = "绑定话题";
                        } else {
                            value = key.getValue();
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("场景: ");
                        sb3.append(str);
                        sb3.append(", 素材类型: ");
                        sb3.append(value);
                        sb3.append(", 下发值: ");
                        sb3.append(str3);
                        sb3.append(", 现在值: ");
                        sb3.append(str2);
                        sb3.append(", 找zhangxiang.aaron 排查");
                        new StringBuilder(StringBuilderCache.release(sb3));
                    }
                    next.getValue().LIZLLL = strLIZ;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(value2);
                    sb4.append(" after");
                    StringBuilderCache.release(sb4);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("stage", value2);
                    jSONObject.put("shoot_way", C199H.LIZJ);
                    jSONObject.put("business_scene", C199H.LIZLLL.getValue());
                    for (Map.Entry<CommerceMaterialType, C199G> entry : C199H.LIZ.entrySet()) {
                        String value4 = entry.getKey().getValue();
                        String str4 = entry.getValue().LIZIZ;
                        String str5 = entry.getValue().LIZLLL;
                        if (str5 == null) {
                            str5 = "";
                        }
                        C199G value5 = entry.getValue();
                        boolean zEquals = TextUtils.equals(value5.LIZIZ, value5.LIZLLL);
                        boolean z2 = entry.getValue().LIZJ;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("source_value", str4);
                        jSONObject2.put("target_value", str5);
                        jSONObject2.put("is_correct", zEquals ? 1 : 0);
                        jSONObject2.put("change_by_user", z2 ? 1 : 0);
                        jSONObject.put(value4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                    HashMap<CommercePostStage, JSONObject> map3 = C199H.LIZIZ;
                    map3.put(stage, jSONObject);
                    if (stage == CommercePostStage.PUBLISH_START) {
                        for (Map.Entry<CommercePostStage, JSONObject> entry2 : map3.entrySet()) {
                            entry2.getKey();
                            JSONObject value6 = entry2.getValue();
                            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                            if (iAppLogDepend != null) {
                                iAppLogDepend.onEventV3Json("commerce_post_full_monitor", value6);
                            }
                        }
                        C199H.LIZIZ.clear();
                        return;
                    }
                    return;
                }
            }
        }
    }
}
