package com.bytedance.xbridge.cn.gen;

import X.AbstractC1125930fIS;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_showPendantBubble {
    public static IDLXBridgeMethod create() {
        return new AbstractC1125930fIS() { // from class: X.0fIR
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean z;
                Integer numValueOf;
                String subTitle;
                InterfaceC1125940fIT params = (InterfaceC1125940fIT) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle:\ntitle=");
                sb.append(params.getTitle());
                sb.append("\nsubTitle=");
                sb.append(params.getSubTitle());
                sb.append("\ndurationMs=");
                sb.append(params.getDurationMs());
                sb.append("\nschema=");
                sb.append(params.getSchema());
                sb.append("\nlogExtra=");
                sb.append(params.getLogExtra());
                ALog.i("ug.showPendantBubble", StringBuilderCache.release(sb));
                String title = params.getTitle();
                if (title != null && title.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String str = null;
                if (z && ((subTitle = params.getSubTitle()) == null || subTitle.length() == 0)) {
                    ALog.w("ug.showPendantBubble", "empty bubble");
                } else {
                    ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
                    C1134380fW5 c1134380fW5 = new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8(params.getTitle(), "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null);
                    Integer numValueOf2 = null;
                    C1134380fW5 c1134380fW52 = new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8(params.getSubTitle(), "#FFFFFF", false, null, 12.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null);
                    Number durationMs = params.getDurationMs();
                    if (durationMs != null) {
                        numValueOf = Integer.valueOf(durationMs.intValue());
                    } else {
                        numValueOf = null;
                    }
                    iLuckybirdServiceLIZ.LJIIZILJ("douyin_jsb", new C1134720fWd(new C1133690fUy(null, null, null, new C1134310fVy("bubble", c1134380fW5, c1134380fW52, null, new C1126140fIn(numValueOf, null), null, null, new C1134330fW0(params.getSchema(), null, null, null, false, null, null), 0, null, null, null), null, null, null, 0, null), (List) 0, 6), null);
                    IAlienationStateManager iAlienationStateManagerLIZ = BusinessStateManager.LIZ();
                    str = 0;
                    if (iAlienationStateManagerLIZ instanceof BusinessStateManager) {
                        BusinessStateManager businessStateManager = (BusinessStateManager) iAlienationStateManagerLIZ;
                        str = 0;
                        if (businessStateManager != null) {
                            String title2 = params.getTitle();
                            Boolean bool = Boolean.FALSE;
                            CoinPendantConfText coinPendantConfText = new CoinPendantConfText(title2, 15, "#FFFFFF", bool, Boolean.FALSE, null);
                            CoinPendantConfText coinPendantConfText2 = new CoinPendantConfText(params.getSubTitle(), 12, "#FFFFFF", bool, Boolean.FALSE, null);
                            String schema = params.getSchema();
                            Number durationMs2 = params.getDurationMs();
                            if (durationMs2 != null) {
                                numValueOf2 = Integer.valueOf(durationMs2.intValue() / 1000);
                            }
                            businessStateManager.LJ(new C1033403uD(new C1034803uR(0, 0L, "", 0, null, null, Boolean.FALSE, new CoinPendantConf(12, null, null, new CoinPendantConfBubble(Boolean.FALSE, coinPendantConfText, coinPendantConfText2, 2, 5, 15, schema, numValueOf2, 0, Boolean.FALSE, null, null), null, null, null, null, null, null, null, null, null, false, null, null, C537801wT.LIZJ(params.getLogExtra()), null, null, null, null, false, ""), null, null, null, null), new C1102720eh1(null, false), 0), 1200000);
                            str = 0;
                        }
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1125950fIU.class)), str, 2, str);
            }
        };
    }
}
