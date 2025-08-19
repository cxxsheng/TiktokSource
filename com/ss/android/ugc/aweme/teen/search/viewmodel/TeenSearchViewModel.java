package com.ss.android.ugc.aweme.teen.search.viewmodel;

import X.C0BKD;
import X.C1298460jmj;
import X.C1311200k7H;
import X.C1972707hK;
import X.C870360XyR;
import X.InterfaceC21315518Na;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.api.TeenSearchApi;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchViewModel extends ViewModel implements InterfaceC21315518Na {
    public static final /* synthetic */ int n = 0;
    public boolean a;
    public String b;
    public String c;
    public final MutableLiveData<String> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<TeenSearchRequestParam> f;
    public final MutableLiveData g;
    public String h;
    public final MutableLiveData<List<C0BKD>> i;
    public final MutableLiveData j;
    public String k;
    public final MutableLiveData<C1311200k7H> l;

    /* renamed from: m, reason: collision with root package name */
    public String f13015m;

    public TeenSearchViewModel() {
        ComplianceServiceProvider.businessService().addTeenPersonalRecommendStatusListener(this);
        this.a = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        this.b = "general";
        this.c = "general";
        this.d = new MutableLiveData<>(this.c);
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(0);
        this.e = mutableLiveData;
        MutableLiveData<TeenSearchRequestParam> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        this.h = "";
        MutableLiveData<List<C0BKD>> mutableLiveData3 = new MutableLiveData<>();
        this.i = mutableLiveData3;
        this.j = mutableLiveData3;
        this.k = "";
        this.l = new MutableLiveData<>();
    }

    public final void Zk1() {
        C870360XyR.LIZ(C870360XyR.LIZIZ);
        StringBuffer stringBuffer = new StringBuffer();
        for (int size = C870360XyR.LIZJ.size() - 1; -1 < size; size--) {
            stringBuffer.append(C870360XyR.LIZJ.get(size));
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TeenSearchApi.LIZ().requestGuessWordWithItemIds(string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 590), NitaOptAB.OPEN_ALL), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(571), NitaOptAB.OPEN_ALL));
    }

    @Override // X.InterfaceC21315518Na
    public final void LJJLL(boolean z) {
        this.a = z;
    }

    public final void Yk1(int i) {
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("impr_id", this.k);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(this.k));
        eventMapBuilderNewBuilder.appendParam("words_num", i);
        eventMapBuilderNewBuilder.appendParam("words_source", "recom_search");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("trending_show", mapBuilder);
    }

    public final void bl1(String inputKeyWord) {
        Intrinsics.checkNotNullParameter(inputKeyWord, "inputKeyWord");
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("teen_mode_search_sug_word_enable", true);
        if (NetworkUtils.isNetworkAvailable(UiExtKt.LJI()) && this.a && booleanValue) {
            TeenSearchApi.LIZ().requestSearchSugWordList(inputKeyWord).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS153S1100000_28(this, inputKeyWord, 18), NitaOptAB.OPEN_ALL), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(572), NitaOptAB.OPEN_ALL));
        }
    }

    public final void al1(String enterMethod, String searchMethod, String keyword) {
        TeenSearchRequestParam teenSearchRequestParamCopy;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchMethod, "searchMethod");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        MutableLiveData<TeenSearchRequestParam> mutableLiveData = this.f;
        TeenSearchRequestParam value = mutableLiveData.getValue();
        if (value != null) {
            teenSearchRequestParamCopy = value.copy(enterMethod, searchMethod, keyword, value.groupId, value.authorId, this.h);
        } else {
            teenSearchRequestParamCopy = null;
        }
        mutableLiveData.setValue(teenSearchRequestParamCopy);
    }
}
