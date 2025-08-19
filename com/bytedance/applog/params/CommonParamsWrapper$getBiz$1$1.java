package com.bytedance.applog.params;

import X.C21668519kO;
import X.InterfaceC1152120fyh;
import Y.ARunnableS381S0100000_45;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.applog.params.lifecycle.LifecycleValueObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class CommonParamsWrapper$getBiz$1$1 implements InterfaceC1152120fyh {
    public final /* synthetic */ CommonParamsWrapper LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // X.InterfaceC1152120fyh
    public final void clear() {
        LIZIZ(new Object[0]);
        CommonParamsWrapper commonParamsWrapper = this.LIZ;
        commonParamsWrapper.nativeBizClear(commonParamsWrapper.LIZ, this.LIZIZ);
        C21668519kO.LJIJJ().LJIIL(this.LIZ.LIZIZ, "biz:{} clear params success!", this.LIZIZ);
    }

    @Override // X.InterfaceC1152120fyh
    public final void LIZIZ(final String configJsonArray) {
        Intrinsics.checkNotNullParameter(configJsonArray, "configJsonArray");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.applog.params.CommonParamsWrapper$getBiz$1$1$setRuleConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CommonParamsWrapper$getBiz$1$1 commonParamsWrapper$getBiz$1$1 = this.this$0;
                String str = configJsonArray;
                commonParamsWrapper$getBiz$1$1.LIZ.LJFF.LIZIZ(new Object[0]);
                if (str.length() == 0) {
                    C21668519kO.LJIJJ().LJIIJJI(commonParamsWrapper$getBiz$1$1.LIZ.LIZIZ, "biz:{} setRuleConfig json empty!", commonParamsWrapper$getBiz$1$1.LIZIZ);
                } else if (StringsKt__StringsJVMKt.startsWith$default(str, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, "]", false, 2, null)) {
                    CommonParamsWrapper commonParamsWrapper = commonParamsWrapper$getBiz$1$1.LIZ;
                    commonParamsWrapper.nativeSetRuleConfig(commonParamsWrapper.LIZ, commonParamsWrapper$getBiz$1$1.LIZIZ, str);
                    commonParamsWrapper$getBiz$1$1.LIZ.LIZJ.set(false);
                    C21668519kO.LJIJJ().LJIIL(commonParamsWrapper$getBiz$1$1.LIZ.LIZIZ, "biz:{} setRuleConfig: {} success!", commonParamsWrapper$getBiz$1$1.LIZIZ, str);
                } else {
                    C21668519kO.LJIJJ().LJIIJJI(commonParamsWrapper$getBiz$1$1.LIZ.LIZIZ, "biz:{} setRuleConfig json: {} is invalid (not a json array)!", commonParamsWrapper$getBiz$1$1.LIZIZ, str);
                }
                return Unit.INSTANCE;
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new ARunnableS381S0100000_45(function0, 1));
        } else {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1152120fyh
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.LIZJ.get()) {
            return null;
        }
        boolean z = false;
        LIZIZ(new Object[0]);
        CommonParamsWrapper commonParamsWrapper = this.LIZ;
        String strNativeBizGet = commonParamsWrapper.nativeBizGet(commonParamsWrapper.LIZ, this.LIZIZ, key);
        if (strNativeBizGet != null) {
            if (strNativeBizGet.length() > 0) {
                z = true;
            }
            if (z) {
                try {
                    return new JSONObject(strNativeBizGet).opt(key);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.app1.par2.CommonParamsWrapper$getBiz$1$1", "g", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC1152120fyh
    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.LIZJ.get()) {
            return;
        }
        LIZIZ(new Object[0]);
        CommonParamsWrapper commonParamsWrapper = this.LIZ;
        commonParamsWrapper.nativeBizRemove(commonParamsWrapper.LIZ, this.LIZIZ, key);
        ConcurrentHashMap<String, LifecycleValueObserver> concurrentHashMap = this.LIZ.LJ.get(this.LIZIZ);
        if (concurrentHashMap != null) {
            LifecycleValueObserver lifecycleValueObserver = concurrentHashMap.get(key);
            if (lifecycleValueObserver != null) {
                lifecycleValueObserver.destroy();
            }
            concurrentHashMap.remove(key);
        }
        C21668519kO.LJIJJ().LJIIL(this.LIZ.LIZIZ, "biz:{} removed param:{} success!", this.LIZIZ, key);
    }

    public CommonParamsWrapper$getBiz$1$1(CommonParamsWrapper commonParamsWrapper, String str) {
        this.LIZ = commonParamsWrapper;
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC1152120fyh
    public final void LIZ(String key, Object value) throws JSONException {
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map context = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(context, "context");
        remove(key);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(key, value);
        LIZIZ(new Object[0]);
        if (!context.isEmpty()) {
            jSONObject = new JSONObject(context);
        } else {
            jSONObject = null;
        }
        CommonParamsWrapper commonParamsWrapper = this.LIZ;
        String str = commonParamsWrapper.LIZ;
        String str2 = this.LIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "json.toString()");
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        commonParamsWrapper.nativeBizSet(str, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.LIZ.LIZJ.set(false);
        C21668519kO.LJIJJ().LJIIL(this.LIZ.LIZIZ, "biz:{} add param:{} success!", this.LIZIZ, key);
    }
}
