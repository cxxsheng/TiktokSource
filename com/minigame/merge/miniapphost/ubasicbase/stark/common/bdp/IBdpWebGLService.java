package com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface IBdpWebGLService extends IBdpService {
    String getCacheDir(String str, String str2);

    String getExternalFileDir(String str, String str2);

    String getFilesDir(String str, String str2);

    String getLibraryDir();

    String getPackageDir(String str, String str2, String str3);

    String getTempDir(String str, String str2);

    String getUserDir(String str, String str2);

    String getWebGLAppIdDir(String str, String str2);

    void initWebGLPath(String str, String str2, String str3);
}
