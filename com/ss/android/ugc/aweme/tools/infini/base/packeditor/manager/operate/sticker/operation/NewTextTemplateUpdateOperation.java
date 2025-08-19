package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C713950Rsk;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NewTextTemplateUpdateOperation extends BaseOperation {
    public final TextTemplateParams LIZLLL;

    public NewTextTemplateUpdateOperation(TextTemplateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(NLETrackSlot slot) {
        String string;
        Intrinsics.checkNotNullParameter(slot, "slot");
        slot.LJJIIJ(this.LIZLLL.getLayer());
        slot.LJJIJLIJ(this.LIZLLL.getStartTime() * 1000);
        long endTime = -2;
        if (this.LIZLLL.getEndTime() != -2) {
            endTime = this.LIZLLL.getEndTime() * 1000;
        }
        slot.LJJIII(endTime);
        slot.LJJIL(C713950Rsk.LIZ(this.LIZLLL.getX()));
        if (this.LIZLLL.getAlpha() == 0.0f) {
            slot.LJJIZ(10086.0f);
        } else {
            slot.LJJIZ(C713950Rsk.LIZIZ(this.LIZLLL.getY()));
        }
        slot.LJJIJIL(this.LIZLLL.getRotation());
        slot.LJJIJL(this.LIZLLL.getScale());
        Integer num = this.LIZLLL.w;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        slot.setExtra("textColor", string);
        for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
            String str = this.LIZLLL.z.get(textTemplateBizDataKey);
            if (str == null) {
                if (slot.hasExtra(textTemplateBizDataKey.name())) {
                    slot.removeExtraWithKey(textTemplateBizDataKey.name());
                }
            } else {
                slot.setExtra(textTemplateBizDataKey.name(), str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0396 A[LOOP:3: B:168:0x0390->B:170:0x0396, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0633  */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel r19) {
        /*
            Method dump skipped, instructions count: 1962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.NewTextTemplateUpdateOperation.LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel):void");
    }
}
