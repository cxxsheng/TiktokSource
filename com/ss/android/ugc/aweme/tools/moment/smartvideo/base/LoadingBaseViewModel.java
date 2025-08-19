package com.ss.android.ugc.aweme.tools.moment.smartvideo.base;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.onekey.ErrorState;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.cutsame.prepare.MediaPrepareHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.TemplateDavinciHelper;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class LoadingBaseViewModel extends AndroidViewModel {
    public final MutableLiveData<Unit> a;
    public final MutableLiveData b;
    public final MutableLiveData<List<EpTemplate>> c;
    public final MutableLiveData d;
    public final MutableLiveData<EpTemplate> e;
    public final MutableLiveData f;
    public final MutableLiveData<Triple<ErrorState, Integer, String>> g;
    public final MutableLiveData h;
    public final MutableLiveData<Pair<ArrayList<MediaItem>, ArrayList<TextItem>>> i;
    public final MutableLiveData j;
    public final MutableLiveData<Pair<ArrayList<MediaItem>, ArrayList<TextItem>>> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<ArrayList<MediaItem>> f13613m;
    public final MutableLiveData n;
    public final MutableLiveData<Object> o;
    public final MutableLiveData p;
    public final MutableLiveData<Triple<String, Integer, Integer>> q;
    public final MutableLiveData r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f13614t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        if (!this.s) {
            MediaPrepareHelper.LIZ();
        }
        this.s = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingBaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        AFLambdaS387S0000000_29 interceptor = AFLambdaS387S0000000_29.get$arr$(407);
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        EffectManagerSingleton.LJ = interceptor;
        TemplateDavinciHelper.LIZ();
        MutableLiveData<Unit> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        MutableLiveData<List<EpTemplate>> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        this.d = mutableLiveData2;
        MutableLiveData<EpTemplate> mutableLiveData3 = new MutableLiveData<>();
        this.e = mutableLiveData3;
        this.f = mutableLiveData3;
        MutableLiveData<Triple<ErrorState, Integer, String>> mutableLiveData4 = new MutableLiveData<>();
        this.g = mutableLiveData4;
        this.h = mutableLiveData4;
        MutableLiveData<Pair<ArrayList<MediaItem>, ArrayList<TextItem>>> mutableLiveData5 = new MutableLiveData<>();
        this.i = mutableLiveData5;
        this.j = mutableLiveData5;
        MutableLiveData<Pair<ArrayList<MediaItem>, ArrayList<TextItem>>> mutableLiveData6 = new MutableLiveData<>();
        this.k = mutableLiveData6;
        this.l = mutableLiveData6;
        MutableLiveData<ArrayList<MediaItem>> mutableLiveData7 = new MutableLiveData<>();
        this.f13613m = mutableLiveData7;
        this.n = mutableLiveData7;
        MutableLiveData<Object> mutableLiveData8 = new MutableLiveData<>();
        this.o = mutableLiveData8;
        this.p = mutableLiveData8;
        MutableLiveData<Triple<String, Integer, Integer>> mutableLiveData9 = new MutableLiveData<>();
        this.q = mutableLiveData9;
        this.r = mutableLiveData9;
    }
}
