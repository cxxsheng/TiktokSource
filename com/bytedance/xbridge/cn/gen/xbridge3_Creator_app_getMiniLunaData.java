package com.bytedance.xbridge.cn.gen;

import X.C0KC2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.miniluna.DspType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class xbridge3_Creator_app_getMiniLunaData {
    public static IDLXBridgeMethod create() {
        return new C0KC2() { // from class: X.1ArK
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
                Long miniLunaFakedTime;
                C0KC3 params = (C0KC3) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String type = params.getType();
                if (Intrinsics.areEqual(type, "time_travel")) {
                    LocalTestApi localTestApi = (LocalTestApi) ServiceManagerExt.getOrNull(LocalTestApi.class);
                    if (localTestApi != null && (miniLunaFakedTime = localTestApi.getMiniLunaFakedTime()) != null) {
                        C1066560dkh.LIZ(miniLunaFakedTime, 0L);
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KC5.class));
                    C0KC5 c0kc5 = (C0KC5) xBaseModelCreateXModel;
                    c0kc5.setType(params.getType());
                    c0kc5.setCode(1);
                    c0kc5.setMsg("success");
                    c0kc5.setData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enable", 0)));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                if (Intrinsics.areEqual(type, "commom_event_params")) {
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KC5.class));
                    C0KC5 c0kc52 = (C0KC5) xBaseModelCreateXModel2;
                    c0kc52.setType(params.getType());
                    c0kc52.setCode(1);
                    c0kc52.setMsg("success");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    MiniLunaLoggerUtil.LIZ(eventMapBuilderNewBuilder, new MiniLunaCommonParams(null, null, null, null, null, DspType.MINI));
                    final Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    C21713119ra.LIZIZ.LJ("AppGetMiniLunaDataMethod", new Function0<String>() { // from class: com.ss.android.ugc.aweme.miniluna.vip.jsb.AppGetMiniLunaDataMethod$handle$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            Map<String, String> map = mapBuilder;
                            Intrinsics.checkNotNull(map);
                            String strRelease = "";
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                sb.append(" -- ");
                                sb.append(entry.getKey());
                                sb.append(':');
                                sb.append(entry.getValue());
                                strRelease = StringBuilderCache.release(sb);
                            }
                            return strRelease;
                        }
                    });
                    Intrinsics.checkNotNull(mapBuilder);
                    mapBuilder.put("is_install_luna", C0IIE.LIZ(GuideUseLunaUtils.LJIL(false)));
                    c0kc52.setData(mapBuilder);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "type is not right", null, 4, null);
            }
        };
    }
}
