package com.ss.android.ugc.aweme.feed.alien_card.template;

import X.C0G0B;
import X.C1676710tco;
import X.InterfaceC1034670cvG;
import Y.AConsumerS120S0100000_33;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS149S1100000_24;
import kotlin.jvm.internal.ALambdaS75S1000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AlienCardTemplateViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(225));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(228));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(226));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(227));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(230));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(334));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(229));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AlienCardTemplateModel alienCardTemplateModel = (AlienCardTemplateModel) this.g.getValue();
        Disposable disposable = alienCardTemplateModel.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = alienCardTemplateModel.LIZIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void Zk1(String enterFrom, String businessId, Map<String, ? extends Object> map, InterfaceC1034670cvG interfaceC1034670cvG, String clientExtra) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(clientExtra, "clientExtra");
        AlienCardTemplateModel alienCardTemplateModel = (AlienCardTemplateModel) this.g.getValue();
        alienCardTemplateModel.getClass();
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(AlienCardTemplateModel.LIZJ.getValue()).second;
        AlienCardApi.LIZ.getClass();
        AlienCardApi alienCardApiLIZ = C1676710tco.LIZ();
        Intrinsics.checkNotNull(str);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        String json = GsonUtil.toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        alienCardTemplateModel.LIZ = C0G0B.LIZ(alienCardApiLIZ.fetchFeedCard(str, enterFrom, businessId, json, clientExtra)).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS149S1100000_24(businessId, interfaceC1034670cvG, 4), 35), new AConsumerS120S0100000_33((Function1) new ALambdaS149S1100000_24(businessId, interfaceC1034670cvG, 5), 35), new Action() { // from class: X.0tcr
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(101), 35));
    }

    public final void Yk1(String str, String str2, String str3, String str4, String str5, String str6) {
        AlienCardTemplateModel alienCardTemplateModel = (AlienCardTemplateModel) this.g.getValue();
        alienCardTemplateModel.getClass();
        AlienCardApi.LIZ.getClass();
        alienCardTemplateModel.LIZIZ = C0G0B.LIZ(C1676710tco.LIZ().commitDislikeCard(str2, str3, str4, str5, str6, str)).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(99), 35), new AConsumerS120S0100000_33((Function1) new ALambdaS75S1000000_24(str3, 6), 35), new Action() { // from class: X.0tcq
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(100), 35));
    }
}
