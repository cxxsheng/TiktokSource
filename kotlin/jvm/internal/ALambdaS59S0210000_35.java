package kotlin.jvm.internal;

import X.C1770100w3R;
import X.C1771850w6G;
import X.C1772060w6b;
import X.InterfaceC1767010vyS;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS59S0210000_35 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0210000_35 aLambdaS59S0210000_35, Object obj) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        ((Function1) aLambdaS59S0210000_35.l0).invoke(Integer.valueOf(((Number) obj).intValue()));
        if (aLambdaS59S0210000_35.z2 && (interfaceC1767010vyS = ((BizApiMediaController) aLambdaS59S0210000_35.l1).LJII) != null) {
            interfaceC1767010vyS.LJIIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0210000_35 aLambdaS59S0210000_35, Object obj) {
        float f;
        NowCameraRecorder nowCameraRecorder;
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            objM1875unboximpl = null;
        }
        Bitmap bitmap = (Bitmap) objM1875unboximpl;
        if (bitmap != null) {
            NowShootViewModel nowShootViewModel = (NowShootViewModel) aLambdaS59S0210000_35.l1;
            C1771850w6G.LJII("shotScreenAndBlur finish");
            NowCameraController nowCameraController = nowShootViewModel.x;
            if (nowCameraController != null) {
                nowCameraController.a.LIZJ(bitmap);
            }
        }
        NowShootViewModel nowShootViewModel2 = (NowShootViewModel) aLambdaS59S0210000_35.l1;
        NowCameraRatio nowCameraRatio = (NowCameraRatio) aLambdaS59S0210000_35.l0;
        boolean z = aLambdaS59S0210000_35.z2;
        NowCameraController nowCameraController2 = nowShootViewModel2.x;
        if (nowCameraController2 == null || ((nowCameraRecorder = nowCameraController2.b) != null && nowCameraRecorder.LJIJI())) {
            nowShootViewModel2.F = nowShootViewModel2.cl1();
            ((LiveData) nowShootViewModel2.E.getValue()).setValue(TuplesKt.to(nowCameraRatio, Boolean.TRUE));
            if (z) {
                nowShootViewModel2.F = nowCameraRatio;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exchange added, new Moment topRight clicked: preRatio is: ");
                sb.append(nowShootViewModel2.F.getCode());
                sb.append(",curRatio: ");
                sb.append(nowShootViewModel2.cl1().getCode());
                C1771850w6G.LJII(StringBuilderCache.release(sb));
            }
            C1772060w6b c1772060w6b = C1772060w6b.LIZ;
            String mobDesc = nowCameraRatio.getMobDesc();
            c1772060w6b.getClass();
            C1772060w6b.LJFF(mobDesc, "shoot");
            nowShootViewModel2.Yk1(false);
            int i = C1770100w3R.LIZ[nowCameraRatio.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    f = 1.0f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                f = 2.0f;
            }
            nowShootViewModel2.kl1(f);
        } else {
            C1771850w6G.LJII("camera closed, skip doSwitchCameraRatio");
            nowShootViewModel2.Yk1(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0210000_35(NowShootViewModel nowShootViewModel, NowCameraRatio nowCameraRatio, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = nowShootViewModel;
        this.l0 = nowCameraRatio;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S0210000_35(Function1 function1, Function1<? super Integer, Unit> function12, boolean z, BizApiMediaController bizApiMediaController) {
        super(1);
        this.$t = bizApiMediaController;
        this.l0 = function1;
        this.z2 = function12;
        this.l1 = z;
    }
}
