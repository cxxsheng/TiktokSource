package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC2285991ETa;
import X.C04SE;
import X.C08VT;
import X.C0BD5;
import X.C0DWN;
import X.C0DWP;
import X.C0GW1;
import X.C1029870cnW;
import X.C1339120kqJ;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C1636900sab;
import X.C1919850zwy;
import X.C1E4A;
import X.C1E4B;
import X.C1ETU;
import X.C1ETY;
import X.C1GQ6;
import X.C20591915b8;
import X.C21237017wz;
import X.C2269391DlO;
import X.C2277461DyP;
import X.C2277641Dyh;
import X.C2277931DzA;
import X.C2279381E3p;
import X.C2281891EDg;
import X.C2282891EHc;
import X.C2282901EHd;
import X.C2285121EPr;
import X.C2285171EPw;
import X.C2285191EPy;
import X.C2286011ETc;
import X.C2286031ETe;
import X.C2286201ETv;
import X.C285890B2i;
import X.C408330Fsy;
import X.C409270FuU;
import X.C682140QiX;
import X.C689040Qtf;
import X.InterfaceC1162704Zy;
import X.InterfaceC1866910yZa;
import X.InterfaceC2279481E3z;
import X.InterfaceC2281931EDk;
import X.InterfaceC2281961EDn;
import X.InterfaceC2281981EDp;
import X.InterfaceC2282481EFn;
import X.InterfaceC2282881EHb;
import X.InterfaceC2290511EeM;
import X.InterfaceC2295071Eli;
import X.InterfaceC383470Ety;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.template.GXLayer;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard;
import com.bytedance.android.format.live.preview.interaction.FormatLivePublishLogic;
import com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI;
import com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardLogic;
import com.bytedance.android.format.live.rips.interaction.edit.tools.FormatLiveEditToolsLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveMiniPlayUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.speech.LinkSpeechRecognizer;
import com.bytedance.android.live.ktv.common.speech.LyricsRecognizer;
import com.bytedance.android.live.ktv.common.speech.SpeechRecognizer;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget;
import com.bytedance.android.live.room.discovery.drawer.template.LiveDrawerEntranceCommonWidget;
import com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component.ECLivePriceLabel;
import com.bytedance.android.livesdk.widget.crop.CustomPortraitCropFragment;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.SmartRouter;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.SchemaFromDolphinInNative;
import com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailViewModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartResult;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartTopUIModule;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideConfig;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetFeedsState;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetFeedsViewModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.mixed.VideoMixedView;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewRootScene;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.CanSelectOpenVideoFragment;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.root.RecordToolbarRootComponent;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ALambdaS521S0200000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C408330Fsy c408330Fsy, PoiStreetFeedsViewModel poiStreetFeedsViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c408330Fsy;
        this.l1 = poiStreetFeedsViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l1 = alsComponentBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C2279381E3p c2279381E3p, C1636900sab c1636900sab, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2279381E3p;
        this.l0 = c1636900sab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C2285191EPy c2285191EPy, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2285191EPy;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C1ETU c1etu, C2286031ETe c2286031ETe, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1etu;
        this.l0 = c2286031ETe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C2286201ETv c2286201ETv, ECLivePriceLabel eCLivePriceLabel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2286201ETv;
        this.l1 = eCLivePriceLabel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(Activity activity, GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = generalSearchTopicFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(RecyclerView.LayoutManager layoutManager, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = layoutManager;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(GXTemplateItem gXTemplateItem, GXTemplateInfo gXTemplateInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = gXTemplateItem;
        this.l0 = gXTemplateInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(FormatLiveCloudFeedCard formatLiveCloudFeedCard, FormatLiveCloudFeedCard formatLiveCloudFeedCard2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = formatLiveCloudFeedCard;
        this.l0 = formatLiveCloudFeedCard2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(FormatLiveSettingsUI formatLiveSettingsUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatLiveSettingsUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(FormatLiveMessageUI formatLiveMessageUI, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatLiveMessageUI;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(FormatLivePromotionCardLogic formatLivePromotionCardLogic, C2277461DyP c2277461DyP, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatLivePromotionCardLogic;
        this.l0 = c2277461DyP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(FormatLiveEditToolsLogic formatLiveEditToolsLogic, FormatLiveEditToolsLogic formatLiveEditToolsLogic2, Function1<? super SingleSong, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = formatLiveEditToolsLogic;
        this.l0 = formatLiveEditToolsLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(FormatLiveMiniPlayUI formatLiveMiniPlayUI, C2277931DzA c2277931DzA, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatLiveMiniPlayUI;
        this.l0 = c2277931DzA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(LinkSpeechRecognizer linkSpeechRecognizer, C1E4B c1e4b, int i) {
        super(1);
        this.$t = i;
        this.l1 = linkSpeechRecognizer;
        this.l0 = c1e4b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(LyricsRecognizer lyricsRecognizer, C1E4B c1e4b, int i) {
        super(1);
        this.$t = i;
        this.l1 = lyricsRecognizer;
        this.l0 = c1e4b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(DrawerFeedPreviewHelper drawerFeedPreviewHelper, RecyclerView recyclerView, int i) {
        super(1);
        this.$t = i;
        this.l1 = drawerFeedPreviewHelper;
        this.l0 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(CustomPortraitCropFragment customPortraitCropFragment, File file, int i) {
        super(1);
        this.$t = i;
        this.l1 = customPortraitCropFragment;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(SchemaFromDolphinInNative schemaFromDolphinInNative, C2269391DlO c2269391DlO, int i) {
        super(1);
        this.$t = i;
        this.l1 = schemaFromDolphinInNative;
        this.l0 = c2269391DlO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(MusicChartDetailViewModel musicChartDetailViewModel, MusicChartTopUIModule musicChartTopUIModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicChartDetailViewModel;
        this.l1 = musicChartTopUIModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(MusicChartSessionCache musicChartSessionCache, MusicChartSessionCache musicChartSessionCache2, InterfaceC2281931EDk<?> interfaceC2281931EDk) {
        super(1);
        this.$t = interfaceC2281931EDk;
        this.l1 = musicChartSessionCache;
        this.l0 = musicChartSessionCache2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(PoiStreetFeedsViewModel poiStreetFeedsViewModel, C408330Fsy c408330Fsy, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiStreetFeedsViewModel;
        this.l0 = c408330Fsy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(PoiStreetFeedsViewModel poiStreetFeedsViewModel, InterfaceC2282481EFn interfaceC2282481EFn, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiStreetFeedsViewModel;
        this.l0 = interfaceC2282481EFn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(PreviewRootScene previewRootScene, C0BD5 c0bd5, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewRootScene;
        this.l0 = c0bd5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, C682140QiX c682140QiX, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordIconsRotateAnimComponent;
        this.l0 = c682140QiX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, InterfaceC688630Qt0 interfaceC688630Qt0, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordIconsRotateAnimComponent;
        this.l0 = interfaceC688630Qt0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, RecordDockBarSlotComponent recordDockBarSlotComponent, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordIconsRotateAnimComponent;
        this.l0 = recordDockBarSlotComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(CommodityGridManager commodityGridManager, CommodityGridManager commodityGridManager2, Class<T> cls) {
        super(1);
        this.$t = cls;
        this.l1 = commodityGridManager;
        this.l0 = commodityGridManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(SearchListManager searchListManager, SearchListManager searchListManager2, Class<T> cls) {
        super(1);
        this.$t = cls;
        this.l1 = searchListManager;
        this.l0 = searchListManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(SearchStackManager searchStackManager, SearchStackManager searchStackManager2, Class<Object> cls) {
        super(1);
        this.$t = cls;
        this.l1 = searchStackManager;
        this.l0 = searchStackManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(Ref.ObjectRef objectRef, Ref.ObjectRef<PopupToast> objectRef2, FormatLivePublishLogic formatLivePublishLogic) {
        super(1);
        this.$t = formatLivePublishLogic;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ((SchemaFromDolphinInNative) aLambdaS521S0200000_49.l1).LJIIJ((C2269391DlO) aLambdaS521S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        DelegateWidgetLoadTaskScheduler it = (DelegateWidgetLoadTaskScheduler) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1GQ6 c1gq6 = (C1GQ6) aLambdaS521S0200000_49.l0;
        final NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget = (NewLiveDrawerEntranceWidget) aLambdaS521S0200000_49.l1;
        it.scheduleP1WidgetLoadTask(c1gq6, new IWidgetVisibilityControl() { // from class: X.1ELY
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                View contentView = newLiveDrawerEntranceWidget.contentView;
                Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                UtilityKotlinExtentionsKt.LJIJJ(contentView);
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                View contentView = newLiveDrawerEntranceWidget.contentView;
                Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                UtilityKotlinExtentionsKt.LJIL(contentView);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        DelegateWidgetLoadTaskScheduler it = (DelegateWidgetLoadTaskScheduler) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1GQ6 c1gq6 = (C1GQ6) aLambdaS521S0200000_49.l0;
        final LiveDrawerEntranceCommonWidget liveDrawerEntranceCommonWidget = (LiveDrawerEntranceCommonWidget) aLambdaS521S0200000_49.l1;
        it.scheduleP1WidgetLoadTask(c1gq6, new IWidgetVisibilityControl() { // from class: X.1ELZ
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                View contentView = liveDrawerEntranceCommonWidget.contentView;
                Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                UtilityKotlinExtentionsKt.LJIJJ(contentView);
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                View contentView = liveDrawerEntranceCommonWidget.contentView;
                Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                UtilityKotlinExtentionsKt.LJIL(contentView);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        InterfaceC2279481E3z listener = (InterfaceC2279481E3z) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.c4(((C2279381E3p) aLambdaS521S0200000_49.l1).LIZ, ((C1636900sab) aLambdaS521S0200000_49.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1ETU) aLambdaS521S0200000_49.l1).Zk1((C2286031ETe) aLambdaS521S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1ETU) aLambdaS521S0200000_49.l1).Zk1((C2286031ETe) aLambdaS521S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2285121EPr c2285121EPr = new C2285121EPr(it);
        ((AlsComponentBuilder) aLambdaS521S0200000_49.l1).getClass();
        c2285121EPr.afterInit$als_release(jUptimeMillis);
        return c2285121EPr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        C408330Fsy c408330Fsy = (C408330Fsy) obj;
        PoiStreetFeedsViewModel poiStreetFeedsViewModel = (PoiStreetFeedsViewModel) aLambdaS521S0200000_49.l1;
        poiStreetFeedsViewModel.setState(new ALambdaS521S0200000_49(poiStreetFeedsViewModel, c408330Fsy, 31));
        InterfaceC2282481EFn interfaceC2282481EFn = (InterfaceC2282481EFn) aLambdaS521S0200000_49.l0;
        if (interfaceC2282481EFn != null) {
            Intrinsics.checkNotNull(c408330Fsy);
            interfaceC2282481EFn.LIZ(c408330Fsy);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Throwable th = (Throwable) obj;
        ((PoiStreetFeedsViewModel) aLambdaS521S0200000_49.l1).setState(new ALambdaS933S0100000_49(th, 215));
        InterfaceC2282481EFn interfaceC2282481EFn = (InterfaceC2282481EFn) aLambdaS521S0200000_49.l0;
        if (interfaceC2282481EFn != null) {
            Intrinsics.checkNotNull(th);
            interfaceC2282481EFn.onError(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        C408330Fsy c408330Fsy = (C408330Fsy) obj;
        PoiStreetFeedsViewModel poiStreetFeedsViewModel = (PoiStreetFeedsViewModel) aLambdaS521S0200000_49.l1;
        poiStreetFeedsViewModel.setState(new ALambdaS521S0200000_49(c408330Fsy, poiStreetFeedsViewModel, 34));
        InterfaceC2282481EFn interfaceC2282481EFn = (InterfaceC2282481EFn) aLambdaS521S0200000_49.l0;
        if (interfaceC2282481EFn != null) {
            Intrinsics.checkNotNull(c408330Fsy);
            interfaceC2282481EFn.LIZ(c408330Fsy);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Throwable th = (Throwable) obj;
        ((PoiStreetFeedsViewModel) aLambdaS521S0200000_49.l1).setState(new ALambdaS933S0100000_49(th, 216));
        InterfaceC2282481EFn interfaceC2282481EFn = (InterfaceC2282481EFn) aLambdaS521S0200000_49.l0;
        if (interfaceC2282481EFn != null) {
            Intrinsics.checkNotNull(th);
            interfaceC2282481EFn.onError(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2285121EPr c2285121EPr = new C2285121EPr(it);
        ((AlsComponentBuilder) aLambdaS521S0200000_49.l1).getClass();
        c2285121EPr.afterInit$als_release(jUptimeMillis);
        return c2285121EPr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2285121EPr c2285121EPr = new C2285121EPr(it);
        ((AlsComponentBuilder) aLambdaS521S0200000_49.l1).getClass();
        c2285121EPr.afterInit$als_release(jUptimeMillis);
        return c2285121EPr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2285121EPr c2285121EPr = new C2285121EPr(it);
        ((AlsComponentBuilder) aLambdaS521S0200000_49.l1).getClass();
        c2285121EPr.afterInit$als_release(jUptimeMillis);
        return c2285121EPr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2285121EPr c2285121EPr = new C2285121EPr(it);
        ((AlsComponentBuilder) aLambdaS521S0200000_49.l1).getClass();
        c2285121EPr.afterInit$als_release(jUptimeMillis);
        return c2285121EPr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2285121EPr c2285121EPr = new C2285121EPr(it);
        ((AlsComponentBuilder) aLambdaS521S0200000_49.l1).getClass();
        c2285121EPr.afterInit$als_release(jUptimeMillis);
        return c2285121EPr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2285121EPr c2285121EPr = new C2285121EPr(it);
        ((AlsComponentBuilder) aLambdaS521S0200000_49.l1).getClass();
        c2285121EPr.afterInit$als_release(jUptimeMillis);
        return c2285121EPr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        Function1<? super Context, Unit> function1 = ((C2285191EPy) aLambdaS521S0200000_49.l1).LIZLLL.LIZIZ;
        if (function1 != null) {
            function1.invoke((Activity) aLambdaS521S0200000_49.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        InterfaceC2290511EeM it = (InterfaceC2290511EeM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZIZ((RecyclerView.LayoutManager) aLambdaS521S0200000_49.l0, (View) aLambdaS521S0200000_49.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        JavaOnlyMap it = (JavaOnlyMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((CommodityGridManager) aLambdaS521S0200000_49.l1).LIZLLL(it, (Class) aLambdaS521S0200000_49.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        JavaOnlyMap it = (JavaOnlyMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((SearchListManager) aLambdaS521S0200000_49.l1).LJ(it, (Class) aLambdaS521S0200000_49.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        JavaOnlyMap it = (JavaOnlyMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((SearchStackManager) aLambdaS521S0200000_49.l1).LIZJ(it, (Class) aLambdaS521S0200000_49.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        InterfaceC1866910yZa scopedData = (InterfaceC1866910yZa) obj;
        Intrinsics.checkNotNullParameter(scopedData, "$this$scopedData");
        scopedData.LIZLLL(Bundle.class, (Bundle) aLambdaS521S0200000_49.l0, "fragmentArguments");
        scopedData.LIZLLL(Boolean.class, Boolean.valueOf(((FormatLiveFragment) aLambdaS521S0200000_49.l1).c), "isFragmentReCreated");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS521S0200000_49.l0;
        int i = intRef.element;
        if (i <= 0) {
            Disposable disposable = ((LinkSpeechRecognizer) aLambdaS521S0200000_49.l1).LJIIL;
            if (disposable != null) {
                disposable.dispose();
            }
        } else {
            intRef.element = i - 1;
            LinkSpeechRecognizer linkSpeechRecognizer = (LinkSpeechRecognizer) aLambdaS521S0200000_49.l1;
            if (!linkSpeechRecognizer.LJJI) {
                linkSpeechRecognizer.LJIIZILJ(null, 0L, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover searchFingerprint exception: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb));
        LyricsRecognizer lyricsRecognizer = (LyricsRecognizer) aLambdaS521S0200000_49.l1;
        C1E4B c1e4b = (C1E4B) aLambdaS521S0200000_49.l0;
        C1E4A c1e4a = lyricsRecognizer.LJIIL;
        if (c1e4a != null) {
            Intrinsics.checkNotNull(c1e4a);
            LyricsRecognizer.LJIIIZ(c1e4a, c1e4b);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) throws JSONException {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS521S0200000_49.l0;
        int i = intRef.element;
        if (i <= 0) {
            Disposable disposable = ((SpeechRecognizer) aLambdaS521S0200000_49.l1).LJIIJJI;
            if (disposable != null) {
                disposable.dispose();
            }
        } else {
            intRef.element = i - 1;
            SpeechRecognizer speechRecognizer = (SpeechRecognizer) aLambdaS521S0200000_49.l1;
            if (!speechRecognizer.LJJ) {
                speechRecognizer.LJJIFFI(null, 0L, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Throwable th = (Throwable) obj;
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1194c3));
        InterfaceC2295071Eli mCropCallback = ((CustomPortraitCropFragment) aLambdaS521S0200000_49.l1).getMCropCallback();
        if (mCropCallback != null) {
            Intrinsics.checkNotNull(th);
            mCropCallback.LIZJ(th);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) aLambdaS521S0200000_49.l0);
        ((CustomPortraitCropFragment) aLambdaS521S0200000_49.l1).hideSavingLoading();
        ((CustomPortraitCropFragment) aLambdaS521S0200000_49.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            FormatLiveCloudFeedCard formatLiveCloudFeedCard = (FormatLiveCloudFeedCard) aLambdaS521S0200000_49.l1;
            Function0 function0 = (Function0) aLambdaS521S0200000_49.l0;
            if (!bitmap.isRecycled()) {
                formatLiveCloudFeedCard.H = true;
                MapModeKtxKt.runOnUiThread(formatLiveCloudFeedCard, 0L, new ALambdaS574S0200000_49(formatLiveCloudFeedCard, bitmap, 4));
            }
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        PopupToast popupToast = (PopupToast) ((Ref.ObjectRef) aLambdaS521S0200000_49.l0).element;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        ToastUtil.centerToast("发布失败，请重试");
        FormatUtil.LJIIZILJ("发布作品失败");
        ((FormatLivePublishLogic) aLambdaS521S0200000_49.l1).sendEventToWebview("fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        VideoMixedView videoMixedView = (VideoMixedView) aLambdaS521S0200000_49.l0;
        boolean z = !((Boolean) obj).booleanValue();
        int size = ((CanSelectOpenVideoFragment) aLambdaS521S0200000_49.l1).wV().LIZIZ.size();
        videoMixedView.k = z;
        videoMixedView.LIZ(size, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1).f11482m = ((InterfaceC692890Qzs) it).nA();
        final RecordIconsRotateAnimComponent recordIconsRotateAnimComponent = (RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1;
        C689040Qtf<Boolean> c689040Qtf = recordIconsRotateAnimComponent.f11482m;
        if (c689040Qtf != null) {
            final InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) aLambdaS521S0200000_49.l0;
            c689040Qtf.observe(recordIconsRotateAnimComponent, new C08VT() { // from class: X.1DxG
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    boolean z;
                    if (!((Boolean) obj2).booleanValue()) {
                        recordIconsRotateAnimComponent.t0().LIZ();
                        if (((Boolean) RecordIconsRotateAnimComponent.RecordSupportLandscapeRecordEnable.LIZ.getValue()).booleanValue()) {
                            recordIconsRotateAnimComponent.getClass();
                            if (!RecordIconsRotateAnimComponent.s0()) {
                                boolean zLJLLLL = recordIconsRotateAnimComponent.getShortVideoContext().LJLLLL();
                                InterfaceC688630Qt0 interfaceC688630Qt02 = interfaceC688630Qt0;
                                if (interfaceC688630Qt02 != null && interfaceC688630Qt02.getCurrentEffect() != null && !((Boolean) RecordIconsRotateAnimComponent.RecordSupportLandscapeInStickerEnable.LIZ.getValue()).booleanValue()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!zLJLLLL && !z) {
                                    RecordIconsRotateAnimComponent recordIconsRotateAnimComponent2 = recordIconsRotateAnimComponent;
                                    recordIconsRotateAnimComponent2.A0(recordIconsRotateAnimComponent2.l);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    recordIconsRotateAnimComponent.t0().LIZIZ();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        C2285171EPw CollectSnackBar = (C2285171EPw) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS397S0000000_39.get$arr$(241);
        CollectSnackBar.LIZIZ = new ALambdaS523S0200000_51((Activity) aLambdaS521S0200000_49.l0, (GeneralSearchTopicFragmentPanel) aLambdaS521S0200000_49.l1, 53);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        FormatLiveRoom.CustomConfig customConfig;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        FormatLiveMessageUI formatLiveMessageUI = (FormatLiveMessageUI) aLambdaS521S0200000_49.l1;
        Context context = (Context) aLambdaS521S0200000_49.l0;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        FormatLiveRoom formatLiveRoom = (FormatLiveRoom) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (formatLiveRoom != null) {
            customConfig = formatLiveRoom.getCustomConfig();
        } else {
            customConfig = null;
        }
        formatLiveMessageUI.initCustomConfig(context, customConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        final FormatLivePlayInfo formatLivePlayInfo = (FormatLivePlayInfo) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (formatLivePlayInfo != null) {
            final FormatLiveMiniPlayUI formatLiveMiniPlayUI = (FormatLiveMiniPlayUI) aLambdaS521S0200000_49.l1;
            final C2277931DzA c2277931DzA = (C2277931DzA) aLambdaS521S0200000_49.l0;
            formatLiveMiniPlayUI.mainHandler.post(new Runnable() { // from class: X.1Dxq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    formatLiveMiniPlayUI.onData(c2277931DzA, formatLivePlayInfo);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        GXLayer it = (GXLayer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GXTemplateInfo.Companion companion = GXTemplateInfo.Companion;
        GXTemplateItem gXTemplateItem = new GXTemplateItem(((GXTemplateItem) aLambdaS521S0200000_49.l1).getContext(), ((GXTemplateItem) aLambdaS521S0200000_49.l1).getBizId(), it.getId());
        gXTemplateItem.setLocal(((GXTemplateItem) aLambdaS521S0200000_49.l1).isLocal());
        gXTemplateItem.setTemplateVersion(((GXTemplateItem) aLambdaS521S0200000_49.l1).getTemplateVersion());
        GXTemplateInfo gXTemplateInfoCreateTemplate = companion.createTemplate(gXTemplateItem);
        if (((GXTemplateInfo) aLambdaS521S0200000_49.l0).getChildren() == null) {
            ((GXTemplateInfo) aLambdaS521S0200000_49.l0).setChildren(new ArrayList());
        }
        List<GXTemplateInfo> children = ((GXTemplateInfo) aLambdaS521S0200000_49.l0).getChildren();
        if (children != null) {
            children.add(gXTemplateInfoCreateTemplate);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() == 0) {
            C2269391DlO c2269391DlO = (C2269391DlO) aLambdaS521S0200000_49.l0;
            C1029870cnW.LIZIZ(c2269391DlO.LIZ, c2269391DlO.LIZJ);
        } else {
            Context context = ((C2269391DlO) aLambdaS521S0200000_49.l0).LIZ;
            Uri uri = Uri.parse(it);
            Intrinsics.checkNotNull(uri);
            SmartRouter.buildRoute(context, C1029870cnW.LIZ(uri)).open();
        }
        AbstractSchemaFromDolphin abstractSchemaFromDolphin = (AbstractSchemaFromDolphin) aLambdaS521S0200000_49.l1;
        Function0<Unit> function0 = ((C2269391DlO) aLambdaS521S0200000_49.l0).LJFF;
        abstractSchemaFromDolphin.getClass();
        AbstractSchemaFromDolphin.LIZJ(function0);
        DialogFragment dialogFragment = (DialogFragment) ((AbstractSchemaFromDolphin) aLambdaS521S0200000_49.l1).LJIIJ.getValue();
        if (dialogFragment.isAdded() && !dialogFragment.isRemoving()) {
            dialogFragment.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        C2282891EHc c2282891EHc;
        String str;
        C2282901EHd c2282901EHd;
        Boolean bool = (Boolean) obj;
        for (Pair pair : (Pair[]) aLambdaS521S0200000_49.l0) {
            C2282901EHd c2282901EHd2 = (C2282901EHd) pair.getSecond();
            c2282901EHd2.LIZIZ.cancel();
            ViewExtensionsKt.makeGone(c2282901EHd2.LIZ);
        }
        if (bool.booleanValue() && (c2282891EHc = (C2282891EHc) ((InterfaceC2282881EHb) ((TeenRoundRectEditText) aLambdaS521S0200000_49.l1).c.LIZ.getValue())) != null && (str = c2282891EHc.LIZ) != null) {
            Pair pair2 = (Pair) ArraysKt___ArraysKt.getOrNull((Pair[]) aLambdaS521S0200000_49.l0, str.length());
            if (pair2 != null && (c2282901EHd = (C2282901EHd) pair2.getSecond()) != null) {
                ViewExtensionsKt.LJIIIIZZ(c2282901EHd.LIZ);
                c2282901EHd.LIZIZ.start();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        C409270FuU c409270FuU = (C409270FuU) obj;
        if (c409270FuU != null) {
            C2286011ETc c2286011ETcLIZ = C1ETY.LIZ(false);
            List<AbstractC2285991ETa> listYk1 = ((C1ETU) aLambdaS521S0200000_49.l1).Yk1(c409270FuU.LIZIZ(), c409270FuU.LIZ(), 0, c2286011ETcLIZ);
            if (listYk1.isEmpty()) {
                ((C1ETU) aLambdaS521S0200000_49.l1).Zk1((C2286031ETe) aLambdaS521S0200000_49.l0);
            } else {
                ((C1ETU) aLambdaS521S0200000_49.l1).a.LIZLLL((C2286031ETe) aLambdaS521S0200000_49.l0, listYk1, c2286011ETcLIZ);
            }
        } else {
            ((C1ETU) aLambdaS521S0200000_49.l1).Zk1((C2286031ETe) aLambdaS521S0200000_49.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        C409270FuU c409270FuU = (C409270FuU) obj;
        if (c409270FuU != null) {
            C2286011ETc c2286011ETc = new C2286011ETc(new C1919850zwy(true, false, 4));
            List<AbstractC2285991ETa> listYk1 = ((C1ETU) aLambdaS521S0200000_49.l1).Yk1(c409270FuU.LIZIZ(), c409270FuU.LIZ(), 2, c2286011ETc);
            if (listYk1.isEmpty()) {
                ((C1ETU) aLambdaS521S0200000_49.l1).Zk1((C2286031ETe) aLambdaS521S0200000_49.l0);
            } else {
                ((C1ETU) aLambdaS521S0200000_49.l1).a.LIZLLL((C2286031ETe) aLambdaS521S0200000_49.l0, listYk1, c2286011ETc);
            }
        } else {
            ((C1ETU) aLambdaS521S0200000_49.l1).Zk1((C2286031ETe) aLambdaS521S0200000_49.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$29(kotlin.jvm.internal.ALambdaS521S0200000_49 r7, java.lang.Object r8) {
        /*
            r4 = r8
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            java.lang.String r0 = "guideRoot"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideConfig r1 = (com.ss.android.ugc.aweme.feed.older_guide.OlderGuideConfig) r1
            java.lang.Object r0 = r7.l1
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            X.1Dxh r0 = (X.C2277021Dxh) r0
            android.view.View r3 = r0.c
            java.lang.String r0 = "guideConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r2 = r1.type()
            int r1 = r2.hashCode()
            r0 = 2336663(0x23a797, float:3.274362E-39)
            if (r1 == r0) goto L63
            r0 = 408556937(0x185a1589, float:2.8186712E-24)
            if (r1 == r0) goto L4e
            r0 = 1668381247(0x63717a3f, float:4.454474E21)
            if (r1 != r0) goto L78
            java.lang.String r0 = "COMMENT"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L78
            r5 = 2131370069(0x7f0a2055, float:1.8360134E38)
            r6 = 2131370102(0x7f0a2076, float:1.8360201E38)
            r7 = 4630826316843712512(0x4044000000000000, double:40.0)
            boolean r0 = X.C05Z1.LIZIZ(r3, r4, r5, r6, r7)
        L49:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L4e:
            java.lang.String r0 = "PROFILE"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L78
            r5 = 2131411561(0x7f0ac269, float:1.844429E38)
            r6 = 2131365289(0x7f0a0da9, float:1.835044E38)
            r7 = 4628574517030027264(0x403c000000000000, double:28.0)
            boolean r0 = X.C05Z1.LIZIZ(r3, r4, r5, r6, r7)
            goto L49
        L63:
            java.lang.String r0 = "LIKE"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L78
            r5 = 2131372990(0x7f0a2bbe, float:1.8366059E38)
            r6 = 2131373014(0x7f0a2bd6, float:1.8366107E38)
            r7 = 4628574517030027264(0x403c000000000000, double:28.0)
            boolean r0 = X.C05Z1.LIZIZ(r3, r4, r5, r6, r7)
            goto L49
        L78:
            r0 = 0
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS521S0200000_49.invoke$29(kotlin.jvm.internal.ALambdaS521S0200000_49, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        List<Aweme> arrayList;
        boolean z;
        PoiStreetFeedsState setState = (PoiStreetFeedsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<Aweme> awemeList = setState.getAwemeList();
        if (awemeList == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) awemeList)) == null) {
            arrayList = new ArrayList<>();
        }
        PoiStreetFeedsViewModel poiStreetFeedsViewModel = (PoiStreetFeedsViewModel) aLambdaS521S0200000_49.l1;
        List<Aweme> listLJ = ((C408330Fsy) aLambdaS521S0200000_49.l0).LJ();
        LogPbBean logPbBeanLIZJ = ((C408330Fsy) aLambdaS521S0200000_49.l0).LIZJ();
        poiStreetFeedsViewModel.getClass();
        PoiStreetFeedsViewModel.Yk1(logPbBeanLIZJ, arrayList, listLJ);
        if (((C408330Fsy) aLambdaS521S0200000_49.l0).LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        return setState.copy(z, arrayList, ((C408330Fsy) aLambdaS521S0200000_49.l0).LIZLLL(), setState.refreshListener, new C0DWP(""));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        PoiStreetFeedsState setState = (PoiStreetFeedsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C408330Fsy c408330Fsy = (C408330Fsy) aLambdaS521S0200000_49.l0;
        if (c408330Fsy != null && c408330Fsy.LIZ() == 0) {
            ArrayList arrayList = new ArrayList();
            PoiStreetFeedsViewModel poiStreetFeedsViewModel = (PoiStreetFeedsViewModel) aLambdaS521S0200000_49.l1;
            List<Aweme> listLJ = ((C408330Fsy) aLambdaS521S0200000_49.l0).LJ();
            LogPbBean logPbBeanLIZJ = ((C408330Fsy) aLambdaS521S0200000_49.l0).LIZJ();
            poiStreetFeedsViewModel.getClass();
            PoiStreetFeedsViewModel.Yk1(logPbBeanLIZJ, arrayList, listLJ);
            boolean z = true;
            if (((C408330Fsy) aLambdaS521S0200000_49.l0).LIZIZ() != 1) {
                z = false;
            }
            return setState.copy(z, ((C408330Fsy) aLambdaS521S0200000_49.l0).LJ(), ((C408330Fsy) aLambdaS521S0200000_49.l0).LIZLLL(), new C0DWP(""), setState.loadMoreListener);
        }
        return setState.copy(setState.hasMore, setState.awemeList, setState.pageViewCount, new C0DWN(new Throwable()), setState.loadMoreListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        boolean z;
        ProductionViewModel productionViewModel = ((PreviewRootScene) aLambdaS521S0200000_49.l1).a;
        ProductionViewModel productionViewModel2 = null;
        if (productionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel = null;
        }
        int iZk1 = productionViewModel.Zk1();
        ((C0BD5) aLambdaS521S0200000_49.l0).LLLLIL(iZk1);
        if (iZk1 >= 0) {
            ProductionViewModel productionViewModel3 = ((PreviewRootScene) aLambdaS521S0200000_49.l1).a;
            if (productionViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                productionViewModel3 = null;
            }
            if (iZk1 < productionViewModel3.al1().LIZIZ.size()) {
                ((PreviewRootScene) aLambdaS521S0200000_49.l1).LLJJIJIIJIL().getSelectRecyclerView().scrollToPosition(iZk1);
            }
        }
        VideoMixedView videoMixedViewLLJJIJIIJIL = ((PreviewRootScene) aLambdaS521S0200000_49.l1).LLJJIJIIJIL();
        ProductionViewModel productionViewModel4 = ((PreviewRootScene) aLambdaS521S0200000_49.l1).a;
        if (productionViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            productionViewModel2 = productionViewModel4;
        }
        int size = productionViewModel2.al1().LIZIZ.size();
        if (iZk1 > -1) {
            z = true;
        } else {
            z = false;
        }
        videoMixedViewLLJJIJIIJIL.LIZ(size, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecordToolbarRootComponent recordToolbarRootComponent = (RecordToolbarRootComponent) it;
        RecordIconsRotateAnimComponent recordIconsRotateAnimComponent = (RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1;
        if (recordIconsRotateAnimComponent.a.LJIILJJIL(InterfaceC688630Qt0.class) == null) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordIconsRotateAnimApiComponent -> dependent components are ready");
            RecordIconsRotateAnimComponent.z0((RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1, null, null, recordToolbarRootComponent, (RecordDockBarSlotComponent) aLambdaS521S0200000_49.l0, 2);
        } else if (recordIconsRotateAnimComponent.a.LIZLLL(InterfaceC688630Qt0.class)) {
            recordIconsRotateAnimComponent.whenReadyOrThrowInternal(recordIconsRotateAnimComponent.a, InterfaceC688630Qt0.class, new ALambdaS271S0300000_49((RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1, recordToolbarRootComponent, (RecordDockBarSlotComponent) aLambdaS521S0200000_49.l0, 14));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecordToolbarRootComponent recordToolbarRootComponent = (RecordToolbarRootComponent) it;
        RecordIconsRotateAnimComponent recordIconsRotateAnimComponent = (RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1;
        if (recordIconsRotateAnimComponent.a.LJIILJJIL(InterfaceC688630Qt0.class) == null) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordIconsRotateAnimApiComponent -> dependent components are ready");
            RecordIconsRotateAnimComponent.z0((RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1, null, (C682140QiX) aLambdaS521S0200000_49.l0, recordToolbarRootComponent, null, 8);
        } else if (recordIconsRotateAnimComponent.a.LIZLLL(InterfaceC688630Qt0.class)) {
            recordIconsRotateAnimComponent.whenReadyOrThrowInternal(recordIconsRotateAnimComponent.a, InterfaceC688630Qt0.class, new ALambdaS271S0300000_49((RecordIconsRotateAnimComponent) aLambdaS521S0200000_49.l1, (C682140QiX) aLambdaS521S0200000_49.l0, recordToolbarRootComponent, 15));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Throwable th = (Throwable) obj;
        String message = th.getMessage();
        String str = "";
        if (message == null) {
            message = "";
        }
        ALogger.e("FormatLivePromotionCardLogic", message);
        FormatLivePromotionCardLogic formatLivePromotionCardLogic = (FormatLivePromotionCardLogic) aLambdaS521S0200000_49.l1;
        C2277461DyP c2277461DyP = (C2277461DyP) aLambdaS521S0200000_49.l0;
        Intrinsics.checkNotNull(th);
        int iLIZ = C21237017wz.LIZ(th);
        String message2 = th.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        formatLivePromotionCardLogic.mobPromoteCardShowFail(c2277461DyP, iLIZ, message2);
        FormatLiveLogServiceLogic logServiceLogic = ((FormatLivePromotionCardLogic) aLambdaS521S0200000_49.l1).getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/window/product");
            linkedHashMap.put("error_code", String.valueOf(C21237017wz.LIZ(th)));
            String message3 = th.getMessage();
            if (message3 != null) {
                str = message3;
            }
            linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, str);
            linkedHashMap.put("status", "0");
            logServiceLogic.LJIJI("format_live_tech_request_common_fail", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        Integer numValueOf;
        C1E4A c1e4a;
        LinkSpeechRecognizer linkSpeechRecognizer = (LinkSpeechRecognizer) aLambdaS521S0200000_49.l1;
        C1E4B c1e4b = (C1E4B) aLambdaS521S0200000_49.l0;
        linkSpeechRecognizer.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCheckTask，isSpeechRecognizing: ");
        sb.append(linkSpeechRecognizer.LJJ);
        sb.append(", similarity: ");
        C1E4A c1e4a2 = linkSpeechRecognizer.LJIILL;
        if (c1e4a2 != null) {
            numValueOf = Integer.valueOf(c1e4a2.LJFF);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        if (linkSpeechRecognizer.LJJ && linkSpeechRecognizer.LIZLLL != null && linkSpeechRecognizer.LIZJ != null && KtvSettingHelper.LJIL().LJIIJ() && ((c1e4a = linkSpeechRecognizer.LJIILL) == null || c1e4a.LJFF < KtvSettingHelper.LJIL().LJIILJJIL())) {
            linkSpeechRecognizer.LJI(linkSpeechRecognizer.LIZLLL, linkSpeechRecognizer.LIZJ, new C1E4B(0L, null, true, c1e4b.LIZLLL, c1e4b.LJ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) throws NumberFormatException {
        GridLayoutManager gridLayoutManager;
        final DrawerFeedPreviewHelper drawerFeedPreviewHelper;
        RecyclerView recyclerView;
        final C285890B2i c285890B2i = (C285890B2i) obj;
        String str = (String) C04SE.LIZ().get("play_type");
        if (str != null) {
            int i = Integer.parseInt(str);
            if (i != 1) {
                if (i == 2) {
                    DrawerFeedPreviewHelper drawerFeedPreviewHelper2 = (DrawerFeedPreviewHelper) aLambdaS521S0200000_49.l1;
                    int[] iArr = drawerFeedPreviewHelper2.LIZ;
                    if (iArr == null) {
                        drawerFeedPreviewHelper2.LIZLLL();
                    } else if (c285890B2i.LIZIZ <= ArraysKt___ArraysKt.last(iArr) && (recyclerView = (drawerFeedPreviewHelper = (DrawerFeedPreviewHelper) aLambdaS521S0200000_49.l1).LIZIZ) != null) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1EO1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                drawerFeedPreviewHelper.LIZJ();
                                drawerFeedPreviewHelper.LIZLLL();
                            }
                        }, 300L);
                    }
                }
            } else {
                DrawerFeedPreviewHelper drawerFeedPreviewHelper3 = (DrawerFeedPreviewHelper) aLambdaS521S0200000_49.l1;
                int[] iArr2 = drawerFeedPreviewHelper3.LIZ;
                if (iArr2 == null) {
                    drawerFeedPreviewHelper3.LIZLLL();
                } else if (c285890B2i.LIZIZ <= ArraysKt___ArraysKt.last(iArr2)) {
                    RecyclerView recyclerView2 = ((DrawerFeedPreviewHelper) aLambdaS521S0200000_49.l1).LIZIZ;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    }
                    if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                        final int spanIndex = gridLayoutManager.getSpanSizeLookup().getSpanIndex(c285890B2i.LIZIZ, gridLayoutManager.getSpanCount());
                        final DrawerFeedPreviewHelper drawerFeedPreviewHelper4 = (DrawerFeedPreviewHelper) aLambdaS521S0200000_49.l1;
                        RecyclerView recyclerView3 = drawerFeedPreviewHelper4.LIZIZ;
                        if (recyclerView3 != null) {
                            final RecyclerView recyclerView4 = (RecyclerView) aLambdaS521S0200000_49.l0;
                            TimonTransmit.android_view_View_postDelayed(recyclerView3, new Runnable() { // from class: X.1EO6
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1EO8 c1eo8;
                                    drawerFeedPreviewHelper4.LIZJ();
                                    int iLIZ = drawerFeedPreviewHelper4.LIZ();
                                    if (iLIZ < 0) {
                                        return;
                                    }
                                    if (spanIndex == 0 && c285890B2i.LIZ) {
                                        iLIZ++;
                                    }
                                    Object objFindViewHolderForAdapterPosition = recyclerView4.findViewHolderForAdapterPosition(iLIZ);
                                    if ((objFindViewHolderForAdapterPosition instanceof C1EO8) && (c1eo8 = (C1EO8) objFindViewHolderForAdapterPosition) != null && c1eo8.fg()) {
                                        c1eo8.play();
                                    }
                                    drawerFeedPreviewHelper4.LIZ = new int[]{iLIZ};
                                }
                            }, 300L);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        String strLIZ;
        Float fLIZJ;
        boolean z;
        C20591915b8 c20591915b8LIZLLL;
        C20591915b8 c20591915b8LIZIZ;
        C20591915b8 c20591915b8LJFF;
        C20591915b8 c20591915b8LJ;
        int iIntValue;
        C20591915b8 c20591915b8LJFF2;
        Integer numLIZIZ;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2286201ETv c2286201ETv = (C2286201ETv) aLambdaS521S0200000_49.l0;
        if (c2286201ETv == null || (strLIZ = c2286201ETv.LIZ()) == null) {
            strLIZ = "#FFFFFF";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
        it.setPriceTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        it.setPrefixTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        it.setSuffixTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        it.setStrikeThroughColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        C2286201ETv c2286201ETv2 = (C2286201ETv) aLambdaS521S0200000_49.l0;
        C20591915b8 c20591915b8LJI = null;
        if (c2286201ETv2 != null) {
            fLIZJ = c2286201ETv2.LIZJ();
        } else {
            fLIZJ = null;
        }
        if (fLIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        it.setAutoResize(z);
        ECLivePriceLabel eCLivePriceLabel = (ECLivePriceLabel) aLambdaS521S0200000_49.l1;
        C2286201ETv c2286201ETv3 = (C2286201ETv) aLambdaS521S0200000_49.l0;
        if (c2286201ETv3 != null) {
            c20591915b8LIZLLL = c2286201ETv3.LIZLLL();
        } else {
            c20591915b8LIZLLL = null;
        }
        eCLivePriceLabel.getClass();
        float fLJIILLIIL = ECLivePriceLabel.LJIILLIIL(c20591915b8LIZLLL);
        ECLivePriceLabel eCLivePriceLabel2 = (ECLivePriceLabel) aLambdaS521S0200000_49.l1;
        C2286201ETv c2286201ETv4 = (C2286201ETv) aLambdaS521S0200000_49.l0;
        if (c2286201ETv4 != null) {
            c20591915b8LIZIZ = c2286201ETv4.LIZIZ();
        } else {
            c20591915b8LIZIZ = null;
        }
        eCLivePriceLabel2.getClass();
        float fLJIILLIIL2 = ECLivePriceLabel.LJIILLIIL(c20591915b8LIZIZ);
        ECLivePriceLabel eCLivePriceLabel3 = (ECLivePriceLabel) aLambdaS521S0200000_49.l1;
        C2286201ETv c2286201ETv5 = (C2286201ETv) aLambdaS521S0200000_49.l0;
        if (c2286201ETv5 != null) {
            c20591915b8LJFF = c2286201ETv5.LJFF();
        } else {
            c20591915b8LJFF = null;
        }
        eCLivePriceLabel3.getClass();
        float fLJIILLIIL3 = ECLivePriceLabel.LJIILLIIL(c20591915b8LJFF);
        ECLivePriceLabel eCLivePriceLabel4 = (ECLivePriceLabel) aLambdaS521S0200000_49.l1;
        C2286201ETv c2286201ETv6 = (C2286201ETv) aLambdaS521S0200000_49.l0;
        if (c2286201ETv6 != null) {
            c20591915b8LJ = c2286201ETv6.LJ();
        } else {
            c20591915b8LJ = null;
        }
        eCLivePriceLabel4.getClass();
        float fLJIILLIIL4 = ECLivePriceLabel.LJIILLIIL(c20591915b8LJ);
        ECLivePriceLabel eCLivePriceLabel5 = (ECLivePriceLabel) aLambdaS521S0200000_49.l1;
        C2286201ETv c2286201ETv7 = (C2286201ETv) aLambdaS521S0200000_49.l0;
        if (c2286201ETv7 != null) {
            c20591915b8LJI = c2286201ETv7.LJI();
        }
        eCLivePriceLabel5.getClass();
        float fLJIILLIIL5 = ECLivePriceLabel.LJIILLIIL(c20591915b8LJI);
        it.setPrefixTextSizeRatio(fLJIILLIIL / fLJIILLIIL3);
        it.setYuanSymbolTextSizeRatio(fLJIILLIIL2 / fLJIILLIIL3);
        it.setBasePriceTextSize(CJPayBasicExtensionKt.dp(fLJIILLIIL3));
        it.setPriceDecimalTextSizeRatio(fLJIILLIIL4 / fLJIILLIIL3);
        it.setSuffixTextSizeRatio(fLJIILLIIL5 / fLJIILLIIL3);
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        C2286201ETv c2286201ETv8 = (C2286201ETv) aLambdaS521S0200000_49.l0;
        if (c2286201ETv8 != null && (c20591915b8LJFF2 = c2286201ETv8.LJFF()) != null && (numLIZIZ = c20591915b8LJFF2.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 400;
        }
        it.setPriceTypeface(ECFontHelper.LIZIZ("DouyinNumberABC", iIntValue, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        MusicChartResult.ResultMsg resultMsg;
        String strRelease;
        BaseResponse baseResponse;
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNull(t2);
        MusicLoggerUtil.LJJJJ("load_more_error", t2);
        MusicChartSessionCache musicChartSessionCache = (MusicChartSessionCache) aLambdaS521S0200000_49.l1;
        InterfaceC2281931EDk interfaceC2281931EDk = (InterfaceC2281931EDk) aLambdaS521S0200000_49.l0;
        musicChartSessionCache.getClass();
        Intrinsics.checkNotNullParameter(t2, "t");
        if (t2 instanceof ApiServerException) {
            resultMsg = MusicChartResult.ResultMsg.NETWORK_FAILED;
            StringBuilder sb = new StringBuilder("exception occurs while requesting ");
            sb.append(t2.getClass().getSimpleName());
            sb.append(": ");
            Object rawResponse = ((ApiServerException) t2).getRawResponse();
            if ((rawResponse instanceof BaseResponse) && (baseResponse = (BaseResponse) rawResponse) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("status:");
                sb2.append(baseResponse.error_code);
                sb2.append(", msg:");
                sb2.append(baseResponse.status_msg);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = null;
            }
            sb.append(strRelease);
            resultMsg.setMsg(sb.toString());
        } else {
            resultMsg = MusicChartResult.ResultMsg.CLIENT_EXCEPTION;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("client exception occurs ");
            sb3.append(t2.getClass().getSimpleName());
            sb3.append(": ");
            sb3.append(t2.getMessage());
            resultMsg.setMsg(StringBuilderCache.release(sb3));
        }
        if (interfaceC2281931EDk instanceof InterfaceC2281961EDn) {
            interfaceC2281931EDk.onLoadMore(new MusicChartResult(resultMsg, null));
        } else if (interfaceC2281931EDk instanceof InterfaceC2281981EDp) {
            interfaceC2281931EDk.onLoadMore(new C2281891EDg(CollectionsKt__CollectionsKt.emptyList(), true, false, resultMsg.getMsg(), 4));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS521S0200000_49 r7, java.lang.Object r8) {
        /*
            X.04qB r8 = (X.C1263204qB) r8
            java.lang.String r0 = "selected"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.LIZ
            com.bytedance.android.format.live.preview.interaction.FormatLivePopupItemId r0 = com.bytedance.android.format.live.preview.interaction.FormatLivePopupItemId.DELETE
            int r0 = r0.getId()
            if (r1 != r0) goto L88
            kotlin.jvm.internal.Ref$LongRef r6 = new kotlin.jvm.internal.Ref$LongRef
            r6.<init>()
            java.lang.Object r0 = r7.l1
            com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI r0 = (com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI) r0
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic r0 = r0.getFormatLiveServiceLogic()
            X.1DzA r0 = r0.c
            if (r0 == 0) goto L8b
            X.04Zy r0 = r0.pl1()
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.format.model.FormatLiveRoom r0 = (com.bytedance.android.format.model.FormatLiveRoom) r0
            if (r0 == 0) goto L8b
            com.bytedance.android.format.model.FormatLiveRoom$AvatarInfo r0 = r0.getAvatarInfo()
            if (r0 == 0) goto L8b
            long r0 = r0.getAvatarUid()
        L3a:
            r6.element = r0
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            java.lang.Object r0 = r7.l1
            com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI r0 = (com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI) r0
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic r0 = r0.getFormatLiveServiceLogic()
            X.1DzA r0 = r0.c
            if (r0 == 0) goto L5e
            X.06eo r0 = r0.zl1()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L60
        L5e:
            java.lang.String r0 = ""
        L60:
            r4.element = r0
            java.lang.Object r3 = r7.l1
            com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI r3 = (com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI) r3
            java.lang.Object r0 = r7.l0
            android.view.View r0 = (android.view.View) r0
            android.content.Context r2 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI$onViewCreated$1$popup$1$1 r1 = new com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI$onViewCreated$1$popup$1$1
            java.lang.Object r0 = r7.l1
            com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI r0 = (com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI) r0
            r1.<init>()
            r3.showDeleteConfirmDialog(r2, r1)
            java.lang.Object r1 = r7.l1
            com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI r1 = (com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI) r1
            java.lang.String r0 = "delete"
            r1.mobClickEvent(r0)
        L88:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8b:
            r0 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS521S0200000_49.invoke$4(kotlin.jvm.internal.ALambdaS521S0200000_49, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS521S0200000_49 aLambdaS521S0200000_49, Object obj) {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        long jLIZJ;
        Long lValueOf;
        C2277641Dyh c2277641Dyh;
        C2277641Dyh c2277641Dyh2;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        FormatLiveServiceLogic liveServiceLogic = ((FormatLiveEditToolsLogic) aLambdaS521S0200000_49.l1).getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && value.getTaskType() == 4) {
            if (abstractC1443570nYm != null && (c2277641Dyh2 = (C2277641Dyh) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
                jLIZJ = c2277641Dyh2.LIZJ();
            } else {
                jLIZJ = 0;
            }
            SingleSong curSelectMusic = null;
            if (jLIZJ > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkFirstSongId:");
                if (abstractC1443570nYm != null && (c2277641Dyh = (C2277641Dyh) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
                    lValueOf = Long.valueOf(c2277641Dyh.LIZJ());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
                Function1 function1 = (Function1) aLambdaS521S0200000_49.l0;
                IFormatLiveMusicPanelApi musicPanelService = ((FormatLiveEditToolsLogic) aLambdaS521S0200000_49.l1).getMusicPanelService();
                if (musicPanelService != null) {
                    curSelectMusic = musicPanelService.getCurSelectMusic();
                }
                function1.invoke(curSelectMusic);
            } else {
                ((Function1) aLambdaS521S0200000_49.l0).invoke(null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.jvm.internal.ALambdaS521S0200000_49] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS521S0200000_49 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS521S0200000_49.invoke$18(kotlin.jvm.internal.ALambdaS521S0200000_49, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS521S0200000_49 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS521S0200000_49.invoke$24(kotlin.jvm.internal.ALambdaS521S0200000_49, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(VideoMixedView videoMixedView, CanSelectOpenVideoFragment canSelectOpenVideoFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoMixedView;
        this.l1 = canSelectOpenVideoFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS521S0200000_49(Pair[] pairArr, Pair<TextView, C2282901EHd>[] pairArr2, TeenRoundRectEditText teenRoundRectEditText) {
        super(1);
        this.$t = teenRoundRectEditText;
        this.l0 = pairArr;
        this.l1 = pairArr2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C2269391DlO c2269391DlO, AbstractSchemaFromDolphin abstractSchemaFromDolphin, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2269391DlO;
        this.l1 = abstractSchemaFromDolphin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(Bundle bundle, FormatLiveFragment formatLiveFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = formatLiveFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C1GQ6 c1gq6, NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1gq6;
        this.l1 = newLiveDrawerEntranceWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(Ref.IntRef intRef, SpeechRecognizer speechRecognizer, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = speechRecognizer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(OlderGuideConfig olderGuideConfig, LifecycleOwner lifecycleOwner, int i) {
        super(1);
        this.$t = i;
        this.l0 = olderGuideConfig;
        this.l1 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(C1GQ6 c1gq6, LiveDrawerEntranceCommonWidget liveDrawerEntranceCommonWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1gq6;
        this.l1 = liveDrawerEntranceCommonWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS521S0200000_49(Ref.IntRef intRef, LinkSpeechRecognizer linkSpeechRecognizer, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = linkSpeechRecognizer;
    }
}
