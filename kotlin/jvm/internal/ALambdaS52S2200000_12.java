package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class ALambdaS52S2200000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S2200000_12 aLambdaS52S2200000_12, Object obj, Object obj2) {
        String backgroundPath = (String) obj;
        String creationId = (String) obj2;
        Intrinsics.checkNotNullParameter(backgroundPath, "backgroundPath");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Function1 function1 = (Function1) aLambdaS52S2200000_12.l3;
        String enterFrom = aLambdaS52S2200000_12.s0;
        String shootWay = aLambdaS52S2200000_12.s1;
        LiveNoticeStruct inputLiveNoticeStruct = (LiveNoticeStruct) aLambdaS52S2200000_12.l2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(inputLiveNoticeStruct, "inputLiveNoticeStruct");
        function1.invoke(VideoComposerDslKt.videoComposer(new ALambdaS2S4000000_12(creationId, backgroundPath, enterFrom, shootWay, 1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S2200000_12 aLambdaS52S2200000_12, Object obj, Object obj2) {
        String backgroundPath = (String) obj;
        String creationId = (String) obj2;
        Intrinsics.checkNotNullParameter(backgroundPath, "backgroundPath");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Function1 function1 = (Function1) aLambdaS52S2200000_12.l3;
        String enterFrom = aLambdaS52S2200000_12.s0;
        String shootWay = aLambdaS52S2200000_12.s1;
        LiveNoticeStruct inputLiveNoticeStruct = (LiveNoticeStruct) aLambdaS52S2200000_12.l2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(inputLiveNoticeStruct, "inputLiveNoticeStruct");
        function1.invoke(CreationDslKt.creation(new ALambdaS2S4000000_12(backgroundPath, creationId, enterFrom, shootWay, 2)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS52S2200000_12(Function1 function1, Function1<? super VideoComposer, Unit> function12, String str, String str2, LiveNoticeStruct liveNoticeStruct) {
        super(2);
        this.$t = liveNoticeStruct;
        this.l3 = function1;
        this.s0 = function12;
        this.s1 = str;
        this.l2 = str2;
    }
}
