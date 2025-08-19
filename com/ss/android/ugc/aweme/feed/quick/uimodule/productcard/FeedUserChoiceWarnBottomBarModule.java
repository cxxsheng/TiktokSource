package com.ss.android.ugc.aweme.feed.quick.uimodule.productcard;

import X.C21577819Px;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.ItemWarnNotificationStruct;
import java.net.URLEncoder;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedUserChoiceWarnBottomBarModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedUserChoiceWarnBottomBarModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    public FeedUserChoiceWarnBottomBarModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.USER_CHOICE_WARN.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJJIL;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new FeedBottomBasePresenter() { // from class: X.19Nl
            public C1700060uET s;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final String LJJJJLI() {
                return BottomBarName.USER_CHOICE_WARN.getNameValue();
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                QLiveData<String> qLiveData;
                C1700060uET c1700060uET = this.s;
                if (c1700060uET != null && (qLiveData = c1700060uET.a) != null) {
                    qLiveData.postValue(LJJJJLI());
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJI(Fragment fragment) {
                C1700060uET c1700060uET;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    c1700060uET = (C1700060uET) ViewModelProviders.of(activity).get(C1700060uET.class);
                } else {
                    c1700060uET = null;
                }
                this.s = c1700060uET;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJLIIIIJ(View view) {
                ItemWarnNotificationStruct itemWarnNotificationStruct;
                Context context;
                Aweme aweme = LJJIZ().getAweme();
                if (aweme != null && (itemWarnNotificationStruct = aweme.itemWarnNotification) != null) {
                    String strEncode = URLEncoder.encode(new UrlBuilder(itemWarnNotificationStruct.url).build());
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://webview/?url=");
                    sb.append(strEncode);
                    SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                ItemWarnNotificationStruct itemWarnNotificationStruct;
                Intrinsics.checkNotNullParameter(view, "view");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (itemWarnNotificationStruct = awemeLJJIJLIJ.itemWarnNotification) != null) {
                    super.LJJJIL(view, qModel);
                    getQuery().LJJ(new ALambdaS875S0100000_44(view, 347));
                    getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
                    getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(0);
                    getQuery().LJIIJ(R.id.kk0).LJJIII(itemWarnNotificationStruct.content);
                }
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        ItemWarnNotificationStruct itemWarnNotificationStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null && TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId()) && (itemWarnNotificationStruct = aweme.itemWarnNotification) != null && itemWarnNotificationStruct.show) {
            return 0;
        }
        return 8;
    }
}
