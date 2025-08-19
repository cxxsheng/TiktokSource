package kotlin.jvm.internal;

import X.AbstractC2194381Anh;
import X.C0IIE;
import X.C18ED;
import X.C18RH;
import X.C1AWC;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.C2188271Adq;
import X.C2188301Adt;
import X.C2188381Ae1;
import X.C2189241AfP;
import X.C2190621Ahd;
import X.C2191341Ain;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194581Ao1;
import X.C2195311ApC;
import X.C2204081B7z;
import X.C594770NEi;
import X.C779860Ubl;
import X.C829490WZc;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import X.InterfaceC828980WXd;
import Y.AConsumerS133S0100000_46;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.adjust.ImageAdjustScene;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PageStyleConfig;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellComponent;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellState;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.custom.CustomPlayerViewModel;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListViewModel;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicPlaylistSortResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.LunaShareCollectDialogManager;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresherV1;
import com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo;
import com.ss.android.ugc.aweme.miniluna.viprefactor.api.CommerceInfoResponse;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeStorageUtils;
import com.ss.android.ugc.incentive_social.goldlike.viewmodel.GoldLikePresenter;
import com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS111S0110000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = mDLunaMainPlayerViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, CustomPlayerViewModel customPlayerViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = customPlayerViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = feedMusicPlaylistDetailFragmentViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, PublishPlayListViewModel publishPlayListViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = publishPlayListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, DetailPagePanelParams detailPagePanelParams, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = detailPagePanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, EditPreviewStickerSceneV2 editPreviewStickerSceneV2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = editPreviewStickerSceneV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, LunaShareCollectDialogManager lunaShareCollectDialogManager, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = lunaShareCollectDialogManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, VipRefresherV1 vipRefresherV1, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = vipRefresherV1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(boolean z, BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = baseMusicCardPlaylistViewModel;
    }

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        if (aLambdaS111S0110000_46.z1) {
            ((VipRefresherV1) aLambdaS111S0110000_46.l0).i = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) throws JSONException {
        CommerceInfoResponse commerceInfoResponse = (CommerceInfoResponse) obj;
        CommerceInfoRepo commerceInfoRepo = (CommerceInfoRepo) aLambdaS111S0110000_46.l0;
        commerceInfoRepo.LJFF = true;
        Intrinsics.checkNotNull(commerceInfoResponse);
        commerceInfoRepo.LIZJ(commerceInfoResponse, aLambdaS111S0110000_46.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        RotateAnimation rotateAnimation = ((GoldLikePresenter) aLambdaS111S0110000_46.l0).c;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        ((GoldLikePresenter) aLambdaS111S0110000_46.l0).U(aLambdaS111S0110000_46.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        PageStyleConfig.Builder style = (PageStyleConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(style, "$this$style");
        if (aLambdaS111S0110000_46.z1) {
            C2204081B7z c2204081B7z = new C2204081B7z(5);
            style.getClass();
            style.LIZ = c2204081B7z;
        }
        ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26((DetailPagePanelParams) aLambdaS111S0110000_46.l0, 141);
        style.getClass();
        style.LJIIIZ = aLambdaS910S0100000_26;
        style.LIZ(AFLambdaS405S0000000_46.get$arr$(136));
        style.LIZIZ(AFLambdaS405S0000000_46.get$arr$(137));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        String str = (String) obj;
        if (aLambdaS111S0110000_46.z1) {
            ((EditPreviewStickerSceneV2) aLambdaS111S0110000_46.l0).a.setFileLocalUriPath(str);
            EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = (EditPreviewStickerSceneV2) aLambdaS111S0110000_46.l0;
            editPreviewStickerSceneV2.R = str;
            editPreviewStickerSceneV2.f10920X = true;
        } else {
            EditPreviewStickerSceneV2 editPreviewStickerSceneV22 = (EditPreviewStickerSceneV2) aLambdaS111S0110000_46.l0;
            editPreviewStickerSceneV22.getClass();
            editPreviewStickerSceneV22.R = str;
            editPreviewStickerSceneV22.f10920X = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        Throwable th = (Throwable) obj;
        if (aLambdaS111S0110000_46.z1) {
            ((BaseMusicCardPlaylistViewModel) aLambdaS111S0110000_46.l0).f.postValue(-1);
        } else {
            ((BaseMusicCardPlaylistViewModel) aLambdaS111S0110000_46.l0).q.postValue(Integer.valueOf(C2188271Adq.LIZ(-1, th)));
            ((BaseMusicCardPlaylistViewModel) aLambdaS111S0110000_46.l0).h.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        Disposable disposableSubscribe;
        Single single = (Single) obj;
        GoldLikePresenter goldLikePresenter = (GoldLikePresenter) aLambdaS111S0110000_46.l0;
        if (single != null) {
            disposableSubscribe = single.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(goldLikePresenter, 798), 128), new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46((GoldLikePresenter) aLambdaS111S0110000_46.l0, aLambdaS111S0110000_46.z1, 18), 128));
        } else {
            disposableSubscribe = null;
        }
        goldLikePresenter.d = disposableSubscribe;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        if (aLambdaS111S0110000_46.z1) {
            ((CustomPlayerViewModel) aLambdaS111S0110000_46.l0).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115737));
        }
        ((CustomPlayerViewModel) aLambdaS111S0110000_46.l0).y = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        int i;
        ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).j.postValue(Boolean.valueOf(aLambdaS111S0110000_46.z1));
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0;
        SongListInfo songListInfo = feedMusicPlaylistDetailFragmentViewModel.l;
        if (songListInfo != null) {
            boolean z = aLambdaS111S0110000_46.z1;
            MutableLiveData<Long> mutableLiveData = feedMusicPlaylistDetailFragmentViewModel.r;
            long collectedCount = songListInfo.getCollectedCount();
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            mutableLiveData.postValue(Long.valueOf(collectedCount + i));
        }
        ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).s.postValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        if (aLambdaS111S0110000_46.z1) {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).h.postValue(1);
        } else {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).g.postValue(Boolean.TRUE);
        }
        ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).i.postValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        if (aLambdaS111S0110000_46.z1) {
            ((PublishPlayListViewModel) aLambdaS111S0110000_46.l0).g.postValue(1);
        } else {
            ((PublishPlayListViewModel) aLambdaS111S0110000_46.l0).i.postValue(Boolean.FALSE);
            ((PublishPlayListViewModel) aLambdaS111S0110000_46.l0).f.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        Triple triplePeekContent;
        String str;
        ImageAdjustState it = (ImageAdjustState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JediTripeEvent<Integer, String, ImageAdjustInfo> editParams = it.getEditParams();
        if (editParams != null && (triplePeekContent = editParams.peekContent()) != null) {
            int iLLLIL = ((ImageAdjustScene) aLambdaS111S0110000_46.l0).i.LLLIL();
            String strLJIIIIZZ = ImageAdjustMobClick.LJIIIIZZ(((ImageAdjustScene) aLambdaS111S0110000_46.l0).f.getAdapterData().get(iLLLIL), iLLLIL);
            if (aLambdaS111S0110000_46.z1) {
                str = "zoom_out";
            } else {
                str = "zoom_in";
            }
            ImageAdjustMobClick.LJIIJ(((ImageAdjustScene) aLambdaS111S0110000_46.l0).LLJJIJIIJIL(), ((Number) triplePeekContent.getFirst()).intValue(), strLJIIIIZZ, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        String str;
        DirectToLunaClickArea it = (DirectToLunaClickArea) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = aLambdaS111S0110000_46.z1;
        String clickArea = it.getValue();
        LunaShareCollectDialogManager lunaShareCollectDialogManager = (LunaShareCollectDialogManager) aLambdaS111S0110000_46.l0;
        MiniLunaEnterData miniLunaEnterData = lunaShareCollectDialogManager.f;
        EnterMiniMethod enterMiniMethod = null;
        if (miniLunaEnterData != null) {
            str = miniLunaEnterData.a;
            enterMiniMethod = miniLunaEnterData.b;
        } else {
            str = null;
        }
        DiversionEntranceParam diversionEntranceParam = lunaShareCollectDialogManager.g;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("previous_page", str);
        eventMapBuilder.appendParam("guest_switch_show_status", C0IIE.LIZ(z));
        eventMapBuilder.appendParam("click_area", clickArea);
        if (enterMiniMethod != null) {
            eventMapBuilder.appendParam("enter_mini_method", enterMiniMethod.getMethod());
        }
        MusicLoggerUtil.LIZLLL(eventMapBuilder);
        MiniLunaLoggerUtil.LIZIZ(eventMapBuilder, diversionEntranceParam);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("upgrade_popup_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaUpgradePopupClick", "(ZLjava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/EnterMiniMethod;Lcom/ss/android/ugc/aweme/external/DiversionEntranceParam;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018 A[PHI: r3
      0x0018: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:7:0x0016, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS111S0110000_46 r7, java.lang.Object r8) {
        /*
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel r1 = (com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.g
            java.lang.String r5 = r1.h
            r2 = -1
            java.lang.String r4 = ""
            if (r0 == 0) goto L15
            java.lang.String r3 = r0.getAid()
            if (r3 != 0) goto L18
        L15:
            r3 = r4
            if (r0 == 0) goto L1f
        L18:
            java.lang.String r0 = r0.getAuthorUid()
            if (r0 == 0) goto L1f
            r4 = r0
        L1f:
            boolean r6 = r1 instanceof X.C2184731AVo
            r1 = 0
            X.C1AWD.LIZ(r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel r0 = (com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel) r0
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Long> r2 = r0.c
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.setValue(r0)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel r0 = (com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel) r0
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.1AVy> r3 = r0.a
            X.1AVx r2 = new X.1AVx
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            boolean r0 = r7.z1
            r2.<init>(r1, r0)
            r3.setValue(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getSendGoldList error, error="
            r1.append(r0)
            java.lang.String r0 = r8.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GoldInteractionBaseViewModel"
            com.ss.android.agilelogger.ALog.e(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS111S0110000_46.invoke$21(kotlin.jvm.internal.ALambdaS111S0110000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).j.postValue(Boolean.valueOf(aLambdaS111S0110000_46.z1));
        ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).n.postValue(-1);
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0;
        SongListInfo songListInfo = feedMusicPlaylistDetailFragmentViewModel.l;
        if (songListInfo != null) {
            feedMusicPlaylistDetailFragmentViewModel.r.postValue(Long.valueOf(songListInfo.getCollectedCount()));
        }
        ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).s.postValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) throws JSONException {
        int size;
        boolean zBooleanValue;
        Throwable th = (Throwable) obj;
        if (aLambdaS111S0110000_46.z1) {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).h.postValue(-1);
        } else {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).i.postValue(Boolean.TRUE);
        }
        C2188301Adt c2188301Adt = C2188301Adt.LIZIZ;
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0;
        String str = feedMusicPlaylistDetailFragmentViewModel.d;
        ArrayList<MusicPlaylistWrapper> value = feedMusicPlaylistDetailFragmentViewModel.f.getValue();
        if (value != null) {
            size = value.size() - 1;
        } else {
            size = 0;
        }
        Boolean value2 = ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS111S0110000_46.l0).k.getValue();
        if (value2 != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c2188301Adt.getClass();
        c2188301Adt.LJII(size, -1, "FeedPlaylistDetailVM", str, zBooleanValue, false, C2188301Adt.LJ(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) throws JSONException {
        int size;
        boolean zBooleanValue;
        Throwable th = (Throwable) obj;
        if (aLambdaS111S0110000_46.z1) {
            ((PublishPlayListViewModel) aLambdaS111S0110000_46.l0).g.setValue(-1);
        } else {
            ((PublishPlayListViewModel) aLambdaS111S0110000_46.l0).f.setValue(Boolean.FALSE);
        }
        C2188301Adt c2188301Adt = C2188301Adt.LIZIZ;
        ArrayList<SongListInfo> value = ((PublishPlayListViewModel) aLambdaS111S0110000_46.l0).e.getValue();
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        Boolean value2 = ((PublishPlayListViewModel) aLambdaS111S0110000_46.l0).j.getValue();
        if (value2 != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c2188301Adt.getClass();
        c2188301Adt.LJFF("PublishPlayListVM", size, zBooleanValue, false, C2188301Adt.LJ(th), -1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        int i;
        if (((MusicPlaylistSortResponse) obj).status_code == 0) {
            ((C2190621Ahd) aLambdaS111S0110000_46.l0).s.postValue(1);
            List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
            MusicPlaylistDetailDataSource.LIZ(((C2190621Ahd) aLambdaS111S0110000_46.l0).c);
            List<? extends C2194581Ao1> list2 = MusicPlaylistSongChangeDispatcher.LIZ;
            MusicPlaylistSongChangeDispatcher.LIZIZ(((C2190621Ahd) aLambdaS111S0110000_46.l0).c);
        } else {
            MutableLiveData<Integer> mutableLiveData = ((C2190621Ahd) aLambdaS111S0110000_46.l0).s;
            if (aLambdaS111S0110000_46.z1) {
                i = -1;
            } else {
                i = 0;
            }
            mutableLiveData.postValue(Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) throws NumberFormatException {
        String strLIZJ;
        Long lValueOf;
        OrderSideBarCellState state = (OrderSideBarCellState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getShowRedDot()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId != null) {
                lValueOf = Long.valueOf(Long.parseLong(curUserId));
            } else {
                lValueOf = null;
            }
            int i = Integer.parseInt(C594770NEi.LIZ());
            if (lValueOf != null) {
                OrderSideBarCellViewModel orderSideBarCellViewModel = ((OrderSideBarCellComponent) aLambdaS111S0110000_46.l0).q;
                if (orderSideBarCellViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("orderSideBarCellViewModel");
                    orderSideBarCellViewModel = null;
                }
                orderSideBarCellViewModel.a.LIZIZ(i, lValueOf.longValue());
            }
        }
        String schema = state.getSchema();
        if (schema != null && schema.length() != 0 && !aLambdaS111S0110000_46.z1) {
            InterfaceC828980WXd<C829490WZc> interfaceC828980WXd = ((OrderSideBarCellComponent) aLambdaS111S0110000_46.l0).p;
            if (interfaceC828980WXd == null) {
                return null;
            }
            interfaceC828980WXd.LJJLIIIJJIZ(null, state.getSchema());
            return Unit.INSTANCE;
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        eCALogService.logINFO("OrderSideBarCellComponent", "schema not fetched yet, use the default schema");
        C829490WZc c829490WZc = ((OrderSideBarCellComponent) aLambdaS111S0110000_46.l0).r;
        if (c829490WZc != null && (strLIZJ = c829490WZc.LIZJ()) != null && strLIZJ.length() > 0) {
            InterfaceC828980WXd<C829490WZc> interfaceC828980WXd2 = ((OrderSideBarCellComponent) aLambdaS111S0110000_46.l0).p;
            if (interfaceC828980WXd2 == null) {
                return null;
            }
            interfaceC828980WXd2.LJJLIIIJJIZ(null, strLIZJ);
            return Unit.INSTANCE;
        }
        eCALogService.logERROR("OrderSideBarCellComponent", "schema is null or empty");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        List<C2194581Ao1> listLIZIZ;
        List<IPlayable> list = (List) obj;
        if (list.isEmpty()) {
            ((MDLunaMainPlayerViewModel) aLambdaS111S0110000_46.l0).f.setValue(Boolean.FALSE);
            ((MDLunaMainPlayerViewModel) aLambdaS111S0110000_46.l0).g.setValue(Boolean.TRUE);
            ((MDLunaMainPlayerViewModel) aLambdaS111S0110000_46.l0).H = true;
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f115fa1);
        } else {
            MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel = (MDLunaMainPlayerViewModel) aLambdaS111S0110000_46.l0;
            mDLunaMainPlayerViewModel.H = false;
            mDLunaMainPlayerViewModel.G = false;
            MutableLiveData<Boolean> mutableLiveData = mDLunaMainPlayerViewModel.f;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.setValue(bool);
            ((MDLunaMainPlayerViewModel) aLambdaS111S0110000_46.l0).g.setValue(bool);
            ((MDLunaMainPlayerViewModel) aLambdaS111S0110000_46.l0).getClass();
            C2189241AfP c2189241AfP = C2189241AfP.LJIIJ;
            if (c2189241AfP != null) {
                MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel2 = (MDLunaMainPlayerViewModel) aLambdaS111S0110000_46.l0;
                boolean z = aLambdaS111S0110000_46.z1;
                C2191341Ain.LIZIZ = SystemClock.uptimeMillis();
                DspPlaylist dspPlaylistLIZ = C2188381Ae1.LIZ(c2189241AfP.LIZ, false);
                if ((dspPlaylistLIZ instanceof LunaDailyMixPlaylist) && dspPlaylistLIZ != null) {
                    Intrinsics.checkNotNull(list);
                    ArrayList arrayList = new ArrayList();
                    for (IPlayable iPlayable : list) {
                        iPlayable.setRequestId(String.valueOf(System.currentTimeMillis()));
                        MiniLunaSceneName.Companion.getClass();
                        iPlayable.setSceneName(MiniLunaSceneName.AWEME_MANUAL.getSceneName());
                        MDLunaDataSource mDLunaDataSourceLIZIZ = C2194531Anw.LIZIZ(iPlayable, ((LunaDailyMixPlaylist) dspPlaylistLIZ).LJIJI, null);
                        if (mDLunaDataSourceLIZIZ != null) {
                            arrayList.add(mDLunaDataSourceLIZIZ);
                        }
                    }
                    List<C2194521Anv> infoList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    Intrinsics.checkNotNullParameter(infoList, "infoList");
                    ArrayList arrayList2 = new ArrayList();
                    CopyOnWriteArrayList<C2194521Anv> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    for (C2194521Anv c2194521Anv : infoList) {
                        C2195311ApC c2195311ApC = CopyrightStatus.Companion;
                        Long dspStatus = c2194521Anv.getDspStatus();
                        c2195311ApC.getClass();
                        CopyrightStatus copyrightStatusLIZ = C2195311ApC.LIZ(dspStatus);
                        if (copyrightStatusLIZ != null && copyrightStatusLIZ.canPlay()) {
                            String str = c2194521Anv.LJFF;
                            if (str != null) {
                                if (dspPlaylistLIZ.LJFF.contains(str)) {
                                    arrayList2.add(c2194521Anv);
                                } else {
                                    dspPlaylistLIZ.LJFF.add(str);
                                    copyOnWriteArrayList.add(c2194521Anv);
                                }
                            }
                            dspPlaylistLIZ.LJIILLIIL(c2194521Anv);
                        } else {
                            arrayList2.add(c2194521Anv);
                        }
                    }
                    infoList.removeAll(arrayList2);
                    dspPlaylistLIZ.LIZIZ.addAll(0, infoList);
                    dspPlaylistLIZ.LIZLLL(copyOnWriteArrayList);
                }
                if (dspPlaylistLIZ != null && (listLIZIZ = dspPlaylistLIZ.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                    AbstractC2194381Anh abstractC2194381AnhAl1 = mDLunaMainPlayerViewModel2.al1();
                    if (abstractC2194381AnhAl1 != null) {
                        AbstractC2194381Anh.LJJIJ(abstractC2194381AnhAl1, dspPlaylistLIZ, new C18RH("FROM_CHANGE_PLAYLIST_AUTO_SET_DATA_SOURCE"), 4);
                    }
                    if (z) {
                        mDLunaMainPlayerViewModel2.ml1((C2194581Ao1) CollectionsKt___CollectionsKt.firstOrNull((List) dspPlaylistLIZ.LIZIZ()));
                    }
                } else {
                    mDLunaMainPlayerViewModel2.el1(true);
                    UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f115fa1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZLLL = C2187151Ac2.LIZLLL(0, (Effect) aLambdaS111S0110000_46.l0, aLambdaS111S0110000_46.z1);
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZLLL, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS111S0110000_46 aLambdaS111S0110000_46, Object obj) {
        Aweme aweme;
        Object liteInfoV2;
        GoldLikeStorageUtils.LIZIZ().storeInt("show_days_without_click", 0);
        GoldLikeStorageUtils.LIZIZ = 0;
        FragmentActivity fragmentActivityActivity = ((GoldLikePresenter) aLambdaS111S0110000_46.l0).getQContext().activity();
        String authorUid = null;
        if ((fragmentActivityActivity instanceof FragmentActivity) && fragmentActivityActivity != null && (aweme = ((GoldLikePresenter) aLambdaS111S0110000_46.l0).f) != null) {
            Intrinsics.checkNotNull(aweme);
            if (!TextUtils.isEmpty(aweme.getAid())) {
                GoldLikePresenter goldLikePresenter = (GoldLikePresenter) aLambdaS111S0110000_46.l0;
                ViewGroup viewGroup = goldLikePresenter.a;
                if (viewGroup != null) {
                    viewGroup.setClickable(false);
                }
                goldLikePresenter.getQuery().find(R.id.m3__res_0x7f0a57ef).visibility(8);
                Object obj2 = "";
                goldLikePresenter.getQuery().find(R.id._2cv_res_0x7f0ab87c).text("");
                ImageView imageView = goldLikePresenter.b;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                goldLikePresenter.c = rotateAnimation;
                rotateAnimation.setDuration(800L);
                rotateAnimation.setFillAfter(true);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                rotateAnimation.setRepeatMode(1);
                rotateAnimation.setRepeatCount(-1);
                ImageView imageView2 = goldLikePresenter.b;
                if (imageView2 != null) {
                    imageView2.startAnimation(goldLikePresenter.c);
                }
                IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
                if (iGoldLikeInteractionLIZ != null) {
                    GoldLikePresenter goldLikePresenter2 = (GoldLikePresenter) aLambdaS111S0110000_46.l0;
                    iGoldLikeInteractionLIZ.sendGoldLike(goldLikePresenter2.f, "bottom_left", 1, new ALambdaS111S0110000_46(goldLikePresenter2, aLambdaS111S0110000_46.z1, 19), new ALambdaS156S0110000_46((GoldLikePresenter) aLambdaS111S0110000_46.l0, aLambdaS111S0110000_46.z1, 4));
                }
                Aweme aweme2 = ((GoldLikePresenter) aLambdaS111S0110000_46.l0).f;
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                }
                C1AWC.LIZIZ(authorUid, ((GoldLikePresenter) aLambdaS111S0110000_46.l0).f, "bottom_left");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send gold Like: aid:");
                Aweme aweme3 = ((GoldLikePresenter) aLambdaS111S0110000_46.l0).f;
                Intrinsics.checkNotNull(aweme3);
                String aid = aweme3.getAid();
                if (aid == null) {
                    aid = "";
                }
                sb.append(aid);
                sb.append(" sendGold, liteInfo:");
                Aweme aweme4 = ((GoldLikePresenter) aLambdaS111S0110000_46.l0).f;
                if (aweme4 != null && (liteInfoV2 = aweme4.getLiteInfoV2()) != null) {
                    obj2 = liteInfoV2;
                }
                sb.append(obj2);
                C779860Ubl.LIZJ("GoldLikePresenter", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(OrderSideBarCellComponent orderSideBarCellComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = orderSideBarCellComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(ImageAdjustScene imageAdjustScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = imageAdjustScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedMusicPlaylistDetailFragmentViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(CommerceInfoRepo commerceInfoRepo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = commerceInfoRepo;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(GoldLikePresenter goldLikePresenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = goldLikePresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(Effect effect, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(GoldInteractionBaseViewModel goldInteractionBaseViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = goldInteractionBaseViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0110000_46(C2190621Ahd c2190621Ahd, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2190621Ahd;
        this.z1 = z;
    }
}
