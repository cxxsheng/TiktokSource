package com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.model;

import X.C1027390cjW;
import X.C1076690e12;
import X.C1076710e14;
import X.C20658715lu;
import X.C20660015m7;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.UpdateFailReason;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ShoppingBeforeShareDataManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String shareContent, final Bundle requestBundle, SharePackage sharePackage, Function2 callBack) {
        JSONObject jSONObjectLJ;
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Intrinsics.checkNotNullParameter(requestBundle, "requestBundle");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        final ALambdaS961S0100000_24 aLambdaS961S0100000_24 = new ALambdaS961S0100000_24(callBack, (Function2<? super UpdateFailReason, ? super String, Unit>) 45);
        C1076710e14 c1076710e14 = new C1076710e14();
        c1076710e14.LIZ(C20658715lu.LIZ(requestBundle));
        c1076710e14.LJI();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String string = requestBundle.getString("bcm_chain");
        int i = requestBundle.getInt("request_page");
        int i2 = requestBundle.getInt("item_type");
        String string2 = requestBundle.getString("marketing_channel", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = requestBundle.getString("item_id", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = requestBundle.getString("schema", "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = requestBundle.getString("channel_id", "");
        String strValueOf = String.valueOf(requestBundle.getInt("channel_type", 0));
        String string6 = requestBundle.getString(MiPushMessage.KEY_EXTRA);
        if (string6 != null) {
            jSONObjectLJ = C1027390cjW.LJ(string6);
        } else {
            jSONObjectLJ = null;
        }
        C1076690e12.LIZ(i, i2, string3, string2, string4, string5, strValueOf, jSONObjectLJ, "", string).subscribe(new Observer<C20660015m7>() { // from class: X.0e16
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                requestBundle.putString(PushMessageHelper.ERROR_TYPE, "net_error");
                requestBundle.putString("error_code", "net_error");
                requestBundle.putString("error_msg", e.getMessage());
                Bundle bundle = requestBundle;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error reason: net error,e.msg:");
                sb.append(e.getMessage());
                bundle.putString("error_log", StringBuilderCache.release(sb));
                requestBundle.putString("status", ProfileManager.VERSION);
                C20658715lu.LIZJ(requestBundle);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Bundle bundle2 = requestBundle;
                bundle2.putString("status", ProfileManager.VERSION);
                C20658715lu.LIZIZ(jCurrentTimeMillis2, bundle2);
                aLambdaS961S0100000_24.invoke(Boolean.FALSE, null);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C20660015m7 c20660015m7) {
                C20660015m7 t2 = c20660015m7;
                Intrinsics.checkNotNullParameter(t2, "t");
                C20658715lu.LIZLLL(requestBundle, t2);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Bundle bundle = requestBundle;
                bundle.putString("status", "0");
                C20658715lu.LIZIZ(jCurrentTimeMillis2, bundle);
                if (t2.LIZJ() == 0) {
                    aLambdaS961S0100000_24.invoke(Boolean.TRUE, t2);
                    return;
                }
                requestBundle.putString(PushMessageHelper.ERROR_TYPE, "server_error");
                requestBundle.putString("error_code", String.valueOf(t2.LIZJ()));
                requestBundle.putString("error_msg", "error_response");
                Bundle bundle2 = requestBundle;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error reason: server error,st:");
                sb.append(t2.LIZJ());
                bundle2.putString("error_log", StringBuilderCache.release(sb));
                requestBundle.putString("status", "0");
                C20658715lu.LIZJ(requestBundle);
                aLambdaS961S0100000_24.invoke(Boolean.FALSE, null);
            }
        });
    }
}
