package com.bytedance.ies.ugc.aweme.cube.api.i;

import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONObject;

@Deprecated(message = "replace with ICubeListener")
/* loaded from: classes5.dex */
public interface IPoiLynxViewClient {
    void onDataUpdated();

    void onDestroy();

    void onFirstLoadPerfReady(JSONObject jSONObject);

    void onFirstScreen();

    void onLoadFailed(String str);

    void onLoadSuccess();

    void onLynxViewAndJSRuntimeDestroy();

    void onPageStart(String str);

    void onPageUpdate();

    void onReceivedError(CubeLynxError cubeLynxError);

    void onReceivedError(String str);

    void onRuntimeReady();

    void onTimingSetup(Map<String, Object> map);

    void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str);

    void onUpdateDataWithoutChange();

    /* loaded from: classes47.dex */
    public static class Base implements IPoiLynxViewClient {
        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onDataUpdated() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onDestroy() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onFirstLoadPerfReady(JSONObject jSONObject) {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onFirstScreen() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onLoadSuccess() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onLynxViewAndJSRuntimeDestroy() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onPageStart(String str) {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onPageUpdate() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onRuntimeReady() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onTimingSetup(Map<String, Object> map) {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onUpdateDataWithoutChange() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onLoadFailed(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IPoiLynxViewClient onLoadFailed: ");
            sb.append(str);
            ALog.e("Cube", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onReceivedError(CubeLynxError cubeLynxError) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IPoiLynxViewClient onReceivedError: ");
            sb.append(cubeLynxError);
            ALog.e("Cube", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
        public void onReceivedError(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IPoiLynxViewClient onReceivedError: ");
            sb.append(str);
            ALog.e("Cube", StringBuilderCache.release(sb));
        }
    }
}
