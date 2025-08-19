package com.ss.android.ugc.aweme.lvideo.theater.banner.common;

import X.C19405010pB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class BannerDescModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BannerDescModule";
    }

    public BannerDescModule() {
        super(R.id.p_q_res_0x7f0a6c26);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.09Jm
            public InterfaceC2394209Jp a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                if (!(qModel instanceof InterfaceC2394209Jp)) {
                    return;
                }
                InterfaceC2394209Jp interfaceC2394209Jp = (InterfaceC2394209Jp) qModel;
                this.a = interfaceC2394209Jp;
                BlockItem blockItem = interfaceC2394209Jp.getBlockItem();
                C23613096y.LIZIZ((TextView) getQuery().find(R.id.p_v_res_0x7f0a6c2b).viewNullable(), blockItem.getAlbumInfo(), 0.0f, false, 12);
                T(getQuery().find(R.id.p_x_res_0x7f0a6c2d), blockItem.getTitle());
                T(getQuery().find(R.id.p_w_res_0x7f0a6c2c), blockItem.getSubTitle());
            }

            public final Query T(Query query, CharSequence charSequence) {
                if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                    query.visible();
                    query.text(charSequence);
                } else {
                    query.gone();
                }
                return getQuery();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(C19405010pB.LIZIZ(context)), R.layout.__res_0x7f0d237a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
