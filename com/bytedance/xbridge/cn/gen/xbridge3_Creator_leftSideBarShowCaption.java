package com.bytedance.xbridge.cn.gen;

import X.AbstractC1503980p8D;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_leftSideBarShowCaption {
    public static IDLXBridgeMethod create() {
        return new AbstractC1503980p8D() { // from class: X.0p8G
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final InterfaceC1503990p8E params = (InterfaceC1503990p8E) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getTitle().length() != 0 && params.getBusinessId().length() != 0) {
                    String businessId = params.getBusinessId();
                    String title = params.getTitle();
                    List list = null;
                    Object[] objArr = 0;
                    String strengthenIconUrlLight = params.getStrengthenIconUrlLight();
                    String strengthenIconUrlDark = params.getStrengthenIconUrlDark();
                    Boolean needLogin = params.getNeedLogin();
                    Boolean bool = Boolean.TRUE;
                    boolean zAreEqual = Intrinsics.areEqual(needLogin, bool);
                    String schema = params.getSchema();
                    boolean zAreEqual2 = Intrinsics.areEqual(params.getNeedOpenSidebar(), bool);
                    String enterFrom = params.getEnterFrom();
                    if (enterFrom == null) {
                        enterFrom = "";
                    }
                    HomeSideBarServiceProxy.INSTANCE.tryShowEntranceCaption(params.getComponentId(), new C0XUZ(businessId, title, list, strengthenIconUrlLight, strengthenIconUrlDark, zAreEqual, schema, zAreEqual2, enterFrom, objArr == true ? 1 : 0, 516), new C0XUX() { // from class: X.0p8F
                        @Override // X.C0XUX
                        public final void onClickClose() {
                        }

                        @Override // X.C0XUX
                        public final void LIZ() {
                            CompletionBlock<InterfaceC1503960p8B> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503960p8B.class));
                            ((InterfaceC1503960p8B) xBaseModelCreateXModel).setResult(0);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.C0XUX
                        public final void LIZJ(String str) {
                            bridgeContext.sendEvent("leftSideBarCaptionContentClick", MapsKt__MapsKt.mapOf(TuplesKt.to("componentId", params.getComponentId()), TuplesKt.to("businessId", params.getBusinessId())));
                        }

                        @Override // X.C0XUX
                        public final void LIZLLL(CaptionShowFailedReason reason, String str) {
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            CompletionBlock<InterfaceC1503960p8B> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503960p8B.class));
                            ((InterfaceC1503960p8B) xBaseModelCreateXModel).setResult(Integer.valueOf(reason.getCode()));
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.C0XUX
                        public final void LIZIZ(CaptionDismissReason reason, String str) {
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            bridgeContext.sendEvent("leftSideBarCaptionDismiss", MapsKt__MapsKt.mapOf(TuplesKt.to("componentId", params.getComponentId()), TuplesKt.to("businessId", params.getBusinessId()), TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(reason.getCode()))));
                        }
                    });
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "title or businessId is empty!", null, 4, null);
                String businessId2 = params.getBusinessId();
                String componentId = params.getComponentId();
                int code = CaptionShowFailedReason.PARAMS_ERROR.getCode();
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = "PARAMS_ERROR".toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                SideBarMonitorHelper.LIZ(1, code, businessId2, componentId, lowerCase);
            }
        };
    }
}
