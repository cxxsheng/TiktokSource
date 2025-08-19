package kotlin.jvm.internal;

import X.C1909120zff;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.ugc.UgcRateListToolTipsPlugin;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ugc.util.PoiUgcCommentMobHelper;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS35S0102000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0102000_37 aLambdaS35S0102000_37, Object obj) {
        PoiBundle poiBundle;
        int iMin;
        boolean z;
        PoiUgcFlowFeedView poiUgcFlowFeedView;
        C1909120zff model;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        C1909120zff model2;
        C1909120zff model3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        List<UrlModel> images;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        String content;
        View view = (View) obj;
        if (view == null) {
            return Boolean.FALSE;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        Object obj2 = ((UgcRateListToolTipsPlugin) aLambdaS35S0102000_37.l0).LJ().z.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue()) {
            iMin = Math.min(iArr[1], rect.top);
        } else {
            iMin = rect.top;
        }
        if (iMin > aLambdaS35S0102000_37.i2 && rect.bottom + DimensUtilKt.LIZ(51) < aLambdaS35S0102000_37.i1) {
            z = true;
        } else {
            z = false;
        }
        if ((view instanceof PoiUgcFlowFeedView) && (model = (poiUgcFlowFeedView = (PoiUgcFlowFeedView) view).getModel()) != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null && !poiUgcFeedItemLIZJ.getCanDelete() && ((((model2 = poiUgcFlowFeedView.getModel()) != null && (poiUgcFeedItemLIZJ4 = model2.LIZJ()) != null && (content = poiUgcFeedItemLIZJ4.getContent()) != null && content.length() > 0) || ((model3 = poiUgcFlowFeedView.getModel()) != null && (poiUgcFeedItemLIZJ2 = model3.LIZJ()) != null && (images = poiUgcFeedItemLIZJ2.getImages()) != null && (!images.isEmpty()))) && z)) {
            C1909120zff model4 = poiUgcFlowFeedView.getModel();
            if (model4 != null && (poiUgcFeedItemLIZJ3 = model4.LIZJ()) != null) {
                PoiUgcCommentMobHelper.LIZIZ = poiUgcFeedItemLIZJ3;
                PoiUgcCommentMobHelper.LIZJ = "rate";
            }
            ((UgcRateListToolTipsPlugin) aLambdaS35S0102000_37.l0).d = poiUgcFlowFeedView.LJLILLLLZI();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0102000_37 aLambdaS35S0102000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_status", 2);
        creativeMobEvent.appendParam("video_cnt", aLambdaS35S0102000_37.i2);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS35S0102000_37.i1);
        ((AlbumAutoFilmChosenResultImpl) aLambdaS35S0102000_37.l0).LJ(creativeMobEvent);
        AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMobLJIIIZ = ((AlbumAutoFilmChosenResultImpl) aLambdaS35S0102000_37.l0).LJIIIZ();
        AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = (AlbumAutoFilmChosenResultImpl) aLambdaS35S0102000_37.l0;
        long timestampTarotProcessStart = albumAutoFilmPerformanceMobLJIIIZ.getTimestampTarotProcessStart();
        long timestampTarotProcessEnd = albumAutoFilmPerformanceMobLJIIIZ.getTimestampTarotProcessEnd();
        albumAutoFilmChosenResultImpl.getClass();
        AlbumAutoFilmChosenResultImpl.LJFF(creativeMobEvent, "fill_assets_duration", timestampTarotProcessStart, timestampTarotProcessEnd, "fill_assets");
        AlbumAutoFilmChosenResultImpl.LJFF(creativeMobEvent, "extract_features_duration", albumAutoFilmPerformanceMobLJIIIZ.getTimestampStartFetchListFeatureStart(), albumAutoFilmPerformanceMobLJIIIZ.getTimestampStartFetchListFeatureEnd(), "extract_features");
        AlbumAutoFilmChosenResultImpl.LJFF(creativeMobEvent, "fetch_list_duration", albumAutoFilmPerformanceMobLJIIIZ.getTimestampStartFetchListStart(), albumAutoFilmPerformanceMobLJIIIZ.getTimestampStartFetchListEnd(), "fetch_list");
        AlbumAutoFilmChosenResultImpl.LJFF(creativeMobEvent, "download_resources_duration", albumAutoFilmPerformanceMobLJIIIZ.getTimestampDownloadFirstStart(), albumAutoFilmPerformanceMobLJIIIZ.getTimestampDownloadFirstEnd(), "download_resources");
        AlbumAutoFilmChosenResultImpl.LJFF(creativeMobEvent, "apply_template_duration", albumAutoFilmPerformanceMobLJIIIZ.getTimestampApplyTemplateStart(), albumAutoFilmPerformanceMobLJIIIZ.getTimestampApplyTemplateEnd(), "apply_template");
        creativeMobEvent.appendParam("cancel_duration", System.currentTimeMillis() - albumAutoFilmPerformanceMobLJIIIZ.getTimestampStart());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0102000_37(UgcRateListToolTipsPlugin ugcRateListToolTipsPlugin, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = ugcRateListToolTipsPlugin;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0102000_37(int i, int i2, AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.l0 = albumAutoFilmChosenResultImpl;
    }
}
