package com.ss.android.ugc.aweme.sticker.types;

import X.C2307291FCy;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public /* synthetic */ class DiyPropUploadVideoHandler$initBar$2 extends FunctionReferenceImpl implements Function2<Boolean, List<? extends MediaModel>, Unit> {
    public DiyPropUploadVideoHandler$initBar$2(Object obj) {
        super(2, obj, DiyPropUploadVideoHandler.class, "onMediaPageLoaded", "onMediaPageLoaded(ZLjava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends MediaModel> list) {
        invoke(bool.booleanValue(), list);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1FCM] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public final void invoke(boolean z, List<? extends MediaModel> list) {
        ?? EmptyList;
        DiyPropUploadVideoHandler diyPropUploadVideoHandler = (DiyPropUploadVideoHandler) this.receiver;
        ((ArrayList) diyPropUploadVideoHandler.y).clear();
        if (z) {
            if (list != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (MediaModel mediaModel : list) {
                    List<String> list2 = diyPropUploadVideoHandler.y;
                    String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    ((ArrayList) list2).add(fileLocalUriPath);
                    String fileLocalUriPath2 = mediaModel.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath2, "getFileLocalUriPath(...)");
                    UploadPicData uploadPicData = new UploadPicData(fileLocalUriPath2, mediaModel.getDuration());
                    uploadPicData.setMediaType(2);
                    uploadPicData.setFileName(mediaModel.getFileName());
                    uploadPicData.setWidth(mediaModel.getWidth());
                    uploadPicData.setHeight(mediaModel.getHeight());
                    uploadPicData.setMimeType(mediaModel.getMimeType());
                    EmptyList.add(uploadPicData);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ?? r4 = diyPropUploadVideoHandler.u;
            if (r4 != 0) {
                r4.LIZIZ();
                r4.LJIIL(EmptyList);
                if (FileUtils.LIZJ(diyPropUploadVideoHandler.f12847t)) {
                    String str = diyPropUploadVideoHandler.f12847t;
                    if (str.length() > 0) {
                        r4.LJIIJ(str);
                    }
                } else {
                    diyPropUploadVideoHandler.f12847t = "";
                }
                C2307291FCy c2307291FCy = (C2307291FCy) diyPropUploadVideoHandler.z.getValue();
                c2307291FCy.LJ = System.currentTimeMillis();
                c2307291FCy.LJII = EmptyList.size();
                if (c2307291FCy.LIZJ()) {
                    diyPropUploadVideoHandler.j.LIZIZ(c2307291FCy.LIZ());
                }
                c2307291FCy.LIZIZ();
                if (EmptyList.isEmpty()) {
                    r4.LJI(null);
                }
            }
        }
    }
}
