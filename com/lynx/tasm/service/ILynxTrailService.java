package com.lynx.tasm.service;

import android.content.Context;
import java.util.Map;

/* loaded from: classes30.dex */
public interface ILynxTrailService extends IServiceProvider {
    Map<String, Object> getAllValues();

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    void initialize(Context context);

    Object objectValueForTrailKey(String str);

    String stringValueForTrailKey(String str);

    /* renamed from: com.lynx.tasm.service.ILynxTrailService$-CC, reason: invalid class name */
    /* loaded from: classes26.dex */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxTrailService iLynxTrailService) {
            return ILynxTrailService.class;
        }
    }
}
