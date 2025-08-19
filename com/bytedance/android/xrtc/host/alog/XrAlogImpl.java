package com.bytedance.android.xrtc.host.alog;

import com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes31.dex */
public final class XrAlogImpl implements IXQAlogApi {
    public static volatile XrAlogImpl LIZIZ;
    public final /* synthetic */ XrALogGlobal LIZ = XrALogGlobal.LIZ;

    public static XrAlogImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (XrAlogImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XrAlogImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJ(String str, String str2, boolean z) {
        this.LIZ.LJ(str, str2, z);
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJFF(String str, String str2, boolean z) {
        this.LIZ.LJFF(str, str2, z);
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJI(String str, String str2, boolean z) {
        this.LIZ.LJI(str, str2, z);
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJII(String str, String str2) {
        this.LIZ.LJII(str, str2);
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJIIIIZZ(String str, String str2, boolean z) {
        this.LIZ.LJIIIIZZ(str, str2, z);
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJIIIZ(String str, String str2, Throwable th, boolean z) {
        this.LIZ.LJIIIZ(str, str2, th, z);
    }

    public static IXQAlogApi LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQAlogApi.class, false);
        if (serviceFromMap != null) {
            return (IXQAlogApi) serviceFromMap;
        }
        return LIZIZ();
    }
}
