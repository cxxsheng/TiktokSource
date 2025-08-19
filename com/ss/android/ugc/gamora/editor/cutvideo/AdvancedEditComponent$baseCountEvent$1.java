package com.ss.android.ugc.gamora.editor.cutvideo;

import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class AdvancedEditComponent$baseCountEvent$1 extends FunctionReferenceImpl implements Function0<List<? extends VideoSegment>> {
    public AdvancedEditComponent$baseCountEvent$1(Object obj) {
        super(0, obj, AdvancedEditComponent.class, "getAllVideoSegmentList", "getAllVideoSegmentList()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends VideoSegment> invoke() {
        return ((AdvancedEditComponent) this.receiver).LJIJJLI();
    }
}
