package com.ss.android.ugc.aweme.enterprise.util;

import X.C01Z8;
import Y.AConsumerS114S0100000_27;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.enterprise.profile.EnterpriseWeChatBindInfoApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class EnterpriseBottomGuideUtil {
    public static final CompositeDisposable LIZ = new CompositeDisposable();

    public static String LIZIZ(String str) {
        String queryParameter;
        if (str == null) {
            return "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "https", false, 2, null)) {
            String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme", false, 2, null) || (queryParameter = Uri.parse(str).getQueryParameter("url")) == null) {
            return "";
        }
        String string2 = Uri.parse(queryParameter).buildUpon().clearQuery().build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static void LIZ(Context context, String str, Function1 function1) {
        String weChatBindPage;
        if (context == null || str == null) {
            return;
        }
        try {
            weChatBindPage = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getWeChatBindPage();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.uti.ent74", "enaopbotgufowecha3", "java/lang/Exception", ProfileManager.VERSION);
            weChatBindPage = "";
        }
        if (!Intrinsics.areEqual(LIZIZ(weChatBindPage), LIZIZ(str))) {
            if (function1 != null) {
                function1.invoke(str);
            }
        } else {
            EnterpriseWeChatBindInfoApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(EnterpriseWeChatBindInfoApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            LIZ.add(((EnterpriseWeChatBindInfoApi) objCreate).getWeChatBindResponse().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).timeout(600L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS91S1200000_9(context, (Context) function1, (Function1<? super String, Unit>) str, (String) 3), 37), new AConsumerS114S0100000_27((Function1) new ALambdaS888S0100000_4(context, 191), 37)));
        }
    }
}
