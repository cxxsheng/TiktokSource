package com.ss.android.ugc.aweme.search.music.choose.bullet;

import X.C0ZGG;
import X.C0ZGJ;
import X.C0ZGN;
import X.C0ZGP;
import X.C0ZGS;
import X.C1181120gjT;
import X.C1DO7;
import X.C885600Yhv;
import X.CountDownTimerC1124520fGB;
import X.InterfaceC2199161AvP;
import X.InterfaceC900980ZGb;
import android.os.CountDownTimer;
import android.util.LongSparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicModel;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.search.music.player.SearchChooseMusicPlayer;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchMusicBulletPlayerHelper extends ViewModel {
    public static final C0ZGP o = new C0ZGP(2, 0, 0);
    public static final C0ZGP p = new C0ZGP(0, 0, 0);
    public long b;
    public Music d;
    public CountDownTimerC1124520fGB e;
    public SearchStateViewModel f;
    public SearchChooseMusicModel h;
    public C0ZGG i;
    public C885600Yhv j;
    public JSONObject k;
    public C0ZGS l;
    public final NextLiveData<Pair<C0ZGP, String>> a = new NextLiveData<>();
    public String c = GeckoXAdapter.INVALID_BUCKET_ID;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 995));

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, Pair<Integer, LogPbBean>> f12144m = new HashMap<>();
    public final LongSparseArray<Observer<Pair<C0ZGP, String>>> n = new LongSparseArray<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        CountDownTimerC1124520fGB countDownTimerC1124520fGB = this.e;
        if (countDownTimerC1124520fGB != null) {
            countDownTimerC1124520fGB.cancel();
        }
        this.i = null;
        fl1(1);
        C0ZGN.LIZIZ();
    }

    public final void el1() {
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            Observer<Pair<C0ZGP, String>> observerValueAt = this.n.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(observerValueAt, "valueAt(...)");
            Observer<Pair<C0ZGP, String>> observer = observerValueAt;
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.a.removeObserver(observer);
        }
        this.n.clear();
    }

    public final boolean bl1(String id) {
        Pair<C0ZGP, String> value;
        C0ZGP first;
        String second;
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.a.getValue() == null || (value = this.a.getValue()) == null || (first = value.getFirst()) == null || first.LIZ != 1) {
            return false;
        }
        Pair<C0ZGP, String> value2 = this.a.getValue();
        if (value2 != null) {
            second = value2.getSecond();
        } else {
            second = null;
        }
        if (!Intrinsics.areEqual(second, id)) {
            return false;
        }
        return true;
    }

    public final boolean cl1(String id) {
        Pair<C0ZGP, String> value;
        C0ZGP first;
        String second;
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.a.getValue() == null || (value = this.a.getValue()) == null || (first = value.getFirst()) == null || first.LIZ != 2) {
            return false;
        }
        Pair<C0ZGP, String> value2 = this.a.getValue();
        if (value2 != null) {
            second = value2.getSecond();
        } else {
            second = null;
        }
        if (!Intrinsics.areEqual(second, id)) {
            return false;
        }
        return true;
    }

    public final void fl1(int i) {
        Integer numValueOf;
        MutableLiveData<Integer> mutableLiveData;
        String mid;
        CountDownTimerC1124520fGB countDownTimerC1124520fGB = this.e;
        if (countDownTimerC1124520fGB != null) {
            countDownTimerC1124520fGB.cancel();
        }
        SearchChooseMusicPlayer searchChooseMusicPlayer = C0ZGN.LIZ;
        if (searchChooseMusicPlayer != null) {
            Music music = searchChooseMusicPlayer.LIZ;
            if (music != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            searchChooseMusicPlayer.LIZIZ = mid;
            searchChooseMusicPlayer.LIZ().LJIIIIZZ();
        }
        Music music2 = this.d;
        if (music2 != null) {
            numValueOf = Integer.valueOf(music2.getAuditionDuration() * 1000);
        } else {
            numValueOf = null;
        }
        this.d = null;
        this.a.setValue(al1(i, numValueOf));
        SearchStateViewModel searchStateViewModel = this.f;
        if (searchStateViewModel != null && (mutableLiveData = searchStateViewModel.searchState) != null) {
            mutableLiveData.removeObserver((SearchObserver) this.g.getValue());
        }
    }

    public final Pair al1(int i, Integer num) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        if (num != null && num.intValue() < jCurrentTimeMillis) {
            jCurrentTimeMillis = num.intValue();
        }
        return new Pair(new C0ZGP(0, jCurrentTimeMillis, i), this.c);
    }

    public final void Yk1(FragmentActivity context, Music music, Map<String, Object> musicExtraParams) {
        Integer first;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
        MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
        if (!MusicAbilityServiceImpl.LJ().LIZ(musicModelConvertToMusicModel, context, true)) {
            return;
        }
        SearchChooseMusicPlayer searchChooseMusicPlayer = C0ZGN.LIZ;
        if (searchChooseMusicPlayer != null) {
            searchChooseMusicPlayer.LIZJ();
        }
        Pair<Integer, LogPbBean> pair = this.f12144m.get(music.getMid());
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        C0ZGG c0zgg = this.i;
        if (c0zgg != null) {
            c0zgg.LIZ(musicModelConvertToMusicModel, first, "lynx", musicExtraParams);
        }
    }

    public final void dl1(FragmentActivity context, final Music music, int i) {
        String second;
        int i2;
        MutableLiveData<Integer> mutableLiveData;
        List<String> urlList;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        this.d = music;
        if (!MusicAbilityServiceImpl.LJ().LIZ(music.convertToMusicModel(), AppContextManager.INSTANCE.getApplicationContext(), true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(music.getMid());
            sb.append(" music checkValidMusic failed");
            C1181120gjT.LIZLLL("BulletMusicPlayerLogS", StringBuilderCache.release(sb));
            return;
        }
        this.c = GeckoXAdapter.INVALID_BUCKET_ID;
        Pair<C0ZGP, String> value = this.a.getValue();
        if (value == null || (second = value.getSecond()) == null) {
            second = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (Intrinsics.areEqual(second, music.getMid())) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        NextLiveData<Pair<C0ZGP, String>> nextLiveData = this.a;
        C0ZGP c0zgp = new C0ZGP(1, System.currentTimeMillis() - this.b, i2);
        String mid = music.getMid();
        if (mid == null) {
            mid = "";
        }
        nextLiveData.setValue(new Pair<>(c0zgp, mid));
        InterfaceC900980ZGb interfaceC900980ZGb = new InterfaceC900980ZGb() { // from class: X.0ZGO
            @Override // X.InterfaceC900980ZGb
            public final void onPlayCompleted(String mid2) {
                Intrinsics.checkNotNullParameter(mid2, "mid");
                SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = this.LIZ;
                searchMusicBulletPlayerHelper.a.setValue(searchMusicBulletPlayerHelper.al1(1, Integer.valueOf(music.getPresenterDuration())));
            }

            /* JADX WARN: Type inference failed for: r0v14, types: [X.0fGB, android.os.CountDownTimer, java.lang.Object] */
            @Override // X.InterfaceC900980ZGb
            public final void c0(String mid2) {
                Intrinsics.checkNotNullParameter(mid2, "mid");
                this.LIZ.b = System.currentTimeMillis();
                SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = this.LIZ;
                String mid3 = music.getMid();
                String str = "";
                if (mid3 == null) {
                    mid3 = "";
                }
                searchMusicBulletPlayerHelper.c = mid3;
                final SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper2 = this.LIZ;
                Music music2 = music;
                CountDownTimerC1124520fGB countDownTimerC1124520fGB = searchMusicBulletPlayerHelper2.e;
                if (countDownTimerC1124520fGB != null) {
                    countDownTimerC1124520fGB.cancel();
                }
                if (music2.getDuration() != music2.getRealAuditionDuration()) {
                    long realAuditionDuration = music2.getRealAuditionDuration() * 1000;
                    if (realAuditionDuration <= 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MusicPlayHelper: audition_duration is zero, music id: ");
                        sb2.append(music2.getId());
                        C1181120gjT.LIZLLL("BulletMusicPlayerLogS", StringBuilderCache.release(sb2));
                    } else {
                        ?? r0 = new CountDownTimer(realAuditionDuration) { // from class: X.0fGB
                            public AsyncContext _async_context;

                            @Override // android.os.CountDownTimer
                            public final void onTick(long j) {
                            }

                            @Override // android.os.CountDownTimer
                            public final void onFinish() {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    searchMusicBulletPlayerHelper2.fl1(1);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }
                        };
                        searchMusicBulletPlayerHelper2.e = r0;
                        CallbackContextCarrier.captureAndSet(r0);
                        r0.start();
                    }
                }
                NextLiveData<Pair<C0ZGP, String>> nextLiveData2 = this.LIZ.a;
                C0ZGP c0zgp2 = SearchMusicBulletPlayerHelper.o;
                String mid4 = music.getMid();
                if (mid4 != null) {
                    str = mid4;
                }
                nextLiveData2.setValue(new Pair<>(c0zgp2, str));
            }

            @Override // X.InterfaceC900980ZGb
            public final void LIZ(long j, String mid2) {
                Intrinsics.checkNotNullParameter(mid2, "mid");
                C0ZGS c0zgs = this.LIZ.l;
                if (c0zgs != null) {
                    c0zgs.LIZ(j, mid2);
                }
            }

            @Override // X.InterfaceC900980ZGb
            public final void onFailed(String mid2, String failedMsg) {
                Intrinsics.checkNotNullParameter(mid2, "mid");
                Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(mid2);
                sb2.append(" music play error ");
                sb2.append(-1);
                sb2.append(' ');
                sb2.append(failedMsg);
                C1181120gjT.LIZLLL("BulletMusicPlayerLogS", StringBuilderCache.release(sb2));
                this.LIZ.a.setValue(new Pair<>(SearchMusicBulletPlayerHelper.p, GeckoXAdapter.INVALID_BUCKET_ID));
            }
        };
        SearchChooseMusicPlayer searchChooseMusicPlayer = C0ZGN.LIZ;
        if (searchChooseMusicPlayer != null) {
            searchChooseMusicPlayer.LIZLLL = interfaceC900980ZGb;
        }
        UrlModel playUrl = music.getPlayUrl();
        C0ZGP c0zgp2 = p;
        if (playUrl != null && (urlList = playUrl.getUrlList()) != null) {
            if (urlList.size() > 0) {
                Long lValueOf = null;
                if (i > 0) {
                    int iLIZ = C0ZGJ.LIZ(music);
                    if (i > iLIZ) {
                        i = iLIZ;
                    }
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                C885600Yhv c885600Yhv = this.j;
                if (c885600Yhv != null) {
                    c885600Yhv.f.LJFF(false);
                }
                if (numValueOf != null) {
                    lValueOf = Long.valueOf(numValueOf.intValue());
                }
                C0ZGN.LIZ(music, true, lValueOf, new InterfaceC2199161AvP() { // from class: X.0ZGQ
                    @Override // X.InterfaceC2199161AvP
                    public final void LIZ(long j, boolean z) {
                        NextLiveData<Pair<C0ZGP, String>> nextLiveData2 = this.LIZ.a;
                        C0ZGP c0zgp3 = SearchMusicBulletPlayerHelper.o;
                        String mid2 = music.getMid();
                        if (mid2 == null) {
                            mid2 = "";
                        }
                        nextLiveData2.setValue(new Pair<>(c0zgp3, mid2));
                    }
                });
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(music.getMid());
                sb2.append(" music playUrl empty");
                C1181120gjT.LIZLLL("BulletMusicPlayerLogS", StringBuilderCache.release(sb2));
                this.a.setValue(new Pair<>(c0zgp2, GeckoXAdapter.INVALID_BUCKET_ID));
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(music.getMid());
            sb3.append(" music playUrl empty");
            C1181120gjT.LIZLLL("BulletMusicPlayerLogS", StringBuilderCache.release(sb3));
            this.a.setValue(new Pair<>(c0zgp2, GeckoXAdapter.INVALID_BUCKET_ID));
        }
        context.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0ZGR
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.fl1(0);
            }
        });
        SearchStateViewModel searchStateViewModelYk1 = SearchStateViewModel.Yk1(context);
        this.f = searchStateViewModelYk1;
        if (searchStateViewModelYk1 != null && (mutableLiveData = searchStateViewModelYk1.searchState) != null) {
            mutableLiveData.observe(context, (SearchObserver) this.g.getValue());
        }
    }

    public final void Zk1(FragmentActivity context, final Music music, final int i, final Map<String, Object> musicExtraParams) {
        LogPbBean logPbBean;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
        fl1(2);
        final MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
        if (!MusicAbilityServiceImpl.LJ().LIZ(musicModelConvertToMusicModel, context, true)) {
            return;
        }
        Pair<Integer, LogPbBean> pair = this.f12144m.get(music.getMid());
        if (pair == null || (logPbBean = pair.getSecond()) == null) {
            logPbBean = new LogPbBean();
            logPbBean.setImprId("");
        }
        musicModelConvertToMusicModel.setLogPb(logPbBean);
        musicModelConvertToMusicModel.setLogPbStr(GsonUtil.toJson(logPbBean));
        C0ZGG c0zgg = this.i;
        if (c0zgg != null) {
            c0zgg.LIZIZ(musicModelConvertToMusicModel, new C1DO7() { // from class: X.0ZG7
                @Override // X.C1DO7
                public final void LIZ() {
                    JSONObject jSONObject;
                    SearchChooseMusicModel searchChooseMusicModel = this.LIZ.h;
                    if (searchChooseMusicModel != null) {
                        MusicModel musicModel = musicModelConvertToMusicModel;
                        Intrinsics.checkNotNull(musicModel);
                        ItemMobParam itemMobParamAl1 = searchChooseMusicModel.al1(i, musicModel);
                        Music music2 = music;
                        Object obj = musicExtraParams.get("logExtra");
                        if (obj instanceof JSONObject) {
                            jSONObject = (JSONObject) obj;
                        } else {
                            jSONObject = null;
                        }
                        C0YS5.LIZJ(music2, itemMobParamAl1, jSONObject);
                    }
                }

                @Override // X.C1DO7
                public final void onCancel() {
                    JSONObject jSONObject;
                    SearchChooseMusicModel searchChooseMusicModel = this.LIZ.h;
                    if (searchChooseMusicModel != null) {
                        MusicModel musicModel = musicModelConvertToMusicModel;
                        Intrinsics.checkNotNull(musicModel);
                        ItemMobParam itemMobParamAl1 = searchChooseMusicModel.al1(i, musicModel);
                        Music music2 = music;
                        Object obj = musicExtraParams.get("logExtra");
                        if (obj instanceof JSONObject) {
                            jSONObject = (JSONObject) obj;
                        } else {
                            jSONObject = null;
                        }
                        C0YS5.LIZ(music2, itemMobParamAl1, jSONObject);
                    }
                }
            }, musicExtraParams);
        }
    }
}
