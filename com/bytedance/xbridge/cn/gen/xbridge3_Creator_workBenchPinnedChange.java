package com.bytedance.xbridge.cn.gen;

import X.C0K6S;
import Y.AConsumerS99S0100000_12;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.im.abtest.ImBizCellTopStatusMigrationExp;
import com.ss.android.ugc.aweme.im.abtest.ImCancelTopSortOptExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.ExternalSessionStickTopManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_workBenchPinnedChange {
    public static IDLXBridgeMethod create() {
        return new C0K6S() { // from class: X.0K6V
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0K6T params = (C0K6T) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (ImBizCellTopStatusMigrationExp.LIZ()) {
                    boolean z = ExternalSessionStickTopManager.LIZ;
                    ExternalSessionStickTopManager.LIZIZ(params.isPinned()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(params, (C0K6T) callback, (CompletionBlock<Object>) 143), 58));
                    return;
                }
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZ.storeBoolean("key_workbench_is_stick", params.isPinned());
                if (ImCancelTopSortOptExp.LIZ()) {
                    IMLog2.LIZ(IMModuleTag.UNPINNED_SORTED, "work bench pin click at set page", null);
                    if (!params.isPinned()) {
                        C1754050vdY.LJ().LJJZZIII(System.currentTimeMillis(), "work_bench_cell_session_id");
                    }
                }
                BaseSessionListLogic.Companion.getClass();
                AbstractC1861480yQp abstractC1861480yQpLJFF = BaseSessionListLogic.Companion.LJFF("work_bench_cell_session_id");
                if (abstractC1861480yQpLJFF instanceof WorkBenchSessionInteract) {
                    abstractC1861480yQpLJFF.LJIJJ(false);
                    TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                    traceLog.LIZIZ("WorkBenchPinnedChangeMethod_updateWorkBenchPriorityInRips", true);
                    C1859830yOA.LJIIIIZZ().getClass();
                    C1859830yOA.LJIIL(abstractC1861480yQpLJFF, traceLog);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01pq
                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return null;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }
                }, null, 2, null);
            }
        };
    }
}
