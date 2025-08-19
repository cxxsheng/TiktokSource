package com.bytedance.ies.ugc.aweme.cube.api.i;

import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use ICubeListener instead")
/* loaded from: classes47.dex */
public interface IPoiResourceLoaderCallback {

    public static class Base implements IPoiResourceLoaderCallback {
        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback
        public void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback
        public void afterRender() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback
        public void beforeLoadTemplate() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback
        public void beforeReadTemplate() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback
        public void beforeRender() {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback
        public void loadTemplateError(Throwable th) {
        }

        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback
        public void loadTemplateReady(ResourceInfo resourceInfo) {
            Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        }
    }

    void afterReadTemplate(String str, byte[] bArr, IBulletLifeCycle iBulletLifeCycle);

    void afterRender();

    void beforeLoadTemplate();

    void beforeReadTemplate();

    void beforeRender();

    void loadTemplateError(Throwable th);

    void loadTemplateReady(ResourceInfo resourceInfo);
}
