package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C19389610mh;
import X.C855303Fs;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MateObdBottomTabComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MateObdBottomTabComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateObdBottomTabComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean checkCanPlay(com.ss.android.ugc.aweme.feed.model.Aweme r5, int r6) {
        /*
            r4 = this;
            X.0tB6 r0 = r4.a
            androidx.fragment.app.Fragment r0 = r0.getFragmentP()
            r3 = 1
            if (r0 == 0) goto L4f
            androidx.fragment.app.Fragment r0 = r0.getParentFragment()
            if (r0 == 0) goto L4f
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM> r0 = com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM.class
            androidx.lifecycle.ViewModel r2 = r1.get(r0)
            com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM r2 = (com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM) r2
            boolean r0 = r2.bl1()
            if (r0 == 0) goto L4f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isObdExitAnimRunning: "
            r1.append(r0)
            boolean r0 = r2.c
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C19389610mh.LIZ(r0)
            boolean r0 = r2.c
            if (r0 != 0) goto L4f
        L3a:
            r3 = 0
        L3b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MateObdBottomTabComponent - checkCanPlay="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C19389610mh.LIZ(r0)
            return r3
        L4f:
            X.118W r0 = X.C118W.LIZIZ
            boolean r0 = r0.LJ()
            if (r0 != 0) goto L3a
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.obd.ui.MateObdBottomTabComponent.checkCanPlay(com.ss.android.ugc.aweme.feed.model.Aweme, int):boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment parentFragment;
        Fragment fragment = getFragment();
        if (fragment == null || (parentFragment = fragment.getParentFragment()) == null) {
            return;
        }
        MateObdPagingVM mateObdPagingVM = (MateObdPagingVM) ViewModelProviders.of(parentFragment).get(MateObdPagingVM.class);
        if (MateObdStateUtils.LIZJ() || mateObdPagingVM.bl1()) {
            if (mateObdPagingVM.bl1()) {
                C19389610mh.LIZ("MateObdBottomTabComponent - try pause play when obd running");
                if (this.a.feedPlayerContext().LJIJJLI(getCurrentAweme())) {
                    this.a.feedPlayerContext().LJJIJIL(getCurrentAweme(), true);
                }
            }
            mateObdPagingVM.al1().observe(fragment, new C855303Fs(new ALambdaS885S0100000_1(this, 199)));
            ((LiveData) mateObdPagingVM.g.getValue()).observe(fragment, new C855303Fs(new ALambdaS474S0200000_1(fragment, this, 25)));
        }
    }
}
