package com.ss.android.ugc.aweme.im.topwindow.view;

import android.app.Activity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonLogic;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GoToFeedFloatButtonLogic extends BasicFloatButtonLogic {
    public final EnterMessageListActivityParams enterParams;

    public final EnterMessageListActivityParams getEnterParams() {
        return this.enterParams;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonLogic
    public void onClick() {
        backToFeed((Activity) getInjectionAware().get(Activity.class, null));
    }

    private final void backToFeed(Activity activity) {
        EnterMessageListActivityParams enterMessageListActivityParams = this.enterParams;
        if (enterMessageListActivityParams != null) {
            enterMessageListActivityParams.setExitMethod("back_click");
        }
        activity.finish();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoToFeedFloatButtonLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.enterParams = (EnterMessageListActivityParams) injectionAware.LIZ(EnterMessageListActivityParams.class, "key_enter_param");
    }
}
