package com.ss.android.ugc.aweme.shortvideo.payment.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class QualificationVerificationTitleModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "QualificationVerificationTitleModule";
    }

    public QualificationVerificationTitleModule() {
        super(R.id.zub);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new QFragmentPresenter(fragment) { // from class: X.0ViO
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                public final void onBind(QModel qModel) {
                    C0TGR c0tgr;
                    TextView textView;
                    String strLJFF;
                    if ((qModel instanceof C0TGR) && (c0tgr = (C0TGR) qModel) != null && (textView = (TextView) getQuery().find(R.id.title).viewNullable()) != null) {
                        if (C0G0D.LIZLLL(Boolean.valueOf(c0tgr.c))) {
                            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116669);
                        } else {
                            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116668);
                        }
                        textView.setText(strLJFF);
                    }
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2088, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
