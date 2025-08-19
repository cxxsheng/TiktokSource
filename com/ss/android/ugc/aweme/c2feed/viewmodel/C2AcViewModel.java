package com.ss.android.ugc.aweme.c2feed.viewmodel;

import X.C0M1X;
import X.C565830M1a;
import X.C569230MEc;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class C2AcViewModel extends ViewModel {
    public static final /* synthetic */ int v = 0;
    public final MutableStateFlow<Aweme> a = StateFlowKt.MutableStateFlow(null);
    public final MutableStateFlow<Map<Integer, C0M1X>> b = StateFlowKt.MutableStateFlow(new LinkedHashMap());
    public final MutableStateFlow<Map<Integer, C565830M1a>> c = StateFlowKt.MutableStateFlow(new LinkedHashMap());
    public final QLiveData<String> d = new QLiveData<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(49));
    public final MutableStateFlow<Boolean> f = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final QLiveData<Boolean> g = new QLiveData<>();
    public final QLiveData<Bitmap> h = new QLiveData<>();
    public final QLiveData<ViewGroup.LayoutParams> i = new QLiveData<>();
    public final QLiveData<Float> j = new QLiveData<>();
    public final QLiveData<ConstraintLayout.LayoutParams> k = new QLiveData<>();
    public final QLiveData<Integer> l = new QLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<Boolean> f8790m = new QLiveData<>();
    public final QLiveData<Boolean> n = new QLiveData<>();
    public final QLiveData<C569230MEc> o = new QLiveData<>();
    public final MutableLiveData<String> p = new MutableLiveData<>();
    public final MutableLiveData<String> q = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, LeftSlideStatus>> r = new MutableLiveData<>();
    public final MutableLiveData<String> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f8791t;
    public volatile boolean u;
}
