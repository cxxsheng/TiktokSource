package com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor.inputpanel;

import X.C1061610dci;
import X.InterfaceC1061750dcw;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class JsbInputControllerBravo {
    public final C1061610dci LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public Comment LIZLLL;
    public String LJ;
    public String LJFF;

    public final boolean LIZ() {
        if (Intrinsics.areEqual(this.LIZ.LIZIZ.getServiceID().toString(), "1203")) {
            return true;
        }
        Boolean bizPublish = this.LIZ.LIZIZ.getBizPublish();
        if (bizPublish != null) {
            return bizPublish.booleanValue();
        }
        return false;
    }

    public final int LIZJ() {
        Map<String, Object> inputTextConfig;
        Map<String, Object> inputTextConfig2;
        InterfaceC1061750dcw inputConfig = this.LIZ.LIZIZ.getInputConfig();
        Object orDefault = null;
        if (inputConfig != null && (inputTextConfig = inputConfig.getInputTextConfig()) != null && inputTextConfig.getOrDefault("textMaxLength", null) != null) {
            InterfaceC1061750dcw inputConfig2 = this.LIZ.LIZIZ.getInputConfig();
            if (inputConfig2 != null && (inputTextConfig2 = inputConfig2.getInputTextConfig()) != null) {
                orDefault = inputTextConfig2.getOrDefault("textMaxLength", null);
            }
            return Integer.parseInt(String.valueOf(orDefault));
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0288  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v40, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v42, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 1445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor.inputpanel.JsbInputControllerBravo.LIZLLL():void");
    }

    public JsbInputControllerBravo(C1061610dci param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(20));
    }

    public static boolean LIZIZ(String str, InputContent inputContent) {
        int i;
        boolean z;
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
        if (TextUtils.isEmpty(str.subSequence(i2, length + 1).toString()) && (inputContent == null || !inputContent.LIZIZ())) {
            return true;
        }
        return false;
    }
}
