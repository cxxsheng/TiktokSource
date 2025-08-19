package kotlin.jvm.internal;

import X.C1279310jHq;
import X.C1879630yu6;
import X.C1880220yv3;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.LivePhotoSeparate;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* loaded from: classes32.dex */
public class ALambdaS27S2300000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S2300000_37 aLambdaS27S2300000_37) {
        HashMap map = new HashMap();
        Map map2 = (Map) aLambdaS27S2300000_37.l4;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put("tag_show_scene", aLambdaS27S2300000_37.s1);
        map.put("tag_show_page_position", aLambdaS27S2300000_37.s0);
        SlcECTagElementViewManager.c5.getClass();
        SlcECTagElementViewManager.Companion.LIZ(map);
        map.put("tag_info_list", new JSONArray((Collection) aLambdaS27S2300000_37.l3).toString());
        map.put("render_tag_info_list", new JSONArray((Collection) aLambdaS27S2300000_37.l2).toString());
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S2300000_37 aLambdaS27S2300000_37) {
        String fileLocalUriPath;
        String strJoinToString$default;
        String fileLocalUriPath2;
        MediaModel videoModel;
        int[] displayResolution;
        String strJoinToString$default2;
        MediaModel videoModel2;
        MediaModel imageModel;
        int[] displayResolution2;
        MediaModel imageModel2;
        String str = ((C1880220yv3) aLambdaS27S2300000_37.l3).LIZ;
        String string = ((C1879630yu6) aLambdaS27S2300000_37.l2).LIZ.toString();
        RenderChangeFrom renderChangeFrom = new RenderChangeFrom(RenderBuz.LIVE_PHOTO, RenderOp.SEPARATE);
        LivePhotoExportModel livePhotoExportModel = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        if (livePhotoExportModel == null || (imageModel2 = livePhotoExportModel.getImageModel()) == null || (fileLocalUriPath = imageModel2.getFileLocalUriPath()) == null) {
            fileLocalUriPath = aLambdaS27S2300000_37.s0;
        }
        LivePhotoExportModel livePhotoExportModel2 = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        String str2 = "";
        if (livePhotoExportModel2 == null || (imageModel = livePhotoExportModel2.getImageModel()) == null || (displayResolution2 = imageModel.getDisplayResolution()) == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(displayResolution2, (CharSequence) "x", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        LivePhotoExportModel livePhotoExportModel3 = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        if (livePhotoExportModel3 == null || (videoModel2 = livePhotoExportModel3.getVideoModel()) == null || (fileLocalUriPath2 = videoModel2.getFileLocalUriPath()) == null) {
            fileLocalUriPath2 = aLambdaS27S2300000_37.s1;
        }
        LivePhotoExportModel livePhotoExportModel4 = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        if (livePhotoExportModel4 != null && (videoModel = livePhotoExportModel4.getVideoModel()) != null && (displayResolution = videoModel.getDisplayResolution()) != null && (strJoinToString$default2 = ArraysKt___ArraysKt.joinToString$default(displayResolution, (CharSequence) "x", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) != null) {
            str2 = strJoinToString$default2;
        }
        VideoQualityChangelogReport.LIZIZ(str, string, renderChangeFrom, C1279310jHq.LIZ(new LivePhotoSeparate(fileLocalUriPath, strJoinToString$default, fileLocalUriPath2, str2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S2300000_37 aLambdaS27S2300000_37) {
        String fileLocalUriPath;
        String strJoinToString$default;
        String fileLocalUriPath2;
        MediaModel videoModel;
        int[] displayResolution;
        String strJoinToString$default2;
        MediaModel videoModel2;
        MediaModel imageModel;
        int[] displayResolution2;
        MediaModel imageModel2;
        String str = ((C1880220yv3) aLambdaS27S2300000_37.l3).LIZ;
        String string = ((C1879630yu6) aLambdaS27S2300000_37.l2).LIZ.toString();
        RenderChangeFrom renderChangeFrom = new RenderChangeFrom(RenderBuz.LIVE_PHOTO, RenderOp.SEPARATE);
        LivePhotoExportModel livePhotoExportModel = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        if (livePhotoExportModel == null || (imageModel2 = livePhotoExportModel.getImageModel()) == null || (fileLocalUriPath = imageModel2.getFileLocalUriPath()) == null) {
            fileLocalUriPath = aLambdaS27S2300000_37.s0;
        }
        LivePhotoExportModel livePhotoExportModel2 = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        String str2 = "";
        if (livePhotoExportModel2 == null || (imageModel = livePhotoExportModel2.getImageModel()) == null || (displayResolution2 = imageModel.getDisplayResolution()) == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(displayResolution2, (CharSequence) "x", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        LivePhotoExportModel livePhotoExportModel3 = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        if (livePhotoExportModel3 == null || (videoModel2 = livePhotoExportModel3.getVideoModel()) == null || (fileLocalUriPath2 = videoModel2.getFileLocalUriPath()) == null) {
            fileLocalUriPath2 = aLambdaS27S2300000_37.s1;
        }
        LivePhotoExportModel livePhotoExportModel4 = (LivePhotoExportModel) aLambdaS27S2300000_37.l4;
        if (livePhotoExportModel4 != null && (videoModel = livePhotoExportModel4.getVideoModel()) != null && (displayResolution = videoModel.getDisplayResolution()) != null && (strJoinToString$default2 = ArraysKt___ArraysKt.joinToString$default(displayResolution, (CharSequence) "x", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) != null) {
            str2 = strJoinToString$default2;
        }
        VideoQualityChangelogReport.LIZIZ(str, string, renderChangeFrom, C1279310jHq.LIZ(new LivePhotoSeparate(fileLocalUriPath, strJoinToString$default, fileLocalUriPath2, str2)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S2300000_37(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, LivePhotoExportModel livePhotoExportModel, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = c1880220yv3;
        this.l2 = c1879630yu6;
        this.l4 = livePhotoExportModel;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S2300000_37(Map map, String str, String str2, List list, List list2, int i) {
        super(0);
        this.$t = i;
        this.l4 = map;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = list;
        this.l2 = list2;
    }
}
