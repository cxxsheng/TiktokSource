package com.lynx.tasm.service;

/* loaded from: classes26.dex */
public interface ILynxLogService extends IServiceProvider {

    public enum LogOutputChannelType {
        Native,
        Platform
    }

    long getDefaultWriteFunction();

    boolean getLogToSystemStatus();

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    boolean isLogOutputByPlatform();

    void logByPlatform(int i, String str, String str2);

    void switchLogToSystem(boolean z);

    /* renamed from: com.lynx.tasm.service.ILynxLogService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxLogService iLynxLogService) {
            return ILynxLogService.class;
        }
    }
}
