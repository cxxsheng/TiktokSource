package com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard;

import X.C925350a4w;
import com.bytedance.android.btm.api.model.PageFinder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public /* synthetic */ class LivePreviewRoomBackPromotionCardWidget$showDialogAction$1$1$2 extends FunctionReferenceImpl implements Function3<C925350a4w, String, PageFinder, Unit> {
    public LivePreviewRoomBackPromotionCardWidget$showDialogAction$1$1$2(Object obj) {
        super(3, obj, LivePreviewRoomBackPromotionCardWidget.class, "logItemClick", "logItemClick(Lcom/ss/android/ugc/aweme/feed/widget/roomback/promotioncard/PreviewProduct;Ljava/lang/String;Lcom/bytedance/android/btm/api/model/PageFinder;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C925350a4w c925350a4w, String str, PageFinder pageFinder) throws JSONException {
        invoke2(c925350a4w, str, pageFinder);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C925350a4w p0, String p1, PageFinder p2) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        LivePreviewRoomBackPromotionCardWidget livePreviewRoomBackPromotionCardWidget = (LivePreviewRoomBackPromotionCardWidget) this.receiver;
        livePreviewRoomBackPromotionCardWidget.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", p0.LIZLLL());
        Map<String, String> mapLIZ = p0.LIZ();
        if (mapLIZ != null) {
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        livePreviewRoomBackPromotionCardWidget.vi("livesdk_pre_instant_word_click", jSONObject, p1, p2);
    }
}
