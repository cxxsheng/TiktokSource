package com.ss.android.ugc.aweme.mix.refactor.inner.module;

import X.C1693260u3V;
import X.C1699130uCy;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationRightBottomIAATaskModule extends DetailFeedQUIModule<CompilationPageParam> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CompilationRightBottomIAATaskModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new CompilationRightBottomIAATaskPresenter(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationRightBottomIAATaskModule(IDetailFeedContext detailFeedContext) {
        super(R.id.v_q_res_0x7f0a9197, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        DetailAwemeQModel detailAwemeQModel;
        Aweme aweme;
        MixStruct mixInfo;
        Aweme aweme2;
        MixStruct mixInfo2;
        String uid;
        User author;
        if (qModel != null && C1693260u3V.LIZIZ.LJIJJLI() && (qModel instanceof DetailAwemeQModel) && (aweme = (detailAwemeQModel = (DetailAwemeQModel) qModel).getAweme()) != null && (mixInfo = aweme.getMixInfo()) != null && C1699130uCy.LJIJ(mixInfo) && (aweme2 = detailAwemeQModel.getAweme()) != null && (mixInfo2 = aweme2.getMixInfo()) != null && mixInfo2.isIaa == 1) {
            Aweme aweme3 = detailAwemeQModel.getAweme();
            if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0a0b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
