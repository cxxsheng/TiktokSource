package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$44 extends FunctionReferenceImpl implements Function0<Integer> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$44(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "currentPosition", "currentPosition()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        long jFc1 = newInfiniSubtitleViewComponent.O0().fc1() / 1000;
        Iterator<UtteranceWithWords> it = newInfiniSubtitleViewComponent.Q0().B61().iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UtteranceWithWords next = it.next();
            if (next.getStartTime() <= jFc1 && next.getEndTime() >= jFc1) {
                if (i2 >= 0) {
                    i = i2;
                }
            } else {
                i2++;
            }
        }
        return Integer.valueOf(i);
    }
}
