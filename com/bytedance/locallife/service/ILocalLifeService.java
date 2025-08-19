package com.bytedance.locallife.service;

import android.net.Uri;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.poi.screenshot.PoiScreenshotType;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public interface ILocalLifeService {
    String LIZ(String str, String str2);

    void LJI(boolean z);

    boolean LJII(PoiScreenshotType poiScreenshotType);

    void LJIIIIZZ();

    void LJIIIZ(Uri uri, String str, Function1<? super String, Unit> function1);

    void LJIIJ(String str, ConcurrentHashMap concurrentHashMap);

    void LJIIJJI();

    void LJIIL();

    void LJIILIIL();

    List<IInterceptor> LJIILJJIL();

    void getCommonService();

    void init();

    boolean isInitialized();
}
