package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.center;

import X.C094N;
import X.C2297808sf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeNextIconModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeNextIconModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeNextIconModule() {
        super(R.id.n73, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C094N(fragment) { // from class: X.094K
            public final int v;

            @Override // X.C094N
            public final int LLLILZJ() {
                return this.v;
            }

            @Override // X.C094N
            public final boolean LLLIILIL() {
                Aweme aweme;
                LandscapeFeedItem landscapeFeedItem = this.l;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                if (C1694890u68.LJFF(aweme) < C1694890u68.LJI(aweme)) {
                    return true;
                }
                return false;
            }

            @Override // X.C094N
            public final void LLLIL() {
                if (LLJZ().hasNext()) {
                    LLJZ().E4 = 5;
                    LLJZ().Cl1(LLJZ().z4 + 1, Boolean.FALSE);
                    return;
                }
                QListDataSource qListDataSource = LLJZ().jl1().LIZJ;
                if (qListDataSource != null && qListDataSource.hasMore()) {
                    LLLIZZ();
                } else {
                    LLLJ("暂时没有更多视频了");
                }
            }

            @Override // X.C094N
            public final void LLLILZ() {
                LandscapeFeedItem landscapeFeedItemBl1 = LLL().bl1(this.l);
                if (landscapeFeedItemBl1 != null) {
                    LLJZ().E4 = 2;
                    LLJZ().Ql1(landscapeFeedItemBl1);
                } else if (LLL().cl1(this.l, true)) {
                    LLLIZZ();
                } else {
                    LLLJ("暂时没有更多视频了");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.v = 2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setImageResource(R.drawable.__res_0x7f084431);
        int i = C2297808sf.LJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new ViewGroup.LayoutParams(i, i));
        int i2 = C2297808sf.LJII;
        duxImageView.setPadding(i2, i2, i2, i2);
        return duxImageView;
    }
}
