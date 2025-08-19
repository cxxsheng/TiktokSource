package com.ss.android.ugc.aweme.poi.viewmodel;

import X.C1907070zcM;
import X.C1909420zg9;
import android.util.SparseBooleanArray;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchSortBy;
import com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel;
import kotlin.jvm.internal.ALambdaS913S0100000_29;

/* loaded from: classes38.dex */
public final class PoiDetailViewModel extends ViewModel {
    public final PoiPureAwemeFeedModel a;
    public final MutableLiveData<Aweme> b;

    public PoiDetailViewModel() {
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
        PoiPureAwemeFeedModel poiPureAwemeFeedModel = new PoiPureAwemeFeedModel();
        PoiUgcSearchOption[] poiUgcSearchOptionArr = {new PoiUgcSearchOption(PoiUgcSearchOptionType.SORT_BY.getValue(), PoiUgcSearchSortBy.SERVER_DEFAULT.getValue(), 0, 0L)};
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        poiPureAwemeFeedModel.c = GsonProtectorUtils.toJson(gsonBuilder.create(), poiUgcSearchOptionArr);
        this.a = poiPureAwemeFeedModel;
        BaseListPresenter<PoiPureAwemeFeedModel> baseListPresenter = new BaseListPresenter<PoiPureAwemeFeedModel>() { // from class: X.13yF
            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                super.onSuccess();
            }

            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
            }
        };
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
        new SparseBooleanArray();
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
        this.b = new MutableLiveData<>();
        new MutableLiveData();
        new C1907070zcM();
        new C1909420zg9();
        baseListPresenter.bindModel(poiPureAwemeFeedModel);
        new ALambdaS913S0100000_29(this, 469);
    }
}
