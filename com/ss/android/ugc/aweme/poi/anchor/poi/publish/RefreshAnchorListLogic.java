package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import java.util.List;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RefreshAnchorListLogic {
    public List<AnchorPublishStruct> LIZ;
    public ExtensionMisc LIZIZ;
    public final RefreshAnchorListLogic$subscriber$1 LIZJ = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.poi.anchor.poi.publish.RefreshAnchorListLogic$subscriber$1
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Boolean boolLIZLLL;
            List<AnchorPublishStruct> anchorList;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            PoiVideoSetting.LIZ.getClass();
            PoiVideoSettingEntity poiVideoSettingEntityLJFF = PoiVideoSetting.LJFF();
            if (poiVideoSettingEntityLJFF != null && (boolLIZLLL = poiVideoSettingEntityLJFF.LIZLLL()) != null && boolLIZLLL.booleanValue()) {
                RefreshAnchorListLogic refreshAnchorListLogic = this.a;
                IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
                if (iAnchorListManagerLJIIIIZZ != null) {
                    anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList();
                } else {
                    anchorList = null;
                }
                refreshAnchorListLogic.LIZ = anchorList;
                IAnchorListManager iAnchorListManagerLJIIIIZZ2 = AnchorListService.LJIIIIZZ();
                if (iAnchorListManagerLJIIIIZZ2 != null) {
                    iAnchorListManagerLJIIIIZZ2.LIZLLL(new ALambdaS926S0100000_42(this.a, 389));
                }
            }
        }
    };
}
