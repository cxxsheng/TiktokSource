package kotlin.jvm.internal;

import X.C12X6;
import X.C12X8;
import X.C19630811kV;
import X.C19630911kW;
import X.C19631211kZ;
import X.C19674411rX;
import X.C197347123a;
import X.C19806712Us;
import X.InterfaceC19618211iT;
import X.InterfaceC19675511ri;
import android.view.View;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton.CloudPlayButtonWidget;
import com.bytedance.android.live.network.impl.factory.MultiTypeRequestConverterFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.ies.sve_core.PureViewImplDelegate;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.user_export_api.ExportResult;
import io.reactivex.disposables.Disposable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS116S0400000_39 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) {
        InterfaceC19618211iT interfaceC19618211iT = (InterfaceC19618211iT) ((Function1) aLambdaS116S0400000_39.l0).invoke((InterfaceC19675511ri) obj);
        if (interfaceC19618211iT != null) {
            ((Store) aLambdaS116S0400000_39.l2).Yk1((C19674411rX) aLambdaS116S0400000_39.l1, interfaceC19618211iT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) {
        InterfaceC19618211iT interfaceC19618211iT = (InterfaceC19618211iT) ((Function1) aLambdaS116S0400000_39.l0).invoke((InterfaceC19675511ri) obj);
        if (interfaceC19618211iT != null) {
            ((Store) aLambdaS116S0400000_39.l2).Yk1((C19674411rX) aLambdaS116S0400000_39.l1, interfaceC19618211iT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) {
        TypedInput it = (TypedInput) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = (MultiTypeRequestConverterFactory) aLambdaS116S0400000_39.l3;
        Converter<TypedInput, ?> converterResponseBodyConverter = multiTypeRequestConverterFactory.LIZ.responseBodyConverter((Type) aLambdaS116S0400000_39.l2, (Annotation[]) aLambdaS116S0400000_39.l0, (Retrofit) aLambdaS116S0400000_39.l1);
        if (converterResponseBodyConverter != null) {
            return converterResponseBodyConverter.convert(it);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) {
        TypedInput it = (TypedInput) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = (MultiTypeRequestConverterFactory) aLambdaS116S0400000_39.l3;
        Converter<TypedInput, ?> converterResponseBodyConverter = multiTypeRequestConverterFactory.LIZ.responseBodyConverter((Type) aLambdaS116S0400000_39.l2, (Annotation[]) aLambdaS116S0400000_39.l0, (Retrofit) aLambdaS116S0400000_39.l1);
        if (converterResponseBodyConverter != null) {
            return converterResponseBodyConverter.convert(it);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) {
        boolean z;
        C12X6 res = (C12X6) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        HashMap map = (HashMap) aLambdaS116S0400000_39.l1;
        C12X8 c12x8 = (C12X8) aLambdaS116S0400000_39.l3;
        map.put(Scene.SCENE_SERVICE, "music_card");
        map.put("gd_label", c12x8.LIZIZ);
        GuideUseLunaUtils.LJJI(res, map, (C19806712Us) aLambdaS116S0400000_39.l2);
        ExportResult exportResult = res.LIZIZ;
        ExportResult exportResult2 = ExportResult.SUCCEED;
        Function1 function1 = (Function1) aLambdaS116S0400000_39.l0;
        if (function1 != null) {
            if (exportResult == exportResult2) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) {
        boolean z;
        C12X6 res = (C12X6) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        HashMap map = (HashMap) aLambdaS116S0400000_39.l1;
        C12X8 c12x8 = (C12X8) aLambdaS116S0400000_39.l3;
        map.put(Scene.SCENE_SERVICE, "musician_homepage");
        map.put("gd_label", c12x8.LIZIZ);
        GuideUseLunaUtils.LJJI(res, map, (C19806712Us) aLambdaS116S0400000_39.l2);
        ExportResult exportResult = res.LIZIZ;
        ExportResult exportResult2 = ExportResult.SUCCEED;
        Function1 function1 = (Function1) aLambdaS116S0400000_39.l0;
        if (function1 != null) {
            if (exportResult == exportResult2) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) {
        boolean z;
        C12X6 res = (C12X6) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        HashMap map = (HashMap) aLambdaS116S0400000_39.l1;
        C12X8 c12x8 = (C12X8) aLambdaS116S0400000_39.l3;
        map.put(Scene.SCENE_SERVICE, "track");
        map.put("gd_label", c12x8.LIZIZ);
        GuideUseLunaUtils.LJJI(res, map, (C19806712Us) aLambdaS116S0400000_39.l2);
        ExportResult exportResult = res.LIZIZ;
        ExportResult exportResult2 = ExportResult.SUCCEED;
        Function1 function1 = (Function1) aLambdaS116S0400000_39.l0;
        if (function1 != null) {
            if (exportResult == exportResult2) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) throws JSONException {
        String strLJII;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        CloudPlayButtonWidget cloudPlayButtonWidget = (CloudPlayButtonWidget) aLambdaS116S0400000_39.l3;
        C19630911kW c19630911kW = ((C19630811kV) aLambdaS116S0400000_39.l2).LIZIZ;
        if (c19630911kW != null) {
            strLJII = c19630911kW.LJII();
        } else {
            strLJII = null;
        }
        String strKh = cloudPlayButtonWidget.Kh(strLJII, (C19630911kW) aLambdaS116S0400000_39.l1);
        if (strKh == null) {
            strKh = "";
        }
        cloudPlayButtonWidget.sendIntent(new C19631211kZ(strKh));
        if (Intrinsics.areEqual(((Ref.ObjectRef) aLambdaS116S0400000_39.l0).element, ((CloudPlayButtonWidget) aLambdaS116S0400000_39.l3).D) || Intrinsics.areEqual(((Ref.ObjectRef) aLambdaS116S0400000_39.l0).element, ((CloudPlayButtonWidget) aLambdaS116S0400000_39.l3).E)) {
            GamePromoteDetailDialogManager.LIZ.getClass();
            GamePromoteDetailDialogManager.LIZIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS116S0400000_39 aLambdaS116S0400000_39, Object obj) throws JSONException {
        Object objCreateFailure;
        if (((AtomicBoolean) aLambdaS116S0400000_39.l2).compareAndSet(false, true)) {
            JSONObject jSONObjectLJJJJZI = ((CGCoreMonitor) aLambdaS116S0400000_39.l3).a.LJJJJZI();
            StringBuilder sb = new StringBuilder("get xplay param success, xplayParams: ");
            try {
                Result.m1866constructorimpl(jSONObjectLJJJJZI);
                objCreateFailure = jSONObjectLJJJJZI;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.CGCoreMonitor$reportAfterXplayCommonInjected$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            sb.append(objCreateFailure);
            C197347123a.LIZLLL("CGCoreMonitor", sb.toString());
            ((Function1) aLambdaS116S0400000_39.l0).invoke(jSONObjectLJJJJZI);
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS116S0400000_39.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0400000_39(HashMap map, HashMap<String, String> map2, C19806712Us c19806712Us, Function1<? super Boolean, Unit> function1, C12X8 c12x8) {
        super(1);
        this.$t = c12x8;
        this.l1 = map;
        this.l2 = map2;
        this.l0 = c19806712Us;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0400000_39(Function1 function1, Store store, PureViewImplDelegate pureViewImplDelegate, C19674411rX c19674411rX, int i) {
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.l2 = store;
        this.l3 = pureViewImplDelegate;
        this.l1 = c19674411rX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0400000_39(CloudPlayButtonWidget cloudPlayButtonWidget, CloudPlayButtonWidget cloudPlayButtonWidget2, C19630811kV c19630811kV, C19630911kW c19630911kW, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l3 = cloudPlayButtonWidget;
        this.l2 = cloudPlayButtonWidget2;
        this.l1 = c19630811kV;
        this.l0 = c19630911kW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0400000_39(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, CGCoreMonitor cGCoreMonitor, Function1<? super JSONObject, Unit> function1, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = atomicBoolean;
        this.l3 = atomicBoolean2;
        this.l0 = cGCoreMonitor;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0400000_39(MultiTypeRequestConverterFactory multiTypeRequestConverterFactory, Type type, Annotation[] annotationArr, Retrofit retrofit, int i) {
        super(1);
        this.$t = i;
        this.l3 = multiTypeRequestConverterFactory;
        this.l2 = type;
        this.l0 = annotationArr;
        this.l1 = retrofit;
    }
}
