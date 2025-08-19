package com.bytedance.xbridge.cn.gen;

import X.C0K5L;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.abtest.ImBizCellTopStatusMigrationExp;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.ExternalSessionStickTopManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_getWorkBenchPinned {
    public static IDLXBridgeMethod create() {
        return new C0K5L() { // from class: X.0K5B
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                boolean zLJJLIIIJJI;
                String strLIZ;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (ImBizCellTopStatusMigrationExp.LIZ()) {
                    boolean z = ExternalSessionStickTopManager.LIZ;
                    zLJJLIIIJJI = C1754050vdY.LJ().LJJLIIIJJI();
                    if (ExternalSessionStickTopManager.LIZ && (strLIZ = ExternalSessionStickTopManager.LIZ()) != null) {
                        zLJJLIIIJJI = BizStickTopCommonAbility.LIZIZ(strLIZ, zLJJLIIIJJI);
                    }
                } else {
                    zLJJLIIIJJI = C1754050vdY.LJ().LJJLIIIJJI();
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC515920K5b(zLJJLIIIJJI) { // from class: X.0AzF
                    public Boolean LIZ;
                    public final /* synthetic */ boolean LIZIZ;

                    @Override // X.InterfaceC515920K5b
                    public final Boolean isPinned() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("isPinned", Boolean.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC515920K5b
                    public final void setPinned(Boolean bool) {
                        this.LIZ = bool;
                    }

                    {
                        this.LIZIZ = zLJJLIIIJJI;
                        this.LIZ = Boolean.valueOf(zLJJLIIIJJI);
                    }
                }, null, 2, null);
            }
        };
    }
}
