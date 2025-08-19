package com.ss.android.ugc.aweme.challenge.viewmodel;

import X.C1330020kbd;
import X.C1330500kcP;
import X.C1338930kq0;
import X.C1338970kq4;
import X.C1631570sS0;
import X.C407370FrQ;
import X.C414130G5o;
import Y.AConsumerS115S0100000_28;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApiUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.pageparam.HeaderParam;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.ITemplateService;
import com.ss.android.ugc.aweme.topic.ab.HashTagRequestParamCheckMaterialAB;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes22.dex */
public final class ChallengeDetailViewModel extends ViewModel {
    public static final /* synthetic */ int E = 0;
    public final MutableLiveData<Unit> A;
    public final MutableLiveData<Pair<Integer, Integer>> B;
    public boolean C;
    public final MutableLiveData<Boolean> D;
    public int a;
    public ChallengeDetailParam b;
    public volatile boolean c;
    public Disposable d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData f;
    public final MutableLiveData<Throwable> g;
    public final MutableLiveData h;
    public final MutableLiveData<ChallengeDetail> i;
    public final MutableLiveData j;
    public MutableLiveData<Object> k;
    public final LiveData<C407370FrQ> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<List<Aweme>> f8885m;
    public final MutableLiveData n;
    public final MutableLiveData<Boolean> o;
    public final LiveData<HeaderParam> p;
    public final C414130G5o q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8886t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public final MutableLiveData<Boolean> z;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void al1() {
        if (C1330500kcP.LIZJ == 0) {
            C1330500kcP.LIZJ = SystemClock.elapsedRealtime();
        }
        this.q.LJIILL(Boolean.valueOf(this.f8886t), this.r, this.s);
    }

    public ChallengeDetailViewModel(ChallengeDetailParam p) {
        String str;
        Intrinsics.checkNotNullParameter(p, "p");
        this.b = p;
        this.c = true;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.e = mutableLiveData;
        this.f = mutableLiveData;
        MutableLiveData<Throwable> mutableLiveData2 = new MutableLiveData<>();
        this.g = mutableLiveData2;
        this.h = mutableLiveData2;
        MutableLiveData<ChallengeDetail> mutableLiveData3 = new MutableLiveData<>();
        this.i = mutableLiveData3;
        this.j = mutableLiveData3;
        this.k = new MutableLiveData<>();
        this.l = Transformations.map(mutableLiveData3, new ALambdaS893S0100000_9(this, 116));
        MutableLiveData<List<Aweme>> mutableLiveData4 = new MutableLiveData<>();
        this.f8885m = mutableLiveData4;
        this.n = mutableLiveData4;
        this.o = new MutableLiveData<>();
        this.p = Transformations.map(mutableLiveData3, new ALambdaS912S0100000_28(this, 42));
        C414130G5o c414130G5o = new C414130G5o();
        if (C1330020kbd.LJ(this.b)) {
            str = "live_challenge";
        } else if (!C1330020kbd.LIZIZ(this.b)) {
            str = "";
        } else {
            str = "challenge_video";
        }
        if (!TextUtils.isEmpty(str)) {
            c414130G5o.f = str;
        }
        String enterFrom = this.b.getEnterFrom();
        c414130G5o.g = enterFrom == null ? "" : enterFrom;
        String awemeId = this.b.getAwemeId();
        c414130G5o.h = awemeId == null ? "" : awemeId;
        this.q = c414130G5o;
        String cid = this.b.getCid();
        this.r = cid == null ? "" : cid;
        String awemeId2 = this.b.getAwemeId();
        this.s = awemeId2 != null ? awemeId2 : "";
        this.f8886t = this.b.isHashTag();
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.D = new MutableLiveData<>();
    }

    public final C1338930kq0 Yk1(int i, String str, String str2, boolean z) {
        ITemplateService iTemplateService;
        C1338930kq0 c1338930kq0LIZ = ChallengeApiUtils.LIZ(i, str, str2, z);
        String passThroughExtras = this.b.getPassThroughExtras();
        C1338970kq4 c1338970kq4 = c1338930kq0LIZ.LJIIJJI;
        KProperty<?>[] kPropertyArr = C1338930kq0.LJIILJJIL;
        c1338970kq4.LIZJ(c1338930kq0LIZ, kPropertyArr[6], passThroughExtras);
        if (((Boolean) HashTagRequestParamCheckMaterialAB.LIZ.getValue()).booleanValue() && (iTemplateService = (ITemplateService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITemplateService.class))) != null) {
            c1338930kq0LIZ.LJIIL.LIZJ(c1338930kq0LIZ, kPropertyArr[7], iTemplateService.getEffectSdkVersion());
            c1338930kq0LIZ.LJIILIIL.LIZJ(c1338930kq0LIZ, kPropertyArr[8], iTemplateService.cutSameFeatureBits());
        }
        return c1338930kq0LIZ;
    }

    public final void Zk1(final int i, final String str, final String str2, final boolean z) {
        this.g.setValue(null);
        this.e.setValue(Boolean.TRUE);
        this.d = Observable.create(new ObservableOnSubscribe() { // from class: X.0G9r
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<ChallengeDetail> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    ChallengeDetailViewModel challengeDetailViewModel = this.LIZ;
                    String str3 = str;
                    ChallengeDetail challengeDetailLIZIZ = ChallengeApiUtils.LIZIZ(challengeDetailViewModel.Yk1(i, str3, str2, z));
                    if (C1330500kcP.LJFF == 0) {
                        C1330500kcP.LJFF = SystemClock.elapsedRealtime();
                    }
                    Intrinsics.checkNotNull(challengeDetailLIZIZ);
                    emitter.onNext(challengeDetailLIZIZ);
                    emitter.onComplete();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha2.vie1.ChallengeDetailViewModel$loadPageData$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (!emitter.isDisposed()) {
                        emitter.onError(th);
                    }
                }
            }
        }).compose(new C1631570sS0()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 43), 23), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 44), 23));
    }
}
