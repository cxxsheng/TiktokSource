package com.bytedance.xbridge.cn.gen;

import X.C0KFZ;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;
import com.ss.android.ugc.campaign.coin.awardpendant.rule.BigAwardRuleManager;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_incentiveBigLuckDrawVisiblePendant {
    public static IDLXBridgeMethod create() {
        return new C0KFZ() { // from class: X.0KFc
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC518510KFa params = (InterfaceC518510KFa) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                int iIntValue = params.getVisible().intValue();
                BigAwardTaskManger.LIZ.getClass();
                final boolean z = true;
                if (!BigAwardTaskManger.LIZIZ) {
                    CampaignLogger.INSTANCE.i("TaskManger", "fePendantVisible but not init, return");
                } else {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fePendantVisible visible:");
                    sb.append(iIntValue);
                    campaignLogger.i("TaskManger", StringBuilderCache.release(sb));
                    if (iIntValue != 0) {
                        if (iIntValue == 1) {
                            C1125560fHr c1125560fHrLJI = BigAwardTaskManger.LJI();
                            boolean z2 = c1125560fHrLJI.LJ;
                            c1125560fHrLJI.LJ = true;
                            if (!z2) {
                                c1125560fHrLJI.LIZJ();
                            }
                            Task.callInBackground(new Callable() { // from class: X.0KFe
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    Lazy lazy = BigAwardTaskRepo.LIZ;
                                    BigAwardTaskRepo.LIZ().storeBoolean("key_big_award_visible", z);
                                    return Unit.INSTANCE;
                                }
                            });
                            BigAwardRuleManager.LIZ.getClass();
                            BigAwardRuleManager.LIZJ();
                        }
                    } else {
                        C1125560fHr c1125560fHrLJI2 = BigAwardTaskManger.LJI();
                        boolean z3 = c1125560fHrLJI2.LJ;
                        final boolean z4 = false;
                        c1125560fHrLJI2.LJ = false;
                        if (z3) {
                            c1125560fHrLJI2.LIZJ();
                        }
                        Task.callInBackground(new Callable() { // from class: X.0KFe
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Lazy lazy = BigAwardTaskRepo.LIZ;
                                BigAwardTaskRepo.LIZ().storeBoolean("key_big_award_visible", z4);
                                return Unit.INSTANCE;
                            }
                        });
                        BigAwardRuleManager.LIZ.getClass();
                        BigAwardRuleManager.LIZJ();
                    }
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KFY.class);
                ((C0KFY) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
