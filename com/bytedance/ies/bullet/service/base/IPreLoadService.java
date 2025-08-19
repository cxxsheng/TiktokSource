package com.bytedance.ies.bullet.service.base;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

@Deprecated(message = "内部解耦用的临时接口，随时下线，请勿使用")
/* loaded from: classes15.dex */
public interface IPreLoadService {
    void forceClean(String str);

    Object getCache(String str, int i);

    void onLowMemory();

    void preDownloadResource(PreDownloadConfig preDownloadConfig, List<PreloadResourceInfo> list, Function2<? super Boolean, ? super PreLoadResult, Unit> function2);

    void preload(PreloadConfig preloadConfig, PreloadStrategy preloadStrategy, Function2<? super Boolean, ? super PreLoadResult, Unit> function2);

    void preload(String str, PreloadStrategy preloadStrategy, Function2<? super Boolean, ? super PreLoadResult, Unit> function2);

    void putUrl(String str, String str2);

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void preload$default(IPreLoadService iPreLoadService, PreloadConfig preloadConfig, PreloadStrategy preloadStrategy, Function2 function2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    preloadStrategy = new PreloadStrategy();
                }
                if ((i & 4) != 0) {
                    function2 = null;
                }
                iPreLoadService.preload(preloadConfig, preloadStrategy, (Function2<? super Boolean, ? super PreLoadResult, Unit>) function2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preload");
        }
    }
}
