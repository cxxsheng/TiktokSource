package com.ss.android.ugc.aweme.aggregation.vm;

import X.C1225960htn;
import X.C1318760kJT;
import X.C1348690l5k;
import X.C1655090t3w;
import X.C1655110t3y;
import X.C1655780t53;
import X.C1656760t6d;
import X.C1657850t8O;
import X.C1658250t92;
import X.C1658550t9W;
import X.C1658560t9X;
import X.C1658590t9a;
import X.C21629519e6;
import X.C399550Feo;
import X.C813902zu;
import X.C964780b6X;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658600t9b;
import Y.ACallableS122S0200000_27;
import Y.ACallableS1S1101000_27;
import Y.ACallableS7S2100000_27;
import Y.AFunctionS461S0100000_28;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentBugfixSwitchSettings;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.slides.SlidesPhotosLoader;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes28.dex */
public final class StoryFeedViewModel extends C1318760kJT implements InterfaceC1657860t8P {
    public static boolean R;
    public final MutableLiveData<C1655110t3y> A;
    public final NextLiveData<Pair<Aweme, Integer>> B;
    public Function2<? super Aweme, ? super Integer, Boolean> C;
    public final MutableLiveData<C813902zu> D;
    public final MutableLiveData<C1655090t3w> E;
    public final MutableLiveData<Pair<String, Boolean>> F;
    public final MutableLiveData<Integer> G;
    public final MutableLiveData<Integer> H;
    public final MutableLiveData<Triple<String, Integer, Float>> I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Pair<Integer, Float>> f8539J;
    public final MutableLiveData<Pair<String, Boolean>> K;
    public final MutableLiveData<Pair<String, Boolean>> L;
    public final MutableLiveData<Pair<String, Integer>> M;
    public C1656760t6d N;

    /* renamed from: O, reason: collision with root package name */
    public final HashMap<String, HashMap<String, String>> f8540O;
    public boolean P;
    public final MutableLiveData<Triple<String, Integer, List<Aweme>>> Q;
    public final String i;
    public final HashMap<String, StoryFeedRepository> j;
    public final HashMap<String, Integer> k;
    public final HashMap<String, HashMap<String, Aweme>> l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, Aweme> f8541m;
    public final Set<String> n;
    public final HashMap<String, Set<String>> o;
    public final HashMap<String, InterfaceC1658600t9b> p;
    public final HashMap<String, Integer> q;
    public final CompositeDisposable r;
    public final HashMap<String, Long> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, Integer> f8542t;
    public boolean u;
    public final Set<Aweme> v;
    public final QLiveData<C1348690l5k> w;
    public final MutableLiveData<Boolean> x;
    public final HashSet<String> y;
    public final MutableLiveData<Boolean> z;

    @Override // X.InterfaceC1657860t8P
    public final void Fr0() {
    }

    @Override // X.InterfaceC1657860t8P
    public final void VZ0() {
    }

    @Override // X.InterfaceC1657860t8P
    public final Aweme YO0(Function1 function1) {
        return null;
    }

    @Override // X.InterfaceC1657860t8P
    public final void s81() {
        this.P = false;
    }

    @Override // X.InterfaceC1657860t8P
    public final C1656760t6d AW0() {
        return this.N;
    }

    @Override // X.InterfaceC1657860t8P
    public final boolean wL() {
        return this.P;
    }

    @Override // X.InterfaceC1657860t8P
    public final Boolean tY() {
        return this.z.getValue();
    }

    @Override // X.InterfaceC1657860t8P
    public final int Yb1() {
        Integer value = this.G.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // X.C1318760kJT, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.u = true;
        LJLLILLLL();
        this.f8541m.clear();
        this.f8540O.clear();
        this.r.dispose();
    }

    @Override // X.InterfaceC1657860t8P
    public final Pair<Integer, Float> rU() {
        Pair<Integer, Float> value = this.f8539J.getValue();
        if (value == null) {
            return new Pair<>(0, Float.valueOf(0.0f));
        }
        return value;
    }

