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
public final class FlipPageInHotZoneHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        boolean z;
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
            BdpLogger.d("tma_FlipPageInHotZoneHandler", StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
            if (StringsKt__StringsKt.isBlank(readerId)) {
                callbackFail("Param error", 99, "F");
                return CharacterUtils.empty();
            }
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            BdpReader bdpReader = null;
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.READER)) {
                BdpLogger.d("tma_FlipPageInHotZoneHandler", "isComponentExperiment: true");
                ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(readerId);
                if (componentViewV1.isSuccess()) {
                    KeyEvent.Callback data = componentViewV1.getData();
                    if (data instanceof BdpReader) {
                        bdpReader = (BdpReader) data;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isComponentExperiment: get component success, bdpReader: ");
                    sb2.append(bdpReader);
                    BdpLogger.d("tma_FlipPageInHotZoneHandler", StringBuilderCache.release(sb2));
                } else {
                    BdpLogger.d("tma_FlipPageInHotZoneHandler", "isComponentExperiment: get component fail");
                    String errMsg = componentViewV1.getErrMsg();
                    if (errMsg != null) {
                        str = errMsg;
                    }
                    callbackFailInternalError(str);
                    return CharacterUtils.empty();
                }
            } else {
                BdpLogger.d("tma_FlipPageInHotZoneHandler", "isComponentExperiment: false");
                Integer numMapToViewId = nativeComponentService.mapToViewId(readerId);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("readerId:");
                sb3.append(readerId);
                sb3.append(",viewId=");
                sb3.append(numMapToViewId);
                BdpLogger.d("tma_FlipPageInHotZoneHandler", StringBuilderCache.release(sb3));
                if (numMapToViewId != null && numMapToViewId.intValue() != -1) {
                    KeyEvent.Callback componentView = nativeComponentService.getComponentView(numMapToViewId.intValue());
                    if (componentView instanceof BdpReader) {
                        bdpReader = (BdpReader) componentView;
                    }
                } else {
                    callbackFail("component view error", 2, "F");
                    BdpLogger.d("tma_FlipPageInHotZoneHandler", "view id is null");
                    return CharacterUtils.empty();
                }
            }
            if (bdpReader != null) {
                BdpLogger.d("tma_FlipPageInHotZoneHandler", "bdpReader is not null");
                String strOptString = jSONObject.optString("direction", "");
                if (Intrinsics.areEqual(strOptString, "prev")) {
                    z = false;
                } else if (Intrinsics.areEqual(strOptString, "next")) {
                    z = true;
                } else {
                    callbackFail("Param error", 99, "F");
                    return CharacterUtils.empty();
                }
                bdpReader.flipPageInHotZone(z, new BdpReader.Callback() { // from class: com.tt.miniapp.webbridge.sync.reader.FlipPageInHotZoneHandler.act.1
                    @Override // com.tt.miniapp.reader.BdpReader.Callback
                    public void onSuccess(JSONObject jSONObject2) {
                        if (jSONObject2 != null) {
                            FlipPageInHotZoneHandler flipPageInHotZoneHandler = FlipPageInHotZoneHandler.this;
                            flipPageInHotZoneHandler.invokeHandler(flipPageInHotZoneHandler.makeOkMsg(jSONObject2));
                        } else {
                            FlipPageInHotZoneHandler flipPageInHotZoneHandler2 = FlipPageInHotZoneHandler.this;
                            flipPageInHotZoneHandler2.invokeHandler(flipPageInHotZoneHandler2.makeOkMsg());
                        }
                    }

                    @Override // com.tt.miniapp.reader.BdpReader.Callback
                    public void onFail(int i, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (i != 2) {
                            switch (i) {
                                case 9:
                                    FlipPageInHotZoneHandler.this.callbackFail("animating", 4, "U");
                                    break;
                                case 10:
                                    FlipPageInHotZoneHandler.this.callbackFail("no next page", 2, "U");
                                    break;
                                case 11:
                                    FlipPageInHotZoneHandler.this.callbackFail("next page not allowed", 3, "U");
                                    break;
                                case 12:
                                    FlipPageInHotZoneHandler.this.callbackFail("current page turn not support", 6, "U");
                                    break;
                                default:
                                    FlipPageInHotZoneHandler.this.callbackFailInternalError(msg);
                                    break;
                            }
                            return;
                        }
                        FlipPageInHotZoneHandler.this.callbackFail("reader is loading", 1, "U");
                    }
                });
                return CharacterUtils.empty();
            }
            callbackFail("reader not found", 91, "F");
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.FlipPageInHotZoneHandler", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_FlipPageInHotZoneHandler", e);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception is ");
            sb4.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb4), "F");
            return CharacterUtils.empty();
        }
    }
}
