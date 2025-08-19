package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C1167704am;
import X.C1B8J;
import X.C2205631BDy;
import X.C2205641BDz;
import X.C986703mg;
import X.InterfaceC972503kO;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class C2SearchSugWordsComponent extends C1B8J {
    public Room c;
    public Aweme d;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 228));
    public final C2205641BDz e = new InterfaceC972503kO() { // from class: X.1BDz
        @Override // X.InterfaceC972503kO
        public final void LJIIJ(Aweme aweme) {
            this.LIZ.d = aweme;
        }
    };

    public final C2CardSuggestWordsVM LJJIIJZLJL() {
        return (C2CardSuggestWordsVM) this.b.getValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        C2205641BDz listener = this.e;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2205631BDy.LIZ.remove(listener);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    @Override // X.C1B8J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.businessService()
            boolean r0 = r0.isGuestMode()
            r4 = 0
            if (r0 != 0) goto L51
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            if (r0 != 0) goto L51
            X.0ME3 r0 = r7.LJIILIIL()
            android.content.Context r0 = r0.getContext()
            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r0)
            if (r0 == 0) goto L51
            X.0ME3 r0 = r7.LJIILIIL()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments r0 = r0.getArguments()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig r0 = r0.LIZIZ
            X.1BDx r2 = r0.LJIIZILJ
            if (r2 == 0) goto L51
            com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM r0 = r7.LJJIIJZLJL()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.a
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            if (r3 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.d
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r3.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5b
        L51:
            com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM r0 = r7.LJJIIJZLJL()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.a
            r0.setValue(r4)
            return
        L5b:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.c
            if (r0 == 0) goto L7e
            long r0 = r0.getRoomId()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r3)
            if (r0 == 0) goto L7c
            long r0 = r0.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L75:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L7e
            goto L51
        L7c:
            r0 = r4
            goto L75
        L7e:
            com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM r0 = r7.LJJIIJZLJL()
            java.util.Set<java.lang.String> r1 = r0.b
            java.lang.String r0 = r3.getAid()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L51
            com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM r0 = r7.LJJIIJZLJL()
            int r1 = r0.f
            int r0 = r2.LIZIZ()
            if (r1 < r0) goto Lb4
            long r5 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM r0 = r7.LJJIIJZLJL()
            long r0 = r0.g
            long r5 = r5 - r0
            long r1 = r2.LIZJ()
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L51
            com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM r1 = r7.LJJIIJZLJL()
            r0 = 0
            r1.f = r0
        Lb4:
            com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM r1 = r7.LJJIIJZLJL()
            X.0ME3 r0 = r7.LJIILIIL()
            com.ss.android.ugc.aweme.c2page.common.C2Scene r0 = r0.getScene()
            java.lang.String r0 = r0.getValue()
            r1.Yk1(r3, r0)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2SearchSugWordsComponent.onResume():void");
    }

    @Subscribe
    public final void onReceiveLiveRoomExitEvent(C986703mg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.c = event.LIZ;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2CardSuggestWordsVM c2CardSuggestWordsVMLJJIIJZLJL = LJJIIJZLJL();
        String value = LJIILIIL().getScene().getValue();
        c2CardSuggestWordsVMLJJIIJZLJL.getClass();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        LJJIIJZLJL().a.observe(LJIILIIL().getFragment(), new C1167704am(new ALambdaS930S0100000_46(this, 105)));
    }
}
