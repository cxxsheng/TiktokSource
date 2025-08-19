package com.bytedance.ies.ugc.aweme.photos.feed.track;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1068600dnz;
import X.C1068800doJ;
import X.C1068860doP;
import X.C21629519e6;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotosUGCRecTrackExtension implements IExtendTrackExtension {
    public static volatile PhotosUGCRecTrackExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"multi_photo_slide", "enter_graphic_detail", "graphic_playtime", "screenshoot_click"});
    public final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "homepage_square"});

    public static PhotosUGCRecTrackExtension LIZLLL() {
        if (LIZJ == null) {
            synchronized (PhotosUGCRecTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new PhotosUGCRecTrackExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null) {
            LIZJ(params, c03cw.LIZ, c03cw.LIZIZ);
            return;
        }
        C1068600dnz c1068600dnz = (C1068600dnz) contextGetter.get(C1068600dnz.class);
        if (c1068600dnz != null) {
            C1068860doP c1068860doP = c1068600dnz.LIZ;
            LIZJ(params, c1068860doP.LIZIZ, c1068860doP.LIZ.getEventType());
        }
    }

    public final void LIZJ(C03B7 c03b7, Aweme aweme, String str) {
        String rhapRetrieverNames;
        if (aweme == null || !CollectionsKt___CollectionsKt.contains(this.LIZIZ, str) || !C21629519e6.LJJJIL(aweme)) {
            return;
        }
        ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
        String gRecallReason = null;
        if (extraInfoModel != null) {
            rhapRetrieverNames = extraInfoModel.getRhapRetrieverNames();
        } else {
            rhapRetrieverNames = null;
        }
        C1068800doJ.LIZJ(c03b7, "rhap_retriever_names", rhapRetrieverNames, "default");
        ExtraInfoModel extraInfoModel2 = aweme.getExtraInfoModel();
        if (extraInfoModel2 != null) {
            gRecallReason = extraInfoModel2.getGRecallReason();
        }
        C1068800doJ.LIZJ(c03b7, "g_recall_reason", gRecallReason, "default");
    }
}
