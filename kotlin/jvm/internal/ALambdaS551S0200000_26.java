package kotlin.jvm.internal;

import X.AbstractC1184180goP;
import X.AbstractC1184200goR;
import X.C0BTC;
import X.C0LUS;
import X.C0ME3;
import X.C0Z1B;
import X.C0Z4V;
import X.C0ZHL;
import X.C10838045p;
import X.C1166390gLi;
import X.C1167760gNv;
import X.C1167770gNw;
import X.C1172780gW1;
import X.C1172960gWJ;
import X.C1175330ga8;
import X.C1177450gdY;
import X.C1177640gdr;
import X.C1179530ggu;
import X.C1179550ggw;
import X.C1179810ghM;
import X.C1180980gjF;
import X.C1181120gjT;
import X.C1182980gmT;
import X.C1185240gq7;
import X.C1185950grG;
import X.C1191550h0I;
import X.C1191700h0X;
import X.C1199790hDa;
import X.C1199830hDe;
import X.C1201590hGU;
import X.C1203130hIy;
import X.C1207240hPb;
import X.C1208060hQv;
import X.C1208220hRB;
import X.C1208230hRC;
import X.C1209290hSu;
import X.C1225350hso;
import X.C1227400hw7;
import X.C1227930hwy;
import X.C1227940hwz;
import X.C1230110i0U;
import X.C1230120i0V;
import X.C1331610keC;
import X.C1IR8;
import X.C2254331D5g;
import X.C288890BDw;
import X.C385601Vb;
import X.C673850QOm;
import X.C800180VKj;
import X.C846220X1l;
import X.C874120YAt;
import X.C877210YMq;
import X.C895310Yxa;
import X.C898070Z4w;
import X.C898510Z6o;
import X.InterfaceC1179690ghA;
import X.InterfaceC1179700ghB;
import X.InterfaceC1182950gmQ;
import X.InterfaceC1186810gse;
import X.InterfaceC1193530h3U;
import X.InterfaceC1195530h6i;
import X.InterfaceC1199710hDS;
import X.InterfaceC1199770hDY;
import X.InterfaceC1207480hPz;
import X.InterfaceC1208540hRh;
import X.InterfaceC1208700hRx;
import X.InterfaceC1208750hS2;
import X.InterfaceC887880Ylb;
import Y.ACListenerS39S0200000_26;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS16S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.activity.AwemeDefaultDitoActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CardMonitorAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugCoinTipViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.interest.card.SearchInterestFilterCard;
import com.ss.android.ugc.aweme.discover.interest.viewholder.SearchInterestFilterViewHolder;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundGradientConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultAnimationBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule$onBindEnd$1$1;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import com.ss.android.ugc.aweme.discover.webview.NestedScrollWebViewDelegate;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SearchLongBarScene;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.AmbientBackgroundLayer;
import com.ss.android.ugc.aweme.helper.ambient.AmbientViewLayer;
import com.ss.android.ugc.aweme.helper.ambient.PreLoadViewChangeStateAction;
import com.ss.android.ugc.aweme.helper.ambient.PreLoadViewStateManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTaskV2;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiSharePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomAnimatePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.conversation.AiChatConversationModule;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.common.impl.ECPhotoSearchInterceptor;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule;
import com.ss.android.ugc.aweme.search.component.ui.presenter.CommunicationPresenter;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.filter.FilterViewHolder;
import com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView;
import com.ss.android.ugc.aweme.search.filter.component.FilterBoardView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchAsyncInflater;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.share.SharePanelFragmentImpl;
import com.ss.android.ugc.aweme.search.vision.share.holder.ShareViewHolder;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.search.voice.entrance.ImageTextEntrance;
import com.ss.android.ugc.aweme.search.widget.FilterPopWindowAdapter;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import defpackage.SearchAiStreamControlVM;
import defpackage.v2;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.commonmark.node.Node;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ALambdaS551S0200000_26 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(C1167760gNv c1167760gNv, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1167760gNv;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(AbstractC1184180goP abstractC1184180goP, AbstractC1184180goP<RecyclerView.ViewHolder> abstractC1184180goP2, Context context) {
        super(0);
        this.$t = context;
        this.l1 = abstractC1184180goP;
        this.l0 = abstractC1184180goP2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(AbstractC1184200goR abstractC1184200goR, AbstractC1184200goR<RecyclerView.ViewHolder> abstractC1184200goR2, Context context) {
        super(0);
        this.$t = context;
        this.l1 = abstractC1184200goR;
        this.l0 = abstractC1184200goR2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(C1203130hIy c1203130hIy, AiSharePresenter aiSharePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1203130hIy;
        this.l1 = aiSharePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(C1208060hQv c1208060hQv, C1208060hQv c1208060hQv2, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = c1208060hQv;
        this.l0 = c1208060hQv2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(C1209290hSu c1209290hSu, C1209290hSu c1209290hSu2, AiTextMarkdownControlPresenter<S> aiTextMarkdownControlPresenter) {
        super(0);
        this.$t = aiTextMarkdownControlPresenter;
        this.l0 = c1209290hSu;
        this.l1 = c1209290hSu2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Activity activity, AwemeDefaultDitoActivity awemeDefaultDitoActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = awemeDefaultDitoActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Activity activity, FoldInitTaskV2 foldInitTaskV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = foldInitTaskV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Context context, C1179550ggw c1179550ggw, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1179550ggw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Context context, C1179810ghM c1179810ghM, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1179810ghM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Bitmap bitmap, Bitmap bitmap2, int i) {
        super(0);
        this.$t = i;
        this.l1 = bitmap;
        this.l0 = bitmap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(ViewGroup viewGroup, CachalotContext cachalotContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = viewGroup;
        this.l0 = cachalotContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(ViewGroup viewGroup, ViewGroup viewGroup2, ArrayList<Node> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l0 = viewGroup;
        this.l1 = viewGroup2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(FragmentActivity fragmentActivity, SearchCommodityCoinTaskBannerResponse searchCommodityCoinTaskBannerResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = searchCommodityCoinTaskBannerResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(RecyclerView recyclerView, ASListenerS16S0100000_26 aSListenerS16S0100000_26, int i) {
        super(0);
        this.$t = i;
        this.l1 = recyclerView;
        this.l0 = aSListenerS16S0100000_26;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(C2CardContext c2CardContext, C0ME3 c0me3, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2CardContext;
        this.l1 = c0me3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchInterestFilterCard searchInterestFilterCard, CachalotContext cachalotContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchInterestFilterCard;
        this.l0 = cachalotContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(BackgroundGradientConfig backgroundGradientConfig, AmbientBackgroundLayer ambientBackgroundLayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = backgroundGradientConfig;
        this.l1 = ambientBackgroundLayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(BackgroundGradientConfig backgroundGradientConfig, AmbientViewLayer ambientViewLayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = backgroundGradientConfig;
        this.l1 = ambientViewLayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchResultFragment searchResultFragment, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchResultFragment;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl, ChunkStreamNetworkCore.ChunkStateMachineImpl<T> chunkStateMachineImpl2, T t2) {
        super(0);
        this.$t = t2;
        this.l1 = chunkStateMachineImpl;
        this.l0 = chunkStateMachineImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchWebViewModule$onBindEnd$1$1 searchWebViewModule$onBindEnd$1$1, SSWebView sSWebView, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchWebViewModule$onBindEnd$1$1;
        this.l0 = sSWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(NestedScrollWebViewDelegate.AnonymousClass1 anonymousClass1, WebView webView, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass1;
        this.l0 = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(DetailPagePanelLayout detailPagePanelLayout, DetailPagePanelLayout.DetailPagePanelState detailPagePanelState, int i) {
        super(0);
        this.$t = i;
        this.l1 = detailPagePanelLayout;
        this.l0 = detailPagePanelState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(AmbientBackgroundHelper ambientBackgroundHelper, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = ambientBackgroundHelper;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(AmbientBackgroundLayer ambientBackgroundLayer, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = ambientBackgroundLayer;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(AmbientViewLayer ambientViewLayer, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = ambientViewLayer;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(ScrollHeadBgHelper scrollHeadBgHelper, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = scrollHeadBgHelper;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchImmersiveHelper searchImmersiveHelper, PreLoadViewChangeStateAction preLoadViewChangeStateAction, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchImmersiveHelper;
        this.l0 = preLoadViewChangeStateAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(AsyncQuery asyncQuery, Rect rect, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchAiBottomAnimatePresenter searchAiBottomAnimatePresenter, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchAiBottomAnimatePresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(BaseFilterSubBoardView baseFilterSubBoardView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseFilterSubBoardView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(FilterBoardView filterBoardView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = filterBoardView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(GoodFilterTextView goodFilterTextView, RenderItem renderItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = goodFilterTextView;
        this.l0 = renderItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchResultParam;
        this.l0 = searchEnterParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchAsyncInflater searchAsyncInflater, C673850QOm c673850QOm, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchAsyncInflater;
        this.l0 = c673850QOm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(PhotoEnterModel photoEnterModel, PhotoSearchUIConfig photoSearchUIConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = photoEnterModel;
        this.l1 = photoSearchUIConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(ShareViewHolder shareViewHolder, InterfaceC1199770hDY interfaceC1199770hDY, int i) {
        super(0);
        this.$t = i;
        this.l1 = shareViewHolder;
        this.l0 = interfaceC1199770hDY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(AbsVosComponent absVosComponent, C1172780gW1 c1172780gW1, int i) {
        super(0);
        this.$t = i;
        this.l0 = absVosComponent;
        this.l1 = c1172780gW1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(MentionTextView mentionTextView, C1225350hso c1225350hso, int i) {
        super(0);
        this.$t = i;
        this.l0 = mentionTextView;
        this.l1 = c1225350hso;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(KeyboardMonitor keyboardMonitor, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = keyboardMonitor;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(Function1 function1, Function1<? super Boolean, Unit> function12, HorizonSearchTagPresenter horizonSearchTagPresenter) {
        super(0);
        this.$t = horizonSearchTagPresenter;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(Function1 function1, Function1<? super SuggestWordResponse, Unit> function12, Object obj) {
        super(0);
        this.$t = obj;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(Ref.ObjectRef objectRef, Ref.ObjectRef<C1199830hDe> objectRef2, CropCoverWindow cropCoverWindow) {
        super(0);
        this.$t = cropCoverWindow;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        final Context context = (Context) aLambdaS551S0200000_26.l0;
        final C1179810ghM c1179810ghM = (C1179810ghM) aLambdaS551S0200000_26.l1;
        return new InterfaceC1179700ghB() { // from class: com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadView$guideSearchItemClickListener$2$1
            @Override // X.InterfaceC1179700ghB
            public final void Cl(GuideSearchWord guideSearchWord, GuideSearchWordsExtra guideSearchWordsExtra, FilterOption filterOption) {
                SearchEnterParam searchEnterParam;
                String originalKeyword;
                FragmentActivity fragmentActivity;
                List<String> keywordList;
                Intrinsics.checkNotNullParameter(guideSearchWord, "guideSearchWord");
                guideSearchWord.setSelected(!guideSearchWord.getSelected());
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ == null || (searchEnterParam = iSearchBusinessServiceLIZIZ.LJJJZ(context)) == null) {
                    searchEnterParam = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
                }
                SearchEnterParam searchEnterParamCopy = searchEnterParam.copy(searchEnterParam.sugHint, searchEnterParam.enterSearchFrom, searchEnterParam.enterBarFrom, searchEnterParam.enterFromSecond, searchEnterParam.previousPage, searchEnterParam.groupId, searchEnterParam.enterGroupId, searchEnterParam.trendingWordsFrom, searchEnterParam.poiId, searchEnterParam.isAnchor, searchEnterParam.anchorId, searchEnterParam.authorId, searchEnterParam.ruleId, searchEnterParam.authorName, searchEnterParam.showContent, searchEnterParam.showContentGid, searchEnterParam.displayHint, "", searchEnterParam.searchHintIcon, searchEnterParam.hintIconText, searchEnterParam.hintIconTagType, searchEnterParam.hintIconRecommendReason, searchEnterParam.searchHintWordId, searchEnterParam.searchHintWordLogId, searchEnterParam.shouldShowScanView, searchEnterParam.shouldShowSug, true, searchEnterParam.shouldHideSearchTitleBar, searchEnterParam.pageTitle, searchEnterParam.onlyShowTargetTable, searchEnterParam.forceUseOldSearchResultPage, searchEnterParam.shouldHideTabList, searchEnterParam.videoPhWord, searchEnterParam.videoPhWordInfo, searchEnterParam.hotListKeyword, searchEnterParam.hotListParam, searchEnterParam.feedPlayDuration, searchEnterParam.feedPlayDurationForTotal, searchEnterParam.commentSearchId, searchEnterParam.searchStyle, searchEnterParam.passThroughMarketingInfo, searchEnterParam.intermediatePageParams, searchEnterParam.skipHistoryWordStoreEnterMethod, searchEnterParam.showKeyboard, "goods", searchEnterParam.commentText, searchEnterParam.isEntity, searchEnterParam.widgetType, searchEnterParam.widgetId, searchEnterParam.addWidgetType, searchEnterParam.addWidgetFromTokenType, searchEnterParam.widgetFromTokenType, searchEnterParam.widgetToolType, searchEnterParam.widgetInstallType, searchEnterParam.wordsContent, searchEnterParam.widgetSearchExtra, searchEnterParam.tabStatus, searchEnterParam.initialTabStatus, searchEnterParam.closeTransition, searchEnterParam.closeLastActFadeAnim, searchEnterParam.entranceChannelLogData, searchEnterParam.sendPullSearchSuccess, searchEnterParam.extra, searchEnterParam.showLoadingWhenLoadPlugin, searchEnterParam.isChallengeHashtag, searchEnterParam.ecomSceneId, searchEnterParam.homepageMallSearchStyle, searchEnterParam.homepageMallSearchButton, searchEnterParam.ecommercePassThroughParams, searchEnterParam.apiParam, searchEnterParam.searchJson, searchEnterParam.searchConfig, searchEnterParam.entranceTab, searchEnterParam.ecomMarketAddress, searchEnterParam.shouldKeepOneCommodityTab, searchEnterParam.shouldShieldSommodityToolbarFunction, searchEnterParam.searchChannel, null, searchEnterParam.searchCount, searchEnterParam.lastScene, searchEnterParam.commentPanelIsOpened, searchEnterParam.fromGid, searchEnterParam.fromGroupId, searchEnterParam.groupResultId, searchEnterParam.wordSource, searchEnterParam.reason, searchEnterParam.pictureUrl, searchEnterParam.pageName, searchEnterParam.nationalTaskParams, searchEnterParam.mobParamsExtra, searchEnterParam.generalSearchMultiColumnCount, searchEnterParam.videoInfoExtra, searchEnterParam.sugExtra, searchEnterParam.pageType, searchEnterParam.floatScreen, searchEnterParam.shouldSetBackgroundWhenPartShow, searchEnterParam.isLife7Page, searchEnterParam.showLifeFloatingBar, searchEnterParam.customStyle, searchEnterParam.keyword, searchEnterParam.isHalfScreenPhotoSearch, searchEnterParam.spuId, searchEnterParam.awemeLifeChannel, searchEnterParam.richSugPoiId, searchEnterParam.challengeHashtagId, searchEnterParam.awemeId, searchEnterParam.clientEngineExtra, searchEnterParam.clientServerExtra, searchEnterParam.experienceExtra, searchEnterParam.sourceBtmToken, searchEnterParam.preEnterMethod, searchEnterParam.gsTouchPrefetch, searchEnterParam.intermediatePrefetch, searchEnterParam.coinTouchPrefetch, searchEnterParam.hotTouchPrefetch, searchEnterParam.liveStatusTouchPrefetch, searchEnterParam.penetrateParams, searchEnterParam.wordsPosition, searchEnterParam.isFirstOpenContainerPage, searchEnterParam.isHalfScreen, searchEnterParam.lifeHomepageFreshType, searchEnterParam.saleChannel, searchEnterParam.isMoreCompilation, searchEnterParam.lifeHistoryKey, searchEnterParam.isLifeActivity, searchEnterParam.clientServerParams, searchEnterParam.lifeLogConfig, searchEnterParam.lifePageConfigKey, searchEnterParam.defaultLifeTab, searchEnterParam.clickTime, searchEnterParam.routerTime, searchEnterParam.searchFrom, searchEnterParam.enterMethod, searchEnterParam.transitionAnimationType, searchEnterParam.danmuIsShow, searchEnterParam.fixedTabMap, searchEnterParam.productType, searchEnterParam.seriesInfo, searchEnterParam.pageUiConfig, searchEnterParam.passThroughParams, searchEnterParam.coldBack2Feed, searchEnterParam.openVosPanel, searchEnterParam.searchEventParamsExtra, searchEnterParam.searchHybridInfoString, searchEnterParam.aiVoiceString, searchEnterParam.hubbleNewFrameworkParamString, searchEnterParam.lifeLogicExtra, searchEnterParam.lifeMallDiscounts);
                SearchResultParam searchResultParam = new SearchResultParam();
                searchResultParam.setSearchFrom("guide_search");
                searchResultParam.setWordType("guide_search");
                searchResultParam.setOpenNewSearchContainer(true);
                C1179810ghM c1179810ghM2 = c1179810ghM;
                ArrayList arrayList = new ArrayList();
                SearchResultParam searchResultParam2 = c1179810ghM2.getSearchResultParam();
                if (searchResultParam2 != null && (keywordList = searchResultParam2.getKeywordList()) != null && !keywordList.isEmpty()) {
                    arrayList.addAll(keywordList);
                } else {
                    String originalKeyword2 = c1179810ghM2.getOriginalKeyword();
                    if (originalKeyword2 != null) {
                        arrayList.add(originalKeyword2);
                    }
                }
                String word = guideSearchWord.getWord();
                if (word != null) {
                    arrayList.add(word);
                }
                searchResultParam.setKeywordList(arrayList);
                SearchResultParam searchResultParam3 = c1179810ghM2.getSearchResultParam();
                if (searchResultParam3 == null || (originalKeyword = searchResultParam3.getBaseKeyword()) == null) {
                    originalKeyword = c1179810ghM2.getOriginalKeyword();
                }
                searchResultParam.setBaseKeyword(originalKeyword);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1179810ghM2.getOriginalKeyword());
                sb.append(' ');
                sb.append(guideSearchWord.getWord());
                searchResultParam.setKeyword(StringBuilderCache.release(sb));
                Context context2 = context;
                if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                    C0Z1B.LIZJ(searchEnterParamCopy, new ALambdaS494S0200000_21(guideSearchWord, fragmentActivity, 10));
                }
                ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ2 != null) {
                    Context context3 = context;
                    Intrinsics.checkNotNull(searchResultParam);
                    iSearchBusinessServiceLIZIZ2.LJJIJIIJI(context3, searchResultParam, searchEnterParamCopy, null, null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        final AbstractC1184180goP abstractC1184180goP = (AbstractC1184180goP) aLambdaS551S0200000_26.l1;
        final Context context = (Context) aLambdaS551S0200000_26.l0;
        return new InterfaceC1182950gmQ() { // from class: X.0goM
            @Override // X.InterfaceC1182950gmQ
            public final boolean k() {
                return false;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View getItemView() {
                View itemView = abstractC1184180goP.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                return itemView;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View q() {
                return abstractC1184180goP.K2().itemView;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View m() {
                FilterViewHolder filterViewHolder = (FilterViewHolder) abstractC1184180goP;
                if (filterViewHolder.F.LJIIZILJ.getChildCount() == 3) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(filterViewHolder.F.LJIIZILJ, 2);
                }
                return null;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View o() {
                FilterViewHolder filterViewHolder = (FilterViewHolder) abstractC1184180goP;
                if (filterViewHolder.F.LJIIZILJ.getChildCount() >= 1) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(filterViewHolder.F.LJIIZILJ, 0);
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
            @Override // X.InterfaceC1182950gmQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void l() {
                /*
                    r6 = this;
                    com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
                    r3 = 1
                    java.lang.String r2 = "search_commodity_third_filter_can_top"
                    r1 = 31744(0x7c00, float:4.4483E-41)
                    r0 = 0
                    int r0 = r4.getIntValue(r3, r2, r1, r0)
                    if (r0 == r3) goto L55
                    X.0goP<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1
                    com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel r5 = r0.y
                    if (r5 == 0) goto L55
                    java.lang.ref.WeakReference<X.0glu> r0 = r5.c
                    r2 = 0
                    if (r0 == 0) goto L56
                    java.lang.Object r0 = r0.get()
                    X.0glu r0 = (X.InterfaceC1182630glu) r0
                    if (r0 == 0) goto L56
                    androidx.recyclerview.widget.RecyclerView r4 = r0.getRecyclerView()
                    if (r4 == 0) goto L57
                    androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r4.getLayoutManager()
                L2d:
                    java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
                    int[] r3 = r1.findFirstVisibleItemPositions(r2)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
                    r2.<init>()
                    Y.ASListenerS2S0300000_26 r0 = r5.k
                    if (r0 != 0) goto L49
                    Y.ASListenerS2S0300000_26 r1 = new Y.ASListenerS2S0300000_26
                    r0 = 0
                    r1.<init>(r5, r3, r2, r0)
                    r5.k = r1
                L49:
                    Y.ASListenerS2S0300000_26 r0 = r5.k
                    if (r0 == 0) goto L55
                    if (r4 == 0) goto L55
                    r4.removeOnScrollListener(r0)
                    r4.addOnScrollListener(r0)
                L55:
                    return
                L56:
                    r4 = r2
                L57:
                    r1 = r2
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1184150goM.l():void");
            }

            @Override // X.InterfaceC1182950gmQ
            public final void p() {
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                AbstractC1184180goP<RecyclerView.ViewHolder> abstractC1184180goP2 = abstractC1184180goP;
                View view = abstractC1184180goP2.itemView;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                        EnsureManager.ensureNotReachHere("bindToViewHolderRecyclerView, Layout parameters cannot be null");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    ViewParent parent = abstractC1184180goP2.K2().itemView.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, abstractC1184180goP2.K2().itemView);
                    }
                    viewGroup.addView(abstractC1184180goP2.K2().itemView);
                }
                SelectStatusViewModel selectStatusViewModel = abstractC1184180goP.y;
                if (selectStatusViewModel != null) {
                    selectStatusViewModel.i = false;
                }
            }

            @Override // X.InterfaceC1182950gmQ
            public final void n(ViewGroup container) {
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(container, "container");
                View view = abstractC1184180goP.itemView;
                if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                    Context context2 = context;
                    int height = viewGroup2.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                    viewGroup2.addView(new View(context2), new ViewGroup.LayoutParams(-1, height));
                }
                ViewParent parent = abstractC1184180goP.K2().itemView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, abstractC1184180goP.K2().itemView);
                }
                container.addView(abstractC1184180goP.K2().itemView);
                SelectStatusViewModel selectStatusViewModel = abstractC1184180goP.y;
                if (selectStatusViewModel != null) {
                    selectStatusViewModel.i = true;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        final C0ZHL c0zhl = (C0ZHL) aLambdaS551S0200000_26.l0;
        final AiChatConversationModule aiChatConversationModule = (AiChatConversationModule) aLambdaS551S0200000_26.l1;
        return new InterfaceC1207480hPz() { // from class: X.0hMF
            @Override // X.InterfaceC1207480hPz
            public final MutableLiveData LJIJJLI() {
                SearchAiStreamControlManageVM searchAiStreamControlManageVMI0 = aiChatConversationModule.I0();
                if (searchAiStreamControlManageVMI0 != null) {
                    return searchAiStreamControlManageVMI0.c;
                }
                return null;
            }

            @Override // X.InterfaceC1207480hPz
            public final CachedStreamContent LJIIZILJ(String str) {
                return (CachedStreamContent) ((LinkedHashMap) aiChatConversationModule.f).get(str);
            }

            @Override // X.InterfaceC1207480hPz
            public final SearchAiStreamControlVM LJIJI(String str) {
                SearchAiStreamControlManageVM searchAiStreamControlManageVMI0 = aiChatConversationModule.I0();
                if (searchAiStreamControlManageVMI0 != null) {
                    return searchAiStreamControlManageVMI0.cl1(str);
                }
                return null;
            }

            @Override // X.InterfaceC1207480hPz
            public final NextLiveData LJIJJ(String str) {
                SearchAiStreamControlVM searchAiStreamControlVMCl1;
                SearchAiStreamControlManageVM searchAiStreamControlManageVMI0 = aiChatConversationModule.I0();
                if (searchAiStreamControlManageVMI0 != null && (searchAiStreamControlVMCl1 = searchAiStreamControlManageVMI0.cl1(str)) != null) {
                    return searchAiStreamControlVMCl1.LJIJJ;
                }
                return null;
            }

            @Override // X.InterfaceC1207480hPz
            public final boolean LJIILLIIL(String str) {
                String userId;
                Object obj;
                Map map;
                Object obj2 = ((LinkedHashMap) aiChatConversationModule.d).get(str);
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(obj2, bool)) {
                    Context context = c0zhl.LIZ;
                    String str2 = null;
                    if (context != null) {
                        XBaseRuntime.INSTANCE.getClass();
                        IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
                        if (iHostUserDepend != null && (userId = iHostUserDepend.getUserId()) != null) {
                            Object third = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(context).getUserDomainStorageItem(userId, "search_ai_settings", "x.getUserDomainStorageItem", "").getThird();
                            if ((third instanceof Map) && (map = (Map) third) != null) {
                                obj = map.get("vibrate");
                            } else {
                                obj = null;
                            }
                            if (Intrinsics.areEqual(obj, Double.valueOf(1.0d))) {
                                List<String> list = aiChatConversationModule.e;
                                AiCardClientDataHolder aiCardClientDataHolderLJIJ = LJIJ(str, true);
                                if (aiCardClientDataHolderLJIJ != null) {
                                    str2 = aiCardClientDataHolderLJIJ.o;
                                }
                                if (CollectionsKt___CollectionsKt.contains(list, str2)) {
                                    C1381930lxM.LIZ(c0zhl.LIZ, 200L);
                                    aiChatConversationModule.d.put(str, bool);
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }

            @Override // X.InterfaceC1207480hPz
            public final void LJIILL(String str, CachedStreamContent cachedStreamContent) {
                aiChatConversationModule.f.put(str, cachedStreamContent);
            }

            @Override // X.InterfaceC1207480hPz
            public final boolean LJIILJJIL(AiCardClientDataHolder aiCardClientDataHolder, boolean z) {
                Object obj;
                Object next;
                Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC1203780hK1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC1203780hK1) {
                    obj = next;
                }
                InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) obj;
                if (interfaceC1203780hK1 != null) {
                    return interfaceC1203780hK1.LJIILJJIL(aiCardClientDataHolder, z);
                }
                return false;
            }

            @Override // X.InterfaceC1207480hPz
            public final AiCardClientDataHolder LJIJ(String searchId, boolean z) {
                C1205140hMD c1205140hMD;
                InterfaceC1203780hK1 interfaceC1203780hK1LJ;
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                C0Z4V c0z4v = (C0Z4V) aiChatConversationModule.g.getValue();
                if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                    return interfaceC1203780hK1LJ.LLLLLJIL(searchId, z);
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        final AbstractC1184200goR abstractC1184200goR = (AbstractC1184200goR) aLambdaS551S0200000_26.l1;
        final Context context = (Context) aLambdaS551S0200000_26.l0;
        return new InterfaceC1182950gmQ() { // from class: X.0goN
            @Override // X.InterfaceC1182950gmQ
            public final boolean k() {
                return false;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View getItemView() {
                View itemView = abstractC1184200goR.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                return itemView;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View q() {
                return abstractC1184200goR.i2().itemView;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View m() {
                C1184230goU c1184230goU = (C1184230goU) abstractC1184200goR;
                if (c1184230goU.j.LJIIZILJ.getChildCount() == 3) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1184230goU.j.LJIIZILJ, 2);
                }
                return null;
            }

            @Override // X.InterfaceC1182950gmQ
            public final View o() {
                C1184230goU c1184230goU = (C1184230goU) abstractC1184200goR;
                if (c1184230goU.j.LJIIZILJ.getChildCount() >= 1) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1184230goU.j.LJIIZILJ, 0);
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
            @Override // X.InterfaceC1182950gmQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void l() {
                /*
                    r6 = this;
                    X.0goR<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1
                    com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel r5 = r0.f
                    if (r5 == 0) goto L45
                    java.lang.ref.WeakReference<X.0glu> r0 = r5.a
                    r2 = 0
                    if (r0 == 0) goto L46
                    java.lang.Object r0 = r0.get()
                    X.0glu r0 = (X.InterfaceC1182630glu) r0
                    if (r0 == 0) goto L46
                    androidx.recyclerview.widget.RecyclerView r4 = r0.getRecyclerView()
                    if (r4 == 0) goto L47
                    androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r4.getLayoutManager()
                L1d:
                    java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
                    int[] r3 = r1.findFirstVisibleItemPositions(r2)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
                    r2.<init>()
                    Y.ASListenerS2S0300000_26 r0 = r5.g
                    if (r0 != 0) goto L39
                    Y.ASListenerS2S0300000_26 r1 = new Y.ASListenerS2S0300000_26
                    r0 = 1
                    r1.<init>(r5, r3, r2, r0)
                    r5.g = r1
                L39:
                    Y.ASListenerS2S0300000_26 r0 = r5.g
                    if (r0 == 0) goto L45
                    if (r4 == 0) goto L45
                    r4.removeOnScrollListener(r0)
                    r4.addOnScrollListener(r0)
                L45:
                    return
                L46:
                    r4 = r2
                L47:
                    r1 = r2
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1184160goN.l():void");
            }

            @Override // X.InterfaceC1182950gmQ
            public final void p() {
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                AbstractC1184200goR<RecyclerView.ViewHolder> abstractC1184200goR2 = abstractC1184200goR;
                View view = abstractC1184200goR2.itemView;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                        EnsureManager.ensureNotReachHere("bindToViewHolderRecyclerView, Layout parameters cannot be null");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    ViewParent parent = abstractC1184200goR2.i2().itemView.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, abstractC1184200goR2.i2().itemView);
                    }
                    viewGroup.addView(abstractC1184200goR2.i2().itemView);
                }
            }

            @Override // X.InterfaceC1182950gmQ
            public final void n(ViewGroup container) {
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(container, "container");
                View view = abstractC1184200goR.itemView;
                if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                    Context context2 = context;
                    int height = viewGroup2.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                    viewGroup2.addView(new View(context2), new ViewGroup.LayoutParams(-1, height));
                }
                ViewParent parent = abstractC1184200goR.i2().itemView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, abstractC1184200goR.i2().itemView);
                }
                container.addView(abstractC1184200goR.i2().itemView);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((GoodFilterTextView) aLambdaS551S0200000_26.l1).LJJJJI((RenderItem) aLambdaS551S0200000_26.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((GoodFilterTextView) aLambdaS551S0200000_26.l1).LJJJJIZL((RenderItem) aLambdaS551S0200000_26.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((Function1) aLambdaS551S0200000_26.l1).invoke(aLambdaS551S0200000_26.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((RecyclerView) aLambdaS551S0200000_26.l1).removeOnScrollListener((ASListenerS16S0100000_26) aLambdaS551S0200000_26.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        return new C1227940hwz((Context) aLambdaS551S0200000_26.l0, (C1227930hwy) aLambdaS551S0200000_26.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((Activity) aLambdaS551S0200000_26.l0).finish();
        ((AwemeDefaultDitoActivity) aLambdaS551S0200000_26.l1).c = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt((ViewGroup) aLambdaS551S0200000_26.l0, RangesKt___RangesKt.coerceAtLeast(((ArrayList) aLambdaS551S0200000_26.l1).size() - 1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((SearchSugCoinTipViewHolder) aLambdaS551S0200000_26.l1).i2(((View) aLambdaS551S0200000_26.l0).getVisibility());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0gf0] */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        Context context = (Context) aLambdaS551S0200000_26.l0;
        C1179550ggw c1179550ggw = (C1179550ggw) aLambdaS551S0200000_26.l1;
        return new C1180980gjF(context, c1179550ggw, c1179550ggw.a, new InterfaceC1179690ghA() { // from class: X.0gf0
            public View LIZ;
            public FilterPopWindowAdapter LIZIZ;
            public InterfaceC1181090gjQ LIZJ;
            public RecyclerView LIZLLL;
            public ViewGroup LJ;
            public Context LJFF;
            public SmartImageView LJI;
            public View LJII;
            public View LJIIIIZZ;

            @Override // X.InterfaceC1179690ghA
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1179690ghA
            public final void LJFF() {
            }

            @Override // X.InterfaceC1179690ghA
            public final SmartImageView LJ() {
                return this.LJI;
            }

            @Override // X.InterfaceC1179690ghA
            public final View LJI() {
                return this.LJIIIIZZ;
            }

            @Override // X.InterfaceC1179690ghA
            public final void LIZ(Object... objArr) {
                if (objArr.length >= 1) {
                    Object[] objArr2 = (Object[]) objArr[0];
                    if (objArr2.length > 0) {
                        Object obj = objArr2[0];
                        if ((obj instanceof List) && ((List) obj).size() > 0 && (((List) objArr2[0]).get(0) instanceof PoiClassFilterOptionStruct)) {
                            List settings = (List) objArr2[0];
                            FilterPopWindowAdapter filterPopWindowAdapter = this.LIZIZ;
                            if (filterPopWindowAdapter != null) {
                                Intrinsics.checkNotNullParameter(settings, "settings");
                                ((List) filterPopWindowAdapter.b.getValue()).clear();
                                ((List) filterPopWindowAdapter.b.getValue()).addAll(settings);
                                filterPopWindowAdapter.notifyDataSetChanged();
                            }
                            C0ZDO.LIZ(this.LJFF);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1179690ghA
            public final void LIZIZ(int i, Drawable drawable) {
                ViewGroup.LayoutParams layoutParams = this.LJII.getLayoutParams();
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJII, layoutParams);
                this.LJII.setBackground(drawable);
            }

            @Override // X.InterfaceC1179690ghA
            public final View LIZLLL(Context context2, InterfaceC1181090gjQ interfaceC1181090gjQ) throws Throwable {
                int i;
                this.LJFF = context2;
                this.LIZJ = interfaceC1181090gjQ;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
                if (C1175930gb6.LIZ()) {
                    i = R.layout.__res_0x7f0d3224;
                } else {
                    i = R.layout.__res_0x7f0d3223;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, null, false);
                this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.LJI = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wyy);
                this.LIZLLL = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.in5);
                this.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.vq7);
                this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.j78);
                this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.is8);
                if (this.LIZLLL != null) {
                    this.LIZLLL.setLayoutManager(new LinearLayoutManager(this.LJFF, 1, false));
                    FilterPopWindowAdapter filterPopWindowAdapter = new FilterPopWindowAdapter(this.LIZJ);
                    this.LIZIZ = filterPopWindowAdapter;
                    this.LIZLLL.setAdapter(filterPopWindowAdapter);
                }
                return this.LIZ;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        return new OverScroller((Context) aLambdaS551S0200000_26.l0, ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).getPathInterpolator());
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((SearchLongBarViewModel) aLambdaS551S0200000_26.l0).fl1(SearchLongBarScene.VIEWPAGER_POSITION_CHANGE, false);
        SearchLongBarComponent.LJJZ((SearchLongBarComponent) aLambdaS551S0200000_26.l1, 20, false, false, 0L, 28);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        BehaviorSubject<Pair<Bitmap, Bitmap>> behaviorSubject = ScreenshotBitmapEditor.LIZ;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(TuplesKt.to((Bitmap) aLambdaS551S0200000_26.l1, (Bitmap) aLambdaS551S0200000_26.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        View viewLJIIJ = AmbientBackgroundLayer.LJIIJ(((AmbientBackgroundLayer) aLambdaS551S0200000_26.l1).LJI);
        if (viewLJIIJ != null) {
            ((ViewGroup) aLambdaS551S0200000_26.l0).addView(viewLJIIJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        View viewLJIIIZ = AmbientViewLayer.LJIIIZ(((AmbientViewLayer) aLambdaS551S0200000_26.l1).LJI);
        if (viewLJIIIZ != null) {
            ((ViewGroup) aLambdaS551S0200000_26.l0).addView(viewLJIIIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        View view = ((AsyncQuery) aLambdaS551S0200000_26.l1).LIZ;
        if (view != null) {
            Rect rect = (Rect) aLambdaS551S0200000_26.l0;
            view.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        C1182980gmT.LIZ.getClass();
        C1182980gmT.LJIIJJI(17, null, null, 0L);
        ECPhotoSearchInterceptor.LIZIZ((PhotoEnterModel) aLambdaS551S0200000_26.l0, (PhotoSearchUIConfig) aLambdaS551S0200000_26.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        InterfaceC1208750hS2 interfaceC1208750hS2 = (InterfaceC1208750hS2) aLambdaS551S0200000_26.l0;
        if (interfaceC1208750hS2 == null) {
            BaseAiComponentModule baseAiComponentModule = (BaseAiComponentModule) aLambdaS551S0200000_26.l1;
            baseAiComponentModule.getClass();
            final InterfaceC1208700hRx<S, T> interfaceC1208700hRx = baseAiComponentModule.a;
            return new InterfaceC1208750hS2<S, T>(interfaceC1208700hRx) { // from class: X.0hRy
                public final InterfaceC1208760hS3<S, T> LIZ;
                public T LIZIZ;
                public S LIZJ;

                {
                    this.LIZ = interfaceC1208700hRx;
                }

                @Override // X.InterfaceC1208750hS2
                public final T LIZ(S s) {
                    T t2;
                    T t3;
                    if (Intrinsics.areEqual(this.LIZJ, s) && (t3 = this.LIZIZ) != null) {
                        this.LIZJ = s;
                        return t3;
                    }
                    this.LIZJ = s;
                    InterfaceC1208760hS3<S, T> interfaceC1208760hS3 = this.LIZ;
                    if (interfaceC1208760hS3 != null) {
                        t2 = (T) interfaceC1208760hS3.LIZ(s);
                    } else {
                        t2 = null;
                    }
                    this.LIZIZ = t2;
                    return t2;
                }
            };
        }
        return interfaceC1208750hS2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        C1201590hGU c1201590hGU = (C1201590hGU) aLambdaS551S0200000_26.l0;
        c1201590hGU.LIZLLL = false;
        InterfaceC1195530h6i interfaceC1195530h6i = ((CommunicationPresenter) aLambdaS551S0200000_26.l1).a;
        if (interfaceC1195530h6i != null) {
            Intrinsics.checkNotNull(c1201590hGU);
            interfaceC1195530h6i.LIZ(c1201590hGU);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((Function1) aLambdaS551S0200000_26.l0).invoke(Boolean.TRUE);
        ((HorizonSearchTagPresenter) aLambdaS551S0200000_26.l1).LJJIJL(true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((Function1) aLambdaS551S0200000_26.l0).invoke(Boolean.TRUE);
        ((HorizonSearchTagPresenter) aLambdaS551S0200000_26.l1).LJJIJL(true, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((C1199830hDe) ((Ref.ObjectRef) aLambdaS551S0200000_26.l0).element).LIZLLL = true;
        ((CropCoverWindow) aLambdaS551S0200000_26.l1).v = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ChunkStreamNetworkCore.ChunkStateMachineImpl chunkStateMachineImpl = (ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1;
        C1IR8 c1ir8 = (C1IR8) aLambdaS551S0200000_26.l0;
        chunkStateMachineImpl.getClass();
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ(c1ir8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1).LJIILJJIL = true;
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ((C1IR8) aLambdaS551S0200000_26.l0);
        ((ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1).LJ.LJFF.LIZIZ();
        ((ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1).LJ.LIZLLL.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        ((ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1).LJIILJJIL = true;
        ChunkStreamNetworkCore.ChunkStateMachineImpl.LJIJ((C1IR8) aLambdaS551S0200000_26.l0);
        ((ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1).LJ.LJFF.LIZIZ();
        ((ChunkStreamNetworkCore.ChunkStateMachineImpl) aLambdaS551S0200000_26.l1).LJ.LIZLLL.LIZIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS551S0200000_26 r3) {
        /*
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule$onBindEnd$1$1 r0 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule$onBindEnd$1$1) r0
            java.lang.Object r3 = r3.l0
            com.bytedance.ies.bullet.kit.web.SSWebView r3 = (com.bytedance.ies.bullet.kit.web.SSWebView) r3
            r0.getClass()
        Lb:
            r2 = 0
            if (r3 == 0) goto L20
            android.view.ViewParent r1 = r3.getParent()
        L12:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L23
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L23
            boolean r0 = r1 instanceof androidx.viewpager.widget.ViewPager
            if (r0 != 0) goto L22
            r3 = r1
            goto Lb
        L20:
            r1 = r2
            goto L12
        L22:
            return r3
        L23:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS551S0200000_26.invoke$19(kotlin.jvm.internal.ALambdaS551S0200000_26):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.ALambdaS551S0200000_26 r3) {
        /*
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.aweme.discover.webview.NestedScrollWebViewDelegate$setWebView$1 r0 = (com.ss.android.ugc.aweme.discover.webview.NestedScrollWebViewDelegate.AnonymousClass1) r0
            java.lang.Object r3 = r3.l0
            android.webkit.WebView r3 = (android.webkit.WebView) r3
            r0.getClass()
        Lb:
            r2 = 0
            if (r3 == 0) goto L20
            android.view.ViewParent r1 = r3.getParent()
        L12:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L23
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L23
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 != 0) goto L22
            r3 = r1
            goto Lb
        L20:
            r1 = r2
            goto L12
        L22:
            return r3
        L23:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS551S0200000_26.invoke$20(kotlin.jvm.internal.ALambdaS551S0200000_26):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        LiveData liveData;
        ((MentionTextView) aLambdaS551S0200000_26.l0).setVisibility(8);
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((C1225350hso) aLambdaS551S0200000_26.l1).LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (liveData = (LiveData) detailPagePanelViewModelLJJJJZ.A.getValue()) != null) {
            liveData.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig;
        SearchBackgroundConfig searchBackgroundConfig = ((AmbientBackgroundHelper) aLambdaS551S0200000_26.l1).j;
        if (searchBackgroundConfig != null && (searchResultAnimationBackgroundConfig = searchBackgroundConfig.getSearchResultAnimationBackgroundConfig()) != null) {
            BackgroundGradientConfig backgroundGradientConfigLJIIIZ = C1177450gdY.LJIIIZ(searchResultAnimationBackgroundConfig, (Context) aLambdaS551S0200000_26.l0);
            AmbientBackgroundLayer ambientBackgroundLayer = ((AmbientBackgroundHelper) aLambdaS551S0200000_26.l1).q;
            if (ambientBackgroundLayer != null) {
                ambientBackgroundLayer.LJIIIZ(backgroundGradientConfigLJIIIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        SearchBackgroundConfig searchBackgroundConfig = ((AmbientBackgroundHelper) aLambdaS551S0200000_26.l1).j;
        if (searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null) {
            BackgroundGradientConfig backgroundGradientConfigLJIIJ = C1177450gdY.LJIIJ(searchResultBackgroundConfig, (Context) aLambdaS551S0200000_26.l0);
            AmbientBackgroundLayer ambientBackgroundLayer = ((AmbientBackgroundHelper) aLambdaS551S0200000_26.l1).p;
            if (ambientBackgroundLayer != null) {
                ambientBackgroundLayer.LJIIIZ(backgroundGradientConfigLJIIJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig;
        SearchBackgroundConfig searchBackgroundConfig = ((ScrollHeadBgHelper) aLambdaS551S0200000_26.l1).j;
        if (searchBackgroundConfig != null && (searchResultAnimationBackgroundConfig = searchBackgroundConfig.getSearchResultAnimationBackgroundConfig()) != null) {
            BackgroundGradientConfig config = C1177450gdY.LJIIIZ(searchResultAnimationBackgroundConfig, (Context) aLambdaS551S0200000_26.l0);
            AmbientViewLayer ambientViewLayer = ((ScrollHeadBgHelper) aLambdaS551S0200000_26.l1).s;
            if (ambientViewLayer != null) {
                Intrinsics.checkNotNullParameter(config, "config");
                SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
                SearchAmbientOptimizeSettings.LIZIZ(new ALambdaS551S0200000_26(config, ambientViewLayer, 32));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        SearchBackgroundConfig searchBackgroundConfig = ((ScrollHeadBgHelper) aLambdaS551S0200000_26.l1).j;
        if (searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null) {
            BackgroundGradientConfig config = C1177450gdY.LJIIJ(searchResultBackgroundConfig, (Context) aLambdaS551S0200000_26.l0);
            AmbientViewLayer ambientViewLayer = ((ScrollHeadBgHelper) aLambdaS551S0200000_26.l1).r;
            if (ambientViewLayer != null) {
                Intrinsics.checkNotNullParameter(config, "config");
                SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
                SearchAmbientOptimizeSettings.LIZIZ(new ALambdaS551S0200000_26(config, ambientViewLayer, 32));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        PreLoadViewStateManager preLoadViewStateManager = ((SearchImmersiveHelper) aLambdaS551S0200000_26.l1).q;
        PreLoadViewChangeStateAction action = (PreLoadViewChangeStateAction) aLambdaS551S0200000_26.l0;
        preLoadViewStateManager.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        Function0 function0 = (Function0) ((LinkedHashMap) preLoadViewStateManager.LIZIZ).get(action);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        C0ME3 c0me3;
        C2CardContext c2CardContext = (C2CardContext) aLambdaS551S0200000_26.l0;
        if (c2CardContext != null) {
            c2CardContext.M70(new C1230120i0V(), IDispatcher.EventType.NONE);
        }
        C2CardContext c2CardContext2 = (C2CardContext) aLambdaS551S0200000_26.l0;
        if (c2CardContext2 != null && (c0me3 = (C0ME3) aLambdaS551S0200000_26.l1) != null) {
            C1230110i0U c1230110i0U = new C1230110i0U(c2CardContext2, C2CardMonitorAction.COVER_LOAD_SUCCESS, null, null, 0L, null, null, 124);
            c1230110i0U.LIZ();
            c0me3.M70(c1230110i0U, IDispatcher.EventType.NONE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        C0ME3 c0me3;
        C2CardContext c2CardContext = (C2CardContext) aLambdaS551S0200000_26.l0;
        if (c2CardContext != null && (c0me3 = (C0ME3) aLambdaS551S0200000_26.l1) != null) {
            c0me3.M70(new C1230110i0U(c2CardContext, C2CardMonitorAction.COVER_LOAD_FAIL, null, null, 0L, null, null, 124), IDispatcher.EventType.NONE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPageLauncher: SearchResultParam = ");
        sb.append((SearchResultParam) aLambdaS551S0200000_26.l1);
        sb.append(" \n\nSearchPageLauncher: SearchEnterParam = ");
        sb.append((SearchEnterParam) aLambdaS551S0200000_26.l0);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        InterfaceC1208540hRh interfaceC1208540hRhLJ = ((C1209290hSu) aLambdaS551S0200000_26.l0).i.LJ();
        if (interfaceC1208540hRhLJ != null) {
            AiStatusRecordInfo aiStatusRecordInfoLIZ = ((C1209290hSu) aLambdaS551S0200000_26.l0).i.LIZ();
            Boolean boolLJFF = ((C1209290hSu) aLambdaS551S0200000_26.l0).i.LJFF();
            if (boolLJFF != null) {
                boolLJFF.booleanValue();
            }
            interfaceC1208540hRhLJ.LJII(aiStatusRecordInfoLIZ, ((C1209290hSu) aLambdaS551S0200000_26.l0).n, (C0LUS) ((AiTextMarkdownControlPresenter) aLambdaS551S0200000_26.l1).u.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        C1203130hIy c1203130hIy = (C1203130hIy) aLambdaS551S0200000_26.l0;
        if (c1203130hIy != null) {
            c1203130hIy.Yk1(null, false);
        }
        C846220X1l.LIZ(((AiSharePresenter) aLambdaS551S0200000_26.l1).getQContext().activity()).Zk1(new NavigationBarHelper.ColorInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AiSharePresenter) aLambdaS551S0200000_26.l1).getQContext().activity(), R.color.__res_0x7f06013d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        SearchAiBottomVM searchAiBottomVMU = ((SearchAiBottomAnimatePresenter) aLambdaS551S0200000_26.l1).U();
        if (searchAiBottomVMU != null && searchAiBottomVMU.f != null) {
            C1191550h0I.LIZJ(((SearchAiBottomAnimatePresenter) aLambdaS551S0200000_26.l1).getQContext(), "click_expand", ((C1191700h0X) ((QModel) aLambdaS551S0200000_26.l0)).LJIIJJI(), ((SearchAiBottomAnimatePresenter) aLambdaS551S0200000_26.l1).d);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        Fragment fragment;
        EventBusWrapper.register((C1208060hQv) aLambdaS551S0200000_26.l1);
        Map map = (Map) aLambdaS551S0200000_26.l0;
        String strLIZ = C1208230hRC.LIZ((C0Z4V) ((C1208060hQv) aLambdaS551S0200000_26.l1).f.getValue(), ((C1208060hQv) aLambdaS551S0200000_26.l1).U());
        C1207240hPb c1207240hPb = (C1207240hPb) ((C1208060hQv) aLambdaS551S0200000_26.l1).b;
        if (c1207240hPb != null) {
            fragment = c1207240hPb.b;
        } else {
            fragment = null;
        }
        C1208220hRB.LIZIZ(fragment, "long_press", strLIZ, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        boolean z;
        AbsVosComponent absVosComponent = (AbsVosComponent) aLambdaS551S0200000_26.l0;
        absVosComponent.getClass();
        boolean z2 = C385601Vb.LIZ;
        String str = absVosComponent.LJIIIZ().b;
        if (C385601Vb.LIZ && Intrinsics.areEqual(str, LiveAudienceAvatarConfig.DEFAULT)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1172960gWJ c1172960gWJ = new C1172960gWJ((C1172780gW1) aLambdaS551S0200000_26.l1);
            c1172960gWJ.LJ = 17;
            return c1172960gWJ;
        }
        ImageTextEntrance imageTextEntrance = new ImageTextEntrance((C1172780gW1) aLambdaS551S0200000_26.l1);
        imageTextEntrance.LIZJ = 17;
        return imageTextEntrance;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        KeyboardMonitor keyboardMonitor = (KeyboardMonitor) aLambdaS551S0200000_26.l1;
        Activity activity = (Activity) aLambdaS551S0200000_26.l0;
        keyboardMonitor.getClass();
        PopupWindow popupWindow = new PopupWindow(activity);
        popupWindow.setContentView(new View(activity));
        popupWindow.setBackgroundDrawable(null);
        popupWindow.setWidth(1);
        popupWindow.setHeight(-1);
        popupWindow.setElevation(0.0f);
        popupWindow.setSoftInputMode(21);
        popupWindow.setInputMethodMode(1);
        popupWindow.setFocusable(false);
        popupWindow.setTouchable(false);
        popupWindow.setOutsideTouchable(false);
        return popupWindow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        KeyboardMonitor keyboardMonitor = (KeyboardMonitor) aLambdaS551S0200000_26.l1;
        Activity activity = (Activity) aLambdaS551S0200000_26.l0;
        keyboardMonitor.getClass();
        PopupWindow popupWindow = new PopupWindow(activity);
        popupWindow.setContentView(new View(activity));
        popupWindow.setBackgroundDrawable(null);
        popupWindow.setWidth(1);
        popupWindow.setHeight(-1);
        popupWindow.setElevation(0.0f);
        popupWindow.setFocusable(false);
        popupWindow.setTouchable(false);
        popupWindow.setOutsideTouchable(false);
        return popupWindow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        int i = SearchInterestFilterViewHolder.I;
        ViewGroup parent = ((SearchInterestFilterCard) aLambdaS551S0200000_26.l1).z;
        CachalotContext cachalotContext = (CachalotContext) aLambdaS551S0200000_26.l0;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return new SearchInterestFilterViewHolder(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d302b, parent), cachalotContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        BackgroundGradientConfig backgroundGradientConfig = (BackgroundGradientConfig) aLambdaS551S0200000_26.l0;
        View viewLJIIJ = AmbientBackgroundLayer.LJIIJ(((AmbientBackgroundLayer) aLambdaS551S0200000_26.l1).LJI);
        if (viewLJIIJ != null) {
            viewLJIIJ.setBackground(AmbientBackgroundLayer.LIZIZ(Integer.valueOf(backgroundGradientConfig.getGradientLayoutType()), new int[]{C1175330ga8.LJ(backgroundGradientConfig.getStartColor()), C1175330ga8.LJ(backgroundGradientConfig.getCenterColor()), C1175330ga8.LJ(backgroundGradientConfig.getEndColor())}));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        BackgroundGradientConfig backgroundGradientConfig = (BackgroundGradientConfig) aLambdaS551S0200000_26.l0;
        View viewLJIIIZ = AmbientViewLayer.LJIIIZ(((AmbientViewLayer) aLambdaS551S0200000_26.l1).LJI);
        if (viewLJIIIZ != null) {
            viewLJIIIZ.setBackground(AmbientViewLayer.LIZIZ(Integer.valueOf(backgroundGradientConfig.getGradientLayoutType()), new int[]{C1175330ga8.LJ(backgroundGradientConfig.getStartColor()), C1175330ga8.LJ(backgroundGradientConfig.getCenterColor()), C1175330ga8.LJ(backgroundGradientConfig.getEndColor())}));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        if (!C2254331D5g.LIZIZ.LJ().contains(((Activity) aLambdaS551S0200000_26.l0).getClass().getName())) {
            FoldInitTask foldInitTask = (FoldInitTask) aLambdaS551S0200000_26.l1;
            Activity activity = (Activity) aLambdaS551S0200000_26.l0;
            foldInitTask.getClass();
            int iHashCode = activity.hashCode();
            if (foldInitTask.b.containsKey(Integer.valueOf(iHashCode))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).removeOnLayoutChangeListener(foldInitTask.b.get(Integer.valueOf(iHashCode)));
                foldInitTask.b.remove(Integer.valueOf(iHashCode));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        if (!C2254331D5g.LIZIZ.LJ().contains(((Activity) aLambdaS551S0200000_26.l0).getClass().getName())) {
            final FoldInitTask foldInitTask = (FoldInitTask) aLambdaS551S0200000_26.l1;
            final Activity activity = (Activity) aLambdaS551S0200000_26.l0;
            foldInitTask.getClass();
            try {
                if (!foldInitTask.b.containsKey(Integer.valueOf(activity.hashCode()))) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    final Ref.IntRef intRef2 = new Ref.IntRef();
                    View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0hnH
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            int i9;
                            int i10 = i3 - i;
                            if (i10 > 0 && (i9 = i4 - i2) > 0) {
                                Ref.IntRef intRef3 = intRef;
                                if (intRef3.element == i10 && intRef2.element == i9) {
                                    return;
                                }
                                intRef3.element = i10;
                                intRef2.element = i9;
                                boolean z = DuxConfig.LIZ;
                                DuxConfig.LJ = IFoldCommonServiceDelegate.INSTANCE.getFoldStatus();
                                QmiHandler.removeMessages2(foldInitTask.a, 1);
                                QmiHandler.removeMessages2(foldInitTask.a, 2);
                                foldInitTask.a.sendEmptyMessageDelayed(2, 200L);
                                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                                Activity activity2 = activity;
                                Rect rect = new Rect(i, i2, i3, i4);
                                Rect rect2 = new Rect(i5, i6, i7, i8);
                                duxWindowAdaptManager.getClass();
                                DuxWindowAdaptManager.LJIJJLI(activity2, rect, rect2);
                            }
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).addOnLayoutChangeListener(onLayoutChangeListener);
                    foldInitTask.b.put(Integer.valueOf(activity.hashCode()), onLayoutChangeListener);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ini.fol62", "awiconlis", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "FoldInitTask", "cannot add layout change listener");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        if (!C2254331D5g.LIZIZ.LJ().contains(((Activity) aLambdaS551S0200000_26.l0).getClass().getName())) {
            FoldInitTaskV2 foldInitTaskV2 = (FoldInitTaskV2) aLambdaS551S0200000_26.l1;
            Activity activity = (Activity) aLambdaS551S0200000_26.l0;
            foldInitTaskV2.getClass();
            int iHashCode = activity.hashCode();
            if (foldInitTaskV2.b.containsKey(Integer.valueOf(iHashCode))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).removeOnLayoutChangeListener(foldInitTaskV2.b.get(Integer.valueOf(iHashCode)));
                foldInitTaskV2.b.remove(Integer.valueOf(iHashCode));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        if (!C2254331D5g.LIZIZ.LJ().contains(((Activity) aLambdaS551S0200000_26.l0).getClass().getName())) {
            final FoldInitTaskV2 foldInitTaskV2 = (FoldInitTaskV2) aLambdaS551S0200000_26.l1;
            final Activity activity = (Activity) aLambdaS551S0200000_26.l0;
            foldInitTaskV2.getClass();
            try {
                if (!foldInitTaskV2.b.containsKey(Integer.valueOf(activity.hashCode()))) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    final Ref.IntRef intRef2 = new Ref.IntRef();
                    View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0hnG
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            int i9;
                            int i10 = i3 - i;
                            if (i10 > 0 && (i9 = i4 - i2) > 0) {
                                Ref.IntRef intRef3 = intRef;
                                if (intRef3.element == i10 && intRef2.element == i9) {
                                    return;
                                }
                                intRef3.element = i10;
                                intRef2.element = i9;
                                boolean z = DuxConfig.LIZ;
                                DuxConfig.LJ = IFoldCommonServiceDelegate.INSTANCE.getFoldStatus();
                                QmiHandler.removeMessages2(foldInitTaskV2.a, 1);
                                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                                Activity activity2 = activity;
                                Rect rect = new Rect(i, i2, i3, i4);
                                Rect rect2 = new Rect(i5, i6, i7, i8);
                                duxWindowAdaptManager.getClass();
                                DuxWindowAdaptManager.LJIJJLI(activity2, rect, rect2);
                                ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                                final FoldInitTaskV2 foldInitTaskV22 = foldInitTaskV2;
                                iOExecutor.submit(new Runnable() { // from class: X.0hnE
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
                                        int foldStatusV2 = iFoldCommonServiceDelegate.getFoldStatusV2();
                                        if (foldStatusV2 == 1) {
                                            iFoldCommonServiceDelegate.LIZJ();
                                        }
                                        Integer num = foldInitTaskV22.c;
                                        if (num != null && foldStatusV2 != num.intValue()) {
                                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("fold_screen_mode", new JSONObject(), "com.ss.android.ugc.aweme.pad_impl.init.FoldInitTaskV2", "com.ss.android.ugc.aweme.pad_impl.init.FoldInitTaskV2$addWindowConfigListener$layoutChangeListener$1$1", "run", "()V", "0");
                                        }
                                        foldInitTaskV22.c = Integer.valueOf(foldStatusV2);
                                    }
                                });
                            }
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).addOnLayoutChangeListener(onLayoutChangeListener);
                    foldInitTaskV2.b.put(Integer.valueOf(activity.hashCode()), onLayoutChangeListener);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ini.FoldInitTaskV2", "awiconlis", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "FoldInitTask", "cannot add layout change listener");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        FrameLayout frameLayout = new FrameLayout((FragmentActivity) aLambdaS551S0200000_26.l0);
        SearchCommodityCoinTaskBannerResponse searchCommodityCoinTaskBannerResponse = (SearchCommodityCoinTaskBannerResponse) aLambdaS551S0200000_26.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        final C1185950grG c1185950grGLJLI = searchCommodityCoinTaskBannerResponse.LJLI();
        final Context context = frameLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinearLayout linearLayout = new LinearLayout(c1185950grGLJLI, context) { // from class: X.0grF
            public final C1185950grG a;
            public final String b;

            public final C1185950grG getData() {
                return this.a;
            }

            public static int LIZJ(String str) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
                if (str != null) {
                    try {
                        if (str.length() != 0) {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mar.com252", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("CommodityBrowseGoldCoinLinearLayout", e.toString());
                    }
                }
                return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mar.com252", "com_ss_android_ugc_aweme_discover_commodity_marketing_CommodityBrowseGoldCoin_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.LinearLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                int mode = View.MeasureSpec.getMode(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                measureChildren(i, i2);
                int childCount = getChildCount();
                int measuredHeight = 0;
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                    int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    measuredHeight += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    iMax = Math.max(iMax, measuredWidth);
                }
                if (mode2 == Integer.MIN_VALUE) {
                    if (mode == Integer.MIN_VALUE) {
                        setMeasuredDimension(iMax, measuredHeight);
                        return;
                    }
                } else if (mode2 != Integer.MIN_VALUE) {
                    if (mode != Integer.MIN_VALUE) {
                        return;
                    }
                    setMeasuredDimension(iMax, size2);
                    return;
                }
                setMeasuredDimension(size, measuredHeight);
            }

            public final DmtTextView LIZIZ(C1185960grH c1185960grH, Integer num) {
                float fIntValue;
                String strLIZ;
                String string;
                Typeface typefaceDefaultFromStyle;
                int i;
                Integer numLIZJ;
                DmtTextView dmtTextView = new DmtTextView(getContext());
                if (c1185960grH != null && (numLIZJ = c1185960grH.LIZJ()) != null) {
                    fIntValue = numLIZJ.intValue();
                } else {
                    fIntValue = 13.0f;
                }
                dmtTextView.setTextSize(fIntValue);
                List<Integer> listLIZLLL = null;
                if (c1185960grH != null) {
                    strLIZ = c1185960grH.LIZ();
                } else {
                    strLIZ = null;
                }
                dmtTextView.setTextColor(LIZJ(strLIZ));
                if (c1185960grH == null || (string = c1185960grH.LJ()) == null) {
                    if (num != null) {
                        string = num.toString();
                    } else {
                        string = null;
                    }
                }
                dmtTextView.setText(string);
                dmtTextView.setMaxLines(1);
                dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                if (c1185960grH != null && Intrinsics.areEqual(c1185960grH.LJFF(), Boolean.TRUE)) {
                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                } else {
                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
                }
                dmtTextView.setTypeface(typefaceDefaultFromStyle);
                dmtTextView.setGravity(17);
                if (c1185960grH != null) {
                    listLIZLLL = c1185960grH.LIZLLL();
                }
                if (Intrinsics.areEqual(this.b, "banner")) {
                    i = -2;
                } else {
                    i = -1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, LIZ(i, -2, listLIZLLL));
                return dmtTextView;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.widget.ImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView] */
            /* JADX WARN: Type inference failed for: r9v0, types: [X.0grF, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
            {
                String strLIZJ;
                Integer numLJ;
                String strLIZ;
                List<C1175720gal> listLIZIZ;
                C1185960grH c1185960grH;
                Integer numLJ2;
                Map<String, C1185960grH> mapLJFF;
                C1185950grG c1185950grG;
                Map<String, C1185970grI> mapLIZLLL;
                C1185970grI c1185970grI;
                int iIntValue;
                int iIntValue2;
                DmtTextView dmtTextView;
                C1185960grH c1185960grH2;
                Map<String, C1185960grH> mapLJFF2;
                String strLIZ2;
                super(context, null);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = c1185950grGLJLI;
                this.b = "banner";
                if (c1185950grGLJLI != null) {
                    strLIZJ = c1185950grGLJLI.LIZJ();
                } else {
                    strLIZJ = null;
                }
                setOrientation(!Intrinsics.areEqual(strLIZJ, "horizontal") ? 1 : 0);
                setGravity(17);
                if (c1185950grGLJLI != null) {
                    numLJ = c1185950grGLJLI.LJ();
                } else {
                    numLJ = null;
                }
                if (numLJ == null) {
                    this.b = "toast";
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(12.0f);
                    if (c1185950grGLJLI != null) {
                        strLIZ2 = c1185950grGLJLI.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    gradientDrawable.setColor(LIZJ(strLIZ2));
                    setBackground(gradientDrawable);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams((int) C938603ev.LIZ(123), (int) C938603ev.LIZ(119)));
                    setPaddingRelative((int) C938603ev.LIZ(16), 0, (int) C938603ev.LIZ(16), 0);
                } else {
                    this.b = "banner";
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    if (c1185950grGLJLI != null) {
                        strLIZ = c1185950grGLJLI.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    gradientDrawable2.setColor(LIZJ(strLIZ));
                    setBackground(gradientDrawable2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
                }
                if (c1185950grGLJLI != null && (listLIZIZ = c1185950grGLJLI.LIZIZ()) != null) {
                    for (C1175720gal c1175720gal : listLIZIZ) {
                        String strLIZIZ = c1175720gal.LIZIZ();
                        if (strLIZIZ != null) {
                            int iHashCode = strLIZIZ.hashCode();
                            if (iHashCode != 3556653) {
                                if (iHashCode != 100313435) {
                                    if (iHashCode == 1352226353 && strLIZIZ.equals("countdown")) {
                                        C1185950grG c1185950grG2 = this.a;
                                        if (c1185950grG2 != null && (mapLJFF = c1185950grG2.LJFF()) != null) {
                                            c1185960grH = mapLJFF.get(c1175720gal.LIZ());
                                        } else {
                                            c1185960grH = null;
                                        }
                                        C1185950grG c1185950grG3 = this.a;
                                        if (c1185950grG3 != null) {
                                            numLJ2 = c1185950grG3.LJ();
                                        } else {
                                            numLJ2 = null;
                                        }
                                        DmtTextView dmtTextViewLIZIZ = LIZIZ(c1185960grH, numLJ2);
                                        dmtTextViewLIZIZ.setTag(c1175720gal.LIZIZ());
                                        dmtTextView = dmtTextViewLIZIZ;
                                        addView(dmtTextView);
                                    }
                                } else if (strLIZIZ.equals("image") && (c1185950grG = this.a) != null && (mapLIZLLL = c1185950grG.LIZLLL()) != null && (c1185970grI = mapLIZLLL.get(c1175720gal.LIZ())) != null && c1185970grI.LIZIZ() != null) {
                                    ?? smartImageView = new SmartImageView(getContext());
                                    smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                                    setGravity(17);
                                    List<Integer> listLIZJ = c1185970grI.LIZJ();
                                    Integer numLIZLLL = c1185970grI.LIZLLL();
                                    if (numLIZLLL != null) {
                                        iIntValue = numLIZLLL.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    int iLJ = ExtKt.LJ(iIntValue);
                                    Integer numLIZ = c1185970grI.LIZ();
                                    if (numLIZ != null) {
                                        iIntValue2 = numLIZ.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, LIZ(iLJ, ExtKt.LJ(iIntValue2), listLIZJ));
                                    smartImageView.setImageURI(c1185970grI.LIZIZ());
                                    smartImageView.setTag(c1175720gal.LIZ());
                                    dmtTextView = smartImageView;
                                    addView(dmtTextView);
                                }
                            } else if (strLIZIZ.equals("text")) {
                                C1185950grG c1185950grG4 = this.a;
                                if (c1185950grG4 != null && (mapLJFF2 = c1185950grG4.LJFF()) != null) {
                                    c1185960grH2 = mapLJFF2.get(c1175720gal.LIZ());
                                } else {
                                    c1185960grH2 = null;
                                }
                                DmtTextView dmtTextViewLIZIZ2 = LIZIZ(c1185960grH2, null);
                                dmtTextViewLIZIZ2.setTag(c1175720gal.LIZ());
                                dmtTextView = dmtTextViewLIZIZ2;
                                addView(dmtTextView);
                            }
                        }
                    }
                }
                invalidate();
            }

            public final LinearLayout.LayoutParams LIZ(int i, int i2, List list) {
                int iLIZ;
                int iLIZ2;
                if (list != null) {
                    iLIZ = (int) C938603ev.LIZ(((Number) list.get(0)).intValue());
                } else {
                    iLIZ = 0;
                }
                int i3 = 1;
                if (list != null) {
                    iLIZ2 = (int) C938603ev.LIZ(((Number) list.get(1)).intValue());
                } else {
                    iLIZ2 = 0;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
                if (getOrientation() == 0) {
                    layoutParams.setMargins(iLIZ, 0, iLIZ2, 0);
                } else {
                    layoutParams.setMargins(0, iLIZ, 0, iLIZ2);
                }
                if (!Intrinsics.areEqual(this.b, "toast")) {
                    i3 = 16;
                }
                layoutParams.gravity = i3;
                return layoutParams;
            }
        };
        linearLayout.setId(R.id.g2x);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl$showToast$1.invoke()");
        frameLayout.addView(linearLayout);
        Toast toast = new Toast((FragmentActivity) aLambdaS551S0200000_26.l0);
        toast.setGravity(17, 0, 0);
        toast.setDuration(0);
        toast.setView(frameLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        InterfaceC1186810gse interfaceC1186810gse;
        FilterViewModel filterViewModel = ((BaseFilterSubBoardView) aLambdaS551S0200000_26.l1).b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            interfaceC1186810gse.setScrollable(false);
        }
        ((BaseFilterSubBoardView) aLambdaS551S0200000_26.l1).LJJJJIZL();
        BaseFilterSubBoardView baseFilterSubBoardView = (BaseFilterSubBoardView) aLambdaS551S0200000_26.l1;
        FilterViewModel filterViewModel2 = baseFilterSubBoardView.b;
        if (filterViewModel2 != null) {
            View viewLJJJ = baseFilterSubBoardView.LJJJ();
            float fLJJJI = ((BaseFilterSubBoardView) aLambdaS551S0200000_26.l1).LJJJI();
            BaseFilterSubBoardView baseFilterSubBoardView2 = (BaseFilterSubBoardView) aLambdaS551S0200000_26.l1;
            filterViewModel2.cl1(viewLJJJ, fLJJJI, new ACListenerS39S0200000_26(baseFilterSubBoardView2, (View) aLambdaS551S0200000_26.l0, 24), new ALambdaS857S0100000_26(baseFilterSubBoardView2, 887));
        }
        ((BaseFilterSubBoardView) aLambdaS551S0200000_26.l1).LJJIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        FilterViewModel filterViewModel = ((FilterBoardView) aLambdaS551S0200000_26.l1).b;
        if (filterViewModel == null || !filterViewModel.C) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.fromPhotoSearch(((View) aLambdaS551S0200000_26.l0).getContext())) {
                return new C10838045p((int) UIUtils.dip2Px(((View) aLambdaS551S0200000_26.l0).getContext(), ((FilterBoardView) aLambdaS551S0200000_26.l1).D));
            }
        }
        return new C10838045p((int) UIUtils.dip2Px(((View) aLambdaS551S0200000_26.l0).getContext(), ((FilterBoardView) aLambdaS551S0200000_26.l1).C));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        LiveData liveData;
        com.bytedance.ies.sdk.widgets.NextLiveData<Boolean> nextLiveDataYk1;
        SearchKeyboardViewModel searchKeyboardViewModelRW = ((SearchResultFragment) aLambdaS551S0200000_26.l1).RW();
        if (searchKeyboardViewModelRW != null && (nextLiveDataYk1 = searchKeyboardViewModelRW.Yk1()) != null) {
            nextLiveDataYk1.observe((FragmentActivity) aLambdaS551S0200000_26.l0, new C288890BDw(new ALambdaS910S0100000_26((SearchResultFragment) aLambdaS551S0200000_26.l1, 78)));
        }
        SearchKeyboardViewModel searchKeyboardViewModelRW2 = ((SearchResultFragment) aLambdaS551S0200000_26.l1).RW();
        if (searchKeyboardViewModelRW2 != null && (liveData = (LiveData) searchKeyboardViewModelRW2.g.getValue()) != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS551S0200000_26.l0;
            liveData.observe(fragmentActivity, new C288890BDw(new ALambdaS499S0200000_26((SearchResultFragment) aLambdaS551S0200000_26.l1, fragmentActivity, 17)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        View panelContainer;
        if (((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).getEnableFollow() && ((DetailPagePanelLayout.DetailPagePanelState) aLambdaS551S0200000_26.l0) == DetailPagePanelLayout.DetailPagePanelState.STATE_HOLD && (panelContainer = ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).getPanelContainer()) != null) {
            C1227400hw7 c1227400hw7 = ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).q;
            int left = panelContainer.getLeft();
            int height = ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).getHeight() - ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).getPanelExpandHeight();
            int left2 = panelContainer.getLeft();
            int collapsedOffset = (int) ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).getCollapsedOffset();
            if (c1227400hw7.LJIJ) {
                c1227400hw7.LJIILL.fling(c1227400hw7.LJIIZILJ.getLeft(), c1227400hw7.LJIIZILJ.getTop(), (int) (c1227400hw7.LJIIJJI.getXVelocity(c1227400hw7.LIZJ) * c1227400hw7.LJIL), (int) (c1227400hw7.LJIIJJI.getYVelocity(c1227400hw7.LIZJ) * c1227400hw7.LJIL), left, left2, height, collapsedOffset);
                c1227400hw7.LJIILL(2);
                ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).invalidate();
                ((DetailPagePanelLayout) aLambdaS551S0200000_26.l1).o = true;
            } else {
                throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        InterfaceC887880Ylb interfaceC887880Ylb;
        C898510Z6o c898510Z6oH;
        SearchBackgroundConfig searchBackgroundConfigLIZ;
        C874120YAt c874120YAt;
        Object next;
        int i = C1185240gq7.l;
        ViewGroup parent = (ViewGroup) aLambdaS551S0200000_26.l1;
        CachalotContext cachalotContext = (CachalotContext) aLambdaS551S0200000_26.l0;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        IHotSpotFeedService.Companion.getClass();
        IHotSpotFeedService iHotSpotFeedService = C1331610keC.LIZIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC1193530h3U hotSpotTabLayout = iHotSpotFeedService.getHotSpotTabLayout(context);
        C0ZHL c0zhl = (C0ZHL) cachalotContext.LIZLLL(C0ZHL.class);
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = null;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next == null || (next instanceof InterfaceC887880Ylb)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887880Ylb)) {
                next = null;
            }
            interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        } else {
            interfaceC887880Ylb = null;
        }
        if ((interfaceC887880Ylb instanceof InterfaceC887880Ylb) && interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (searchBackgroundConfigLIZ = C898070Z4w.LIZ(c898510Z6oH)) != null) {
            searchHeaderBackgroundConfig = searchBackgroundConfigLIZ.getSearchHeaderBackgroundConfig();
        }
        C0BTC c0btcLIZ = hotSpotTabLayout.LIZ(C1177640gdr.LIZ(searchHeaderBackgroundConfig, parent.getContext()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0btcLIZ, new ViewGroup.MarginLayoutParams(-1, -2));
        return new C1185240gq7(c0btcLIZ, cachalotContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        C800180VKj c800180VKj;
        SearchAsyncInflater searchAsyncInflater;
        try {
            if (!((SearchAsyncInflater) aLambdaS551S0200000_26.l1).a.isFinishing()) {
                try {
                    C673850QOm c673850QOm = (C673850QOm) aLambdaS551S0200000_26.l0;
                    SearchAsyncInflater searchAsyncInflater2 = (SearchAsyncInflater) aLambdaS551S0200000_26.l1;
                    Iterator it = ((ArrayList) c673850QOm.LIZ).iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Object first = pair.getFirst();
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        int iIntValue2 = ((Number) first).intValue();
                        LinkedList<View> linkedList = searchAsyncInflater2.b.get(Integer.valueOf(iIntValue2));
                        if (linkedList == null) {
                            linkedList = new LinkedList<>();
                            searchAsyncInflater2.b.put(Integer.valueOf(iIntValue2), linkedList);
                        }
                        for (int i = 0; i < iIntValue; i++) {
                            searchAsyncInflater2.LJIIJ(iIntValue2, linkedList);
                        }
                    }
                    TransmitHandler transmitHandler = C1179530ggu.LIZ;
                    c800180VKj = C1179530ggu.LIZIZ;
                    searchAsyncInflater = (SearchAsyncInflater) aLambdaS551S0200000_26.l1;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.SearchAsyncInflater$asyncInflate$run$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    TransmitHandler transmitHandler2 = C1179530ggu.LIZ;
                    c800180VKj = C1179530ggu.LIZIZ;
                    searchAsyncInflater = (SearchAsyncInflater) aLambdaS551S0200000_26.l1;
                }
                c800180VKj.LIZ(searchAsyncInflater.a);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            TransmitHandler transmitHandler3 = C1179530ggu.LIZ;
            C1179530ggu.LIZIZ.LIZ(((SearchAsyncInflater) aLambdaS551S0200000_26.l1).a);
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS551S0200000_26 aLambdaS551S0200000_26) throws JSONException {
        Context context;
        FragmentActivity fragmentActivity;
        String shotFilePath;
        String searchEnterFrom;
        String searchEntrance;
        String searchEntrance2;
        String clientParams;
        View view = ((ShareViewHolder) aLambdaS551S0200000_26.l1).itemView;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                ShareViewHolder shareViewHolder = (ShareViewHolder) aLambdaS551S0200000_26.l1;
                PhotoEnterModel photoEnterModel = shareViewHolder.d;
                if (photoEnterModel != null) {
                    searchEnterFrom = photoEnterModel.getSearchEnterFrom();
                } else {
                    searchEnterFrom = null;
                }
                jSONObject.put("enter_from", searchEnterFrom);
                PhotoEnterModel photoEnterModel2 = shareViewHolder.d;
                if (photoEnterModel2 != null) {
                    searchEntrance = photoEnterModel2.getSearchEntrance();
                } else {
                    searchEntrance = null;
                }
                jSONObject.put("search_entrance", searchEntrance);
                PhotoEnterModel photoEnterModel3 = shareViewHolder.d;
                if (photoEnterModel3 != null) {
                    searchEntrance2 = photoEnterModel3.getSearchEntrance();
                } else {
                    searchEntrance2 = null;
                }
                jSONObject.put("enter_method", searchEntrance2);
                PhotoEnterModel photoEnterModel4 = shareViewHolder.d;
                if (photoEnterModel4 != null) {
                    clientParams = photoEnterModel4.getClientParams();
                } else {
                    clientParams = null;
                }
                jSONObject.put("client_params", clientParams);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.sha.hol.ShareViewHolder$jump$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            C1199790hDa c1199790hDa = SharePanelFragmentImpl.Companion;
            PhotoEnterModel photoEnterModel5 = ((ShareViewHolder) aLambdaS551S0200000_26.l1).d;
            if (photoEnterModel5 == null || (shotFilePath = photoEnterModel5.getShotFilePath()) == null) {
                shotFilePath = "";
            }
            c1199790hDa.getClass();
            C1199790hDa.LIZ(fragmentActivity, shotFilePath, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            ShareViewHolder shareViewHolder2 = (ShareViewHolder) aLambdaS551S0200000_26.l1;
            InterfaceC1199710hDS interfaceC1199710hDS = shareViewHolder2.g;
            if (interfaceC1199710hDS != null) {
                interfaceC1199710hDS.onShareItemClick((InterfaceC1199770hDY) aLambdaS551S0200000_26.l0, shareViewHolder2.h, shareViewHolder2.itemView);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS551S0200000_26 aLambdaS551S0200000_26) {
        String strSchema;
        PhotoEnterModel photoEnterModel;
        String shotFilePath;
        PhotoEnterModel photoEnterModel2;
        String productId;
        String shotFilePath2;
        String productId2;
        String productId3;
        String ecomSceneId;
        String enterFrom;
        View view = ((ShareViewHolder) aLambdaS551S0200000_26.l1).itemView;
        Context context = null;
        if (view != null) {
            context = view.getContext();
        }
        if ((context instanceof FragmentActivity) && context != null && (strSchema = ((InterfaceC1199770hDY) aLambdaS551S0200000_26.l0).schema()) != null) {
            InterfaceC1199770hDY interfaceC1199770hDY = (InterfaceC1199770hDY) aLambdaS551S0200000_26.l0;
            ShareViewHolder shareViewHolder = (ShareViewHolder) aLambdaS551S0200000_26.l1;
            if (interfaceC1199770hDY.id() == 3 && (photoEnterModel = shareViewHolder.d) != null && (shotFilePath = photoEnterModel.getShotFilePath()) != null && StringExtKt.isNotNullOrEmpty(shotFilePath) && (photoEnterModel2 = shareViewHolder.d) != null && (productId = photoEnterModel2.getProductId()) != null && StringExtKt.isNotNullOrEmpty(productId)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSchema);
                sb.append("&file_path=");
                PhotoEnterModel photoEnterModel3 = shareViewHolder.d;
                String str = "";
                if (photoEnterModel3 == null || (shotFilePath2 = photoEnterModel3.getShotFilePath()) == null) {
                    shotFilePath2 = "";
                }
                sb.append(Uri.encode(shotFilePath2));
                sb.append("&product_id=");
                PhotoEnterModel photoEnterModel4 = shareViewHolder.d;
                if (photoEnterModel4 == null || (productId2 = photoEnterModel4.getProductId()) == null) {
                    productId2 = "";
                }
                sb.append(productId2);
                sb.append("&group_id=");
                PhotoEnterModel photoEnterModel5 = shareViewHolder.d;
                if (photoEnterModel5 == null || (productId3 = photoEnterModel5.getProductId()) == null) {
                    productId3 = "";
                }
                sb.append(productId3);
                sb.append("&enter_from=");
                PhotoEnterModel photoEnterModel6 = shareViewHolder.d;
                if (photoEnterModel6 != null && (enterFrom = photoEnterModel6.getEnterFrom()) != null) {
                    str = enterFrom;
                }
                sb.append(str);
                strSchema = StringBuilderCache.release(sb);
                PhotoEnterModel photoEnterModel7 = shareViewHolder.d;
                if (photoEnterModel7 != null && (ecomSceneId = photoEnterModel7.getEcomSceneId()) != null) {
                    try {
                        String strEncode = Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("ecom_scene_id", ecomSceneId)));
                        if (strEncode != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strSchema);
                            sb2.append("&extra=");
                            sb2.append(strEncode);
                            strSchema = StringBuilderCache.release(sb2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.sha.hol.sha178", "gex", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            SmartRouter.buildRoute(context, strSchema).open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS551S0200000_26 aLambdaS551S0200000_26) throws Throwable {
        Boolean value;
        boolean zBooleanValue;
        C1167760gNv c1167760gNv = (C1167760gNv) aLambdaS551S0200000_26.l1;
        View anchor = (View) aLambdaS551S0200000_26.l0;
        Intrinsics.checkNotNull(anchor);
        c1167760gNv.getClass();
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1167760gNv.LIZ), R.layout.__res_0x7f0d318b, null, false);
        DuxPopover.Builder builder = new DuxPopover.Builder(c1167760gNv.LIZ);
        builder.setUseDefaultView(false);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1167760gNv.LIZ, R.color.__res_0x7f06012a));
        builder.LJJIIJZLJL = true;
        builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder.LJJIIJ = true;
        builder.LIZ(80);
        builder.setYOffset(UnitExtKt.LIZIZ(16));
        builder.setArrowOffset(UnitExtKt.LIZIZ(30) - (DuxPopoverLayout.C / 2));
        builder.setXOffset((-UnitExtKt.LIZIZ(30)) / 2);
        DuxPopover duxPopoverBuild = builder.build();
        if (c1167760gNv.LJIIJJI == 0) {
            value = c1167760gNv.LIZIZ().al1().getValue();
        } else {
            value = c1167760gNv.LIZIZ().bl1().getValue();
        }
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UnitExtKt.LIZIZ(4));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1167760gNv.LIZ, R.color.__res_0x7f06001d));
        ALambdaS104S0400000_26 aLambdaS104S0400000_26 = new ALambdaS104S0400000_26(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1167760gNv, gradientDrawable, duxPopoverBuild, 7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w1p);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04jp
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1223804jp.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1223804jp viewOnClickListenerC1223804jp, View view) {
                        String simpleName;
                        viewOnClickListenerC1223804jp.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1223804jp.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sea1.AISearchBarComponent$showBarAiSwitchPopover$1$1", "com_ss_android_ugc_aweme_search_searchbar_AISearchBarComponent$showBarAiSwitchPopover$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.w1s);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f082b95);
                    imageView.setVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(aLambdaS104S0400000_26, (Function1<? super View, Unit>) 3698));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.w1t);
            String aiIconStr = SearchInputBarAiConfig.LIZ().getAiIconStr();
            if (aiIconStr == null) {
                aiIconStr = "问问AI";
            }
            textView.setText(aiIconStr);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.w1q);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            C1167770gNw.LIZIZ(false, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w1r);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            if (zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(aLambdaS104S0400000_26, (Function1<? super View, Unit>) 3699));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: X.04jq
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1223904jq.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1223904jq viewOnClickListenerC1223904jq, View view) {
                        String simpleName;
                        viewOnClickListenerC1223904jq.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1223904jq.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sea1.AISearchBarComponent$showBarAiSwitchPopover$2$2", "com_ss_android_ugc_aweme_search_searchbar_AISearchBarComponent$showBarAiSwitchPopover$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.w1s);
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f082b95);
                    imageView2.setVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(gradientDrawable);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.w1t)).setText("普通模式");
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.w1q)).setImageDrawable(C1166390gLi.LIZIZ(R.drawable.__res_0x7f082d8c, 0, c1167760gNv.LIZ));
        }
        duxPopoverBuild.show(anchor, 80, false);
        c1167760gNv.LJJIJIIJIL = new WeakReference<>(duxPopoverBuild);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS551S0200000_26(InterfaceC1208750hS2 interfaceC1208750hS2, InterfaceC1208750hS2<Object, Object> interfaceC1208750hS22, BaseAiComponentModule<Object, Object> baseAiComponentModule) {
        super(0);
        this.$t = baseAiComponentModule;
        this.l0 = interfaceC1208750hS2;
        this.l1 = interfaceC1208750hS22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Context context, C1227930hwy c1227930hwy, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1227930hwy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(SearchLongBarViewModel searchLongBarViewModel, SearchLongBarComponent searchLongBarComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchLongBarViewModel;
        this.l1 = searchLongBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(C1201590hGU c1201590hGU, CommunicationPresenter communicationPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1201590hGU;
        this.l1 = communicationPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Activity activity, FoldInitTask foldInitTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = foldInitTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(C0ZHL c0zhl, AiChatConversationModule aiChatConversationModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0zhl;
        this.l1 = aiChatConversationModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(Context context, DetailPagePanelLayout detailPagePanelLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = detailPagePanelLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS551S0200000_26(View view, SearchSugCoinTipViewHolder searchSugCoinTipViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = searchSugCoinTipViewHolder;
    }
}
