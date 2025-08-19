package kotlin.jvm.internal;

import X.AbstractC933230aHe;
import X.C950530ajY;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS32S0010000_22 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0010000_22(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS32S0010000_22 aLambdaS32S0010000_22, Object obj) {
        return Boolean.valueOf(aLambdaS32S0010000_22.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS32S0010000_22 aLambdaS32S0010000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJFF(aLambdaS32S0010000_22.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS32S0010000_22 aLambdaS32S0010000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJI(aLambdaS32S0010000_22.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS32S0010000_22 aLambdaS32S0010000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIILLIIL(aLambdaS32S0010000_22.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0010000_22 aLambdaS32S0010000_22, Object obj) {
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) obj;
        if (hTSLiveLiveDynamicDetailsForAnchorData != null && (hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) C950530ajY.LIZJ(hTSLiveLiveDynamicDetailsForAnchorData)) != null) {
            hTSLiveLiveDynamicDetailsForAnchorData.setHideAllHistory(Boolean.valueOf(aLambdaS32S0010000_22.z0));
        }
        return hTSLiveLiveDynamicDetailsForAnchorData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0010000_22 aLambdaS32S0010000_22, Object obj) {
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) obj;
        if (hTSLiveLiveDynamicDetailsForAnchorData != null && (hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) C950530ajY.LIZJ(hTSLiveLiveDynamicDetailsForAnchorData)) != null) {
            hTSLiveLiveDynamicDetailsForAnchorData.setHideAllHistory(Boolean.valueOf(aLambdaS32S0010000_22.z0));
        }
        return hTSLiveLiveDynamicDetailsForAnchorData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0010000_22 aLambdaS32S0010000_22, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EpisodeInteractivityTracer.LIZJ("stop message manager");
        it.stopMessage(aLambdaS32S0010000_22.z0);
        return Unit.INSTANCE;
    }
}
