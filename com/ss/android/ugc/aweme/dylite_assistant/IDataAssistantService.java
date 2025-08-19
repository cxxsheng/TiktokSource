package com.ss.android.ugc.aweme.dylite_assistant;

import X.C1136690fZo;
import X.C964640b6J;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface IDataAssistantService {
    boolean containsTriggerGuideType(String str);

    Disposable doRequest(Function1<? super C1136690fZo, Unit> function1, Function1<? super String, Unit> function12, String str);

    BehaviorSubject<C964640b6J> getCurrentLuckyBagGuideBehavior();

    C964640b6J getCurrentLuckyBagGuideTime();

    void notifyLuckyBagGuideTime(C964640b6J c964640b6J);

    void notifyResponse(C1136690fZo c1136690fZo);

    void notifyShowGuideConf(CoinPendantConf coinPendantConf);

    void updateTriggerGuideTypes(List<String> list);
}
