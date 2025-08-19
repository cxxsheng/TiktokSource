package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.AnonymousClass0294;
import X.C03U9;
import X.C0B4U;
import X.C0BOG;
import X.C0GR3;
import X.C0R1H;
import X.C0R63;
import X.C0SOF;
import X.C0U3A;
import X.C0XH9;
import X.C0Y11;
import X.C0YD0;
import X.C0YTW;
import X.C1181120gjT;
import X.C1257704pI;
import X.C1339120kqJ;
import X.C1383480lzr;
import X.C1395270mIs;
import X.C1439060nRV;
import X.C15941065w;
import X.C1752906my;
import X.C1758120vk7;
import X.C183P;
import X.C1919870zx0;
import X.C19527011Ld;
import X.C1E02;
import X.C1E0X;
import X.C1E29;
import X.C1E6L;
import X.C1EGI;
import X.C1EGO;
import X.C1EGP;
import X.C1EGS;
import X.C1EGU;
import X.C1EHH;
import X.C1EHI;
import X.C1EHJ;
import X.C1EHQ;
import X.C1EIG;
import X.C1EK9;
import X.C1EM4;
import X.C1ETU;
import X.C1EV9;
import X.C1EW0;
import X.C1EW9;
import X.C1G59;
import X.C2202641B2l;
import X.C2202751B2w;
import X.C2268951Dkg;
import X.C2272481DqN;
import X.C2274291DtI;
import X.C2279001E2d;
import X.C2280261E6z;
import X.C2282591EFy;
import X.C2289061Ec1;
import X.C2289071Ec2;
import X.C2289721Ed5;
import X.C2290181Edp;
import X.C2290801Eep;
import X.C2295591EmY;
import X.C2297351EpO;
import X.C2297581Epl;
import X.C2298271Eqs;
import X.C2298551ErK;
import X.C2298761Erf;
import X.C2299011Es4;
import X.C2301161EvX;
import X.C2311311FSk;
import X.C2383091IAm;
import X.C498020JYf;
import X.C498040JYh;
import X.C530420KkP;
import X.C706770RhA;
import X.C736460Snx;
import X.C736530So4;
import X.C744300T1l;
import X.C786720Ump;
import X.C846120X1b;
import X.C875950YHu;
import X.C881190Yao;
import X.C881510YbK;
import X.C881650YbY;
import X.InterfaceC1017920cUF;
import X.InterfaceC1109650esC;
import X.InterfaceC1613490ryq;
import X.InterfaceC1662260tFV;
import X.InterfaceC20524015Cp;
import X.InterfaceC2202731B2u;
import X.InterfaceC2278951E1y;
import X.InterfaceC2279231E3a;
import X.InterfaceC2279271E3e;
import X.InterfaceC2282811EGu;
import X.InterfaceC2282831EGw;
import X.InterfaceC872300Y3t;
import X.InterfaceC881440YbD;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import Y.ACallableS435S0100000_49;
import Y.AComparatorS86S0000000_35;
import Y.ASListenerS35S0100000_49;
import Y.AUListenerS231S0100000_49;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.telecom.TelecomManager;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.MovementMethod;
import android.text.style.BackgroundColorSpan;
import android.text.style.ReplacementSpan;
import android.util.Property;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.collection.RenamedLruCache;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.data.GXDataImpl;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.als.ui.state.LiveState2;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.android.blender.base.core.network.prefetch.BlenderSettingsPrefetchService;
import com.bytedance.android.blender.base.core.preload.BlenderLynxTemplateService;
import com.bytedance.android.blender.base.core.render.BlenderLynxLoadPattern;
import com.bytedance.android.blender.base.core.render.BlenderLynxViewNotifier;
import com.bytedance.android.blender.base.core.render.BlenderViewService;
import com.bytedance.android.ecom.arch.slice.render.elements.blurview.SlcBackdropBlurElementView;
import com.bytedance.android.format.audioservice.FormatAudioManagerV2;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard;
import com.bytedance.android.format.live.message.LiveMsgType;
import com.bytedance.android.format.live.preview.FormatLivePreviewRoomRootUI;
import com.bytedance.android.format.live.preview.background.FormatLivePreviewBgEditDialog;
import com.bytedance.android.format.live.preview.interaction.FormatLivePreviewInteractionUI;
import com.bytedance.android.format.live.rips.FormatLiveRoomRootUI;
import com.bytedance.android.format.live.rips.forground.FormatLiveForegroundUI;
import com.bytedance.android.format.live.rips.forground.FormatLiveStatusTagUI;
import com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleLogic;
import com.bytedance.android.format.live.rips.interaction.FormatCanClearScreenUI;
import com.bytedance.android.format.live.rips.interaction.FormatLiveInteractionUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPanelLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveBgmSwitchUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveDebugMessageUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainSubtitleLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.FormatLiveConvContentPlayerUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveErrorLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveExplainServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioLogic;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioUI;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoUI;
import com.bytedance.android.format.live.rips.xplay.FormatLiveXplayLogic;
import com.bytedance.android.format.live.rips.xplay.FormatLiveXplayUI;
import com.bytedance.android.format.live.strategy.FormatV1SwitchStreamStrategy;
import com.bytedance.android.format.live.strategy.FormatV2SwitchStreamStrategy;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.format.player.ConvContentPlayer;
import com.bytedance.android.format.player.task.PlayerTaskQueue;
import com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.broadcast.game.LiveGameFragment;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.screenrotation.rotate.RotateInnerRequest;
import com.bytedance.android.live.room.api.screenrotation.rotate.RotateListener;
import com.bytedance.android.live.room.discovery.drawer.template.LiveDrawerEntranceCommonWidget;
import com.bytedance.android.live.room.navi.userinfo.flipper.core.BaseTabFlipper;
import com.bytedance.android.livesdk.asr.GiftSpeechSdkManager;
import com.bytedance.android.livesdk.asr.aio.ASRManagerService;
import com.bytedance.android.livesdk.audiencerecord.LiveAudienceBacktrackPreviewDialog;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponView;
import com.bytedance.android.livesdk.interactivity.asr.AnchorAsrManager;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.VipRecordMethod;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.VipRecordResultModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState;
import com.bytedance.ies.ugc.classroom_host_impl.ui.base.ClassroomBaseActivity;
import com.bytedance.ies.xelement.overlay.ng.LynxOverlayDialogNG;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.feed.NovelBulletFragment;
import com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.adapter.XTabFragmentAdapter;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabItem;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.widget.Widget;
import com.bytedance.widget.WidgetManager;
import com.larus.business.markdown.api.NormalLineHeight;
import com.larus.business.markdown.api.common.ReuseDrawablePoolNew;
import com.larus.business.markdown.api.extplugin.image.ICustomImgSpan;
import com.larus.business.markdown.impl.common.MarkdownConfigManager;
import com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt;
import com.larus.business.markdown.impl.markwon.MarkwonContent;
import com.larus.business.markdown.impl.markwon.MarkwonStruct;
import com.larus.business.markdown.impl.markwon.core.spans.codeblock.CodeBlockWithLineNumberScrollableSpan;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SceneSafeLifecycleDispatcher;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper;
import com.ss.android.ugc.aweme.bottomsheet.container.BottomSheetContainer;
import com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown.ECAIMarkdownLynxShadowNode;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown.ECAIMarkdownLynxShadowNode$mMarkdown$2$1;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown.ECAIMarkdownLynxUI;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown.ECAIMarkdownLynxUI$markdown$2$1;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown.ECAIGuideMarkdown;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender$markdown$2$1;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment;
import com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment;
import com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomWTTHalfScreenFragment;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.FragmentRipsWrapperUI;
import com.ss.android.ugc.aweme.im.sdk.share.utils.LongPressEventDelegate;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interest.model.InterestPageParam;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.v2.widget.LADescriptionView;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.main.guide.LuckyBagGuideView;
import com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog;
import com.ss.android.ugc.aweme.minigame.merge.views.collect.OldGameCollectedDialog;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.mixed.VideoMixedView;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewRootScene;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.spans.RoundCornerCodeSpan;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.NoviceGuideScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.NoviceGuideUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.NLETimeLine;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.SlotBean;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.TrackBean;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.span.HookCommentSpan;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagModule;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.CenterLayoutManager;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.ScreenCenterLayoutManager;
import com.ss.android.ugc.aweme.text.RecordTextInputScene;
import com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyConsoleBar;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchViewModel;
import com.ss.android.ugc.aweme.visionsearch.ui.view.behavior.CommentBottomSheetBehavior;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridChildPlayManager;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridData;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridManager;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListBounceManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListChildPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackChildPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackStyleManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.jingxuan.preview.PreviewContainerScene;
import com.ss.android.ugc.jingxuan.preview.PreviewContainerUIComponent;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.common.async.pipeline.SerialPreloader;
import com.ss.ugc.android.cachalot.common.async.tasks.MainThreadCheckTask;
import com.ss.ugc.android.cachalot.common.chunk2.PredictionVhManagerV2;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.editor.track.maintrack.TrimTrackScrollerHelper;
import com.tt.miniapp.card.MiniAppCardClient;
import com.xiaomi.camera.sdk.BuildConfig;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import org.commonmark.node.Code;
import org.commonmark.node.Heading;
import org.commonmark.node.Link;
import org.commonmark.node.Node;
import org.commonmark.node.ThematicBreak;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ALambdaS880S0100000_49 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C736530So4 c736530So4, int i) {
        super(0);
        this.$t = i;
        this.l0 = c736530So4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C2272481DqN c2272481DqN, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2272481DqN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C1E29 c1e29, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1e29;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C2282591EFy c2282591EFy, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2282591EFy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C1EM4 c1em4, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1em4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C1ETU c1etu, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1etu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C1EV9 c1ev9, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1ev9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C2290801Eep c2290801Eep, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2290801Eep;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C2295591EmY c2295591EmY, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2295591EmY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C2311311FSk c2311311FSk, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2311311FSk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(C2383091IAm c2383091IAm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2383091IAm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(AnimatorSet animatorSet, int i) {
        super(0);
        this.$t = i;
        this.l0 = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(TelecomManager telecomManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = telecomManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(GXTemplateEngine gXTemplateEngine, int i) {
        super(0);
        this.$t = i;
        this.l0 = gXTemplateEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(GXDataImpl gXDataImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = gXDataImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(GXTemplateInfo gXTemplateInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = gXTemplateInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(UISlotComponent uISlotComponent, UISlotComponent<API_COMPONENT, SCENE, STATE, ACTION> uISlotComponent2) {
        super(0);
        this.$t = uISlotComponent2;
        this.l0 = uISlotComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(UIStateComponent uIStateComponent, UIStateComponent<API_COMPONENT, STATE, ACTION> uIStateComponent2) {
        super(0);
        this.$t = uIStateComponent2;
        this.l0 = uIStateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(LiveState2 liveState2, LiveState2<A, B> liveState22) {
        super(0);
        this.$t = liveState22;
        this.l0 = liveState2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(StateContainer stateContainer, StateContainer<STATE> stateContainer2) {
        super(0);
        this.$t = stateContainer2;
        this.l0 = stateContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BlenderSettingsPrefetchService blenderSettingsPrefetchService, int i) {
        super(0);
        this.$t = i;
        this.l0 = blenderSettingsPrefetchService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BlenderLynxTemplateService blenderLynxTemplateService, int i) {
        super(0);
        this.$t = i;
        this.l0 = blenderLynxTemplateService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BlenderLynxLoadPattern blenderLynxLoadPattern, int i) {
        super(0);
        this.$t = i;
        this.l0 = blenderLynxLoadPattern;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BlenderLynxViewNotifier blenderLynxViewNotifier, int i) {
        super(0);
        this.$t = i;
        this.l0 = blenderLynxViewNotifier;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BlenderViewService blenderViewService, int i) {
        super(0);
        this.$t = i;
        this.l0 = blenderViewService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatAudioManagerV2 formatAudioManagerV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatAudioManagerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveFragment formatLiveFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveSingleFeedCard formatLiveSingleFeedCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveSingleFeedCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveCloudFeedCard formatLiveCloudFeedCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveCloudFeedCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLivePreviewBgEditDialog formatLivePreviewBgEditDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLivePreviewBgEditDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveRoomRootUI formatLiveRoomRootUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveRoomRootUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveForegroundUI formatLiveForegroundUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveForegroundUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveStatusTagUI formatLiveStatusTagUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveStatusTagUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveSubtitleLogic formatLiveSubtitleLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveSubtitleLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatCanClearScreenUI formatCanClearScreenUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatCanClearScreenUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveInteractionUI formatLiveInteractionUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveInteractionUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveMessageUI.AnonymousClass3 anonymousClass3, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveMusicPanelLogic formatLiveMusicPanelLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveMusicPanelLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveBgmSwitchUI formatLiveBgmSwitchUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveBgmSwitchUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveDebugMessageUI formatLiveDebugMessageUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveDebugMessageUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveExplainSubtitleLogic formatLiveExplainSubtitleLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveExplainSubtitleLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveVideoContentPlayerUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveErrorLogic formatLiveErrorLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveErrorLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveExplainServiceLogic formatLiveExplainServiceLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveExplainServiceLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveMessageServiceLogic formatLiveMessageServiceLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveMessageServiceLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveRtcServiceLogic formatLiveRtcServiceLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveRtcServiceLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatRtcStreamAudioLogic formatRtcStreamAudioLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatRtcStreamAudioLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatRtcStreamAudioUI formatRtcStreamAudioUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatRtcStreamAudioUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveVideoUI formatLiveVideoUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveVideoUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveXplayLogic formatLiveXplayLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveXplayLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveXplayUI formatLiveXplayUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveXplayUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatV1SwitchStreamStrategy formatV1SwitchStreamStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatV1SwitchStreamStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatV2SwitchStreamStrategy formatV2SwitchStreamStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatV2SwitchStreamStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(ConvContentPlayer convContentPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = convContentPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(OpeningChatPopupPresenter openingChatPopupPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = openingChatPopupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LiveGameFragment liveGameFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveGameFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(RotateInnerRequest rotateInnerRequest, RotateInnerRequest<T> rotateInnerRequest2) {
        super(0);
        this.$t = rotateInnerRequest2;
        this.l0 = rotateInnerRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LiveDrawerEntranceCommonWidget liveDrawerEntranceCommonWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveDrawerEntranceCommonWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BaseTabFlipper baseTabFlipper, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseTabFlipper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(ASRManagerService aSRManagerService, int i) {
        super(0);
        this.$t = i;
        this.l0 = aSRManagerService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveAudienceBacktrackPreviewDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LiveRecordPreviewDialog liveRecordPreviewDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveRecordPreviewDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LiveCouponView liveCouponView, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveCouponView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(AnchorAsrManager anchorAsrManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorAsrManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(VipRecordMethod vipRecordMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = vipRecordMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(VipRecordResultModel.Code code, int i) {
        super(0);
        this.$t = i;
        this.l0 = code;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(RealRoomController realRoomController, int i) {
        super(0);
        this.$t = i;
        this.l0 = realRoomController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(HunterCachePool hunterCachePool, int i) {
        super(0);
        this.$t = i;
        this.l0 = hunterCachePool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LearningRefreshLayout learningRefreshLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = learningRefreshLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(ClassroomBaseActivity classroomBaseActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = classroomBaseActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(GoodsShelvesDialogFragment goodsShelvesDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(NovelBaseTabFragment novelBaseTabFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = novelBaseTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(XTabFragmentAdapter xTabFragmentAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = xTabFragmentAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(Widget widget, int i) {
        super(0);
        this.$t = i;
        this.l0 = widget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(WidgetManager widgetManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = widgetManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(MarkdownConfigManager markdownConfigManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = markdownConfigManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(MarkwonContent markwonContent, int i) {
        super(0);
        this.$t = i;
        this.l0 = markwonContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(MarkwonStruct markwonStruct, int i) {
        super(0);
        this.$t = i;
        this.l0 = markwonStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(CodeBlockWithLineNumberScrollableSpan codeBlockWithLineNumberScrollableSpan, int i) {
        super(0);
        this.$t = i;
        this.l0 = codeBlockWithLineNumberScrollableSpan;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = sceneSafeLifecycleDispatcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FlexboxHelper flexboxHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = flexboxHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(AbsBottomSheetView absBottomSheetView, int i) {
        super(0);
        this.$t = i;
        this.l0 = absBottomSheetView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(ECAIMarkdownLynxShadowNode eCAIMarkdownLynxShadowNode, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCAIMarkdownLynxShadowNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(ECAIMarkdownLynxUI eCAIMarkdownLynxUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCAIMarkdownLynxUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(TextRender textRender, int i) {
        super(0);
        this.$t = i;
        this.l0 = textRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCVideoDoubleFeedDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(Observer observer, Observer<C1EIG> observer2) {
        super(0);
        this.$t = observer2;
        this.l0 = observer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FeedAnchorDetailPageFragment feedAnchorDetailPageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAnchorDetailPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BaseFeedBottomArticleHalfScreenFragment baseFeedBottomArticleHalfScreenFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseFeedBottomArticleHalfScreenFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FeedBottomWTTHalfScreenFragment feedBottomWTTHalfScreenFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedBottomWTTHalfScreenFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(AudioUI audioUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(FragmentRipsWrapperUI fragmentRipsWrapperUI, FragmentRipsWrapperUI<T> fragmentRipsWrapperUI2) {
        super(0);
        this.$t = fragmentRipsWrapperUI2;
        this.l0 = fragmentRipsWrapperUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(InterestPageParam interestPageParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = interestPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LADescriptionView lADescriptionView, int i) {
        super(0);
        this.$t = i;
        this.l0 = lADescriptionView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment goodsShelvesDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LuckyBagGuideView luckyBagGuideView, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyBagGuideView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(OldCollectedDialog oldCollectedDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = oldCollectedDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(OldGameCollectedDialog oldGameCollectedDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = oldGameCollectedDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(ProductionViewModel productionViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = productionViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(PreviewRootScene previewRootScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BaseOpenVideoLoadMoreFragment baseOpenVideoLoadMoreFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseOpenVideoLoadMoreFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = recordIconsRotateAnimComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(RelatedSearchFragment relatedSearchFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = relatedSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BaseMarkdownStyleConfig baseMarkdownStyleConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseMarkdownStyleConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(BaseWordSelector baseWordSelector, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseWordSelector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(NoviceGuideUIComponent noviceGuideUIComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = noviceGuideUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(NLETimeLine nLETimeLine, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLETimeLine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(HookCommentSpan hookCommentSpan, int i) {
        super(0);
        this.$t = i;
        this.l0 = hookCommentSpan;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(VideoRecordFragment videoRecordFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoRecordFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = sCRecordPageAbilityDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(HashTagModule hashTagModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = hashTagModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(EditSlideScene editSlideScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = editSlideScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FlingRecyclerView flingRecyclerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = flingRecyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(RecordTextInputScene recordTextInputScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = recordTextInputScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(EditTextInputScene editTextInputScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = editTextInputScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(TrimEditPanelScene trimEditPanelScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = trimEditPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(UnifyConsoleBar unifyConsoleBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = unifyConsoleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(UnifyVideoTrackAdapter unifyVideoTrackAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = unifyVideoTrackAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(CommodityGridChildPlayManager commodityGridChildPlayManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = commodityGridChildPlayManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(CommodityGridManager commodityGridManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = commodityGridManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(CommodityGridPlayManager commodityGridPlayManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = commodityGridPlayManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchListBounceManager searchListBounceManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchListBounceManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchListChildPlayManager searchListChildPlayManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchListChildPlayManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchListManager searchListManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchListManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchListPlayManager searchListPlayManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchListPlayManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(XSearchList xSearchList, int i) {
        super(0);
        this.$t = i;
        this.l0 = xSearchList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchStackChildPlayManager searchStackChildPlayManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchStackChildPlayManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchStackLayoutManager searchStackLayoutManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchStackLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchStackManager searchStackManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchStackManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchStackPlayManager searchStackPlayManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchStackPlayManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(PreviewContainerScene previewContainerScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewContainerScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(PreviewContainerUIComponent previewContainerUIComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewContainerUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(IndividualBindConfig individualBindConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = individualBindConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(AsyncBindManager asyncBindManager, AsyncBindManager<T> asyncBindManager2) {
        super(0);
        this.$t = asyncBindManager2;
        this.l0 = asyncBindManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SerialPreloader serialPreloader, int i) {
        super(0);
        this.$t = i;
        this.l0 = serialPreloader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(MainThreadCheckTask mainThreadCheckTask, MainThreadCheckTask<T> mainThreadCheckTask2) {
        super(0);
        this.$t = mainThreadCheckTask2;
        this.l0 = mainThreadCheckTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(PredictionVhManagerV2 predictionVhManagerV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = predictionVhManagerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(TrimTrackScrollerHelper trimTrackScrollerHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = trimTrackScrollerHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(MiniAppCardClient miniAppCardClient, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppCardClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(WeakReference weakReference, WeakReference<C1EGP> weakReference2) {
        super(0);
        this.$t = weakReference2;
        this.l0 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(Function0 function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (Fragment) aLambdaS880S0100000_49.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (Fragment) aLambdaS880S0100000_49.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new GXDataImpl(((GXTemplateEngine) aLambdaS880S0100000_49.l0).getContext$GaiaX());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new GXDataImpl.GXTemplateInfoSource(((GXDataImpl) aLambdaS880S0100000_49.l0).getContext());
    }

    public static final Object invoke$10(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((StateContainer) aLambdaS880S0100000_49.l0).getState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((NovelBaseTabFragment) aLambdaS880S0100000_49.l0).CV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new LifecycleRegistry((Widget) aLambdaS880S0100000_49.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (C2298551ErK) ((MarkwonStruct) aLambdaS880S0100000_49.l0).LIZIZ.LJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (ReuseDrawablePoolNew) ((MarkwonStruct) aLambdaS880S0100000_49.l0).LIZIZ.LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (Rect) ((MarkwonStruct) aLambdaS880S0100000_49.l0).LIZIZ.LJFF.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((MarkwonStruct) aLambdaS880S0100000_49.l0).LIZIZ.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((MarkwonStruct) aLambdaS880S0100000_49.l0).LIZIZ.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((MarkwonStruct) aLambdaS880S0100000_49.l0).LIZIZ.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        CodeBlockWithLineNumberScrollableSpan codeBlockWithLineNumberScrollableSpan = (CodeBlockWithLineNumberScrollableSpan) aLambdaS880S0100000_49.l0;
        return Integer.valueOf(codeBlockWithLineNumberScrollableSpan.c - codeBlockWithLineNumberScrollableSpan.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Integer.valueOf(((CodeBlockWithLineNumberScrollableSpan) aLambdaS880S0100000_49.l0).h + MarkdownDimensExtKt.getDp_16());
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FlexboxHelper flexboxHelper = (FlexboxHelper) aLambdaS880S0100000_49.l0;
        return new C2289721Ed5(flexboxHelper.LIZ, flexboxHelper);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AbsBottomSheetView) aLambdaS880S0100000_49.l0).getRootView(), R.id.b_4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AbsBottomSheetView) aLambdaS880S0100000_49.l0).getRootView(), R.id.b_5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((Function0) aLambdaS880S0100000_49.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((Function0) aLambdaS880S0100000_49.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((ECVideoDoubleFeedDetailFragment) aLambdaS880S0100000_49.l0).uV().Zk1(true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FeedAnchorDetailPageFragment) aLambdaS880S0100000_49.l0).requireView(), R.id.ehu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return BottomSheetBehavior.LJI(((FeedAnchorDetailPageFragment) aLambdaS880S0100000_49.l0).xV());
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FeedAnchorDetailPageFragment) aLambdaS880S0100000_49.l0).requireView(), R.id.fxo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FeedAnchorDetailPageFragment) aLambdaS880S0100000_49.l0).vV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1ETU) aLambdaS880S0100000_49.l0).b.LIZ = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1ETU) aLambdaS880S0100000_49.l0).b.LIZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1ETU) aLambdaS880S0100000_49.l0).b.LIZ = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1ETU) aLambdaS880S0100000_49.l0).b.LIZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1ETU) aLambdaS880S0100000_49.l0).b.LIZ = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1ETU) aLambdaS880S0100000_49.l0).b.LIZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FrameLayout frameLayout = ((BaseFeedBottomArticleHalfScreenFragment) aLambdaS880S0100000_49.l0).n;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        BaseFeedBottomArticleHalfScreenFragment.AV(((BaseFeedBottomArticleHalfScreenFragment) aLambdaS880S0100000_49.l0).j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        BaseFeedBottomArticleHalfScreenFragment.AV(((FeedBottomWTTHalfScreenFragment) aLambdaS880S0100000_49.l0).v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        BaseFeedBottomArticleHalfScreenFragment.AV(((FeedBottomWTTHalfScreenFragment) aLambdaS880S0100000_49.l0).w);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EW0 c1ew0 = ((FeedBottomWTTHalfScreenFragment) aLambdaS880S0100000_49.l0).p;
        if (c1ew0 instanceof C1EW9) {
            return (C1EW9) c1ew0;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final AudioUI audioUI = (AudioUI) aLambdaS880S0100000_49.l0;
        return new TextWatcher() { // from class: X.1E4Q
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                audioUI.onTextChanged();
                DmtEditText dmtEditText = audioUI.audioBubbleText;
                if (dmtEditText != null && dmtEditText.isEnabled()) {
                    audioUI.getLogic().markEditASRText();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FragmentRipsWrapperUI) aLambdaS880S0100000_49.l0).createFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new C2268951Dkg((InterestPageParam) aLambdaS880S0100000_49.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LuckyBagGuideView) aLambdaS880S0100000_49.l0).getLuckyBagGuideView(), R.id.s98);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LuckyBagGuideView) aLambdaS880S0100000_49.l0).getLuckyBagGuideView(), R.id.ngg);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((OldCollectedDialog) aLambdaS880S0100000_49.l0).createFadeAnim(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((OldCollectedDialog) aLambdaS880S0100000_49.l0).createFadeAnim(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((OldGameCollectedDialog) aLambdaS880S0100000_49.l0).createFadeAnim(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((OldGameCollectedDialog) aLambdaS880S0100000_49.l0).createFadeAnim(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (C1EGO) ((BlenderLynxLoadPattern) aLambdaS880S0100000_49.l0).LIZ.getService(C1EGO.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final BaseNativeTextInputScene baseNativeTextInputScene = (BaseNativeTextInputScene) aLambdaS880S0100000_49.l0;
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1EHL
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                HashTagMentionEditText hashTagMentionEditText;
                Layout layout;
                Object next;
                BaseNativeTextInputScene<ACTION> baseNativeTextInputScene2 = baseNativeTextInputScene;
                if (!baseNativeTextInputScene2.s || (hashTagMentionEditText = baseNativeTextInputScene2.e) == null) {
                    return;
                }
                int textSize = (int) ((hashTagMentionEditText.getTextSize() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
                Iterator<Integer> it = baseNativeTextInputScene.r.iterator();
                if (it.hasNext()) {
                    IntIterator intIterator = (IntIterator) it;
                    int iNextInt = intIterator.nextInt();
                    while (it.hasNext()) {
                        int iNextInt2 = intIterator.nextInt();
                        if (iNextInt > iNextInt2) {
                            iNextInt = iNextInt2;
                        }
                    }
                    if (textSize <= iNextInt) {
                        BaseNativeTextInputScene<ACTION> baseNativeTextInputScene3 = baseNativeTextInputScene;
                        baseNativeTextInputScene3.s = false;
                        ((C1EHH) baseNativeTextInputScene3.getUiActions()).LJJIFFI().invoke(Float.valueOf(textSize));
                        return;
                    }
                    int i = ((C1EHE) baseNativeTextInputScene.getUiStates().getState()).LJJIJIIJI;
                    if (i > 0 && (layout = hashTagMentionEditText.getLayout()) != null) {
                        if (layout.getHeight() > i) {
                            Iterator it2 = CollectionsKt___CollectionsKt.sortedDescending(baseNativeTextInputScene.r).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (((Number) next).intValue() < textSize) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            if (((Integer) next) != null) {
                                hashTagMentionEditText.setTextSize(r1.intValue());
                                return;
                            }
                            return;
                        }
                        BaseNativeTextInputScene<ACTION> baseNativeTextInputScene4 = baseNativeTextInputScene;
                        baseNativeTextInputScene4.s = false;
                        ((C1EHH) baseNativeTextInputScene4.getUiActions()).LJJIFFI().invoke(Float.valueOf(textSize));
                        return;
                    }
                    return;
                }
                throw new NoSuchElementException();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new PopupToast(((PreviewRootScene) aLambdaS880S0100000_49.l0).requireActivity(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (C1EGI) ((BlenderLynxLoadPattern) aLambdaS880S0100000_49.l0).LIZ.getService(C1EGI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final BaseOpenVideoLoadMoreFragment baseOpenVideoLoadMoreFragment = (BaseOpenVideoLoadMoreFragment) aLambdaS880S0100000_49.l0;
        baseOpenVideoLoadMoreFragment.getClass();
        return new C0XH9<C0BOG>() { // from class: X.1EJ6
            @Override // X.C0XH9
            public final void showLoadLatestLoading() {
                C535900KtF.LJ("BaseOpenVideoLoadMoreFragment", "showLoadLatestLoading");
            }

            @Override // X.C0XH9
            public final void showLoadEmpty() {
                C535900KtF.LJ("BaseOpenVideoLoadMoreFragment", "showLoadEmpty");
                baseOpenVideoLoadMoreFragment.getStatusView().showEmpty();
            }

            @Override // X.C0XH9
            public final void showLoadMoreLoading() {
                C535900KtF.LJ("BaseOpenVideoLoadMoreFragment", "showLoadMoreLoading");
                C0BOB c0bob = baseOpenVideoLoadMoreFragment.g;
                if (c0bob != null) {
                    c0bob.showLoadMoreLoading();
                }
            }

            @Override // X.C0XH9
            public final void showLoading() {
                C535900KtF.LJ("BaseOpenVideoLoadMoreFragment", "showLoading");
                if (!baseOpenVideoLoadMoreFragment.getStatusView().hasLoadSuccess()) {
                    baseOpenVideoLoadMoreFragment.getStatusView().showLoading();
                }
            }

            @Override // X.C0XH9
            public final void showLoadLatestError(Exception exc) {
                C535900KtF.LIZJ("BaseOpenVideoLoadMoreFragment", "showLoadLatestError", exc);
            }

            @Override // X.C0XH9
            public final void showLoadError(Exception exc) {
                C535900KtF.LJ("BaseOpenVideoLoadMoreFragment", "showLoadError");
                baseOpenVideoLoadMoreFragment.getStatusView().showError();
            }

            @Override // X.C0XH9
            public final void showLoadMoreError(Exception exc) {
                C535900KtF.LIZJ("BaseOpenVideoLoadMoreFragment", "showLoadMoreError", exc);
                C0BOB c0bob = baseOpenVideoLoadMoreFragment.g;
                if (c0bob != null) {
                    c0bob.showLoadMoreError();
                }
            }

            @Override // X.C0XH9
            public final void onLoadLatestResult(List<C0BOG> list, boolean z) {
                C535900KtF.LJ("BaseOpenVideoLoadMoreFragment", "onLoadLatestResult");
            }

            @Override // X.C0XH9
            public final void onLoadMoreResult(List<C0BOG> list, boolean z) {
                C0BOB c0bob;
                if (!z && (c0bob = baseOpenVideoLoadMoreFragment.g) != null) {
                    c0bob.LLLLLLLLLL();
                }
            }

            @Override // X.C0XH9
            public final void onRefreshResult(List<C0BOG> list, boolean z) {
                C535900KtF.LJ("BaseOpenVideoLoadMoreFragment", "onRefreshResult");
                baseOpenVideoLoadMoreFragment.getStatusView().reset(true);
                if (z) {
                    C0BOB c0bob = baseOpenVideoLoadMoreFragment.g;
                    if (c0bob != null) {
                        c0bob.showLoadMoreLoading();
                        return;
                    }
                    return;
                }
                C0BOB c0bob2 = baseOpenVideoLoadMoreFragment.g;
                if (c0bob2 == null) {
                    return;
                }
                c0bob2.LLLLLLLLLL();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final BaseOpenVideoLoadMoreFragment baseOpenVideoLoadMoreFragment = (BaseOpenVideoLoadMoreFragment) aLambdaS880S0100000_49.l0;
        baseOpenVideoLoadMoreFragment.getClass();
        return new InterfaceC1017920cUF() { // from class: X.1EJ7
            @Override // X.InterfaceC1017920cUF
            public final boolean hasMore() {
                return baseOpenVideoLoadMoreFragment.xV().Yk1().h;
            }

            @Override // X.InterfaceC1017920cUF
            public final void preload() {
                baseOpenVideoLoadMoreFragment.uV().sendRequest(4, baseOpenVideoLoadMoreFragment.vV());
            }

            @Override // X.InterfaceC1017920cUF
            public final void handleHasMore(boolean z) {
                if (z) {
                    C0BOB c0bob = baseOpenVideoLoadMoreFragment.g;
                    if (c0bob != null) {
                        c0bob.showLoadMoreLoading();
                        return;
                    }
                    return;
                }
                C0BOB c0bob2 = baseOpenVideoLoadMoreFragment.g;
                if (c0bob2 == null) {
                    return;
                }
                c0bob2.LLLLLLLLLL();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((BaseOpenVideoLoadMoreFragment) aLambdaS880S0100000_49.l0).xV().Yk1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new PopupToast(((BaseOpenVideoLoadMoreFragment) aLambdaS880S0100000_49.l0).requireActivity(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((BaseOpenVideoLoadMoreFragment) aLambdaS880S0100000_49.l0).xV().al1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((AnimatorSet) aLambdaS880S0100000_49.l0).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new GXDataImpl.GXTemplateSource(((GXDataImpl) aLambdaS880S0100000_49.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new NoviceGuideScene(((NoviceGuideUIComponent) aLambdaS880S0100000_49.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final NLETimeLine nLETimeLine = (NLETimeLine) aLambdaS880S0100000_49.l0;
        return new InterfaceC1109650esC() { // from class: X.1EVQ
            @Override // X.InterfaceC1109650esC
            public final void reset() {
                C1EVS c1evs = nLETimeLine.x;
                C1EVS c1evs2 = null;
                if (c1evs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
                    c1evs = null;
                }
                Iterator<TrackBean> it = c1evs.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    TrackBean next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C1EVS c1evs3 = nLETimeLine.x;
                    if (c1evs3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
                        c1evs3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(nLETimeLine, c1evs3.LIZJ.get(next));
                }
                C1EVS c1evs4 = nLETimeLine.x;
                if (c1evs4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
                    c1evs4 = null;
                }
                c1evs4.LIZIZ.clear();
                C1EVS c1evs5 = nLETimeLine.x;
                if (c1evs5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
                } else {
                    c1evs2 = c1evs5;
                }
                c1evs2.LIZJ.clear();
            }

            @Override // X.InterfaceC1109650esC
            public final void LIZ(TrackBean trackBean) {
                Intrinsics.checkNotNullParameter(trackBean, "trackBean");
                if (trackBean.LIZJ && trackBean.LJ) {
                    Iterator<SlotBean> it = trackBean.LJI.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    long jMax = 0;
                    while (it.hasNext()) {
                        SlotBean next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        jMax = Math.max(next.LIZJ, jMax);
                    }
                    nLETimeLine.setMainEnd(jMax);
                }
                Context context = nLETimeLine.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C2286541EVd c2286541EVd = new C2286541EVd(context, trackBean, nLETimeLine.w);
                final NLETimeLine nLETimeLine2 = nLETimeLine;
                c2286541EVd.setParentWidth(nLETimeLine2.getWidth());
                c2286541EVd.LIZLLL(nLETimeLine2.B, nLETimeLine2.getRulerLevel().LIZIZ);
                c2286541EVd.setListener(new InterfaceC2286591EVi() { // from class: X.1EVU
                    @Override // X.InterfaceC2286591EVi
                    public final void LIZLLL(TrackBean clipBean) {
                        Intrinsics.checkNotNullParameter(clipBean, "clipBean");
                    }

                    @Override // X.InterfaceC2286591EVi
                    public final void LIZ(FilterBean filterBean) {
                        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                        C1EVV clipListener = nLETimeLine2.getClipListener();
                        if (clipListener != null) {
                            clipListener.LIZ(filterBean);
                        }
                    }

                    @Override // X.InterfaceC2286591EVi
                    public final void LIZIZ(SlotBean slotBean) {
                        Intrinsics.checkNotNullParameter(slotBean, "slotBean");
                        C1EVV clipListener = nLETimeLine2.getClipListener();
                        if (clipListener != null) {
                            clipListener.LIZIZ(slotBean);
                        }
                    }

                    @Override // X.InterfaceC2286591EVi
                    public final void LIZJ(TrackBean clipBean) {
                        Intrinsics.checkNotNullParameter(clipBean, "clipBean");
                        C1EVV clipListener = nLETimeLine2.getClipListener();
                        if (clipListener != null) {
                            clipListener.LIZJ(clipBean);
                        }
                    }
                });
                C1EVS c1evs = nLETimeLine.x;
                C1EVS c1evs2 = null;
                if (c1evs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
                    c1evs = null;
                }
                c1evs.LIZIZ.add(trackBean);
                C1EVS c1evs3 = nLETimeLine.x;
                if (c1evs3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
                } else {
                    c1evs2 = c1evs3;
                }
                c1evs2.LIZJ.put(trackBean, c2286541EVd);
                nLETimeLine.addView(c2286541EVd);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Integer.valueOf(((HookCommentSpan) aLambdaS880S0100000_49.l0).c.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final VideoRecordFragment videoRecordFragment = (VideoRecordFragment) aLambdaS880S0100000_49.l0;
        return new Runnable() { // from class: X.1Dtj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue;
                View view = videoRecordFragment.getView();
                if (view != null) {
                    VideoRecordFragment videoRecordFragment2 = videoRecordFragment;
                    Boolean bool = videoRecordFragment2.currentNotResumeMain;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    videoRecordFragment2.exitAnimationEnd(view, zBooleanValue);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((SCRecordPageAbilityDelegate) aLambdaS880S0100000_49.l0).a.finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((UnifyConsoleBar) aLambdaS880S0100000_49.l0, R.id._3sp_res_0x7f0ac150);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((UnifyConsoleBar) aLambdaS880S0100000_49.l0, R.id.w6h);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((UnifyConsoleBar) aLambdaS880S0100000_49.l0, R.id._3s7_res_0x7f0ac162);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((UnifyConsoleBar) aLambdaS880S0100000_49.l0, R.id._3s6_res_0x7f0ac161);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((UnifyConsoleBar) aLambdaS880S0100000_49.l0, R.id.ygy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final CommodityGridChildPlayManager commodityGridChildPlayManager = (CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0;
        return new InterfaceC872300Y3t() { // from class: X.1Eeu
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC872300Y3t
            public final Object getAdapter() {
                return ((RecyclerView) commodityGridChildPlayManager.b.getView()).getAdapter();
            }

            @Override // X.InterfaceC872300Y3t
            public final Fragment getContainerFragment() {
                InterfaceC872300Y3t interfaceC872300Y3t = commodityGridChildPlayManager.c.e;
                if (interfaceC872300Y3t != null) {
                    return interfaceC872300Y3t.getContainerFragment();
                }
                return null;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                InterfaceC872300Y3t interfaceC872300Y3t = commodityGridChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || !interfaceC872300Y3t.M()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                Context context;
                InterfaceC872300Y3t interfaceC872300Y3t = commodityGridChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || (context = interfaceC872300Y3t.getContext()) == null) {
                    LynxContext lynxContext = commodityGridChildPlayManager.b.getLynxContext();
                    Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
                    return lynxContext;
                }
                return context;
            }

            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                String identifier;
                InterfaceC872300Y3t interfaceC872300Y3t = commodityGridChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || (identifier = interfaceC872300Y3t.getIdentifier()) == null) {
                    return "";
                }
                return identifier;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                C1181120gjT.LIZ("SearchListData", "get-onIsActiveChangeListener(========)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get-onIsActiveChangeListener(");
                sb.append(commodityGridChildPlayManager.a.LJIILJJIL);
                sb.append(')');
                C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get-onIsActiveChangeListener(");
                sb2.append(commodityGridChildPlayManager.c.c);
                sb2.append(')');
                C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb2));
                C1181120gjT.LIZ("SearchListData", "get-onIsActiveChangeListener(========)");
                CommodityGridChildPlayManager commodityGridChildPlayManager2 = commodityGridChildPlayManager;
                if (commodityGridChildPlayManager2.a.LJIILJJIL && commodityGridChildPlayManager2.c.c) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final SearchListChildPlayManager searchListChildPlayManager = (SearchListChildPlayManager) aLambdaS880S0100000_49.l0;
        return new InterfaceC872300Y3t() { // from class: X.1Eev
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC872300Y3t
            public final Object getAdapter() {
                return ((RecyclerView) searchListChildPlayManager.b.getView()).getAdapter();
            }

            @Override // X.InterfaceC872300Y3t
            public final Fragment getContainerFragment() {
                InterfaceC872300Y3t interfaceC872300Y3t = searchListChildPlayManager.c.e;
                if (interfaceC872300Y3t != null) {
                    return interfaceC872300Y3t.getContainerFragment();
                }
                return null;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                InterfaceC872300Y3t interfaceC872300Y3t = searchListChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || !interfaceC872300Y3t.M()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                Context context;
                InterfaceC872300Y3t interfaceC872300Y3t = searchListChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || (context = interfaceC872300Y3t.getContext()) == null) {
                    LynxContext lynxContext = searchListChildPlayManager.b.getLynxContext();
                    Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
                    return lynxContext;
                }
                return context;
            }

            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                String identifier;
                InterfaceC872300Y3t interfaceC872300Y3t = searchListChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || (identifier = interfaceC872300Y3t.getIdentifier()) == null) {
                    return "";
                }
                return identifier;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                InterfaceC872300Y3t interfaceC872300Y3t;
                SearchListChildPlayManager searchListChildPlayManager2 = searchListChildPlayManager;
                if (!searchListChildPlayManager2.a.LJIJ) {
                    return false;
                }
                SearchListPlayManager searchListPlayManager = searchListChildPlayManager2.c;
                if (!searchListPlayManager.c || (interfaceC872300Y3t = searchListPlayManager.e) == null || !interfaceC872300Y3t.isActive()) {
                    return false;
                }
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final SearchStackChildPlayManager searchStackChildPlayManager = (SearchStackChildPlayManager) aLambdaS880S0100000_49.l0;
        return new InterfaceC872300Y3t() { // from class: X.1Eew
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC872300Y3t
            public final Object getAdapter() {
                return ((RecyclerView) searchStackChildPlayManager.b.getView()).getAdapter();
            }

            @Override // X.InterfaceC872300Y3t
            public final Fragment getContainerFragment() {
                InterfaceC872300Y3t interfaceC872300Y3t = searchStackChildPlayManager.c.e;
                if (interfaceC872300Y3t != null) {
                    return interfaceC872300Y3t.getContainerFragment();
                }
                return null;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                InterfaceC872300Y3t interfaceC872300Y3t = searchStackChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || !interfaceC872300Y3t.M()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                Context context;
                InterfaceC872300Y3t interfaceC872300Y3t = searchStackChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || (context = interfaceC872300Y3t.getContext()) == null) {
                    LynxContext lynxContext = searchStackChildPlayManager.b.getLynxContext();
                    Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
                    return lynxContext;
                }
                return context;
            }

            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                String identifier;
                InterfaceC872300Y3t interfaceC872300Y3t = searchStackChildPlayManager.c.e;
                if (interfaceC872300Y3t == null || (identifier = interfaceC872300Y3t.getIdentifier()) == null) {
                    return "";
                }
                return identifier;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                InterfaceC872300Y3t interfaceC872300Y3t;
                SearchStackChildPlayManager searchStackChildPlayManager2 = searchStackChildPlayManager;
                if (!searchStackChildPlayManager2.a.LJIIIZ || (interfaceC872300Y3t = searchStackChildPlayManager2.c.e) == null || !interfaceC872300Y3t.isActive()) {
                    return false;
                }
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final SearchStackLayoutManager searchStackLayoutManager = (SearchStackLayoutManager) aLambdaS880S0100000_49.l0;
        return new RecyclerView.OnFlingListener() { // from class: X.1Ede
            @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
            public final boolean onFling(int i, int i2) {
                SearchStackLayoutManager.FlingOrientation flingOrientation;
                SearchStackLayoutManager searchStackLayoutManager2 = searchStackLayoutManager;
                int i3 = searchStackLayoutManager2.n;
                if (i > i3) {
                    flingOrientation = SearchStackLayoutManager.FlingOrientation.RIGHT_TO_LEFT;
                } else if (i < (-i3)) {
                    flingOrientation = SearchStackLayoutManager.FlingOrientation.LEFT_TO_RIGHT;
                } else {
                    flingOrientation = SearchStackLayoutManager.FlingOrientation.NONE;
                }
                searchStackLayoutManager2.f13730m = flingOrientation;
                int width = searchStackLayoutManager2.getWidth() * (searchStackLayoutManager.LJIJJLI() - 1);
                SearchStackLayoutManager searchStackLayoutManager3 = searchStackLayoutManager;
                int i4 = searchStackLayoutManager3.j;
                if (1 <= i4 && i4 < width) {
                    searchStackLayoutManager3.l = true;
                }
                searchStackLayoutManager3.LJIILLIIL();
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new ASListenerS35S0100000_49((SearchStackLayoutManager) aLambdaS880S0100000_49.l0, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new C2290181Edp(((SearchStackManager) aLambdaS880S0100000_49.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final C2311311FSk c2311311FSk = (C2311311FSk) aLambdaS880S0100000_49.l0;
        return new C0GR3() { // from class: X.1EJR
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                Boolean boolValueOf;
                if (i == 4) {
                    NavigationScene navigationSceneLIZ = C0GY5.LIZ(c2311311FSk);
                    if (navigationSceneLIZ != null) {
                        boolValueOf = Boolean.valueOf(C703150RbK.LIZIZ(navigationSceneLIZ, C2311311FSk.class));
                    } else {
                        boolValueOf = null;
                    }
                    if (C098S.LIZIZ(boolValueOf)) {
                        c2311311FSk.a.close(false);
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((PreviewContainerScene) aLambdaS880S0100000_49.l0).findViewById(R.id.i4y);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (ViewPager) ((PreviewContainerScene) aLambdaS880S0100000_49.l0).findViewById(R.id._415_res_0x7f0ac914);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new PreviewContainerScene(((PreviewContainerUIComponent) aLambdaS880S0100000_49.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Boolean.valueOf(((AsyncBindManager) aLambdaS880S0100000_49.l0).LJIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((IndividualBindConfig) aLambdaS880S0100000_49.l0).getOnComplete().invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((MainThreadCheckTask) aLambdaS880S0100000_49.l0).c.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((MainThreadCheckTask) aLambdaS880S0100000_49.l0).c.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Boolean.valueOf(((PredictionVhManagerV2) aLambdaS880S0100000_49.l0).LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        PredictionVhManagerV2 predictionVhManagerV2 = (PredictionVhManagerV2) aLambdaS880S0100000_49.l0;
        predictionVhManagerV2.LIZLLL = false;
        predictionVhManagerV2.LIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((TrimTrackScrollerHelper) aLambdaS880S0100000_49.l0).a.onClick();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((MiniAppCardClient) aLambdaS880S0100000_49.l0).innerResumeCast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((MiniAppCardClient) aLambdaS880S0100000_49.l0).innerResumeCast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((MiniAppCardClient) aLambdaS880S0100000_49.l0).innerResumeCast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveFragment) aLambdaS880S0100000_49.l0).bindRipsUI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Boolean.valueOf(((GXTemplateInfo) aLambdaS880S0100000_49.l0).checkJS());
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLivePreviewBgEditDialog) aLambdaS880S0100000_49.l0).mobClickEvent("click_image");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLivePreviewInteractionUI) aLambdaS880S0100000_49.l0).bindNormalUI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatLiveStatusTagUI) aLambdaS880S0100000_49.l0).getLiveServiceLogic().c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveServiceLogic liveServiceLogic = ((FormatLiveSubtitleLogic) aLambdaS880S0100000_49.l0).getLiveServiceLogic();
        if (liveServiceLogic != null) {
            return liveServiceLogic.c;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatCanClearScreenUI) aLambdaS880S0100000_49.l0).bindNormalUI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveInteractionUI) aLambdaS880S0100000_49.l0).bindNormalUI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveMessageUI.AnonymousClass3) aLambdaS880S0100000_49.l0).b = 0.0f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveMusicPanelLogic) aLambdaS880S0100000_49.l0).selectMusic(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveServiceLogic liveServiceLogic = ((FormatLiveBgmSwitchUI) aLambdaS880S0100000_49.l0).getLiveServiceLogic();
        if (liveServiceLogic != null) {
            return liveServiceLogic.c;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatLiveDebugMessageUI) aLambdaS880S0100000_49.l0).getLiveServiceLogic().c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveServiceLogic liveServiceLogic = ((FormatLiveExplainSubtitleLogic) aLambdaS880S0100000_49.l0).getLiveServiceLogic();
        if (liveServiceLogic != null) {
            return liveServiceLogic.c;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveConvContentPlayerUI) aLambdaS880S0100000_49.l0).bindNormalUI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatLiveVideoContentPlayerUI) aLambdaS880S0100000_49.l0).getLiveServiceLogic().c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final FormatLiveMessageServiceLogic formatLiveMessageServiceLogic = (FormatLiveMessageServiceLogic) aLambdaS880S0100000_49.l0;
        return new C1E0X() { // from class: X.1Dzy
            @Override // X.C1E0X
            public final void LIZ(C1E0E c1e0e) {
                FormatLiveMessageServiceLogic formatLiveMessageServiceLogic2 = formatLiveMessageServiceLogic;
                formatLiveMessageServiceLogic2.getClass();
                String jSONString = FormatExtensionKtKt.toJSONString(new C2278621E0r());
                C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_PingReq.getType(), jSONString, formatLiveMessageServiceLogic2.LJIJI(), null, System.currentTimeMillis());
                InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = formatLiveMessageServiceLogic2.LJIIZILJ();
                if (interfaceC2278411DzwLJIIZILJ != null) {
                    interfaceC2278411DzwLJIIZILJ.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), c1e0e);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatRtcStreamAudioLogic) aLambdaS880S0100000_49.l0).getLiveServiceLogic().c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveRtcServiceLogic formatRtcServiceLogic = ((FormatRtcStreamAudioLogic) aLambdaS880S0100000_49.l0).getFormatRtcServiceLogic();
        if (formatRtcServiceLogic != null) {
            return formatRtcServiceLogic.d;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveRtcServiceLogic formatRtcServiceLogic = ((FormatRtcStreamAudioUI) aLambdaS880S0100000_49.l0).getFormatRtcServiceLogic();
        if (formatRtcServiceLogic != null) {
            return formatRtcServiceLogic.d;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatLiveVideoUI) aLambdaS880S0100000_49.l0).getLiveServiceLogic().c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatLiveXplayLogic) aLambdaS880S0100000_49.l0).getLiveServiceLogic().c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatLiveXplayUI) aLambdaS880S0100000_49.l0).getLiveServiceLogic().c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatV1SwitchStreamStrategy) aLambdaS880S0100000_49.l0).LIZ.c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return ((FormatV2SwitchStreamStrategy) aLambdaS880S0100000_49.l0).LIZ.c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final ConvContentPlayer convContentPlayer = (ConvContentPlayer) aLambdaS880S0100000_49.l0;
        return new InterfaceC2278951E1y() { // from class: X.1E1n
            public final /* synthetic */ C2278791E1i LIZ;

            @Override // X.InterfaceC2278951E1y
            public final InterfaceC20091213cZ LIZ() {
                return this.LIZ.LIZ();
            }

            @Override // X.InterfaceC2278951E1y
            public final void LIZIZ() {
                this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC2278951E1y
            public final C1E22 getCover() {
                return new C1E22() { // from class: X.1E1m
                    public final /* synthetic */ C2278771E1g LIZ;

                    @Override // X.C1E22
                    public final void LIZ(Map<String, ? extends Object> map) {
                        this.LIZ.LIZ(map);
                    }

                    @Override // X.C1E22
                    public final boolean isVisible() {
                        return this.LIZ.isVisible();
                    }

                    {
                        C2278791E1i c2278791E1i = this.LIZIZ.LIZJ;
                        c2278791E1i.getClass();
                        this.LIZ = new C2278771E1g(c2278791E1i);
                    }

                    @Override // X.C1E22
                    public final void setVisible(boolean z, boolean z2) {
                        InterfaceC2278951E1y interfaceC2278951E1y;
                        C1E22 cover;
                        C2278791E1i c2278791E1i = this.LIZIZ.LIZJ;
                        c2278791E1i.getClass();
                        new C2278771E1g(c2278791E1i).setVisible(z, z2);
                        WeakReference<InterfaceC2278951E1y> weakReference = this.LIZIZ.LJIIIIZZ;
                        if (weakReference != null && (interfaceC2278951E1y = weakReference.get()) != null && (cover = interfaceC2278951E1y.getCover()) != null) {
                            cover.setVisible(z, z2);
                        }
                    }
                };
            }

            @Override // X.InterfaceC2278951E1y
            public final C1E23 getOpeningChatView() {
                return new C1E23() { // from class: X.1E1k
                    public final /* synthetic */ C2278801E1j LIZ;

                    @Override // X.C1E23
                    public final C1E26 LIZ() {
                        return this.LIZ.LIZ();
                    }

                    @Override // X.C1E23
                    public final C1E26 LIZIZ() {
                        return this.LIZ.LIZIZ();
                    }

                    @Override // X.C1E23
                    public final void LIZJ() {
                        this.LIZ.LIZJ();
                    }

                    @Override // X.C1E23
                    public final void LIZLLL(float f) {
                        this.LIZ.LIZLLL(f);
                    }

                    @Override // X.C1E23
                    public final C1E26 LJ() {
                        return this.LIZ.LJ();
                    }

                    @Override // X.C1E23
                    public final void LJFF() {
                        InterfaceC2278951E1y interfaceC2278951E1y;
                        C1E23 openingChatView;
                        C2278791E1i c2278791E1i = this.LIZIZ.LIZJ;
                        c2278791E1i.getClass();
                        new C2278801E1j(c2278791E1i).LJFF();
                        WeakReference<InterfaceC2278951E1y> weakReference = this.LIZIZ.LJIIIIZZ;
                        if (weakReference != null && (interfaceC2278951E1y = weakReference.get()) != null && (openingChatView = interfaceC2278951E1y.getOpeningChatView()) != null) {
                            openingChatView.LJFF();
                        }
                    }

                    {
                        C2278791E1i c2278791E1i = this.LIZIZ.LIZJ;
                        c2278791E1i.getClass();
                        this.LIZ = new C2278801E1j(c2278791E1i);
                    }

                    @Override // X.C1E23
                    public final void LJI(String content) {
                        InterfaceC2278951E1y interfaceC2278951E1y;
                        C1E23 openingChatView;
                        Intrinsics.checkNotNullParameter(content, "content");
                        C2278791E1i c2278791E1i = this.LIZIZ.LIZJ;
                        c2278791E1i.getClass();
                        new C2278801E1j(c2278791E1i).LJI(content);
                        WeakReference<InterfaceC2278951E1y> weakReference = this.LIZIZ.LJIIIIZZ;
                        if (weakReference != null && (interfaceC2278951E1y = weakReference.get()) != null && (openingChatView = interfaceC2278951E1y.getOpeningChatView()) != null) {
                            openingChatView.LJI(content);
                        }
                    }

                    @Override // X.C1E23
                    public final void setVisible(boolean z) {
                        InterfaceC2278951E1y interfaceC2278951E1y;
                        C1E23 openingChatView;
                        C2278791E1i c2278791E1i = this.LIZIZ.LIZJ;
                        c2278791E1i.getClass();
                        new C2278801E1j(c2278791E1i).setVisible(z);
                        WeakReference<InterfaceC2278951E1y> weakReference = this.LIZIZ.LJIIIIZZ;
                        if (weakReference != null && (interfaceC2278951E1y = weakReference.get()) != null && (openingChatView = interfaceC2278951E1y.getOpeningChatView()) != null) {
                            openingChatView.setVisible(z);
                        }
                    }
                };
            }

            {
                this.LIZ = this.LIZIZ.LIZJ;
            }

            @Override // X.InterfaceC2278951E1y
            public final void LIZJ(String content) {
                InterfaceC2278951E1y interfaceC2278951E1y;
                Intrinsics.checkNotNullParameter(content, "content");
                this.LIZIZ.LIZJ.LIZJ(content);
                WeakReference<InterfaceC2278951E1y> weakReference = this.LIZIZ.LJIIIIZZ;
                if (weakReference != null && (interfaceC2278951E1y = weakReference.get()) != null) {
                    interfaceC2278951E1y.LIZJ(content);
                }
            }

            @Override // X.InterfaceC2278951E1y
            public final void updateBackground(String str, int i) {
                InterfaceC2278951E1y interfaceC2278951E1y;
                this.LIZIZ.LIZJ.updateBackground(str, i);
                WeakReference<InterfaceC2278951E1y> weakReference = this.LIZIZ.LJIIIIZZ;
                if (weakReference != null && (interfaceC2278951E1y = weakReference.get()) != null) {
                    interfaceC2278951E1y.updateBackground(str, i);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((OpeningChatPopupPresenter) aLambdaS880S0100000_49.l0).LIZ.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((OpeningChatPopupPresenter) aLambdaS880S0100000_49.l0).LIZ.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        LiveGameFragment liveGameFragment = (LiveGameFragment) aLambdaS880S0100000_49.l0;
        return new C0B4U(liveGameFragment.l, liveGameFragment.n, liveGameFragment.f5600m);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new GridLayoutManager(((LiveGameFragment) aLambdaS880S0100000_49.l0).getContext(), 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        LiveDrawerEntranceCommonWidget liveDrawerEntranceCommonWidget = (LiveDrawerEntranceCommonWidget) aLambdaS880S0100000_49.l0;
        List<String> list = LiveDrawerEntranceCommonWidget.F;
        liveDrawerEntranceCommonWidget.zh(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final BaseTabFlipper baseTabFlipper = (BaseTabFlipper) aLambdaS880S0100000_49.l0;
        return new InterfaceC1613490ryq<Object>() { // from class: X.1E6m
            @Override // X.InterfaceC1613490ryq
            public final void onChange() {
                baseTabFlipper.LIZJ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new GiftSpeechSdkManager(((ASRManagerService) aLambdaS880S0100000_49.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        LiveRecordPreviewDialog liveRecordPreviewDialog = (LiveRecordPreviewDialog) aLambdaS880S0100000_49.l0;
        liveRecordPreviewDialog.publishVideo(1, liveRecordPreviewDialog.filePath, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((LiveCouponView) aLambdaS880S0100000_49.l0).setMButtonState(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final AnchorAsrManager anchorAsrManager = (AnchorAsrManager) aLambdaS880S0100000_49.l0;
        return new InterfaceC2279231E3a() { // from class: X.1E3j
            public String LIZ;

            @Override // X.C1E3X
            public final void LIZJ(C1E3W err) {
                Intrinsics.checkNotNullParameter(err, "err");
                int iLIZ = err.LIZ();
                if (iLIZ != 4001 && iLIZ != 4003) {
                    C1447190nec.LJII++;
                } else {
                    C1447190nec.LJI++;
                }
            }

            public final String LJ(String str) {
                String str2 = this.LIZ;
                if (str2 != null) {
                    String strSubstring = str2.substring(0, RangesKt___RangesKt.coerceAtMost(str.length(), str2.length()));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
                return str;
            }

            @Override // X.C1E3X
            public final void onStop(String reqId) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                TransmitHandler transmitHandler = anchorAsrManager.y;
                if (transmitHandler != null) {
                    QmiHandler.removeMessages2(transmitHandler, 23);
                    QmiHandler.removeMessages2(transmitHandler, 24);
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(25, reqId));
                }
            }

            @Override // X.C1E3X
            public final void onStart(String reqId) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                C1447190nec.LJFF++;
                String strLJIIL = anchorAsrManager.a.LJIIL();
                if (strLJIIL == null || strLJIIL.length() <= 0) {
                    strLJIIL = null;
                }
                this.LIZ = strLJIIL;
                TransmitHandler transmitHandler = anchorAsrManager.y;
                if (transmitHandler != null) {
                    AnchorAsrManager anchorAsrManager2 = anchorAsrManager;
                    transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(23, reqId), anchorAsrManager2.a.LJ() * 1000);
                    transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(24, reqId), anchorAsrManager2.a.LIZLLL() * 1000);
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(20, reqId));
                }
            }

            @Override // X.InterfaceC2279231E3a
            public final void LIZ(String reqId, String result) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                Intrinsics.checkNotNullParameter(result, "result");
                TransmitHandler transmitHandler = anchorAsrManager.y;
                if (transmitHandler != null) {
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(21, new C2279381E3p(reqId, LJ(result))));
                }
            }

            @Override // X.InterfaceC2279231E3a
            public final void LIZIZ(String reqId, String result) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                Intrinsics.checkNotNullParameter(result, "result");
                TransmitHandler transmitHandler = anchorAsrManager.y;
                if (transmitHandler != null) {
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(22, new C2279381E3p(reqId, LJ(result))));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final AnchorAsrManager anchorAsrManager = (AnchorAsrManager) aLambdaS880S0100000_49.l0;
        return new InterfaceC2279271E3e() { // from class: X.1E3o
            @Override // X.C1E3X
            public final void LIZJ(C1E3W err) {
                Intrinsics.checkNotNullParameter(err, "err");
            }

            @Override // X.C1E3X
            public final void onStart(String reqId) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                TransmitHandler transmitHandler = anchorAsrManager.y;
                if (transmitHandler != null) {
                    transmitHandler.sendEmptyMessageDelayed(12, 5000L);
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(10, reqId));
                }
            }

            @Override // X.C1E3X
            public final void onStop(String reqId) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                TransmitHandler transmitHandler = anchorAsrManager.y;
                if (transmitHandler != null) {
                    QmiHandler.removeMessages2(transmitHandler, 12);
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(13, reqId));
                }
            }

            @Override // X.InterfaceC2279271E3e
            public final void LIZLLL(long j, String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                TransmitHandler transmitHandler = anchorAsrManager.y;
                if (transmitHandler != null) {
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(11, new C1830430xck(keyword, j)));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Boolean.valueOf(((TelecomManager) aLambdaS880S0100000_49.l0).isInCall());
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new RenamedLruCache(((HunterCachePool) aLambdaS880S0100000_49.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((LearningRefreshLayout) aLambdaS880S0100000_49.l0).LJII(LearningRefreshState.TwoLevel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new C2280261E6z((ClassroomBaseActivity) aLambdaS880S0100000_49.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return WidgetManager.Companion.of(((Widget) aLambdaS880S0100000_49.l0).getLifecycle(), ((Widget) aLambdaS880S0100000_49.l0).requireWidgetHost$widget_release(), ((Widget) aLambdaS880S0100000_49.l0).getContentView());
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Context contextRequireContext = ((C2272481DqN) aLambdaS880S0100000_49.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        return new AsyncLayoutInflater(contextRequireContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Context contextRequireContext = ((C2272481DqN) aLambdaS880S0100000_49.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        return LayoutInflater.from(contextRequireContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new C2298551ErK(((MarkdownConfigManager) aLambdaS880S0100000_49.l0).LIZIZ().markdownDrawableLruCacheSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = (C1EGP) ((WeakReference) aLambdaS880S0100000_49.l0).get();
        if (c1egp != null) {
            return (C1EGO) c1egp.getService(C1EGO.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        boolean z;
        C2297351EpO c2297351EpO = ((CodeBlockWithLineNumberScrollableSpan) aLambdaS880S0100000_49.l0).b.LJII;
        if (c2297351EpO != null) {
            z = c2297351EpO.LIZ;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp;
        WeakReference<C1EGP> weakReference = ((BlenderSettingsPrefetchService) aLambdaS880S0100000_49.l0).LIZ;
        if (weakReference != null && (c1egp = weakReference.get()) != null) {
            return (C1EGO) c1egp.getService(C1EGO.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Task.call(new ACallableS435S0100000_49((Observer) aLambdaS880S0100000_49.l0, 3), Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Task.call(new ACallableS435S0100000_49((Observer) aLambdaS880S0100000_49.l0, 4), Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (BottomSheetContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AbsBottomSheetView) aLambdaS880S0100000_49.l0).getRootView(), R.id.b_1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp;
        WeakReference<C1EGP> weakReference = ((BlenderSettingsPrefetchService) aLambdaS880S0100000_49.l0).LIZ;
        if (weakReference != null && (c1egp = weakReference.get()) != null) {
            return (C1EGI) c1egp.getService(C1EGI.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Lazy lazy = ECAIGuideMarkdown.LIZ;
        return ECAIGuideMarkdown.LIZ(new C498040JYh(new ECAIMarkdownLynxShadowNode$mMarkdown$2$1((ECAIMarkdownLynxShadowNode) aLambdaS880S0100000_49.l0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Lazy lazy = ECAIGuideMarkdown.LIZ;
        return ECAIGuideMarkdown.LIZ(new C498020JYf(new ECAIMarkdownLynxUI$markdown$2$1((ECAIMarkdownLynxUI) aLambdaS880S0100000_49.l0), ((ECAIMarkdownLynxUI) aLambdaS880S0100000_49.l0).getView()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Lazy lazy = ECAIGuideMarkdown.LIZ;
        return ECAIGuideMarkdown.LIZ(new C03U9(new TextRender$markdown$2$1((TextRender) aLambdaS880S0100000_49.l0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp;
        C1EGS c1egsLJI;
        WeakReference<C1EGP> weakReference = ((BlenderSettingsPrefetchService) aLambdaS880S0100000_49.l0).LIZ;
        if (weakReference == null || (c1egp = weakReference.get()) == null || (c1egsLJI = c1egp.LJI()) == null) {
            return null;
        }
        return c1egsLJI.LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp;
        WeakReference<C1EGP> weakReference = ((BlenderSettingsPrefetchService) aLambdaS880S0100000_49.l0).LIZ;
        if (weakReference != null && (c1egp = weakReference.get()) != null) {
            return (C1EGU) c1egp.getService(C1EGU.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginDialog("m.l.lynx.svs.impl", "style_optimize", 1);
        C786720Ump.LIZ("cancel");
        ((C2282591EFy) aLambdaS880S0100000_49.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C786720Ump.LIZ("retry");
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginDialog("m.l.lynx.svs.impl", "style_optimize", 4);
        ((C2282591EFy) aLambdaS880S0100000_49.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioUI) aLambdaS880S0100000_49.l0).context, R.color.__res_0x7f060ec1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Integer.valueOf((int) UIUtils.dip2Px(((AudioUI) aLambdaS880S0100000_49.l0).getUiContext(), 264.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (Context) ((AudioUI) aLambdaS880S0100000_49.l0).getInjectionAware().get(Context.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderLynxTemplateService) aLambdaS880S0100000_49.l0).LIZIZ.get();
        if (c1egp != null) {
            return (C1EGO) c1egp.getService(C1EGO.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FragmentManager childFragmentManager = ((Fragment) ((FragmentRipsWrapperUI) aLambdaS880S0100000_49.l0).getInjectionAware().get(Fragment.class, null)).getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return childFragmentManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Integer.valueOf(ViewConfiguration.get(((LongPressEventDelegate) aLambdaS880S0100000_49.l0).LIZ.getContext()).getScaledTouchSlop() / 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment goodsShelvesDialogFragment = (com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment) aLambdaS880S0100000_49.l0;
        return (LiveGoodsShelvesViewModel) ViewModelProviders.of(goodsShelvesDialogFragment, new ViewModelProvider.Factory() { // from class: X.1Dpc
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = new LiveGoodsShelvesViewModel(goodsShelvesDialogFragment.getUniqueKey());
                Bundle arguments = goodsShelvesDialogFragment.getArguments();
                boolean z = false;
                if (arguments != null) {
                    z = arguments.getBoolean("is_from_preview", false);
                }
                liveGoodsShelvesViewModel.C = z;
                return liveGoodsShelvesViewModel;
            }
        }).get(LiveGoodsShelvesViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LuckyBagGuideView) aLambdaS880S0100000_49.l0).getLuckyBagGuideView(), R.id.s97);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderLynxTemplateService) aLambdaS880S0100000_49.l0).LIZIZ.get();
        if (c1egp != null) {
            return (C1EGU) c1egp.getService(C1EGU.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).LJJLIIIJLLLLLLLZ();
        ViewGroup viewGroup = ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).b;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1EHH) ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).LJIILL().invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1EHH) ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).LJII().invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        String string = ((ProductionViewModel) aLambdaS880S0100000_49.l0).a.getString("client_icon");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        String string = ((ProductionViewModel) aLambdaS880S0100000_49.l0).a.getString("client_name");
        if (string == null) {
            return "第三方";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        String string = ((ProductionViewModel) aLambdaS880S0100000_49.l0).a.getString("from_open_id");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View viewRequireViewById = ((PreviewRootScene) aLambdaS880S0100000_49.l0).requireViewById(R.id._0zg_res_0x7f0aaf7c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        return viewRequireViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View viewRequireViewById = ((PreviewRootScene) aLambdaS880S0100000_49.l0).requireViewById(R.id._00u_res_0x7f0aafb2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        return viewRequireViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View viewRequireViewById = ((PreviewRootScene) aLambdaS880S0100000_49.l0).requireViewById(R.id.b9x);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        return (VideoMixedView) viewRequireViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((BaseOpenVideoLoadMoreFragment) aLambdaS880S0100000_49.l0).getRootView(), R.id.uje);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        RecordIconsRotateAnimComponent recordIconsRotateAnimComponent = (RecordIconsRotateAnimComponent) aLambdaS880S0100000_49.l0;
        return ((C0R1H) recordIconsRotateAnimComponent.p.getValue(recordIconsRotateAnimComponent, RecordIconsRotateAnimComponent.r[1])).l0().getCameraController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        RelatedSearchFragment fragment = (RelatedSearchFragment) aLambdaS880S0100000_49.l0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (VisionSearchViewModel) ViewModelProviders.of(fragment).get(VisionSearchViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderLynxViewNotifier) aLambdaS880S0100000_49.l0).LIZ.get();
        if (c1egp != null) {
            return (AnonymousClass0294) c1egp.getService(AnonymousClass0294.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        int i;
        C1919870zx0 c1919870zx0 = ((BaseWordSelector) aLambdaS880S0100000_49.l0).LIZ;
        if (c1919870zx0 != null) {
            i = c1919870zx0.LIZ;
        } else {
            i = 1719254015;
        }
        return new BackgroundColorSpan(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        NoviceGuideUIComponent noviceGuideUIComponent = (NoviceGuideUIComponent) aLambdaS880S0100000_49.l0;
        noviceGuideUIComponent.getClass();
        noviceGuideUIComponent.postState(AFLambdaS408S0000000_49.get$arr$(47));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        NoviceGuideUIComponent noviceGuideUIComponent = (NoviceGuideUIComponent) aLambdaS880S0100000_49.l0;
        noviceGuideUIComponent.getClass();
        noviceGuideUIComponent.postState(AFLambdaS408S0000000_49.get$arr$(47));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        NoviceGuideUIComponent noviceGuideUIComponent = (NoviceGuideUIComponent) aLambdaS880S0100000_49.l0;
        noviceGuideUIComponent.getClass();
        noviceGuideUIComponent.postState(AFLambdaS408S0000000_49.get$arr$(47));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Integer.valueOf(UnitUtils.px2dp(ScreenUtils.getFixedScreenWidth(C2274291DtI.LJ((C2383091IAm) aLambdaS880S0100000_49.l0))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderLynxViewNotifier) aLambdaS880S0100000_49.l0).LIZ.get();
        if (c1egp != null) {
            return (InterfaceC2282811EGu) c1egp.getService(InterfaceC2282811EGu.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Float.valueOf(UIUtils.dip2Px(((HookCommentSpan) aLambdaS880S0100000_49.l0).a, 24.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        HookCommentSpan hookCommentSpan = (HookCommentSpan) aLambdaS880S0100000_49.l0;
        return Float.valueOf(UIUtils.dip2Px(hookCommentSpan.a, hookCommentSpan.c.LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        HookCommentSpan hookCommentSpan = (HookCommentSpan) aLambdaS880S0100000_49.l0;
        return Float.valueOf(UIUtils.dip2Px(hookCommentSpan.a, hookCommentSpan.c.LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        HookCommentSpan hookCommentSpan = (HookCommentSpan) aLambdaS880S0100000_49.l0;
        return Float.valueOf(UIUtils.dip2Px(hookCommentSpan.a, hookCommentSpan.c.LIZLLL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        HookCommentSpan hookCommentSpan = (HookCommentSpan) aLambdaS880S0100000_49.l0;
        return Float.valueOf(UIUtils.dip2Px(hookCommentSpan.a, hookCommentSpan.c.LJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        HookCommentSpan hookCommentSpan = (HookCommentSpan) aLambdaS880S0100000_49.l0;
        return Float.valueOf(UIUtils.dip2Px(hookCommentSpan.a, hookCommentSpan.c.LJFF));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Float.valueOf(UIUtils.dip2Px(((HookCommentSpan) aLambdaS880S0100000_49.l0).a, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "lifecycleDispatcher onErrorAction");
        CreativeMonitorExperiment.LIZLLL(null, 1, "lifecycleDispatcher onErrorAction");
        ((VideoRecordFragment) aLambdaS880S0100000_49.l0).realRemoveFragment(null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderLynxViewNotifier) aLambdaS880S0100000_49.l0).LIZ.get();
        if (c1egp != null) {
            return (C1EGO) c1egp.getService(C1EGO.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Integer.valueOf(UIUtils.getScreenWidth(((FlingRecyclerView) aLambdaS880S0100000_49.l0).getContext()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1EHJ) ((RecordTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).a.invoke(Boolean.TRUE, ((RecordTextInputScene) aLambdaS880S0100000_49.l0).y);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((C1EHI) ((EditTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).a.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderLynxViewNotifier) aLambdaS880S0100000_49.l0).LIZ.get();
        if (c1egp != null) {
            return (InterfaceC2282831EGw) c1egp.getService(InterfaceC2282831EGw.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Context sceneContext = ((EditTextInputScene) aLambdaS880S0100000_49.l0).getSceneContext();
        if (sceneContext != null) {
            return sceneContext.getDrawable(R.drawable.__res_0x7f0805a8);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Context sceneContext = ((EditTextInputScene) aLambdaS880S0100000_49.l0).getSceneContext();
        if (sceneContext != null) {
            return sceneContext.getDrawable(R.drawable.__res_0x7f0805ab);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        UnifyVideoTrackAdapter unifyVideoTrackAdapterLLJJIJIL = ((TrimEditPanelScene) aLambdaS880S0100000_49.l0).LLJJIJIL();
        if (!unifyVideoTrackAdapterLLJJIJIL.P) {
            unifyVideoTrackAdapterLLJJIJIL.P = true;
            C1395270mIs.LIZJ(0L, new ALambdaS880S0100000_49(unifyVideoTrackAdapterLLJJIJIL, 241));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((TrimEditPanelScene) aLambdaS880S0100000_49.l0).getUiActions().LJI.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderLynxViewNotifier) aLambdaS880S0100000_49.l0).LIZ.get();
        if (c1egp != null) {
            return (C1EGI) c1egp.getService(C1EGI.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        int i = ((UnifyVideoTrackAdapter) aLambdaS880S0100000_49.l0).c;
        for (int i2 = 0; i2 < i; i2++) {
            ((UnifyVideoTrackAdapter) aLambdaS880S0100000_49.l0).notifyItemChanged(i2, "update_frame");
        }
        ((UnifyVideoTrackAdapter) aLambdaS880S0100000_49.l0).P = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C875950YHu c875950YHu;
        C0YD0 c0yd0 = ((C2290801Eep) aLambdaS880S0100000_49.l0).LIZ.LIZ;
        if (c0yd0 != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("jump");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C875950YHu c875950YHu;
        C0YD0 c0yd0 = ((SearchListBounceManager) aLambdaS880S0100000_49.l0).a.LIZ;
        if (c0yd0 != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("jump");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderViewService) aLambdaS880S0100000_49.l0).LIZIZ.get();
        if (c1egp != null) {
            return (C1EGO) c1egp.getService(C1EGO.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SearchMultiVideoScrollObserver searchMultiVideoScrollObserver = new SearchMultiVideoScrollObserver((SearchListPlayManager) aLambdaS880S0100000_49.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init mParentAutoPlayObserver: ");
        sb.append(searchMultiVideoScrollObserver);
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        return searchMultiVideoScrollObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EGP c1egp = ((BlenderViewService) aLambdaS880S0100000_49.l0).LIZIZ.get();
        if (c1egp != null) {
            return (InterfaceC2282811EGu) c1egp.getService(InterfaceC2282811EGu.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SearchMultiVideoScrollObserver searchMultiVideoScrollObserver = new SearchMultiVideoScrollObserver((SearchStackPlayManager) aLambdaS880S0100000_49.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init mParentAutoPlayObserver: ");
        sb.append(searchMultiVideoScrollObserver);
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        return searchMultiVideoScrollObserver;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Context context = ((SearchStackStyleManager) aLambdaS880S0100000_49.l0).b.getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new SearchStackLayoutManager(context, ((SearchStackStyleManager) aLambdaS880S0100000_49.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((PreviewContainerScene) aLambdaS880S0100000_49.l0).getUiActions().LIZ.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new C1758120vk7(new ALambdaS847S0100000_16((PreviewContainerUIComponent) aLambdaS880S0100000_49.l0, 1292), new ALambdaS933S0100000_49((PreviewContainerUIComponent) aLambdaS880S0100000_49.l0, 295));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatAudioManagerV2 formatAudioManagerV2 = (FormatAudioManagerV2) aLambdaS880S0100000_49.l0;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData = formatAudioManagerV2.LJFF;
        String str = formatAudioManagerV2.LIZJ;
        if (str == null) {
            str = "";
        }
        mutableLiveData.postValue(new Pair<>(str, Boolean.FALSE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View view = ((MiniAppCardClient) aLambdaS880S0100000_49.l0).mockView;
        if (view != null) {
            MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS880S0100000_49.l0;
            miniAppCardClient.logInfo("pauseCast");
            miniAppCardClient.getCanvasRenderer().removeExtraSurface(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View view = ((MiniAppCardClient) aLambdaS880S0100000_49.l0).mockView;
        if (view != null) {
            MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS880S0100000_49.l0;
            miniAppCardClient.logInfo("stopCast");
            miniAppCardClient.getCanvasRenderer().removeExtraSurface(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveSingleFeedCard formatLiveSingleFeedCard = (FormatLiveSingleFeedCard) aLambdaS880S0100000_49.l0;
        InterfaceC1662260tFV interfaceC1662260tFV = formatLiveSingleFeedCard.M;
        if (interfaceC1662260tFV == null) {
            WeakReference<InterfaceC1662260tFV> weakReference = formatLiveSingleFeedCard.V;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return interfaceC1662260tFV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveSubtitleLogic formatLiveSubtitleLogic = (FormatLiveSubtitleLogic) aLambdaS880S0100000_49.l0;
        formatLiveSubtitleLogic.setState(new ALambdaS933S0100000_49(formatLiveSubtitleLogic, 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveMusicPanelLogic) aLambdaS880S0100000_49.l0).setState(AFLambdaS408S0000000_49.get$arr$(12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveMusicPanelLogic) aLambdaS880S0100000_49.l0).setState(AFLambdaS408S0000000_49.get$arr$(13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        UIScene uIScene = (UIScene) ((UISlotComponent) aLambdaS880S0100000_49.l0).getSceneInstance().invoke();
        ((UISlotComponent) aLambdaS880S0100000_49.l0).attachStateAndAction(uIScene);
        return uIScene;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((FormatLiveComponentContentPlayerLogic) aLambdaS880S0100000_49.l0).setState(AFLambdaS381S0000000_23.get$arr$(5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveErrorLogic formatLiveErrorLogic = (FormatLiveErrorLogic) aLambdaS880S0100000_49.l0;
        FormatLiveServiceLogic formatLiveServiceLogic = (FormatLiveServiceLogic) formatLiveErrorLogic.d.getValue(formatLiveErrorLogic, FormatLiveErrorLogic.o[0]);
        if (formatLiveServiceLogic != null) {
            return formatLiveServiceLogic.c;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveExplainServiceLogic formatLiveExplainServiceLogic = (FormatLiveExplainServiceLogic) aLambdaS880S0100000_49.l0;
        FormatLiveServiceLogic formatLiveServiceLogic = (FormatLiveServiceLogic) formatLiveExplainServiceLogic.f.getValue(formatLiveExplainServiceLogic, FormatLiveExplainServiceLogic.k[1]);
        if (formatLiveServiceLogic != null) {
            return formatLiveServiceLogic.c;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveMessageServiceLogic formatLiveMessageServiceLogic = (FormatLiveMessageServiceLogic) aLambdaS880S0100000_49.l0;
        FormatLiveServiceLogic formatLiveServiceLogic = (FormatLiveServiceLogic) formatLiveMessageServiceLogic.e.getValue(formatLiveMessageServiceLogic, FormatLiveMessageServiceLogic.r[1]);
        if (formatLiveServiceLogic != null) {
            return formatLiveServiceLogic.c;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FormatLiveRtcServiceLogic formatLiveRtcServiceLogic = (FormatLiveRtcServiceLogic) aLambdaS880S0100000_49.l0;
        return ((FormatLiveServiceLogic) formatLiveRtcServiceLogic.f.getValue(formatLiveRtcServiceLogic, FormatLiveRtcServiceLogic.o[0])).c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS880S0100000_49 aLambdaS880S0100000_49) throws IllegalAccessException, InstantiationException {
        UISlotComponent uISlotComponent = (UISlotComponent) aLambdaS880S0100000_49.l0;
        AbstractC2274651Dts abstractC2274651DtsCreateScene = uISlotComponent.createScene(uISlotComponent.getUiClass$als_release());
        Intrinsics.checkNotNull(abstractC2274651DtsCreateScene, "null cannot be cast to non-null type SCENE of com.bytedance.als.ui.UISlotComponent");
        return abstractC2274651DtsCreateScene;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1E29 c1e29 = (C1E29) aLambdaS880S0100000_49.l0;
        c1e29.LJFF = true;
        PlayerTaskQueue playerTaskQueue = c1e29.LIZJ;
        if (playerTaskQueue != null) {
            playerTaskQueue.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        if (!((OpeningChatPopupPresenter) aLambdaS880S0100000_49.l0).LIZLLL.isStarted()) {
            ((OpeningChatPopupPresenter) aLambdaS880S0100000_49.l0).LIZLLL.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View view = ((LiveGameFragment) aLambdaS880S0100000_49.l0).d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jsh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return (C2279001E2d) C183P.LIZIZ((LiveGameFragment) aLambdaS880S0100000_49.l0, null).LIZ(C2279001E2d.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Function1<? super InterfaceC20524015Cp<T>, Unit> function1 = ((RotateInnerRequest) aLambdaS880S0100000_49.l0).LJ.LIZLLL;
        if (function1 != 0) {
            RotateListener rotateListener = new RotateListener();
            function1.invoke(rotateListener);
            return rotateListener;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new MutableStateContainer(((UIStateComponent) aLambdaS880S0100000_49.l0).getDefaultStates().invoke());
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((LiveAudienceBacktrackPreviewDialog) aLambdaS880S0100000_49.l0).publishVideo(1);
        ((LiveAudienceBacktrackPreviewDialog) aLambdaS880S0100000_49.l0).logPublish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((LiveAudienceBacktrackPreviewDialog) aLambdaS880S0100000_49.l0).publishVideo(2);
        ((LiveAudienceBacktrackPreviewDialog) aLambdaS880S0100000_49.l0).logSaveDraft();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        VipRecordMethod vipRecordMethod = (VipRecordMethod) aLambdaS880S0100000_49.l0;
        VipRecordResultModel.Code code = VipRecordResultModel.Code.REQUESTING_PERMISSION;
        vipRecordMethod.getClass();
        vipRecordMethod.finishWithResult(VipRecordMethod.LJIIIIZZ(code));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new Pair(((LiveState2) aLambdaS880S0100000_49.l0).LIZ.getValue(), ((LiveState2) aLambdaS880S0100000_49.l0).LIZIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        VipRecordMethod vipRecordMethod = (VipRecordMethod) aLambdaS880S0100000_49.l0;
        VipRecordResultModel.Code code = VipRecordResultModel.Code.NO_USER_PERMISSION;
        vipRecordMethod.getClass();
        vipRecordMethod.finishWithResult(VipRecordMethod.LJIIIIZZ(code));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return Boolean.valueOf(((RealRoomController) aLambdaS880S0100000_49.l0).LJJIIJZLJL().LJLJL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C1EM4 c1em4 = (C1EM4) aLambdaS880S0100000_49.l0;
        PopupWindow popupWindow = c1em4.a;
        if (popupWindow != null && popupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(c1em4.a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((LearningRefreshLayout) aLambdaS880S0100000_49.l0).getClass();
        ((LearningRefreshLayout) aLambdaS880S0100000_49.l0).setState(LearningRefreshState.TwoLevelReleased);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        LynxOverlayDialogNG lynxOverlayDialogNG = (LynxOverlayDialogNG) aLambdaS880S0100000_49.l0;
        LynxContext lynxContext = lynxOverlayDialogNG.overlay.getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "overlay.lynxContext");
        return Integer.valueOf(lynxOverlayDialogNG.getStatusBarHeight(lynxContext));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final GoodsShelvesDialogFragment goodsShelvesDialogFragment = (GoodsShelvesDialogFragment) aLambdaS880S0100000_49.l0;
        return (com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel) ViewModelProviders.of(goodsShelvesDialogFragment, new ViewModelProvider.Factory() { // from class: X.1Dpb
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = new com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel(goodsShelvesDialogFragment.getUniqueKey());
                Bundle arguments = goodsShelvesDialogFragment.getArguments();
                boolean z = false;
                if (arguments != null) {
                    z = arguments.getBoolean("is_from_preview", false);
                }
                liveGoodsShelvesViewModel.C = z;
                return liveGoodsShelvesViewModel;
            }
        }).get(com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        WidgetManager widgetManager = (WidgetManager) aLambdaS880S0100000_49.l0;
        Iterator<Widget> it = widgetManager.widgets.iterator();
        while (it.hasNext()) {
            Widget it2 = it.next();
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            widgetManager.unload(it2);
        }
        ((WidgetManager) aLambdaS880S0100000_49.l0).widgets.clear();
        ((WidgetManager) aLambdaS880S0100000_49.l0).widgetHostInternal = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SpannableStringBuilder markdown = ((MarkwonContent) aLambdaS880S0100000_49.l0).getMarkdown();
        int length = ((MarkwonContent) aLambdaS880S0100000_49.l0).getMarkdown().length();
        Object[] spans = markdown.getSpans(0, length, ICustomImgSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "markdown.getSpans(0, mar…ustomImgSpan::class.java)");
        ArrayList arrayList = new ArrayList(spans.length);
        for (Object obj : spans) {
            arrayList.add(((ICustomImgSpan) obj).getUrl());
        }
        return CollectionsKt___CollectionsKt.reversed(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        if (C530420KkP.LIZ()) {
            SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
            SceneSafeLifecycleDispatcher.State state = sceneSafeLifecycleDispatcher.LIZIZ;
            SceneSafeLifecycleDispatcher.State state2 = SceneSafeLifecycleDispatcher.State.PAUSE;
            if (state != state2) {
                if (state == SceneSafeLifecycleDispatcher.State.STOP) {
                    sceneSafeLifecycleDispatcher.LJFF();
                    ((SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0).LIZLLL();
                } else if (state == SceneSafeLifecycleDispatcher.State.START) {
                    sceneSafeLifecycleDispatcher.LIZLLL();
                }
                SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher2 = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
                sceneSafeLifecycleDispatcher2.LIZIZ = state2;
                sceneSafeLifecycleDispatcher2.LIZ.LJFF.LIZJ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("onPaused must run on ui thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        if (C530420KkP.LIZ()) {
            SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
            SceneSafeLifecycleDispatcher.State state = sceneSafeLifecycleDispatcher.LIZIZ;
            SceneSafeLifecycleDispatcher.State state2 = SceneSafeLifecycleDispatcher.State.RESUME;
            if (state != state2) {
                sceneSafeLifecycleDispatcher.LIZIZ = state2;
                sceneSafeLifecycleDispatcher.LIZ.LJFF.LIZLLL();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("onResumed must run on ui thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        if (C530420KkP.LIZ()) {
            SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
            SceneSafeLifecycleDispatcher.State state = sceneSafeLifecycleDispatcher.LIZIZ;
            SceneSafeLifecycleDispatcher.State state2 = SceneSafeLifecycleDispatcher.State.START;
            if (state != state2) {
                if (state == SceneSafeLifecycleDispatcher.State.PAUSE) {
                    sceneSafeLifecycleDispatcher.LJI();
                }
                SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher2 = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
                sceneSafeLifecycleDispatcher2.LIZIZ = state2;
                sceneSafeLifecycleDispatcher2.LIZ.LJFF.LJ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("onStarted must run on ui thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        if (C530420KkP.LIZ()) {
            SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
            SceneSafeLifecycleDispatcher.State state = sceneSafeLifecycleDispatcher.LIZIZ;
            SceneSafeLifecycleDispatcher.State state2 = SceneSafeLifecycleDispatcher.State.STOP;
            if (state != state2) {
                if (state == SceneSafeLifecycleDispatcher.State.RESUME) {
                    sceneSafeLifecycleDispatcher.LIZJ();
                }
                SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher2 = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
                sceneSafeLifecycleDispatcher2.LIZIZ = state2;
                sceneSafeLifecycleDispatcher2.LIZ.LJFF.LJFF();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("onStopped must run on ui thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        if (C530420KkP.LIZ()) {
            SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = (SceneSafeLifecycleDispatcher) aLambdaS880S0100000_49.l0;
            SceneSafeLifecycleDispatcher.State state = sceneSafeLifecycleDispatcher.LIZIZ;
            SceneSafeLifecycleDispatcher.State state2 = SceneSafeLifecycleDispatcher.State.NONE;
            if (state != state2) {
                sceneSafeLifecycleDispatcher.LIZIZ = state2;
                sceneSafeLifecycleDispatcher.LIZ.LJFF.LIZIZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("onViewDestroyed must run on ui thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.92f);
        LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aLambdaS880S0100000_49.l0;
        valueAnimatorOfFloat.setDuration(380L);
        valueAnimatorOfFloat.setInterpolator(new EaseOutInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(longPressEventDelegate, 17));
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.92f, 1.0f);
        LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aLambdaS880S0100000_49.l0;
        valueAnimatorOfFloat.setDuration(380L);
        valueAnimatorOfFloat.setInterpolator(new EaseOutInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(longPressEventDelegate, 18));
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(((LuckyBagGuideView) aLambdaS880S0100000_49.l0).getLuckyBagGuideMask(), (Property<View, Float>) View.ALPHA, 0.0f, 0.7f).setDuration(333L);
        duration.setInterpolator(new C1383480lzr());
        return duration;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((LuckyBagGuideView) aLambdaS880S0100000_49.l0).getClass();
        ObjectAnimator duration = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) View.ROTATION, 0.0f, 13.0f, -13.0f, 13.0f, -13.0f, 13.0f, -13.0f, 0.0f).setDuration(700L);
        duration.setStartDelay(167L);
        duration.setInterpolator(new C1383480lzr());
        return duration;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        String str = (String) ((ProductionViewModel) aLambdaS880S0100000_49.l0).j.getValue();
        String str2 = (String) ((ProductionViewModel) aLambdaS880S0100000_49.l0).g.getValue();
        Integer num = (Integer) ((ProductionViewModel) aLambdaS880S0100000_49.l0).k.getValue();
        ProductionViewModel productionViewModel = (ProductionViewModel) aLambdaS880S0100000_49.l0;
        return new OpenVideoListModel(str, str2, num, productionViewModel, productionViewModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ViewGroup.LayoutParams layoutParams = ((RelatedSearchFragment) aLambdaS880S0100000_49.l0)._$_findCachedViewById(R.id.wdi).getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof CommentBottomSheetBehavior) {
                return (CommentBottomSheetBehavior) behavior;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new C1257704pI(new ALambdaS880S0100000_49((NoviceGuideUIComponent) aLambdaS880S0100000_49.l0, 202), new ALambdaS880S0100000_49((NoviceGuideUIComponent) aLambdaS880S0100000_49.l0, 203), new ALambdaS880S0100000_49((NoviceGuideUIComponent) aLambdaS880S0100000_49.l0, 204));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49((C1EV9) aLambdaS880S0100000_49.l0, 20));
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        HashTagMentionEditText hashTagMentionEditText = ((HashTagModule) aLambdaS880S0100000_49.l0).LIZ;
        Context context = hashTagMentionEditText.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1EHQ c1ehq = (C1EHQ) C0R63.LIZ(hashTagMentionEditText, (FragmentActivity) context, null).get(C1EHQ.class);
        c1ehq.a = ((HashTagModule) aLambdaS880S0100000_49.l0).LJ;
        return c1ehq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Application application = ((C736530So4) aLambdaS880S0100000_49.l0).LIZ;
        int iLJIIIZ = C706770RhA.LJIIIZ(application);
        int iLIZ = C846120X1b.LIZ(application);
        int iLIZ2 = C0SOF.LIZ(60) + C706770RhA.LJIILIIL(application);
        int iLIZ3 = C0SOF.LIZ(57);
        return new C736460Snx(iLJIIIZ, (iLIZ - iLIZ2) - iLIZ3, 0, iLIZ2, 0, ((C736530So4) aLambdaS880S0100000_49.l0).LIZIZ, "NoteStructUpdateStrategyDealerView", iLIZ3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Context contextRequireSceneContext = ((TrimEditPanelScene) aLambdaS880S0100000_49.l0).requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        TrimEditPanelScene trimEditPanelScene = (TrimEditPanelScene) aLambdaS880S0100000_49.l0;
        return new UnifyVideoTrackAdapter(contextRequireSceneContext, (CreationData) trimEditPanelScene.f13585t.getValue(trimEditPanelScene, TrimEditPanelScene.x[2]), trimEditPanelScene.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        a0 a0Var = (a0) ((CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0).f.getValue();
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) ((CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0).g.getValue();
        CommodityGridChildPlayManager commodityGridChildPlayManager = (CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0;
        C0Y11 c0y11 = commodityGridChildPlayManager.c.f;
        RecyclerView recyclerView = commodityGridChildPlayManager.b.getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "getRecyclerView(...)");
        return new ViewOnAttachStateChangeListenerC1220090hkK(recyclerView, interfaceC872300Y3t, c0y11, a0Var);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        CommodityGridData commodityGridData = new CommodityGridData(((CommodityGridManager) aLambdaS880S0100000_49.l0).a);
        commodityGridData.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init searchListData: ");
        sb.append(commodityGridData);
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        return commodityGridData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        CommodityGridPlayManager commodityGridPlayManager = (CommodityGridPlayManager) aLambdaS880S0100000_49.l0;
        CommodityGridChildPlayManager commodityGridChildPlayManager = new CommodityGridChildPlayManager(commodityGridPlayManager.a, commodityGridPlayManager.b, commodityGridPlayManager, commodityGridPlayManager);
        ((CommodityGridPlayManager) aLambdaS880S0100000_49.l0).a.LJFF = commodityGridChildPlayManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init mChildPlayManager: ");
        sb.append(commodityGridChildPlayManager);
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        return commodityGridChildPlayManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        a0 a0Var = (a0) ((SearchListChildPlayManager) aLambdaS880S0100000_49.l0).f.getValue();
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) ((SearchListChildPlayManager) aLambdaS880S0100000_49.l0).g.getValue();
        SearchListChildPlayManager searchListChildPlayManager = (SearchListChildPlayManager) aLambdaS880S0100000_49.l0;
        C0Y11 c0y11 = searchListChildPlayManager.c.f;
        RecyclerView recyclerView = searchListChildPlayManager.b.getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "getRecyclerView(...)");
        return new ViewOnAttachStateChangeListenerC1220090hkK(recyclerView, interfaceC872300Y3t, c0y11, a0Var);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SearchListData searchListData = new SearchListData(((SearchListManager) aLambdaS880S0100000_49.l0).a);
        searchListData.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init searchListData: ");
        sb.append(searchListData);
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        return searchListData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SearchListPlayManager searchListPlayManager = (SearchListPlayManager) aLambdaS880S0100000_49.l0;
        SearchListChildPlayManager searchListChildPlayManager = new SearchListChildPlayManager(searchListPlayManager.a, searchListPlayManager.b, searchListPlayManager, searchListPlayManager);
        ((SearchListPlayManager) aLambdaS880S0100000_49.l0).a.LJI = searchListChildPlayManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init mChildPlayManager: ");
        sb.append(searchListChildPlayManager);
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        return searchListChildPlayManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        DynamicPatch dynamicPatch;
        DynamicCardData dynamicCardData;
        C0YD0 c0yd0 = ((XSearchList) aLambdaS880S0100000_49.l0).getSearchListManager().LIZIZ().LIZ;
        if (c0yd0 != null) {
            dynamicPatch = c0yd0.LIZ;
        } else {
            dynamicPatch = null;
        }
        if (!(dynamicPatch instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) dynamicPatch) == null) {
            return null;
        }
        return dynamicCardData.getFp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        a0 a0Var = (a0) ((SearchStackChildPlayManager) aLambdaS880S0100000_49.l0).f.getValue();
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) ((SearchStackChildPlayManager) aLambdaS880S0100000_49.l0).g.getValue();
        SearchStackChildPlayManager searchStackChildPlayManager = (SearchStackChildPlayManager) aLambdaS880S0100000_49.l0;
        C0Y11 c0y11 = searchStackChildPlayManager.c.f;
        RecyclerView recyclerView = searchStackChildPlayManager.b.getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "getRecyclerView(...)");
        return new ViewOnAttachStateChangeListenerC1220090hkK(recyclerView, interfaceC872300Y3t, c0y11, a0Var);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SearchStackPlayManager searchStackPlayManager = (SearchStackPlayManager) aLambdaS880S0100000_49.l0;
        SearchStackChildPlayManager searchStackChildPlayManager = new SearchStackChildPlayManager(searchStackPlayManager.a, searchStackPlayManager.b, searchStackPlayManager, searchStackPlayManager);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init mChildPlayManager: ");
        sb.append(searchStackChildPlayManager);
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        return searchStackChildPlayManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blurBitmap:");
        sb.append(((SlcBackdropBlurElementView) aLambdaS880S0100000_49.l0).g);
        sb.append(",blurCanvas:");
        sb.append(((SlcBackdropBlurElementView) aLambdaS880S0100000_49.l0).h);
        sb.append(",decorView:");
        sb.append(((SlcBackdropBlurElementView) aLambdaS880S0100000_49.l0).j);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        CachalotLayoutManager cachalotLayoutManager;
        if (((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZIZ()) {
            RecyclerView.LayoutManager layoutManager = ((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZJ.getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                cachalotLayoutManager.LJIJI(((AsyncBindManager) aLambdaS880S0100000_49.l0).LJIILJJIL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        CachalotLayoutManager cachalotLayoutManager;
        if (((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZIZ()) {
            RecyclerView.LayoutManager layoutManager = ((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZJ.getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                cachalotLayoutManager.LJIJI(((AsyncBindManager) aLambdaS880S0100000_49.l0).LJIILJJIL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        CachalotLayoutManager cachalotLayoutManager;
        if (((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZIZ()) {
            RecyclerView.LayoutManager layoutManager = ((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZJ.getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                cachalotLayoutManager.LJIJI(((AsyncBindManager) aLambdaS880S0100000_49.l0).LJIILJJIL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        CachalotLayoutManager cachalotLayoutManager;
        if (((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZIZ()) {
            RecyclerView.LayoutManager layoutManager = ((AsyncBindManager) aLambdaS880S0100000_49.l0).LIZJ.getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                cachalotLayoutManager.LJIJI(((AsyncBindManager) aLambdaS880S0100000_49.l0).LJIILJJIL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        if (((SerialPreloader) aLambdaS880S0100000_49.l0).LIZJ.invoke().booleanValue() && (!((SerialPreloader) aLambdaS880S0100000_49.l0).LIZIZ.isEmpty())) {
            ((SerialPreloader) aLambdaS880S0100000_49.l0).LIZ();
        } else {
            SerialPreloader serialPreloader = (SerialPreloader) aLambdaS880S0100000_49.l0;
            serialPreloader.LJIIIIZZ = false;
            serialPreloader.LJI.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        Future<?> future = ((C2295591EmY) aLambdaS880S0100000_49.l0).i;
        boolean z = true;
        if ((future != null && future.isCancelled()) || !((C2295591EmY) aLambdaS880S0100000_49.l0).e.invoke().booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View viewLIZLLL;
        C1E02 c1e02 = ((FormatLiveCloudFeedCard) aLambdaS880S0100000_49.l0).f5361X;
        if (c1e02 != null && (viewLIZLLL = c1e02.LIZLLL()) != null) {
            final FormatLiveCloudFeedCard formatLiveCloudFeedCard = (FormatLiveCloudFeedCard) aLambdaS880S0100000_49.l0;
            FrameLayout frameLayout = formatLiveCloudFeedCard.D;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
            ViewExtensionsKt.LJIIIZ(viewLIZLLL);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            FrameLayout frameLayout2 = formatLiveCloudFeedCard.D;
            if (frameLayout2 != null) {
                frameLayout2.addView(viewLIZLLL, 0, layoutParams);
            }
            formatLiveCloudFeedCard.H0 = true;
            FrameLayout frameLayout3 = formatLiveCloudFeedCard.D;
            if (frameLayout3 != null) {
                TimonTransmit.android_view_View_postDelayed(frameLayout3, new Runnable() { // from class: X.1E0P
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout4 = formatLiveCloudFeedCard.D;
                        if (frameLayout4 != null) {
                            frameLayout4.setVisibility(0);
                        }
                    }
                }, 200L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C19527011Ld c19527011LdLJ = ((FormatLivePreviewRoomRootUI) aLambdaS880S0100000_49.l0).getRipsContext().LJ();
        FormatLivePreviewRoomRootUI formatLivePreviewRoomRootUI = (FormatLivePreviewRoomRootUI) aLambdaS880S0100000_49.l0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        formatLivePreviewRoomRootUI.bindNormalUI();
        c19527011LdLJ.LJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_vm_setupUI");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C19527011Ld c19527011LdLJ = ((FormatLiveRoomRootUI) aLambdaS880S0100000_49.l0).getRipsContext().LJ();
        FormatLiveRoomRootUI formatLiveRoomRootUI = (FormatLiveRoomRootUI) aLambdaS880S0100000_49.l0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        formatLiveRoomRootUI.bindNormalUI();
        c19527011LdLJ.LJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_vm_setupUI");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C19527011Ld c19527011LdLJ = ((FormatLiveForegroundUI) aLambdaS880S0100000_49.l0).getRipsContext().LJ();
        FormatLiveForegroundUI formatLiveForegroundUI = (FormatLiveForegroundUI) aLambdaS880S0100000_49.l0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        formatLiveForegroundUI.bindChildUI();
        c19527011LdLJ.LJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_vm_setupUI");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        View viewLIZLLL;
        C1E02 xplayEngine = ((FormatLiveXplayUI) aLambdaS880S0100000_49.l0).getLogic().getXplayEngine();
        if (xplayEngine != null && (viewLIZLLL = xplayEngine.LIZLLL()) != null) {
            FormatLiveXplayUI formatLiveXplayUI = (FormatLiveXplayUI) aLambdaS880S0100000_49.l0;
            ViewExtensionsKt.LJIIIZ(viewLIZLLL);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            FrameLayout frameLayout = formatLiveXplayUI.xplayContainer;
            if (frameLayout != null) {
                frameLayout.addView(viewLIZLLL, 0, layoutParams);
            }
        }
        final FormatLiveXplayUI formatLiveXplayUI2 = (FormatLiveXplayUI) aLambdaS880S0100000_49.l0;
        FrameLayout frameLayout2 = formatLiveXplayUI2.container;
        if (frameLayout2 != null) {
            TimonTransmit.android_view_View_postDelayed(frameLayout2, new Runnable() { // from class: X.1Dxi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FormatLiveXplayUI formatLiveXplayUI3 = formatLiveXplayUI2;
                    FrameLayout frameLayout3 = formatLiveXplayUI3.container;
                    if (frameLayout3 != null) {
                        frameLayout3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatLiveXplayUI3.getMyView().getContext(), R.color.__res_0x7f0603d9));
                    }
                }
            }, 2000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        final int iLIZ = (int) C1752906my.LIZ(((LiveGameFragment) aLambdaS880S0100000_49.l0).getContext(), 3.0f);
        final int iLIZ2 = (int) C1752906my.LIZ(((LiveGameFragment) aLambdaS880S0100000_49.l0).getContext(), 1.5f);
        return new RecyclerView.ItemDecoration(iLIZ, iLIZ2) { // from class: X.05Sz
            public final int a;
            public final int b;
            public final boolean c = true;

            {
                this.a = iLIZ;
                this.b = iLIZ2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition % 2 == 0) {
                    outRect.right = this.b;
                } else {
                    outRect.left = this.b;
                }
                if (this.c) {
                    outRect.bottom = this.a;
                    return;
                }
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (childAdapterPosition >= (itemCount + (itemCount % 2)) - 2) {
                    return;
                }
                outRect.bottom = this.a;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        int i = C1E6L.LIZ[((VipRecordResultModel.Code) aLambdaS880S0100000_49.l0).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        return "unknown failed";
                    }
                    return "duration too long";
                }
                return "duration too short";
            }
            return "illegal record state";
        }
        return "user denied permission";
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        NovelBulletFragment novelBulletFragment;
        int size = ((XTabFragmentAdapter) aLambdaS880S0100000_49.l0).a.LIZIZ().size();
        NovelBulletFragment[] novelBulletFragmentArr = new NovelBulletFragment[size];
        for (int i = 0; i < size; i++) {
            XTabItem xTabItemLIZ = ((XTabFragmentAdapter) aLambdaS880S0100000_49.l0).a.LIZ(i);
            if (xTabItemLIZ != null) {
                NovelBulletFragment.r.getClass();
                novelBulletFragment = new NovelBulletFragment();
                Bundle bundle = new Bundle();
                bundle.putString("_fragment_schema", xTabItemLIZ.LJ());
                bundle.putString("key_tab_id", xTabItemLIZ.LIZIZ());
                novelBulletFragment.setArguments(bundle);
            } else {
                novelBulletFragment = new NovelBulletFragment();
            }
            novelBulletFragmentArr[i] = novelBulletFragment;
        }
        return novelBulletFragmentArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        TextView textView = ((LADescriptionView) aLambdaS880S0100000_49.l0).h;
        if (textView != null) {
            C0YTW.LIZLLL(textView);
        }
        TextView textView2 = ((LADescriptionView) aLambdaS880S0100000_49.l0).h;
        if (textView2 != null) {
            textView2.setAlpha(0.0f);
        }
        TextView textView3 = ((LADescriptionView) aLambdaS880S0100000_49.l0).k;
        if (textView3 != null) {
            C0YTW.LIZLLL(textView3);
        }
        TextView textView4 = ((LADescriptionView) aLambdaS880S0100000_49.l0).k;
        if (textView4 != null) {
            textView4.setAlpha(0.0f);
        }
        TextView textView5 = ((LADescriptionView) aLambdaS880S0100000_49.l0).i;
        if (textView5 != null) {
            C0YTW.LIZLLL(textView5);
        }
        ScrollView scrollView = ((LADescriptionView) aLambdaS880S0100000_49.l0).l;
        if (scrollView != null) {
            C0YTW.LIZLLL(scrollView);
        }
        TextView textView6 = ((LADescriptionView) aLambdaS880S0100000_49.l0).j;
        if (textView6 != null) {
            C0YTW.LIZIZ(textView6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ScrollView scrollView = ((LADescriptionView) aLambdaS880S0100000_49.l0).l;
        if (scrollView != null) {
            C0YTW.LIZLLL(scrollView);
        }
        TextView textView = ((LADescriptionView) aLambdaS880S0100000_49.l0).i;
        if (textView != null) {
            C0YTW.LIZLLL(textView);
        }
        TextView textView2 = ((LADescriptionView) aLambdaS880S0100000_49.l0).i;
        if (textView2 != null) {
            textView2.setAlpha(0.0f);
        }
        TextView textView3 = ((LADescriptionView) aLambdaS880S0100000_49.l0).j;
        if (textView3 != null) {
            C0YTW.LIZLLL(textView3);
        }
        TextView textView4 = ((LADescriptionView) aLambdaS880S0100000_49.l0).j;
        if (textView4 != null) {
            textView4.setAlpha(0.0f);
        }
        TextView textView5 = ((LADescriptionView) aLambdaS880S0100000_49.l0).h;
        if (textView5 != null) {
            C0YTW.LIZLLL(textView5);
        }
        TextView textView6 = ((LADescriptionView) aLambdaS880S0100000_49.l0).k;
        if (textView6 != null) {
            C0YTW.LIZIZ(textView6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        return new C0U3A(((C1EHH) ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).LJIIIIZZ().invoke(), ((C1EHH) ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).LIZLLL().invoke(), ((C1EHH) ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).LJIJ().invoke(), ((C1EHH) ((BaseNativeTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).LJIL().invoke());
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ((BaseMarkdownStyleConfig) aLambdaS880S0100000_49.l0).getClass();
        final float fLJIILIIL = ((BaseMarkdownStyleConfig) aLambdaS880S0100000_49.l0).LJIILIIL();
        final int iLJFF = ((BaseMarkdownStyleConfig) aLambdaS880S0100000_49.l0).LJFF();
        final int iLJI = ((BaseMarkdownStyleConfig) aLambdaS880S0100000_49.l0).LJI();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractMarkwonPlugin[]{new AbstractMarkwonPlugin(fLJIILIIL) { // from class: X.1Esk
            public final float LIZ = 1.0f;
            public final float LIZIZ;

            {
                this.LIZIZ = fLJIILIIL;
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 visitor) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                float f = this.LIZIZ;
                if (f == 1.0f && this.LIZ == 1.0f) {
                    return;
                }
                visitor.LJI(0, new C0XJF(this.LIZ, f) { // from class: X.0XJD
                    public final float c;
                    public final float d;

                    {
                        super(f, f);
                        this.c = f;
                        this.d = f;
                    }

                    @Override // X.C0XJF, android.text.style.LineHeightSpan.WithDensity
                    public final void chooseHeight(CharSequence charSequence2, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt, TextPaint textPaint) {
                        float f2;
                        ReplacementSpan[] replacementSpanArr;
                        if (textPaint == null || fontMetricsInt == null || charSequence2 == null) {
                            return;
                        }
                        Paint.FontMetricsInt fontMetricsInt2 = textPaint.getFontMetricsInt();
                        if (fontMetricsInt2.descent - fontMetricsInt2.ascent <= 0) {
                            return;
                        }
                        if ((charSequence2 instanceof Spanned) && (replacementSpanArr = (ReplacementSpan[]) ((Spanned) charSequence2).getSpans(i, i2, ReplacementSpan.class)) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (ReplacementSpan replacementSpan : replacementSpanArr) {
                                if (!(replacementSpan instanceof NormalLineHeight)) {
                                    arrayList.add(replacementSpan);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                return;
                            }
                        }
                        if (C0XJF.LIZ(charSequence2.subSequence(i, i2))) {
                            f2 = this.c;
                        } else {
                            f2 = this.d;
                        }
                        fontMetricsInt.ascent = Math.round(fontMetricsInt2.top * f2);
                        fontMetricsInt.descent = Math.round(fontMetricsInt2.bottom * f2);
                        fontMetricsInt.top = Math.round(fontMetricsInt2.top * f2);
                        fontMetricsInt.bottom = Math.round(fontMetricsInt2.bottom * f2);
                    }
                });
            }
        }, new C2298761Erf(((BaseMarkdownStyleConfig) aLambdaS880S0100000_49.l0).LJIIJ(), ((BaseMarkdownStyleConfig) aLambdaS880S0100000_49.l0).LJIILJJIL()), new AbstractMarkwonPlugin(iLJFF, iLJI) { // from class: X.1Erh
            public final int LIZ;
            public final int LIZIZ;

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                ((C2299781EtJ) builder).LIZ(ThematicBreak.class, new InterfaceC2299951Eta() { // from class: X.1Erj
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        Intrinsics.checkNotNullParameter(interfaceC2299621Et3, "<unused var>");
                        Intrinsics.checkNotNullParameter(node, "<unused var>");
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.setFactory(Code.class, new SpanFactory() { // from class: X.1Eqf
                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(props, "props");
                        MarkwonTheme markwonThemeTheme = configuration.theme();
                        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "theme(...)");
                        return new RoundCornerCodeSpan(markwonThemeTheme);
                    }
                });
                builder.setFactory(Link.class, new C2298321Eqx() { // from class: X.1Eqz
                    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
                    @Override // X.C2298321Eqx, io.noties.markwon.SpanFactory
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object getSpans(io.noties.markwon.MarkwonConfiguration r10, io.noties.markwon.RenderProps r11) {
                        /*
                            Method dump skipped, instructions count: 267
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2298341Eqz.getSpans(io.noties.markwon.MarkwonConfiguration, io.noties.markwon.RenderProps):java.lang.Object");
                    }
                });
                builder.setFactory(Heading.class, new SpanFactory(this.LIZ, this.LIZIZ) { // from class: X.1EqH
                    public final int LIZ;
                    public final int LIZIZ;

                    {
                        this.LIZ = i;
                        this.LIZIZ = i;
                    }

                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(props, "props");
                        MarkwonTheme markwonThemeTheme = configuration.theme();
                        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "theme(...)");
                        Integer numRequire = CoreProps.LJFF.require(props);
                        Intrinsics.checkNotNullExpressionValue(numRequire, "require(...)");
                        return new C2297611Epo(markwonThemeTheme, numRequire.intValue(), this.LIZ, this.LIZIZ) { // from class: X.1Eq6
                            public final int e;
                            public final int f;
                            public final int g;

                            @Override // X.C2297611Epo, android.text.style.LeadingMarginSpan
                            public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
                            }

                            @Override // X.C2297611Epo, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint tp) {
                                Intrinsics.checkNotNullParameter(tp, "tp");
                                LIZIZ(tp);
                            }

                            @Override // X.C2297611Epo, android.text.style.MetricAffectingSpan
                            public final void updateMeasureState(TextPaint p) {
                                Intrinsics.checkNotNullParameter(p, "p");
                                LIZIZ(p);
                            }

                            public final void LIZIZ(TextPaint textPaint) {
                                Integer numValueOf;
                                int i = this.e;
                                if (i != 1 && i != 2 && i != 3) {
                                    if (i == 4 || i == 5) {
                                        numValueOf = Integer.valueOf(C862050Xl2.LIZIZ(this.g));
                                    }
                                    textPaint.setFakeBoldText(true);
                                }
                                numValueOf = Integer.valueOf(C862050Xl2.LIZIZ(this.f));
                                if (numValueOf != null) {
                                    textPaint.setTextSize(numValueOf.intValue());
                                }
                                textPaint.setFakeBoldText(true);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(markwonThemeTheme, i);
                                Intrinsics.checkNotNullParameter(markwonThemeTheme, "theme");
                                this.e = i;
                                this.f = i;
                                this.g = i;
                            }
                        };
                    }
                });
            }

            {
                this.LIZ = iLJFF;
                this.LIZIZ = iLJI;
            }
        }, new AbstractMarkwonPlugin() { // from class: X.1EsV
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configure(InterfaceC2221811Bqq registry) {
                Intrinsics.checkNotNullParameter(registry, "registry");
                super.configure(registry);
                ((C2221791Bqo) registry).LIZJ(C2299271EsU.class);
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void beforeSetText(TextView textView, Spanned markdown) {
                MovementMethod movementMethod;
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                if (textView.getTag(R.id._u_res_0x7f0a0666) != null) {
                    Object tag = textView.getTag(R.id._u_res_0x7f0a0666);
                    if (tag instanceof MovementMethod) {
                        movementMethod = (MovementMethod) tag;
                    } else {
                        movementMethod = null;
                    }
                    textView.setMovementMethod(movementMethod);
                    return;
                }
                textView.setTag(R.id._u_res_0x7f0a0666, textView.getMovementMethod());
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C2301161EvX c2301161EvX;
        Function0<Integer> function0;
        Function0<Integer> function02;
        C2301161EvX c2301161EvX2 = ((EditSlideScene) aLambdaS880S0100000_49.l0).T.LIZLLL;
        if ((c2301161EvX2 != null && (function02 = c2301161EvX2.LJIIJ) != null && function02.invoke().intValue() == 2) || ((c2301161EvX = ((EditSlideScene) aLambdaS880S0100000_49.l0).T.LIZLLL) != null && (function0 = c2301161EvX.LJIIJ) != null && function0.invoke().intValue() == 3)) {
            return new ScreenCenterLayoutManager(((EditSlideScene) aLambdaS880S0100000_49.l0).getActivity());
        }
        return new CenterLayoutManager(((EditSlideScene) aLambdaS880S0100000_49.l0).getActivity(), 0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        C2301161EvX c2301161EvX;
        Function0<Integer> function0;
        Function0<Integer> function02;
        C2301161EvX c2301161EvX2 = ((EditSlideScene) aLambdaS880S0100000_49.l0).T.LIZLLL;
        int i = 0;
        if ((c2301161EvX2 != null && (function02 = c2301161EvX2.LJIIJ) != null && function02.invoke().intValue() == 2) || ((c2301161EvX = ((EditSlideScene) aLambdaS880S0100000_49.l0).T.LIZLLL) != null && (function0 = c2301161EvX.LJIIJ) != null && function0.invoke().intValue() == 3)) {
            final Activity activity = ((EditSlideScene) aLambdaS880S0100000_49.l0).getActivity();
            return new C2289061Ec1(activity) { // from class: X.1Ec0
                public final Context LIZLLL;
                public OrientationHelper LJ;

                {
                    super(0);
                    this.LIZLLL = activity;
                }

                @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
                public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                    int childCount;
                    int i2;
                    int iAbs;
                    View view = null;
                    if (!(layoutManager instanceof LinearLayoutManager) || !layoutManager.canScrollHorizontally() || (childCount = layoutManager.getChildCount()) == 0) {
                        return null;
                    }
                    if (this.LJ == null) {
                        this.LJ = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    if (this.LJ == null) {
                        return null;
                    }
                    int iLJIIIZ = C706770RhA.LJIIIZ(this.LIZLLL) / 2;
                    int i3 = UserPublishActiveness.INVALID_VALUE;
                    int i4 = 0;
                    for (int i5 = 0; i5 < childCount; i5++) {
                        View childAt = layoutManager.getChildAt(i5);
                        if (childAt != null && (iAbs = Math.abs((childAt.getLeft() + ((childAt.getRight() - childAt.getLeft()) / 2)) - iLJIIIZ)) < i3) {
                            i4 = i5;
                            view = childAt;
                            i3 = iAbs;
                        }
                    }
                    if ((view == null || (view.getTag() instanceof C772010UAa)) && (i2 = i4 - 1) >= 0) {
                        return layoutManager.getChildAt(i2);
                    }
                    return view;
                }

                @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
                public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
                    Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    return new int[]{(targetView.getLeft() + ((targetView.getRight() - targetView.getLeft()) / 2)) - (C706770RhA.LJIIIZ(this.LIZLLL) / 2), 0};
                }
            };
        }
        return new C2289071Ec2(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        List<TextExtraStruct> listEmptyList;
        int height;
        Layout layout;
        HashTagMentionEditText hashTagMentionEditText = ((RecordTextInputScene) aLambdaS880S0100000_49.l0).d;
        List<String> listListOf = null;
        if (hashTagMentionEditText != null) {
            TextStickerTextWrap textStickerTextWrapLIZLLL = C744300T1l.LIZLLL(null, hashTagMentionEditText);
            if (textStickerTextWrapLIZLLL.isValid()) {
                listListOf = C744300T1l.LJIILL(textStickerTextWrapLIZLLL);
            }
        }
        HashTagMentionEditText hashTagMentionEditText2 = ((RecordTextInputScene) aLambdaS880S0100000_49.l0).d;
        if (hashTagMentionEditText2 == null || (listEmptyList = hashTagMentionEditText2.getTextExtraStructListWithHashTagWithoutListen()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Function1<NativeTextContentData, Unit> function1 = ((C1EHJ) ((RecordTextInputScene) aLambdaS880S0100000_49.l0).getUiActions()).b;
        if (listListOf == null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("");
        }
        HashTagMentionEditText hashTagMentionEditText3 = ((RecordTextInputScene) aLambdaS880S0100000_49.l0).d;
        if (hashTagMentionEditText3 != null && (layout = hashTagMentionEditText3.getLayout()) != null) {
            height = layout.getHeight();
        } else {
            height = 0;
        }
        function1.invoke(new NativeTextContentData(listListOf, listEmptyList, "", height));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        int iIntValue;
        View view;
        RecyclerView recyclerView = ((TrimEditPanelScene) aLambdaS880S0100000_49.l0).c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackRecyclerView");
            recyclerView = null;
        }
        Integer num = ((TrimEditPanelScene) aLambdaS880S0100000_49.l0).getUiStates().getState().LJIIJJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C1EK9) && viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            view.performClick();
        }
        ((TrimEditPanelScene) aLambdaS880S0100000_49.l0).n = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SearchStackLayoutManager searchStackLayoutManager;
        SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager((RecyclerView) ((SearchStackChildPlayManager) aLambdaS880S0100000_49.l0).b.getView(), new t() { // from class: X.1Ef9
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZJ() {
            }
        }, ((SearchStackChildPlayManager) aLambdaS880S0100000_49.l0).c);
        SearchStackChildPlayManager searchStackChildPlayManager = (SearchStackChildPlayManager) aLambdaS880S0100000_49.l0;
        T view = searchStackChildPlayManager.b.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        RecyclerView recyclerView = (RecyclerView) view;
        C881190Yao c881190Yao = new C881190Yao(recyclerView, searchScrollStateManager);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof SearchStackLayoutManager) {
            searchStackLayoutManager = (SearchStackLayoutManager) layoutManager;
        } else {
            searchStackLayoutManager = null;
        }
        c881190Yao.j = searchStackLayoutManager;
        searchStackChildPlayManager.d = c881190Yao;
        searchScrollStateManager.LJII = ((SearchStackChildPlayManager) aLambdaS880S0100000_49.l0).d;
        return searchScrollStateManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        final FormatLiveCloudFeedCard formatLiveCloudFeedCard = (FormatLiveCloudFeedCard) aLambdaS880S0100000_49.l0;
        Context context = formatLiveCloudFeedCard.c;
        if (context != null && iFormatOuterServiceLJIIIIZZ != null) {
            iFormatOuterServiceLJIIIIZZ.LJI();
            C2202641B2l c2202641B2l = C2202641B2l.LIZ;
            C2202751B2w c2202751B2w = new C2202751B2w(context, formatLiveCloudFeedCard.d, formatLiveCloudFeedCard.i, 0);
            Bundle bundle = new Bundle();
            formatLiveCloudFeedCard.LIZJ(bundle);
            FragmentBundleDataDelegateKt.put(bundle, "source", "feed");
            FragmentBundleDataDelegateKt.put(bundle, "avatar_recmd_extra", formatLiveCloudFeedCard.l);
            FragmentBundleDataDelegateKt.put(bundle, "cache_key", formatLiveCloudFeedCard.K);
            FragmentBundleDataDelegateKt.put(bundle, "format_live_room_type", Integer.valueOf(FormatLiveRoomType.SINGLE.getValue()));
            c2202751B2w.LJ = bundle;
            Bundle bundle2 = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle2, "enter_from", "homepage_hot");
            FragmentBundleDataDelegateKt.put(bundle2, "enter_method", "live_cell");
            FragmentBundleDataDelegateKt.put(bundle2, "item_id", formatLiveCloudFeedCard.f);
            c2202751B2w.LJFF = bundle2;
            c2202641B2l.LIZIZ(c2202751B2w, new InterfaceC2202731B2u() { // from class: X.1DzW
                @Override // X.InterfaceC2202731B2u
                public final void LIZ(String reason, boolean z) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (z) {
                        FrameLayout frameLayout = formatLiveCloudFeedCard.D;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(4);
                        }
                        formatLiveCloudFeedCard.H0 = false;
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        UISlotComponent uISlotComponent = (UISlotComponent) aLambdaS880S0100000_49.l0;
        if (uISlotComponent._parentScene.isAdded(uISlotComponent.getScene())) {
            UISlotComponent uISlotComponent2 = (UISlotComponent) aLambdaS880S0100000_49.l0;
            if (uISlotComponent2._parentScene.isShowing(uISlotComponent2.getScene())) {
                ((UISlotComponent) aLambdaS880S0100000_49.l0).getScene().dispatchHide$als_release();
            }
            int hideAnimationRes = ((UISlotComponent) aLambdaS880S0100000_49.l0).getHideAnimationRes();
            if (hideAnimationRes != 0) {
                UISlotComponent uISlotComponent3 = (UISlotComponent) aLambdaS880S0100000_49.l0;
                uISlotComponent3._parentScene.hide(uISlotComponent3.getScene(), hideAnimationRes);
            } else {
                UISlotComponent uISlotComponent4 = (UISlotComponent) aLambdaS880S0100000_49.l0;
                uISlotComponent4._parentScene.hide(uISlotComponent4.getScene());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        long id;
        ((LiveRecordPreviewDialog) aLambdaS880S0100000_49.l0).updateProgressView(true);
        if (C15941065w.LIZ.getValue().booleanValue()) {
            C1439060nRV c1439060nRV = new C1439060nRV();
            LiveRecordPreviewDialog liveRecordPreviewDialog = (LiveRecordPreviewDialog) aLambdaS880S0100000_49.l0;
            String str = liveRecordPreviewDialog.filePath;
            Room room = liveRecordPreviewDialog.room;
            if (room != null) {
                id = room.getId();
            } else {
                id = -1;
            }
            LiveRecordPreviewDialog liveRecordPreviewDialog2 = (LiveRecordPreviewDialog) aLambdaS880S0100000_49.l0;
            Disposable disposableLIZIZ = c1439060nRV.LIZIZ(str, id, liveRecordPreviewDialog2.startTime, liveRecordPreviewDialog2.endTime, new ALambdaS985S0100000_49(liveRecordPreviewDialog2, 3));
            if (disposableLIZIZ != null) {
                RxUtilKt.LIZIZ(disposableLIZIZ, ((LiveRecordPreviewDialog) aLambdaS880S0100000_49.l0).cd);
            }
        } else {
            LiveRecordPreviewDialog liveRecordPreviewDialog3 = (LiveRecordPreviewDialog) aLambdaS880S0100000_49.l0;
            liveRecordPreviewDialog3.publishVideo(2, liveRecordPreviewDialog3.filePath, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        MarkwonContent markwonContent = (MarkwonContent) aLambdaS880S0100000_49.l0;
        if (markwonContent.LIZIZ) {
            markwonContent.LIZ(C2299011Es4.class, arrayList);
        }
        MarkwonContent markwonContent2 = (MarkwonContent) aLambdaS880S0100000_49.l0;
        if (markwonContent2.LIZJ) {
            markwonContent2.LIZ(C2297581Epl.class, arrayList);
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS86S0000000_35(3));
        }
        MarkwonContent markwonContent3 = (MarkwonContent) aLambdaS880S0100000_49.l0;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            C2298271Eqs c2298271Eqs = (C2298271Eqs) it.next();
            if (c2298271Eqs.LIZIZ > i) {
                sb.append(markwonContent3.getMarkdown().subSequence(i, c2298271Eqs.LIZIZ));
            }
            int i2 = c2298271Eqs.LIZJ - c2298271Eqs.LIZIZ;
            for (int i3 = 0; i3 < i2; i3++) {
                sb.append(" ");
            }
            i = c2298271Eqs.LIZJ;
        }
        if (i < ((MarkwonContent) aLambdaS880S0100000_49.l0).getMarkdown().length()) {
            sb.append(((MarkwonContent) aLambdaS880S0100000_49.l0).getMarkdown().subSequence(i, ((MarkwonContent) aLambdaS880S0100000_49.l0).getMarkdown().length()));
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.1Ef4] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        FragmentActivity fragmentActivity;
        SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager((RecyclerView) ((CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0).b.getView(), new t() { // from class: X.1Ef7
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZJ() {
            }
        }, ((CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0).c);
        final CommodityGridChildPlayManager commodityGridChildPlayManager = (CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0;
        ?? view = commodityGridChildPlayManager.b.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        CommodityGridPlayManager parentPlayManager = ((CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0).c;
        Intrinsics.checkNotNullParameter(parentPlayManager, "parentPlayManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initHittingArea(");
        sb.append((Object) view);
        sb.append(", ");
        sb.append(searchScrollStateManager);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
        Activity activity = ViewUtils.getActivity((View) view);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        ?? view2 = commodityGridChildPlayManager.b.getView();
        Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
        commodityGridChildPlayManager.d = new C881650YbY(fragmentActivity, view2, searchScrollStateManager, parentPlayManager, commodityGridChildPlayManager.a.LJI, new InterfaceC881440YbD() { // from class: X.1Ef4
            @Override // X.InterfaceC881440YbD
            public final int LIZ() {
                int i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2290971Ef6 c2290971Ef6 = commodityGridChildPlayManager.h;
                if (jCurrentTimeMillis - c2290971Ef6.LIZ >= 1000 || (i = c2290971Ef6.LIZIZ) < 0) {
                    return -1;
                }
                return i;
            }
        });
        searchScrollStateManager.LJII = ((CommodityGridChildPlayManager) aLambdaS880S0100000_49.l0).d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lazy init mChildAutoPlayManager: ");
        sb2.append(searchScrollStateManager);
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb2));
        return searchScrollStateManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS880S0100000_49 aLambdaS880S0100000_49) {
        SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager((RecyclerView) ((SearchListChildPlayManager) aLambdaS880S0100000_49.l0).b.getView(), new t() { // from class: X.1Ef8
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZJ() {
            }
        }, ((SearchListChildPlayManager) aLambdaS880S0100000_49.l0).c);
        SearchListChildPlayManager searchListChildPlayManager = (SearchListChildPlayManager) aLambdaS880S0100000_49.l0;
        ?? view = searchListChildPlayManager.b.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initHittingArea(");
        sb.append((Object) view);
        sb.append(", ");
        sb.append(searchScrollStateManager);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
        C881510YbK c881510YbK = new C881510YbK(view, searchScrollStateManager);
        SearchListData searchListData = searchListChildPlayManager.a;
        c881510YbK.k = searchListData.LJIJJ;
        ILynxSearchList.ActiveArea activeArea = searchListData.LJFF;
        c881510YbK.LJJI(activeArea.getX(), activeArea.getY(), activeArea.getWidth(), activeArea.getHeight());
        searchListChildPlayManager.d = c881510YbK;
        searchScrollStateManager.LJII = ((SearchListChildPlayManager) aLambdaS880S0100000_49.l0).d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lazy init mChildAutoPlayManager: ");
        sb2.append(searchScrollStateManager);
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb2));
        return searchScrollStateManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS880S0100000_49 aLambdaS880S0100000_49) throws Resources.NotFoundException {
        int showAnimationRes = ((UISlotComponent) aLambdaS880S0100000_49.l0).getShowAnimationRes();
        UISlotComponent uISlotComponent = (UISlotComponent) aLambdaS880S0100000_49.l0;
        if (!uISlotComponent._parentScene.isAdded(uISlotComponent.getScene())) {
            if (showAnimationRes != 0) {
                UISlotComponent uISlotComponent2 = (UISlotComponent) aLambdaS880S0100000_49.l0;
                uISlotComponent2._parentScene.add(uISlotComponent2.getSlotId$als_release(), ((UISlotComponent) aLambdaS880S0100000_49.l0).getScene(), ((UISlotComponent) aLambdaS880S0100000_49.l0).sceneTag, showAnimationRes);
            } else {
                UISlotComponent uISlotComponent3 = (UISlotComponent) aLambdaS880S0100000_49.l0;
                uISlotComponent3._parentScene.add(uISlotComponent3.getSlotId$als_release(), ((UISlotComponent) aLambdaS880S0100000_49.l0).getScene(), ((UISlotComponent) aLambdaS880S0100000_49.l0).sceneTag);
            }
            ((UISlotComponent) aLambdaS880S0100000_49.l0).getScene().dispatchShow$als_release();
        } else {
            UISlotComponent uISlotComponent4 = (UISlotComponent) aLambdaS880S0100000_49.l0;
            if (!uISlotComponent4._parentScene.isShowing(uISlotComponent4.getScene())) {
                if (showAnimationRes != 0) {
                    UISlotComponent uISlotComponent5 = (UISlotComponent) aLambdaS880S0100000_49.l0;
                    uISlotComponent5._parentScene.show(uISlotComponent5.getScene(), showAnimationRes);
                } else {
                    UISlotComponent uISlotComponent6 = (UISlotComponent) aLambdaS880S0100000_49.l0;
                    uISlotComponent6._parentScene.show(uISlotComponent6.getScene());
                }
                ((UISlotComponent) aLambdaS880S0100000_49.l0).getScene().dispatchShow$als_release();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$229(kotlin.jvm.internal.ALambdaS880S0100000_49 r15) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS880S0100000_49.invoke$229(kotlin.jvm.internal.ALambdaS880S0100000_49):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS880S0100000_49(BaseNativeTextInputScene baseNativeTextInputScene, BaseNativeTextInputScene<C1EHH> baseNativeTextInputScene2) {
        super(0);
        this.$t = baseNativeTextInputScene2;
        this.l0 = baseNativeTextInputScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LynxOverlayDialogNG lynxOverlayDialogNG, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxOverlayDialogNG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveConvContentPlayerUI formatLiveConvContentPlayerUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveConvContentPlayerUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(LongPressEventDelegate longPressEventDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = longPressEventDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLivePreviewInteractionUI formatLivePreviewInteractionUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLivePreviewInteractionUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SlcBackdropBlurElementView slcBackdropBlurElementView, int i) {
        super(0);
        this.$t = i;
        this.l0 = slcBackdropBlurElementView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLivePreviewRoomRootUI formatLivePreviewRoomRootUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLivePreviewRoomRootUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(SearchStackStyleManager searchStackStyleManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchStackStyleManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS880S0100000_49(FormatLiveComponentContentPlayerLogic formatLiveComponentContentPlayerLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveComponentContentPlayerLogic;
    }
}
