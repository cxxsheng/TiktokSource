package kotlin.jvm.internal;

import X.AbstractC1869420ydd;
import X.C120I;
import X.C1869390yda;
import X.C1869440ydf;
import X.C1881640yxL;
import X.C1884660z2D;
import X.C1884710z2I;
import X.C1EWE;
import X.C752070TVi;
import X.InterfaceC1869510ydm;
import X.InterfaceC1869520ydn;
import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.upload.ChapterUploadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniMusicBeatLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPhotosMusicBeatStrategy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS613S0200000_37 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS613S0200000_37(ChapterUploadComponent chapterUploadComponent, ChapterReeditData chapterReeditData, int i) {
        super(2);
        this.$t = i;
        this.l1 = chapterUploadComponent;
        this.l0 = chapterReeditData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS613S0200000_37(PoiUgcFeedHead poiUgcFeedHead, PoiUgcCommentHeaderView poiUgcCommentHeaderView, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiUgcFeedHead;
        this.l1 = poiUgcCommentHeaderView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS613S0200000_37(TempoView tempoView, C1869440ydf c1869440ydf, int i) {
        super(2);
        this.$t = i;
        this.l1 = tempoView;
        this.l0 = c1869440ydf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        final List realUrls = (List) obj;
        final ControllerListener controllerListener = (ControllerListener) obj2;
        Intrinsics.checkNotNullParameter(realUrls, "realUrls");
        C1884710z2I c1884710z2I = C1884710z2I.LIZ;
        final C1884660z2D c1884660z2D = (C1884660z2D) aLambdaS613S0200000_37.l1;
        final Function2 function2 = (Function2) aLambdaS613S0200000_37.l0;
        Runnable runnable = new Runnable() { // from class: X.0z2E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1884660z2D c1884660z2D2 = c1884660z2D;
                c1884660z2D2.getClass();
                SlcDebug.assertMainThread();
                if (!c1884660z2D2.LIZ) {
                    C1884710z2I c1884710z2I2 = C1884710z2I.LIZ;
                    final Function2<List<String>, ControllerListener<? super ImageInfo>, Unit> function22 = function2;
                    final List<String> list = realUrls;
                    final ControllerListener<? super ImageInfo> controllerListener2 = controllerListener;
                    Runnable runnable2 = new Runnable() { // from class: X.08e0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function22.invoke(list, controllerListener2);
                        }
                    };
                    c1884710z2I2.getClass();
                    C1884750z2M.LJ(runnable2);
                }
            }
        };
        c1884710z2I.getClass();
        UiThreadImmediateExecutorService.getInstance().execute(runnable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("用户画像数据获取失败,code=");
        sb.append(iIntValue);
        sb.append(",msg=");
        sb.append((String) obj2);
        GameCPLogger.LIZJ("push_calculate_trigger_predict", StringBuilderCache.release(sb));
        HostProxy.getHostService().getAiService().LJL((JSONObject) aLambdaS613S0200000_37.l1, (C120I) aLambdaS613S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("用户画像数据获取失败,code=");
        sb.append(iIntValue);
        sb.append(",msg=");
        sb.append((String) obj2);
        C1EWE.LIZIZ(4, "AiDownloadPreviewPredictor", StringBuilderCache.release(sb));
        HostProxy.getHostService().getAiService().LJL((JSONObject) aLambdaS613S0200000_37.l1, (C120I) aLambdaS613S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        if (th == null) {
            ((TempoView) aLambdaS613S0200000_37.l1).s = (C1869440ydf) aLambdaS613S0200000_37.l0;
        }
        InterfaceC1869520ydn interfaceC1869520ydn = ((C1869440ydf) aLambdaS613S0200000_37.l0).LJ;
        if (interfaceC1869520ydn != null) {
            interfaceC1869520ydn.LIZ(th);
        }
        ((TempoView) aLambdaS613S0200000_37.l1).getClass();
        ((TempoView) aLambdaS613S0200000_37.l1).LJIILLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        InterfaceC1869510ydm loadTask = (InterfaceC1869510ydm) obj;
        Intrinsics.checkNotNullParameter(loadTask, "loadTask");
        C1869390yda.LIZ("TempoEngineLog", new ALambdaS868S0100000_37((AbstractC1869420ydd) aLambdaS613S0200000_37.l0, 232));
        ((TempoEngine) aLambdaS613S0200000_37.l1).LJIIJ.remove(loadTask);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        if (((InfiniPhotosMusicBeatStrategy) aLambdaS613S0200000_37.l0).LIZIZ.isPlaying()) {
            ((InfiniMusicBeatLogicComponent) aLambdaS613S0200000_37.l1).f13423t.LJI(TuplesKt.to(Integer.valueOf(iIntValue), Float.valueOf(fFloatValue)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        if (((C1881640yxL) aLambdaS613S0200000_37.l0).LIZIZ.isPlaying()) {
            ((InfiniMusicBeatLogicComponent) aLambdaS613S0200000_37.l1).f13423t.LJI(TuplesKt.to(Integer.valueOf(iIntValue), Float.valueOf(fFloatValue)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS613S0200000_37(JSONObject jSONObject, C120I c120i, int i) {
        super(2);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = c120i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS613S0200000_37(InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy, InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniPhotosMusicBeatStrategy;
        this.l1 = infiniMusicBeatLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        PoiUgcTag poiUgcTag;
        Integer numValueOf;
        Integer numValueOf2;
        List<PoiUgcTag> tags;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        PoiUgcFeedHead poiUgcFeedHead = (PoiUgcFeedHead) aLambdaS613S0200000_37.l0;
        Integer numValueOf3 = null;
        if (poiUgcFeedHead != null && (tags = poiUgcFeedHead.getTags()) != null) {
            poiUgcTag = (PoiUgcTag) CollectionsKt___CollectionsKt.getOrNull(tags, iIntValue);
        } else {
            poiUgcTag = null;
        }
        PoiBundle poiBundle = ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).z;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue()) {
            PoiUgcCommentHeaderView poiUgcCommentHeaderView = (PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1;
            if (poiUgcTag != null) {
                numValueOf = Integer.valueOf(poiUgcTag.getOptionType());
                numValueOf2 = Integer.valueOf(poiUgcTag.getSortBy());
                numValueOf3 = Integer.valueOf(poiUgcTag.getFilterBy());
            } else {
                numValueOf = null;
                numValueOf2 = null;
            }
            PoiUgcCommentHeaderView.LJJJLIIL(poiUgcCommentHeaderView, numValueOf, numValueOf2, numValueOf3, null, "click_tag_bar", 8);
            ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).LJJJLL("click_poi_comment_module", "click_tag_bar");
        } else {
            ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).getDitoViewModel().z.put("selected_impression", Boolean.FALSE);
            ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).LJJJZ(zBooleanValue, poiUgcTag, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) throws JSONException {
        PoiUgcImpression poiUgcImpression;
        List<PoiUgcImpression> impressions;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        PoiUgcFeedHead poiUgcFeedHead = (PoiUgcFeedHead) aLambdaS613S0200000_37.l0;
        Long lValueOf = null;
        if (poiUgcFeedHead != null && (impressions = poiUgcFeedHead.getImpressions()) != null) {
            poiUgcImpression = (PoiUgcImpression) CollectionsKt___CollectionsKt.getOrNull(impressions, iIntValue);
        } else {
            poiUgcImpression = null;
        }
        PoiBundle poiBundle = ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).z;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue()) {
            PoiUgcCommentHeaderView poiUgcCommentHeaderView = (PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1;
            Integer numValueOf = Integer.valueOf(PoiUgcSearchOptionType.IMPRESSION.getValue());
            if (poiUgcImpression != null) {
                lValueOf = Long.valueOf(poiUgcImpression.getId());
            }
            PoiUgcCommentHeaderView.LJJJLIIL(poiUgcCommentHeaderView, numValueOf, null, null, lValueOf, "click_tag_bar", 6);
            ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).LJJJLL("click_poi_comment_module", "click_tag_bar");
        } else {
            ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).getDitoViewModel().z.put("selected_impression", Boolean.TRUE);
            MutableLiveData mutableLiveDataLJJJJZ = ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).getDataCenter().LJJJJZ(1, "reset_float_ugc_tag_state");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", "impressionClick");
            mutableLiveDataLJJJJZ.setValue(jSONObject);
            ((PoiUgcCommentHeaderView) aLambdaS613S0200000_37.l1).LJJJZ(zBooleanValue, null, poiUgcImpression);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS613S0200000_37 aLambdaS613S0200000_37, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        ViewGroup viewGroup = ((ChapterUploadComponent) aLambdaS613S0200000_37.l1).g;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        boolean booleanValue = true;
        if (zBooleanValue) {
            ((ChapterUploadComponent) aLambdaS613S0200000_37.l1).t0().LIZLLL.LIZIZ(R.string.__res_0x7f1111c9);
            ChapterUploadComponent chapterUploadComponent = (ChapterUploadComponent) aLambdaS613S0200000_37.l1;
            ChapterReeditData chapterReeditData = (ChapterReeditData) aLambdaS613S0200000_37.l0;
            chapterUploadComponent.getClass();
            Intent intent = new Intent();
            Intrinsics.checkNotNull(chapterReeditData, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("reedit_data", chapterReeditData);
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Activity activity = (Activity) chapterUploadComponent.b.getValue(chapterUploadComponent, ChapterUploadComponent.h[0]);
                largeTransaction.getClass();
                LargeTransaction.LJII(activity, -1, intent);
            } else {
                ((Activity) chapterUploadComponent.b.getValue(chapterUploadComponent, ChapterUploadComponent.h[0])).setResult(-1, intent);
            }
            C752070TVi.LIZIZ((Activity) chapterUploadComponent.b.getValue(chapterUploadComponent, ChapterUploadComponent.h[0]), true);
        } else {
            ChapterUploadComponent chapterUploadComponent2 = (ChapterUploadComponent) aLambdaS613S0200000_37.l1;
            String aid = ((ChapterReeditData) aLambdaS613S0200000_37.l0).getAid();
            chapterUploadComponent2.getClass();
            SettingsManager settingsManager = SettingsManager.getInstance();
            if (settingsManager != null) {
                booleanValue = settingsManager.getBooleanValue("chapter_custom_error_toast", true);
            }
            if (booleanValue && iIntValue == 2) {
                ChapterService.Companion companion = ChapterService.Companion;
                if (companion.get().LJIILL(aid) >= 2) {
                    chapterUploadComponent2.t0().LIZLLL.LIZIZ(R.string.__res_0x7f1111f0);
                } else {
                    chapterUploadComponent2.t0().LIZLLL.LIZIZ(R.string.__res_0x7f1111e9);
                }
                companion.get().LJIIIIZZ(aid);
            } else if (iIntValue == 11) {
                chapterUploadComponent2.t0().LIZLLL.LIZIZ(R.string.__res_0x7f11116d);
            } else {
                chapterUploadComponent2.t0().LIZLLL.LIZIZ(R.string.__res_0x7f1111e9);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS613S0200000_37(C1884660z2D c1884660z2D, C1884660z2D c1884660z2D2, Function2<? super List<String>, ? super ControllerListener<? super ImageInfo>, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = c1884660z2D;
        this.l0 = c1884660z2D2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS613S0200000_37(TempoEngine tempoEngine, AbstractC1869420ydd abstractC1869420ydd, int i) {
        super(2);
        this.$t = i;
        this.l1 = tempoEngine;
        this.l0 = abstractC1869420ydd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS613S0200000_37(C1881640yxL c1881640yxL, InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1881640yxL;
        this.l1 = infiniMusicBeatLogicComponent;
    }
}
