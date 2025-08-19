package com.ss.android.ugc.aweme.search.visualsearch.container.quick.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.visualsearch.container.quick.presenter.VisualMaskPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VisualCardMaskModule extends QUIModule {
    public final List<QUIModule> a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualCardMaskModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new VisualMaskPresenter());
        qGroupPresenter.add(new SearchCardPressPresenter() { // from class: X.0XuA
            @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
            public final String e0() {
                return "from_search_module_detail";
            }

            @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
            public final String getEnterFrom() {
                ItemMobParam itemMobParamLIZJ;
                String str;
                SearchCardStaggerModel searchCardStaggerModel = this.i;
                if (searchCardStaggerModel == null || (itemMobParamLIZJ = searchCardStaggerModel.LIZJ()) == null || (str = itemMobParamLIZJ.LJII) == null) {
                    return "";
                }
                return str;
            }
        });
        return qGroupPresenter;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public VisualCardMaskModule(Integer num) {
        super(R.id.c4g);
        ArrayList arrayList = new ArrayList();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (num != null) {
                if (num.intValue() == 1) {
                    arrayList.add(new VisualCardAlbumTagModule());
                } else if (num.intValue() == 2) {
                    arrayList.add(new VisualCardPictureTagModule());
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.a = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d30c9, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