    @Override // X.InterfaceC1657860t8P
    public final int xw() {
        Integer value = this.H.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1657860t8P
    public final void LJLLILLLL() {
        StoryFeedRepository storyFeedRepository;
        for (String str : this.j.keySet()) {
            if (!TextUtils.isEmpty(str) && this.j.get(str) != null && (storyFeedRepository = this.j.get(str)) != null) {
                storyFeedRepository.onClear();
            }
        }
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.n.clear();
        this.v.clear();
        this.y.clear();
    }

    @Override // X.InterfaceC1657860t8P
    public final void C01(C1656760t6d c1656760t6d) {
        this.N = c1656760t6d;
    }

    @Override // X.InterfaceC1657860t8P
    public final void Dv0(C1655110t3y params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.A.setValue(params);
    }

    @Override // X.InterfaceC1657860t8P
    public final void Gt0(boolean z) {
        this.x.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC1657860t8P
    public final void MW(C813902zu params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.D.setValue(params);
    }

    @Override // X.InterfaceC1657860t8P
    public final void P21(C1348690l5k param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.w.setValue(param);
    }

    @Override // X.InterfaceC1657860t8P
    public final void UJ0(boolean z) {
        this.z.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC1657860t8P
    public final void e41(Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.G.removeObserver(observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void xt(int i) {
        this.H.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1657860t8P
    public final void y71(String str) {
        InterfaceC1658600t9b interfaceC1658600t9b;
        if (str != null && (interfaceC1658600t9b = this.p.get(str)) != null) {
            interfaceC1658600t9b.LIZJ();
        }
    }

    @Override // X.InterfaceC1657860t8P
    public final int QY(String str) {
        StoryFeedRepository storyFeedRepository = this.j.get(str);
        if (storyFeedRepository != null) {
            return storyFeedRepository.getTotalCount();
        }
        return 0;
    }

    @Override // X.InterfaceC1657860t8P
    public final int Vq(Aweme aweme) {
        Integer num;
        if (aweme == null || (num = this.k.get(aweme.getAid())) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.InterfaceC1657860t8P
    public final Aweme Y01(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f8541m.get(str);
    }

    @Override // X.InterfaceC1657860t8P
    public final C1658560t9X aC(Aweme aweme) {
        ALambdaS82S0201000_33 aLambdaS82S0201000_33 = new ALambdaS82S0201000_33(o90(aweme), this, aweme, 1);
        C1658590t9a c1658590t9a = new C1658590t9a();
        aLambdaS82S0201000_33.invoke(c1658590t9a);
        return new C1658560t9X(c1658590t9a.LIZ, c1658590t9a.LIZIZ, c1658590t9a.LIZJ);
    }

    public final void el1(String str) {
        int iIntValue;
        if (str != null) {
            Integer num = this.f8542t.get(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.f8542t.put(str, Integer.valueOf(iIntValue + 1));
        }
    }

    @Override // X.InterfaceC1657860t8P
    public final int o90(Aweme aweme) {
        StoryFeedRepository storyFeedRepository;
        if (aweme == null || (storyFeedRepository = this.j.get(aweme.getAid())) == null) {
            return 0;
        }
        return storyFeedRepository.getTotalCount();
    }

    @Override // X.InterfaceC1657860t8P
    public final int FS(Aweme aweme) {
        if (aweme == null) {
            return 0;
        }
        if (TextUtils.isEmpty(aweme.getAid())) {
            StoryGroupStruct storyGroup = aweme.getStoryGroup();
            if (storyGroup == null) {
                return 0;
            }
            return storyGroup.getTotal();
        }
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository != null) {
            return storyFeedRepository.LJ();
        }
        StoryGroupStruct storyGroup2 = aweme.getStoryGroup();
        if (storyGroup2 == null) {
            return 0;
        }
        return storyGroup2.getTotal();
    }

    @Override // X.InterfaceC1657860t8P
    public final List<String> Wb0(Aweme aweme) {
        List<Aweme> listLIZLLL;
        String aid;
        if (aweme == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository != null && (listLIZLLL = storyFeedRepository.LIZLLL()) != null) {
            for (Aweme aweme2 : listLIZLLL) {
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    arrayList.add(aid);
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1657860t8P
    public final int gm0(Aweme aweme) {
        int size;
        List<ImageUrlStruct> list;
        int i = 0;
        for (Aweme aweme2 : MG(aweme)) {
            if (C21629519e6.LJJJIL(aweme2) && (list = aweme2.images) != null) {
                size = list.size();
            } else {
                size = 1;
            }
            i += size;
        }
        return i;
    }

    public final Observable<Pair<Integer, Aweme>> jl1(Aweme aweme) {
        Observable map;
        if (aweme == null) {
            Observable<Pair<Integer, Aweme>> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository == null || (map = storyFeedRepository.LJIIIIZZ().map(new AFunctionS461S0100000_28(new ALambdaS885S0100000_1(aweme, 57), 0))) == null) {
            Observable<Pair<Integer, Aweme>> observableEmpty2 = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty2, "empty(...)");
            return observableEmpty2;
        }
        return map;
    }

    public final Observable<Pair<String, Integer>> kl1(Aweme aweme) {
        Observable<Pair<String, Integer>> observableLJIIJJI;
        if (aweme == null) {
            Observable<Pair<String, Integer>> observableError = Observable.error(new RuntimeException("wrappedAweme  is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository == null || (observableLJIIJJI = storyFeedRepository.LJIIJJI()) == null) {
            Observable<Pair<String, Integer>> observableError2 = Observable.error(new RuntimeException("repository  is null"));
            Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            return observableError2;
        }
        return observableLJIIJJI;
    }

    @Override // X.InterfaceC1657860t8P
    public final void sH0(Aweme aweme) {
        String aid;
        if (TextUtils.equals(this.i, "homepage_familiar") && aweme != null && (aid = aweme.getAid()) != null) {
            this.y.add(aid);
            C1658250t92 c1658250t92 = C1658250t92.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" addReadedStoryAweme  awemeId ");
            sb.append(aid);
            c1658250t92.log("StoryFeedViewModel", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1657860t8P
    public final Aweme sw(Aweme aweme) {
        int iIntValue;
        if (aweme != null && C21629519e6.LJJLIIIJLJLI(aweme)) {
            Integer num = this.k.get(aweme.getAid());
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return hk(iIntValue, aweme);
        }
        return aweme;
    }

    @Override // X.InterfaceC1657860t8P
    public final StoryGroupStruct AU0(Aweme aweme) {
        String storyWrappedAwemeId;
        String storyWrappedAwemeId2;
        if (aweme == null || (storyWrappedAwemeId = aweme.getStoryWrappedAwemeId()) == null || storyWrappedAwemeId.length() == 0) {
            return null;
        }
        HashMap<String, StoryFeedRepository> map = this.j;
        if (aweme != null) {
            storyWrappedAwemeId2 = aweme.getStoryWrappedAwemeId();
        } else {
            storyWrappedAwemeId2 = null;
        }
        StoryFeedRepository storyFeedRepository = map.get(storyWrappedAwemeId2);
        if (storyFeedRepository == null) {
            return null;
        }
        List<Aweme> listLIZLLL = storyFeedRepository.LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            arrayList.add(new StoryStruct((Aweme) it.next(), false));
        }
        StoryGroupStruct storyGroupStruct = new StoryGroupStruct(CollectionsKt__CollectionsKt.emptyList(), 0, 0);
        storyGroupStruct.setStoryList(CollectionsKt___CollectionsKt.filterNotNull(arrayList));
        storyGroupStruct.setTotal(storyFeedRepository.getTotalCount());
        return storyGroupStruct;
    }

    @Override // X.InterfaceC1657860t8P
    public final List<Aweme> MG(Aweme aweme) {
        List<Aweme> listLIZLLL;
        String folderId;
        if (aweme == null) {
            return new ArrayList();
        }
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository != null && (listLIZLLL = storyFeedRepository.LIZLLL()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
            int i = 0;
            for (Object obj : listLIZLLL) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme awemeHl1 = (Aweme) obj;
                if (awemeHl1 != null) {
                    awemeHl1.setStoryWrappedAwemeId(aweme.getAid());
                    StoryGroupStruct storyGroup = aweme.getStoryGroup();
                    if (storyGroup != null) {
                        folderId = storyGroup.getFolderId();
                    } else {
                        folderId = null;
                    }
                    awemeHl1.setFolderId(folderId);
                    awemeHl1.configType = aweme.configType;
                    awemeHl1.holderType = aweme.configType;
                } else {
                    awemeHl1 = hl1(aweme, String.valueOf(i));
                }
                arrayList.add(awemeHl1);
                i = i2;
            }
            List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return new ArrayList();
    }

    public StoryFeedViewModel(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.i = enterFrom;
        this.j = new HashMap<>();
        this.k = new HashMap<>();
        this.l = new HashMap<>();
        this.f8541m = new HashMap<>();
        this.n = new LinkedHashSet();
        this.o = new HashMap<>();
        this.p = new HashMap<>();
        this.q = new HashMap<>();
        this.r = new CompositeDisposable();
        this.s = new HashMap<>();
        this.f8542t = new HashMap<>();
        this.v = new LinkedHashSet();
        this.w = new QLiveData<>();
        this.x = new MutableLiveData<>();
        this.y = new HashSet<>();
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new NextLiveData<>();
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.H = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.f8539J = new MutableLiveData<>();
        this.K = new MutableLiveData<>();
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.f8540O = new HashMap<>();
        this.Q = new MutableLiveData<>();
    }

    @Override // X.InterfaceC1657860t8P
    public final void A61(String str, boolean z) {
        this.L.setValue(new Pair<>(str, Boolean.valueOf(z)));
    }

    @Override // X.InterfaceC1657860t8P
    public final void AD0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.x.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void CK0(Fragment owner, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.G.observe(owner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void D80(int i, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        new ACallableS1S1101000_27(this, userId, i, 1).call();
    }

    @Override // X.InterfaceC1657860t8P
    public final void E31(Fragment owner, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.F.observe(owner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void Er0(LifecycleOwner owner, Observer<Triple<String, Integer, Float>> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.I.observe(owner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void Pt(LifecycleOwner owner, Observer<Pair<String, Boolean>> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.K.observe(owner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void Qm0(Fragment lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.Q.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void fs(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.A.observe(owner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void l81(LifecycleOwner owner, Observer<Pair<String, Boolean>> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.L.observe(owner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void nl0(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.E.observe(owner, observer);
    }

    @Override // X.InterfaceC1657860t8P
    public final void rj(String str, boolean z) {
        this.K.setValue(new Pair<>(str, Boolean.valueOf(z)));
    }

    @Override // X.InterfaceC1657860t8P
    public final void yF(int i, String str) {
        this.M.setValue(new Pair<>(str, Integer.valueOf(i)));
    }

    @Override // X.InterfaceC1657860t8P
    public final void OZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Task.call(new ACallableS7S2100000_27(this, str, str2, 1), Task.BACKGROUND_EXECUTOR);
        }
    }

    @Override // X.InterfaceC1657860t8P
    public final boolean Pc0(int i, Aweme aweme) {
        Function2<? super Aweme, ? super Integer, Boolean> function2 = this.C;
        if (function2 != null && function2.invoke(aweme, Integer.valueOf(i)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1657860t8P
    public final void XV0(int i, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        HashMap<String, Integer> map = this.k;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        map.put(aid, numValueOf);
    }

    @Override // X.InterfaceC1657860t8P
    public final void Xp(float f, int i) {
        this.f8539J.setValue(new Pair<>(Integer.valueOf(i), Float.valueOf(f)));
    }

    @Override // X.InterfaceC1657860t8P
    public final String Zh1(String str, String str2) {
        HashMap<String, String> map;
        if (str == null || str2 == null || (map = this.f8540O.get(str)) == null) {
            return null;
        }
        return map.get(str2);
    }

    public final void fl1(String str, String str2) {
        if (str != null && str2 != null) {
            Set<String> linkedHashSet = this.o.get(str);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            linkedHashSet.add(str2);
            this.o.put(str, linkedHashSet);
        }
    }

    public final boolean gl1(int i, Aweme aweme) {
        StoryFeedRepository storyFeedRepository;
        if (aweme == null || (storyFeedRepository = this.j.get(aweme.getAid())) == null) {
            return false;
        }
        return storyFeedRepository.LIZ(i);
    }

    @Override // X.InterfaceC1657860t8P
    public final void kS0(FollowStatus followStatus, boolean z) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        ACallableS122S0200000_27 aCallableS122S0200000_27 = new ACallableS122S0200000_27(followStatus, this, 2);
        if (z) {
            Task.call(aCallableS122S0200000_27, Task.UI_THREAD_EXECUTOR);
        } else {
            aCallableS122S0200000_27.call();
        }
    }

    @Override // X.InterfaceC1657860t8P
    public void onPlayTimeEvent(String str, long j) {
        long jLongValue;
        Long l = this.s.get(str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = Long.valueOf(jLongValue + j);
        HashMap<String, Long> map = this.s;
        if (str == null) {
            str = "";
        }
        map.put(str, lValueOf);
    }

    public final boolean il1(Aweme aweme, String str) {
        String aid;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid) && C1657850t8O.LIZJ(str) == 4 && !FamiliarFeedService.INSTANCE.isMixWrappedAweme(aweme)) {
            HashMap<String, StoryFeedRepository> map = this.j;
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            StoryFeedRepository storyFeedRepository = map.get(aid2);
            if (storyFeedRepository != null && storyFeedRepository.LIZJ() != -1) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1657860t8P
    public final void wV0(Aweme aweme, String str) {
        StoryFeedRepository storyFeedRepository;
        int iIntValue;
        if (str != null && (storyFeedRepository = this.j.get(str)) != null) {
            storyFeedRepository.LJII(aweme);
            Integer num = this.k.get(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            InterfaceC1658600t9b interfaceC1658600t9b = this.p.get(str);
            if (interfaceC1658600t9b != null) {
                interfaceC1658600t9b.LIZ(iIntValue);
            }
        }
    }

    @Override // X.InterfaceC1657860t8P
    public final C1655780t53 X50(int i, Aweme aweme) {
        int size;
        List<ImageUrlStruct> list;
        C1655780t53 c1655780t53 = new C1655780t53();
        if (i < 0) {
            return c1655780t53;
        }
        int i2 = i + 1;
        Iterator<Aweme> it = MG(aweme).iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Aweme next = it.next();
            if (C21629519e6.LJJJIL(next) && (list = next.images) != null) {
                size = list.size();
            } else {
                size = 1;
            }
            i2 -= size;
            if (i2 <= 0) {
                c1655780t53.LIZ = i3;
                c1655780t53.LIZIZ = (size - Math.abs(i2)) - 1;
                break;
            }
            i3++;
        }
        return c1655780t53;
    }

    @Override // X.InterfaceC1657860t8P
    public final Observable hf1(final int i, Aweme aweme) {
        Observable<Aweme> observableLJIIIZ;
        Observable<R> map;
        if (aweme == null) {
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository == null || (observableLJIIIZ = storyFeedRepository.LJIIIZ(i)) == null || (map = observableLJIIIZ.map(new AFunctionS461S0100000_28(new Function1<Aweme, Pair<? extends Aweme, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel$loadStory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends Aweme, ? extends Integer> invoke(Aweme aweme2) {
                Aweme it = aweme2;
                Intrinsics.checkNotNullParameter(it, "it");
                return TuplesKt.to(it, Integer.valueOf(i));
            }
        }, 0))) == 0) {
            Observable observableJust = Observable.just(TuplesKt.to(hl1(aweme, String.valueOf(i)), Integer.valueOf(i)));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        return map;
    }

    @Override // X.InterfaceC1657860t8P
    public final Aweme hk(int i, Aweme aweme) {
        Aweme awemeHl1;
        String folderId;
        int i2;
        if (aweme == null) {
            return aweme;
        }
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository != null && (awemeHl1 = storyFeedRepository.LJI(i)) != null) {
            awemeHl1.setStoryWrappedAwemeId(aweme.getAid());
            StoryGroupStruct storyGroup = aweme.getStoryGroup();
            if (storyGroup != null) {
                folderId = storyGroup.getFolderId();
            } else {
                folderId = null;
            }
            awemeHl1.setFolderId(folderId);
            User author = awemeHl1.getAuthor();
            if (author != null) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    i2 = author2.newFriendType;
                } else {
                    i2 = 0;
                }
                author.newFriendType = i2;
            }
            awemeHl1.setShareInfo(aweme.getShareInfo());
            awemeHl1.isMomentFromCache = aweme.isMomentFromCache;
            awemeHl1.configType = aweme.configType;
            awemeHl1.holderType = aweme.holderType;
        } else {
            awemeHl1 = hl1(aweme, String.valueOf(i));
        }
        if (awemeHl1.isForwardAweme() && awemeHl1.getForwardItem() != null) {
            C399550Feo.LIZ(awemeHl1);
        }
        return awemeHl1;
    }

    public final Aweme hl1(Aweme wrappedAweme, String fakeAid) {
        String folderId;
        Boolean boolLIZJ;
        Intrinsics.checkNotNullParameter(wrappedAweme, "wrappedAweme");
        Intrinsics.checkNotNullParameter(fakeAid, "fakeAid");
        HashMap<String, Aweme> map = this.l.get(wrappedAweme.getAid());
        if (map == null) {
            map = new HashMap<>();
        }
        Aweme aweme = map.get(fakeAid);
        if (aweme == null) {
            aweme = new Aweme();
            aweme.setAid(fakeAid);
            aweme.setAuthor(wrappedAweme.getAuthor());
            aweme.setStoryWrappedAwemeId(wrappedAweme.getAid());
            StoryGroupStruct storyGroup = wrappedAweme.getStoryGroup();
            if (storyGroup != null) {
                folderId = storyGroup.getFolderId();
            } else {
                folderId = null;
            }
            aweme.setFolderId(folderId);
            C964780b6X c964780b6X = (C964780b6X) MomentBugfixSwitchSettings.LIZIZ.getValue();
            if ((c964780b6X == null || (boolLIZJ = c964780b6X.LIZJ()) == null || boolLIZJ.booleanValue()) && wrappedAweme.getAwemeType() == 122) {
                aweme.setAwemeType(wrappedAweme.getAwemeType());
            }
            aweme.configType = wrappedAweme.configType;
            aweme.holderType = wrappedAweme.holderType;
            aweme.setStory(wrappedAweme.isStory());
            aweme.putOtherParams("key_aggregation_fake_aweme", Boolean.TRUE);
            map.put(fakeAid, aweme);
            HashMap<String, HashMap<String, Aweme>> map2 = this.l;
            String aid = wrappedAweme.getAid();
            if (aid == null) {
                aid = "";
            }
            map2.put(aid, map);
        }
        return aweme;
    }

    @Override // X.InterfaceC1657860t8P
    public final void Rm0(float f, int i, String str) {
        this.I.setValue(new Triple<>(str, Integer.valueOf(i), Float.valueOf(f)));
    }

    @Override // X.InterfaceC1657860t8P
    public final int X80(int i, int i2, Aweme aweme) {
        StoryFeedRepository storyFeedRepository;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid()) && (storyFeedRepository = this.j.get(aweme.getAid())) != null) {
            return storyFeedRepository.LJFF(i, i2);
        }
        return i;
    }

    public final void ml1(String str, String str2, String str3) {
        if (str == null || str2 == null) {
            return;
        }
        HashMap<String, String> map = this.f8540O.get(str);
        if (TextUtils.isEmpty(str3)) {
            if (map != null) {
                map.remove(str2);
            }
        } else {
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(str2, str3);
            this.f8540O.put(str, map);
        }
    }

    public final void ll1(Fragment fragment, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (aweme == null) {
            return;
        }
        StoryFeedRepository storyFeedRepository = this.j.get(aweme.getAid());
        if (storyFeedRepository != null) {
            storyFeedRepository.LJIIL(i);
        }
        final Context context = fragment.getContext();
        if (context != null) {
            C1225960htn<String> c1225960htn = SlidesPhotosLoader.LIZ;
            List<Aweme> listMG = MG(aweme);
            PhotosService photosService = PhotosService.LIZIZ;
            int horizontalFirstItemCount = i - photosService.LJJIJIIJI().getHorizontalFirstItemCount();
            int horizontalNextItemCount = i + photosService.LJJIJIIJI().getHorizontalNextItemCount();
            if (horizontalFirstItemCount < 0) {
                horizontalFirstItemCount = 0;
            }
            if (horizontalNextItemCount > listMG.size()) {
                horizontalNextItemCount = listMG.size();
            }
            while (horizontalFirstItemCount < horizontalNextItemCount) {
                String aid = listMG.get(horizontalFirstItemCount).getAid();
                final int i2 = 1;
                if (aid == null || aid.length() != 0) {
                    C1225960htn<String> c1225960htn2 = SlidesPhotosLoader.LIZ;
                    if (c1225960htn2.LIZ.get(listMG.get(horizontalFirstItemCount).getAid()) == null) {
                        c1225960htn2.LIZ(listMG.get(horizontalFirstItemCount).getAid());
                        final Aweme aweme2 = listMG.get(horizontalFirstItemCount);
                        if ((C21629519e6.LJJJIL(aweme2) || (aweme2 != null && aweme2.getAwemeType() == 9001 && aweme2.images != null)) && (PhotosService.LIZIZ.LIZ() || C21629519e6.LJJJLIIL(aweme2))) {
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.03WE
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ int c = 0;

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:108:0x01e1  */
                                /* JADX WARN: Removed duplicated region for block: B:111:0x01e7  */
                                /* JADX WARN: Removed duplicated region for block: B:114:0x01f1  */
                                /* JADX WARN: Removed duplicated region for block: B:119:0x01fc  */
                                /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
                                /* JADX WARN: Removed duplicated region for block: B:37:0x0068 A[PHI: r1
                                  0x0068: PHI (r1v2 int) = (r1v1 int), (r1v27 int) binds: [B:35:0x0065, B:26:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Removed duplicated region for block: B:93:0x0198 A[PHI: r7
                                  0x0198: PHI (r7v2 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>) = 
                                  (r7v9 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                                  (r7v6 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                                  (r7v10 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                                  (r7v11 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                                  (r7v12 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                                 binds: [B:117:0x01f9, B:101:0x01b8, B:89:0x0174, B:91:0x0178, B:92:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Removed duplicated region for block: B:96:0x01a2  */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void run() {
                                    /*
                                        Method dump skipped, instructions count: 524
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C03WE.run():void");
                                }
                            });
                        }
                    }
                }
                horizontalFirstItemCount++;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a6  */
    @Override // X.InterfaceC1657860t8P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void px(com.ss.android.ugc.aweme.feed.model.Aweme r10, boolean r11, java.lang.Integer r12) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel.px(com.ss.android.ugc.aweme.feed.model.Aweme, boolean, java.lang.Integer):void");
    }

    @Override // X.InterfaceC1657860t8P
    public final void Sn(Aweme aweme, String str, Function2 function2, boolean z) {
        Aweme aweme2;
        if (str == null || aweme == null || aweme.getAid() == null || (aweme2 = this.f8541m.get(str)) == null) {
            return;
        }
        if (z) {
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), aweme2);
                return;
            }
            return;
        }
        StoryFeedRepository storyFeedRepository = this.j.get(str);
        if (storyFeedRepository != null) {
            storyFeedRepository.LIZIZ(aweme.getAid());
            if (storyFeedRepository.getTotalCount() == 0) {
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, aweme2);
                }
            } else {
                InterfaceC1658600t9b interfaceC1658600t9b = this.p.get(str);
                if (interfaceC1658600t9b != null) {
                    interfaceC1658600t9b.LIZIZ(str);
                }
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, aweme2);
                }
            }
            C1658250t92 c1658250t92 = C1658250t92.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" deleteAweme awemeId");
            sb.append(aweme.getAid());
            sb.append("  getTotalCount() ");
            sb.append(storyFeedRepository.getTotalCount());
            c1658250t92.log("StoryFeedViewModel", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1657860t8P
    public final void LE0(Aweme aweme, String str, Aweme aweme2, String str2) {
        String authorUid;
        int total;
        String aid;
        long jLongValue;
        String aid2;
        Long l;
        Set<String> set;
        StoryGroupStruct storyGroup;
        String str3 = str2;
        String str4 = str;
        if (C21629519e6.LJJLIIIJLJLI(aweme) && !FamiliarFeedService.INSTANCE.isMixWrappedAweme(aweme)) {
            C1658560t9X c1658560t9XAC = aC(aweme);
            String aid3 = null;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            String str5 = c1658560t9XAC.LIZJ;
            int size = 0;
            if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null) {
                total = storyGroup.getTotal();
            } else {
                total = 0;
            }
            if (str4 == null) {
                str4 = "";
            }
            if (aweme != null && (set = this.o.get(aweme.getAid())) != null) {
                size = set.size();
            }
            int i = c1658560t9XAC.LIZ;
            int i2 = c1658560t9XAC.LIZIZ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (aweme != null && (l = this.s.get(aweme.getAid())) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (str3 == null) {
                str3 = "";
            }
            C1658550t9W c1658550t9W = new C1658550t9W(total, size, i, i2, jLongValue, authorUid, str5, str4, aid, str3);
            HashMap map = new HashMap();
            String str6 = c1658550t9W.LIZ;
            if (str6 == null) {
                str6 = "";
            }
            map.put("author_id", str6);
            String str7 = c1658550t9W.LIZIZ;
            if (str7 == null) {
                str7 = "";
            }
            map.put("folder_id", str7);
            map.put("content_cnt", String.valueOf(c1658550t9W.LIZJ));
            map.put("enter_from", c1658550t9W.LIZLLL);
            map.put("read_cnt", String.valueOf(c1658550t9W.LJ));
            map.put("from_index", String.valueOf(c1658550t9W.LJFF));
            map.put("current_index", String.valueOf(c1658550t9W.LJI));
            String str8 = c1658550t9W.LJII;
            if (str8 == null) {
                str8 = "";
            }
            map.put("group_id", str8);
            map.put("duration", String.valueOf(c1658550t9W.LJIIIIZZ));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("diary_folder_play_time", map, "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "mobDiaryFolderPlayTime", "(Lcom/ss/android/ugc/aweme/familiar/StoryPlayTimeParams;)V", "0");
            HashMap<String, Long> map2 = this.s;
            if (aweme != null) {
                aid3 = aweme.getAid();
            }
            TypeIntrinsics.asMutableMap(map2).remove(aid3);
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                this.o.remove(aid2);
            }
        }
    }
}
