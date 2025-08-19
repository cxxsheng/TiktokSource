package com.bytedance.im.mangguo.answer;

import X.C1745020vOz;
import X.C522410KUa;
import X.C533360Kp9;
import X.C533370KpA;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes5.dex */
public final class FlowBackResultPageRoute implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public final Object open(Context context, String str, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Long lValueOf;
        Integer intOrNull;
        String string6;
        String string7;
        String string8;
        Long lValueOf2 = null;
        if (bundle != null) {
            string = bundle.getString("sec_exercise_user_id");
        } else {
            string = null;
        }
        if (bundle != null) {
            string2 = bundle.getString("sec_exercise_id");
        } else {
            string2 = null;
        }
        if (bundle != null) {
            string3 = bundle.getString("sec_answer_user_id");
        } else {
            string3 = null;
        }
        if (bundle != null) {
            string4 = bundle.getString("sec_exercise_answer_id");
        } else {
            string4 = null;
        }
        if (bundle != null) {
            string5 = bundle.getString("reflow_cid");
        } else {
            string5 = null;
        }
        if (bundle != null && (string8 = bundle.getString("conversation_short_id")) != null) {
            lValueOf = Long.valueOf(C522410KUa.LJ(string8));
        } else {
            lValueOf = null;
        }
        if (bundle != null && (string7 = bundle.getString("conversation_type")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string7);
        } else {
            intOrNull = null;
        }
        if (bundle != null && (string6 = bundle.getString("server_msg_id")) != null) {
            lValueOf2 = Long.valueOf(C522410KUa.LJ(string6));
        }
        C533360Kp9 c533360Kp9 = new C533360Kp9(string2, string, string3, string4, 2, string5, lValueOf, intOrNull, lValueOf2, Boolean.TRUE);
        try {
            C533370KpA.LIZ(c533360Kp9).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(bundle, c533360Kp9, 12), 8), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(108), 8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.flo29", "op", "java/lang/Exception", ProfileManager.VERSION);
            C1745020vOz.LJIIIIZZ(PlatformAbility.LIZIZ.getApplication().getApplicationContext(), "网络错误，请稍后重试", 0, 12);
        }
        return Boolean.TRUE;
    }
}
