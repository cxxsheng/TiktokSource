package com.bytedance.android.shopping.collect.common.function;

import X.C0E62;
import X.C0E6Y;
import X.C352090DkS;
import X.C353000Dlv;
import X.C353080Dm3;
import X.C357050DsS;
import com.bytedance.android.shopping.collect.monitor.error.CollectErrorMonitorType;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS8S3000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class CollectCommonHandleEventWhenAppearFunction {
    public final C353080Dm3 LIZ;
    public final C0E62 LIZIZ;
    public final C357050DsS LIZJ;

    public final void LIZ() {
        boolean zBooleanValue;
        String strLJIJJ;
        C352090DkS c352090DkS;
        CollectErrorMonitorType collectErrorMonitorType;
        Object objLJJIFFI = this.LIZIZ.LJJIFFI("event_name", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        String str = (String) objLJJIFFI;
        Object objLJJIFFI2 = this.LIZIZ.LJJIFFI("opportunity", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI2 instanceof String)) {
            objLJJIFFI2 = null;
        }
        String str2 = (String) objLJJIFFI2;
        Object objLJJIFFI3 = this.LIZIZ.LJJIFFI("need_hold", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI3 instanceof Boolean)) {
            objLJJIFFI3 = null;
        }
        Boolean bool = (Boolean) objLJJIFFI3;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0E6Y c0e6yLJIJI = this.LIZIZ.LJIJI();
        if (c0e6yLJIJI != null) {
            strLJIJJ = c0e6yLJIJI.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        Lazy lazy = CollectCommonLog.LIZ;
        StringBuilder sb = new StringBuilder("doAction ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("eventName:");
        sb2.append(str);
        sb2.append(' ');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("opportunity:");
        sb3.append(str2);
        sb3.append(' ');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("needHold:");
        sb4.append(zBooleanValue);
        sb4.append(' ');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("renderNodeKey:");
        sb5.append(strLJIJJ);
        sb5.append(' ');
        sb.append(StringBuilderCache.release(sb5));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CollectCommonLog.LIZJ("CollectCommonHandleEventWhenAppearFunction", string);
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2) && strLJIJJ != null && !StringsKt__StringsKt.isBlank(strLJIJJ)) {
            CollectCommonLog.LIZ("CollectCommonHandleEventWhenAppearFunction", new ALambdaS8S3000000_7(str, str2, strLJIJJ, 0));
            C353000Dlv c353000Dlv = new C353000Dlv(str, str2, zBooleanValue, strLJIJJ);
            C353080Dm3 c353080Dm3 = this.LIZ;
            c353080Dm3.getClass();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("addHandleEventInfo  info:");
            sb6.append(c353000Dlv);
            CollectCommonLog.LIZJ("CollectHandleEventController", StringBuilderCache.release(sb6));
            c353080Dm3.LIZ.put(c353000Dlv.LIZIZ, c353000Dlv);
            return;
        }
        C357050DsS c357050DsS = this.LIZJ;
        if (c357050DsS != null && (c352090DkS = c357050DsS.LIZLLL) != null) {
            if (strLJIJJ != null && !StringsKt__StringsKt.isBlank(strLJIJJ)) {
                collectErrorMonitorType = CollectErrorMonitorType.SERVER_BUSINESS_ERROR;
            } else {
                collectErrorMonitorType = CollectErrorMonitorType.SELF_FUN_ERROR;
            }
            StringBuilder sb7 = new StringBuilder("selfHandleEventWhenAppear  ");
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("eventName:");
            sb8.append(str);
            sb8.append(' ');
            sb7.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("opportunity:");
            sb9.append(str2);
            sb9.append(' ');
            sb7.append(StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("needHold:");
            sb10.append(zBooleanValue);
            sb10.append(' ');
            sb7.append(StringBuilderCache.release(sb10));
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("renderNodeKey:");
            sb11.append(strLJIJJ);
            sb11.append(' ');
            sb7.append(StringBuilderCache.release(sb11));
            String string2 = sb7.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            c352090DkS.LIZIZ(collectErrorMonitorType, string2, null);
        }
        CollectCommonLog.LIZIZ("CollectCommonHandleEventWhenAppearFunction", "数据非法  eventName:" + str + "  opportunity:" + str2 + "  renderNodeKey:" + strLJIJJ);
    }

    public CollectCommonHandleEventWhenAppearFunction(C353080Dm3 handleEventController, C0E62 input, C357050DsS c357050DsS) {
        Intrinsics.checkNotNullParameter(handleEventController, "handleEventController");
        Intrinsics.checkNotNullParameter(input, "input");
        this.LIZ = handleEventController;
        this.LIZIZ = input;
        this.LIZJ = c357050DsS;
    }
}
