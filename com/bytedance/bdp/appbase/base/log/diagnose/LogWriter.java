package com.bytedance.bdp.appbase.base.log.diagnose;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedWriter;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class LogWriter {
    public final int LIZ;
    public final int LIZIZ;
    public BufferedWriter LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 19));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((LogWriter$folderPath$2) new Function0<File>() { // from class: com.bytedance.bdp.appbase.base.log.diagnose.LogWriter$folderPath$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ File invoke() {
            return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()), "diagnose");
        }
    });

    public final void LIZ() {
        List listSplit$default;
        String str;
        File[] fileArrListFiles = ((File) this.LJ.getValue()).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNullExpressionValue(file, "file");
            String it = file.getName();
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (StringsKt__StringsKt.contains$default((CharSequence) it, (CharSequence) "_", false, 2, (Object) null) && it != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it, new String[]{"_"}, false, 0, 6, (Object) null)) != null && (str = (String) listSplit$default.get(0)) != null && System.currentTimeMillis() - Long.parseLong(str) > this.LIZIZ * 1000 && !Intrinsics.areEqual(this.LIZLLL.getValue(), file)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeInvalidFiles -> ");
                sb.append(file.getName());
                BdpLogger.d("logWriter", StringBuilderCache.release(sb));
            }
        }
    }

    public LogWriter(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
