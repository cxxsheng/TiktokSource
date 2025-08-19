package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.ChapterPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailEditUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Boolean> {
    public ChapterDetailEditUIComponent$sceneActions$1$4(Object obj) {
        super(0, obj, ChapterDetailEditUIComponent.class, "isKnowledgeView", "isKnowledgeView()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        Iterator it = ((ArrayList) ((ChapterDetailEditUIComponent) this.receiver).t0().g).iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            List<ChapterPoint> points = ((ChapterDetail) it.next()).getPoints();
            if (points != null && !points.isEmpty()) {
                z = true;
                break;
            }
        }
        return Boolean.valueOf(z);
    }
}
