package com.bytedance.livesdk.impl.feed.dislike;

import X.C1787406sX;
import X.C1803806vB;
import X.C1803906vC;
import X.C917390Zs6;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.impl.feed.LiveHostDislikeUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.api.LiveDislikeApi;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LivePreviewDislikeAction extends OptionAction {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePreviewDislikeAction(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ILiveLongPressPanelService iLiveLongPressPanelService = (ILiveLongPressPanelService) ServiceManager.getService(ILiveLongPressPanelService.class);
        if (iLiveLongPressPanelService != null && iLiveLongPressPanelService.needLogin(new C1803806vB(new C1803906vC(C1787406sX.LIZJ)))) {
            return;
        }
        this.a.LJJJJI();
        LIZ(v);
    }

    public final void LJ(boolean z) {
        Room roomLIZ;
        Aweme aweme = this.b;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ.getLiveRoomMode() == 5) {
            return;
        }
        LiveDislikeApi liveDislikeApi = LiveHostDislikeUtils.LIZ;
        EventMapBuilder eventMapBuilderLIZ = LiveHostDislikeUtils.LIZ(this.b, this.a, z);
        eventMapBuilderLIZ.appendParam("is_second_reason", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_dislike", eventMapBuilderLIZ.builder(), "com.bytedance.livesdk.impl.feed.dislike.LivePreviewDislikeAction", "com.bytedance.livesdk.impl.feed.dislike.LivePreviewDislikeAction", "mobDislike", "(Z)V", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_dislike_entrance_click_v2", LiveHostDislikeUtils.LIZ(this.b, this.a, z).builder(), "com.bytedance.livesdk.impl.feed.dislike.LivePreviewDislikeAction", "com.bytedance.livesdk.impl.feed.dislike.LivePreviewDislikeAction", "mobDislike", "(Z)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Room room;
        Room room2;
        String requestId;
        String requestId2;
        Intrinsics.checkNotNullParameter(v, "v");
        LiveDislikeApi liveDislikeApi = LiveHostDislikeUtils.LIZ;
        Context context = this.a.f;
        if (context == null) {
            context = v.getContext();
        }
        Intrinsics.checkNotNull(context);
        Aweme aweme = this.b;
        ActionsManager actionsManager = this.a;
        Room room3 = null;
        if (actionsManager != null) {
            room = actionsManager.o;
        } else {
            room = null;
        }
        LiveHostDislikeUtils.LIZIZ(context, aweme, room, this.c, 1, new ALambdaS853S0100000_22(this, 460), new ALambdaS853S0100000_22(this, 461));
        Room room4 = this.a.o;
        if ((room4 == null || (requestId2 = room4.getRequestId()) == null || Boolean.valueOf(StringsKt__StringsKt.isBlank(requestId2)) == null) && (room2 = this.a.o) != null) {
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            room2.setRequestId(requestId);
        }
        LiveDislikePopView liveDislikePopView = new LiveDislikePopView();
        ActionsManager actionsManager2 = this.a;
        if (actionsManager2 != null) {
            room3 = actionsManager2.o;
        }
        Context context2 = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        liveDislikePopView.LIZIZ(room3, context2, this.c, "live_cell", ProfileManager.VERSION, 0L, C917390Zs6.LIZ, "click", "live");
    }
}
