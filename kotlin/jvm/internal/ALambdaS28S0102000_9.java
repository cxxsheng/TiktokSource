package kotlin.jvm.internal;

import X.C426070GgU;
import X.C426080GgV;
import X.C426110GgY;
import X.C711530Roq;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumMaxImageSize;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS28S0102000_9 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0102000_9 aLambdaS28S0102000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setOutState((AlbumSelectState) aLambdaS28S0102000_9.l0);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        album.setMinDuration(0L);
        album.setMaxDuration(Long.valueOf(aLambdaS28S0102000_9.i1 * 1000));
        album.setOriginModeChoice(Integer.valueOf(aLambdaS28S0102000_9.i2));
        album.setAlbumMaxImageSize(new AlbumMaxImageSize(184320L, null));
        album.setRequestCode(10013);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S0102000_9 aLambdaS28S0102000_9, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C426070GgU) aLambdaS28S0102000_9.l0).LIZJ = true;
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C426080GgV.LIZIZ());
        sb.append("_has_closed_draft_prompt_time");
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        it.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        C426070GgU c426070GgU = (C426070GgU) aLambdaS28S0102000_9.l0;
        c426070GgU.LIZIZ = null;
        Lazy lazy = DraftMobUtils.LIZ;
        DraftMobUtils.LIZIZ(aLambdaS28S0102000_9.i1, aLambdaS28S0102000_9.i2, c426070GgU.LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS28S0102000_9 aLambdaS28S0102000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("from_quality_value", aLambdaS28S0102000_9.i1);
        creativeMobEvent.appendParam("to_quality_value", aLambdaS28S0102000_9.i2);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS28S0102000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((CreationData) aLambdaS28S0102000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS28S0102000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS28S0102000_9.l0));
        creativeMobEvent.appendParam("is_multi_content", CreationReviewerExtKt.LJJLIIIJJIZ((CreationData) aLambdaS28S0102000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0102000_9 aLambdaS28S0102000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) aLambdaS28S0102000_9.l0);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS28S0102000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS28S0102000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS28S0102000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS28S0102000_9.l0));
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("original_pic_location", aLambdaS28S0102000_9.i1);
        creativeMobEvent.appendParam("new_pic_location", aLambdaS28S0102000_9.i2);
        int i2 = aLambdaS28S0102000_9.i1;
        int i3 = aLambdaS28S0102000_9.i2;
        if (i2 < i3) {
            str = "back";
        } else if (i2 > i3) {
            str = "front";
        } else {
            str = "none";
        }
        creativeMobEvent.appendParam("drag_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0102000_9 aLambdaS28S0102000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C711530Roq mediaCount = ((CreationData) aLambdaS28S0102000_9.l0).getEditorData().getMediaCount();
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS28S0102000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS28S0102000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((CreationData) aLambdaS28S0102000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS28S0102000_9.l0));
        creativeMobEvent.appendParam("is_multi_content", mediaCount.LIZIZ() ? 1 : 0);
        creativeMobEvent.appendParam("original_pic_location", aLambdaS28S0102000_9.i1);
        creativeMobEvent.appendParam("new_pic_location", aLambdaS28S0102000_9.i2);
        int i = aLambdaS28S0102000_9.i1;
        int i2 = aLambdaS28S0102000_9.i2;
        if (i < i2) {
            str = "back";
        } else if (i > i2) {
            str = "front";
        } else {
            str = "none";
        }
        creativeMobEvent.appendParam("drag_type", str);
        creativeMobEvent.appendParam("is_infini", 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0102000_9(C426070GgU c426070GgU, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = c426070GgU;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0102000_9(VideoPublishEditModel videoPublishEditModel, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = videoPublishEditModel;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0102000_9(AlbumSelectState albumSelectState, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = albumSelectState;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0102000_9(CreationData creationData, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = creationData;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0102000_9(int i, int i2, CreationData creationData, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = creationData;
    }
}
