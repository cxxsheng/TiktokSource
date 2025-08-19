package com.ss.android.ugc.aweme.longvideo.modules.vertical.below;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedVerticalDetailPresenter;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LongVideoFeedVerticalDetailModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongVideoFeedVerticalDetailModule";
    }

    public LongVideoFeedVerticalDetailModule() {
        super(R.id.p_b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new LongVideoFeedVerticalDetailPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        NoticeSessionUtilsKt.runOnMain(duxTextView, new ALambdaS526S0200000_1(duxTextView, context, 40));
        return duxTextView;
    }
}
