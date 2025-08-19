package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.C0B59;
import X.C0FQK;
import X.C0FQL;
import X.C0L4C;
import X.C0L4X;
import X.C1315180kDh;
import X.C1363370lTQ;
import X.C18RH;
import X.C1900440zRf;
import X.C19902512nE;
import X.C2186041AaF;
import X.C2187571Aci;
import X.C2187591Ack;
import X.C2187631Aco;
import X.C2187861AdB;
import X.C2188081AdX;
import X.C2188271Adq;
import X.C2188451Ae8;
import X.C2188531AeG;
import X.C2188561AeJ;
import X.C2188881Aep;
import X.C2189041Af5;
import X.C2189081Af9;
import X.C2189241AfP;
import X.C2189261AfR;
import X.C2189291AfU;
import X.C2189431Afi;
import X.C2190521AhT;
import X.C2191221Aib;
import X.C2191251Aie;
import X.C2191591AjC;
import X.C2191621AjF;
import X.C2191871Aje;
import X.C2192731Al2;
import X.C2193121Alf;
import X.C2193281Alv;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194581Ao1;
import X.C2199431Avq;
import X.C418600GMt;
import X.C425400GfP;
import X.C540700L2j;
import X.C541140L4b;
import X.C835840Wjr;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC2187691Acu;
import X.InterfaceC2188931Aeu;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190901Ai5;
import X.InterfaceC2191941Ajl;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199991Awk;
import X.RunnableC2188811Aei;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS565S0100000_46;
import Y.ACListenerS57S0200000_46;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.dialog.DialogItem;
import com.ss.android.ugc.aweme.dsp.dialog.MusicSettingBottomDialogFragment;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSubPage;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.settings.PlaylistVideoPublishingSettingsStruct;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.Anchor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS20S1001000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS91S0201000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailFragment extends MDBaseFragment implements InterfaceC1017920cUF, InterfaceC1512505pI, InterfaceC2188931Aeu, InterfaceC2190901Ai5, InterfaceC2190111Ago, InterfaceC2187691Acu, InterfaceC2191941Ajl, IMusicQueueListener, InterfaceC2199991Awk {
    public static final /* synthetic */ int A = 0;
    public RecyclerView n;
    public C2188881Aep o;
    public View p;
    public View q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public View f9611t;
    public MinibarView u;
    public C2191221Aib v;
    public boolean w;
    public int x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/detail/MusicPlaylistDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MusicPlaylistDetailFragment";
    }

    @Override // X.InterfaceC2190111Ago
    public final void iV0(String playlistId, SongListInfo playlistHeadBean) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d2413;
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2188931Aeu
    public final boolean useMiniLuna() {
        return this.k;
    }

    public final MusicPlaylistDetailViewModel JV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (!(c1363370lTQ instanceof MusicPlaylistDetailViewModel)) {
            return null;
        }
        Intrinsics.checkNotNull(c1363370lTQ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel");
        return (MusicPlaylistDetailViewModel) c1363370lTQ;
    }

    @Override // X.InterfaceC2188931Aeu
    public final SongListInfo getPlaylistInfo() {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null) {
            return musicPlaylistDetailViewModelJV.F;
        }
        return null;
    }

    @Override // X.InterfaceC2188931Aeu
    public final String getPreviousPage() {
        MobParam mobParam;
        String enterFrom;
        PageContext pageContext = this.e;
        if (pageContext == null || (mobParam = pageContext.c) == null || (enterFrom = mobParam.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (mutableLiveData = musicPlaylistDetailViewModelJV.f9614m) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && !musicPlaylistDetailViewModelJV.C && hasMore()) {
            musicPlaylistDetailViewModelJV.loadMore();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        registerObserver(false);
        EventBusWrapper.unregister(this);
        FileUtils.LJIIIZ(C541140L4b.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        SongListInfo songListInfo;
        super.onResume();
        if (this.w) {
            this.w = false;
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
            if (musicPlaylistDetailViewModelJV != null && (songListInfo = musicPlaylistDetailViewModelJV.F) != null) {
                String id = songListInfo.getId();
                if (id == null) {
                    id = "";
                }
                NV(id, songListInfo);
            }
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && !musicPlaylistDetailViewModelJV.C && hasMore()) {
            musicPlaylistDetailViewModelJV.loadMore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPlaylistDetailFragment() {
        super(new Page(null, MiniLunaPage.PLAYLIST, null));
        MiniLunaPage.Companion.getClass();
        this.s = true;
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(204));
        this.z = LazyKt__LazyJVMKt.lazy((MusicPlaylistDetailFragment$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MusicPlaylistDetailFragment$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final int HV() {
        MinibarView minibarView = this.u;
        if (minibarView != null && minibarView.u) {
            return (minibarView.getHeight() - IV(R.dimen.__res_0x7f07075b)) + IV(R.dimen.__res_0x7f07075f);
        }
        return IV(R.dimen.__res_0x7f070760);
    }

    @Override // X.InterfaceC2187691Acu
    public final void Qa() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ALambdaS571S0200000_46 aLambdaS571S0200000_46 = new ALambdaS571S0200000_46(activity, this, 41);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                TimonMedia.withReadPermission(activity2, "bpea-music-playlist-detail-upload-video", MediaPickType.TYPE_IMAGE_AND_VIDEO, new TimonMediaCallback<Unit>() { // from class: X.0wl7
                    @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                    public final void LIZ(int i, Unit unit, String str) {
                        Context applicationContext;
                        if (i != ResultCode.RESULT_OK.getValue()) {
                            Context context = this.LIZ.getContext();
                            if (context != null) {
                                applicationContext = context.getApplicationContext();
                            } else {
                                applicationContext = null;
                            }
                            DmtToast.makeNeutralToast(applicationContext, this.LIZ.getString(R.string.__res_0x7f117654)).show();
                        }
                    }
                }, new ALambdaS877S0100000_46(aLambdaS571S0200000_46, (Function0<Unit>) 380));
            }
        }
    }

    public final void SV() {
        int i;
        View view = this.q;
        int i2 = 0;
        if (view != null) {
            if (this.r && this.s) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = this.p;
        if (view2 != null) {
            if (!this.r) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
    }

    @Override // X.InterfaceC2191941Ajl
    public final void Xs() {
        if (getContext() != null) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setMessage(R.string.__res_0x7f116091);
            builder.setPositiveButton(R.string.__res_0x7f116090, new ACListenerS565S0100000_46(this, 4));
            builder.setNegativeButton(R.string.__res_0x7f11608f, new DialogInterface.OnClickListener() { // from class: X.1Aek
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.create().showDmtDialog();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final HashMap<String, String> xV() {
        String str;
        String str2;
        MDPageKey mDPageKey;
        HashMap<String, String> map = new HashMap<>();
        PageContext pageContext = this.e;
        if (pageContext != null && (mDPageKey = pageContext.b) != null) {
            str = C2191621AjF.LIZJ(mDPageKey).LIZLLL;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        map.put("from_group_id", str);
        map.put("from_group_type", "user");
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (str2 = musicPlaylistDetailViewModelJV.e) != null) {
            str3 = str2;
        }
        map.put("group_id", str3);
        map.put("group_type", "playlist");
        return map;
    }

    @Override // X.InterfaceC2191941Ajl
    public final void Ue() {
        SongListInfo songListInfo;
        Object second;
        Context context = getContext();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        PageContext pageContext = null;
        MiniLunaPageParams miniLunaPageParams = null;
        if (musicPlaylistDetailViewModelJV != null) {
            songListInfo = musicPlaylistDetailViewModelJV.F;
        } else {
            songListInfo = null;
        }
        Pair pair = new Pair(context, songListInfo);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            SongListInfo songListInfo2 = (SongListInfo) second;
            Context context2 = (Context) first;
            PageContext pageContext2 = this.e;
            if (pageContext2 != null) {
                PageContext.CREATOR.getClass();
                PageContext pageContextLIZ = C2191591AjC.LIZ(pageContext2);
                MobParam mobParam = pageContextLIZ.c;
                if (mobParam != null) {
                    String str = pageContextLIZ.a;
                    if (str == null) {
                        str = "";
                    }
                    mobParam.setEnterFrom(str);
                }
                MiniLunaPageParams miniLunaPageParams2 = pageContextLIZ.f;
                if (miniLunaPageParams2 != null) {
                    miniLunaPageParams = (MiniLunaPageParams) C418600GMt.LIZ(miniLunaPageParams2);
                }
                pageContextLIZ.g = miniLunaPageParams;
                pageContext = pageContextLIZ;
            }
            C2187631Aco.LIZ(context2, songListInfo2, pageContext, this.k);
        }
    }

    @Override // X.InterfaceC2191941Ajl
    public final void Yb() {
        SongListInfo songListInfo;
        Object second;
        Integer numValueOf;
        PageContext pageContextLIZ;
        SongListInfo songListInfo2;
        Context context = getContext();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        MiniLunaPageParams miniLunaPageParams = null;
        if (musicPlaylistDetailViewModelJV != null) {
            songListInfo = musicPlaylistDetailViewModelJV.F;
        } else {
            songListInfo = null;
        }
        Pair pair = new Pair(context, songListInfo);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            Context context2 = (Context) first;
            String id = ((SongListInfo) second).getId();
            if (id != null) {
                MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
                if (musicPlaylistDetailViewModelJV2 != null && (songListInfo2 = musicPlaylistDetailViewModelJV2.F) != null) {
                    numValueOf = Integer.valueOf(songListInfo2.getCategory());
                } else {
                    numValueOf = null;
                }
                PageContext pageContext = this.e;
                if (pageContext != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ = C2191591AjC.LIZ(pageContext);
                    MobParam mobParam = pageContextLIZ.c;
                    if (mobParam != null) {
                        String str = pageContextLIZ.a;
                        if (str == null) {
                            str = "";
                        }
                        mobParam.setEnterFrom(str);
                    }
                    MiniLunaPageParams miniLunaPageParams2 = pageContextLIZ.f;
                    if (miniLunaPageParams2 != null) {
                        miniLunaPageParams = (MiniLunaPageParams) C418600GMt.LIZ(miniLunaPageParams2);
                    }
                    pageContextLIZ.g = miniLunaPageParams;
                } else {
                    pageContextLIZ = null;
                }
                C540700L2j.LIZ(context2, id, numValueOf, pageContextLIZ, false, this.k);
            }
        }
    }

    @Override // X.InterfaceC2187691Acu
    public final void nW0() {
        String str;
        String str2;
        String str3;
        PageContext pageContext;
        C2192731Al2 c2192731Al2;
        SongListInfo songListInfo;
        PlaylistPicURLStruct picUrl;
        List<String> urlList;
        Context context = getContext();
        if (context != null) {
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
            if (musicPlaylistDetailViewModelJV == null || (str = musicPlaylistDetailViewModelJV.e) == null) {
                str = "";
            }
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
            if (musicPlaylistDetailViewModelJV2 == null || (str2 = musicPlaylistDetailViewModelJV2.D) == null) {
                str2 = "";
            }
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV3 = JV();
            if (musicPlaylistDetailViewModelJV3 == null || (songListInfo = musicPlaylistDetailViewModelJV3.F) == null || (picUrl = songListInfo.getPicUrl()) == null || (urlList = picUrl.getUrlList()) == null || (str3 = (String) CollectionsKt___CollectionsKt.first((List) urlList)) == null) {
                str3 = "";
            }
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV4 = JV();
            if (musicPlaylistDetailViewModelJV4 != null) {
                pageContext = musicPlaylistDetailViewModelJV4.b;
            } else {
                pageContext = null;
            }
            C0L4X.LIZ(context, str, str2, str3, pageContext, null);
            C2191221Aib c2191221Aib = this.v;
            if (c2191221Aib != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null) {
                c2192731Al2.pause(null);
            }
        }
    }

    @Override // X.InterfaceC2188931Aeu
    public final void onProfileClick() {
        String uid;
        String secUid;
        SongListOwnerInfo songListOwnerInfo;
        SongListOwnerInfo songListOwnerInfo2;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (songListOwnerInfo2 = musicPlaylistDetailViewModelJV.E) != null) {
            uid = songListOwnerInfo2.getUid();
        } else {
            uid = null;
        }
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
        if (musicPlaylistDetailViewModelJV2 != null && (songListOwnerInfo = musicPlaylistDetailViewModelJV2.E) != null) {
            secUid = songListOwnerInfo.getSecUid();
        } else {
            secUid = null;
        }
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(secUid)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://user/profile/");
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_user_id", secUid);
            smartRouteBuildRoute.withParam("enter_from", "song_list");
            smartRouteBuildRoute.open();
            C2191221Aib c2191221Aib = this.v;
            if (c2191221Aib != null) {
                c2191221Aib.LIZ.pause(null);
                c2191221Aib.LIZIZ.pause(null);
                c2191221Aib.LIZLLL.pause(null);
            }
        }
    }

    public final void GV() {
        MiniLunaSubPage miniLunaSubPage;
        String string;
        SongListInfo songListInfo;
        SongListOwnerInfo ownerInfo;
        if (!this.k || this.x == 0) {
            return;
        }
        Bundle arguments = getArguments();
        int i = 2;
        if (arguments != null) {
            i = arguments.getInt("intent_key_playlist_category", 2);
        }
        if (i != 1) {
            if (i != 4) {
                Bundle arguments2 = getArguments();
                String uid = null;
                if (arguments2 != null) {
                    string = arguments2.getString("EXTRA_KEY_OWNER_USER_ID");
                } else {
                    string = null;
                }
                if (this.x == 1) {
                    if (Intrinsics.areEqual(string, AccountProxyService.userService().getCurUserId())) {
                        MiniLunaSubPage.Companion.getClass();
                        miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_SELF_PLAYLIST;
                    } else {
                        MiniLunaSubPage.Companion.getClass();
                        miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_COLLECT_PLAYLIST;
                    }
                } else {
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
                    if (musicPlaylistDetailViewModelJV != null && (songListInfo = musicPlaylistDetailViewModelJV.F) != null && (ownerInfo = songListInfo.getOwnerInfo()) != null) {
                        uid = ownerInfo.getUid();
                    }
                    if (Intrinsics.areEqual(uid, string)) {
                        MiniLunaSubPage.Companion.getClass();
                        miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_OTHER_PLAYLIST;
                    } else {
                        MiniLunaSubPage.Companion.getClass();
                        miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_COLLECT_PLAYLIST;
                    }
                }
            } else {
                MiniLunaSubPage.Companion.getClass();
                miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_DOUYIN_FAVORITE_TRACK;
            }
        } else {
            MiniLunaSubPage.Companion.getClass();
            miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_LUNA_FAVORITE_TRACK;
        }
        this.c.setSubPage(miniLunaSubPage);
    }

    @Override // X.InterfaceC2191941Ajl
    public final void dx() {
        SongListInfo songListInfo;
        Object second;
        Context context = getContext();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        String str = null;
        if (musicPlaylistDetailViewModelJV != null) {
            songListInfo = musicPlaylistDetailViewModelJV.F;
        } else {
            songListInfo = null;
        }
        Pair pair = new Pair(context, songListInfo);
        if (pair.getFirst() != null && (second = pair.getSecond()) != null) {
            final SongListInfo songListInfo2 = (SongListInfo) second;
            C0FQK c0fqk = MusicSettingBottomDialogFragment.Companion;
            String string = getString(R.string.__res_0x7f1160a3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i = 2;
            DialogItem[] dialogItemArr = {new DialogItem(i, getString(R.string.__res_0x7f11609a), str, 10), new DialogItem(0, getString(R.string.__res_0x7f116098), getString(R.string.__res_0x7f116099), i)};
            int privacyStatus = songListInfo2.getPrivacyStatus();
            c0fqk.getClass();
            final MusicSettingBottomDialogFragment musicSettingBottomDialogFragment = new MusicSettingBottomDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("KEY_TITLE", string);
            bundle.putParcelableArray("KEY_DIALOG_ITEM_ARRAY", dialogItemArr);
            bundle.putInt("KEY_CUR_ID", privacyStatus);
            musicSettingBottomDialogFragment.setArguments(bundle);
            musicSettingBottomDialogFragment.setOnItemClickListener(new C0FQL() { // from class: X.1Aeb
                @Override // X.C0FQL
                public final void onItemClick(int i2) {
                    String str2;
                    SongListInfo songListInfo3;
                    String playlistId = songListInfo2.getId();
                    Intrinsics.checkNotNull(playlistId);
                    int privacyStatus2 = songListInfo2.getPrivacyStatus();
                    Intrinsics.checkNotNullParameter(playlistId, "playlistId");
                    String str3 = "public";
                    if (privacyStatus2 == 0) {
                        str2 = "private";
                    } else if (privacyStatus2 == 2) {
                        str2 = "public";
                    } else {
                        str2 = "error: " + privacyStatus2;
                    }
                    if (i2 == 0) {
                        str3 = "private";
                    } else if (i2 != 2) {
                        str3 = "error: " + i2;
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", "playlist_detail");
                    eventMapBuilder.appendParam("playlist_id", playlistId);
                    eventMapBuilder.appendParam("from_status", str2);
                    eventMapBuilder.appendParam("to_status", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("change_authorization", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistChangeAuthorization", "(Ljava/lang/String;II)V", "0");
                    musicSettingBottomDialogFragment.dismissAllowingStateLoss();
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = this.JV();
                    if (musicPlaylistDetailViewModelJV2 != null && (songListInfo3 = musicPlaylistDetailViewModelJV2.F) != null) {
                        musicPlaylistDetailViewModelJV2.f9615t.setValue(Boolean.TRUE);
                        Disposable disposableSubscribe = DspRepository.LJIILIIL(musicPlaylistDetailViewModelJV2.e, null, null, null, Integer.valueOf(i2), musicPlaylistDetailViewModelJV2.g).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS91S0201000_46(songListInfo3, i2, musicPlaylistDetailViewModelJV2, 4), 54), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(musicPlaylistDetailViewModelJV2, 36), 54));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        C2189431Afi.LIZ(disposableSubscribe, musicPlaylistDetailViewModelJV2);
                        SecApiImpl.LIZ().reportData("douyin_playlist_create");
                    }
                }
            });
            FragmentManager fragmentManager = getFragmentManager();
            Intrinsics.checkNotNull(fragmentManager);
            musicSettingBottomDialogFragment.show(fragmentManager, getTag());
        }
    }

    @Override // X.InterfaceC2191941Ajl
    public final void iB() {
        String str;
        Object second;
        Integer numValueOf;
        PageContext pageContextLIZ;
        MobParam mobParam;
        String previousPage;
        String str2;
        List<MusicPlaylistWrapper> list;
        SongListInfo songListInfo;
        Context context = getContext();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        MiniLunaPageParams miniLunaPageParams = null;
        if (musicPlaylistDetailViewModelJV != null) {
            str = musicPlaylistDetailViewModelJV.e;
        } else {
            str = null;
        }
        Pair pair = new Pair(context, str);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            String str3 = (String) second;
            Context context2 = (Context) first;
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
            if (musicPlaylistDetailViewModelJV2 != null && (songListInfo = musicPlaylistDetailViewModelJV2.F) != null) {
                numValueOf = Integer.valueOf(songListInfo.getCategory());
            } else {
                numValueOf = null;
            }
            PageContext pageContext = this.e;
            if (pageContext != null) {
                PageContext.CREATOR.getClass();
                pageContextLIZ = C2191591AjC.LIZ(pageContext);
                MobParam mobParam2 = pageContextLIZ.c;
                if (mobParam2 != null) {
                    mobParam2.setEnterMethod("setting");
                }
                MobParam mobParam3 = pageContextLIZ.c;
                if (mobParam3 != null) {
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV3 = JV();
                    if (musicPlaylistDetailViewModelJV3 != null && (list = musicPlaylistDetailViewModelJV3.A) != null && ((ArrayList) list).size() == 1) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    mobParam3.setEmpty(str2);
                }
                MobParam mobParam4 = pageContextLIZ.c;
                String str4 = "";
                if (mobParam4 != null) {
                    String str5 = pageContextLIZ.a;
                    if (str5 == null) {
                        str5 = "";
                    }
                    mobParam4.setEnterFrom(str5);
                }
                MobParam mobParam5 = pageContextLIZ.c;
                if (mobParam5 != null) {
                    PageContext pageContext2 = this.e;
                    if (pageContext2 != null && (mobParam = pageContext2.c) != null && (previousPage = mobParam.getPreviousPage()) != null) {
                        str4 = previousPage;
                    }
                    mobParam5.setPreviousPage(str4);
                }
                MiniLunaPageParams miniLunaPageParams2 = pageContextLIZ.f;
                if (miniLunaPageParams2 != null) {
                    miniLunaPageParams = (MiniLunaPageParams) C418600GMt.LIZ(miniLunaPageParams2);
                }
                pageContextLIZ.g = miniLunaPageParams;
            } else {
                pageContextLIZ = null;
            }
            C2187571Aci.LIZ(context2, str3, numValueOf, pageContextLIZ, null, null, this.k, 112);
        }
    }

    @Override // X.InterfaceC2187691Acu
    public final void pe() {
        String str;
        String str2;
        C2192731Al2 c2192731Al2;
        Context context = getContext();
        if (context != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            RecordConfig.Builder builder = new RecordConfig.Builder();
            Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
            if (musicPlaylistDetailViewModelJV != null) {
                str = musicPlaylistDetailViewModelJV.e;
            } else {
                str = null;
            }
            anchor.setId(str);
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
            if (musicPlaylistDetailViewModelJV2 != null) {
                str2 = musicPlaylistDetailViewModelJV2.D;
            } else {
                str2 = null;
            }
            anchor.setTitle(str2);
            anchor.setTag(C2191871Aje.LIZIZ());
            anchor.setType(AnchorBusinessType.MUSIC_PLAYLIST.getTYPE());
            anchor.setSource(1);
            anchor.setFrom("outer_add");
            if (StringUtilsKt.isNonNullOrEmpty(C0L4C.LIZ().getAnchorUrl())) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(C0L4C.LIZ().getAnchorUrl()));
                anchor.setIcon(urlModel);
            }
            builder.nonCommerceAnchor(anchor);
            builder.shootWay("my_playlist_shoot_entrance");
            builder.enterFrom("playlist_detail");
            builder.shootEnterFrom("playlist_detail");
            builder.enterMethod("my_playlist_shoot_entrance");
            builder.creationId(string);
            C425400GfP.LIZ(context, "playlist_detail", builder.build());
            C2191221Aib c2191221Aib = this.v;
            if (c2191221Aib != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null) {
                c2192731Al2.pause(null);
            }
            MusicLoggerUtil.LJJLIIIIJ("playlist_detail", string, "my_music", null, null, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        C2192731Al2 c2192731Al2;
        String string;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) MusicPlaylistDetailViewModel.class);
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModel = (MusicPlaylistDetailViewModel) viewModel;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("intent_key_playlist_id", "")) != null) {
            str = string;
        }
        musicPlaylistDetailViewModel.getClass();
        musicPlaylistDetailViewModel.e = str;
        Bundle arguments2 = getArguments();
        int i = 2;
        if (arguments2 != null) {
            i = arguments2.getInt("intent_key_playlist_category", 2);
        }
        musicPlaylistDetailViewModel.f = i;
        Bundle arguments3 = getArguments();
        boolean z = false;
        if (arguments3 != null && arguments3.getBoolean("mini_luna", false)) {
            z = true;
        }
        musicPlaylistDetailViewModel.g = z;
        PageContext pageContext = this.e;
        musicPlaylistDetailViewModel.b = pageContext;
        C2191221Aib c2191221Aib = this.v;
        MDPageKey mDPageKey = null;
        if (c2191221Aib != null) {
            c2192731Al2 = c2191221Aib.LIZIZ;
        } else {
            c2192731Al2 = null;
        }
        musicPlaylistDetailViewModel.d = c2192731Al2;
        if (pageContext != null) {
            mDPageKey = pageContext.b;
        }
        musicPlaylistDetailViewModel.c = mDPageKey;
        C2189081Af9 c2189081Af9 = new C2189081Af9();
        c2189081Af9.LIZ = true;
        MinibarLogicCenter minibarLogicCenter = musicPlaylistDetailViewModel.H;
        minibarLogicCenter.getClass();
        minibarLogicCenter.l = c2189081Af9;
        musicPlaylistDetailViewModel.H.LIZIZ(new C2191251Aie(musicPlaylistDetailViewModel.c, musicPlaylistDetailViewModel.I, AccountProxyService.userService().isLogin(), true, false));
        return (C1363370lTQ) viewModel;
    }

    @Override // X.InterfaceC2188931Aeu
    public final void mE() {
        String str;
        String str2;
        MobParam mobParam;
        String queueName;
        String str3;
        C2194521Anv c2194521Anv;
        C2194581Ao1 c2194581Ao1;
        SongListInfo songListInfo;
        CopyrightStatus copyrightStatus;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        C2194581Ao1 c2194581Ao12 = null;
        if (musicPlaylistDetailViewModelJV != null && ((ArrayList) musicPlaylistDetailViewModelJV.A).size() > 1) {
            Iterator it = ((ArrayList) musicPlaylistDetailViewModelJV.A).iterator();
            while (it.hasNext()) {
                MusicPlaylistWrapper musicPlaylistWrapper = (MusicPlaylistWrapper) it.next();
                Object data = musicPlaylistWrapper.getData();
                if ((data instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) data) != null) {
                    CopyrightStatus copyrightStatus2 = c2194521Anv.LJIJ;
                    if (copyrightStatus2 == null || !copyrightStatus2.canPlay()) {
                        Object data2 = musicPlaylistWrapper.getData();
                        if (data2 instanceof C2194521Anv) {
                            c2194581Ao1 = (C2194581Ao1) data2;
                        } else {
                            c2194581Ao1 = null;
                        }
                        if (C2193281Alv.LIZ(c2194581Ao1) || ((songListInfo = musicPlaylistDetailViewModelJV.F) != null && songListInfo.getCategory() == 4 && (!musicPlaylistDetailViewModelJV.g || ((copyrightStatus = c2194521Anv.LJIJ) != null && copyrightStatus.canPlay())))) {
                        }
                    }
                    Object data3 = musicPlaylistWrapper.getData();
                    Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                    c2194581Ao12 = (C2194581Ao1) data3;
                    break;
                }
            }
        }
        D3(c2194581Ao12);
        String str4 = "";
        if (this.k) {
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
            if (musicPlaylistDetailViewModelJV2 != null && (str3 = musicPlaylistDetailViewModelJV2.e) != null) {
                str4 = str3;
            }
            MiniLunaCommonParams commonParams = C2189291AfU.LIZ(this.e, DspType.MINI);
            MiniLunaPage.Companion.getClass();
            String fromPage = MiniLunaPage.LIBRARY.getPage();
            Intrinsics.checkNotNullParameter(commonParams, "commonParams");
            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("type", "audio_play_all");
            eventMapBuilder.appendParam("group_type", "playlist");
            eventMapBuilder.appendParam("group_id", str4);
            eventMapBuilder.appendParam("from_page", fromPage);
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, commonParams);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("view_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logPlaylistPlayAllViewClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Ljava/lang/String;)V", "0");
            return;
        }
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV3 = JV();
        if (musicPlaylistDetailViewModelJV3 != null && musicPlaylistDetailViewModelJV3.dl1()) {
            str = "playlist_detail";
        } else {
            str = "others_playlist_detail";
        }
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV4 = JV();
        if (musicPlaylistDetailViewModelJV4 == null || (str2 = musicPlaylistDetailViewModelJV4.e) == null) {
            str2 = "";
        }
        PageContext pageContext = this.e;
        if (pageContext != null && (mobParam = pageContext.c) != null && (queueName = mobParam.getQueueName()) != null) {
            str4 = queueName;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("queue_name", str4);
        eventMapBuilderNewBuilder.appendParam("playlist_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("play_all", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logClickPlayAll", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        Serializable serializable;
        SongListInfo songListInfo;
        String secUid;
        String secUid2;
        boolean z;
        SongListInfo songListInfo2;
        SongListStatusInfo statusInfo;
        String secUid3;
        String errReason;
        String string;
        SongListStatusInfo statusInfo2;
        SongListStatusInfo statusInfo3;
        SongListOwnerInfo ownerInfo;
        SongListInfo songListInfo3;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null) {
            musicPlaylistDetailViewModelJV.h.observe(this, new C0B59(new ALambdaS518S0200000_46(this, musicPlaylistDetailViewModelJV, 74)));
            musicPlaylistDetailViewModelJV.i.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 310)));
            musicPlaylistDetailViewModelJV.f9614m.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 311)));
            musicPlaylistDetailViewModelJV.n.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 312)));
            musicPlaylistDetailViewModelJV.o.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 313)));
            musicPlaylistDetailViewModelJV.p.observe(this, new C0B59(new ALambdaS890S0100000_6(this, 681)));
            musicPlaylistDetailViewModelJV.r.observe(this, new C0B59(new ALambdaS890S0100000_6(this, 682)));
            musicPlaylistDetailViewModelJV.k.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 314)));
            musicPlaylistDetailViewModelJV.s.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 315)));
            musicPlaylistDetailViewModelJV.f9615t.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 301)));
            musicPlaylistDetailViewModelJV.u.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 302)));
            musicPlaylistDetailViewModelJV.v.observe(this, new C0B59(new ALambdaS518S0200000_46(this, musicPlaylistDetailViewModelJV, 73)));
            musicPlaylistDetailViewModelJV.y.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 303)));
            musicPlaylistDetailViewModelJV.w.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 304)));
            musicPlaylistDetailViewModelJV.l.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 305)));
            musicPlaylistDetailViewModelJV.q.observe(this, new C0B59(new ALambdaS890S0100000_6(this, 680)));
            musicPlaylistDetailViewModelJV.x.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 306)));
            musicPlaylistDetailViewModelJV.z.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 307)));
            musicPlaylistDetailViewModelJV.j.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 308)));
            musicPlaylistDetailViewModelJV.G.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 309)));
            Bundle arguments = getArguments();
            String secUid4 = null;
            if (arguments != null) {
                serializable = arguments.getSerializable("intent_key_playlist_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof SongListInfo) && (songListInfo = (SongListInfo) serializable) != null) {
                musicPlaylistDetailViewModelJV.gl1(songListInfo);
                MusicPlaylistHeadBeanWrapper musicPlaylistHeadBeanWrapper = new MusicPlaylistHeadBeanWrapper();
                musicPlaylistHeadBeanWrapper.setData(musicPlaylistDetailViewModelJV.F);
                ((ArrayList) musicPlaylistDetailViewModelJV.A).add(musicPlaylistHeadBeanWrapper);
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo = musicPlaylistDetailViewModelJV.E;
                if (songListOwnerInfo != null) {
                    secUid = songListOwnerInfo.getSecUid();
                } else {
                    secUid = null;
                }
                if (!Intrinsics.areEqual(curSecUserId, secUid) && (songListInfo3 = musicPlaylistDetailViewModelJV.F) != null && songListInfo3.getPrivacyStatus() == 0) {
                    musicPlaylistDetailViewModelJV.q.postValue(Boolean.TRUE);
                    musicPlaylistDetailViewModelJV.f9614m.postValue(Boolean.FALSE);
                } else {
                    musicPlaylistDetailViewModelJV.B = 0L;
                    musicPlaylistDetailViewModelJV.f9614m.postValue(Boolean.FALSE);
                    musicPlaylistDetailViewModelJV.h.postValue(musicPlaylistDetailViewModelJV.A);
                    MutableLiveData<Boolean> mutableLiveData = musicPlaylistDetailViewModelJV.s;
                    String curSecUserId2 = AccountProxyService.userService().getCurSecUserId();
                    SongListOwnerInfo songListOwnerInfo2 = musicPlaylistDetailViewModelJV.E;
                    if (songListOwnerInfo2 != null) {
                        secUid2 = songListOwnerInfo2.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    if (!Intrinsics.areEqual(curSecUserId2, secUid2) && !musicPlaylistDetailViewModelJV.Yk1()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    mutableLiveData.postValue(Boolean.valueOf(z));
                }
                SongListInfo songListInfo4 = musicPlaylistDetailViewModelJV.F;
                if (songListInfo4 != null && (statusInfo = songListInfo4.getStatusInfo()) != null && statusInfo.getStatus() == 6) {
                    SongListInfo songListInfo5 = musicPlaylistDetailViewModelJV.F;
                    if (songListInfo5 != null && (ownerInfo = songListInfo5.getOwnerInfo()) != null) {
                        secUid3 = ownerInfo.getSecUid();
                    } else {
                        secUid3 = null;
                    }
                    if (Intrinsics.areEqual(secUid3, AccountProxyService.userService().getCurSecUserId())) {
                        Lazy lazy = MusicKVUtils.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(musicPlaylistDetailViewModelJV.e);
                        sb.append('-');
                        sb.append(AccountProxyService.userService().getCurSecUserId());
                        if (((Boolean) MusicKVUtils.LIZLLL(StringBuilderCache.release(sb), Boolean.TRUE)).booleanValue()) {
                            MutableLiveData<String> mutableLiveData2 = musicPlaylistDetailViewModelJV.o;
                            SongListInfo songListInfo6 = musicPlaylistDetailViewModelJV.F;
                            if (songListInfo6 != null && (statusInfo3 = songListInfo6.getStatusInfo()) != null) {
                                errReason = statusInfo3.getErrReason();
                            } else {
                                errReason = null;
                            }
                            if (StringUtilsKt.isNonNullOrEmpty(errReason)) {
                                SongListInfo songListInfo7 = musicPlaylistDetailViewModelJV.F;
                                if (songListInfo7 != null && (statusInfo2 = songListInfo7.getStatusInfo()) != null) {
                                    string = statusInfo2.getErrReason();
                                } else {
                                    string = null;
                                }
                            } else {
                                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116815);
                            }
                            mutableLiveData2.postValue(string);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(musicPlaylistDetailViewModelJV.e);
                            sb2.append('-');
                            sb2.append(AccountProxyService.userService().getCurSecUserId());
                            MusicKVUtils.LJI(Boolean.FALSE, StringBuilderCache.release(sb2));
                        }
                    }
                }
                String curSecUserId3 = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo3 = musicPlaylistDetailViewModelJV.E;
                if (songListOwnerInfo3 != null) {
                    secUid4 = songListOwnerInfo3.getSecUid();
                }
                if (Intrinsics.areEqual(curSecUserId3, secUid4) && (songListInfo2 = musicPlaylistDetailViewModelJV.F) != null) {
                    Lazy lazy2 = MusicPlaylistChangeDispatcher.LIZ;
                    MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailViewModelJV.e, songListInfo2, PlaylistChangeActionEnum.DETAIL_INFO_POST);
                    return;
                }
                return;
            }
            musicPlaylistDetailViewModelJV.initData();
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void H90(List<C2187861AdB> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Io(List<? extends C2194521Anv> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC2188931Aeu
    public final void Z2(boolean z) {
        this.s = !z;
        SV();
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        onPlayStateChange(false);
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        onPlayStateChange(true);
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // X.InterfaceC2190901Ai5
    public final void qn(List<String> sortedData) {
        Intrinsics.checkNotNullParameter(sortedData, "sortedData");
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        onPlayStateChange(true);
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        onPlayStateChange(false);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        registerObserver(true);
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        String str;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null) {
            str = musicPlaylistDetailViewModelJV.e;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(playlistId, str) && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    public final int IV(int i) {
        Resources resources;
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            return (int) resources.getDimension(i);
        }
        return 0;
    }

    @Override // X.InterfaceC2188931Aeu
    public final void P2(C2194521Anv dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        KV(dataSource);
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116304).show();
    }

    public final void RV(int i) {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null) {
            if (i == 0) {
                musicPlaylistDetailViewModelJV.H.LJIIJJI(false);
            } else {
                musicPlaylistDetailViewModelJV.H.LJIIJ(false);
            }
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Wi0(String playlistId) {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModel;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModel2;
        List<MusicPlaylistWrapper> list;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModel3;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        C1363370lTQ c1363370lTQ = this.f;
        String str = null;
        if ((c1363370lTQ instanceof MusicPlaylistDetailViewModel) && (musicPlaylistDetailViewModel3 = (MusicPlaylistDetailViewModel) c1363370lTQ) != null) {
            str = musicPlaylistDetailViewModel3.e;
        }
        if (Intrinsics.areEqual(playlistId, str)) {
            C2188881Aep c2188881Aep = this.o;
            if (c2188881Aep != null) {
                c2188881Aep.clearData();
            }
            C1363370lTQ c1363370lTQ2 = this.f;
            if ((c1363370lTQ2 instanceof MusicPlaylistDetailViewModel) && (musicPlaylistDetailViewModel2 = (MusicPlaylistDetailViewModel) c1363370lTQ2) != null && (list = musicPlaylistDetailViewModel2.A) != null) {
                ((ArrayList) list).clear();
            }
            C1363370lTQ c1363370lTQ3 = this.f;
            if ((c1363370lTQ3 instanceof MusicPlaylistDetailViewModel) && (musicPlaylistDetailViewModel = (MusicPlaylistDetailViewModel) c1363370lTQ3) != null) {
                musicPlaylistDetailViewModel.initData();
            }
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV;
        List<MusicPlaylistWrapper> list;
        C2188881Aep c2188881Aep;
        if (!z && (musicPlaylistDetailViewModelJV = JV()) != null && (list = musicPlaylistDetailViewModelJV.A) != null && ((ArrayList) list).size() > 1 && (c2188881Aep = this.o) != null) {
            c2188881Aep.o = null;
            c2188881Aep.LLLLLJIL(R.string.__res_0x7f11226e);
            c2188881Aep.setShowFooter(true);
            c2188881Aep.LLLLLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        MDPageKey mDPageKey;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        PageContext pageContext = this.e;
        if (pageContext != null && (mDPageKey = pageContext.b) != null) {
            this.v = C2191621AjF.LIZLLL(mDPageKey);
        }
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            i = arguments.getInt("EXTRA_KEY_FROM_MY_LIBRARY", 0);
        }
        this.x = i;
        GV();
    }

    public final void KV(C2194581Ao1 c2194581Ao1) {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        String str;
        int iLLLLZIL;
        if (this.k && (c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.e, DspType.MINI);
            NetMediaType netMediaTypeLJII = C2194531Anw.LJII(lunaOriginData);
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
            if (musicPlaylistDetailViewModelJV == null || (str = musicPlaylistDetailViewModelJV.e) == null) {
                str = "";
            }
            String strLIZ = C2188451Ae8.LIZ(netMediaTypeLJII);
            String serverValue = netMediaTypeLJII.getServerValue();
            String playableId = lunaOriginData.getPlayableId();
            C2188881Aep c2188881Aep = this.o;
            if (c2188881Aep != null) {
                iLLLLZIL = c2188881Aep.LLLLZIL(c2194581Ao1.getId());
            } else {
                iLLLLZIL = 0;
            }
            MiniLunaLoggerUtil.LJJII(str, strLIZ, serverValue, playableId, iLLLLZIL, miniLunaCommonParamsLIZ);
        }
    }

    @Override // X.InterfaceC2188931Aeu
    public final void R1(C2194521Anv dataSource) {
        String secUid;
        Context context;
        SongListOwnerInfo songListOwnerInfo;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (songListOwnerInfo = musicPlaylistDetailViewModelJV.E) != null) {
            secUid = songListOwnerInfo.getSecUid();
        } else {
            secUid = null;
        }
        if (Intrinsics.areEqual(curSecUserId, secUid) && (context = getContext()) != null) {
            AlertDialogHelper alertDialogHelper = new AlertDialogHelper(context);
            ArrayList arrayList = new ArrayList();
            String string = context.getString(R.string.__res_0x7f116073);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
            alertDialogHelper.setItems((CharSequence[]) arrayList.toArray(new CharSequence[0]), new ACListenerS264S0200000_46(this, dataSource, 4));
            alertDialogHelper.show();
        }
    }

    @Override // X.InterfaceC2188931Aeu
    public final void SH(SongListInfo data) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct = C2199431Avq.LIZ;
        String strLIZ = C2199431Avq.LIZ(data);
        if (strLIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            Context context = getContext();
            if (context != null) {
                DuxToast.showText(context, strLIZ);
            }
        } else {
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
            if (musicPlaylistDetailViewModelJV == null || (str = musicPlaylistDetailViewModelJV.e) == null) {
                str = "";
            }
            MusicPlaylistShootBottomFragment musicPlaylistShootBottomFragment = new MusicPlaylistShootBottomFragment(str, this, true);
            FragmentManager fragmentManager = getFragmentManager();
            Intrinsics.checkNotNull(fragmentManager);
            musicPlaylistShootBottomFragment.show(fragmentManager, getTag());
        }
        String id = data.getId();
        if (id != null) {
            str2 = id;
        }
        if (strLIZ.length() == 0) {
            strLIZ = "available";
        }
        MusicLoggerUtil.LJIIZILJ(str2, strLIZ, null, null, null, null);
    }

    @Override // X.InterfaceC2188931Aeu
    public final void a(C2194521Anv dataSource) {
        String secUid;
        SongListOwnerInfo songListOwnerInfo;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        KV(dataSource);
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (songListOwnerInfo = musicPlaylistDetailViewModelJV.E) != null) {
            secUid = songListOwnerInfo.getSecUid();
        } else {
            secUid = null;
        }
        if (!Intrinsics.areEqual(curSecUserId, secUid)) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f1156e7).show();
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setMessage(R.string.__res_0x7f116083);
        builder.setPositiveButton(R.string.__res_0x7f116090, new ACListenerS264S0200000_46(this, dataSource, 5));
        builder.setNegativeButton(R.string.__res_0x7f11608f, new DialogInterface.OnClickListener() { // from class: X.1Aem
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().showDmtDialog();
    }

    @Subscribe
    public final void onCollectReceive(CollectStatusChanged event) {
        SongListInfo songListInfo;
        C2194521Anv c2194521AnvLIZ;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (songListInfo = musicPlaylistDetailViewModelJV.F) != null && songListInfo.getCategory() == 4 && (c2194521AnvLIZ = event.LIZ()) != null) {
            String str3 = "";
            if (event.LIZIZ() == CollectStatus.COLLECTED) {
                List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
                MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
                if (musicPlaylistDetailViewModelJV2 != null && (str2 = musicPlaylistDetailViewModelJV2.e) != null) {
                    str3 = str2;
                }
                MusicPlaylistSongChangeDispatcher.LIZLLL(str3, CollectionsKt__CollectionsJVMKt.listOf(c2194521AnvLIZ));
                return;
            }
            if (event.LIZIZ() != CollectStatus.UNCOLLECTED) {
                return;
            }
            List<? extends C2194581Ao1> list2 = MusicPlaylistSongChangeDispatcher.LIZ;
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV3 = JV();
            if (musicPlaylistDetailViewModelJV3 != null && (str = musicPlaylistDetailViewModelJV3.e) != null) {
                str3 = str;
            }
            MusicPlaylistSongChangeDispatcher.LJ(str3, CollectionsKt__CollectionsJVMKt.listOf(c2194521AnvLIZ));
        }
    }

    public final void registerObserver(boolean z) {
        C2192731Al2 c2192731Al2;
        C2192731Al2 c2192731Al22;
        C2192731Al2 c2192731Al23;
        C2192731Al2 c2192731Al24;
        if (z) {
            C2191221Aib c2191221Aib = this.v;
            if (c2191221Aib != null && (c2192731Al24 = c2191221Aib.LIZIZ) != null) {
                c2192731Al24.addMusicQueueListener(this);
            }
            C2191221Aib c2191221Aib2 = this.v;
            if (c2191221Aib2 != null && (c2192731Al23 = c2191221Aib2.LIZIZ) != null) {
                c2192731Al23.LIZIZ(this);
            }
            List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
            MusicPlaylistSongChangeDispatcher.LJI().LIZ(this);
            C2188081AdX.LIZ(this);
            return;
        }
        Intrinsics.checkNotNullParameter(this, "listener");
        List<? extends C2194581Ao1> list2 = MusicPlaylistSongChangeDispatcher.LIZ;
        MusicPlaylistSongChangeDispatcher.LJI().LIZ.remove(this);
        C2188081AdX.LIZIZ(this);
        C2191221Aib c2191221Aib3 = this.v;
        if (c2191221Aib3 != null && (c2192731Al22 = c2191221Aib3.LIZIZ) != null) {
            c2192731Al22.removeMusicQueueListener(this);
        }
        C2191221Aib c2191221Aib4 = this.v;
        if (c2191221Aib4 == null || (c2192731Al2 = c2191221Aib4.LIZIZ) == null) {
            return;
        }
        c2192731Al2.LJJIII(this);
    }

    public final void PV(List<? extends MusicPlaylistWrapper> list) {
        String secUid;
        int i;
        SongListPermission permission;
        SongListOwnerInfo songListOwnerInfo;
        if (list.size() == 1) {
            Object data = list.get(0).getData();
            if (data instanceof SongListInfo) {
                this.r = true;
                SV();
                MinibarView minibarView = this.u;
                if (minibarView != null) {
                    TimonTransmit.android_view_View_post(minibarView, new RunnableC2188811Aei(this));
                }
                View view = this.p;
                if (view != null) {
                    String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
                    if (musicPlaylistDetailViewModelJV != null && (songListOwnerInfo = musicPlaylistDetailViewModelJV.E) != null) {
                        secUid = songListOwnerInfo.getSecUid();
                    } else {
                        secUid = null;
                    }
                    if (Intrinsics.areEqual(curSecUserId, secUid) && (permission = ((SongListInfo) data).getPermission()) != null && permission.m810getAddSongEnable()) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    view.setVisibility(i);
                }
                C2188881Aep c2188881Aep = this.o;
                if (c2188881Aep != null) {
                    c2188881Aep.setShowFooter(false);
                }
                ((SongListInfo) data).setSongCount(0L);
                C2188881Aep c2188881Aep2 = this.o;
                if (c2188881Aep2 != null) {
                    c2188881Aep2.LLLLZLL(0L);
                    return;
                }
                return;
            }
            this.r = false;
            SV();
            MinibarView minibarView2 = this.u;
            if (minibarView2 == null) {
                return;
            }
            TimonTransmit.android_view_View_post(minibarView2, new RunnableC2188811Aei(this));
            return;
        }
        this.r = false;
        SV();
        MinibarView minibarView3 = this.u;
        if (minibarView3 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(minibarView3, new RunnableC2188811Aei(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    @Override // X.InterfaceC2188931Aeu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TU(X.C2194521Anv r15) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment.TU(X.1Anv):void");
    }

    @Override // X.InterfaceC2188931Aeu
    public final void o1(String enterMethod) {
        SongListInfo songListInfo;
        Object second;
        String strLJJLJLI;
        MobParam mobParam;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Context context = getContext();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        PageContext pageContext = null;
        mobParam = null;
        MobParam mobParam2 = null;
        if (musicPlaylistDetailViewModelJV != null) {
            songListInfo = musicPlaylistDetailViewModelJV.F;
        } else {
            songListInfo = null;
        }
        Pair pair = new Pair(context, songListInfo);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            SongListInfo songListInfo2 = (SongListInfo) second;
            Context context2 = (Context) first;
            PageContext pageContext2 = this.e;
            if (pageContext2 != null) {
                PageContext.CREATOR.getClass();
                PageContext pageContextLIZ = C2191591AjC.LIZ(pageContext2);
                PageContext pageContext3 = this.e;
                if (pageContext3 != null && (mobParam = pageContext3.c) != null) {
                    mobParam2 = (MobParam) C418600GMt.LIZ(mobParam);
                }
                pageContextLIZ.c = mobParam2;
                if (mobParam2 != null) {
                    String enterFrom = mobParam2.getEnterFrom();
                    if (enterFrom == null) {
                        enterFrom = "";
                    }
                    mobParam2.setPreviousPage(enterFrom);
                }
                MobParam mobParam3 = pageContextLIZ.c;
                if (mobParam3 != null) {
                    String strLJJLJLI2 = MusicLoggerUtil.LJJLJLI(this.e);
                    if (Intrinsics.areEqual(strLJJLJLI2, "my_music")) {
                        strLJJLJLI = "playlist_detail";
                    } else if (Intrinsics.areEqual(strLJJLJLI2, "others_music")) {
                        strLJJLJLI = "others_playlist_detail";
                    } else {
                        strLJJLJLI = MusicLoggerUtil.LJJLJLI(this.e);
                    }
                    mobParam3.setEnterFrom(strLJJLJLI);
                }
                MobParam mobParam4 = pageContextLIZ.c;
                if (mobParam4 != null) {
                    mobParam4.setEnterMethod(enterMethod);
                }
                pageContext = pageContextLIZ;
            }
            C2187591Ack.LIZ(context2, songListInfo2, pageContext, this.k);
        }
    }

    public final void onPlayStateChange(boolean z) {
        String str;
        String id;
        String str2;
        C2192731Al2 c2192731Al2;
        DspPlaylist dspPlaylistLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        C2192731Al2 c2192731Al22;
        DspPlaylist dspPlaylistLJIILIIL2;
        C2189241AfP c2189241AfPLJIIJJI;
        C2191221Aib c2191221Aib = this.v;
        C2194581Ao1 c2194581Ao1 = null;
        if (c2191221Aib != null && (c2192731Al22 = c2191221Aib.LIZIZ) != null && (dspPlaylistLJIILIIL2 = c2192731Al22.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL2.LJIIJJI()) != null) {
            str = c2189241AfPLJIIJJI.LIZ;
        } else {
            str = null;
        }
        C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
        if (TextUtils.equals(C2189241AfP.LJI.LIZ, str)) {
            C2191221Aib c2191221Aib2 = this.v;
            if (c2191221Aib2 != null && (c2192731Al2 = c2191221Aib2.LIZIZ) != null && (dspPlaylistLJIILIIL = c2192731Al2.LJIILIIL()) != null && (listLIZIZ = dspPlaylistLJIILIIL.LIZIZ()) != null) {
                c2194581Ao1 = listLIZIZ.get(dspPlaylistLJIILIIL.getCurrentIndex());
            }
            C2188881Aep c2188881Aep = this.o;
            if (c2188881Aep != null) {
                if (c2194581Ao1 == null || (id = c2194581Ao1.getId()) == null) {
                    id = "";
                }
                int iLLLLZIL = c2188881Aep.LLLLZIL(id);
                if (iLLLLZIL == -1) {
                    C2188881Aep c2188881Aep2 = this.o;
                    if (c2188881Aep2 != null) {
                        c2188881Aep2.LLLLZLLIL(-1);
                        return;
                    }
                    return;
                }
                c2188881Aep.A = z;
                if (isResumed()) {
                    int i = c2188881Aep.z;
                    c2188881Aep.z = iLLLLZIL;
                    if (z) {
                        str2 = "refresh_lottie_play";
                    } else {
                        str2 = "refresh_lottie_pause";
                    }
                    c2188881Aep.notifyItemChanged(iLLLLZIL, str2);
                    if (i == iLLLLZIL || i == -1) {
                        return;
                    }
                    c2188881Aep.notifyItemChanged(i, "refresh_lottie_hide");
                    return;
                }
                c2188881Aep.LLLLZLLIL(iLLLLZIL);
                return;
            }
            return;
        }
        C2188881Aep c2188881Aep3 = this.o;
        if (c2188881Aep3 == null) {
            return;
        }
        c2188881Aep3.LLLLZLLIL(-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2188931Aeu
    public final void u6(final boolean z) {
        final int statusValue;
        T string;
        int statusValue2;
        final MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null) {
            final ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 300);
            SongListInfo songListInfo = musicPlaylistDetailViewModelJV.F;
            boolean z2 = false;
            if (songListInfo != null && songListInfo.isCollected()) {
                statusValue = CollectStatus.COLLECTED.getStatusValue();
            } else {
                statusValue = CollectStatus.UNCOLLECTED.getStatusValue();
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            CollectStatus collectStatus = CollectStatus.COLLECTED;
            if (statusValue == collectStatus.getStatusValue()) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11606c);
            } else {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11606f);
            }
            Intrinsics.checkNotNull(string);
            objectRef.element = string;
            SongListInfo songListInfo2 = musicPlaylistDetailViewModelJV.F;
            if (songListInfo2 != null && songListInfo2.isCollected()) {
                statusValue2 = CollectStatus.UNCOLLECTED.getStatusValue();
            } else {
                statusValue2 = collectStatus.getStatusValue();
            }
            SongListInfo songListInfo3 = musicPlaylistDetailViewModelJV.F;
            if (songListInfo3 != null && songListInfo3.isCollected()) {
                z2 = true;
            }
            final boolean z3 = !z2;
            List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
            String playlistId = musicPlaylistDetailViewModelJV.e;
            boolean z4 = musicPlaylistDetailViewModelJV.g;
            Intrinsics.checkNotNullParameter(playlistId, "playlistId");
            Observable map = DspRepository.LIZLLL(statusValue2, playlistId, z4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS477S0100000_46(new ALambdaS20S1001000_46(playlistId, statusValue2, 0), 17));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            Disposable disposableSubscribe = map.subscribe(new AConsumerS133S0100000_46((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel$collectPlaylist$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    int statusValue3;
                    boolean z5;
                    MobParam mobParam;
                    String previousPage;
                    String enterFrom;
                    String previousPage2;
                    String enterFrom2;
                    MobParam mobParam2;
                    String str;
                    int i;
                    BaseResponse baseResponse2 = baseResponse;
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModel = musicPlaylistDetailViewModelJV;
                    Intrinsics.checkNotNull(baseResponse2);
                    int i2 = statusValue;
                    String str2 = objectRef.element;
                    boolean z6 = z;
                    musicPlaylistDetailViewModel.getClass();
                    boolean z7 = false;
                    if (baseResponse2.status_code == 0) {
                        CollectStatus collectStatus2 = CollectStatus.COLLECTED;
                        if (i2 == collectStatus2.getStatusValue()) {
                            statusValue3 = CollectStatus.UNCOLLECTED.getStatusValue();
                        } else {
                            statusValue3 = collectStatus2.getStatusValue();
                        }
                        SongListInfo songListInfo4 = musicPlaylistDetailViewModel.F;
                        if (songListInfo4 != null) {
                            if (statusValue3 == collectStatus2.getStatusValue()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            songListInfo4.setCollected(z5);
                            long collectedCount = songListInfo4.getCollectedCount();
                            if (collectedCount != -1) {
                                if (songListInfo4.isCollected()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                collectedCount += i;
                            }
                            songListInfo4.setCollectedCount(collectedCount);
                            Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                            MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailViewModel.e, songListInfo4, PlaylistChangeActionEnum.COLLECT_STATUS_CHANGE);
                            PageContext pageContext = musicPlaylistDetailViewModel.b;
                            if (pageContext != null && (mobParam2 = pageContext.c) != null && (mobParam = (MobParam) C418600GMt.LIZ(mobParam2)) != null) {
                                mobParam.setPreviousPage(mobParam.getEnterFrom());
                                if (musicPlaylistDetailViewModel.dl1()) {
                                    str = "playlist_detail";
                                } else {
                                    str = "others_playlist_detail";
                                }
                                mobParam.setEnterFrom(str);
                            } else {
                                mobParam = null;
                            }
                            if (songListInfo4.isCollected()) {
                                String str3 = musicPlaylistDetailViewModel.e;
                                if (mobParam != null) {
                                    previousPage2 = mobParam.getPreviousPage();
                                    enterFrom2 = mobParam.getEnterFrom();
                                } else {
                                    previousPage2 = null;
                                    enterFrom2 = null;
                                }
                                MusicLoggerUtil.LJIJ(songListInfo4, str3, previousPage2, enterFrom2, null, null);
                            } else {
                                String str4 = musicPlaylistDetailViewModel.e;
                                if (mobParam != null) {
                                    previousPage = mobParam.getPreviousPage();
                                    enterFrom = mobParam.getEnterFrom();
                                } else {
                                    previousPage = null;
                                    enterFrom = null;
                                }
                                MusicLoggerUtil.LJIIL(songListInfo4, str4, previousPage, enterFrom, null, null);
                            }
                            if (z6) {
                                musicPlaylistDetailViewModel.z.postValue(songListInfo4);
                            }
                        }
                    } else {
                        String str5 = baseResponse2.message;
                        if (str5 != null) {
                            str2 = str5;
                        }
                        musicPlaylistDetailViewModel.r.postValue(str2);
                        musicPlaylistDetailViewModel.y.postValue(musicPlaylistDetailViewModel.F);
                    }
                    Function1<Triple<Boolean, Boolean, Integer>, Unit> function1 = aLambdaS930S0100000_46;
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    if (baseResponse2.status_code == 0) {
                        z7 = true;
                    }
                    function1.invoke(new Triple<>(boolValueOf, Boolean.valueOf(z7), Integer.valueOf(baseResponse2.status_code)));
                    return Unit.INSTANCE;
                }
            }, 54), new AConsumerS133S0100000_46((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel$collectPlaylist$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    if (th2 instanceof ApiServerException) {
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        ?? errorMsg = ((ApiServerException) th2).getErrorMsg();
                        Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
                        objectRef2.element = errorMsg;
                    }
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModel = musicPlaylistDetailViewModelJV;
                    musicPlaylistDetailViewModel.y.postValue(musicPlaylistDetailViewModel.F);
                    musicPlaylistDetailViewModelJV.r.postValue(objectRef.element);
                    aLambdaS930S0100000_46.invoke(new Triple<>(Boolean.valueOf(z3), Boolean.FALSE, Integer.valueOf(C2188271Adq.LIZ(0, th2))));
                    return Unit.INSTANCE;
                }
            }, 54));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, musicPlaylistDetailViewModelJV);
        }
    }

    @Override // X.InterfaceC2188931Aeu
    public final void xk(C2194521Anv dataSource) {
        MDLunaDataSource mDLunaDataSource;
        final IPlayable lunaOriginData;
        String strLJFF;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        KV(dataSource);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        String page = null;
        if ((dataSource instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) dataSource) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
            final MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.e, DspType.MINI);
            DmtDialog.Builder builder = new DmtDialog.Builder(activity);
            builder.setMessage(C1900440zRf.LJFF(R.string.__res_0x7f115c15));
            builder.setNegativeButton(C1900440zRf.LJFF(R.string.__res_0x7f1156e6), new DialogInterface.OnClickListener() { // from class: X.1Aen
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            if (GuideUseLunaUtils.LJIL(false)) {
                strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115c13);
            } else {
                strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115c14);
            }
            builder.setPositiveButton(strLJFF, new DialogInterface.OnClickListener() { // from class: X.1Ahx
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TrackPlayable trackPlayable;
                    Track track;
                    String id;
                    dialogInterface.dismiss();
                    MusicPlaylistDetailFragment musicPlaylistDetailFragment = this.a;
                    IPlayable iPlayable = lunaOriginData;
                    musicPlaylistDetailFragment.getClass();
                    if ((iPlayable instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) iPlayable) != null && (track = trackPlayable.getTrack()) != null && (id = track.getId()) != null && id.length() > 0) {
                        MiniLunaGuideUseLunaUtil.LIZ(MiniLunaGuideUseLunaUtil.LIZ, id, null, C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_VIP_AUDITION_POPUP), new C2196381Aqv(id, "", null, null, null, id, DiversionFromAction.MINI_COPYRIGHT_POP.getFrom(), null, null, null, 924), null, false, null, null, null, null, 8176);
                    }
                    MusicPlaylistDetailFragment musicPlaylistDetailFragment2 = this.a;
                    IPlayable iPlayable2 = lunaOriginData;
                    DirectToLunaClickArea directToLunaClickArea = DirectToLunaClickArea.CONFIRM;
                    musicPlaylistDetailFragment2.getClass();
                    MiniLunaLoggerUtil.LJIJI(miniLunaCommonParamsLIZ, new C2193121Alf(DiversionFromAction.MINI_COPYRIGHT_POP, DirectToLunaType.POPUP, directToLunaClickArea, C2190521AhT.LIZ(iPlayable2), 8), null);
                }
            });
            builder.create().showDmtDialog();
            DiversionFromAction diversionFromAction = DiversionFromAction.MINI_COPYRIGHT_POP;
            MiniLunaLoggerUtil.LJIJJ(miniLunaCommonParamsLIZ, new C2193121Alf(diversionFromAction, DirectToLunaType.POPUP, null, C2190521AhT.LIZ(lunaOriginData), 8), null);
            MiniLunaPage page2 = this.c.getPage();
            if (page2 != null) {
                page = page2.getPage();
            }
            C2189261AfR.LIZIZ.LIZIZ(new C19902512nE(diversionFromAction, page));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        C2192731Al2 c2192731Al2;
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        MutableLiveData<Unit> mutableLiveData;
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter2;
        MutableLiveData<BackgroundPlayableGuideLogicCenter.GuideStatus> mutableLiveData2;
        MinibarLogicCenter minibarLogicCenter;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nbw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new DebounceOnClickListener() { // from class: X.0BMz
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nb3);
        this.f9611t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new DebounceOnClickListener() { // from class: X.1Aec
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    String str;
                    MobParam mobParam;
                    String previousPage;
                    SongListInfo songListInfo;
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = this.a.JV();
                    boolean z = false;
                    if (musicPlaylistDetailViewModelJV != null && (songListInfo = musicPlaylistDetailViewModelJV.F) != null && C2189441Afj.LIZIZ(songListInfo)) {
                        z = true;
                    }
                    String str2 = "";
                    if (z) {
                        MusicPlaylistDetailFragment musicPlaylistDetailFragment = this.a;
                        PageContext pageContext = musicPlaylistDetailFragment.e;
                        if (pageContext != null && (mobParam = pageContext.c) != null && (previousPage = mobParam.getPreviousPage()) != null) {
                            str2 = previousPage;
                        }
                        musicPlaylistDetailFragment.MV("setting", str2);
                        return;
                    }
                    final MusicPlaylistDetailFragment musicPlaylistDetailFragment2 = this.a;
                    FragmentActivity activity = musicPlaylistDetailFragment2.getActivity();
                    if (activity == null) {
                        return;
                    }
                    C840570WrU c840570WrU = C840570WrU.LIZ;
                    WeakReference weakReference = new WeakReference(activity);
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = musicPlaylistDetailFragment2.JV();
                    if (musicPlaylistDetailViewModelJV2 != null && (str = musicPlaylistDetailViewModelJV2.D) != null) {
                        str2 = str;
                    }
                    InterfaceC840590WrW interfaceC840590WrW = new InterfaceC840590WrW() { // from class: X.1Aed
                        @Override // X.InterfaceC840590WrW
                        public final boolean LIZ(DuxSelectionPanelItemView view3) {
                            C2192731Al2 c2192731Al22;
                            String uid;
                            Intrinsics.checkNotNullParameter(view3, "view");
                            final WeakReference weakReference2 = new WeakReference(musicPlaylistDetailFragment2.JV());
                            if (Intrinsics.areEqual(view3.getTextView().getText(), "举报歌单")) {
                                if (!AccountProxyService.userService().isLogin()) {
                                    AccountProxyService.showLogin(musicPlaylistDetailFragment2.getActivity(), "personal_homepage_list", "personal_list", null, new AccountProxyService.OnLoginCallback() { // from class: X.1AeY
                                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                                        }

                                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                        public final void onResultOK() {
                                            String secUid;
                                            boolean z2;
                                            MusicPlaylistDetailViewModel musicPlaylistDetailViewModel = weakReference2.get();
                                            if (musicPlaylistDetailViewModel != null) {
                                                MutableLiveData<Boolean> mutableLiveData3 = musicPlaylistDetailViewModel.s;
                                                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                                                SongListOwnerInfo songListOwnerInfo = musicPlaylistDetailViewModel.E;
                                                if (songListOwnerInfo != null) {
                                                    secUid = songListOwnerInfo.getSecUid();
                                                } else {
                                                    secUid = null;
                                                }
                                                if (!Intrinsics.areEqual(curSecUserId, secUid) && !musicPlaylistDetailViewModel.Yk1()) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                }
                                                mutableLiveData3.postValue(Boolean.valueOf(z2));
                                            }
                                        }
                                    });
                                    return true;
                                }
                                MusicPlaylistDetailViewModel musicPlaylistDetailViewModel = (MusicPlaylistDetailViewModel) weakReference2.get();
                                if (musicPlaylistDetailViewModel != null) {
                                    WeakReference weakReference3 = new WeakReference(musicPlaylistDetailFragment2.getActivity());
                                    C840570WrU c840570WrU2 = C840570WrU.LIZ;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("pipeline_id", "108");
                                    linkedHashMap.put("object_id", musicPlaylistDetailViewModel.e);
                                    SongListOwnerInfo songListOwnerInfo = musicPlaylistDetailViewModel.E;
                                    if (songListOwnerInfo == null || (uid = songListOwnerInfo.getUid()) == null) {
                                        uid = "";
                                    }
                                    linkedHashMap.put("owner_id", uid);
                                    c840570WrU2.getClass();
                                    C840570WrU.LIZIZ(weakReference3, linkedHashMap);
                                }
                                C2191221Aib c2191221Aib = musicPlaylistDetailFragment2.v;
                                if (c2191221Aib == null || (c2192731Al22 = c2191221Aib.LIZIZ) == null) {
                                    return true;
                                }
                                c2192731Al22.pause(null);
                                return true;
                            }
                            return false;
                        }
                    };
                    c840570WrU.getClass();
                    C840570WrU.LIZ(weakReference, str2, interfaceC840590WrW);
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo_);
        this.n = recyclerView;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setOverScrollMode(2);
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
            wrapLinearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
            C1315180kDh.LIZIZ(this.n, this, 10, true);
        }
        C2188881Aep c2188881Aep = new C2188881Aep(this);
        c2188881Aep.o = this;
        this.o = c2188881Aep;
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c2188881Aep);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w__res_0x7f0abbb3);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new DebounceOnClickListener() { // from class: X.1Adi
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    String str;
                    Object second;
                    Integer numValueOf;
                    MobParam mobParam;
                    String previousPage;
                    String str2;
                    List<MusicPlaylistWrapper> list;
                    SongListInfo songListInfo;
                    Context context = this.a.getContext();
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = this.a.JV();
                    PageContext pageContextLIZ = null;
                    if (musicPlaylistDetailViewModelJV != null) {
                        str = musicPlaylistDetailViewModelJV.e;
                    } else {
                        str = null;
                    }
                    Pair pair = new Pair(context, str);
                    MusicPlaylistDetailFragment musicPlaylistDetailFragment = this.a;
                    Object first = pair.getFirst();
                    if (first != null && (second = pair.getSecond()) != null) {
                        String str3 = (String) second;
                        Context context2 = (Context) first;
                        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = musicPlaylistDetailFragment.JV();
                        if (musicPlaylistDetailViewModelJV2 != null && (songListInfo = musicPlaylistDetailViewModelJV2.F) != null) {
                            numValueOf = Integer.valueOf(songListInfo.getCategory());
                        } else {
                            numValueOf = null;
                        }
                        PageContext pageContext = musicPlaylistDetailFragment.e;
                        if (pageContext != null) {
                            PageContext.CREATOR.getClass();
                            pageContextLIZ = C2191591AjC.LIZ(pageContext);
                            MobParam mobParam2 = pageContextLIZ.c;
                            if (mobParam2 != null) {
                                mobParam2.setEnterMethod("empty_playlist");
                            }
                            MobParam mobParam3 = pageContextLIZ.c;
                            if (mobParam3 != null) {
                                MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV3 = musicPlaylistDetailFragment.JV();
                                if (musicPlaylistDetailViewModelJV3 != null && (list = musicPlaylistDetailViewModelJV3.A) != null && ((ArrayList) list).size() == 1) {
                                    str2 = "0";
                                } else {
                                    str2 = ProfileManager.VERSION;
                                }
                                mobParam3.setEmpty(str2);
                            }
                            MobParam mobParam4 = pageContextLIZ.c;
                            String str4 = "";
                            if (mobParam4 != null) {
                                String str5 = pageContextLIZ.a;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                mobParam4.setEnterFrom(str5);
                            }
                            MobParam mobParam5 = pageContextLIZ.c;
                            if (mobParam5 != null) {
                                PageContext pageContext2 = musicPlaylistDetailFragment.e;
                                if (pageContext2 != null && (mobParam = pageContext2.c) != null && (previousPage = mobParam.getPreviousPage()) != null) {
                                    str4 = previousPage;
                                }
                                mobParam5.setPreviousPage(str4);
                            }
                        }
                        C2187571Aci.LIZ(context2, str3, numValueOf, pageContextLIZ, null, null, musicPlaylistDetailFragment.k, 112);
                    }
                }
            });
        }
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._18w_res_0x7f0ab73b);
        final MinibarView minibarView = (MinibarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4px_res_0x7f0ac728);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(minibarView, new DebounceOnClickListener() { // from class: X.1AfA
            /* JADX WARN: Removed duplicated region for block: B:82:0x010e  */
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void doClick(android.view.View r9) {
                /*
                    Method dump skipped, instructions count: 281
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2189091AfA.doClick(android.view.View):void");
            }
        });
        minibarView.setPlayButtonClickListener(new ACListenerS43S0100000_6(this, 447));
        minibarView.setGuideUseClickListener(new ACListenerS57S0200000_46(this, minibarView, 3));
        minibarView.setPlayListClickListener(new ACListenerS43S0100000_6(this, 448));
        minibarView.showPlayList(!this.k);
        this.u = minibarView;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (minibarLogicCenter = musicPlaylistDetailViewModelJV.H) != null) {
            minibarLogicCenter.e.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 316)));
            minibarLogicCenter.g.observe(this, new C0B59(new ALambdaS518S0200000_46(this, minibarLogicCenter, 75)));
            minibarLogicCenter.f.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 317)));
            minibarLogicCenter.h.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 318)));
        }
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
        if (musicPlaylistDetailViewModelJV2 != null && (backgroundPlayableGuideLogicCenter2 = musicPlaylistDetailViewModelJV2.f9613J) != null && (mutableLiveData2 = backgroundPlayableGuideLogicCenter2.d) != null) {
            mutableLiveData2.observe(this, new C0B59(new ALambdaS930S0100000_46(this, 319)));
        }
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV3 = JV();
        if (musicPlaylistDetailViewModelJV3 != null && (backgroundPlayableGuideLogicCenter = musicPlaylistDetailViewModelJV3.f9613J) != null && (mutableLiveData = backgroundPlayableGuideLogicCenter.e) != null) {
            mutableLiveData.observe(this, new C0B59(new ALambdaS919S0100000_35(this, 139)));
        }
        C2191221Aib c2191221Aib = this.v;
        if (c2191221Aib != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null && c2192731Al2.LJIILIIL() != null) {
            RV(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0159  */
    @Override // X.InterfaceC2188931Aeu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D3(X.C2194581Ao1 r13) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment.D3(X.1Ao1):void");
    }

    @Override // X.InterfaceC2190111Ago
    public final void Hv0(SongListInfo songListInfo, PlaylistChangeActionEnum playlistChangeActionEnum) {
        C2188531AeG.LIZ(songListInfo, playlistChangeActionEnum);
    }

    public final void MV(String str, String str2) {
        SongListInfo songListInfo;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && (songListInfo = musicPlaylistDetailViewModelJV.F) != null) {
            MusicPlaylistEditBottomFragment musicPlaylistEditBottomFragment = new MusicPlaylistEditBottomFragment(songListInfo, this, str, str2, false, null, this.k);
            FragmentManager fragmentManager = getFragmentManager();
            Intrinsics.checkNotNull(fragmentManager);
            musicPlaylistEditBottomFragment.show(fragmentManager, getTag());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String str;
        C2192731Al2 c2192731Al2;
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        if (c2194581Ao1 != null) {
            C2191221Aib c2191221Aib = this.v;
            if (c2191221Aib != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null && (dspPlaylistLJIILIIL = c2192731Al2.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) != null) {
                str = c2189241AfPLJIIJJI.LIZ;
            } else {
                str = null;
            }
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            if (TextUtils.equals(C2189241AfP.LJI.LIZ, str)) {
                C2188881Aep c2188881Aep = this.o;
                if (c2188881Aep != null) {
                    int iLLLLZIL = c2188881Aep.LLLLZIL(c2194581Ao1.getId());
                    c2188881Aep.A = true;
                    c2188881Aep.LLLLZLLIL(iLLLLZIL);
                    return;
                }
                return;
            }
            C2188881Aep c2188881Aep2 = this.o;
            if (c2188881Aep2 == null) {
                return;
            }
            c2188881Aep2.LLLLZLLIL(-1);
        }
    }

    public final void NV(String playlistId, SongListInfo songListInfo) {
        String str;
        Context context;
        SongListInfo songListInfo2;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null) {
            Intrinsics.checkNotNullParameter(playlistId, "playlistId");
            Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
            if (Intrinsics.areEqual(playlistId, musicPlaylistDetailViewModelJV.e) && (songListInfo2 = musicPlaylistDetailViewModelJV.F) != null) {
                songListInfo2.setCollected(songListInfo.isCollected());
                songListInfo2.setCollectedCount(songListInfo.getCollectedCount());
                musicPlaylistDetailViewModelJV.y.postValue(songListInfo2);
            }
        }
        if (isResumed()) {
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
            if (musicPlaylistDetailViewModelJV2 != null) {
                str = musicPlaylistDetailViewModelJV2.e;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(playlistId, str) && (context = getContext()) != null) {
                if (songListInfo.isCollected()) {
                    Lazy lazy = MusicKVUtils.LIZ;
                    if (((Boolean) MusicKVUtils.LIZLLL("music_playlist_first_collect", Boolean.FALSE)).booleanValue()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow(C835840Wjr.LIZ(R.string.__res_0x7f116078, context));
                        return;
                    }
                    DmtDialog.Builder builder = new DmtDialog.Builder(context);
                    builder.setTitle(R.string.__res_0x7f116078);
                    builder.setMessage(R.string.__res_0x7f116077);
                    builder.setPositiveButton(R.string.__res_0x7f11576f, new DialogInterface.OnClickListener() { // from class: X.1Ael
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.create().showDmtDialog();
                    MusicKVUtils.LJI(Boolean.TRUE, "music_playlist_first_collect");
                    return;
                }
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f11606d).show();
            }
        }
    }

    public final void OV(List<? extends MusicPlaylistWrapper> list, boolean z) {
        C2191221Aib c2191221Aib;
        C2192731Al2 c2192731Al2;
        DspPlaylist dspPlaylistLJIILIIL;
        boolean zLJIJJLI;
        C2192731Al2 c2192731Al22;
        if (!z && (c2191221Aib = this.v) != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null && (dspPlaylistLJIILIIL = c2192731Al2.LJIILIIL()) != null && (!dspPlaylistLJIILIIL.LIZIZ().isEmpty()) && dspPlaylistLJIILIIL.getCurrentIndex() >= 0) {
            if (TextUtils.equals(C2189241AfP.LJI.LIZ, dspPlaylistLJIILIIL.LJIIJJI().LIZ)) {
                C2194581Ao1 c2194581Ao1 = dspPlaylistLJIILIIL.LIZIZ().get(dspPlaylistLJIILIIL.getCurrentIndex());
                Iterator<? extends MusicPlaylistWrapper> it = list.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        MusicPlaylistWrapper next = it.next();
                        if (next.getData() instanceof C2194581Ao1) {
                            Object data = next.getData();
                            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                            if (Intrinsics.areEqual(((C2194581Ao1) data).getId(), c2194581Ao1.getId())) {
                                break;
                            }
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                C2188881Aep c2188881Aep = this.o;
                if (c2188881Aep != null) {
                    c2188881Aep.z = i;
                    C2191221Aib c2191221Aib2 = this.v;
                    if (c2191221Aib2 != null && (c2192731Al22 = c2191221Aib2.LIZIZ) != null) {
                        zLJIJJLI = c2192731Al22.LJIJJLI();
                    } else {
                        zLJIJJLI = false;
                    }
                    c2188881Aep.A = zLJIJJLI;
                }
            }
        }
        C2188881Aep c2188881Aep2 = this.o;
        if (c2188881Aep2 != null) {
            c2188881Aep2.resetLoadMoreState();
        }
        if (z) {
            C2188881Aep c2188881Aep3 = this.o;
            if (c2188881Aep3 != null) {
                c2188881Aep3.LLLLZI(list);
            }
        } else {
            C2188881Aep c2188881Aep4 = this.o;
            if (c2188881Aep4 != null) {
                c2188881Aep4.setData(list);
            }
        }
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV == null || !musicPlaylistDetailViewModelJV.hl1()) {
            PV(list);
        }
        if (!z) {
            ((Handler) this.z.getValue()).post(new Runnable() { // from class: X.1Aeg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Boolean> mutableLiveData;
                    Boolean value;
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = this.a.JV();
                    if (musicPlaylistDetailViewModelJV2 != null && (mutableLiveData = musicPlaylistDetailViewModelJV2.f9614m) != null && (value = mutableLiveData.getValue()) != null) {
                        this.a.handleHasMore(value.booleanValue());
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void R71(String playlistId, List<? extends C2194581Ao1> dataList) {
        boolean z;
        String coverUrl;
        Object next;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV;
        SongListInfo songListInfo;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
        if (musicPlaylistDetailViewModelJV2 != null) {
            if (isResumed() || ((musicPlaylistDetailViewModelJV = JV()) != null && (songListInfo = musicPlaylistDetailViewModelJV.F) != null && songListInfo.getCategory() == 4)) {
                z = true;
            } else {
                z = false;
            }
            if (Intrinsics.areEqual(playlistId, musicPlaylistDetailViewModelJV2.e)) {
                if (dataList.size() == 1 && z) {
                    C2194581Ao1 c2194581Ao1 = dataList.get(0);
                    Iterator it = ((ArrayList) musicPlaylistDetailViewModelJV2.A).iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        MusicPlaylistWrapper musicPlaylistWrapper = (MusicPlaylistWrapper) it.next();
                        if (musicPlaylistWrapper.getData() instanceof C2194581Ao1) {
                            Object data = musicPlaylistWrapper.getData();
                            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                            if (Intrinsics.areEqual(((C2194581Ao1) data).getId(), c2194581Ao1.getId())) {
                                if (i != -1 && i < ((ArrayList) musicPlaylistDetailViewModelJV2.A).size()) {
                                    ((ArrayList) musicPlaylistDetailViewModelJV2.A).remove(i);
                                    musicPlaylistDetailViewModelJV2.k.postValue(Integer.valueOf(i));
                                }
                            }
                        }
                        i++;
                    }
                } else {
                    Iterator<T> it2 = dataList.iterator();
                    while (it2.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) musicPlaylistDetailViewModelJV2.A, (Function1) new ALambdaS930S0100000_46((C2194581Ao1) it2.next(), 321));
                    }
                    musicPlaylistDetailViewModelJV2.j.postValue(musicPlaylistDetailViewModelJV2.A);
                }
                SongListInfo songListInfo2 = musicPlaylistDetailViewModelJV2.F;
                if (((ArrayList) musicPlaylistDetailViewModelJV2.A).size() > 0) {
                    int size = dataList.size();
                    if (songListInfo2 != null) {
                        if (songListInfo2.getSongCount() >= 0) {
                            songListInfo2.setSongCount(songListInfo2.getSongCount() - size);
                            musicPlaylistDetailViewModelJV2.v.postValue(Long.valueOf(songListInfo2.getSongCount()));
                        }
                    } else {
                        return;
                    }
                } else if (songListInfo2 == null) {
                    return;
                }
                Integer picUrlSource = songListInfo2.getPicUrlSource();
                if (picUrlSource == null || picUrlSource.intValue() != 2) {
                    List<String> urlList = songListInfo2.getPicUrl().getUrlList();
                    if (urlList != null) {
                        List<MusicPlaylistWrapper> list = musicPlaylistDetailViewModelJV2.A;
                        ArrayList arrayList = new ArrayList();
                        Iterator it3 = ((ArrayList) list).iterator();
                        while (it3.hasNext()) {
                            Object next2 = it3.next();
                            if (((MusicPlaylistWrapper) next2).getData() instanceof C2194581Ao1) {
                                arrayList.add(next2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            Object data2 = ((MusicPlaylistWrapper) it4.next()).getData();
                            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                            arrayList2.add(data2);
                        }
                        Iterator it5 = arrayList2.iterator();
                        while (true) {
                            coverUrl = null;
                            if (it5.hasNext()) {
                                next = it5.next();
                                if (!TextUtils.isEmpty(((C2194581Ao1) next).getCoverUrl())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C2194581Ao1 c2194581Ao12 = (C2194581Ao1) next;
                        if (c2194581Ao12 != null) {
                            coverUrl = c2194581Ao12.getCoverUrl();
                        }
                        urlList.set(0, coverUrl);
                    }
                    Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                    MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailViewModelJV2.e, songListInfo2, PlaylistChangeActionEnum.COVER_CHANGE);
                }
            }
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void yK0(String playlistId, List<? extends C2194581Ao1> dataList) {
        boolean z;
        String coverUrl;
        Object next;
        MobParam mobParam;
        SongListInfo songListInfo;
        SongListStatusInfo statusInfo;
        SongListStatusInfo statusInfo2;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = JV();
        if (musicPlaylistDetailViewModelJV != null && Intrinsics.areEqual(playlistId, musicPlaylistDetailViewModelJV.e)) {
            C2191871Aje.LIZ(musicPlaylistDetailViewModelJV.F);
            SongListInfo songListInfo2 = musicPlaylistDetailViewModelJV.F;
            if (songListInfo2 != null && (statusInfo2 = songListInfo2.getStatusInfo()) != null && statusInfo2.getStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z || ((songListInfo = musicPlaylistDetailViewModelJV.F) != null && (statusInfo = songListInfo.getStatusInfo()) != null && statusInfo.getStatus() == 2)) {
                Disposable disposableSubscribe = DspRepository.LJIIIZ(true, 0L, musicPlaylistDetailViewModelJV.e, musicPlaylistDetailViewModelJV.g, 0, 202).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistDetailViewModelJV, 328), 54), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(312), 54));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, musicPlaylistDetailViewModelJV);
            }
            Iterator<T> it = dataList.iterator();
            while (true) {
                coverUrl = null;
                if (!it.hasNext()) {
                    break;
                }
                C2194581Ao1 c2194581Ao1 = (C2194581Ao1) it.next();
                if (c2194581Ao1 instanceof C2194521Anv) {
                    PageContext pageContext = musicPlaylistDetailViewModelJV.b;
                    if (pageContext != null && (mobParam = pageContext.c) != null) {
                        coverUrl = mobParam.getQueueName();
                    }
                    c2194581Ao1.setSourceQueue(coverUrl);
                }
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
            Iterator<T> it2 = dataList.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C2194581Ao1) it2.next()).getId());
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) musicPlaylistDetailViewModelJV.A, (Function1) new ALambdaS930S0100000_46(arrayList, (List<C2186041AaF>) 327));
            List<MusicPlaylistWrapper> list = musicPlaylistDetailViewModelJV.A;
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = ((ArrayList) list).iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (((MusicPlaylistWrapper) next2).getData() instanceof C2194581Ao1) {
                    arrayList2.add(next2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Object data = ((MusicPlaylistWrapper) it4.next()).getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                arrayList3.add(((C2194581Ao1) data).getId());
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : dataList) {
                String id = ((C2194581Ao1) obj).getId();
                if (!arrayList5.contains(id)) {
                    arrayList4.add(obj);
                    arrayList5.add(id);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                Object next3 = it5.next();
                if (!arrayList3.contains(((C2194581Ao1) next3).getId())) {
                    arrayList6.add(next3);
                }
            }
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it6 = arrayList6.iterator();
            while (it6.hasNext()) {
                Object next4 = it6.next();
                C2189041Af5 c2189041Af5 = new C2189041Af5();
                c2189041Af5.setData(next4);
                arrayList7.add(c2189041Af5);
            }
            ((ArrayList) musicPlaylistDetailViewModelJV.A).addAll(1, arrayList7);
            musicPlaylistDetailViewModelJV.l.postValue(musicPlaylistDetailViewModelJV.A);
            SongListInfo songListInfo3 = musicPlaylistDetailViewModelJV.F;
            if (songListInfo3 != null) {
                if (songListInfo3.getSongCount() >= 0) {
                    songListInfo3.setSongCount(songListInfo3.getSongCount() + dataList.size());
                    musicPlaylistDetailViewModelJV.v.postValue(Long.valueOf(songListInfo3.getSongCount()));
                }
                Integer picUrlSource = songListInfo3.getPicUrlSource();
                if ((picUrlSource == null || picUrlSource.intValue() != 2) && songListInfo3.getCategory() != 4) {
                    Iterator<T> it7 = dataList.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            next = it7.next();
                            if (!TextUtils.isEmpty(((C2194581Ao1) next).getCoverUrl())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C2194581Ao1 c2194581Ao12 = (C2194581Ao1) next;
                    if (c2194581Ao12 != null) {
                        coverUrl = c2194581Ao12.getCoverUrl();
                    }
                    List<String> urlList = songListInfo3.getPicUrl().getUrlList();
                    if (urlList != null && !urlList.isEmpty()) {
                        List<String> urlList2 = songListInfo3.getPicUrl().getUrlList();
                        if (urlList2 != null) {
                            urlList2.set(0, coverUrl);
                        }
                    } else {
                        songListInfo3.getPicUrl().setUrlList(CollectionsKt__CollectionsKt.arrayListOf(coverUrl));
                    }
                    Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                    MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailViewModelJV.e, songListInfo3, PlaylistChangeActionEnum.COVER_CHANGE);
                }
            }
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void ka0(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        SongListInfo songListInfo2;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        int i = C2188561AeJ.LIZ[changeActionEnum.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (!isResumed() && (musicPlaylistDetailViewModelJV = JV()) != null) {
                            musicPlaylistDetailViewModelJV.fl1(playlistId, songListInfo);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV2 = JV();
                if (musicPlaylistDetailViewModelJV2 == null) {
                    return;
                }
                musicPlaylistDetailViewModelJV2.fl1(playlistId, songListInfo);
                return;
            }
            MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV3 = JV();
            if (musicPlaylistDetailViewModelJV3 == null || !Intrinsics.areEqual(playlistId, musicPlaylistDetailViewModelJV3.e) || (songListInfo2 = musicPlaylistDetailViewModelJV3.F) == null) {
                return;
            }
            songListInfo2.setPicUrl(songListInfo.getPicUrl());
            songListInfo2.setPicUrlSource(songListInfo.getPicUrlSource());
            musicPlaylistDetailViewModelJV3.w.postValue(songListInfo2);
            return;
        }
        NV(playlistId, songListInfo);
    }
}
