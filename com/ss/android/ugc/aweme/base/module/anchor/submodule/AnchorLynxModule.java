package com.ss.android.ugc.aweme.base.module.anchor.submodule;

import X.C0Y1T;
import X.C0Y5K;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.GsonKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchLynxViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AnchorLynxModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AnchorLynxModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.ANCHOR_SUB_MODULE;
    }

    public AnchorLynxModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Xic
            public SearchLynxViewHolder i;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Z() {
                SearchLynxViewHolder searchLynxViewHolder = this.i;
                if (searchLynxViewHolder != null) {
                    searchLynxViewHolder.onViewAttachedToWindow();
                }
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void a0() {
                SearchLynxViewHolder searchLynxViewHolder = this.i;
                if (searchLynxViewHolder != null) {
                    searchLynxViewHolder.onViewDetachedFromWindow();
                }
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                SearchExtraStruct searchExtraStruct;
                SearchAnchorStruct searchAnchorStruct;
                int iIntValue;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(model, "model");
                Aweme aweme = model.f8617m;
                if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) != null) {
                    if (this.i == null) {
                        View view = getView();
                        SearchLynxViewHolder searchLynxViewHolderLIZ = null;
                        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                            searchLynxViewHolderLIZ = C860070Xhq.LIZ(viewGroup);
                        }
                        this.i = searchLynxViewHolderLIZ;
                    }
                    SearchLynxViewHolder searchLynxViewHolder = this.i;
                    if (searchLynxViewHolder == null) {
                        return;
                    }
                    searchLynxViewHolder.b = new C0YT9() { // from class: X.0Xib
                        @Override // X.C0YT9
                        public final void LIZIZ(int i) {
                        }

                        @Override // X.C0YT9
                        public final void LIZ() {
                            QLiveData<Boolean> qLiveData;
                            C868440XvL c868440XvLLIZ = C860570Xie.LIZ(getQContext().getUiManager());
                            if (c868440XvLLIZ != null && (qLiveData = c868440XvLLIZ.a) != null) {
                                qLiveData.postValue(Boolean.FALSE);
                            }
                        }

                        @Override // X.C0YT9
                        public final void onLoadSuccess() {
                            QLiveData<Boolean> qLiveData;
                            C868440XvL c868440XvLLIZ = C860570Xie.LIZ(getQContext().getUiManager());
                            if (c868440XvLLIZ != null && (qLiveData = c868440XvLLIZ.a) != null) {
                                qLiveData.postValue(Boolean.TRUE);
                            }
                        }
                    };
                    String schema = searchAnchorStruct.getSchema();
                    if (schema == null) {
                        schema = "";
                    }
                    String rawData = searchAnchorStruct.getRawData();
                    if (rawData == null) {
                        rawData = "";
                    }
                    SearchResultParam searchResultParamLJ = model.LJ();
                    int displayPosition = model.a.getDisplayPosition();
                    Integer num = model.i;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    searchLynxViewHolder.LIZ(new C894790Ywk(schema, rawData, searchResultParamLJ, displayPosition, aweme, iIntValue, 0, 0L, null, null, 1984));
                }
            }
        };
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.LYNX_ANCHOR.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        String schema;
        SearchAnchorStruct searchAnchorStruct;
        SearchAnchorStruct searchAnchorStruct2;
        String rawData = null;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getSearchAnchorStruct() != null) {
            DefaultPathUtils defaultPathUtils = DefaultPathUtils.INSTANCE;
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 != null && (searchAnchorStruct2 = searchExtraStruct2.getSearchAnchorStruct()) != null) {
                schema = searchAnchorStruct2.getSchema();
            } else {
                schema = null;
            }
            if (defaultPathUtils.isNotNullOrEmpty(schema)) {
                SearchExtraStruct searchExtraStruct3 = aweme.getSearchExtraStruct();
                if (searchExtraStruct3 != null && (searchAnchorStruct = searchExtraStruct3.getSearchAnchorStruct()) != null) {
                    rawData = searchAnchorStruct.getRawData();
                }
                if (defaultPathUtils.isNotNullOrEmpty(rawData) && !C0Y1T.LJFF(aweme)) {
                    return 0;
                }
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30e5);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        if (GsonKt.INSTANCE.isFieldDirty(dirtyFields, data.getSearchExtraStruct(), AFLambdaS360S0000000_8.get$arr$(155))) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }
}
