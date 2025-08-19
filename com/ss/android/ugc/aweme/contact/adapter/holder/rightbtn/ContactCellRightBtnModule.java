package com.ss.android.ugc.aweme.contact.adapter.holder.rightbtn;

import X.C19318410bD;
import X.C19318510bE;
import X.InterfaceC19318110bA;
import android.content.Context;
import android.widget.TextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.common.follow.RecommendScene;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ContactCellRightBtnModule {
    public final C19318510bE LIZ;
    public final FollowUserButton LIZIZ;
    public final TextView LIZJ;
    public final Context LIZLLL;
    public User LJ;
    public InterfaceC19318110bA LJFF;

    public final void LIZ() {
        FollowUserButton followUserButton = this.LIZIZ;
        RelationService relationService = RelationService.INSTANCE;
        followUserButton.setShowFollowBackState(relationService.abService().LJIIIZ());
        followUserButton.setTextSizeSp(13.0f);
        followUserButton.setFollowUserButtonTextConfig(relationService.getFollowUserButtonTextConfig(RecommendScene.CONTACTS));
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, BalanceExecutionNormalLow.ID);
        ViewExtensionFunctionsKt.onDebounceClick(500L, this.LIZJ, new ALambdaS511S0200000_38(this, (ContactCellRightBtnModule) aLambdaS869S0100000_38, (Function0<C19318410bD>) 20));
        ViewExtensionFunctionsKt.onDebounceClick(500L, this.LIZIZ, new ALambdaS511S0200000_38(this, (ContactCellRightBtnModule) aLambdaS869S0100000_38, (Function0<C19318410bD>) 21));
    }

    public ContactCellRightBtnModule(C19318510bE param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZIZ = param.LIZIZ;
        this.LIZJ = param.LIZJ;
        Context currentActivity = param.LIZ;
        if (currentActivity == null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        this.LIZLLL = currentActivity;
    }
}
