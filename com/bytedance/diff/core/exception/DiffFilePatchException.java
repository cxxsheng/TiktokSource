package com.bytedance.diff.core.exception;

import X.C0HGD;
import X.C0HGE;
import X.C19773312Hw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes3.dex */
public class DiffFilePatchException extends PatchException {
    @Override // com.bytedance.diff.core.exception.PatchException
    public int getErrorCode() {
        return 1004;
    }

    public DiffFilePatchException(C19773312Hw c19773312Hw, File file, int i) {
        this(c19773312Hw, file, i, null);
    }

    public DiffFilePatchException(C19773312Hw c19773312Hw, File file, int i, Throwable th) {
        StringBuilder sb = new StringBuilder("Failed to patch the diff file. ");
        sb.append(c19773312Hw.toString());
        try {
            sb.append("\n");
            sb.append("algorithmCode: ");
            sb.append(i);
            sb.append("\n");
            sb.append("outputNewFileLength: ");
            sb.append(file.length());
            sb.append("\n");
            C0HGE c0hgeLIZ = C0HGD.LIZ(c19773312Hw.LIZJ.LIZJ).LIZ(file);
            sb.append("outputNewFilePkgVerify: ");
            sb.append(c0hgeLIZ.toString());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.diff.co.exc8.DiffFilePatchException", "createErrorMsg", "java/lang/Throwable", ProfileManager.VERSION);
        }
        super(sb.toString(), th);
    }
}
