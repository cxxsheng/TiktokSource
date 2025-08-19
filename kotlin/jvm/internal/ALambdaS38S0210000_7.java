package kotlin.jvm.internal;

import X.C0DXQ;
import X.C0DXR;
import X.C342940DPt;
import X.C357840Dtj;
import android.app.Dialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.shopping.commentfeed.widget.CommentItemDiggView;
import com.bytedance.android.shopping.feed.ProductFeedStarter;
import com.bytedance.commerce.base.drawable.model.Stroke;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ALambdaS38S0210000_7 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0210000_7 aLambdaS38S0210000_7, Object obj) {
        String str;
        C0DXR commentDiggData = (C0DXR) obj;
        Intrinsics.checkNotNullParameter(commentDiggData, "commentDiggData");
        CommentItemDiggView commentItemDiggView = (CommentItemDiggView) aLambdaS38S0210000_7.l1;
        C0DXR c0dxr = commentItemDiggView.c;
        c0dxr.LIZIZ = commentDiggData.LIZIZ;
        c0dxr.LIZJ = commentDiggData.LIZJ;
        commentItemDiggView.LIZ(commentDiggData.LIZJ, commentDiggData.LIZIZ);
        Context context = (Context) aLambdaS38S0210000_7.l0;
        if (!aLambdaS38S0210000_7.z2) {
            str = "like";
        } else {
            str = "cancel";
        }
        String str2 = ((CommentItemDiggView) aLambdaS38S0210000_7.l1).c.LIZLLL;
        C0DXQ c0dxq = new C0DXQ();
        c0dxq.a = str2;
        c0dxq.b = str;
        C342940DPt.LIZ(c0dxq, context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0210000_7 aLambdaS38S0210000_7, Object obj) {
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setWidth(C357840Dtj.LIZIZ(Double.valueOf(0.5d)));
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((PromotionProductBannerStruct) aLambdaS38S0210000_7.l0).getDrawableBorderColor()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.de.ut.BannerRenderHelper$setTextStyle$2$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
        } else if (aLambdaS38S0210000_7.z2) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS38S0210000_7.l1, R.color.transparent);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS38S0210000_7.l1, R.color.transparent);
        }
        stroke.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0335 A[PHI: r0
      0x0335: PHI (r0v66 java.lang.Object) = (r0v59 java.lang.Object), (r0v68 java.lang.Object) binds: [B:160:0x0367, B:147:0x0333] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS38S0210000_7 r35, java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS38S0210000_7.invoke$2(kotlin.jvm.internal.ALambdaS38S0210000_7, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS38S0210000_7(ProductFeedStarter productFeedStarter, ProductFeedStarter productFeedStarter2, boolean z, Ref.ObjectRef<Dialog> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = productFeedStarter;
        this.z2 = productFeedStarter2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0210000_7(CommentItemDiggView commentItemDiggView, Context context, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentItemDiggView;
        this.l0 = context;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0210000_7(boolean z, Context context, PromotionProductBannerStruct promotionProductBannerStruct, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = context;
        this.l0 = promotionProductBannerStruct;
    }
}
