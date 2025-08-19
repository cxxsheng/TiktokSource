package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine;

import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.services.IPitayaVideoService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class RecommendFeedCardEventMachine {
    public static final MutableLiveData<JSONObject> LIZ;
    public static final Lazy LIZIZ;

    static {
        new Gson();
        LIZ = new MutableLiveData<>();
        LIZIZ = LazyKt__LazyJVMKt.lazy((RecommendFeedCardEventMachine$pitayaVideoServiceDebug$2) new Function0<IPitayaVideoService>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedCardEventMachine$pitayaVideoServiceDebug$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IPitayaVideoService invoke() {
                return (IPitayaVideoService) ServiceManager.get().getService(IPitayaVideoService.class);
            }
        });
    }
}
