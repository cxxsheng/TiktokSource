package com.ss.android.ugc.aweme.music;

import X.C058B;
import X.C10TZ;
import X.C1337660knx;
import X.C1349920l7j;
import X.C1349950l7m;
import X.C1758780vlB;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19291410Sn;
import X.C21642619gD;
import X.C2189241AfP;
import X.C2193291Alw;
import X.C2194581Ao1;
import X.C2198181Atp;
import X.C2199351Avi;
import X.C2199381Avl;
import X.C2199481Avv;
import X.InterfaceC1349930l7k;
import X.InterfaceC2199311Ave;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter;
import com.ss.android.ugc.aweme.music.luna.LunaOriginalMusicModel;
import com.ss.android.ugc.aweme.music.model.MusicCardData;
import com.ss.android.ugc.aweme.music.model.OriginalMusicNewStyleModel;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.player.MusicServicePlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.BehaviorSubject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS36S0310000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class MergedOriginMusicListNewStyleFragment extends OriginMusicListNewStyleFragment implements C058B {
    public static final String y1 = MergedOriginMusicListNewStyleFragment.class.getSimpleName();
    public C1349920l7j P0;
    public BehaviorSubject<Integer> W;

    /* renamed from: X, reason: collision with root package name */
    public BehaviorSubject<Integer> f11368X;

    /* renamed from: Y, reason: collision with root package name */
    public Disposable f11369Y;
    public BaseListPresenter<LunaOriginalMusicModel> Z;
    public volatile boolean b1;
    public IMusicListPlayerController g1;
    public final Iterator<Integer> u1;
    public int v1;
    public DuxPopupNotice x1;
    public String H0 = "";
    public String L0 = "";
    public final C2199381Avl V0 = new C2199381Avl(this);
    public final Lazy p1 = LazyKt__LazyJVMKt.lazy((MergedOriginMusicListNewStyleFragment$dspKeva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment$dspKeva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "music_dsp", 0);
        }
    });

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/music/MergedOriginMusicListNewStyleFragment";
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MergedOriginMusicListNewStyleFragment";
    }

    @Override // X.C058B
    public final void xD() {
        kW();
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment
    public final OriginMusicAdapter NV() {
        return new C2199351Avi(this, this, this.P);
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.C0XH9
    public final void showLoading() {
        BehaviorSubject<Integer> behaviorSubject = this.W;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment
    public final void YV() {
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.LJJ(this.V0);
        this.Z = baseListPresenter;
        lW();
        super.YV();
    }

    public final void gW() {
        Disposable disposable = this.f11369Y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f11369Y = null;
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.Z;
        if (baseListPresenter != null) {
            baseListPresenter.unBindModel();
        }
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter2 = this.I;
        if (baseListPresenter2 != null) {
            baseListPresenter2.unBindModel();
        }
        this.W = null;
        this.f11368X = null;
    }

    public final List<Track> jW() {
        LunaOriginalMusicModel model;
        List<Track> items;
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.Z;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && (items = model.getItems()) != null) {
            return CollectionsKt___CollectionsKt.take(items, this.v1);
        }
        return null;
    }

    @Override // X.C058B
    public final void oQ() {
        this.v1 = this.u1.next().intValue();
        kW();
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IMusicListPlayerController iMusicListPlayerController = this.g1;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.stop();
            iMusicListPlayerController.detach();
        }
        this.g1 = null;
        super.onDestroyView();
        gW();
    }

    public MergedOriginMusicListNewStyleFragment() {
        Iterator<Integer> it = SequencesKt__SequenceBuilderKt.sequence(new MergedOriginMusicListNewStyleFragment$lunaCountCalculator$1(null)).iterator();
        this.u1 = it;
        this.v1 = it.next().intValue();
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment
    public final void ZV() {
        super.ZV();
        C1349950l7m c1349950l7m = new C1349950l7m();
        C1349920l7j c1349920l7j = new C1349920l7j(new InterfaceC1349930l7k() { // from class: X.1Avg
            @Override // X.InterfaceC1349930l7k
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1349930l7k
            public final void LIZ(int i) {
                Track track;
                OriginMusicAdapter originMusicAdapter = this.LIZ.E;
                Object objLLLLZI = null;
                if (originMusicAdapter != null) {
                    objLLLLZI = originMusicAdapter.LLLLZI(i);
                }
                if ((objLLLLZI instanceof Track) && (track = (Track) objLLLLZI) != null) {
                    this.LIZ.PV().LJII(track.getId());
                }
            }
        });
        c1349920l7j.LIZIZ = new C2199481Avv();
        c1349950l7m.a = c1349920l7j;
        this.P0 = c1349920l7j;
        FpsRecyclerView fpsRecyclerView = this.A;
        if (fpsRecyclerView != null) {
            fpsRecyclerView.addItemDecoration(c1349950l7m);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.C0XH9
    public final void showLoadEmpty() {
        OriginalMusicNewStyleModel model;
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && model.isHasMore()) {
            loadMore();
            BehaviorSubject<Integer> behaviorSubject = this.W;
            if (behaviorSubject != null) {
                behaviorSubject.onNext(3);
                return;
            }
            return;
        }
        BehaviorSubject<Integer> behaviorSubject2 = this.W;
        if (behaviorSubject2 == null) {
            return;
        }
        behaviorSubject2.onNext(2);
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment
    public final void XV() {
        String str;
        super.XV();
        IMusicListPlayerController iMusicListPlayerController = this.g1;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.stop();
            iMusicListPlayerController.detach();
        }
        this.g1 = null;
        MusicPlayerServiceController musicPlayerServiceControllerLIZJ = MusicServicePlayerControllerProvider.LIZLLL().LIZJ(true, false);
        this.g1 = musicPlayerServiceControllerLIZJ;
        if (musicPlayerServiceControllerLIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("--");
            String str2 = "personal_homepage";
            if (this.q) {
                str = "personal_homepage";
            } else {
                str = "musician_personal_homepage";
            }
            sb.append(str);
            C1337660knx c1337660knx = new C1337660knx(7, StringBuilderCache.release(sb));
            c1337660knx.LIZJ = "musician_personal_homepage";
            if (!this.q) {
                str2 = "musician_personal_homepage";
            }
            c1337660knx.LIZLLL = str2;
            IMusicListPlayerController.DefaultImpls.attach$default(musicPlayerServiceControllerLIZJ, c1337660knx, null, 2, null);
            musicPlayerServiceControllerLIZJ.LJIJJ(this.V0);
            musicPlayerServiceControllerLIZJ.c = this.V0;
        }
    }

    public final void kW() {
        int size;
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter;
        LunaOriginalMusicModel model;
        LunaOriginalMusicModel model2;
        List<Track> items;
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = this.Z;
        if (baseListPresenter2 != null && (model2 = baseListPresenter2.getModel()) != null && (items = model2.getItems()) != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (size >= this.v1 || ((baseListPresenter = this.Z) != null && (model = baseListPresenter.getModel()) != null && !model.isHasMore())) {
            mW(true);
            return;
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter3 = this.Z;
        if (baseListPresenter3 == null) {
            return;
        }
        baseListPresenter3.sendRequest(4, this.H0);
    }

    public final void lW() {
        Observable observableIo2main;
        Observable observableIo2main2;
        gW();
        this.W = BehaviorSubject.create();
        this.f11368X = BehaviorSubject.create();
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.Z;
        if (baseListPresenter != null) {
            baseListPresenter.bindModel(new LunaOriginalMusicModel());
        }
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter2 = this.I;
        if (baseListPresenter2 != null) {
            baseListPresenter2.bindModel(new OriginalMusicNewStyleModel());
        }
        Disposable disposable = this.f11369Y;
        if (disposable != null) {
            disposable.dispose();
        }
        BehaviorSubject<Integer> behaviorSubject = this.W;
        Disposable disposableSubscribe = null;
        if (behaviorSubject != null && (observableIo2main = RxExtKt.io2main(behaviorSubject)) != null) {
            BehaviorSubject<Integer> behaviorSubject2 = this.f11368X;
            if (behaviorSubject2 != null) {
                observableIo2main2 = RxExtKt.io2main(behaviorSubject2);
            } else {
                observableIo2main2 = null;
            }
            final MergedOriginMusicListNewStyleFragment$getRefreshTask$1 mergedOriginMusicListNewStyleFragment$getRefreshTask$1 = (MergedOriginMusicListNewStyleFragment$getRefreshTask$1) new Function2<Integer, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment$getRefreshTask$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(Integer num, Integer num2) {
                    Integer clipStatus = num;
                    Integer lunaStatus = num2;
                    Intrinsics.checkNotNullParameter(clipStatus, "clipStatus");
                    Intrinsics.checkNotNullParameter(lunaStatus, "lunaStatus");
                    return TuplesKt.to(clipStatus, lunaStatus);
                }
            };
            Observable observableZipWith = observableIo2main.zipWith(observableIo2main2, new BiFunction(mergedOriginMusicListNewStyleFragment$getRefreshTask$1) { // from class: X.1Avy
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(mergedOriginMusicListNewStyleFragment$getRefreshTask$1, "function");
                    this.LIZ = mergedOriginMusicListNewStyleFragment$getRefreshTask$1;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            });
            if (observableZipWith != null) {
                disposableSubscribe = observableZipWith.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS930S0100000_46(this, 664), 65), new AConsumerS131S0100000_44((Function1) new ALambdaS930S0100000_46(this, 665), 65));
            }
        }
        this.f11369Y = disposableSubscribe;
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.C0XH9
    public final void showLoadError(Exception exc) {
        BehaviorSubject<Integer> behaviorSubject = this.W;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(4);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment
    public final void WV(boolean z) {
        super.WV(z);
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.Z;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1, this.H0);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.InterfaceC1350070l7y
    public final void rI(MDMediaStruct mainMediaStruct) {
        OriginalMusicNewStyleModel model;
        Intrinsics.checkNotNullParameter(mainMediaStruct, "mainMediaStruct");
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
            model.LJIJJ(mainMediaStruct);
        }
        mW(false);
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        OriginalMusician originalMusician;
        String artistId;
        MusicCardData musicCardData;
        String artistName;
        MusicCardData musicCardData2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("original_musiciain");
            if (serializable instanceof OriginalMusician) {
                originalMusician = (OriginalMusician) serializable;
            } else {
                originalMusician = null;
            }
            String str = "";
            if (originalMusician == null || (musicCardData2 = originalMusician.musicCardData) == null || (artistId = musicCardData2.getArtistId()) == null) {
                artistId = "";
            }
            this.H0 = artistId;
            if (originalMusician != null && (musicCardData = originalMusician.musicCardData) != null && (artistName = musicCardData.getArtistName()) != null) {
                str = artistName;
            }
            this.L0 = str;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectToLunaEvent(C21642619gD c21642619gD) {
        String str;
        boolean z;
        Track track;
        Track track2;
        LunaOriginalMusicModel model;
        LunaOriginalMusicModel model2;
        String str2 = null;
        if (c21642619gD != null) {
            str2 = c21642619gD.LIZLLL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("musician_personal_homepage_");
        sb.append(hashCode());
        if (Intrinsics.areEqual(str2, StringBuilderCache.release(sb)) || c21642619gD == null || (str = c21642619gD.LIZ) == null || !Intrinsics.areEqual(c21642619gD.LIZIZ, NetMediaType.TRACK.getServerValue())) {
            return;
        }
        int i = 0;
        int i2 = 1;
        if (c21642619gD.LIZJ == 1) {
            z = true;
        } else {
            z = false;
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.Z;
        if (baseListPresenter != null && (model2 = baseListPresenter.getModel()) != null) {
            model2.LJIJJ(str, z);
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = this.Z;
        if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null) {
            model.LJIIZILJ(str, z);
        }
        OriginMusicAdapter originMusicAdapter = this.E;
        if ((originMusicAdapter instanceof C2199351Avi) && originMusicAdapter != null) {
            Iterator<Object> it = originMusicAdapter.y.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof Track) && Intrinsics.areEqual(((Track) next).getId(), str)) {
                    if (next != null) {
                        Integer numValueOf = Integer.valueOf(originMusicAdapter.y.indexOf(next));
                        if (numValueOf.intValue() >= 0) {
                            int iIntValue = numValueOf.intValue();
                            boolean z2 = next instanceof Track;
                            if (z2) {
                                Track track3 = (Track) next;
                                if (track3 != null) {
                                    track3.setCollected(z);
                                }
                                if (z2 && (track = (Track) next) != null) {
                                    if (z2 && (track2 = (Track) next) != null) {
                                        int countCollected = track2.getCountCollected();
                                        if (!z) {
                                            i2 = -1;
                                        }
                                        i = countCollected + i2;
                                    }
                                    track.setCountCollected(i);
                                }
                            }
                            originMusicAdapter.notifyItemChanged(iIntValue);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void mW(boolean z) {
        C2199351Avi c2199351Avi;
        int i;
        int i2;
        List<MDMediaStruct> listEmptyList;
        int i3;
        List<Track> listJW;
        ArrayList<Object> arrayList;
        ArrayList<Object> arrayList2;
        Boolean boolValueOf;
        OriginalMusicNewStyleModel model;
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter;
        OriginalMusicNewStyleModel model2;
        OriginalMusicNewStyleModel model3;
        ArrayList<Object> arrayList3;
        ArrayList<Object> arrayList4;
        int size;
        boolean z2;
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2;
        LunaOriginalMusicModel model4;
        LunaOriginalMusicModel model5;
        List<Track> items;
        if (isViewValid()) {
            FpsRecyclerView fpsRecyclerView = this.A;
            int i4 = 0;
            if (fpsRecyclerView != null) {
                fpsRecyclerView.setVisibility(0);
            }
            OriginMusicAdapter originMusicAdapter = this.E;
            C2194581Ao1 current = null;
            if (originMusicAdapter instanceof C2199351Avi) {
                c2199351Avi = (C2199351Avi) originMusicAdapter;
            } else {
                c2199351Avi = null;
            }
            if (c2199351Avi != null) {
                C1758780vlB c1758780vlB = new C1758780vlB(false, false);
                BaseListPresenter<LunaOriginalMusicModel> baseListPresenter3 = this.Z;
                if (baseListPresenter3 != null && (model5 = baseListPresenter3.getModel()) != null && (items = model5.getItems()) != null) {
                    size = items.size();
                } else {
                    size = 0;
                }
                if (size > this.v1 || ((baseListPresenter2 = this.Z) != null && (model4 = baseListPresenter2.getModel()) != null && model4.isHasMore())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!Boolean.valueOf(z2).booleanValue()) {
                    c1758780vlB = null;
                }
                c2199351Avi.C = c1758780vlB;
            }
            OriginMusicAdapter originMusicAdapter2 = this.E;
            if (originMusicAdapter2 != null && (arrayList4 = originMusicAdapter2.y) != null && !arrayList4.isEmpty()) {
                Iterator<Object> it = arrayList4.iterator();
                i = 0;
                while (it.hasNext()) {
                    if ((it.next() instanceof Track) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                i = 0;
            }
            Integer numValueOf = Integer.valueOf(i);
            OriginMusicAdapter originMusicAdapter3 = this.E;
            if (originMusicAdapter3 != null && (arrayList3 = originMusicAdapter3.y) != null && !arrayList3.isEmpty()) {
                Iterator<Object> it2 = arrayList3.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if ((it2.next() instanceof MDMediaStruct) && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                i2 = 0;
            }
            Pair pair = TuplesKt.to(numValueOf, Integer.valueOf(i2));
            BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter4 = this.I;
            if (baseListPresenter4 == null || (model3 = baseListPresenter4.getModel()) == null || (listEmptyList = model3.getItems()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty() && (baseListPresenter = this.I) != null && (model2 = baseListPresenter.getModel()) != null && !model2.isHasMore()) {
                OriginMusicAdapter originMusicAdapter4 = this.E;
                if (originMusicAdapter4 != null) {
                    originMusicAdapter4.LLLLL();
                }
                OriginMusicAdapter originMusicAdapter5 = this.E;
                if (originMusicAdapter5 != null) {
                    originMusicAdapter5.setShowFooter(false);
                }
            }
            List<Track> listJW2 = jW();
            if (listJW2 == null) {
                listJW2 = CollectionsKt__CollectionsKt.emptyList();
            }
            OriginMusicAdapter originMusicAdapter6 = this.E;
            if (originMusicAdapter6 != null) {
                PerformanceInfoList performanceInfoListTV = TV();
                BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter5 = this.I;
                if (baseListPresenter5 != null && (model = baseListPresenter5.getModel()) != null) {
                    boolValueOf = Boolean.valueOf(model.isHasMore());
                } else {
                    boolValueOf = null;
                }
                originMusicAdapter6.LLLLZLLLI(performanceInfoListTV, listEmptyList, "refresh", true, listJW2, boolValueOf);
            }
            OriginMusicAdapter originMusicAdapter7 = this.E;
            if (originMusicAdapter7 != null && (arrayList2 = originMusicAdapter7.y) != null && !arrayList2.isEmpty()) {
                Iterator<Object> it3 = arrayList2.iterator();
                i3 = 0;
                while (it3.hasNext()) {
                    if ((it3.next() instanceof Track) && (i3 = i3 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                i3 = 0;
            }
            Integer numValueOf2 = Integer.valueOf(i3);
            OriginMusicAdapter originMusicAdapter8 = this.E;
            if (originMusicAdapter8 != null && (arrayList = originMusicAdapter8.y) != null && !arrayList.isEmpty()) {
                Iterator<Object> it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    if ((it4.next() instanceof MDMediaStruct) && (i4 = i4 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            Pair pair2 = TuplesKt.to(numValueOf2, Integer.valueOf(i4));
            ALog.i(y1, "updateList (luna count to clip count): " + pair + " -> " + pair2);
            if (z && (listJW = jW()) != null) {
                IMusicListPlayerController iMusicListPlayerController = this.g1;
                if (iMusicListPlayerController != null) {
                    current = iMusicListPlayerController.getCurrent();
                }
                IMusicListPlayerController iMusicListPlayerController2 = this.g1;
                if (iMusicListPlayerController2 != null) {
                    IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController2, listJW, C2189241AfP.LJII, current, "musician_homepage", null, 16, null);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.C0XH9
    public final void onLoadMoreResult(List<MDMediaStruct> list, boolean z) {
        super.onLoadMoreResult(list, z);
        if (isViewValid()) {
            mW(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment, X.C0XH9
    public final void onRefreshResult(List<MDMediaStruct> list, boolean z) {
        BehaviorSubject<Integer> behaviorSubject = this.W;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(3);
        }
    }

    public final void hW(FragmentActivity fragmentActivity, Track track) {
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        String curUserId = AccountProxyService.userService().getCurUserId();
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        String nickname = AccountProxyService.userService().getCurUser().getNickname();
        TabInfo tabInfo = TabInfo.DSP_MY_COLLECTION;
        EnterMiniMethod.Companion.getClass();
        iDspHelperLJIIJ.LIZLLL(fragmentActivity, curUserId, curSecUserId, nickname, tabInfo, null, fW(track, EnterMiniMethod.MUSICIAN_FAV_POP), true, null, MediaResourceType.TRACK, null);
    }

    @Override // X.AnonymousClass0593
    public final void na(Track track, C2198181Atp action) {
        String nameSpace;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(action, "action");
        IMusicListPlayerController iMusicListPlayerController = this.g1;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.LJIIJJI(track.getId());
        }
        IDspHelper iDspHelper = (IDspHelper) this.M.getValue();
        if (iDspHelper != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            IMusicListPlayerController iMusicListPlayerController2 = this.g1;
            if (iMusicListPlayerController2 != null) {
                nameSpace = iMusicListPlayerController2.getNameSpace();
            } else {
                nameSpace = null;
            }
            C2199381Avl c2199381Avl = this.V0;
            EnterMiniMethod.Companion.getClass();
            iDspHelper.openDspPlayPage(contextRequireContext, nameSpace, c2199381Avl, c2199381Avl, fW(track, EnterMiniMethod.MUSICIAN_MUSIC_TAB), true);
        }
        PV().LJI(track.getId());
    }

    public final DspParam fW(Track track, EnterMiniMethod enterMiniMethod) {
        C19290610Sf c19290610SfLJIILIIL;
        String str;
        C10TZ c10tz;
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this);
        String str2 = null;
        if (c19291410SnLIZLLL != null && (c10tz = c19291410SnLIZLLL.a) != null) {
            c19290610SfLJIILIIL = c10tz.LJIILIIL();
        } else {
            c19290610SfLJIILIIL = null;
        }
        MobParam mobParam = new MobParam();
        String str3 = "personal_homepage";
        if (this.q) {
            str = "personal_homepage";
        } else {
            str = "musician_personal_homepage";
        }
        mobParam.buildPageName(str);
        if (!this.q) {
            str3 = "musician_personal_homepage";
        }
        mobParam.buildEnterFrom(str3);
        mobParam.buildQueueName("musician_personal_homepage");
        String id = track.getId();
        if (c19290610SfLJIILIIL != null) {
            str2 = c19290610SfLJIILIIL.LJIILIIL;
        }
        mobParam.buildMiniLunaEnterData(new MiniLunaEnterData("musician_personal_homepage", enterMiniMethod, id, str2));
        String string = this.L0;
        if (string.length() <= 0) {
            string = requireContext().getString(R.string.__res_0x7f116e6d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        PageParam pageParam = new PageParam();
        pageParam.buildPageTitle(string);
        pageParam.buildEnablePreload(false);
        pageParam.buildReleaseWhenExit(false);
        pageParam.buildStopWhenExit(true);
        pageParam.buildPlayWhenEnter(true);
        DspParam.CREATOR.getClass();
        C2193291Alw c2193291Alw = new C2193291Alw();
        c2193291Alw.LIZ(mobParam);
        c2193291Alw.LIZIZ(pageParam);
        return new DspParam(c2193291Alw);
    }

    @Override // X.AnonymousClass0593
    public final void tV(final Track track, final InterfaceC2199311Ave action) {
        int i;
        LunaOriginalMusicModel model;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(getActivity(), "personal_homepage_list", "personal_list", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Avr
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.tV(track, action);
                }
            });
            return;
        }
        if (this.b1) {
            return;
        }
        this.b1 = true;
        action.LLZZ();
        if (track.isCollected()) {
            i = -1;
        } else {
            i = 1;
        }
        track.setCountCollected(track.getCountCollected() + i);
        action.H(track);
        boolean zIsCollected = true ^ track.isCollected();
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.Z;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
            NetMedia netMedia = new NetMedia(track.getId(), NetMediaType.TRACK);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("musician_personal_homepage_");
            sb.append(hashCode());
            model.LJIIJJI(zIsCollected, netMedia, StringBuilderCache.release(sb), new ALambdaS36S0310000_46(track, zIsCollected, this, action, 1));
            return;
        }
        this.b1 = false;
    }
}
