package kotlin.jvm.internal;

import X.C0GKK;
import X.C2260281DSd;
import X.C2260291DSe;
import Y.ACListenerS538S0100000_9;
import Y.ACListenerS552S0100000_28;
import android.app.Activity;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.ss.android.ugc.aweme.creation.SchemaValidCheck;
import com.ss.android.ugc.aweme.im.setting.FacialGuessGameData;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.property.ComposerShootWayCheckerSettings;
import com.ss.android.ugc.aweme.social.schemacheck.ComposerSafeCheckServiceKt$checkBizInfoValid$onFail$1$2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ALambdaS35S1110000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S1110000_48 aLambdaS35S1110000_48) {
        String errorTitle;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            if (aLambdaS35S1110000_48.z2) {
                C0GKK c0gkk = new C0GKK();
                SchemaValidCheck schemaValidCheck = ComposerShootWayCheckerSettings.LIZ().getSchemaValidCheck();
                if (schemaValidCheck != null) {
                    errorTitle = schemaValidCheck.getErrorTitle();
                } else {
                    errorTitle = null;
                }
                C2260291DSe c2260291DSe = c0gkk.LIZ;
                c2260291DSe.LIZIZ = errorTitle;
                c2260291DSe.LIZ = "网络异常或华东机房影响，确认网络正常链接或切换到其它机房可正常校验\n\n暂不影响测试\n有疑问请咨询@daiyiming.unique";
                c2260291DSe.LJIILLIIL = false;
                c2260291DSe.LJIILL = false;
                ACListenerS552S0100000_28 aCListenerS552S0100000_28 = new ACListenerS552S0100000_28((Function0) aLambdaS35S1110000_48.l1, 18);
                c2260291DSe.LIZLLL = "跳转";
                c2260291DSe.LJ = new ACListenerS538S0100000_9(aCListenerS552S0100000_28, 17);
                C2260281DSd.LIZ(validTopActivity, c0gkk).LIZIZ();
            } else {
                C0GKK c0gkk2 = new C0GKK();
                ComposerSafeCheckServiceKt$checkBizInfoValid$onFail$1$2 composerSafeCheckServiceKt$checkBizInfoValid$onFail$1$2 = new ComposerSafeCheckServiceKt$checkBizInfoValid$onFail$1$2(aLambdaS35S1110000_48.s0);
                C2260291DSe c2260291DSe2 = c0gkk2.LIZ;
                c2260291DSe2.LJIILIIL = composerSafeCheckServiceKt$checkBizInfoValid$onFail$1$2;
                c2260291DSe2.LJIILL = false;
                c2260291DSe2.LJIILLIIL = false;
                C2260281DSd.LIZ(validTopActivity, c0gkk2).LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S1110000_48 aLambdaS35S1110000_48) {
        DuxTextView duxTextView;
        String facialGuessLoadingSubTitle;
        String facialGuessLoadingTitle;
        Group group = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).f7874m;
        if (group != null) {
            group.setVisibility(8);
        }
        Group group2 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).y;
        if (group2 != null) {
            group2.setVisibility(8);
        }
        ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).MV().LJJII();
        if (SpringFacialSettings.LIZ().getRetryFixEnable()) {
            ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).h = true;
        }
        DuxTextView duxTextView2 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).T1;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        Group group3 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).b2;
        if (group3 != null) {
            group3.setVisibility(8);
        }
        Group group4 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).g2;
        if (group4 != null) {
            group4.setVisibility(8);
        }
        ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).NV();
        View view = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).Q;
        if (view != null) {
            view.setVisibility(8);
        }
        DuxTextView duxTextView3 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).u1;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(0);
        }
        DuxTextView duxTextView4 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).v1;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(0);
        }
        DuxTextView duxTextView5 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).u1;
        if (duxTextView5 != null) {
            FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData == null || (facialGuessLoadingTitle = facialGuessGameData.getFacialGuessLoadingTitle()) == null) {
                facialGuessLoadingTitle = "一眼认出我";
            }
            duxTextView5.setText(facialGuessLoadingTitle);
        }
        DuxTextView duxTextView6 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).v1;
        if (duxTextView6 != null) {
            FacialGuessGameData facialGuessGameData2 = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData2 == null || (facialGuessLoadingSubTitle = facialGuessGameData2.getFacialGuessLoadingSubTitle()) == null) {
                facialGuessLoadingSubTitle = "是否真朋友，找出五官见分晓";
            }
            duxTextView6.setText(facialGuessLoadingSubTitle);
        }
        DuxTextView duxTextView7 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).P1;
        if (duxTextView7 != null) {
            duxTextView7.setVisibility(0);
        }
        DuxTextView duxTextView8 = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).P1;
        if (duxTextView8 != null) {
            duxTextView8.setText(aLambdaS35S1110000_48.s0);
        }
        if (aLambdaS35S1110000_48.z2 && (duxTextView = ((IMGuessFacialFragment) aLambdaS35S1110000_48.l1).T1) != null) {
            duxTextView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1110000_48(IMGuessFacialFragment iMGuessFacialFragment, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMGuessFacialFragment;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S1110000_48(boolean z, boolean z2, Function0<Unit> function0, String str) {
        super(0);
        this.$t = str;
        this.z2 = z;
        this.l1 = z2;
        this.s0 = function0;
    }
}
