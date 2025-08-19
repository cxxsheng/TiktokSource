package com.tt.miniapp.component.nativeview.video;

import X.C1CE0;
import X.C2231121CDz;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class VideoEventApiHandler extends C1CE0 {
    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEventApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.tag = "VideoEventApiHandler";
    }

    @Override // X.C1CE0
    public void handleApi(C2231121CDz paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        TTVideoEvent tTVideoEvent = TTVideoEvent.INSTANCE;
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        tTVideoEvent.onVideoEventListenerReady(context, paramParser.LIZIZ, paramParser.LIZJ);
        callbackOk();
    }
}
