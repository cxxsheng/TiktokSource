package com.bytedance.im.core.model;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class LifeModel extends MultiInstanceBaseObject {
    public final List<Long> a;

    public LifeModel(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new ArrayList();
    }
}
