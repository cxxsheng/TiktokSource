package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.InterfaceC972203kL;
import android.view.View;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryFlowAccountLogicFactory implements IStoryFlowLogicFactory {
    public static StoryFlowAccountLogicFactory LIZJ() {
        return new StoryFlowAccountLogicFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final void LIZIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final AbstractC1025460cgP LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1025460cgP(context) { // from class: X.03tI
            public final C1027803tJ b;

            @Override // X.AbstractC1025460cgP
            public final void LIZJ() {
                AccountProxyService.get().removeLoginOrLogoutListener(this.b);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.03tJ] */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "storyFlowContext");
                this.b = new IAccountService.ILoginOrLogoutListener() { // from class: X.03tJ
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final String getListenerTag() {
                        return "StoryFlowAccountLogic";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final void onAccountResult(int i, boolean z, int i2, User user) {
                        if (i != 1 && i != 2) {
                            return;
                        }
                        C972003kJ c972003kJ = C972003kJ.LIZJ;
                        C972003kJ.LIZJ.LIZ = 0L;
                    }
                };
            }

            @Override // X.AbstractC1025460cgP
            public final void LJII(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                AccountProxyService.get().addLoginOrLogoutListener(this.b);
            }
        };
    }
}
