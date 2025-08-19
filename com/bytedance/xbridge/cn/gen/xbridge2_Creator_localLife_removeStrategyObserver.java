package com.bytedance.xbridge.cn.gen;

import X.AbstractC1125030fH0;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_localLife_removeStrategyObserver {
    public static IDLXBridgeMethod create() {
        return new AbstractC1125030fH0() { // from class: X.0fH1
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object obj;
                InterfaceC1125050fH2 params = (InterfaceC1125050fH2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String key = params.getKey();
                if (key.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "key is empty", null, 4, null);
                    return;
                }
                Map<String, Object> mapLIZIZ = VirgoServiceImpl.LJIIIIZZ().LIZIZ(key, VirgoStrategyType.Smart);
                if (mapLIZIZ != null) {
                    obj = mapLIZIZ.get(key);
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    if (((Map) obj).get("rule") != null) {
                        VirgoServiceImpl.LJIIIIZZ().LJFF(key);
                        List<InterfaceC2336721GSd> listRemove = C1GSV.LIZIZ.remove(key);
                        if (listRemove != null) {
                            Iterator<T> it = listRemove.iterator();
                            while (it.hasNext()) {
                                TaskManagerImpl.LIZLLL(((InterfaceC2336721GSd) it.next()).key());
                            }
                            listRemove.isEmpty();
                        }
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1125020fGz.class);
                        ((InterfaceC1125020fGz) xBaseModelCreateXModel).setCode(1);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS201S1100000_25(key, (String) callback, (CompletionBlock<InterfaceC1125020fGz>) 10));
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "strategy is empty", null, 4, null);
            }
        };
    }
}
