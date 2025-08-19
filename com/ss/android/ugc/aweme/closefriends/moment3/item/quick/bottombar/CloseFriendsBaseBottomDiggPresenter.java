package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.C964780b6X;
import X.InterfaceC1328530kZE;
import X.InterfaceC1669210tQi;
import X.InterfaceC860503Hs;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentBugfixSwitchSettings;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class CloseFriendsBaseBottomDiggPresenter extends MomentSyncPresenter {
    public View n;
    public final Lazy o;

    public CloseFriendsBaseBottomDiggPresenter() {
        super(0);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 85));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC1328530kZE.class, (InterfaceC860503Hs) this.o.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z() {
        /*
            r6 = this;
            X.0mRU r0 = r6.a
            X.0mUQ r5 = r0.LJFF
            android.view.View r0 = r6.n
            if (r0 == 0) goto L3c
            boolean r0 = r0.isSelected()
            r4 = 1
            if (r0 != r4) goto L3c
        Lf:
            java.lang.String r3 = r6.j
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.d
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            java.lang.String r2 = r0.getEnterFrom()
            X.0mRU r0 = r6.a
            X.0mTA r0 = r0.LIZIZ
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.Long> r0 = r0.h
            if (r0 == 0) goto L39
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L39
            long r0 = r0.longValue()
        L31:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.C1402410mUO.LJIIJ(r5, r4, r3, r2, r0)
            return
        L39:
            r0 = -1
            goto L31
        L3c:
            r4 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsBaseBottomDiggPresenter.Z():void");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Boolean boolLIZIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
            C964780b6X c964780b6X = (C964780b6X) MomentBugfixSwitchSettings.LIZIZ.getValue();
            if (c964780b6X == null || (boolLIZIZ = c964780b6X.LIZIZ()) == null || boolLIZIZ.booleanValue()) {
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1328530kZE.class, (InterfaceC860503Hs) this.o.getValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mn0);
        ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageResource(R.drawable.__res_0x7f081d6b);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS913S0100000_29(this, 166));
        }
    }
}
