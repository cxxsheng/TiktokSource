package com.ss.android.ugc.aweme.ml.video.channel.brand;

import X.C20027813Ht;
import X.C20027913Hu;
import X.InterfaceC1659530tB6;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorAndLabelFrequencyControlExp;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class JxFeedAnchorComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "JxFeedAnchorComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JxFeedAnchorComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        AnchorInfo anchorInfo;
        Integer type;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        CommonAnchorStruct commonAnchorStruct = currentAweme.commonAnchor;
        if ((commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && commonAnchorBasicInfoStruct.type == 13051) || ((anchorInfo = currentAweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null && type.intValue() == 13051)) {
            C20027913Hu c20027913Hu = DySelectAnchorAndLabelFrequencyControlExp.LIZ;
            String strLIZ = DySelectAnchorAndLabelFrequencyControlExp.LIZ(currentAweme);
            String eventType = getEventType();
            if (DySelectAnchorAndLabelFrequencyControlExp.LIZJ(null, strLIZ, 1)) {
                Keva keva = C20027813Ht.LIZ;
                if (Intrinsics.areEqual(eventType, "homepage_hot")) {
                    C20027813Ht.LIZ();
                    if (C20027813Ht.LJ.size() < DySelectAnchorAndLabelFrequencyControlExp.LIZIZ().LJ()) {
                        Keva keva2 = C20027813Ht.LIZ;
                        String aid = currentAweme.getAid();
                        if (aid != null && !C20027813Ht.LJ.contains(aid)) {
                            C20027813Ht.LIZ();
                            C20027813Ht.LIZIZ("dy_select_anchor_show_count");
                            C20027813Ht.LJ.add(aid);
                            Keva keva3 = C20027813Ht.LIZ;
                            keva3.storeStringSet("dy_select_processed_items", C20027813Ht.LJ);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C20027813Ht.LIZLLL = jCurrentTimeMillis;
                            keva3.storeLong("last_update_date", jCurrentTimeMillis);
                        }
                    }
                }
            }
        }
    }
}
