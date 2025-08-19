package kotlin.jvm.internal;

import X.C0R2S;
import X.C0R9W;
import X.C0RJG;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C701690RXo;
import android.graphics.Bitmap;
import com.bytedance.creativex.camerakit.camera.session.impls.BaseCameraCaptureSession;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.performance.ImageThumbnailMob;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeMobHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VEShotScreenSettings;
import com.ss.android.vesdk.VESize;
import io.reactivex.ObservableEmitter;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS7S0202000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0202000_16 aLambdaS7S0202000_16, Object obj) {
        VEShotScreenSettings.Builder builder = (VEShotScreenSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setTargetResolution(new VESize(aLambdaS7S0202000_16.i3, aLambdaS7S0202000_16.i2));
        builder.setNeedEffect(true);
        final BaseCameraCaptureSession baseCameraCaptureSession = (BaseCameraCaptureSession) aLambdaS7S0202000_16.l1;
        final ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS7S0202000_16.l0;
        builder.setBitmapCallback(new VERecorder.IBitmapShotScreenCallback() { // from class: X.0ReE
            @Override // com.ss.android.vesdk.VERecorder.IBitmapShotScreenCallback
            public final void LIZ(int i, Bitmap bitmap) {
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(baseCameraCaptureSession.LJIILLIIL);
                sb.append(" => shotScreenAndBlur, shotScreen setBitmapCallback [ret] | [");
                sb.append(i);
                sb.append(']');
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                if (bitmap != null) {
                    observableEmitter.onNext(bitmap);
                }
                observableEmitter.onComplete();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0202000_16 aLambdaS7S0202000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "album_first_frame_end", null, 2, null);
        ImageThumbnailMob imageThumbnailMob = (ImageThumbnailMob) aLambdaS7S0202000_16.l1;
        AvAlbumModel avAlbumModel = (AvAlbumModel) aLambdaS7S0202000_16.l0;
        imageThumbnailMob.getClass();
        ImageThumbnailMob.LIZ(path, avAlbumModel);
        path.param("local_media_type", aLambdaS7S0202000_16.i2);
        ((ImageThumbnailMob) aLambdaS7S0202000_16.l1).getClass();
        boolean z = false;
        if (ImageThumbnailMob.LJFF) {
            ImageThumbnailMob.LJFF = false;
            z = true;
        }
        path.param("cold_start", z);
        path.param("position", aLambdaS7S0202000_16.i3);
        path.param("end_type", "album_image_load_all");
        path.pathEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0202000_16 aLambdaS7S0202000_16, Object obj) {
        String effect_id;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ThemeMobHelper.LIZIZ((ShortVideoContext) aLambdaS7S0202000_16.l0);
        eventMapBuilderLIZIZ.appendParam("concept_name", ((C0R2S) aLambdaS7S0202000_16.l1).LJII);
        Effect effect = ((C0R2S) aLambdaS7S0202000_16.l1).LIZIZ;
        if (effect == null || (effect_id = effect.getEffect_id()) == null) {
            effect_id = "";
        }
        eventMapBuilderLIZIZ.appendParam("prop_id", effect_id);
        C0R2S c0r2s = (C0R2S) aLambdaS7S0202000_16.l1;
        Intrinsics.checkNotNullParameter(c0r2s, "<this>");
        eventMapBuilderLIZIZ.appendParam("demo_group_id", c0r2s.LJIIIIZZ);
        int i = aLambdaS7S0202000_16.i2;
        int i2 = aLambdaS7S0202000_16.i3;
        eventMapBuilderLIZIZ.appendParam("concept_order", i);
        eventMapBuilderLIZIZ.appendParam("prop_order", i2);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S0202000_16 aLambdaS7S0202000_16, Object obj) {
        AVMusic aVMusic;
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
        if (aVMusic2 == null || (aVMusic = aVMusic2.m967clone()) == null) {
            aVMusic = new AVMusic();
        }
        audio.setAutoLoadMusicId("");
        DuetContext duetContext = ((ShortVideoContext) aLambdaS7S0202000_16.l1).b.s;
        int i = aLambdaS7S0202000_16.i3;
        CanvasSegment canvasSegment = (CanvasSegment) aLambdaS7S0202000_16.l0;
        int i2 = aLambdaS7S0202000_16.i2;
        if (C0R9W.LIZ(duetContext)) {
            aVMusic.path = duetContext.d;
            if (i == 5 && aVMusic.duration > 30000) {
                aVMusic.duration = 30000;
            }
        } else {
            aVMusic.path = canvasSegment.getSourcePath();
            aVMusic.duration = i2;
        }
        audio.setPreparedMusic(aVMusic);
        audio.setSelectedFrom("other");
        audio.setPresetMusicSource(0);
        audio.setEnableLoop(C0R9W.LIZ(((ShortVideoContext) aLambdaS7S0202000_16.l1).b.s));
        audio.setVoiceVolume(0.0d);
        audio.setMusicVolume(1.0d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0202000_16 aLambdaS7S0202000_16, Object obj) {
        String albumMaterialSource;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0202000_16.l1).c.F;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String shootWay = ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0202000_16.l1).c.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("content_source", "upload");
        creativeMobEvent.appendParam("pic_cnt", aLambdaS7S0202000_16.i2);
        creativeMobEvent.appendParam("video_cnt", aLambdaS7S0202000_16.i3);
        int i = 1;
        if (aLambdaS7S0202000_16.i3 + aLambdaS7S0202000_16.i2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("ai_upload_entrance", ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0202000_16.l1).d.getName());
        creativeMobEvent.appendParam("mv_source", ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0202000_16.l1).d.getName());
        EditReportModel editReportModel = ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0202000_16.l1).c.getEditReportModel();
        if (editReportModel == null || (albumMaterialSource = editReportModel.getAlbumMaterialSource()) == null) {
            albumMaterialSource = "";
        }
        creativeMobEvent.appendParam("material_source", albumMaterialSource);
        String str3 = C1289670jYY.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("ai_upload_from_template_id", str3);
        String strLIZIZ = C1289670jYY.LIZIZ();
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        creativeMobEvent.appendParam("ai_upload_from_group_id", str2);
        creativeMobEvent.appendParam("ai_upload_last_group_id", C0RJG.LIZ);
        Map<String, Object> mapLIZIZ = C2268221DjV.LIZ().LJJLIIIIJ().LIZIZ((List) aLambdaS7S0202000_16.l0);
        if (mapLIZIZ != null) {
            for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0202000_16(ShortVideoContext shortVideoContext, C0R2S c0r2s, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = shortVideoContext;
        this.l1 = c0r2s;
        this.i2 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0202000_16(AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl, AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl2, int i, int i2, List<? extends MediaModel> list) {
        super(1);
        this.$t = list;
        this.l1 = albumAutoFilmChosenResultImpl;
        this.i2 = albumAutoFilmChosenResultImpl2;
        this.i3 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0202000_16(ShortVideoContext shortVideoContext, int i, CanvasSegment canvasSegment, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = shortVideoContext;
        this.i3 = i;
        this.l0 = canvasSegment;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0202000_16(ImageThumbnailMob imageThumbnailMob, AvAlbumModel avAlbumModel, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = imageThumbnailMob;
        this.l0 = avAlbumModel;
        this.i2 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0202000_16(int i, int i2, int i3, BaseCameraCaptureSession<KEY> baseCameraCaptureSession, ObservableEmitter<Bitmap> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.i3 = i;
        this.i2 = i2;
        this.l1 = i3;
        this.l0 = baseCameraCaptureSession;
    }
}
