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
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OperateNovelContentHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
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
            Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
            if (StringsKt__StringsKt.isBlank(readerId)) {
                callbackFail("Param error", 99, "F");
                return CharacterUtils.empty();
            }
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            BdpReader bdpReader = null;
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.READER)) {
                ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(readerId);
                if (componentViewV1.isSuccess()) {
                    KeyEvent.Callback data = componentViewV1.getData();
                    if (data instanceof BdpReader) {
                        bdpReader = (BdpReader) data;
                    }
                } else {
                    String errMsg = componentViewV1.getErrMsg();
                    if (errMsg != null) {
                        str = errMsg;
                    }
                    callbackFailInternalError(str);
                    return CharacterUtils.empty();
                }
            } else {
                Integer numMapToViewId = nativeComponentService.mapToViewId(readerId);
                if (numMapToViewId != null && numMapToViewId.intValue() != -1) {
                    KeyEvent.Callback componentView = nativeComponentService.getComponentView(numMapToViewId.intValue());
                    if (componentView instanceof BdpReader) {
                        bdpReader = (BdpReader) componentView;
                    }
                } else {
                    callbackFail("component view error", 2, "F");
                    return CharacterUtils.empty();
                }
            }
            if (bdpReader != null) {
                String bookId = jSONObject.optString("bookID", "");
                String contentId = jSONObject.optString("contentID", "");
                String type = jSONObject.optString("type", "");
                String operateType = jSONObject.optString("operateType", "");
                Intrinsics.checkNotNullExpressionValue(bookId, "bookId");
                if (!StringsKt__StringsKt.isBlank(bookId)) {
                    Intrinsics.checkNotNullExpressionValue(contentId, "contentId");
                    if (!StringsKt__StringsKt.isBlank(contentId)) {
                        Intrinsics.checkNotNullExpressionValue(type, "type");
                        if (!StringsKt__StringsKt.isBlank(type)) {
                            Intrinsics.checkNotNullExpressionValue(operateType, "operateType");
                            if (!StringsKt__StringsKt.isBlank(operateType) && !StringsKt__StringsKt.isBlank(type)) {
                                bdpReader.operateNovelContent(bookId, contentId, type, operateType, new BdpReader.Callback() { // from class: com.tt.miniapp.webbridge.sync.reader.OperateNovelContentHandler.act.1
                                    @Override // com.tt.miniapp.reader.BdpReader.Callback
                                    public void onSuccess(JSONObject jSONObject2) {
                                        if (jSONObject2 != null) {
                                            OperateNovelContentHandler operateNovelContentHandler = OperateNovelContentHandler.this;
                                            operateNovelContentHandler.invokeHandler(operateNovelContentHandler.makeOkMsg(jSONObject2));
                                        } else {
                                            OperateNovelContentHandler operateNovelContentHandler2 = OperateNovelContentHandler.this;
                                            operateNovelContentHandler2.invokeHandler(operateNovelContentHandler2.makeOkMsg());
                                        }
                                    }

                                    @Override // com.tt.miniapp.reader.BdpReader.Callback
                                    public void onFail(int i, String msg) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 3) {
                                                    OperateNovelContentHandler.this.callbackFailInternalError(msg);
                                                    return;
                                                }
                                                OperateNovelContentHandler operateNovelContentHandler = OperateNovelContentHandler.this;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("Compose error: ");
                                                sb.append(msg);
                                                operateNovelContentHandler.callbackFail(StringBuilderCache.release(sb), 91, "F");
                                                return;
                                            }
                                            OperateNovelContentHandler operateNovelContentHandler2 = OperateNovelContentHandler.this;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Reader not init: ");
                                            sb2.append(msg);
                                            operateNovelContentHandler2.callbackFail(StringBuilderCache.release(sb2), 91, "F");
                                            return;
                                        }
                                        OperateNovelContentHandler operateNovelContentHandler3 = OperateNovelContentHandler.this;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("Param error: ");
                                        sb3.append(msg);
                                        operateNovelContentHandler3.callbackFail(StringBuilderCache.release(sb3), 99, "F");
                                    }
                                });
                                return CharacterUtils.empty();
                            }
                        }
                    }
                }
                callbackFail("Param error", 99, "F");
                return CharacterUtils.empty();
            }
            callbackFail("component view error", 2, "F");
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.ope127", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_LayoutNovelContentHandler", e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception is ");
            sb.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb), "F");
            return CharacterUtils.empty();
        }
    }
}
