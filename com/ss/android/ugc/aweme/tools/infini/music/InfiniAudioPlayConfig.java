package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0S08;
import X.C725640SRr;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniAudioPlayConfig {
    public final ObjectContainer LIZ;
    public final CreationData LIZIZ;
    public final InfiniWindowsPreviewApi LIZJ;
    public final C0S08 LIZLLL;

    public final boolean LIZLLL() {
        if (!CreationReviewerExtKt.LLZZZZ(this.LIZIZ) && this.LIZJ.Ae().LIZJ() && CreationReviewerExtKt.b(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if ((this.LIZJ.Ae().LJFF() || (InfiniPackDataReviewerExtKt.LJJJJLL(this.LIZJ.r5().getData()) && !InfiniPackDataReviewerExtKt.LJJJLZIJ(this.LIZJ.r5().getData()))) && !CreationReviewerExtKt.LLIZLLLIL(this.LIZIZ) && !CreationReviewerExtKt.LLIILII(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        boolean z;
        if (this.LIZIZ.fromDraft() && CreationReviewerExtKt.LLILLIZIL(this.LIZIZ)) {
            z = true;
        } else {
            z = false;
        }
        if (!CreationReviewerExtKt.LLLLLJLJLL(this.LIZIZ) && LIZLLL() && !z) {
            return true;
        }
        return false;
    }

    public final void LIZ(AudioPlayComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        component.b = new C725640SRr(new InfiniAudioPlayConfig$init$1(this), new InfiniAudioPlayConfig$init$2(this), new InfiniAudioPlayConfig$init$3(this));
    }

    public InfiniAudioPlayConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = diContainer;
        Object objLJII = diContainer.LJII(null, CreationData.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.LIZIZ = (CreationData) objLJII;
        Object objLJII2 = diContainer.LJII(null, InfiniWindowsPreviewApi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        this.LIZJ = (InfiniWindowsPreviewApi) objLJII2;
        this.LIZLLL = (C0S08) diContainer.LJIILIIL(null, C0S08.class);
    }
}
