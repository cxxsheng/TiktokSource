package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712610Rqa;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioFilterDeleteOperation extends BaseOperation {
    public final C712610Rqa LIZLLL;

    public AudioFilterDeleteOperation(C712610Rqa params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLEFilter nLEFilter;
        String uuid;
        ArrayList<NLEFilter> arrayListLJJLI;
        NLEFilter next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJLIIIJJIZ = nleModel.LJJLIIIJJIZ(this.LIZLLL.LIZIZ);
        String uuid2 = null;
        if (nLETrackLJJLIIIJJIZ != null && (arrayListLJJLI = nLETrackLJJLIIIJJIZ.LJJLI()) != null) {
            Iterator<NLEFilter> it = arrayListLJJLI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getUUID(), this.LIZLLL.LIZJ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            nLEFilter = next;
        } else {
            nLEFilter = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1.find theTrack");
        if (nLETrackLJJLIIIJJIZ != null) {
            uuid = nLETrackLJJLIIIJJIZ.getUUID();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(" theFilter ");
        if (nLEFilter != null) {
            uuid2 = nLEFilter.getUUID();
        }
        sb.append(uuid2);
        LJFF(StringBuilderCache.release(sb));
        if (nLEFilter != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" 1.remove theFilter ");
            sb2.append(nLEFilter.getUUID());
            LJFF(StringBuilderCache.release(sb2));
            nLETrackLJJLIIIJJIZ.LJJZZI(nLEFilter);
        }
    }
}
