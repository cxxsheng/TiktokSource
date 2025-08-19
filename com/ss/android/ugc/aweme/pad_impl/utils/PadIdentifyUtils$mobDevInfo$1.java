package com.ss.android.ugc.aweme.pad_impl.utils;

import O.O;
import X.C109X;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils$mobDevInfo$1", f = "PadIdentifyUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadIdentifyUtils$mobDevInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isAndroidLibraryPad;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadIdentifyUtils$mobDevInfo$1(boolean z, Continuation<? super PadIdentifyUtils$mobDevInfo$1> continuation) {
        super(2, continuation);
        this.$isAndroidLibraryPad = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadIdentifyUtils$mobDevInfo$1(this.$isAndroidLibraryPad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        int i;
        int i2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            int screenWidth = ScreenUtils.getScreenWidth(applicationContext);
            int screenHeight = ScreenUtils.getScreenHeight(applicationContext);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(screenWidth, screenHeight);
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(screenWidth, screenHeight);
            int iPx2dip = UIUtils.px2dip(applicationContext, iCoerceAtMost);
            int iPx2dip2 = UIUtils.px2dip(applicationContext, iCoerceAtLeast);
            double d = iCoerceAtMost;
            double d2 = iCoerceAtLeast;
            double dSqrt = Math.sqrt(Math.pow(d / applicationContext.getResources().getDisplayMetrics().xdpi, 2.0d) + Math.pow(d2 / applicationContext.getResources().getDisplayMetrics().ydpi, 2.0d));
            try {
                JSONObject jSONObject = new JSONObject();
                boolean z = this.$isAndroidLibraryPad;
                jSONObject.put("screen_width", iCoerceAtMost);
                jSONObject.put("screen_height", iCoerceAtLeast);
                jSONObject.put("screen_width_dp", iPx2dip);
                jSONObject.put("screen_height_dp", iPx2dip2);
                jSONObject.put("aspect_ratio", d / d2);
                jSONObject.put("screen_inch", dSqrt);
                int i3 = 0;
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("in_library", i);
                jSONObject.put("density", Boxing.boxFloat(applicationContext.getResources().getDisplayMetrics().density));
                jSONObject.put("device_brand", Build.BRAND);
                jSONObject.put("device_model", Build.MODEL);
                if (Intrinsics.areEqual(PadIdentifyUtils.LIZJ, Boxing.boxBoolean(true))) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("is_pad", i2);
                if ((applicationContext.getResources().getConfiguration().screenLayout & 15) >= 3) {
                    i3 = 1;
                }
                jSONObject.put("google_is_pad", i3);
                jSONObject.put("build_is_pad", PadIdentifyUtils.LIZIZ() ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_android_device_info", jSONObject, "com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils", "com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils$mobDevInfo$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ut.PadIdentifyUtils$mobDevInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C109X.LIZIZ("PadIdentifyUtils", O.C("mov pad dev info error: ", e.getMessage()));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
