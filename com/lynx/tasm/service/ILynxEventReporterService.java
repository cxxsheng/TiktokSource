package com.lynx.tasm.service;

import com.lynx.tasm.eventreport.ILynxEventReportObserver;

/* loaded from: classes26.dex */
public interface ILynxEventReporterService extends IServiceProvider, ILynxEventReportObserver {
    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    /* renamed from: com.lynx.tasm.service.ILynxEventReporterService$-CC, reason: invalid class name */
    /* loaded from: classes21.dex */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxEventReporterService iLynxEventReporterService) {
            return ILynxEventReporterService.class;
        }
    }
}
