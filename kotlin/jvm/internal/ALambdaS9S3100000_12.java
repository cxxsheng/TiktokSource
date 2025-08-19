package kotlin.jvm.internal;

import X.C1344930kzg;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.external.ui.ConversationStickerConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS9S3100000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S3100000_12 aLambdaS9S3100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS9S3100000_12.s2);
        bizData.setEnterFrom(aLambdaS9S3100000_12.s0);
        bizData.setEnterMethod(aLambdaS9S3100000_12.s1);
        bizData.setConversationStickerConfig((ConversationStickerConfig) aLambdaS9S3100000_12.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S3100000_12 aLambdaS9S3100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.localLifeService().updateImageInDraft(aLambdaS9S3100000_12.s1, aLambdaS9S3100000_12.s2, aLambdaS9S3100000_12.s0, (Function1) aLambdaS9S3100000_12.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S3100000_12 aLambdaS9S3100000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.music(new ALambdaS63S1000000_12(aLambdaS9S3100000_12.s0, 35));
        camera.effect(new ALambdaS896S0100000_12((C1344930kzg) aLambdaS9S3100000_12.l3, 212));
        camera.stickerConfig(new ALambdaS34S2100000_12(aLambdaS9S3100000_12.s2, (C1344930kzg) aLambdaS9S3100000_12.l3, aLambdaS9S3100000_12.s1, 7));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S3100000_12(String str, String str2, String str3, ConversationStickerConfig conversationStickerConfig, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l3 = conversationStickerConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S3100000_12(String str, C1344930kzg c1344930kzg, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = c1344930kzg;
        this.s2 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S3100000_12(String str, String str2, String str3, String str4, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.l3 = str4;
    }
}
