package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.extractors;

import X.C1898770zOy;
import X.C2268221DjV;
import X.C540670L2g;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.ISaveLocalExtractor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class ExtraDataExtractor implements ISaveLocalExtractor {
    public static ExtraDataExtractor LIZIZ() {
        return new ExtraDataExtractor();
    }

    @Override // com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.ISaveLocalExtractor
    public final Object LIZ(CreationData creationData, Continuation<? super Map<String, ? extends List<String>>> continuation) {
        String imageSource;
        File fileLIZJ = C1898770zOy.LIZJ(C1898770zOy.LIZ(C2268221DjV.LIZ().LJJIJL().LIZIZ(creationData.getEditContextModel().getCreationId(), DraftResourceType.INFINI_SAVE_LOCAL_BACH_FRAMES), false), MiPushMessage.KEY_EXTRA);
        fileLIZJ.mkdirs();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        List<String> imagesExtraUploadFrames = creationData.getSafeData().getImagesExtraUploadFrames();
        if (imagesExtraUploadFrames != null) {
            for (String str : imagesExtraUploadFrames) {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    arrayList.add(str);
                }
            }
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : packData) {
            InfiniPackData infiniPackData = (InfiniPackData) obj;
            if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) && !InfiniPackDataReviewerExtKt.LJJLIIIJJI(infiniPackData)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            InfiniPackLivePhotoData livePhotoData = ((InfiniPackData) it.next()).getLivePhotoData();
            if (livePhotoData != null && (imageSource = livePhotoData.getImageSource()) != null && (!StringsKt__StringsKt.isBlank(imageSource))) {
                arrayList.add(imageSource);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(C1898770zOy.LIZ((String) it2.next(), false));
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            File file = (File) it3.next();
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String absolutePath = C1898770zOy.LIZJ(fileLIZJ, name).getAbsolutePath();
            if (file.exists()) {
                String absolutePath2 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                Intrinsics.checkNotNull(absolutePath);
                if (C540670L2g.LIZ(absolutePath2, absolutePath)) {
                    linkedHashMap.put(file.getAbsolutePath(), CollectionsKt__CollectionsJVMKt.listOf(absolutePath));
                }
            }
        }
        return linkedHashMap;
    }
}
