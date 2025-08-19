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
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class ReverseSaveHandler extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        C750150TNy c750150TNyLJJJJI;
        final EditPreviewInfo editPreviewInfoLLFFF;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null && (c750150TNyLJJJJI = awemeDraft.LJJJJI()) != null && (editPreviewInfoLLFFF = c750150TNyLJJJJI.LLFFF()) != null) {
            if (editPreviewInfoLLFFF.getReverseAudioArray() != null && editPreviewInfoLLFFF.getReverseVideoArray() != null) {
                MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(editPreviewInfoLLFFF) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.ReverseSaveHandler$getDraftSaveCommand$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((EditPreviewInfo) this.receiver).getReverseAudioArray();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj) {
                        ((EditPreviewInfo) this.receiver).setReverseAudioArray((String[]) obj);
                    }
                };
                DraftResourceType draftResourceType = DraftResourceType.REVERSE;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new C0TW1[]{C0TWK.LIZIZ(mutablePropertyReference0Impl, draftResourceType), C0TWK.LIZIZ(new MutablePropertyReference0Impl(editPreviewInfoLLFFF) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.ReverseSaveHandler$getDraftSaveCommand$2
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((EditPreviewInfo) this.receiver).getReverseVideoArray();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj) {
                        ((EditPreviewInfo) this.receiver).setReverseVideoArray((String[]) obj);
                    }
                }, draftResourceType)});
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
