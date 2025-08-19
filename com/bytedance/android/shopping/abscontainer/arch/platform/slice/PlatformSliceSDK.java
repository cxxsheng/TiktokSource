package com.bytedance.android.shopping.abscontainer.arch.platform.slice;

import X.C355810DqS;
import X.C356000Dql;
import X.C599240NVn;
import X.InterfaceC355980Dqj;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlatformSliceSDK {
    public static final /* synthetic */ int LIZ = 0;

    public static SlcDisplayMetrics LIZ(C356000Dql sliceSwitch) {
        Intrinsics.checkNotNullParameter(sliceSwitch, "sliceSwitch");
        return SlcDisplayMetrics.Companion.getSlcDisplayMetricsOnWidthAndScale(sliceSwitch.LIZ, sliceSwitch.LJ, sliceSwitch.LJFF);
    }

    public static void LIZIZ(PageInfo pageInfo, C355810DqS props, InterfaceC355980Dqj platformContainerDelegate) {
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, pageInfo.getBizCode(), props.LIZJ.LIZIZ, C599240NVn.LIZIZ(platformContainerDelegate.getContainerContext()), new ALambdaS838S0100000_7(props, 144), null, 16, null);
    }
}
