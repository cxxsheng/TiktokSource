package com.bytedance.im.core.module;

import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.internal.utils.DebugConfigUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes37.dex */
public class ModuleDependImpl implements IModuleDepend {
    public final WeakReference<IMSdkContext> LIZ;
    public final IClientBridge LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final boolean LIZIZ() {
        return this.LJ;
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final boolean isDebug() {
        return this.LIZJ;
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final boolean contentOpt() {
        return this.LIZIZ.contentOpt();
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final String getSecUid() {
        IMSdkContext iMSdkContext = this.LIZ.get();
        if (iMSdkContext != null) {
            return iMSdkContext.getSecUid();
        }
        return this.LIZIZ.getSecUid();
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final long getUid() {
        IMSdkContext iMSdkContext = this.LIZ.get();
        if (iMSdkContext != null) {
            if (((AbstractMultiInstanceObject) iMSdkContext.LJIILJJIL(DebugConfigUtils.class)).isDebug() && iMSdkContext.LJIJJLI().r3() > 0) {
                return iMSdkContext.LJIJJLI().r3();
            }
            return iMSdkContext.getUid();
        }
        return this.LIZIZ.getUid();
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final Object LIZ(Message message) {
        return this.LIZIZ.parseMessageContentOpt(message);
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final void logD(String str) {
        this.LIZIZ.logD(str);
    }

    public ModuleDependImpl(IMSdkContext iMSdkContext) {
        this.LIZ = new WeakReference<>(iMSdkContext);
        this.LIZIZ = iMSdkContext.getBridge();
        this.LIZJ = iMSdkContext.getOptions().debuggable;
        this.LIZLLL = iMSdkContext.getOptions().logPrivacy;
        this.LJ = iMSdkContext.getOptions().isSkipSenderZeroInvalidCheck;
    }

    @Override // com.bytedance.im.core.module.IModuleDepend
    public final boolean isContentClassMatch(Message message, Object obj) {
        return this.LIZIZ.isContentClassMatch(message, obj);
    }
}
