package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0TW1;
import X.C0TWK;
import X.C426320Ggt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.CutSameModel;
import com.ss.ugc.aweme.creative.EditVideoSegmentData;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class CutSameSaveHandler extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        SmartVideoModel smartVideo;
        List<SVMediaItem> svSelectedTemplateMediaItemList;
        final CutSameModel cutsame;
        List<SVMediaItem> svSelectedTemplateMediaItemList2;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        ArrayList<ImportVideoInfo> arrayListLJJLI = awemeDraft.LJJLI();
        if (arrayListLJJLI != null) {
            Iterator<ImportVideoInfo> it = arrayListLJJLI.iterator();
            while (it.hasNext()) {
                final ImportVideoInfo next = it.next();
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(next) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSameSaveHandler$getDraftSaveCommand$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((ImportVideoInfo) this.receiver).getImportPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj) {
                        ((ImportVideoInfo) this.receiver).setImportPath((String) obj);
                    }
                }, null, DraftResourceType.CUT_SAME, false));
            }
        }
        SmartVideoModel smartVideo2 = awemeDraft.LJJIJ().getSmartVideo();
        if (smartVideo2 != null && (svSelectedTemplateMediaItemList2 = smartVideo2.getSvSelectedTemplateMediaItemList()) != null) {
            for (final Object obj : svSelectedTemplateMediaItemList2) {
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(obj) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSameSaveHandler$getDraftSaveCommand$2$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((SVMediaItem) this.receiver).getSource();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj2) {
                        ((SVMediaItem) this.receiver).setSource((String) obj2);
                    }
                }, null, DraftResourceType.CUT_SAME, false));
            }
        }
        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        if (awemeDraftModelLJJIJ != null && (cutsame = awemeDraftModelLJJIJ.getCutsame()) != null) {
            arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(cutsame) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSameSaveHandler$getDraftSaveCommand$3$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((CutSameModel) this.receiver).getConcatFilePath();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj2) {
                    ((CutSameModel) this.receiver).setConcatFilePath((String) obj2);
                }
            }, null, DraftResourceType.CUT_SAME, false));
            for (final Object obj2 : cutsame.getSrcVideoDataList()) {
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(obj2) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSameSaveHandler$getDraftSaveCommand$3$2$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((EditVideoSegmentData) this.receiver).getVideoPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj3) {
                        ((EditVideoSegmentData) this.receiver).setVideoPath((String) obj3);
                    }
                }, null, DraftResourceType.CUT_SAME, false));
            }
        }
        AwemeDraftModel awemeDraftModelLJJIJ2 = awemeDraft.LJJIJ();
        if (awemeDraftModelLJJIJ2 != null && (smartVideo = awemeDraftModelLJJIJ2.getSmartVideo()) != null && (svSelectedTemplateMediaItemList = smartVideo.getSvSelectedTemplateMediaItemList()) != null) {
            for (final Object obj3 : svSelectedTemplateMediaItemList) {
                arrayList.add(C0TWK.LJ(new MutablePropertyReference0Impl(obj3) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSameSaveHandler$getDraftSaveCommand$4$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((SVMediaItem) this.receiver).getSource();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj4) {
                        ((SVMediaItem) this.receiver).setSource((String) obj4);
                    }
                }, null, DraftResourceType.CUT_SAME, false));
            }
        }
        return arrayList;
    }
}
