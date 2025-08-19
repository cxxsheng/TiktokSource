package com.bytedance.xbridge.cn.gen;

import X.AbstractC1223630hq2;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.rewarded_ad.model.FeedAdRewardState;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge2_Creator_inspire_feedAdRewardPendantUpdateStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC1223630hq2() { // from class: X.0hq6
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                FeedAdRewardLynxPendant feedAdRewardLynxPendant;
                Integer numValueOf;
                InspireInfo inspireInfo;
                AwemeRawAd awemeRawAdLIZIZ;
                InterfaceC1223660hq5 params = (InterfaceC1223660hq5) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (feedAdRewardLynxPendant = (FeedAdRewardLynxPendant) contextProviderFactory.provideInstance(FeedAdRewardLynxPendant.class)) != null) {
                    Number status = params.getStatus();
                    FeedAdRewardLynxPendant.State state = FeedAdRewardLynxPendant.State.IDLE;
                    if (!Intrinsics.areEqual(status, Integer.valueOf(state.getValue()))) {
                        state = FeedAdRewardLynxPendant.State.COUNTING;
                        if (!Intrinsics.areEqual(status, Integer.valueOf(state.getValue()))) {
                            state = FeedAdRewardLynxPendant.State.SUCCESS;
                            if (!Intrinsics.areEqual(status, Integer.valueOf(state.getValue()))) {
                                state = FeedAdRewardLynxPendant.State.FAIL;
                                if (!Intrinsics.areEqual(status, Integer.valueOf(state.getValue()))) {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "invalid status", null, 4, null);
                                    return;
                                }
                            }
                        }
                    }
                    String awemeId = params.getAwemeId();
                    Number inspireNum = params.getInspireNum();
                    if (inspireNum != null) {
                        numValueOf = Integer.valueOf(inspireNum.intValue());
                    } else {
                        numValueOf = null;
                    }
                    feedAdRewardLynxPendant.LJFF(state, awemeId, numValueOf, params.getErrorMsg());
                    if (state == FeedAdRewardLynxPendant.State.SUCCESS || state == FeedAdRewardLynxPendant.State.FAIL) {
                        Aweme curAweme = feedAdRewardLynxPendant.getCurAweme();
                        if (curAweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(curAweme)) != null) {
                            inspireInfo = awemeRawAdLIZIZ.getInspireInfo();
                        } else {
                            inspireInfo = null;
                        }
                        if (inspireInfo != null) {
                            Map<String, FeedAdRewardState> map = C19AE.LIZ;
                            if (map.containsKey(inspireInfo.getLogId())) {
                                map.put(inspireInfo.getLogId(), FeedAdRewardState.SENT);
                            }
                        }
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1223640hq3.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "pendantView is not registered", null, 4, null);
            }
        };
    }
}
