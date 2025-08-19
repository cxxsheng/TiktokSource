package com.ss.avframework.livestreamv2.filter.bmf;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.FreeBox;
import com.google.gson.JsonObject;
import com.ss.avframework.utils.AVLog;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class BmfSdkWrapper {
    public static final String TAG = "BmfSdkWrapper";
    public static Exception bmfInvalidException;
    public static Constructor<?> ctorModuleFunctor;
    public static Constructor<?> ctorModuleInfo;
    public static Method methodModuleFunctorCall;
    public static Method methodModuleFunctorFree;

    public static class ModuleFunctor {
        public final Object mModuleFunctor;

        public void free() throws Throwable {
            Object obj;
            try {
                if (BmfSdkWrapper.bmfInvalidException == null && (obj = this.mModuleFunctor) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(BmfSdkWrapper.methodModuleFunctorFree, obj, new Object[0]);
                }
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfSdkWrapper$ModuleFunctor", FreeBox.TYPE, "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                throw e.getTargetException();
            }
        }

        public JsonObject call(JsonObject jsonObject) throws Throwable {
            Object obj;
            try {
                if (BmfSdkWrapper.bmfInvalidException == null && (obj = this.mModuleFunctor) != null) {
                    return (JsonObject) ((Object[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(BmfSdkWrapper.methodModuleFunctorCall, obj, new Object[]{new Object[]{jsonObject}}))[0];
                }
                return null;
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfSdkWrapper$ModuleFunctor", "cal", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                throw e.getTargetException();
            }
        }

        public ModuleFunctor(ModuleInfo moduleInfo, JsonObject jsonObject) {
            this.mModuleFunctor = BmfSdkWrapper.ctorModuleFunctor.newInstance(moduleInfo.mModuleInfo, jsonObject, new Class[]{JsonObject.class}, new Class[]{JsonObject.class});
        }

        public static ModuleFunctor newInstance(ModuleInfo moduleInfo, JsonObject jsonObject) throws Exception {
            Exception exc = BmfSdkWrapper.bmfInvalidException;
            if (exc == null) {
                if (moduleInfo != null && jsonObject != null) {
                    try {
                        return new ModuleFunctor(moduleInfo, jsonObject);
                    } catch (InvocationTargetException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfSdkWrapper$ModuleFunctor", "neins1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                        throw e.getTargetException();
                    }
                }
                throw new Exception("moduleInfo: " + moduleInfo + ", option: " + jsonObject);
            }
            throw exc;
        }
    }

    static {
        try {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf.ModuleInfo");
            ctorModuleInfo = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(String.class, String.class, String.class, String.class);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf.ModuleFunctor");
            ctorModuleFunctor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getConstructor(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, Object.class, Class[].class, Class[].class);
            methodModuleFunctorCall = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("call", Object[].class);
            methodModuleFunctorFree = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod(FreeBox.TYPE, new Class[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfSdkWrapper", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.ioe(TAG, "reflect error. ", e);
            bmfInvalidException = e;
        }
    }

    public static class ModuleInfo {
        public final Object mModuleInfo;

        public ModuleInfo(String str, String str2, String str3, String str4) {
            this.mModuleInfo = BmfSdkWrapper.ctorModuleInfo.newInstance(str, str2, str3, str4);
        }

        public static ModuleInfo newInstance(String str, String str2, String str3, String str4) throws Exception {
            Exception exc = BmfSdkWrapper.bmfInvalidException;
            if (exc == null) {
                try {
                    return new ModuleInfo(str, str2, str3, str4);
                } catch (InvocationTargetException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfSdkWrapper$ModuleInfo", "neins1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    throw e.getTargetException();
                }
            }
            throw exc;
        }
    }
}
