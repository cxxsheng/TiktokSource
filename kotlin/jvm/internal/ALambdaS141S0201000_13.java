package kotlin.jvm.internal;

import X.C721270SAw;
import android.content.DialogInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment$onDeleteClick$1$1;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public class ALambdaS141S0201000_13 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS141S0201000_13 aLambdaS141S0201000_13, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((InterestGalleryFragment) aLambdaS141S0201000_13.l1), null, null, new InterestGalleryFragment$onDeleteClick$1$1((InterestGalleryFragment) aLambdaS141S0201000_13.l1, (MediaInfo) aLambdaS141S0201000_13.l0, aLambdaS141S0201000_13.i2, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS141S0201000_13 aLambdaS141S0201000_13, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Ref.FloatRef) aLambdaS141S0201000_13.l1).element += ((Number) obj2).floatValue();
        if (((Ref.IntRef) aLambdaS141S0201000_13.l0).element >= aLambdaS141S0201000_13.i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isRough: ");
            sb.append(zBooleanValue);
            sb.append(", total average cost: ");
            sb.append(((Ref.FloatRef) aLambdaS141S0201000_13.l1).element / ((Ref.IntRef) aLambdaS141S0201000_13.l0).element);
            C721270SAw.LJ("VideoFrameCache", StringBuilderCache.release(sb));
            ((Ref.IntRef) aLambdaS141S0201000_13.l0).element = 0;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S0201000_13(Ref.FloatRef floatRef, Ref.IntRef intRef, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = floatRef;
        this.l0 = intRef;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S0201000_13(InterestGalleryFragment interestGalleryFragment, MediaInfo mediaInfo, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = interestGalleryFragment;
        this.l0 = mediaInfo;
        this.i2 = i;
    }
}
