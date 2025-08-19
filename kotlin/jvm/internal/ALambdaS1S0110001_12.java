package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS1S0110001_12 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0110001_12 aLambdaS1S0110001_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        if (aLambdaS1S0110001_12.z1) {
            instance.resource(new ALambdaS896S0100000_12((VideoPublishInfo) aLambdaS1S0110001_12.l0, 564));
        }
        instance.stickers(new ALambdaS18S0100001_12((VideoPublishInfo) aLambdaS1S0110001_12.l0, aLambdaS1S0110001_12.f2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0110001_12 aLambdaS1S0110001_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS1S0110001_12(aLambdaS1S0110001_12.z1, (VideoPublishInfo) aLambdaS1S0110001_12.l0, aLambdaS1S0110001_12.f2, 0));
        infiniEditor.music(new ALambdaS896S0100000_12((VideoPublishInfo) aLambdaS1S0110001_12.l0, 569));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0110001_12(boolean z, VideoPublishInfo videoPublishInfo, float f, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = videoPublishInfo;
        this.f2 = f;
    }
}
