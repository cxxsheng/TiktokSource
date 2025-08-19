package kotlin.jvm.internal;

import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS115S1000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ALambdaS102S1000000_1 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        return new JSONObject(aLambdaS102S1000000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        return new JSONObject(aLambdaS102S1000000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        return CommonFeedServiceImpl.LJJJ().LIZ().LIZIZ(aLambdaS102S1000000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_type", aLambdaS102S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bridge_name", aLambdaS102S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Add backup btm params to event(");
        sb.append(aLambdaS102S1000000_1.s0);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 12304);
        sb.append(aLambdaS102S1000000_1.s0);
        sb.append("】--------------------------------------------------------------------");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS102S1000000_1.s0);
        sb.append("_sync_msg");
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), aLambdaS102S1000000_1.s0, null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsonArray.toString().length: ");
        sb.append(aLambdaS102S1000000_1.s0.length());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS102S1000000_1.s0);
        sb.append(" has been force dismissed");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopViewManager dismisses the popview whose Registry is ");
        sb.append(aLambdaS102S1000000_1.s0);
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECBackViewMethod$openSchema$1$onSuccess$1_invoke");
        final String str = aLambdaS102S1000000_1.s0;
        return Boolean.valueOf(transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.jsb.ECBackViewMethod$openSchema$1$onSuccess$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMExtKt.LJIJJLI(new ALambdaS115S1000000_20(str, 2), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                        Exception e = exc;
                        Intrinsics.checkNotNullParameter(e, "e");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return Unit.INSTANCE;
                    }
                });
            }
        }, 500L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS102S1000000_1 aLambdaS102S1000000_1) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECMallBackView$openSchemaWithStep$1$onSuccess$1_invoke");
        final String str = aLambdaS102S1000000_1.s0;
        return Boolean.valueOf(transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.view.ECMallBackView$openSchemaWithStep$1$onSuccess$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMExtKt.LJIJJLI(new ALambdaS115S1000000_20(str, 3), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                        Exception e = exc;
                        Intrinsics.checkNotNullParameter(e, "e");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return Unit.INSTANCE;
                    }
                });
            }
        }, 500L));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1000000_1(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
