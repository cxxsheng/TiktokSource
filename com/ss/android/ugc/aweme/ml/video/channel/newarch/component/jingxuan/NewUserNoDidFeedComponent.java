package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.jingxuan;

import X.C1B7R;
import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes42.dex */
public final class NewUserNoDidFeedComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(468));
    public final DataFilterManager c = new DataFilterManager("0", true);
    public final LinkedList<Aweme> d = new LinkedList<>();

    public final void LJJIIJZLJL() {
        String[] strArr = {"11", "22", "33", "44", "55", "66", "77", "88"};
        int i = 0;
        C1B7R[] c1b7rArr = {new C1B7R(1.3333334f), new C1B7R(0.75f), new C1B7R(0.75f), new C1B7R(1.3333334f), new C1B7R(0.75f), new C1B7R(0.75f), new C1B7R(0.75f), new C1B7R(0.75f)};
        do {
            LinkedList<Aweme> linkedList = this.d;
            Aweme aweme = new Aweme();
            aweme.setAid(strArr[i]);
            aweme.putOtherParams("C2_MODEL", c1b7rArr[i]);
            aweme.putOtherParams("NEED_FILTER", Boolean.FALSE);
            linkedList.add(aweme);
            i++;
        } while (i < 8);
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new NewUserNoDidFeedComponent$onViewCreated$1(this, null), 3, null);
    }
}
