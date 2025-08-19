package kotlin.jvm.internal;

import X.C1016110cRK;
import X.C1016140cRN;
import X.C1016150cRO;
import X.C1016240cRX;
import X.C1016350cRi;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyBottomDialogFragment;
import com.bytedance.locallife.aweme.groupon.struct.GesturesInfo;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public class ALambdaS5S0700000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0700000_23 aLambdaS5S0700000_23, Object obj) throws Throwable {
        Integer numValueOf;
        Integer numValueOf2;
        Integer originHeightPercent;
        Integer maxHeightPercent;
        Integer style;
        Integer forceDragBarStyle;
        GesturesInfo gesturesInfo;
        Integer paddingTop;
        C1016240cRX build = (C1016240cRX) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = ((Ref.IntRef) aLambdaS5S0700000_23.l4).element;
        build.LIZJ = ((Ref.IntRef) aLambdaS5S0700000_23.l2).element;
        build.LJI = ((Ref.BooleanRef) aLambdaS5S0700000_23.l5).element;
        build.LJIIIIZZ = false;
        build.LJII = ((Ref.BooleanRef) aLambdaS5S0700000_23.l3).element;
        build.LJIIJ = (C1016140cRN) aLambdaS5S0700000_23.l6;
        build.LJIIIZ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS5S0700000_23.l0).getResources(), R.color.__res_0x7f060183));
        C1016150cRO c1016150cRO = new C1016150cRO((Context) aLambdaS5S0700000_23.l0);
        C1016140cRN c1016140cRN = (C1016140cRN) aLambdaS5S0700000_23.l6;
        NearbyBottomDialogFragment nearbyBottomDialogFragment = (NearbyBottomDialogFragment) aLambdaS5S0700000_23.l1;
        NearbyHalfScreenStruct halfScreen = c1016140cRN.LIZ.getHalfScreen();
        String contentUrl = null;
        if (halfScreen != null) {
            numValueOf = Integer.valueOf(halfScreen.getCloseType());
            numValueOf2 = Integer.valueOf(halfScreen.getNativeCloseStyle());
            originHeightPercent = halfScreen.getOriginHeightPercent();
            maxHeightPercent = halfScreen.getMaxHeightPercent();
            style = halfScreen.getStyle();
        } else {
            numValueOf = null;
            numValueOf2 = null;
            originHeightPercent = null;
            maxHeightPercent = null;
            style = null;
        }
        c1016150cRO.setCloseBtnConfig(new C1016350cRi(numValueOf, numValueOf2, originHeightPercent, maxHeightPercent, style));
        if (halfScreen != null) {
            forceDragBarStyle = halfScreen.getForceDragBarStyle();
        } else {
            forceDragBarStyle = null;
        }
        c1016150cRO.setForceDragBarStyle(forceDragBarStyle);
        if (halfScreen != null) {
            gesturesInfo = halfScreen.getGesturesInfo();
        } else {
            gesturesInfo = null;
        }
        c1016150cRO.setGesturesInfo(gesturesInfo);
        if (halfScreen != null) {
            paddingTop = halfScreen.getPaddingTop();
        } else {
            paddingTop = null;
        }
        c1016150cRO.setPaddingTop(paddingTop);
        NearbyHalfScreenStruct halfScreen2 = c1016140cRN.LIZ.getHalfScreen();
        if (halfScreen2 != null) {
            contentUrl = halfScreen2.getContentUrl();
        }
        c1016150cRO.setContentUrl(contentUrl);
        c1016150cRO.setHalfScreenContext(nearbyBottomDialogFragment);
        c1016150cRO.setInitAction(new ALambdaS297S0300000_23(c1016150cRO, c1016140cRN, nearbyBottomDialogFragment, 6));
        c1016150cRO.setContentView(R.layout.__res_0x7f0d26c7);
        build.LJIILLIIL = c1016150cRO.getMHalfScreenCloseBtn();
        build.LJIILJJIL = c1016150cRO;
        C1016140cRN c1016140cRN2 = (C1016140cRN) aLambdaS5S0700000_23.l6;
        c1016140cRN2.LJ(build, c1016140cRN2.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0700000_23 aLambdaS5S0700000_23, Object obj) throws Throwable {
        Integer numValueOf;
        Integer numValueOf2;
        Integer originHeightPercent;
        Integer maxHeightPercent;
        Integer style;
        Integer forceDragBarStyle;
        GesturesInfo gesturesInfo;
        Integer paddingTop;
        C1016240cRX build = (C1016240cRX) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = ((Ref.IntRef) aLambdaS5S0700000_23.l4).element;
        build.LIZJ = ((Ref.IntRef) aLambdaS5S0700000_23.l2).element;
        build.LJI = ((Ref.BooleanRef) aLambdaS5S0700000_23.l5).element;
        build.LJIIIIZZ = false;
        build.LJII = ((Ref.BooleanRef) aLambdaS5S0700000_23.l3).element;
        build.LJIIJ = (C1016110cRK) aLambdaS5S0700000_23.l6;
        build.LJIIIZ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS5S0700000_23.l0).getResources(), R.color.__res_0x7f060183));
        C1016150cRO c1016150cRO = new C1016150cRO((Context) aLambdaS5S0700000_23.l0);
        C1016110cRK c1016110cRK = (C1016110cRK) aLambdaS5S0700000_23.l6;
        NearbyBottomDialogFragment nearbyBottomDialogFragment = (NearbyBottomDialogFragment) aLambdaS5S0700000_23.l1;
        NearbyHalfScreenStruct halfScreen = c1016110cRK.LIZ.getHalfScreen();
        String contentUrl = null;
        if (halfScreen != null) {
            numValueOf = Integer.valueOf(halfScreen.getCloseType());
            numValueOf2 = Integer.valueOf(halfScreen.getNativeCloseStyle());
            originHeightPercent = halfScreen.getOriginHeightPercent();
            maxHeightPercent = halfScreen.getMaxHeightPercent();
            style = halfScreen.getStyle();
        } else {
            numValueOf = null;
            numValueOf2 = null;
            originHeightPercent = null;
            maxHeightPercent = null;
            style = null;
        }
        c1016150cRO.setCloseBtnConfig(new C1016350cRi(numValueOf, numValueOf2, originHeightPercent, maxHeightPercent, style));
        if (halfScreen != null) {
            forceDragBarStyle = halfScreen.getForceDragBarStyle();
        } else {
            forceDragBarStyle = null;
        }
        c1016150cRO.setForceDragBarStyle(forceDragBarStyle);
        if (halfScreen != null) {
            gesturesInfo = halfScreen.getGesturesInfo();
        } else {
            gesturesInfo = null;
        }
        c1016150cRO.setGesturesInfo(gesturesInfo);
        if (halfScreen != null) {
            paddingTop = halfScreen.getPaddingTop();
        } else {
            paddingTop = null;
        }
        c1016150cRO.setPaddingTop(paddingTop);
        NearbyHalfScreenStruct halfScreen2 = c1016110cRK.LIZ.getHalfScreen();
        if (halfScreen2 != null) {
            contentUrl = halfScreen2.getContentUrl();
        }
        c1016150cRO.setContentUrl(contentUrl);
        c1016150cRO.setHalfScreenContext(nearbyBottomDialogFragment);
        c1016150cRO.setInitAction(new ALambdaS297S0300000_23(c1016150cRO, c1016110cRK, nearbyBottomDialogFragment, 8));
        c1016150cRO.setContentView(R.layout.__res_0x7f0d26c6);
        build.LJIILLIIL = c1016150cRO.getMHalfScreenCloseBtn();
        build.LJIILJJIL = c1016150cRO;
        C1016110cRK c1016110cRK2 = (C1016110cRK) aLambdaS5S0700000_23.l6;
        c1016110cRK2.LJ(build, c1016110cRK2.LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0700000_23(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, C1016140cRN c1016140cRN, Context context, NearbyBottomDialogFragment nearbyBottomDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l4 = intRef;
        this.l2 = intRef2;
        this.l5 = booleanRef;
        this.l3 = booleanRef2;
        this.l6 = c1016140cRN;
        this.l0 = context;
        this.l1 = nearbyBottomDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0700000_23(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, C1016110cRK c1016110cRK, Context context, NearbyBottomDialogFragment nearbyBottomDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l4 = intRef;
        this.l2 = intRef2;
        this.l5 = booleanRef;
        this.l3 = booleanRef2;
        this.l6 = c1016110cRK;
        this.l0 = context;
        this.l1 = nearbyBottomDialogFragment;
    }
}
