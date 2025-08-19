package com.ss.android.ugc.aweme.miniapp.utils;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AnchorTitleModifyDataReporter {
    public static final AnchorTitleModifyDataReporter LIZ = new AnchorTitleModifyDataReporter();

    public static void LIZIZ(BdpAppContext appContext, final String type) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Event.Builder builder = Event.builder("mp_video_anchor_self_edit_push_toast", appContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter$mpVideoAnchorSelfEditPushToast$1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("toast_type", type);
            }
        });
        builder.flush();
    }

    public static void LIZ(BdpAppContext appContext, final String type, final Boolean bool) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Event.Builder builder = Event.builder("mp_video_anchor_self_edit_push_operate", appContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter$mpVideoAnchorSelfEditPushOperate$1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                String str;
                kv("operate_type", type);
                Boolean bool2 = bool;
                if (bool2 != null) {
                    if (bool2.booleanValue()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    kv("if_edit", str);
                }
            }
        });
        builder.flush();
    }
}
