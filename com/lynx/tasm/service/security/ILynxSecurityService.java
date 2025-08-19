package com.lynx.tasm.service.security;

import com.lynx.tasm.LynxView;
import com.lynx.tasm.service.IServiceProvider;

/* loaded from: classes26.dex */
public interface ILynxSecurityService extends IServiceProvider {

    public enum LynxTasmType {
        TYPE_TEMPLATE,
        TYPE_DYNAMIC_COMPONENT
    }

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    SecurityResult verifyTASM(LynxView lynxView, byte[] bArr, String str, LynxTasmType lynxTasmType);

    /* renamed from: com.lynx.tasm.service.security.ILynxSecurityService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxSecurityService iLynxSecurityService) {
            return ILynxSecurityService.class;
        }
    }
}
