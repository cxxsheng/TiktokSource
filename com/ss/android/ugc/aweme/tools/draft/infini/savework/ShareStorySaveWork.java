package com.ss.android.ugc.aweme.tools.draft.infini.savework;

import X.C0SRG;
import X.C2268221DjV;
import X.C2315281FdD;
import X.C715310Ruw;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftFileUtils;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ViewContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes11.dex */
public final class ShareStorySaveWork {
    public final CreationData LIZ;

    public final void LIZ() {
        String creationId;
        DynamicLayout dynamicLayoutLJJJJIZL;
        ViewContainer container;
        String strReplace$default;
        String animationJson;
        String strReplace$default2;
        String dynamicLayout;
        EditContextModel editContextModel = this.LIZ.getEditContextModel();
        if (editContextModel != null && (creationId = editContextModel.getCreationId()) != null && (dynamicLayoutLJJJJIZL = CreationReviewerExtKt.LJJJJIZL(this.LIZ)) != null && (container = dynamicLayoutLJJJJIZL.getContainer()) != null) {
            String absolutePath = C2268221DjV.LIZ().LJLL().LJ(creationId).LIZ.getAbsolutePath();
            List listFindAllView = DynamicLayoutExtKt.findAllView(container, ImageView.class);
            String dynamicLayout2 = null;
            if (listFindAllView != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listFindAllView) {
                    ImageView imageView = (ImageView) obj;
                    if ((!StringsKt__StringsKt.isBlank(imageView.getUrl())) && new File(imageView.getUrl()).isFile()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ImageView imageView2 = (ImageView) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(imageView2.getUrl());
                    sb.append("       ");
                    sb.append(absolutePath);
                    sb.append('/');
                    String strLJI = C2315281FdD.LJI(imageView2.getUrl());
                    if (strLJI == null) {
                        strLJI = "";
                    }
                    sb.append(strLJI);
                    StringBuilderCache.release(sb);
                    String url = imageView2.getUrl();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(absolutePath);
                    sb2.append("/share_story/");
                    String strLJI2 = C2315281FdD.LJI(imageView2.getUrl());
                    if (strLJI2 == null) {
                        strLJI2 = "";
                    }
                    sb2.append(strLJI2);
                    arrayList2.add(TuplesKt.to(url, StringBuilderCache.release(sb2)));
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    if (!Intrinsics.areEqual(pair.getFirst(), pair.getSecond())) {
                        String strLIZJ = DraftFileUtils.LIZJ((String) pair.getFirst(), (String) pair.getSecond());
                        if (Intrinsics.areEqual(strLIZJ, "success") && strLIZJ != null) {
                            ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
                            if (shareToStoryModel != null) {
                                ShareToStoryModel shareToStoryModel2 = this.LIZ.getShareToStoryModel();
                                if (shareToStoryModel2 != null && (dynamicLayout = shareToStoryModel2.getDynamicLayout()) != null) {
                                    strReplace$default2 = StringsKt__StringsJVMKt.replace$default(dynamicLayout, (String) pair.getFirst(), (String) pair.getSecond(), false, 4, (Object) null);
                                } else {
                                    strReplace$default2 = null;
                                }
                                shareToStoryModel.setDynamicLayout(strReplace$default2);
                            }
                            ShareToStoryModel shareToStoryModel3 = this.LIZ.getShareToStoryModel();
                            if (shareToStoryModel3 != null) {
                                ShareToStoryModel shareToStoryModel4 = this.LIZ.getShareToStoryModel();
                                if (shareToStoryModel4 != null && (animationJson = shareToStoryModel4.getAnimationJson()) != null) {
                                    strReplace$default = StringsKt__StringsJVMKt.replace$default(animationJson, (String) pair.getFirst(), (String) pair.getSecond(), false, 4, (Object) null);
                                } else {
                                    strReplace$default = null;
                                }
                                shareToStoryModel3.setAnimationJson(strReplace$default);
                            }
                        }
                    }
                }
                ShareToStoryModel shareToStoryModel5 = this.LIZ.getShareToStoryModel();
                if (shareToStoryModel5 != null) {
                    dynamicLayout2 = shareToStoryModel5.getDynamicLayout();
                }
                final String string = new JSONArray(dynamicLayout2).get(0).toString();
                ShareToStoryModel shareToStoryModel6 = this.LIZ.getShareToStoryModel();
                if (shareToStoryModel6 != null) {
                    shareToStoryModel6.setAnimationJson(string);
                }
                final InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
                if (infiniPackData != null) {
                    final String nleString = infiniPackData.getNleString();
                    if (!TextUtils.isEmpty(nleString) && (!arrayList2.isEmpty())) {
                        C715310Ruw.LJ("", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.infini.savework.ShareStorySaveWork$doSaveWork$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                ArrayList<NLETrack> arrayListLJJLIIIJL;
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
                                NLETrackSlot nLETrackSlot;
                                ArrayList<NLEVideoAnimation> arrayListLJJLIL;
                                NLEVideoAnimation nLEVideoAnimation;
                                NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
                                String strLIZ;
                                NLEVideoAnimation nLEVideoAnimation2;
                                NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL2;
                                NLEEditor nLEEditorLIZ = C0SRG.LIZ();
                                nLEEditorLIZ.LJIILIIL(nleString);
                                NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
                                if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null && (!arrayListLJJLIIIJL.isEmpty())) {
                                    String str = string;
                                    NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJL);
                                    if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null && (!arrayListLJJLIIIJLLLLLLLZ.isEmpty()) && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (arrayListLJJLIL = nLETrackSlot.LJJLIL()) != null && (!arrayListLJJLIL.isEmpty()) && (nLEVideoAnimation = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation.LJJJIL()) != null && (strLIZ = nLESegmentVideoAnimationLJJJIL.LIZ()) != null && strLIZ.length() != 0 && (nLEVideoAnimation2 = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL2 = nLEVideoAnimation2.LJJJIL()) != null) {
                                        nLESegmentVideoAnimationLJJJIL2.LJ(str);
                                    }
                                }
                                nLEEditorLIZ.LIZJ();
                                nLEEditorLIZ.LJFF();
                                nLEEditorLIZ.LJIJ(0L, 0L);
                                infiniPackData.setNleString(nLEEditorLIZ.LJIIZILJ());
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }
        }
    }

    public ShareStorySaveWork(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
    }
}
