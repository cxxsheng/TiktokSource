package com.bytedance.lynx.service.security;

import X.C1524640pfX;
import X.C1524710pfe;
import X.InterfaceC1524790pfm;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.LynxLazyInitializer;
import com.lynx.tasm.service.security.ILynxSecurityService;
import com.lynx.tasm.service.security.SecurityResult;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxSecurityService extends LynxLazyInitializer implements ILynxSecurityService {
    public static final LynxSecurityService LIZ = new LynxSecurityService();
    public static InterfaceC1524790pfm LIZIZ;

    private final native boolean nativeUpdateRsaPublicKeys(String str);

    private final native boolean nativeVerifySignBlock(byte[] bArr, long[] jArr, String[] strArr, int[] iArr);

    @Override // com.lynx.tasm.service.security.ILynxSecurityService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxSecurityService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.LynxLazyInitializer
    public final boolean doInitialize() {
        try {
            INativeLibraryLoader libraryLoader = LynxEnv.inst().getLibraryLoader();
            if (libraryLoader != null) {
                libraryLoader.loadLibrary("lynxservice");
                if (Unit.INSTANCE != null) {
                    return true;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lynxservice");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.sec.lyn25", "doInitialize", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("LynxSecurityService", "fail to load lynxservice.so, error message is: " + e);
            return false;
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.se.sec.lyn25", "doInitialize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            LLog.e("LynxSecurityService", "fail to load lynxservice.so, error message is: " + e2);
            return false;
        }
    }

    public final void LIZ(String publicKeys) {
        Intrinsics.checkNotNullParameter(publicKeys, "publicKeys");
        if (!ensureInitialized()) {
            LLog.e("LynxSecurityService", "lynxservice.so load failed.");
        } else {
            nativeUpdateRsaPublicKeys(publicKeys);
        }
    }

    @Override // com.lynx.tasm.service.security.ILynxSecurityService
    public final SecurityResult verifyTASM(LynxView lynxView, byte[] bArr, String str, ILynxSecurityService.LynxTasmType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!ensureInitialized()) {
            LLog.e("LynxSecurityService", "lynxservice.so load failed");
            SecurityResult securityResultOnSuccess = SecurityResult.onSuccess();
            Intrinsics.checkNotNullExpressionValue(securityResultOnSuccess, "onSuccess()");
            return securityResultOnSuccess;
        }
        if (bArr == null) {
            SecurityResult securityResultOnReject = SecurityResult.onReject("empty tasm file.");
            Intrinsics.checkNotNullExpressionValue(securityResultOnReject, "onReject(\"empty tasm file.\")");
            return securityResultOnReject;
        }
        InterfaceC1524790pfm interfaceC1524790pfm = LIZIZ;
        if (interfaceC1524790pfm != null && interfaceC1524790pfm.LIZ()) {
            long[] jArr = {-1};
            int[] iArr = {0};
            String[] strArr = new String[2];
            boolean zNativeVerifySignBlock = LIZ.nativeVerifySignBlock(bArr, jArr, strArr, iArr);
            long j = jArr[0];
            C1524710pfe c1524710pfe = LynxSecurityErrorCode.Companion;
            int i = iArr[0];
            c1524710pfe.getClass();
            for (LynxSecurityErrorCode lynxSecurityErrorCode : LynxSecurityErrorCode.values()) {
                if (lynxSecurityErrorCode.getCode() == i) {
                    return interfaceC1524790pfm.LIZIZ(new C1524640pfX(new WeakReference(lynxView), str, bArr, zNativeVerifySignBlock, strArr[1], lynxSecurityErrorCode, j, strArr[0], type));
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown error code: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        SecurityResult securityResultOnSuccess2 = SecurityResult.onSuccess();
        Intrinsics.checkNotNullExpressionValue(securityResultOnSuccess2, "onSuccess()");
        return securityResultOnSuccess2;
    }
}
