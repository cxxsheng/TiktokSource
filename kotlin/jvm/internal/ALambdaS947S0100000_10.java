package kotlin.jvm.internal;

import X.C0HDB;
import X.C0IIW;
import X.C0IIX;
import X.C0IIZ;
import X.C1F6D;
import X.C2305421F5t;
import X.C468330IIa;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import com.bytedance.android.shopping.anchorv4.helper.shot.ECScreenshotWatcher;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.services.BaseSCXService;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ALambdaS947S0100000_10 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS947S0100000_10(C468330IIa c468330IIa, int i) {
        super(2);
        this.$t = i;
        this.l0 = c468330IIa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS947S0100000_10(Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS947S0100000_10(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS947S0100000_10(BaseSCXService baseSCXService, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseSCXService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS947S0100000_10(Application application, int i) {
        super(2);
        this.$t = i;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS947S0100000_10(ECScreenshotWatcher eCScreenshotWatcher, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCScreenshotWatcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS947S0100000_10 aLambdaS947S0100000_10, Object obj, Object obj2) {
        ((ECScreenshotWatcher) aLambdaS947S0100000_10.l0).LIZJ(((Number) obj).longValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS947S0100000_10 aLambdaS947S0100000_10, Object obj, Object obj2) {
        ((ECScreenshotWatcher) aLambdaS947S0100000_10.l0).LIZJ(((Number) obj).longValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS947S0100000_10 aLambdaS947S0100000_10, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Notification notification = (Notification) obj2;
        Intrinsics.checkNotNullParameter(notification, "notification");
        ((BaseSCXService) aLambdaS947S0100000_10.l0).startForeground(iIntValue, notification);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS947S0100000_10 aLambdaS947S0100000_10, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C0HDB.LIZIZ((Activity) aLambdaS947S0100000_10.l0);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS947S0100000_10 aLambdaS947S0100000_10, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FactoryPermissionUtils.openSettingActivity((Context) aLambdaS947S0100000_10.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS947S0100000_10 aLambdaS947S0100000_10, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Application context = (Application) aLambdaS947S0100000_10.l0;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String stackTraceString = Log.getStackTraceString(tr);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(tr)");
        toastUtils.showToast(context, stackTraceString, 1);
        return tr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS947S0100000_10 aLambdaS947S0100000_10, Object obj, Object obj2) {
        Integer numValueOf;
        C0IIX c0iix = (C0IIX) obj;
        C0IIW c0iiw = (C0IIW) obj2;
        C0IIZ<C2305421F5t> c0iiz = null;
        if (c0iix != null) {
            C468330IIa c468330IIa = (C468330IIa) aLambdaS947S0100000_10.l0;
            Throwable th = new Throwable(c0iix.LIZ);
            c468330IIa.getClass();
            C0IIZ<C2305421F5t> c0iiz2 = c468330IIa.LIZ;
            if (c0iiz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
            } else {
                c0iiz = c0iiz2;
            }
            c0iiz.onError(th);
        } else if (c0iiw != null && c0iiw.LIZ == 200) {
            C468330IIa c468330IIa2 = (C468330IIa) aLambdaS947S0100000_10.l0;
            Intrinsics.checkNotNull(c0iiw);
            Object obj3 = c0iiw.LIZJ;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type org.json.JSONObject{ com.bytedance.salamander.bdfoundation.InterfaceBasicTypeKt.SLJSONObject }");
            JSONObject body = (JSONObject) obj3;
            Map<String, String> responseHeader = c0iiw.LIZIZ;
            c468330IIa2.getClass();
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
            C2305421F5t c2305421F5t = new C2305421F5t(C1F6D.LJII(body, "redirect_rules"), C1F6D.LJII(body, "common_config"), responseHeader.get("x-gecko-proxy-pkgid"), System.currentTimeMillis());
            C0IIZ<C2305421F5t> c0iiz3 = c468330IIa2.LIZ;
            if (c0iiz3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
            } else {
                c0iiz = c0iiz3;
            }
            c0iiz.LIZ(c2305421F5t);
        } else {
            C468330IIa c468330IIa3 = (C468330IIa) aLambdaS947S0100000_10.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CDN Request Error,code:");
            if (c0iiw != null) {
                numValueOf = Integer.valueOf(c0iiw.LIZ);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            Throwable th2 = new Throwable(StringBuilderCache.release(sb));
            c468330IIa3.getClass();
            C0IIZ<C2305421F5t> c0iiz4 = c468330IIa3.LIZ;
            if (c0iiz4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
            } else {
                c0iiz = c0iiz4;
            }
            c0iiz.onError(th2);
        }
        return Unit.INSTANCE;
    }
}
