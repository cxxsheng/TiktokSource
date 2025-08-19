package com.bytedance.xbridge.cn.gen;

import X.AbstractC499901qM;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProviderImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.C2SearchTraitSequenceExp;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class xbridge3_Creator_search_getSearchMiddlePageFeatureSequence {
    public static final xbridge3_Creator_search_getSearchMiddlePageFeatureSequence INSTANCE = new xbridge3_Creator_search_getSearchMiddlePageFeatureSequence();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC499901qM() { // from class: X.0gg2
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                JSONArray jSONArray;
                JSONArray jSONArray2;
                JSONArray jSONArray3;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Integer numLIZ = ((C03QV) C2SearchTraitSequenceExp.LIZIZ.getValue()).LIZ();
                if (numLIZ != null && numLIZ.intValue() == 1) {
                    FantaSequenceFeatureProvider fantaSequenceFeatureProviderLIZLLL = FantaSequenceFeatureProviderImpl.LIZLLL();
                    Object objLIZIZ = fantaSequenceFeatureProviderLIZLLL.LIZIZ("dual_srec_feed_show_sequence_feature");
                    if (objLIZIZ instanceof JSONArray) {
                        jSONArray = (JSONArray) objLIZIZ;
                    } else {
                        jSONArray = null;
                    }
                    Object objLIZIZ2 = fantaSequenceFeatureProviderLIZLLL.LIZIZ("dual_srec_feed_clk_sequence_feature");
                    if (objLIZIZ2 instanceof JSONArray) {
                        jSONArray2 = (JSONArray) objLIZIZ2;
                    } else {
                        jSONArray2 = null;
                    }
                    Object objLIZIZ3 = fantaSequenceFeatureProviderLIZLLL.LIZIZ("dual_srec_feed_dislike_sequence_feature");
                    if (objLIZIZ3 instanceof JSONArray) {
                        jSONArray3 = (JSONArray) objLIZIZ3;
                    } else {
                        jSONArray3 = null;
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC499501qI(jSONArray, jSONArray2, jSONArray3) { // from class: X.01a0
                        public Map<String, ? extends Object> LIZ;

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC499501qI
                        public final Map<String, Object> getFeatureSequence() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            JSONObject jSONObject;
                            Map<String, ? extends Object> map = this.LIZ;
                            if (map == null || (jSONObject = FormatExtensionKtKt.toJSONObject(map)) == null) {
                                return new JSONObject();
                            }
                            return jSONObject;
                        }

                        @Override // X.InterfaceC499501qI
                        public final void setFeatureSequence(Map<String, ? extends Object> map) {
                            this.LIZ = map;
                        }

                        {
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("show_sequence", jSONArray == null ? new JSONArray() : jSONArray);
                            pairArr[1] = TuplesKt.to("click_sequence", jSONArray2 == null ? new JSONArray() : jSONArray2);
                            pairArr[2] = TuplesKt.to("dislike_sequence", jSONArray3 == null ? new JSONArray() : jSONArray3);
                            this.LIZ = MapsKt__MapsKt.mapOf(pairArr);
                        }
                    }, null, 2, null);
                }
            }
        };
    }
}
