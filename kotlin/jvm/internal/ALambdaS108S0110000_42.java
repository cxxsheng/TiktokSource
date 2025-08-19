package kotlin.jvm.internal;

import X.C1189690gxI;
import X.C1189750gxO;
import X.C15PU;
import X.C15PW;
import X.C16GN;
import X.C16GP;
import X.C20631515hW;
import X.C20816316Ra;
import X.C20816416Rb;
import X.C20818316Ru;
import X.C20818416Rv;
import X.C2384709Fy;
import X.C2397761Imx;
import X.InterfaceC1189740gxN;
import Y.ACListenerS562S0100000_42;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailState;
import com.ss.android.ugc.aweme.trade.goods.search.SearchPageRouter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS108S0110000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS108S0110000_42 aLambdaS108S0110000_42, Object obj) {
        C15PU setState = (C15PU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        CommentViewModelV2 commentViewModelV2LJI = ((C15PW) aLambdaS108S0110000_42.l0).LJI();
        boolean z = false;
        if (commentViewModelV2LJI != null && commentViewModelV2LJI.LJIIL()) {
            z = true;
        }
        boolean z2 = aLambdaS108S0110000_42.z1;
        setState.getClass();
        return new C15PU(z, z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS108S0110000_42 aLambdaS108S0110000_42, Object obj) {
        boolean z;
        TagDetailState setState = (TagDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C20631515hW c20631515hW = (C20631515hW) aLambdaS108S0110000_42.l0;
        if (!setState.isProductCardReady() && !aLambdaS108S0110000_42.z1 && !setState.isProductCardApiFail()) {
            z = false;
        } else {
            z = true;
        }
        return setState.copy(setState.id, setState.isVideoLoadingMore, setState.hasMore, setState.cursor, setState.mixedFeedItemList, c20631515hW, setState.productCardHasMore, setState.searchSchema, true, setState.isProductCardReady, setState.isProductCardApiFail, z, setState.productCardList);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS108S0110000_42 aLambdaS108S0110000_42, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS108S0110000_42.z1) {
            C2384709Fy c2384709Fy = C2384709Fy.LIZ;
            Context context = (Context) aLambdaS108S0110000_42.l0;
            if (C2397761Imx.LIZIZ.isNotificationEnabled(context)) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    DuxToast.showText(context, "已添加至放映厅-我的片单-预约，内容上线后提醒你");
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            } else {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.title("预约成功");
                duxAlertDialogBuilder.LJI("开启手机推送，获取内容上线提醒");
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "开启提醒", new ACListenerS562S0100000_42(context, 12), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "暂不开启", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.show();
            }
        } else {
            DuxToast.showText((Context) aLambdaS108S0110000_42.l0, "已取消预约");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS108S0110000_42 aLambdaS108S0110000_42, Object obj) {
        boolean zLJFF;
        String str;
        C1189750gxO c1189750gxO;
        InterfaceC1189740gxN interfaceC1189740gxNLJJJJJL = HostServiceUtilsKt.LJJJJJL();
        Context context = ((C20816416Rb) aLambdaS108S0110000_42.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C20816416Rb c20816416Rb = (C20816416Rb) aLambdaS108S0110000_42.l0;
        String str2 = c20816416Rb.P0;
        Context context2 = c20816416Rb.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        boolean z = aLambdaS108S0110000_42.z1;
        C20816416Rb c20816416Rb2 = (C20816416Rb) aLambdaS108S0110000_42.l0;
        String str3 = c20816416Rb2.H2;
        String str4 = c20816416Rb2.T.LIZ().get("poi_id");
        C20816416Rb c20816416Rb3 = (C20816416Rb) aLambdaS108S0110000_42.l0;
        if (c20816416Rb3.V2) {
            zLJFF = true;
        } else {
            zLJFF = C16GP.LJFF(c20816416Rb3.C3);
        }
        String queryParameter = null;
        if (zLJFF && (c1189750gxO = ((C20816416Rb) aLambdaS108S0110000_42.l0).k4) != null) {
            str = c1189750gxO.LIZJ;
        } else {
            str = null;
        }
        String lifeHomepageFreshType = ((C20816416Rb) aLambdaS108S0110000_42.l0).getLifeHomepageFreshType();
        Uri uri = ((C20816416Rb) aLambdaS108S0110000_42.l0).U;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("sale_channel");
        }
        interfaceC1189740gxNLJJJJJL.LJJIIJZLJL(context, str2, C20818416Rv.LIZ(context2, str3, str4, str, lifeHomepageFreshType, queryParameter, ((C20816416Rb) aLambdaS108S0110000_42.l0).getSearchExtraMobParamsStr(), z), new ALambdaS926S0100000_42((C20816416Rb) aLambdaS108S0110000_42.l0, 139));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS108S0110000_42 aLambdaS108S0110000_42, Object obj) {
        boolean zLJFF;
        String str;
        C1189690gxI c1189690gxI;
        Context context = ((C20816316Ra) aLambdaS108S0110000_42.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20816316Ra c20816316Ra = (C20816316Ra) aLambdaS108S0110000_42.l0;
        String str2 = c20816316Ra.D;
        Context context2 = c20816316Ra.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        boolean z = aLambdaS108S0110000_42.z1;
        C20816316Ra c20816316Ra2 = (C20816316Ra) aLambdaS108S0110000_42.l0;
        String str3 = c20816316Ra2.b1;
        String str4 = c20816316Ra2.x.LIZ().get("poi_id");
        C20816316Ra c20816316Ra3 = (C20816316Ra) aLambdaS108S0110000_42.l0;
        if (c20816316Ra3.u1) {
            zLJFF = true;
        } else {
            zLJFF = C16GN.LJFF(c20816316Ra3.x1);
        }
        String queryParameter = null;
        if (zLJFF && (c1189690gxI = ((C20816316Ra) aLambdaS108S0110000_42.l0).T1) != null) {
            str = c1189690gxI.LIZJ;
        } else {
            str = null;
        }
        String lifeHomepageFreshType = ((C20816316Ra) aLambdaS108S0110000_42.l0).getLifeHomepageFreshType();
        Uri uri = ((C20816316Ra) aLambdaS108S0110000_42.l0).y;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("sale_channel");
        }
        SearchPageRouter.Companion.LIZ(context, str2, C20818316Ru.LIZ(context2, str3, str4, str, lifeHomepageFreshType, queryParameter, ((C20816316Ra) aLambdaS108S0110000_42.l0).getSearchExtraMobParamsStr(), z), new ALambdaS926S0100000_42((C20816316Ra) aLambdaS108S0110000_42.l0, 530));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0110000_42(boolean z, Context context, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0110000_42(C20816416Rb c20816416Rb, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20816416Rb;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0110000_42(C15PW c15pw, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c15pw;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0110000_42(C20816316Ra c20816316Ra, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20816316Ra;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0110000_42(C20631515hW c20631515hW, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20631515hW;
        this.z1 = z;
    }
}
