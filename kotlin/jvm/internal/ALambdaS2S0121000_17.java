package kotlin.jvm.internal;

import X.C0R3M;
import X.C0S0R;
import X.C0S1H;
import X.C2200071Aws;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.teen.creation.edit.preview.TeenEditPreviewComponent;
import com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS2S0121000_17 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0121000_17 aLambdaS2S0121000_17) {
        if (aLambdaS2S0121000_17.z2) {
            C0S1H c0s1hE0 = ((TeenEditPreviewComponent) aLambdaS2S0121000_17.l0).E0();
            if (c0s1hE0 != null) {
                c0s1hE0.setBackgroundColor(aLambdaS2S0121000_17.i3);
            }
            C2200071Aws c2200071AwsZ0 = ((TeenEditPreviewComponent) aLambdaS2S0121000_17.l0).z0();
            Intrinsics.checkNotNull(c2200071AwsZ0);
            c2200071AwsZ0.LIZJ(false, aLambdaS2S0121000_17.z1);
        } else {
            ((TeenEditPreviewComponent) aLambdaS2S0121000_17.l0).tc(false, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0121000_17 aLambdaS2S0121000_17) throws Resources.NotFoundException {
        AwemeEditPreviewComponent awemeEditPreviewComponent = (AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0;
        C0R3M c0r3m = (C0R3M) awemeEditPreviewComponent.G2.getValue(awemeEditPreviewComponent, AwemeEditPreviewComponent.G4[1]);
        Intrinsics.checkNotNull(c0r3m, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.interfaces.EditActivityFunctionAdapter");
        ((C0S0R) c0r3m).e(Boolean.TRUE);
        if (!aLambdaS2S0121000_17.z2) {
            if (aLambdaS2S0121000_17.z1) {
                C2200071Aws c2200071AwsZ0 = ((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).z0();
                Intrinsics.checkNotNull(c2200071AwsZ0);
                c2200071AwsZ0.LIZJ(true, false);
            }
            C0S1H c0s1hE0 = ((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).E0();
            Intrinsics.checkNotNull(c0s1hE0);
            c0s1hE0.setBackgroundColor(aLambdaS2S0121000_17.i3);
            if (((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).getActivity() instanceof VEVideoPublishEditActivity) {
                VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) ((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).getActivity();
                Intrinsics.checkNotNull(vEVideoPublishEditActivity);
                int i = aLambdaS2S0121000_17.i3;
                vEVideoPublishEditActivity.k.setBackgroundColor(i);
                vEVideoPublishEditActivity.l.setBackgroundColor(i);
            }
        } else {
            if (((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).getActivity() instanceof VEVideoPublishEditActivity) {
                VEVideoPublishEditActivity vEVideoPublishEditActivity2 = (VEVideoPublishEditActivity) ((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).getActivity();
                Intrinsics.checkNotNull(vEVideoPublishEditActivity2);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).getActivity().getResources(), R.color.__res_0x7f0603d9);
                vEVideoPublishEditActivity2.k.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                vEVideoPublishEditActivity2.l.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            ((AwemeEditPreviewComponent) aLambdaS2S0121000_17.l0).tc(true, false, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0121000_17(boolean z, TeenEditPreviewComponent teenEditPreviewComponent, int i, boolean z2, int i2) {
        super(0);
        this.$t = i2;
        this.z2 = z;
        this.l0 = teenEditPreviewComponent;
        this.i3 = i;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0121000_17(AwemeEditPreviewComponent awemeEditPreviewComponent, boolean z, boolean z2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = awemeEditPreviewComponent;
        this.z2 = z;
        this.z1 = z2;
        this.i3 = i;
    }
}
