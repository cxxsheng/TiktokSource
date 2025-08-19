package kotlin.jvm.internal;

import X.AbstractC741370Svs;
import X.C0DWP;
import X.C0ME3;
import X.C0RFP;
import X.C0S1H;
import X.C16KU;
import X.C1776250wDM;
import X.C1791600wc7;
import X.C18BW;
import X.C1ADF;
import X.C1ADX;
import X.C1AGM;
import X.C1AGN;
import X.C1AL9;
import X.C1AM0;
import X.C1AM1;
import X.C1AM2;
import X.C1AM3;
import X.C1AME;
import X.C1AMH;
import X.C1AMI;
import X.C1AML;
import X.C1ANM;
import X.C1AOU;
import X.C1AR2;
import X.C1AY4;
import X.C1AY9;
import X.C1AYA;
import X.C1BOO;
import X.C1G59;
import X.C21575419Oz;
import X.C2178271A6s;
import X.C2180021ADl;
import X.C2180031ADm;
import X.C2182241ALz;
import X.C2182331AMi;
import X.C2182511ANa;
import X.C2183871ASg;
import X.C2183901ASj;
import X.C2186041AaF;
import X.C2186171AaS;
import X.C2186281Aad;
import X.C2186491Aay;
import X.C2186711AbK;
import X.C2186721AbL;
import X.C2186741AbN;
import X.C2187001Abn;
import X.C2187031Abq;
import X.C2187041Abr;
import X.C2187251AcC;
import X.C2196101AqT;
import X.C2196351Aqs;
import X.C2199171AvQ;
import X.C2201051AyS;
import X.C2203901B7h;
import X.C2210231BVq;
import X.C2268221DjV;
import X.C559630LqQ;
import X.C705340Rer;
import X.C739390Ssg;
import X.C741380Svt;
import X.C829490WZc;
import X.C891380YrF;
import X.C915203b9;
import X.C915403bB;
import X.C963230b42;
import X.C972920bJf;
import X.InterfaceC1370120leJ;
import X.InterfaceC1763240vsN;
import X.InterfaceC1790950wb4;
import X.InterfaceC2186311Aag;
import X.InterfaceC2201071AyU;
import X.InterfaceC2205021BBp;
import X.InterfaceC828980WXd;
import Y.AConsumerS133S0100000_46;
import Y.AOSubscribeS362S0200000_12;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.logic.model.api.response.ProfileNaviStuffDataModel;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigUpdaterResponse;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ui_for_d.api.ProfileNaviChangeRoleBottomSheet;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.view.ProfileNaviActivity;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.customView.SpinnerProgressDialog;
import com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment;
import com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleState;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.internal.CheckableImageButton;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.adjust.ImageAdjustScene;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.adjust.ui.ImageAdjustmentView;
import com.ss.android.ugc.aweme.adjust.ui.PinchImageView;
import com.ss.android.ugc.aweme.adjust.utils.ImgResizer;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.c2page.impl.adapter.C2FeedPageListAdapter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.bubble.OrderSideBarEntranceComponent;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.bubble.OrderSideBarEntranceViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellComponent;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellState;
import com.ss.android.ugc.aweme.discover.ui.MusicianMusicListFragment;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListActivity;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle11Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicFeedGuideUseLunaController;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.adapter.MediaMixAndNewMixListAdapter;
import com.ss.android.ugc.aweme.favorites.adapter.MediaMixListAdapter;
import com.ss.android.ugc.aweme.favorites.ui.MediaPlayletListFragment;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.PlayletState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter;
import com.ss.android.ugc.aweme.fund.base.utils.ILiveHeart;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.model.LynxBindCardCallbackData;
import com.ss.android.ugc.aweme.fund.redpacket.model.QueryLotteryResult;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPromotionInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketQueryLotteryResultResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendResponse;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils;
import com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutData;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutDataV2;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutException;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Location;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.vm.MLChannelDislikeVM;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.LiveCardUtilsForJingXuan;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.clonex.IMusicFetcher;
import com.ss.android.ugc.aweme.services.clonex.ResultData;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoTitleBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointSingleVideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointVideoSegView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.VEVideoEditViewV2;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniImageAdjustComponent;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniImageAdjustScene;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviAutoCreationState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.ugc.android.editor.components.album.PickerActivity;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.data.model.MediaType;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ALambdaS982S0100000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C1AGM c1agm, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1agm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C1AM0 c1am0, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1am0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C1AM1 c1am1, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1am1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C1AM2 c1am2, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1am2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C2186171AaS c2186171AaS, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2186171AaS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ProfileNaviChangeRoleBottomSheet profileNaviChangeRoleBottomSheet, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviChangeRoleBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ProfileNaviEditorFragment profileNaviEditorFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviEditorFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviMultipleRolesFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviVirtualRoleFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ProfileNaviOnboardingViewModel profileNaviOnboardingViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviOnboardingViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ImageAdjustScene imageAdjustScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageAdjustScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(OrderSideBarEntranceComponent orderSideBarEntranceComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = orderSideBarEntranceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(OrderSideBarCellComponent orderSideBarCellComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = orderSideBarCellComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(MusicianMusicListFragment musicianMusicListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = musicianMusicListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(PublishPlayListActivity publishPlayListActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = publishPlayListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(GuideUseLunaNewStyle11Dialog guideUseLunaNewStyle11Dialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = guideUseLunaNewStyle11Dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(MDMusicFeedGuideUseLunaController mDMusicFeedGuideUseLunaController, int i) {
        super(2);
        this.$t = i;
        this.l0 = mDMusicFeedGuideUseLunaController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(MediaPlayletListFragment mediaPlayletListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = mediaPlayletListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(FeedC2RecommendEntryPresenter feedC2RecommendEntryPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedC2RecommendEntryPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(RedPacketSendParams redPacketSendParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketSendParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(TransferSendPanel transferSendPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = transferSendPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(HomeDataServiceImpl homeDataServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = homeDataServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(EditPreviewStickerSceneV2 editPreviewStickerSceneV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = editPreviewStickerSceneV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(PlayletXTabSkyLightView playletXTabSkyLightView, int i) {
        super(2);
        this.$t = i;
        this.l0 = playletXTabSkyLightView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(CutVideoRootScene cutVideoRootScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = cutVideoRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(EditEffectScene editEffectScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editEffectScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(InfiniImageAdjustComponent infiniImageAdjustComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniImageAdjustComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(InfiniImageAdjustScene infiniImageAdjustScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniImageAdjustScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(PickerActivity pickerActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = pickerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS982S0100000_46(Function1 function1, Function1<? super C972920bJf, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            case 118:
                return invoke$118(this, obj, obj2);
            case 119:
                return invoke$119(this, obj, obj2);
            case 120:
                return invoke$120(this, obj, obj2);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj, obj2);
            case 122:
                return invoke$122(this, obj, obj2);
            case 123:
                return invoke$123(this, obj, obj2);
            case 124:
                return invoke$124(this, obj, obj2);
            case 125:
                return invoke$125(this, obj, obj2);
            case 126:
                return invoke$126(this, obj, obj2);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj, obj2);
            case 128:
                return invoke$128(this, obj, obj2);
            case 129:
                return invoke$129(this, obj, obj2);
            case 130:
                return invoke$130(this, obj, obj2);
            case 131:
                return invoke$131(this, obj, obj2);
            case 132:
                return invoke$132(this, obj, obj2);
            case 133:
                return invoke$133(this, obj, obj2);
            case 134:
                return invoke$134(this, obj, obj2);
            case 135:
                return invoke$135(this, obj, obj2);
            case 136:
                return invoke$136(this, obj, obj2);
            case 137:
                return invoke$137(this, obj, obj2);
            case 138:
                return invoke$138(this, obj, obj2);
            case 139:
                return invoke$139(this, obj, obj2);
            case 140:
                return invoke$140(this, obj, obj2);
            case 141:
                return invoke$141(this, obj, obj2);
            case 142:
                return invoke$142(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C1AME c1ame, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1ame;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketSpringDetailHeaderViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ProfileNaviPublishFragment profileNaviPublishFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviPublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(ProfileNaviActivity profileNaviActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS982S0100000_46(Ref.ObjectRef objectRef, Ref.ObjectRef<C1ADX> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C0ME3 c0me3, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0me3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C2182241ALz c2182241ALz, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2182241ALz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS982S0100000_46(C2FeedComponent c2FeedComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2FeedComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        C1AGN loading = (C1AGN) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(loading, "$this$loading");
        Intrinsics.checkNotNullParameter(view, "view");
        Function1<View, Unit> function1 = ((C1AGM) aLambdaS982S0100000_46.l0).LJIIIZ;
        if (function1 != null) {
            function1.invoke(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).Z3(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ((C1AM0) aLambdaS982S0100000_46.l0).LLJJIJIL().setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        ((C1AM0) aLambdaS982S0100000_46.l0).LLJJIJIL().LJJJ(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1AM0) aLambdaS982S0100000_46.l0).LLJJIJIL().LJJIJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ((C1AM1) aLambdaS982S0100000_46.l0).LLJJIJIL().setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ((CutVideoRootScene) aLambdaS982S0100000_46.l0).r = (long) (fFloatValue * 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ((CutVideoRootScene) aLambdaS982S0100000_46.l0).s = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0).q.LIZJ(2, Integer.valueOf(iIntValue), errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null) {
            ((NaviRenderView) ((ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setStickerPath(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        C1AGN empty = (C1AGN) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(empty, "$this$empty");
        Intrinsics.checkNotNullParameter(view, "view");
        Function1<View, Unit> function1 = ((C1AGM) aLambdaS982S0100000_46.l0).LJIIJ;
        if (function1 != null) {
            function1.invoke(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = (ProfileNaviUserConfigureModel) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (profileNaviUserConfigureModel != null) {
            ((ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().Cl1(profileNaviUserConfigureModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).p.LIZJ(2, Integer.valueOf(iIntValue), errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0).p.LIZJ(2, Integer.valueOf(iIntValue), errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            C2186281Aad.LIZ("进入发布页");
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).Z3(3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = (ProfileNaviUserConfigureModel) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (profileNaviUserConfigureModel != null) {
            ((ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().Cl1(profileNaviUserConfigureModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0).r.LIZJ(2, Integer.valueOf(iIntValue), errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        C2FeedConfig a = (C2FeedConfig) obj;
        C2203901B7h b = (C2203901B7h) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return new C2FeedPageListAdapter(b, (InterfaceC2205021BBp) ((C2FeedComponent) aLambdaS982S0100000_46.l0).d.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        OrderSideBarEntranceComponent orderSideBarEntranceComponent = (OrderSideBarEntranceComponent) aLambdaS982S0100000_46.l0;
        OrderSideBarEntranceViewModel orderSideBarEntranceViewModel = orderSideBarEntranceComponent.f;
        if (orderSideBarEntranceViewModel != null) {
            selectSubscribe.withState(orderSideBarEntranceViewModel, new ALambdaS904S0100000_20(orderSideBarEntranceComponent, 112));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MusicianMusicListFragment) aLambdaS982S0100000_46.l0).showLoadEmpty();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        DuxAlertDialog duxAlertDialog = ((PublishPlayListActivity) aLambdaS982S0100000_46.l0).f9578t;
        if (duxAlertDialog != null) {
            duxAlertDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        ((MDMusicFeedGuideUseLunaController) aLambdaS982S0100000_46.l0).LJFF(C2199171AvQ.LIZ(GuideUseLunaScene.DSP_FEED_GUIDE_DIALOG), ((Boolean) obj).booleanValue(), (C2196101AqT) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).Z3(7);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        if (zBooleanValue) {
            ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.showEmpty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        if (zBooleanValue) {
            ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.showEmpty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).Z3(6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        if (zBooleanValue) {
            ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).f3891m.showEmpty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        ((RedPacketSendParams) aLambdaS982S0100000_46.l0).setOwnerUId(uid);
        ((RedPacketSendParams) aLambdaS982S0100000_46.l0).setOwnerSecUID((String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).a4();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((HomeDataServiceImpl) aLambdaS982S0100000_46.l0).getClass();
        return Boolean.valueOf(!HomeDataServiceImpl.LJIJJ((C1BOO) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).LLJJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        JediUnitEvent jediUnitEvent = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (jediUnitEvent != null) {
            EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = (EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0;
            editPreviewStickerSceneV2.getClass();
            editPreviewStickerSceneV2.U = false;
            editPreviewStickerSceneV2.f10921Y = 3;
            editPreviewStickerSceneV2.LLJJJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        boolean z;
        T t2;
        List events = (List) obj;
        Intrinsics.checkNotNullParameter(events, "events");
        if (!(obj2 instanceof C2180021ADl) && !(obj2 instanceof C2180031ADm) && (t2 = ((Ref.ObjectRef) aLambdaS982S0100000_46.l0).element) != 0 && (t2 instanceof C1ADF)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        Uri uri = (Uri) obj;
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        PlayletXTabSkyLightView playletXTabSkyLightView = (PlayletXTabSkyLightView) aLambdaS982S0100000_46.l0;
        C21575419Oz.LIZLLL(System.currentTimeMillis() - ((PlayletXTabSkyLightView) aLambdaS982S0100000_46.l0).r, playletXTabSkyLightView.e, playletXTabSkyLightView.g, playletXTabSkyLightView.f, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C1AM2) aLambdaS982S0100000_46.l0).g;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDelete");
            imageView = null;
        }
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        CheckableImageButton checkableImageButton = ((C1AM2) aLambdaS982S0100000_46.l0).f;
        if (checkableImageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSpeed");
            checkableImageButton = null;
        }
        checkableImageButton.setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C1AM2) aLambdaS982S0100000_46.l0).e;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRotate");
            imageView = null;
        }
        imageView.setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C1AM2) aLambdaS982S0100000_46.l0).g;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDelete");
            imageView = null;
        }
        imageView.setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        C1AM2 c1am2 = (C1AM2) aLambdaS982S0100000_46.l0;
        TextView textView = c1am2.d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
            textView = null;
        }
        int i = C0RFP.LIZ;
        Activity activityRequireActivity = c1am2.requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        textView.setText(C0RFP.LIZIZ(activityRequireActivity, fFloatValue, c1am2.LLJJIJIIJIL().LLIFFJFJJ().LJJIJIIJI()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        CheckableImageButton checkableImageButton = ((C1AM2) aLambdaS982S0100000_46.l0).f;
        if (checkableImageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSpeed");
            checkableImageButton = null;
        }
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        checkableImageButton.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        CheckableImageButton checkableImageButton = ((C1AM2) aLambdaS982S0100000_46.l0).f;
        if (checkableImageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSpeed");
            checkableImageButton = null;
        }
        checkableImageButton.setChecked(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C1AM2) aLambdaS982S0100000_46.l0).e;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRotate");
            imageView = null;
        }
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C2182241ALz) aLambdaS982S0100000_46.l0).j;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSave");
            imageView = null;
        }
        imageView.setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C2182241ALz) aLambdaS982S0100000_46.l0).k;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
            imageView = null;
        }
        imageView.setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        StickPointVideoSegView stickPointVideoSegView = null;
        if (zBooleanValue) {
            StickPointVideoSegView stickPointVideoSegView2 = ((C2182241ALz) aLambdaS982S0100000_46.l0).h;
            if (stickPointVideoSegView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoTitleView");
                stickPointVideoSegView2 = null;
            }
            stickPointVideoSegView2.setButtonClickable(false);
        }
        StickPointVideoSegView stickPointVideoSegView3 = ((C2182241ALz) aLambdaS982S0100000_46.l0).h;
        if (stickPointVideoSegView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoTitleView");
        } else {
            stickPointVideoSegView = stickPointVideoSegView3;
        }
        C915203b9.LIZIZ(stickPointVideoSegView, new ALambdaS930S0100000_46((C2182241ALz) aLambdaS982S0100000_46.l0, 748), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        StickPointVideoSegView stickPointVideoSegView = null;
        if (zBooleanValue) {
            StickPointVideoSegView stickPointVideoSegView2 = ((C2182241ALz) aLambdaS982S0100000_46.l0).h;
            if (stickPointVideoSegView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoTitleView");
                stickPointVideoSegView2 = null;
            }
            stickPointVideoSegView2.setButtonClickable(false);
        }
        StickPointVideoSegView stickPointVideoSegView3 = ((C2182241ALz) aLambdaS982S0100000_46.l0).h;
        if (stickPointVideoSegView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoTitleView");
        } else {
            stickPointVideoSegView = stickPointVideoSegView3;
        }
        C915203b9.LIZ(stickPointVideoSegView, new ALambdaS930S0100000_46((C2182241ALz) aLambdaS982S0100000_46.l0, 749), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        StickPointSingleVideoEditView stickPointSingleVideoEditView = null;
        if (zBooleanValue) {
            StickPointSingleVideoEditView stickPointSingleVideoEditView2 = ((C2182241ALz) aLambdaS982S0100000_46.l0).n;
            if (stickPointSingleVideoEditView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleVideoEditView");
            } else {
                stickPointSingleVideoEditView = stickPointSingleVideoEditView2;
            }
            C915203b9.LIZIZ(stickPointSingleVideoEditView, AFLambdaS397S0000000_39.get$arr$(239), true);
        } else {
            StickPointSingleVideoEditView stickPointSingleVideoEditView3 = ((C2182241ALz) aLambdaS982S0100000_46.l0).n;
            if (stickPointSingleVideoEditView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleVideoEditView");
            } else {
                stickPointSingleVideoEditView = stickPointSingleVideoEditView3;
            }
            C915403bB.LIZIZ(stickPointSingleVideoEditView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        StickPointSingleVideoEditView stickPointSingleVideoEditView = null;
        if (zBooleanValue) {
            StickPointSingleVideoEditView stickPointSingleVideoEditView2 = ((C2182241ALz) aLambdaS982S0100000_46.l0).n;
            if (stickPointSingleVideoEditView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleVideoEditView");
            } else {
                stickPointSingleVideoEditView = stickPointSingleVideoEditView2;
            }
            C915203b9.LIZ(stickPointSingleVideoEditView, AFLambdaS397S0000000_39.get$arr$(ReportExperiment.MASK_REPORT), true);
        } else {
            StickPointSingleVideoEditView stickPointSingleVideoEditView3 = ((C2182241ALz) aLambdaS982S0100000_46.l0).n;
            if (stickPointSingleVideoEditView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleVideoEditView");
            } else {
                stickPointSingleVideoEditView = stickPointSingleVideoEditView3;
            }
            C915403bB.LIZ(stickPointSingleVideoEditView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        StickPointSingleVideoEditView stickPointSingleVideoEditView = ((C2182241ALz) aLambdaS982S0100000_46.l0).n;
        if (stickPointSingleVideoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleVideoEditView");
            stickPointSingleVideoEditView = null;
        }
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        stickPointSingleVideoEditView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((C1AM1) aLambdaS982S0100000_46.l0).f;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlLayout");
            frameLayout = null;
        }
        final C1AM1 c1am1 = (C1AM1) aLambdaS982S0100000_46.l0;
        TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.1ALB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout2 = c1am1.e;
                FrameLayout frameLayout3 = null;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
                    frameLayout2 = null;
                }
                float width = frameLayout2.getWidth();
                FrameLayout frameLayout4 = c1am1.e;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
                    frameLayout4 = null;
                }
                float height = frameLayout4.getHeight();
                FrameLayout frameLayout5 = c1am1.f;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoControlLayout");
                } else {
                    frameLayout3 = frameLayout5;
                }
                float height2 = frameLayout3.getHeight();
                C1AL4 c1al4 = c1am1.a;
                if (c1al4 != null) {
                    c1al4.LIZJ(width, height, height2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        C1AM1 c1am1 = (C1AM1) aLambdaS982S0100000_46.l0;
        QmiHandler.removeCallbacks2(c1am1.q, c1am1.r);
        C1AM1 c1am12 = (C1AM1) aLambdaS982S0100000_46.l0;
        c1am12.q.post(c1am12.r);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        AVScreenAdaptPresenter.LIZ.LIZJ(((Number) it.getFirst()).intValue(), ((Number) it.getSecond()).intValue(), ((C1AM1) aLambdaS982S0100000_46.l0).LLJJIJIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        C1AMI c1ami = ((C1AME) aLambdaS982S0100000_46.l0).b;
        if (c1ami == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami = null;
        }
        View viewAsView = c1ami.asView();
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        viewAsView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (zBooleanValue) {
            ((C1AME) aLambdaS982S0100000_46.l0).d.LIZJ();
        } else {
            ((C1AME) aLambdaS982S0100000_46.l0).d.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        AbstractC741370Svs abstractC741370Svs;
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Fragment fragment = ((EditEffectScene) aLambdaS982S0100000_46.l0).LLJJIJIIJIL().LJJIJIIJI.c;
        if ((fragment instanceof AbstractC741370Svs) && (abstractC741370Svs = (AbstractC741370Svs) fragment) != null) {
            abstractC741370Svs.f2256m.addAll(it);
            if (abstractC741370Svs instanceof C741380Svt) {
                C741380Svt c741380Svt = (C741380Svt) abstractC741370Svs;
                if (c741380Svt.f2256m.isEmpty()) {
                    i = 8;
                } else {
                    i = 0;
                }
                c741380Svt.CV(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C705340Rer it = (C705340Rer) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        C2182511ANa c2182511ANaLLJJIJIIJIL = ((EditEffectScene) aLambdaS982S0100000_46.l0).LLJJIJIIJIL();
        c2182511ANaLLJJIJIIJIL.LJIJI(0, true);
        c2182511ANaLLJJIJIIJIL.LJIIIIZZ.LIZIZ(0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        C2182511ANa c2182511ANaLLJJIJIIJIL = ((EditEffectScene) aLambdaS982S0100000_46.l0).LLJJIJIIJIL();
        if (c2182511ANaLLJJIJIIJIL.LJJIFFI()) {
            if (zBooleanValue) {
                c2182511ANaLLJJIJIIJIL.LJIJJ.addTab(c2182511ANaLLJJIJIIJIL.LJJLI);
            } else {
                c2182511ANaLLJJIJIIJIL.LJJLI = c2182511ANaLLJJIJIIJIL.LJIJJ.getTabAt(c2182511ANaLLJJIJIIJIL.LJJL);
                c2182511ANaLLJJIJIIJIL.LJIJJ.removeTabAt(c2182511ANaLLJJIJIIJIL.LJJL - 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String photoRatio = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        CreationData creationData = ((InfiniImageAdjustComponent) aLambdaS982S0100000_46.l0).getCreationData();
        int iS0 = ((InfiniImageAdjustComponent) aLambdaS982S0100000_46.l0).s0();
        ((InfiniImageAdjustComponent) aLambdaS982S0100000_46.l0).getClass();
        ImageAdjustMobClick.LIZLLL(iS0, photoRatio, creationData, zBooleanValue ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String photoRatio = (String) obj;
        String pinchType = (String) obj2;
        Intrinsics.checkNotNullParameter(photoRatio, "photoRatio");
        Intrinsics.checkNotNullParameter(pinchType, "pinchType");
        ImageAdjustMobClick.LJIIJJI(((InfiniImageAdjustComponent) aLambdaS982S0100000_46.l0).getCreationData(), ((InfiniImageAdjustComponent) aLambdaS982S0100000_46.l0).s0(), photoRatio, pinchType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Integer num = (Integer) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (num != null) {
            ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0;
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        profileNaviEditorFragment.f7819m.postDelayed(profileNaviEditorFragment.r, 7000L);
                    }
                } else {
                    QmiHandler.removeCallbacks2(profileNaviEditorFragment.f7819m, profileNaviEditorFragment.r);
                    profileNaviEditorFragment.zV();
                    profileNaviEditorFragment.q.LIZLLL();
                    C18BW.LIZIZ("creation");
                }
            } else {
                profileNaviEditorFragment.CV();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2187251AcC c2187251AcC = (C2187251AcC) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c2187251AcC != null) {
            NaviRenderView naviRenderView = (NaviRenderView) ((ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
            int i = c2187251AcC.LIZ;
            long j = c2187251AcC.LIZJ;
            long j2 = c2187251AcC.LIZLLL;
            String str = c2187251AcC.LIZIZ;
            Intrinsics.checkNotNull(str);
            naviRenderView.LJIIIIZZ(i, j, j2, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2186041AaF action = (C2186041AaF) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.LIZ != null) {
            ((NaviRenderView) ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2186041AaF currentAction = (C2186041AaF) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(currentAction, "currentAction");
        Effect effect = currentAction.LIZ;
        if (effect != null && currentAction.LIZJ == 2) {
            ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().hl1(effect);
            ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment = (ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0;
            String strLIZJ = currentAction.LIZJ();
            profileNaviMultipleRolesFragment.getClass();
            IMusicFetcher iMusicFetcher = ProfileNaviService.LJIIIIZZ;
            if (iMusicFetcher != null) {
                iMusicFetcher.musicFetch(strLIZJ, new ALambdaS930S0100000_46(profileNaviMultipleRolesFragment, 62));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String unzipPath;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Effect effect = (Effect) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (effect != null && (unzipPath = effect.getUnzipPath()) != null && unzipPath.length() != 0) {
            ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().el1(effect, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int i;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        View view_$_findCachedViewById = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._20y_res_0x7f0abc4a);
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int i;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        View view_$_findCachedViewById = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._20w_res_0x7f0abc48);
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null && str.length() != 0) {
            ((NaviRenderView) ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setStickerPath(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2187251AcC c2187251AcC = (C2187251AcC) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c2187251AcC != null) {
            NaviRenderView naviRenderView = (NaviRenderView) ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
            int i = c2187251AcC.LIZ;
            long j = c2187251AcC.LIZJ;
            long j2 = c2187251AcC.LIZLLL;
            String str = c2187251AcC.LIZIZ;
            Intrinsics.checkNotNull(str);
            naviRenderView.LJIIIIZZ(i, j, j2, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List allRoles = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(allRoles, "allRoles");
        selectSubscribe.withState(((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getNaviViewModel(), new ALambdaS518S0200000_46(allRoles, (List<UserStruct>) aLambdaS982S0100000_46.l0, (ProfileNaviMultipleRolesFragment) 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (!zBooleanValue && ((NaviRenderView) ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).f7816m) {
            final ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment = (ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0;
            profileNaviMultipleRolesFragment.getClass();
            C2186281Aad.LIZ("stop record video");
            ((NaviRenderView) profileNaviMultipleRolesFragment._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJIIJ(new InterfaceC1763240vsN() { // from class: X.1Aan
                @Override // X.InterfaceC1763240vsN
                public final void LIZ(int i, String mediaPath) {
                    Intrinsics.checkNotNullParameter(mediaPath, "mediaPath");
                    if (i < 0) {
                        ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment2 = profileNaviMultipleRolesFragment;
                        SpinnerProgressDialog spinnerProgressDialog = profileNaviMultipleRolesFragment2.k;
                        if (spinnerProgressDialog != null) {
                            spinnerProgressDialog.finishLoading(null);
                        }
                        profileNaviMultipleRolesFragment2.k = null;
                        ((TextView) profileNaviMultipleRolesFragment._$_findCachedViewById(R.id.ck4)).setEnabled(true);
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116fc2, profileNaviMultipleRolesFragment.getContext());
                        return;
                    }
                    C2186281Aad.LIZ("完成录制");
                    profileNaviMultipleRolesFragment.p.LIZJ(1, null, null);
                    ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment3 = profileNaviMultipleRolesFragment;
                    JediView.DefaultImpls.withState(profileNaviMultipleRolesFragment3, profileNaviMultipleRolesFragment3.wV(), new ALambdaS170S1100000_46(profileNaviMultipleRolesFragment3, mediaPath, 1));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2187251AcC c2187251AcC = (C2187251AcC) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c2187251AcC != null) {
            ((NaviRenderView) ((ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id.u7e)).LJIIIIZZ(c2187251AcC.LIZ, c2187251AcC.LIZJ, c2187251AcC.LIZLLL, c2187251AcC.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null) {
            ProfileNaviPublishFragment profileNaviPublishFragment = (ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0;
            profileNaviPublishFragment.uV().hl1(((NaviRenderView) profileNaviPublishFragment._$_findCachedViewById(R.id.u7e)).LIZJ(str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            ProfileNaviPublishFragment profileNaviPublishFragment = (ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0;
            if (profileNaviPublishFragment.l) {
                profileNaviPublishFragment.l = false;
                profileNaviPublishFragment.BV();
            } else if (profileNaviPublishFragment.f7822m) {
                profileNaviPublishFragment.f7822m = false;
                profileNaviPublishFragment.AV();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null) {
            ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = (ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0;
            QmiHandler.removeCallbacks2(profileNaviVirtualRoleFragment.h, profileNaviVirtualRoleFragment.j);
            C2186491Aay c2186491Aay = ((ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0).p;
            if (c2186491Aay != null) {
                c2186491Aay.LIZ();
            }
            ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment2 = (ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0;
            profileNaviVirtualRoleFragment2.g = ((NaviRenderView) profileNaviVirtualRoleFragment2._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LIZJ(str);
            ((ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0).r.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ProfileNaviActivity profileNaviActivity = (ProfileNaviActivity) aLambdaS982S0100000_46.l0;
            JediView.DefaultImpls.withState(profileNaviActivity, profileNaviActivity.Y3(), new ALambdaS143S0101000_46(profileNaviActivity, 5, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2187251AcC c2187251AcC = (C2187251AcC) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c2187251AcC != null) {
            NaviRenderView naviRenderView = (NaviRenderView) ((ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
            int i = c2187251AcC.LIZ;
            long j = c2187251AcC.LIZJ;
            long j2 = c2187251AcC.LIZLLL;
            String str = c2187251AcC.LIZIZ;
            Intrinsics.checkNotNull(str);
            naviRenderView.LJIIIIZZ(i, j, j2, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        OrderSideBarCellState it = (OrderSideBarCellState) obj2;
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd = ((OrderSideBarCellComponent) aLambdaS982S0100000_46.l0).p;
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.updateDotTip(it.getShowRedDot());
        }
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd2 = ((OrderSideBarCellComponent) aLambdaS982S0100000_46.l0).p;
        if (interfaceC828980WXd2 != null) {
            interfaceC828980WXd2.updateSubTitle(it.getSubtitle());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            selectSubscribe.withState(((ProfileNaviActivity) aLambdaS982S0100000_46.l0).Y3(), new ALambdaS930S0100000_46((ProfileNaviActivity) aLambdaS982S0100000_46.l0, 58));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ListListener.withState(((MusicianMusicListFragment) aLambdaS982S0100000_46.l0).vV(), new ALambdaS930S0100000_46((MusicianMusicListFragment) aLambdaS982S0100000_46.l0, 185));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        MusicianMusicListFragment musicianMusicListFragment = (MusicianMusicListFragment) aLambdaS982S0100000_46.l0;
        if (musicianMusicListFragment.isViewValid()) {
            musicianMusicListFragment.uV();
            C891380YrF c891380YrF = musicianMusicListFragment.d;
            if (c891380YrF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c891380YrF = null;
            }
            c891380YrF.showLoadMoreError();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ListListener.withState(((MusicianMusicListFragment) aLambdaS982S0100000_46.l0).vV(), new ALambdaS930S0100000_46((MusicianMusicListFragment) aLambdaS982S0100000_46.l0, 187));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        DialogTouchArea touchArea = (DialogTouchArea) obj;
        String clickType = (String) obj2;
        Intrinsics.checkNotNullParameter(touchArea, "touchArea");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        GuideUseLunaNewStyle11Dialog guideUseLunaNewStyle11Dialog = (GuideUseLunaNewStyle11Dialog) aLambdaS982S0100000_46.l0;
        BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(guideUseLunaNewStyle11Dialog, guideUseLunaNewStyle11Dialog.getConfig().LJIJJ, touchArea, null, 2, null);
        C2196351Aqs c2196351Aqs = ((GuideUseLunaNewStyle11Dialog) aLambdaS982S0100000_46.l0).getConfig().LIZ;
        if (c2196351Aqs != null && c2196351Aqs.LJII) {
            GuideUseLunaNewStyle11Dialog guideUseLunaNewStyle11Dialog2 = (GuideUseLunaNewStyle11Dialog) aLambdaS982S0100000_46.l0;
            guideUseLunaNewStyle11Dialog2.doDiversionAction(clickType, guideUseLunaNewStyle11Dialog2.getDefaultDiversionSongData());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.showError(true);
        C2178271A6s.LIZIZ("enter_compilation_list_monitor", it, null, null, null, null, 124);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.reset(true);
        C2186171AaS c2186171AaS = (C2186171AaS) aLambdaS982S0100000_46.l0;
        MediaMixListViewModel mediaMixListViewModel = c2186171AaS.A;
        if (mediaMixListViewModel != null) {
            ListListener.withState(mediaMixListViewModel, new ALambdaS930S0100000_46(c2186171AaS, 382));
        }
        MediaMixListAdapter mediaMixListAdapter = ((C2186171AaS) aLambdaS982S0100000_46.l0).B;
        if (mediaMixListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            mediaMixListAdapter = null;
        }
        mediaMixListAdapter.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        MediaMixListAdapter mediaMixListAdapter = ((C2186171AaS) aLambdaS982S0100000_46.l0).B;
        if (mediaMixListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            mediaMixListAdapter = null;
        }
        mediaMixListAdapter.LLLLLLZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        MediaMixListAdapter mediaMixListAdapter = ((C2186171AaS) aLambdaS982S0100000_46.l0).B;
        if (mediaMixListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            mediaMixListAdapter = null;
        }
        mediaMixListAdapter.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.showError(true);
        C2178271A6s.LIZIZ("enter_compilation_list_monitor", it, null, null, null, null, 124);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.reset(true);
        C2186171AaS c2186171AaS = (C2186171AaS) aLambdaS982S0100000_46.l0;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = c2186171AaS.D;
        if (mediaMixAndNewMixListViewModel != null) {
            ListListener.withState(mediaMixAndNewMixListViewModel, new ALambdaS930S0100000_46(c2186171AaS, 385));
        }
        MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter = ((C2186171AaS) aLambdaS982S0100000_46.l0).C;
        if (mediaMixAndNewMixListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
            mediaMixAndNewMixListAdapter = null;
        }
        mediaMixAndNewMixListAdapter.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter = ((C2186171AaS) aLambdaS982S0100000_46.l0).C;
        if (mediaMixAndNewMixListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
            mediaMixAndNewMixListAdapter = null;
        }
        mediaMixAndNewMixListAdapter.LLLLLLZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter = ((C2186171AaS) aLambdaS982S0100000_46.l0).C;
        if (mediaMixAndNewMixListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
            mediaMixAndNewMixListAdapter = null;
        }
        mediaMixAndNewMixListAdapter.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).f3891m.showError(true);
        C2178271A6s.LIZIZ("enter_compilation_list_monitor", it, null, null, null, null, 124);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).f3891m.reset(true);
        ListListener.withState(((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).SV(), new ALambdaS930S0100000_46((MediaPlayletListFragment) aLambdaS982S0100000_46.l0, 388));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        C16KU c16ku = ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).B;
        if (c16ku == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            c16ku = null;
        }
        c16ku.LLLLLLZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).f3891m.reset(false);
        C16KU c16ku = null;
        if (zBooleanValue) {
            C16KU c16ku2 = ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).B;
            if (c16ku2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            } else {
                c16ku = c16ku2;
            }
            c16ku.resetLoadMoreState();
        } else {
            C16KU c16ku3 = ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).B;
            if (c16ku3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            } else {
                c16ku = c16ku3;
            }
            c16ku.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) obj2;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        int iLIZJ = C2210231BVq.LIZJ(verifyResult, interfaceC1790950wb4);
        if (verifyResult.LJ()) {
            C2210231BVq.LIZIZ((Function1) aLambdaS982S0100000_46.l0, iLIZJ, interfaceC1790950wb4, null, 4);
        } else {
            C2210231BVq.LIZ((Function1) aLambdaS982S0100000_46.l0, iLIZJ, interfaceC1790950wb4, verifyResult, null, null, 24);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        CutoutException cutoutException = (CutoutException) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (cutoutException != null) {
            EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = (EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0;
            String message = cutoutException.getMessage();
            if (message == null) {
                message = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120ef);
                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
            }
            editPreviewStickerSceneV2.LLLFF(message, cutoutException);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) throws Resources.NotFoundException {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Triple triple = (Triple) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(triple, "triple");
        ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).LLJJJIL();
        ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).LLJZIJLIL(((Number) triple.getSecond()).intValue(), ((Number) triple.getThird()).intValue(), (String) triple.getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).X3().Rl1(1);
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).X3().Vl1(((ProfileNaviOnboardingState) ((BaseJediViewModel) ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).g.getValue()).Yk1((ProfileNaviActivity) aLambdaS982S0100000_46.l0)).getStarterAvatarSelected());
            ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).Z3(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue && ((ProfileNaviAutoCreationState) ((BaseJediViewModel) ((ProfileNaviActivity) aLambdaS982S0100000_46.l0).i.getValue()).Yk1(selectSubscribe)).getProfileNaviDataModel() != null) {
            ProfileNaviActivity profileNaviActivity = (ProfileNaviActivity) aLambdaS982S0100000_46.l0;
            ProfileNaviEditorViewModel.Kl1(profileNaviActivity.X3());
            profileNaviActivity.X3().Wd0(true);
            profileNaviActivity.Z3(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        VideoEditViewModel videoEditViewModel = ((C2182241ALz) aLambdaS982S0100000_46.l0).p;
        CutMultiVideoViewModel cutMultiVideoViewModel = null;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        List<VideoSegment> listBl1 = videoEditViewModel.bl1();
        CutVideoListViewModel cutVideoListViewModel = ((C2182241ALz) aLambdaS982S0100000_46.l0).x;
        if (cutVideoListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel = null;
        }
        VideoSegment videoSegment = listBl1.get(cutVideoListViewModel.b);
        CutMultiVideoViewModel cutMultiVideoViewModel2 = ((C2182241ALz) aLambdaS982S0100000_46.l0).o;
        if (cutMultiVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
        } else {
            cutMultiVideoViewModel = cutMultiVideoViewModel2;
        }
        cutMultiVideoViewModel.g.setValue(videoSegment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Triple it = (Triple) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        C1AME c1ame = (C1AME) aLambdaS982S0100000_46.l0;
        boolean zBooleanValue = ((Boolean) it.getFirst()).booleanValue();
        int iIntValue = ((Number) it.getSecond()).intValue();
        boolean zBooleanValue2 = ((Boolean) it.getThird()).booleanValue();
        c1ame.d.LIZJ();
        c1ame.LLJJIJIIJIL().LIZJ.LJIIIZ(c1ame.e, 2, iIntValue, zBooleanValue2, new C1AMH(c1ame, zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        C1AMI c1ami = null;
        if (zBooleanValue) {
            C1AMI c1ami2 = ((C1AME) aLambdaS982S0100000_46.l0).b;
            if (c1ami2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicView");
                c1ami2 = null;
            }
            c1ami2.setButtonClickable(false);
        }
        C1AMI c1ami3 = ((C1AME) aLambdaS982S0100000_46.l0).b;
        if (c1ami3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
        } else {
            c1ami = c1ami3;
        }
        C915203b9.LIZIZ(c1ami.asView(), new ALambdaS930S0100000_46((C1AME) aLambdaS982S0100000_46.l0, 756), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        C1AMI c1ami = null;
        if (zBooleanValue) {
            C1AMI c1ami2 = ((C1AME) aLambdaS982S0100000_46.l0).b;
            if (c1ami2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicView");
                c1ami2 = null;
            }
            c1ami2.setButtonClickable(false);
        }
        C1AMI c1ami3 = ((C1AME) aLambdaS982S0100000_46.l0).b;
        if (c1ami3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
        } else {
            c1ami = c1ami3;
        }
        C915203b9.LIZ(c1ami.asView(), new ALambdaS930S0100000_46((C1AME) aLambdaS982S0100000_46.l0, 757), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        InterfaceC1370120leJ ratio = (InterfaceC1370120leJ) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: cut ratio recyclerview click index:");
        sb.append(iIntValue);
        sb.append(", ratioParams:");
        sb.append(ratio);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        boolean z = true;
        ((ImageAdjustmentView) ((InfiniImageAdjustScene) aLambdaS982S0100000_46.l0).e.getValue()).LIZIZ(((InfiniImageAdjustScene) aLambdaS982S0100000_46.l0).f.LIZ.get(iIntValue), true, true);
        Function2<String, Boolean, Unit> function2 = ((InfiniImageAdjustScene) aLambdaS982S0100000_46.l0).getUiActions().LJ;
        String strLJIIIIZZ = ImageAdjustMobClick.LJIIIIZZ(ratio, iIntValue);
        if (iIntValue != ((InfiniImageAdjustScene) aLambdaS982S0100000_46.l0).i) {
            z = false;
        }
        function2.invoke(strLJIIIIZZ, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(list, "list");
        long j = ((PickerActivity) aLambdaS982S0100000_46.l0).i;
        if (((MediaItem) list.get(iIntValue)).a != MediaType.VIDEO || ((MediaItem) list.get(iIntValue)).k >= j) {
            PickerActivity pickerActivity = (PickerActivity) aLambdaS982S0100000_46.l0;
            if (pickerActivity.g <= 1) {
                pickerActivity.W3(CollectionsKt__CollectionsJVMKt.listOf(list.get(iIntValue)));
            } else {
                C2183871ASg c2183871ASg = pickerActivity.f;
                if (c2183871ASg == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("materialPreView");
                    c2183871ASg = null;
                }
                c2183871ASg.LIZ(iIntValue, list);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(list, "list");
        long j = ((PickerActivity) aLambdaS982S0100000_46.l0).i;
        if (((MediaItem) list.get(iIntValue)).a != MediaType.VIDEO || ((MediaItem) list.get(iIntValue)).k >= j) {
            C2183901ASj c2183901ASj = ((PickerActivity) aLambdaS982S0100000_46.l0).b;
            if (c2183901ASj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("materialSelectModel");
                c2183901ASj = null;
            }
            c2183901ASj.Yk1((MediaItem) list.get(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        final ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0;
        if (zBooleanValue) {
            Animation animation = profileNaviEditorFragment.g;
            if (animation != null) {
                animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1AaP
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation2) {
                        profileNaviEditorFragment._$_findCachedViewById(R.id.vz).setVisibility(0);
                    }
                });
            }
            Animation animation2 = profileNaviEditorFragment.g;
            if (animation2 != null) {
                animation2.setDuration(300L);
            }
            profileNaviEditorFragment._$_findCachedViewById(R.id.vz).startAnimation(profileNaviEditorFragment.g);
        } else {
            profileNaviEditorFragment._$_findCachedViewById(R.id.vz).clearAnimation();
            profileNaviEditorFragment._$_findCachedViewById(R.id.vz).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Boolean bool = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (bool != null) {
            ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0;
            bool.booleanValue();
            if (bool.booleanValue()) {
                TextView textView = (TextView) profileNaviEditorFragment._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061615));
                textView.setClickable(false);
            } else {
                TextView textView2 = (TextView) profileNaviEditorFragment._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.__res_0x7f061612));
                textView2.setClickable(true);
            }
            profileNaviEditorFragment.getEditorViewModel().Yk1(profileNaviEditorFragment).setForceToDisableCompleteButton(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String str;
        ConcurrentHashMap<String, InterfaceC2186311Aag> concurrentHashMap;
        Collection<InterfaceC2186311Aag> collectionValues;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (effectChannelResponse != null) {
            C2186491Aay c2186491Aay = ((ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0).j;
            if (c2186491Aay != null) {
                str = c2186491Aay.LJFF;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "type_empty")) {
                ArrayList arrayList = new ArrayList();
                C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZIZ) != null && (collectionValues = concurrentHashMap.values()) != null) {
                    Iterator<T> it = collectionValues.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InterfaceC2186311Aag) it.next()).LIZ());
                    }
                }
                if (!((ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().cl1(effectChannelResponse, arrayList)) {
                    SpinnerProgressDialog spinnerProgressDialogWV = ((ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0).wV();
                    if (spinnerProgressDialogWV != null) {
                        spinnerProgressDialogWV.startLoading(99, 4000L, null);
                    }
                } else {
                    ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0;
                    profileNaviEditorFragment.k = "type_big_logo";
                    profileNaviEditorFragment.CV();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS982S0100000_46 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            com.bytedance.jedi.arch.IdentitySubscriber r5 = (com.bytedance.jedi.arch.IdentitySubscriber) r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "$this$selectSubscribe"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 == 0) goto L7b
            java.lang.Object r4 = r4.l0
            com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment r4 = (com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment) r4
            int r0 = r6.length()
            r5 = 0
            if (r0 <= 0) goto L67
            X.1Ab9 r0 = r4.q
            r0.LIZ()
            java.lang.String r0 = "编辑页placeHolder key获取完成"
            X.C2186281Aad.LIZ(r0)
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel r2 = r4.getNaviViewModel()
            androidx.fragment.app.FragmentActivity r1 = r4.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.jedi.arch.State r0 = r2.Yk1(r1)
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState r0 = (com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState) r0
            com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel r0 = r0.getSelfUserConfig()
            if (r0 == 0) goto L7b
            java.lang.Long r0 = r0.getUid()
            if (r0 == 0) goto L7b
            long r2 = r0.longValue()
            android.content.Context r1 = r4.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 2131412795(0x7f0ac73b, float:1.8446793E38)
            android.view.View r0 = r4._$_findCachedViewById(r0)
            com.bytedance.ies.ui_for_d.view.customView.NaviRenderView r0 = (com.bytedance.ies.ui_for_d.view.customView.NaviRenderView) r0
            android.graphics.Bitmap r0 = r0.LIZJ(r6)
            java.lang.String r1 = X.C2186711AbK.LIZIZ(r1, r0, r2)
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel r0 = r4.xV()
            r0.getClass()
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel.fl1(r5, r2, r1)
        L67:
            X.1Abr r0 = X.C2186741AbN.LIZJ
            if (r0 == 0) goto L71
            X.1Aag r0 = r0.LIZJ()
            if (r0 != 0) goto L7b
        L71:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r4.f7819m
            X.1Ab3 r0 = r4.s
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            r4.uV()
        L7b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS982S0100000_46.invoke$18(kotlin.jvm.internal.ALambdaS982S0100000_46, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        C2187041Abr c2187041Abr;
        Long uid;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null) {
            ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0;
            if (str.length() > 0) {
                C2186281Aad.LIZ("编辑页带心情placeHolder key获取完成");
                ProfileNaviViewModel naviViewModel = profileNaviEditorFragment.getNaviViewModel();
                FragmentActivity fragmentActivityRequireActivity = profileNaviEditorFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                ProfileNaviUserConfigureModel selfUserConfig = naviViewModel.Yk1(fragmentActivityRequireActivity).getSelfUserConfig();
                if (selfUserConfig != null && (uid = selfUserConfig.getUid()) != null) {
                    long jLongValue = uid.longValue();
                    Context contextRequireContext = profileNaviEditorFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    String strLIZIZ = C2186711AbK.LIZIZ(contextRequireContext, ((NaviRenderView) profileNaviEditorFragment._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LIZJ(str), jLongValue);
                    profileNaviEditorFragment.xV().getClass();
                    ProfileNaviPublishViewModel.fl1(1, jLongValue, strLIZIZ);
                    c2187041Abr = C2186741AbN.LIZJ;
                    if (c2187041Abr != null && c2187041Abr.LIZJ() != null) {
                        QmiHandler.removeCallbacks2(profileNaviEditorFragment.f7819m, profileNaviEditorFragment.s);
                        profileNaviEditorFragment.uV();
                    }
                }
            } else {
                c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null) {
                    QmiHandler.removeCallbacks2(profileNaviEditorFragment.f7819m, profileNaviEditorFragment.s);
                    profileNaviEditorFragment.uV();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Set it = (Set) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (((ProfileNaviChangeRoleBottomSheet) aLambdaS982S0100000_46.l0).isSupporrtSinge()) {
            if (it.size() > 1) {
                CreativeStyleToastFactory.LIZJ(((ProfileNaviChangeRoleBottomSheet) aLambdaS982S0100000_46.l0).requireActivity(), "合拍已达到人数上限");
            }
            View view_$_findCachedViewById = ((ProfileNaviChangeRoleBottomSheet) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id.uzq);
            if (it.size() != 1) {
                z = false;
            }
            view_$_findCachedViewById.setActivated(z);
        } else {
            ((ProfileNaviChangeRoleBottomSheet) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id.uzq).setActivated(!it.isEmpty());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Integer num = (Integer) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (num != null) {
            ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment = (ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0;
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        profileNaviMultipleRolesFragment.n.postDelayed(profileNaviMultipleRolesFragment.o, 7000L);
                    }
                } else {
                    QmiHandler.removeCallbacks2(profileNaviMultipleRolesFragment.n, profileNaviMultipleRolesFragment.o);
                    profileNaviMultipleRolesFragment.xV();
                    profileNaviMultipleRolesFragment.p.LIZLLL();
                    C18BW.LIZIZ("duet");
                }
            } else {
                C2186491Aay c2186491Aay = profileNaviMultipleRolesFragment.f7821m;
                if (c2186491Aay != null) {
                    c2186491Aay.LIZJ(null, profileNaviMultipleRolesFragment.l);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Integer num = (Integer) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (num != null) {
            final ProfileNaviPublishFragment profileNaviPublishFragment = (ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0;
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    TimonTransmit.android_view_View_post(profileNaviPublishFragment._$_findCachedViewById(R.id.u7e), new Runnable() { // from class: X.1Ab8
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            if (((ProfileNaviPublishState) profileNaviPublishFragment.uV().getState()).getBodyPicBitmap() == null) {
                                C2186671AbG c2186671AbG = profileNaviPublishFragment.p.LIZIZ;
                                c2186671AbG.getClass();
                                c2186671AbG.LIZIZ = System.currentTimeMillis();
                                ProfileNaviEditorViewModel editorViewModel = profileNaviPublishFragment.getEditorViewModel();
                                if (profileNaviPublishFragment.r) {
                                    i = 4;
                                } else {
                                    i = 3;
                                }
                                editorViewModel.Zl1(i);
                                return;
                            }
                            profileNaviPublishFragment.vV();
                            ProfileNaviPublishViewModel profileNaviPublishViewModelUV = profileNaviPublishFragment.uV();
                            FragmentActivity fragmentActivityRequireActivity = profileNaviPublishFragment.requireActivity();
                            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                            if (profileNaviPublishViewModelUV.Yk1(fragmentActivityRequireActivity).getVideoPath().length() != 0) {
                                return;
                            }
                            profileNaviPublishFragment.zV();
                        }
                    });
                    profileNaviPublishFragment.p.LIZLLL();
                    C18BW.LIZIZ("publish");
                }
            } else {
                profileNaviPublishFragment._$_findCachedViewById(R.id.u7c).setVisibility(0);
                C2186491Aay c2186491Aay = profileNaviPublishFragment.j;
                if (c2186491Aay != null) {
                    c2186491Aay.LIZJ(null, "type_small_logo");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        Long uid;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null) {
            ProfileNaviPublishFragment profileNaviPublishFragment = (ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0;
            profileNaviPublishFragment.p.LIZ();
            ProfileNaviViewModel naviViewModel = profileNaviPublishFragment.getNaviViewModel();
            FragmentActivity fragmentActivityRequireActivity = profileNaviPublishFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ProfileNaviUserConfigureModel selfUserConfig = naviViewModel.Yk1(fragmentActivityRequireActivity).getSelfUserConfig();
            if (selfUserConfig != null && (uid = selfUserConfig.getUid()) != null) {
                long jLongValue = uid.longValue();
                Context contextRequireContext = profileNaviPublishFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                String strLIZIZ = C2186711AbK.LIZIZ(contextRequireContext, ((NaviRenderView) profileNaviPublishFragment._$_findCachedViewById(R.id.u7e)).LIZJ(str), jLongValue);
                ProfileNaviPublishViewModel profileNaviPublishViewModelUV = profileNaviPublishFragment.uV();
                String path = new URI(strLIZIZ).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                profileNaviPublishViewModelUV.gl1(path);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Integer num = (Integer) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (num != null) {
            final ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = (ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0;
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        profileNaviVirtualRoleFragment.h.postDelayed(profileNaviVirtualRoleFragment.j, 7000L);
                    }
                } else {
                    if (profileNaviVirtualRoleFragment.uV().Yk1(selectSubscribe).isMyself()) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ProfileNaviVirtualRoleFragment$initViewModelObservers$2_invoke");
                        transmitHandler.post(new Runnable() { // from class: X.1Aau
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2186671AbG c2186671AbG = profileNaviVirtualRoleFragment.r.LIZIZ;
                                c2186671AbG.getClass();
                                c2186671AbG.LIZIZ = System.currentTimeMillis();
                                profileNaviVirtualRoleFragment.getEditorViewModel().Zl1(2);
                            }
                        });
                    } else {
                        QmiHandler.removeCallbacks2(profileNaviVirtualRoleFragment.h, profileNaviVirtualRoleFragment.j);
                        C2186491Aay c2186491Aay = profileNaviVirtualRoleFragment.p;
                        if (c2186491Aay != null) {
                            c2186491Aay.LIZ();
                        }
                    }
                    profileNaviVirtualRoleFragment.r.LIZLLL();
                    C18BW.LIZIZ("space");
                }
            } else {
                profileNaviVirtualRoleFragment.vV();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String userState;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        Effect effectLIZ;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ProfileNaviVirtualRoleState profileNaviVirtualRoleStateYk1 = ((ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0).uV().Yk1(selectSubscribe);
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr == null || (interfaceC2186311AagLIZJ = c2187041Abr.LIZJ()) == null || (effectLIZ = interfaceC2186311AagLIZJ.LIZ()) == null || (userState = C2186721AbL.LIZ(effectLIZ)) == null) {
                userState = profileNaviVirtualRoleStateYk1.getUserState();
            }
            if (userState != null && userState.length() != 0) {
                ((TextView) ((ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id.rzs)).setText(userState);
                ((ProfileNaviVirtualRoleFragment) aLambdaS982S0100000_46.l0)._$_findCachedViewById(R.id.rzs).setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        ProfileNaviOnboardingState execute = (ProfileNaviOnboardingState) obj;
        Async it = (Async) obj2;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C0DWP) {
            ProfileNaviOnboardingViewModel profileNaviOnboardingViewModel = (ProfileNaviOnboardingViewModel) aLambdaS982S0100000_46.l0;
            C0DWP c0dwp = (C0DWP) it;
            T t2 = c0dwp.LIZ;
            Intrinsics.checkNotNull(t2);
            List<C2187001Abn> listDl1 = profileNaviOnboardingViewModel.dl1((List) t2);
            List list = (List) c0dwp.LIZ;
            C2187001Abn c2187001Abn = null;
            if (list != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((C2187001Abn) next).LJFF(), Boolean.TRUE)) {
                        c2187001Abn = next;
                        break;
                    }
                }
                c2187001Abn = c2187001Abn;
            }
            return execute.copy(listDl1, c2187001Abn, execute.shouldStartAutoCreation, execute.currGender, execute.selectedPosition);
        }
        return execute;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.reset(false);
        MediaMixListAdapter mediaMixListAdapter = null;
        if (zBooleanValue) {
            MediaMixListAdapter mediaMixListAdapter2 = ((C2186171AaS) aLambdaS982S0100000_46.l0).B;
            if (mediaMixListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
                mediaMixListAdapter2 = null;
            }
            mediaMixListAdapter2.getClass();
            MediaMixListAdapter mediaMixListAdapter3 = ((C2186171AaS) aLambdaS982S0100000_46.l0).B;
            if (mediaMixListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            } else {
                mediaMixListAdapter = mediaMixListAdapter3;
            }
            mediaMixListAdapter.resetLoadMoreState();
        } else {
            MediaMixListAdapter mediaMixListAdapter4 = ((C2186171AaS) aLambdaS982S0100000_46.l0).B;
            if (mediaMixListAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
                mediaMixListAdapter4 = null;
            }
            mediaMixListAdapter4.getClass();
            MediaMixListAdapter mediaMixListAdapter5 = ((C2186171AaS) aLambdaS982S0100000_46.l0).B;
            if (mediaMixListAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            } else {
                mediaMixListAdapter = mediaMixListAdapter5;
            }
            mediaMixListAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        ((C2186171AaS) aLambdaS982S0100000_46.l0).f3891m.reset(false);
        MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter = null;
        if (zBooleanValue) {
            MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter2 = ((C2186171AaS) aLambdaS982S0100000_46.l0).C;
            if (mediaMixAndNewMixListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
                mediaMixAndNewMixListAdapter2 = null;
            }
            mediaMixAndNewMixListAdapter2.getClass();
            MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter3 = ((C2186171AaS) aLambdaS982S0100000_46.l0).C;
            if (mediaMixAndNewMixListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
            } else {
                mediaMixAndNewMixListAdapter = mediaMixAndNewMixListAdapter3;
            }
            mediaMixAndNewMixListAdapter.resetLoadMoreState();
        } else {
            MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter4 = ((C2186171AaS) aLambdaS982S0100000_46.l0).C;
            if (mediaMixAndNewMixListAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
                mediaMixAndNewMixListAdapter4 = null;
            }
            mediaMixAndNewMixListAdapter4.getClass();
            MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter5 = ((C2186171AaS) aLambdaS982S0100000_46.l0).C;
            if (mediaMixAndNewMixListAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
            } else {
                mediaMixAndNewMixListAdapter = mediaMixAndNewMixListAdapter5;
            }
            mediaMixAndNewMixListAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String string;
        String string2;
        String string3;
        MediaMixAndNewMixState viewModel = (MediaMixAndNewMixState) obj;
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Bundle arguments = ((C2186171AaS) aLambdaS982S0100000_46.l0).getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        Bundle arguments2 = ((C2186171AaS) aLambdaS982S0100000_46.l0).getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("enter_method")) == null) {
            string2 = "";
        }
        Bundle arguments3 = ((C2186171AaS) aLambdaS982S0100000_46.l0).getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("search_keyword")) != null) {
            str = string3;
        }
        return viewModel.copy(string, string2, str, viewModel.listState, viewModel.lastSeenMix);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String string;
        String string2;
        String string3;
        MediaMixState viewModel = (MediaMixState) obj;
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Bundle arguments = ((C2186171AaS) aLambdaS982S0100000_46.l0).getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        Bundle arguments2 = ((C2186171AaS) aLambdaS982S0100000_46.l0).getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("enter_method")) == null) {
            string2 = "";
        }
        Bundle arguments3 = ((C2186171AaS) aLambdaS982S0100000_46.l0).getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("search_keyword")) != null) {
            str = string3;
        }
        return viewModel.copy(string, string2, str, viewModel.listState, viewModel.lastSeenMix);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String string;
        String string2;
        String string3;
        PlayletState viewModel = (PlayletState) obj;
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Bundle arguments = ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        Bundle arguments2 = ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("enter_method")) == null) {
            string2 = "";
        }
        Bundle arguments3 = ((MediaPlayletListFragment) aLambdaS982S0100000_46.l0).getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("search_keyword")) != null) {
            str = string3;
        }
        return viewModel.copy(string, string2, str, viewModel.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair pair = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(pair, "pair");
        ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).H = ((Number) pair.getFirst()).intValue();
        ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).I = ((Number) pair.getSecond()).intValue();
        ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).N = (r2.H * 1.0f) / r2.K;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        boolean z;
        Aweme aweme = (Aweme) obj;
        InterfaceC2201071AyU type = (InterfaceC2201071AyU) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(type, "type");
        if (LiveCardUtilsForJingXuan.LIZJ(aweme)) {
            Context context = ((C0ME3) aLambdaS982S0100000_46.l0).getContext();
            MLChannelDislikeVM mLChannelDislikeVM = (MLChannelDislikeVM) ViewModelProviders.of(((C0ME3) aLambdaS982S0100000_46.l0).getFragment()).get(MLChannelDislikeVM.class);
            final String key = type.getKey();
            final int value = type.getValue();
            final String label = type.getLabel();
            C1ANM c1anm = new C1ANM(key, value, label) { // from class: X.1AyT
                public final String a;
                public final int b;
                public final String c;

                @Override // X.C1ANM
                public final String getKey() {
                    return this.a;
                }

                @Override // X.C1ANM
                public final String getLabel() {
                    return this.c;
                }

                @Override // X.C1ANM
                public final int getValue() {
                    return this.b;
                }

                {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(label, "label");
                    this.a = key;
                    this.b = value;
                    this.c = label;
                }
            };
            ((C0ME3) aLambdaS982S0100000_46.l0).getDataContext().indexOf(aweme);
            FeedDislikeParam feedDislikeParam = new FeedDislikeParam(aweme, c1anm);
            feedDislikeParam.LIZLLL = "homepage_mediumvideo";
            mLChannelDislikeVM.Yk1(context, feedDislikeParam, new C2201051AyS((C0ME3) aLambdaS982S0100000_46.l0));
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$109(kotlin.jvm.internal.ALambdaS982S0100000_46 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            com.bytedance.jedi.arch.BaseJediView r11 = (com.bytedance.jedi.arch.BaseJediView) r11
            kotlin.Unit r12 = (kotlin.Unit) r12
            java.lang.String r0 = "$this$subscribeEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.Object r0 = r10.l0
            X.1AM0 r0 = (X.C1AM0) r0
            X.1AKk r0 = r0.LLJJIJIL()
            androidx.core.util.Pair r6 = r0.getPlayBoundary()
            java.lang.String r0 = "getPlayBoundary(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            java.lang.Object r0 = r10.l0
            X.1AM0 r0 = (X.C1AM0) r0
            X.1AM3 r0 = r0.c
            if (r0 == 0) goto L6b
            boolean r1 = r0.LJIIJ()
            r0 = 1
            if (r1 != r0) goto L6b
        L2e:
            r5 = 0
            r2 = 0
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r10.l0
            X.1AM0 r0 = (X.C1AM0) r0
            com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel r0 = r0.i
            if (r0 != 0) goto L41
            java.lang.String r0 = "videoEditViewModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L41:
            java.util.List r1 = r0.bl1()
            java.lang.String r0 = "getOriginVideoList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r4 = r1.iterator()
            r8 = 0
        L50:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r1 = r4.next()
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r1 = (com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment) r1
            boolean r0 = r1.j
            if (r0 != 0) goto L50
            long r6 = r1.LJ()
            long r0 = r1.LJIIIIZZ()
            long r6 = r6 - r0
            long r8 = r8 + r6
            goto L50
        L6b:
            r0 = 0
            goto L2e
        L6d:
            androidx.core.util.Pair r6 = new androidx.core.util.Pair
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            r6.<init>(r1, r0)
        L7a:
            java.lang.Object r0 = r10.l0
            X.1AM0 r0 = (X.C1AM0) r0
            com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter r0 = r0.LLJJIJIIJIL()
            r0.LJIIL(r6)
            java.lang.Object r0 = r10.l0
            X.1AM0 r0 = (X.C1AM0) r0
            com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel r4 = r0.j
            if (r4 != 0) goto L93
            java.lang.String r0 = "veVideoCutterViewModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r4 = r5
        L93:
            X.1AKc r1 = new X.1AKc
            F r0 = r6.first
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L9f
            long r2 = r0.longValue()
        L9f:
            com.ss.android.vesdk.VEEditor$SEEK_MODE r0 = com.ss.android.vesdk.VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek
            r1.<init>(r2, r0, r5)
            r4.Yk1(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS982S0100000_46.invoke$109(kotlin.jvm.internal.ALambdaS982S0100000_46, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        C1AM3 c1am3;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        CutVideoEditViewModel cutVideoEditViewModel = ((C2182241ALz) aLambdaS982S0100000_46.l0).v;
        CutVideoSpeedViewModel cutVideoSpeedViewModel = null;
        if (cutVideoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel = null;
        }
        if (cutVideoEditViewModel.a == 2) {
            ((C2182241ALz) aLambdaS982S0100000_46.l0).G = zBooleanValue;
        } else {
            ((C2182241ALz) aLambdaS982S0100000_46.l0).F = zBooleanValue;
        }
        if (!zBooleanValue || ((c1am3 = ((C2182241ALz) aLambdaS982S0100000_46.l0).b) != null && c1am3.LJIIJ())) {
            CutVideoSpeedViewModel cutVideoSpeedViewModel2 = ((C2182241ALz) aLambdaS982S0100000_46.l0).s;
            if (cutVideoSpeedViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
            } else {
                cutVideoSpeedViewModel = cutVideoSpeedViewModel2;
            }
            cutVideoSpeedViewModel.dl1(false);
        } else {
            CutVideoSpeedViewModel cutVideoSpeedViewModel3 = ((C2182241ALz) aLambdaS982S0100000_46.l0).s;
            if (cutVideoSpeedViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
                cutVideoSpeedViewModel3 = null;
            }
            C1AL9 c1al9 = ((C2182241ALz) aLambdaS982S0100000_46.l0).e;
            if (c1al9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewEditCallback");
                c1al9 = null;
            }
            RecordingSpeed recordingSpeedLIZIZ = C2182331AMi.LIZIZ(c1al9.LLIFFJFJJ().getCurrentSpeed());
            Intrinsics.checkNotNullExpressionValue(recordingSpeedLIZIZ, "fromValue(...)");
            cutVideoSpeedViewModel3.cl1(recordingSpeedLIZIZ);
            CutVideoSpeedViewModel cutVideoSpeedViewModel4 = ((C2182241ALz) aLambdaS982S0100000_46.l0).s;
            if (cutVideoSpeedViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
            } else {
                cutVideoSpeedViewModel = cutVideoSpeedViewModel4;
            }
            cutVideoSpeedViewModel.dl1(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        FrameLayout frameLayout = ((C1AM1) aLambdaS982S0100000_46.l0).f;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlLayout");
            frameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin += iIntValue;
        FrameLayout frameLayout3 = ((C1AM1) aLambdaS982S0100000_46.l0).f;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlLayout");
            frameLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams2);
        FrameLayout frameLayout4 = ((C1AM1) aLambdaS982S0100000_46.l0).e;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
            frameLayout4 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = frameLayout4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.bottomMargin += iIntValue;
        FrameLayout frameLayout5 = ((C1AM1) aLambdaS982S0100000_46.l0).e;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
            frameLayout5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout5, layoutParams4);
        CutVideoSpeedViewModel cutVideoSpeedViewModel = ((C1AM1) aLambdaS982S0100000_46.l0).f4569m;
        if (cutVideoSpeedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
            cutVideoSpeedViewModel = null;
        }
        C1AM1 c1am1 = (C1AM1) aLambdaS982S0100000_46.l0;
        FrameLayout frameLayout6 = c1am1.e;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
        } else {
            frameLayout2 = frameLayout6;
        }
        ViewGroup.LayoutParams layoutParams5 = frameLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((LiveData) cutVideoSpeedViewModel.c.getValue()).setValue(Float.valueOf(c1am1.LLJJIJIIJIL(((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        int curPosition;
        int curPosition2;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        CutVideoViewModel cutVideoViewModel = ((CutVideoRootScene) aLambdaS982S0100000_46.l0).g;
        CutVideoTitleBarViewModel cutVideoTitleBarViewModel = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            CutVideoMultiBottomScene cutVideoMultiBottomSceneLLJLLIL = ((CutVideoRootScene) aLambdaS982S0100000_46.l0).LLJLLIL();
            C1AM3 c1am3 = cutVideoMultiBottomSceneLLJLLIL.a;
            if (c1am3 != null) {
                C0S1H c0s1h = c1am3.LIZJ.LIZ;
                if (c0s1h != null) {
                    curPosition2 = c0s1h.getCurPosition();
                } else {
                    curPosition2 = 0;
                }
                c1am3.LJIILL = curPosition2;
            }
            C1AM3 c1am32 = cutVideoMultiBottomSceneLLJLLIL.a;
            if (c1am32 != null) {
                C1AML c1aml = c1am32.LIZ;
                if (c1aml == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
                    c1aml = null;
                }
                StickPointMobEventHelper.LJIILIIL(c1aml.getCurSelectMusic(), c1am32.LJII(), c1am32.LJIIIZ, c1am32.LJIIJ(), c1am32.LJIIIIZZ, c1am32.LJIIZILJ, c1am32.LJIJ);
                C0S1H c0s1h2 = c1am32.LIZJ.LIZ;
                if (c0s1h2 != null) {
                    curPosition = c0s1h2.getCurPosition();
                } else {
                    curPosition = 0;
                }
                c1am32.LJIILL = curPosition;
            }
        } else {
            VideoEditViewModel videoEditViewModel = ((CutVideoRootScene) aLambdaS982S0100000_46.l0).h;
            if (videoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel = null;
            }
            List<VideoSegment> listBl1 = videoEditViewModel.bl1();
            CutVideoRootScene cutVideoRootScene = (CutVideoRootScene) aLambdaS982S0100000_46.l0;
            StickPointMobEventHelper.LJIIJJI(cutVideoRootScene.r, listBl1, cutVideoRootScene.s);
        }
        CutVideoTitleBarViewModel cutVideoTitleBarViewModel2 = ((CutVideoRootScene) aLambdaS982S0100000_46.l0).i;
        if (cutVideoTitleBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
        } else {
            cutVideoTitleBarViewModel = cutVideoTitleBarViewModel2;
        }
        cutVideoTitleBarViewModel.cl1(false);
        ((CutVideoRootScene) aLambdaS982S0100000_46.l0).n = System.currentTimeMillis();
        if (((CutVideoRootScene) aLambdaS982S0100000_46.l0).LLIFFJFJJ() instanceof VEVideoEditViewV2) {
            VECutVideoPresenter vECutVideoPresenterLLJLLL = ((CutVideoRootScene) aLambdaS982S0100000_46.l0).LLJLLL();
            androidx.core.util.Pair<Long, Long> playBoundary = ((CutVideoRootScene) aLambdaS982S0100000_46.l0).LLIFFJFJJ().getPlayBoundary();
            Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
            vECutVideoPresenterLLJLLL.LJIIL(playBoundary);
        }
        ((CutVideoRootScene) aLambdaS982S0100000_46.l0).LLJJJ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        ConcurrentHashMap<String, InterfaceC2186311Aag> concurrentHashMap;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        List<ProfileNaviStuffDataModel> listLIZ;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0;
        if (zBooleanValue) {
            TextView textView = (TextView) profileNaviEditorFragment._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061615));
            textView.setClickable(false);
        } else {
            profileNaviEditorFragment.getEditorViewModel().getClass();
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZIZ) != null) {
                loop0: for (Map.Entry<String, InterfaceC2186311Aag> entry : concurrentHashMap.entrySet()) {
                    String extra = entry.getValue().LIZ().getExtra();
                    if (extra != null && extra.length() != 0 && 0 == 0) {
                        try {
                            JsonElement jsonElement2 = new JsonParser().parse(extra);
                            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("icon_limited")) != null && (asString = jsonElement.getAsString()) != null && asString.length() > 0) {
                                InterfaceC2186311Aag value = entry.getValue();
                                C963230b42 userStuffResponse = profileNaviEditorFragment.getNaviViewModel().Yk1(profileNaviEditorFragment).getUserStuffResponse();
                                if (userStuffResponse != null && (listLIZ = userStuffResponse.LIZ()) != null) {
                                    Iterator<T> it = listLIZ.iterator();
                                    while (it.hasNext()) {
                                        if (Intrinsics.areEqual(value.getKey(), ((ProfileNaviStuffDataModel) it.next()).getName())) {
                                            break;
                                        }
                                    }
                                }
                                profileNaviEditorFragment.getEditorViewModel().Jl1();
                                break;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ed.pro116", "issum3ef", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                TextView textView2 = (TextView) profileNaviEditorFragment._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.__res_0x7f061612));
                textView2.setClickable(true);
            } else {
                TextView textView22 = (TextView) profileNaviEditorFragment._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
                textView22.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView22.getResources(), R.color.__res_0x7f061612));
                textView22.setClickable(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        Long uid;
        String strLJJLIIIJLJLI;
        int version;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null) {
            ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS982S0100000_46.l0;
            ProfileNaviEditorViewModel editorViewModel = profileNaviEditorFragment.getEditorViewModel();
            FragmentActivity fragmentActivityRequireActivity = profileNaviEditorFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (editorViewModel.Yk1(fragmentActivityRequireActivity).isClosePageAfterDone()) {
                ProfileNaviViewModel naviViewModel = profileNaviEditorFragment.getNaviViewModel();
                FragmentActivity fragmentActivityRequireActivity2 = profileNaviEditorFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                ProfileNaviUserConfigureModel selfUserConfig = naviViewModel.Yk1(fragmentActivityRequireActivity2).getSelfUserConfig();
                if (selfUserConfig != null && (uid = selfUserConfig.getUid()) != null) {
                    long jLongValue = uid.longValue();
                    Context contextRequireContext = profileNaviEditorFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    String path = new URI(C2186711AbK.LIZIZ(contextRequireContext, ((NaviRenderView) profileNaviEditorFragment._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LIZJ(str), jLongValue)).getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    ProfileNaviEditorState profileNaviEditorStateYk1 = profileNaviEditorFragment.getEditorViewModel().Yk1(profileNaviEditorFragment);
                    ProfileNaviPublishState profileNaviPublishStateYk1 = profileNaviEditorFragment.xV().Yk1(profileNaviEditorFragment);
                    String emotionIconUrl = profileNaviPublishStateYk1.getEmotionIconUrl();
                    String emotionText = profileNaviPublishStateYk1.getEmotionText();
                    ProfileNaviUserConfigUpdaterResponse userConfig = profileNaviEditorStateYk1.getUserConfig();
                    if (userConfig == null || (strLJJLIIIJLJLI = userConfig.LJJLIIIJLJLI()) == null) {
                        strLJJLIIIJLJLI = "";
                    }
                    ProfileNaviUserConfigUpdaterResponse userConfig2 = profileNaviEditorStateYk1.getUserConfig();
                    if (userConfig2 != null) {
                        version = userConfig2.getVersion();
                    } else {
                        version = 0;
                    }
                    ProfileNaviViewModel naviViewModel2 = profileNaviEditorFragment.getNaviViewModel();
                    FragmentActivity fragmentActivityRequireActivity3 = profileNaviEditorFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                    ProfileNaviService.LIZ.notifyAndClear(new ResultData(strLJJLIIIJLJLI, version, path, emotionIconUrl, emotionText, naviViewModel2.Yk1(fragmentActivityRequireActivity3).isFirstCreate(), profileNaviEditorStateYk1.getUpdateConfigTime()));
                    FragmentActivity activity = profileNaviEditorFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ProfileNaviViewModel naviViewModel = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getNaviViewModel();
            FragmentActivity fragmentActivityRequireActivity = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            List<UserStruct> users = naviViewModel.Yk1(fragmentActivityRequireActivity).getUsers();
            ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModelWV = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).wV();
            FragmentActivity fragmentActivityRequireActivity2 = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            List list = CollectionsKt___CollectionsKt.toList(profileNaviMultipleRolesViewModelWV.Yk1(fragmentActivityRequireActivity2).getSelectedRoles());
            if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.minus(users, users.get(0)), list)) {
                ProfileNaviViewModel naviViewModel2 = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getNaviViewModel();
                List users2 = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(users.get(0)), (Iterable) list);
                naviViewModel2.getClass();
                Intrinsics.checkNotNullParameter(users2, "users");
                naviViewModel2.cl1(((ProfileNaviState) naviViewModel2.getState()).getAutoSwitchAvatar(), null, users2, null);
                ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModelWV2 = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).wV();
                FragmentActivity fragmentActivityRequireActivity3 = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).wV().ul1(profileNaviMultipleRolesViewModelWV2.Yk1(fragmentActivityRequireActivity3).getAllActions());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String str;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().ul1().getClass();
        if (effectChannelResponse != null) {
            C2186491Aay c2186491Aay = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).f7821m;
            if (c2186491Aay != null) {
                str = c2186491Aay.LJFF;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "type_empty")) {
                List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().ul1().LIZ.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((ArrayList) C2187031Abq.LIZIZ((ProfileNaviUserConfigureModel) it.next())).iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Iterator<T> it3 = allCategoryEffects.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object next2 = it3.next();
                                if (Intrinsics.areEqual(((Effect) next2).getName(), next)) {
                                    if (next2 != null) {
                                        arrayList.add(next2);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).getEditorViewModel().cl1(effectChannelResponse, arrayList)) {
                    SpinnerProgressDialog spinnerProgressDialogVV = ((ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0).vV();
                    if (spinnerProgressDialogVV != null) {
                        spinnerProgressDialogVV.startLoading(99, 4000L, null);
                    }
                } else {
                    ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment = (ProfileNaviMultipleRolesFragment) aLambdaS982S0100000_46.l0;
                    profileNaviMultipleRolesFragment.l = "type_small_logo";
                    C2186491Aay c2186491Aay2 = profileNaviMultipleRolesFragment.f7821m;
                    if (c2186491Aay2 != null) {
                        c2186491Aay2.LIZJ(null, "type_small_logo");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        String strLJJLIIIJLJLI;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        int version = 0;
        if (it.length() > 0) {
            ProfileNaviPublishFragment profileNaviPublishFragment = (ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0;
            ProfileNaviEditorState profileNaviEditorStateYk1 = profileNaviPublishFragment.getEditorViewModel().Yk1(profileNaviPublishFragment);
            ProfileNaviPublishState profileNaviPublishStateYk1 = profileNaviPublishFragment.uV().Yk1(profileNaviPublishFragment);
            String emotionIconUrl = profileNaviPublishStateYk1.getEmotionIconUrl();
            String emotionText = profileNaviPublishStateYk1.getEmotionText();
            ProfileNaviUserConfigUpdaterResponse userConfig = profileNaviEditorStateYk1.getUserConfig();
            if (userConfig == null || (strLJJLIIIJLJLI = userConfig.LJJLIIIJLJLI()) == null) {
                strLJJLIIIJLJLI = "";
            }
            String avatarPicLocalPath = profileNaviPublishStateYk1.getAvatarPicLocalPath();
            ProfileNaviUserConfigUpdaterResponse userConfig2 = profileNaviEditorStateYk1.getUserConfig();
            if (userConfig2 != null) {
                version = userConfig2.getVersion();
            }
            ProfileNaviViewModel naviViewModel = profileNaviPublishFragment.getNaviViewModel();
            FragmentActivity fragmentActivityRequireActivity = profileNaviPublishFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ProfileNaviService.LIZ.notifyAndClear(new ResultData(strLJJLIIIJLJLI, version, avatarPicLocalPath, emotionIconUrl, emotionText, naviViewModel.Yk1(fragmentActivityRequireActivity).isFirstCreate(), profileNaviEditorStateYk1.getUpdateConfigTime()));
            if (!((ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0).r) {
                C2186281Aad.LIZ("发布页拍照完成");
                ProfileNaviPublishFragment profileNaviPublishFragment2 = (ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0;
                if (profileNaviPublishFragment2.l) {
                    profileNaviPublishFragment2.BV();
                }
                ((ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0).zV();
                ((ProfileNaviPublishFragment) aLambdaS982S0100000_46.l0).vV();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$43(kotlin.jvm.internal.ALambdaS982S0100000_46 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            com.bytedance.jedi.arch.IdentitySubscriber r5 = (com.bytedance.jedi.arch.IdentitySubscriber) r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "$this$selectSubscribe"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 == 0) goto L8a
            java.lang.Object r3 = r4.l0
            com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment r3 = (com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment) r3
            int r0 = r6.length()
            if (r0 <= 0) goto L73
            java.lang.String r0 = "发布页placeHolder key获取完成"
            X.C2186281Aad.LIZ(r0)
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel r1 = r3.getNaviViewModel()
            androidx.fragment.app.FragmentActivity r0 = r3.requireActivity()
            java.lang.String r5 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.bytedance.jedi.arch.State r0 = r1.Yk1(r0)
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState r0 = (com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState) r0
            com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel r0 = r0.getSelfUserConfig()
            if (r0 == 0) goto L8a
            java.lang.Long r0 = r0.getUid()
            if (r0 == 0) goto L8a
            long r1 = r0.longValue()
            android.content.Context r4 = r3.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r0 = 2131397315(0x7f0a8ac3, float:1.8415396E38)
            android.view.View r0 = r3._$_findCachedViewById(r0)
            com.bytedance.ies.ui_for_d.view.customView.NaviRenderView r0 = (com.bytedance.ies.ui_for_d.view.customView.NaviRenderView) r0
            android.graphics.Bitmap r0 = r0.LIZJ(r6)
            java.lang.String r0 = X.C2186711AbK.LIZIZ(r4, r0, r1)
            r3.e = r0
            com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel r1 = r3.getEditorViewModel()
            androidx.fragment.app.FragmentActivity r0 = r3.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.bytedance.jedi.arch.State r0 = r1.Yk1(r0)
            com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState r0 = (com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState) r0
            boolean r0 = r0.isEditorFinish()
            if (r0 == 0) goto L73
            r3.wV()
        L73:
            X.1Abr r0 = X.C2186741AbN.LIZJ
            if (r0 == 0) goto L7d
            X.1Aag r0 = r0.LIZJ()
            if (r0 != 0) goto L8a
        L7d:
            boolean r0 = r3.l
            if (r0 == 0) goto L84
            r3.BV()
        L84:
            r3.zV()
            r3.vV()
        L8a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS982S0100000_46.invoke$43(kotlin.jvm.internal.ALambdaS982S0100000_46, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$44(kotlin.jvm.internal.ALambdaS982S0100000_46 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            com.bytedance.jedi.arch.IdentitySubscriber r5 = (com.bytedance.jedi.arch.IdentitySubscriber) r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "$this$selectSubscribe"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 == 0) goto L8a
            java.lang.Object r3 = r4.l0
            com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment r3 = (com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment) r3
            int r0 = r6.length()
            if (r0 <= 0) goto L73
            java.lang.String r0 = "发布页带心情placeHolder key获取完成"
            X.C2186281Aad.LIZ(r0)
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel r1 = r3.getNaviViewModel()
            androidx.fragment.app.FragmentActivity r0 = r3.requireActivity()
            java.lang.String r5 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.bytedance.jedi.arch.State r0 = r1.Yk1(r0)
            com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState r0 = (com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState) r0
            com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel r0 = r0.getSelfUserConfig()
            if (r0 == 0) goto L8a
            java.lang.Long r0 = r0.getUid()
            if (r0 == 0) goto L8a
            long r1 = r0.longValue()
            android.content.Context r4 = r3.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r0 = 2131397315(0x7f0a8ac3, float:1.8415396E38)
            android.view.View r0 = r3._$_findCachedViewById(r0)
            com.bytedance.ies.ui_for_d.view.customView.NaviRenderView r0 = (com.bytedance.ies.ui_for_d.view.customView.NaviRenderView) r0
            android.graphics.Bitmap r0 = r0.LIZJ(r6)
            java.lang.String r0 = X.C2186711AbK.LIZIZ(r4, r0, r1)
            r3.d = r0
            com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel r1 = r3.getEditorViewModel()
            androidx.fragment.app.FragmentActivity r0 = r3.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.bytedance.jedi.arch.State r0 = r1.Yk1(r0)
            com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState r0 = (com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState) r0
            boolean r0 = r0.isEditorFinish()
            if (r0 == 0) goto L73
            r3.wV()
        L73:
            X.1Abr r0 = X.C2186741AbN.LIZJ
            if (r0 == 0) goto L8a
            X.1Aag r0 = r0.LIZJ()
            if (r0 == 0) goto L8a
            boolean r0 = r3.l
            if (r0 == 0) goto L84
            r3.BV()
        L84:
            r3.zV()
            r3.vV()
        L8a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS982S0100000_46.invoke$44(kotlin.jvm.internal.ALambdaS982S0100000_46, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        InterfaceC1370120leJ ratio = (InterfaceC1370120leJ) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: cut ratio recyclerview click index:");
        sb.append(iIntValue);
        sb.append(", ratioParams:");
        sb.append(ratio);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        ImageAdjustmentView imageAdjustmentViewLLJJJIL = ((ImageAdjustScene) aLambdaS982S0100000_46.l0).LLJJJIL();
        if (imageAdjustmentViewLLJJJIL != null) {
            imageAdjustmentViewLLJJJIL.LIZIZ(ratio, true, true);
        }
        ImageAdjustScene imageAdjustScene = (ImageAdjustScene) aLambdaS982S0100000_46.l0;
        BaseJediView.DefaultImpls.LJIJ(imageAdjustScene, imageAdjustScene.LLJJJ(), new ALambdaS91S0201000_46(ratio, iIntValue, (ImageAdjustScene) aLambdaS982S0100000_46.l0, 0));
        if (ratio.getRatio() == 0.5625f) {
            ImageAdjustScene imageAdjustScene2 = (ImageAdjustScene) aLambdaS982S0100000_46.l0;
            if (imageAdjustScene2.r) {
                CreativeStyleToastFactory.LIZJ(imageAdjustScene2.requireApplicationContext(), C739390Ssg.LIZJ(R.string.__res_0x7f1107cf));
                C1AOU c1aou = ((ImageAdjustScene) aLambdaS982S0100000_46.l0).h;
                if (c1aou.LIZ.getInt("av_image_adjust_full_screen_warning_toast", 1) <= 3) {
                    Keva keva = c1aou.LIZ;
                    keva.storeInt("av_image_adjust_full_screen_warning_toast", keva.getInt("av_image_adjust_full_screen_warning_toast", 1) + 1);
                }
                ((ImageAdjustScene) aLambdaS982S0100000_46.l0).r = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        JediTripeEvent jediTripeEvent = (JediTripeEvent) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (jediTripeEvent != null) {
            Triple triplePeekContent = jediTripeEvent.peekContent();
            ((ImageAdjustScene) aLambdaS982S0100000_46.l0).LLJLLIL();
            final String originPath = (String) triplePeekContent.getSecond();
            int selectedIndex = ((ImageAdjustInfo) triplePeekContent.getThird()).getSelectedIndex();
            PinchImageView pinchImageViewLLJJL = ((ImageAdjustScene) aLambdaS982S0100000_46.l0).LLJJL();
            if (pinchImageViewLLJJL != null) {
                pinchImageViewLLJJL.k = true;
                pinchImageViewLLJJL.invalidate();
            }
            ImageAdjustmentView imageAdjustmentViewLLJJJIL = ((ImageAdjustScene) aLambdaS982S0100000_46.l0).LLJJJIL();
            if (imageAdjustmentViewLLJJJIL != null) {
                imageAdjustmentViewLLJJJIL.p = true;
                imageAdjustmentViewLLJJJIL.invalidate();
            }
            ((ImageAdjustScene) aLambdaS982S0100000_46.l0).i.LJJIJIIJIL(selectedIndex);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageAdjust: adjust new image, path:");
            sb.append(originPath);
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
            final PinchImageView pinchImageViewLLJJL2 = ((ImageAdjustScene) aLambdaS982S0100000_46.l0).LLJJL();
            if (pinchImageViewLLJJL2 != null) {
                final ALambdaS143S0101000_46 aLambdaS143S0101000_46 = new ALambdaS143S0101000_46((ImageAdjustScene) aLambdaS982S0100000_46.l0, selectedIndex, 2);
                Intrinsics.checkNotNullParameter(originPath, "originPath");
                Task.callInBackground(new Callable() { // from class: X.1AOk
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ImageAdjust: start resizeBitmapToContainerWidth, path:");
                        sb2.append(originPath);
                        C1G59.LJIILIIL(c1776250wDM2, StringBuilderCache.release(sb2));
                        ImgResizer imgResizer = pinchImageViewLLJJL2.l;
                        if (imgResizer != null && Intrinsics.areEqual(originPath, imgResizer.LIZ)) {
                            ImgResizer imgResizer2 = pinchImageViewLLJJL2.l;
                            if (imgResizer2 != null) {
                                return imgResizer2.LJI;
                            }
                            return null;
                        }
                        PinchImageView pinchImageView = pinchImageViewLLJJL2;
                        pinchImageView.k = true;
                        pinchImageView.invalidate();
                        PinchImageView pinchImageView2 = pinchImageViewLLJJL2;
                        ImgResizer.Builder builder = new ImgResizer.Builder();
                        builder.LIZIZ = UIUtils.getScreenWidth(pinchImageViewLLJJL2.getContext());
                        String originPath2 = originPath;
                        Intrinsics.checkNotNullParameter(originPath2, "originPath");
                        builder.LIZ = originPath2;
                        ImgResizer imgResizer3 = new ImgResizer(builder);
                        imgResizer3.LIZ();
                        pinchImageView2.l = imgResizer3;
                        ImgResizer imgResizer4 = pinchImageViewLLJJL2.l;
                        if (imgResizer4 != null) {
                            return imgResizer4.LJI;
                        }
                        return null;
                    }
                }).continueWith(new Continuation() { // from class: X.02hV
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        Object result = task.getResult();
                        Intrinsics.checkNotNull(result, "null cannot be cast to non-null type android.graphics.Bitmap");
                        aLambdaS143S0101000_46.invoke(result);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$86(kotlin.jvm.internal.ALambdaS982S0100000_46 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            java.lang.Number r6 = (java.lang.Number) r6
            float r1 = r6.floatValue()
            java.lang.Number r7 = (java.lang.Number) r7
            float r4 = r7.floatValue()
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntrySinglePanelEditExp.LIZ()
            if (r0 == 0) goto L45
            com.bytedance.keva.Keva r0 = X.C2207481BLb.LIZ
            boolean r0 = X.C2207481BLb.LJIIIIZZ()
            if (r0 != 0) goto L45
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r3 = r0.B
            if (r3 == 0) goto L31
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r4)
            r2.<init>(r1, r0)
            r3.t4 = r2
        L31:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.B
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.u4
            if (r1 == 0) goto L42
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
        L42:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp.LIZJ()
            if (r0 == 0) goto L8b
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp.LIZ()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.B
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus> r1 = r0.p4
            if (r1 == 0) goto L62
            com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus r0 = com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus.DEFAULT
            r1.postValue(r0)
        L62:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp.LIZIZ()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.B
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus> r1 = r0.q4
            if (r1 == 0) goto L79
            com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus r0 = com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus.DEFAULT
            r1.postValue(r0)
        L79:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.B
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.o4
            if (r1 == 0) goto L42
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            goto L42
        L8b:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.B
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r3 = r0.k5
            if (r3 == 0) goto L42
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r4)
            r2.<init>(r1, r0)
            r3.postValue(r2)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS982S0100000_46.invoke$86(kotlin.jvm.internal.ALambdaS982S0100000_46, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.1AY6] */
    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) throws JSONException, Resources.NotFoundException {
        LynxBindCardCallbackData lynxBindCardCallbackData;
        String orderNumber;
        String memberBizOrderNo;
        String activityId;
        String promotionBizCode;
        RedPacketPromotionInfo redPacketPromotionInfoLJJLIIIJLLLLLLLZ;
        RedPacketInfo redPacketInfo;
        ((Number) obj).intValue();
        String groupNo = null;
        try {
            lynxBindCardCallbackData = (LynxBindCardCallbackData) GsonUtil.LJ(LynxBindCardCallbackData.class, (String) obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailHeaderViewHolder$gotoBindCard$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            lynxBindCardCallbackData = null;
        }
        C1AY4 c1ay4 = ((RedPacketSpringDetailHeaderViewHolder) aLambdaS982S0100000_46.l0).y;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            orderNumber = redPacketInfo.getOrderNumber();
        } else {
            orderNumber = null;
        }
        if (lynxBindCardCallbackData != null) {
            memberBizOrderNo = lynxBindCardCallbackData.getMemberBizOrderNo();
        } else {
            memberBizOrderNo = null;
        }
        RedPacketDetailResponse value = ((RedPacketSpringDetailHeaderViewHolder) aLambdaS982S0100000_46.l0).G2().ql1().getValue();
        if (value != null && (redPacketPromotionInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null) {
            activityId = redPacketPromotionInfoLJJLIIIJLLLLLLLZ.getActivityId();
            promotionBizCode = redPacketPromotionInfoLJJLIIIJLLLLLLLZ.getPromotionBizCode();
            groupNo = redPacketPromotionInfoLJJLIIIJLLLLLLLZ.getGroupNo();
        } else {
            activityId = null;
            promotionBizCode = null;
        }
        if (lynxBindCardCallbackData != null && lynxBindCardCallbackData.isSuccess()) {
            if (orderNumber != null && (!StringsKt__StringsKt.isBlank(orderNumber)) && memberBizOrderNo != null && (!StringsKt__StringsKt.isBlank(memberBizOrderNo)) && activityId != null && (!StringsKt__StringsKt.isBlank(activityId)) && promotionBizCode != null && (!StringsKt__StringsKt.isBlank(promotionBizCode)) && groupNo != null && (!StringsKt__StringsKt.isBlank(groupNo))) {
                TransferPaymentUtils.LJIIIZ(((RedPacketSpringDetailHeaderViewHolder) aLambdaS982S0100000_46.l0).w2(), true);
                final C1AY9 c1ay9 = new C1AY9(orderNumber, memberBizOrderNo, activityId, promotionBizCode, groupNo);
                final RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder = (RedPacketSpringDetailHeaderViewHolder) aLambdaS982S0100000_46.l0;
                final ?? r1 = new C1AYA<RedPacketQueryLotteryResultResponse>() { // from class: X.1AY6
                    @Override // X.C1AYA
                    public final void onResult(RedPacketQueryLotteryResultResponse redPacketQueryLotteryResultResponse) throws JSONException, Resources.NotFoundException {
                        QueryLotteryResult queryLotteryResultLJJLIIIJLJLI;
                        final Long lValueOf;
                        RedPacketQueryLotteryResultResponse redPacketQueryLotteryResultResponse2 = redPacketQueryLotteryResultResponse;
                        TransferPaymentUtils.LJIIIZ(redPacketSpringDetailHeaderViewHolder.w2(), false);
                        if (redPacketQueryLotteryResultResponse2 != null && (queryLotteryResultLJJLIIIJLJLI = redPacketQueryLotteryResultResponse2.LJJLIIIJLJLI()) != null && queryLotteryResultLJJLIIIJLJLI.isValid()) {
                            final String message = null;
                            if (1 != 0) {
                                final RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder2 = redPacketSpringDetailHeaderViewHolder;
                                RedPacketDetailResponse value2 = redPacketSpringDetailHeaderViewHolder2.G2().ql1().getValue();
                                if (value2 != null) {
                                    value2.LJLJJL(redPacketQueryLotteryResultResponse2.LJJLIIIJLJLI());
                                }
                                QueryLotteryResult queryLotteryResultLJJLIIIJLJLI2 = redPacketQueryLotteryResultResponse2.LJJLIIIJLJLI();
                                if (queryLotteryResultLJJLIIIJLJLI2 != null && queryLotteryResultLJJLIIIJLJLI2.isSucceed()) {
                                    QueryLotteryResult queryLotteryResultLJJLIIIJLJLI3 = redPacketQueryLotteryResultResponse2.LJJLIIIJLJLI();
                                    if (queryLotteryResultLJJLIIIJLJLI3 != null) {
                                        lValueOf = Long.valueOf(queryLotteryResultLJJLIIIJLJLI3.getAmount());
                                    } else {
                                        lValueOf = null;
                                    }
                                    QueryLotteryResult queryLotteryResultLJJLIIIJLJLI4 = redPacketQueryLotteryResultResponse2.LJJLIIIJLJLI();
                                    if (queryLotteryResultLJJLIIIJLJLI4 != null) {
                                        message = queryLotteryResultLJJLIIIJLJLI4.getMessage();
                                    }
                                    redPacketSpringDetailHeaderViewHolder2.K2();
                                    TimonTransmit.android_view_View_postDelayed((View) redPacketSpringDetailHeaderViewHolder2.c.getValue(), new Runnable() { // from class: X.1AY3
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            long jLongValue;
                                            long curUserReceivedAmount;
                                            RedPacketInfo redPacketInfo2;
                                            RedPacketInfo redPacketInfo3;
                                            TextView textView = (TextView) redPacketSpringDetailHeaderViewHolder2.l.getValue();
                                            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                                            Long l = lValueOf;
                                            long curUserRewardAmount = 0;
                                            if (l != null) {
                                                jLongValue = l.longValue();
                                            } else {
                                                jLongValue = 0;
                                            }
                                            C1AY4 c1ay42 = redPacketSpringDetailHeaderViewHolder2.y;
                                            if (c1ay42 != null && (redPacketInfo3 = c1ay42.LIZ) != null) {
                                                curUserReceivedAmount = redPacketInfo3.getCurUserReceivedAmount();
                                            } else {
                                                curUserReceivedAmount = 0;
                                            }
                                            long j = jLongValue + curUserReceivedAmount;
                                            C1AY4 c1ay43 = redPacketSpringDetailHeaderViewHolder2.y;
                                            if (c1ay43 != null && (redPacketInfo2 = c1ay43.LIZ) != null) {
                                                curUserRewardAmount = redPacketInfo2.getCurUserRewardAmount();
                                            }
                                            Long lValueOf2 = Long.valueOf(j + curUserRewardAmount);
                                            redPacketUtils.getClass();
                                            textView.setText(RedPacketUtils.LIZJ(lValueOf2));
                                            String str = message;
                                            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                                                ((TextView) redPacketSpringDetailHeaderViewHolder2.o.getValue()).setText(str);
                                            }
                                            C2184571AUy.LIZIZ(redPacketSpringDetailHeaderViewHolder2.C2(), redPacketSpringDetailHeaderViewHolder2.A2(), false);
                                        }
                                    }, 200L);
                                    return;
                                }
                                redPacketSpringDetailHeaderViewHolder2.K2();
                                return;
                            }
                        }
                        RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder3 = redPacketSpringDetailHeaderViewHolder;
                        RedPacketDetailResponse value3 = redPacketSpringDetailHeaderViewHolder3.G2().ql1().getValue();
                        if (value3 != null) {
                            value3.LJLJJL(redPacketSpringDetailHeaderViewHolder3.x2());
                        }
                        redPacketSpringDetailHeaderViewHolder3.K2();
                    }
                };
                ILiveHeart<C1AY9, RedPacketQueryLotteryResultResponse> iLiveHeart = new ILiveHeart<C1AY9, RedPacketQueryLotteryResultResponse>(c1ay9, r1) { // from class: X.1AY7
                    public CallbackRunnable _d_p;
                    public final C1AY9 i;

                    @Override // com.ss.android.ugc.aweme.fund.base.utils.ILiveHeart
                    public final Observable LIZIZ() {
                        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(C2185081AWx.LIZ).build().create(RedPacketApi.class);
                        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                        C1AY9 c1ay92 = this.i;
                        return ((RedPacketApi) objCreate).queryLotteryResult(c1ay92.LIZ, c1ay92.LIZIZ, c1ay92.LIZJ, c1ay92.LIZLLL, c1ay92.LJ);
                    }

                    @Override // com.ss.android.ugc.aweme.fund.base.utils.ILiveHeart
                    public final boolean LIZJ(RedPacketQueryLotteryResultResponse redPacketQueryLotteryResultResponse) {
                        RedPacketQueryLotteryResultResponse r = redPacketQueryLotteryResultResponse;
                        Intrinsics.checkNotNullParameter(r, "r");
                        QueryLotteryResult queryLotteryResultLJJLIIIJLJLI = r.LJJLIIIJLJLI();
                        if (queryLotteryResultLJJLIIIJLJLI != null && queryLotteryResultLJJLIIIJLJLI.isValid()) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(r1);
                        Intrinsics.checkNotNullParameter(c1ay9, "request");
                        Intrinsics.checkNotNullParameter(r1, "callback");
                        this.i = c1ay9;
                    }
                };
                synchronized (iLiveHeart) {
                    iLiveHeart.e.post(iLiveHeart);
                }
            } else {
                RedPacketDetailResponse value2 = ((RedPacketSpringDetailHeaderViewHolder) aLambdaS982S0100000_46.l0).G2().ql1().getValue();
                if (value2 != null) {
                    value2.LJLJJL(((RedPacketSpringDetailHeaderViewHolder) aLambdaS982S0100000_46.l0).x2());
                }
                ((RedPacketSpringDetailHeaderViewHolder) aLambdaS982S0100000_46.l0).K2();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String str = (String) obj2;
        ((TransferSendPanel) aLambdaS982S0100000_46.l0).LJIJI = true;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            try {
                if (Intrinsics.areEqual(new JSONObject(str).optString("code"), "success")) {
                    ((TransferSendPanel) aLambdaS982S0100000_46.l0).LJIILLIIL(true);
                } else {
                    TransferSendResponse value = ((TransferSendPanel) aLambdaS982S0100000_46.l0).LJIIL().dl1().getValue();
                    if (value != null) {
                        value.LJJLIIIJLJLI();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.TransferSendPanel$onTransferSendSuccess$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                TransferSendResponse value2 = ((TransferSendPanel) aLambdaS982S0100000_46.l0).LJIIL().dl1().getValue();
                if (value2 != null) {
                    value2.LJJLIIIJLJLI();
                }
            }
        } else {
            TransferSendResponse value3 = ((TransferSendPanel) aLambdaS982S0100000_46.l0).LJIIL().dl1().getValue();
            if (value3 != null) {
                value3.LJJLIIIJLJLI();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        CutoutData cutoutData = (CutoutData) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (cutoutData != null) {
            if (cutoutData.checkDataV2()) {
                final EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = (EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0;
                editPreviewStickerSceneV2.U = true;
                Location location = cutoutData.getLocation();
                Intrinsics.checkNotNull(location);
                File image = cutoutData.getImage();
                Intrinsics.checkNotNull(image);
                editPreviewStickerSceneV2.getClass();
                try {
                    TerminalMonitor.monitorStatusRate("custom_sticker_imageclip_rate", 0, new JSONObject());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.cus3.sce.edi5", "scutouim", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                editPreviewStickerSceneV2.LLJLLL();
                Location locationLIZIZ = C1AR2.LIZIZ(location, editPreviewStickerSceneV2.N);
                editPreviewStickerSceneV2.f10919O += locationLIZIZ.getLeft();
                editPreviewStickerSceneV2.P += locationLIZIZ.getTop();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(locationLIZIZ.getWidth(), locationLIZIZ.getHeight());
                layoutParams.addRule(9);
                layoutParams.setMargins(editPreviewStickerSceneV2.f10919O, editPreviewStickerSceneV2.P, 0, 0);
                SmartImageView smartImageView = editPreviewStickerSceneV2.A;
                SmartImageView smartImageView2 = null;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                    smartImageView = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                editPreviewStickerSceneV2.S = image.getAbsolutePath();
                editPreviewStickerSceneV2.Q = locationLIZIZ;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(image);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                SmartImageView smartImageView3 = editPreviewStickerSceneV2.A;
                if (smartImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                } else {
                    smartImageView2 = smartImageView3;
                }
                lightenImageRequestBuilderLoad.into(smartImageView2);
                lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.1AQt
                    public boolean LIZIZ;

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th2) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th2) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        if (this.LIZIZ) {
                            return;
                        }
                        this.LIZIZ = true;
                        if (imageInfo != null) {
                            EditPreviewStickerSceneV2 editPreviewStickerSceneV22 = editPreviewStickerSceneV2;
                            editPreviewStickerSceneV22.L = imageInfo.getWidth();
                            editPreviewStickerSceneV22.M = imageInfo.getHeight();
                        }
                        EditPreviewStickerSceneV2 editPreviewStickerSceneV23 = editPreviewStickerSceneV2;
                        editPreviewStickerSceneV23.f10921Y = 2;
                        editPreviewStickerSceneV23.LLJJJ();
                        EditPreviewStickerSceneV2 editPreviewStickerSceneV24 = editPreviewStickerSceneV2;
                        editPreviewStickerSceneV24.U = true;
                        DmtTextView dmtTextView = editPreviewStickerSceneV24.B;
                        EditPreviewStickerViewModel editPreviewStickerViewModel = null;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                            dmtTextView = null;
                        }
                        dmtTextView.setSelected(true);
                        SmartImageView smartImageView4 = editPreviewStickerSceneV2.A;
                        if (smartImageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                            smartImageView4 = null;
                        }
                        SmartImageView smartImageView5 = editPreviewStickerSceneV2.z;
                        if (smartImageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("originalView");
                            smartImageView5 = null;
                        }
                        EditPreviewStickerSceneV2.LLLIIL(smartImageView4, smartImageView5);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        EditPreviewStickerSceneV2 editPreviewStickerSceneV25 = editPreviewStickerSceneV2;
                        long j = jCurrentTimeMillis2 - editPreviewStickerSceneV25.p1;
                        EditPreviewStickerViewModel editPreviewStickerViewModel2 = editPreviewStickerSceneV25.P0;
                        if (editPreviewStickerViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            editPreviewStickerViewModel = editPreviewStickerViewModel2;
                        }
                        CustomStickerMobHelper.LJIIL(editPreviewStickerViewModel.c, j);
                        C418520GMl tag = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[SaliencyCutout:saliencyCutoutSticker] Lighten.load cost :");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilderCache.release(sb);
                        int i = C1G59.LIZ;
                        Intrinsics.checkNotNullParameter(tag, "tag");
                    }
                });
            } else {
                ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).LLLFF(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120ef), new CutoutException(null, -5, "cut out data has null"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS982S0100000_46 aLambdaS982S0100000_46, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        CutoutDataV2 cutoutDataV2 = (CutoutDataV2) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (cutoutDataV2 != null) {
            if (cutoutDataV2.checkData()) {
                EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = (EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0;
                editPreviewStickerSceneV2.U = true;
                Location location = cutoutDataV2.getLocation();
                Intrinsics.checkNotNull(location);
                Bitmap image = cutoutDataV2.getImage();
                Intrinsics.checkNotNull(image);
                Integer width = cutoutDataV2.getWidth();
                Intrinsics.checkNotNull(width);
                int iIntValue = width.intValue();
                Integer height = cutoutDataV2.getHeight();
                Intrinsics.checkNotNull(height);
                int iIntValue2 = height.intValue();
                try {
                    TerminalMonitor.monitorStatusRate("custom_sticker_imageclip_rate", 0, new JSONObject());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.cus3.sce.edi5", "scutouim", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                editPreviewStickerSceneV2.H = iIntValue;
                editPreviewStickerSceneV2.I = iIntValue2;
                editPreviewStickerSceneV2.LLJLLL();
                Location locationLIZIZ = C1AR2.LIZIZ(location, editPreviewStickerSceneV2.N);
                editPreviewStickerSceneV2.f10919O += locationLIZIZ.getLeft();
                editPreviewStickerSceneV2.P += locationLIZIZ.getTop();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(locationLIZIZ.getWidth(), locationLIZIZ.getHeight());
                layoutParams.addRule(9);
                layoutParams.setMargins(editPreviewStickerSceneV2.f10919O, editPreviewStickerSceneV2.P, 0, 0);
                SmartImageView smartImageView = editPreviewStickerSceneV2.A;
                EditPreviewStickerViewModel editPreviewStickerViewModel = null;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                    smartImageView = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                editPreviewStickerSceneV2.Q = locationLIZIZ;
                Matrix matrix = new Matrix();
                float f = 1.0f / editPreviewStickerSceneV2.N;
                matrix.postScale(f, f);
                editPreviewStickerSceneV2.L = image.getWidth();
                editPreviewStickerSceneV2.M = image.getHeight();
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(image, 0, 0, image.getWidth(), image.getHeight(), matrix, false);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                SmartImageView smartImageView2 = editPreviewStickerSceneV2.A;
                if (smartImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                    smartImageView2 = null;
                }
                smartImageView2.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                editPreviewStickerSceneV2.V0.add(Observable.create(new AOSubscribeS362S0200000_12(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, editPreviewStickerSceneV2, 8)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(editPreviewStickerSceneV2, 512), 77), new AConsumerS133S0100000_46((Function1) AFLambdaS362S0000000_9.get$arr$(145), 77)));
                editPreviewStickerSceneV2.f10921Y = 2;
                editPreviewStickerSceneV2.LLJJJ();
                editPreviewStickerSceneV2.U = true;
                DmtTextView dmtTextView = editPreviewStickerSceneV2.B;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                    dmtTextView = null;
                }
                dmtTextView.setSelected(true);
                SmartImageView smartImageView3 = editPreviewStickerSceneV2.A;
                if (smartImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                    smartImageView3 = null;
                }
                SmartImageView smartImageView4 = editPreviewStickerSceneV2.z;
                if (smartImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalView");
                    smartImageView4 = null;
                }
                EditPreviewStickerSceneV2.LLLIIL(smartImageView3, smartImageView4);
                long jCurrentTimeMillis = System.currentTimeMillis() - editPreviewStickerSceneV2.p1;
                EditPreviewStickerViewModel editPreviewStickerViewModel2 = editPreviewStickerSceneV2.P0;
                if (editPreviewStickerViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    editPreviewStickerViewModel = editPreviewStickerViewModel2;
                }
                CustomStickerMobHelper.LJIIL(editPreviewStickerViewModel.c, jCurrentTimeMillis);
            } else {
                ((EditPreviewStickerSceneV2) aLambdaS982S0100000_46.l0).LLLFF(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120ef), new CutoutException(null, -5, "cut out data has null"));
            }
        }
        return Unit.INSTANCE;
    }
}
