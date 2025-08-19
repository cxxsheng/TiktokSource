package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C0B9U;
import X.C1002310c54;
import X.C16XU;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiPublishExtension$mRecommendViewClickListener$1 implements C0B9U {
    public final /* synthetic */ PoiPublishExtension LIZ;

    @Override // X.C0B9U
    public final void LIZIZ() {
        if (this.LIZ.LJIIJJI()) {
            ExtensionDataRepo extensionDataRepo = this.LIZ.e;
            if (extensionDataRepo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo = null;
            }
            if (extensionDataRepo.getUpdateAnchor().getValue() != null) {
                PoiPublishExtension poiPublishExtension = this.LIZ;
                poiPublishExtension.LJIJ("click_more", new ALambdaS873S0100000_42(poiPublishExtension, 452));
                return;
            }
        }
        this.LIZ.LJIILL(PoiPublishExtension.ClickSource.NORMAL);
    }

    public PoiPublishExtension$mRecommendViewClickListener$1(PoiPublishExtension poiPublishExtension) {
        this.LIZ = poiPublishExtension;
    }

    @Override // X.C0B9U
    public final void LIZ(final C16XU c16xu) {
        ExtensionDataRepo extensionDataRepo = this.LIZ.e;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        extensionDataRepo.isClickSugView().setValue(Boolean.TRUE);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiPublishExtension$mRecommendViewClickListener$1_onItemClick");
        final PoiPublishExtension poiPublishExtension = this.LIZ;
        transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$mRecommendViewClickListener$1$onItemClick$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String str2;
                C16XU c16xu2 = c16xu;
                if (c16xu2 != null) {
                    AVPublishContentType aVPublishContentType = poiPublishExtension.B;
                    PoiStruct poiStruct = c16xu2.LIZ;
                    if (poiStruct == null || (str = poiStruct.poiId) == null) {
                        str = "";
                    }
                    if (aVPublishContentType == AVPublishContentType.EditAweme) {
                        str2 = "video_edit_page";
                    } else {
                        str2 = "video_post_page";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    eventMapBuilderNewBuilder.appendParam("poi_id", str);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("click_sug", mapBuilder);
                }
                if (poiPublishExtension.LJIIJJI()) {
                    ExtensionDataRepo extensionDataRepo2 = poiPublishExtension.e;
                    if (extensionDataRepo2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                        extensionDataRepo2 = null;
                    }
                    if (extensionDataRepo2.getUpdateAnchor().getValue() != null) {
                        poiPublishExtension.LJIJ("click_sug", new ALambdaS567S0200000_42(this, c16xu, 37));
                        return;
                    }
                }
                this.LIZJ(c16xu, PoiPublishExtension.ClickSource.NORMAL);
            }
        }, 30L);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C16XU r8, com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.ClickSource r9) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$mRecommendViewClickListener$1.LIZJ(X.16XU, com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$ClickSource):void");
    }
}
