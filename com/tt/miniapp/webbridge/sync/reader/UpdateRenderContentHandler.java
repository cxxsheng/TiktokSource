package com.tt.miniapp.webbridge.sync.reader;

import X.C0JQ4;
import android.view.KeyEvent;
import android.view.View;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class UpdateRenderContentHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        boolean z;
        boolean z2;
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
            BdpLogger.d("tma_UpdateRenderContentHandler", StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
            if (StringsKt__StringsKt.isBlank(readerId)) {
                callbackFail("Param error", 99, "F");
                return CharacterUtils.empty();
            }
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            BdpReader bdpReader = null;
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.READER)) {
                BdpLogger.d("tma_UpdateRenderContentHandler", "isComponentExperiment: true");
                ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(readerId);
                if (componentViewV1.isSuccess()) {
                    KeyEvent.Callback data = componentViewV1.getData();
                    if (data instanceof BdpReader) {
                        bdpReader = (BdpReader) data;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isComponentExperiment: get component success, bdpReader: ");
                    sb2.append(bdpReader);
                    BdpLogger.d("tma_UpdateRenderContentHandler", StringBuilderCache.release(sb2));
                } else {
                    BdpLogger.d("tma_UpdateRenderContentHandler", "isComponentExperiment: get component fail");
                    String errMsg = componentViewV1.getErrMsg();
                    if (errMsg != null) {
                        str = errMsg;
                    }
                    callbackFailInternalError(str);
                    return CharacterUtils.empty();
                }
            } else {
                BdpLogger.d("tma_UpdateRenderContentHandler", "isComponentExperiment: false");
                Integer numMapToViewId = nativeComponentService.mapToViewId(readerId);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("readerId:");
                sb3.append(readerId);
                sb3.append(",viewId=");
                sb3.append(numMapToViewId);
                BdpLogger.d("tma_UpdateRenderContentHandler", StringBuilderCache.release(sb3));
                if (numMapToViewId != null && numMapToViewId.intValue() != -1) {
                    KeyEvent.Callback componentView = nativeComponentService.getComponentView(numMapToViewId.intValue());
                    if (componentView instanceof BdpReader) {
                        bdpReader = (BdpReader) componentView;
                    }
                } else {
                    callbackFail("component view error", 2, "F");
                    BdpLogger.d("tma_UpdateRenderContentHandler", "view id is null");
                    return CharacterUtils.empty();
                }
            }
            if (bdpReader != null) {
                BdpLogger.d("tma_UpdateRenderContentHandler", "bdpReader is not null");
                String bookId = jSONObject.optString("bookId", "");
                String currentContentId = jSONObject.optString("currentContentId", "");
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jSONObject.optInt("currentOffset", 0), 0);
                boolean zOptBoolean = jSONObject.optBoolean("forceReload", true);
                if (bookId != null && !StringsKt__StringsKt.isBlank(bookId)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    if (currentContentId != null && !StringsKt__StringsKt.isBlank(currentContentId)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        Intrinsics.checkNotNullExpressionValue(bookId, "bookId");
                        Intrinsics.checkNotNullExpressionValue(currentContentId, "currentContentId");
                        bdpReader.updateRenderContent(bookId, currentContentId, iCoerceAtLeast, zOptBoolean, new BdpReader.Callback() { // from class: com.tt.miniapp.webbridge.sync.reader.UpdateRenderContentHandler.act.1
                            @Override // com.tt.miniapp.reader.BdpReader.Callback
                            public void onSuccess(JSONObject jSONObject2) {
                                if (jSONObject2 != null) {
                                    UpdateRenderContentHandler updateRenderContentHandler = UpdateRenderContentHandler.this;
                                    updateRenderContentHandler.invokeHandler(updateRenderContentHandler.makeOkMsg(jSONObject2));
                                } else {
                                    UpdateRenderContentHandler updateRenderContentHandler2 = UpdateRenderContentHandler.this;
                                    updateRenderContentHandler2.invokeHandler(updateRenderContentHandler2.makeOkMsg());
                                }
                            }

                            @Override // com.tt.miniapp.reader.BdpReader.Callback
                            public void onFail(int i, String msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            UpdateRenderContentHandler.this.callbackFailInternalError(msg);
                                            return;
                                        }
                                        UpdateRenderContentHandler updateRenderContentHandler = UpdateRenderContentHandler.this;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("Compose error: ");
                                        sb4.append(msg);
                                        updateRenderContentHandler.callbackFail(StringBuilderCache.release(sb4), 91, "F");
                                        return;
                                    }
                                    UpdateRenderContentHandler updateRenderContentHandler2 = UpdateRenderContentHandler.this;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("Reader not init: ");
                                    sb5.append(msg);
                                    updateRenderContentHandler2.callbackFail(StringBuilderCache.release(sb5), 91, "F");
                                    return;
                                }
                                UpdateRenderContentHandler updateRenderContentHandler3 = UpdateRenderContentHandler.this;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("Param error: ");
                                sb6.append(msg);
                                updateRenderContentHandler3.callbackFail(StringBuilderCache.release(sb6), 99, "F");
                            }
                        });
                        return CharacterUtils.empty();
                    }
                }
                callbackFail("Param error", 99, "F");
                return CharacterUtils.empty();
            }
            callbackFail("component view error", 2, "F");
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.upd27", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_UpdateRenderContentHandler", e);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception is ");
            sb4.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb4), "F");
            return CharacterUtils.empty();
        }
    }
}
