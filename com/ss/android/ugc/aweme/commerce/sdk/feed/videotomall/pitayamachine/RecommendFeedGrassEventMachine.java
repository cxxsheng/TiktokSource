package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine;

import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaDoubleAnchorInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaGrassInfo;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.services.IPitayaVideoService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class RecommendFeedGrassEventMachine {
    public static final Gson LIZ = new Gson();
    public static final MutableLiveData<PitayaGrassInfo> LIZIZ = new MutableLiveData<>();
    public static final MutableLiveData<PitayaDoubleAnchorInfo> LIZJ = new MutableLiveData<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(515));
    public static volatile String LJ = "";
    public static volatile String LJFF = "";
    public static final ConcurrentHashMap<String, Boolean> LJI = new ConcurrentHashMap<>();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((RecommendFeedGrassEventMachine$pitayaVideoServiceDebug$2) new Function0<IPitayaVideoService>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedGrassEventMachine$pitayaVideoServiceDebug$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IPitayaVideoService invoke() {
            return (IPitayaVideoService) ServiceManager.get().getService(IPitayaVideoService.class);
        }
    });
}
