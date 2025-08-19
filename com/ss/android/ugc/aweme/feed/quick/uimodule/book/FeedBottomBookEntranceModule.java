package com.ss.android.ugc.aweme.feed.quick.uimodule.book;

import X.C16DV;
import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.BookBarStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class FeedBottomBookEntranceModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomBookEntranceModule";
    }

    public FeedBottomBookEntranceModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0l71
            public QModel s;

            /* renamed from: t, reason: collision with root package name */
            public C1700060uET f3256t;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final String LJJJJLI() {
                return BottomBarName.BOOK_BAR.getNameValue();
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                QLiveData<String> qLiveData;
                C1700060uET c1700060uET = this.f3256t;
                if (c1700060uET != null && (qLiveData = c1700060uET.a) != null) {
                    qLiveData.postValue(BottomBarName.BOOK_BAR.getNameValue());
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJLIIIJ() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_click", LJJLIIIJLJLI(), "com.ss.android.ugc.aweme.feed.quick.uimodule.book.FeedBottomBookEntrancePresenter", "com.ss.android.ugc.aweme.feed.quick.uimodule.book.FeedBottomBookEntrancePresenter", "reportBottomBarClickEvent", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJLIIIJILLIZJL() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_show", LJJLIIIJLJLI(), "com.ss.android.ugc.aweme.feed.quick.uimodule.book.FeedBottomBookEntrancePresenter", "com.ss.android.ugc.aweme.feed.quick.uimodule.book.FeedBottomBookEntrancePresenter", "reportBottomBarShowEvent", "()V", "0");
            }

            public final Map<String, String> LJJLIIIJLJLI() {
                String aid;
                Long l;
                String str;
                BookBarStruct bookBarStruct;
                BookBarStruct bookBarStruct2;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String str2 = null;
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    l = awemeLJJIJLIJ2.authorUserId;
                } else {
                    l = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", l);
                eventMapBuilderNewBuilder.appendParam("bar_name", "book");
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (bookBarStruct2 = awemeLJJIJLIJ3.bookBar) != null) {
                    str = bookBarStruct2.bookTitle;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("bar_title", str);
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (bookBarStruct = awemeLJJIJLIJ4.bookBar) != null) {
                    str2 = bookBarStruct.bookId;
                }
                eventMapBuilderNewBuilder.appendParam("book_id", str2);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                return mapBuilder;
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
                this.f3256t = c1700060uET;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJLIIIIJ(View view) {
                BookBarStruct bookBarStruct;
                String str;
                Context context;
                if (!NetworkUtils.isNetworkAvailable(getQContext().context())) {
                    DmtToast.makeNeutralToast(getQContext().context(), R.string.network_unavailable).show();
                    return;
                }
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                Aweme aweme = null;
                if (awemeLJJIJLIJ != null && (bookBarStruct = awemeLJJIJLIJ.bookBar) != null && (str = bookBarStruct.schema) != null && !StringsKt__StringsKt.isBlank(str) && StringsKt__StringsJVMKt.startsWith(str, "aweme://book/video_detail", false)) {
                    C1031890cqm c1031890cqm = C1031890cqm.LIZIZ;
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    VideoItemParams videoItemParams = (VideoItemParams) this.s;
                    if (videoItemParams != null) {
                        aweme = videoItemParams.getAweme();
                    }
                    c1031890cqm.openBookDetailVideo(context, aweme, str, LJJIZ().getEventType());
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                BookBarStruct bookBarStruct;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                this.s = qModel;
                getQuery().LJIIJ(R.id.kj8).LJIILL(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f081355));
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String str = null;
                if (awemeLJJIJLIJ != null && (bookBarStruct = awemeLJJIJLIJ.bookBar) != null) {
                    str = bookBarStruct.bookTitle;
                }
                asyncQueryLJIIJ.LJJIII(str);
                getQuery().LJIIJ(R.id.z0k).LJIILL(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0815f2));
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return BottomBarName.BOOK_BAR.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV.LIZ.getClass();
        BookBarStruct bookBarStruct = aweme.bookBar;
        if (bookBarStruct != null && StringUtilsKt.isNonNullOrEmpty(bookBarStruct.schema) && StringUtilsKt.isNonNullOrEmpty(bookBarStruct.bookTitle)) {
            return 0;
        }
        return 8;
    }
}
