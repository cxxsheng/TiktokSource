package com.bytedance.im.core.internal.utils;

import X.InterfaceC20435314qy;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.IIMModuleTag;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMLogInternal implements InterfaceC20435314qy {
    public final IMSdkContext LIZ;
    public final IHostUtils LIZIZ;

    @Override // X.InterfaceC20435314qy
    public final void d(String str) {
        d("imsdk", str);
    }

    @Override // X.InterfaceC20435314qy
    public final void w(String str) {
        LJFF("imsdk", str, null);
    }

    @Override // X.InterfaceC20435314qy
    public final void LIZ(String str) {
        if (this.LIZ != null) {
            d("imsdk", str);
        }
    }

    @Override // X.InterfaceC20435314qy
    public final void e(String str) {
        LIZLLL("imsdk", str, null, Boolean.TRUE);
    }

    @Override // X.InterfaceC20435314qy
    public final void i(String str) {
        LJFF("imsdk", str, null);
    }

    public IMLogInternal(IMSdkContext iMSdkContext) {
        this.LIZ = iMSdkContext;
        this.LIZIZ = iMSdkContext.LJII();
        ILogger.LIZIZ = new ApiLoggerImpl(this);
    }

    @Override // X.InterfaceC20435314qy
    public final void LIZIZ(String str, Throwable th) {
        LJFF("", str, th);
    }

    @Override // X.InterfaceC20435314qy
    public final void e(String str, Throwable th) {
        LIZLLL("imsdk", str, th, Boolean.TRUE);
    }

    @Override // X.InterfaceC20435314qy
    public final void i(String str, String str2) {
        LJFF(str, str2, null);
    }

    public static void LJ(IMSdkContext iMSdkContext, String str) {
        if (iMSdkContext != null) {
            iMSdkContext.getIMLogInternal().i(str);
        }
    }

    @Override // X.InterfaceC20435314qy
    public final void e(String str, String str2) {
        LIZLLL(str, str2, null, Boolean.TRUE);
    }

    @Override // X.InterfaceC20435314qy
    public final void d(String str, String str2) {
        String str3;
        StackTraceElement[] stackTrace;
        int i;
        if (this.LIZ.getOptions().debuggable) {
            IImSDKMonitor iImSDKMonitor = this.LIZ.LJFF;
            if (iImSDKMonitor != null) {
                iImSDKMonitor.alogd(str, str2, null);
                return;
            }
            IHostUtils iHostUtils = this.LIZIZ;
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
            StringBuilder sb = StringBuilderCache.get();
            try {
                stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                i = 0;
                while (i < stackTrace.length && !stackTrace[i].getClassName().equals(AbstractMultiInstanceObject.class.getName())) {
                    i++;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.ut.IMLogInternal", "getStackInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (i != stackTrace.length && i != stackTrace.length - 1) {
                StackTraceElement stackTraceElement = stackTrace[i + 1];
                str3 = "[" + stackTraceElement.getFileName() + Constants.COLON_SEPARATOR + stackTraceElement.getMethodName() + Constants.COLON_SEPARATOR + stackTraceElement.getLineNumber() + "] ";
            } else {
                str3 = "[]";
            }
            sb.append(str3);
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            sb.append(" : ");
            sb.append(Log.getStackTraceString(null));
            iHostUtils.logD(imsdkModuleTag, StringBuilderCache.release(sb), null);
        }
    }

    @Override // X.InterfaceC20435314qy
    public final void LIZJ(String str, Throwable th, Boolean bool) {
        LIZLLL("imsdk", str, th, bool);
    }

    @Override // X.InterfaceC20435314qy
    public final void logD(IIMModuleTag iIMModuleTag, String str, Map<String, Object> map) {
        if (this.LIZ.LJFF != null) {
            String tag = iIMModuleTag.getTag();
            if (tag == null) {
                tag = "";
            }
            this.LIZ.LJFF.alogd(tag, str, null);
            return;
        }
        this.LIZIZ.logD(iIMModuleTag, str, map);
    }

    @Override // X.InterfaceC20435314qy
    public final void logI(IIMModuleTag iIMModuleTag, String str, Map<String, Object> map) {
        if (this.LIZ.LJFF != null) {
            String tag = iIMModuleTag.getTag();
            if (tag == null) {
                tag = "";
            }
            this.LIZ.LJFF.alogi(tag, str, null);
            return;
        }
        this.LIZIZ.logI(iIMModuleTag, str, map);
    }

    public final void LJFF(String str, String str2, Throwable th) {
        IImSDKMonitor iImSDKMonitor = this.LIZ.LJFF;
        if (iImSDKMonitor != null) {
            iImSDKMonitor.alogi(str, str2, th);
            return;
        }
        IHostUtils iHostUtils = this.LIZIZ;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": ");
        sb.append(str2);
        sb.append(" : ");
        sb.append(Log.getStackTraceString(th));
        iHostUtils.logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LIZLLL(String str, String str2, Throwable th, Boolean bool) {
        IMSdkContext iMSdkContext;
        IImSDKMonitor iImSDKMonitor = this.LIZ.LJFF;
        if (iImSDKMonitor != null) {
            iImSDKMonitor.alogi(str, str2, th);
        } else {
            IHostUtils iHostUtils = this.LIZIZ;
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            iHostUtils.logE(imsdkModuleTag, StringBuilderCache.release(sb), th);
        }
        if (bool.booleanValue() && th != null && (iMSdkContext = this.LIZ) != null && ((AbstractMultiInstanceObject) iMSdkContext.LJIILJJIL(DebugConfigUtils.class)).isDebug() && this.LIZ.getOptions().crashWhenCatchExceptionInLocalTest) {
            throw new IllegalStateException(Log.getStackTraceString(th));
        }
    }
}
