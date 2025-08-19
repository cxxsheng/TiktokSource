package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImShootTogetherFlowResult implements IFlowResult {
    public final ResultHandler resultHandler;
    public final Pair<Integer, Integer> sizePair;
    public final UrlModel urlModel;

    public final ResultHandler getResultHandler() {
        return this.resultHandler;
    }

    public final Pair<Integer, Integer> getSizePair() {
        return this.sizePair;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public ImShootTogetherFlowResult(UrlModel urlModel, Pair<Integer, Integer> pair, ResultHandler resultHandler) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.urlModel = urlModel;
        this.sizePair = pair;
        this.resultHandler = resultHandler;
    }
}
