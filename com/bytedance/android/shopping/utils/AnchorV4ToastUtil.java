package com.bytedance.android.shopping.utils;

import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS87S0400000_7;
import kotlin.jvm.internal.ALambdaS89S1200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class AnchorV4ToastUtil {
    public static final AnchorV4ToastUtil LIZ = new AnchorV4ToastUtil();

    public static void LIZIZ(Context context, String str) throws JSONException {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        AnchorV4DataManager.LIZ.getClass();
        builderBuildUpon.appendQueryParameter("identifier", AnchorV4DataManager.LJ);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ECLiveHybridUtil.LIZLLL(context, string, null, false, false);
        ECSPService.INSTANCE.setLong("detail_last_show_add_cart_popup", System.currentTimeMillis());
    }

    public static void LIZJ(Context context, AnchorV4VM anchorV4VM, String str, long j) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (str == null || !(context instanceof Activity)) {
            return;
        }
        long j2 = 0;
        try {
            j2 = ECSPService.INSTANCE.getLong("detail_last_show_add_cart_popup", 0L);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.anc80", "scar1entvi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (System.currentTimeMillis() - j2 > 86400000) {
            Disposable disposableSubscribe = Observable.just(0).delay(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS89S1200000_7(anchorV4VM, context, str, 11), 100));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, anchorV4VM);
        }
    }

    public static void LIZ(AnchorV4ToastUtil anchorV4ToastUtil, Context context, ToastElement toastElement, AnchorV4VM anchorV4VM, Function0 function0, int i) {
        long j;
        Function0 function02 = function0;
        if ((i & 8) != 0) {
            j = 350;
        } else {
            j = 0;
        }
        if ((i & 16) != 0) {
            function02 = null;
        }
        anchorV4ToastUtil.getClass();
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Disposable disposableSubscribe = Observable.just(0).delay(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS87S0400000_7(toastElement, (ToastElement) context, (Context) anchorV4VM, (AnchorV4VM) function02, (Function0<Unit>) 7), 100));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, anchorV4VM);
    }
}
