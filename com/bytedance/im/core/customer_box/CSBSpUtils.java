package com.bytedance.im.core.customer_box;

import X.C20405914mE;
import X.C20442514s8;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBSpUtils extends MultiInstanceBaseObject {
    public static final Companion a = new Companion();

    public final void clear() {
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            BusinessBoxType businessBoxType = ((C20442514s8) cSBBoxBridge).LIZJ()[0];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear ");
            sb.append(businessBoxType);
            m3(StringBuilderCache.release(sb));
            Iterator<CSBSpKeys> it = CSBSpKeys.getEntries().iterator();
            while (it.hasNext()) {
                getSPUtils().remove(j3(businessBoxType, it.next().getKey()));
            }
        }
    }

    public static final class Companion {
        public static CSBSpUtils LIZ(IMSdkContext imSdkContext) {
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            return (CSBSpUtils) imSdkContext.LJIILJJIL(CSBSpUtils.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBSpUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean h3(BusinessBoxType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((Boolean) g3(type, CSBSpKeys.CSB_INIT.getKey(), Boolean.FALSE)).booleanValue();
    }

    public final long i3(BusinessBoxType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((Number) g3(type, CSBSpKeys.CSB_INIT_VERSION.getKey(), -1L)).longValue();
    }

    public final long k3(BusinessBoxType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((Number) g3(type, CSBSpKeys.CSB_VERSION.getKey(), -1L)).longValue();
    }

    public final String l3(BusinessBoxType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (String) g3(type, CSBSpKeys.CSB_VERSION_RANGE.getKey(), "");
    }

    public final void m3(String str) {
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CSBSpUtils ");
            sb.append(str);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
    }

    public final void o3(BusinessBoxType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        n3(type, CSBSpKeys.CSB_INIT.getKey(), Boolean.TRUE);
    }

    public final void p3(BusinessBoxType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        n3(type, CSBSpKeys.CSB_INIT_VERSION.getKey(), Long.valueOf(j));
    }

    public final void q3(BusinessBoxType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        n3(type, CSBSpKeys.CSB_VERSION.getKey(), Long.valueOf(j));
    }

    public final void r3(BusinessBoxType type, String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        n3(type, CSBSpKeys.CSB_VERSION_RANGE.getKey(), value);
    }

    public static String j3(BusinessBoxType businessBoxType, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("box_");
        sb.append(businessBoxType.LIZ);
        sb.append('_');
        sb.append(businessBoxType.LIZIZ);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final <T> T g3(BusinessBoxType businessBoxType, String str, T t2) {
        String strJ3 = j3(businessBoxType, str);
        T t3 = (T) getSPUtils().P3(strJ3, t2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get ");
        sb.append(strJ3);
        sb.append('=');
        sb.append(t3);
        m3(StringBuilderCache.release(sb));
        return t3;
    }

    public final <T> void n3(BusinessBoxType businessBoxType, String str, T t2) {
        String strJ3 = j3(businessBoxType, str);
        if (t2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove ");
            sb.append(strJ3);
            m3(StringBuilderCache.release(sb));
            getSPUtils().remove(strJ3);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set ");
        sb2.append(strJ3);
        sb2.append('=');
        sb2.append(t2);
        m3(StringBuilderCache.release(sb2));
        getSPUtils().W4(t2, strJ3);
    }
}
