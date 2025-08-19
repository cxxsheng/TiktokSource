package com.ss.android.ugc.aweme.share.qrcode.loop;

import X.AbstractC1066610dkm;
import X.C1069070dok;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;

/* loaded from: classes18.dex */
public final class LoopItemPresenter extends AbstractC1066610dkm {
    public LoopItemModel c;

    @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind ");
        sb.append(qModel);
        CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb));
        if (qModel instanceof C1069070dok) {
            GifImageSpanUtilsKt.tryCatch(new ALambdaS549S0200000_24(this, qModel, 95), AFLambdaS353S0000000_1.get$arr$(280));
        }
    }
}
