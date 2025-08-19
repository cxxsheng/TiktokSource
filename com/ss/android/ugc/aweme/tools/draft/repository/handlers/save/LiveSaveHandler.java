package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0TW1;
import X.C0TWK;
import X.C426320Ggt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class LiveSaveHandler extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        EditPreviewInfo editPreviewInfoLJIIIZ;
        AwemeDraftModel awemeDraftModelLJJIJ;
        final LiveModel live;
        ArrayList<ImportVideoInfo> arrayListLJJLI;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null && (arrayListLJJLI = awemeDraft.LJJLI()) != null) {
            Iterator<ImportVideoInfo> it = arrayListLJJLI.iterator();
            while (it.hasNext()) {
                final ImportVideoInfo next = it.next();
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(next) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.LiveSaveHandler$getDraftSaveCommand$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((ImportVideoInfo) this.receiver).getImportPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj) {
                        ((ImportVideoInfo) this.receiver).setImportPath((String) obj);
                    }
                }, null, DraftResourceType.LIVE, false));
            }
        }
        AwemeDraft awemeDraft2 = params.LIZIZ;
        if (awemeDraft2 != null && (awemeDraftModelLJJIJ = awemeDraft2.LJJIJ()) != null && (live = awemeDraftModelLJJIJ.getLive()) != null) {
            arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(live) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.LiveSaveHandler$getDraftSaveCommand$2$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((LiveModel) this.receiver).getFilePath();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((LiveModel) this.receiver).setFilePath((String) obj);
                }
            }, null, DraftResourceType.LIVE, false));
        }
        AwemeDraft awemeDraft3 = params.LIZIZ;
        if (awemeDraft3 != null && (editPreviewInfoLJIIIZ = AwemeDraftExtension.LJIIIZ(awemeDraft3)) != null) {
            for (final Object obj : editPreviewInfoLJIIIZ.getVideoList()) {
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(obj) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.LiveSaveHandler$getDraftSaveCommand$3$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((EditVideoSegment) this.receiver).getVideoPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj2) {
                        ((EditVideoSegment) this.receiver).setVideoPath((String) obj2);
                    }
                }, null, DraftResourceType.LIVE, false));
            }
        }
        return arrayList;
    }
}
