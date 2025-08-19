package com.bytedance.bdp.app.miniapp.pkg.app;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class MiniAppDebugPkgReader extends MiniAppPkgReader {
    public final File LJJIIZI;

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final byte[] getFileData(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        File file = new File(this.LJJIIZI, Uri.encode(name));
        if (file.exists()) {
            byte[] bytes = FilesKt__FileReadWriteKt.readBytes(file);
            if (bytes.length == 10 && Intrinsics.areEqual(new String(bytes, Charsets.UTF_8), "// deleted")) {
                return null;
            }
            return bytes;
        }
        return super.getFileData(name);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final Chain<byte[]> loadFileData(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        File file = new File(this.LJJIIZI, Uri.encode(name));
        if (file.exists()) {
            return Chain.Companion.create(new ALambdaS484S0200000_11(this, file, 1));
        }
        return super.loadFileData(name);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppDebugPkgReader(MiniAppFileDao fileDao, MiniAppPkgInfo pkgInfo) {
        super(fileDao, pkgInfo, false);
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(fileDao.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdp/launch_override/");
        sb.append(fileDao.metaInfo.appId);
        this.LJJIIZI = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, StringBuilderCache.release(sb));
    }
}
