package com.bytedance.ies.ugc.aweme.book.book.comment.uimodule;

import X.C10E8;
import X.C10EA;
import X.C10EI;
import X.C19254110Ee;
import X.C19255210Ep;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommentStarUiModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentStarUiModule";
    }

    public CommentStarUiModule() {
        super(R.id.b2z);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new BaseCommentPresenter() { // from class: X.10Eg
            @Override // X.C10FX
            public final void W() {
            }
        });
        qGroupPresenter.add(new C19255210Ep());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C10EI c10ei;
        if (qModel instanceof C19254110Ee) {
            C10EA c10ea = ((C19254110Ee) qModel).b;
            if (c10ea != null) {
                c10ei = c10ea.LIZLLL;
            } else {
                c10ei = null;
            }
            if (c10ei instanceof C10E8) {
                return 8;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2154, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
