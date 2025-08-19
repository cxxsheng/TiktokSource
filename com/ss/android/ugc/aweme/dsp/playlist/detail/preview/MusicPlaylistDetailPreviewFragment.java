package com.ss.android.ugc.aweme.dsp.playlist.detail.preview;

import X.C0B5G;
import X.C1315180kDh;
import X.C1363370lTQ;
import X.C18RH;
import X.C2186041AaF;
import X.C2187571Aci;
import X.C2187861AdB;
import X.C2188081AdX;
import X.C2188161Adf;
import X.C2188171Adg;
import X.C2188511AeE;
import X.C2188531AeG;
import X.C2188631AeQ;
import X.C2189041Af5;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2190321Ah9;
import X.C2191221Aib;
import X.C2191591AjC;
import X.C2191621AjF;
import X.C2191871Aje;
import X.C2194421Anl;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C540700L2j;
import X.C541140L4b;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC2187691Acu;
import X.InterfaceC2188611AeO;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190901Ai5;
import X.InterfaceC2191941Ajl;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199991Awk;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS7S0300000_6;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistEditBottomFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoEntranceFragment;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoLogParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.musiclist.player.SingleSongPlayList;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailPreviewFragment extends MDBaseFragment implements InterfaceC1017920cUF, InterfaceC1512505pI, InterfaceC2188611AeO, InterfaceC2190901Ai5, InterfaceC2190111Ago, InterfaceC2187691Acu, InterfaceC2191941Ajl, IMusicQueueListener, InterfaceC2199991Awk {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public final Lazy B;
    public RecyclerView n;
    public C2188631AeQ o;
    public View p;
    public boolean q;
    public boolean r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f9617t;
    public View u;
    public FrameLayout v;
    public C2191221Aib w;
    public PlaylistVideoEntranceFragment x;
    public PublishPlaylistAnchorInfo y;
    public int z;

    @Override // X.InterfaceC2187691Acu
    public final void Qa() {
    }

    @Override // X.InterfaceC2191941Ajl
    public final void Xs() {
    }

    @Override // X.InterfaceC2191941Ajl
    public final void dx() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/detail/preview/MusicPlaylistDetailPreviewFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MusicPlaylistDetailPreviewFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d2414;
    }

    @Override // X.InterfaceC2187691Acu
    public final void nW0() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2187691Acu
    public final void pe() {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    public final C2194421Anl GV() {
        C2191221Aib c2191221Aib = this.w;
        if (c2191221Aib != null) {
            return c2191221Aib.LIZLLL;
        }
        return null;
    }

    public final MusicPlaylistDetailPreviewViewModel IV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof MusicPlaylistDetailPreviewViewModel) {
            return (MusicPlaylistDetailPreviewViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // X.InterfaceC2188611AeO
    public final SongListInfo getPlaylistInfo() {
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null) {
            return musicPlaylistDetailPreviewViewModelIV.C;
        }
        return null;
    }

    public MusicPlaylistDetailPreviewFragment() {
        super(0);
        this.r = true;
        this.B = LazyKt__LazyJVMKt.lazy((MusicPlaylistDetailPreviewFragment$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MusicPlaylistDetailPreviewFragment$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // X.InterfaceC2188611AeO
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
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null && (mutableLiveData = musicPlaylistDetailPreviewViewModelIV.l) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null && !musicPlaylistDetailPreviewViewModelIV.z && hasMore()) {
            musicPlaylistDetailPreviewViewModelIV.loadMore();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        DspPlaylist dspPlaylistLJIILIIL;
        super.onDetach();
        C2194421Anl c2194421AnlGV = GV();
        if (c2194421AnlGV != null) {
            c2194421AnlGV.stop(null);
        }
        C2194421Anl c2194421AnlGV2 = GV();
        if (c2194421AnlGV2 != null && (dspPlaylistLJIILIIL = c2194421AnlGV2.LJIILIIL()) != null) {
            dspPlaylistLJIILIIL.LIZ(-1);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null && !musicPlaylistDetailPreviewViewModelIV.z && hasMore()) {
            musicPlaylistDetailPreviewViewModelIV.loadMore();
        }
    }

    public final C2188171Adg HV() {
        Object objCreateFailure;
        Object obj = null;
        try {
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment = this.x;
            if (playlistVideoEntranceFragment != null) {
                objCreateFailure = playlistVideoEntranceFragment.vV();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.de.pre2.mus68", "gpla5vivm", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C2188171Adg) obj;
    }

    public final void NV() {
        int i;
        View view = this.f9617t;
        int i2 = 0;
        if (view != null) {
            if (this.q && this.r) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = this.s;
        if (view2 != null) {
            if (!this.q) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    @Override // X.InterfaceC2191941Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ue() {
        /*
            r6 = this;
            kotlin.Pair r2 = new kotlin.Pair
            android.content.Context r1 = r6.getContext()
            com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewViewModel r0 = r6.IV()
            r5 = 0
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.apibean.SongListInfo r0 = r0.C
        Lf:
            r2.<init>(r1, r0)
            java.lang.Object r4 = r2.getFirst()
            if (r4 == 0) goto L53
            java.lang.Object r3 = r2.getSecond()
            if (r3 == 0) goto L53
            com.ss.android.ugc.aweme.apibean.SongListInfo r3 = (com.ss.android.ugc.aweme.apibean.SongListInfo) r3
            android.content.Context r4 = (android.content.Context) r4
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r6.e
            if (r1 == 0) goto L56
            X.1AjC r0 = com.ss.android.ugc.aweme.player.player.PageContext.CREATOR
            r0.getClass()
            com.ss.android.ugc.aweme.player.player.PageContext r2 = X.C2191591AjC.LIZ(r1)
            com.ss.android.ugc.aweme.external.MobParam r1 = r2.c
            if (r1 == 0) goto L3c
            java.lang.String r0 = r2.a
            if (r0 != 0) goto L39
            java.lang.String r0 = ""
        L39:
            r1.setEnterFrom(r0)
        L3c:
            com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewViewModel r0 = r6.IV()
            if (r0 == 0) goto L54
            boolean r1 = r0.f
            r0 = 1
            if (r1 != r0) goto L54
        L47:
            X.C2187631Aco.LIZ(r4, r3, r2, r0)
            X.1Anl r0 = r6.GV()
            if (r0 == 0) goto L53
            r0.stop(r5)
        L53:
            return
        L54:
            r0 = 0
            goto L47
        L56:
            r2 = r5
            goto L3c
        L58:
            r0 = r5
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment.Ue():void");
    }

    @Override // X.InterfaceC2191941Ajl
    public final void Yb() {
        SongListInfo songListInfo;
        Object second;
        Integer numValueOf;
        PageContext pageContextLIZ;
        boolean z;
        SongListInfo songListInfo2;
        Context context = getContext();
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null) {
            songListInfo = musicPlaylistDetailPreviewViewModelIV.C;
        } else {
            songListInfo = null;
        }
        Pair pair = new Pair(context, songListInfo);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            Context context2 = (Context) first;
            String id = ((SongListInfo) second).getId();
            if (id != null) {
                MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV2 = IV();
                if (musicPlaylistDetailPreviewViewModelIV2 != null && (songListInfo2 = musicPlaylistDetailPreviewViewModelIV2.C) != null) {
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
                } else {
                    pageContextLIZ = null;
                }
                MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV3 = IV();
                if (musicPlaylistDetailPreviewViewModelIV3 != null && musicPlaylistDetailPreviewViewModelIV3.f) {
                    z = true;
                } else {
                    z = false;
                }
                C540700L2j.LIZ(context2, id, numValueOf, pageContextLIZ, true, z);
                C2194421Anl c2194421AnlGV = GV();
                if (c2194421AnlGV != null) {
                    c2194421AnlGV.stop(null);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo;
        MobParam mobParam;
        String str;
        String enterFrom;
        super.onDestroy();
        registerObserver(false);
        EventBusWrapper.unregister(this);
        FileUtils.LJIIIZ(C541140L4b.LIZ());
        if (!this.A && (publishPlaylistAnchorInfo = this.y) != null && Intrinsics.areEqual(publishPlaylistAnchorInfo.b, Boolean.TRUE)) {
            PageContext pageContext = this.e;
            String enterMethod = null;
            if (pageContext != null) {
                mobParam = pageContext.c;
            } else {
                mobParam = null;
            }
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
            if (musicPlaylistDetailPreviewViewModelIV == null || (str = musicPlaylistDetailPreviewViewModelIV.d) == null) {
                str = "";
            }
            if (mobParam != null) {
                enterFrom = mobParam.getEnterFrom();
                enterMethod = mobParam.getEnterMethod();
            } else {
                enterFrom = null;
            }
            MusicLoggerUtil.LJJJLIIL(str, enterFrom, enterMethod, "finish_add_song", 0, this.y);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        MDPageKey mDPageKey;
        String string;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) MusicPlaylistDetailPreviewViewModel.class);
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModel = (MusicPlaylistDetailPreviewViewModel) viewModel;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("intent_key_playlist_id", "")) != null) {
            str = string;
        }
        musicPlaylistDetailPreviewViewModel.getClass();
        musicPlaylistDetailPreviewViewModel.d = str;
        Bundle arguments2 = getArguments();
        int i = 2;
        if (arguments2 != null) {
            i = arguments2.getInt("intent_key_playlist_category", 2);
        }
        musicPlaylistDetailPreviewViewModel.e = i;
        musicPlaylistDetailPreviewViewModel.b = this.e;
        Bundle arguments3 = getArguments();
        boolean z = false;
        if (arguments3 != null && arguments3.getBoolean("mini_luna", false)) {
            z = true;
        }
        musicPlaylistDetailPreviewViewModel.f = z;
        PageContext pageContext = musicPlaylistDetailPreviewViewModel.b;
        if (pageContext != null) {
            mDPageKey = pageContext.b;
        } else {
            mDPageKey = null;
        }
        musicPlaylistDetailPreviewViewModel.c = mDPageKey;
        return (C1363370lTQ) viewModel;
    }

    @Override // X.InterfaceC2191941Ajl
    public final void iB() {
        String str;
        Object second;
        Integer numValueOf;
        PageContext pageContextLIZ;
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfoLIZ;
        boolean z;
        MobParam mobParam;
        String previousPage;
        String str2;
        List<MusicPlaylistWrapper> list;
        SongListInfo songListInfo;
        Context context = getContext();
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null) {
            str = musicPlaylistDetailPreviewViewModelIV.d;
        } else {
            str = null;
        }
        Pair pair = new Pair(context, str);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            String str3 = (String) second;
            Context context2 = (Context) first;
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV2 = IV();
            if (musicPlaylistDetailPreviewViewModelIV2 != null && (songListInfo = musicPlaylistDetailPreviewViewModelIV2.C) != null) {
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
                    MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV3 = IV();
                    if (musicPlaylistDetailPreviewViewModelIV3 != null && (list = musicPlaylistDetailPreviewViewModelIV3.x) != null && ((ArrayList) list).size() == 1) {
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
            } else {
                pageContextLIZ = null;
            }
            PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.y;
            if (publishPlaylistAnchorInfo != null) {
                publishPlaylistAnchorInfoLIZ = publishPlaylistAnchorInfo.LIZ();
            } else {
                publishPlaylistAnchorInfoLIZ = null;
            }
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV4 = IV();
            if (musicPlaylistDetailPreviewViewModelIV4 != null && musicPlaylistDetailPreviewViewModelIV4.f) {
                z = true;
            } else {
                z = false;
            }
            C2187571Aci.LIZ(context2, str3, numValueOf, pageContextLIZ, publishPlaylistAnchorInfoLIZ, null, z, 80);
            C2194421Anl c2194421AnlGV = GV();
            if (c2194421AnlGV != null) {
                c2194421AnlGV.stop(null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        Serializable serializable;
        SongListInfo songListInfo;
        SongListOwnerInfo ownerInfo;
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
        SongListOwnerInfo ownerInfo2;
        SongListInfo songListInfo3;
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null) {
            musicPlaylistDetailPreviewViewModelIV.g.observe(this, new C0B5G(new ALambdaS518S0200000_46(this, musicPlaylistDetailPreviewViewModelIV, 80)));
            musicPlaylistDetailPreviewViewModelIV.h.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 337)));
            musicPlaylistDetailPreviewViewModelIV.l.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 338)));
            musicPlaylistDetailPreviewViewModelIV.f9619m.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 339)));
            musicPlaylistDetailPreviewViewModelIV.n.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 340)));
            musicPlaylistDetailPreviewViewModelIV.o.observe(this, new C0B5G(new ALambdaS890S0100000_6(this, 684)));
            musicPlaylistDetailPreviewViewModelIV.q.observe(this, new C0B5G(new ALambdaS890S0100000_6(this, 685)));
            musicPlaylistDetailPreviewViewModelIV.j.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 341)));
            musicPlaylistDetailPreviewViewModelIV.r.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 342)));
            musicPlaylistDetailPreviewViewModelIV.s.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 330)));
            musicPlaylistDetailPreviewViewModelIV.f9620t.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 331)));
            musicPlaylistDetailPreviewViewModelIV.u.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 332)));
            musicPlaylistDetailPreviewViewModelIV.v.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 333)));
            musicPlaylistDetailPreviewViewModelIV.k.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 334)));
            musicPlaylistDetailPreviewViewModelIV.p.observe(this, new C0B5G(new ALambdaS890S0100000_6(this, 683)));
            musicPlaylistDetailPreviewViewModelIV.w.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 335)));
            musicPlaylistDetailPreviewViewModelIV.i.observe(this, new C0B5G(new ALambdaS930S0100000_46(this, 336)));
            Bundle arguments = getArguments();
            String secUid4 = null;
            if (arguments != null) {
                serializable = arguments.getSerializable("intent_key_playlist_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof SongListInfo) && (songListInfo = (SongListInfo) serializable) != null) {
                musicPlaylistDetailPreviewViewModelIV.C = songListInfo;
                String title = songListInfo.getTitle();
                if (title == null) {
                    title = "";
                }
                musicPlaylistDetailPreviewViewModelIV.A = title;
                SongListInfo songListInfo4 = musicPlaylistDetailPreviewViewModelIV.C;
                if (songListInfo4 != null) {
                    ownerInfo = songListInfo4.getOwnerInfo();
                } else {
                    ownerInfo = null;
                }
                musicPlaylistDetailPreviewViewModelIV.B = ownerInfo;
                MusicPlaylistHeadBeanWrapper musicPlaylistHeadBeanWrapper = new MusicPlaylistHeadBeanWrapper();
                musicPlaylistHeadBeanWrapper.setData(musicPlaylistDetailPreviewViewModelIV.C);
                ((ArrayList) musicPlaylistDetailPreviewViewModelIV.x).add(musicPlaylistHeadBeanWrapper);
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo = musicPlaylistDetailPreviewViewModelIV.B;
                if (songListOwnerInfo != null) {
                    secUid = songListOwnerInfo.getSecUid();
                } else {
                    secUid = null;
                }
                if (!Intrinsics.areEqual(curSecUserId, secUid) && (songListInfo3 = musicPlaylistDetailPreviewViewModelIV.C) != null && songListInfo3.getPrivacyStatus() == 0) {
                    musicPlaylistDetailPreviewViewModelIV.p.postValue(Boolean.TRUE);
                    musicPlaylistDetailPreviewViewModelIV.l.postValue(Boolean.FALSE);
                } else {
                    musicPlaylistDetailPreviewViewModelIV.y = 0L;
                    musicPlaylistDetailPreviewViewModelIV.l.postValue(Boolean.FALSE);
                    musicPlaylistDetailPreviewViewModelIV.g.postValue(musicPlaylistDetailPreviewViewModelIV.x);
                    MutableLiveData<Boolean> mutableLiveData = musicPlaylistDetailPreviewViewModelIV.r;
                    String curSecUserId2 = AccountProxyService.userService().getCurSecUserId();
                    SongListOwnerInfo songListOwnerInfo2 = musicPlaylistDetailPreviewViewModelIV.B;
                    if (songListOwnerInfo2 != null) {
                        secUid2 = songListOwnerInfo2.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    if (!Intrinsics.areEqual(curSecUserId2, secUid2) && !musicPlaylistDetailPreviewViewModelIV.Yk1()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    mutableLiveData.postValue(Boolean.valueOf(z));
                }
                SongListInfo songListInfo5 = musicPlaylistDetailPreviewViewModelIV.C;
                if (songListInfo5 != null && (statusInfo = songListInfo5.getStatusInfo()) != null && statusInfo.getStatus() == 6) {
                    SongListInfo songListInfo6 = musicPlaylistDetailPreviewViewModelIV.C;
                    if (songListInfo6 != null && (ownerInfo2 = songListInfo6.getOwnerInfo()) != null) {
                        secUid3 = ownerInfo2.getSecUid();
                    } else {
                        secUid3 = null;
                    }
                    if (Intrinsics.areEqual(secUid3, AccountProxyService.userService().getCurSecUserId())) {
                        Lazy lazy = MusicKVUtils.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(musicPlaylistDetailPreviewViewModelIV.d);
                        sb.append('-');
                        sb.append(AccountProxyService.userService().getCurSecUserId());
                        if (((Boolean) MusicKVUtils.LIZLLL(StringBuilderCache.release(sb), Boolean.TRUE)).booleanValue()) {
                            MutableLiveData<String> mutableLiveData2 = musicPlaylistDetailPreviewViewModelIV.n;
                            SongListInfo songListInfo7 = musicPlaylistDetailPreviewViewModelIV.C;
                            if (songListInfo7 != null && (statusInfo3 = songListInfo7.getStatusInfo()) != null) {
                                errReason = statusInfo3.getErrReason();
                            } else {
                                errReason = null;
                            }
                            if (StringUtilsKt.isNonNullOrEmpty(errReason)) {
                                SongListInfo songListInfo8 = musicPlaylistDetailPreviewViewModelIV.C;
                                if (songListInfo8 != null && (statusInfo2 = songListInfo8.getStatusInfo()) != null) {
                                    string = statusInfo2.getErrReason();
                                } else {
                                    string = null;
                                }
                            } else {
                                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116815);
                            }
                            mutableLiveData2.postValue(string);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(musicPlaylistDetailPreviewViewModelIV.d);
                            sb2.append('-');
                            sb2.append(AccountProxyService.userService().getCurSecUserId());
                            MusicKVUtils.LJI(Boolean.FALSE, StringBuilderCache.release(sb2));
                        }
                    }
                }
                String curSecUserId3 = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo3 = musicPlaylistDetailPreviewViewModelIV.B;
                if (songListOwnerInfo3 != null) {
                    secUid4 = songListOwnerInfo3.getSecUid();
                }
                if (Intrinsics.areEqual(curSecUserId3, secUid4) && (songListInfo2 = musicPlaylistDetailPreviewViewModelIV.C) != null) {
                    Lazy lazy2 = MusicPlaylistChangeDispatcher.LIZ;
                    MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailPreviewViewModelIV.d, songListInfo2, PlaylistChangeActionEnum.DETAIL_INFO_POST);
                    return;
                }
                return;
            }
            musicPlaylistDetailPreviewViewModelIV.initData();
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void H90(List<C2187861AdB> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Io(List<? extends C2194521Anv> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC2188611AeO
    public final void Z2(boolean z) {
        this.r = !z;
        NV();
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

    @Override // X.InterfaceC2188611AeO
    public final void P2(C2194521Anv dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116304).show();
    }

    public final void OV(SongListInfo songListInfo) {
        String id;
        String str;
        if (songListInfo != null && (id = songListInfo.getId()) != null) {
            C2188171Adg c2188171AdgHV = HV();
            if (c2188171AdgHV != null) {
                c2188171AdgHV.d.postValue(Boolean.TRUE);
            }
            C2188171Adg c2188171AdgHV2 = HV();
            if (c2188171AdgHV2 != null) {
                String title = songListInfo.getTitle();
                if (title == null) {
                    title = "";
                }
                List<String> urlList = songListInfo.getPicUrl().getUrlList();
                if (urlList != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str = null;
                }
                c2188171AdgHV2.c = new C2188161Adf(id, title, str);
            }
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Wi0(String playlistId) {
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModel;
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModel2;
        List<MusicPlaylistWrapper> list;
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModel3;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        C1363370lTQ c1363370lTQ = this.f;
        String str = null;
        if ((c1363370lTQ instanceof MusicPlaylistDetailPreviewViewModel) && (musicPlaylistDetailPreviewViewModel3 = (MusicPlaylistDetailPreviewViewModel) c1363370lTQ) != null) {
            str = musicPlaylistDetailPreviewViewModel3.d;
        }
        if (Intrinsics.areEqual(playlistId, str)) {
            C2188631AeQ c2188631AeQ = this.o;
            if (c2188631AeQ != null) {
                c2188631AeQ.clearData();
            }
            C1363370lTQ c1363370lTQ2 = this.f;
            if ((c1363370lTQ2 instanceof MusicPlaylistDetailPreviewViewModel) && (musicPlaylistDetailPreviewViewModel2 = (MusicPlaylistDetailPreviewViewModel) c1363370lTQ2) != null && (list = musicPlaylistDetailPreviewViewModel2.x) != null) {
                ((ArrayList) list).clear();
            }
            C1363370lTQ c1363370lTQ3 = this.f;
            if ((c1363370lTQ3 instanceof MusicPlaylistDetailPreviewViewModel) && (musicPlaylistDetailPreviewViewModel = (MusicPlaylistDetailPreviewViewModel) c1363370lTQ3) != null) {
                musicPlaylistDetailPreviewViewModel.initData();
            }
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV;
        List<MusicPlaylistWrapper> list;
        C2188631AeQ c2188631AeQ;
        if (!z && (musicPlaylistDetailPreviewViewModelIV = IV()) != null && (list = musicPlaylistDetailPreviewViewModelIV.x) != null && ((ArrayList) list).size() > 1 && (c2188631AeQ = this.o) != null) {
            c2188631AeQ.o = null;
            c2188631AeQ.LLLLLJIL(R.string.__res_0x7f11226e);
            c2188631AeQ.setShowFooter(true);
            c2188631AeQ.LLLLLLLLLL();
        }
    }

    @Override // X.InterfaceC2188611AeO
    public final void D3(C2194581Ao1 c2194581Ao1) {
        C2194581Ao1 current;
        if (c2194581Ao1 == null) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f11573b).show();
            return;
        }
        C2194421Anl c2194421AnlGV = GV();
        if (c2194421AnlGV != null) {
            current = c2194421AnlGV.getCurrent();
        } else {
            current = null;
        }
        if (!(current instanceof C2194521Anv)) {
            current = null;
        }
        if (current != null && Intrinsics.areEqual(current.getId(), c2194581Ao1.getId())) {
            C2194421Anl c2194421AnlGV2 = GV();
            if (c2194421AnlGV2 != null && c2194421AnlGV2.LJIJJLI()) {
                C2194421Anl c2194421AnlGV3 = GV();
                if (c2194421AnlGV3 != null) {
                    c2194421AnlGV3.pause(null);
                    return;
                }
                return;
            }
            C2194421Anl c2194421AnlGV4 = GV();
            if (c2194421AnlGV4 == null) {
                return;
            }
            c2194421AnlGV4.LJJIIJZLJL(null);
            return;
        }
        SingleSongPlayList singleSongPlayList = new SingleSongPlayList(c2194581Ao1);
        C2194421Anl c2194421AnlGV5 = GV();
        if (c2194421AnlGV5 != null) {
            c2194421AnlGV5.LJJIFFI();
        }
        C2194421Anl c2194421AnlGV6 = GV();
        if (c2194421AnlGV6 != null) {
            c2194421AnlGV6.LJJIJIIJI(true);
        }
        C2194421Anl c2194421AnlGV7 = GV();
        if (c2194421AnlGV7 == null) {
            return;
        }
        c2194421AnlGV7.LJJIIZI(singleSongPlayList, true);
    }

    @Override // X.InterfaceC2188611AeO
    public final void R1(C2194521Anv dataSource) {
        String secUid;
        Context context;
        SongListOwnerInfo songListOwnerInfo;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null && (songListOwnerInfo = musicPlaylistDetailPreviewViewModelIV.B) != null) {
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
            alertDialogHelper.setItems((CharSequence[]) arrayList.toArray(new CharSequence[0]), new ACListenerS264S0200000_46(this, dataSource, 6));
            alertDialogHelper.show();
        }
    }

    @Override // X.InterfaceC2188611AeO
    public final void a(C2194521Anv dataSource) {
        String secUid;
        SongListOwnerInfo songListOwnerInfo;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null && (songListOwnerInfo = musicPlaylistDetailPreviewViewModelIV.B) != null) {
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
        builder.setPositiveButton(R.string.__res_0x7f116090, new ACListenerS264S0200000_46(this, dataSource, 7));
        builder.setNegativeButton(R.string.__res_0x7f11608f, new DialogInterface.OnClickListener() { // from class: X.1AeH
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().showDmtDialog();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        int i;
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo;
        MDPageKey mDPageKey;
        DspPlaylist dspPlaylistLJIILIIL;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        PageContext pageContext = this.e;
        if (pageContext != null && (mDPageKey = pageContext.b) != null) {
            this.w = C2191621AjF.LIZLLL(mDPageKey);
            C2194421Anl c2194421AnlGV = GV();
            if (c2194421AnlGV != null && (dspPlaylistLJIILIIL = c2194421AnlGV.LJIILIIL()) != null) {
                dspPlaylistLJIILIIL.LIZ(-1);
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("EXTRA_KEY_PUBLISH_SHOOT_GUIDE");
        } else {
            i = 0;
        }
        this.z = i;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            publishPlaylistAnchorInfo = (PublishPlaylistAnchorInfo) arguments2.getParcelable("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO");
        } else {
            publishPlaylistAnchorInfo = null;
        }
        this.y = publishPlaylistAnchorInfo;
    }

    public final void registerObserver(boolean z) {
        if (z) {
            C2194421Anl c2194421AnlGV = GV();
            if (c2194421AnlGV != null) {
                c2194421AnlGV.addMusicQueueListener(this);
            }
            C2194421Anl c2194421AnlGV2 = GV();
            if (c2194421AnlGV2 != null) {
                c2194421AnlGV2.LIZIZ(this);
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
        C2194421Anl c2194421AnlGV3 = GV();
        if (c2194421AnlGV3 != null) {
            c2194421AnlGV3.removeMusicQueueListener(this);
        }
        C2194421Anl c2194421AnlGV4 = GV();
        if (c2194421AnlGV4 == null) {
            return;
        }
        c2194421AnlGV4.LJJIII(this);
    }

    public final void MV(List<? extends MusicPlaylistWrapper> list) {
        String str;
        MobParam mobParam;
        String enterFrom;
        String secUid;
        int i;
        SongListPermission permission;
        SongListOwnerInfo songListOwnerInfo;
        if (list.size() == 1) {
            Object data = list.get(0).getData();
            if (data instanceof SongListInfo) {
                this.q = true;
                NV();
                View view = this.s;
                if (view != null) {
                    String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                    MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
                    if (musicPlaylistDetailPreviewViewModelIV != null && (songListOwnerInfo = musicPlaylistDetailPreviewViewModelIV.B) != null) {
                        secUid = songListOwnerInfo.getSecUid();
                    } else {
                        secUid = null;
                    }
                    if (Intrinsics.areEqual(curSecUserId, secUid) && (permission = ((SongListInfo) data).getPermission()) != null && permission.m810getAddSongEnable()) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    view.setVisibility(i);
                }
                C2188631AeQ c2188631AeQ = this.o;
                if (c2188631AeQ != null) {
                    c2188631AeQ.setShowFooter(false);
                }
                ((SongListInfo) data).setSongCount(0L);
                C2188631AeQ c2188631AeQ2 = this.o;
                if (c2188631AeQ2 != null) {
                    c2188631AeQ2.LLLLZLL(0L);
                }
                FrameLayout frameLayout = this.v;
                if (frameLayout != null) {
                    frameLayout.setVisibility(4);
                    return;
                }
                return;
            }
            this.q = false;
            NV();
            FrameLayout frameLayout2 = this.v;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(0);
            return;
        }
        View view2 = this.s;
        if (view2 == null || view2.getVisibility() != 0) {
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV2 = IV();
            String str2 = "";
            if (musicPlaylistDetailPreviewViewModelIV2 == null || (str = musicPlaylistDetailPreviewViewModelIV2.d) == null) {
                str = "";
            }
            PageContext pageContext = this.e;
            if (pageContext != null && (mobParam = pageContext.c) != null && (enterFrom = mobParam.getEnterFrom()) != null) {
                str2 = enterFrom;
            }
            PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.y;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("playlist_id", str);
            eventMapBuilderNewBuilder.appendParam("page", "playlist_detail");
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_playlist_use_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistPreviewShowPlaylistUseBtnEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
        }
        this.q = false;
        NV();
        FrameLayout frameLayout3 = this.v;
        if (frameLayout3 == null) {
            return;
        }
        frameLayout3.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    @Override // X.InterfaceC2188611AeO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o1(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.Pair r2 = new kotlin.Pair
            android.content.Context r1 = r7.getContext()
            com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewViewModel r0 = r7.IV()
            r4 = 0
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.apibean.SongListInfo r0 = r0.C
        L14:
            r2.<init>(r1, r0)
            java.lang.Object r5 = r2.getFirst()
            if (r5 == 0) goto L86
            java.lang.Object r3 = r2.getSecond()
            if (r3 == 0) goto L86
            com.ss.android.ugc.aweme.apibean.SongListInfo r3 = (com.ss.android.ugc.aweme.apibean.SongListInfo) r3
            android.content.Context r5 = (android.content.Context) r5
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r7.e
            if (r1 == 0) goto L9d
            X.1AjC r0 = com.ss.android.ugc.aweme.player.player.PageContext.CREATOR
            r0.getClass()
            com.ss.android.ugc.aweme.player.player.PageContext r2 = X.C2191591AjC.LIZ(r1)
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r7.e
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.external.MobParam r0 = r0.c
            if (r0 == 0) goto L9b
            android.os.Parcelable r1 = X.C418600GMt.LIZ(r0)
            com.ss.android.ugc.aweme.external.MobParam r1 = (com.ss.android.ugc.aweme.external.MobParam) r1
        L42:
            r2.c = r1
            if (r1 == 0) goto L51
            java.lang.String r0 = r1.getEnterFrom()
            if (r0 != 0) goto L4e
            java.lang.String r0 = ""
        L4e:
            r1.setPreviousPage(r0)
        L51:
            com.ss.android.ugc.aweme.external.MobParam r6 = r2.c
            if (r6 == 0) goto L68
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r7.e
            java.lang.String r1 = com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJLJLI(r0)
            java.lang.String r0 = "my_music"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L89
            java.lang.String r0 = "playlist_detail"
        L65:
            r6.setEnterFrom(r0)
        L68:
            com.ss.android.ugc.aweme.external.MobParam r0 = r2.c
            if (r0 == 0) goto L6f
            r0.setEnterMethod(r8)
        L6f:
            com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewViewModel r0 = r7.IV()
            if (r0 == 0) goto L87
            boolean r1 = r0.f
            r0 = 1
            if (r1 != r0) goto L87
        L7a:
            X.C2187591Ack.LIZ(r5, r3, r2, r0)
            X.1Anl r0 = r7.GV()
            if (r0 == 0) goto L86
            r0.stop(r4)
        L86:
            return
        L87:
            r0 = 0
            goto L7a
        L89:
            java.lang.String r0 = "others_music"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L94
            java.lang.String r0 = "others_playlist_detail"
            goto L65
        L94:
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r7.e
            java.lang.String r0 = com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJLJLI(r0)
            goto L65
        L9b:
            r1 = r4
            goto L42
        L9d:
            r2 = r4
            goto L6f
        L9f:
            r0 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment.o1(java.lang.String):void");
    }

    public final void onPlayStateChange(boolean z) {
        String str;
        String id;
        String str2;
        DspPlaylist dspPlaylistLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        DspPlaylist dspPlaylistLJIILIIL2;
        C2189241AfP c2189241AfPLJIIJJI;
        C2194421Anl c2194421AnlGV = GV();
        C2194581Ao1 c2194581Ao1 = null;
        if (c2194421AnlGV != null && (dspPlaylistLJIILIIL2 = c2194421AnlGV.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL2.LJIIJJI()) != null) {
            str = c2189241AfPLJIIJJI.LIZ;
        } else {
            str = null;
        }
        C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
        if (TextUtils.equals(C2189241AfP.LJIIIIZZ.LIZ, str)) {
            C2194421Anl c2194421AnlGV2 = GV();
            if (c2194421AnlGV2 != null && (dspPlaylistLJIILIIL = c2194421AnlGV2.LJIILIIL()) != null && (listLIZIZ = dspPlaylistLJIILIIL.LIZIZ()) != null) {
                c2194581Ao1 = listLIZIZ.get(dspPlaylistLJIILIIL.getCurrentIndex());
            }
            C2188631AeQ c2188631AeQ = this.o;
            if (c2188631AeQ != null) {
                if (c2194581Ao1 == null || (id = c2194581Ao1.getId()) == null) {
                    id = "";
                }
                int iLLLLZIL = c2188631AeQ.LLLLZIL(id);
                if (iLLLLZIL == -1) {
                    C2188631AeQ c2188631AeQ2 = this.o;
                    if (c2188631AeQ2 != null) {
                        c2188631AeQ2.LLLLZLLIL(-1);
                        return;
                    }
                    return;
                }
                c2188631AeQ.A = z;
                if (isResumed()) {
                    int i = c2188631AeQ.z;
                    c2188631AeQ.z = iLLLLZIL;
                    if (z) {
                        str2 = "refresh_lottie_play";
                    } else {
                        str2 = "refresh_lottie_pause";
                    }
                    c2188631AeQ.notifyItemChanged(iLLLLZIL, str2);
                    if (i == iLLLLZIL || i == -1) {
                        return;
                    }
                    c2188631AeQ.notifyItemChanged(i, "refresh_lottie_hide");
                    return;
                }
                c2188631AeQ.LLLLZLLIL(iLLLLZIL);
                return;
            }
            return;
        }
        C2188631AeQ c2188631AeQ3 = this.o;
        if (c2188631AeQ3 == null) {
            return;
        }
        c2188631AeQ3.LLLLZLLIL(-1);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        View view2;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nbw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new DebounceOnClickListener() { // from class: X.1Adm
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view3) {
                String str2;
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    Intent intent = new Intent();
                    MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = this.a.IV();
                    if (musicPlaylistDetailPreviewViewModelIV != null) {
                        str2 = musicPlaylistDetailPreviewViewModelIV.d;
                    } else {
                        str2 = null;
                    }
                    intent.putExtra("playlist_id", str2);
                    activity.setResult(0, intent);
                }
                FragmentActivity activity2 = this.a.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nb3);
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new DebounceOnClickListener() { // from class: X.1Acz
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    String previousPage;
                    MobParam mobParam;
                    MusicPlaylistDetailPreviewFragment musicPlaylistDetailPreviewFragment = this.a;
                    PageContext pageContext = musicPlaylistDetailPreviewFragment.e;
                    if (pageContext == null || (mobParam = pageContext.c) == null || (previousPage = mobParam.getPreviousPage()) == null) {
                        previousPage = "";
                    }
                    musicPlaylistDetailPreviewFragment.JV("setting", previousPage);
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo_);
        this.n = recyclerView;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
            wrapLinearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
            C1315180kDh.LIZIZ(this.n, this, 10, true);
        }
        C2188631AeQ c2188631AeQ = new C2188631AeQ(this);
        c2188631AeQ.o = this;
        this.o = c2188631AeQ;
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c2188631AeQ);
        }
        this.v = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i4p);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w5_res_0x7f0abbae);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        String str2 = null;
        if (this.z > 2) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getParentFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment = new PlaylistVideoEntranceFragment();
            this.x = playlistVideoEntranceFragment;
            String str3 = "playlist_preview";
            PlaylistVideoLogParams playlistVideoLogParams = new PlaylistVideoLogParams(str3, str3, Integer.valueOf(this.z), 7);
            Bundle bundle = new Bundle();
            bundle.putParcelable("page_context", this.e);
            bundle.putParcelable("log_params", playlistVideoLogParams);
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
            if (musicPlaylistDetailPreviewViewModelIV != null) {
                str = musicPlaylistDetailPreviewViewModelIV.d;
            } else {
                str = null;
            }
            bundle.putString("playlist_id", str);
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV2 = IV();
            if (musicPlaylistDetailPreviewViewModelIV2 != null) {
                str2 = musicPlaylistDetailPreviewViewModelIV2.A;
            }
            bundle.putString("playlist_title", str2);
            playlistVideoEntranceFragment.setArguments(bundle);
            fragmentTransactionBeginTransaction.add(R.id.i4p, playlistVideoEntranceFragment);
            fragmentTransactionBeginTransaction.commit();
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new DebounceOnClickListener() { // from class: X.1Adk
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    String str4;
                    MobParam mobParam;
                    String enterFrom;
                    SongListInfo songListInfo;
                    MusicPlaylistDetailPreviewFragment musicPlaylistDetailPreviewFragment = this.a;
                    musicPlaylistDetailPreviewFragment.A = true;
                    FragmentActivity activity = musicPlaylistDetailPreviewFragment.getActivity();
                    if (activity != null) {
                        activity.setResult(-1);
                    }
                    FragmentActivity activity2 = this.a.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                    MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV3 = this.a.IV();
                    if (musicPlaylistDetailPreviewViewModelIV3 != null && (songListInfo = musicPlaylistDetailPreviewViewModelIV3.C) != null) {
                        EventBusWrapper.post(new C2188221Adl(songListInfo));
                    }
                    MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV4 = this.a.IV();
                    String str5 = "";
                    if (musicPlaylistDetailPreviewViewModelIV4 == null || (str4 = musicPlaylistDetailPreviewViewModelIV4.d) == null) {
                        str4 = "";
                    }
                    PageContext pageContext = this.a.e;
                    if (pageContext != null && (mobParam = pageContext.c) != null && (enterFrom = mobParam.getEnterFrom()) != null) {
                        str5 = enterFrom;
                    }
                    PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.a.y;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("playlist_id", str4);
                    eventMapBuilderNewBuilder.appendParam("page", "playlist_detail");
                    eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_playlist_use_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistPreviewClickPlaylistUseBtnEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w__res_0x7f0abbb3);
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new DebounceOnClickListener() { // from class: X.1Adj
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    String str4;
                    Object second;
                    Integer numValueOf;
                    PageContext pageContextLIZ;
                    boolean z;
                    MobParam mobParam;
                    String previousPage;
                    String str5;
                    List<MusicPlaylistWrapper> list;
                    SongListInfo songListInfo;
                    Context context = this.a.getContext();
                    MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV3 = this.a.IV();
                    if (musicPlaylistDetailPreviewViewModelIV3 != null) {
                        str4 = musicPlaylistDetailPreviewViewModelIV3.d;
                    } else {
                        str4 = null;
                    }
                    Pair pair = new Pair(context, str4);
                    MusicPlaylistDetailPreviewFragment musicPlaylistDetailPreviewFragment = this.a;
                    Object first = pair.getFirst();
                    if (first != null && (second = pair.getSecond()) != null) {
                        String str6 = (String) second;
                        Context context2 = (Context) first;
                        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV4 = musicPlaylistDetailPreviewFragment.IV();
                        if (musicPlaylistDetailPreviewViewModelIV4 != null && (songListInfo = musicPlaylistDetailPreviewViewModelIV4.C) != null) {
                            numValueOf = Integer.valueOf(songListInfo.getCategory());
                        } else {
                            numValueOf = null;
                        }
                        PageContext pageContext = musicPlaylistDetailPreviewFragment.e;
                        if (pageContext != null) {
                            PageContext.CREATOR.getClass();
                            pageContextLIZ = C2191591AjC.LIZ(pageContext);
                            MobParam mobParam2 = pageContextLIZ.c;
                            if (mobParam2 != null) {
                                mobParam2.setEnterMethod("empty_playlist");
                            }
                            MobParam mobParam3 = pageContextLIZ.c;
                            if (mobParam3 != null) {
                                MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV5 = musicPlaylistDetailPreviewFragment.IV();
                                if (musicPlaylistDetailPreviewViewModelIV5 != null && (list = musicPlaylistDetailPreviewViewModelIV5.x) != null && ((ArrayList) list).size() == 1) {
                                    str5 = "0";
                                } else {
                                    str5 = ProfileManager.VERSION;
                                }
                                mobParam3.setEmpty(str5);
                            }
                            MobParam mobParam4 = pageContextLIZ.c;
                            String str7 = "";
                            if (mobParam4 != null) {
                                String str8 = pageContextLIZ.a;
                                if (str8 == null) {
                                    str8 = "";
                                }
                                mobParam4.setEnterFrom(str8);
                            }
                            MobParam mobParam5 = pageContextLIZ.c;
                            if (mobParam5 != null) {
                                PageContext pageContext2 = musicPlaylistDetailPreviewFragment.e;
                                if (pageContext2 != null && (mobParam = pageContext2.c) != null && (previousPage = mobParam.getPreviousPage()) != null) {
                                    str7 = previousPage;
                                }
                                mobParam5.setPreviousPage(str7);
                            }
                        } else {
                            pageContextLIZ = null;
                        }
                        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = musicPlaylistDetailPreviewFragment.y;
                        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV6 = musicPlaylistDetailPreviewFragment.IV();
                        if (musicPlaylistDetailPreviewViewModelIV6 != null && musicPlaylistDetailPreviewViewModelIV6.f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C2187571Aci.LIZ(context2, str6, numValueOf, pageContextLIZ, publishPlaylistAnchorInfo, null, z, 80);
                        C2194421Anl c2194421AnlGV = musicPlaylistDetailPreviewFragment.GV();
                        if (c2194421AnlGV != null) {
                            c2194421AnlGV.stop(null);
                        }
                    }
                }
            });
        }
        this.f9617t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._18w_res_0x7f0ab73b);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1rt_res_0x7f0ab48e);
        if (duxTextView != null) {
            if (this.z == 3) {
                Object parent = duxTextView.getParent();
                if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                    view2.setVisibility(0);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, duxTextView, this, 28));
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void Hv0(SongListInfo songListInfo, PlaylistChangeActionEnum playlistChangeActionEnum) {
        C2188531AeG.LIZ(songListInfo, playlistChangeActionEnum);
    }

    @Override // X.InterfaceC2190111Ago
    public final void iV0(String playlistId, SongListInfo playlistHeadBean) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
    }

    public final void JV(String str, String str2) {
        SongListInfo songListInfo;
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfoLIZ;
        boolean z;
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null && (songListInfo = musicPlaylistDetailPreviewViewModelIV.C) != null) {
            PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.y;
            if (publishPlaylistAnchorInfo != null) {
                publishPlaylistAnchorInfoLIZ = publishPlaylistAnchorInfo.LIZ();
            } else {
                publishPlaylistAnchorInfoLIZ = null;
            }
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV2 = IV();
            if (musicPlaylistDetailPreviewViewModelIV2 != null && musicPlaylistDetailPreviewViewModelIV2.f) {
                z = true;
            } else {
                z = false;
            }
            new MusicPlaylistEditBottomFragment(songListInfo, this, str, str2, true, publishPlaylistAnchorInfoLIZ, z).show(requireFragmentManager(), getTag());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String str;
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        if (c2194581Ao1 != null) {
            C2194421Anl c2194421AnlGV = GV();
            if (c2194421AnlGV != null && (dspPlaylistLJIILIIL = c2194421AnlGV.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) != null) {
                str = c2189241AfPLJIIJJI.LIZ;
            } else {
                str = null;
            }
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            if (TextUtils.equals(C2189241AfP.LJIIIIZZ.LIZ, str)) {
                C2188631AeQ c2188631AeQ = this.o;
                if (c2188631AeQ != null) {
                    int iLLLLZIL = c2188631AeQ.LLLLZIL(c2194581Ao1.getId());
                    c2188631AeQ.A = true;
                    c2188631AeQ.LLLLZLLIL(iLLLLZIL);
                    return;
                }
                return;
            }
            C2188631AeQ c2188631AeQ2 = this.o;
            if (c2188631AeQ2 == null) {
                return;
            }
            c2188631AeQ2.LLLLZLLIL(-1);
        }
    }

    public final void KV(List<? extends MusicPlaylistWrapper> list, boolean z) {
        C2194421Anl c2194421AnlGV;
        DspPlaylist dspPlaylistLJIILIIL;
        boolean zLJIJJLI;
        if (!z && (c2194421AnlGV = GV()) != null && (dspPlaylistLJIILIIL = c2194421AnlGV.LJIILIIL()) != null && dspPlaylistLJIILIIL.getCurrentIndex() >= 0) {
            if (TextUtils.equals(C2189241AfP.LJIIIIZZ.LIZ, dspPlaylistLJIILIIL.LJIIJJI().LIZ)) {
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
                C2188631AeQ c2188631AeQ = this.o;
                if (c2188631AeQ != null) {
                    c2188631AeQ.z = i;
                    C2194421Anl c2194421AnlGV2 = GV();
                    if (c2194421AnlGV2 != null) {
                        zLJIJJLI = c2194421AnlGV2.LJIJJLI();
                    } else {
                        zLJIJJLI = false;
                    }
                    c2188631AeQ.A = zLJIJJLI;
                }
            }
        }
        C2188631AeQ c2188631AeQ2 = this.o;
        if (c2188631AeQ2 != null) {
            c2188631AeQ2.resetLoadMoreState();
        }
        if (z) {
            C2188631AeQ c2188631AeQ3 = this.o;
            if (c2188631AeQ3 != null) {
                c2188631AeQ3.LLLLZI(list);
            }
        } else {
            C2188631AeQ c2188631AeQ4 = this.o;
            if (c2188631AeQ4 != null) {
                c2188631AeQ4.setData(list);
            }
        }
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV == null || !musicPlaylistDetailPreviewViewModelIV.dl1()) {
            MV(list);
        }
        if (!z) {
            ((Handler) this.B.getValue()).post(new Runnable() { // from class: X.1AeF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Boolean> mutableLiveData;
                    Boolean value;
                    MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV2 = this.a.IV();
                    if (musicPlaylistDetailPreviewViewModelIV2 != null && (mutableLiveData = musicPlaylistDetailPreviewViewModelIV2.l) != null && (value = mutableLiveData.getValue()) != null) {
                        this.a.handleHasMore(value.booleanValue());
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    @Override // X.InterfaceC2190901Ai5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R71(java.lang.String r14, java.util.List<? extends X.C2194581Ao1> r15) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment.R71(java.lang.String, java.util.List):void");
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
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = IV();
        if (musicPlaylistDetailPreviewViewModelIV != null && Intrinsics.areEqual(playlistId, musicPlaylistDetailPreviewViewModelIV.d)) {
            C2191871Aje.LIZ(musicPlaylistDetailPreviewViewModelIV.C);
            SongListInfo songListInfo2 = musicPlaylistDetailPreviewViewModelIV.C;
            if (songListInfo2 != null && (statusInfo2 = songListInfo2.getStatusInfo()) != null && statusInfo2.getStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z || ((songListInfo = musicPlaylistDetailPreviewViewModelIV.C) != null && (statusInfo = songListInfo.getStatusInfo()) != null && statusInfo.getStatus() == 2)) {
                Disposable disposableSubscribe = DspRepository.LJIIIZ(true, 0L, musicPlaylistDetailPreviewViewModelIV.d, musicPlaylistDetailPreviewViewModelIV.f, 0, 202).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistDetailPreviewViewModelIV, 350), 55), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(313), 55));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, musicPlaylistDetailPreviewViewModelIV);
            }
            Iterator<T> it = dataList.iterator();
            while (true) {
                coverUrl = null;
                if (!it.hasNext()) {
                    break;
                }
                C2194581Ao1 c2194581Ao1 = (C2194581Ao1) it.next();
                if (c2194581Ao1 instanceof C2194521Anv) {
                    PageContext pageContext = musicPlaylistDetailPreviewViewModelIV.b;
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
            CollectionsKt__MutableCollectionsKt.removeAll((List) musicPlaylistDetailPreviewViewModelIV.x, (Function1) new ALambdaS930S0100000_46(arrayList, (List<C2186041AaF>) 349));
            List<MusicPlaylistWrapper> list = musicPlaylistDetailPreviewViewModelIV.x;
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
            ((ArrayList) musicPlaylistDetailPreviewViewModelIV.x).addAll(1, arrayList7);
            musicPlaylistDetailPreviewViewModelIV.k.postValue(musicPlaylistDetailPreviewViewModelIV.x);
            SongListInfo songListInfo3 = musicPlaylistDetailPreviewViewModelIV.C;
            if (songListInfo3 != null) {
                if (songListInfo3.getSongCount() >= 0) {
                    songListInfo3.setSongCount(songListInfo3.getSongCount() + dataList.size());
                    musicPlaylistDetailPreviewViewModelIV.u.postValue(Long.valueOf(songListInfo3.getSongCount()));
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
                    MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailPreviewViewModelIV.d, songListInfo3, PlaylistChangeActionEnum.COVER_CHANGE);
                }
            }
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void ka0(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        SongListInfo songListInfo2;
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        int i = C2188511AeE.LIZ[changeActionEnum.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && !isResumed() && (musicPlaylistDetailPreviewViewModelIV = IV()) != null) {
                    musicPlaylistDetailPreviewViewModelIV.cl1(playlistId, songListInfo);
                    return;
                }
                return;
            }
            MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV2 = IV();
            if (musicPlaylistDetailPreviewViewModelIV2 != null) {
                musicPlaylistDetailPreviewViewModelIV2.cl1(playlistId, songListInfo);
            }
            OV(songListInfo);
            return;
        }
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV3 = IV();
        if (musicPlaylistDetailPreviewViewModelIV3 != null && Intrinsics.areEqual(playlistId, musicPlaylistDetailPreviewViewModelIV3.d) && (songListInfo2 = musicPlaylistDetailPreviewViewModelIV3.C) != null) {
            songListInfo2.setPicUrl(songListInfo.getPicUrl());
            songListInfo2.setPicUrlSource(songListInfo.getPicUrlSource());
            musicPlaylistDetailPreviewViewModelIV3.v.postValue(songListInfo2);
        }
        OV(songListInfo);
    }
}
