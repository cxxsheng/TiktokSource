package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.AbsSplitMixBottomPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SplitMixBottomModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SplitMixBottomModule";
    }

    public SplitMixBottomModule() {
        super(R.id.yt6, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new AbsSplitMixBottomPresenter(fragment) { // from class: X.0tyS
            @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.AbsSplitMixBottomPresenter
            public final void Z() {
                super.Z();
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.AbsSplitMixBottomPresenter
            public final void a0() {
                this.g = getQuery().find(R.id.rdf).viewNullable();
                this.h = getQuery().find(R.id.rdc).viewNullable();
                this.f = (TextView) getQuery().find(R.id.rff).viewNullable();
                super.a0();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.AbsSplitMixBottomPresenter
            public final void Y(MixStruct mixInfo) {
                Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
                super.Y(mixInfo);
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.AbsSplitMixBottomPresenter
            public final void X(boolean z) {
                MaterialButton materialButton;
                View view = this.h;
                if ((view instanceof DuxButton) && (materialButton = (MaterialButton) view) != null) {
                    if (z) {
                        materialButton.setText("已收藏");
                        materialButton.setIconTintResource(R.color.Secondary);
                        materialButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.Secondary));
                    } else {
                        materialButton.setText("收藏合集");
                        materialButton.setIconTintResource(R.color.__res_0x7f060095);
                        materialButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f060095));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2335, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
