package com.bytedance.im.core.customer_box;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBBox;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxHolder extends MultiInstanceBaseObject {
    public final BusinessBoxType a;
    public volatile CSBBox b;

    public final CSBBox g3() {
        long jLJIIIIZZ;
        BusinessBoxType businessBoxType = this.a;
        CSBBox cSBBox = this.b;
        long jLJFF = 0;
        if (cSBBox != null) {
            jLJIIIIZZ = cSBBox.LJIIIIZZ();
        } else {
            jLJIIIIZZ = 0;
        }
        CSBBox cSBBox2 = this.b;
        if (cSBBox2 != null) {
            jLJFF = cSBBox2.LJFF();
        }
        CSBBox cSBBox3 = new CSBBox(businessBoxType, jLJIIIIZZ, jLJFF);
        this.b = cSBBox3;
        return cSBBox3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxHolder(IMSdkContext context, BusinessBoxType boxType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.a = boxType;
    }
}
