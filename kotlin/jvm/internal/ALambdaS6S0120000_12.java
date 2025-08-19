package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Images;
import com.ss.android.ugc.aweme.social.images.InputImageResource;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS6S0120000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0120000_12 aLambdaS6S0120000_12, Object obj) {
        Images images = (Images) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        Iterator it = ((List) aLambdaS6S0120000_12.l0).iterator();
        while (it.hasNext()) {
            images.image(new ALambdaS896S0100000_12((InputImageResource) it.next(), 868));
        }
        images.setEditingThumbnailOpen(Boolean.valueOf(aLambdaS6S0120000_12.z2));
        images.setDisableAddImages(Boolean.valueOf(aLambdaS6S0120000_12.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0120000_12 aLambdaS6S0120000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.camera(new ALambdaS105S0110000_38((InfiniIMShareModel) aLambdaS6S0120000_12.l0, aLambdaS6S0120000_12.z2, 30));
        featureConfig.album(new ALambdaS922S0100000_38((InfiniIMShareModel) aLambdaS6S0120000_12.l0, 928));
        featureConfig.editor(new ALambdaS82S0110000_12(aLambdaS6S0120000_12.z1, (InfiniIMShareModel) aLambdaS6S0120000_12.l0, 24));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0120000_12(InfiniIMShareModel infiniIMShareModel, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniIMShareModel;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0120000_12(List list, List<InputImageResource> list2, boolean z, boolean z2) {
        super(1);
        this.$t = z2 ? 1 : 0;
        this.l0 = list;
        this.z2 = list2;
        this.z1 = z;
    }
}
