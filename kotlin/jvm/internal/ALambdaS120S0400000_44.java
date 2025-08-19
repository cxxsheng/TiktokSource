package kotlin.jvm.internal;

import X.C18ER;
import X.C18ET;
import X.C18FN;
import X.C18FP;
import X.C18FQ;
import X.C18FR;
import X.C18FS;
import X.C19818112Zc;
import X.C21400218iD;
import X.InterfaceC21314318Mo;
import X.InterfaceC21314418Mp;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ALambdaS120S0400000_44 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS120S0400000_44 aLambdaS120S0400000_44, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.BooleanRef) aLambdaS120S0400000_44.l2).element = true;
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS120S0400000_44.l1;
        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC21314418Mp.class);
        ((InterfaceC21314418Mp) xBaseModelCreateModel).setAction("click");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
        SmartRouter.buildRoute((Activity) aLambdaS120S0400000_44.l0, ((InterfaceC21314318Mo) aLambdaS120S0400000_44.l3).getLinkSchema()).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS120S0400000_44 aLambdaS120S0400000_44, Object obj) throws JSONException {
        String tag;
        Number couponType;
        Integer numValueOf;
        C18ER c18er = (C18ER) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCoupon callback ");
        sb.append(c18er.LIZ());
        AdALogHelper.LJIIIIZZ("requestRewardCoupon", StringBuilderCache.release(sb));
        C18FN c18fn = (C18FN) aLambdaS120S0400000_44.l3;
        C18FS contextParams = ((C18FQ) aLambdaS120S0400000_44.l1).getContextParams();
        String str = "";
        if (contextParams == null || (tag = contextParams.getTag()) == null) {
            tag = "";
        }
        String creativeId = ((C18FP) aLambdaS120S0400000_44.l2).getCid();
        HashMap map = new HashMap();
        C18FQ c18fq = (C18FQ) aLambdaS120S0400000_44.l1;
        map.putAll(c18fq.getEventParams());
        C18FP reqParams = c18fq.getReqParams();
        if (reqParams == null || (couponType = reqParams.getCouponType()) == null) {
            couponType = -1;
        }
        map.put("qpon_type", couponType);
        Intrinsics.checkNotNull(c18er);
        c18fn.getClass();
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        String strLIZIZ = null;
        Boolean bool = Boolean.TRUE;
        C19818112Zc c19818112ZcLIZJ = iAdLogServiceLIZIZ.LIZJ(tag, "coupon_result", creativeId, null, null, null, bool, null);
        c19818112ZcLIZJ.LIZ(map);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", c18er.LIZ());
        jSONObject.put("fail_reson", c18er.LIZJ());
        C18ET c18etLIZIZ = c18er.LIZIZ();
        String strLIZIZ2 = null;
        if (c18etLIZIZ != null) {
            numValueOf = Integer.valueOf(c18etLIZIZ.LIZ());
        } else {
            numValueOf = null;
        }
        jSONObject.put("biz_error_code", numValueOf);
        c19818112ZcLIZJ.LIZJ(jSONObject, "coupon_receive_status");
        c19818112ZcLIZJ.LJIIIZ();
        if (Intrinsics.areEqual(((C18FQ) aLambdaS120S0400000_44.l1).getShowToast(), bool) && c18er.LIZ() == 0) {
            C18ET c18etLIZIZ2 = c18er.LIZIZ();
            if (c18etLIZIZ2 != null) {
                strLIZIZ = c18etLIZIZ2.LIZIZ();
            }
            if (!TextUtils.isEmpty(strLIZIZ)) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                C18ET c18etLIZIZ3 = c18er.LIZIZ();
                if (c18etLIZIZ3 != null) {
                    strLIZIZ2 = c18etLIZIZ3.LIZIZ();
                }
                DmtToast.makeNeutralToast(applicationContext, strLIZIZ2).show();
            }
        }
        C18FR c18fr = (C18FR) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18FR.class));
        c18fr.setCode(String.valueOf(c18er.LIZ()));
        c18fr.setMsg(c18er.LIZJ());
        com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock completionBlock = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS120S0400000_44.l0;
        String strLIZJ = c18er.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        completionBlock.onSuccess(c18fr, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S0400000_44(C18FN c18fn, C18FN c18fn2, C18FQ c18fq, C18FP c18fp, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<C18FR> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l3 = c18fn;
        this.l1 = c18fn2;
        this.l2 = c18fq;
        this.l0 = c18fp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S0400000_44(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, CompletionBlock<InterfaceC21314418Mp> completionBlock, Activity activity, InterfaceC21314318Mo interfaceC21314318Mo) {
        super(1);
        this.$t = interfaceC21314318Mo;
        this.l2 = booleanRef;
        this.l1 = booleanRef2;
        this.l0 = completionBlock;
        this.l3 = activity;
    }
}
