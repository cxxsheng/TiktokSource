package com.ss.android.ugc.aweme.dsp.playlist.addtolist;

import X.AbstractActivityC2192071Ajy;
import X.AbstractC1334170kiK;
import X.C0XNL;
import X.C1169804b7;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1422405al;
import X.C19883912kE;
import X.C2189341AfZ;
import X.C2189431Afi;
import X.C2190031Agg;
import X.C2190471AhO;
import X.C2190501AhR;
import X.C2190601Ahb;
import X.C2194091AnE;
import X.C2194861AoT;
import X.InterfaceC1422005ah;
import X.InterfaceC1512505pI;
import X.InterfaceC2190141Agr;
import X.InterfaceC411250Fxg;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import Y.AObserverS273S0100000_46;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.action.PlayListMusicActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.addtolist.AddToPlaylistActivity;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS126S1200000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS72S1300000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class AddToPlaylistActivity extends AbstractActivityC2192071Ajy implements View.OnClickListener, InterfaceC1512505pI, InterfaceC1422005ah {
    public static final /* synthetic */ int k = 0;
    public Map<Integer, View> g = new LinkedHashMap();
    public C2190471AhO h;
    public List<DspMusicItemStruct> i;
    public MusicLoadingDialog j;

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        return (PageContext) getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
    }

    @Override // X.InterfaceC1422005ah
    public final boolean useMiniLuna() {
        C2190471AhO c2190471AhO = this.h;
        if (c2190471AhO != null && c2190471AhO.n) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        MusicLoadingDialog musicLoadingDialog = this.j;
        if (musicLoadingDialog != null) {
            musicLoadingDialog.dismiss();
        }
        ImmersionBar.with(this).destroy();
        super.onDestroy();
        C2190501AhR.LIZ = null;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.addtolist.AddToPlaylistActivity", "com_ss_android_ugc_aweme_dsp_playlist_addtolist_AddToPlaylistActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.addtolist.AddToPlaylistActivity", "com_ss_android_ugc_aweme_dsp_playlist_addtolist_AddToPlaylistActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1422005ah
    public final void LJJLIIIJILLIZJL() {
        C2190031Agg.LIZ(MusicPlaylistCreateBottomDialog.Companion, new InterfaceC2190141Agr() { // from class: X.1AhP
            @Override // X.InterfaceC2190141Agr
            public final void LIZ(SongListInfo songListInfo, MusicPlaylistCreateResponse musicPlaylistCreateResponse) {
                Integer numValueOf;
                String str;
                Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
                Intrinsics.checkNotNullParameter(musicPlaylistCreateResponse, "musicPlaylistCreateResponse");
                AddToPlaylistActivity addToPlaylistActivity = this.LIZ;
                C2190471AhO c2190471AhO = addToPlaylistActivity.h;
                String str2 = "";
                if (c2190471AhO != null) {
                    List<DspMusicItemStruct> list = addToPlaylistActivity.i;
                    if (list != null) {
                        numValueOf = Integer.valueOf(((ArrayList) list).size());
                    } else {
                        numValueOf = null;
                    }
                    c2190471AhO.f.postValue(new Triple<>(songListInfo, null, Boolean.TRUE));
                    if (!c2190471AhO.n) {
                        String id = songListInfo.getId();
                        if (id == null) {
                            id = "";
                        }
                        String str3 = c2190471AhO.k;
                        if (songListInfo.getSongCount() <= 0) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        MusicLoggerUtil.LJJIIZ(id, str3, str, "dsp_collection", c2190471AhO.l, numValueOf, true, null, null, 384);
                    }
                }
                C2190471AhO c2190471AhO2 = this.LIZ.h;
                if (c2190471AhO2 != null) {
                    String id2 = songListInfo.getId();
                    if (id2 != null) {
                        str2 = id2;
                    }
                    List<DspMusicItemStruct> listEmptyList = this.LIZ.i;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c2190471AhO2.Zk1(str2, listEmptyList, true);
                }
            }
        }, this.i, "dsp_collection", getIntent().getStringExtra("enter_method"), this.c, getIntent().getStringExtra("queue_name"), null, null, null, null, getIntent().getBooleanExtra("mini_luna", false), 960).show(getSupportFragmentManager(), "MusicPlaylistAddToActivity");
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        RecyclerView.Adapter adapter;
        AbstractC1334170kiK abstractC1334170kiK;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.weh);
        String string = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof AbstractC1334170kiK) && (abstractC1334170kiK = (AbstractC1334170kiK) adapter) != null) {
            abstractC1334170kiK.showLoadMoreLoading();
        }
        C2190471AhO c2190471AhO = this.h;
        if (c2190471AhO != null) {
            if (c2190471AhO.n) {
                if (Intrinsics.areEqual(c2190471AhO.h, Boolean.TRUE)) {
                    C2194861AoT c2194861AoT = LunaRepository.LIZ;
                    Long l = c2190471AhO.j;
                    if (l != null) {
                        string = l.toString();
                    }
                    Disposable disposableSubscribe = LunaRepository.LIZJ(string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2190471AhO, 277), 51), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2190471AhO, 278), 51));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C2189431Afi.LIZ(disposableSubscribe, c2190471AhO);
                    return;
                }
                c2190471AhO.d.postValue(null);
                return;
            }
            if (Intrinsics.areEqual(c2190471AhO.h, Boolean.TRUE)) {
                Disposable disposableSubscribe2 = C19883912kE.LIZ.getMixedSongList(c2190471AhO.i, 10, c2190471AhO.j, 0, 0L, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2190471AhO, 275), 51), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2190471AhO, 276), 51));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe2, c2190471AhO);
                return;
            }
            c2190471AhO.d.postValue(null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            c4(this, view);
        } else {
            OperateMonitor.onClick(view, AddToPlaylistActivity.class.getName());
            c4(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = this.g.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public void com_ss_android_ugc_aweme_dsp_playlist_addtolist_AddToPlaylistActivity__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.k38 || numValueOf.intValue() == R.id.dwp) {
                finish();
            }
        }
    }

    @Override // X.InterfaceC1422005ah
    public final void LLLF(SongListInfo songListInfo) {
        int i;
        Observable<List<InterfaceC411250Fxg>> observableLJIIJ;
        Observable<List<InterfaceC411250Fxg>> observableSubscribeOn;
        Observable<List<InterfaceC411250Fxg>> observableObserveOn;
        Disposable disposableSubscribe;
        if (songListInfo == null) {
            return;
        }
        MusicLoadingDialog musicLoadingDialog = this.j;
        if (musicLoadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(musicLoadingDialog);
        }
        C2190471AhO c2190471AhO = this.h;
        if (c2190471AhO != null) {
            List<DspMusicItemStruct> musicItems = this.i;
            if (musicItems == null) {
                musicItems = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(musicItems, "musicItems");
            if (songListInfo.getCategory() == 1 && c2190471AhO.n) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(musicItems, 10));
                for (DspMusicItemStruct dspMusicItemStruct : musicItems) {
                    String originalId = dspMusicItemStruct.getOriginalId();
                    if (originalId == null) {
                        originalId = "";
                    }
                    arrayList.add(new C2190601Ahb(new NetMedia(originalId, dspMusicItemStruct.getMediaType()), null));
                }
                MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
                if (mediaCollectServiceLIZ != null && (observableLJIIJ = mediaCollectServiceLIZ.LJIIJ(arrayList)) != null && (observableSubscribeOn = observableLJIIJ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(c2190471AhO, (C2190471AhO) musicItems, (List<DspMusicItemStruct>) songListInfo, (SongListInfo) 11), 51), new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46((List) musicItems, (List<DspMusicItemStruct>) c2190471AhO, (C2190471AhO) 69), 51))) != null) {
                    C2189431Afi.LIZ(disposableSubscribe, c2190471AhO);
                    return;
                }
                return;
            }
            String id = songListInfo.getId();
            if (id != null) {
                Ref.LongRef longRef = new Ref.LongRef();
                if (c2190471AhO.n) {
                    i = 100;
                } else {
                    i = 1000;
                }
                int size = musicItems.size();
                ArrayList arrayList2 = new ArrayList();
                int i2 = 0;
                while (i2 < size) {
                    int iMin = Math.min(size - i2, i) + i2;
                    arrayList2.add(musicItems.subList(i2, iMin));
                    i2 = iMin;
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(DspRepository.LIZIZ(id, PlayListMusicActionEnum.Add, (List) it.next(), 0, c2190471AhO.n).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(NitaOptAB.OPEN_ALL), 15)));
                }
                Disposable disposableSubscribe2 = Observable.zip(arrayList3, new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(longRef, 274), 15)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS72S1300000_46(c2190471AhO, (C2190471AhO) songListInfo, (SongListInfo) id, (String) musicItems, (List<DspMusicItemStruct>) 4), 51), new AConsumerS133S0100000_46((Function1) new ALambdaS126S1200000_46(c2190471AhO, (C2190471AhO) id, (String) musicItems, (List<DspMusicItemStruct>) 2), 51));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe2, c2190471AhO);
            }
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        RecyclerView.Adapter adapter;
        String name = AddToPlaylistActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d1);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        C2190471AhO c2190471AhO = (C2190471AhO) ViewModelProviders.of(this).get(C2190471AhO.class);
        PageContext pageContext = c2190471AhO.b;
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
        String stringExtra = getIntent().getStringExtra("enter_method");
        String stringExtra2 = getIntent().getStringExtra("queue_name");
        String stringExtra3 = getIntent().getStringExtra("EXTRA_KEY_PLAYLIST_ID");
        boolean booleanExtra = getIntent().getBooleanExtra("mini_luna", false);
        c2190471AhO.b = pageContext;
        c2190471AhO.i = curSecUserId;
        c2190471AhO.k = stringExtra;
        c2190471AhO.l = stringExtra2;
        c2190471AhO.f4583m = stringExtra3;
        c2190471AhO.n = booleanExtra;
        this.h = c2190471AhO;
        this.i = C2190501AhR.LIZ;
        ArrayList arrayList = new ArrayList();
        C2189341AfZ c2189341AfZ = new C2189341AfZ(new SongListInfo(null, null, new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null), 0L, null, 0, null, 0L, 0, false, null, false, false, 1, 2, null, null, null, null, null, null));
        c2189341AfZ.LIZIZ = 1;
        arrayList.add(c2189341AfZ);
        c2190471AhO.c.postValue(arrayList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.k38), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dwp), this);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.weh);
        C1422405al c1422405al = new C1422405al(this);
        c1422405al.o = this;
        recyclerView.setAdapter(c1422405al);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        this.j = new MusicLoadingDialog(this, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.weh);
        C1422405al c1422405al2 = null;
        if (recyclerView2 != null) {
            adapter = recyclerView2.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof C1422405al) {
            c1422405al2 = (C1422405al) adapter;
        }
        C2190471AhO c2190471AhO2 = this.h;
        if (c2190471AhO2 != null) {
            c2190471AhO2.c.observe(this, new C1169804b7(new ALambdaS518S0200000_46(c1422405al2, c2190471AhO2, 68)));
            c2190471AhO2.d.observe(this, new AObserverS273S0100000_46(c1422405al2, 2));
            c2190471AhO2.e.observe(this, new AObserverS273S0100000_46(c1422405al2, 3));
            c2190471AhO2.f.observe(this, new C1169804b7(new ALambdaS930S0100000_46(this, 272)));
            c2190471AhO2.g.observe(this, new C1169804b7(new ALambdaS930S0100000_46(this, 273)));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AddToPlaylistActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void c4(AddToPlaylistActivity addToPlaylistActivity, View view) {
        String simpleName;
        addToPlaylistActivity.com_ss_android_ugc_aweme_dsp_playlist_addtolist_AddToPlaylistActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(addToPlaylistActivity.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.addtolist.AddToPlaylistActivity", "com_ss_android_ugc_aweme_dsp_playlist_addtolist_AddToPlaylistActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
