package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniComposerExtKt {
    public static final boolean isSingleImage(InfiniComposer infiniComposer) {
        Intrinsics.checkNotNullParameter(infiniComposer, "<this>");
        if (infiniComposer.getPacks().size() != 1 || ((PackComposer) CollectionsKt___CollectionsKt.first((List) infiniComposer.getPacks())).getClips().size() != 1 || ((ClipComposer) CollectionsKt___CollectionsKt.first((List) ((PackComposer) CollectionsKt___CollectionsKt.first((List) infiniComposer.getPacks())).getClips())).getType() != InfiniResourceMode.IMAGE) {
            return false;
        }
        return true;
    }
}
