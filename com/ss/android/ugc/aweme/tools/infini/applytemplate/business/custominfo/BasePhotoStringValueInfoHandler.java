package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C407340FrN;
import X.C409480Fup;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import java.util.Iterator;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public abstract class BasePhotoStringValueInfoHandler extends BaseStringValueInfoHandler {
    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BaseStringValueInfoHandler, X.InterfaceC534590Kr8
    public final Object LIZ(NPCustomSlotInfo nPCustomSlotInfo, String str, Continuation continuation) {
        return LIZLLL(this, str, nPCustomSlotInfo, continuation);
    }

    public Map<String, Function3<NPCustomSlotInfo, String, Continuation<? super String>, Object>> LJ() {
        return null;
    }

    public C407340FrN LJFF(C409480Fup textStickerMap, String value) {
        Object next;
        Intrinsics.checkNotNullParameter(textStickerMap, "textStickerMap");
        Intrinsics.checkNotNullParameter(value, "value");
        Iterator<T> it = textStickerMap.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals(value, ((C407340FrN) next).LIZIZ(), true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C407340FrN) next;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01bd, code lost:
    
        r1 = r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01b2 -> B:77:0x01b8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZLLL(com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler r15, java.lang.String r16, com.bytedance.creationkit.jni.NPCustomSlotInfo r17, kotlin.coroutines.Continuation<? super com.bytedance.ies.nle.editor_jni.NLEPreprocessResource> r18) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler.LIZLLL(com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler, java.lang.String, com.bytedance.creationkit.jni.NPCustomSlotInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
