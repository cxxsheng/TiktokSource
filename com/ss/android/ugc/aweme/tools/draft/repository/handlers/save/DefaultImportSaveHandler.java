package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0TW1;
import X.C0TWK;
import X.C426320Ggt;
import X.C750150TNy;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class DefaultImportSaveHandler extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        C750150TNy c750150TNyLJJJJI;
        EditPreviewInfo editPreviewInfoLLFFF;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null && (c750150TNyLJJJJI = awemeDraft.LJJJJI()) != null && (editPreviewInfoLLFFF = c750150TNyLJJJJI.LLFFF()) != null) {
            int i = 0;
            for (final Object obj : editPreviewInfoLLFFF.getVideoList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(obj) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.DefaultImportSaveHandler$getDraftSaveCommand$1$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((EditVideoSegment) this.receiver).getVideoPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj2) {
                        ((EditVideoSegment) this.receiver).setVideoPath((String) obj2);
                    }
                };
                DraftResourceType draftResourceType = DraftResourceType.IMPORT;
                arrayList.add(C0TWK.LJ(mutablePropertyReference0Impl, null, draftResourceType, false));
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(obj) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.DefaultImportSaveHandler$getDraftSaveCommand$1$1$2
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((EditVideoSegment) this.receiver).getAudioPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj2) {
                        ((EditVideoSegment) this.receiver).setAudioPath((String) obj2);
                    }
                }, null, draftResourceType, false));
                i = i2;
            }
        }
        return arrayList;
    }
}
