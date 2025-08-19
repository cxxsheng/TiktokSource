package com.bytedance.android.shopping.buynow.eventcenter.handle;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C1146150fp4;
import X.C337620D5h;
import X.C352810Dlc;
import android.content.Context;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS328S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SelfTTPayFunction extends AbsASyncHandleFunction {
    public final Context LIZ;
    public final BuyNowViewModel LIZIZ;

    public SelfTTPayFunction(Context context, BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = context;
        this.LIZIZ = viewModel;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        JSONObject jSONObjectAnyToJSONObject;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        BuyNowLog.LIZLLL("selfTTPay", "selfTTPay starts");
        Object objLJJII = input.LJJII();
        Boolean boolValueOf = null;
        if (objLJJII != null) {
            try {
                if (objLJJII instanceof String) {
                    jSONObjectAnyToJSONObject = new JSONObject((String) objLJJII);
                } else {
                    jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), objLJJII);
                    if (jSONObjectAnyToJSONObject != null) {
                    }
                }
                String strOptString = jSONObjectAnyToJSONObject.optString("tt_pay_params");
                if (strOptString != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(strOptString);
                        if (jSONObject.length() != 0) {
                            Object objLJJIFFI = input.LJJIFFI("success_code", Reflection.getOrCreateKotlinClass(List.class));
                            if (!(objLJJIFFI instanceof List)) {
                                objLJJIFFI = null;
                            }
                            List list = (List) objLJJIFFI;
                            if (list instanceof List) {
                                if (list != null) {
                                    boolValueOf = Boolean.valueOf(list.isEmpty());
                                }
                            } else {
                                list = null;
                            }
                            if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                                C352810Dlc.LIZLLL(this.LIZIZ.c, "selfTTPay", "success_code is empty", input);
                            }
                            BuyNowLog.LIZLLL("selfTTPay", "ttPay starts");
                            C1146150fp4.LIZ(this.LIZ, jSONObject, new ALambdaS328S0300000_7(input, (C0E62) list, (List<Integer>) chainNextCallback, (Function1<? super C0E66, Unit>) 3));
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.eve.han3.SelfTTPayFunction", "oexeas", "java/lang/Exception", ProfileManager.VERSION);
                        BuyNowLog.LIZLLL("selfTTPay", "error transforming tt_pay_params to JSONObject");
                        C352810Dlc.LIZLLL(this.LIZIZ.c, "selfTTPay", "tt_pay_paramserror when transform yata fields to JSON", input);
                        return;
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.buy.eve.han3.SelfTTPayFunction", "oexeas", "java/lang/Exception", ProfileManager.VERSION);
                BuyNowLog.LIZLLL("selfTTPay", "error transforming fields to JSONObject");
                C352810Dlc.LIZLLL(this.LIZIZ.c, "selfTTPay", "fieldserror when transform yata fields to JSON", input);
            }
        }
        BuyNowLog.LIZLLL("selfTTPay", "tt_pay_params is nullOrEmpty");
        C352810Dlc.LIZLLL(this.LIZIZ.c, "selfTTPay", "tt_pay_params is empty", input);
        chainNextCallback.invoke(C0E67.LIZ(false, false, "tt_pay_params is empty", null, null, 57));
    }
}
