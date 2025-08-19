package com.tt.miniapp.webbridge.sync.reader;

import X.C0JQ4;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.reader.BdpReader;
import com.tt.miniapp.reader.IBdpReaderService;
import com.tt.miniapp.reader.model.RenderConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class UpdateRenderConfigHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v45 */
    @Override // X.C0JQ4
    public String act() {
        ?? r0;
        BdpReader bdpReader;
        String str = "";
        if (!((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).isSupportReader()) {
            callbackAppUnSupportFeature();
            return CharacterUtils.empty();
        }
        if (this.mRender == null) {
            callbackFailInternalError("render is null");
            return CharacterUtils.empty();
        }
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            String readerId = jSONObject.optString("componentId", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("readerId: ");
            sb.append(readerId);
            BdpLogger.d("tma_UpdateRenderConfigHandler", StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
            if (StringsKt__StringsKt.isBlank(readerId)) {
                callbackFail("Param error", 99, "F");
                return CharacterUtils.empty();
            }
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            try {
                if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.READER)) {
                    r0 = 0;
                    BdpLogger.d("tma_UpdateRenderConfigHandler", "isComponentExperiment: true");
                    ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(readerId);
                    if (componentViewV1.isSuccess()) {
                        KeyEvent.Callback data = componentViewV1.getData();
                        if (data instanceof BdpReader) {
                            bdpReader = (BdpReader) data;
                        } else {
                            bdpReader = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("isComponentExperiment: get component success, bdpReader: ");
                        sb2.append(bdpReader);
                        BdpLogger.d("tma_UpdateRenderConfigHandler", StringBuilderCache.release(sb2));
                    } else {
                        BdpLogger.d("tma_UpdateRenderConfigHandler", "isComponentExperiment: get component fail");
                        String errMsg = componentViewV1.getErrMsg();
                        if (errMsg != null) {
                            str = errMsg;
                        }
                        callbackFailInternalError(str);
                        return CharacterUtils.empty();
                    }
                } else {
                    r0 = 0;
                    BdpLogger.d("tma_UpdateRenderConfigHandler", "isComponentExperiment: false");
                    Integer numMapToViewId = nativeComponentService.mapToViewId(readerId);
                    try {
                        Object[] objArr = new Object[1];
                        StringBuilder sb3 = StringBuilderCache.get();
                        try {
                            sb3.append("readerId:");
                            sb3.append(readerId);
                            sb3.append(",viewId=");
                            sb3.append(numMapToViewId);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.d("tma_UpdateRenderConfigHandler", objArr);
                            if (numMapToViewId != null) {
                                try {
                                    if (numMapToViewId.intValue() != -1) {
                                        KeyEvent.Callback componentView = nativeComponentService.getComponentView(numMapToViewId.intValue());
                                        Intrinsics.checkNotNull(componentView, "null cannot be cast to non-null type com.tt.miniapp.reader.BdpReader");
                                        bdpReader = (BdpReader) componentView;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.upd34", "act1", "java/lang/Exception", ProfileManager.VERSION);
                                    BdpLogger.e("tma_UpdateRenderConfigHandler", e);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("exception is ");
                                    sb4.append(e.getMessage());
                                    callbackFail(92, StringBuilderCache.release(sb4), "F");
                                    return CharacterUtils.empty();
                                }
                            }
                            callbackFail("component view error", 2, "F");
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                    try {
                        BdpLogger.d("tma_UpdateRenderConfigHandler", "view id is null");
                        return CharacterUtils.empty();
                    } catch (Exception e4) {
                        e = e4;
                        CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.upd34", "act1", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("tma_UpdateRenderConfigHandler", e);
                        StringBuilder sb42 = StringBuilderCache.get();
                        sb42.append("exception is ");
                        sb42.append(e.getMessage());
                        callbackFail(92, StringBuilderCache.release(sb42), "F");
                        return CharacterUtils.empty();
                    }
                }
                Object[] objArr2 = new Object[1];
                objArr2[r0] = "bdpReader: " + bdpReader;
                BdpLogger.d("tma_UpdateRenderConfigHandler", objArr2);
                if (bdpReader != null) {
                    try {
                        Object[] objArr3 = new Object[1];
                        objArr3[r0] = "bdpReader is not null";
                        BdpLogger.d("tma_UpdateRenderConfigHandler", objArr3);
                        String fontFamily = jSONObject.optString("fontFamily", "");
                        int iOptInt = jSONObject.optInt("fontSize", -1);
                        String fontColor = jSONObject.optString("fontColor", "");
                        int iOptInt2 = jSONObject.optInt("titleFontSize", -1);
                        String backgroundColor = jSONObject.optString("backgroundColor", "");
                        int iOptInt3 = jSONObject.optInt("lineSpace", -1);
                        int iOptInt4 = jSONObject.optInt("lineSpace", -1);
                        int iOptInt5 = jSONObject.optInt("titleLineSpace", -1);
                        String pageTurnMode = jSONObject.optString("pageTurnMode", "");
                        String contentErrorIcon = jSONObject.optString("contentErrorIcon", "");
                        String contentErrorTitle = jSONObject.optString("contentErrorTitle", "");
                        try {
                            String contentErrorDesc = jSONObject.optString("contentErrorDesc", "");
                            String contentErrorBtnText = jSONObject.optString("contentErrorBtnText", "");
                            int iOptInt6 = jSONObject.optInt("unlockMaskHeight", -1);
                            String unlockMaskText = jSONObject.optString("unlockMaskText", "");
                            String unlockMaskIcon = jSONObject.optString("unlockMaskIcon", "");
                            int iOptInt7 = jSONObject.optInt("unlockMaskTextBottomOffset", -1);
                            String freeWordsUnlockMaskBlurImage = jSONObject.optString("freeWordsUnlockMaskBlurImage", "");
                            int iOptInt8 = jSONObject.optInt("freeWordsUnlockMaskHorizontalMinHeight", -1);
                            int iOptInt9 = jSONObject.optInt("freeWordsUnlockMaskVerticalMinHeight", -1);
                            String freeWordsUnlockMaskText = jSONObject.optString("freeWordsUnlockMaskText", "");
                            String freeWordsUnlockMaskIcon = jSONObject.optString("freeWordsUnlockMaskIcon", "");
                            int iOptInt10 = jSONObject.optInt("paddingTop", -1);
                            int iOptInt11 = jSONObject.optInt("paddingRight", -1);
                            int iOptInt12 = jSONObject.optInt("paddingBottom", -1);
                            int iOptInt13 = jSONObject.optInt("paddingLeft", -1);
                            boolean zOptBoolean = jSONObject.optBoolean("enableEyeProtection", r0);
                            int iOptInt14 = jSONObject.optInt("hotZoneWidth", -1);
                            int iOptInt15 = jSONObject.optInt("navHeight", -1);
                            boolean zOptBoolean2 = jSONObject.optBoolean("nativeBackBtn", r0);
                            Intrinsics.checkNotNullExpressionValue(fontFamily, "fontFamily");
                            Intrinsics.checkNotNullExpressionValue(fontColor, "fontColor");
                            Intrinsics.checkNotNullExpressionValue(backgroundColor, "backgroundColor");
                            Intrinsics.checkNotNullExpressionValue(pageTurnMode, "pageTurnMode");
                            Intrinsics.checkNotNullExpressionValue(contentErrorIcon, "contentErrorIcon");
                            Intrinsics.checkNotNullExpressionValue(contentErrorTitle, "contentErrorTitle");
                            Intrinsics.checkNotNullExpressionValue(contentErrorDesc, "contentErrorDesc");
                            Intrinsics.checkNotNullExpressionValue(contentErrorBtnText, "contentErrorBtnText");
                            Intrinsics.checkNotNullExpressionValue(unlockMaskText, "unlockMaskText");
                            Intrinsics.checkNotNullExpressionValue(unlockMaskIcon, "unlockMaskIcon");
                            Intrinsics.checkNotNullExpressionValue(freeWordsUnlockMaskBlurImage, "freeWordsUnlockMaskBlurImage");
                            Intrinsics.checkNotNullExpressionValue(freeWordsUnlockMaskText, "freeWordsUnlockMaskText");
                            Intrinsics.checkNotNullExpressionValue(freeWordsUnlockMaskIcon, "freeWordsUnlockMaskIcon");
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "argsJO.toString()");
                            try {
                                bdpReader.updateRenderConfig(new RenderConfig(fontFamily, iOptInt, fontColor, iOptInt2, backgroundColor, iOptInt3, iOptInt4, iOptInt5, pageTurnMode, contentErrorIcon, contentErrorTitle, contentErrorDesc, contentErrorBtnText, iOptInt6, unlockMaskText, unlockMaskIcon, iOptInt7, freeWordsUnlockMaskBlurImage, iOptInt8, iOptInt9, freeWordsUnlockMaskText, freeWordsUnlockMaskIcon, iOptInt10, iOptInt11, iOptInt12, iOptInt13, zOptBoolean, iOptInt14, iOptInt15, zOptBoolean2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), new BdpReader.Callback() { // from class: com.tt.miniapp.webbridge.sync.reader.UpdateRenderConfigHandler.act.1
                                    @Override // com.tt.miniapp.reader.BdpReader.Callback
                                    public void onSuccess(JSONObject jSONObject2) {
                                        if (jSONObject2 != null) {
                                            UpdateRenderConfigHandler updateRenderConfigHandler = UpdateRenderConfigHandler.this;
                                            updateRenderConfigHandler.invokeHandler(updateRenderConfigHandler.makeOkMsg(jSONObject2));
                                        } else {
                                            UpdateRenderConfigHandler updateRenderConfigHandler2 = UpdateRenderConfigHandler.this;
                                            updateRenderConfigHandler2.invokeHandler(updateRenderConfigHandler2.makeOkMsg());
                                        }
                                    }

                                    @Override // com.tt.miniapp.reader.BdpReader.Callback
                                    public void onFail(int i, String msg) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 3) {
                                                    UpdateRenderConfigHandler.this.callbackFailInternalError(msg);
                                                    return;
                                                }
                                                UpdateRenderConfigHandler updateRenderConfigHandler = UpdateRenderConfigHandler.this;
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("Compose error: ");
                                                sb5.append(msg);
                                                updateRenderConfigHandler.callbackFail(StringBuilderCache.release(sb5), 91, "F");
                                                return;
                                            }
                                            UpdateRenderConfigHandler updateRenderConfigHandler2 = UpdateRenderConfigHandler.this;
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("Reader not init: ");
                                            sb6.append(msg);
                                            updateRenderConfigHandler2.callbackFail(StringBuilderCache.release(sb6), 91, "F");
                                            return;
                                        }
                                        UpdateRenderConfigHandler updateRenderConfigHandler3 = UpdateRenderConfigHandler.this;
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("Param error: ");
                                        sb7.append(msg);
                                        updateRenderConfigHandler3.callbackFail(StringBuilderCache.release(sb7), 99, "F");
                                    }
                                });
                                return CharacterUtils.empty();
                            } catch (Exception e5) {
                                e = e5;
                                CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.upd34", "act1", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("tma_UpdateRenderConfigHandler", e);
                                StringBuilder sb422 = StringBuilderCache.get();
                                sb422.append("exception is ");
                                sb422.append(e.getMessage());
                                callbackFail(92, StringBuilderCache.release(sb422), "F");
                                return CharacterUtils.empty();
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                } else {
                    callbackFail("component view error", 2, "F");
                    return CharacterUtils.empty();
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }
}
