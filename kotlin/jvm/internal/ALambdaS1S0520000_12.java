package kotlin.jvm.internal;

import X.C0L8H;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.tools.external.forward.FowardUtilKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS1S0520000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0520000_12 aLambdaS1S0520000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(1, "share_video_to_story", "begin assemble composer");
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService();
        if (!TextUtils.isEmpty(((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getDynamicLayout())) {
            ((CanvasNewStyleConfig) aLambdaS1S0520000_12.l1).setLayoutVersion(LayoutVersion.DYNAMIC_LAYOUT);
            ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS1S0520000_12.l3;
            shareVideoToStoryModel.setCustomLayout(FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(GsonUtil.fromJson(shareVideoToStoryModel.getDynamicLayout(), Object.class))));
        }
        if (!TextUtils.isEmpty(((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getCustomLayout())) {
            ((CanvasNewStyleConfig) aLambdaS1S0520000_12.l1).setCustomLayout(((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getCustomLayout());
        }
        creation.setBizData(CreationDslKt.bizData(new ALambdaS3S0220000_12((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, aLambdaS1S0520000_12.z5, aLambdaS1S0520000_12.z6, (C0L8H) aLambdaS1S0520000_12.l4, 1)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS25S0500000_12((C0L8H) aLambdaS1S0520000_12.l4, (ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, (BlackAreaDetectResultWrapper) aLambdaS1S0520000_12.l0, (CanvasNewStyleConfig) aLambdaS1S0520000_12.l1, (Integer) aLambdaS1S0520000_12.l2, 15)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, 1009)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0520000_12 aLambdaS1S0520000_12, Object obj) {
        boolean zBooleanValue;
        String creationId;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        String creationId2 = null;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(1, "share_video_to_story", "begin assemble composer");
        Boolean asStory = ((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getAsStory();
        if (asStory != null) {
            zBooleanValue = asStory.booleanValue();
        } else {
            zBooleanValue = true;
        }
        videoComposer.setStory(zBooleanValue);
        if (!TextUtils.isEmpty(((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getDynamicLayout())) {
            ((CanvasNewStyleConfig) aLambdaS1S0520000_12.l1).setLayoutVersion(LayoutVersion.DYNAMIC_LAYOUT);
            ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS1S0520000_12.l3;
            shareVideoToStoryModel.setCustomLayout(FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(GsonUtil.fromJson(shareVideoToStoryModel.getDynamicLayout(), Object.class))));
        }
        if (!TextUtils.isEmpty(((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getCustomLayout())) {
            ((CanvasNewStyleConfig) aLambdaS1S0520000_12.l1).setCustomLayout(((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getCustomLayout());
        }
        videoComposer.canvas(new ALambdaS25S0500000_12((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, (BlackAreaDetectResultWrapper) aLambdaS1S0520000_12.l0, (CanvasNewStyleConfig) aLambdaS1S0520000_12.l1, (C0L8H) aLambdaS1S0520000_12.l4, (Integer) aLambdaS1S0520000_12.l2, 13));
        List<HashtagStickerConfig> hashTagStickerConfigs = ((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getHashTagStickerConfigs();
        if (hashTagStickerConfigs != null) {
            Iterator<T> it = hashTagStickerConfigs.iterator();
            while (it.hasNext()) {
                videoComposer.hashTagSticker(new ALambdaS896S0100000_12((HashtagStickerConfig) it.next(), 994));
            }
        }
        List<TextStickerConfig> textStickerConfigs = ((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getTextStickerConfigs();
        if (textStickerConfigs != null) {
            ShareVideoToStoryModel shareVideoToStoryModel2 = (ShareVideoToStoryModel) aLambdaS1S0520000_12.l3;
            for (TextStickerConfig textStickerConfig : textStickerConfigs) {
                if (textStickerConfig.getText().length() != 0) {
                    if (FowardUtilKt.LJI(textStickerConfig)) {
                        videoComposer.textSticker(new ALambdaS485S0200000_12(textStickerConfig, shareVideoToStoryModel2, 339));
                    } else {
                        videoComposer.textSticker(new ALambdaS485S0200000_12(textStickerConfig, shareVideoToStoryModel2, 340));
                    }
                }
            }
        }
        C0L8H c0l8h = (C0L8H) aLambdaS1S0520000_12.l4;
        if (c0l8h.LJIIIZ) {
            videoComposer.textSticker(new ALambdaS485S0200000_12(c0l8h, (ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, 341));
        }
        videoComposer.subtitle(new ALambdaS896S0100000_12((C0L8H) aLambdaS1S0520000_12.l4, 995));
        videoComposer.music(new ALambdaS896S0100000_12((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, 996));
        videoComposer.mob(new ALambdaS82S0110000_12((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, aLambdaS1S0520000_12.z5, 28));
        videoComposer.publishConfig(new ALambdaS896S0100000_12((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, 999));
        BizData bizdata = ((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getBizdata();
        if (bizdata != null) {
            creationId = bizdata.getCreationId();
        } else {
            creationId = null;
        }
        if (!TextUtils.isEmpty(creationId)) {
            BizData bizdata2 = ((ShareVideoToStoryModel) aLambdaS1S0520000_12.l3).getBizdata();
            if (bizdata2 != null) {
                creationId2 = bizdata2.getCreationId();
            }
            Intrinsics.checkNotNull(creationId2);
            videoComposer.setCreationId(creationId2);
        }
        videoComposer.bizData(new ALambdaS41S0210000_12(aLambdaS1S0520000_12.z6, (C0L8H) aLambdaS1S0520000_12.l4, (ShareVideoToStoryModel) aLambdaS1S0520000_12.l3, 17));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0520000_12(ShareVideoToStoryModel shareVideoToStoryModel, CanvasNewStyleConfig canvasNewStyleConfig, C0L8H c0l8h, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, Integer num, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l3 = shareVideoToStoryModel;
        this.l1 = canvasNewStyleConfig;
        this.l4 = c0l8h;
        this.l0 = blackAreaDetectResultWrapper;
        this.l2 = num;
        this.z5 = z;
        this.z6 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0520000_12(ShareVideoToStoryModel shareVideoToStoryModel, CanvasNewStyleConfig canvasNewStyleConfig, boolean z, boolean z2, C0L8H c0l8h, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l3 = shareVideoToStoryModel;
        this.l1 = canvasNewStyleConfig;
        this.z5 = z;
        this.z6 = z2;
        this.l4 = c0l8h;
        this.l0 = blackAreaDetectResultWrapper;
        this.l2 = num;
    }
}
