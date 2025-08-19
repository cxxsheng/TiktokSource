package com.ss.android.ugc.aweme.account.web.jsbridge;

import X.C0VIV;
import X.C2358661HEn;
import X.InterfaceC799770VIu;
import Y.ACallableS114S0200000_19;
import android.content.Context;
import android.os.Bundle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.web.jsbridge.LocalPhoneNoMethod;
import java.lang.ref.WeakReference;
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
public final class LocalPhoneNoMethod implements IJavaMethod {
    public final IESJsBridge a;
    public final Lazy b;
    public C2358661HEn c;
    public CountDownLatch d;
    public JsResponseBody e;
    public final Lazy f;

    public static final class JsResponseBody {
        public String LIZIZ;
        public volatile int LJ;
        public volatile int LJFF;
        public volatile int LJI;
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(86));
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

    public final InterfaceC799770VIu LIZ() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC799770VIu) value;
    }

    public LocalPhoneNoMethod(WeakReference<Context> contextRef, IESJsBridge iesJsBridge) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        this.a = iesJsBridge;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(349));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(34));
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        String carrier;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        int iIntValue;
        Integer numLIZ;
        Integer numLIZ2;
        Intrinsics.checkNotNullParameter(jsMsg, "jsMsg");
        int iIntValue2 = 0;
        jsMsg.needCallback = false;
        JsResponseBody jsResponseBody = new JsResponseBody();
        this.e = jsResponseBody;
        InterfaceC799770VIu interfaceC799770VIuLIZ = LIZ();
        if (interfaceC799770VIuLIZ == null || (carrier = interfaceC799770VIuLIZ.getCarrier()) == null) {
            carrier = "";
        }
        jsResponseBody.LIZIZ = carrier;
        JsResponseBody jsResponseBody2 = this.e;
        C2358661HEn c2358661HEn = null;
        if (jsResponseBody2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
            jsResponseBody2 = null;
        }
        jsResponseBody2.LJI = LIZ().LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from: ");
        JsResponseBody jsResponseBody3 = this.e;
        if (jsResponseBody3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
            jsResponseBody3 = null;
        }
        sb.append(jsResponseBody3.LIZ());
        StringBuilderCache.release(sb);
        Object objFromJson = GsonProtectorUtils.fromJson((Gson) this.f.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsMsg.params), (Class<Object>) C2358661HEn.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        C2358661HEn c2358661HEn2 = (C2358661HEn) objFromJson;
        JsResponseBody jsResponseBody4 = this.e;
        if (jsResponseBody4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
            jsResponseBody4 = null;
        }
        if ((c2358661HEn2.LIZ() != null && (((numLIZ = c2358661HEn2.LIZ()) == null || numLIZ.intValue() != 1) && ((numLIZ2 = c2358661HEn2.LIZ()) == null || numLIZ2.intValue() != 0))) || (c2358661HEn2.LIZIZ() != null && (((numLIZIZ = c2358661HEn2.LIZIZ()) == null || numLIZIZ.intValue() != 1) && ((numLIZIZ2 = c2358661HEn2.LIZIZ()) == null || numLIZIZ2.intValue() != 0)))) {
            c2358661HEn2.LIZJ(0);
            c2358661HEn2.LIZLLL(0);
            jsResponseBody4.LIZLLL = 0;
        }
        this.c = c2358661HEn2;
        Integer numLIZ3 = c2358661HEn2.LIZ();
        if (numLIZ3 != null) {
            iIntValue = numLIZ3.intValue();
        } else {
            iIntValue = 0;
        }
        C2358661HEn c2358661HEn3 = this.c;
        if (c2358661HEn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsParams");
            c2358661HEn3 = null;
        }
        Integer numLIZIZ3 = c2358661HEn3.LIZIZ();
        if (numLIZIZ3 != null) {
            iIntValue2 = numLIZIZ3.intValue();
        }
        this.d = new CountDownLatch(iIntValue + iIntValue2);
        C2358661HEn c2358661HEn4 = this.c;
        if (c2358661HEn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsParams");
            c2358661HEn4 = null;
        }
        Integer numLIZ4 = c2358661HEn4.LIZ();
        if (numLIZ4 != null && 1 == numLIZ4.intValue()) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LIZ().LJI(new C0VIV() { // from class: X.1HEk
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
        C2358661HEn c2358661HEn5 = this.c;
        if (c2358661HEn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsParams");
        } else {
            c2358661HEn = c2358661HEn5;
        }
        Integer numLIZIZ4 = c2358661HEn.LIZIZ();
        if (numLIZIZ4 != null && 1 == numLIZIZ4.intValue()) {
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            LIZ().LJ(new C0VIV() { // from class: X.1HEj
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
        Task.callInBackground(new ACallableS114S0200000_19(jsMsg, this, 4));
    }
}
