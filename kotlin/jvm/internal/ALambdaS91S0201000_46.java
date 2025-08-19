package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1AX1;
import X.C1AXP;
import X.C2188271Adq;
import X.C2189291AfU;
import X.C2208041BNf;
import X.C969880bEl;
import X.InterfaceC1370120leJ;
import android.content.Context;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustScene;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.discover.model.SearchSodaMusicPlayListResponse;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferBusinessCode;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferOpenResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.base.ResponseStatus;
import com.ss.android.ugc.aweme.ml.video.channel.utils.SmallWindowHelper;
import com.ss.android.ugc.aweme.modules.hotspot.RelatedVideoHotspotViewModel;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import io.reactivex.SingleEmitter;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS91S0201000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS91S0201000_46 aLambdaS91S0201000_46, Object obj) {
        C2208041BNf it = (C2208041BNf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelatedVideoHotspotViewModel relatedVideoHotspotViewModel = (RelatedVideoHotspotViewModel) aLambdaS91S0201000_46.l1;
        SingleEmitter singleEmitter = (SingleEmitter) aLambdaS91S0201000_46.l0;
        Intrinsics.checkNotNull(singleEmitter);
        relatedVideoHotspotViewModel.Zk1(aLambdaS91S0201000_46.i2, singleEmitter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS91S0201000_46 aLambdaS91S0201000_46, Object obj) {
        ((SongListInfo) aLambdaS91S0201000_46.l0).setPrivacyStatus(aLambdaS91S0201000_46.i2);
        Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
        MusicPlaylistChangeDispatcher.LIZ(((MusicPlaylistDetailViewModel) aLambdaS91S0201000_46.l1).e, (SongListInfo) aLambdaS91S0201000_46.l0, PlaylistChangeActionEnum.BASE_INFO);
        ((MusicPlaylistDetailViewModel) aLambdaS91S0201000_46.l1).f9615t.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS91S0201000_46 aLambdaS91S0201000_46, Object obj) {
        Triple triplePeekContent;
        int i;
        ImageAdjustState it = (ImageAdjustState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JediTripeEvent<Integer, String, ImageAdjustInfo> editParams = it.getEditParams();
        if (editParams != null && (triplePeekContent = editParams.peekContent()) != null) {
            int selectedIndex = ((ImageAdjustInfo) triplePeekContent.getThird()).getSelectedIndex();
            String strLJIIIIZZ = ImageAdjustMobClick.LJIIIIZZ((InterfaceC1370120leJ) aLambdaS91S0201000_46.l0, aLambdaS91S0201000_46.i2);
            VideoPublishEditModel videoPublishEditModelLLJJIJIIJIL = ((ImageAdjustScene) aLambdaS91S0201000_46.l1).LLJJIJIIJIL();
            int iIntValue = ((Number) triplePeekContent.getFirst()).intValue();
            ImageAdjustScene imageAdjustScene = (ImageAdjustScene) aLambdaS91S0201000_46.l1;
            if (selectedIndex == aLambdaS91S0201000_46.i2) {
                i = 1;
            } else {
                i = 0;
            }
            imageAdjustScene.getClass();
            ImageAdjustMobClick.LIZJ(iIntValue, strLJIIIIZZ, videoPublishEditModelLLJJIJIIJIL, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS91S0201000_46 aLambdaS91S0201000_46, Object obj) {
        RecyclerView recyclerView;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ViewGroup.LayoutParams layoutParams = ((View) aLambdaS91S0201000_46.l0).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        if (zBooleanValue && (recyclerView = (RecyclerView) aLambdaS91S0201000_46.l1) != null) {
            int i = aLambdaS91S0201000_46.i2;
            int i2 = SmallWindowHelper.LIZ;
            recyclerView.scrollBy(0, -(i + ((int) SmallWindowHelper.LIZJ)));
        }
        RecyclerView recyclerView2 = (RecyclerView) aLambdaS91S0201000_46.l1;
        Intrinsics.checkNotNull(recyclerView2);
        LayoutParamExtensionsKt.LJII(0, recyclerView2);
        LayoutParamExtensionsKt.setLayoutGravity((View) aLambdaS91S0201000_46.l0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aLambdaS91S0201000_46.l0, layoutParams);
        SmallWindowHelper.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS91S0201000_46 aLambdaS91S0201000_46, Object obj) {
        SearchMusicAladdinPlayList searchMusicAladdinPlayList;
        SearchBackgroundConfig searchBackgroundConfig;
        List<SearchBackgroundConfig> searchBackgroundConfigs;
        SearchSodaMusicPlayListResponse searchSodaMusicPlayListResponse = (SearchSodaMusicPlayListResponse) obj;
        try {
            try {
                List<SearchMusicAladdinPlayList> listLIZ = searchSodaMusicPlayListResponse.LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    List<SearchMusicAladdinPlayList> listLIZ2 = searchSodaMusicPlayListResponse.LIZ();
                    if (listLIZ2 != null && (searchMusicAladdinPlayList = (SearchMusicAladdinPlayList) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null) {
                        PlayListsViewModel playListsViewModel = (PlayListsViewModel) aLambdaS91S0201000_46.l1;
                        int i = aLambdaS91S0201000_46.i2;
                        Context context = (Context) aLambdaS91S0201000_46.l0;
                        List<SearchMusicAladdinPlayList> value = playListsViewModel.a.getValue();
                        if (value != null) {
                            value.set(i, searchMusicAladdinPlayList);
                        }
                        playListsViewModel.dl1();
                        SearchMusicAladdinPlayList value2 = playListsViewModel.b.getValue();
                        Integer numValueOf = null;
                        if (value2 != null && (searchBackgroundConfigs = value2.getSearchBackgroundConfigs()) != null) {
                            searchBackgroundConfig = (SearchBackgroundConfig) CollectionsKt___CollectionsKt.firstOrNull((List) searchBackgroundConfigs);
                        } else {
                            searchBackgroundConfig = null;
                        }
                        PlayListsViewModel.Yk1(context, searchBackgroundConfig);
                        playListsViewModel.al1("music_player");
                        playListsViewModel.al1("list");
                        int i2 = playListsViewModel.n;
                        List<SearchMusicAladdinPlayList> value3 = playListsViewModel.a.getValue();
                        if (value3 != null) {
                            numValueOf = Integer.valueOf(value3.size());
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        if (i2 == numValueOf.intValue() - 1) {
                            playListsViewModel.f9432m = true;
                        }
                    }
                } else {
                    DuxToast.showText((Context) aLambdaS91S0201000_46.l0, R.string.__res_0x7f117933);
                    List<SearchMusicAladdinPlayList> value4 = ((PlayListsViewModel) aLambdaS91S0201000_46.l1).a.getValue();
                    if (value4 != null) {
                        value4.remove(aLambdaS91S0201000_46.i2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.q.vie1.PlayListsViewModel$switchNextPlayList$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            ((PlayListsViewModel) aLambdaS91S0201000_46.l1).q = false;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ((PlayListsViewModel) aLambdaS91S0201000_46.l1).q = false;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS91S0201000_46 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse r5 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse) r5
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog) r0
            if (r0 == 0) goto Lb
            r0.dismiss()
        Lb:
            int r1 = r5.status_code
            if (r1 == 0) goto L1c
            r0 = 1000057(0xf4279, float:1.401378E-39)
            if (r1 != r0) goto L2b
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r0
            boolean r0 = r0.useMiniLuna
            if (r0 == 0) goto La5
        L1c:
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r1 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r0 = r4.i2
            r1.onCreateResponseSuccess(r5, r0)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            r0 = 1000014(0xf424e, float:1.401318E-39)
            if (r1 != r0) goto L68
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r1 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r1
            boolean r0 = r1.useMiniLuna
            if (r0 == 0) goto La5
            android.content.Context r1 = r1.getContext()
            r0 = 2131844097(0x7f115c01, float:1.9321577E38)
            java.lang.String r0 = X.C1900440zRf.LJFF(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r0
            r0.reShowSoftInput()
            int r3 = r5.status_code
            com.ss.android.ugc.aweme.miniluna.base.ResponseStatus r2 = com.ss.android.ugc.aweme.miniluna.base.ResponseStatus.PROHIBIT
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r0
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r0.pageContext
            com.ss.android.ugc.aweme.miniluna.DspType r0 = com.ss.android.ugc.aweme.miniluna.DspType.MINI
            com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams r4 = X.C2189291AfU.LIZ(r1, r0)
            r0 = 0
            r1 = 0
            r5 = 3
            com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil.LJIILLIIL(r0, r1, r2, r3, r4, r5)
            goto L28
        L68:
            r0 = 1000043(0xf426b, float:1.401359E-39)
            if (r1 != r0) goto La5
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r1 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r1
            boolean r0 = r1.useMiniLuna
            if (r0 == 0) goto La5
            android.content.Context r1 = r1.getContext()
            r0 = 2131844098(0x7f115c02, float:1.932158E38)
            java.lang.String r0 = X.C1900440zRf.LJFF(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r0
            r0.reShowSoftInput()
            int r3 = r5.status_code
            com.ss.android.ugc.aweme.miniluna.base.ResponseStatus r2 = com.ss.android.ugc.aweme.miniluna.base.ResponseStatus.PROHIBIT
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r0
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r0.pageContext
            com.ss.android.ugc.aweme.miniluna.DspType r0 = com.ss.android.ugc.aweme.miniluna.DspType.MINI
            com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams r4 = X.C2189291AfU.LIZ(r1, r0)
            r0 = 0
            r1 = 0
            r5 = 3
            com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil.LJIILLIIL(r0, r1, r2, r3, r4, r5)
            goto L28
        La5:
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r0
            android.content.Context r2 = r0.getContext()
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r1 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r1
            r0 = 2131842872(0x7f115738, float:1.9319093E38)
            java.lang.String r0 = r1.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
            r0.show()
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r0 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r0
            r0.reShowSoftInput()
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r1 = (com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog) r1
            boolean r0 = r1.useMiniLuna
            if (r0 == 0) goto L28
            int r3 = r5.status_code
            com.ss.android.ugc.aweme.miniluna.base.ResponseStatus r2 = com.ss.android.ugc.aweme.miniluna.base.ResponseStatus.FAILED
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r1.pageContext
            com.ss.android.ugc.aweme.miniluna.DspType r0 = com.ss.android.ugc.aweme.miniluna.DspType.MINI
            com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams r4 = X.C2189291AfU.LIZ(r1, r0)
            r0 = 0
            r1 = 0
            r5 = 3
            com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil.LJIILLIIL(r0, r1, r2, r3, r4, r5)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS91S0201000_46.invoke$2(kotlin.jvm.internal.ALambdaS91S0201000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS91S0201000_46 aLambdaS91S0201000_46, Object obj) {
        boolean z;
        ResponseStatus responseStatus;
        MusicPlaylistCreateResponse musicPlaylistCreateResponse;
        Throwable th = (Throwable) obj;
        MusicLoadingDialog musicLoadingDialog = (MusicLoadingDialog) aLambdaS91S0201000_46.l0;
        if (musicLoadingDialog != null) {
            musicLoadingDialog.dismiss();
        }
        C969880bEl createPlaylistMsg = ((MusicPlaylistCreateBottomDialog) aLambdaS91S0201000_46.l1).getCreatePlaylistMsg(th);
        String str = createPlaylistMsg.LIZJ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if ((true ^ z) && str != null) {
            DmtToast.makeNeutralToast(((MusicPlaylistCreateBottomDialog) aLambdaS91S0201000_46.l1).getContext(), str).show();
        }
        ((MusicPlaylistCreateBottomDialog) aLambdaS91S0201000_46.l1).reShowSoftInput();
        if (((MusicPlaylistCreateBottomDialog) aLambdaS91S0201000_46.l1).useMiniLuna) {
            if (createPlaylistMsg.LIZIZ) {
                responseStatus = ResponseStatus.PROHIBIT;
            } else {
                responseStatus = ResponseStatus.FAILED;
            }
            Pair<Integer, BaseResponse> pairLIZJ = C2188271Adq.LIZJ(th);
            int iIntValue = pairLIZJ.getFirst().intValue();
            BaseResponse second = pairLIZJ.getSecond();
            MiniLunaLoggerUtil.LJIILLIIL(null, false, responseStatus, iIntValue, C2189291AfU.LIZ(((MusicPlaylistCreateBottomDialog) aLambdaS91S0201000_46.l1).pageContext, DspType.MINI), 3);
            if (iIntValue == 1000057 && (second instanceof MusicPlaylistCreateResponse) && (musicPlaylistCreateResponse = (MusicPlaylistCreateResponse) second) != null) {
                ((MusicPlaylistCreateBottomDialog) aLambdaS91S0201000_46.l1).onCreateResponseSuccess(musicPlaylistCreateResponse, aLambdaS91S0201000_46.i2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS91S0201000_46 aLambdaS91S0201000_46, Object obj) {
        TransferOpenResponse it = (TransferOpenResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TransferReceiveViewModel) aLambdaS91S0201000_46.l1).cl1().setValue(it);
        LruCache lruCache = (LruCache) ((TransferReceiveViewModel) aLambdaS91S0201000_46.l1).e.getValue();
        String transferOrderNo = it.getTransferOrderNo();
        if (transferOrderNo == null) {
            transferOrderNo = "";
        }
        lruCache.put(transferOrderNo, (C1AX1) aLambdaS91S0201000_46.l0);
        boolean zContains = CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{TransferBusinessCode.SUCCESS.getValue(), TransferBusinessCode.REPEAT_RECEIVE.getValue(), TransferBusinessCode.TRANSFER_RECEIVED.getValue(), TransferBusinessCode.TRANSFER_REFUND.getValue()}), it.getBizCode());
        String bizCode = it.getBizCode();
        TransferReceiveParams transferReceiveParams = ((TransferReceiveViewModel) aLambdaS91S0201000_46.l1).a;
        Intrinsics.checkNotNull(transferReceiveParams);
        C1AXP.LJIIIZ(zContains ? 1 : 0, bizCode, transferReceiveParams, aLambdaS91S0201000_46.i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transferOpen response=");
        sb.append(it);
        C0MRZ.LIZJ("TransferReceiveViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0201000_46(InterfaceC1370120leJ interfaceC1370120leJ, int i, ImageAdjustScene imageAdjustScene, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = interfaceC1370120leJ;
        this.i2 = i;
        this.l1 = imageAdjustScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0201000_46(TransferReceiveViewModel transferReceiveViewModel, C1AX1 c1ax1, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = transferReceiveViewModel;
        this.l0 = c1ax1;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0201000_46(SongListInfo songListInfo, int i, MusicPlaylistDetailViewModel musicPlaylistDetailViewModel, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = songListInfo;
        this.i2 = i;
        this.l1 = musicPlaylistDetailViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0201000_46(RelatedVideoHotspotViewModel relatedVideoHotspotViewModel, RelatedVideoHotspotViewModel relatedVideoHotspotViewModel2, SingleEmitter<Aweme> singleEmitter, int i) {
        super(1);
        this.$t = i;
        this.l1 = relatedVideoHotspotViewModel;
        this.l0 = relatedVideoHotspotViewModel2;
        this.i2 = singleEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0201000_46(View view, RecyclerView recyclerView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = view;
        this.l1 = recyclerView;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0201000_46(MusicLoadingDialog musicLoadingDialog, MusicPlaylistCreateBottomDialog musicPlaylistCreateBottomDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = musicLoadingDialog;
        this.l1 = musicPlaylistCreateBottomDialog;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0201000_46(Context context, PlayListsViewModel playListsViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = context;
        this.l1 = playListsViewModel;
        this.i2 = i;
    }
}
