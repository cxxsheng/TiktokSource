package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120870fAI;
import X.InterfaceC1120890fAK;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.marketing.api.IMarketingFakeIconService;
import com.ss.android.ugc.aweme.marketing.impl.service.MarketingFakeIconService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class xbridge2_Creator_requestMarketingPinWidget {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120870fAI() { // from class: X.0fAH
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1120880fAJ params = (InterfaceC1120880fAJ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle xbridge requestMarketingPinWidget 3333333 ");
                sb.append(params.getKey());
                sb.append('-');
                sb.append(params.getOperation());
                sb.append('-');
                sb.append(params.getExtra());
                sb.append("--");
                sb.append(params.toJSON());
                CrashlyticsWrapper.log(5, "qyl", StringBuilderCache.release(sb));
                IMarketingFakeIconService iMarketingFakeIconServiceLIZIZ = MarketingFakeIconService.LIZIZ();
                if (iMarketingFakeIconServiceLIZIZ == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "IMarketingFakeIconService not registered", null, 4, null);
                    return;
                }
                String key = params.getKey();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = key.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                iMarketingFakeIconServiceLIZIZ.tryInstallShoppingFakeIcon(upperCase, params.getOperation().intValue(), params.getExtra(), new Function3<Integer, String, JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.marketing.impl.xbridge.RequestMarketingPinWidgetMethod$handle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, JSONObject jSONObject) {
                        int iIntValue = num.intValue();
                        String str2 = str;
                        final JSONObject jSONObject2 = jSONObject;
                        if (iIntValue == 1) {
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC1120890fAK() { // from class: X.01Zc
                                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                                public final JSONObject toJSON() {
                                    JSONObject jSONObject3 = jSONObject2;
                                    if (jSONObject3 == null) {
                                        return new JSONObject();
                                    }
                                    return jSONObject3;
                                }

                                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    Iterator<String> itKeys;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    try {
                                        JSONObject jSONObject3 = jSONObject2;
                                        if (jSONObject3 != null && (itKeys = jSONObject3.keys()) != null) {
                                            JSONObject jSONObject4 = jSONObject2;
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                linkedHashMap.put(next, jSONObject4.get(next));
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.xb.RequestMarketingPinWidgetMethod$handle$1$1", "con1", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    return linkedHashMap;
                                }
                            }, null, 2, null);
                        } else {
                            CompletionBlock<InterfaceC1120890fAK> completionBlock = callback;
                            if (str2 == null) {
                                str2 = "widget install failed, unknown reason";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, iIntValue, str2, null, 4, null);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
    }
}
