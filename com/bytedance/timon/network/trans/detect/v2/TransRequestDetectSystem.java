package com.bytedance.timon.network.trans.detect.v2;

import X.AbstractC1242490iKS;
import X.C1242520iKV;
import X.C1242550iKY;
import X.C1242810iKy;
import X.C1242880iL5;
import X.C1242890iL6;
import X.C963630b4g;
import X.InterfaceC1242780iKv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timon.network.trans.detect.v2.cache.DetectDataCacheProcessor;
import com.bytedance.timon.network.trans.detect.v2.config.TransDetectConfigManagerV2;
import com.bytedance.timon.network.trans.detect.v2.detect.TransDetectInputItems;
import com.bytedance.timon.network.trans.detect.v2.detect.TransmissionContentDetector;
import com.bytedance.timonbase.scene.PageDataManager;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class TransRequestDetectSystem implements ITimonSystem {
    public static volatile TransRequestDetectSystem LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(323));

    public static TransRequestDetectSystem LJFF() {
        if (LIZIZ == null) {
            synchronized (TransRequestDetectSystem.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TransRequestDetectSystem();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "NetRequestDetectSystem";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Privacy;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_BL_REQUEST;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x010a  */
    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.trans.detect.v2.TransRequestDetectSystem.LIZJ():void");
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        int i;
        if (!TransDetectConfigManagerV2.LIZLLL || !TransDetectConfigManagerV2.LIZIZ || (i = TransDetectConfigManagerV2.LIZJ) == 0 || i <= 0 || Random.Default.nextInt(0, TransDetectConfigManagerV2.LIZJ) != 0 || !DetectDataCacheProcessor.LIZLLL() || ((IWebViewModuleFilterServiceV2) this.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "NetRequestDetectSystem")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) throws JSONException, UnsupportedEncodingException {
        String strLIZJ;
        JSONArray jSONArrayLIZ;
        int iIntValue;
        Object objLIZ = c1242550iKY.LIZ("trans_detect_info");
        if (!(objLIZ instanceof TransDetectInputItems)) {
            objLIZ = null;
        }
        TransDetectInputItems transDetectInputItems = (TransDetectInputItems) objLIZ;
        if (transDetectInputItems != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Gson gson = TransmissionContentDetector.LIZ;
            String str = transDetectInputItems.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("postback_host", str);
            String str3 = transDetectInputItems.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            linkedHashMap.put("postback_path", str2);
            linkedHashMap.put("detection_type", transDetectInputItems.LIZJ.getValue());
            String json = GsonProtectorUtils.toJson(TransmissionContentDetector.LIZ, transDetectInputItems.LJII);
            Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(detectInfo.extraInfo)");
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, json);
            linkedHashMap.put("privacy_data_type_ranges", CollectionsKt___CollectionsKt.joinToString$default((CopyOnWriteArraySet) DetectDataCacheProcessor.LIZIZ.getValue(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            PageDataManager.LJ.getClass();
            List<C1242880iL5> listLIZ = C1242890iL6.LIZ().LIZ();
            if (!listLIZ.isEmpty()) {
                strLIZJ = listLIZ.get(listLIZ.size() - 1).LIZJ();
            } else {
                strLIZJ = "null";
            }
            linkedHashMap.put("page_name_source", strLIZJ);
            if (C1242810iKy.LIZ(transDetectInputItems)) {
                linkedHashMap.put("detect_sample_rate", ProfileManager.VERSION);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1242810iKy.LIZIZ;
                Integer num = (Integer) concurrentHashMap.get(transDetectInputItems);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                concurrentHashMap.put(transDetectInputItems, Integer.valueOf(iIntValue + 1));
            } else {
                linkedHashMap.put("detect_sample_rate", String.valueOf(TransDetectConfigManagerV2.LIZJ));
            }
            if (TransDetectConfigManagerV2.LJ.contains(transDetectInputItems.LIZIZ)) {
                Map<String, AbstractC1242490iKS> map = C963630b4g.LIZ;
                jSONArrayLIZ = new JSONArray();
                AbstractC1242490iKS abstractC1242490iKS = C963630b4g.LIZ.get(transDetectInputItems.LIZIZ);
                if (abstractC1242490iKS != null && Intrinsics.areEqual(abstractC1242490iKS.LIZ(), transDetectInputItems.LIZIZ)) {
                    Iterator<TransDetectInputItems> it = abstractC1242490iKS.LIZIZ(transDetectInputItems).iterator();
                    while (it.hasNext()) {
                        JSONArray jSONArrayLIZ2 = TransmissionContentDetector.LIZ(it.next());
                        if (jSONArrayLIZ2.length() > 0) {
                            int length = jSONArrayLIZ2.length();
                            for (int i = 0; i < length; i++) {
                                jSONArrayLIZ.put(jSONArrayLIZ2.get(i));
                            }
                        }
                    }
                }
            } else {
                jSONArrayLIZ = TransmissionContentDetector.LIZ(transDetectInputItems);
            }
            if (jSONArrayLIZ.length() > 0) {
                c1242550iKY.LIZJ(1, "NetRequestDetectSystem");
            }
            Object objLIZ2 = c1242550iKY.LIZ("network_logid");
            if (objLIZ2 != null) {
                linkedHashMap.put("logid", objLIZ2.toString());
            }
            String string = jSONArrayLIZ.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "detectResult.toString()");
            linkedHashMap.put("trans_detect_result", string);
            return new C1242520iKV(new ALambdaS843S0100000_12(linkedHashMap, 32), 2);
        }
        return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
    }
}
