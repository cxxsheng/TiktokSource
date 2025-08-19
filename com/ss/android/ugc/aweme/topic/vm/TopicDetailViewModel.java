package com.ss.android.ugc.aweme.topic.vm;

import X.C1329850kbM;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class TopicDetailViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public C1329850kbM d;
    public String f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(673));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(672));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(988));
    public final Map<String, String> e = new HashMap();

    public final NextLiveData<Challenge> Yk1() {
        return (NextLiveData) this.b.getValue();
    }

    public final NextLiveData<ChallengeDetailParam> Zk1() {
        return (NextLiveData) this.a.getValue();
    }

    public final NextLiveData<Boolean> al1() {
        return (NextLiveData) this.c.getValue();
    }
}
