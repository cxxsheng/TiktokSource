package com.tt.miniapp.webbridge.sync.map;

import X.C0JQ4;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.webbridge.sync.map.MapConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoveMapContextHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_RemoveMapHandler", this.mArgs);
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.map.RemoveMapContextHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strOptString = new JSONObject(RemoveMapContextHandler.this.mArgs).optString("mapId");
                    NativeComponentService nativeComponentService = (NativeComponentService) RemoveMapContextHandler.this.getAppContext().getService(NativeComponentService.class);
                    if (TextUtils.isEmpty(strOptString)) {
                        RemoveMapContextHandler removeMapContextHandler = RemoveMapContextHandler.this;
                        removeMapContextHandler.invokeHandler(MapMsgBuilder.buildInvalidError(removeMapContextHandler.getApiName(), MapConstants.MapParam.MAPID));
                        return;
                    }
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.MAP)) {
                        nativeComponentService.destroyComponentASync(strOptString, RemoveMapContextHandler.this);
                        return;
                    }
                    Integer numRemoveEmbedIdToViewIdMap = nativeComponentService.removeEmbedIdToViewIdMap(strOptString);
                    if (numRemoveEmbedIdToViewIdMap != null && numRemoveEmbedIdToViewIdMap.intValue() != -1) {
                        RemoveMapContextHandler removeMapContextHandler2 = RemoveMapContextHandler.this;
                        if (removeMapContextHandler2.mRender == null) {
                            removeMapContextHandler2.invokeHandler(removeMapContextHandler2.buildInternalError("render is null"));
                            return;
                        } else if (!nativeComponentService.hasComponent(numRemoveEmbedIdToViewIdMap.intValue())) {
                            RemoveMapContextHandler removeMapContextHandler3 = RemoveMapContextHandler.this;
                            removeMapContextHandler3.invokeHandler(MapMsgBuilder.buildInvalidError(removeMapContextHandler3.getApiName(), MapConstants.MapParam.MAPID));
                            return;
                        } else {
                            nativeComponentService.destroyComponent(numRemoveEmbedIdToViewIdMap.intValue(), RemoveMapContextHandler.this);
                            return;
                        }
                    }
                    RemoveMapContextHandler removeMapContextHandler4 = RemoveMapContextHandler.this;
                    removeMapContextHandler4.invokeHandler(MapMsgBuilder.buildInvalidError(removeMapContextHandler4.getApiName(), MapConstants.MapParam.MAPID));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.RemoveMapContextHandler$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    RemoveMapContextHandler removeMapContextHandler5 = RemoveMapContextHandler.this;
                    removeMapContextHandler5.invokeHandler(removeMapContextHandler5.buildNativeException(e));
                }
            }
        });
        return CharacterUtils.empty();
    }
}
