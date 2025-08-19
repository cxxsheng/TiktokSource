package com.bytedance.bdauditsdkbase.core.problemscan;

import X.C832730Weq;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes21.dex */
public final class ProcessInfoPersist$append$$inlined$let$lambda$1 extends Lambda implements Function2<FileChannel, RandomAccessFile, Unit> {
    public final /* synthetic */ File $file;
    public final /* synthetic */ String $info$inlined;
    public final /* synthetic */ String $processName$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessInfoPersist$append$$inlined$let$lambda$1(File file, String str, String str2) {
        super(2);
        this.$file = file;
        this.$info$inlined = str;
        this.$processName$inlined = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(FileChannel fileChannel, RandomAccessFile randomAccessFile) throws IOException {
        FileChannel fileChannel2 = fileChannel;
        RandomAccessFile randomAccessFile2 = randomAccessFile;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curTime:");
        sb.append(System.currentTimeMillis());
        sb.append("\n info:");
        sb.append(this.$info$inlined);
        sb.append("\nprocessName:");
        sb.append(this.$processName$inlined);
        sb.append('\n');
        C832730Weq.LIZ(StringBuilderCache.release(sb));
        if (FilesKt__FileReadWriteKt.readLines$default(this.$file, null, 1, null).size() >= 100) {
            C832730Weq.LIZ("file size is come to max size");
        } else {
            randomAccessFile2.seek(randomAccessFile2.length());
            fileChannel2.write(StandardCharsets.UTF_8.encode(this.$info$inlined));
        }
        return Unit.INSTANCE;
    }
}
