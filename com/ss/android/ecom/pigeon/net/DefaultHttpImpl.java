package com.ss.android.ecom.pigeon.net;

import com.ss.android.ecom.pigeon.depend.http.IPigeonHttpCallback;
import com.ss.android.ecom.pigeon.depend.http.IPigeonHttpDepend;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpRequest;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpResponse;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DefaultHttpImpl implements IPigeonHttpDepend {
    @Override // com.ss.android.ecom.pigeon.depend.http.IPigeonHttpDepend
    public final boolean isNetConnected() {
        return true;
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.IPigeonHttpDepend
    public final void onHttpRequest(PigeonHttpRequest pigeonHttpRequest, IPigeonHttpCallback httpCallback) {
        Intrinsics.checkNotNullParameter(pigeonHttpRequest, "pigeonHttpRequest");
        Intrinsics.checkNotNullParameter(httpCallback, "httpCallback");
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.IPigeonHttpDepend
    public final PigeonHttpResponse onHttpRequestSync(PigeonHttpRequest pigeonHttpRequest) {
        Intrinsics.checkNotNullParameter(pigeonHttpRequest, "pigeonHttpRequest");
        return new PigeonHttpResponse(LivePhotoEditExperiments.DEFAULT, null);
    }
}
