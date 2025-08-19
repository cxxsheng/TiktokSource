package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import X.C2255411D9k;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PermissionAction extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionAction(ActionsManager actionsManager) {
        String aid;
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "publised");
        eventMapBuilderNewBuilder.appendParam("enter_from", actionsManager.c);
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("type", "long_press");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.PermissionAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.PermissionAction", "<init>", "(Lcom/ss/android/ugc/aweme/feed/ui/masklayer2/ActionsManager;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        AwemeStatusUtils awemeStatusUtils = AwemeStatusUtils.INSTANCE;
        Aweme aweme = this.b;
        awemeStatusUtils.getClass();
        if (AwemeStatusUtils.LIZ(aweme)) {
            C2255411D9k.LIZIZ(ActivityUtil.getActivityIfNecessary(this.h.f));
            return;
        }
        Context context = this.h.f;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(fragmentActivity);
            asyncServiceAsyncSpi.execute(new ALambdaS497S0200000_24(fragmentActivity, this, 108)).onSuccess(AFLambdaS382S0000000_24.get$arr$(87));
        }
    }
}
