package com.ss.android.ugc.aweme.bullet.bridge.ad;

import X.AbstractC1506330pC0;
import X.C0VIV;
import X.C2358551HEc;
import X.InterfaceC537170KvI;
import X.InterfaceC799770VIu;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.bullet.bridge.ad.LocalPhoneNoMethod;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LocalPhoneNoMethod extends AbstractC1506330pC0 {
    public final String a;
    public final Lazy b;
    public C2358551HEc c;
    public CountDownLatch d;
    public JsResponseBody e;
    public final Lazy f;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    public static final class JsResponseBody {
        public String LIZIZ;
        public volatile int LJ;
        public volatile int LJFF;
        public volatile int LJI;
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(96));
        public String LIZJ = "";
        public volatile int LIZLLL = 1;

        public final String LIZ() {
            String str = this.LIZIZ;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("from");
            return null;
        }

        public final JSONObject LIZIZ() {
            return (JSONObject) this.LIZ.getValue();
        }
    }

    public final InterfaceC799770VIu LIZIZ() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC799770VIu) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalPhoneNoMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "localPhoneNo";
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(390));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(108));
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        String carrier;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        int iIntValue;
        Integer numLIZ;
        Integer numLIZ2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JsResponseBody jsResponseBody = new JsResponseBody();
        this.e = jsResponseBody;
        InterfaceC799770VIu interfaceC799770VIuLIZIZ = LIZIZ();
        if (interfaceC799770VIuLIZIZ == null || (carrier = interfaceC799770VIuLIZIZ.getCarrier()) == null) {
            carrier = "";
        }
        jsResponseBody.LIZIZ = carrier;
        JsResponseBody jsResponseBody2 = this.e;
        C2358551HEc c2358551HEc = null;
        if (jsResponseBody2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
            jsResponseBody2 = null;
        }
        jsResponseBody2.LJI = LIZIZ().LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from: ");
        JsResponseBody jsResponseBody3 = this.e;
        if (jsResponseBody3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
            jsResponseBody3 = null;
        }
        sb.append(jsResponseBody3.LIZ());
        StringBuilderCache.release(sb);
        Object objFromJson = GsonProtectorUtils.fromJson((Gson) this.f.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), (Class<Object>) C2358551HEc.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        C2358551HEc c2358551HEc2 = (C2358551HEc) objFromJson;
        JsResponseBody jsResponseBody4 = this.e;
        if (jsResponseBody4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
            jsResponseBody4 = null;
        }
        int iIntValue2 = 0;
        if ((c2358551HEc2.LIZ() != null && (((numLIZ = c2358551HEc2.LIZ()) == null || numLIZ.intValue() != 1) && ((numLIZ2 = c2358551HEc2.LIZ()) == null || numLIZ2.intValue() != 0))) || (c2358551HEc2.LIZIZ() != null && (((numLIZIZ = c2358551HEc2.LIZIZ()) == null || numLIZIZ.intValue() != 1) && ((numLIZIZ2 = c2358551HEc2.LIZIZ()) == null || numLIZIZ2.intValue() != 0)))) {
            c2358551HEc2.LIZJ(0);
            c2358551HEc2.LIZLLL(0);
            jsResponseBody4.LIZLLL = 0;
        }
        this.c = c2358551HEc2;
        Integer numLIZ3 = c2358551HEc2.LIZ();
        if (numLIZ3 != null) {
            iIntValue = numLIZ3.intValue();
        } else {
            iIntValue = 0;
        }
        C2358551HEc c2358551HEc3 = this.c;
        if (c2358551HEc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsParams");
            c2358551HEc3 = null;
        }
        Integer numLIZIZ3 = c2358551HEc3.LIZIZ();
        if (numLIZIZ3 != null) {
            iIntValue2 = numLIZIZ3.intValue();
        }
        this.d = new CountDownLatch(iIntValue + iIntValue2);
        C2358551HEc c2358551HEc4 = this.c;
        if (c2358551HEc4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsParams");
            c2358551HEc4 = null;
        }
        Integer numLIZ4 = c2358551HEc4.LIZ();
        if (numLIZ4 != null && 1 == numLIZ4.intValue()) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LIZIZ().LJI(new C0VIV() { // from class: X.1HEe
                @Override // X.C0VIV
                public final void LJ(C0V1C c0v1c) {
                    int iIntValue3;
                    String str;
                    String str2;
                    String str3;
                    Integer intOrNull;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        return;
                    }
                    booleanRef2.element = true;
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody5 = this.e;
                    CountDownLatch countDownLatch = null;
                    if (jsResponseBody5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody5 = null;
                    }
                    jsResponseBody5.LIZLLL = 0;
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody6 = this.e;
                    if (jsResponseBody6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody6 = null;
                    }
                    if (c0v1c != null && (str3 = c0v1c.LIZJ) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                        iIntValue3 = intOrNull.intValue();
                    } else {
                        iIntValue3 = -1;
                    }
                    jsResponseBody6.LJFF = iIntValue3;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("phoneNumber onError：");
                    if (c0v1c != null) {
                        str = c0v1c.LIZJ;
                    } else {
                        str = null;
                    }
                    sb2.append(str);
                    sb2.append(" + ");
                    if (c0v1c != null) {
                        str2 = c0v1c.LIZLLL;
                    } else {
                        str2 = null;
                    }
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    CountDownLatch countDownLatch2 = this.d;
                    if (countDownLatch2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                    } else {
                        countDownLatch = countDownLatch2;
                    }
                    countDownLatch.countDown();
                }

                @Override // X.C0VIV
                public final void LIZ(Bundle bundle) throws JSONException {
                    String string;
                    boolean z;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        return;
                    }
                    booleanRef2.element = true;
                    CountDownLatch countDownLatch = null;
                    if (bundle != null) {
                        string = bundle.getString("security_phone");
                    } else {
                        string = null;
                    }
                    if (string != null && string.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        LocalPhoneNoMethod.JsResponseBody jsResponseBody5 = this.e;
                        if (jsResponseBody5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                            jsResponseBody5 = null;
                        }
                        jsResponseBody5.LIZLLL = 0;
                    } else {
                        LocalPhoneNoMethod.JsResponseBody jsResponseBody6 = this.e;
                        if (jsResponseBody6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                            jsResponseBody6 = null;
                        }
                        jsResponseBody6.LIZIZ().put("phoneMask", string);
                    }
                    if (bundle != null) {
                        String string2 = bundle.getString("carrier_from");
                        if (string2 != null) {
                            LocalPhoneNoMethod localPhoneNoMethod = this;
                            if (string2.length() != 0) {
                                LocalPhoneNoMethod.JsResponseBody jsResponseBody7 = localPhoneNoMethod.e;
                                if (jsResponseBody7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                                    jsResponseBody7 = null;
                                }
                                jsResponseBody7.getClass();
                                jsResponseBody7.LIZIZ = string2;
                            }
                        }
                        String string3 = bundle.getString("carrier_app_id");
                        if (string3 != null) {
                            LocalPhoneNoMethod localPhoneNoMethod2 = this;
                            if (string3.length() != 0) {
                                LocalPhoneNoMethod.JsResponseBody jsResponseBody8 = localPhoneNoMethod2.e;
                                if (jsResponseBody8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                                    jsResponseBody8 = null;
                                }
                                jsResponseBody8.getClass();
                                jsResponseBody8.LIZJ = string3;
                            }
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("from：");
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody9 = this.e;
                    if (jsResponseBody9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody9 = null;
                    }
                    sb2.append(jsResponseBody9.LIZ());
                    sb2.append("，provideAppId：");
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody10 = this.e;
                    if (jsResponseBody10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody10 = null;
                    }
                    sb2.append(jsResponseBody10.LIZJ);
                    StringBuilderCache.release(sb2);
                    CountDownLatch countDownLatch2 = this.d;
                    if (countDownLatch2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                    } else {
                        countDownLatch = countDownLatch2;
                    }
                    countDownLatch.countDown();
                }
            });
        }
        C2358551HEc c2358551HEc5 = this.c;
        if (c2358551HEc5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsParams");
        } else {
            c2358551HEc = c2358551HEc5;
        }
        Integer numLIZIZ4 = c2358551HEc.LIZIZ();
        if (numLIZIZ4 != null && 1 == numLIZIZ4.intValue()) {
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            LIZIZ().LJ(new C0VIV() { // from class: X.1HEf
                @Override // X.C0VIV
                public final void LJ(C0V1C c0v1c) {
                    int iIntValue3;
                    String str;
                    String str2;
                    String str3;
                    Integer intOrNull;
                    Ref.BooleanRef booleanRef3 = booleanRef2;
                    if (booleanRef3.element) {
                        return;
                    }
                    booleanRef3.element = true;
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody5 = this.e;
                    CountDownLatch countDownLatch = null;
                    if (jsResponseBody5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody5 = null;
                    }
                    jsResponseBody5.LIZLLL = 0;
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody6 = this.e;
                    if (jsResponseBody6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody6 = null;
                    }
                    if (c0v1c != null && (str3 = c0v1c.LIZJ) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                        iIntValue3 = intOrNull.intValue();
                    } else {
                        iIntValue3 = -1;
                    }
                    jsResponseBody6.LJ = iIntValue3;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Token onError：");
                    if (c0v1c != null) {
                        str = c0v1c.LIZJ;
                    } else {
                        str = null;
                    }
                    sb2.append(str);
                    sb2.append(" + ");
                    if (c0v1c != null) {
                        str2 = c0v1c.LIZLLL;
                    } else {
                        str2 = null;
                    }
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    CountDownLatch countDownLatch2 = this.d;
                    if (countDownLatch2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                    } else {
                        countDownLatch = countDownLatch2;
                    }
                    countDownLatch.countDown();
                }

                @Override // X.C0VIV
                public final void LIZ(Bundle bundle) throws JSONException {
                    String string;
                    boolean z;
                    Ref.BooleanRef booleanRef3 = booleanRef2;
                    if (booleanRef3.element) {
                        return;
                    }
                    booleanRef3.element = true;
                    CountDownLatch countDownLatch = null;
                    if (bundle != null) {
                        string = bundle.getString("access_token");
                    } else {
                        string = null;
                    }
                    if (string != null && string.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        LocalPhoneNoMethod.JsResponseBody jsResponseBody5 = this.e;
                        if (jsResponseBody5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                            jsResponseBody5 = null;
                        }
                        jsResponseBody5.LIZLLL = 0;
                    } else {
                        LocalPhoneNoMethod.JsResponseBody jsResponseBody6 = this.e;
                        if (jsResponseBody6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                            jsResponseBody6 = null;
                        }
                        jsResponseBody6.LIZIZ().put("verifyToken", string);
                    }
                    if (bundle != null) {
                        String string2 = bundle.getString("carrier_from");
                        if (string2 != null) {
                            LocalPhoneNoMethod localPhoneNoMethod = this;
                            if (string2.length() != 0) {
                                LocalPhoneNoMethod.JsResponseBody jsResponseBody7 = localPhoneNoMethod.e;
                                if (jsResponseBody7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                                    jsResponseBody7 = null;
                                }
                                jsResponseBody7.getClass();
                                jsResponseBody7.LIZIZ = string2;
                            }
                        }
                        String string3 = bundle.getString("carrier_app_id");
                        if (string3 != null) {
                            LocalPhoneNoMethod localPhoneNoMethod2 = this;
                            if (string3.length() != 0) {
                                LocalPhoneNoMethod.JsResponseBody jsResponseBody8 = localPhoneNoMethod2.e;
                                if (jsResponseBody8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                                    jsResponseBody8 = null;
                                }
                                jsResponseBody8.getClass();
                                jsResponseBody8.LIZJ = string3;
                            }
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("from：");
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody9 = this.e;
                    if (jsResponseBody9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody9 = null;
                    }
                    sb2.append(jsResponseBody9.LIZ());
                    sb2.append("，provideAppId：");
                    LocalPhoneNoMethod.JsResponseBody jsResponseBody10 = this.e;
                    if (jsResponseBody10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                        jsResponseBody10 = null;
                    }
                    sb2.append(jsResponseBody10.LIZJ);
                    StringBuilderCache.release(sb2);
                    CountDownLatch countDownLatch2 = this.d;
                    if (countDownLatch2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                    } else {
                        countDownLatch = countDownLatch2;
                    }
                    countDownLatch.countDown();
                }
            });
        }
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1DnJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                CountDownLatch countDownLatch = this.d;
                if (countDownLatch == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                    countDownLatch = null;
                }
                countDownLatch.await();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LocalPhoneNoMethod$handle$3_run");
                final InterfaceC537170KvI interfaceC537170KvI = iReturn;
                final LocalPhoneNoMethod localPhoneNoMethod = this;
                transmitHandler.post(new Runnable() { // from class: X.1HEd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZIZ;
                        InterfaceC537170KvI interfaceC537170KvI2 = interfaceC537170KvI;
                        LocalPhoneNoMethod.JsResponseBody jsResponseBody5 = localPhoneNoMethod.e;
                        if (jsResponseBody5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                            jsResponseBody5 = null;
                        }
                        if (jsResponseBody5.LIZLLL == 0) {
                            jSONObjectLIZIZ = new JSONObject();
                            jSONObjectLIZIZ.put("code", jsResponseBody5.LIZLLL);
                            jSONObjectLIZIZ.put("from", jsResponseBody5.LIZ());
                            jSONObjectLIZIZ.put("tokenErrorCode", jsResponseBody5.LJ);
                            jSONObjectLIZIZ.put("maskErrorCode", jsResponseBody5.LJFF);
                            jSONObjectLIZIZ.put("networkType", jsResponseBody5.LJI);
                        } else {
                            jsResponseBody5.LIZIZ().put("code", jsResponseBody5.LIZLLL);
                            jsResponseBody5.LIZIZ().put("from", jsResponseBody5.LIZ());
                            jsResponseBody5.LIZIZ().put("providerAppId", jsResponseBody5.LIZJ);
                            jSONObjectLIZIZ = jsResponseBody5.LIZIZ();
                        }
                        interfaceC537170KvI2.onRawSuccess(jSONObjectLIZIZ);
                    }
                });
            }
        }));
    }
}
