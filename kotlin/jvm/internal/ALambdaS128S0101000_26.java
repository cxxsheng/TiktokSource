package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPO;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.history.SearchFrequentHistoryHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ALambdaS128S0101000_26 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS128S0101000_26 aLambdaS128S0101000_26, Object obj) {
        Object next;
        List originData = (List) obj;
        Intrinsics.checkNotNullParameter(originData, "originData");
        int size = originData.size();
        int i = aLambdaS128S0101000_26.i1;
        if (i <= 0) {
            i = size;
        }
        List listSubList = originData.subList(0, RangesKt___RangesKt.coerceIn(i, 0, size));
        SearchHistoryHelper.INSTANCE.getClass();
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listSubList);
        if (SearchLiveStatusTouchPrefetch.LIZ()) {
            Iterator it = originData.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Lazy lazy = SearchFrequentHistoryHelper.LIZ;
                    if (SearchFrequentHistoryHelper.LIZJ(((SearchHistoryPO) next).getWord())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SearchHistoryPO searchHistoryPO = (SearchHistoryPO) next;
            if (searchHistoryPO != null) {
                String word = searchHistoryPO.getWord();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listSubList) {
                    if (Intrinsics.areEqual(((SearchHistoryPO) obj2).getWord(), word)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList.add(searchHistoryPO);
                }
            }
        }
        try {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                SearchHistoryPO searchHistoryPO2 = (SearchHistoryPO) it2.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("word", searchHistoryPO2.getWord());
                jSONObject.put("type", searchHistoryPO2.getType());
                jSONObject.put("timeStamp", searchHistoryPO2.getTimestamp());
                jSONObject.put("deep_think", searchHistoryPO2.getDeepThink());
                if (SearchLiveStatusTouchPrefetch.LIZ()) {
                    Lazy lazy2 = SearchFrequentHistoryHelper.LIZ;
                    jSONObject.put("is_frequent_hist", SearchFrequentHistoryHelper.LIZJ(searchHistoryPO2.getWord()));
                }
                jSONArray.put(jSONObject);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mo.sea167", "convertHistoryData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ((TemplateData) aLambdaS128S0101000_26.l0).put("cross_device_history_data", jSONArray);
        ((TemplateData) aLambdaS128S0101000_26.l0).put("cross_device_history_data_size", Integer.valueOf(size));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS128S0101000_26 aLambdaS128S0101000_26, Object obj) {
        DetailPagePanelLifecycle value;
        String eventType;
        QArchLiveData<Boolean> qArchLiveData;
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ;
        QArchLiveData<Boolean> qArchLiveData2;
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2;
        QArchLiveData<Boolean> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        int height;
        QArchLiveData<Boolean> qArchLiveData5;
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3;
        QArchLiveData<Boolean> qArchLiveData6;
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ4;
        QArchLiveData<Boolean> qArchLiveData7;
        QArchLiveData<Boolean> qArchLiveData8;
        boolean z;
        Aweme aweme;
        List<String> list;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData9;
        Pair pair = (Pair) obj;
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ5 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ();
        String eventType2 = null;
        if (detailPagePanelViewModelLJJJJZ5 != null && (qArchLiveData9 = detailPagePanelViewModelLJJJJZ5.b) != null) {
            value = qArchLiveData9.getValue();
        } else {
            value = null;
        }
        if (value != DetailPagePanelLifecycle.HIDING) {
            DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
            DetailPagePanelParams detailPagePanelParams = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).q;
            if (detailPagePanelParams != null) {
                eventType = detailPagePanelParams.getEventType();
            } else {
                eventType = null;
            }
            if (DppAIPanelExp.LJFF(eventType)) {
                DetailPagePanelParams detailPagePanelParams2 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).q;
                if (detailPagePanelParams2 != null) {
                    eventType2 = detailPagePanelParams2.getEventType();
                }
                if (DppAIPanelExp.LIZJ(eventType2)) {
                    DetailPagePanelParams detailPagePanelParams3 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).q;
                    if (detailPagePanelParams3 != null && (aweme = detailPagePanelParams3.getAweme()) != null && (list = aweme.relatedSuggestWord) != null && !list.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).getQuery().LJIIJ(R.id.gg4).LJJIJLIJ(0);
                    } else {
                        ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).getQuery().LJIIJ(R.id.gg4).LJIIL();
                    }
                }
                int height2 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).getView().getHeight();
                DetailPagePanelLayout detailPagePanelLayout = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).x;
                if (detailPagePanelLayout != null) {
                    height = detailPagePanelLayout.getHeight();
                } else {
                    height = 0;
                }
                if (height - ((Number) pair.getFirst()).floatValue() < height2) {
                    ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJLIIIIJ(true, true);
                    DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ6 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ();
                    if ((detailPagePanelViewModelLJJJJZ6 == null || (qArchLiveData8 = detailPagePanelViewModelLJJJJZ6.j) == null || !Intrinsics.areEqual(qArchLiveData8.getValue(), Boolean.TRUE)) && (detailPagePanelViewModelLJJJJZ4 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ()) != null && (qArchLiveData7 = detailPagePanelViewModelLJJJJZ4.j) != null) {
                        qArchLiveData7.setValue(Boolean.TRUE);
                    }
                } else {
                    ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJLIIIIJ(false, true);
                    DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ7 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ();
                    if (detailPagePanelViewModelLJJJJZ7 != null && (qArchLiveData5 = detailPagePanelViewModelLJJJJZ7.j) != null && Intrinsics.areEqual(qArchLiveData5.getValue(), Boolean.TRUE) && (detailPagePanelViewModelLJJJJZ3 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ()) != null && (qArchLiveData6 = detailPagePanelViewModelLJJJJZ3.j) != null) {
                        qArchLiveData6.setValue(Boolean.FALSE);
                    }
                }
            } else if (((Number) pair.getFirst()).floatValue() >= aLambdaS128S0101000_26.i1) {
                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ8 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ();
                if ((detailPagePanelViewModelLJJJJZ8 == null || (qArchLiveData4 = detailPagePanelViewModelLJJJJZ8.j) == null || !Intrinsics.areEqual(qArchLiveData4.getValue(), Boolean.TRUE)) && (detailPagePanelViewModelLJJJJZ2 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ()) != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ2.j) != null) {
                    qArchLiveData3.setValue(Boolean.TRUE);
                }
            } else {
                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ9 = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ();
                if (detailPagePanelViewModelLJJJJZ9 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ9.j) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && (detailPagePanelViewModelLJJJJZ = ((DPPFollowTitleBarPresenter) aLambdaS128S0101000_26.l0).LJJJJZ()) != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ.j) != null) {
                    qArchLiveData2.setValue(Boolean.FALSE);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0101000_26(DPPFollowTitleBarPresenter dPPFollowTitleBarPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = dPPFollowTitleBarPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0101000_26(int i, TemplateData templateData, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = templateData;
    }
}
