package kotlin.jvm.internal;

import X.C1165780gKj;
import X.C1166740gMH;
import X.C1186000grL;
import X.C1189690gxI;
import X.C1189750gxO;
import X.C1197360h9f;
import X.C1198550hBa;
import X.C1200360hEV;
import X.C1200500hEj;
import X.C1201500hGL;
import X.C1201590hGU;
import X.C1202560hI3;
import X.C1202650hIC;
import X.C1202710hII;
import X.C1203040hIp;
import X.C1203130hIy;
import X.C1203200hJ5;
import X.C1203220hJ7;
import X.C1205080hM7;
import X.C1205200hMJ;
import X.C1206320hO7;
import X.C1206360hOB;
import X.C1207210hPY;
import X.C1207240hPb;
import X.C1207510hQ2;
import X.C1208070hQw;
import X.C1208080hQx;
import X.C1208210hRA;
import X.C1208530hRg;
import X.C1208640hRr;
import X.C1209480hTD;
import X.C1209780hTh;
import X.C1209820hTl;
import X.C1209830hTm;
import X.C1219100hij;
import X.C1223940hqX;
import X.C1231620i2v;
import X.C1231630i2w;
import X.C1231950i3S;
import X.C1263704qG;
import X.C135L;
import X.C468420IIj;
import X.C490510J5i;
import X.C677230Qac;
import X.C681250Qh6;
import X.C896600Yzf;
import X.C897670Z3i;
import X.C972450bIu;
import X.InterfaceC1201340hG5;
import X.InterfaceC1202820hIT;
import X.InterfaceC1203140hIz;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1203780hK1;
import X.InterfaceC1205250hMO;
import X.InterfaceC1206070hNi;
import X.InterfaceC1207480hPz;
import X.InterfaceC1208200hR9;
import X.InterfaceC1209750hTe;
import X.InterfaceC1209840hTn;
import X.InterfaceC1214670hba;
import X.InterfaceC1681770tky;
import Y.ACListenerS19S0200000_6;
import Y.ACallableS31S0201000_26;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.style.BackgroundColorSpan;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.app.ActivityCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.host.search.Word;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailAnimConfig4Drag2Exit;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityFragment;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTabManager;
import com.ss.android.ugc.aweme.discover.interest.viewholder.SearchInterestFilterViewHolder;
import com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.SearchBackgroundScrollViewModel;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.interest.tab.CommonInterestTab;
import com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension;
import com.ss.android.ugc.aweme.interest.tab.detail.DetailTitleUiExtension;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiFoldExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.basecore.component.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.creationassistant.CreationAssistantPanel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel.CopilotPanelPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.creationassistant.AiInputCreationAssistantPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiDownloadHelper;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareQrChannelPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiWebShareQrCodeParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceRecordingPresenter;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.mob.SearchSwipeBackMobEvent;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.aweme.search.module.stream.AiStreamExternalState;
import com.ss.android.ugc.aweme.search.swipeback.DragScene;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHelper;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.swipe.DragSwipeType;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.a3;
import defpackage.d2;
import defpackage.e2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes20.dex */
public class ALambdaS963S0100000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(C1189690gxI c1189690gxI, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1189690gxI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(C1189750gxO c1189750gxO, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1189750gxO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(C1205200hMJ c1205200hMJ, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1205200hMJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS963S0100000_26(C1207240hPb c1207240hPb, C1207240hPb<C1207210hPY> c1207240hPb2) {
        super(2);
        this.$t = c1207240hPb2;
        this.l0 = c1207240hPb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(SearchResultCommodityFragment searchResultCommodityFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchResultCommodityFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(HotSpotDynamicTabManager hotSpotDynamicTabManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = hotSpotDynamicTabManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(SearchInterestFilterViewHolder searchInterestFilterViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchInterestFilterViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(SearchResultFragment searchResultFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchResultFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(InteractivePlayableVideoViewHolder interactivePlayableVideoViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactivePlayableVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(PropertyManager propertyManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = propertyManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(CommonInterestTab commonInterestTab, int i) {
        super(2);
        this.$t = i;
        this.l0 = commonInterestTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(SearchAiBottomAgent searchAiBottomAgent, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchAiBottomAgent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(CreationAssistantPanel creationAssistantPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = creationAssistantPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(CopilotPanelPresenter copilotPanelPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = copilotPanelPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(AiInputCreationAssistantPresenter aiInputCreationAssistantPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = aiInputCreationAssistantPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(SearchAiDownloadHelper searchAiDownloadHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchAiDownloadHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchAiShareQrChannelPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(QueryClickAndLongPressPresenter queryClickAndLongPressPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = queryClickAndLongPressPresenter;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(ScanCommodityFragment scanCommodityFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = scanCommodityFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(AiInputVoiceRecordingPresenter aiInputVoiceRecordingPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = aiInputVoiceRecordingPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(C1223940hqX c1223940hqX, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1223940hqX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(SearchResultActivity searchResultActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchResultActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS963S0100000_26(AiTextMarkdownControlPresenter aiTextMarkdownControlPresenter, AiTextMarkdownControlPresenter<S> aiTextMarkdownControlPresenter2) {
        super(2);
        this.$t = aiTextMarkdownControlPresenter2;
        this.l0 = aiTextMarkdownControlPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(InterfaceC1214670hba interfaceC1214670hba, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1214670hba;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(VisualSearchImageGuideHelper visualSearchImageGuideHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = visualSearchImageGuideHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS963S0100000_26(InterfaceC1201340hG5 interfaceC1201340hG5, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1201340hG5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC1214670hba interfaceC1214670hba = (InterfaceC1214670hba) aLambdaS963S0100000_26.l0;
        if (interfaceC1214670hba != null) {
            interfaceC1214670hba.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String text = (String) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC1203140hIz interfaceC1203140hIz = ((CopilotPanelPresenter) aLambdaS963S0100000_26.l0).n;
        if (interfaceC1203140hIz != null) {
            interfaceC1203140hIz.LLILII(text);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        C1209480hTD tag = (C1209480hTD) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Task.callInBackground(new ACallableS31S0201000_26(iIntValue, tag, (AiTextMarkdownControlPresenter) aLambdaS963S0100000_26.l0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        List list = (List) obj2;
        if (((Boolean) obj).booleanValue() && list != null) {
            ((C1223940hqX) aLambdaS963S0100000_26.l0).b.postValue(new C681250Qh6(list));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC1201340hG5 interfaceC1201340hG5 = (InterfaceC1201340hG5) aLambdaS963S0100000_26.l0;
        if (interfaceC1201340hG5 != null) {
            interfaceC1201340hG5.LIZJ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String id;
        String word;
        List sugWords = (List) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(sugWords, "sugWords");
        Word word2 = (Word) CollectionsKt___CollectionsKt.getOrNull(sugWords, 0);
        C1189750gxO c1189750gxO = (C1189750gxO) aLambdaS963S0100000_26.l0;
        if (word2 != null) {
            id = word2.getId();
        } else {
            id = null;
        }
        c1189750gxO.LIZLLL = id;
        if (word2 != null && (word = word2.getWord()) != null) {
            C1189750gxO c1189750gxO2 = (C1189750gxO) aLambdaS963S0100000_26.l0;
            c1189750gxO2.LIZJ = word;
            DuxTextView duxTextView = c1189750gxO2.LIZIZ;
            if (duxTextView != null) {
                duxTextView.setText(word);
            }
        }
        ((C1189750gxO) aLambdaS963S0100000_26.l0).LJ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        FragmentActivity context = (FragmentActivity) obj;
        SearchIntermediateViewModel viewModel = (SearchIntermediateViewModel) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.yl1().observe(context, (Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).h.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        FragmentActivity context = (FragmentActivity) obj;
        SearchBackgroundScrollViewModel viewModel = (SearchBackgroundScrollViewModel) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ((LiveData) viewModel.a.getValue()).observe(context, (Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).i.getValue());
        ((LiveData) viewModel.b.getValue()).observe(context, (Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).j.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        FragmentActivity context = (FragmentActivity) obj;
        PopWindowViewModel viewModel = (PopWindowViewModel) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.Yk1().observe(context, (Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).g.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        FragmentActivity context = (FragmentActivity) obj;
        SearchTabStatusViewModel viewModel = (SearchTabStatusViewModel) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ((LiveData) viewModel.e.getValue()).observe(context, (Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).o.getValue());
        viewModel.Zk1().observe(context, (Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).p.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        SearchIntermediateViewModel viewModel = (SearchIntermediateViewModel) obj2;
        Intrinsics.checkNotNullParameter((FragmentActivity) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.yl1().removeObserver((Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).h.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        SearchBackgroundScrollViewModel viewModel = (SearchBackgroundScrollViewModel) obj2;
        Intrinsics.checkNotNullParameter((FragmentActivity) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ((LiveData) viewModel.a.getValue()).removeObserver((Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).i.getValue());
        ((LiveData) viewModel.b.getValue()).removeObserver((Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).j.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        PopWindowViewModel viewModel = (PopWindowViewModel) obj2;
        Intrinsics.checkNotNullParameter((FragmentActivity) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.Yk1().removeObserver((Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).g.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        SearchTabStatusViewModel viewModel = (SearchTabStatusViewModel) obj2;
        Intrinsics.checkNotNullParameter((FragmentActivity) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ((LiveData) viewModel.e.getValue()).removeObserver((Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).o.getValue());
        viewModel.Zk1().removeObserver((Observer) ((PropertyManager) aLambdaS963S0100000_26.l0).p.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String strV;
        IMarkdownTextView markdownTextView = (IMarkdownTextView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(markdownTextView, "markdownTextView");
        if (zBooleanValue && (strV = ((AiTextMarkdownControlPresenter) aLambdaS963S0100000_26.l0).V()) != null) {
            CoroutineScope coroutineScope = C468420IIj.LIZIZ;
            CharSequence text = markdownTextView.asTextView().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            C468420IIj.LIZIZ(markdownTextView.asTextView(), text, strV);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String path = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(path, "path");
        return Boolean.valueOf(((VisualSearchImageGuideHelper) aLambdaS963S0100000_26.l0).LIZ(new C1166740gMH(path, jLongValue, (Integer) null, 12)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String word;
        List sugWords = (List) obj;
        SuggestWordResponse suggestWordResponse = (SuggestWordResponse) obj2;
        Intrinsics.checkNotNullParameter(sugWords, "sugWords");
        com.ss.android.ugc.aweme.discover.model.suggest.Word word2 = (com.ss.android.ugc.aweme.discover.model.suggest.Word) CollectionsKt___CollectionsKt.getOrNull(sugWords, 0);
        if (word2 != null && (word = word2.getWord()) != null) {
            C1189690gxI c1189690gxI = (C1189690gxI) aLambdaS963S0100000_26.l0;
            c1189690gxI.LIZJ = word;
            DuxTextView duxTextView = c1189690gxI.LIZIZ;
            if (duxTextView != null) {
                duxTextView.setText(word);
            }
        }
        ((C1189690gxI) aLambdaS963S0100000_26.l0).LIZLLL = suggestWordResponse;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        SearchResultFragment searchResultFragment = (SearchResultFragment) aLambdaS963S0100000_26.l0;
        searchResultFragment.CW(searchResultFragment.HV(), C677230Qac.LIZ(), (String) obj2, false, false);
        FragmentActivity activity = ((SearchResultFragment) aLambdaS963S0100000_26.l0).getActivity();
        if (activity != null) {
            ActivityCompat.finishAfterTransition(activity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        DetailFeedParam videoRouteConfig = (DetailFeedParam) obj;
        C2CardContext it = (C2CardContext) obj2;
        Intrinsics.checkNotNullParameter(videoRouteConfig, "$this$videoRouteConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        videoRouteConfig.setEnterFrom(((CommonInterestTab) aLambdaS963S0100000_26.l0).LIZ.LIZJ);
        videoRouteConfig.setEnterMethodValue("enter_next_page");
        HashMap<String, String> extra = videoRouteConfig.extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        extra.put("detail_top_tile", ((CommonInterestTab) aLambdaS963S0100000_26.l0).LIZ.LIZLLL);
        HashMap<String, String> map = videoRouteConfig.logExtra;
        Map<? extends String, ? extends String> mutableMap = MapsKt__MapsKt.toMutableMap(C1231620i2v.LIZ(((CommonInterestTab) aLambdaS963S0100000_26.l0).LIZ));
        mutableMap.put("dual_scene_enter_method", "click_interest_square");
        map.putAll(mutableMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List listEmptyList;
        String aid;
        DetailFeedRouter videoRouteConfig = (DetailFeedRouter) obj;
        C2CardContext cardContext = (C2CardContext) obj2;
        Intrinsics.checkNotNullParameter(videoRouteConfig, "$this$videoRouteConfig");
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        videoRouteConfig.uiExtension(DetailTitleUiExtension.class);
        View view = cardContext.k;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cw__res_0x7f0a1738);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = cardContext.k;
        if (!C2AnimCardReplaceCoverExp.LIZ()) {
            view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        if (view2 != null) {
            Aweme aweme = cardContext.l;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            videoRouteConfig.animConfig(new DetailAnimConfig4Drag2Exit(aid, view2, Boolean.FALSE, false, true, DragSwipeType.ZOOM, 8));
        }
        String str = ((CommonInterestTab) aLambdaS963S0100000_26.l0).LIZ.LIZLLL;
        Aweme aweme2 = cardContext.l;
        if (aweme2 == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(aweme2)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1231630i2w c1231630i2w = ((CommonInterestTab) aLambdaS963S0100000_26.l0).LIZ;
        videoRouteConfig.dataExtension(CommonInterestDetailDataExtension.class, new C1231950i3S(str, aweme2, listEmptyList, c1231630i2w.LIZJ, MapsKt__MapsKt.emptyMap(), c1231630i2w.LJII));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        NextLiveData<a3> nextLiveData;
        Pair<Integer, a3> pairLLLLIL;
        int iIntValue = ((Number) obj).intValue();
        a3 genre = (a3) obj2;
        Intrinsics.checkNotNullParameter(genre, "genre");
        C1263704qG c1263704qG = ((AiInputCreationAssistantPresenter) aLambdaS963S0100000_26.l0).i;
        if (c1263704qG == null || (pairLLLLIL = c1263704qG.LLLLIL()) == null || pairLLLLIL.getFirst().intValue() != iIntValue) {
            AiInputCreationAssistantPresenter aiInputCreationAssistantPresenter = (AiInputCreationAssistantPresenter) aLambdaS963S0100000_26.l0;
            C1203200hJ5 c1203200hJ5 = aiInputCreationAssistantPresenter.j;
            if (c1203200hJ5 != null) {
                c1203200hJ5.LLLLIL(genre.LIZJ());
            }
            List<C1203220hJ7> listLIZJ = genre.LIZJ();
            if (listLIZJ != null) {
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    ((C1203220hJ7) it.next()).LIZLLL = null;
                }
            }
            C1203040hIp c1203040hIpV = aiInputCreationAssistantPresenter.V();
            if (c1203040hIpV != null && (nextLiveData = c1203040hIpV.c) != null) {
                nextLiveData.setValue(genre);
            }
            SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
            searchAiModuleClickEvent.LJJI("button_type", "click_board_genre");
            searchAiModuleClickEvent.LJLJL("help_me_write_panel");
            searchAiModuleClickEvent.LJJI("click_detail", genre.LIZLLL());
            searchAiModuleClickEvent.post();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String string = (String) obj2;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            Activity activity = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZ;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            if (string == null) {
                string = activity.getString(R.string.__res_0x7f117834);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, string, null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String string = (String) obj2;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            Activity activity = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZ;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            if (string == null) {
                string = activity.getString(R.string.__res_0x7f117834);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, string, null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String string = (String) obj2;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).g;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).g;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity activity = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).Z().getActivity();
            if (string == null) {
                string = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).Z().getActivity().getString(R.string.__res_0x7f117834);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, string, null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String string = (String) obj2;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).g;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).g;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity activity = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).Z().getActivity();
            if (string == null) {
                string = ((SearchAiShareQrChannelPresenter) aLambdaS963S0100000_26.l0).Z().getActivity().getString(R.string.__res_0x7f117834);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, string, null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        AiCardClientDataHolder localData;
        C896600Yzf c896600Yzf;
        SearchAiQueryData searchAiQueryDataLIZ;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        QueryClickAndLongPressPresenter queryClickAndLongPressPresenter = (QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0;
        InterfaceC1206070hNi interfaceC1206070hNiV = queryClickAndLongPressPresenter.V();
        AiContainerScene aiContainerScene = null;
        if (interfaceC1206070hNiV != null && (searchAiQueryDataLIZ = interfaceC1206070hNiV.LIZ()) != null) {
            localData = searchAiQueryDataLIZ.getLocalData();
        } else {
            localData = null;
        }
        queryClickAndLongPressPresenter.a0(localData);
        InterfaceC1206070hNi interfaceC1206070hNiV2 = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
        if (interfaceC1206070hNiV2 != null) {
            C1207240hPb c1207240hPb = (C1207240hPb) ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).b;
            if (c1207240hPb != null && (c896600Yzf = c1207240hPb.e) != null) {
                aiContainerScene = c896600Yzf.LIZIZ;
            }
            C1208210hRA.LIZIZ(interfaceC1206070hNiV2, "click_revise", aiContainerScene);
        }
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        C896600Yzf c896600Yzf;
        C1203130hIy c1203130hIyLJJIJLIJ;
        String str;
        SearchAiQueryData searchAiQueryDataLIZ;
        AiCardClientDataHolder localData;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        InterfaceC1206070hNi interfaceC1206070hNiV = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
        AiContainerScene aiContainerScene = null;
        if (interfaceC1206070hNiV != null && (c1203130hIyLJJIJLIJ = interfaceC1206070hNiV.LJJIJLIJ()) != null) {
            InterfaceC1206070hNi interfaceC1206070hNiV2 = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
            if (interfaceC1206070hNiV2 != null && (searchAiQueryDataLIZ = interfaceC1206070hNiV2.LIZ()) != null && (localData = searchAiQueryDataLIZ.getLocalData()) != null) {
                str = localData.c;
            } else {
                str = null;
            }
            c1203130hIyLJJIJLIJ.Yk1(str, true);
        }
        InterfaceC1206070hNi interfaceC1206070hNiV3 = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
        if (interfaceC1206070hNiV3 != null) {
            C1207240hPb c1207240hPb = (C1207240hPb) ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).b;
            if (c1207240hPb != null && (c896600Yzf = c1207240hPb.e) != null) {
                aiContainerScene = c896600Yzf.LIZIZ;
            }
            C1208210hRA.LIZIZ(interfaceC1206070hNiV3, "click_share", aiContainerScene);
        }
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS963S0100000_26 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            X.0hQx r4 = (X.C1208080hQx) r4
            X.0hQw r5 = (X.C1208070hQw) r5
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "popupContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter) r0
            X.0hNi r2 = r0.V()
            if (r2 == 0) goto L2d
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter) r0
            com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r0.b
            X.0hPb r0 = (X.C1207240hPb) r0
            if (r0 == 0) goto L6d
            X.0Yzf r0 = r0.e
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r1 = r0.LIZIZ
        L28:
            java.lang.String r0 = "click_publish"
            X.C1208210hRA.LIZIZ(r2, r0, r1)
        L2d:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter) r0
            X.0hNi r0 = r0.V()
            if (r0 == 0) goto L63
            X.0hR9 r4 = r0.LJII()
            if (r4 == 0) goto L63
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter) r0
            X.0hNi r0 = r0.V()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData r0 = r0.LIZ()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r0.getLocalData()
            if (r0 == 0) goto L6a
            java.lang.String r3 = r0.c
            if (r3 == 0) goto L6a
            com.ss.android.ugc.aweme.search.module.OperationType r2 = com.ss.android.ugc.aweme.search.module.OperationType.PUBLISH
            X.0hQW r1 = new X.0hQW
            java.lang.String r0 = "long_press_query"
            r1.<init>(r0)
            r4.LJIIJ(r3, r2, r1)
        L63:
            android.widget.PopupWindow r0 = r5.LJII
            if (r0 == 0) goto L6a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(r0)
        L6a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6d:
            r1 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS963S0100000_26.invoke$38(kotlin.jvm.internal.ALambdaS963S0100000_26, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        InterfaceC1207480hPz interfaceC1207480hPz;
        String dataId;
        String strLJ;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        C1207240hPb c1207240hPb = (C1207240hPb) aLambdaS963S0100000_26.l0;
        String str = "";
        if (c1207240hPb != null && (interfaceC1207480hPz = c1207240hPb.g) != null) {
            FeedStructModel feedStructModel = c1207240hPb.d;
            if (feedStructModel == null || (dataId = feedStructModel.getDataId()) == null) {
                dataId = "";
            }
            CachedStreamContent cachedStreamContentLJIIZILJ = interfaceC1207480hPz.LJIIZILJ(dataId);
            if (cachedStreamContentLJIIZILJ != null && (strLJ = cachedStreamContentLJIIZILJ.LJ()) != null) {
                str = strLJ;
            }
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(popupContext.LIZLLL.getContext(), "//test/search_ai/markdown");
        smartRouteBuildRoute.withParam("text", str);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        NextLiveData<Boolean> nextLiveData;
        C1202650hIC c1202650hICZ;
        InterfaceC1202820hIT interfaceC1202820hIT;
        NextLiveData<C1201590hGU> nextLiveData2;
        C1200360hEV value;
        MutableLiveData<C1200360hEV> mutableLiveData;
        String str = (String) obj;
        String paralinguistic = (String) obj2;
        Intrinsics.checkNotNullParameter(paralinguistic, "paralinguistic");
        AiInputVoiceRecordingPresenter aiInputVoiceRecordingPresenter = (AiInputVoiceRecordingPresenter) aLambdaS963S0100000_26.l0;
        C1202650hIC c1202650hICZ2 = aiInputVoiceRecordingPresenter.Z();
        if (c1202650hICZ2 != null && (nextLiveData2 = c1202650hICZ2.r) != null) {
            Type type = Type.Voice;
            C1201500hGL c1201500hGLW = aiInputVoiceRecordingPresenter.W();
            if (c1201500hGLW != null && (mutableLiveData = c1201500hGLW.b) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            nextLiveData2.setValue(new C1201590hGU(new C1197360h9f(str, "voice_ai_chat", type, null, null, value, null, null, false, paralinguistic, false, null, 3544), false, false, 14));
        }
        C1201500hGL c1201500hGLW2 = aiInputVoiceRecordingPresenter.W();
        if (c1201500hGLW2 != null && (nextLiveData = c1201500hGLW2.a) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && (c1202650hICZ = aiInputVoiceRecordingPresenter.Z()) != null && (interfaceC1202820hIT = c1202650hICZ.a) != null) {
            interfaceC1202820hIT.LLII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String strYk1;
        FeedModel feedModel = (FeedModel) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((SearchInterestFilterViewHolder) aLambdaS963S0100000_26.l0).h.LIZIZ.setClickable(true);
            ((SearchInterestFilterViewHolder) aLambdaS963S0100000_26.l0).i.LIZIZ.setClickable(true);
            ((SearchInterestFilterViewHolder) aLambdaS963S0100000_26.l0).w2(feedModel);
        } else {
            SearchInterestChannelViewModel searchInterestChannelViewModel = ((SearchInterestFilterViewHolder) aLambdaS963S0100000_26.l0).A;
            if (searchInterestChannelViewModel != null) {
                strYk1 = searchInterestChannelViewModel.Yk1();
            } else {
                strYk1 = null;
            }
            if (!Intrinsics.areEqual(strYk1, "general")) {
                ((SearchInterestFilterViewHolder) aLambdaS963S0100000_26.l0).h.LIZIZ.setClickable(false);
                ((SearchInterestFilterViewHolder) aLambdaS963S0100000_26.l0).i.LIZIZ.setClickable(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ActivityResultCaller activityResultCaller;
        BaseListFragmentPanel baseListFragmentPanel;
        InterfaceC1681770tky interfaceC1681770tky;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        VideoItemParams videoItemParams = ((InteractivePlayableVideoViewHolder) aLambdaS963S0100000_26.l0).getVideoItemParams();
        IBaseListFragmentPanel iBaseListFragmentPanelLl = null;
        if (videoItemParams != null) {
            activityResultCaller = videoItemParams.fragment;
        } else {
            activityResultCaller = null;
        }
        if ((activityResultCaller instanceof InterfaceC1681770tky) && (interfaceC1681770tky = (InterfaceC1681770tky) activityResultCaller) != null) {
            iBaseListFragmentPanelLl = interfaceC1681770tky.Ll();
        }
        if ((iBaseListFragmentPanelLl instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelLl) != null) {
            baseListFragmentPanel.handleDoubleClick(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, iIntValue, iIntValue2, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String strJoinToString$default;
        Set<Map.Entry<String, Float>> setEntrySet;
        Set<Map.Entry<String, Float>> setEntrySet2;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1219100hij c1219100hij = SmartHARService.Companion;
        c1219100hij.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        boolean zEnable = iSmartHARService.enable();
        c1219100hij.getClass();
        Map<String, Float> lastResult = iSmartHARService.getLastResult();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("danmaku getLastResult, enabled=");
        sb.append(zEnable);
        sb.append(", lastResult=");
        String strJoinToString$default2 = null;
        if (lastResult != null && (setEntrySet2 = lastResult.entrySet()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet2, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        StringBuilderCache.release(sb);
        Context context = ((View) aLambdaS963S0100000_26.l0).getContext();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("har result: ");
        if (lastResult != null && (setEntrySet = lastResult.entrySet()) != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, null, null, null, 0, null, null, 63, null);
        }
        sb2.append(strJoinToString$default2);
        DuxToast.showText(context, StringBuilderCache.release(sb2));
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS963S0100000_26 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r0 = r7.booleanValue()
            java.util.List r8 = (java.util.List) r8
            if (r0 == 0) goto L97
            r2 = 0
            r1 = 0
            if (r8 == 0) goto L93
            java.lang.Object r0 = r8.get(r1)
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            if (r0 == 0) goto L93
            java.lang.String r5 = r0.getFileLocalUriPath()
        L1a:
            java.lang.Object r0 = r8.get(r1)
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            if (r0 == 0) goto L2a
            long r0 = r0.getDate()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L2a:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment r0 = (com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment) r0
            X.0gHz r0 = r0.L4
            if (r0 == 0) goto L77
            com.ss.android.ugc.aweme.search.mob.PhotoSearchIconClickMobEvent r4 = new com.ss.android.ugc.aweme.search.mob.PhotoSearchIconClickMobEvent
            r4.<init>()
            r0.LIZ(r4)
            if (r2 == 0) goto L5f
            long r2 = r2.longValue()
            java.lang.String r1 = "latest_photo_time"
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r4.LIZLLL(r1, r0)
            long r6 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r6 = r6 / r0
            long r6 = r6 - r2
            r1 = 180(0xb4, double:8.9E-322)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L90
            java.lang.String r1 = "1"
        L5a:
            java.lang.String r0 = "screen_shot_save_within_3min"
            r4.LIZLLL(r0, r1)
        L5f:
            r3 = 1
            if (r5 == 0) goto L8e
            java.lang.String r0 = "screenshot"
            boolean r0 = kotlin.text.StringsKt.contains(r5, r0, r3)
            if (r0 != r3) goto L8e
            r0 = 1
        L6b:
            java.lang.String r2 = "latest_photo_type"
            if (r0 == 0) goto L7a
            java.lang.String r0 = "screen_shot"
            r4.LIZLLL(r2, r0)
        L74:
            r4.post()
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            java.lang.String r1 = "camera"
            if (r5 == 0) goto L88
            boolean r0 = kotlin.text.StringsKt.contains(r5, r1, r3)
            if (r0 != r3) goto L88
            r4.LIZLLL(r2, r1)
            goto L74
        L88:
            java.lang.String r0 = "other"
            r4.LIZLLL(r2, r0)
            goto L74
        L8e:
            r0 = 0
            goto L6b
        L90:
            java.lang.String r1 = "0"
            goto L5a
        L93:
            r5 = r2
            if (r8 == 0) goto L2a
            goto L1a
        L97:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment r0 = (com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment) r0
            X.0gHz r1 = r0.L4
            if (r1 == 0) goto L77
            com.ss.android.ugc.aweme.search.mob.PhotoSearchIconClickMobEvent r0 = new com.ss.android.ugc.aweme.search.mob.PhotoSearchIconClickMobEvent
            r0.<init>()
            r1.LIZ(r0)
            r0.post()
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS963S0100000_26.invoke$2(kotlin.jvm.internal.ALambdaS963S0100000_26, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String enterFrom;
        String str;
        String aigcModelName;
        UserModelConfig userModelConfig;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        int iIntValue = ((Number) obj).intValue();
        d2 agent = (d2) obj2;
        Intrinsics.checkNotNullParameter(agent, "agent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position:");
        sb.append(iIntValue);
        sb.append(", agent:");
        sb.append(agent);
        C1200500hEj.LIZIZ("SearchAiBottomAgent", StringBuilderCache.release(sb));
        AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
        SearchAiViewModel searchAiViewModelLIZIZ = ((SearchAiBottomAgent) aLambdaS963S0100000_26.l0).LIZIZ();
        Object obj3 = null;
        if (searchAiViewModelLIZIZ != null && (c1202560hI3 = searchAiViewModelLIZIZ.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        aiInputButtonClickEvent.LJJIJIIJI(enterFrom);
        if (((SearchAiBottomAgent) aLambdaS963S0100000_26.l0).LIZIZ() != null) {
            str = "ai_chat";
        } else {
            str = null;
        }
        aiInputButtonClickEvent.LJLJLLL(str);
        aiInputButtonClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c065299", ((SearchAiBottomAgent) aLambdaS963S0100000_26.l0).LIZIZ()));
        String strLIZLLL = agent.LIZLLL();
        e2 e2VarLIZ = agent.LIZ();
        if (e2VarLIZ != null) {
            Integer numLIZ = e2VarLIZ.LIZ();
            int actionType = ActionStrategy.ActionType.DeepSeek.getActionType();
            if (numLIZ != null && numLIZ.intValue() == actionType) {
                SearchAiViewModel searchAiViewModelLIZIZ2 = ((SearchAiBottomAgent) aLambdaS963S0100000_26.l0).LIZIZ();
                if (searchAiViewModelLIZIZ2 != null && (userModelConfig = searchAiViewModelLIZIZ2.l) != null) {
                    aigcModelName = userModelConfig.getAigcModelName();
                } else {
                    aigcModelName = null;
                }
                aiInputButtonClickEvent.LJLJLJ(aigcModelName);
                strLIZLLL = "click_model_on";
            }
        }
        aiInputButtonClickEvent.LJLL(strLIZLLL);
        aiInputButtonClickEvent.post();
        Iterator<T> it = ((SearchAiBottomAgent) aLambdaS963S0100000_26.l0).LJII.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ActionStrategy actionStrategy = (ActionStrategy) next;
            e2 e2VarLIZ2 = agent.LIZ();
            if (e2VarLIZ2 != null) {
                int actionType2 = actionStrategy.getActionType().getActionType();
                Integer numLIZ2 = e2VarLIZ2.LIZ();
                if (numLIZ2 != null && actionType2 == numLIZ2.intValue()) {
                    obj3 = next;
                    break;
                }
            }
        }
        ActionStrategy actionStrategy2 = (ActionStrategy) obj3;
        if (actionStrategy2 != null) {
            actionStrategy2.LIZ(agent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String enterFrom;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        SearchAIInputEditBar searchAIInputEditBar;
        Pair<Integer, a3> pairLLLLIL;
        int iIntValue = ((Number) obj).intValue();
        a3 genre = (a3) obj2;
        Intrinsics.checkNotNullParameter(genre, "genre");
        C1263704qG c1263704qG = ((CreationAssistantPanel) aLambdaS963S0100000_26.l0).c;
        if (c1263704qG == null || (pairLLLLIL = c1263704qG.LLLLIL()) == null || pairLLLLIL.getFirst().intValue() != iIntValue) {
            CreationAssistantPanel creationAssistantPanel = (CreationAssistantPanel) aLambdaS963S0100000_26.l0;
            C1203200hJ5 c1203200hJ5 = creationAssistantPanel.d;
            if (c1203200hJ5 != null) {
                c1203200hJ5.LLLLIL(genre.LIZJ());
            }
            List<C1203220hJ7> listLIZJ = genre.LIZJ();
            String str = null;
            if (listLIZJ != null) {
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    ((C1203220hJ7) it.next()).LIZLLL = null;
                }
            }
            SearchAiViewModel viewModel = creationAssistantPanel.getViewModel();
            if (viewModel != null) {
                viewModel.Q = genre;
            }
            SearchAiViewModel viewModel2 = creationAssistantPanel.getViewModel();
            if (viewModel2 != null && (searchAIInputEditBar = viewModel2.E) != null) {
                searchAIInputEditBar.LJJII();
            }
            SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
            searchAiModuleClickEvent.LJJI("button_type", "click_board_genre");
            SearchAiViewModel viewModel3 = creationAssistantPanel.getViewModel();
            if (viewModel3 != null && (c1202560hI3 = viewModel3.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiModuleClickEvent.LJJIJIIJI(enterFrom);
            searchAiModuleClickEvent.LJLJL("help_me_write_panel");
            if (creationAssistantPanel.getViewModel() != null) {
                str = "ai_chat";
            }
            searchAiModuleClickEvent.LJLJLJ(str);
            searchAiModuleClickEvent.LJJI("click_detail", genre.LIZLLL());
            searchAiModuleClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c403345", creationAssistantPanel.getViewModel()));
            searchAiModuleClickEvent.post();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else if (bitmap == null) {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            Activity activity = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZ;
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f117834), null, null, 0, false, null, false, 252, null);
        } else {
            Bundle extras = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZJ.getExtras();
            ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            extras.putByteArray("bitmap_key", byteArray);
            QrCodeSharePlatformAction qrCodeSharePlatformAction = new QrCodeSharePlatformAction(66, ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZJ, null, new SearchAiWebShareQrCodeParams());
            SearchAiDownloadHelper searchAiDownloadHelper = (SearchAiDownloadHelper) aLambdaS963S0100000_26.l0;
            qrCodeSharePlatformAction.execute(searchAiDownloadHelper.LIZ, searchAiDownloadHelper.LIZJ);
            DoubleBallLoadingDialog doubleBallLoadingDialog3 = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
            if (doubleBallLoadingDialog3 != null) {
                doubleBallLoadingDialog3.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String fileLocalUriPath;
        ImageView imageView;
        ImageView imageView2;
        MediaModel mediaModel;
        List list = (List) obj2;
        if (((Boolean) obj).booleanValue() && ((ScanCommodityFragment) aLambdaS963S0100000_26.l0).getMFirstImagePath() == null) {
            ScanCommodityFragment scanCommodityFragment = (ScanCommodityFragment) aLambdaS963S0100000_26.l0;
            if (list != null && (mediaModel = (MediaModel) list.get(0)) != null) {
                fileLocalUriPath = mediaModel.getFileLocalUriPath();
            } else {
                fileLocalUriPath = null;
            }
            scanCommodityFragment.setMFirstImagePath(fileLocalUriPath);
            if (((ScanCommodityFragment) aLambdaS963S0100000_26.l0).getMFirstImagePath() != null) {
                Uri uriFromFile = Uri.fromFile(new File(((ScanCommodityFragment) aLambdaS963S0100000_26.l0).getMFirstImagePath()));
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                if (C1198550hBa.LIZIZ()) {
                    View mAlbumView = ((ScanCommodityFragment) aLambdaS963S0100000_26.l0).getMAlbumView();
                    if (mAlbumView != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mAlbumView, R.id.mj_)) != null) {
                        imageView2.setImageURI(uriFromFile);
                    }
                } else {
                    View mAlbumView2 = ((ScanCommodityFragment) aLambdaS963S0100000_26.l0).getMAlbumView();
                    if (mAlbumView2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mAlbumView2, R.id.mj6)) != null) {
                        imageView.setImageURI(uriFromFile);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else if (bitmap == null) {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            Activity activity = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZ;
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f117834), null, null, 0, false, null, false, 252, null);
        } else {
            Bundle extras = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZJ.getExtras();
            ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            extras.putByteArray("bitmap_key", byteArray);
            QrCodeSharePlatformAction qrCodeSharePlatformAction = new QrCodeSharePlatformAction(66, ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LIZJ, null, new SearchAiWebShareQrCodeParams());
            SearchAiDownloadHelper searchAiDownloadHelper = (SearchAiDownloadHelper) aLambdaS963S0100000_26.l0;
            qrCodeSharePlatformAction.execute(searchAiDownloadHelper.LIZ, searchAiDownloadHelper.LIZJ);
            DoubleBallLoadingDialog doubleBallLoadingDialog3 = ((SearchAiDownloadHelper) aLambdaS963S0100000_26.l0).LJ;
            if (doubleBallLoadingDialog3 != null) {
                doubleBallLoadingDialog3.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ClipboardManager clipboardManager;
        String query;
        C896600Yzf c896600Yzf;
        SearchAiQueryData searchAiQueryDataLIZ;
        AiQueryBubbleInfo bubbleInfo;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        QueryClickAndLongPressPresenter queryClickAndLongPressPresenter = (QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0;
        Object systemService = queryClickAndLongPressPresenter.getQContext().context().getSystemService("clipboard");
        AiContainerScene aiContainerScene = null;
        if (systemService instanceof ClipboardManager) {
            clipboardManager = (ClipboardManager) systemService;
        } else {
            clipboardManager = null;
        }
        InterfaceC1206070hNi interfaceC1206070hNiV = queryClickAndLongPressPresenter.V();
        if (interfaceC1206070hNiV != null && (searchAiQueryDataLIZ = interfaceC1206070hNiV.LIZ()) != null && (bubbleInfo = searchAiQueryDataLIZ.getBubbleInfo()) != null) {
            query = bubbleInfo.getQuery();
        } else {
            query = null;
        }
        TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, TokenCert.Companion.with("bpea-search_ai_query_text_copy"), ClipData.newPlainText("textCopy", query));
        DmtToast.makeNeutralToast(queryClickAndLongPressPresenter.getQContext().context(), R.string.__res_0x7f1179b1).show();
        InterfaceC1206070hNi interfaceC1206070hNiV2 = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
        if (interfaceC1206070hNiV2 != null) {
            C1207240hPb c1207240hPb = (C1207240hPb) ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).b;
            if (c1207240hPb != null && (c896600Yzf = c1207240hPb.e) != null) {
                aiContainerScene = c896600Yzf.LIZIZ;
            }
            C1208210hRA.LIZIZ(interfaceC1206070hNiV2, "click_copy", aiContainerScene);
        }
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        ClipboardManager clipboardManager;
        C896600Yzf c896600Yzf;
        C1209830hTm c1209830hTm;
        String str;
        String strLIZ;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        Object systemService = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).getContext().getSystemService("clipboard");
        AiContainerScene aiContainerScene = null;
        if (systemService instanceof ClipboardManager) {
            clipboardManager = (ClipboardManager) systemService;
        } else {
            clipboardManager = null;
        }
        C1209780hTh c1209780hTh = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).k;
        if (c1209780hTh != null && (c1209830hTm = c1209780hTh.LJIIIZ) != null && (str = c1209830hTm.LIZJ) != null && (strLIZ = C1202710hII.LIZ(str)) != null && strLIZ.length() > 0) {
            QueryClickAndLongPressPresenter queryClickAndLongPressPresenter = (QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0;
            TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, TokenCert.Companion.with("bpea-search_ai_query_text_copy"), ClipData.newPlainText("textCopy", strLIZ));
            DmtToast.makeNeutralToast(queryClickAndLongPressPresenter.getContext(), R.string.__res_0x7f1179b1).show();
        }
        C1209780hTh c1209780hTh2 = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).k;
        if (c1209780hTh2 != null) {
            c1209780hTh2.LIZ();
        }
        InterfaceC1206070hNi interfaceC1206070hNiV = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
        if (interfaceC1206070hNiV != null) {
            C1207240hPb c1207240hPb = (C1207240hPb) ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).b;
            if (c1207240hPb != null && (c896600Yzf = c1207240hPb.e) != null) {
                aiContainerScene = c896600Yzf.LIZIZ;
            }
            C1208210hRA.LIZJ(interfaceC1206070hNiV, "select_text", "click_copy", aiContainerScene);
        }
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        C896600Yzf c896600Yzf;
        C1209830hTm c1209830hTm;
        String str;
        String strLIZ;
        InterfaceC1208200hR9 interfaceC1208200hR9;
        InterfaceC1206070hNi interfaceC1206070hNiV;
        SearchAiQueryData searchAiQueryDataLIZ;
        AiCardClientDataHolder localData;
        String str2;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        C1209780hTh c1209780hTh = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).k;
        AiContainerScene aiContainerScene = null;
        if (c1209780hTh != null && (c1209830hTm = c1209780hTh.LJIIIZ) != null && (str = c1209830hTm.LIZJ) != null && (strLIZ = C1202710hII.LIZ(str)) != null && strLIZ.length() > 0) {
            QueryClickAndLongPressPresenter queryClickAndLongPressPresenter = (QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0;
            C1207240hPb c1207240hPb = (C1207240hPb) queryClickAndLongPressPresenter.b;
            if (c1207240hPb != null && (interfaceC1208200hR9 = c1207240hPb.k) != null && (interfaceC1206070hNiV = queryClickAndLongPressPresenter.V()) != null && (searchAiQueryDataLIZ = interfaceC1206070hNiV.LIZ()) != null && (localData = searchAiQueryDataLIZ.getLocalData()) != null && (str2 = localData.c) != null) {
                interfaceC1208200hR9.LJIIJ(str2, OperationType.SEARCH, new C1186000grL(strLIZ, null));
            }
        }
        C1209780hTh c1209780hTh2 = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).k;
        if (c1209780hTh2 != null) {
            c1209780hTh2.LIZ();
        }
        InterfaceC1206070hNi interfaceC1206070hNiV2 = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
        if (interfaceC1206070hNiV2 != null) {
            C1207240hPb c1207240hPb2 = (C1207240hPb) ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).b;
            if (c1207240hPb2 != null && (c896600Yzf = c1207240hPb2.e) != null) {
                aiContainerScene = c896600Yzf.LIZIZ;
            }
            C1208210hRA.LIZJ(interfaceC1206070hNiV2, "select_text", "click_search", aiContainerScene);
        }
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String str;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        AiStreamExternalState aiStreamExternalState;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ2;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL2;
        C1207510hQ2 c1207510hQ2;
        Integer num = (Integer) obj;
        AiStreamState state = (AiStreamState) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (num != null) {
            C1205200hMJ c1205200hMJ = (C1205200hMJ) aLambdaS963S0100000_26.l0;
            num.intValue();
            InterfaceC1203340hJJ interfaceC1203340hJJ = c1205200hMJ.LIZ;
            String str2 = null;
            if (interfaceC1203340hJJ == null || (interfaceC1203780hK1LJ2 = interfaceC1203340hJJ.LJ()) == null || (aiCardClientDataHolderLJLIL2 = interfaceC1203780hK1LJ2.LJLIL(num.intValue())) == null || (c1207510hQ2 = aiCardClientDataHolderLJLIL2.g) == null || (str = c1207510hQ2.LIZIZ) == null) {
                InterfaceC1203340hJJ interfaceC1203340hJJ2 = c1205200hMJ.LIZ;
                if (interfaceC1203340hJJ2 != null && (interfaceC1203780hK1LJ = interfaceC1203340hJJ2.LJ()) != null && (aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(num.intValue())) != null) {
                    str2 = aiCardClientDataHolderLJLIL.c;
                }
                str = str2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStreamStateChange , ");
            sb.append(str);
            sb.append(", state=");
            sb.append(state.name());
            C972450bIu.LIZ("AiStreamStateProvider", StringBuilderCache.release(sb));
            int i = C1205080hM7.LIZ[state.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                aiStreamExternalState = AiStreamExternalState.STREAMING;
                            } else {
                                aiStreamExternalState = AiStreamExternalState.LOADING;
                            }
                        } else {
                            aiStreamExternalState = AiStreamExternalState.NETWORK_ERROR;
                        }
                    } else {
                        aiStreamExternalState = AiStreamExternalState.TIMEOUT;
                    }
                } else {
                    aiStreamExternalState = AiStreamExternalState.PAUSE_FINISHED;
                }
            } else {
                aiStreamExternalState = AiStreamExternalState.GENERATE_FINISHED;
            }
            List<InterfaceC1205250hMO> list = (List) ((LinkedHashMap) c1205200hMJ.LIZIZ).get(str);
            if (list != null) {
                for (InterfaceC1205250hMO interfaceC1205250hMO : list) {
                    if (interfaceC1205250hMO != null) {
                        interfaceC1205250hMO.LIZ(aiStreamExternalState);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3 A[PHI: r1
      0x00a3: PHI (r1v5 boolean) = (r1v4 boolean), (r1v7 boolean), (r1v7 boolean), (r1v7 boolean) binds: [B:44:0x00a1, B:25:0x0058, B:26:0x005a, B:28:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS963S0100000_26 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r8 == 0) goto L84
            r8.intValue()
            java.lang.Object r2 = r7.l0
            com.ss.android.ugc.aweme.discover.ui.SearchResultFragment r2 = (com.ss.android.ugc.aweme.discover.ui.SearchResultFragment) r2
            int r3 = r8.intValue()
            r6 = 1
            if (r3 != r6) goto L69
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r2.A
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            java.lang.Object r8 = r0.getValue()
            java.lang.Integer r8 = (java.lang.Integer) r8
            com.ss.android.ugc.aweme.discover.model.SearchStateViewModel r0 = r2.u
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.searchState
            java.lang.Object r7 = r0.getValue()
            java.lang.Integer r7 = (java.lang.Integer) r7
            r1 = 2
            if (r7 == 0) goto La5
            int r0 = r7.intValue()
            if (r0 != r1) goto La5
            if (r8 == 0) goto La5
            int r0 = r8.intValue()
            if (r0 != 0) goto La5
            r5 = 1
        L3c:
            r4 = 3
            if (r7 == 0) goto La0
            int r0 = r7.intValue()
            if (r0 != r4) goto La0
            if (r8 == 0) goto La0
            int r0 = r8.intValue()
            if (r0 == r1) goto L53
            int r0 = r8.intValue()
            if (r0 != r4) goto La0
        L53:
            r1 = 1
        L54:
            int r0 = r7.intValue()
            if (r0 != r4) goto La3
            if (r8 == 0) goto La3
            int r0 = r8.intValue()
            if (r0 != r6) goto La3
        L62:
            X.0gFh r0 = new X.0gFh
            r0.<init>(r5, r1, r6)
            r2.D4 = r0
        L69:
            X.0gFh r4 = r2.D4
            if (r4 == 0) goto L84
            boolean r0 = r4.LIZ
            if (r0 == 0) goto L87
            kotlin.Lazy r0 = r2.F4
            java.lang.Object r1 = r0.getValue()
            X.03rm r1 = (X.C1018303rm) r1
            kotlin.Lazy r0 = r2.G4
            java.lang.Object r0 = r0.getValue()
            X.03rm r0 = (X.C1018303rm) r0
            r2.nX(r3, r9, r1, r0)
        L84:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L87:
            boolean r0 = r4.LIZJ
            r1 = 0
            if (r0 == 0) goto L90
            r2.nX(r3, r9, r1, r1)
            goto L84
        L90:
            boolean r0 = r4.LIZIZ
            if (r0 == 0) goto L84
            kotlin.Lazy r0 = r2.H4
            java.lang.Object r0 = r0.getValue()
            X.03rm r0 = (X.C1018303rm) r0
            r2.nX(r3, r9, r0, r1)
            goto L84
        La0:
            r1 = 0
            if (r7 != 0) goto L54
        La3:
            r6 = 0
            goto L62
        La5:
            r5 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS963S0100000_26.invoke$8(kotlin.jvm.internal.ALambdaS963S0100000_26, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        String str;
        String str2;
        String strHV;
        int iIntValue;
        DragScene dragScene;
        Integer num = (Integer) obj;
        if (num != null) {
            num.intValue();
            SearchSwipeBackMobEvent searchSwipeBackMobEvent = new SearchSwipeBackMobEvent();
            int iIntValue2 = num.intValue();
            String str3 = "unknown";
            if (iIntValue2 != 0) {
                if (iIntValue2 != 1) {
                    if (iIntValue2 != 2) {
                        if (iIntValue2 != 3) {
                            str = "unknown";
                        } else {
                            str = "finished";
                        }
                    } else {
                        str = "settling";
                    }
                } else {
                    str = "dragging";
                }
            } else {
                str = "idle";
            }
            searchSwipeBackMobEvent.LJJI("drag_state", str);
            if (((SearchResultActivity) aLambdaS963S0100000_26.l0).swipeBackPriority()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            searchSwipeBackMobEvent.LJJI("swipe_back_activity", str2);
            SearchResultFragment searchResultFragmentO4 = ((SearchResultActivity) aLambdaS963S0100000_26.l0).o4();
            if (searchResultFragmentO4 == null) {
                strHV = "unknown";
            } else {
                strHV = searchResultFragmentO4.HV();
            }
            searchSwipeBackMobEvent.LJJI("current_page", strHV);
            Integer value = ((SearchResultActivity) aLambdaS963S0100000_26.l0).j4().tl1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            String strLJ = C1165780gKj.LJ(iIntValue);
            if (strLJ == null) {
                strLJ = "unknown";
            }
            searchSwipeBackMobEvent.LJJI("current_tab", strLJ);
            Integer value2 = ((SearchResultActivity) aLambdaS963S0100000_26.l0).j4().yl1().getValue();
            if (value2 != null) {
                if (value2.intValue() == 1) {
                    str3 = "mid";
                } else if (value2.intValue() == 2) {
                    str3 = "sug";
                } else if (value2.intValue() == 3) {
                    str3 = "sug_hint";
                } else if (value2.intValue() == 0) {
                    str3 = "result";
                }
            }
            searchSwipeBackMobEvent.LJJI("intermediate_state", str3);
            SearchSwipeBackViewModel searchSwipeBackViewModelR4 = ((SearchResultActivity) aLambdaS963S0100000_26.l0).r4();
            if (searchSwipeBackViewModelR4 == null || (dragScene = searchSwipeBackViewModelR4.h) == null) {
                dragScene = DragScene.IDLE;
            }
            searchSwipeBackMobEvent.LJJI("drag_scene", dragScene.toString());
            searchSwipeBackMobEvent.LJJI("ab_value", CollectionsKt___CollectionsKt.joinToString$default(SearchBackGestureOptAB.LJI(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            searchSwipeBackMobEvent.post();
            if (num.intValue() == 1) {
                if (((SearchResultActivity) aLambdaS963S0100000_26.l0).swipeBackPriority()) {
                    C490510J5i.LIZJ((SearchResultActivity) aLambdaS963S0100000_26.l0, Boolean.TRUE);
                }
            } else if (num.intValue() == 0) {
                if (((SearchResultActivity) aLambdaS963S0100000_26.l0).swipeBackPriority()) {
                    C490510J5i.LIZJ((SearchResultActivity) aLambdaS963S0100000_26.l0, Boolean.FALSE);
                }
            } else if (num.intValue() == 3) {
                ((SearchResultActivity) aLambdaS963S0100000_26.l0).E4(false, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS963S0100000_26 aLambdaS963S0100000_26, Object obj, Object obj2) {
        C896600Yzf c896600Yzf;
        C1209780hTh c1209780hTh;
        int i;
        int i2;
        C1206360hOB c1206360hOB;
        C1206360hOB c1206360hOB2;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        final QueryClickAndLongPressPresenter queryClickAndLongPressPresenter = (QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0;
        AiContainerScene aiContainerScene = null;
        if (queryClickAndLongPressPresenter.k == null) {
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = queryClickAndLongPressPresenter.h;
            if (richTextSpanInterceptNoTextView != null) {
                C1208530hRg c1208530hRg = new C1208530hRg(richTextSpanInterceptNoTextView);
                c1208530hRg.LIZLLL = TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                Context context = queryClickAndLongPressPresenter.getContext();
                C1206320hO7 c1206320hO7 = queryClickAndLongPressPresenter.g;
                if (c1206320hO7 != null && (c1206360hOB2 = c1206320hO7.LIZIZ) != null) {
                    i = c1206360hOB2.LIZIZ;
                } else {
                    i = R.color.__res_0x7f061810;
                }
                c1208530hRg.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
                Context context2 = queryClickAndLongPressPresenter.getContext();
                C1206320hO7 c1206320hO72 = queryClickAndLongPressPresenter.g;
                if (c1206320hO72 != null && (c1206360hOB = c1206320hO72.LIZIZ) != null) {
                    i2 = c1206360hOB.LIZ;
                } else {
                    i2 = R.color.__res_0x7f06180f;
                }
                c1208530hRg.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2);
                c1209780hTh = new C1209780hTh(c1208530hRg);
            } else {
                c1209780hTh = null;
            }
            queryClickAndLongPressPresenter.k = c1209780hTh;
            final float screenHeight = UIUtils.getScreenHeight(r5) - UIUtils.dip2Px(ContextExtKt.LIZ(queryClickAndLongPressPresenter.getContext()), 40.0f);
            C1209780hTh c1209780hTh2 = queryClickAndLongPressPresenter.k;
            if (c1209780hTh2 != null) {
                c1209780hTh2.LJIIL = new InterfaceC1209750hTe() { // from class: X.0hRb
                    @Override // X.InterfaceC1209750hTe
                    public final C1209760hTf getPositionLimit() throws Resources.NotFoundException {
                        int dimensionPixelSize = queryClickAndLongPressPresenter.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709ed);
                        AhaUtil.Companion.getClass();
                        return new C1209760hTf(dimensionPixelSize + C853520XTn.LIZJ(), (int) screenHeight);
                    }
                };
                c1209780hTh2.LJIIJ = new InterfaceC1209840hTn() { // from class: X.0hQp
                    @Override // X.InterfaceC1209840hTn
                    public final void onSelectCancel() {
                        PopupWindow popupWindow;
                        C1208070hQw c1208070hQw = queryClickAndLongPressPresenter.j;
                        if (c1208070hQw != null && (popupWindow = c1208070hQw.LJII) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                        }
                        queryClickAndLongPressPresenter.j = null;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r12v8, types: [T, android.view.View, android.widget.LinearLayout] */
                    /* JADX WARN: Type inference failed for: r2v0 */
                    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r2v37 */
                    @Override // X.InterfaceC1209840hTn
                    public final void LIZ(C1206380hOD selectedTextInfo, C1206380hOD selectedTextInfoV2) {
                        AiContainerScene aiContainerScene2;
                        boolean z;
                        boolean z2;
                        int i3;
                        Pair pair;
                        ImageView imageView;
                        int iRoundToInt;
                        C896600Yzf c896600Yzf2;
                        PopupWindow popupWindow;
                        Intrinsics.checkNotNullParameter(selectedTextInfo, "selectedTextInfo");
                        Intrinsics.checkNotNullParameter(selectedTextInfoV2, "selectedTextInfoV2");
                        C1208070hQw c1208070hQw = queryClickAndLongPressPresenter.j;
                        if (c1208070hQw != null && (popupWindow = c1208070hQw.LJII) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                        }
                        QueryClickAndLongPressPresenter queryClickAndLongPressPresenter2 = queryClickAndLongPressPresenter;
                        C1208070hQw c1208070hQw2 = null;
                        PopupWindow popupWindow2 = null;
                        c1208070hQw2 = null;
                        queryClickAndLongPressPresenter2.j = null;
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = queryClickAndLongPressPresenter2.h;
                        if (richTextSpanInterceptNoTextView2 != null) {
                            Intrinsics.checkNotNull(richTextSpanInterceptNoTextView2);
                            Pair pairZ = QueryClickAndLongPressPresenter.Z(richTextSpanInterceptNoTextView2, selectedTextInfoV2, true);
                            ?? r2 = 0;
                            Pair pairZ2 = QueryClickAndLongPressPresenter.Z(richTextSpanInterceptNoTextView2, selectedTextInfoV2, false);
                            Object parent = queryClickAndLongPressPresenter2.getView().getParent();
                            while (true) {
                                if (!(parent instanceof ViewGroup)) {
                                    break;
                                }
                                if (parent instanceof RecyclerView) {
                                    View view = (View) parent;
                                    if (view != null) {
                                        FragmentActivity fragmentActivityActivity = queryClickAndLongPressPresenter2.getQContext().activity();
                                        View view2 = queryClickAndLongPressPresenter2.getView();
                                        ArrayList arrayList = new ArrayList();
                                        String strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1177ff);
                                        String str = "";
                                        if (strLJIIIIZZ == null) {
                                            strLJIIIIZZ = "";
                                        }
                                        arrayList.add(new C1208080hQx(strLJIIIIZZ, OperationType.COPY, R.drawable.__res_0x7f085388, null, null, null, new ALambdaS963S0100000_26(queryClickAndLongPressPresenter2, 39), 56));
                                        String strLJIIIIZZ2 = SearchTool.LJIIIIZZ(R.string.__res_0x7f117803);
                                        if (strLJIIIIZZ2 != null) {
                                            str = strLJIIIIZZ2;
                                        }
                                        arrayList.add(new C1208080hQx(str, OperationType.SEARCH, R.drawable.__res_0x7f085390, null, null, null, new ALambdaS963S0100000_26(queryClickAndLongPressPresenter2, 40), 56));
                                        C1207240hPb c1207240hPb = (C1207240hPb) queryClickAndLongPressPresenter2.b;
                                        if (c1207240hPb == null || (c896600Yzf2 = c1207240hPb.e) == null || (aiContainerScene2 = c896600Yzf2.LIZIZ) == null) {
                                            aiContainerScene2 = AiContainerScene.MAIN_BOT;
                                        }
                                        C1208070hQw c1208070hQw3 = new C1208070hQw(fragmentActivityActivity, pairZ, pairZ2, view2, arrayList, view, new C1208010hQq(C942003fT.LIZ(aiContainerScene2), C942003fT.LIZIZ(aiContainerScene2)), new ALambdaS857S0100000_26(queryClickAndLongPressPresenter2, 624));
                                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                                        if (jElapsedRealtime - C1208620hRp.LIZJ >= 300) {
                                            C1208620hRp.LIZJ = jElapsedRealtime;
                                            C1208620hRp.LIZIZ.getClass();
                                            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            Activity activity = c1208070hQw3.LIZ;
                                            LinearLayout linearLayout = new LinearLayout(activity);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
                                            linearLayout.setPadding(iRoundToInt2, iRoundToInt2, iRoundToInt2, iRoundToInt2);
                                            linearLayout.setOrientation(1);
                                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                            Iterator<T> it = c1208070hQw3.LJ.iterator();
                                            int i4 = 0;
                                            while (it.hasNext()) {
                                                C1208080hQx c1208080hQx = (C1208080hQx) it.next();
                                                int i5 = i4 % 5;
                                                if (i5 == 0) {
                                                    if (i4 >= 5) {
                                                        View view3 = new View(activity);
                                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                                        layoutParams.bottomMargin = iRoundToInt2;
                                                        layoutParams.topMargin = iRoundToInt2;
                                                        layoutParams.leftMargin = iRoundToInt2;
                                                        layoutParams.rightMargin = iRoundToInt2;
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                                                        view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0600f2));
                                                        linearLayout.addView(view3);
                                                    }
                                                    ?? linearLayout2 = new LinearLayout(activity);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
                                                    linearLayout2.setOrientation(r2);
                                                    float f = 4;
                                                    linearLayout2.setPadding(r2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), r2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                                    objectRef.element = linearLayout2;
                                                    linearLayout.addView(linearLayout2);
                                                }
                                                if (c1208080hQx.LIZLLL != null) {
                                                    SmartImageView smartImageView = new SmartImageView(activity);
                                                    float f2 = 24;
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                                    FrescoHelper.LIZ(smartImageView, c1208080hQx.LIZLLL);
                                                    imageView = smartImageView;
                                                } else {
                                                    ImageView imageView2 = new ImageView(activity);
                                                    float f3 = 24;
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                                    imageView2.setImageResource(c1208080hQx.LIZJ);
                                                    imageView = imageView2;
                                                }
                                                TextView textView = new TextView(activity);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                                textView.setText(c1208080hQx.LIZ);
                                                textView.setGravity(81);
                                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextPrimary));
                                                if (c1208070hQw3.LJI.LIZ) {
                                                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                                } else {
                                                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                                }
                                                textView.setTextSize(0, iRoundToInt);
                                                LinearLayout linearLayout3 = new LinearLayout(activity);
                                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
                                                if (i5 != 0) {
                                                    layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                                }
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams2);
                                                linearLayout3.setOrientation(1);
                                                linearLayout3.setGravity(1);
                                                linearLayout3.addView(imageView);
                                                linearLayout3.addView(textView);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS19S0200000_6(c1208080hQx, c1208070hQw3, 156));
                                                i4++;
                                                ViewGroup viewGroup = (ViewGroup) objectRef.element;
                                                if (viewGroup != null) {
                                                    viewGroup.addView(linearLayout3);
                                                }
                                                r2 = 0;
                                            }
                                            Context context3 = c1208070hQw3.LIZLLL.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                            DuxPopoverLayout duxPopoverLayout = new DuxPopoverLayout(context3);
                                            duxPopoverLayout.setUseDefaultView(r2);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxPopoverLayout, new FrameLayout.LayoutParams(-2, -2));
                                            duxPopoverLayout.setMBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1208070hQw3.LIZLLL.getContext(), c1208070hQw3.LJI.LIZIZ));
                                            duxPopoverLayout.setGravity(17);
                                            int i6 = Build.VERSION.SDK_INT;
                                            if (i6 >= 29) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            duxPopoverLayout.setMNeedArrow(z);
                                            duxPopoverLayout.setMNeedShadow(r2);
                                            duxPopoverLayout.setCornerRadius(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            duxPopoverLayout.addView(linearLayout);
                                            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            duxPopoverLayout.measure(r2, r2);
                                            if (c1208070hQw3.LIZIZ.getSecond().intValue() < C0YN2.LIZLLL(c1208070hQw3.LJFF)[1] + duxPopoverLayout.getMHeight() + iRoundToInt3) {
                                                z2 = false;
                                                i3 = 0;
                                            } else {
                                                z2 = true;
                                                i3 = 3;
                                            }
                                            duxPopoverLayout.setBubbleOrientation(i3);
                                            duxPopoverLayout.f7514m = (duxPopoverLayout.getMWidth() + (DuxPopoverLayout.C * 2)) / 2.0f;
                                            duxPopoverLayout.n = i3;
                                            popupWindow2 = new PopupWindow(duxPopoverLayout, -2, -2);
                                            popupWindow2.setElevation(50.0f);
                                            duxPopoverLayout.setMNeedShadow(r2);
                                            duxPopoverLayout.LIZ(duxPopoverLayout.getMWidth(), duxPopoverLayout.getMHeight());
                                            popupWindow2.getContentView().setOutlineProvider(new C1210200hUN(duxPopoverLayout));
                                            if (i6 >= 28) {
                                                popupWindow2.getContentView().setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
                                            }
                                            popupWindow2.getContentView().setClipToOutline(true);
                                            if (z2) {
                                                pair = TuplesKt.to(Integer.valueOf(c1208070hQw3.LIZIZ.getFirst().intValue() - (duxPopoverLayout.getMeasuredWidth() / 2)), Integer.valueOf((c1208070hQw3.LIZIZ.getSecond().intValue() - duxPopoverLayout.getMeasuredHeight()) - iRoundToInt3));
                                            } else {
                                                pair = TuplesKt.to(Integer.valueOf(c1208070hQw3.LIZJ.getFirst().intValue() - (duxPopoverLayout.getMeasuredWidth() / 2)), Integer.valueOf(c1208070hQw3.LIZJ.getSecond().intValue() + iRoundToInt3));
                                            }
                                            popupWindow2.update();
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow2, c1208070hQw3.LIZLLL, r2, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                                            Function0<Unit> function0 = c1208070hQw3.LJIIIIZZ;
                                            if (function0 != null) {
                                                function0.invoke();
                                            }
                                            c1208070hQw3.LJII = popupWindow2;
                                        }
                                        c1208070hQw3.LJII = popupWindow2;
                                        c1208070hQw2 = c1208070hQw3;
                                    }
                                } else {
                                    parent = ((View) parent).getParent();
                                }
                            }
                            queryClickAndLongPressPresenter2.j = c1208070hQw2;
                        }
                    }
                };
            }
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = queryClickAndLongPressPresenter.h;
            if (richTextSpanInterceptNoTextView2 != null && richTextSpanInterceptNoTextView2.d == null) {
                richTextSpanInterceptNoTextView2.d = new C1209820hTl(richTextSpanInterceptNoTextView2, c1209780hTh2);
            }
        }
        C1209780hTh c1209780hTh3 = queryClickAndLongPressPresenter.k;
        if (c1209780hTh3 != null) {
            c1209780hTh3.LJIIIIZZ = true;
            PopupWindow popupWindow = c1209780hTh3.LJI.a;
            if (popupWindow != null) {
                popupWindow.setOutsideTouchable(true);
                c1209780hTh3.LJI.a.update();
            }
            PopupWindow popupWindow2 = c1209780hTh3.LJFF.a;
            if (popupWindow2 != null) {
                popupWindow2.setOutsideTouchable(true);
                c1209780hTh3.LJFF.a.update();
            }
        }
        C1209780hTh c1209780hTh4 = queryClickAndLongPressPresenter.k;
        if (c1209780hTh4 != null) {
            c1209780hTh4.LJ = c1209780hTh4.LIZJ.getText().length();
            if (c1209780hTh4.LIZJ.getText() instanceof Spannable) {
                c1209780hTh4.LIZLLL = (Spannable) c1209780hTh4.LIZJ.getText();
                c1209780hTh4.LJIILJJIL = new BackgroundColorSpan(c1209780hTh4.LIZIZ.LIZJ);
            }
            int i3 = c1209780hTh4.LJ;
            c1209780hTh4.LIZ();
            c1209780hTh4.LJII = true;
            c1209780hTh4.LJ(0, i3);
            c1209780hTh4.LJFF.LIZLLL();
            c1209780hTh4.LJI.LIZLLL();
            c1209780hTh4.LIZLLL();
            if ((((Boolean) SearchAiFoldExperiment.LIZ.getValue()).booleanValue() && c1209780hTh4.LJIILL) || SearchAiFoldAndPadUtils.LIZJ()) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                C1208640hRr c1208640hRr = c1209780hTh4.LJIILLIIL;
                duxWindowAdaptManager.getClass();
                DuxWindowAdaptManager.LIZJ(c1208640hRr);
            }
        }
        InterfaceC1206070hNi interfaceC1206070hNiV = ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).V();
        if (interfaceC1206070hNiV != null) {
            C1207240hPb c1207240hPb = (C1207240hPb) ((QueryClickAndLongPressPresenter) aLambdaS963S0100000_26.l0).b;
            if (c1207240hPb != null && (c896600Yzf = c1207240hPb.e) != null) {
                aiContainerScene = c896600Yzf.LIZIZ;
            }
            C1208210hRA.LIZIZ(interfaceC1206070hNiV, "click_select_text", aiContainerScene);
        }
        PopupWindow popupWindow3 = popupContext.LJII;
        if (popupWindow3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0135  */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, X.0h3X, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS963S0100000_26 r20, java.lang.Object r21, java.lang.Object r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS963S0100000_26.invoke$5(kotlin.jvm.internal.ALambdaS963S0100000_26, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
