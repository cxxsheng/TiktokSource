package com.ss.android.ugc.aweme.c2page.impl.search.vm;

import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.search.api.C2FeedSearchApi;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2CardSuggestWordsVM extends ViewModel {
    public static final HashMap<String, String> i;
    public static final HashMap<String, String> j;
    public static final HashMap<String, String> k;
    public Disposable d;
    public int f;
    public long g;
    public final NextLiveData<Aweme> a = new NextLiveData<>();
    public final Set<String> b = new LinkedHashSet();
    public final NextLiveData<Pair<Aweme, List<Word>>> c = new NextLiveData<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(144));
    public String h = "";

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    static {
        C2Scene c2Scene = C2Scene.HOMEPAGE_HUBBLE;
        i = MapsKt__MapsKt.hashMapOf(TuplesKt.to(c2Scene.getValue(), "aweme_search_front_page"));
        j = MapsKt__MapsKt.hashMapOf(TuplesKt.to(c2Scene.getValue(), "aweme_search_front_page"));
        k = MapsKt__MapsKt.hashMapOf(TuplesKt.to(c2Scene.getValue(), "90494"));
    }

    public final void Yk1(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
        C2FeedSearchApi.RealApi realApi = C2FeedSearchApi.LIZ;
        String aid = aweme.getAid();
        String str = i.get(eventType);
        String str2 = "aweme_search_front_page";
        if (str == null) {
            str = "aweme_search_front_page";
        }
        String str3 = j.get(eventType);
        if (str3 != null) {
            str2 = str3;
        }
        String str4 = k.get(eventType);
        if (str4 == null) {
            str4 = "90494";
        }
        Observable<R> map = C2FeedSearchApi.LIZ.sugWordsObservable(aid, str, str2, str4).map(new AFunctionS477S0100000_46(AFLambdaS380S0000000_22.get$arr$(144), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.d = RxExtKt.LIZ(map).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, aweme, 23), 24), new AConsumerS133S0100000_46((Function1) AFLambdaS356S0000000_4.get$arr$(193), 24));
    }
}
