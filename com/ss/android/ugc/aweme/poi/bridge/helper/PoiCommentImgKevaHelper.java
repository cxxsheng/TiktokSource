package com.ss.android.ugc.aweme.poi.bridge.helper;

import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class PoiCommentImgKevaHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(366));
    public static final Map<String, List<Job>> LIZIZ = new LinkedHashMap();

    public static void LIZ(AVPublishInfo publishInfo) {
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        String creationId = publishInfo.getCreationId();
        if (creationId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZ.getValue(), null, null, new PoiCommentImgKevaHelper$saveImageInfoById$1(creationId, publishInfo, null), 3, null);
    }
}
