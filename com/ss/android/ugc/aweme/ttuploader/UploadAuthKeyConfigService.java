package com.ss.android.ugc.aweme.ttuploader;

import X.C0URN;
import Y.AConsumerS131S0100000_44;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.ttuploader.api.UploadApi;
import com.ss.android.ugc.aweme.ttuploader.model.UploadAuthKeyConfig;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class UploadAuthKeyConfigService {
    public final C0URN LIZ;
    public final String LIZIZ;

    public final Observable<UploadAuthKeyConfig> LIZ() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        int i = this.LIZ.LIZ;
        if (i != -1) {
            linkedHashMap.put("aweme_type", String.valueOf(i));
        }
        UploadApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(UploadApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<UploadAuthKeyConfig> observableDoAfterNext = ((UploadApi) objCreate).refreshUploadConfig(linkedHashMap).subscribeOn(Schedulers.io()).doAfterNext(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 204), 74));
        Intrinsics.checkNotNullExpressionValue(observableDoAfterNext, "doAfterNext(...)");
        return observableDoAfterNext;
    }

    public UploadAuthKeyConfigService(C0URN requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        this.LIZ = requestParam;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_upload_config_");
        sb.append(requestParam.LIZ);
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
