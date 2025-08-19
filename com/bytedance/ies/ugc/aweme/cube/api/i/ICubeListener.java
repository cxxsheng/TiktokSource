package com.bytedance.ies.ugc.aweme.cube.api.i;

import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public interface ICubeListener {

    /* loaded from: classes38.dex */
    public static class Base implements ICubeListener {
        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void afterRender() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void beforeCreateLynxView(CubeContext cubeContext, IPoiLynxKitDelegate delegate) {
            Intrinsics.checkNotNullParameter(cubeContext, "cubeContext");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void beforeDestroy() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void beforeLoadTemplate() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void beforeReadTemplate() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void beforeRender() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void beforeUpdateProps(Map<String, Object> globalProps) {
            Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void loadTemplateError(Throwable th) {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void loadTemplateReady(ResourceInfo resourceInfo) {
            Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onBeforeLoadTransformLynxKitParams(LynxLoadConfig lynxLoadConfig) {
            Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onBeforeUpdateData(Map<String, Object> data) {
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onDataUpdated(CubeContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onFirstLoadPerfReady(CubeContext context, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onFirstScreen(CubeContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onInitDataEnd() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onLoadStart(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onLoadSuccess(CubeContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onLoadUriFailed(String uri, CubeContext context, Throwable cause) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onLoadUriSucceed(String uri, CubeContext context) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onLynxKitDelegateCreated(CubeContext cubeContext, IPoiLynxKitDelegate delegate) {
            Intrinsics.checkNotNullParameter(cubeContext, "cubeContext");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onLynxViewAndJSRuntimeDestroy() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onLynxViewClientDestroy() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onPageStart(String str, CubeContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onPageUpdate(CubeContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onRuntimeReady(CubeContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onTimingSetup(CubeContext context, Map<String, Object> map) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onTimingUpdate(CubeContext context, Map<String, Object> map, Map<String, Long> map2, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
        public void onUpdateDataWithoutChange(CubeContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    void afterReadTemplate(String str, byte[] bArr, IBulletLifeCycle iBulletLifeCycle);

    void afterRender();

    void beforeCreateLynxView(CubeContext cubeContext, IPoiLynxKitDelegate iPoiLynxKitDelegate);

    void beforeDestroy();

    void beforeLoadTemplate();

    void beforeReadTemplate();

    void beforeRender();

    void beforeUpdateProps(Map<String, Object> map);

    void loadTemplateError(Throwable th);

    void loadTemplateReady(ResourceInfo resourceInfo);

    void onBeforeLoadTransformLynxKitParams(LynxLoadConfig lynxLoadConfig);

    void onBeforeUpdateData(Map<String, Object> map);

    void onDataUpdated(CubeContext cubeContext);

    void onFirstLoadPerfReady(CubeContext cubeContext, JSONObject jSONObject);

    void onFirstScreen(CubeContext cubeContext);

    void onInitDataEnd();

    void onLoadStart(String str);

    void onLoadSuccess(CubeContext cubeContext);

    void onLoadUriFailed(String str, CubeContext cubeContext, Throwable th);

    void onLoadUriSucceed(String str, CubeContext cubeContext);

    void onLynxKitDelegateCreated(CubeContext cubeContext, IPoiLynxKitDelegate iPoiLynxKitDelegate);

    void onLynxViewAndJSRuntimeDestroy();

    void onLynxViewClientDestroy();

    void onPageStart(String str, CubeContext cubeContext);

    void onPageUpdate(CubeContext cubeContext);

    void onReceivedError(CubeContext cubeContext, CubeLynxError cubeLynxError);

    void onRuntimeReady(CubeContext cubeContext);

    void onTimingSetup(CubeContext cubeContext, Map<String, Object> map);

    void onTimingUpdate(CubeContext cubeContext, Map<String, Object> map, Map<String, Long> map2, String str);

    void onUpdateDataWithoutChange(CubeContext cubeContext);
}
