package com.ss.android.ugc.aweme.miniluna.collection;

import X.AbstractC2189631Ag2;
import X.AbstractC2194381Anh;
import X.C0G80;
import X.C0UOX;
import X.C0W5M;
import X.C1033520ctP;
import X.C1098904Bk;
import X.C1312104y4;
import X.C1363370lTQ;
import X.C2187561Ach;
import X.C2188081AdX;
import X.C2188531AeG;
import X.C2189291AfU;
import X.C2189391Afe;
import X.C2189431Afi;
import X.C2189441Afj;
import X.C2189461Afl;
import X.C2189511Afq;
import X.C2189961AgZ;
import X.C2189971Aga;
import X.C2190031Agg;
import X.C2190161Agt;
import X.C2190291Ah6;
import X.C2190531AhU;
import X.C2191221Aib;
import X.C2191591AjC;
import X.C2191621AjF;
import X.C2192291AkK;
import X.C2192381AkT;
import X.C2193121Alf;
import X.C2193231Alq;
import X.C2194091AnE;
import X.C2199171AvQ;
import X.C2244551CmQ;
import X.C418600GMt;
import X.C807740Vfd;
import X.InterfaceC1512505pI;
import X.InterfaceC2189521Afr;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190141Agr;
import X.InterfaceC2190251Ah2;
import X.InterfaceC2192251AkG;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS133S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guide.ui.MusicDiversionCanvasBanner;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistDetailActivity;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.MiniLunaInteractParams;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaCollectFragment;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.LunaShareCollectDialogManager;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.miniluna.idl.base.DailyPlaylistInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.CollectMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.DeleteCollectedMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackColors;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.AutoPlaylistDetailResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepositoryKt;
import com.ss.android.ugc.aweme.miniluna.util.VipQuitUtil;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS12S0120000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MDLunaCollectFragment extends AbstractC2189631Ag2 implements InterfaceC2190251Ah2, InterfaceC2190111Ago, InterfaceC2192251AkG {
    public static final int N = C1098904Bk.LIZIZ(13);

    /* renamed from: O, reason: collision with root package name */
    public static final int f11270O = C1098904Bk.LIZIZ(3);
    public View A;
    public MusicDiversionCanvasBanner B;
    public View C;
    public C0UOX D;
    public BubblePopupWindow E;
    public C2190161Agt F;
    public C2189461Afl G;
    public boolean H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11271J;
    public C2189511Afq K;
    public final C2189961AgZ L;
    public boolean M;
    public final Function0<TabInfo> p;
    public final Lazy q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11272t;
    public boolean u;
    public boolean v;
    public View w;
    public RecyclerView x;
    public final LunaUserPlaylistAdapter y;
    public final LinearLayoutManager z;

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void CV() {
        this.H = true;
    }

    @Override // X.AbstractC2189631Ag2
    public final boolean GV() {
        return true;
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniluna/collection/MDLunaCollectFragment";
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDLunaCollectFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d240d;
    }

    @Override // X.InterfaceC2190251Ah2
    public final PageContext LJIILIIL() {
        return this.e;
    }

    @Override // X.InterfaceC2192251AkG
    public final void NK() {
        dp();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final boolean wV() {
        return this.H;
    }

    public MDLunaCollectFragment() {
        this(null);
    }

    public final C2189391Afe JV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof C2189391Afe) {
            return (C2189391Afe) c1363370lTQ;
        }
        return null;
    }

    public final String getMEnterFrom() {
        return (String) this.q.getValue();
    }

    @Override // X.InterfaceC2190251Ah2
    public final void jS() {
        if (getUserVisibleHint()) {
            MiniLunaLoggerUtil.LJIILL("my_music", "my_music", this.s);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void zV() {
        super.zV();
        this.M = false;
        KV();
    }

    public final void HV() {
        int i;
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        if (zIsLogin) {
            loadData();
        }
        KV();
        View view = this.A;
        if (view != null) {
            if (zIsLogin) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    public final boolean IV() {
        C2189391Afe c2189391AfeJV = JV();
        boolean z = false;
        if (c2189391AfeJV != null) {
            C2190531AhU c2190531AhU = c2189391AfeJV.j;
            if (!c2190531AhU.LIZJ && !c2190531AhU.LJ && !c2190531AhU.LJI) {
                z = true;
            }
        }
        return !z;
    }

    public final void KV() {
        boolean z;
        int i = 0;
        if (AccountProxyService.userService().isLogin() && !this.M) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView recyclerView = this.x;
        if (recyclerView != null) {
            if (!z) {
                i = 8;
            }
            recyclerView.setVisibility(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        MediaCollectService mediaCollectServiceLIZ;
        super.onDestroy();
        C2188081AdX.LIZIZ(this);
        C2189511Afq c2189511Afq = this.K;
        if (c2189511Afq != null && (mediaCollectServiceLIZ = C2194091AnE.LIZ()) != null) {
            mediaCollectServiceLIZ.LJ.remove(c2189511Afq);
        }
        AccountProxyService.userService().removeUserChangeListener(this.L);
    }

    @Override // X.InterfaceC2190251Ah2
    public final void rf() {
        MiniLunaLoggerUtil.LJIJJ(C2189291AfU.LIZ(this.e, DspType.MINI), new C2193121Alf(DiversionFromAction.BUTTON, DirectToLunaType.BUTTON, null, null, 28), null);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final HashMap<String, String> xV() {
        HashMap<String, String> map = new HashMap<>();
        String str = this.s;
        if (str == null) {
            str = "";
        }
        map.put("group_id", str);
        map.put("group_type", "user");
        return map;
    }

    @Override // X.InterfaceC2190251Ah2
    public final void LJJLIIIJILLIZJL() {
        C2190031Agg.LIZ(MusicPlaylistCreateBottomDialog.Companion, new InterfaceC2190141Agr() { // from class: X.1Ade
            @Override // X.InterfaceC2190141Agr
            public final void LIZ(SongListInfo songListInfo, MusicPlaylistCreateResponse musicPlaylistCreateResponse) {
                PageContext pageContextLIZ;
                Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
                Intrinsics.checkNotNullParameter(musicPlaylistCreateResponse, "musicPlaylistCreateResponse");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116063).show();
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                String id = songListInfo.getId();
                int category = songListInfo.getCategory();
                PageContext pageContext = this.LIZ.e;
                String uid = null;
                if (pageContext != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ = C2191591AjC.LIZ(pageContext);
                    MDLunaCollectFragment mDLunaCollectFragment = this.LIZ;
                    MobParam mobParam = pageContextLIZ.c;
                    if (mobParam != null) {
                        mobParam.setQueueName(MusicLoggerUtil.LJIIJ(songListInfo, true));
                    }
                    MobParam mobParam2 = pageContextLIZ.c;
                    if (mobParam2 != null) {
                        mobParam2.setEnterFrom(mDLunaCollectFragment.getMEnterFrom());
                    }
                    MobParam mobParam3 = pageContextLIZ.c;
                    if (mobParam3 != null) {
                        mobParam3.setEnterMethod("create_card");
                    }
                } else {
                    pageContextLIZ = null;
                }
                SongListInfo songListInfo2 = musicPlaylistCreateResponse.getSongListInfo();
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null) {
                    uid = ownerInfo.getUid();
                }
                C2187561Ach.LIZ(activity, id, category, pageContextLIZ, songListInfo2, uid, 1, true, null, 1664);
            }
        }, null, getMEnterFrom(), "create_card", this.e, null, null, null, null, null, true, 994).show(getParentFragmentManager(), "MusicPlaylistCreateBottomDialog");
    }

    @Override // X.InterfaceC2190251Ah2
    public final void bw() {
        MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil = MiniLunaGuideUseLunaUtil.LIZ;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_COLLECT_BANNER);
        DiversionFromAction diversionFromAction = DiversionFromAction.BUTTON;
        MiniLunaGuideUseLunaUtil.LIZIZ(miniLunaGuideUseLunaUtil, guideUseLunaSceneLIZ, new C2193231Alq(diversionFromAction.getFrom()), false, 12);
        MiniLunaLoggerUtil.LJIILJJIL("my_music", "my_music", this.s);
        MiniLunaLoggerUtil.LJIJI(C2189291AfU.LIZ(this.e, DspType.MINI), new C2193121Alf(diversionFromAction, DirectToLunaType.BUTTON, DirectToLunaClickArea.CONFIRM, null, 24), null);
    }

    @Override // X.InterfaceC2190251Ah2
    public final void jP() {
        MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil = MiniLunaGuideUseLunaUtil.LIZ;
        DiversionFromAction diversionFromAction = DiversionFromAction.BUTTON;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_COLLECT_BANNER);
        Context activity = getActivity();
        if (activity == null) {
            activity = AppContextManager.INSTANCE.getApplicationContext();
        }
        PageContext pageContext = this.e;
        GuideUseLunaDialogScene.Companion.getClass();
        GuideUseLunaDialogScene guideUseLunaDialogScene = GuideUseLunaDialogScene.MINI_COVER_ANCHOR;
        miniLunaGuideUseLunaUtil.getClass();
        MiniLunaGuideUseLunaUtil.LIZLLL(diversionFromAction, guideUseLunaSceneLIZ, guideUseLunaDialogScene, activity, null, pageContext, null, false, false, null, null);
        MiniLunaLoggerUtil.LJIILJJIL("my_music", "my_music", this.s);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        ViewModel viewModel = ViewModelProviders.of(requireActivity()).get((Class<ViewModel>) C2189391Afe.class);
        BaseUserPlaylistViewModel baseUserPlaylistViewModel = (BaseUserPlaylistViewModel) viewModel;
        baseUserPlaylistViewModel.al1(this.d);
        baseUserPlaylistViewModel.i = getMEnterFrom();
        baseUserPlaylistViewModel.h = this.r;
        baseUserPlaylistViewModel.b = this.e;
        return (C1363370lTQ) viewModel;
    }

    public final void loadData() {
        if (IV() && this.d != null) {
            this.y.showLoadMoreLoading();
            C2189391Afe c2189391AfeJV = JV();
            if (c2189391AfeJV != null) {
                boolean z = this.f11272t;
                boolean z2 = this.u;
                Observable observableLIZ = C2190531AhU.LIZ(c2189391AfeJV.j, "");
                if (observableLIZ != null) {
                    if (z && !z2) {
                        c2189391AfeJV.d.postValue(Boolean.TRUE);
                    }
                    Disposable disposableSubscribe = observableLIZ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS12S0120000_46(z, z2, c2189391AfeJV, 2), 82), new AConsumerS133S0100000_46((Function1) new ALambdaS12S0120000_46(z, z2, c2189391AfeJV, 3), 82));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C2189431Afi.LIZ(disposableSubscribe, c2189391AfeJV);
                }
            }
            this.f11272t = false;
        }
    }

    @Override // X.InterfaceC2192251AkG
    public final void dp() {
        Object second;
        Serializable serializable;
        TabInfo tabInfo;
        Pair pair = new Pair(JV(), this.I.getValue());
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            LunaShareCollectDialogManager lunaShareCollectDialogManager = (LunaShareCollectDialogManager) second;
            C1363370lTQ viewModel = (C1363370lTQ) first;
            Context context = getContext();
            MDPageKey mDPageKey = this.d;
            Bundle arguments = getArguments();
            DiversionEntranceParam diversionEntranceParam = null;
            if (arguments != null) {
                serializable = arguments.getSerializable("tab_info");
            } else {
                serializable = null;
            }
            if (serializable instanceof TabInfo) {
                tabInfo = (TabInfo) serializable;
            } else {
                tabInfo = null;
            }
            MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(this.e);
            PageContext pageContext = this.e;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
            }
            Function0<TabInfo> function0 = this.p;
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            lunaShareCollectDialogManager.a = context;
            lunaShareCollectDialogManager.b = mDPageKey;
            lunaShareCollectDialogManager.c = viewModel;
            lunaShareCollectDialogManager.d = tabInfo;
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                lunaShareCollectDialogManager.e = NativeProviderFactory.providerNativeStorage(applicationContext);
            }
            lunaShareCollectDialogManager.f = miniLunaEnterDataLIZJ;
            lunaShareCollectDialogManager.g = diversionEntranceParam;
            lunaShareCollectDialogManager.h = function0;
            MDPageKey mDPageKey2 = lunaShareCollectDialogManager.b;
            if (mDPageKey2 != null) {
                Intrinsics.checkNotNull(mDPageKey2);
                if (TextUtils.equals(C2191621AjF.LIZJ(mDPageKey2).LJ, AccountProxyService.userService().getCurSecUserId())) {
                    C2244551CmQ<C0G80<PushSettings>, C0W5M> c2244551CmQProvidePushSettingFetchPresenter = SettingServiceImpl.LIZ().providePushSettingFetchPresenter();
                    c2244551CmQProvidePushSettingFetchPresenter.LJJ(lunaShareCollectDialogManager);
                    c2244551CmQProvidePushSettingFetchPresenter.sendRequest(new Object[0]);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Afq, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        C2189391Afe c2189391AfeJV = JV();
        if (c2189391AfeJV != null) {
            c2189391AfeJV.c.observe(this, new C1312104y4(new ALambdaS930S0100000_46(this, 527)));
            c2189391AfeJV.d.observe(this, new C1312104y4(new ALambdaS930S0100000_46(this, 528)));
            c2189391AfeJV.n.observe(this, new C1312104y4(new ALambdaS890S0100000_6(this, 697)));
            c2189391AfeJV.e.observe(this, new C1312104y4(new ALambdaS890S0100000_6(this, 698)));
            c2189391AfeJV.k.observe(this, new C1312104y4(new ALambdaS930S0100000_46(this, 529)));
        }
        C2189461Afl c2189461Afl = this.G;
        if (c2189461Afl != null) {
            c2189461Afl.i.observe(this, new C1312104y4(new ALambdaS930S0100000_46(this, 530)));
        }
        ?? r1 = new InterfaceC2189521Afr() { // from class: X.1Afq
            @Override // X.InterfaceC2189521Afr
            public final void LIZ(DeleteCollectedMediaResponse collectMediaResponse, List<? extends IPlayable> itemList) {
                Intrinsics.checkNotNullParameter(collectMediaResponse, "collectMediaResponse");
                Intrinsics.checkNotNullParameter(itemList, "itemList");
                NetPlaylist netPlaylistLJJLIIIJLLLLLLLZ = collectMediaResponse.LJJLIIIJLLLLLLLZ();
                if (netPlaylistLJJLIIIJLLLLLLLZ != null) {
                    this.LIZ.y.LLLLLZIL(C2190661Ahh.LJII(netPlaylistLJJLIIIJLLLLLLLZ));
                }
            }

            @Override // X.InterfaceC2189521Afr
            public final void LIZIZ(CollectMediaResponse collectMediaResponse, List<? extends IPlayable> itemList) {
                Intrinsics.checkNotNullParameter(collectMediaResponse, "collectMediaResponse");
                Intrinsics.checkNotNullParameter(itemList, "itemList");
                NetPlaylist netPlaylistLJJLIIIJLLLLLLLZ = collectMediaResponse.LJJLIIIJLLLLLLLZ();
                if (netPlaylistLJJLIIIJLLLLLLLZ != null) {
                    this.LIZ.y.LLLLLZIL(C2190661Ahh.LJII(netPlaylistLJJLIIIJLLLLLLLZ));
                }
            }
        };
        this.K = r1;
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            mediaCollectServiceLIZ.LJ.add(r1);
        }
        AccountProxyService.userService().addUserChangeListener(this.L);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        boolean z;
        boolean z2;
        DiversionEntranceParam diversionEntranceParam;
        int i;
        super.onResume();
        boolean zLJIL = GuideUseLunaUtils.LJIL(false);
        ILunaPayService iLunaPayService = (ILunaPayService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILunaPayService.class));
        if (iLunaPayService != null && iLunaPayService.LJ()) {
            z = true;
        } else {
            z = false;
        }
        MusicDiversionCanvasBanner musicDiversionCanvasBanner = this.B;
        if (musicDiversionCanvasBanner != null) {
            if (zLJIL) {
                i = 8;
            } else {
                i = 0;
            }
            musicDiversionCanvasBanner.setVisibility(i);
        }
        LunaUserPlaylistAdapter lunaUserPlaylistAdapter = this.y;
        if ((zLJIL || DisableMiniDiversion.LIZIZ()) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!lunaUserPlaylistAdapter.w.isEmpty()) {
            if (!z2) {
                if (CollectionsKt___CollectionsKt.firstOrNull((List) lunaUserPlaylistAdapter.w) instanceof C2190291Ah6) {
                    lunaUserPlaylistAdapter.w.remove(0);
                    lunaUserPlaylistAdapter.notifyItemRemoved(0);
                }
            } else if (!(CollectionsKt___CollectionsKt.firstOrNull((List) lunaUserPlaylistAdapter.w) instanceof C2190291Ah6)) {
                lunaUserPlaylistAdapter.w.add(0, new C2190291Ah6());
                lunaUserPlaylistAdapter.notifyItemInserted(0);
            }
        }
        VipQuitUtil.d.getValue().LIZ(true);
        if (getUserVisibleHint()) {
            TabInfo tabInfo = TabInfo.DSP_MY_COLLECTION;
            PageContext pageContext = this.e;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
            } else {
                diversionEntranceParam = null;
            }
            MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(pageContext);
            C2192291AkK c2192291AkK = MiniLunaPage.Companion;
            PageContext pageContext2 = this.e;
            c2192291AkK.getClass();
            MiniLunaPage miniLunaPageLIZ = C2192291AkK.LIZ(pageContext2);
            C2192381AkT c2192381AkT = MiniLunaSceneName.Companion;
            PageContext pageContext3 = this.e;
            c2192381AkT.getClass();
            MusicLoggerUtil.LJJJI(tabInfo, diversionEntranceParam, miniLunaEnterDataLIZJ, miniLunaPageLIZ, C2192381AkT.LIZIZ(pageContext3), null);
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        this.y.LLLLLZ(playlistId, true);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void FV(View.OnClickListener onClickListener) {
        super.FV(onClickListener);
        this.M = true;
        KV();
    }

    @Override // X.InterfaceC2190251Ah2
    public final void uq(C0UOX position) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (getUserVisibleHint()) {
            NV(position.LIZ, position.LIZIZ);
        } else {
            this.D = position;
        }
    }

    @Override // X.InterfaceC2190251Ah2
    public final void dn(SongListInfo songListInfo) throws Resources.NotFoundException {
        String secUid;
        SongListOwnerInfo ownerInfo;
        SongListPermission permission;
        boolean z = false;
        if (songListInfo != null && (permission = songListInfo.getPermission()) != null && permission.getDeleteEnable()) {
            z = true;
        }
        if (!z) {
            if (songListInfo != null && (ownerInfo = songListInfo.getOwnerInfo()) != null) {
                secUid = ownerInfo.getSecUid();
            } else {
                secUid = null;
            }
            if (TextUtils.equals(secUid, AccountProxyService.userService().getCurSecUserId())) {
                return;
            }
        }
        MV(getResources().getString(R.string.__res_0x7f116091), null, null, songListInfo);
    }

    @Override // X.InterfaceC2190251Ah2
    public final boolean uh(int i) {
        PageContext pageContext;
        MiniLunaInteractParams miniLunaInteractParams;
        Integer highlightPlaylistType;
        Lazy lazy = MusicKVUtils.LIZ;
        if (((Boolean) MusicKVUtils.LIZLLL("key_has_show_playlist_highlight", Boolean.FALSE)).booleanValue() || (pageContext = this.e) == null || (miniLunaInteractParams = pageContext.h) == null || (highlightPlaylistType = miniLunaInteractParams.getHighlightPlaylistType()) == null || i != highlightPlaylistType.intValue()) {
            return false;
        }
        MusicKVUtils.LJI(Boolean.TRUE, "key_has_show_playlist_highlight");
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1AgZ] */
    public MDLunaCollectFragment(Function0<? extends TabInfo> function0) {
        MiniLunaSceneName.Companion.getClass();
        MiniLunaSceneName miniLunaSceneName = MiniLunaSceneName.LIBRARY;
        MiniLunaPage.Companion.getClass();
        super(new Page(miniLunaSceneName, MiniLunaPage.LIBRARY, null));
        this.p = function0;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(375));
        this.f11272t = true;
        this.y = new LunaUserPlaylistAdapter(this);
        this.z = new LinearLayoutManager(getContext());
        this.H = true;
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(376));
        this.f11271J = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 843));
        this.L = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1AgZ
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MDLunaCollectFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                this.a.HV();
                Disposable disposableLIZ = LunaRepositoryKt.LIZ();
                C2189391Afe c2189391AfeJV = this.a.JV();
                if (c2189391AfeJV != null && disposableLIZ != null) {
                    C2189431Afi.LIZ(disposableLIZ, c2189391AfeJV);
                }
            }
        };
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    @Deprecated(message = "Deprecated in Java")
    public final void setUserVisibleHint(boolean z) {
        View viewFindViewByPosition;
        DiversionEntranceParam diversionEntranceParam;
        boolean userVisibleHint = getUserVisibleHint();
        super.setUserVisibleHint(z);
        if (z && isAdded()) {
            C0UOX c0uox = this.D;
            if (c0uox != null) {
                NV(c0uox.LIZ, c0uox.LIZIZ);
                this.D = null;
            }
            TabInfo tabInfo = TabInfo.DSP_MY_COLLECTION;
            PageContext pageContext = this.e;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
            } else {
                diversionEntranceParam = null;
            }
            MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(pageContext);
            C2192291AkK c2192291AkK = MiniLunaPage.Companion;
            PageContext pageContext2 = this.e;
            c2192291AkK.getClass();
            MiniLunaPage miniLunaPageLIZ = C2192291AkK.LIZ(pageContext2);
            C2192381AkT c2192381AkT = MiniLunaSceneName.Companion;
            PageContext pageContext3 = this.e;
            c2192381AkT.getClass();
            MusicLoggerUtil.LJJJI(tabInfo, diversionEntranceParam, miniLunaEnterDataLIZJ, miniLunaPageLIZ, C2192381AkT.LIZIZ(pageContext3), null);
        }
        C2189461Afl c2189461Afl = this.G;
        if (c2189461Afl != null) {
            c2189461Afl.c = z;
        }
        if (!userVisibleHint && z) {
            LinearLayoutManager linearLayoutManager = this.z;
            if ((linearLayoutManager instanceof LinearLayoutManager) && linearLayoutManager != null && (viewFindViewByPosition = linearLayoutManager.findViewByPosition(linearLayoutManager.findFirstVisibleItemPosition())) != null && viewFindViewByPosition.getId() == R.id.p_4_res_0x7f0a6be3) {
                MiniLunaLoggerUtil.LJIILL("my_music", "my_music", this.s);
            }
        }
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        int i;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gm_);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.x = recyclerView;
        if (recyclerView != null) {
            LunaUserPlaylistAdapter lunaUserPlaylistAdapter = this.y;
            lunaUserPlaylistAdapter.o = new InterfaceC1512505pI() { // from class: X.1Agb
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    if (!this.a.IV()) {
                        this.a.y.LLLLLLLLLL();
                        return;
                    }
                    MDLunaCollectFragment mDLunaCollectFragment = this.a;
                    if (mDLunaCollectFragment.d == null) {
                        return;
                    }
                    mDLunaCollectFragment.loadData();
                }
            };
            recyclerView.setAdapter(lunaUserPlaylistAdapter);
        }
        RecyclerView recyclerView2 = this.x;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.z);
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(getContext()) + ((int) UIUtils.dip2Px(getContext(), 44.0f));
        RecyclerView recyclerView3 = this.x;
        FrameLayout.LayoutParams layoutParams3 = null;
        if (recyclerView3 != null) {
            ViewGroup.LayoutParams layoutParams4 = recyclerView3.getLayoutParams();
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams2.topMargin = statusBarHeight;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, layoutParams2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.odx);
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams5) != null) {
                layoutParams.topMargin = statusBarHeight;
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2m2_res_0x7f0aba19);
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 790));
        }
        MusicDiversionCanvasBanner musicDiversionCanvasBanner = (MusicDiversionCanvasBanner) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_8_res_0x7f0a2c8e);
        this.B = musicDiversionCanvasBanner;
        if (musicDiversionCanvasBanner != null) {
            C2189971Aga c2189971AgaLIZ = C807740Vfd.LIZ();
            String strLJIIJ = c2189971AgaLIZ.LJIIJ();
            if (strLJIIJ == null) {
                strLJIIJ = "去下载";
            }
            String strLJIIL = c2189971AgaLIZ.LJIIL();
            if (strLJIIL == null) {
                strLJIIL = "下载汽水音乐，免费送 VIP";
            }
            String strLJIIJJI = c2189971AgaLIZ.LJIIJJI();
            if (strLJIIJJI == null) {
                strLJIIJJI = "畅听更多高品质歌曲";
            }
            musicDiversionCanvasBanner.bindData(new C1033520ctP(strLJIIJ, strLJIIL, strLJIIJJI));
            musicDiversionCanvasBanner.bindDiversionClick(new ACListenerS40S0100000_2(this, 3153));
        }
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        KV();
        View view2 = this.A;
        if (view2 != null) {
            if (zIsLogin) {
                i = 8;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        BehaviorSubject<AutoPlaylistDetailResponse> behaviorSubject;
        Disposable disposableSubscribe;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        super.onCreate(bundle);
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null) {
            this.s = C2191621AjF.LIZJ(mDPageKey).LIZLLL;
            C2191621AjF.LIZJ(mDPageKey).getClass();
            C2191621AjF.LIZLLL(mDPageKey);
        }
        this.r = "my_music";
        HV();
        C2189461Afl c2189461Afl = (C2189461Afl) ViewModelProviders.of(requireActivity()).get(C2189461Afl.class);
        MDPageKey mDPageKey2 = this.d;
        C2189391Afe c2189391AfeJV = JV();
        if (c2189391AfeJV != null && (mutableLiveData = c2189391AfeJV.d) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = true;
        }
        boolean userVisibleHint = getUserVisibleHint();
        c2189461Afl.d = mDPageKey2;
        c2189461Afl.c = userVisibleHint;
        if (mDPageKey2 != null) {
            c2189461Afl.f = TextUtils.equals(C2191621AjF.LIZJ(mDPageKey2).LJ, AccountProxyService.userService().getCurSecUserId());
        }
        c2189461Afl.g = zBooleanValue;
        AbstractC2194381Anh abstractC2194381AnhZk1 = c2189461Afl.Zk1();
        if (abstractC2194381AnhZk1 != null) {
            abstractC2194381AnhZk1.LJIJ(c2189461Afl);
        }
        AbstractC2194381Anh abstractC2194381AnhZk12 = c2189461Afl.Zk1();
        if (abstractC2194381AnhZk12 != null) {
            abstractC2194381AnhZk12.addMusicQueueListener(c2189461Afl);
        }
        EventBusWrapper.register(c2189461Afl);
        MDPageKey mDPageKey3 = c2189461Afl.d;
        if (mDPageKey3 != null && (behaviorSubject = C2191621AjF.LIZJ(mDPageKey3).LJIIIIZZ) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2189461Afl, 520), 81), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(439), 81))) != null) {
            C2189431Afi.LIZ(disposableSubscribe, c2189461Afl);
        }
        c2189461Afl.b = this.e;
        this.G = c2189461Afl;
        C2188081AdX.LIZ(this);
    }

    @Override // X.InterfaceC2190251Ah2
    public final void LLLF(SongListInfo songListInfo) throws Resources.NotFoundException {
        String str;
        int i;
        Object second;
        PageContext pageContextLIZ;
        final boolean z;
        final boolean zBooleanValue;
        PageContext pageContextLIZ2;
        MiniLunaPageParams miniLunaPageParams;
        C2191221Aib c2191221AibLIZLLL;
        AbstractC2194381Anh abstractC2194381AnhLIZ;
        Boolean boolValueOf;
        String id;
        AbstractC2194381Anh abstractC2194381AnhLIZ2;
        DspPlaylist dspPlaylistLJIILIIL;
        if (songListInfo == null) {
            return;
        }
        boolean z2 = true;
        int i2 = 0;
        String uid = null;
        DailyPlaylistInfo dailyPlaylistInfo = null;
        if (songListInfo.isInvalid()) {
            SongListStatusInfo statusInfo = songListInfo.getStatusInfo();
            if (statusInfo == null || statusInfo.getStatus() != 8) {
                z2 = false;
            }
            if (z2) {
                MV(getResources().getString(R.string.__res_0x7f116068), Integer.valueOf(R.string.__res_0x7f11608e), Integer.valueOf(R.string.__res_0x7f1160a2), songListInfo);
                return;
            } else if (songListInfo.getPrivacyStatus() == 0) {
                MV(getResources().getString(R.string.__res_0x7f1160a0), Integer.valueOf(R.string.__res_0x7f11608e), Integer.valueOf(R.string.__res_0x7f1160a2), songListInfo);
                return;
            } else {
                MV(getResources().getString(R.string.__res_0x7f116067), null, null, songListInfo);
                return;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Pair pair = new Pair(activity, songListInfo.getId());
        Object first = pair.getFirst();
        String str2 = "";
        if (first == null || (second = pair.getSecond()) == null) {
            str = "";
        } else {
            String str3 = (String) second;
            Activity context = (Activity) first;
            if (C2189441Afj.LIZ(songListInfo)) {
                MDPageKey mDPageKey = this.d;
                if (mDPageKey != null) {
                    C2191221Aib c2191221AibLIZLLL2 = C2191621AjF.LIZLLL(mDPageKey);
                    if (c2191221AibLIZLLL2 != null && (abstractC2194381AnhLIZ2 = c2191221AibLIZLLL2.LIZ()) != null && (dspPlaylistLJIILIIL = abstractC2194381AnhLIZ2.LJIILIIL()) != null) {
                        id = dspPlaylistLJIILIIL.getId();
                    } else {
                        id = null;
                    }
                    z = !Intrinsics.areEqual(id, str3);
                } else {
                    z = false;
                }
                MDPageKey mDPageKey2 = this.d;
                if (mDPageKey2 != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey2)) != null && (abstractC2194381AnhLIZ = c2191221AibLIZLLL.LIZ()) != null && (boolValueOf = Boolean.valueOf(abstractC2194381AnhLIZ.LJIJJLI())) != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                NetTrackColors baseColors = songListInfo.getBaseColors();
                PageContext pageContext = this.e;
                if (pageContext != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ2 = C2191591AjC.LIZ(pageContext);
                    MobParam mobParam = pageContextLIZ2.c;
                    if (mobParam != null) {
                        mobParam.setQueueName(MusicLoggerUtil.LJIIJ(songListInfo, true));
                    }
                    MobParam mobParam2 = pageContextLIZ2.c;
                    if (mobParam2 != null) {
                        mobParam2.setEnterFrom(getMEnterFrom());
                    }
                } else {
                    pageContextLIZ2 = null;
                }
                DailyPlaylistInfo dailyPlaylistInfo2 = songListInfo.getDailyPlaylistInfo();
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.collection.MDLunaCollectFragment$onItemClick$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        MDPageKey mDPageKey3;
                        C2191221Aib c2191221AibLIZLLL3;
                        AbstractC2194381Anh abstractC2194381AnhLIZ3;
                        if (zBooleanValue && z && (mDPageKey3 = this.d) != null && (c2191221AibLIZLLL3 = C2191621AjF.LIZLLL(mDPageKey3)) != null && (abstractC2194381AnhLIZ3 = c2191221AibLIZLLL3.LIZ()) != null) {
                            abstractC2194381AnhLIZ3.pause(null);
                        }
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNullParameter(context, "context");
                Intent intent = new Intent(context, (Class<?>) DailyPlaylistDetailActivity.class);
                intent.putExtra("intent_key_playlist_id", str3);
                if (!(baseColors instanceof Parcelable)) {
                    baseColors = null;
                }
                intent.putExtra("intent_key_playlist_color", (Parcelable) baseColors);
                if (pageContextLIZ2 != null) {
                    MiniLunaPageParams miniLunaPageParams2 = pageContextLIZ2.f;
                    if (miniLunaPageParams2 != null) {
                        miniLunaPageParams = (MiniLunaPageParams) C418600GMt.LIZ(miniLunaPageParams2);
                    } else {
                        miniLunaPageParams = null;
                    }
                    pageContextLIZ2.g = miniLunaPageParams;
                } else {
                    pageContextLIZ2 = null;
                }
                intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ2);
                intent.putExtra("intent_key_is_playing", zBooleanValue);
                intent.putExtra("intent_key_is_root", z);
                if (dailyPlaylistInfo2 instanceof Parcelable) {
                    dailyPlaylistInfo = dailyPlaylistInfo2;
                }
                intent.putExtra("intent_key_daily_playlist_info", (Parcelable) dailyPlaylistInfo);
                function0.invoke();
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, 101);
                str = "daily_playlist";
            } else {
                int category = songListInfo.getCategory();
                PageContext pageContext2 = this.e;
                if (pageContext2 != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ = C2191591AjC.LIZ(pageContext2);
                    MobParam mobParam3 = pageContextLIZ.c;
                    if (mobParam3 != null) {
                        mobParam3.setQueueName(MusicLoggerUtil.LJIIJ(songListInfo, true));
                    }
                    MobParam mobParam4 = pageContextLIZ.c;
                    if (mobParam4 != null) {
                        mobParam4.setEnterFrom(getMEnterFrom());
                    }
                } else {
                    pageContextLIZ = null;
                }
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null) {
                    uid = ownerInfo.getUid();
                }
                C2187561Ach.LIZ(context, str3, category, pageContextLIZ, null, uid, 1, true, null, 1680);
                str = "";
            }
        }
        String str4 = this.s;
        if (str4 == null) {
            str4 = "";
        }
        String id2 = songListInfo.getId();
        if (id2 != null) {
            str2 = id2;
        }
        LunaUserPlaylistAdapter lunaUserPlaylistAdapter = this.y;
        lunaUserPlaylistAdapter.getClass();
        Iterator<SongListInfo> it = lunaUserPlaylistAdapter.x.iterator();
        int size = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().getId(), songListInfo.getId())) {
                if (size < 0) {
                    break;
                }
            } else {
                size++;
            }
        }
        Iterator<SongListInfo> it2 = lunaUserPlaylistAdapter.y.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it2.next().getId(), songListInfo.getId())) {
                i = i2;
                break;
            }
            i2++;
        }
        size = lunaUserPlaylistAdapter.x.size() + i;
        MiniLunaLoggerUtil.LJJIFFI(str4, str2, size + 1, str, C2189291AfU.LIZ(this.e, DspType.MINI));
        MusicLoggerUtil.LJIILJJIL(getMEnterFrom(), songListInfo);
    }

    @Override // X.InterfaceC2190111Ago
    public final void Hv0(SongListInfo songListInfo, PlaylistChangeActionEnum playlistChangeActionEnum) {
        C2188531AeG.LIZ(songListInfo, playlistChangeActionEnum);
    }

    public final void NV(final int i, final int i2) {
        final View view;
        final FragmentActivity activity;
        BubblePopupWindow bubblePopupWindow = this.E;
        if ((bubblePopupWindow != null && bubblePopupWindow.isShowing()) || (view = this.w) == null || (activity = getActivity()) == null) {
            return;
        }
        BubblePopupWindow bubblePopupWindow2 = new BubblePopupWindow(activity, true);
        bubblePopupWindow2.setFocusable(true);
        bubblePopupWindow2.setBackgroundDrawable(new BitmapDrawable());
        this.E = bubblePopupWindow2;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1Age
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object systemService = activity.getApplicationContext().getSystemService("layout_inflater");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d2428, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lpe);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3154));
                BubblePopupWindow bubblePopupWindow3 = this.E;
                if (bubblePopupWindow3 != null) {
                    int i3 = i;
                    int i4 = i2;
                    View view2 = view;
                    bubblePopupWindow3.LJIIL(viewInflate);
                    bubblePopupWindow3.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
                    bubblePopupWindow3.LJI = i3 - MDLunaCollectFragment.N;
                    bubblePopupWindow3.LJII = i4 - MDLunaCollectFragment.f11270O;
                    bubblePopupWindow3.LJIILLIIL(0.0f, 80, view2, false, false);
                }
            }
        });
    }

    @Override // X.InterfaceC2190251Ah2
    public final void co(String purchaseId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(purchaseId, "purchaseId");
        MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.e, DspType.MINI);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("type", "vip_banner");
        pairArr[1] = TuplesKt.to("purchase_id", purchaseId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_downgraded_form", str);
        MiniLunaLoggerUtil.LJJIIJZLJL(miniLunaCommonParamsLIZ, MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // X.InterfaceC2190111Ago
    public final void iV0(String playlistId, SongListInfo playlistHeadBean) {
        int size;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
        LunaUserPlaylistAdapter lunaUserPlaylistAdapter = this.y;
        lunaUserPlaylistAdapter.getClass();
        Iterator<SongListInfo> it = lunaUserPlaylistAdapter.x.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                SongListInfo next = it.next();
                if (next.getCategory() != 1 && next.getCategory() != 4 && next.getCategory() != 7) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() > 0) {
            size = numValueOf.intValue();
        } else {
            size = lunaUserPlaylistAdapter.x.size();
        }
        lunaUserPlaylistAdapter.x.add(size, playlistHeadBean);
        lunaUserPlaylistAdapter.LLLLLZL();
    }

    @Override // X.InterfaceC2190111Ago
    public final void ka0(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        if (changeActionEnum == PlaylistChangeActionEnum.COLLECT_STATUS_CHANGE) {
            if (songListInfo.isCollected()) {
                LunaUserPlaylistAdapter lunaUserPlaylistAdapter = this.y;
                lunaUserPlaylistAdapter.getClass();
                lunaUserPlaylistAdapter.y.add(0, songListInfo);
                lunaUserPlaylistAdapter.LLLLLZL();
                return;
            }
            this.y.LLLLLZ(playlistId, false);
            return;
        }
        this.y.LLLLLZIL(songListInfo);
    }

    public final void MV(String str, Integer num, Integer num2, SongListInfo songListInfo) throws Resources.NotFoundException {
        int iIntValue;
        int iIntValue2;
        FragmentActivity activity = getActivity();
        if (activity != null && (!activity.isFinishing())) {
            DmtDialog.Builder builder = new DmtDialog.Builder(activity);
            if (str == null) {
                str = getResources().getString(R.string.__res_0x7f116091);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            builder.setMessage(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.string.__res_0x7f116090;
            }
            builder.setPositiveButton(iIntValue, new ACListenerS264S0200000_46(this, songListInfo, 11));
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = R.string.__res_0x7f11608f;
            }
            builder.setNegativeButton(iIntValue2, new DialogInterface.OnClickListener() { // from class: X.1Agc
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.setCancelable(false);
            builder.create().showDmtDialog();
        }
    }
}
