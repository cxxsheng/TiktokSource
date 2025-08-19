package com.ss.android.ugc.aweme.feed.cocreate.modules;

import X.C1025120cfr;
import X.C21619819cX;
import X.C21620319cc;
import X.C21643819gP;
import X.C23573095k;
import X.C793020Uwz;
import X.InterfaceC1659530tB6;
import X.InterfaceC818090VwK;
import Y.AObserverS238S0100000_4;
import android.app.Activity;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateVM;
import com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateFetcherExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.LiveRoomStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS151S0101000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class FeedCocreatorsNewStyleThreePresenter extends FeedCocreatorsNewStyleBasePresenter {
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(290));
    public C793020Uwz r;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C793020Uwz c793020Uwz = this.r;
        if (c793020Uwz != null) {
            EventBusWrapper.unregister(c793020Uwz);
            c793020Uwz.LIZ = null;
            c793020Uwz.LIZIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Aweme awemeLJJIJLIJ;
        if (LJJIJLIJ() != null && (awemeLJJIJLIJ = LJJIJLIJ()) != null) {
            LJJLI(this, awemeLJJIJLIJ, null, new ALambdaS529S0200000_4(awemeLJJIJLIJ, this, 31), 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleBasePresenter
    public final void LJJJZ() {
        View view;
        InterfaceC818090VwK interfaceC818090VwK = this.f;
        if (interfaceC818090VwK != null && (view = interfaceC818090VwK.getView()) != null) {
            view.setVisibility(0);
        } else {
            new ALambdaS151S0101000_4(this, 0, 3);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        C793020Uwz c793020Uwz = this.r;
        final String aid = null;
        if (c793020Uwz != null) {
            EventBusWrapper.unregister(c793020Uwz);
            c793020Uwz.LIZ = null;
            c793020Uwz.LIZIZ = null;
        }
        final C21643819gP c21643819gP = (C21643819gP) ViewModelProviders.of(getQContext().activity()).get(C21643819gP.class);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        }
        c21643819gP.getClass();
        if (!TextUtils.isEmpty(aid)) {
            c21643819gP.d.post(new Runnable() { // from class: X.095m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C23648098h<C21644019gR> c23648098h = c21643819gP.a;
                    String str = aid;
                    Intrinsics.checkNotNull(str);
                    c23648098h.remove(str);
                    remove(aid);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleBasePresenter
    public final void LJJJLL() {
        super.LJJJLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d12);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.d11);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        layoutParams.width = C23573095k.LIZLLL(30);
        layoutParams.height = C23573095k.LIZLLL(30);
        int iLIZLLL = C23573095k.LIZLLL(44);
        if (C21620319cc.LIZIZ.LIZJ().LJIIL() != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r6.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r6.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iLIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r6.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else if (C21619819cX.LIZ()) {
            int iLIZJ = C21619819cX.LIZJ(30, false);
            layoutParams.width = iLIZJ;
            layoutParams.height = iLIZJ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams2.width = iLIZLLL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
    }

    @Override // com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleBasePresenter
    public final void LJJL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJJLI(this, aweme, LJJJJLI(aweme), null, 4);
        AsyncQuery asyncQueryLJJJJLL = LJJJJLL();
        if (asyncQueryLJJJJLL != null) {
            asyncQueryLJJJJLL.LJJ(new ALambdaS529S0200000_4(this, aweme, 35));
        }
    }

    public final String LJJLIIIIJ(CoCreatorStruct coCreatorStruct) {
        LiveRoomStruct liveRoomStruct;
        String eventType = LJJIZ().getEventType();
        if (eventType == null) {
            eventType = "";
        }
        if (!CoCreateFetcherExp.LIZ(eventType)) {
            return null;
        }
        LiveRoomStruct liveRoomStruct2 = coCreatorStruct.liveRoom;
        if (liveRoomStruct2 == null || Long.valueOf(liveRoomStruct2.roomId) == null || ((liveRoomStruct = coCreatorStruct.liveRoom) != null && liveRoomStruct.roomId == 0)) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        Activity activityP;
        super.mustBind(qModel, qUIManager);
        C1025120cfr c1025120cfr = LJJIZ().feedItemFragment;
        if (c1025120cfr == null) {
            return;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        FragmentActivity fragmentActivity = null;
        if (interfaceC1659530tB6 != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        } else {
            activityP = null;
        }
        if (activityP instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityP;
        }
        this.r = new C793020Uwz();
        if (fragmentActivity != null) {
            CoCreateVM coCreateVM = (CoCreateVM) ViewModelProviders.of(fragmentActivity).get(CoCreateVM.class);
            String eventType = LJJIZ().getEventType();
            String str = "";
            if (eventType == null) {
                eventType = "";
            }
            coCreateVM.getClass();
            coCreateVM.d = eventType;
            ((CoCreateVM) ViewModelProviders.of(fragmentActivity).get(CoCreateVM.class)).a.observe(c1025120cfr, new AObserverS238S0100000_4(this, 21));
            String eventType2 = LJJIZ().getEventType();
            if (eventType2 != null) {
                str = eventType2;
            }
            if (CoCreateFetcherExp.LIZ(str)) {
                ((CoCreateVM) ViewModelProviders.of(fragmentActivity).get(CoCreateVM.class)).c.observe(fragmentActivity, new AObserverS238S0100000_4(this, 22));
                C793020Uwz c793020Uwz = this.r;
                if (c793020Uwz != null) {
                    c793020Uwz.LIZ = new ALambdaS993S0100000_4(this, 4);
                }
                C793020Uwz c793020Uwz2 = this.r;
                if (c793020Uwz2 != null) {
                    c793020Uwz2.LIZIZ = new ALambdaS941S0100000_4(this, 40);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x026d  */
    @Override // com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(final com.ss.ugc.aweme.CoCreatorStruct r21, android.view.ViewGroup r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter.LJJJLIIL(com.ss.ugc.aweme.CoCreatorStruct, android.view.ViewGroup):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if ((r3 - r0) > com.ss.android.ugc.aweme.base.utils.UnitUtils.second2Mill(((X.C548970LYe) com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateFetcherExp.LIZIZ.getValue()).LIZJ())) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLI(com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, java.util.List r10, kotlin.jvm.functions.Function0 r11, int r12) {
        /*
            r7 = r11
            r6 = r10
            r0 = r12 & 2
            r1 = 0
            if (r0 == 0) goto L8
            r6 = r1
        L8:
            r0 = r12 & 4
            if (r0 == 0) goto Ld
            r7 = r1
        Ld:
            r5 = r8
            r5.getClass()
            r8 = r9
            java.lang.String r2 = r8.getAid()
            java.lang.String r1 = ""
            if (r2 != 0) goto L1b
            r2 = r1
        L1b:
            java.lang.String r0 = r5.h
            if (r0 == 0) goto L20
            r1 = r0
        L20:
            boolean r0 = com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateFetcherExp.LIZ(r1)
            if (r0 == 0) goto L6d
            long r3 = java.lang.System.currentTimeMillis()
            java.util.HashMap<java.lang.String, java.lang.Long> r1 = X.C786350UmE.LIZ
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r1.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L6a
            long r0 = r0.longValue()
        L3e:
            long r3 = r3 - r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateFetcherExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0LYe r0 = (X.C548970LYe) r0
            long r0 = r0.LIZJ()
            long r1 = com.ss.android.ugc.aweme.base.utils.UnitUtils.second2Mill(r0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L6d
        L53:
            if (r6 != 0) goto L59
            java.util.List r6 = r5.LJJJJLI(r8)
        L59:
            kotlin.jvm.internal.ALambdaS97S0400000_19 r4 = new kotlin.jvm.internal.ALambdaS97S0400000_19
            r9 = 2
            r4.<init>(r5, r6, r7, r8, r9)
            kotlin.jvm.internal.ALambdaS835S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS835S0100000_4
            r0 = 198(0xc6, float:2.77E-43)
            r1.<init>(r7, r0)
            X.C786350UmE.LIZ(r8, r6, r1, r4)
        L69:
            return
        L6a:
            r0 = 0
            goto L3e
        L6d:
            if (r7 == 0) goto L69
            r7.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter.LJJLI(com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List, kotlin.jvm.functions.Function0, int):void");
    }
}
