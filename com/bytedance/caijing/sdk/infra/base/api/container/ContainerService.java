package com.bytedance.caijing.sdk.infra.base.api.container;

import android.webkit.WebResourceResponse;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;

/* loaded from: classes26.dex */
public interface ContainerService extends ICJService {

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static Map<String, Class<? extends Object>> getExtXBridgeMethods(ContainerService containerService) {
            return null;
        }
    }

    IBdMedia getBdMediaFileSystem();

    IEventHelper getEventHelper();

    Map<String, Class<? extends Object>> getExtXBridgeMethods();

    IH5JsbHelper getH5JSBridgeHelper();

    IJSBEventHelper getJsBridgeEventHelper();

    IXBridgeHelper getXBridgeHelper();

    WebResourceResponse getXPayPrefetchResWebResourceResponse(String str);
}
