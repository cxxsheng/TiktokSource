package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C0JX0;
import X.C1234190i74;
import X.C1344750kzO;
import X.C1DMK;
import X.C1DO0;
import X.C1DOG;
import X.C1DOR;
import X.C1DOU;
import X.C1DPM;
import X.C1DPZ;
import X.C2258881DMt;
import X.C2258941DMz;
import X.C2259071DNm;
import X.C287520B8p;
import X.C288120BAx;
import X.C532600Knv;
import X.C545800LLz;
import X.C681840Qi3;
import X.InterfaceC2259321DOl;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.list.MusicClassifyRequest;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListRequest;
import com.ss.android.ugc.aweme.choosemusic.list.MusicWrapperActivityV2;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.choosemusic.utils.MusicInnerVBoost;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.DeleteLocalMusicDialog;
import com.ss.android.ugc.aweme.music.uipack.ExtractMusicRenameDialog;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS69S0100100_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChooseMusicFragment$adapter$2$1 implements InterfaceC2259321DOl {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(61));
    public final /* synthetic */ ChooseMusicFragment b;

    @Override // X.InterfaceC2259361DOp
    public final void DK() {
    }

    @Override // X.InterfaceC2259361DOp
    public final void Oc() {
    }

    @Override // X.InterfaceC2259321DOl
    public final void dismissKeyBoard() {
    }

    @Override // X.InterfaceC2259321DOl
    public final void f3(boolean z) {
    }

    @Override // X.InterfaceC2259311DOk
    public final boolean enableLocalAudio() {
        return this.b.IV().getEnableLocalAudio();
    }

    @Override // X.InterfaceC2259211DOa
    public final ChooseMusicGeneralViewHolder.StyleConfig j() {
        ChooseMusicFragment chooseMusicFragment = this.b;
        ChooseMusicGeneralViewHolder.StyleConfig styleConfig = chooseMusicFragment.x;
        styleConfig.setHasCut(chooseMusicFragment.IV().getCanCut());
        return styleConfig;
    }

    @Override // X.InterfaceC2259321DOl
    public final void UC() {
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (!chooseMusicFragment.A) {
            C545800LLz.LIZLLL(chooseMusicFragment.getActivity(), new TimonMediaCallback<Unit>() { // from class: X.1DNv
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                public final void LIZ(int i, Unit unit, String str) {
                    this.LIZ.LIZ();
                }
            });
        } else {
            LIZ();
        }
    }

    @Override // X.InterfaceC2259311DOk
    public final void eP() {
        ChooseMusicRequest chooseMusicRequestIV = this.b.IV();
        C1234190i74.LIZ.LJFF().LJI(chooseMusicRequestIV.getShootWay(), chooseMusicRequestIV.getEnterFrom(), chooseMusicRequestIV.getCreationId());
    }

    @Override // X.InterfaceC2259321DOl
    public final void F2() {
        ChooseMusicRequest chooseMusicRequestIV = this.b.IV();
        C1234190i74.LIZ.LJFF().LJIIIIZZ(chooseMusicRequestIV.getShootWay(), chooseMusicRequestIV.getEnterFrom(), chooseMusicRequestIV.getCreationId());
        FragmentActivity activity = this.b.getActivity();
        final ChooseMusicFragment chooseMusicFragment = this.b;
        C545800LLz.LIZLLL(activity, new TimonMediaCallback<Unit>() { // from class: X.1DNk
            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
            public final void LIZ(int i, Unit unit, String str) {
                if (i == ResultCode.RESULT_OK.getValue()) {
                    chooseMusicFragment.KV().ll1(false);
                    chooseMusicFragment.KV().al1();
                    chooseMusicFragment.wV().LLLLJI();
                    return;
                }
                FactoryPermissionUtils.openSettingActivity(chooseMusicFragment.getActivity());
            }
        });
    }

    @Override // X.C1DP6
    public final void Kh() {
        ChooseMusicFragment chooseMusicFragment = this.b;
        MusicClassifyRequest musicClassifyRequest = new MusicClassifyRequest(chooseMusicFragment.IV());
        Intent intent = new Intent(chooseMusicFragment.getContext(), (Class<?>) MusicWrapperActivityV2.class);
        intent.putExtra(MusicClassifyRequest.class.getName(), musicClassifyRequest);
        chooseMusicFragment.startActivityForResult(intent, 112);
        C1234190i74.LIZ.LJFF().LJIJI(this.b.IV().getCreationId());
    }

    public final void LIZ() {
        C681840Qi3 c681840Qi3 = new C681840Qi3(12);
        c681840Qi3.LIZIZ = this.b.IV().getCreationId();
        c681840Qi3.LIZLLL = this.b.IV().getEnterFrom();
        c681840Qi3.LIZJ = this.b.IV().getShootWay();
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_VIDEO);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
        c681840Qi3.LJFF(0, 1);
        c681840Qi3.LJII(1000L, 1200000L);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        C0JX0 c0jx0AlbumService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService();
        FragmentActivity fragmentActivityRequireActivity = this.b.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c0jx0AlbumService.startChooseMediaActivityForResult(fragmentActivityRequireActivity, bundleLIZLLL, 2201);
        ChooseMusicRequest chooseMusicRequestIV = this.b.IV();
        C1234190i74.LIZ.LJFF().LJJJJZI(chooseMusicRequestIV.getShootWay(), chooseMusicRequestIV.getEnterFrom(), chooseMusicRequestIV.getCreationId());
    }

    @Override // X.InterfaceC2259211DOa
    public final int Hy(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        return -1;
    }

    @Override // X.InterfaceC2259361DOp
    public final void Tj(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // X.InterfaceC2259361DOp
    public final void aV(C1DMK sugWord) {
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
    }

    @Override // X.InterfaceC2259361DOp
    public final void nO(C1DMK sugWord) {
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
    }

    @Override // X.InterfaceC2259211DOa
    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        return this.b.LJJLIIIJLLLLLLLZ(buzModel);
    }

    public ChooseMusicFragment$adapter$2$1(ChooseMusicFragment chooseMusicFragment) {
        this.b = chooseMusicFragment;
    }

    @Override // X.InterfaceC2259321DOl
    public final void A(TabBean.TabItem index) {
        Intrinsics.checkNotNullParameter(index, "index");
        TabBean.TabItem tabItem = TabBean.TabItem.COLLECTION;
        if (index == tabItem) {
            if (IMusicExternalServiceKt.LIZ().LJI().isLogin()) {
                TabBean tabBean = this.b.KV().k;
                tabBean.getClass();
                tabBean.LIZ = tabItem;
                this.b.KV().ll1(false);
                ChooseMusicDataModel chooseMusicDataModelKV = this.b.KV();
                Disposable disposable = chooseMusicDataModelKV.v;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = chooseMusicDataModelKV.w;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                chooseMusicDataModelKV.o.LIZIZ = true;
                chooseMusicDataModelKV.dl1().setValue(ChooseMusicDataModel.LoadMoreState.None);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                chooseMusicDataModelKV.v = MusicApiService.LJIIIIZZ(0, 0, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS69S0100100_48(chooseMusicDataModelKV, jElapsedRealtime, 0), 12), new AConsumerS135S0100000_48((Function1) new ALambdaS69S0100100_48(chooseMusicDataModelKV, jElapsedRealtime, 1), 12));
                C1234190i74.LIZ.LJFF().LJIIL("favourite_song", this.b.IV().getEnterFrom());
                return;
            }
            Bundle bundle = new Bundle();
            String enterFrom = this.b.IV().getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            bundle.putString("enter_from", enterFrom);
            bundle.putString("enter_method", "");
            Context context = this.b.getContext();
            if (context == null) {
                return;
            }
            IMusicExternalServiceKt.LIZ().LJI().LIZIZ(context, bundle, AFLambdaS397S0000000_39.get$arr$(197));
            return;
        }
        TabBean.TabItem tabItem2 = TabBean.TabItem.RECOMMEND;
        if (index == tabItem2) {
            TabBean tabBean2 = this.b.KV().k;
            tabBean2.getClass();
            tabBean2.LIZ = tabItem2;
            this.b.KV().ll1(false);
            if (this.b.KV().n.LIZIZ) {
                this.b.wV().resetLoadMoreState();
            } else {
                this.b.wV().LLLLL();
            }
            C1234190i74.LIZ.LJFF().LJIIL("popular_song", this.b.IV().getEnterFrom());
            return;
        }
        TabBean.TabItem tabItem3 = TabBean.TabItem.LOCAL;
        if (index != tabItem3) {
            return;
        }
        if (this.b.IV().isImageEditMode()) {
            DmtToast.makeNeutralToast(this.b.requireContext(), R.string.__res_0x7f114db2).show();
            return;
        }
        if (Intrinsics.areEqual(this.b.IV().getContentType(), "replace_music")) {
            DmtToast.makeNeutralToast(this.b.requireContext(), R.string.__res_0x7f11227e).show();
            return;
        }
        TabBean tabBean3 = this.b.KV().k;
        tabBean3.getClass();
        tabBean3.LIZ = tabItem3;
        this.b.KV().ll1(false);
        this.b.KV().al1();
        this.b.wV().LLLLJI();
        C1234190i74.LIZ.LJFF().LJIIL("tab_local", this.b.IV().getEnterFrom());
    }

    @Override // X.InterfaceC2259361DOp
    public final void Ag(SearchSugEntity searchSugEntity, C287520B8p c287520B8p) {
        C2258881DMt.LJJ(searchSugEntity, c287520B8p);
    }

    @Override // X.InterfaceC2259361DOp
    public final void Dy(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIJJ(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259361DOp
    public final void mA(SearchSugEntity searchSugEntity, C287520B8p c287520B8p) {
        C2258881DMt.LJJI(searchSugEntity, c287520B8p);
    }

    @Override // X.InterfaceC2259361DOp
    public final void ml(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIL(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259361DOp
    public final void uv(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIJJLI(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259311DOk
    public final void YK(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
        this.b.MV(C1DPZ.LIZIZ(localAudioItemBean), chooseMusicLocalMediaViewHolder, ChooseMusicDataModel.CurMusicFrom.Local);
    }

    @Override // X.InterfaceC2259311DOk
    public final void ZT(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
        this.b.SV(C1DPZ.LIZIZ(localAudioItemBean), ChooseMusicDataModel.CurMusicFrom.Local, null);
    }

    @Override // X.InterfaceC2259211DOa
    public final void C(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.SV(buzModel, curMusicFrom, null);
    }

    @Override // X.InterfaceC2259211DOa
    public final void H0(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.OV(buzModel, viewHolder, curMusicFrom);
    }

    @Override // X.InterfaceC2259211DOa
    public final void LLLLIILLL(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.NV(buzModel, curMusicFrom, null);
    }

    @Override // X.InterfaceC2259211DOa
    public final void V(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) throws Resources.NotFoundException {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.MV(buzModel, viewHolder, curMusicFrom);
    }

    @Override // X.InterfaceC2259311DOk
    public final void mx(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
        MusicBuzModel musicBuzModelLIZIZ = C1DPZ.LIZIZ(localAudioItemBean);
        if (IMusicExternalServiceKt.LIZ().LJIIIZ().LJIIIIZZ() && musicBuzModelLIZIZ.isLocalMusic()) {
            ChooseMusicFragment chooseMusicFragment = this.b;
            chooseMusicFragment.YV(musicBuzModelLIZIZ, localAudioItemBean.LJIIIIZZ, new ALambdaS520S0200000_48(musicBuzModelLIZIZ, chooseMusicFragment, 9));
        } else {
            this.b.PV(musicBuzModelLIZIZ, ChooseMusicDataModel.CurMusicFrom.Local, null, null, null);
        }
    }

    @Override // X.InterfaceC2259251DOe
    public final void pP(C1DOG cardBean, C1DOU cardViewHolder) {
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        C2259071DNm c2259071DNm = cardBean.LIZJ;
        if (c2259071DNm != null) {
            ChooseMusicFragment chooseMusicFragment = this.b;
            String strLIZJ = c2259071DNm.LIZJ();
            if (strLIZJ != null && strLIZJ.length() != 0) {
                String strLIZJ2 = c2259071DNm.LIZJ();
                String str = "";
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                String strLIZLLL = c2259071DNm.LIZLLL();
                if (strLIZLLL != null) {
                    str = strLIZLLL;
                }
                C2258941DMz.LIZIZ(chooseMusicFragment, new MusicListRequest(strLIZJ2, str, c2259071DNm.LJ(), "change_music_page", chooseMusicFragment.IV()));
            }
        }
    }

    @Override // X.C1DP6
    public final void pj(C2259071DNm musicCollectionItem, String enterFrom) {
        Intrinsics.checkNotNullParameter(musicCollectionItem, "musicCollectionItem");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String strLIZJ = musicCollectionItem.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            ChooseMusicFragment chooseMusicFragment = this.b;
            String strLIZJ2 = musicCollectionItem.LIZJ();
            String str = "";
            if (strLIZJ2 == null) {
                strLIZJ2 = "";
            }
            String strLIZLLL = musicCollectionItem.LIZLLL();
            if (strLIZLLL != null) {
                str = strLIZLLL;
            }
            C2258941DMz.LIZIZ(chooseMusicFragment, new MusicListRequest(strLIZJ2, str, musicCollectionItem.LJ(), enterFrom, this.b.IV()));
        }
    }

    @Override // X.InterfaceC2259311DOk
    public final void wE(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
        MusicBuzModel musicBuzModelLIZIZ = C1DPZ.LIZIZ(localAudioItemBean);
        if (IMusicExternalServiceKt.LIZ().LJIIIZ().LJIIIIZZ() && musicBuzModelLIZIZ.isLocalMusic()) {
            ChooseMusicFragment chooseMusicFragment = this.b;
            chooseMusicFragment.YV(musicBuzModelLIZIZ, localAudioItemBean.LJIIIIZZ, new ALambdaS520S0200000_48(musicBuzModelLIZIZ, chooseMusicFragment, 10));
        } else {
            this.b.TV(musicBuzModelLIZIZ, ChooseMusicDataModel.CurMusicFrom.Local, null, null, null, null);
        }
    }

    @Override // X.InterfaceC2259311DOk
    public final void jn(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
        ChooseMusicRequest chooseMusicRequestIV = this.b.IV();
        C1234190i74.LIZ.LJFF().LJJIJIIJIL(chooseMusicRequestIV.getShootWay(), chooseMusicRequestIV.getEnterFrom(), chooseMusicRequestIV.getCreationId(), "delete");
        ChooseMusicFragment.XV(this.b, false, 3);
        DeleteLocalMusicDialog deleteLocalMusicDialog = new DeleteLocalMusicDialog(this.b.getContext());
        deleteLocalMusicDialog.setOnDeleteClickListener(new ALambdaS533S0200000_8(this.b, localAudioItemBean, 24));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(deleteLocalMusicDialog);
    }

    @Override // X.InterfaceC2259311DOk
    public final void x7(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
        ChooseMusicRequest chooseMusicRequestIV = this.b.IV();
        C1234190i74.LIZ.LJFF().LJJIJIIJIL(chooseMusicRequestIV.getShootWay(), chooseMusicRequestIV.getEnterFrom(), chooseMusicRequestIV.getCreationId(), "change_name");
        ChooseMusicFragment.XV(this.b, false, 3);
        ExtractMusicRenameDialog extractMusicRenameDialog = new ExtractMusicRenameDialog(this.b.getContext());
        extractMusicRenameDialog.setOnRenameClickListener(new ALambdaS481S0200000_8(this.b, localAudioItemBean, 49));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(extractMusicRenameDialog);
    }

    @Override // X.InterfaceC2259321DOl
    public final void O5(C1DO0 bannerBean, Banner banner, int i) {
        Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
        Intrinsics.checkNotNullParameter(banner, "banner");
        C1DPM.LIZ(this.b.getContext(), banner, i, this.b.IV(), "change_music_page");
    }

    @Override // X.InterfaceC2259211DOa
    public final void n0(MusicBuzModel buzModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        ChooseMusicDataModel chooseMusicDataModelKV = this.b.KV();
        ChooseMusicDataModel.CurMusicFrom from = ChooseMusicDataModel.CurMusicFrom.Search;
        chooseMusicDataModelKV.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        chooseMusicDataModelKV.d = buzModel;
        chooseMusicDataModelKV.e = from;
    }

    @Override // X.InterfaceC2259321DOl
    public final void vt(C1DO0 bannerBean, Banner banner, int i) {
        Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
        Intrinsics.checkNotNullParameter(banner, "banner");
        String bid = banner.getBid();
        C1234190i74.LIZ.LJFF().LJJIJLIJ(Integer.valueOf(i), "change_music_page", bid);
    }

    @Override // X.InterfaceC2259211DOa
    public final void yx(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1344750kzO c1344750kzO) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.PV(buzModel, curMusicFrom, c1344750kzO, null, null);
    }

    @Override // X.InterfaceC2259251DOe
    public final void E9(MusicBuzModel buzModel, C1DOG cardBean, C1DOU cardViewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        C2259071DNm c2259071DNm = cardBean.LIZJ;
        if (c2259071DNm != null) {
            strLIZLLL = c2259071DNm.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        chooseMusicFragment.NV(buzModel, curMusicFrom, strLIZLLL);
    }

    @Override // X.InterfaceC2259211DOa
    public final void sU(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, Integer num) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.TV(buzModel, curMusicFrom, num, null, null, null);
    }

    @Override // X.InterfaceC2259251DOe
    public final void Pb(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.PV(buzModel, curMusicFrom, null, null, null);
    }

    @Override // X.InterfaceC2259251DOe
    public final void Rr(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        C2259071DNm c2259071DNm = cardBean.LIZJ;
        if (c2259071DNm != null) {
            strLIZLLL = c2259071DNm.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        chooseMusicFragment.SV(buzModel, curMusicFrom, strLIZLLL);
    }

    @Override // X.InterfaceC2259251DOe
    public final void Y5(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.OV(buzModel, viewHolder, curMusicFrom);
    }

    @Override // X.InterfaceC2259251DOe
    public final void ab(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) throws Resources.NotFoundException {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.MV(buzModel, viewHolder, curMusicFrom);
    }

    @Override // X.InterfaceC2259251DOe
    public final void ua(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
        ChooseMusicDataModel.CurMusicFrom curMusicFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        MusicInnerVBoost.LIZ();
        ChooseMusicFragment chooseMusicFragment = this.b;
        if (chooseMusicFragment.KV().k.LIZIZ()) {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Recommend;
        } else {
            curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Collection;
        }
        chooseMusicFragment.TV(buzModel, curMusicFrom, null, null, null, null);
    }
}
