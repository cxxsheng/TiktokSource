package com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud;

import X.AbstractC2228821C5d;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import java.io.File;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class CloudDownloadFileApiHandler extends AbstractC2228821C5d {
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudDownloadFileApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CloudDownloadFileApiHandler";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 55));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 56));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 57));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 211));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    @Override // X.AbstractC2228821C5d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2228841C5f r8, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r9) {
        /*
            r7 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r3 = r7.LIZIZ
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "envId: "
            r4.<init>(r0)
            java.lang.String r0 = r8.LIZIZ
            r4.append(r0)
            java.lang.String r6 = ", "
            r4.append(r6)
            java.lang.Integer r5 = r8.LJFF
            if (r5 == 0) goto L3d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "downloadTaskId: "
            r1.append(r0)
            int r0 = r5.intValue()
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L3f
        L3d:
            java.lang.String r0 = ""
        L3f:
            r4.append(r0)
            java.lang.String r0 = "cloudPath: "
            r4.append(r0)
            java.lang.String r0 = r8.LIZJ
            r4.append(r0)
            java.lang.String r0 = ", filePath: "
            r4.append(r0)
            java.lang.String r0 = r8.LIZLLL
            r4.append(r0)
            java.lang.String r0 = ", timeout: "
            r4.append(r0)
            java.lang.Long r0 = r8.LJ
            long r0 = r0.longValue()
            r4.append(r0)
            java.lang.String r1 = r4.toString()
            r0 = 0
            r2[r0] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)
            com.bytedance.bdp.appbase.base.bdptask.BdpTask$TaskType r2 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.TaskType.IO
            kotlin.jvm.internal.ALambdaS320S0300000_47 r1 = new kotlin.jvm.internal.ALambdaS320S0300000_47
            r0 = 8
            r1.<init>(r7, r8, r9, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudDownloadFileApiHandler.LIZ(X.1C5f, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public final File buildDestFile(BdpDownloadRequest bdpDownloadRequest, BdpDownloadResponse bdpDownloadResponse) {
        String strSubstring;
        String strValueOf;
        int i;
        boolean z;
        String path = Uri.parse(bdpDownloadRequest.getUrl()).getPath();
        if (path != null && StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, ".", 0, false, 6, (Object) null) > 0) {
            strSubstring = path.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, ".", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        if (TextUtils.isEmpty(strSubstring)) {
            for (Object obj : new Regex(";").split(bdpDownloadResponse.getHeaders().getHeaderString("Content-Type"), 0).toArray(new String[0])) {
                String str = (String) obj;
                if (str.length() > 0) {
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int length = str.length() - 1;
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 <= length) {
                        if (!z2) {
                            i = i2;
                        } else {
                            i = length;
                        }
                        if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z2) {
                            if (!z) {
                                z2 = true;
                            } else {
                                i2++;
                            }
                        } else {
                            if (!z) {
                                break;
                            }
                            length--;
                        }
                    }
                    String extensionFromMimeType = singleton.getExtensionFromMimeType(str.subSequence(i2, length + 1).toString());
                    if (extensionFromMimeType != null && extensionFromMimeType.length() > 0) {
                        strSubstring = extensionFromMimeType;
                    }
                }
            }
        }
        if (strSubstring != null && strSubstring.length() != 0) {
            strValueOf = String.format("%s.%s", Arrays.copyOf(new Object[]{String.valueOf(System.currentTimeMillis()), strSubstring}, 2));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        } else {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        File file = new File((String) this.LIZJ.getValue(), strValueOf);
        if (file.exists()) {
            IOUtils.delete(file);
        }
        return file;
    }
}
