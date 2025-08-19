package com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting;

import X.C923580a25;
import X.InterfaceC928680aAJ;
import X.InterfaceC945000aad;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.livesdk.impl.feed.LiveHostDislikeUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.api.LiveDislikeApi;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class NotInterestingLiveReasonAction extends OptionAction implements InterfaceC928680aAJ {
    public static final /* synthetic */ int j = 0;
    public final String h;
    public final boolean i;

    public int LJ() {
        throw null;
    }

    public int LJFF() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        InterfaceC945000aad interfaceC945000aad;
        Context context;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.b != null && (interfaceC945000aad = this.a.a) != null && (context = interfaceC945000aad.getContext()) != null) {
            LiveDislikeApi liveDislikeApi = LiveHostDislikeUtils.LIZ;
            LiveHostDislikeUtils.LIZIZ(context, this.b, this.a.o, this.c, LJ(), new ALambdaS547S0200000_22(this, context, 176), new ALambdaS547S0200000_22(this, context, 177));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZJ(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        if ((TextUtils.equals(this.h, LongPressNotInterestingReason.DISLIKE_CURRENT_LIVE.getContent()) || TextUtils.equals(this.h, LongPressNotInterestingReason.DISLIKE_LIVE.getContent())) && this.i) {
            return;
        }
        C923580a25.LIZ(this.a);
    }

    public void LJI(boolean z) {
        if (LJ() == LongPressNotInterestingReason.DISLIKE_LIVE.getRequestParam() && this.i) {
            return;
        }
        LiveDislikeApi liveDislikeApi = LiveHostDislikeUtils.LIZ;
        EventMapBuilder eventMapBuilderLIZ = LiveHostDislikeUtils.LIZ(this.b, this.a, z);
        eventMapBuilderLIZ.appendParam("layer_show_page", "live_view");
        if (!this.i) {
            eventMapBuilderLIZ.appendParam("dislike_type", this.h);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_dislike", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingLiveReasonAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingLiveReasonAction", "mobDislikeClick", "(Z)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotInterestingLiveReasonAction(ActionsManager actionsManager, String dislikeType, boolean z) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(dislikeType, "dislikeType");
        this.h = dislikeType;
        this.i = z;
    }
}
