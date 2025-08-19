package com.bytedance.xbridge.cn.gen;

import X.AbstractC506301rO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_lmt_create_tab {
    public static IDLXBridgeMethod create() {
        return new AbstractC506301rO() { // from class: X.01sv
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                BulletContainerView bulletContainerView;
                C1334330kia c1334330kia;
                InterfaceC515701su tabActionResponder;
                Object objCreateFailure;
                List list;
                InterfaceC506401rP params = (InterfaceC506401rP) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null) {
                    bulletContainerView = (BulletContainerView) contextProviderFactory.provideInstance(BulletContainerView.class);
                } else {
                    bulletContainerView = null;
                }
                if ((bulletContainerView instanceof C1334330kia) && (c1334330kia = (C1334330kia) bulletContainerView) != null && (tabActionResponder = c1334330kia.getTabActionResponder()) != null) {
                    try {
                        Object obj = params.getTabInfo().get("body");
                        if (obj != null && (list = (List) GsonUtil.fromJson(GsonProtectorUtils.toJson(GsonUtil.getGson(), obj), new TypeToken<List<? extends C517401tB>>() { // from class: X.01sx
                        }.getType())) != null) {
                            objCreateFailure = new C515901sw(list);
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.js.lm", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C515901sw c515901sw = (C515901sw) objCreateFailure;
                    if (c515901sw == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "canNotGetTabInfo", null, 4, null);
                        return;
                    }
                    List<C517401tB> listLIZ = c515901sw.LIZ();
                    if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
                        Iterator<T> it = listLIZ.iterator();
                        while (it.hasNext()) {
                            String strLIZLLL = ((C517401tB) it.next()).LIZLLL();
                            if (strLIZLLL == null || strLIZLLL.length() == 0) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "allTabInfoMustHaveTag!", null, 4, null);
                                return;
                            }
                        }
                    }
                    tabActionResponder.A2(c515901sw);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505401rF() { // from class: X.01b5
                        @Override // X.InterfaceC505401rF
                        public final void setCode(Number number) {
                        }

                        @Override // X.InterfaceC505401rF
                        public final Number getCode() {
                            return 1;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", 1));
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", 1)));
                        }
                    }, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "noActionResponder", null, 4, null);
            }
        };
    }
}
