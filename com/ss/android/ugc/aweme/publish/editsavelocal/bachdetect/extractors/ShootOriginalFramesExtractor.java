package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.extractors;

import X.C1898770zOy;
import X.C2268221DjV;
import X.C540670L2g;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.ISaveLocalExtractor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class ShootOriginalFramesExtractor implements ISaveLocalExtractor {
    public static ShootOriginalFramesExtractor LIZIZ() {
        return new ShootOriginalFramesExtractor();
    }

    @Override // com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.ISaveLocalExtractor
    public final Object LIZ(CreationData creationData, Continuation<? super Map<String, ? extends List<String>>> continuation) {
        HashMap<Integer, List<String>> multiStickers;
        String extractFramesDir;
        File[] fileArrListFiles;
        String customizedPropIconPath;
        File fileLIZJ = C1898770zOy.LIZJ(C1898770zOy.LIZ(C2268221DjV.LIZ().LJJIJL().LIZIZ(creationData.getEditContextModel().getCreationId(), DraftResourceType.INFINI_SAVE_LOCAL_BACH_FRAMES), false), "shoot");
        fileLIZJ.mkdirs();
        ArrayList arrayList = new ArrayList();
        String shootExtractOriginFramePath = creationData.getSafeData().getShootExtractOriginFramePath();
        if (shootExtractOriginFramePath != null && (!StringsKt__StringsKt.isBlank(shootExtractOriginFramePath))) {
            Boxing.boxBoolean(arrayList.add(shootExtractOriginFramePath));
        }
        String customizedPropId = creationData.getShootModel().getDraftShootModel().getCustomizedPropId();
        if (customizedPropId != null && !StringsKt__StringsKt.isBlank(customizedPropId) && (customizedPropIconPath = creationData.getShootModel().getDraftShootModel().getCustomizedPropIconPath()) != null && (!StringsKt__StringsKt.isBlank(customizedPropIconPath))) {
            Boxing.boxBoolean(arrayList.add(customizedPropIconPath));
        }
        ExtractFramesModel extractFramesModel = creationData.getSafeData().getExtractFramesModel();
        if (extractFramesModel != null && (extractFramesDir = extractFramesModel.getExtractFramesDir()) != null && (true ^ StringsKt__StringsKt.isBlank(extractFramesDir)) && (fileArrListFiles = C1898770zOy.LIZ(extractFramesDir, false).listFiles()) != null) {
            for (File file : fileArrListFiles) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                arrayList.add(absolutePath);
            }
        }
        ExtractFramesModel extractFramesModel2 = creationData.getSafeData().getExtractFramesModel();
        if (extractFramesModel2 != null && (multiStickers = extractFramesModel2.getMultiStickers()) != null) {
            Iterator<Map.Entry<Integer, List<String>>> it = multiStickers.entrySet().iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = it.next().getValue().iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(C1898770zOy.LIZ((String) it3.next(), false));
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            File file2 = (File) it4.next();
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String absolutePath2 = C1898770zOy.LIZJ(fileLIZJ, name).getAbsolutePath();
            if (file2.exists()) {
                String absolutePath3 = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                Intrinsics.checkNotNull(absolutePath2);
                if (C540670L2g.LIZ(absolutePath3, absolutePath2)) {
                    linkedHashMap.put(file2.getAbsolutePath(), CollectionsKt__CollectionsJVMKt.listOf(absolutePath2));
                }
            }
        }
        return linkedHashMap;
    }
}
