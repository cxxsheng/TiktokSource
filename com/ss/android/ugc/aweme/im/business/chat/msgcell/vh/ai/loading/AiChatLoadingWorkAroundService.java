package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading;

import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AiChatLoadingWorkAroundService extends RipsServiceLogic {
    public final AISayHelloLoadingService c;
    public final AIChatLoadingService d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        this.c.onCreate();
        this.d.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        this.c.onDestroy();
        this.d.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        this.c.onPause();
        this.d.onPause();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        this.c.onResume();
        this.d.onResume();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onStop() {
        super.onStop();
        this.c.onStop();
        this.d.onStop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiChatLoadingWorkAroundService(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new AISayHelloLoadingService(ripsContext);
        this.d = new AIChatLoadingService(ripsContext);
    }
}
