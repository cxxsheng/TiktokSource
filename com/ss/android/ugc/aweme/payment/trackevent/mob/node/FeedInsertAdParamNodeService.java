package com.ss.android.ugc.aweme.payment.trackevent.mob.node;

import X.C03O2;
import X.InterfaceC1697150u9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdForcePlayletExtraInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedInsertAdParamNodeService implements IMobNodeExtension {
    public static volatile FeedInsertAdParamNodeService LIZ;

    public static FeedInsertAdParamNodeService LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedInsertAdParamNodeService.class) {
                if (LIZ == null) {
                    LIZ = new FeedInsertAdParamNodeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension
    public final C03O2 LIZ(String eventName, InterfaceC1697150u9m interfaceC1697150u9m, final Aweme aweme, Object obj) {
        final String strKey;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (interfaceC1697150u9m == null || (strKey = interfaceC1697150u9m.key()) == null) {
            strKey = "";
        }
        return new C03O2(aweme, strKey) { // from class: X.03Nz
            public final Aweme LIZJ;

            @Override // X.C03O2
            public final Map<String, String> LIZIZ() {
                boolean z;
                Object obj2;
                FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo;
                FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo2;
                Aweme aweme2;
                AdPlayletExtraInfo adPlayletExtraInfo;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (Intrinsics.areEqual(this.LIZ, "playlet") && (aweme2 = this.LIZJ) != null && (adPlayletExtraInfo = aweme2.getAdPlayletExtraInfo()) != null) {
                    long insertToShowTime = adPlayletExtraInfo.getInsertToShowTime();
                    if (insertToShowTime > 0) {
                        linkedHashMap.put("insert_to_show_time", String.valueOf(insertToShowTime));
                    }
                }
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_playlet_stream", "playlet_center_page_stream"}).contains(this.LIZ)) {
                    return linkedHashMap;
                }
                Aweme aweme3 = this.LIZJ;
                if (aweme3 != null && (feedAdForcePlayletExtraInfo2 = aweme3.getFeedAdForcePlayletExtraInfo()) != null && feedAdForcePlayletExtraInfo2.isForceVideo()) {
                    z = true;
                } else {
                    z = false;
                }
                String str = ProfileManager.VERSION;
                if (!z) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_feed_force_playlet_video", obj2);
                Aweme aweme4 = this.LIZJ;
                if (aweme4 == null || (feedAdForcePlayletExtraInfo = aweme4.getFeedAdForcePlayletExtraInfo()) == null || !feedAdForcePlayletExtraInfo.isForceVideoNatureSlide()) {
                    str = "0";
                }
                linkedHashMap.put("is_feed_force_playlet_video_nature_slide", str);
                return linkedHashMap;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strKey, CollectionsKt__CollectionsKt.emptyList());
                Intrinsics.checkNotNullParameter(strKey, "scene");
                this.LIZJ = aweme;
            }
        };
    }
}
