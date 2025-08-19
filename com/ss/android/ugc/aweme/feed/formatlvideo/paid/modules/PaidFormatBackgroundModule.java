package com.ss.android.ugc.aweme.feed.formatlvideo.paid.modules;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.PaidFormatFeedVideoViewHolder;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.MaskBackgroundPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidFormatPicturesPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatBackgroundPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class PaidFormatBackgroundModule extends QUIModule {
    public final DynamicVideoViewHolder a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PaidFormatBackgroundModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new PaidFormatPicturesPresenter());
        qGroupPresenter.add(R.id._08j_res_0x7f0ab0e7, new MaskBackgroundPresenter());
        qGroupPresenter.add(new FormatBackgroundPresenter(this.a.C));
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidFormatBackgroundModule(PaidFormatFeedVideoViewHolder videoHolder) {
        super(R.id.ig__res_0x7f0a3aaa);
        Intrinsics.checkNotNullParameter(videoHolder, "videoHolder");
        this.a = videoHolder;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(context, R.layout.__res_0x7f0d0950);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
