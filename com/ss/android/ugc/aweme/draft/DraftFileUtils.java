package com.ss.android.ugc.aweme.draft;

import android.text.TextUtils;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DraftFileUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(final String str, final String str2) {
        boolean z = false;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return true;
        }
        final long jLJFF = FileAdapterUtils.LJFF(str);
        final long jLJFF2 = FileAdapterUtils.LJFF(str2);
        if (jLJFF != jLJFF2 || (PublishFailOpt.LIZ().getEditorCopyDraftOpt() && jLJFF2 <= 0)) {
            z = true;
            CreativeMonitorExperiment.LJII("draft_copy_size_info", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.draft.DraftFileUtils$checkCopySuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("file_size", jLJFF);
                    creativeMobEvent.appendParam("copyed", jLJFF2);
                    creativeMobEvent.appendParam("src_file_name", str);
                    creativeMobEvent.appendParam("dest_file_name", str2);
                    creativeMobEvent.appendParam("size_diff", jLJFF - jLJFF2);
                    return Unit.INSTANCE;
                }
            });
        }
        return !z;
    }

    public static String LIZJ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (!FileUtils.LIZJ(str)) {
                return "src file not exist";
            }
            if (Intrinsics.areEqual(str, str2)) {
                return "success";
            }
            File file = new File(str2);
            if (!FileUtils.LIZJ(str2)) {
                FileUtils.LJII(str2, true);
            }
            if (!file.exists()) {
                return "dest not exist";
            }
            long availableBytes = IOUtils.getAvailableBytes(str2);
            long fileSize = IOUtils.getFileSize(str);
            if (availableBytes < fileSize) {
                return "No space left on device";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[copyFile]: file size =  ");
            sb.append(fileSize);
            sb.append(" availableBytes = ");
            sb.append(availableBytes);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            return LIZLLL(str, str2);
        }
        return "file path empty";
    }

    public static String LIZIZ(String srcPath, String destPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(destPath, "destPath");
        if (!TextUtils.isEmpty(srcPath) && !TextUtils.isEmpty(destPath)) {
            File file = new File(srcPath);
            if (!file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("src file not existsrcPath:");
                sb.append(srcPath);
                sb.append(" destPath:");
                sb.append(destPath);
                return StringBuilderCache.release(sb);
            }
            if (!file.isDirectory()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("src is not Dir : ");
                sb2.append(file.getAbsolutePath());
                return StringBuilderCache.release(sb2);
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                if (fileArrListFiles.length != 0) {
                    File file2 = new File(destPath);
                    if (!file2.exists() || !file2.isDirectory()) {
                        file2.mkdirs();
                    }
                    if (!file2.exists()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("dest not existsrcPath:");
                        sb3.append(srcPath);
                        sb3.append(" destPath:");
                        sb3.append(destPath);
                        return StringBuilderCache.release(sb3);
                    }
                    long availableBytes = IOUtils.getAvailableBytes(destPath);
                    long fileSize = IOUtils.getFileSize(srcPath);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[copyDirRecursive]: file size =  ");
                    sb4.append(fileSize);
                    sb4.append(" availableBytes = ");
                    sb4.append(availableBytes);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                    String strRelease = "success";
                    for (File file3 : fileArrListFiles) {
                        if (file3.isDirectory()) {
                            String path = file3.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(destPath);
                            sb5.append(file3.getName());
                            sb5.append(File.separator);
                            LIZIZ(path, StringBuilderCache.release(sb5));
                        } else {
                            String path2 = file3.getPath();
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(destPath);
                            sb6.append(file3.getName());
                            String strLIZLLL = LIZLLL(path2, StringBuilderCache.release(sb6));
                            if (!Intrinsics.areEqual(strLIZLLL, "success")) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(strRelease);
                                sb7.append(" [path:");
                                sb7.append(file3.getPath());
                                sb7.append(" copy error] ");
                                sb7.append(strLIZLLL);
                                sb7.append(' ');
                                strRelease = StringBuilderCache.release(sb7);
                            }
                        }
                    }
                    return strRelease;
                }
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("src file is emptysrcPath:");
            sb8.append(srcPath);
            sb8.append(" destPath:");
            sb8.append(destPath);
            return StringBuilderCache.release(sb8);
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("file path emptysrcPath:");
        sb9.append(srcPath);
        sb9.append(" destPath:");
        sb9.append(destPath);
        return StringBuilderCache.release(sb9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0250 A[Catch: all -> 0x045d, TryCatch #32 {all -> 0x045d, blocks: (B:72:0x013f, B:144:0x0242, B:146:0x0250, B:152:0x025e, B:183:0x02fa, B:185:0x0306, B:191:0x0314, B:222:0x03b0, B:224:0x03be, B:230:0x03cc), top: B:304:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x025e A[Catch: all -> 0x045d, TryCatch #32 {all -> 0x045d, blocks: (B:72:0x013f, B:144:0x0242, B:146:0x0250, B:152:0x025e, B:183:0x02fa, B:185:0x0306, B:191:0x0314, B:222:0x03b0, B:224:0x03be, B:230:0x03cc), top: B:304:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x026c A[Catch: IOException -> 0x0298, TryCatch #13 {IOException -> 0x0298, blocks: (B:154:0x0267, B:156:0x026c, B:158:0x0271, B:160:0x0276, B:161:0x0279), top: B:292:0x0267 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0271 A[Catch: IOException -> 0x0298, TryCatch #13 {IOException -> 0x0298, blocks: (B:154:0x0267, B:156:0x026c, B:158:0x0271, B:160:0x0276, B:161:0x0279), top: B:292:0x0267 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0276 A[Catch: IOException -> 0x0298, TryCatch #13 {IOException -> 0x0298, blocks: (B:154:0x0267, B:156:0x026c, B:158:0x0271, B:160:0x0276, B:161:0x0279), top: B:292:0x0267 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x028e A[Catch: IOException -> 0x029a, TryCatch #12 {IOException -> 0x029a, blocks: (B:162:0x0283, B:164:0x028e, B:166:0x0294), top: B:290:0x0283 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0306 A[Catch: all -> 0x045d, TryCatch #32 {all -> 0x045d, blocks: (B:72:0x013f, B:144:0x0242, B:146:0x0250, B:152:0x025e, B:183:0x02fa, B:185:0x0306, B:191:0x0314, B:222:0x03b0, B:224:0x03be, B:230:0x03cc), top: B:304:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0314 A[Catch: all -> 0x045d, TryCatch #32 {all -> 0x045d, blocks: (B:72:0x013f, B:144:0x0242, B:146:0x0250, B:152:0x025e, B:183:0x02fa, B:185:0x0306, B:191:0x0314, B:222:0x03b0, B:224:0x03be, B:230:0x03cc), top: B:304:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0322 A[Catch: IOException -> 0x034e, TryCatch #19 {IOException -> 0x034e, blocks: (B:193:0x031d, B:195:0x0322, B:197:0x0327, B:199:0x032c, B:200:0x032f), top: B:300:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0327 A[Catch: IOException -> 0x034e, TryCatch #19 {IOException -> 0x034e, blocks: (B:193:0x031d, B:195:0x0322, B:197:0x0327, B:199:0x032c, B:200:0x032f), top: B:300:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x032c A[Catch: IOException -> 0x034e, TryCatch #19 {IOException -> 0x034e, blocks: (B:193:0x031d, B:195:0x0322, B:197:0x0327, B:199:0x032c, B:200:0x032f), top: B:300:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0344 A[Catch: IOException -> 0x0350, TryCatch #17 {IOException -> 0x0350, blocks: (B:201:0x0339, B:203:0x0344, B:205:0x034a), top: B:298:0x0339 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03be A[Catch: all -> 0x045d, TryCatch #32 {all -> 0x045d, blocks: (B:72:0x013f, B:144:0x0242, B:146:0x0250, B:152:0x025e, B:183:0x02fa, B:185:0x0306, B:191:0x0314, B:222:0x03b0, B:224:0x03be, B:230:0x03cc), top: B:304:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03cc A[Catch: all -> 0x045d, TryCatch #32 {all -> 0x045d, blocks: (B:72:0x013f, B:144:0x0242, B:146:0x0250, B:152:0x025e, B:183:0x02fa, B:185:0x0306, B:191:0x0314, B:222:0x03b0, B:224:0x03be, B:230:0x03cc), top: B:304:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03da A[Catch: IOException -> 0x0408, TryCatch #7 {IOException -> 0x0408, blocks: (B:232:0x03d5, B:234:0x03da, B:236:0x03df, B:238:0x03e4, B:239:0x03e7, B:241:0x03fc, B:243:0x0402), top: B:286:0x03d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03df A[Catch: IOException -> 0x0408, TryCatch #7 {IOException -> 0x0408, blocks: (B:232:0x03d5, B:234:0x03da, B:236:0x03df, B:238:0x03e4, B:239:0x03e7, B:241:0x03fc, B:243:0x0402), top: B:286:0x03d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03e4 A[Catch: IOException -> 0x0408, TryCatch #7 {IOException -> 0x0408, blocks: (B:232:0x03d5, B:234:0x03da, B:236:0x03df, B:238:0x03e4, B:239:0x03e7, B:241:0x03fc, B:243:0x0402), top: B:286:0x03d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03fc A[Catch: IOException -> 0x0408, TryCatch #7 {IOException -> 0x0408, blocks: (B:232:0x03d5, B:234:0x03da, B:236:0x03df, B:238:0x03e4, B:239:0x03e7, B:241:0x03fc, B:243:0x0402), top: B:286:0x03d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0464 A[Catch: IOException -> 0x048f, TryCatch #16 {IOException -> 0x048f, blocks: (B:257:0x045f, B:259:0x0464, B:261:0x0469, B:263:0x046e, B:264:0x0471, B:266:0x0485, B:268:0x048b), top: B:296:0x045f }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0469 A[Catch: IOException -> 0x048f, TryCatch #16 {IOException -> 0x048f, blocks: (B:257:0x045f, B:259:0x0464, B:261:0x0469, B:263:0x046e, B:264:0x0471, B:266:0x0485, B:268:0x048b), top: B:296:0x045f }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x046e A[Catch: IOException -> 0x048f, TryCatch #16 {IOException -> 0x048f, blocks: (B:257:0x045f, B:259:0x0464, B:261:0x0469, B:263:0x046e, B:264:0x0471, B:266:0x0485, B:268:0x048b), top: B:296:0x045f }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0485 A[Catch: IOException -> 0x048f, TryCatch #16 {IOException -> 0x048f, blocks: (B:257:0x045f, B:259:0x0464, B:261:0x0469, B:263:0x046e, B:264:0x0471, B:266:0x0485, B:268:0x048b), top: B:296:0x045f }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0267 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x045f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x031d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e7  */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v16 */
    /* JADX WARN: Type inference failed for: r26v17 */
    /* JADX WARN: Type inference failed for: r26v18 */
    /* JADX WARN: Type inference failed for: r26v19 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v20 */
    /* JADX WARN: Type inference failed for: r26v22 */
    /* JADX WARN: Type inference failed for: r26v23 */
    /* JADX WARN: Type inference failed for: r26v24 */
    /* JADX WARN: Type inference failed for: r26v25, types: [java.nio.channels.FileChannel, java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r26v26 */
    /* JADX WARN: Type inference failed for: r26v27 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v5, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r26v6, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r26v7, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v10 */
    /* JADX WARN: Type inference failed for: r31v11 */
    /* JADX WARN: Type inference failed for: r31v12 */
    /* JADX WARN: Type inference failed for: r31v13 */
    /* JADX WARN: Type inference failed for: r31v14 */
    /* JADX WARN: Type inference failed for: r31v15 */
    /* JADX WARN: Type inference failed for: r31v16 */
    /* JADX WARN: Type inference failed for: r31v17 */
    /* JADX WARN: Type inference failed for: r31v18 */
    /* JADX WARN: Type inference failed for: r31v19 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v20 */
    /* JADX WARN: Type inference failed for: r31v21, types: [java.nio.channels.FileChannel, java.nio.channels.WritableByteChannel, java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r31v6, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r31v7, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r31v8, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r31v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v27, types: [java.nio.file.Path] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.String r30, java.lang.String r31) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.draft.DraftFileUtils.LIZLLL(java.lang.String, java.lang.String):java.lang.String");
    }
}
