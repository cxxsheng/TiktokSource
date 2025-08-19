package com.bytedance.forest.chain.fetchers;

import X.C1530850ppY;
import X.C1531150pq2;
import X.InterfaceC1531120ppz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.geckox.GkFSUtils;
import com.bytedance.gkfs.io.GkFSFileInputStream;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class GeckoResBytesProvider implements InterfaceC1531120ppz {
    public final C1531150pq2 LIZ;
    public final Response LIZIZ;
    public final C1530850ppY LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    @Override // X.InterfaceC1531120ppz
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1531120ppz
    public final InputStream provideInputStream() {
        boolean z;
        try {
            boolean z2 = OfflineUtil.LIZJ.get();
            C1531150pq2 c1531150pq2 = this.LIZ;
            InputStream inputStream = c1531150pq2.LJ;
            if (inputStream != null && (!(inputStream instanceof GkFSFileInputStream) || !z2)) {
                return inputStream;
            }
            String str = c1531150pq2.LIZLLL;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                File file = new File(str);
                if (z2) {
                    return new FileInputStream(file);
                }
                if (!((Boolean) GkFSUtils.LIZLLL(this.LIZLLL, this.LJ).getFirst()).booleanValue()) {
                    return new FileInputStream(file);
                }
                String strLIZIZ = GkFSUtils.LIZIZ(this.LIZLLL, this.LJ, this.LJFF);
                if (strLIZIZ != null) {
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                    File file2 = new File(StringsKt__StringsJVMKt.replace$default(absolutePath, this.LJFF, strLIZIZ, false, 4, (Object) null));
                    if (file2.exists()) {
                        this.LIZIZ.LJIILJJIL = true;
                        return new GkFSFileInputStream(file2);
                    }
                    return new FileInputStream(file);
                }
                return new FileInputStream(file);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.for2.cha5.fetchers.GeckoResBytesProvider", "provideInputStream", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZJ.LJI.LIZIZ(6, ForestBuffer.TAG, true, e, "gecko_get_input_stream_error", new ALambdaS556S0200000_31(this, e, 8));
            return null;
        }
    }

    public GeckoResBytesProvider(C1531150pq2 c1531150pq2, Response response, C1530850ppY c1530850ppY, String str, String str2, String str3) {
        this.LIZ = c1531150pq2;
        this.LIZIZ = response;
        this.LIZJ = c1530850ppY;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
