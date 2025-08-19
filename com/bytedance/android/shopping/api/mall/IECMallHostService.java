package com.bytedance.android.shopping.api.mall;

import X.C583450Mnk;
import X.C584410MpI;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.forest.model.PreloadType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IECMallHostService {
    Map<String, Object> LIZ(String str);

    void LIZIZ(String str, String str2, PreloadType preloadType, int i, boolean z, boolean z2);

    void LIZJ();

    void LIZLLL(C584410MpI c584410MpI);

    Map<String, Object> LJ();

    C583450Mnk LJFF(C583450Mnk c583450Mnk);

    void LJI();

    Map<String, Object> LJII(Context context);

    ECCheckliveStatusManager LJIIIIZZ(String str, ECHybridListEngine eCHybridListEngine, Lifecycle lifecycle);
}
