package com.ss.android.ugc.gamora.editor.cutvideo.controller;

import X.AbstractC713460Rrx;
import X.C0S1H;
import X.C1ALD;
import X.C715310Ruw;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import kotlin.jvm.internal.ALambdaS1S2301000_17;
import kotlin.jvm.internal.ALambdaS8S0202000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class EditCutVideoEditorPresenter extends AbstractC713460Rrx {
    public C1ALD LIZIZ;

    public final void LIZIZ(MultiEditVideoRecordData multiEditVideoRecordData, int i, int i2) {
        C0S1H c0s1h = this.LIZ;
        if (c0s1h != null) {
            C715310Ruw.LIZLLL("", c0s1h, new ALambdaS8S0202000_17(multiEditVideoRecordData, i2, c0s1h, i, 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LIZ(int i, int i2, String path, String str) {
        NLETrackType nLETrackType;
        C0S1H c0s1h;
        Intrinsics.checkNotNullParameter(path, "path");
        if (i != 0 && (c0s1h = this.LIZ) != null) {
            c0s1h.LLILII();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (i == 0) {
            nLETrackType = NLETrackType.VIDEO;
        } else {
            nLETrackType = NLETrackType.AUDIO;
        }
        C0S1H c0s1h2 = this.LIZ;
        Intrinsics.checkNotNull(c0s1h2);
        C715310Ruw.LIZLLL("getFileClipInfo", c0s1h2, new ALambdaS1S2301000_17(this, (EditCutVideoEditorPresenter) nLETrackType, (NLETrackType) str, (String) i2, (int) objectRef, (Ref.ObjectRef<String>) path, (String) 1));
        return (String) objectRef.element;
    }
}
