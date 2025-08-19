package com.ss.android.ugc.aweme.teen.profile.bduploader;

import X.C0URM;
import Y.AConsumerS115S0100000_28;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class UploadAuthKeyConfigService {
    public final C0URM LIZ;
    public final String LIZIZ;

    public final Observable<UploadAuthKeyConfig> LIZ() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        int i = this.LIZ.LIZ;
        if (i != -1) {
            linkedHashMap.put("aweme_type", String.valueOf(i));
        }
        TeenProfileApi.LIZ.getClass();
        Observable<UploadAuthKeyConfig> observableDoAfterNext = TeenProfileApi.Companion.LIZ().refreshUploadConfig(linkedHashMap).subscribeOn(Schedulers.io()).doAfterNext(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 527), 117));
        Intrinsics.checkNotNullExpressionValue(observableDoAfterNext, "doAfterNext(...)");
        return observableDoAfterNext;
    }

    public UploadAuthKeyConfigService(C0URM requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        this.LIZ = requestParam;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_upload_config_");
        sb.append(requestParam.LIZ);
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
