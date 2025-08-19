package com.ss.android.ugc.gamora.editor.cutvideo;

import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class AdvancedEditComponent$mobChangeSyncMode$2 extends FunctionReferenceImpl implements Function0<String> {
    public AdvancedEditComponent$mobChangeSyncMode$2(Object obj) {
        super(0, obj, AdvancedEditComponent.class, "getContentType", "getContentType()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        AdvancedEditComponent advancedEditComponent = (AdvancedEditComponent) this.receiver;
        if (advancedEditComponent.i) {
            return "sound_sync";
        }
        return VideoPublishEditModelExtKt.LJIL(advancedEditComponent.T0());
    }
}
