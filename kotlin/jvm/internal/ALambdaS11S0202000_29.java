package kotlin.jvm.internal;

import X.C1370950lfe;
import X.C693630R2o;
import X.C701120RVj;
import X.C733600SjL;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS11S0202000_29 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0202000_29 aLambdaS11S0202000_29, Object obj) {
        CloseableBitmap closeableBitmap;
        Bitmap underlyingBitmap;
        ImageInfo it = (ImageInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageInfo imageInfo = (ImageInfo) aLambdaS11S0202000_29.l1;
        if (!(imageInfo instanceof CloseableBitmap) || (closeableBitmap = (CloseableBitmap) imageInfo) == null || (underlyingBitmap = closeableBitmap.getUnderlyingBitmap()) == null) {
            return MomentUtilsInnerKt.LJIIL((Drawable) aLambdaS11S0202000_29.l0, aLambdaS11S0202000_29.i3, aLambdaS11S0202000_29.i2);
        }
        return underlyingBitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0202000_29 aLambdaS11S0202000_29, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, null, null, null, null, new C693630R2o((TextStickerEditText.FillMode) aLambdaS11S0202000_29.l0), new C693630R2o(Integer.valueOf(aLambdaS11S0202000_29.i2)), new C693630R2o(Integer.valueOf(aLambdaS11S0202000_29.i3)), new C693630R2o(Boolean.TRUE), new C693630R2o(Boolean.valueOf(!((C733600SjL) aLambdaS11S0202000_29.l1).L.LIZIZ.isTextSticker())), null, 3215);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S0202000_29 aLambdaS11S0202000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_Id", ((C701120RVj) aLambdaS11S0202000_29.l0).LIZ.getEffectId());
        creativeMobEvent.appendParam("downloading_cnt", aLambdaS11S0202000_29.i3);
        creativeMobEvent.appendParam("core_pool_size", aLambdaS11S0202000_29.i2);
        creativeMobEvent.appendParam("from", ((EditLogStickerDownloadObserver) aLambdaS11S0202000_29.l1).LIZ);
        creativeMobEvent.appendParam("concurrent_task_cnt", Runtime.getRuntime().availableProcessors());
        creativeMobEvent.appendParam("is_auto_download", Boolean.valueOf(((C701120RVj) aLambdaS11S0202000_29.l0).LIZIZ));
        ((EditLogStickerDownloadObserver) aLambdaS11S0202000_29.l1).LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0202000_29(ImageInfo imageInfo, Drawable drawable, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = imageInfo;
        this.l0 = drawable;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0202000_29(C701120RVj c701120RVj, int i, int i2, EditLogStickerDownloadObserver editLogStickerDownloadObserver, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = c701120RVj;
        this.i3 = i;
        this.i2 = i2;
        this.l1 = editLogStickerDownloadObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0202000_29(TextStickerEditText.FillMode fillMode, int i, int i2, C733600SjL c733600SjL, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = fillMode;
        this.i2 = i;
        this.i3 = i2;
        this.l1 = c733600SjL;
    }
}
