package com.bytedance.android.shopping.mall.utils;

import X.C02IH;
import X.C589590Mxe;
import android.os.Handler;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.model.ECMallGeckoPreloadConfig;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallGeckoResourceHelper implements JsEventSubscriber {
    public static final ECMallGeckoResourceHelper a = new ECMallGeckoResourceHelper();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(369));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(370));

    public static String LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C589590Mxe c589590Mxe = C589590Mxe.LIZ;
        NativeMallGeckoHelper nativeMallGeckoHelper = NativeMallGeckoHelper.LIZ;
        String strLIZ = nativeMallGeckoHelper.LIZ();
        String strLIZIZ = nativeMallGeckoHelper.LIZIZ();
        c589590Mxe.getClass();
        return C589590Mxe.LIZ(strLIZ, strLIZIZ, schema);
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        XReadableMap params;
        Map<String, Object> map;
        Map<String, ECMallGeckoPreloadConfig.ItemConfig> itemConfigMap;
        ECMallGeckoPreloadConfig.ItemConfig itemConfig;
        String accessKeyDebug;
        String channelName;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "ec.event.mallPreloadGecko") && (params = jsEvent.getParams()) != null && (map = params.toMap()) != null) {
            Object obj = map.get("key");
            if ((obj instanceof String) && obj != null && (itemConfigMap = ((ECMallGeckoPreloadConfig) b.getValue()).getItemConfigMap()) != null && (itemConfig = itemConfigMap.get(obj)) != null) {
                Object obj2 = map.get("accessKey");
                if (!(obj2 instanceof String) || (accessKeyDebug = (String) obj2) == null) {
                    if (((Boolean) c.getValue()).booleanValue()) {
                        accessKeyDebug = itemConfig.getAccessKeyOnline();
                    } else {
                        accessKeyDebug = itemConfig.getAccessKeyDebug();
                    }
                    if (accessKeyDebug == null) {
                        return;
                    }
                }
                Object obj3 = map.get("channelName");
                if ((!(obj3 instanceof String) || (channelName = (String) obj3) == null) && (channelName = itemConfig.getChannelName()) == null) {
                    return;
                }
                LIZIZ(accessKeyDebug, channelName);
            }
        }
    }

    public static void LIZIZ(final String str, final String str2) {
        final GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(str);
        final Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(str2))));
        final OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setLazyUpdate(false);
        optionCheckUpdateParams.setEnableDownloadAutoRetry(true);
        optionCheckUpdateParams.setChannelUpdatePriority(3);
        optionCheckUpdateParams.setCustomParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("load_tag", "first")))));
        optionCheckUpdateParams.setListener(new C02IH(str, str2, optionCheckUpdateParams, geckoClientFromRegister, mapMapOf) { // from class: X.0MwJ
            public final /* synthetic */ String LIZJ;
            public final /* synthetic */ String LIZLLL;
            public final /* synthetic */ OptionCheckUpdateParams LJ;
            public final /* synthetic */ GeckoClient LJFF;
            public final /* synthetic */ Map<String, List<CheckRequestBodyModel.TargetChannel>> LJI;

            @Override // X.C02IH
            public final void LJIIIZ() {
                Handler handlerLIZIZ = C0N3M.LIZIZ();
                final String str3 = this.LIZLLL;
                final String str4 = this.LIZJ;
                final OptionCheckUpdateParams optionCheckUpdateParams2 = this.LJ;
                final GeckoClient geckoClient = this.LJFF;
                final Map<String, List<CheckRequestBodyModel.TargetChannel>> map = this.LJI;
                handlerLIZIZ.post(new Runnable() { // from class: X.0MwK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy lazy = ECMallLogUtil.LIZ;
                        C0NFS c0nfs = C0NFS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ECMallGeckoResourceHelper, gecko update failed, channel:");
                        sb.append(str3);
                        sb.append(", ak:");
                        sb.append(str4);
                        ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
                        Handler handlerLIZIZ2 = C0N3M.LIZIZ();
                        final OptionCheckUpdateParams optionCheckUpdateParams3 = optionCheckUpdateParams2;
                        final String str5 = str4;
                        final GeckoClient geckoClient2 = geckoClient;
                        final Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = map;
                        handlerLIZIZ2.postDelayed(new Runnable() { // from class: X.0MwL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Map<String, Map<String, Object>> customParam;
                                Map<String, Object> map3;
                                OptionCheckUpdateParams optionCheckUpdateParams4 = optionCheckUpdateParams3;
                                if (optionCheckUpdateParams4 != null && (customParam = optionCheckUpdateParams4.getCustomParam()) != null && (map3 = customParam.get(str5)) != null) {
                                    map3.put("load_tag", "repeat");
                                }
                                GeckoClient geckoClient3 = geckoClient2;
                                if (geckoClient3 != null) {
                                    geckoClient3.checkUpdateMulti((String) null, map2, optionCheckUpdateParams3);
                                }
                            }
                        }, 60000L);
                    }
                });
            }

            @Override // X.C02IH
            public final void LJIIJ() {
                Handler handlerLIZIZ = C0N3M.LIZIZ();
                final String str3 = this.LIZLLL;
                final String str4 = this.LIZJ;
                handlerLIZIZ.post(new Runnable() { // from class: X.0MwM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy lazy = ECMallLogUtil.LIZ;
                        C0NFS c0nfs = C0NFS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ECMallGeckoResourceHelper, gecko update success, channel:");
                        sb.append(str3);
                        sb.append(", ak:");
                        sb.append(str4);
                        ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(str, str2);
                this.LIZJ = str;
                this.LIZLLL = str2;
                this.LJ = optionCheckUpdateParams;
                this.LJFF = geckoClientFromRegister;
                this.LJI = mapMapOf;
            }
        });
        if (geckoClientFromRegister != null) {
            geckoClientFromRegister.checkUpdateMulti((String) null, mapMapOf, optionCheckUpdateParams);
        }
    }
}
