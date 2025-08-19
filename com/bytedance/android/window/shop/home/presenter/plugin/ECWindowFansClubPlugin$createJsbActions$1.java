package com.bytedance.android.window.shop.home.presenter.plugin;

import android.content.SharedPreferences;
import com.android.ttcjpaysdk.base.ktextension.SharedPrefExtKt;
import com.bytedance.android.ec.window.base.shop.ECWindowBubblePrompt;
import com.bytedance.android.ec.window.base.shop.WindowFansClubBubbleConfig;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.bytedance.ies.utility.SharedPrefHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowFansClubPlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowFansClubPlugin$createJsbActions$1(Object obj) {
        super(1, obj, ECWindowFansClubPlugin.class, "onFansClubRedPackClosed", "onFansClubRedPackClosed(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        String fansClubUrl;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowFansClubPlugin eCWindowFansClubPlugin = (ECWindowFansClubPlugin) this.receiver;
        eCWindowFansClubPlugin.getClass();
        String strOptString = p0.optString("sec_author_id");
        Intrinsics.checkNotNull(strOptString);
        if (!StringsKt__StringsKt.isBlank(strOptString) && Intrinsics.areEqual(strOptString, eCWindowFansClubPlugin.c.i.getSecAuthorId()) && Intrinsics.areEqual(p0.optString("component_type"), "101")) {
            if (((SharedPrefHelper) eCWindowFansClubPlugin.f.getValue()).LJ("window_fans_club_prompt_shown", false)) {
                eCWindowFansClubPlugin.LJIIIIZZ();
                return;
            }
            ECWindowBubblePrompt eCWindowBubblePrompt = new ECWindowBubblePrompt(eCWindowFansClubPlugin.b);
            WindowFansClubInfo fansClubInfo = eCWindowFansClubPlugin.c.i.getFansClubInfo();
            WindowFansClubBubbleConfig fansClubBubbleConfig = null;
            if (fansClubInfo != null) {
                fansClubUrl = fansClubInfo.getFansClubUrl();
            } else {
                fansClubUrl = null;
            }
            WindowFansClubInfo fansClubInfo2 = eCWindowFansClubPlugin.c.i.getFansClubInfo();
            if (fansClubInfo2 != null) {
                fansClubBubbleConfig = fansClubInfo2.getFansClubBubbleConfig();
            }
            eCWindowBubblePrompt.LIZJ(fansClubUrl, fansClubBubbleConfig, eCWindowFansClubPlugin.e, AFLambdaS311S0000000_14.get$arr$(461));
            eCWindowBubblePrompt.LIZIZ(eCWindowFansClubPlugin.e);
            SharedPreferences sharedPreferences = ((SharedPrefHelper) eCWindowFansClubPlugin.f.getValue()).LIZ;
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharePreferences(...)");
            SharedPrefExtKt.edit(sharedPreferences, AFLambdaS368S0000000_14.get$arr$(217));
        }
    }
}
