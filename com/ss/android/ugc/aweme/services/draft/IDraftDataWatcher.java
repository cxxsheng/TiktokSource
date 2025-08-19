package com.ss.android.ugc.aweme.services.draft;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public interface IDraftDataWatcher {

    public interface DraftDataCallback {
        void onDraftDelete(List<? extends AwemeDraft> list, boolean z);

        void onDraftSave(AwemeDraft awemeDraft);

        void onDraftUpdate(AwemeDraft awemeDraft);
    }

    public static abstract class DraftDataCallbackAdapter implements DraftDataCallback {
        @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
        public void onDraftDelete(List<? extends AwemeDraft> draft, boolean z) {
            Intrinsics.checkNotNullParameter(draft, "draft");
        }

        @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
        public void onDraftSave(AwemeDraft draft) {
            Intrinsics.checkNotNullParameter(draft, "draft");
        }

        @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
        public void onDraftUpdate(AwemeDraft draft) {
            Intrinsics.checkNotNullParameter(draft, "draft");
        }
    }

    void notifyDraftDelete(List<? extends AwemeDraft> list, boolean z);

    void notifyDraftSave(AwemeDraft awemeDraft);

    void notifyDraftUpdate(AwemeDraft awemeDraft);

    void registerListener(DraftDataCallback draftDataCallback);

    void unregisterListener(DraftDataCallback draftDataCallback);
}
