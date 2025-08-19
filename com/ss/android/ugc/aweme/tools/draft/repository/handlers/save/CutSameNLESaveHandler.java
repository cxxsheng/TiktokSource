package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0TW1;
import X.C0TWK;
import X.C1893500zGT;
import X.C426320Ggt;
import X.C750150TNy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class CutSameNLESaveHandler extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        EditPreviewInfo editPreviewInfoLLFFF;
        String name;
        String videoPath;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI != null && (editPreviewInfoLLFFF = c750150TNyLJJJJI.LLFFF()) != null) {
            int i = 0;
            for (Object obj : editPreviewInfoLLFFF.getVideoList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final EditVideoSegment editVideoSegment = (EditVideoSegment) obj;
                MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(editVideoSegment) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSameNLESaveHandler$getDraftSaveCommand$1$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((EditVideoSegment) this.receiver).getVideoPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj2) {
                        ((EditVideoSegment) this.receiver).setVideoPath((String) obj2);
                    }
                };
                if (C1893500zGT.LIZJ(editVideoSegment.getVideoPath()) || ((videoPath = editVideoSegment.getVideoPath()) != null && videoPath.length() != 0 && FileAdapterUtils.LJIJJLI(videoPath) && FileAdapterUtils.LJIJ(videoPath, true))) {
                    name = new File(editVideoSegment.getVideoPath()).getName();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cutsame_import_");
                    sb.append(i);
                    sb.append(".mp4");
                    name = StringBuilderCache.release(sb);
                }
                DraftResourceType draftResourceType = DraftResourceType.IMPORT;
                arrayList.add(C0TWK.LJ(mutablePropertyReference0Impl, name, draftResourceType, false));
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(editVideoSegment) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSameNLESaveHandler$getDraftSaveCommand$1$1$2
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
