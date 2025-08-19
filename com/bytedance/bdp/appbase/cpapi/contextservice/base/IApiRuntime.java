package com.bytedance.bdp.appbase.cpapi.contextservice.base;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;

/* loaded from: classes4.dex */
public interface IApiRuntime extends IApiRuntimeBase {
    public static final Companion Companion = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
    }

    BdpAppContext getAppContext();

    public static final class DefaultImpls {
        public static int getRuntimeId(IApiRuntime iApiRuntime) {
            return IApiRuntimeBase.DefaultImpls.getRuntimeId(iApiRuntime);
        }
    }
}
