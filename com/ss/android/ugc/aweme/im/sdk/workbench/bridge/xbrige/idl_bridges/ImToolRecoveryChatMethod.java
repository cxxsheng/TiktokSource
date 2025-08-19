package com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges;

import X.AbstractC499801qL;
import X.AbstractC517701tE;
import X.C406501bI;
import X.InterfaceC498001q3;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ImToolRecoveryChatMethod extends AbstractC499801qL {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(423));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMLog2.LJIIJ(IMModuleTag.DBRepair, "RepairFromAIService, start tool_recovery_chat", null);
        if (!((AbstractC517701tE) this.d.getValue()).LIZJ()) {
            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498001q3() { // from class: X.01bF
                public String LIZ = "error";
                public String LIZIZ = "unsupported action when you not login";

                @Override // X.InterfaceC498001q3
                public final String getErrorMsg() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC498001q3
                public final String getStatus() {
                    return this.LIZ;
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    return new JSONObject(convert());
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "error"));
                }

                @Override // X.InterfaceC498001q3
                public final void setErrorMsg(String str) {
                    this.LIZIZ = str;
                }

                @Override // X.InterfaceC498001q3
                public final void setStatus(String str) {
                    this.LIZ = str;
                }
            }, null, 2, null);
        } else {
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges.ImToolRecoveryChatMethod.handle.2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    PlatformAbility.LIZIZ.getUg().LJFF("ImDiskCleanActivity");
                    if (((Boolean) ((AbstractC517701tE) ImToolRecoveryChatMethod.this.d.getValue()).LIZ().second).booleanValue()) {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        AbstractC517701tE abstractC517701tE = (AbstractC517701tE) ImToolRecoveryChatMethod.this.d.getValue();
                        final ImToolRecoveryChatMethod imToolRecoveryChatMethod = ImToolRecoveryChatMethod.this;
                        final CompletionBlock<InterfaceC498001q3> completionBlock = callback;
                        Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges.ImToolRecoveryChatMethod.handle.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                String str;
                                boolean zBooleanValue = bool.booleanValue();
                                IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("RepairFromAIService, tool_recovery_chat result=");
                                sb.append(zBooleanValue);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                Ref.BooleanRef booleanRef2 = booleanRef;
                                if (!booleanRef2.element) {
                                    booleanRef2.element = true;
                                    ImToolRecoveryChatMethod imToolRecoveryChatMethod2 = imToolRecoveryChatMethod;
                                    CompletionBlock<InterfaceC498001q3> completionBlock2 = completionBlock;
                                    if (zBooleanValue) {
                                        str = "";
                                    } else {
                                        str = "I/O error or disk is malformed";
                                    }
                                    imToolRecoveryChatMethod2.getClass();
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, new C406501bI(zBooleanValue, str), null, 2, null);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        final ImToolRecoveryChatMethod imToolRecoveryChatMethod2 = ImToolRecoveryChatMethod.this;
                        final CompletionBlock<InterfaceC498001q3> completionBlock2 = callback;
                        return Boolean.valueOf(abstractC517701tE.LIZLLL(function1, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges.ImToolRecoveryChatMethod.handle.2.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                int iIntValue = num.intValue();
                                IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("RepairFromAIService, tool_recovery_chat state=");
                                sb.append(iIntValue);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                if (iIntValue != 0) {
                                    if (iIntValue != 2 && iIntValue != 3) {
                                        if (iIntValue == 4) {
                                            Ref.BooleanRef booleanRef2 = booleanRef;
                                            if (!booleanRef2.element) {
                                                booleanRef2.element = true;
                                                ImToolRecoveryChatMethod imToolRecoveryChatMethod3 = imToolRecoveryChatMethod2;
                                                CompletionBlock<InterfaceC498001q3> completionBlock3 = completionBlock2;
                                                imToolRecoveryChatMethod3.getClass();
                                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, new C406501bI(false, "conversation data pulling failed"), null, 2, null);
                                            }
                                        }
                                    } else {
                                        Ref.BooleanRef booleanRef3 = booleanRef;
                                        if (!booleanRef3.element) {
                                            booleanRef3.element = true;
                                            ImToolRecoveryChatMethod imToolRecoveryChatMethod4 = imToolRecoveryChatMethod2;
                                            CompletionBlock<InterfaceC498001q3> completionBlock4 = completionBlock2;
                                            imToolRecoveryChatMethod4.getClass();
                                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, new C406501bI(true, ""), null, 2, null);
                                        }
                                    }
                                } else {
                                    Ref.BooleanRef booleanRef4 = booleanRef;
                                    if (!booleanRef4.element) {
                                        booleanRef4.element = true;
                                        ImToolRecoveryChatMethod imToolRecoveryChatMethod5 = imToolRecoveryChatMethod2;
                                        CompletionBlock<InterfaceC498001q3> completionBlock5 = completionBlock2;
                                        imToolRecoveryChatMethod5.getClass();
                                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock5, new C406501bI(false, "disk is full and failed to create a new db file!"), null, 2, null);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, false));
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498001q3() { // from class: X.01bG
                        public String LIZ = "error";
                        public String LIZIZ = "db is not corrupted";

                        @Override // X.InterfaceC498001q3
                        public final String getErrorMsg() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC498001q3
                        public final String getStatus() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject(convert());
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "error"), TuplesKt.to("errorMsg", "db is not corrupted"));
                        }

                        @Override // X.InterfaceC498001q3
                        public final void setErrorMsg(String str) {
                            this.LIZIZ = str;
                        }

                        @Override // X.InterfaceC498001q3
                        public final void setStatus(String str) {
                            this.LIZ = str;
                        }
                    }, null, 2, null);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
