package com.ss.android.ugc.aweme.feed.formatlvideo.paid.modules;

import X.C1348700l5l;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidTryoutEndPresenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TryoutEndPageModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TryoutEndPageModule";
    }

    public TryoutEndPageModule() {
        super(R.id.s0p);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new PaidTryoutEndPresenter());
        qGroupPresenter.add(R.id._3hj_res_0x7f0abf87, new C1348700l5l() { // from class: X.08rz
            @Override // X.C1348700l5l
            public final void LJJIL(View view, final VideoItemParams videoItemParams) {
                MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.TryoutEndDescPresenter$onAsyncBind$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        AlbumInfoStruct albumInfoStruct;
                        int i;
                        int i2;
                        Aweme aweme;
                        LVideoBriefStruct lVideoBriefStruct;
                        VideoItemParams videoItemParams2 = videoItemParams;
                        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
                            albumInfoStruct = lVideoBriefStruct.albumInfo;
                        } else {
                            albumInfoStruct = null;
                        }
                        if (albumInfoStruct != null) {
                            i = albumInfoStruct.seqsCount;
                        } else {
                            i = 0;
                        }
                        if (i > 1) {
                            i2 = R.string.__res_0x7f111b76;
                        } else {
                            i2 = R.string.__res_0x7f111b77;
                        }
                        SpannableString spannableString = new SpannableString(getQContext().context().getString(i2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, 4, 18);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(-1275068417), 5, spannableString.length(), 18);
                        getQuery().LJJIII(spannableString);
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PaidCardModule());
        arrayList.add(new TryoutEndPaidEntranceBtnModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d0954);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
