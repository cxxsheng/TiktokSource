package com.bytedance.xbridge.cn.gen;

import X.AbstractC1498270oz0;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.service.BridgeLoader;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class xbridge3_Creator_setContainer {
    public static final xbridge3_Creator_setContainer INSTANCE = new xbridge3_Creator_setContainer();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1498270oz0() { // from class: X.0oyz
            /* JADX WARN: Type inference failed for: r11v0, types: [X.0lCY] */
            /* JADX WARN: Type inference failed for: r2v2, types: [X.0lCX] */
            /* JADX WARN: Type inference failed for: r9v0, types: [X.0lCW] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                String statusFontMode;
                String statusBarBgColor;
                String navBarColor;
                String titleColor;
                String title;
                Number disableBackPress;
                Number disableMaskClickClose;
                InterfaceC1498280oz1 params = (InterfaceC1498280oz1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C1514770pPc.LIZ(bridgeContext, callback);
                C1498740ozl.LIZ(bridgeContext);
                BridgeLoader bridgeLoader = (BridgeLoader) bridgeContext.getService(BridgeLoader.class);
                if (bridgeLoader == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "bridgeLoader is NULL", null, 4, null);
                    return;
                }
                IDLXBridgeMethod iDLXBridgeMethodFindMethod = bridgeLoader.findMethod(bridgeContext.getNamespace(), "x.setContainer");
                if (iDLXBridgeMethodFindMethod == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "xSetContainerMethod is NULL", null, 4, null);
                    return;
                }
                if (!(iDLXBridgeMethodFindMethod instanceof AbstractC1498350oz8)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "xSetContainerMethod is NOT AbsXSetContainerMethodIDL", null, 4, null);
                    return;
                }
                InterfaceC1498290oz2 pageUI = params.getPageUI();
                Number enablePullDownClose = null;
                if (pageUI != null) {
                    statusFontMode = pageUI.getStatusFontMode();
                } else {
                    statusFontMode = null;
                }
                InterfaceC1498290oz2 pageUI2 = params.getPageUI();
                if (pageUI2 != null) {
                    statusBarBgColor = pageUI2.getStatusBarBgColor();
                } else {
                    statusBarBgColor = null;
                }
                InterfaceC1498290oz2 pageUI3 = params.getPageUI();
                if (pageUI3 != null) {
                    navBarColor = pageUI3.getNavBarColor();
                } else {
                    navBarColor = null;
                }
                InterfaceC1498290oz2 pageUI4 = params.getPageUI();
                if (pageUI4 != null) {
                    titleColor = pageUI4.getTitleColor();
                } else {
                    titleColor = null;
                }
                InterfaceC1498290oz2 pageUI5 = params.getPageUI();
                if (pageUI5 != null) {
                    title = pageUI5.getTitle();
                } else {
                    title = null;
                }
                ?? r11 = new InterfaceC1498390ozC(statusFontMode, statusBarBgColor, navBarColor, titleColor, title) { // from class: X.0lCY
                    public final String LIZ;
                    public final String LIZIZ;
                    public final String LIZJ;
                    public final String LIZLLL;
                    public final String LJ;

                    @Override // X.InterfaceC1498390ozC
                    public final String getNavBarColor() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC1498390ozC
                    public final String getStatusBarBgColor() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC1498390ozC
                    public final String getStatusFontMode() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1498390ozC
                    public final String getTitle() {
                        return this.LJ;
                    }

                    @Override // X.InterfaceC1498390ozC
                    public final String getTitleColor() {
                        return this.LIZLLL;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(MiPushMessage.KEY_TITLE, this.LJ);
                        jSONObject.put("titleColor", this.LIZLLL);
                        jSONObject.put("navBarColor", this.LIZJ);
                        jSONObject.put("statusBarBgColor", this.LIZIZ);
                        jSONObject.put("statusFontMode", this.LIZ);
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        Pair pair;
                        Pair pair2;
                        Pair pair3;
                        Pair pair4;
                        Pair[] pairArr = new Pair[5];
                        String str = this.LJ;
                        Pair pair5 = null;
                        if (str != null) {
                            pair = TuplesKt.to(MiPushMessage.KEY_TITLE, str);
                        } else {
                            pair = null;
                        }
                        pairArr[0] = pair;
                        String str2 = this.LIZLLL;
                        if (str2 != null) {
                            pair2 = TuplesKt.to("titleColor", str2);
                        } else {
                            pair2 = null;
                        }
                        pairArr[1] = pair2;
                        String str3 = this.LIZJ;
                        if (str3 != null) {
                            pair3 = TuplesKt.to("navBarColor", str3);
                        } else {
                            pair3 = null;
                        }
                        pairArr[2] = pair3;
                        String str4 = this.LIZIZ;
                        if (str4 != null) {
                            pair4 = TuplesKt.to("statusBarBgColor", str4);
                        } else {
                            pair4 = null;
                        }
                        pairArr[3] = pair4;
                        String str5 = this.LIZ;
                        if (str5 != null) {
                            pair5 = TuplesKt.to("statusFontMode", str5);
                        }
                        pairArr[4] = pair5;
                        return MapsKt__MapsKt.toMap(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) pairArr));
                    }

                    {
                        this.LIZ = statusFontMode;
                        this.LIZIZ = statusBarBgColor;
                        this.LIZJ = navBarColor;
                        this.LIZLLL = titleColor;
                        this.LJ = title;
                    }
                };
                InterfaceC1498310oz4 commonInteraction = params.getCommonInteraction();
                if (commonInteraction != null) {
                    disableBackPress = commonInteraction.getDisableBackPress();
                } else {
                    disableBackPress = null;
                }
                ?? r9 = new InterfaceC1498330oz6(disableBackPress) { // from class: X.0lCW
                    public final Number LIZ;

                    @Override // X.InterfaceC1498330oz6
                    public final Number getDisableBounce() {
                        return null;
                    }

                    @Override // X.InterfaceC1498330oz6
                    public final Number getDisableBackPress() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        Pair pair;
                        Pair[] pairArr = new Pair[2];
                        Number number = this.LIZ;
                        if (number != null) {
                            pair = TuplesKt.to("disableBackPress", number);
                        } else {
                            pair = null;
                        }
                        pairArr[0] = pair;
                        pairArr[1] = null;
                        return MapsKt__MapsKt.toMap(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) pairArr));
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("disableBackPress", this.LIZ);
                        jSONObject.put("disableBounce", (Object) null);
                        return jSONObject;
                    }

                    {
                        this.LIZ = disableBackPress;
                    }
                };
                InterfaceC1498470ozK interfaceC1498470ozK = (InterfaceC1498470ozK) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498470ozK.class));
                InterfaceC1498300oz3 popupInteraction = params.getPopupInteraction();
                if (popupInteraction != null) {
                    disableMaskClickClose = popupInteraction.getDisableMaskClickClose();
                } else {
                    disableMaskClickClose = null;
                }
                InterfaceC1498300oz3 popupInteraction2 = params.getPopupInteraction();
                if (popupInteraction2 != null) {
                    enablePullDownClose = popupInteraction2.getEnablePullDownClose();
                }
                ((XCoreIDLBridgeMethod) iDLXBridgeMethodFindMethod).handle(bridgeContext, new InterfaceC1498360oz9(r11, r9, interfaceC1498470ozK, new InterfaceC1498340oz7(disableMaskClickClose, enablePullDownClose) { // from class: X.0lCX
                    public final Number LIZ;
                    public final Number LIZIZ;

                    @Override // X.InterfaceC1498340oz7
                    public final Number getEnableInterceptTouchEvent() {
                        return null;
                    }

                    @Override // X.InterfaceC1498340oz7
                    public final Number getDisableMaskClickClose() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1498340oz7
                    public final Number getEnablePullDownClose() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("disableMaskClickClose", this.LIZ);
                        jSONObject.put("enablePullDownClose", this.LIZIZ);
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        Pair pair;
                        Pair[] pairArr = new Pair[2];
                        Number number = this.LIZ;
                        Pair pair2 = null;
                        if (number != null) {
                            pair = TuplesKt.to("disableMaskClickClose", number);
                        } else {
                            pair = null;
                        }
                        pairArr[0] = pair;
                        Number number2 = this.LIZIZ;
                        if (number2 != null) {
                            pair2 = TuplesKt.to("enablePullDownClose", number2);
                        }
                        pairArr[1] = pair2;
                        return MapsKt__MapsKt.toMap(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) pairArr));
                    }

                    {
                        this.LIZ = disableMaskClickClose;
                        this.LIZIZ = enablePullDownClose;
                    }
                }) { // from class: X.0lCZ
                    public final InterfaceC1498390ozC LIZ;
                    public final InterfaceC1498330oz6 LIZIZ;
                    public final InterfaceC1498470ozK LIZJ;
                    public final InterfaceC1498340oz7 LIZLLL;

                    @Override // X.InterfaceC1498360oz9
                    public final InterfaceC1498330oz6 getCommonInteraction() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC1498360oz9
                    public final InterfaceC1498470ozK getPageInteraction() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC1498360oz9
                    public final InterfaceC1498390ozC getPageUI() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1498360oz9
                    public final InterfaceC1498340oz7 getPopupInteraction() {
                        return this.LIZLLL;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() throws JSONException {
                        JSONObject json;
                        JSONObject json2;
                        JSONObject json3;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("pageUI", this.LIZ.toJSON());
                        InterfaceC1498330oz6 interfaceC1498330oz6 = this.LIZIZ;
                        if (interfaceC1498330oz6 != null && (json3 = interfaceC1498330oz6.toJSON()) != null) {
                            jSONObject.put("commonInteraction", json3);
                        }
                        InterfaceC1498470ozK interfaceC1498470ozK2 = this.LIZJ;
                        if (interfaceC1498470ozK2 != null && (json2 = interfaceC1498470ozK2.toJSON()) != null) {
                            jSONObject.put("pageInteraction", json2);
                        }
                        InterfaceC1498340oz7 interfaceC1498340oz7 = this.LIZLLL;
                        if (interfaceC1498340oz7 != null && (json = interfaceC1498340oz7.toJSON()) != null) {
                            jSONObject.put("popupInteraction", json);
                        }
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        Pair pair;
                        Pair pair2;
                        Pair pair3;
                        Map<String, Object> mapConvert;
                        Map<String, Object> mapConvert2;
                        Map<String, Object> mapConvert3;
                        Pair[] pairArr = new Pair[4];
                        Map<String, Object> mapConvert4 = this.LIZ.convert();
                        Pair pair4 = null;
                        if (mapConvert4 != null) {
                            pair = TuplesKt.to("pageUI", mapConvert4);
                        } else {
                            pair = null;
                        }
                        pairArr[0] = pair;
                        InterfaceC1498330oz6 interfaceC1498330oz6 = this.LIZIZ;
                        if (interfaceC1498330oz6 != null && (mapConvert3 = interfaceC1498330oz6.convert()) != null) {
                            pair2 = TuplesKt.to("commonInteraction", mapConvert3);
                        } else {
                            pair2 = null;
                        }
                        pairArr[1] = pair2;
                        InterfaceC1498470ozK interfaceC1498470ozK2 = this.LIZJ;
                        if (interfaceC1498470ozK2 != null && (mapConvert2 = interfaceC1498470ozK2.convert()) != null) {
                            pair3 = TuplesKt.to("pageInteraction", mapConvert2);
                        } else {
                            pair3 = null;
                        }
                        pairArr[2] = pair3;
                        InterfaceC1498340oz7 interfaceC1498340oz7 = this.LIZLLL;
                        if (interfaceC1498340oz7 != null && (mapConvert = interfaceC1498340oz7.convert()) != null) {
                            pair4 = TuplesKt.to("popupInteraction", mapConvert);
                        }
                        pairArr[3] = pair4;
                        return MapsKt__MapsKt.toMap(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) pairArr));
                    }

                    {
                        Intrinsics.checkNotNullParameter(r11, "pageUI");
                        this.LIZ = r11;
                        this.LIZIZ = r9;
                        this.LIZJ = interfaceC1498470ozK;
                        this.LIZLLL = c1352900lCX;
                    }
                }, new CompletionBlock<InterfaceC1498380ozB>() { // from class: X.0owo
                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                    public final void onRawSuccess(XBaseResultModel xBaseResultModel) {
                        callback.onRawSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496920owp.class)));
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                    public final void onSuccess(XBaseResultModel result, String msg) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496920owp.class)), msg);
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                    public final void onFailure(int i, String msg, XBaseResultModel xBaseResultModel) {
                        XBaseResultModel xBaseResultModel2;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (xBaseResultModel != null) {
                            xBaseResultModel2 = (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496920owp.class));
                        } else {
                            xBaseResultModel2 = null;
                        }
                        callback.onFailure(i, msg, xBaseResultModel2);
                    }
                });
            }
        };
    }
}
