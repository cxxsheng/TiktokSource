package com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo;

import X.C2307291FCy;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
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
public /* synthetic */ class BackgroundVideoStickerPresenter$initBar$2 extends FunctionReferenceImpl implements Function2<Boolean, List<? extends MediaModel>, Unit> {
    public BackgroundVideoStickerPresenter$initBar$2(Object obj) {
        super(2, obj, BackgroundVideoStickerPresenter.class, "onMediaPageLoaded", "onMediaPageLoaded(ZLjava/util/List;)V", 0);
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
        BackgroundVideoStickerPresenter backgroundVideoStickerPresenter = (BackgroundVideoStickerPresenter) this.receiver;
        ((ArrayList) backgroundVideoStickerPresenter.u).clear();
        if (z) {
            if (list != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (MediaModel mediaModel : list) {
                    List<String> list2 = backgroundVideoStickerPresenter.u;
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
            ?? r4 = backgroundVideoStickerPresenter.q;
            if (r4 != 0) {
                r4.LIZIZ();
                r4.LJIIL(EmptyList);
                if (FileUtils.LIZJ(backgroundVideoStickerPresenter.p)) {
                    String str = backgroundVideoStickerPresenter.p;
                    if (str.length() > 0) {
                        r4.LJIIJ(str);
                    }
                } else {
                    backgroundVideoStickerPresenter.p = "";
                    Effect effect = backgroundVideoStickerPresenter.s;
                    if (effect != null) {
                        backgroundVideoStickerPresenter.f.get().LIZ(effect);
                    }
                }
                C2307291FCy c2307291FCy = (C2307291FCy) backgroundVideoStickerPresenter.x.getValue();
                c2307291FCy.LJ = System.currentTimeMillis();
                c2307291FCy.LJII = EmptyList.size();
                if (c2307291FCy.LIZJ()) {
                    backgroundVideoStickerPresenter.i.LIZIZ(c2307291FCy.LIZ());
                }
                c2307291FCy.LIZIZ();
                if (EmptyList.isEmpty()) {
                    r4.LJI(null);
                }
            }
        }
    }
}
