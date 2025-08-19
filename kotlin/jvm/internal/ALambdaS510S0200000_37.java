package kotlin.jvm.internal;

import X.AbstractC1895190zJC;
import X.AbstractC1910230zhS;
import X.AbstractC1910420zhl;
import X.C02A9;
import X.C041T;
import X.C091P;
import X.C0R93;
import X.C0SG4;
import X.C0U81;
import X.C0UA5;
import X.C0W7D;
import X.C1015720cQh;
import X.C1050390dKc;
import X.C120I;
import X.C163D;
import X.C1740710vI2;
import X.C1776250wDM;
import X.C1869320ydT;
import X.C1869800yeF;
import X.C1870760yfn;
import X.C1870780yfp;
import X.C1870960yg7;
import X.C1871700yhJ;
import X.C1876970ypo;
import X.C1881890yxk;
import X.C1882530yym;
import X.C1882620yyv;
import X.C1882910yzO;
import X.C1886380z4z;
import X.C1897960zNf;
import X.C1898100zNt;
import X.C1898110zNu;
import X.C1898200zO3;
import X.C1898240zO7;
import X.C1898260zO9;
import X.C1900570zRs;
import X.C1900580zRt;
import X.C1906430zbK;
import X.C1906790zbu;
import X.C1907110zcQ;
import X.C1907120zcR;
import X.C1907340zcn;
import X.C1908480zed;
import X.C1908530zei;
import X.C1909560zgN;
import X.C1909570zgO;
import X.C1909660zgX;
import X.C1910030zh8;
import X.C1910050zhA;
import X.C1910190zhO;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C1910390zhi;
import X.C1912220zkf;
import X.C1914530zoO;
import X.C1915790zqQ;
import X.C1916020zqn;
import X.C1916030zqo;
import X.C1916160zr1;
import X.C1916580zrh;
import X.C1916670zrq;
import X.C1916720zrv;
import X.C1916780zs1;
import X.C1917160zsd;
import X.C1G59;
import X.C1IWJ;
import X.C1IWM;
import X.C2122108Cy;
import X.C2226408h9;
import X.C2401111IsM;
import X.C409650Fv6;
import X.C432510Gqs;
import X.C433200Grz;
import X.C500380Jd3;
import X.C731830SgU;
import X.C756970Tfw;
import X.InterfaceC1101350eeo;
import X.InterfaceC1877430yqY;
import X.InterfaceC1879520ytv;
import X.InterfaceC1882700yz3;
import X.InterfaceC1886370z4y;
import X.InterfaceC1900680zS3;
import X.InterfaceC1913920znP;
import X.InterfaceC1914000znX;
import X.InterfaceC1915860zqX;
import X.InterfaceC1915970zqi;
import X.InterfaceC1918100zu9;
import X.InterfaceC741680SwN;
import X.RunnableC1911210zj2;
import Y.AFunctionS469S0100000_37;
import Y.AOSubscribeS199S0300000_37;
import Y.AObserverS267S0100000_37;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.text.style.StyleSpan;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphoto.onekey.OneKeySchedulerImpl;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.util.touch_delegate.SlcHackTouchDelegate;
import com.bytedance.android.ecom.arch.slice.render.util.touch_delegate.SlcTouchDelegateHelper;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.liveinteract.animation.InteractFlyMicAnimationTask;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.live.profit.format.voicechat.view.CircleProgressView;
import com.bytedance.android.live.profit.format.voicechat.view.VoiceChatAvatarView;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.uikit.flowlayout.FlowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.extractor.SingleFrameFeatureExtractor;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.creationkit.jni.NPTTSSlotInfo;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.DitoItemDecoration;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.log.error.STYLE_BIND_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.STYLE_IMAGE_CREATE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoFpsPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoPresetSizePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoStickPlugin;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateFrom;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.pdp.mob.GoodsDetailNoActionPlugin;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.FontFace;
import com.bytedance.locallife.tempo2.node.FontResource;
import com.bytedance.locallife.tempo2.pipeline.task.ProtoTreeTaskKt;
import com.bytedance.locallife.tempo2.view.css.Css;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.widget.WeightedStyleSpan;
import com.bytedance.locallife.tempo2.widget.span.AbsoluteSizeSpanWithScale;
import com.bytedance.locallife.tempo2.widget.span.CustomTypefaceSpan;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.node.InpaintingUploadResourceTask;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.collect.PoiCollectRequest;
import com.ss.android.ugc.aweme.collect.setting.PoiCollectPageLocationSetting;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dito.performance.DitoComponentPerformancePlugin;
import com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView;
import com.ss.android.ugc.aweme.poi.bean.PoiCdnFontConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ugc.ui.PoiUgcImpressionItemView;
import com.ss.android.ugc.aweme.poi.ugc.ui.PoiUgcTagItemView;
import com.ss.android.ugc.aweme.poi.ui.detail.PoiUgcCommentTagLayout;
import com.ss.android.ugc.aweme.poi.ui.detail.component.SmartHorizontalScrollView;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer;
import com.ss.android.ugc.aweme.servicimpl.binding.MaterialBindingServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerUIComponent;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter;
import com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.text2.aitext.AiTextStickerTask;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditMob;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.prepublish.ImageGroupPrePublishComponent;
import com.ss.android.ugc.aweme.tools.infini.prepublish.SingleVideoPrePublishComponent;
import com.ss.android.ugc.aweme.tools.infini.prepublish.SlidesPrePublishComponent;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.DataRequestManager;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionRecommend;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailIDitoApiRequestBizWrapper;
import com.ss.android.ugc.aweme.trade.goods.settings.GoodsOptVsync;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateRepository;
import com.ss.ugc.aweme.AiTextStickerResult;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS510S0200000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C2226408h9 c2226408h9, PoiUgcImpressionItemView poiUgcImpressionItemView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2226408h9;
        this.l1 = poiUgcImpressionItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C2226408h9 c2226408h9, PoiUgcTagItemView poiUgcTagItemView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2226408h9;
        this.l1 = poiUgcTagItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C0R93 c0r93, InpaintingUploadResourceTask inpaintingUploadResourceTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0r93;
        this.l1 = inpaintingUploadResourceTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C756970Tfw c756970Tfw, C1882910yzO c1882910yzO, int i) {
        super(1);
        this.$t = i;
        this.l1 = c756970Tfw;
        this.l0 = c1882910yzO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C1050390dKc c1050390dKc, SearchGifViewHolder searchGifViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1050390dKc;
        this.l1 = searchGifViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InterfaceC1877430yqY interfaceC1877430yqY, SimpleDraweeView simpleDraweeView, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1877430yqY;
        this.l1 = simpleDraweeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InterfaceC1879520ytv interfaceC1879520ytv, AVMusic aVMusic, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1879520ytv;
        this.l0 = aVMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(C1886380z4z c1886380z4z, C1886380z4z c1886380z4z2, Function1<? super InterfaceC1886370z4y, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c1886380z4z;
        this.l0 = c1886380z4z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C1900580zRt c1900580zRt, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1900580zRt;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InterfaceC1900680zS3 interfaceC1900680zS3, CXStickPointMusic cXStickPointMusic, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1900680zS3;
        this.l0 = cXStickPointMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C1910030zh8 c1910030zh8, DitoViewModel ditoViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1910030zh8;
        this.l1 = ditoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C1910050zhA c1910050zhA, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1910050zhA;
        this.l1 = ditoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(C1910190zhO c1910190zhO, C1910190zhO c1910190zhO2, BaseDitoModel<?> baseDitoModel) {
        super(1);
        this.$t = baseDitoModel;
        this.l1 = c1910190zhO;
        this.l0 = c1910190zhO2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(AbstractC1910230zhS abstractC1910230zhS, AbstractC1910230zhS abstractC1910230zhS2, BaseDitoModel<?> baseDitoModel) {
        super(1);
        this.$t = baseDitoModel;
        this.l1 = abstractC1910230zhS;
        this.l0 = abstractC1910230zhS2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(AbstractC1910420zhl abstractC1910420zhl, AbstractC1910420zhl abstractC1910420zhl2, com.bytedance.locallife.dito.model.BaseDitoModel<?> baseDitoModel) {
        super(1);
        this.$t = baseDitoModel;
        this.l1 = abstractC1910420zhl;
        this.l0 = abstractC1910420zhl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InterfaceC1914000znX interfaceC1914000znX, PoiCdnFontConfig poiCdnFontConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1914000znX;
        this.l1 = poiCdnFontConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(C1914530zoO c1914530zoO, ViewGroup viewGroup, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1914530zoO;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InterfaceC1918100zu9 interfaceC1918100zu9, CubeInternalSchemaModel cubeInternalSchemaModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1918100zu9;
        this.l1 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(ViewGroup viewGroup, C1914530zoO c1914530zoO, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = c1914530zoO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(ViewGroup viewGroup, DitoStickPlugin ditoStickPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = ditoStickPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(ViewGroup viewGroup, com.bytedance.locallife.dito.plugin.DitoStickPlugin ditoStickPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = ditoStickPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(LottieListener lottieListener, LottieListener<LottieComposition> lottieListener2, LottieListener<Throwable> lottieListener3) {
        super(1);
        this.$t = lottieListener3;
        this.l1 = lottieListener;
        this.l0 = lottieListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(SlcHackTouchDelegate slcHackTouchDelegate, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = slcHackTouchDelegate;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(GamePromoteIconLocation gamePromoteIconLocation, GameDetailLynxCard gameDetailLynxCard, int i) {
        super(1);
        this.$t = i;
        this.l0 = gamePromoteIconLocation;
        this.l1 = gameDetailLynxCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InteractFlyMicAnimationTask interactFlyMicAnimationTask, IInteractEmojiAnim iInteractEmojiAnim, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactFlyMicAnimationTask;
        this.l0 = iInteractEmojiAnim;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(VoiceChatAvatarView voiceChatAvatarView, VoiceChatAvatarView voiceChatAvatarView2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = voiceChatAvatarView;
        this.l0 = voiceChatAvatarView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(SingleFrameFeatureExtractor singleFrameFeatureExtractor, ILAImageBuffer iLAImageBuffer, int i) {
        super(1);
        this.$t = i;
        this.l1 = singleFrameFeatureExtractor;
        this.l0 = iLAImageBuffer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(NPTTSSlotInfo nPTTSSlotInfo, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.l1 = nPTTSSlotInfo;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(CubeContainerView cubeContainerView, CubeInternalSchemaModel cubeInternalSchemaModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = cubeContainerView;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(DitoFragment ditoFragment, DitoFragment ditoFragment2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = ditoFragment;
        this.l0 = ditoFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(DitoItemDecoration ditoItemDecoration, DitoItemDecoration ditoItemDecoration2, BaseDitoModel<?> baseDitoModel) {
        super(1);
        this.$t = baseDitoModel;
        this.l1 = ditoItemDecoration;
        this.l0 = ditoItemDecoration2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(DitoPresetSizePlugin ditoPresetSizePlugin, DitoPresetSizePlugin ditoPresetSizePlugin2, Observer<C1909560zgN> observer) {
        super(1);
        this.$t = observer;
        this.l1 = ditoPresetSizePlugin;
        this.l0 = ditoPresetSizePlugin2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView, com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView2, Function1<? super LynxLoadConfig, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = cubeContainerView;
        this.l0 = cubeContainerView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(com.bytedance.locallife.dito.core.DitoItemDecoration ditoItemDecoration, com.bytedance.locallife.dito.core.DitoItemDecoration ditoItemDecoration2, com.bytedance.locallife.dito.model.BaseDitoModel<?> baseDitoModel) {
        super(1);
        this.$t = baseDitoModel;
        this.l1 = ditoItemDecoration;
        this.l0 = ditoItemDecoration2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(GoodsDetailNoActionPlugin goodsDetailNoActionPlugin, Window window, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsDetailNoActionPlugin;
        this.l0 = window;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(PoiDetailBizContainerFragment poiDetailBizContainerFragment, C1909660zgX c1909660zgX, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiDetailBizContainerFragment;
        this.l0 = c1909660zgX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(PoiCollectRequest poiCollectRequest, C1908480zed c1908480zed, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiCollectRequest;
        this.l0 = c1908480zed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(DitoComponentPerformancePlugin ditoComponentPerformancePlugin, C1909560zgN c1909560zgN, int i) {
        super(1);
        this.$t = i;
        this.l1 = ditoComponentPerformancePlugin;
        this.l0 = c1909560zgN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(DitoPagePerformancePlugin ditoPagePerformancePlugin, DitoViewModel ditoViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = ditoPagePerformancePlugin;
        this.l0 = ditoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(PoiUgcCommentHeaderView poiUgcCommentHeaderView, PoiUgcFeedHead poiUgcFeedHead, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiUgcCommentHeaderView;
        this.l0 = poiUgcFeedHead;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(PoiUgcTagItemView poiUgcTagItemView, C2226408h9 c2226408h9, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiUgcTagItemView;
        this.l0 = c2226408h9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(MaterialBindingServiceImpl materialBindingServiceImpl, MaterialBindingServiceImpl materialBindingServiceImpl2, List<? extends IMaterialBindingDataConsumer> list) {
        super(1);
        this.$t = list;
        this.l1 = materialBindingServiceImpl;
        this.l0 = materialBindingServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, CKGenericTemplateModel cKGenericTemplateModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = pixelPlasticAlbumChosenImpl;
        this.l0 = cKGenericTemplateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(ChapterListUIComponent chapterListUIComponent, ChapterDetail chapterDetail, int i) {
        super(1);
        this.$t = i;
        this.l1 = chapterListUIComponent;
        this.l0 = chapterDetail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(CreationData creationData, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InfiniMvDataRouter infiniMvDataRouter, CKGenericTemplateModel cKGenericTemplateModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniMvDataRouter;
        this.l0 = cKGenericTemplateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(TemplateRequestModel templateRequestModel, DefaultGenericTemplateRepository defaultGenericTemplateRepository, int i) {
        super(1);
        this.$t = i;
        this.l0 = templateRequestModel;
        this.l1 = defaultGenericTemplateRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(InfiniSlideLogicComponent infiniSlideLogicComponent, InfiniSlideLogicComponent<C0UA5> infiniSlideLogicComponent2, PixelPlasticContextModel pixelPlasticContextModel) {
        super(1);
        this.$t = pixelPlasticContextModel;
        this.l1 = infiniSlideLogicComponent;
        this.l0 = infiniSlideLogicComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy, AVMusic aVMusic, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniStableMusicBeatStrategy;
        this.l0 = aVMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy, InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = infiniStableMusicBeatStrategy;
        this.l0 = infiniStableMusicBeatStrategy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(ImageGroupPrePublishComponent imageGroupPrePublishComponent, ImageGroupPrePublishComponent imageGroupPrePublishComponent2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = imageGroupPrePublishComponent;
        this.l0 = imageGroupPrePublishComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(SingleVideoPrePublishComponent singleVideoPrePublishComponent, SingleVideoPrePublishComponent singleVideoPrePublishComponent2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = singleVideoPrePublishComponent;
        this.l0 = singleVideoPrePublishComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(SlidesPrePublishComponent slidesPrePublishComponent, SlidesPrePublishComponent slidesPrePublishComponent2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = slidesPrePublishComponent;
        this.l0 = slidesPrePublishComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(DataRequestManager dataRequestManager, InfiniPackData infiniPackData, int i) {
        super(1);
        this.$t = i;
        this.l1 = dataRequestManager;
        this.l0 = infiniPackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(GoodsDetailIDitoApiRequestBizWrapper goodsDetailIDitoApiRequestBizWrapper, C1916780zs1 c1916780zs1, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsDetailIDitoApiRequestBizWrapper;
        this.l0 = c1916780zs1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(com.ss.android.ugc.aweme.trade.goods.mob.GoodsDetailNoActionPlugin goodsDetailNoActionPlugin, Window window, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsDetailNoActionPlugin;
        this.l0 = window;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(ChapterDetail chapterDetail, ChapterDetailProcessUIComponent chapterDetailProcessUIComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = chapterDetail;
        this.l1 = chapterDetailProcessUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Boolean bool, NodeHolder nodeHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = bool;
        this.l0 = nodeHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Boolean bool, ChapterPlayerUIComponent chapterPlayerUIComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = chapterPlayerUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Double d, NodeHolder nodeHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = d;
        this.l0 = nodeHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Throwable th, Response response, int i) {
        super(1);
        this.$t = i;
        this.l0 = th;
        this.l1 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Field field, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = field;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(List list, List<Pair<String, Boolean>> list2, NodeHolder nodeHolder) {
        super(1);
        this.$t = nodeHolder;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(List list, List<? extends ChapterDetail> list2, ChapterDetail chapterDetail) {
        super(1);
        this.$t = chapterDetail;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(List list, List<C409650Fv6> list2, Ref.ObjectRef<C2122108Cy> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = list;
        this.l0 = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS510S0200000_37(java.util.Map r3, java.util.Map<java.lang.String, java.lang.Object> r4, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 91 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS510S0200000_37.<init>(java.util.Map, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS510S0200000_37(java.util.Map r3, java.util.Map<java.lang.String, java.lang.Object> r4, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 40 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS510S0200000_37.<init>(java.util.Map, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Response response, int i) {
        super(1);
        this.$t = i;
        this.l1 = aLambdaS162S1100000_37;
        this.l0 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Ref.IntRef intRef, C1917160zsd c1917160zsd, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = c1917160zsd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Ref.IntRef intRef, DitoFpsPlugin ditoFpsPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = ditoFpsPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(JSONObject jSONObject, C120I c120i, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = c120i;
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
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        ((CubeContainerView) aLambdaS510S0200000_37.l1).LJIILIIL((Map) obj, (CubeInternalSchemaModel) aLambdaS510S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        InterfaceC1900680zS3 interfaceC1900680zS3 = (InterfaceC1900680zS3) aLambdaS510S0200000_37.l1;
        if (interfaceC1900680zS3 != null) {
            interfaceC1900680zS3.LIZ((CXStickPointMusic) aLambdaS510S0200000_37.l0, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1906430zbK it = (C1906430zbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        QmiHandler.removeCallbacks2(((DitoFragment) aLambdaS510S0200000_37.l1).cW().c, new RunnableC1911210zj2((Function0) aLambdaS510S0200000_37.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1906790zbu it = (C1906790zbu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoPresetSizePlugin) aLambdaS510S0200000_37.l1).LIZ().LJIIJ().removeObserver((Observer) aLambdaS510S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1909660zgX it = (C1909660zgX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        super/*com.bytedance.locallife.dito.core.DitoFragment*/.CV((C1909660zgX) aLambdaS510S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CancellableContinuation<? super C1876970ypo> it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PixelPlasticAlbumChosenImpl) aLambdaS510S0200000_37.l1).LJIIJJI(it, (CKGenericTemplateModel) aLambdaS510S0200000_37.l0, AFLambdaS335S0000000_37.get$arr$(645));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HostProxy.getHostService().getAiService().LJL((JSONObject) aLambdaS510S0200000_37.l1, (C120I) aLambdaS510S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        InterfaceC1879520ytv interfaceC1879520ytv = (InterfaceC1879520ytv) aLambdaS510S0200000_37.l1;
        if (interfaceC1879520ytv != null) {
            interfaceC1879520ytv.LIZIZ((AVMusic) aLambdaS510S0200000_37.l0, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CancellableContinuation<? super C1876970ypo> it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniMvDataRouter) aLambdaS510S0200000_37.l1).LIZJ(it, (CKGenericTemplateModel) aLambdaS510S0200000_37.l0, AFLambdaS335S0000000_37.get$arr$(673));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HostProxy.getHostService().getAiService().LJL((JSONObject) aLambdaS510S0200000_37.l1, (C120I) aLambdaS510S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        ((InfiniStableMusicBeatStrategy) aLambdaS510S0200000_37.l1).LJJIJLIJ(8);
        Function1 function1 = (Function1) aLambdaS510S0200000_37.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        ShootPositionRecommend.SicilyImageStruct sicilyImageStruct = (ShootPositionRecommend.SicilyImageStruct) obj;
        C1881890yxk c1881890yxkLIZIZ = ((DataRequestManager) aLambdaS510S0200000_37.l1).LIZIZ.LIZIZ(((InfiniPackData) aLambdaS510S0200000_37.l0).getUuid());
        if (c1881890yxkLIZIZ != null) {
            c1881890yxkLIZIZ.LIZIZ = sicilyImageStruct;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        List<ShootPositionCommon.ShootPosition> list = (List) obj;
        C1881890yxk c1881890yxkLIZIZ = ((DataRequestManager) aLambdaS510S0200000_37.l1).LIZIZ.LIZIZ(((InfiniPackData) aLambdaS510S0200000_37.l0).getUuid());
        if (c1881890yxkLIZIZ != null) {
            c1881890yxkLIZIZ.LIZJ = list;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        boolean zBooleanValue;
        Object second;
        Triple triple = (Triple) obj;
        GamePromoteIconLocation gamePromoteIconLocation = (GamePromoteIconLocation) aLambdaS510S0200000_37.l0;
        if (gamePromoteIconLocation != null) {
            GameDetailLynxCard gameDetailLynxCard = (GameDetailLynxCard) aLambdaS510S0200000_37.l1;
            if (triple != null) {
                zBooleanValue = ((Boolean) triple.getFirst()).booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            if (triple == null || (second = triple.getSecond()) == null) {
                second = "";
            }
            Triple triple2 = new Triple(boolValueOf, gamePromoteIconLocation, second);
            Function1<? super Triple<Boolean, ? extends GamePromoteIconLocation, String>, Unit> function1 = gameDetailLynxCard.k;
            if (function1 != null) {
                function1.invoke(triple2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        int type;
        InteractFlyMicAnimationTask interactFlyMicAnimationTask = (InteractFlyMicAnimationTask) aLambdaS510S0200000_37.l1;
        if (!interactFlyMicAnimationTask.LJIIIIZZ) {
            if (((IInteractEmojiAnim) aLambdaS510S0200000_37.l0).getType() != 0) {
                type = ((IInteractEmojiAnim) aLambdaS510S0200000_37.l0).getType();
            } else {
                type = 1;
            }
            AbstractC1895190zJC abstractC1895190zJCLJIIJJI = interactFlyMicAnimationTask.LJIIJJI(type);
            if (abstractC1895190zJCLJIIJJI != null) {
                abstractC1895190zJCLJIIJJI.start();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Float f = (Float) obj;
        CircleProgressView circleProgressView = ((VoiceChatAvatarView) aLambdaS510S0200000_37.l1).c;
        if (circleProgressView != null) {
            Intrinsics.checkNotNull(f);
            circleProgressView.setProgress(f.floatValue());
        }
        if (Intrinsics.areEqual(f, 0.0f)) {
            ((Function0) aLambdaS510S0200000_37.l0).invoke();
            Disposable disposable = ((VoiceChatAvatarView) aLambdaS510S0200000_37.l1).e;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        ((SingleFrameFeatureExtractor) aLambdaS510S0200000_37.l1).LJIIIZ = -2;
        if (((ILAImageBuffer) aLambdaS510S0200000_37.l0).isLastFrame()) {
            ((SingleFrameFeatureExtractor) aLambdaS510S0200000_37.l1).LIZLLL().countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CXStickPointMusic it = (CXStickPointMusic) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1900580zRt c1900580zRt = (C1900580zRt) aLambdaS510S0200000_37.l1;
        String musicId = it.getMusicId();
        Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
        c1900580zRt.LJIILJJIL = musicId;
        C1900570zRs c1900570zRs = ((C1900580zRt) aLambdaS510S0200000_37.l1).LIZLLL;
        Context context = (Context) aLambdaS510S0200000_37.l0;
        c1900570zRs.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Observable observableObserveOn = Observable.create(new AOSubscribeS199S0300000_37(it, c1900570zRs, context, 0)).observeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CubeInternalSchemaModel resultSchemaModel = (CubeInternalSchemaModel) obj;
        Intrinsics.checkNotNullParameter(resultSchemaModel, "resultSchemaModel");
        CubeContainerView cubeContainerView = (CubeContainerView) aLambdaS510S0200000_37.l1;
        cubeContainerView.LIZJ(resultSchemaModel, (Function1) aLambdaS510S0200000_37.l0, new ALambdaS510S0200000_37(cubeContainerView, resultSchemaModel, 16), new ALambdaS311S0300000_37((CubeContainerView) aLambdaS510S0200000_37.l1, (CubeContainerView) resultSchemaModel, (CubeInternalSchemaModel) aLambdaS510S0200000_37.l0, (Function1<? super com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig, Unit>) 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcTouchDelegateHark");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view:");
        sb.append(((SlcHackTouchDelegate) aLambdaS510S0200000_37.l1).LJ.hashCode());
        sb.append("  onTouchEvent  handled:");
        sb.append(((Ref.BooleanRef) aLambdaS510S0200000_37.l0).element);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoExtUtilsKt.LJIIJ(((DitoItemDecoration) aLambdaS510S0200000_37.l1).a, STYLE_BIND_ERROR.LIZ, it.getMessage(), new LinkedHashMap(), it, ((BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoExtUtilsKt.LJIIJ(((DitoItemDecoration) aLambdaS510S0200000_37.l1).a, STYLE_BIND_ERROR.LIZ, it.getMessage(), new LinkedHashMap(), it, ((BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoViewModel ditoViewModel = ((AbstractC1910230zhS) aLambdaS510S0200000_37.l1).a;
        STYLE_BIND_ERROR style_bind_error = STYLE_BIND_ERROR.LIZ;
        String message = it.getMessage();
        C1910320zhb c1910320zhb = ((BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ;
        c1910320zhb.getClass();
        DitoExtUtilsKt.LJIIJ(ditoViewModel, style_bind_error, message, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", C1910320zhb.LJIIJ(c1910320zhb))), it, ((BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoExtUtilsKt.LJIIJ(((C1910190zhO) aLambdaS510S0200000_37.l1).LIZ, STYLE_BIND_ERROR.LIZ, it.getMessage(), new LinkedHashMap(), it, ((BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoViewModel ditoViewModel = ((C1910190zhO) aLambdaS510S0200000_37.l1).LIZ;
        STYLE_BIND_ERROR style_bind_error = STYLE_BIND_ERROR.LIZ;
        String message = it.getMessage();
        C1910320zhb c1910320zhb = ((BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ;
        c1910320zhb.getClass();
        DitoExtUtilsKt.LJIIJ(ditoViewModel, style_bind_error, message, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", C1910320zhb.LJIIJ(c1910320zhb))), it, ((BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((Ref.IntRef) aLambdaS510S0200000_37.l0).element != iIntValue) {
            C1917160zsd c1917160zsd = ((DitoFpsPlugin) aLambdaS510S0200000_37.l1).d;
            if (c1917160zsd != null) {
                c1917160zsd.LJ.LIZIZ();
            }
            ((Ref.IntRef) aLambdaS510S0200000_37.l0).element = iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = (View) obj;
        ((ViewGroup) aLambdaS510S0200000_37.l0).setTag("");
        DitoStickPlugin ditoStickPlugin = (DitoStickPlugin) aLambdaS510S0200000_37.l1;
        if (!ditoStickPlugin.f && !ditoStickPlugin.e) {
            ViewGroup.LayoutParams layoutParams = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = 0;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CreateFrom it = (CreateFrom) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C1870780yfp.LIZ[it.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((Ref.IntRef) aLambdaS510S0200000_37.l1).element++;
            }
        } else {
            ((Ref.IntRef) aLambdaS510S0200000_37.l0).element++;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Map map = (Map) obj;
        com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView = (com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS510S0200000_37.l1;
        com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel = (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS510S0200000_37.l0;
        cubeContainerView.getClass();
        if (map != null && !map.isEmpty()) {
            cubeContainerView.LIZIZ();
            IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
            if (iPoiLynxKitDelegate != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, cubeInternalSchemaModel, map, null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel resultSchemaModel = (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) obj;
        Intrinsics.checkNotNullParameter(resultSchemaModel, "resultSchemaModel");
        com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView = (com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS510S0200000_37.l1;
        cubeContainerView.LIZJ(resultSchemaModel, (Function1) aLambdaS510S0200000_37.l0, new ALambdaS510S0200000_37(cubeContainerView, resultSchemaModel, 30), new ALambdaS311S0300000_37((com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS510S0200000_37.l1, (com.bytedance.locallife.cube.view.CubeContainerView) resultSchemaModel, (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS510S0200000_37.l0, (Function1<? super LynxLoadConfig, Unit>) 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1912220zkf.LJIIJ(((com.bytedance.locallife.dito.core.DitoItemDecoration) aLambdaS510S0200000_37.l1).a, com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR.LIZ, it.getMessage(), new LinkedHashMap(), it, ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1912220zkf.LJIIJ(((com.bytedance.locallife.dito.core.DitoItemDecoration) aLambdaS510S0200000_37.l1).a, com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR.LIZ, it.getMessage(), new LinkedHashMap(), it, ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel = ((AbstractC1910420zhl) aLambdaS510S0200000_37.l1).a;
        com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR style_bind_error = com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR.LIZ;
        String message = it.getMessage();
        C1910330zhc c1910330zhc = ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ;
        c1910330zhc.getClass();
        C1912220zkf.LJIIJ(ditoViewModel, style_bind_error, message, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", C1910330zhc.LJIIIIZZ(c1910330zhc))), it, ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1912220zkf.LJIIJ(((C1910390zhi) aLambdaS510S0200000_37.l1).LIZ, com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR.LIZ, it.getMessage(), new LinkedHashMap(), it, ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel = ((C1910390zhi) aLambdaS510S0200000_37.l1).LIZ;
        com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR style_bind_error = com.bytedance.locallife.dito.log.error.STYLE_BIND_ERROR.LIZ;
        String message = it.getMessage();
        C1910330zhc c1910330zhc = ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ;
        c1910330zhc.getClass();
        C1912220zkf.LJIIJ(ditoViewModel, style_bind_error, message, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", C1910330zhc.LJIIIIZZ(c1910330zhc))), it, ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS510S0200000_37.l0).LIZIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1916020zqn getOrPutComponentTimingInfo = (C1916020zqn) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJIIJ(Long.valueOf(System.currentTimeMillis()));
        InterfaceC1915860zqX interfaceC1915860zqX = ((com.bytedance.locallife.dito.performance.DitoComponentPerformancePlugin) aLambdaS510S0200000_37.l1).d;
        if (interfaceC1915860zqX != null) {
            interfaceC1915860zqX.LJI(((C1909570zgO) aLambdaS510S0200000_37.l0).LIZ, getOrPutComponentTimingInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = (View) obj;
        ((ViewGroup) aLambdaS510S0200000_37.l0).setTag("");
        com.bytedance.locallife.dito.plugin.DitoStickPlugin ditoStickPlugin = (com.bytedance.locallife.dito.plugin.DitoStickPlugin) aLambdaS510S0200000_37.l1;
        if (!ditoStickPlugin.f && !ditoStickPlugin.e) {
            ViewGroup.LayoutParams layoutParams = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = 0;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Map<String, String> mapMapOf;
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS510S0200000_37.l0);
        String strLIZLLL = C1912220zkf.LIZLLL((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS510S0200000_37.l1);
        if (strLIZLLL != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLIZLLL));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Map<String, String> mapMapOf;
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS510S0200000_37.l1);
        String strLIZLLL = C1912220zkf.LIZLLL((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS510S0200000_37.l0);
        if (strLIZLLL != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLIZLLL));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Map<String, String> mapMapOf;
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS510S0200000_37.l1);
        String strLIZLLL = C1912220zkf.LIZLLL((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS510S0200000_37.l0);
        if (strLIZLLL != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLIZLLL));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String pathString = (String) obj;
        Intrinsics.checkNotNullParameter(pathString, "pathString");
        Typeface typeface = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(pathString);
        int i = 0;
        do {
            InterfaceC1914000znX interfaceC1914000znX = (InterfaceC1914000znX) aLambdaS510S0200000_37.l0;
            String name = ((PoiCdnFontConfig) aLambdaS510S0200000_37.l1).getName();
            Intrinsics.checkNotNull(name);
            Intrinsics.checkNotNullExpressionValue(typeface, "typeface");
            interfaceC1914000znX.cacheTypeface(name, i, typeface);
            i++;
        } while (i < 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1015720cQh c1015720cQh;
        C1907340zcn c1907340zcnLIZIZ;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiBusinessNoActionPlugin poiBusinessNoActionPlugin = (PoiBusinessNoActionPlugin) aLambdaS510S0200000_37.l1;
        Window window = (Window) aLambdaS510S0200000_37.l0;
        Intrinsics.checkNotNullParameter(poiBusinessNoActionPlugin, "<this>");
        InterfaceC1913920znP interfaceC1913920znPLJIJI = poiBusinessNoActionPlugin.LJIJI();
        if (interfaceC1913920znPLJIJI != null && (c1907340zcnLIZIZ = interfaceC1913920znPLJIJI.LIZIZ()) != null) {
            c1015720cQh = c1907340zcnLIZIZ.LIZJ;
        } else {
            c1015720cQh = null;
        }
        poiBusinessNoActionPlugin.d = new C1907120zcR(window, it, 0, null, null, null, c1015720cQh, true, 60);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        com.bytedance.locallife.tempo2.pipeline.task.CreateFrom it = (com.bytedance.locallife.tempo2.pipeline.task.CreateFrom) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C1870760yfn.LIZ[it.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((Ref.IntRef) aLambdaS510S0200000_37.l1).element++;
            }
        } else {
            ((Ref.IntRef) aLambdaS510S0200000_37.l0).element++;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        float f;
        C1869320ydT c1869320ydT;
        C1871700yhJ ifInlineTextData = (C1871700yhJ) obj;
        Intrinsics.checkNotNullParameter(ifInlineTextData, "$this$ifInlineTextData");
        Number numberValueOf = (Double) aLambdaS510S0200000_37.l1;
        if (numberValueOf == null) {
            numberValueOf = Float.valueOf(16.0f);
        }
        int iLIZIZ = C1870960yg7.LIZIZ(numberValueOf);
        if (!Intrinsics.areEqual(ifInlineTextData.LIZLLL, Boolean.FALSE) && (c1869320ydT = ((NodeHolder) aLambdaS510S0200000_37.l0).LJFF) != null) {
            f = c1869320ydT.LJ;
        } else {
            f = 1.0f;
        }
        ifInlineTextData.LJI = new AbsoluteSizeSpanWithScale(iLIZIZ, f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0R93 c0r93 = (C0R93) aLambdaS510S0200000_37.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((InpaintingUploadResourceTask) aLambdaS510S0200000_37.l1).d);
        sb.append(" Failed, UploadError：");
        sb.append(it);
        c0r93.LIZJ(-10015, new Throwable(StringBuilderCache.release(sb)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1916030zqo getOrPutComponentTimingInfo = (C1916030zqo) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJIIJ(Long.valueOf(System.currentTimeMillis()));
        InterfaceC1915970zqi interfaceC1915970zqi = ((DitoComponentPerformancePlugin) aLambdaS510S0200000_37.l1).d;
        if (interfaceC1915970zqi != null) {
            interfaceC1915970zqi.LLLLZI(((C1909560zgN) aLambdaS510S0200000_37.l0).LIZ, getOrPutComponentTimingInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed() && C041T.LIZ(response.getFilePath())) {
            LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(response.getFilePath()), null);
            lottieTaskFromJsonInputStream.addListener((LottieListener) aLambdaS510S0200000_37.l1);
            lottieTaskFromJsonInputStream.addFailureListener((LottieListener) aLambdaS510S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed() && C041T.LIZ(response.getFilePath())) {
            LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(response.getFilePath()), null);
            lottieTaskFromJsonInputStream.addListener((LottieListener) aLambdaS510S0200000_37.l1);
            lottieTaskFromJsonInputStream.addFailureListener((LottieListener) aLambdaS510S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        float fLIZLLL;
        C1IWJ c1iwj;
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PoiUgcTagItemView) aLambdaS510S0200000_37.l1).getContext(), R.color.__res_0x7f06022a));
        Context context = ((PoiUgcTagItemView) aLambdaS510S0200000_37.l1).getContext();
        C2226408h9 c2226408h9 = (C2226408h9) aLambdaS510S0200000_37.l0;
        if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
            fLIZLLL = c1iwj.LIZLLL();
        } else {
            fLIZLLL = 4.0f;
        }
        shapeDrawable.setCornerRadius(UIUtils.dip2Px(context, fLIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        float fLIZLLL;
        C1IWJ c1iwj;
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((ViewGroup) aLambdaS510S0200000_37.l0).getContext(), R.color.__res_0x7f06022a));
        Context context = ((ViewGroup) aLambdaS510S0200000_37.l0).getContext();
        C2226408h9 c2226408h9 = ((C1914530zoO) aLambdaS510S0200000_37.l1).f;
        if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
            fLIZLLL = c1iwj.LIZLLL();
        } else {
            fLIZLLL = 4.0f;
        }
        shapeDrawable.setCornerRadius(UIUtils.dip2Px(context, fLIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Integer num = (Integer) obj;
        int i = ((Ref.IntRef) aLambdaS510S0200000_37.l0).element;
        if (num == null || i != num.intValue()) {
            ((C1917160zsd) aLambdaS510S0200000_37.l1).LJ.LIZIZ();
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS510S0200000_37.l0;
            Intrinsics.checkNotNull(num);
            intRef.element = num.intValue();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1898110zNu postState = (C1898110zNu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        Integer numValueOf = Integer.valueOf(((List) aLambdaS510S0200000_37.l1).indexOf((ChapterDetail) aLambdaS510S0200000_37.l0));
        ChapterDetail chapterDetail = (ChapterDetail) aLambdaS510S0200000_37.l0;
        Intrinsics.checkNotNullParameter(chapterDetail, "<this>");
        return C1898110zNu.LIZ(postState, false, null, null, new UIEvent(new Pair(numValueOf, new C1897960zNf(chapterDetail, false))), null, null, null, null, 247);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        ChapterDetail chapterDetail = (ChapterDetail) aLambdaS510S0200000_37.l0;
        return C1898260zO9.LIZ(postState, false, null, null, new C1898240zO7(chapterDetail, -1, Boolean.FALSE, C1898100zNt.LIZ(chapterDetail, ((ChapterDetailProcessUIComponent) aLambdaS510S0200000_37.l1).s0())), null, false, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        AiTextStickerResult aiTextStickerResult = (AiTextStickerResult) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response ");
        sb.append(aiTextStickerResult);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
        AiTextStickerTask aiTextStickerTask = (AiTextStickerTask) aLambdaS510S0200000_37.l1;
        Function2<? super Boolean, ? super String, Unit> function2 = (Function2) aLambdaS510S0200000_37.l0;
        Intrinsics.checkNotNull(aiTextStickerResult);
        aiTextStickerTask.LIZJ(function2, aiTextStickerResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable th = (Throwable) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error happen ");
        sb.append(th);
        sb.append(' ');
        sb.append(th.getMessage());
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
        AiTextStickerTask aiTextStickerTask = (AiTextStickerTask) aLambdaS510S0200000_37.l1;
        Function2<? super Boolean, ? super String, Unit> function2 = (Function2) aLambdaS510S0200000_37.l0;
        AiTextStickerResult aiTextStickerResult = new AiTextStickerResult();
        aiTextStickerResult.setRetCode(-1005);
        aiTextStickerResult.LIZJ = "执行超时";
        aiTextStickerTask.LIZJ(function2, aiTextStickerResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) throws IllegalAccessException, IllegalArgumentException {
        String dst = (String) obj;
        Intrinsics.checkNotNullParameter(dst, "dst");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStringMark field  = ");
        sb.append((Field) aLambdaS510S0200000_37.l1);
        sb.append(" set ");
        sb.append(dst);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        ((Field) aLambdaS510S0200000_37.l1).set(aLambdaS510S0200000_37.l0, dst);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericTemplateEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS510S0200000_37.l0, null);
        creativeMobEvent.appendParam("is_edit", Intrinsics.areEqual((Boolean) aLambdaS510S0200000_37.l1, Boolean.TRUE) ? 1 : 0);
        creativeMobEvent.appendParam("enter_from", "ai_upload_panel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy = (InfiniStableMusicBeatStrategy) aLambdaS510S0200000_37.l1;
        AVMusic aVMusic = (AVMusic) aLambdaS510S0200000_37.l0;
        if (iIntValue == 0) {
            i = 0;
        } else {
            i = 1;
        }
        infiniStableMusicBeatStrategy.LJJIJIL(i, aVMusic);
        if (iIntValue == 0) {
            ((InfiniStableMusicBeatStrategy) aLambdaS510S0200000_37.l1).LJJIJIIJI().invoke((AVMusic) aLambdaS510S0200000_37.l0, null, Boolean.TRUE);
        }
        InfiniStableMusicBeatStrategy.LJIJJ((InfiniStableMusicBeatStrategy) aLambdaS510S0200000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1G59.LJIILIIL(C432510Gqs.LIZIZ, "[SingleMusicBeatStrategy] prepareAlgorithm success");
        ((InfiniStableMusicBeatStrategy) aLambdaS510S0200000_37.l1).LJJIJLIJ(5);
        ((InfiniStableMusicBeatStrategy) aLambdaS510S0200000_37.l1).LJIIJJI.clear();
        ((InfiniStableMusicBeatStrategy) aLambdaS510S0200000_37.l1).LJIIJJI.addAll((ArrayList) obj);
        Function1 function1 = (Function1) aLambdaS510S0200000_37.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        boolean zBooleanValue;
        Object second;
        Triple triple = (Triple) obj;
        GamePromoteIconLocation gamePromoteIconLocation = (GamePromoteIconLocation) aLambdaS510S0200000_37.l0;
        if (gamePromoteIconLocation != null) {
            GameDetailLynxCard gameDetailLynxCard = (GameDetailLynxCard) aLambdaS510S0200000_37.l1;
            if (triple != null) {
                zBooleanValue = ((Boolean) triple.getFirst()).booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            if (triple == null || (second = triple.getSecond()) == null) {
                second = "";
            }
            Triple triple2 = new Triple(boolValueOf, gamePromoteIconLocation, second);
            Function1<? super Triple<Boolean, ? extends GamePromoteIconLocation, String>, Unit> function1 = gameDetailLynxCard.k;
            if (function1 != null) {
                function1.invoke(triple2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Map<String, String> mapMapOf;
        com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig load = (com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS510S0200000_37.l0);
        String strLJ = DitoExtUtilsKt.LJ((DitoViewModel) aLambdaS510S0200000_37.l1);
        if (strLJ != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String queryParameter;
        Uri uri;
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        if (GoodsOptVsync.LIZ(((InterfaceC1918100zu9) aLambdaS510S0200000_37.l0).getInfo().OW())) {
            updateLynxInitConfig.setEnableVsyncAlignedMessageLoop(true);
        }
        CubeInternalSchemaModel cubeInternalSchemaModel = (CubeInternalSchemaModel) aLambdaS510S0200000_37.l1;
        if (cubeInternalSchemaModel != null && (uri = cubeInternalSchemaModel.schemaUri) != null) {
            queryParameter = uri.getQueryParameter("enable_multi_js_group");
        } else {
            queryParameter = null;
        }
        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
            updateLynxInitConfig.setEnableJsGroupThread(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Map<String, String> mapMapOf;
        com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig load = (com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS510S0200000_37.l1);
        String strLJ = DitoExtUtilsKt.LJ((DitoViewModel) aLambdaS510S0200000_37.l0);
        if (strLJ != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Map<String, String> mapMapOf;
        com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig load = (com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS510S0200000_37.l1);
        String strLJ = DitoExtUtilsKt.LJ((DitoViewModel) aLambdaS510S0200000_37.l0);
        if (strLJ != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS510S0200000_37 r8, java.lang.Object r9) {
        /*
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            boolean r0 = r9 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            java.lang.String r5 = ""
            if (r0 == 0) goto L68
            r0 = r9
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r7 = r0.getStatusCode()
            java.lang.String r6 = r0.traceCode
            if (r6 != 0) goto L14
        L13:
            r6 = r5
        L14:
            java.lang.Object r0 = r8.l1
            cn.everphoto.onekey.OneKeySchedulerImpl$OneKeyTemplateTaskImpl r0 = (cn.everphoto.onekey.OneKeySchedulerImpl.OneKeyTemplateTaskImpl) r0
            X.0ypC r4 = r0.LIZJ
            cn.everphoto.onekey.ErrorState r3 = cn.everphoto.onekey.ErrorState.RECOMMEND_TEMPLATE_ERROR
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "Net error "
            r1.append(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            java.lang.String r0 = kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r9)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.LIZLLL(r3, r7, r0, r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.Object r0 = r8.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r9)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0yp7 r0 = X.C1876530yp6.LIZ
            if (r0 == 0) goto L62
            if (r1 == 0) goto L5f
            r5 = r1
        L5f:
            r0.e(r5)
        L62:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r9)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L68:
            r7 = -1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS510S0200000_37.invoke$0(kotlin.jvm.internal.ALambdaS510S0200000_37, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String str;
        InterfaceC1886370z4y withQuery = (InterfaceC1886370z4y) obj;
        Intrinsics.checkNotNullParameter(withQuery, "$this$withQuery");
        String str2 = null;
        if (!withQuery.LIZJ("biz_tag")) {
            C1886380z4z c1886380z4z = (C1886380z4z) aLambdaS510S0200000_37.l1;
            if (c1886380z4z != null) {
                str = c1886380z4z.LIZ;
            } else {
                str = null;
            }
            withQuery.LIZ("biz_tag", str);
        }
        if (!withQuery.LIZJ("scene_tag")) {
            C1886380z4z c1886380z4z2 = (C1886380z4z) aLambdaS510S0200000_37.l1;
            if (c1886380z4z2 != null) {
                str2 = c1886380z4z2.LIZIZ;
            }
            withQuery.LIZ("scene_tag", str2);
        }
        if (!withQuery.LIZJ("from_ec_image_loaded")) {
            withQuery.LIZ("from_ec_image_loaded", ProfileManager.VERSION);
        }
        ((Function1) aLambdaS510S0200000_37.l0).invoke(withQuery);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        float width;
        Bitmap bitmap = (Bitmap) obj;
        C1910030zh8 c1910030zh8 = (C1910030zh8) aLambdaS510S0200000_37.l0;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            width = bitmap.getWidth() / bitmap.getHeight();
        } else {
            width = 1.0f;
        }
        c1910030zh8.LJ = width;
        try {
            C1910030zh8 c1910030zh82 = (C1910030zh8) aLambdaS510S0200000_37.l0;
            c1910030zh82.LIZLLL = DitoStyleParser.LIZJ(bitmap, c1910030zh82.LJ, (DitoViewModel) aLambdaS510S0200000_37.l1);
            C1910030zh8 c1910030zh83 = (C1910030zh8) aLambdaS510S0200000_37.l0;
            Bitmap bitmap2 = c1910030zh83.LIZLLL;
            if (bitmap2 != null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2);
            }
            c1910030zh83.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.DitoStyleParser$toGroupBackgroundData$1$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            DitoExtUtilsKt.LJIIJ((DitoViewModel) aLambdaS510S0200000_37.l1, STYLE_IMAGE_CREATE_ERROR.LIZ, null, new LinkedHashMap(), th, null);
        }
        RecyclerView recyclerView = ((DitoViewModel) aLambdaS510S0200000_37.l1).a.l;
        if (recyclerView != null) {
            recyclerView.invalidate();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcTouchDelegateHelper");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view:");
        sb.append(((SlcTouchDelegateHelper) aLambdaS510S0200000_37.l1).LIZIZ.hashCode());
        sb.append("  直接return: 有宽或高为0  childView(");
        sb.append(((SlcTouchDelegateHelper) aLambdaS510S0200000_37.l1).LIZIZ.getWidth());
        sb.append(',');
        sb.append(((SlcTouchDelegateHelper) aLambdaS510S0200000_37.l1).LIZIZ.getHeight());
        sb.append(")  ancestorView(");
        sb.append(((View) aLambdaS510S0200000_37.l0).getWidth());
        sb.append(',');
        sb.append(((View) aLambdaS510S0200000_37.l0).getHeight());
        sb.append(')');
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        float width;
        Bitmap bitmap = (Bitmap) obj;
        C1910050zhA c1910050zhA = (C1910050zhA) aLambdaS510S0200000_37.l0;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            width = bitmap.getWidth() / bitmap.getHeight();
        } else {
            width = 1.0f;
        }
        c1910050zhA.LJ = width;
        try {
            C1910050zhA c1910050zhA2 = (C1910050zhA) aLambdaS510S0200000_37.l0;
            c1910050zhA2.LIZLLL = com.bytedance.locallife.dito.utils.DitoStyleParser.LIZJ(bitmap, c1910050zhA2.LJ, (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS510S0200000_37.l1);
            C1910050zhA c1910050zhA3 = (C1910050zhA) aLambdaS510S0200000_37.l0;
            Bitmap bitmap2 = c1910050zhA3.LIZLLL;
            if (bitmap2 != null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2);
            }
            c1910050zhA3.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.ut.DitoStyleParser$toGroupBackgroundData$1$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1912220zkf.LJIIJ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS510S0200000_37.l1, com.bytedance.locallife.dito.log.error.STYLE_IMAGE_CREATE_ERROR.LIZ, null, new LinkedHashMap(), th, null);
        }
        RecyclerView recyclerView = ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS510S0200000_37.l1).a.l;
        if (recyclerView != null) {
            recyclerView.invalidate();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch gecko success, from ");
        sb.append(((Response) aLambdaS510S0200000_37.l0).getFrom());
        sb.append(" , gecko version:");
        sb.append(((Response) aLambdaS510S0200000_37.l0).getVersion());
        sb.append(", fetcher:");
        sb.append(((Response) aLambdaS510S0200000_37.l0).LJIILLIIL.getFetcherSequence());
        sb.append(", url:");
        sb.append(((ALambdaS162S1100000_37) aLambdaS510S0200000_37.l1).s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GoodsDetailNoActionPlugin goodsDetailNoActionPlugin = (GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1;
        goodsDetailNoActionPlugin.g = new C1907120zcR((Window) aLambdaS510S0200000_37.l0, it, 0, "groupbuy_detail_effective_operation", new ALambdaS868S0100000_37(goodsDetailNoActionPlugin, 196), ((GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1).e, null, false, 196);
        ((GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1).LJI().g.LJJJJZI(1, "header_back_predraw").observeForever(new AObserverS267S0100000_37((GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1, 108));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1015720cQh c1015720cQh;
        C1907340zcn c1907340zcnLIZIZ;
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        PoiBusinessNoActionPlugin poiBusinessNoActionPlugin = (PoiBusinessNoActionPlugin) aLambdaS510S0200000_37.l1;
        Window window = (Window) aLambdaS510S0200000_37.l0;
        Intrinsics.checkNotNullParameter(poiBusinessNoActionPlugin, "<this>");
        InterfaceC1913920znP interfaceC1913920znPLJIJI = poiBusinessNoActionPlugin.LJIJI();
        if (interfaceC1913920znPLJIJI != null && (c1907340zcnLIZIZ = interfaceC1913920znPLJIJI.LIZIZ()) != null) {
            c1015720cQh = c1907340zcnLIZIZ.LIZJ;
        } else {
            c1015720cQh = null;
        }
        poiBusinessNoActionPlugin.d = new C1907120zcR(window, list, 3, null, null, null, c1015720cQh, true, 56);
        ((PoiBusinessNoActionPlugin) aLambdaS510S0200000_37.l1).LJI().g.LJJJJZI(1, "header_back_predraw").observeForever(new AObserverS267S0100000_37((PoiBusinessNoActionPlugin) aLambdaS510S0200000_37.l1, 141));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, X.08Cy] */
    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        JSONObject exItem = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(exItem, "exItem");
        String strOptString = exItem.optString("exposureType");
        if (Intrinsics.areEqual(strOptString, "exposure")) {
            List list = (List) aLambdaS510S0200000_37.l1;
            if (list != null) {
                return Boolean.valueOf(list.add(new C409650Fv6(ProtoTreeTaskKt.LIZLLL("callback", exItem), ProtoTreeTaskKt.LIZLLL("exposure-threshold", exItem), ProtoTreeTaskKt.LIZLLL("disable", exItem))));
            }
            return null;
        }
        if (Intrinsics.areEqual(strOptString, "disexposure")) {
            ((Ref.ObjectRef) aLambdaS510S0200000_37.l0).element = new C2122108Cy(ProtoTreeTaskKt.LIZLLL("callback", exItem), ProtoTreeTaskKt.LIZLLL("disable", exItem));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch gecko failed:");
        sb.append(((Response) aLambdaS510S0200000_37.l0).getErrorInfo());
        sb.append(", gecko version:");
        sb.append(((Response) aLambdaS510S0200000_37.l0).getVersion());
        sb.append(", fetcher:");
        sb.append(((Response) aLambdaS510S0200000_37.l0).LJIILLIIL.getFetcherSequence());
        sb.append(" ,url:");
        sb.append(((ALambdaS162S1100000_37) aLambdaS510S0200000_37.l1).s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        int iLIZIZ;
        float f;
        C1869320ydT c1869320ydT;
        C1871700yhJ ifInlineTextData = (C1871700yhJ) obj;
        Intrinsics.checkNotNullParameter(ifInlineTextData, "$this$ifInlineTextData");
        ifInlineTextData.LIZLLL = (Boolean) aLambdaS510S0200000_37.l1;
        AbsoluteSizeSpanWithScale absoluteSizeSpanWithScale = ifInlineTextData.LJI;
        if (absoluteSizeSpanWithScale != null) {
            iLIZIZ = absoluteSizeSpanWithScale.a;
        } else {
            iLIZIZ = C1870960yg7.LIZIZ(Float.valueOf(16.0f));
        }
        if (!Intrinsics.areEqual((Boolean) aLambdaS510S0200000_37.l1, Boolean.FALSE) && (c1869320ydT = ((NodeHolder) aLambdaS510S0200000_37.l0).LJFF) != null) {
            f = c1869320ydT.LJ;
        } else {
            f = 1.0f;
        }
        ifInlineTextData.LJI = new AbsoluteSizeSpanWithScale(iLIZIZ, f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$53(kotlin.jvm.internal.ALambdaS510S0200000_37 r4, java.lang.Object r5) {
        /*
            com.bytedance.locallife.tempo2.view.TempoLottieView r5 = (com.bytedance.locallife.tempo2.view.TempoLottieView) r5
            java.lang.String r0 = "$this$ifTempoLottieView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r1 = r4.l1
            java.util.List r1 = (java.util.List) r1
            r0 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            r2 = 0
            if (r0 == 0) goto L7a
            java.lang.Object r3 = r0.getFirst()
            java.lang.String r3 = (java.lang.String) r3
        L1b:
            java.lang.Object r1 = r4.l1
            java.util.List r1 = (java.util.List) r1
            r0 = 1
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L55
            java.lang.Object r1 = r0.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L55
            int r0 = r1.length()
            if (r0 == 0) goto L55
            java.lang.String r0 = r5.getLastJsonString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L51
            java.lang.Object r0 = r4.l0
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r0 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r0
            X.0ydT r0 = r0.LJFF
            if (r0 == 0) goto L4a
            com.bytedance.locallife.tempo2.TempoTemplateCard$RefreshFrom r2 = r0.LJIILIIL
        L4a:
            com.bytedance.locallife.tempo2.TempoTemplateCard$RefreshFrom r0 = com.bytedance.locallife.tempo2.TempoTemplateCard.RefreshFrom.SET_STATE
            if (r2 != r0) goto L51
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L51:
            r5.setJsonString(r1)
            goto L4e
        L55:
            if (r3 == 0) goto L4e
            int r0 = r3.length()
            if (r0 == 0) goto L4e
            java.lang.String r0 = r5.getLastLoadUrl()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L76
            java.lang.Object r0 = r4.l0
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r0 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r0
            X.0ydT r0 = r0.LJFF
            if (r0 == 0) goto L71
            com.bytedance.locallife.tempo2.TempoTemplateCard$RefreshFrom r2 = r0.LJIILIIL
        L71:
            com.bytedance.locallife.tempo2.TempoTemplateCard$RefreshFrom r0 = com.bytedance.locallife.tempo2.TempoTemplateCard.RefreshFrom.SET_STATE
            if (r2 != r0) goto L76
            goto L4e
        L76:
            r5.setSrc(r3)
            goto L4e
        L7a:
            r3 = r2
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS510S0200000_37.invoke$53(kotlin.jvm.internal.ALambdaS510S0200000_37, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        SimpleDraweeView simpleDraweeView;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            if (bitmap.getNinePatchChunk() != null) {
                ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
                byte[] ninePatchChunk = bitmap.getNinePatchChunk();
                imFrescoHelper.getClass();
                Rect rectLJJIII = ImFrescoHelper.LJJIII(ninePatchChunk);
                NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(C1740710vI2.LIZJ().getResources(), bitmap, bitmap.getNinePatchChunk(), rectLJJIII, null);
                InterfaceC1877430yqY interfaceC1877430yqY = (InterfaceC1877430yqY) aLambdaS510S0200000_37.l0;
                if (interfaceC1877430yqY != null) {
                    interfaceC1877430yqY.onNewResult(ninePatchDrawable);
                }
                SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) aLambdaS510S0200000_37.l1;
                if (simpleDraweeView2 != null) {
                    simpleDraweeView2.setBackground(ninePatchDrawable);
                }
                if (rectLJJIII != null && (simpleDraweeView = (SimpleDraweeView) aLambdaS510S0200000_37.l1) != null) {
                    simpleDraweeView.setPadding(rectLJJIII.left, rectLJJIII.top, rectLJJIII.right, rectLJJIII.bottom);
                }
            } else {
                InterfaceC1877430yqY interfaceC1877430yqY2 = (InterfaceC1877430yqY) aLambdaS510S0200000_37.l0;
                if (interfaceC1877430yqY2 != null) {
                    interfaceC1877430yqY2.onFail("bitmap.ninePatchChunk is null");
                }
            }
        } else {
            InterfaceC1877430yqY interfaceC1877430yqY3 = (InterfaceC1877430yqY) aLambdaS510S0200000_37.l0;
            if (interfaceC1877430yqY3 != null) {
                interfaceC1877430yqY3.onFail("bitmap is null");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch gecko failed:");
        sb.append(((Throwable) aLambdaS510S0200000_37.l0).getMessage());
        sb.append(", gecko version:");
        sb.append(((Response) aLambdaS510S0200000_37.l1).getVersion());
        sb.append(", fetcher:");
        sb.append(((Response) aLambdaS510S0200000_37.l1).LJIILLIIL.getFetcherSequence());
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        slcLogBuilder.LIZJ = (Throwable) aLambdaS510S0200000_37.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String strLIZJ;
        int iLIZ;
        C1IWM c1iwm;
        float fLIZLLL;
        C1IWJ c1iwj;
        C1IWM c1iwm2;
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        C2226408h9 c2226408h9 = (C2226408h9) aLambdaS510S0200000_37.l0;
        String strLIZJ2 = null;
        if (c2226408h9 != null && (c1iwm2 = c2226408h9.LIZLLL) != null) {
            strLIZJ = c1iwm2.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (TextUtils.isEmpty(strLIZJ)) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PoiUgcImpressionItemView) aLambdaS510S0200000_37.l1).getContext(), R.color.__res_0x7f060018);
        } else {
            C2226408h9 c2226408h92 = (C2226408h9) aLambdaS510S0200000_37.l0;
            if (c2226408h92 != null && (c1iwm = c2226408h92.LIZLLL) != null) {
                strLIZJ2 = c1iwm.LIZJ();
            }
            iLIZ = C0W7D.LIZ(strLIZJ2);
        }
        shapeDrawable.setSolidColor(iLIZ);
        Context context = ((PoiUgcImpressionItemView) aLambdaS510S0200000_37.l1).getContext();
        C2226408h9 c2226408h93 = (C2226408h9) aLambdaS510S0200000_37.l0;
        if (c2226408h93 != null && (c1iwj = c2226408h93.LIZJ) != null) {
            fLIZLLL = c1iwj.LIZLLL();
        } else {
            fLIZLLL = 4.0f;
        }
        shapeDrawable.setCornerRadius(UIUtils.dip2Px(context, fLIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String strLJI;
        int iLIZ;
        C1IWJ c1iwj;
        float fLIZLLL;
        C1IWJ c1iwj2;
        C1IWJ c1iwj3;
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        C2226408h9 c2226408h9 = (C2226408h9) aLambdaS510S0200000_37.l0;
        String strLJI2 = null;
        if (c2226408h9 != null && (c1iwj3 = c2226408h9.LIZJ) != null) {
            strLJI = c1iwj3.LJI();
        } else {
            strLJI = null;
        }
        if (TextUtils.isEmpty(strLJI)) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PoiUgcTagItemView) aLambdaS510S0200000_37.l1).getContext(), R.color.__res_0x7f060018);
        } else {
            C2226408h9 c2226408h92 = (C2226408h9) aLambdaS510S0200000_37.l0;
            if (c2226408h92 != null && (c1iwj = c2226408h92.LIZJ) != null) {
                strLJI2 = c1iwj.LJI();
            }
            iLIZ = C0W7D.LIZ(strLJI2);
        }
        shapeDrawable.setSolidColor(iLIZ);
        Context context = ((PoiUgcTagItemView) aLambdaS510S0200000_37.l1).getContext();
        C2226408h9 c2226408h93 = (C2226408h9) aLambdaS510S0200000_37.l0;
        if (c2226408h93 != null && (c1iwj2 = c2226408h93.LIZJ) != null) {
            fLIZLLL = c1iwj2.LIZLLL();
        } else {
            fLIZLLL = 4.0f;
        }
        shapeDrawable.setCornerRadius(UIUtils.dip2Px(context, fLIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String strLJI;
        int iLIZ;
        C1IWJ c1iwj;
        float fLIZLLL;
        C1IWJ c1iwj2;
        C1IWJ c1iwj3;
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        C2226408h9 c2226408h9 = ((C1914530zoO) aLambdaS510S0200000_37.l1).f;
        String strLJI2 = null;
        if (c2226408h9 != null && (c1iwj3 = c2226408h9.LIZJ) != null) {
            strLJI = c1iwj3.LJI();
        } else {
            strLJI = null;
        }
        if (TextUtils.isEmpty(strLJI)) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((ViewGroup) aLambdaS510S0200000_37.l0).getContext(), R.color.__res_0x7f060018);
        } else {
            C2226408h9 c2226408h92 = ((C1914530zoO) aLambdaS510S0200000_37.l1).f;
            if (c2226408h92 != null && (c1iwj = c2226408h92.LIZJ) != null) {
                strLJI2 = c1iwj.LJI();
            }
            iLIZ = C0W7D.LIZ(strLJI2);
        }
        shapeDrawable.setSolidColor(iLIZ);
        Context context = ((ViewGroup) aLambdaS510S0200000_37.l0).getContext();
        C2226408h9 c2226408h93 = ((C1914530zoO) aLambdaS510S0200000_37.l1).f;
        if (c2226408h93 != null && (c1iwj2 = c2226408h93.LIZJ) != null) {
            fLIZLLL = c1iwj2.LIZLLL();
        } else {
            fLIZLLL = 4.0f;
        }
        shapeDrawable.setCornerRadius(UIUtils.dip2Px(context, fLIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Throwable th = (Throwable) obj;
        List<IMaterialBindingDataConsumer> list = ((MaterialBindingServiceImpl) aLambdaS510S0200000_37.l1).LIZ;
        List list2 = (List) aLambdaS510S0200000_37.l0;
        ArrayList arrayList = new ArrayList();
        for (IMaterialBindingDataConsumer iMaterialBindingDataConsumer : list) {
            if (list2.contains(iMaterialBindingDataConsumer)) {
                arrayList.add(iMaterialBindingDataConsumer);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((IMaterialBindingDataConsumer) next).checkCanApply()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((IMaterialBindingDataConsumer) it2.next()).onBindingAllData(null);
        }
        C1G59.LJIIIIZZ(ToolsLogBusiness.MaterialBinding.INSTANCE, "fetchBindings.onError", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1898110zNu postState = (C1898110zNu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        Integer numValueOf = Integer.valueOf(((ArrayList) ((ChapterListUIComponent) aLambdaS510S0200000_37.l1).s0().g).indexOf((ChapterDetail) aLambdaS510S0200000_37.l0));
        ChapterDetail chapterDetail = (ChapterDetail) aLambdaS510S0200000_37.l0;
        Intrinsics.checkNotNullParameter(chapterDetail, "<this>");
        return C1898110zNu.LIZ(postState, false, null, null, null, null, null, new UIEvent(new Pair(numValueOf, new C1897960zNf(chapterDetail, true))), null, 191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        float f;
        C1898200zO3 postState = (C1898200zO3) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        if (((Boolean) aLambdaS510S0200000_37.l0).booleanValue()) {
            f = -((ChapterPlayerUIComponent) aLambdaS510S0200000_37.l1).t0().getState().LJ;
        } else {
            f = ((ChapterPlayerUIComponent) aLambdaS510S0200000_37.l1).t0().getState().LJ;
        }
        return C1898200zO3.LIZ(postState, null, Float.valueOf(f / 2), false, null, 59);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageGroupPrePublishComponent imageGroupPrePublishComponent = (ImageGroupPrePublishComponent) aLambdaS510S0200000_37.l1;
        if (imageGroupPrePublishComponent.h) {
            ((Function1) aLambdaS510S0200000_37.l0).invoke(Boolean.FALSE);
        } else {
            List<InterfaceC741680SwN> listLJJIJLIJ = imageGroupPrePublishComponent.s0().LJJIJLIJ();
            ImageGroupPrePublishComponent imageGroupPrePublishComponent2 = (ImageGroupPrePublishComponent) aLambdaS510S0200000_37.l1;
            for (InterfaceC741680SwN interfaceC741680SwN : listLJJIJLIJ) {
                C0SG4 c0sg4 = (C0SG4) imageGroupPrePublishComponent2.e.getValue(imageGroupPrePublishComponent2, ImageGroupPrePublishComponent.k[3]);
                if (c0sg4 != null) {
                    c0sg4.LIZ(interfaceC741680SwN.getData(), DataDiff$Stage.PRE_PUBLISH_START);
                }
            }
            ((Function1) aLambdaS510S0200000_37.l0).invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SingleVideoPrePublishComponent singleVideoPrePublishComponent = (SingleVideoPrePublishComponent) aLambdaS510S0200000_37.l1;
        if (singleVideoPrePublishComponent.k) {
            ((Function1) aLambdaS510S0200000_37.l0).invoke(Boolean.FALSE);
        } else {
            List<InterfaceC741680SwN> listLJJIJLIJ = singleVideoPrePublishComponent.s0().LJJIJLIJ();
            SingleVideoPrePublishComponent singleVideoPrePublishComponent2 = (SingleVideoPrePublishComponent) aLambdaS510S0200000_37.l1;
            for (InterfaceC741680SwN interfaceC741680SwN : listLJJIJLIJ) {
                C0SG4 c0sg4 = (C0SG4) singleVideoPrePublishComponent2.h.getValue(singleVideoPrePublishComponent2, SingleVideoPrePublishComponent.q[7]);
                if (c0sg4 != null) {
                    c0sg4.LIZ(interfaceC741680SwN.getData(), DataDiff$Stage.PRE_PUBLISH_START);
                }
            }
            ((SingleVideoPrePublishComponent) aLambdaS510S0200000_37.l1).getClass();
            ((SingleVideoPrePublishComponent) aLambdaS510S0200000_37.l1).u0("try start pre publish");
            ((Function1) aLambdaS510S0200000_37.l0).invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SlidesPrePublishComponent slidesPrePublishComponent = (SlidesPrePublishComponent) aLambdaS510S0200000_37.l1;
        if (slidesPrePublishComponent.j) {
            ((Function1) aLambdaS510S0200000_37.l0).invoke(Boolean.FALSE);
        } else {
            List<InterfaceC741680SwN> listLJJIJLIJ = slidesPrePublishComponent.s0().LJJIJLIJ();
            SlidesPrePublishComponent slidesPrePublishComponent2 = (SlidesPrePublishComponent) aLambdaS510S0200000_37.l1;
            for (InterfaceC741680SwN interfaceC741680SwN : listLJJIJLIJ) {
                C0SG4 c0sg4 = (C0SG4) slidesPrePublishComponent2.g.getValue(slidesPrePublishComponent2, SlidesPrePublishComponent.l[4]);
                if (c0sg4 != null) {
                    c0sg4.LIZ(interfaceC741680SwN.getData(), DataDiff$Stage.PRE_PUBLISH_START);
                }
            }
            ((Function1) aLambdaS510S0200000_37.l0).invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        com.ss.android.ugc.aweme.trade.goods.mob.GoodsDetailNoActionPlugin goodsDetailNoActionPlugin = (com.ss.android.ugc.aweme.trade.goods.mob.GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1;
        goodsDetailNoActionPlugin.g = new C1907110zcQ((Window) aLambdaS510S0200000_37.l0, it, 0, "groupbuy_detail_effective_operation", new ALambdaS868S0100000_37(goodsDetailNoActionPlugin, 515), ((com.ss.android.ugc.aweme.trade.goods.mob.GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1).e, 196);
        ((com.ss.android.ugc.aweme.trade.goods.mob.GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1).LJ().g.LJJJJZ(1, "header_back_predraw").observeForever(new C1882530yym(new ALambdaS921S0100000_37((com.ss.android.ugc.aweme.trade.goods.mob.GoodsDetailNoActionPlugin) aLambdaS510S0200000_37.l1, 593)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        C1908530zei it = (C1908530zei) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -1292132087) {
            if (iHashCode != -1040011027) {
                if (iHashCode == 1470557208 && str.equals("REQUEST_ERROR")) {
                    C1916670zrq.LIZ.i("Dito", "REQUEST_ERROR");
                    ((DitoFragment) aLambdaS510S0200000_37.l1).q = System.currentTimeMillis();
                }
            } else if (str.equals("API_REQUEST_START")) {
                ((DitoFragment) aLambdaS510S0200000_37.l1).q = -1L;
                C1916670zrq.LIZ.i("Dito", "API_REQUEST_START");
            }
        } else if (str.equals("REQUEST_COMPLETE")) {
            C1916670zrq.LIZ.i("Dito", "REQUEST_COMPLETE");
            ((DitoFragment) aLambdaS510S0200000_37.l1).q = System.currentTimeMillis();
            DitoExtUtilsKt.LJIILJJIL(((DitoFragment) aLambdaS510S0200000_37.l1).cW(), ((DitoFragment) aLambdaS510S0200000_37.l1).ZV().LJIIIZ.LJIIIZ, (Function0) aLambdaS510S0200000_37.l0);
            if (((DitoFragment) aLambdaS510S0200000_37.l1).OV().LJJLIIIJILLIZJL().getValue() != null) {
                ((DitoFragment) aLambdaS510S0200000_37.l1).FW();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String str;
        String str2;
        MetricAffectingSpan weightedStyleSpan;
        Css cssLIZIZ;
        Map<String, FontFace> fontFaceMap;
        FontFace fontFace;
        List<FontResource> src;
        FontResource fontResource;
        String url;
        C1871700yhJ ifInlineTextData = (C1871700yhJ) obj;
        Intrinsics.checkNotNullParameter(ifInlineTextData, "$this$ifInlineTextData");
        Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS510S0200000_37.l1, 0);
        LogMonitor logMonitor = null;
        if (pair != null) {
            str = (String) pair.getFirst();
        } else {
            str = null;
        }
        Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS510S0200000_37.l1, 1);
        if (pair2 != null) {
            str2 = (String) pair2.getFirst();
        } else {
            str2 = null;
        }
        if (str != null && str.length() != 0 && (cssLIZIZ = C1869800yeF.LIZIZ((NodeHolder) aLambdaS510S0200000_37.l0)) != null && (fontFaceMap = cssLIZIZ.getFontFaceMap()) != null && (fontFace = fontFaceMap.get(str)) != null && (src = fontFace.getSrc()) != null && (fontResource = (FontResource) CollectionsKt___CollectionsKt.getOrNull(src, 0)) != null && (url = fontResource.getUrl()) != null) {
            NodeHolder nodeHolder = (NodeHolder) aLambdaS510S0200000_37.l0;
            Context context = nodeHolder.LIZ;
            C1869320ydT c1869320ydT = nodeHolder.LJFF;
            if (c1869320ydT != null) {
                logMonitor = c1869320ydT.LJIIIIZZ;
            }
            ifInlineTextData.LJIIJJI = new CustomTypefaceSpan(context, url, logMonitor);
        } else {
            if (Intrinsics.areEqual(str2, LiveAudienceAvatarConfig.DEFAULT)) {
                weightedStyleSpan = new StyleSpan(0);
            } else if (Intrinsics.areEqual(str2, "bold")) {
                weightedStyleSpan = new StyleSpan(1);
            } else if (str2 == null) {
                weightedStyleSpan = new StyleSpan(0);
            } else {
                weightedStyleSpan = new WeightedStyleSpan(StringsKt__StringNumberConversionsKt.toIntOrNull(str2));
            }
            ifInlineTextData.LJIIIZ = weightedStyleSpan;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        int iLJL;
        String strReplace$default;
        String strReplace$default2;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C163D.LIZIZ(((PoiCollectRequest) aLambdaS510S0200000_37.l1).LIZ)) {
            iLJL = SimpleLocationHelper.Companion.isLocationEnabled();
        } else {
            iLJL = C2401111IsM.LIZIZ.LJL((String) PoiCollectPageLocationSetting.LIZLLL.getValue());
        }
        Map<String, Object> map = ((C1908480zed) aLambdaS510S0200000_37.l0).LIZIZ;
        LocationResult locationResult = (LocationResult) it.getFirst();
        if (locationResult != null) {
            String strValueOf = String.valueOf(locationResult.getLatitude());
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strValueOf.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strEncodeToString, "\n", "", false, 4, (Object) null);
            byte[] bytes2 = String.valueOf(locationResult.getLongitude()).getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            String strEncodeToString2 = Base64.encodeToString(bytes2, 0);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(...)");
            strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strEncodeToString2, "\n", "", false, 4, (Object) null);
        } else {
            strReplace$default = "";
            strReplace$default2 = "";
        }
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "run(...)");
        Map<String, Object> map2 = ((C1908480zed) aLambdaS510S0200000_37.l0).LIZJ;
        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "run(...)");
        return ((PoiCollectRequest.DitoMPoiRequestApi) ((PoiCollectRequest) aLambdaS510S0200000_37.l1).LIZJ.getValue()).getDitoData("poi_collect", iLJL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strReplace$default, strReplace$default2).map(new AFunctionS469S0100000_37((Function1) new ALambdaS921S0100000_37((PoiCollectRequest) aLambdaS510S0200000_37.l1, 322), 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        long jMin;
        long jMin2;
        C1906430zbK it = (C1906430zbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Bundle arguments = ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).LJ().getArguments();
        if (arguments != null) {
            jMin = arguments.getLong("dito_page_open_ts", ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).LJ().d);
        } else {
            jMin = ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).LJ().d;
        }
        long jLIZJ = C1915790zqQ.LIZJ(((DitoViewModel) aLambdaS510S0200000_37.l0).LJIIL().LIZIZ, 0L, 3);
        if (jMin > 0) {
            jMin = Math.min(jLIZJ, jMin);
        }
        ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).c.LJ(Long.valueOf(jMin));
        Long lLIZIZ = ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).c.LIZIZ();
        if (lLIZIZ != null) {
            jMin2 = lLIZIZ.longValue();
        } else {
            jMin2 = ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).LJ().d;
        }
        ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).c.LJIIL(Long.valueOf(jLIZJ));
        long jLIZJ2 = C1915790zqQ.LIZJ(((DitoViewModel) aLambdaS510S0200000_37.l0).LJIIL().LIZLLL, 0L, 3);
        if (jLIZJ2 > 0) {
            jMin2 = Math.min(jLIZJ2, jMin2);
        }
        DitoPagePerformancePlugin ditoPagePerformancePlugin = (DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1;
        C1916160zr1 c1916160zr1 = ditoPagePerformancePlugin.c;
        Bundle arguments2 = ditoPagePerformancePlugin.LJ().getArguments();
        if (arguments2 != null) {
            jMin2 = arguments2.getLong("dito_router_ts", jMin2);
        }
        c1916160zr1.LJIILIIL(Long.valueOf(jMin2));
        ((DitoPagePerformancePlugin) aLambdaS510S0200000_37.l1).c.LJFF(Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        PoiUgcTag poiUgcTag;
        Integer numValueOf;
        Integer numValueOf2;
        List<PoiUgcTag> tags;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiBundle poiBundle = ((PoiUgcCommentHeaderView) aLambdaS510S0200000_37.l1).z;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue()) {
            PoiUgcFeedHead poiUgcFeedHead = (PoiUgcFeedHead) aLambdaS510S0200000_37.l0;
            Integer numValueOf3 = null;
            if (poiUgcFeedHead != null && (tags = poiUgcFeedHead.getTags()) != null) {
                poiUgcTag = (PoiUgcTag) CollectionsKt___CollectionsKt.getOrNull(tags, 0);
            } else {
                poiUgcTag = null;
            }
            PoiUgcCommentHeaderView poiUgcCommentHeaderView = (PoiUgcCommentHeaderView) aLambdaS510S0200000_37.l1;
            if (poiUgcTag != null) {
                numValueOf = Integer.valueOf(poiUgcTag.getOptionType());
                numValueOf2 = Integer.valueOf(poiUgcTag.getSortBy());
                numValueOf3 = Integer.valueOf(poiUgcTag.getFilterBy());
            } else {
                numValueOf = null;
                numValueOf2 = null;
            }
            PoiUgcCommentHeaderView.LJJJLIIL(poiUgcCommentHeaderView, numValueOf, numValueOf2, numValueOf3, null, "click_tag_bar", 8);
            ((PoiUgcCommentHeaderView) aLambdaS510S0200000_37.l1).LJJJLL("click_poi_comment_module", "click_tag_bar");
        } else {
            PoiUgcCommentTagLayout poiUgcCommentTagLayout = ((PoiUgcCommentHeaderView) aLambdaS510S0200000_37.l1).x;
            if (poiUgcCommentTagLayout != null) {
                SmartHorizontalScrollView smartHorizontalScrollView = poiUgcCommentTagLayout.g;
                if (smartHorizontalScrollView != null) {
                    smartHorizontalScrollView.setVisibility(8);
                }
                LinearLayout linearLayout = poiUgcCommentTagLayout.f;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                FlowLayout flowLayout = poiUgcCommentTagLayout.h;
                if (flowLayout != null) {
                    flowLayout.setVisibility(0);
                }
                LinearLayout linearLayout2 = poiUgcCommentTagLayout.i;
                if (linearLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
                }
                Iterator it2 = ((ArrayList) poiUgcCommentTagLayout.j).iterator();
                while (it2.hasNext()) {
                    View view = (View) it2.next();
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                    marginLayoutParams.setMarginEnd(0);
                    FlowLayout flowLayout2 = poiUgcCommentTagLayout.h;
                    if (flowLayout2 != null) {
                        flowLayout2.addView(view, marginLayoutParams);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$76(kotlin.jvm.internal.ALambdaS510S0200000_37 r9, java.lang.Object r10) {
        /*
            com.ss.android.ugc.aweme.social.gif.GifEmojiListState r10 = (com.ss.android.ugc.aweme.social.gif.GifEmojiListState) r10
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Object r0 = r9.l0
            X.0dKc r0 = (X.C1050390dKc) r0
            if (r0 == 0) goto Lb4
            java.util.Map<java.lang.String, java.util.Set<java.lang.String>> r1 = r0.w
            if (r1 == 0) goto Lb4
            java.lang.String r0 = r10.getAwemeId()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r2 = r1.get(r0)
            java.util.Set r2 = (java.util.Set) r2
        L1d:
            java.lang.String r4 = ""
            r5 = 1
            r8 = 0
            if (r2 == 0) goto L3d
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder r0 = (com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder) r0
            java.lang.Object r0 = r0.getItem()
            com.ss.android.ugc.aweme.comment.model.GifEmoji r0 = (com.ss.android.ugc.aweme.comment.model.GifEmoji) r0
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L34
            r0 = r4
        L34:
            boolean r0 = r2.contains(r0)
            if (r0 != r5) goto L3d
        L3a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3d:
            java.lang.Object r7 = r9.l1
            com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder r7 = (com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder) r7
            kotlin.Lazy r0 = r7.e
            java.lang.Object r6 = r0.getValue()
            com.bytedance.jedi.arch.JediViewModel r6 = (com.bytedance.jedi.arch.JediViewModel) r6
            kotlin.jvm.internal.ALambdaS172S1100000_48 r3 = new kotlin.jvm.internal.ALambdaS172S1100000_48
            java.lang.String r1 = "comment_general_emoji_show"
            r0 = 21
            r3.<init>(r1, r7, r0)
            r7.withState(r6, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "has mob put "
            r1.append(r0)
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder r0 = (com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder) r0
            int r0 = r0.getAdapterPosition()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "gif_recommend_panel_show"
            com.ss.android.agilelogger.ALog.d(r0, r1)
            if (r2 != 0) goto L9f
            java.lang.Object r0 = r9.l0
            X.0dKc r0 = (X.C1050390dKc) r0
            if (r0 == 0) goto L3a
            java.util.Map<java.lang.String, java.util.Set<java.lang.String>> r3 = r0.w
            if (r3 == 0) goto L3a
            java.lang.String r2 = r10.getAwemeId()
            java.lang.String[] r1 = new java.lang.String[r5]
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder r0 = (com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder) r0
            java.lang.Object r0 = r0.getItem()
            com.ss.android.ugc.aweme.comment.model.GifEmoji r0 = (com.ss.android.ugc.aweme.comment.model.GifEmoji) r0
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L95
            r4 = r0
        L95:
            r1[r8] = r4
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.mutableSetOf(r1)
            r3.put(r2, r0)
            goto L3a
        L9f:
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder r0 = (com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder) r0
            java.lang.Object r0 = r0.getItem()
            com.ss.android.ugc.aweme.comment.model.GifEmoji r0 = (com.ss.android.ugc.aweme.comment.model.GifEmoji) r0
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto Lb0
            r4 = r0
        Lb0:
            r2.add(r4)
            goto L3a
        Lb4:
            r2 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS510S0200000_37.invoke$76(kotlin.jvm.internal.ALambdaS510S0200000_37, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Object obj2;
        Object obj3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Map<String, String> map;
        C1916580zrh c1916580zrh = (C1916580zrh) obj;
        GoodsDetailIDitoApiRequestBizWrapper goodsDetailIDitoApiRequestBizWrapper = (GoodsDetailIDitoApiRequestBizWrapper) aLambdaS510S0200000_37.l1;
        ConcurrentHashMap<String, Object> concurrentHashMap = goodsDetailIDitoApiRequestBizWrapper.LIZJ.i().z;
        String str8 = "";
        if (c1916580zrh == null) {
            obj2 = "";
        } else {
            obj2 = c1916580zrh;
        }
        concurrentHashMap.put("goods_detail_request_response", obj2);
        goodsDetailIDitoApiRequestBizWrapper.LIZJ.i().z.put("goods_detail_error_stack_trace", "");
        ConcurrentHashMap<String, Object> concurrentHashMap2 = goodsDetailIDitoApiRequestBizWrapper.LIZJ.i().z;
        if (c1916580zrh == null) {
            obj3 = "";
        } else {
            obj3 = c1916580zrh;
        }
        concurrentHashMap2.put("response_info_for_error_view", obj3);
        String string = null;
        if (c1916580zrh != null) {
            str = c1916580zrh.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "0")) {
            GoodsDetailIDitoApiRequestBizWrapper goodsDetailIDitoApiRequestBizWrapper2 = (GoodsDetailIDitoApiRequestBizWrapper) aLambdaS510S0200000_37.l1;
            Pair[] pairArr = new Pair[6];
            C1916720zrv c1916720zrv = ((C1916780zs1) aLambdaS510S0200000_37.l0).LIZ;
            if (c1916720zrv != null) {
                str4 = c1916720zrv.LIZ;
            } else {
                str4 = null;
            }
            pairArr[0] = TuplesKt.to("api_path", str4);
            if (c1916580zrh != null) {
                str5 = c1916580zrh.LIZJ;
            } else {
                str5 = null;
            }
            pairArr[1] = TuplesKt.to("api_log_id", str5);
            if (c1916580zrh != null) {
                str6 = c1916580zrh.LIZ;
            } else {
                str6 = null;
            }
            pairArr[2] = TuplesKt.to("status_code", str6);
            if (c1916580zrh != null) {
                str7 = c1916580zrh.LIZIZ;
            } else {
                str7 = null;
            }
            pairArr[3] = TuplesKt.to("status_msg", str7);
            C1916720zrv c1916720zrv2 = ((C1916780zs1) aLambdaS510S0200000_37.l0).LIZ;
            if (c1916720zrv2 != null) {
                map = c1916720zrv2.LIZIZ;
            } else {
                map = null;
            }
            pairArr[4] = TuplesKt.to("request_params", C02A9.LIZJ(map));
            pairArr[5] = TuplesKt.to("response_body", C02A9.LIZJ(c1916580zrh));
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (c1916580zrh != null) {
                string = c1916580zrh.toString();
            }
            goodsDetailIDitoApiRequestBizWrapper2.LIZIZ.LJFF("request_biz_error", string, mapMapOf);
        }
        ConcurrentHashMap<String, String> concurrentHashMap3 = ((GoodsDetailIDitoApiRequestBizWrapper) aLambdaS510S0200000_37.l1).LIZJ.i().B;
        if (c1916580zrh == null || (str2 = c1916580zrh.LIZ) == null) {
            str2 = "";
        }
        concurrentHashMap3.put("network_status_code", str2);
        if (c1916580zrh != null && (str3 = c1916580zrh.LIZIZ) != null) {
            str8 = str3;
        }
        concurrentHashMap3.put("network_status_message", str8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        ((GoodsDetailIDitoApiRequestBizWrapper) aLambdaS510S0200000_37.l1).LJI.invoke(th);
        GoodsDetailIDitoApiRequestBizWrapper goodsDetailIDitoApiRequestBizWrapper = (GoodsDetailIDitoApiRequestBizWrapper) aLambdaS510S0200000_37.l1;
        goodsDetailIDitoApiRequestBizWrapper.LIZJ.i().z.put("goods_detail_request_response", "");
        goodsDetailIDitoApiRequestBizWrapper.LIZJ.i().z.put("goods_detail_error_stack_trace", Log.getStackTraceString(th));
        GoodsDetailIDitoApiRequestBizWrapper goodsDetailIDitoApiRequestBizWrapper2 = (GoodsDetailIDitoApiRequestBizWrapper) aLambdaS510S0200000_37.l1;
        Pair[] pairArr = new Pair[3];
        C1916720zrv c1916720zrv = ((C1916780zs1) aLambdaS510S0200000_37.l0).LIZ;
        Map<String, String> map = null;
        if (c1916720zrv != null) {
            str = c1916720zrv.LIZ;
        } else {
            str = null;
        }
        pairArr[0] = TuplesKt.to("api_path", str);
        C1916720zrv c1916720zrv2 = ((C1916780zs1) aLambdaS510S0200000_37.l0).LIZ;
        if (c1916720zrv2 != null) {
            map = c1916720zrv2.LIZIZ;
        }
        pairArr[1] = TuplesKt.to("request_params", C02A9.LIZJ(map));
        pairArr[2] = TuplesKt.to("response_body", C02A9.LIZJ(th));
        goodsDetailIDitoApiRequestBizWrapper2.LIZIZ.LJFF("request_common_error", Log.getStackTraceString(th), MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Integer numValueOf;
        DataInfos default_data;
        List<CKGenericTemplateModel> template_list;
        DataInfos default_data2;
        List<CKGenericTemplateModel> template_list2;
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) obj;
        if (((TemplateRequestModel) aLambdaS510S0200000_37.l0).getSlide_panel() && (default_data2 = genericTemplatePanelData.getDefault_data()) != null && (template_list2 = default_data2.getTemplate_list()) != null) {
            Iterator<T> it = template_list2.iterator();
            while (it.hasNext()) {
                if (C0U81.LIZJ((CKGenericTemplateModel) it.next())) {
                    it.remove();
                }
            }
        }
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request finish request = ");
        sb.append((TemplateRequestModel) aLambdaS510S0200000_37.l0);
        sb.append(", data size = ");
        if (genericTemplatePanelData != null && (default_data = genericTemplatePanelData.getDefault_data()) != null && (template_list = default_data.getTemplate_list()) != null) {
            numValueOf = Integer.valueOf(template_list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        c731830SgU.LIZ(StringBuilderCache.release(sb));
        ((DefaultGenericTemplateRepository) aLambdaS510S0200000_37.l1).LIZJ.LJII.put("time_stamp_fetch_default_list_data_end", String.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((C756970Tfw) aLambdaS510S0200000_37.l1).LIZ.getSceneName());
        creativeMobEvent.appendParam("name", ((C1882910yzO) aLambdaS510S0200000_37.l0).LIZ);
        creativeMobEvent.appendParam("page_first_frame", ((C756970Tfw) aLambdaS510S0200000_37.l1).LJ);
        creativeMobEvent.appendParam("content_type", ((C756970Tfw) aLambdaS510S0200000_37.l1).LIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((C756970Tfw) aLambdaS510S0200000_37.l1).LIZJ);
        creativeMobEvent.appendParam("content_source", ((C756970Tfw) aLambdaS510S0200000_37.l1).LIZLLL);
        creativeMobEvent.appendParam("init", ((C1882910yzO) aLambdaS510S0200000_37.l0).LIZIZ);
        creativeMobEvent.appendParam("create", ((C1882910yzO) aLambdaS510S0200000_37.l0).LIZJ);
        creativeMobEvent.appendParam("start", ((C1882910yzO) aLambdaS510S0200000_37.l0).LIZLLL);
        creativeMobEvent.appendParam("resume", ((C1882910yzO) aLambdaS510S0200000_37.l0).LJ);
        creativeMobEvent.appendParam("pause", ((C1882910yzO) aLambdaS510S0200000_37.l0).LJFF);
        creativeMobEvent.appendParam("stop", ((C1882910yzO) aLambdaS510S0200000_37.l0).LJI);
        creativeMobEvent.appendParam("destroy", ((C1882910yzO) aLambdaS510S0200000_37.l0).LJII);
        C1882910yzO c1882910yzO = (C1882910yzO) aLambdaS510S0200000_37.l0;
        creativeMobEvent.appendParam("first_frame", c1882910yzO.LIZIZ + c1882910yzO.LIZJ + c1882910yzO.LIZLLL + c1882910yzO.LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        Object next;
        final CancellableContinuation result = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C433200Grz c433200Grz = C433200Grz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestTTSResults text:");
        sb.append(((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getText());
        sb.append(" speakerID:");
        sb.append(((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getSpeakerID());
        sb.append(" creationId:");
        String creationId = ((CreationData) aLambdaS510S0200000_37.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        sb.append(creationId);
        sb.append(" speed:");
        sb.append(((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getSpeed());
        C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb));
        Set<ReadTextModel> textTemplateReadSet = ((CreationData) aLambdaS510S0200000_37.l0).getEditorData().getProjectStickerData().getTextTemplateReadSet();
        NPTTSSlotInfo nPTTSSlotInfo = (NPTTSSlotInfo) aLambdaS510S0200000_37.l1;
        Iterator<T> it = textTemplateReadSet.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                ReadTextModel readTextModel = (ReadTextModel) next;
                if (Intrinsics.areEqual(readTextModel.getText(), nPTTSSlotInfo.getText()) && Intrinsics.areEqual(readTextModel.getSpeakerId(), nPTTSSlotInfo.getSpeakerID())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ReadTextModel readTextModel2 = (ReadTextModel) next;
        if (readTextModel2 != null && FileHelper.LIZ(readTextModel2.getFile())) {
            C433200Grz c433200Grz2 = C433200Grz.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestTTSResults hit cache text:");
            sb2.append(((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getText());
            sb2.append(" speakerID:");
            sb2.append(((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getSpeakerID());
            sb2.append(" outFile:");
            sb2.append(readTextModel2.getFile());
            C1G59.LIZJ(c433200Grz2, StringBuilderCache.release(sb2));
            String file = readTextModel2.getFile();
            Intrinsics.checkNotNull(file);
            String keyUUID = ((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getKeyUUID();
            Intrinsics.checkNotNullExpressionValue(keyUUID, "getKeyUUID(...)");
            C091P c091p = new C091P(-1, file, keyUUID, null, true);
            Result.m1866constructorimpl(c091p);
            result.resumeWith(c091p);
        } else {
            InterfaceC1882700yz3 interfaceC1882700yz3LIZ = C1882620yyv.LIZ(0);
            String text = ((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String speakerID = ((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getSpeakerID();
            Intrinsics.checkNotNullExpressionValue(speakerID, "getSpeakerID(...)");
            Float fValueOf = Float.valueOf(((NPTTSSlotInfo) aLambdaS510S0200000_37.l1).getSpeed());
            String creationId2 = ((CreationData) aLambdaS510S0200000_37.l0).getEditContextModel().getCreationId();
            if (creationId2 == null) {
                creationId2 = C500380Jd3.LIZ();
            }
            final NPTTSSlotInfo nPTTSSlotInfo2 = (NPTTSSlotInfo) aLambdaS510S0200000_37.l1;
            final CreationData creationData = (CreationData) aLambdaS510S0200000_37.l0;
            interfaceC1882700yz3LIZ.LIZIZ(text, speakerID, fValueOf, creationId2, false, new InterfaceC1101350eeo() { // from class: X.0yyu
                @Override // X.InterfaceC1101350eeo
                public final void LIZJ(int i) {
                    C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestTTSResults onFirstAudioReceived text:");
                    sb3.append(nPTTSSlotInfo2.getText());
                    C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                }

                @Override // X.InterfaceC1101350eeo
                public final void LIZLLL(int i) {
                    C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestTTSResults onConnectToServerSuc text:");
                    sb3.append(nPTTSSlotInfo2.getText());
                    C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                }

                @Override // X.InterfaceC1101350eeo
                public final void onCancel(int i) {
                    C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestTTSResults onCancel text:");
                    sb3.append(nPTTSSlotInfo2.getText());
                    C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                    CancellableContinuation<C091P> cancellableContinuation = result;
                    String keyUUID2 = nPTTSSlotInfo2.getKeyUUID();
                    Intrinsics.checkNotNullExpressionValue(keyUUID2, "getKeyUUID(...)");
                    C091P c091p2 = new C091P(-1, "", keyUUID2, "cancel", false);
                    Result.m1866constructorimpl(c091p2);
                    cancellableContinuation.resumeWith(c091p2);
                }

                @Override // X.InterfaceC1101350eeo
                public final void LJ(int i, String result2) {
                    Intrinsics.checkNotNullParameter(result2, "result");
                    C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestTTSResults onGetMetrics text:");
                    sb3.append(nPTTSSlotInfo2.getText());
                    C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                }

                @Override // X.InterfaceC1101350eeo
                public final void LIZ(int i, int i2, String msg, String str) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestTTSResults onFailure text:");
                    sb3.append(nPTTSSlotInfo2.getText());
                    sb3.append(" status:");
                    sb3.append(i2);
                    sb3.append(" msg:");
                    sb3.append(msg);
                    C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                    CancellableContinuation<C091P> cancellableContinuation = result;
                    String keyUUID2 = nPTTSSlotInfo2.getKeyUUID();
                    Intrinsics.checkNotNullExpressionValue(keyUUID2, "getKeyUUID(...)");
                    C091P c091p2 = new C091P(i2, "", keyUUID2, msg, false);
                    Result.m1866constructorimpl(c091p2);
                    cancellableContinuation.resumeWith(c091p2);
                }

                @Override // X.InterfaceC1101350eeo
                public final void LIZIZ(int i, String outFile, String speakerId, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(outFile, "outFile");
                    Intrinsics.checkNotNullParameter(speakerId, "speakerId");
                    C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestTTSResults onSuccess text:");
                    sb3.append(nPTTSSlotInfo2.getText());
                    sb3.append(" speakerID:");
                    sb3.append(nPTTSSlotInfo2.getSpeakerID());
                    sb3.append(" outFile:");
                    sb3.append(outFile);
                    C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                    String text2 = nPTTSSlotInfo2.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    String speakerID2 = nPTTSSlotInfo2.getSpeakerID();
                    Intrinsics.checkNotNullExpressionValue(speakerID2, "getSpeakerID(...)");
                    creationData.getEditorData().getProjectStickerData().getTextTemplateReadSet().add(new ReadTextModel(text2, speakerID2, null, outFile));
                    CancellableContinuation<C091P> cancellableContinuation = result;
                    String keyUUID2 = nPTTSSlotInfo2.getKeyUUID();
                    Intrinsics.checkNotNullExpressionValue(keyUUID2, "getKeyUUID(...)");
                    C091P c091p2 = new C091P(-1, outFile, keyUUID2, null, true);
                    Result.m1866constructorimpl(c091p2);
                    cancellableContinuation.resumeWith(c091p2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS510S0200000_37 aLambdaS510S0200000_37, Object obj) {
        String mvId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((InfiniSlideLogicComponent) aLambdaS510S0200000_37.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("enter_from", ((InfiniSlideLogicComponent) aLambdaS510S0200000_37.l1).getCreationData().getEditReportModel().getEnterFrom());
        String shootWay = ((InfiniSlideLogicComponent) aLambdaS510S0200000_37.l1).getCreationData().getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("mv_source", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getMvSource().getName());
        creativeMobEvent.appendParam("mv_type", 14);
        PixelPlasticModel pixelPlasticModel = ((InfiniSlideLogicComponent) aLambdaS510S0200000_37.l1).getCreationData().getPixelPlasticModel();
        if (pixelPlasticModel == null || (mvId = pixelPlasticModel.getMvId()) == null) {
            mvId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("mv_id", mvId);
        creativeMobEvent.appendParam("event_status", 1);
        creativeMobEvent.appendParam("success", 1);
        creativeMobEvent.appendParam("is_cache", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getDownloadModelHitCache() ? 1 : 0);
        creativeMobEvent.appendParam("download_duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getDownloadModelDuration());
        creativeMobEvent.appendParam("fetch_model_duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getFetchModelInfo());
        creativeMobEvent.appendParam("duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getTimestampEditFirstFrame() - ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getStartAlbumToEdit());
        creativeMobEvent.appendParam("duration_sensorial", System.currentTimeMillis() - ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getStartAlbumToEdit());
        creativeMobEvent.appendParam("apply_template_model_status", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getApplyModelStatus());
        creativeMobEvent.appendParam("apply_template_model_duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getApplyModelDuration());
        creativeMobEvent.appendParam("prepare_need", Boolean.valueOf(((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getPrepareNeed()));
        creativeMobEvent.appendParam("prepare_success", Boolean.valueOf(((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getPrepareSuccess()));
        creativeMobEvent.appendParam("prepare_duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getPrepareForPresetDuration());
        creativeMobEvent.appendParam("prepare_error_msg", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getPrepareErrorMsg());
        creativeMobEvent.appendParam("copy_duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getTarotPrepareDuration());
        creativeMobEvent.appendParam("copy_success", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getTarotPrepareSuccess() ? 1 : 0);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getMvSource().getName());
        creativeMobEvent.appendParam("apply_duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getTimestampApplyTemplateEnd() - ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getTimestampApplyTemplateStart());
        creativeMobEvent.appendParam("mv_ability", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getMvAbility());
        creativeMobEvent.appendParam("aigc_duration", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getAigcDuration());
        creativeMobEvent.appendParam("aigc_success", Boolean.valueOf(((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getAigcSuccess()));
        creativeMobEvent.appendParam("aigc_error_msg", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getAigcErrorMsg());
        creativeMobEvent.appendParam("template_resource_size", ((PixelPlasticContextModel) aLambdaS510S0200000_37.l0).getPerformanceMob().getResourceSize());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(com.bytedance.locallife.dito.performance.DitoComponentPerformancePlugin ditoComponentPerformancePlugin, C1909570zgO c1909570zgO, int i) {
        super(1);
        this.$t = i;
        this.l1 = ditoComponentPerformancePlugin;
        this.l0 = c1909570zgO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl, OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = oneKeyTemplateTaskImpl;
        this.l0 = oneKeyTemplateTaskImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(C1910390zhi c1910390zhi, C1910390zhi c1910390zhi2, com.bytedance.locallife.dito.model.BaseDitoModel<?> baseDitoModel) {
        super(1);
        this.$t = baseDitoModel;
        this.l1 = c1910390zhi;
        this.l0 = c1910390zhi2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(CubeContainerView cubeContainerView, CubeContainerView cubeContainerView2, Function1<? super com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = cubeContainerView;
        this.l0 = cubeContainerView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(PoiBusinessNoActionPlugin poiBusinessNoActionPlugin, Window window, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiBusinessNoActionPlugin;
        this.l0 = window;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(SlcTouchDelegateHelper slcTouchDelegateHelper, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = slcTouchDelegateHelper;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS510S0200000_37(com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = cubeContainerView;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS510S0200000_37(AiTextStickerTask aiTextStickerTask, AiTextStickerTask aiTextStickerTask2, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = aiTextStickerTask;
        this.l0 = aiTextStickerTask2;
    }
}
