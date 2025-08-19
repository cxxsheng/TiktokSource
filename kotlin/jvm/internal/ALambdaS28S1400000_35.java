package kotlin.jvm.internal;

import X.InterfaceC1771430w5a;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS28S1400000_35 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S1400000_35 aLambdaS28S1400000_35, Object obj) {
        ((Boolean) obj).booleanValue();
        Bitmap bitmap = (Bitmap) aLambdaS28S1400000_35.l1;
        if (bitmap != null) {
            NowCameraPublishView nowCameraPublishView = (NowCameraPublishView) aLambdaS28S1400000_35.l4;
            String str = aLambdaS28S1400000_35.s0;
            NowSourceType nowSourceType = (NowSourceType) aLambdaS28S1400000_35.l3;
            Matrix matrix = (Matrix) aLambdaS28S1400000_35.l2;
            NowPublishViewModel nowPublishViewModel = nowCameraPublishView.f5243t;
            if (nowPublishViewModel != null) {
                nowPublishViewModel.dl1(bitmap);
            }
            nowCameraPublishView.LJIILLIIL(str, bitmap, nowSourceType);
            PinchImageView ivPhotoEditPreview = nowCameraPublishView.getIvPhotoEditPreview();
            if (ivPhotoEditPreview != null) {
                ivPhotoEditPreview.LJIIZILJ(matrix);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S1400000_35 aLambdaS28S1400000_35, Object obj) {
        ((Function1) aLambdaS28S1400000_35.l1).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        InterfaceC1771430w5a interfaceC1771430w5a = ((ImPublishView) aLambdaS28S1400000_35.l4).k;
        if (interfaceC1771430w5a != null) {
            interfaceC1771430w5a.setVisibility(0);
        }
        Bitmap bitmap = (Bitmap) aLambdaS28S1400000_35.l2;
        if (bitmap != null) {
            ImPublishView imPublishView = (ImPublishView) aLambdaS28S1400000_35.l4;
            String str = aLambdaS28S1400000_35.s0;
            Matrix matrix = (Matrix) aLambdaS28S1400000_35.l3;
            MomentPublishViewModel viewModel = imPublishView.getViewModel();
            if (viewModel != null) {
                viewModel.cl1(bitmap);
            }
            imPublishView.LJFF(bitmap, str);
            PinchImageView ivPhotoEditPreview = imPublishView.getIvPhotoEditPreview();
            if (ivPhotoEditPreview != null) {
                ivPhotoEditPreview.LJIIZILJ(matrix);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S1400000_35(Function1 function1, Function1<? super Boolean, Unit> function12, ImPublishView imPublishView, Bitmap bitmap, String str, Matrix matrix) {
        super(1);
        this.$t = matrix;
        this.l1 = function1;
        this.l4 = function12;
        this.l2 = imPublishView;
        this.s0 = bitmap;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1400000_35(Bitmap bitmap, NowCameraPublishView nowCameraPublishView, String str, NowSourceType nowSourceType, Matrix matrix, int i) {
        super(1);
        this.$t = i;
        this.l1 = bitmap;
        this.l4 = nowCameraPublishView;
        this.s0 = str;
        this.l3 = nowSourceType;
        this.l2 = matrix;
    }
}
