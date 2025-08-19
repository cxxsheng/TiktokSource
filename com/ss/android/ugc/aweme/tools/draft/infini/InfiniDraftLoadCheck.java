package com.ss.android.ugc.aweme.tools.draft.infini;

import X.C715310Ruw;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniDraftLoadCheck {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniProjectData editorData = creationData.getEditorData();
        if (editorData.getPackData().size() == 1) {
            InfiniPackData infiniPackData = editorData.getPackData().get(0);
            if ((infiniPackData.getOriginDataList().size() == 1 && infiniPackData.getOriginDataList().get(0).getType() == InfiniResourceMode.IMAGE) || infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                C715310Ruw.LJ("", new ALambdaS542S0200000_17(infiniPackData, creationData, 39));
            }
        }
    }
}
