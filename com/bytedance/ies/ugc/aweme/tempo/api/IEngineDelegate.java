package com.bytedance.ies.ugc.aweme.tempo.api;

import X.AbstractC1869050yd2;
import X.C1868740ycX;
import android.content.Context;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IEngineDelegate {
    void LIZ(Object obj);

    void LIZIZ(Object obj, byte[] bArr);

    C1868740ycX create(Context context);

    void preloadToView(Object obj, Context context, String str, Map<String, ? extends Object> map);

    void publishEvent(Object obj, String str, Map<String, ? extends Object> map);

    void registerBridge(Object obj, Class<? extends AbstractC1869050yd2> cls, Object... objArr);
}
