package com.ss.android.ugc.aweme.base.module.player.widget.tag.module;

import X.C21629519e6;
import X.C870700Xyz;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.ugc.aweme.DcmInfo;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoPlayletTagModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoPlayletTagModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoPlayletTagModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_PLAYLET_SEARCH.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        qGroupPresenterExt.add(new SearchBasePresenter() { // from class: X.0Xnp
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Z() {
                String dcm;
                String str;
                Aweme aweme;
                String aid;
                ItemMobParam itemMobParamLIZJ;
                Aweme aweme2;
                DcmInfo dcmInfo;
                Aweme aweme3;
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams != null && (aweme3 = searchCardParams.f8617m) != null && aweme3.isBrief) {
                    return;
                }
                final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("btm", "a1128.b9768.c58056.d427597");
                SearchCardParams searchCardParams2 = this.h;
                String str2 = "";
                if (searchCardParams2 == null || (aweme2 = searchCardParams2.f8617m) == null || (dcmInfo = aweme2.getDcmInfo()) == null || (dcm = dcmInfo.getDcm()) == null) {
                    dcm = "";
                }
                eventMapBuilderNewBuilder.appendParam("dcm", dcm);
                eventMapBuilderNewBuilder.appendParam("icon_type", "playlet");
                SearchCardParams searchCardParams3 = this.h;
                if (searchCardParams3 == null || (itemMobParamLIZJ = searchCardParams3.LIZJ()) == null || (str = itemMobParamLIZJ.LJIIL) == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("search_id", str);
                SearchCardParams searchCardParams4 = this.h;
                if (searchCardParams4 != null && (aweme = searchCardParams4.f8617m) != null && (aid = aweme.getAid()) != null) {
                    str2 = aid;
                }
                eventMapBuilderNewBuilder.appendParam("search_result_id", str2);
                Task.call(new Callable() { // from class: X.01cF
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter.SearchVideoPlayletTagPresenter", "com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter.SearchVideoPlayletTagPresenter$mobPlayletTagShow$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getBackgroundExecutor());
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Drawable drawable = ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f082c33);
                if (drawable != null) {
                    DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f0601b1));
                } else {
                    drawable = null;
                }
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nhf)).setImageDrawable(drawable);
                if (SearchBottomBarStyleAB.LIZLLL() || SearchBottomBarStyleAB.LJ()) {
                    model.T = "playlet";
                }
            }
        });
        return qGroupPresenterExt;
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        Aweme aweme;
        SearchCardParams searchCardParams;
        boolean z = qModel instanceof SearchCardParams;
        SearchCardParams searchCardParams2 = null;
        if (z) {
            SearchCardParams searchCardParams3 = (SearchCardParams) qModel;
            if (searchCardParams3 != null) {
                searchCardParams3.T = null;
            }
            if (z) {
                searchCardParams2 = (SearchCardParams) qModel;
            }
        }
        if (searchCardParams2 == null || (aweme = searchCardParams2.f8617m) == null || ((z && (searchCardParams = (SearchCardParams) qModel) != null && searchCardParams.LIZIZ()) || C21629519e6.LJJJIL(aweme) || C21629519e6.LJJLIIIJLLLLLLLZ(aweme))) {
            return 8;
        }
        String eventType = ((SearchCardParams) qModel).getEventType();
        if (eventType == null) {
            eventType = "";
        }
        if (C870700Xyz.LJIIL(aweme, eventType)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchVideoPlayletBarModule entryVisibility: visible， desc: ");
            sb.append(aweme.getDesc());
            Log.i("search_video_bottom_bar", StringBuilderCache.release(sb));
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchVideoPlayletBarModule entryVisibility: GONE， desc: ");
        sb2.append(aweme.getDesc());
        Log.i("search_video_bottom_bar", StringBuilderCache.release(sb2));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f36);
    }
}
