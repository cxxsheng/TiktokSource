package kotlin.jvm.internal;

import X.C06RF;
import X.C0GU1;
import X.C1091570eP2;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1319820kLB;
import X.C1320070kLa;
import X.C1335610kke;
import X.C1335990klG;
import X.C1336000klH;
import X.C1336870kmg;
import X.C1337820koD;
import X.C1337920koN;
import X.C1337940koP;
import X.C1338050koa;
import X.C1338160kol;
import X.C1338890kpw;
import X.C1339020kq9;
import X.C1343360kx9;
import X.C1343570kxU;
import X.C1346300l1t;
import X.C1346310l1u;
import X.C1349160l6V;
import X.C1349230l6c;
import X.C19253910Ec;
import X.C19315810an;
import X.C559490LqC;
import X.InterfaceC542830LAo;
import Y.ACListenerS18S0400000_28;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import bolts.Continuation;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.share.BookShareToDailyDialog;
import com.bytedance.ies.ugc.aweme.book.book.share.ShareTemplateView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.minigame.merge.miniapp.game.follow.FollowConfirmationDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig;
import com.ss.android.ugc.aweme.choosepopup.ChoosePopupCapcutPanelFragment;
import com.ss.android.ugc.aweme.choosepopup.ChoosePopupListPanelFragment;
import com.ss.android.ugc.aweme.choosepopup.EventConfig;
import com.ss.android.ugc.aweme.choosepopup.ItemConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailScrollListPresenter;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDecorateTagStruct;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.v2.MusicDetailFragment;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder;
import com.ss.android.ugc.aweme.playlet.center.vm.PlayletCenterViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.IIMService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.sharebutton.AddToCollectBtnBottomView;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.flashmob.FlashMobTypeExtraData;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper;
import com.ss.android.ugc.aweme.tools.external.router.interceptor.ComposerInterceptor;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.tool.TrendsDetailDownloadHelper;
import com.ss.android.ugc.aweme.trends.ui.TrendsDetailFragment;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS251S0300000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(C1335990klG c1335990klG, ChoosePopupListPanelFragment choosePopupListPanelFragment, C1336000klH c1336000klH, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1335990klG;
        this.l2 = choosePopupListPanelFragment;
        this.l0 = c1336000klH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(C1339020kq9 c1339020kq9, Aweme aweme, EventMapBuilder eventMapBuilder, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1339020kq9;
        this.l0 = aweme;
        this.l2 = eventMapBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(C1346300l1t c1346300l1t, RouteIntent routeIntent, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1346300l1t;
        this.l1 = routeIntent;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(C1346310l1u c1346310l1u, RouteIntent routeIntent, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1346310l1u;
        this.l1 = routeIntent;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(Activity activity, Aweme aweme, RecordConfig.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.l2 = aweme;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(DuxImageView duxImageView, LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView, Music music, int i) {
        super(1);
        this.$t = i;
        this.l1 = duxImageView;
        this.l2 = lunaMusicDetailHeadMainMusicView;
        this.l0 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(BookShareToDailyDialog bookShareToDailyDialog, FragmentActivity fragmentActivity, C1349160l6V c1349160l6V, int i) {
        super(1);
        this.$t = i;
        this.l2 = bookShareToDailyDialog;
        this.l1 = fragmentActivity;
        this.l0 = c1349160l6V;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(ItemConfig itemConfig, ChoosePopupCapcutPanelFragment choosePopupCapcutPanelFragment, CapcutPanelConfig capcutPanelConfig, int i) {
        super(1);
        this.$t = i;
        this.l1 = itemConfig;
        this.l2 = choosePopupCapcutPanelFragment;
        this.l0 = capcutPanelConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(FlashMobDetailBottomSheet flashMobDetailBottomSheet, FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.l0 = flashMobDetailBottomSheet;
        this.l2 = flashMobDetailDefaultPresenter;
        this.l1 = interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter, InteractStickerStruct interactStickerStruct, FlashMobDetailCommonData flashMobDetailCommonData, int i) {
        super(1);
        this.$t = i;
        this.l2 = flashMobDetailDefaultPresenter;
        this.l1 = interactStickerStruct;
        this.l0 = flashMobDetailCommonData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(FlashMobDetailCommonData flashMobDetailCommonData, Aweme aweme, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = flashMobDetailCommonData;
        this.l0 = aweme;
        this.l2 = interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(FlashMobDetailCommonData flashMobDetailCommonData, AbsFlashMobDetailBottomSheet absFlashMobDetailBottomSheet, FlashMobInteractStickerViewNew flashMobInteractStickerViewNew, int i) {
        super(1);
        this.$t = i;
        this.l0 = flashMobDetailCommonData;
        this.l1 = absFlashMobDetailBottomSheet;
        this.l2 = flashMobInteractStickerViewNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(MusicDetailBottomController musicDetailBottomController, MusicModel musicModel, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l2 = musicDetailBottomController;
        this.l1 = musicModel;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(MusicDetailFragment musicDetailFragment, Ref.BooleanRef booleanRef, C1337820koD c1337820koD, int i) {
        super(1);
        this.$t = i;
        this.l2 = musicDetailFragment;
        this.l1 = booleanRef;
        this.l0 = c1337820koD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(MusicDetailInterestViewHolder musicDetailInterestViewHolder, MusicDetailFragmentData musicDetailFragmentData, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.l2 = musicDetailInterestViewHolder;
        this.l1 = musicDetailFragmentData;
        this.l0 = interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(FlashMobTypeExtraData flashMobTypeExtraData, FlashMobDetailBottomSheet flashMobDetailBottomSheet, LinearLayout linearLayout, int i) {
        super(1);
        this.$t = i;
        this.l0 = flashMobTypeExtraData;
        this.l2 = flashMobDetailBottomSheet;
        this.l1 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS251S0300000_28(StickerPropDetailFragment stickerPropDetailFragment, StickerPropDetailFragment stickerPropDetailFragment2, TaskCompletionSource<C0GU1> taskCompletionSource, Continuation<C0GU1, Void> continuation) {
        super(1);
        this.$t = continuation;
        this.l2 = stickerPropDetailFragment;
        this.l1 = stickerPropDetailFragment2;
        this.l0 = taskCompletionSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS251S0300000_28(HalfStickerPropDetailFragment halfStickerPropDetailFragment, HalfStickerPropDetailFragment halfStickerPropDetailFragment2, TaskCompletionSource<C0GU1> taskCompletionSource, Continuation<C0GU1, Void> continuation) {
        super(1);
        this.$t = continuation;
        this.l2 = halfStickerPropDetailFragment;
        this.l1 = halfStickerPropDetailFragment2;
        this.l0 = taskCompletionSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(ComposerInterceptor composerInterceptor, RouteIntent routeIntent, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = composerInterceptor;
        this.l1 = routeIntent;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(TrendsDetailViewModel trendsDetailViewModel, C1338890kpw c1338890kpw, TrendsDetailActivityPageData trendsDetailActivityPageData, int i) {
        super(1);
        this.$t = i;
        this.l2 = trendsDetailViewModel;
        this.l1 = c1338890kpw;
        this.l0 = trendsDetailActivityPageData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS251S0300000_28(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, MediatorLiveData<Pair<String, String>> mediatorLiveData, Ref.ObjectRef<String> objectRef3) {
        super(1);
        this.$t = objectRef3;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = mediatorLiveData;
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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:423:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0876  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$29(kotlin.jvm.internal.ALambdaS251S0300000_28 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 2207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS251S0300000_28.invoke$29(kotlin.jvm.internal.ALambdaS251S0300000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final MusicDetailBottomController musicDetailBottomController = (MusicDetailBottomController) aLambdaS251S0300000_28.l2;
        final MusicModel musicModel = (MusicModel) aLambdaS251S0300000_28.l1;
        final Bundle bundle = (Bundle) aLambdaS251S0300000_28.l0;
        execute.asyncService("MusicDetail", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController$goToMusicStareCompose$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IStoryService iStoryServiceStoryService = service.uiService().storyService();
                MusicDetailBottomController musicDetailBottomController2 = musicDetailBottomController;
                iStoryServiceStoryService.startMusicStareCompose(musicDetailBottomController2.LIZ, musicModel, "music_detail_page", bundle, false, new ALambdaS912S0100000_28(musicDetailBottomController2, 262));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MusicDetailInterestViewHolder.j2((MusicDetailInterestViewHolder) aLambdaS251S0300000_28.l2, (InteractStickerStruct) aLambdaS251S0300000_28.l0, (MusicDetailFragmentData) aLambdaS251S0300000_28.l1, iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return Boolean.valueOf(((C1346310l1u) aLambdaS251S0300000_28.l2).LIZ((RouteIntent) aLambdaS251S0300000_28.l1, (Context) aLambdaS251S0300000_28.l0, execute));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS251S0300000_28.l1;
        final Aweme aweme = (Aweme) aLambdaS251S0300000_28.l2;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS251S0300000_28.l0;
        execute.asyncService(activity, "upload_anchor", new IExternalService.ServiceLoadCallback() { // from class: X.0krK
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                if (aweme.getMusic() == null) {
                    service.uiService().recordService().startRecord(activity, builder.build());
                    return;
                }
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Activity activity2 = activity;
                RecordConfig recordConfigBuild = builder.build();
                Music music = aweme.getMusic();
                Intrinsics.checkNotNull(music);
                MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
                Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
                iRecordServiceRecordService.startRecord(activity2, recordConfigBuild, musicModelConvertToMusicModel, false);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return Boolean.valueOf(((ComposerInterceptor) aLambdaS251S0300000_28.l2).LIZ((RouteIntent) aLambdaS251S0300000_28.l1, (Context) aLambdaS251S0300000_28.l0, execute));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return Boolean.valueOf(((C1346300l1t) aLambdaS251S0300000_28.l2).LIZ((RouteIntent) aLambdaS251S0300000_28.l1, (Context) aLambdaS251S0300000_28.l0, execute));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Activity ownerActivity = ((FollowConfirmationDialog) aLambdaS251S0300000_28.l2).getOwnerActivity();
        if (ownerActivity == null || !ownerActivity.isFinishing()) {
            final FollowConfirmationDialog followConfirmationDialog = (FollowConfirmationDialog) aLambdaS251S0300000_28.l2;
            final AwemeFollowServiceImpl awemeFollowServiceImpl = (AwemeFollowServiceImpl) aLambdaS251S0300000_28.l0;
            final TextView textView = (TextView) aLambdaS251S0300000_28.l1;
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.1BtQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FollowConfirmationDialog followConfirmationDialog2 = followConfirmationDialog;
                    followConfirmationDialog2.clickFollowing = false;
                    ProgressBar progressBar = followConfirmationDialog2.processBar;
                    if (progressBar != null) {
                        progressBar.setVisibility(8);
                    }
                    followConfirmationDialog.setHasFollowed(Boolean.valueOf(zBooleanValue));
                    followConfirmationDialog.changeFollowStatus();
                    C482310Ip0.LJIIJ(awemeFollowServiceImpl.getAppContext(), Boolean.valueOf(zBooleanValue));
                    if (zBooleanValue) {
                        followConfirmationDialog.getFollowService().showToastDialog(followConfirmationDialog.getOwnerActivity(), textView.getContext().getString(R.string.__res_0x7f115882), FollowConfirmationDialog.SHOW_TIME);
                        followConfirmationDialog.dismiss();
                    } else {
                        followConfirmationDialog.getFollowService().showToastDialog(followConfirmationDialog.getOwnerActivity(), textView.getContext().getString(R.string.__res_0x7f1157f6), FollowConfirmationDialog.SHOW_TIME);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        Bundle bundle = (Bundle) aLambdaS251S0300000_28.l0;
        ((MusicDetailBottomController) aLambdaS251S0300000_28.l2).getClass();
        bundle.putSerializable("extra_share_context", MusicDetailBottomController.LJI((String) obj));
        ((MusicDetailBottomController) aLambdaS251S0300000_28.l2).LJII((MusicModel) aLambdaS251S0300000_28.l1, (Bundle) aLambdaS251S0300000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        Function0 proxy = (Function0) obj;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        AddToCollectBtnBottomView addToCollectBtnBottomView = (AddToCollectBtnBottomView) aLambdaS251S0300000_28.l2;
        DmtButton dmtButton = addToCollectBtnBottomView.s;
        if (dmtButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS18S0400000_28(addToCollectBtnBottomView, (Aweme) aLambdaS251S0300000_28.l0, proxy, (VideoItemParams) aLambdaS251S0300000_28.l1, 6));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVEffectService iAVEffectServiceEffectService = execute.abilityService().effectService();
        Context applicationContext = ((StickerPropDetailFragment) aLambdaS251S0300000_28.l2).requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS251S0300000_28.l2;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS251S0300000_28.l1;
        final Continuation continuation = (Continuation) aLambdaS251S0300000_28.l0;
        iAVEffectServiceEffectService.buildEffectPlatform(applicationContext, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0kyJ
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
            public final void finish(C0GU1 c0gu1) {
                C0GU1 c0gu12 = c0gu1;
                stickerPropDetailFragment.u1 = c0gu12;
                taskCompletionSource.trySetResult(c0gu12);
                taskCompletionSource.getTask().continueWith(continuation);
            }
        }, AFLambdaS386S0000000_28.get$arr$(146));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVEffectService iAVEffectServiceEffectService = execute.abilityService().effectService();
        Context applicationContext = ((HalfStickerPropDetailFragment) aLambdaS251S0300000_28.l2).requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS251S0300000_28.l2;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS251S0300000_28.l1;
        final Continuation continuation = (Continuation) aLambdaS251S0300000_28.l0;
        iAVEffectServiceEffectService.buildEffectPlatform(applicationContext, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0kyK
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
            public final void finish(C0GU1 c0gu1) {
                C0GU1 c0gu12 = c0gu1;
                halfStickerPropDetailFragment.mEffectPlatform = c0gu12;
                taskCompletionSource.trySetResult(c0gu12);
                taskCompletionSource.getTask().continueWith(continuation);
            }
        }, AFLambdaS386S0000000_28.get$arr$(149));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS251S0300000_28 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam r4 = (com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam) r4
            java.lang.Object r1 = r3.l1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            if (r4 == 0) goto Le
            java.lang.String r0 = r4.getKeyword()
            if (r0 != 0) goto L10
        Le:
            java.lang.String r0 = ""
        L10:
            r1.element = r0
            java.lang.Object r2 = r3.l2
            androidx.lifecycle.MediatorLiveData r2 = (androidx.lifecycle.MediatorLiveData) r2
            java.lang.Object r0 = r3.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r1 = r0.element
            java.lang.Object r0 = r3.l1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS251S0300000_28.invoke$24(kotlin.jvm.internal.ALambdaS251S0300000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EventConfig clickEvent = ((ItemConfig) aLambdaS251S0300000_28.l1).getClickEvent();
        if (clickEvent != null) {
            clickEvent.mob$follow_shot_impl_release();
        }
        FragmentActivity activity = ((ChoosePopupCapcutPanelFragment) aLambdaS251S0300000_28.l2).getActivity();
        if (activity != null) {
            ((ChoosePopupCapcutPanelFragment) aLambdaS251S0300000_28.l2).jumpItem(activity, (CapcutPanelConfig) aLambdaS251S0300000_28.l0, (ItemConfig) aLambdaS251S0300000_28.l1);
        }
        ((ChoosePopupCapcutPanelFragment) aLambdaS251S0300000_28.l2).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EventConfig eventConfigLIZ = ((C1335990klG) aLambdaS251S0300000_28.l1).LIZ();
        if (eventConfigLIZ != null) {
            eventConfigLIZ.mob$follow_shot_impl_release();
        }
        ChoosePopupListPanelFragment choosePopupListPanelFragment = (ChoosePopupListPanelFragment) aLambdaS251S0300000_28.l2;
        FragmentActivity fragmentActivityRequireActivity = choosePopupListPanelFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        choosePopupListPanelFragment.jumpItem(fragmentActivityRequireActivity, (C1336000klH) aLambdaS251S0300000_28.l0, (C1335990klG) aLambdaS251S0300000_28.l1);
        ((ChoosePopupListPanelFragment) aLambdaS251S0300000_28.l2).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter = (FlashMobDetailDefaultPresenter) aLambdaS251S0300000_28.l2;
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS251S0300000_28.l1;
        FlashMobDetailCommonData flashMobDetailCommonData = (FlashMobDetailCommonData) aLambdaS251S0300000_28.l0;
        flashMobDetailDefaultPresenter.getClass();
        FlashMobDetailDefaultPresenter.LIZ(interactStickerStruct, flashMobDetailCommonData);
        C559490LqC.LIZIZ(10L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        FlashMobDetailCommonData commonMobData;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FlashMobDetailBottomSheet flashMobDetailBottomSheet = (FlashMobDetailBottomSheet) aLambdaS251S0300000_28.l0;
        if (flashMobDetailBottomSheet != null && (commonMobData = flashMobDetailBottomSheet.getCommonMobData()) != null) {
            FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter = (FlashMobDetailDefaultPresenter) aLambdaS251S0300000_28.l2;
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS251S0300000_28.l1;
            flashMobDetailDefaultPresenter.getClass();
            FlashMobDetailDefaultPresenter.LIZ(interactStickerStruct, commonMobData);
        }
        C559490LqC.LIZIZ(10L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) obj;
        C1320070kLa c1320070kLa = ((C1319820kLB) aLambdaS251S0300000_28.l0).g;
        HotSpotDetailScrollListPresenter hotSpotDetailScrollListPresenter = (HotSpotDetailScrollListPresenter) aLambdaS251S0300000_28.l2;
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        HotSpotMainViewModel hotSpotMainViewModel = (HotSpotMainViewModel) aLambdaS251S0300000_28.l1;
        hotSpotDetailScrollListPresenter.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(hotSpotDetailScrollListPresenter.V((HotSearchItem) it.next(), hotSpotMainViewModel));
        }
        c1320070kLa.getClass();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(c1320070kLa.ll1(arrayList));
        c1320070kLa.a = arrayList2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNull(t2);
        Intrinsics.checkNotNullParameter(t2, "t");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("issue_name", "anchor_info_issue");
        eventMapBuilderNewBuilder.appendParam("issue_message", t2.getMessage());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_anchor_issue", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "logAnchorInfoIssue", "(Ljava/lang/Throwable;)V", ProfileManager.VERSION);
        Bundle bundle = (Bundle) aLambdaS251S0300000_28.l0;
        ((MusicDetailBottomController) aLambdaS251S0300000_28.l2).getClass();
        bundle.putSerializable("extra_share_context", MusicDetailBottomController.LJI(null));
        ((MusicDetailBottomController) aLambdaS251S0300000_28.l2).LJII((MusicModel) aLambdaS251S0300000_28.l1, (Bundle) aLambdaS251S0300000_28.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        Aweme aweme = (Aweme) obj;
        PlayletCenterViewModel playletCenterViewModel = (PlayletCenterViewModel) aLambdaS251S0300000_28.l2;
        playletCenterViewModel.getClass();
        playletCenterViewModel.F = "";
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(((PlayletCenterViewModel) aLambdaS251S0300000_28.l2).E);
        String str = (String) ((Pair) ((Ref.ObjectRef) aLambdaS251S0300000_28.l0).element).getSecond();
        if (str == null) {
            str = "";
        }
        c1297660jlRLIZIZ.getClass();
        if (Intrinsics.areEqual(c1297660jlRLIZIZ.LJIJI, "")) {
            c1297660jlRLIZIZ.LJIJI = str;
        }
        C1297660jlR c1297660jlRLIZIZ2 = C1297240jkl.LIZIZ(((PlayletCenterViewModel) aLambdaS251S0300000_28.l2).E);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ2.LJIIIIZZ == 0) {
            c1297660jlRLIZIZ2.LJIIIIZZ = jCurrentTimeMillis;
        }
        PlayletCenterViewModel playletCenterViewModel2 = (PlayletCenterViewModel) aLambdaS251S0300000_28.l2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(aweme);
        playletCenterViewModel2.Dl1(arrayList, true, false);
        ((PlayletCenterViewModel) aLambdaS251S0300000_28.l2).rl1((HashMap) aLambdaS251S0300000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        String activityFeedJson;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZ = ((FlashMobTypeExtraData) aLambdaS251S0300000_28.l0).LIZ();
        IExternalService.Companion companion = IExternalService.Companion;
        IIMService iIMServiceImService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).imService();
        String strLIZ2 = ((FlashMobTypeExtraData) aLambdaS251S0300000_28.l0).LIZ();
        FlashMobDetailCommonData commonMobData = ((FlashMobDetailBottomSheet) aLambdaS251S0300000_28.l2).getCommonMobData();
        if (commonMobData != null) {
            activityFeedJson = commonMobData.getActivityFeedJson();
        } else {
            activityFeedJson = null;
        }
        String strAppendUrlParamForMomentMemory = iIMServiceImService.appendUrlParamForMomentMemory(strLIZ2, activityFeedJson, "flash_mob_page_memory");
        if (strAppendUrlParamForMomentMemory != null) {
            strLIZ = strAppendUrlParamForMomentMemory;
        }
        SmartRouter.buildRoute(((LinearLayout) aLambdaS251S0300000_28.l1).getContext(), strLIZ).open();
        companion.asyncSpi(null).execute(new ALambdaS501S0200000_28((FlashMobDetailBottomSheet) aLambdaS251S0300000_28.l2, (FlashMobTypeExtraData) aLambdaS251S0300000_28.l0, 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!bitmap.isRecycled() && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
            ((DuxImageView) aLambdaS251S0300000_28.l1).setImageBitmap(bitmap);
            DuxImageView duxImageView = (DuxImageView) aLambdaS251S0300000_28.l1;
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) (((layoutParams.height * 1.0f) / bitmap.getHeight()) * bitmap.getWidth());
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
            int clipTagType = 0;
            ((DuxImageView) aLambdaS251S0300000_28.l1).setVisibility(0);
            C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).c;
            if (c06rf != null) {
                MusicDecorateTagStruct musicDecorateTagStruct = ((Music) aLambdaS251S0300000_28.l0).musicDecorateTag;
                if (musicDecorateTagStruct != null) {
                    clipTagType = musicDecorateTagStruct.getClipTagType();
                }
                String mid = ((Music) aLambdaS251S0300000_28.l0).getMid();
                if (mid == null) {
                    mid = "";
                }
                c06rf.LJFF(clipTagType, mid);
            }
            Lazy lazy = MusicMultiCardStyle.LIZ;
            if (MusicMultiCardStyle.LIZLLL(((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).b) || C1336870kmg.LIZIZ(((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).b)) {
                LinearLayout linearLayout = ((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).f11414t;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                DuxTextView duxTextView = ((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).p;
                if (duxTextView != null) {
                    duxTextView.setVisibility(8);
                }
                View view = ((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).q;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = ((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).r;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = ((LunaMusicDetailHeadMainMusicView) aLambdaS251S0300000_28.l2).u;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        String str;
        String str2;
        String speakId;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        FlashMobInfoStruct flashMobInfoStruct3;
        FlashMobInfoStruct flashMobInfoStruct4;
        FlashMobInfoStruct flashMobInfoStruct5;
        FlashMobInfoStruct flashMobInfoStruct6;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(((FlashMobDetailCommonData) aLambdaS251S0300000_28.l0).getConfigRightButtonSchema())) {
            SmartRouter.buildRoute(((AbsFlashMobDetailBottomSheet) aLambdaS251S0300000_28.l1).getContext(), C1338160kol.LIZIZ.LIZIZ((FlashMobDetailCommonData) aLambdaS251S0300000_28.l0)).open();
        } else {
            FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = (FlashMobInteractStickerViewNew) aLambdaS251S0300000_28.l2;
            flashMobInteractStickerViewNew.getClass();
            StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
            stickerVideoConfig.setFlashMobStickerStruct(flashMobInteractStickerViewNew.getData());
            InteractStickerStruct flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
            if (flashMobStickerStruct != null && (flashMobInfoStruct6 = flashMobStickerStruct.flashMobInfo) != null) {
                flashMobInfoStruct6.isJoinMode = true;
            }
            Boolean isUseMusic = null;
            FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
            flashMobExtraData.setMode(1);
            InteractStickerStruct data = flashMobInteractStickerViewNew.getData();
            Integer numValueOf = null;
            if (data != null && (flashMobInfoStruct5 = data.flashMobInfo) != null) {
                str = flashMobInfoStruct5.id;
            } else {
                str = null;
            }
            flashMobExtraData.setFlashMobId(str);
            InteractStickerStruct data2 = flashMobInteractStickerViewNew.getData();
            if (data2 != null && (flashMobInfoStruct4 = data2.flashMobInfo) != null) {
                str2 = flashMobInfoStruct4.text;
            } else {
                str2 = null;
            }
            flashMobExtraData.setFlashMobTitle(str2);
            InteractStickerStruct data3 = flashMobInteractStickerViewNew.getData();
            if (data3 != null && (flashMobInfoStruct3 = data3.flashMobInfo) != null) {
                speakId = flashMobInfoStruct3.getSpeakId();
            } else {
                speakId = null;
            }
            flashMobExtraData.setFlashMobSpeakId(speakId);
            InteractStickerStruct data4 = flashMobInteractStickerViewNew.getData();
            if (data4 != null && (flashMobInfoStruct2 = data4.flashMobInfo) != null) {
                isUseMusic = flashMobInfoStruct2.getIsUseMusic();
            }
            flashMobExtraData.setUseMusic(isUseMusic);
            InteractStickerStruct data5 = flashMobInteractStickerViewNew.getData();
            if (data5 != null && (flashMobInfoStruct = data5.flashMobInfo) != null) {
                numValueOf = Integer.valueOf(flashMobInfoStruct.type);
            }
            flashMobExtraData.setType(numValueOf);
            stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
            flashMobInteractStickerViewNew.h2("flash_mob_page", stickerVideoConfig, false);
            C559490LqC.LIZIZ(10L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        RecordPresetResource recordPresetResourceCopy;
        MainShootBizData reBuildMainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(reBuildMainShoot, "$this$reBuildMainShoot");
        C1343360kx9 c1343360kx9 = (C1343360kx9) ((C1343570kxU) aLambdaS251S0300000_28.l2).LIZIZ;
        c1343360kx9.getClass();
        reBuildMainShoot.setEffectDownloadDuration(Long.valueOf(System.currentTimeMillis() - c1343360kx9.LJJIIZI));
        reBuildMainShoot.setStickerMusic(((C1343360kx9) ((C1343570kxU) aLambdaS251S0300000_28.l2).LIZIZ).LJIIIIZZ);
        reBuildMainShoot.setFirstSticker((Effect) aLambdaS251S0300000_28.l0);
        reBuildMainShoot.setStickers(((C1343360kx9) ((C1343570kxU) aLambdaS251S0300000_28.l2).LIZIZ).LIZJ);
        InterfaceC542830LAo interfaceC542830LAo = ((C1343570kxU) aLambdaS251S0300000_28.l2).LIZIZ;
        if (((C1343360kx9) interfaceC542830LAo).LJIIIIZZ != null) {
            Music music = ((C1343360kx9) interfaceC542830LAo).LJIIIIZZ;
            Intrinsics.checkNotNull(music);
            MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
            IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class);
            if (iMusicService != null && iMusicService.LIZ(musicModelConvertToMusicModel, ((C1343570kxU) aLambdaS251S0300000_28.l2).LIZ, false)) {
                StringBuilder sb = StringBuilderCache.get();
                Music music2 = ((C1343360kx9) ((C1343570kxU) aLambdaS251S0300000_28.l2).LIZIZ).LJIIIIZZ;
                Intrinsics.checkNotNull(music2);
                sb.append(music2.getId());
                sb.append("");
                reBuildMainShoot.setAutoUseMusic(StringBuilderCache.release(sb));
                RecordPresetResource recordPresetResource = (RecordPresetResource) aLambdaS251S0300000_28.l1;
                if (recordPresetResource != null) {
                    recordPresetResourceCopy = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, reBuildMainShoot.getAutoUseMusic(), musicModelConvertToMusicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                } else {
                    recordPresetResourceCopy = null;
                }
                reBuildMainShoot.setRecordPresetResource(recordPresetResourceCopy);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        IAVPerformance iAVPerformanceProvideAVPerformance;
        TrendsInfo trendsInfo;
        TrendsDetail trendsDetail = (TrendsDetail) obj;
        TrendsDetailViewModel trendsDetailViewModel = (TrendsDetailViewModel) aLambdaS251S0300000_28.l2;
        C1338890kpw c1338890kpw = (C1338890kpw) aLambdaS251S0300000_28.l1;
        trendsDetailViewModel.getClass();
        if (trendsDetail != null) {
            C1335610kke.LIZIZ.LIZ(new ALambdaS501S0200000_28(c1338890kpw, trendsDetail, 105));
        }
        TrendsDetailViewModel trendsDetailViewModel2 = (TrendsDetailViewModel) aLambdaS251S0300000_28.l2;
        Intrinsics.checkNotNull(trendsDetail);
        TrendsDetailActivityPageData trendsDetailActivityPageData = (TrendsDetailActivityPageData) aLambdaS251S0300000_28.l0;
        trendsDetailViewModel2.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - trendsDetailViewModel2.e;
        if (trendsDetailActivityPageData != null) {
            List<TrendsInfo> trendsInfos = trendsDetail.getTrendsInfos();
            if (trendsInfos != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos)) != null) {
                TrendsInfo trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo();
                if (trendsInfo2 != null) {
                    if (trendsInfo.ugId == 0) {
                        trendsInfo.ugId = trendsInfo2.ugId;
                    }
                    if (trendsInfo.majorUgId == 0) {
                        trendsInfo.majorUgId = trendsInfo2.majorUgId;
                    }
                    if (trendsInfo.minorUgId == 0) {
                        trendsInfo.minorUgId = trendsInfo2.minorUgId;
                    }
                }
            } else {
                trendsInfo = null;
            }
            trendsDetailActivityPageData.setTrendsInfo(trendsInfo);
        }
        trendsDetailViewModel2.al1(trendsDetailActivityPageData, new ALambdaS37S0200100_28(trendsDetail, jElapsedRealtime, trendsDetailActivityPageData, 8));
        TrendsDetailMobUtils.LJIIJJI(trendsDetailActivityPageData, jElapsedRealtime, 0);
        IAVMonitorService iAVMonitorService = (IAVMonitorService) trendsDetailViewModel2.d.getValue();
        if (iAVMonitorService != null && (iAVPerformanceProvideAVPerformance = iAVMonitorService.provideAVPerformance()) != null) {
            iAVPerformanceProvideAVPerformance.step("trends_detail_page", "trends_detail_success");
        }
        trendsDetailViewModel2.b.setValue(trendsDetail);
        C1337940koP c1337940koP = C1337940koP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TrendsDetailViewModel.kt doOnSuccess], _data.value=");
        sb.append(trendsDetailViewModel2.b.getValue());
        ToolsLogUtil.d(c1337940koP, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        int iIntValue;
        Object objValueOf;
        Object objValueOf2;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct2;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct3;
        Integer num;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("is_meme_flash", Intrinsics.areEqual(((FlashMobDetailCommonData) aLambdaS251S0300000_28.l1).isMemeFlash(), Boolean.TRUE) ? 1 : 0);
        it.appendParam("enter_method", ((FlashMobDetailCommonData) aLambdaS251S0300000_28.l1).getEnterMethod());
        Aweme aweme = (Aweme) aLambdaS251S0300000_28.l0;
        int i = 0;
        if (aweme != null && (num = aweme.isMultiContent) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        it.appendParam("is_multi_content", iIntValue);
        FlashMobInfoStruct flashMobInfoStruct = ((InteractStickerStruct) aLambdaS251S0300000_28.l2).flashMobInfo;
        if (flashMobInfoStruct != null) {
            i = flashMobInfoStruct.type;
        }
        it.appendParam("flash_mob_type", i);
        Aweme aweme2 = (Aweme) aLambdaS251S0300000_28.l0;
        Object objValueOf3 = null;
        if (aweme2 != null && (unifiedMusicGroupStruct3 = aweme2.unifiedMusicGroup) != null) {
            objValueOf = Long.valueOf(unifiedMusicGroupStruct3.ugId);
        } else {
            objValueOf = null;
        }
        it.appendParam("ugid", objValueOf);
        Aweme aweme3 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme3 != null && (unifiedMusicGroupStruct2 = aweme3.unifiedMusicGroup) != null) {
            objValueOf2 = Long.valueOf(unifiedMusicGroupStruct2.majorUgId);
        } else {
            objValueOf2 = null;
        }
        it.appendParam("major_ug_id", objValueOf2);
        Aweme aweme4 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme4 != null && (unifiedMusicGroupStruct = aweme4.unifiedMusicGroup) != null) {
            objValueOf3 = Long.valueOf(unifiedMusicGroupStruct.minorUgId);
        }
        it.appendParam("minor_ug_id", objValueOf3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        int iIntValue;
        Object objValueOf;
        Object objValueOf2;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct2;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct3;
        Integer num;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("is_meme_flash", Intrinsics.areEqual(((FlashMobDetailCommonData) aLambdaS251S0300000_28.l1).isMemeFlash(), Boolean.TRUE) ? 1 : 0);
        it.appendParam("enter_method", ((FlashMobDetailCommonData) aLambdaS251S0300000_28.l1).getEnterMethod());
        Aweme aweme = (Aweme) aLambdaS251S0300000_28.l0;
        int i = 0;
        if (aweme != null && (num = aweme.isMultiContent) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        it.appendParam("is_multi_content", iIntValue);
        FlashMobInfoStruct flashMobInfoStruct = ((InteractStickerStruct) aLambdaS251S0300000_28.l2).flashMobInfo;
        if (flashMobInfoStruct != null) {
            i = flashMobInfoStruct.type;
        }
        it.appendParam("flash_mob_type", i);
        Aweme aweme2 = (Aweme) aLambdaS251S0300000_28.l0;
        Object objValueOf3 = null;
        if (aweme2 != null && (unifiedMusicGroupStruct3 = aweme2.unifiedMusicGroup) != null) {
            objValueOf = Long.valueOf(unifiedMusicGroupStruct3.ugId);
        } else {
            objValueOf = null;
        }
        it.appendParam("ugid", objValueOf);
        Aweme aweme3 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme3 != null && (unifiedMusicGroupStruct2 = aweme3.unifiedMusicGroup) != null) {
            objValueOf2 = Long.valueOf(unifiedMusicGroupStruct2.majorUgId);
        } else {
            objValueOf2 = null;
        }
        it.appendParam("major_ug_id", objValueOf2);
        Aweme aweme4 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme4 != null && (unifiedMusicGroupStruct = aweme4.unifiedMusicGroup) != null) {
            objValueOf3 = Long.valueOf(unifiedMusicGroupStruct.minorUgId);
        }
        it.appendParam("minor_ug_id", objValueOf3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) throws JSONException {
        String bgUrl;
        List listMutableListOf;
        String str;
        String enterMethod;
        String fromAuthorId;
        String str2 = (String) obj;
        ShareTemplateView shareTemplateView = ((BookShareToDailyDialog) aLambdaS251S0300000_28.l2).mShareTemplate;
        String str3 = "";
        if (shareTemplateView == null || (bgUrl = shareTemplateView.getBgUrl()) == null) {
            bgUrl = "";
        }
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS251S0300000_28.l1;
        Intrinsics.checkNotNull(str2);
        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(str2);
        if (TextUtils.isEmpty(bgUrl)) {
            listMutableListOf = new ArrayList();
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(bgUrl);
        }
        Map<String, String> extraInfo = ((BookShareToDailyDialog) aLambdaS251S0300000_28.l2).getExtraInfo();
        com.ss.ugc.aweme.music.Music music = new com.ss.ugc.aweme.music.Music(MusicConfigStrategy.Hot, null, null, null, null, null, MusicType.DEFAULT, Boolean.TRUE, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("book_id", ((BookShareToDailyDialog) aLambdaS251S0300000_28.l2).shareParam.LIZ);
        com.ss.ugc.aweme.creation.Activity activity = new com.ss.ugc.aweme.creation.Activity(null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, null);
        C1349230l6c c1349230l6c = ((BookShareToDailyDialog) aLambdaS251S0300000_28.l2).shareParam;
        if (!(c1349230l6c.LJFF instanceof C19253910Ec)) {
            str = "book_detail";
        } else {
            str = "book_detail_comment";
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = new Pair("book_id", c1349230l6c.LIZ);
        pairArr[1] = new Pair("enter_from", "book_detail");
        BookDetailParams bookDetailParams = ((BookShareToDailyDialog) aLambdaS251S0300000_28.l2).shareParam.LIZJ;
        if (bookDetailParams == null || (enterMethod = bookDetailParams.getEnterMethod()) == null) {
            enterMethod = "";
        }
        pairArr[2] = new Pair("enter_method", enterMethod);
        BookDetailParams bookDetailParams2 = ((BookShareToDailyDialog) aLambdaS251S0300000_28.l2).shareParam.LIZJ;
        if (bookDetailParams2 != null && (fromAuthorId = bookDetailParams2.getFromAuthorId()) != null) {
            str3 = fromAuthorId;
        }
        pairArr[3] = new Pair("from_author_id", str3);
        iToolsExternalBusinessServiceLJJJJZI.LJIJJLI(fragmentActivity, new ShareImageToStoryModel(listMutableListOf2, str2, "7", "book_detail", false, extraInfo, null, listMutableListOf, null, null, null, null, null, null, null, new ArrayList(), null, null, null, Boolean.FALSE, null, null, new ArrayList(), null, null, null, activity, null, null, "book_detail", music, new BizData(null, str, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, null, null, null, null, null, null, null, null, null, null, null), null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList()), ((BookShareToDailyDialog) aLambdaS251S0300000_28.l2).getCanceled(), (C1349160l6V) aLambdaS251S0300000_28.l0, "book_detail", "click", false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS251S0300000_28 aLambdaS251S0300000_28, Object obj) {
        boolean z;
        Aweme aweme;
        String str;
        User author;
        InteractStickerStruct flashMobSticker;
        String str2;
        AwemeAigcStruct awemeAigcStruct;
        String str3;
        Object objCreateFailure;
        String str4;
        String str5;
        Long lValueOf;
        Music music;
        MainShootBizData buildMainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(buildMainShoot, "$this$buildMainShoot");
        int i = HomePageStartRecordHelper.LIZJ;
        if (i != -1) {
            buildMainShoot.setDefaultTab(Integer.valueOf(i));
            HomePageStartRecordHelper.LIZJ = -1;
        }
        HomePageStartRecordHelper.LIZIZ = false;
        C1339020kq9 c1339020kq9 = (C1339020kq9) aLambdaS251S0300000_28.l1;
        Aweme aweme2 = (Aweme) aLambdaS251S0300000_28.l0;
        if (c1339020kq9.c && aweme2 != null && aweme2.getMusic() != null) {
            z = true;
        } else {
            z = false;
        }
        String str6 = null;
        if (z) {
            Aweme aweme3 = (Aweme) aLambdaS251S0300000_28.l0;
            if (aweme3 != null && (music = aweme3.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            buildMainShoot.setAutoUseMusic(String.valueOf(lValueOf));
        }
        Aweme aweme4 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme4 != null && aweme4.getMusic() != null) {
            Music music2 = ((Aweme) aLambdaS251S0300000_28.l0).getMusic();
            Intrinsics.checkNotNull(music2);
            buildMainShoot.setFromMusicIdVideo(String.valueOf(music2.getId()));
        }
        Aweme aweme5 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme5 != null && aweme5.getStickerIDs() != null) {
            buildMainShoot.setFromPropIdVideo(String.valueOf(((Aweme) aLambdaS251S0300000_28.l0).getStickerIDs()));
        }
        Aweme aweme6 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme6 != null && (str5 = aweme6.followMaterialInfo) != null) {
            buildMainShoot.setFollowMaterialInfo(str5);
        }
        Aweme aweme7 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme7 != null && (str4 = aweme7.effectSocialData) != null) {
            buildMainShoot.setEffectSocialData(str4);
        }
        Aweme aweme8 = (Aweme) aLambdaS251S0300000_28.l0;
        if (aweme8 != null && (awemeAigcStruct = aweme8.aigcInfo) != null && (str3 = awemeAigcStruct.extra) != null) {
            try {
                String strOptString = new JSONObject(str3).optString("effect_extra");
                if (strOptString != null) {
                    buildMainShoot.addToResourceExtraMap("effect_extra", strOptString);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mp.sta19.HomePageStartRecordHelper$tryRecordWithComposer$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.log(Log.getStackTraceString(thM1869exceptionOrNullimpl));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        boolean z2 = HomePageStartRecordHelper.LIZIZ;
        String str7 = ((C1339020kq9) aLambdaS251S0300000_28.l1).d;
        if (str7 != null) {
            buildMainShoot.setAutoUseSticker(str7);
            Aweme aweme9 = (Aweme) aLambdaS251S0300000_28.l0;
            if (aweme9 != null && (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme9)) != null) {
                Aweme aweme10 = (Aweme) aLambdaS251S0300000_28.l0;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) aLambdaS251S0300000_28.l2;
                FlashMobInfoStruct flashMobInfoStruct = flashMobSticker.flashMobInfo;
                if (flashMobInfoStruct != null) {
                    flashMobInfoStruct.setSpeakId(aweme10.flashMobSpeakId);
                }
                FlashMobInfoStruct flashMobInfoStruct2 = flashMobSticker.flashMobInfo;
                if (flashMobInfoStruct2 != null) {
                    flashMobInfoStruct2.setIsUseMusic(Boolean.valueOf(aweme10.isUseMusic));
                }
                buildMainShoot.flashMobStickerJoinMode(flashMobSticker);
                FlashMobInfoStruct flashMobInfoStruct3 = flashMobSticker.flashMobInfo;
                if (flashMobInfoStruct3 != null) {
                    str2 = flashMobInfoStruct3.text;
                } else {
                    str2 = null;
                }
                eventMapBuilder.appendParam("flash_mob_title", str2);
            }
            Aweme aweme11 = (Aweme) aLambdaS251S0300000_28.l0;
            if ((aweme11 == null || InteractStickerStructExtKt.getFlashMobSticker(aweme11) == null) && C1337920koN.LIZ() && (aweme = (Aweme) aLambdaS251S0300000_28.l0) != null) {
                EventMapBuilder eventMapBuilder2 = (EventMapBuilder) aLambdaS251S0300000_28.l2;
                InteractStickerStruct interactStickerStructLIZ = C1338050koa.LIZ(aweme);
                if (interactStickerStructLIZ != null) {
                    FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStructLIZ.flashMobInfo;
                    if (flashMobInfoStruct4 != null) {
                        flashMobInfoStruct4.setSpeakId(aweme.flashMobSpeakId);
                    }
                    FlashMobInfoStruct flashMobInfoStruct5 = interactStickerStructLIZ.flashMobInfo;
                    if (flashMobInfoStruct5 != null) {
                        flashMobInfoStruct5.setIsUseMusic(Boolean.valueOf(aweme.isUseMusic));
                    }
                    buildMainShoot.flashMobStickerJoinMode(interactStickerStructLIZ);
                    FlashMobInfoStruct flashMobInfoStruct6 = interactStickerStructLIZ.flashMobInfo;
                    if (flashMobInfoStruct6 != null) {
                        str = flashMobInfoStruct6.text;
                    } else {
                        str = null;
                    }
                    eventMapBuilder2.appendParam("flash_mob_title", str);
                    FlashMobInfoStruct flashMobInfoStruct7 = interactStickerStructLIZ.flashMobInfo;
                    if (flashMobInfoStruct7 != null) {
                        str6 = flashMobInfoStruct7.id;
                    }
                    eventMapBuilder2.appendParam("flash_mob_id", str6);
                }
            }
            Aweme aweme12 = (Aweme) aLambdaS251S0300000_28.l0;
            if (aweme12 != null) {
                buildMainShoot.setAwemeType(Integer.valueOf(aweme12.getAwemeType()));
            }
            Aweme aweme13 = (Aweme) aLambdaS251S0300000_28.l0;
            if (aweme13 != null) {
                buildMainShoot.setFamiliar(Boolean.valueOf(aweme13.isFamiliar()));
            }
            Aweme aweme14 = (Aweme) aLambdaS251S0300000_28.l0;
            if (aweme14 != null && (author = aweme14.getAuthor()) != null) {
                if (C19315810an.LIZJ(author)) {
                    buildMainShoot.setRelationTag(2);
                } else if (!C19315810an.LIZLLL(author) && !C19315810an.LJI(author)) {
                    if (C19315810an.LJII(author)) {
                        buildMainShoot.setRelationTag(0);
                    }
                } else {
                    buildMainShoot.setRelationTag(1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fa  */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0kxb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS251S0300000_28 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS251S0300000_28.invoke$14(kotlin.jvm.internal.ALambdaS251S0300000_28, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS251S0300000_28 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS251S0300000_28.invoke$18(kotlin.jvm.internal.ALambdaS251S0300000_28, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS251S0300000_28(PlayletCenterViewModel playletCenterViewModel, PlayletCenterViewModel playletCenterViewModel2, Ref.ObjectRef<Pair<Aweme, String>> objectRef, HashMap<String, Object> map) {
        super(1);
        this.$t = map;
        this.l2 = playletCenterViewModel;
        this.l0 = playletCenterViewModel2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(AddToCollectBtnBottomView addToCollectBtnBottomView, Aweme aweme, VideoItemParams videoItemParams, int i) {
        super(1);
        this.$t = i;
        this.l2 = addToCollectBtnBottomView;
        this.l0 = aweme;
        this.l1 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(C1343570kxU c1343570kxU, Effect effect, RecordPresetResource recordPresetResource, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1343570kxU;
        this.l0 = effect;
        this.l1 = recordPresetResource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(FollowConfirmationDialog followConfirmationDialog, AwemeFollowServiceImpl awemeFollowServiceImpl, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l2 = followConfirmationDialog;
        this.l0 = awemeFollowServiceImpl;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(TrendsDetailFragment trendsDetailFragment, TrendsDetailDownloadHelper trendsDetailDownloadHelper, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = trendsDetailFragment;
        this.l0 = trendsDetailDownloadHelper;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(C1091570eP2 c1091570eP2, Context context, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1091570eP2;
        this.l0 = context;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(C1319820kLB c1319820kLB, HotSpotDetailScrollListPresenter hotSpotDetailScrollListPresenter, HotSpotMainViewModel hotSpotMainViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1319820kLB;
        this.l2 = hotSpotDetailScrollListPresenter;
        this.l1 = hotSpotMainViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS251S0300000_28(Bundle bundle, MusicDetailBottomController musicDetailBottomController, MusicModel musicModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
        this.l2 = musicDetailBottomController;
        this.l1 = musicModel;
    }
}
