package com.ss.android.ugc.aweme.miniapp.webviewpage.independent.file;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.tt.miniapp.util.ToolUtils;

/* loaded from: classes4.dex */
public final class ReadFileHelper {
    public static final ReadFileHelper LIZ = new ReadFileHelper();

    public static ReadFileEntity$Result LIZ(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            String strDecodeByteArrayToString = ToolUtils.decodeByteArrayToString(bArr, str);
            if (strDecodeByteArrayToString == null) {
                return new ReadFileEntity$Result(ResultType.FAIL);
            }
            return new ReadFileEntity$Result(ResultType.SUCCESS, strDecodeByteArrayToString);
        }
        return new ReadFileEntity$Result(ResultType.SUCCESS, bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0112, code lost:
    
        if (com.tt.miniapp.base.path.PathUtil.isPathEqualsOrStartsWithPrefix(r1, r2.LIZ(com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT)) != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result LIZIZ(com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Request r12, com.bytedance.bdp.bdpbase.schema.SchemaInfo r13, android.content.Context r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.file.ReadFileHelper.LIZIZ(com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Request, com.bytedance.bdp.bdpbase.schema.SchemaInfo, android.content.Context):com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result");
    }
}
