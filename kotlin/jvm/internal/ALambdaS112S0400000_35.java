package kotlin.jvm.internal;

import X.InterfaceC1771430w5a;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class ALambdaS112S0400000_35 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS112S0400000_35 aLambdaS112S0400000_35, Object obj) {
        List<Bitmap> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RandomAnimViewModel randomAnimViewModel = (RandomAnimViewModel) aLambdaS112S0400000_35.l3;
        randomAnimViewModel.d = false;
        if (!randomAnimViewModel.e) {
            randomAnimViewModel.c = new Triple<>((Pair) aLambdaS112S0400000_35.l2, (List) aLambdaS112S0400000_35.l0, randomAnimViewModel.bl1(it));
            RandomAnimViewModel randomAnimViewModel2 = (RandomAnimViewModel) aLambdaS112S0400000_35.l3;
            randomAnimViewModel2.f.setValue(randomAnimViewModel2.c);
        }
        Function0 function0 = (Function0) aLambdaS112S0400000_35.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS112S0400000_35 aLambdaS112S0400000_35, Object obj) throws JSONException {
        MomentShootInfo momentShootInfo;
        ((Function1) aLambdaS112S0400000_35.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        InterfaceC1771430w5a interfaceC1771430w5a = ((ImPublishView) aLambdaS112S0400000_35.l3).k;
        if (interfaceC1771430w5a != null) {
            interfaceC1771430w5a.setVisibility(0);
        }
        Bitmap bitmap = (Bitmap) aLambdaS112S0400000_35.l1;
        if (bitmap != null) {
            ImPublishView imPublishView = (ImPublishView) aLambdaS112S0400000_35.l3;
            Matrix matrix = (Matrix) aLambdaS112S0400000_35.l2;
            MomentPublishViewModel viewModel = imPublishView.getViewModel();
            if (viewModel != null) {
                viewModel.cl1(bitmap);
            }
            MomentPublishViewModel viewModel2 = imPublishView.getViewModel();
            if (viewModel2 != null && (momentShootInfo = viewModel2.d) != null) {
                imPublishView.LJI(false, momentShootInfo);
            }
            PinchImageView ivPhotoEditPreview = imPublishView.getIvPhotoEditPreview();
            if (ivPhotoEditPreview != null) {
                ivPhotoEditPreview.LJIIZILJ(matrix);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S0400000_35(RandomAnimViewModel randomAnimViewModel, RandomAnimViewModel randomAnimViewModel2, Pair<String, String> pair, List<String> list, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = randomAnimViewModel;
        this.l2 = randomAnimViewModel2;
        this.l0 = pair;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S0400000_35(Function1 function1, Function1<? super Boolean, Unit> function12, ImPublishView imPublishView, Bitmap bitmap, Matrix matrix) {
        super(1);
        this.$t = matrix;
        this.l0 = function1;
        this.l3 = function12;
        this.l1 = imPublishView;
        this.l2 = bitmap;
    }
}
