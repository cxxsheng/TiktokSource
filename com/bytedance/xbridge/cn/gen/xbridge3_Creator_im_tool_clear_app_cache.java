package com.bytedance.xbridge.cn.gen;

import X.AbstractC500001qN;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_im_tool_clear_app_cache {
    public static IDLXBridgeMethod create() {
        return new AbstractC500001qN() { // from class: X.01rU
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMLog2.LJIIJ(IMModuleTag.DBRepair, "RepairFromAIService, start tool_clear_app_cache", null);
                Task.callInBackground(new Callable() { // from class: X.01rV
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        double dLJFF;
                        String str;
                        T t2;
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        String str2 = "";
                        objectRef.element = "";
                        try {
                            dLJFF = PlatformAbility.LIZIZ.getUg().LJFF("ImToolRecoveryCleanSpaceMethod");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.wor2.br.xbrige.id.ImToolRecoveryCleanSpaceMethod$handle$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            String message = th.getMessage();
                            T t3 = message;
                            if (message == null) {
                                t3 = "";
                            }
                            objectRef.element = t3;
                            dLJFF = -1.0d;
                        }
                        if (dLJFF > 0.0d) {
                            str = "success";
                            t2 = str2;
                        } else {
                            str = "error";
                            if (TextUtils.isEmpty((CharSequence) objectRef.element)) {
                                t2 = "has no cache space to clean";
                            } else {
                                t2 = objectRef.element;
                            }
                        }
                        objectRef.element = t2;
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498701qA(str, objectRef) { // from class: X.01bH
                            public String LIZ;
                            public final /* synthetic */ String LIZIZ;
                            public final /* synthetic */ Ref.ObjectRef<String> LIZJ;

                            @Override // X.InterfaceC498701qA
                            public final String getStatus() {
                                return this.LIZ;
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                return new JSONObject(convert());
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", this.LIZIZ), TuplesKt.to("errorMsg", this.LIZJ.element));
                            }

                            @Override // X.InterfaceC498701qA
                            public final void setStatus(String str3) {
                                this.LIZ = str3;
                            }

                            {
                                this.LIZIZ = str;
                                this.LIZJ = objectRef;
                                this.LIZ = str;
                            }
                        }, null, 2, null);
                        IMLog2.LJIIJ(IMModuleTag.DBRepair, "RepairFromAIService, tool_clear_app_cache result=" + dLJFF + "_errorMsg=" + ((String) objectRef.element), null);
                        return Unit.INSTANCE;
                    }
                });
            }
        };
    }
}
