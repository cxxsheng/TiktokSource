package kotlin.jvm.internal;

import X.AbstractC1869420ydd;
import X.C041T;
import X.C0QSP;
import X.C0R93;
import X.C1001050c32;
import X.C1015710cQg;
import X.C1015810cQq;
import X.C1015880cQx;
import X.C160M;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1875260yn3;
import X.C1875270yn4;
import X.C1877700yqz;
import X.C1897960zNf;
import X.C1905800zaJ;
import X.C1905870zaQ;
import X.C1908990zfS;
import X.C1909060zfZ;
import X.C1909230zfq;
import X.C1909850zgq;
import X.C1909860zgr;
import X.C1910320zhb;
import X.C1911190zj0;
import X.C1911200zj1;
import X.C1911990zkI;
import X.C1912090zkS;
import X.C1915920zqd;
import X.C1915930zqe;
import X.C1ITS;
import X.C1ITT;
import X.InterfaceC1869510ydm;
import X.InterfaceC1875210ymy;
import X.InterfaceC1910530zhw;
import X.InterfaceC1910540zhx;
import X.InterfaceC1917140zsb;
import X.InterfaceC207658167p;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.core.NetRequestTask;
import com.bytedance.creationkit.domainservice.recommend.NetRecommend;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout;
import com.bytedance.ies.ugc.aweme.evil.view.EvilImageView;
import com.bytedance.ies.ugc.aweme.evil.view.EvilTextView;
import com.bytedance.ies.ugc.aweme.evil.view.TempoHorizontalScrollView;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScrollView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTag;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.view.TempoFrameLayout;
import com.bytedance.locallife.tempo2.view.TempoLottieView;
import com.bytedance.locallife.tempo2.view.TempoTextView;
import com.bytedance.locallife.tempo2.view.holder.CustomTempoFrameLayout;
import com.bytedance.locallife.tempo2.view.holder.NodeLynxHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeTextHolder;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.net.EraseUploadMaskDagNet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.im.sdk.chat.ecomcs.EcomcsIMRoute;
import com.ss.android.ugc.aweme.newdetail.PoiDetailViewProvider;
import com.ss.android.ugc.aweme.newdetail.component.PoiTempoView;
import com.ss.android.ugc.aweme.newdetail.component.feed.PoiFeedScrollManager;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListUIComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKProcessorApplyGenericTemplateAction;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.xray.frame.FrameExtractJob;
import com.ss.android.ugc.gamora.editor.image.extract.ConcurrentImageGroupUploader;
import com.ss.bduploader.BDImageInfo;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS974S0100000_37 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(AbstractC1869420ydd abstractC1869420ydd, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC1869420ydd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(InterfaceC1875210ymy interfaceC1875210ymy, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1875210ymy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(InterfaceC1910530zhw interfaceC1910530zhw, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1910530zhw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(InterfaceC1910540zhx interfaceC1910540zhx, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1910540zhx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(C1ITS c1its, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1its;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(C1ITT c1itt, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1itt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TextView textView, int i) {
        super(2);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(EvilFrameLayout evilFrameLayout, int i) {
        super(2);
        this.$t = i;
        this.l0 = evilFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(EvilImageView evilImageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = evilImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TempoHorizontalScrollView tempoHorizontalScrollView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoHorizontalScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TempoScrollView tempoScrollView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(PoiDetailTagDitoView poiDetailTagDitoView, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiDetailTagDitoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TempoView tempoView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TempoFrameLayout tempoFrameLayout, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(com.bytedance.locallife.tempo2.view.TempoHorizontalScrollView tempoHorizontalScrollView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoHorizontalScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TempoLottieView tempoLottieView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoLottieView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(com.bytedance.locallife.tempo2.view.TempoScrollView tempoScrollView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TempoTextView tempoTextView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(NodeLynxHolder nodeLynxHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = nodeLynxHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(NodeTextHolder nodeTextHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = nodeTextHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(TempoTextViewV2 tempoTextViewV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoTextViewV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(EraseUploadMaskDagNet eraseUploadMaskDagNet, int i) {
        super(2);
        this.$t = i;
        this.l0 = eraseUploadMaskDagNet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiDetailTagDitoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(FrameExtractParams frameExtractParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = frameExtractParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(EcomcsIMRoute ecomcsIMRoute, int i) {
        super(2);
        this.$t = i;
        this.l0 = ecomcsIMRoute;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(PoiDetailViewProvider poiDetailViewProvider, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiDetailViewProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(PoiFeedScrollManager poiFeedScrollManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiFeedScrollManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(ChapterListUIComponent chapterListUIComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = chapterListUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction, int i) {
        super(2);
        this.$t = i;
        this.l0 = cKProcessorApplyGenericTemplateAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, int i) {
        super(2);
        this.$t = i;
        this.l0 = optimizeApplyGenericTemplateActionWithProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(GenericTemplateEditComponent genericTemplateEditComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = genericTemplateEditComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(ConcurrentImageGroupUploader concurrentImageGroupUploader, int i) {
        super(2);
        this.$t = i;
        this.l0 = concurrentImageGroupUploader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS974S0100000_37(ObservableEmitter observableEmitter, ObservableEmitter<CKGenericTemplateRecommendData> observableEmitter2) {
        super(2);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(ISlcTemplateCreateListener iSlcTemplateCreateListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = iSlcTemplateCreateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(PoiCardPreloadManager poiCardPreloadManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiCardPreloadManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(com.bytedance.ies.ugc.aweme.evil.view.TempoLottieView tempoLottieView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoLottieView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiUgcSameUserRateFoldedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(EvilTextView evilTextView, int i) {
        super(2);
        this.$t = i;
        this.l0 = evilTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(NetRequestTask netRequestTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = netRequestTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(OneClickFilmSlideComponent oneClickFilmSlideComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = oneClickFilmSlideComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS974S0100000_37(CustomTempoFrameLayout customTempoFrameLayout, int i) {
        super(2);
        this.$t = i;
        this.l0 = customTempoFrameLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        ((InterfaceC1910540zhx) aLambdaS974S0100000_37.l0).LJIJJ((Integer) obj, (Float) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        ((InterfaceC1910530zhw) aLambdaS974S0100000_37.l0).LJIJJ((Integer) obj, (Float) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.ImageView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.ScrollView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        CubeConfig cubeConfig = (CubeConfig) obj;
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        ((PoiCardPreloadManager) aLambdaS974S0100000_37.l0).LIZLLL.add(cubeConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        CubeConfig cubeConfig = (CubeConfig) obj;
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        ((PoiCardPreloadManager) aLambdaS974S0100000_37.l0).LIZLLL.add(cubeConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((InterfaceC1869510ydm) obj, "<anonymous parameter 0>");
        ((TempoView) aLambdaS974S0100000_37.l0).LJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((InterfaceC1869510ydm) obj, "<anonymous parameter 0>");
        C1869390yda.LIZ("TempoEngineLog", new ALambdaS868S0100000_37((AbstractC1869420ydd) aLambdaS974S0100000_37.l0, 233));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.FrameLayout*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.HorizontalScrollView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.ImageView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.ScrollView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*androidx.appcompat.widget.AppCompatTextView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.FrameLayout*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((PoiUgcSameUserRateFoldedView) aLambdaS974S0100000_37.l0).LJJJJI();
            ((PoiUgcSameUserRateFoldedView) aLambdaS974S0100000_37.l0).LJJJLIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((PoiUgcSameUserRateFoldedView) aLambdaS974S0100000_37.l0).LJJJJI();
            ((PoiUgcSameUserRateFoldedView) aLambdaS974S0100000_37.l0).LJJJLIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((TextView) aLambdaS974S0100000_37.l0).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.FrameLayout*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*com.facebook.drawee.view.DraweeView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*androidx.appcompat.widget.AppCompatTextView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        super/*android.widget.HorizontalScrollView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        SlcTemplateLoadResult slcTemplateLoadResult = (SlcTemplateLoadResult) obj;
        ((ISlcTemplateCreateListener) aLambdaS974S0100000_37.l0).notifyTemplateCreate(new SlcTemplateCreateResult((SlcTemplateViewInfo) obj2, slcTemplateLoadResult.getRootElement(), slcTemplateLoadResult.isHitCache(), slcTemplateLoadResult.getGeckoVersion(), slcTemplateLoadResult.getGeckoErrorCode(), slcTemplateLoadResult.getGeckoErrorMsg(), slcTemplateLoadResult.getLoadFrom(), slcTemplateLoadResult.getLoadSeq(), slcTemplateLoadResult.getTemplateJsonStr()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        SlcTemplateLoadResult slcTemplateLoadResult = (SlcTemplateLoadResult) obj;
        ((ISlcTemplateCreateListener) aLambdaS974S0100000_37.l0).notifyTemplateCreate(new SlcTemplateCreateResult((SlcTemplateViewInfo) obj2, slcTemplateLoadResult.getRootElement(), slcTemplateLoadResult.isHitCache(), slcTemplateLoadResult.getGeckoVersion(), slcTemplateLoadResult.getGeckoErrorCode(), slcTemplateLoadResult.getGeckoErrorMsg(), slcTemplateLoadResult.getLoadFrom(), slcTemplateLoadResult.getLoadSeq(), slcTemplateLoadResult.getTemplateJsonStr()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        CKGenericTemplateRecommendData cKGenericTemplateRecommendData = (CKGenericTemplateRecommendData) obj;
        NetRecommend.RecommendResultNullException recommendResultNullException = (NetRecommend.RecommendResultNullException) obj2;
        if (cKGenericTemplateRecommendData != null) {
            ((InterfaceC1875210ymy) aLambdaS974S0100000_37.l0).LIZ(cKGenericTemplateRecommendData);
        } else if (recommendResultNullException != null) {
            InterfaceC1875210ymy interfaceC1875210ymy = (InterfaceC1875210ymy) aLambdaS974S0100000_37.l0;
            int code = recommendResultNullException.getCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(recommendResultNullException.getMsg());
            sb.append('_');
            sb.append(recommendResultNullException.getLogId());
            interfaceC1875210ymy.onError(code, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        LogMonitor logMonitor;
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        NodeLynxHolder nodeLynxHolder = (NodeLynxHolder) aLambdaS974S0100000_37.l0;
        nodeLynxHolder.getClass();
        C1869320ydT c1869320ydT = nodeLynxHolder.LJFF;
        if (c1869320ydT != null && (logMonitor = c1869320ydT.LJIIIIZZ) != null) {
            logMonitor.logError("component_lynx", iIntValue, errorMsg, new Pair[0]);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        LogMonitor logMonitor;
        String msg = (String) obj;
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        NodeTextHolder nodeTextHolder = (NodeTextHolder) aLambdaS974S0100000_37.l0;
        C1869320ydT c1869320ydT = nodeTextHolder.LJFF;
        if (c1869320ydT != null && (logMonitor = c1869320ydT.LJIIIIZZ) != null) {
            logMonitor.logError(nodeTextHolder.LJIILJJIL, nodeTextHolder.LJIILL, msg, new Pair<>(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (((C1ITS) aLambdaS974S0100000_37.l0).LIZJ.length() <= 0 && ((C1ITS) aLambdaS974S0100000_37.l0).LIZIZ.length() <= 0) {
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (((EraseUploadMaskDagNet) aLambdaS974S0100000_37.l0).LJ().LIZIZ.length() > 0) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (((C1ITT) aLambdaS974S0100000_37.l0).LIZJ.length() <= 0 && ((C1ITT) aLambdaS974S0100000_37.l0).LIZIZ.length() <= 0) {
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS974S0100000_37 r1, java.lang.Object r2, java.lang.Object r3) {
        /*
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData r2 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData) r2
            com.bytedance.creationkit.domainservice.recommend.NetRecommend$RecommendResultNullException r3 = (com.bytedance.creationkit.domainservice.recommend.NetRecommend.RecommendResultNullException) r3
            java.lang.Object r0 = r1.l0
            com.bytedance.creationkit.domainservice.core.NetRequestTask r0 = (com.bytedance.creationkit.domainservice.core.NetRequestTask) r0
            r0.getClass()
            if (r2 != 0) goto L2e
            java.lang.Object r0 = r1.l0
            com.bytedance.creationkit.domainservice.core.NetRequestTask r0 = (com.bytedance.creationkit.domainservice.core.NetRequestTask) r0
            X.0ymz r2 = r0.LIZLLL
            if (r3 != 0) goto L23
            r1 = -1
        L16:
            java.lang.String r0 = ""
        L18:
            r2.onError(r1, r0)
            if (r3 == 0) goto L20
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        L20:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L23:
            int r1 = r3.getCode()
            java.lang.String r0 = r3.getMsg()
            if (r0 != 0) goto L18
            goto L16
        L2e:
            java.lang.Object r0 = r1.l0
            com.bytedance.creationkit.domainservice.core.NetRequestTask r0 = (com.bytedance.creationkit.domainservice.core.NetRequestTask) r0
            X.0ymz r0 = r0.LIZLLL
            r0.LIZ(r2)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS974S0100000_37.invoke$3(kotlin.jvm.internal.ALambdaS974S0100000_37, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (((C1ITT) aLambdaS974S0100000_37.l0).LIZJ.length() > 0) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String errMsg = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (iIntValue == -3) {
            ((EcomcsIMRoute) aLambdaS974S0100000_37.l0).showToast(AppContextManager.INSTANCE.getApplicationContext(), "已取消加载");
        } else {
            ((EcomcsIMRoute) aLambdaS974S0100000_37.l0).showToast(AppContextManager.INSTANCE.getApplicationContext(), "网络错误，请重试");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String tip = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(tip, "tip");
        if (tip.length() > 0) {
            if (zBooleanValue) {
                ((CKProcessorApplyGenericTemplateAction) aLambdaS974S0100000_37.l0).LIZLLL.invoke(tip);
            } else {
                CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction = (CKProcessorApplyGenericTemplateAction) aLambdaS974S0100000_37.l0;
                if (!cKProcessorApplyGenericTemplateAction.LJIIIIZZ) {
                    cKProcessorApplyGenericTemplateAction.LIZLLL.invoke(tip);
                    ((CKProcessorApplyGenericTemplateAction) aLambdaS974S0100000_37.l0).LJIIIIZZ = true;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        CKGenericTemplateRecommendData cKGenericTemplateRecommendData = (CKGenericTemplateRecommendData) obj;
        NetRecommend.RecommendResultNullException recommendResultNullException = (NetRecommend.RecommendResultNullException) obj2;
        if (cKGenericTemplateRecommendData != null) {
            ((ObservableEmitter) aLambdaS974S0100000_37.l0).onNext(cKGenericTemplateRecommendData);
            ((ObservableEmitter) aLambdaS974S0100000_37.l0).onComplete();
        } else {
            ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS974S0100000_37.l0;
            if (recommendResultNullException == null) {
                recommendResultNullException = new NetRecommend.RecommendResultNullException(-2, "fetch recommend fail", "");
            }
            observableEmitter.onError(recommendResultNullException);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String tip = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(tip, "tip");
        if (tip.length() > 0) {
            if (zBooleanValue) {
                Function1<String, Unit> function1 = ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS974S0100000_37.l0).LIZ.LJFF;
                if (function1 != null) {
                    function1.invoke(tip);
                }
            } else {
                OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS974S0100000_37.l0;
                if (!optimizeApplyGenericTemplateActionWithProcess.LJFF) {
                    Function1<String, Unit> function12 = optimizeApplyGenericTemplateActionWithProcess.LIZ.LJFF;
                    if (function12 != null) {
                        function12.invoke(tip);
                    }
                    ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS974S0100000_37.l0).LJFF = true;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        C0QSP data = (C0QSP) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        GenericTemplateEditComponent genericTemplateEditComponent = (GenericTemplateEditComponent) aLambdaS974S0100000_37.l0;
        genericTemplateEditComponent.u = data;
        genericTemplateEditComponent.v = (NPDynamicSlotInfo) ((ArrayList) genericTemplateEditComponent.f13353t).get(iIntValue);
        ((GenericTemplateEditComponent) aLambdaS974S0100000_37.l0).e.LJI(Long.valueOf(data.getStartTime()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String musicId = (String) obj;
        C1875260yn3 updateRequestModel = (C1875260yn3) obj2;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(updateRequestModel, "updateRequestModel");
        ((OneClickFilmSlideComponent) aLambdaS974S0100000_37.l0).getClass();
        C1875270yn4 c1875270yn4 = updateRequestModel.LIZIZ;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(c1875270yn4.LJFF);
        String json = GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf(musicId));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        mutableMap.put("music_id_list", json);
        return C1875260yn3.LIZ(updateRequestModel, C1875270yn4.LIZ(c1875270yn4, null, mutableMap, 31));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String msg = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        FrameExtractJob frameExtractJob = FrameExtractJob.LIZ;
        String scene = ((FrameExtractParams) aLambdaS974S0100000_37.l0).getScene();
        if (str == null) {
            str = "";
        }
        frameExtractJob.getClass();
        CreativeMonitorExperiment.LJII("xray_frame_extract", new ALambdaS7S3000000_37(msg, str, scene, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        ((Number) obj).intValue();
        InterfaceC1917140zsb observer = (InterfaceC1917140zsb) obj2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        PoiFeedScrollManager poiFeedScrollManager = (PoiFeedScrollManager) aLambdaS974S0100000_37.l0;
        Rect other = observer.getLocation();
        poiFeedScrollManager.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        if (PoiFeedScrollManager.LJIIJ(other)) {
            float f = other.top + ((other.bottom - r1) / 2.0f);
            Rect rect = poiFeedScrollManager.LJ;
            int i = rect.top;
            int i2 = rect.bottom;
            if (f >= i && f <= i2 && !observer.LJJIIZI()) {
                observer.setHalfShown(true);
                observer.LJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((C1897960zNf) obj2, "<unused var>");
        ((ChapterListUIComponent) aLambdaS974S0100000_37.l0).s0().LJFF(iIntValue);
        if (iIntValue < ((ArrayList) ((ChapterListUIComponent) aLambdaS974S0100000_37.l0).s0().g).size()) {
            VideoChapterManager.ChapterPlayerImpl chapterPlayerImpl = ((ChapterListUIComponent) aLambdaS974S0100000_37.l0).s0().h;
            ChapterListUIComponent chapterListUIComponent = (ChapterListUIComponent) aLambdaS974S0100000_37.l0;
            chapterPlayerImpl.pause();
            chapterPlayerImpl.LJII(2, ((ChapterDetail) ((ArrayList) chapterListUIComponent.s0().g).get(iIntValue)).getTimestamp());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        BDImageInfo infoNotNull = (BDImageInfo) obj2;
        Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ConcurrentImageGroupUploader) aLambdaS974S0100000_37.l0).LIZLLL);
        sb.append(" index:");
        sb.append(iIntValue);
        sb.append(" complete");
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ConcurrentImageGroupUploader concurrentImageGroupUploader = (ConcurrentImageGroupUploader) aLambdaS974S0100000_37.l0;
        concurrentImageGroupUploader.LJI.put(concurrentImageGroupUploader.LIZ.get(iIntValue), infoNotNull);
        ConcurrentImageGroupUploader concurrentImageGroupUploader2 = (ConcurrentImageGroupUploader) aLambdaS974S0100000_37.l0;
        concurrentImageGroupUploader2.LJFF.put(concurrentImageGroupUploader2.LIZ.get(iIntValue), 100);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        int iCoerceAtMost;
        int iCeil;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        C1877700yqz c1877700yqz = ((TempoTextViewV2) aLambdaS974S0100000_37.l0).f;
        Integer num = c1877700yqz.LJIIIZ;
        Integer num2 = c1877700yqz.LJIIJJI;
        int height = 0;
        if (num2 != null && iIntValue == num2.intValue() && num != null) {
            int iIntValue3 = (num.intValue() - c1877700yqz.LJ) - c1877700yqz.LJFF;
            if (c1877700yqz.LJII != iIntValue3) {
                c1877700yqz.LJII = iIntValue3;
                c1877700yqz.LJIIJ = null;
            }
            iCoerceAtMost = num.intValue();
        } else {
            c1877700yqz.LJIIJJI = Integer.valueOf(iIntValue);
            int size = View.MeasureSpec.getSize(iIntValue);
            int mode = View.MeasureSpec.getMode(iIntValue);
            int i = c1877700yqz.LJ;
            int i2 = c1877700yqz.LJFF;
            CharSequence charSequence = c1877700yqz.LIZ;
            if (mode != 1073741824) {
                if (charSequence != null && charSequence.length() != 0) {
                    iCeil = (int) Math.ceil(Layout.getDesiredWidth(charSequence, c1877700yqz.LJI));
                } else {
                    iCeil = 0;
                }
                iCoerceAtMost = iCeil + i + i2;
                if (mode == Integer.MIN_VALUE) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, size);
                }
            } else {
                iCoerceAtMost = size;
            }
            int i3 = (iCoerceAtMost - c1877700yqz.LJ) - c1877700yqz.LJFF;
            if (c1877700yqz.LJII != i3) {
                c1877700yqz.LJII = i3;
                c1877700yqz.LJIIJ = null;
            }
            c1877700yqz.LJIIIZ = Integer.valueOf(iCoerceAtMost);
        }
        int size2 = View.MeasureSpec.getSize(iIntValue2);
        int mode2 = View.MeasureSpec.getMode(iIntValue2);
        TempoTextViewV2 tempoTextViewV2 = (TempoTextViewV2) aLambdaS974S0100000_37.l0;
        C1877700yqz c1877700yqz2 = tempoTextViewV2.f;
        int i4 = c1877700yqz2.LIZJ;
        if (mode2 != 1073741824) {
            Layout layoutLIZ = c1877700yqz2.LIZ();
            if (layoutLIZ != null) {
                if (tempoTextViewV2.f.LIZIZ != TextUtils.TruncateAt.END && i4 < layoutLIZ.getLineCount()) {
                    height = layoutLIZ.getLineBottom(i4 - 1);
                } else {
                    height = layoutLIZ.getHeight();
                }
            }
            int paddingTop = height + tempoTextViewV2.getPaddingTop() + tempoTextViewV2.getPaddingBottom();
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(size2, paddingTop);
            } else {
                size2 = paddingTop;
            }
        }
        ((TempoTextViewV2) aLambdaS974S0100000_37.l0).setMeasuredDimension(iCoerceAtMost, size2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String str;
        Object objCreateFailure;
        Map<String, String> template;
        Context context = (Context) obj;
        C1910320zhb ditoTreeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ditoTreeNode, "ditoTreeNode");
        C1905870zaQ c1905870zaQ = ((PoiDetailViewProvider) aLambdaS974S0100000_37.l0).LIZ;
        DitoNode ditoNode = ditoTreeNode.LIZ;
        if (ditoNode != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        c1905870zaQ.getClass();
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("containerType");
            if (C041T.LIZ(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                PoiTempoView poiTempoViewLIZIZ = c1905870zaQ.LIZIZ(context, queryParameter);
                if (poiTempoViewLIZIZ != null) {
                    return poiTempoViewLIZIZ;
                }
            }
            String queryParameter2 = uri.getQueryParameter("channel");
            String queryParameter3 = uri.getQueryParameter("bundle");
            if (C041T.LIZ(queryParameter2) && C041T.LIZ(queryParameter3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter2);
                sb.append('/');
                sb.append(queryParameter3);
                PoiTempoView poiTempoViewLIZIZ2 = c1905870zaQ.LIZIZ(context, StringBuilderCache.release(sb));
                if (poiTempoViewLIZIZ2 != null) {
                    return poiTempoViewLIZIZ2;
                }
            }
            objCreateFailure = new PoiTempoView(context);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.dit15", "cv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new PoiTempoView(context);
        }
        return (BaseDitoView) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String str;
        Object objCreateFailure;
        Map<String, String> template;
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        C1905870zaQ c1905870zaQ = ((PoiDetailViewProvider) aLambdaS974S0100000_37.l0).LIZ;
        DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        c1905870zaQ.getClass();
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("containerType");
            if (C041T.LIZ(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                C1905800zaJ c1905800zaJLIZ = c1905870zaQ.LIZ(queryParameter, viewModel, treeNode);
                if (c1905800zaJLIZ != null) {
                    return c1905800zaJLIZ;
                }
            }
            String queryParameter2 = uri.getQueryParameter("channel");
            String queryParameter3 = uri.getQueryParameter("bundle");
            if (C041T.LIZ(queryParameter2) && C041T.LIZ(queryParameter3)) {
                C1905800zaJ c1905800zaJLIZ2 = c1905870zaQ.LIZ(queryParameter2 + '/' + queryParameter3, viewModel, treeNode);
                if (c1905800zaJLIZ2 != null) {
                    return c1905800zaJLIZ2;
                }
            }
            objCreateFailure = new C1905800zaJ(viewModel, treeNode) { // from class: X.0zaO
            };
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.dit15", "cmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new C1905800zaJ(viewModel, treeNode) { // from class: X.0zaP
            };
        }
        return (BaseDitoModel) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String str;
        String backendType;
        String cityCode;
        String str2;
        int iIntValue = ((Number) obj).intValue();
        PoiTag poiTag = (PoiTag) obj2;
        Intrinsics.checkNotNullParameter(poiTag, "poiTag");
        kotlin.Pair<String, Integer> value = ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDataCenter().LJZI().getValue();
        if (value != null && value.getSecond().intValue() == 0) {
            return Boolean.FALSE;
        }
        String strLJJJJJ = ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).LJJJJJ(iIntValue);
        if (Intrinsics.areEqual(((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).F, strLJJJJJ)) {
            return Boolean.FALSE;
        }
        ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDataCenter().LJJJJZI(1, "pn_select_poi_common_tag").setValue(new JSONObject().put("data", poiTag));
        String strLIZ = C1912090zkS.LIZ(((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getModel());
        String str3 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDataCenter().LJJIL().setValue(new C1909860zgr(strLJJJJJ, new ALambdaS118S1200000_37((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0, strLIZ, poiTag, 8)));
        ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDitoViewModel().A.put("city_tab_rank", Integer.valueOf(iIntValue));
        ConcurrentHashMap<String, Object> concurrentHashMap = ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDitoViewModel().A;
        String displayText = poiTag.getDisplayText();
        if (displayText == null) {
            displayText = "";
        }
        concurrentHashMap.put("city_tab_name", displayText);
        ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDitoViewModel().A.put("city_tab_option_type", Integer.valueOf(poiTag.getOptionType()));
        PoiDetailTagDitoView poiDetailTagDitoView = (PoiDetailTagDitoView) aLambdaS974S0100000_37.l0;
        poiDetailTagDitoView.F = strLJJJJJ;
        C1915930zqe<C1911200zj1> c1915930zqeLJJJJJL = poiDetailTagDitoView.getDataCenter().LJJJJJL();
        C1908990zfS model = ((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        c1915930zqeLJJJJJL.setValue(new C1911200zj1(str, new ALambdaS868S0100000_37((PoiDetailTagDitoView) aLambdaS974S0100000_37.l0, 199)));
        PoiDetailTagDitoView poiDetailTagDitoView2 = (PoiDetailTagDitoView) aLambdaS974S0100000_37.l0;
        String str4 = poiDetailTagDitoView2.D;
        String displayText2 = poiTag.getDisplayText();
        if (displayText2 == null) {
            displayText2 = "";
        }
        PoiBundle poiBundle = poiDetailTagDitoView2.v;
        if (poiBundle != null) {
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "poi_page");
            c1909230zfq.LJ("from_tab", str4);
            c1909230zfq.LJ("to_tab", displayText2);
            c1909230zfq.LIZ(poiDetailTagDitoView2.C + 1, "from_tab_index");
            c1909230zfq.LIZ(iIntValue + 1, "to_tab_index");
            c1909230zfq.LJ("poi_id", poiBundle.poiId);
            PoiDetail poiDetail = poiDetailTagDitoView2.w;
            if (poiDetail != null) {
                backendType = poiDetail.getBackendType();
            } else {
                backendType = null;
            }
            c1909230zfq.LJ("poi_backend_type", backendType);
            InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
            PoiDetail poiDetail2 = poiDetailTagDitoView2.w;
            if (poiDetail2 != null) {
                cityCode = poiDetail2.getCityCode();
            } else {
                cityCode = null;
            }
            if (interfaceC207658167pLJIILL.LIZ(cityCode)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c1909230zfq.LJ("poi_device_samecity", str2);
            c1909230zfq.LJ("poi_enter_id", poiBundle.sessionId);
            c1909230zfq.LJ("poi_enter_page", poiBundle.from);
            String str5 = poiBundle.enterMethod;
            if (str5 == null && (str5 = poiBundle.clickMethod) == null) {
                str5 = "";
            }
            c1909230zfq.LJ("poi_enter_method", str5);
            c1909230zfq.LJ("tab_type", "feed_tab");
            C1015810cQq c1015810cQqLIZIZ = new C1015710cQg(null).LIZ().LIZIZ(new ALambdaS136S0101000_37(poiDetailTagDitoView2, iIntValue, 0));
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder.builder()");
            c1015810cQqLIZIZ.LIZJ("switch_tab", map);
        }
        PoiDetailTagDitoView poiDetailTagDitoView3 = (PoiDetailTagDitoView) aLambdaS974S0100000_37.l0;
        poiDetailTagDitoView3.C = iIntValue;
        String displayText3 = poiTag.getDisplayText();
        if (displayText3 != null) {
            str3 = displayText3;
        }
        poiDetailTagDitoView3.D = str3;
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS974S0100000_37 aLambdaS974S0100000_37, Object obj, Object obj2) {
        String str;
        String backendType;
        String cityCode;
        String str2;
        int iIntValue = ((Number) obj).intValue();
        com.ss.android.ugc.aweme.dito.poi.entity.PoiTag poiTag = (com.ss.android.ugc.aweme.dito.poi.entity.PoiTag) obj2;
        Intrinsics.checkNotNullParameter(poiTag, "poiTag");
        kotlin.Pair<String, Integer> value = ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDataCenter().LJZ().getValue();
        if (value != null && value.getSecond().intValue() == 0) {
            return Boolean.FALSE;
        }
        String strLJJJLIIL = ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).LJJJLIIL(iIntValue);
        if (Intrinsics.areEqual(((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).F, strLJJJLIIL)) {
            return Boolean.FALSE;
        }
        ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDataCenter().LJJJJZ(1, "pn_select_poi_common_tag").setValue(new JSONObject().put("data", poiTag));
        String strLIZ = C1911990zkI.LIZ(((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getModel());
        String str3 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDataCenter().LJJIJLIJ().setValue(new C1909850zgq(strLJJJLIIL, new ALambdaS118S1200000_37((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0, strLIZ, poiTag, 10)));
        ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDitoViewModel().z.put("city_tab_rank", Integer.valueOf(iIntValue));
        ConcurrentHashMap<String, Object> concurrentHashMap = ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDitoViewModel().z;
        String displayText = poiTag.getDisplayText();
        if (displayText == null) {
            displayText = "";
        }
        concurrentHashMap.put("city_tab_name", displayText);
        ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getDitoViewModel().z.put("city_tab_option_type", Integer.valueOf(poiTag.getOptionType()));
        com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView = (com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0;
        poiDetailTagDitoView.F = strLJJJLIIL;
        C1915920zqd<C1911190zj0> c1915920zqdLJJJJJ = poiDetailTagDitoView.getDataCenter().LJJJJJ();
        C1909060zfZ model = ((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0).getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        c1915920zqdLJJJJJ.setValue(new C1911190zj0(str, new ALambdaS868S0100000_37((com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0, 296)));
        com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView2 = (com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0;
        String str4 = poiDetailTagDitoView2.D;
        String displayText2 = poiTag.getDisplayText();
        if (displayText2 == null) {
            displayText2 = "";
        }
        PoiBundle poiBundle = poiDetailTagDitoView2.v;
        if (poiBundle != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("from_tab", str4);
            eventMapBuilderNewBuilder.appendParam("to_tab", displayText2);
            eventMapBuilderNewBuilder.appendParam("from_tab_index", poiDetailTagDitoView2.C + 1);
            eventMapBuilderNewBuilder.appendParam("to_tab_index", iIntValue + 1);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail = poiDetailTagDitoView2.w;
            if (poiDetail != null) {
                backendType = poiDetail.getBackendType();
            } else {
                backendType = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail2 = poiDetailTagDitoView2.w;
            if (poiDetail2 != null) {
                cityCode = poiDetail2.getCityCode();
            } else {
                cityCode = null;
            }
            if (C160M.LIZJ(cityCode)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.sessionId);
            eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle.from);
            String str5 = poiBundle.enterMethod;
            if (str5 == null && (str5 = poiBundle.clickMethod) == null) {
                str5 = "";
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_method", str5);
            eventMapBuilderNewBuilder.appendParam("tab_type", "feed_tab");
            C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(new ALambdaS136S0101000_37(poiDetailTagDitoView2, iIntValue, 4));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1015880cQxLIZIZ.LIZJ("switch_tab", mapBuilder);
        }
        com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView3 = (com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS974S0100000_37.l0;
        poiDetailTagDitoView3.C = iIntValue;
        String displayText3 = poiTag.getDisplayText();
        if (displayText3 != null) {
            str3 = displayText3;
        }
        poiDetailTagDitoView3.D = str3;
        return Boolean.TRUE;
    }
}
