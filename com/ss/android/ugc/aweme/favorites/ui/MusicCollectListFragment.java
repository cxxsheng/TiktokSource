package com.ss.android.ugc.aweme.favorites.ui;

import X.AbstractC1023460cdB;
import X.C1044620dBJ;
import X.C1067770dme;
import X.C10HT;
import X.C1271630j5S;
import X.C1289670jYY;
import X.C1335550kkY;
import X.C1337660knx;
import X.C1339000kq7;
import X.C1345070kzu;
import X.C1345080kzv;
import X.C1DQL;
import X.C1DQU;
import X.C1DQX;
import X.C2199181AvR;
import X.C2259771DQe;
import X.C2263631Dc6;
import X.InterfaceC1345100kzx;
import X.InterfaceC20284914Iq;
import X.InterfaceC2195491ApU;
import X.InterfaceC2199501Avx;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.dsp.guide.collect.MusicDiversionService;
import com.ss.android.ugc.aweme.favorites.settings.MusicCollectionLoadingOpt;
import com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment;
import com.ss.android.ugc.aweme.guide.collect.ICollectMusicDiversionBanner;
import com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerService;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.CollectDiversionReportData;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.musiclist.player.MusicServicePlayerControllerProvider;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS23S2200000_28;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MusicCollectListFragment extends C10HT implements C1DQU, InterfaceC1345100kzx, InterfaceC2195491ApU {
    public boolean B;
    public FrameLayout C;
    public C1345070kzu D;
    public RecyclerView E;
    public ICollectMusicDiversionBanner F;
    public InterfaceC2199501Avx G;
    public IMusicListPlayerController H;
    public Map<Integer, View> z = new LinkedHashMap();
    public int A = -1;
    public final Lazy I = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(269));

    @Override // X.C1DQU
    public final /* synthetic */ void Ex(MusicBuzModel musicBuzModel, long j) {
    }

    @Override // X.C1DQU
    public final /* synthetic */ void Kb() {
    }

    @Override // X.C1DQU
    public final /* synthetic */ void Ma(MusicBuzModel musicBuzModel) {
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/MusicCollectListFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MusicCollectListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChanged(long j, long j2) {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC1345100kzx
    public final Boolean Aw() {
        return Boolean.TRUE;
    }

    @Override // X.InterfaceC1345100kzx
    public final int getSelectedPosition() {
        return this.A;
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        C1345070kzu c1345070kzu = new C1345070kzu(this);
        this.D = c1345070kzu;
        return c1345070kzu;
    }

    @Override // X.C1DQU
    public final boolean LLILLIZIL() {
        return isViewValid();
    }

    @Override // X.C1DQU
    public final Activity getCurActivity() {
        return getActivity();
    }

    public final FragmentActivity SV() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        getActivity();
        getContext();
        View viewCreateEmptyView = super.createEmptyView();
        Intrinsics.checkNotNullExpressionValue(viewCreateEmptyView, "createEmptyView(...)");
        return viewCreateEmptyView;
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.z.clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        InterfaceC2199501Avx interfaceC2199501Avx = this.G;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.LJJIIZ(true);
        }
    }

    @Override // X.C10HT, X.C0XH9
    public final void showLoading() {
        super.showLoading();
        RecyclerView recyclerView = this.E;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            String str = this.p;
            String str2 = this.q;
            AbstractC1023460cdB<Music, CollectedMusicList> abstractC1023460cdB = new AbstractC1023460cdB<Music, CollectedMusicList>() { // from class: X.1Avc
                @Override // X.C0G80
                public final boolean checkParams(Object... objArr) {
                    return true;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final List<Music> getItems() {
                    T t2 = this.mData;
                    if (t2 == 0) {
                        return null;
                    }
                    return ((CollectedMusicList) t2).getItems();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final boolean isHasMore() {
                    T t2 = this.mData;
                    if (t2 != 0 && ((CollectedMusicList) t2).isHasMore()) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.music.model.CollectedMusicList] */
                {
                    ?? collectedMusicList = new CollectedMusicList();
                    collectedMusicList.setItems(new ArrayList());
                    collectedMusicList.setHasMore(true);
                    this.mData = collectedMusicList;
                }

                @Override // X.AbstractC1023460cdB
                public final boolean isDataEmpty() {
                    if (!isHasMore() && CollectionUtils.isEmpty(getItems())) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final void loadMoreList(Object... objArr) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC2199301Avd(this, ((CollectedMusicList) this.mData).getCursor(), 10), 0);
                }

                @Override // X.AbstractC1023460cdB
                public final void refreshList(Object... objArr) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC2199301Avd(this, 0, 12), 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.music.model.CollectedMusicList] */
                @Override // X.C0G80
                public final void handleData(Object obj) {
                    boolean z;
                    ?? r10 = (CollectedMusicList) obj;
                    boolean z2 = false;
                    if (r10 == 0 || (CollectionUtils.isEmpty(r10.getItems()) && !r10.isHasMore())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.mIsNewDataEmpty = z;
                    if (!z) {
                        int i = this.mListQueryType;
                        if (i != 1) {
                            if (i == 4) {
                                T t2 = this.mData;
                                if (t2 == 0) {
                                    this.mData = r10;
                                    return;
                                }
                                List<Music> items = ((CollectedMusicList) t2).getItems();
                                List<Music> items2 = r10.getItems();
                                List<Music> items3 = ((CollectedMusicList) this.mData).getItems();
                                ArrayList arrayList = new ArrayList();
                                for (Music music : items2) {
                                    arrayList.add(music);
                                    Iterator<Music> it = items3.iterator();
                                    while (it.hasNext()) {
                                        if (music.getMid().equals(it.next().getMid())) {
                                            arrayList.remove(music);
                                        }
                                    }
                                }
                                items.addAll(arrayList);
                                ((CollectedMusicList) this.mData).setCursor(r10.getCursor());
                                CollectedMusicList collectedMusicList = (CollectedMusicList) this.mData;
                                if (r10.isHasMore() && ((CollectedMusicList) this.mData).isHasMore()) {
                                    z2 = true;
                                }
                                collectedMusicList.setHasMore(z2);
                                return;
                            }
                            return;
                        }
                        this.mData = r10;
                        return;
                    }
                    T t3 = this.mData;
                    if (t3 == 0) {
                        return;
                    }
                    if (this.mListQueryType == 1) {
                        this.mData = null;
                    } else {
                        ((CollectedMusicList) t3).setHasMore(false);
                    }
                }
            };
            abstractC1023460cdB.setUid(str);
            abstractC1023460cdB.setSecUid(str2);
            baseListPresenter.bindModel(abstractC1023460cdB);
        }
    }

    public final boolean RV() {
        Context contextSV = SV();
        if (contextSV == null) {
            contextSV = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkUtils.isNetworkAvailable(contextSV)) {
            DmtToast.makeNegativeToast(contextSV, R.string.network_unavailable).show();
            return false;
        }
        return true;
    }

    @Override // X.C1DQU
    public final MusicBuzModel getModel() {
        List<T> list;
        Music music;
        C1345070kzu c1345070kzu = this.D;
        if (c1345070kzu != null && (list = c1345070kzu.mItems) != 0 && (music = (Music) CollectionsKt___CollectionsKt.getOrNull(list, this.A)) != null) {
            MusicBuzModel.Companion.getClass();
            return C2259771DQe.LIZ(music);
        }
        return null;
    }

    @Override // X.InterfaceC1345100kzx
    public final Boolean isPlaying() {
        IMusicListPlayerController iMusicListPlayerController = this.H;
        boolean z = false;
        if (iMusicListPlayerController != null && iMusicListPlayerController.LJIILLIIL()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IMusicListPlayerController iMusicListPlayerController = this.H;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.stop();
        }
        IMusicListPlayerController iMusicListPlayerController2 = this.H;
        if (iMusicListPlayerController2 != null) {
            iMusicListPlayerController2.detach();
        }
        InterfaceC2199501Avx interfaceC2199501Avx = this.G;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.onDestroy();
        }
        this.H = null;
        this.G = null;
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        IMusicListPlayerController iMusicListPlayerController = this.H;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.LJJIIJZLJL();
        }
        InterfaceC2199501Avx interfaceC2199501Avx = this.G;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.LJJIIZ(false);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (!Intrinsics.areEqual(ActivityStack.getTopActivity(), getActivity())) {
            IMusicListPlayerController iMusicListPlayerController = this.H;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.stop();
            }
            IMusicListPlayerController iMusicListPlayerController2 = this.H;
            if (iMusicListPlayerController2 != null) {
                iMusicListPlayerController2.LJIIL();
            }
        }
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // X.C10HT
    public final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter;
        AbstractC1023460cdB model;
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter2 = this.v;
        if (baseListPresenter2 != null && baseListPresenter2.isLoading()) {
            return;
        }
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter3 = this.v;
        if ((baseListPresenter3 == null || (model = baseListPresenter3.getModel()) == null || model.isHasMore()) && (baseListPresenter = this.v) != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // X.C10HT, X.C0XH9
    public final void showLoadEmpty() {
        super.showLoadEmpty();
        RecyclerView recyclerView = this.E;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("show_collect_empty_page", "profile");
        C1271630j5S.monitorCommonLog("show_collect_empty", "", eventJsonBuilderNewBuilder.build());
    }

    public final void UV() {
        CollectedMusicList collectedMusicList;
        int visibility;
        RecyclerView recyclerView;
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter;
        AbstractC1023460cdB model;
        List items;
        AbstractC1023460cdB model2;
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter2 = this.v;
        Object data = null;
        if (baseListPresenter2 != null && (model2 = baseListPresenter2.getModel()) != null) {
            data = model2.getData();
        }
        if ((data instanceof CollectedMusicList) && (collectedMusicList = (CollectedMusicList) data) != null) {
            CollectDiversionReportData collectDiversionReportData = collectedMusicList.getCollectDiversionReportData();
            CollectDiversion collectDiversion = collectedMusicList.getCollectDiversion();
            if (collectDiversion != null) {
                List<MusicDiversion> musicDiversionList = collectDiversion.getMusicDiversionList();
                boolean z = true;
                if (musicDiversionList != null && !musicDiversionList.isEmpty()) {
                    IMusicDiversionBannerService iMusicDiversionBannerServiceLJ = MusicDiversionService.LJ();
                    if (!iMusicDiversionBannerServiceLJ.LIZLLL(this.w, collectDiversion) || (baseListPresenter = this.v) == null || (model = baseListPresenter.getModel()) == null || (items = model.getItems()) == null || items.isEmpty()) {
                        z = false;
                    }
                    boolean zLIZJ = iMusicDiversionBannerServiceLJ.LIZJ(this.w, collectDiversion);
                    ICollectMusicDiversionBanner iCollectMusicDiversionBanner = this.F;
                    if (iCollectMusicDiversionBanner != null) {
                        iCollectMusicDiversionBanner.bindData(zLIZJ, "personal_homepage", collectDiversionReportData, collectDiversion);
                    }
                    if (z && (recyclerView = this.E) != null) {
                        visibility = recyclerView.getVisibility();
                    } else {
                        visibility = 8;
                    }
                    ICollectMusicDiversionBanner iCollectMusicDiversionBanner2 = this.F;
                    if (iCollectMusicDiversionBanner2 != null) {
                        iCollectMusicDiversionBanner2.notifyVisible(visibility, new ALambdaS268S0300000_46(this, collectDiversionReportData, collectDiversion, 18));
                    }
                }
            }
        }
    }

    @Override // X.C10HT
    public final boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            this.f3891m.showError(true);
            this.s = true;
            return false;
        }
        this.s = false;
        this.f3891m.showLoading();
        boolean z = !this.v.isLoading();
        if (TextUtils.isEmpty(this.o)) {
            this.o = AccountProxyService.userService().getCurUserId();
        }
        if (!TextUtils.isEmpty(this.o)) {
            refreshData();
        }
        return z;
    }

    @Override // X.C10HT, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        super.showLoadMoreError(exc);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        onHiddenChanged(!z);
    }

    @Override // X.C10HT, X.C0XH9
    public final void showLoadError(Exception exc) {
        super.showLoadError(exc);
        RecyclerView recyclerView = this.E;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str == null) {
            str = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/user/music/collect/?", false, 2, (Object) null)) {
            EventBusWrapper.cancelEventDelivery(event);
            refreshData();
        }
    }

    public final boolean TV(List<Object> list) {
        int size;
        AbstractC1023460cdB model;
        List items;
        if (list == null || list.isEmpty()) {
            return false;
        }
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && (items = model.getItems()) != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (size + list.size() >= 12) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController] */
    public final void VV(List<? extends Object> list) {
        ?? EmptyList;
        ?? r4 = this.H;
        if (r4 != 0) {
            if (list != null) {
                EmptyList = new ArrayList();
                for (Object obj : list) {
                    if ((obj instanceof Music) && obj != null) {
                        EmptyList.add(obj);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            r4.LJFF(EmptyList);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.z == null) {
            this.z = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.z).get(Integer.valueOf(R.id.d6f));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6f)) != null) {
                this.z.put(Integer.valueOf(R.id.d6f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        if (z) {
            IMusicListPlayerController iMusicListPlayerController = this.H;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.stop();
            }
            IMusicListPlayerController iMusicListPlayerController2 = this.H;
            if (iMusicListPlayerController2 != null) {
                iMusicListPlayerController2.LJIIL();
                return;
            }
            return;
        }
        if (!this.w) {
            return;
        }
        if (((Number) MusicCollectionLoadingOpt.LIZ.getValue()).intValue() <= 0 || !this.w) {
            refreshData();
        }
        Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc8), "getString(...)");
    }

    @Override // X.InterfaceC1345100kzx
    public final void GO(Music music) {
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(music, "music");
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("enter_method");
        } else {
            stringExtra = null;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            String mid = music.getMid();
            String strLIZIZ = C1067770dme.LIZIZ(1);
            EventMapBuilder eventMapBuilderLIZ = C1067770dme.LIZ("music", "collection_music");
            eventMapBuilderLIZ.appendParam("music_id", mid);
            eventMapBuilderLIZ.appendParam("enter_method", stringExtra);
            eventMapBuilderLIZ.appendParam("ugc_to_pgc_meta", "0");
            TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onMusicItemAction", "(ILjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            return;
        }
        String mid2 = music.getMid();
        String strLIZIZ2 = C1067770dme.LIZIZ(1);
        EventMapBuilder eventMapBuilderLIZ2 = C1067770dme.LIZ("music", "collection_music");
        eventMapBuilderLIZ2.appendParam("music_id", mid2);
        eventMapBuilderLIZ2.appendParam("ugc_to_pgc_meta", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ2, eventMapBuilderLIZ2.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onMusicItemAction", "(ILjava/lang/String;Z)V", ProfileManager.VERSION);
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCurrentPlayItemChanged(String id) {
        List<T> list;
        Intrinsics.checkNotNullParameter(id, "id");
        C1345070kzu c1345070kzu = this.D;
        int i = 0;
        if (c1345070kzu != null) {
            c1345070kzu.LLLLZIL(this.A, false);
        }
        C1345070kzu c1345070kzu2 = this.D;
        if (c1345070kzu2 != null && (list = c1345070kzu2.mItems) != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Music) it.next()).getMid(), id)) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        this.A = i;
        BaseAdapter baseAdapter = this.n;
        if (baseAdapter != null && baseAdapter.getItemCount() - this.A <= 3) {
            loadMore();
        }
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackState(PlaybackStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        int i = C2199181AvR.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        C1345070kzu c1345070kzu = this.D;
                        if (c1345070kzu != null) {
                            c1345070kzu.LLLLZIL(this.A, false);
                        }
                        isHidden();
                        this.A = -1;
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                C1345070kzu c1345070kzu2 = this.D;
                if (c1345070kzu2 == null) {
                    return;
                }
                c1345070kzu2.LLLLZIL(this.A, false);
                return;
            }
            C1345070kzu c1345070kzu3 = this.D;
            if (c1345070kzu3 == null) {
                return;
            }
            c1345070kzu3.LLLLZIL(this.A, true);
            return;
        }
        C1345070kzu c1345070kzu4 = this.D;
        if (c1345070kzu4 == null) {
            return;
        }
        int i2 = this.A;
        RecyclerView recyclerView = c1345070kzu4.x;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof C1345080kzv)) {
            return;
        }
        C1345080kzv c1345080kzv = (C1345080kzv) viewHolderFindViewHolderForAdapterPosition;
        c1345080kzv.j.setVisibility(0);
        c1345080kzv.h.setVisibility(8);
    }

    @Subscribe
    public final void onMusicCollectEvent(C1335550kkY event) {
        Music music;
        AbstractC1023460cdB model;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid()) {
            return;
        }
        if (this.w) {
            refreshData();
            return;
        }
        MusicModel musicModel = event.LIZIZ;
        if (musicModel == null || (music = musicModel.getMusic()) == null) {
            return;
        }
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        List<? extends Object> items = null;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
            items = model.getItems();
        }
        if (TypeIntrinsics.isMutableList(items) && items != null) {
            int size = items.size();
            if (music.getCollectStatus() == 1) {
                return;
            }
            if (items.size() > 0) {
                Iterator<? extends Object> it = items.iterator();
                while (it.hasNext()) {
                    Music music2 = (Music) it.next();
                    if (!TextUtils.isEmpty(music.getMid()) && Intrinsics.areEqual(music.getMid(), music2.getMid())) {
                        it.remove();
                    }
                }
            }
            if (size == items.size()) {
                return;
            }
            VV(items);
            this.n.notifyDataSetChanged();
            UV();
        }
    }

    @Override // X.InterfaceC1345100kzx
    public final void RB(C1345080kzv viewHolder, Music music) {
        InterfaceC2199501Avx interfaceC2199501Avx;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(music, "music");
        FragmentActivity fragmentActivitySV = SV();
        MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
        if (fragmentActivitySV != null) {
            Intrinsics.checkNotNull(musicModelConvertToMusicModel);
            FragmentActivity fragmentActivitySV2 = SV();
            if (fragmentActivitySV2 != null && MusicAbilityServiceImpl.LJ().LIZ(musicModelConvertToMusicModel, fragmentActivitySV2, true) && RV() && (interfaceC2199501Avx = this.G) != null) {
                interfaceC2199501Avx.LJJII("collection_music");
                interfaceC2199501Avx.LJJIJ(this.A);
                interfaceC2199501Avx.LJJIIJZLJL(1, musicModelConvertToMusicModel);
            }
        }
    }

    @Override // X.C10HT, X.C0XH9
    public final void onLoadMoreResult(List<Object> list, boolean z) {
        RecyclerView recyclerView;
        if (!TV(list) && z) {
            loadMore();
        }
        VV(list);
        RecyclerView recyclerView2 = this.E;
        if (recyclerView2 != null && !ViewExtensionsKt.isVisibile(recyclerView2) && (recyclerView = this.E) != null) {
            recyclerView.setVisibility(0);
        }
        UV();
        super.onLoadMoreResult(list, z);
    }

    @Override // X.C10HT, X.C0XH9
    public final void onRefreshResult(List<Object> list, boolean z) {
        RecyclerView recyclerView;
        super.onRefreshResult(list, z);
        if (!TV(list) && z) {
            loadMore();
        }
        RecyclerView recyclerView2 = this.E;
        if (recyclerView2 != null && !ViewExtensionsKt.isVisibile(recyclerView2) && (recyclerView = this.E) != null) {
            recyclerView.setVisibility(0);
        }
        UV();
        VV(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Boolean] */
    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(this.w);
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            C1044620dBJ.LJJJLL(this.C, -2);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.d6f);
            if (view_$_findCachedViewById != null) {
                C1044620dBJ.LJJJLL(view_$_findCachedViewById, -2);
            }
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc8), "getString(...)");
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.d6f);
        if (view_$_findCachedViewById2 != null) {
            LayoutParamExtensionsKt.LJII(0, view_$_findCachedViewById2);
        }
        C1DQL c1dqlLJIL = MusicServiceV2Impl.LIZJ().LJIL(this);
        c1dqlLJIL.LJJI();
        c1dqlLJIL.LJFF(new InterfaceC20284914Iq() { // from class: X.1AvY
            @Override // X.InterfaceC20284914Iq
            public final void LIZ() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZ.H;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.stop();
                }
            }
        });
        this.G = c1dqlLJIL;
        c1dqlLJIL.LJ = new C1DQX() { // from class: X.1AvX
            @Override // X.C1DQX
            public final void LJJIFFI() {
            }

            @Override // X.C1DQX
            public final void LJJII() {
            }

            @Override // X.C1DQX
            public final void LJL() {
            }

            @Override // X.C1DQX
            public final void onStartPlay() {
                MusicCollectListFragment musicCollectListFragment = this.LIZ;
                C1345070kzu c1345070kzu = musicCollectListFragment.D;
                if (c1345070kzu != null) {
                    c1345070kzu.LLLLZIL(musicCollectListFragment.A, true);
                }
                this.LIZ.getClass();
            }
        };
        IMusicListPlayerController iMusicListPlayerControllerCreateMusicServiceImpl$default = IMusicListPlayerControllerProvider.DefaultImpls.createMusicServiceImpl$default(MusicServicePlayerControllerProvider.LIZLLL(), false, false, 3, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append("--collection_music");
        C1337660knx c1337660knx = new C1337660knx(1, StringBuilderCache.release(sb));
        c1337660knx.LIZJ = "collection_music";
        IMusicListPlayerController.DefaultImpls.attach$default(iMusicListPlayerControllerCreateMusicServiceImpl$default, c1337660knx, null, 2, null);
        iMusicListPlayerControllerCreateMusicServiceImpl$default.LJJIIZI(this);
        this.H = iMusicListPlayerControllerCreateMusicServiceImpl$default;
    }

    @Override // X.InterfaceC1345100kzx
    public final void Zz(C1345080kzv viewHolder, Music music) {
        FragmentActivity fragmentActivitySV;
        C1345070kzu c1345070kzu;
        Collection collection;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(music, "music");
        if (SV() != null) {
            MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
            Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
            FragmentActivity fragmentActivitySV2 = SV();
            if (fragmentActivitySV2 != null && MusicAbilityServiceImpl.LJ().LIZ(musicModelConvertToMusicModel, fragmentActivitySV2, true) && RV()) {
                int i = this.A;
                if (i != viewHolder.getAdapterPosition()) {
                    IMusicListPlayerController iMusicListPlayerController = this.H;
                    if (iMusicListPlayerController != null) {
                        iMusicListPlayerController.LIZJ(music);
                    }
                    C1345070kzu c1345070kzu2 = this.D;
                    if (c1345070kzu2 != null) {
                        int i2 = this.A;
                        RecyclerView recyclerView = c1345070kzu2.x;
                        if (recyclerView != null) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
                            if (viewHolderFindViewHolderForAdapterPosition instanceof C1345080kzv) {
                                C1345080kzv c1345080kzv = (C1345080kzv) viewHolderFindViewHolderForAdapterPosition;
                                c1345080kzv.j.setVisibility(0);
                                c1345080kzv.h.setVisibility(8);
                            }
                        }
                    }
                    C1345070kzu c1345070kzu3 = this.D;
                    if (c1345070kzu3 != null) {
                        c1345070kzu3.LLLLZIL(i, false);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_play_music");
                    eventMapBuilderNewBuilder.appendParam("enter_from", "collection_music");
                    eventMapBuilderNewBuilder.appendParam("music_id", music.getMid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("play_music", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment", "com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment", "onMusicClick", "(Lcom/ss/android/ugc/aweme/favorites/viewholder/MusicCollectViewHolder;Lcom/ss/android/ugc/aweme/music/model/Music;)V", "0");
                    if (!this.B && (fragmentActivitySV = SV()) != null && (c1345070kzu = this.D) != null && (collection = c1345070kzu.mItems) != null) {
                        Iterator it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (!((Music) next).isCanBackgroundPlay()) {
                                if (next != null) {
                                    DmtDialog.Builder builder = new DmtDialog.Builder(fragmentActivitySV);
                                    builder.setTitle(fragmentActivitySV.getString(R.string.__res_0x7f11b8ad));
                                    builder.setMessage(fragmentActivitySV.getString(R.string.__res_0x7f111f34));
                                    builder.setPositiveButton(fragmentActivitySV.getString(R.string.__res_0x7f1137aa), new DialogInterface.OnClickListener() { // from class: X.1AvZ
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i3) {
                                            dialogInterface.dismiss();
                                        }
                                    });
                                    builder.create().showDmtDialog().setCancelable(false);
                                    this.B = true;
                                }
                            }
                        }
                    }
                } else {
                    IMusicListPlayerController iMusicListPlayerController2 = this.H;
                    if (iMusicListPlayerController2 != null && iMusicListPlayerController2.LJIILLIIL()) {
                        IMusicListPlayerController iMusicListPlayerController3 = this.H;
                        if (iMusicListPlayerController3 != null) {
                            iMusicListPlayerController3.pause();
                        }
                    } else {
                        IMusicListPlayerController iMusicListPlayerController4 = this.H;
                        if (iMusicListPlayerController4 != null) {
                            iMusicListPlayerController4.resume();
                        }
                    }
                }
                String mid = music.getMid();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                if (!TextUtils.isEmpty("")) {
                    eventMapBuilderNewBuilder2.appendParam("tab_name", "");
                }
                eventMapBuilderNewBuilder2.appendParam("enter_from", "collection_music");
                eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_CONTENT, "music");
                eventMapBuilderNewBuilder2.appendParam("music_id", mid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "mobClickCollectionMusic", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C1DQU
    public final void LLLLLIL(String str, MusicBuzModel musicBuzModel, String str2) {
        FragmentActivity fragmentActivitySV = SV();
        if (fragmentActivitySV != null && musicBuzModel != null && musicBuzModel.getMusic() != null) {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS23S2200000_28(musicBuzModel, fragmentActivitySV, str, str2, 0)).onSuccess(AFLambdaS405S0000000_46.get$arr$(130));
        }
    }

    @Override // X.InterfaceC1345100kzx
    public final void Jp(C1345080kzv viewHolder, Music music, String enterMethod) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        FragmentActivity fragmentActivitySV = SV();
        if (fragmentActivitySV != null) {
            MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
            Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
            FragmentActivity fragmentActivitySV2 = SV();
            if (fragmentActivitySV2 != null && MusicAbilityServiceImpl.LJ().LIZ(musicModelConvertToMusicModel, fragmentActivitySV2, true) && RV()) {
                C1339000kq7.LIZ(fragmentActivitySV, music, MusicAbilityServiceImpl.LJ().LIZ(music.convertToMusicModel(), fragmentActivitySV, true), enterMethod);
                C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_MUSIC.getType());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    @Override // X.C10HT, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.w
            if (r0 == 0) goto Lac
            r1 = 2131571408(0x7f0d32d0, float:1.8768498E38)
        Lc:
            r0 = 0
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r7, r1, r8, r0)
            com.ss.aweme.paas.CallScope r5 = new com.ss.aweme.paas.CallScope
            r5.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r5.getHasMatched()
            r1 = 0
            if (r0 != 0) goto L43
            com.ss.aweme.paas.CallResult r4 = r5.getCallResult()
            boolean r0 = r6.w
            if (r0 == 0) goto La0
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            if (r0 == 0) goto Laa
            androidx.fragment.app.Fragment r0 = r0.getParentFragment()
            if (r0 == 0) goto Laa
            android.view.View r2 = r0.getView()
            if (r2 == 0) goto Laa
            r0 = 2131391910(0x7f0a75a6, float:1.8404433E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
        L41:
            r4.value = r0
        L43:
            com.ss.aweme.paas.CallResult r0 = r5.getCallResult()
            T r0 = r0.value
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r6.C = r0
            if (r3 == 0) goto L58
            r0 = 2131369783(0x7f0a1f37, float:1.8359554E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
        L58:
            r6.E = r1
            if (r3 == 0) goto L9f
            r0 = 2131391885(0x7f0a758d, float:1.8404382E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            if (r2 == 0) goto L9f
            com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerService r1 = com.ss.android.ugc.aweme.dsp.guide.collect.MusicDiversionService.LJ()
            boolean r0 = r6.w
            com.ss.android.ugc.aweme.dsp.guide.collect.CollectMusicDiversionBanner r0 = r1.LIZIZ(r2, r0)
            r6.F = r0
            r0 = 1094713344(0x41400000, float:12.0)
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r0)
            int r0 = (int) r0
            com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt.setLayoutMarginBottom(r2, r0)
            if (r3 == 0) goto L9f
            r0 = 2131384555(0x7f0a58eb, float:1.8389515E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r2 == 0) goto L8f
            com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil r1 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZ
            r0 = 16
            r1.LIZLLL(r0, r2)
        L8f:
            r0 = 2131384552(0x7f0a58e8, float:1.838951E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r2 == 0) goto L9f
            com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil r1 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZ
            r0 = 12
            r1.LIZLLL(r0, r2)
        L9f:
            return r3
        La0:
            if (r3 == 0) goto Laa
            r0 = 2131373587(0x7f0a2e13, float:1.836727E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            goto L41
        Laa:
            r0 = r1
            goto L41
        Lac:
            r1 = 2131571409(0x7f0d32d1, float:1.87685E38)
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
