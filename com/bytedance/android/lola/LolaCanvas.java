package com.bytedance.android.lola;

import X.C2283351EIw;
import X.C2283361EIx;
import X.C2283371EIy;
import X.C2288391Eaw;
import X.C2291191EfS;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.HashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LolaCanvas extends LynxUI<View> {
    public C2291191EfS a;
    public C2288391Eaw b;
    public final Paint c;

    public LolaCanvas(LynxContext lynxContext) {
        super(lynxContext);
        this.c = new Paint();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void append(ReadableMap readableMap) {
        Object obj = ((HashMap) readableMap).get("data");
        C2291191EfS c2291191EfS = this.a;
        if (c2291191EfS != null) {
            if (obj != null) {
                c2291191EfS.LIZJ((List) obj, true);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.HashMap<kotlin.String, kotlin.Any> /* = java.util.HashMap<kotlin.String, kotlin.Any> */>");
            }
        }
        C2288391Eaw c2288391Eaw = this.b;
        if (c2288391Eaw != null) {
            c2288391Eaw.invalidate();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        this.a = new C2291191EfS();
        C2288391Eaw c2288391Eaw = new C2288391Eaw(context);
        this.b = c2288391Eaw;
        c2288391Eaw.setCommandProvider(this.a);
        C2291191EfS c2291191EfS = this.a;
        if (c2291191EfS == null) {
            Intrinsics.throwNpe();
        }
        C2288391Eaw c2288391Eaw2 = this.b;
        if (c2288391Eaw2 == null) {
            Intrinsics.throwNpe();
        }
        c2291191EfS.LIZLLL = c2288391Eaw2.getDrawContext().LIZLLL;
        C2288391Eaw c2288391Eaw3 = this.b;
        if (c2288391Eaw3 == null) {
            Intrinsics.throwNpe();
        }
        return c2288391Eaw3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void flush(ReadableMap readableMap) {
        Object obj = ((HashMap) readableMap).get("data");
        C2291191EfS c2291191EfS = this.a;
        if (c2291191EfS != null) {
            if (obj != null) {
                c2291191EfS.LIZJ((List) obj, false);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.HashMap<kotlin.String, kotlin.Any> /* = java.util.HashMap<kotlin.String, kotlin.Any> */>");
            }
        }
        C2288391Eaw c2288391Eaw = this.b;
        if (c2288391Eaw != null) {
            c2288391Eaw.invalidate();
        }
    }

    @LynxUIMethod
    public final void measureText(ReadableMap readableMap, Callback callback) {
        float fMeasureText;
        float fFloatValue;
        int iIntValue;
        String string = readableMap.getString("text");
        String style = readableMap.getString("fontStyle");
        Intrinsics.checkExpressionValueIsNotNull(style, "style");
        if (style.length() > 0) {
            C2283351EIw.LIZIZ.getClass();
            C2283371EIy c2283371EIyLIZIZ = C2283361EIx.LIZIZ(style);
            Float f = c2283371EIyLIZIZ.LIZLLL;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 20.0f;
            }
            String str = c2283371EIyLIZIZ.LIZIZ;
            String str2 = c2283371EIyLIZIZ.LIZ;
            Integer num = c2283371EIyLIZIZ.LIZJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 400;
            }
            Typeface typefaceLIZ = C2283361EIx.LIZ(iIntValue, str, str2);
            this.c.setTextSize(fFloatValue);
            this.c.setTypeface(typefaceLIZ);
            fMeasureText = this.c.measureText(string);
        } else {
            fMeasureText = 0.0f;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("width", Float.valueOf(fMeasureText));
        callback.invoke(0, javaOnlyMap);
    }
}
