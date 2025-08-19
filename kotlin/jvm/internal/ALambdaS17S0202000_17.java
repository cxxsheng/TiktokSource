package kotlin.jvm.internal;

import X.C0SFP;
import X.C2268221DjV;
import X.C23659098s;
import X.C727590SZe;
import X.C734120SkB;
import X.C734710Sl8;
import X.InterfaceC730080Sdf;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.ADVEditorInfiniPackEditorWrapper;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;
import com.ss.android.ugc.gamora.editor.image.task.ImagePreviewCoverTask;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS17S0202000_17 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0202000_17 aLambdaS17S0202000_17) {
        super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJIIIZ((NLETrackSlot) aLambdaS17S0202000_17.l0, aLambdaS17S0202000_17.i2, aLambdaS17S0202000_17.i3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0202000_17 aLambdaS17S0202000_17) {
        boolean z;
        VideoPublishEditModel videoPublishEditModel = ((SimpleImageEditRootScene) aLambdaS17S0202000_17.l1).s;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        ImageEditBean imageEditBean = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().get(0);
        SimpleImageEditRootScene simpleImageEditRootScene = (SimpleImageEditRootScene) aLambdaS17S0202000_17.l1;
        Context context = (Context) aLambdaS17S0202000_17.l0;
        int i = aLambdaS17S0202000_17.i3;
        int i2 = aLambdaS17S0202000_17.i2;
        ImageEditBean imageEditBean2 = imageEditBean;
        Iterator<ImageStickerItemModel> it = imageEditBean2.getStickerInfo().getStickers().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            ImageStickerItemModel next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImageStickerItemModel imageStickerItemModel = next;
            if (imageStickerItemModel.getType() == 2) {
                TextStickerViewV2 textStickerViewV2 = new TextStickerViewV2(context, new C0SFP(C734120SkB.LJI(imageStickerItemModel)), new C734710Sl8(new StickerContainer(context, null, 6, 0)));
                textStickerViewV2.LJIIL(imageStickerItemModel.getOffsetX(), imageStickerItemModel.getOffsetY());
                textStickerViewV2.LJIILJJIL(imageStickerItemModel.getScale());
                textStickerViewV2.LJIILIIL(imageStickerItemModel.getAngle());
                InterfaceC730080Sdf interfaceC730080SdfLJJIJL = C2268221DjV.LIZ().LJJIJL();
                VideoPublishEditModel videoPublishEditModel3 = simpleImageEditRootScene.s;
                if (videoPublishEditModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel3 = null;
                }
                String strLIZ = C727590SZe.LIZ(i3, interfaceC730080SdfLJJIJL.LIZIZ(videoPublishEditModel3.getEditContextModel().getCreationId(), DraftResourceType.STICKER));
                Bitmap bitmapLIZIZ = C727590SZe.LIZIZ(textStickerViewV2, i, i2, i, i2);
                if (imageEditBean2.getWidth() > bitmapLIZIZ.getWidth()) {
                    z = true;
                } else {
                    z = false;
                }
                Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), Integer.valueOf(bitmapLIZIZ.getWidth()));
                Integer numValueOf = Integer.valueOf(imageEditBean2.getWidth());
                if (objLIZ == null) {
                    objLIZ = numValueOf;
                }
                int iIntValue = ((Number) objLIZ).intValue();
                if (i2 > imageEditBean2.getHeight()) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZIZ, 0, (int) ((i2 - imageEditBean2.getHeight()) * 0.5f), iIntValue, imageEditBean2.getHeight());
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    C727590SZe.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strLIZ);
                } else {
                    C727590SZe.LIZJ(bitmapLIZIZ, strLIZ);
                }
                imageStickerItemModel.setFilePath(strLIZ);
            }
            i3 = i4;
        }
        VideoPublishEditModel videoPublishEditModel4 = simpleImageEditRootScene.s;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoPublishEditModel2 = videoPublishEditModel4;
        }
        new ImagePreviewCoverTask(videoPublishEditModel2, imageEditBean2, 0).run();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0202000_17(ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper, NLETrackSlot nLETrackSlot, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = aDVEditorInfiniPackEditorWrapper;
        this.l0 = nLETrackSlot;
        this.i2 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0202000_17(SimpleImageEditRootScene simpleImageEditRootScene, Context context, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = simpleImageEditRootScene;
        this.l0 = context;
        this.i3 = i;
        this.i2 = i2;
    }
}
