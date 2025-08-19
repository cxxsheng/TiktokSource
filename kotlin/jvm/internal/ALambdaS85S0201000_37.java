package kotlin.jvm.internal;

import X.C1098190eZi;
import X.C1868950ycs;
import X.C1870960yg7;
import X.C1872220yi9;
import X.C1872460yiX;
import X.C1876220yob;
import android.graphics.Bitmap;
import android.graphics.drawable.NinePatchDrawable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.innerpush.tools.NinePatchChunk;
import com.ss.android.ugc.aweme.innerpush.tools.NinePatchDiv;
import com.ss.android.ugc.aweme.innerpush.tools.NinePatchDrawableCallback;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS85S0201000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S0201000_37 aLambdaS85S0201000_37, Object obj) {
        TempoUnit value = (TempoUnit) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        int i = C1872220yi9.LIZIZ[value.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((Ref.FloatRef) aLambdaS85S0201000_37.l1).element += (float) ((value.LIZ / 100) * aLambdaS85S0201000_37.i2 * ((Ref.DoubleRef) aLambdaS85S0201000_37.l0).element);
            }
        } else {
            ((Ref.FloatRef) aLambdaS85S0201000_37.l1).element += C1868950ycs.LIZJ(Double.valueOf(value.LIZ * ((Ref.DoubleRef) aLambdaS85S0201000_37.l0).element));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S0201000_37 aLambdaS85S0201000_37, Object obj) {
        com.bytedance.locallife.tempo2.widget.TempoUnit value = (com.bytedance.locallife.tempo2.widget.TempoUnit) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        int i = C1872460yiX.LIZ[value.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((Ref.FloatRef) aLambdaS85S0201000_37.l1).element += (float) ((value.LIZ / 100) * aLambdaS85S0201000_37.i2 * ((Ref.DoubleRef) aLambdaS85S0201000_37.l0).element);
            }
        } else {
            ((Ref.FloatRef) aLambdaS85S0201000_37.l1).element += C1870960yg7.LIZLLL(Double.valueOf(value.LIZ * ((Ref.DoubleRef) aLambdaS85S0201000_37.l0).element));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S0201000_37 aLambdaS85S0201000_37, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = aLambdaS85S0201000_37.i2;
            NinePatchChunk ninePatchChunkCreateEmptyChunk = NinePatchChunk.Companion.createEmptyChunk();
            ninePatchChunkCreateEmptyChunk.getXDivs().add(new NinePatchDiv(i, width - i));
            ninePatchChunkCreateEmptyChunk.getYDivs().add(new NinePatchDiv(0, height));
            ninePatchChunkCreateEmptyChunk.setColors(new int[]{1, 1});
            NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(AppContextManager.INSTANCE.getApplicationContext().getResources(), bitmap, ninePatchChunkCreateEmptyChunk.toBytes(), null, null);
            NinePatchDrawableCallback ninePatchDrawableCallback = (NinePatchDrawableCallback) aLambdaS85S0201000_37.l0;
            if (ninePatchDrawableCallback != null) {
                ninePatchDrawableCallback.onNewResult(ninePatchDrawable);
            }
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) aLambdaS85S0201000_37.l1;
            if (simpleDraweeView != null) {
                simpleDraweeView.setBackground(ninePatchDrawable);
            }
        } else {
            NinePatchDrawableCallback ninePatchDrawableCallback2 = (NinePatchDrawableCallback) aLambdaS85S0201000_37.l0;
            if (ninePatchDrawableCallback2 != null) {
                ninePatchDrawableCallback2.onFail("bitmap is null");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S0201000_37 aLambdaS85S0201000_37, Object obj) {
        String effect_id;
        LivePhotoComposer livePhoto = (LivePhotoComposer) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setVideoPath(((ClipComposer) aLambdaS85S0201000_37.l1).getFileUrl());
        livePhoto.setVideoWidth(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginWidth());
        livePhoto.setVideoHeight(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginHeight());
        livePhoto.setVideoDuration(((ClipComposer) aLambdaS85S0201000_37.l1).getDuration());
        livePhoto.setVideoRotation(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginRotation());
        livePhoto.setCoverPresentTimestampUS(0L);
        livePhoto.setPhotoPath(((ClipComposer) aLambdaS85S0201000_37.l0).getFileUrl());
        livePhoto.setPhotoWidth(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginWidth());
        livePhoto.setPhotoHeight(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginHeight());
        livePhoto.setPhotoRotation(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginRotation());
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        Effect effect = AlbumLivePhotoRepo.LIZJ;
        String unzipPath = null;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        livePhoto.setEffectId(effect_id);
        Effect effect2 = AlbumLivePhotoRepo.LIZJ;
        if (effect2 != null) {
            unzipPath = effect2.getUnzipPath();
        }
        livePhoto.setEffectPath(unzipPath);
        livePhoto.setMode(LivePhotoMode.LIVE.getModeValue());
        livePhoto.setVersion(aLambdaS85S0201000_37.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS85S0201000_37 aLambdaS85S0201000_37, Object obj) {
        String effect_id;
        LivePhotoComposer livePhoto = (LivePhotoComposer) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setVideoPath(((ClipComposer) aLambdaS85S0201000_37.l1).getFileUrl());
        livePhoto.setVideoWidth(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginWidth());
        livePhoto.setVideoHeight(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginHeight());
        livePhoto.setVideoDuration(((ClipComposer) aLambdaS85S0201000_37.l1).getDuration());
        livePhoto.setVideoRotation(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginRotation());
        livePhoto.setPhotoPath(((ClipComposer) aLambdaS85S0201000_37.l0).getFileUrl());
        livePhoto.setPhotoWidth(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginWidth());
        livePhoto.setPhotoHeight(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginHeight());
        livePhoto.setPhotoRotation(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginRotation());
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        Effect effect = AlbumLivePhotoRepo.LIZJ;
        String unzipPath = null;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        livePhoto.setEffectId(effect_id);
        Effect effect2 = AlbumLivePhotoRepo.LIZJ;
        if (effect2 != null) {
            unzipPath = effect2.getUnzipPath();
        }
        livePhoto.setEffectPath(unzipPath);
        livePhoto.setMode(LivePhotoMode.LIVE.getModeValue());
        livePhoto.setVersion(aLambdaS85S0201000_37.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS85S0201000_37 aLambdaS85S0201000_37, Object obj) {
        String effect_id;
        LivePhotoComposer livePhoto = (LivePhotoComposer) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setVideoPath(((ClipComposer) aLambdaS85S0201000_37.l1).getFileUrl());
        livePhoto.setVideoWidth(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginWidth());
        livePhoto.setVideoHeight(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginHeight());
        livePhoto.setVideoDuration(((ClipComposer) aLambdaS85S0201000_37.l1).getDuration());
        livePhoto.setVideoRotation(((ClipComposer) aLambdaS85S0201000_37.l1).getOriginRotation());
        livePhoto.setPhotoPath(((ClipComposer) aLambdaS85S0201000_37.l0).getFileUrl());
        livePhoto.setPhotoWidth(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginWidth());
        livePhoto.setPhotoHeight(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginHeight());
        livePhoto.setPhotoRotation(((ClipComposer) aLambdaS85S0201000_37.l0).getOriginRotation());
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        Effect effect = AlbumLivePhotoRepo.LIZJ;
        String unzipPath = null;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        livePhoto.setEffectId(effect_id);
        Effect effect2 = AlbumLivePhotoRepo.LIZJ;
        if (effect2 != null) {
            unzipPath = effect2.getUnzipPath();
        }
        livePhoto.setEffectPath(unzipPath);
        livePhoto.setMode(LivePhotoMode.LIVE.getModeValue());
        livePhoto.setVersion(aLambdaS85S0201000_37.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS85S0201000_37 aLambdaS85S0201000_37, Object obj) {
        Long lValueOf;
        String str;
        CKGenericTemplateModel genericTemplateModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C1876220yob c1876220yob = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "node_propApply_start_download_edit_effect", Long.valueOf(c1876220yob.LIZIZ - c1876220yob.LIZ), new ALambdaS868S0100000_37((C1876220yob) aLambdaS85S0201000_37.l1, 538));
        C1876220yob c1876220yob2 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "node_propApply_end_download_edit_effect", Long.valueOf(c1876220yob2.LIZJ - c1876220yob2.LIZ), new ALambdaS868S0100000_37((C1876220yob) aLambdaS85S0201000_37.l1, 539));
        C1876220yob c1876220yob3 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "node_propApply_end_remove_last_edit_effect", Long.valueOf(c1876220yob3.LIZLLL - c1876220yob3.LIZ), new ALambdaS868S0100000_37((C1876220yob) aLambdaS85S0201000_37.l1, 540));
        C1876220yob c1876220yob4 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "node_propApply_start_apply_edit_effect", Long.valueOf(c1876220yob4.LJ - c1876220yob4.LIZ), new ALambdaS868S0100000_37((C1876220yob) aLambdaS85S0201000_37.l1, 541));
        C1876220yob c1876220yob5 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "node_propApply_end_apply_edit_effect", Long.valueOf(c1876220yob5.LJFF - c1876220yob5.LIZ), new ALambdaS868S0100000_37((C1876220yob) aLambdaS85S0201000_37.l1, 542));
        C1876220yob c1876220yob6 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "node_propApply_total_duration", Long.valueOf(c1876220yob6.LJI - c1876220yob6.LIZ), new ALambdaS868S0100000_37((C1876220yob) aLambdaS85S0201000_37.l1, 543));
        creativeMobEvent.appendParam("hit_cache", ((C1876220yob) aLambdaS85S0201000_37.l1).LJIILJJIL);
        creativeMobEvent.appendParam("effect_id", EditSlideGenericPerfMonitor.LJFF((Effect) aLambdaS85S0201000_37.l0));
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate((Effect) aLambdaS85S0201000_37.l0);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            lValueOf = Long.valueOf(genericTemplateModel.getType());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("template_type", lValueOf);
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "last_effect_id", String.valueOf(((C1876220yob) aLambdaS85S0201000_37.l1).LJII), new ALambdaS868S0100000_37((C1876220yob) aLambdaS85S0201000_37.l1, 544));
        C1876220yob c1876220yob7 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "last_template_type", c1876220yob7.LJIIIIZZ, new ALambdaS868S0100000_37(c1876220yob7, 545));
        C1876220yob c1876220yob8 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "download_error_code", c1876220yob8.LJIIIZ, new ALambdaS868S0100000_37(c1876220yob8, 546));
        C1876220yob c1876220yob9 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "download_error_description", c1876220yob9.LJIIJ, new ALambdaS868S0100000_37(c1876220yob9, 535));
        C1876220yob c1876220yob10 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "apply_error_code", c1876220yob10.LJIIJJI, new ALambdaS868S0100000_37(c1876220yob10, 536));
        C1876220yob c1876220yob11 = (C1876220yob) aLambdaS85S0201000_37.l1;
        EditSlideGenericPerfMonitor.LIZ(creativeMobEvent, "apply_error_description", c1876220yob11.LJIIL, new ALambdaS868S0100000_37(c1876220yob11, 537));
        creativeMobEvent.appendParam("status", aLambdaS85S0201000_37.i2);
        if (GenericTemplateExtKt.isGenericTemplate((Effect) aLambdaS85S0201000_37.l0)) {
            str = "preset";
        } else {
            str = "nle";
        }
        creativeMobEvent.appendParam("apply_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((C1876220yob) aLambdaS85S0201000_37.l1).LJIILIIL);
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplate, tool_performance_edit_effect_apply: ");
        sb.append(creativeMobEvent.builder());
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0201000_37(C1876220yob c1876220yob, Effect effect, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1876220yob;
        this.l0 = effect;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0201000_37(ClipComposer clipComposer, ClipComposer clipComposer2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = clipComposer;
        this.l0 = clipComposer2;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0201000_37(Ref.FloatRef floatRef, Ref.DoubleRef doubleRef, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = floatRef;
        this.l0 = doubleRef;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0201000_37(int i, NinePatchDrawableCallback ninePatchDrawableCallback, SimpleDraweeView simpleDraweeView, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = ninePatchDrawableCallback;
        this.l1 = simpleDraweeView;
    }
}
