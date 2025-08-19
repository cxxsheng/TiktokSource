package kotlin.jvm.internal;

import X.C0WPO;
import X.C1615720s2R;
import X.InterfaceC1615750s2U;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS2S0203000_20 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0203000_20 aLambdaS2S0203000_20, Object obj) {
        InterfaceC1615750s2U listener = (InterfaceC1615750s2U) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        HSImageView hSImageView = ((C0WPO) aLambdaS2S0203000_20.l0).a;
        ImageModel imageModel = (ImageModel) aLambdaS2S0203000_20.l1;
        int i = aLambdaS2S0203000_20.i3;
        int i2 = aLambdaS2S0203000_20.i4;
        C1615720s2R.LIZIZ(hSImageView, imageModel, i / i2, aLambdaS2S0203000_20.i2 / i2, listener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0203000_20 aLambdaS2S0203000_20, Object obj) {
        InterfaceC1615750s2U listener = (InterfaceC1615750s2U) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        HSImageView hSImageView = ((GamePromoteCommentDetailViewHolder) aLambdaS2S0203000_20.l1).u;
        ImageModel imageModel = (ImageModel) aLambdaS2S0203000_20.l0;
        int i = aLambdaS2S0203000_20.i3;
        int i2 = aLambdaS2S0203000_20.i4;
        C1615720s2R.LIZIZ(hSImageView, imageModel, i / i2, aLambdaS2S0203000_20.i2 / i2, listener);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0203000_20(C0WPO c0wpo, ImageModel imageModel, int i, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l0 = c0wpo;
        this.l1 = imageModel;
        this.i3 = i;
        this.i4 = i2;
        this.i2 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0203000_20(GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder, ImageModel imageModel, int i, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = gamePromoteCommentDetailViewHolder;
        this.l0 = imageModel;
        this.i3 = i;
        this.i4 = i2;
        this.i2 = i3;
    }
}
