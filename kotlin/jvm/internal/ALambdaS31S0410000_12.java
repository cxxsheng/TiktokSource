package kotlin.jvm.internal;

import X.C0L8H;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes5.dex */
public class ALambdaS31S0410000_12 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0410000_12 aLambdaS31S0410000_12, Object obj, Object obj2, Object obj3) {
        C0L8H videoInfo = (C0L8H) obj;
        CanvasNewStyleConfig canvasNewStyleConfig = (CanvasNewStyleConfig) obj3;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(canvasNewStyleConfig, "canvasNewStyleConfig");
        Function1 function1 = (Function1) aLambdaS31S0410000_12.l2;
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS31S0410000_12.l3;
        boolean z = aLambdaS31S0410000_12.z4;
        Aweme aweme = (Aweme) aLambdaS31S0410000_12.l0;
        function1.invoke(VideoComposerDslKt.videoComposer(new ALambdaS1S0520000_12(shareVideoToStoryModel, canvasNewStyleConfig, videoInfo, (BlackAreaDetectResultWrapper) obj2, Integer.valueOf(aweme.getShareLocalData().getDailyPhotosSharePos()), z, aweme instanceof MDAweme, 0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0410000_12 aLambdaS31S0410000_12, Object obj, Object obj2, Object obj3) {
        C0L8H videoInfo = (C0L8H) obj;
        CanvasNewStyleConfig canvasNewStyleConfig = (CanvasNewStyleConfig) obj3;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(canvasNewStyleConfig, "canvasNewStyleConfig");
        Function1 function1 = (Function1) aLambdaS31S0410000_12.l2;
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS31S0410000_12.l3;
        boolean z = aLambdaS31S0410000_12.z4;
        Aweme aweme = (Aweme) aLambdaS31S0410000_12.l0;
        function1.invoke(VideoComposerDslKt.videoComposer(new ALambdaS1S0520000_12(shareVideoToStoryModel, canvasNewStyleConfig, videoInfo, (BlackAreaDetectResultWrapper) obj2, Integer.valueOf(aweme.getShareLocalData().getDailyPhotosSharePos()), z, aweme instanceof MDAweme, 0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0410000_12 aLambdaS31S0410000_12, Object obj, Object obj2, Object obj3) {
        C0L8H videoInfo = (C0L8H) obj;
        CanvasNewStyleConfig canvasNewStyleConfig = (CanvasNewStyleConfig) obj3;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(canvasNewStyleConfig, "canvasNewStyleConfig");
        Function1 function1 = (Function1) aLambdaS31S0410000_12.l2;
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS31S0410000_12.l3;
        boolean z = aLambdaS31S0410000_12.z4;
        Aweme aweme = (Aweme) aLambdaS31S0410000_12.l0;
        function1.invoke(CreationDslKt.creation(new ALambdaS1S0520000_12(shareVideoToStoryModel, canvasNewStyleConfig, z, aweme instanceof MDAweme, videoInfo, (BlackAreaDetectResultWrapper) obj2, Integer.valueOf(aweme.getShareLocalData().getDailyPhotosSharePos()), 1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S0410000_12 aLambdaS31S0410000_12, Object obj, Object obj2, Object obj3) {
        C0L8H videoInfo = (C0L8H) obj;
        CanvasNewStyleConfig canvasNewStyleConfig = (CanvasNewStyleConfig) obj3;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(canvasNewStyleConfig, "canvasNewStyleConfig");
        Function1 function1 = (Function1) aLambdaS31S0410000_12.l2;
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS31S0410000_12.l3;
        boolean z = aLambdaS31S0410000_12.z4;
        Aweme aweme = (Aweme) aLambdaS31S0410000_12.l0;
        function1.invoke(CreationDslKt.creation(new ALambdaS1S0520000_12(shareVideoToStoryModel, canvasNewStyleConfig, z, aweme instanceof MDAweme, videoInfo, (BlackAreaDetectResultWrapper) obj2, Integer.valueOf(aweme.getShareLocalData().getDailyPhotosSharePos()), 1)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0410000_12(Function1 function1, Function1<? super VideoComposer, Unit> function12, Context context, ShareVideoToStoryModel shareVideoToStoryModel, boolean z, Aweme aweme) {
        super(3);
        this.$t = aweme;
        this.l2 = function1;
        this.l1 = function12;
        this.l3 = context;
        this.z4 = shareVideoToStoryModel;
        this.l0 = z;
    }
}
