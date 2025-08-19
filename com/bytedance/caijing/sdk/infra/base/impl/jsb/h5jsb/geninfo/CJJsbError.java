package com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.geninfo;

import com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.ErrorInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes50.dex */
public final class CJJsbError {
    public static final CJJsbError LIZ = new CJJsbError();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(33));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(41));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(25));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(57));

    static {
        AFLambdaS351S0000000_53.get$arr$(70);
        AFLambdaS351S0000000_53.get$arr$(45);
        AFLambdaS351S0000000_53.get$arr$(39);
        AFLambdaS351S0000000_53.get$arr$(89);
        AFLambdaS351S0000000_53.get$arr$(46);
        AFLambdaS351S0000000_53.get$arr$(17);
        AFLambdaS351S0000000_53.get$arr$(88);
        AFLambdaS351S0000000_53.get$arr$(27);
        AFLambdaS351S0000000_53.get$arr$(76);
        AFLambdaS351S0000000_53.get$arr$(38);
        AFLambdaS351S0000000_53.get$arr$(71);
        AFLambdaS351S0000000_53.get$arr$(75);
        AFLambdaS351S0000000_53.get$arr$(44);
        AFLambdaS351S0000000_53.get$arr$(83);
        AFLambdaS351S0000000_53.get$arr$(21);
        AFLambdaS351S0000000_53.get$arr$(48);
        AFLambdaS351S0000000_53.get$arr$(86);
        AFLambdaS351S0000000_53.get$arr$(22);
        AFLambdaS351S0000000_53.get$arr$(55);
        AFLambdaS351S0000000_53.get$arr$(42);
        AFLambdaS351S0000000_53.get$arr$(73);
        AFLambdaS351S0000000_53.get$arr$(59);
        AFLambdaS351S0000000_53.get$arr$(66);
        AFLambdaS351S0000000_53.get$arr$(20);
        AFLambdaS351S0000000_53.get$arr$(85);
        AFLambdaS351S0000000_53.get$arr$(50);
        AFLambdaS351S0000000_53.get$arr$(82);
        AFLambdaS351S0000000_53.get$arr$(18);
        AFLambdaS351S0000000_53.get$arr$(78);
        AFLambdaS351S0000000_53.get$arr$(84);
        AFLambdaS351S0000000_53.get$arr$(69);
        AFLambdaS351S0000000_53.get$arr$(87);
        AFLambdaS351S0000000_53.get$arr$(63);
        AFLambdaS351S0000000_53.get$arr$(52);
        AFLambdaS351S0000000_53.get$arr$(56);
        AFLambdaS351S0000000_53.get$arr$(32);
        AFLambdaS351S0000000_53.get$arr$(40);
        AFLambdaS351S0000000_53.get$arr$(58);
        AFLambdaS351S0000000_53.get$arr$(24);
        AFLambdaS351S0000000_53.get$arr$(68);
        AFLambdaS351S0000000_53.get$arr$(15);
        AFLambdaS351S0000000_53.get$arr$(72);
        AFLambdaS351S0000000_53.get$arr$(29);
        AFLambdaS351S0000000_53.get$arr$(74);
        AFLambdaS351S0000000_53.get$arr$(36);
        AFLambdaS351S0000000_53.get$arr$(60);
        AFLambdaS351S0000000_53.get$arr$(26);
        AFLambdaS351S0000000_53.get$arr$(54);
        AFLambdaS351S0000000_53.get$arr$(61);
        AFLambdaS351S0000000_53.get$arr$(53);
        AFLambdaS351S0000000_53.get$arr$(81);
        AFLambdaS351S0000000_53.get$arr$(62);
        AFLambdaS351S0000000_53.get$arr$(28);
        AFLambdaS351S0000000_53.get$arr$(79);
        AFLambdaS351S0000000_53.get$arr$(19);
        AFLambdaS351S0000000_53.get$arr$(35);
        AFLambdaS351S0000000_53.get$arr$(80);
        AFLambdaS351S0000000_53.get$arr$(49);
        AFLambdaS351S0000000_53.get$arr$(23);
        AFLambdaS351S0000000_53.get$arr$(37);
        AFLambdaS351S0000000_53.get$arr$(30);
        AFLambdaS351S0000000_53.get$arr$(34);
        AFLambdaS351S0000000_53.get$arr$(47);
        AFLambdaS351S0000000_53.get$arr$(77);
        AFLambdaS351S0000000_53.get$arr$(64);
        AFLambdaS351S0000000_53.get$arr$(51);
        AFLambdaS351S0000000_53.get$arr$(31);
        AFLambdaS351S0000000_53.get$arr$(67);
        AFLambdaS351S0000000_53.get$arr$(65);
        AFLambdaS351S0000000_53.get$arr$(43);
        AFLambdaS351S0000000_53.get$arr$(16);
    }

    public static ErrorInfo LIZ(String jsbName) {
        Function0 function0;
        Object objInvoke;
        ErrorInfo errorInfo;
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        try {
            Field[] declaredFields = LIZ.getClass().getDeclaredFields();
            Intrinsics.checkNotNull(declaredFields);
            for (Field field : declaredFields) {
                field.setAccessible(true);
                JSBError jSBError = (JSBError) field.getAnnotation(JSBError.class);
                if (jSBError != null) {
                    CJJsbError cJJsbError = LIZ;
                    if (Intrinsics.areEqual(jsbName, jSBError.fieldName()) && cJJsbError != null) {
                        Object obj = field.get(cJJsbError);
                        if (obj != null && TypeIntrinsics.isFunctionOfArity(obj, 0) && TypeIntrinsics.isFunctionOfArity(obj, 0) && (function0 = (Function0) obj) != null && (objInvoke = function0.invoke()) != null && (objInvoke instanceof ErrorInfo) && (errorInfo = (ErrorInfo) objInvoke) != null) {
                            return errorInfo;
                        }
                        cJJsbError.getClass();
                        return (ErrorInfo) LIZIZ.getValue();
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.h5.gen30.cjj2", "gerbjsbna", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return (ErrorInfo) LIZIZ.getValue();
    }
}
