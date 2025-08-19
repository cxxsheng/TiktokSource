package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C712020Rpd;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SwitchRewindOperation extends BaseOperation {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(NLETrackType.VIDEO);
        arrayList.add(NLETrackType.AUDIO);
        arrayList.add(NLETrackType.MV);
        nleModel.LJJLJLI(arrayList, false);
        LJFF("2. track forEach ");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            if (!TextUtils.isEmpty(C712020Rpd.LJIIIIZZ(next))) {
                next.setEnable(false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("2. REVERSE_TRACK true ");
                sb.append(next.getUUID());
                LJFF(StringBuilderCache.release(sb));
            } else if (next.LJJLIIIJ() && TextUtils.isEmpty(C712020Rpd.LJIIIIZZ(next))) {
                next.setEnable(true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("2. Original Main_Track false ");
                sb2.append(next.getUUID());
                LJFF(StringBuilderCache.release(sb2));
            } else if (Intrinsics.areEqual(C712020Rpd.LIZIZ(next), "ORIGIN")) {
                next.setEnable(true);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("2. Original Audio false ");
                sb3.append(next.getUUID());
                LJFF(StringBuilderCache.release(sb3));
            } else {
                if (next.LJJLJ() != NLETrackType.EFFECT) {
                    String strLJIIJ = C712020Rpd.LJIIJ(next);
                    if (strLJIIJ != null) {
                        switch (strLJIIJ.hashCode()) {
                            case -1847839924:
                                if (!strLJIIJ.equals("TEXT_TEMPLATE")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 2251950:
                                if (!strLJIIJ.equals("INFO")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 2571565:
                                if (!strLJIIJ.equals("TEXT")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 69775675:
                                if (!strLJIIJ.equals("IMAGE")) {
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                next.setRewind(false);
            }
        }
    }
}
