package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import X.C1661010tDU;
import X.C1662680tGB;
import X.C1662890tGW;
import X.C1664820tJd;
import X.InterfaceC1658360t9D;
import X.InterfaceC1660220tCD;
import Y.ACListenerS43S0100000_6;
import Y.ATListenerS639S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class EventHandlePresenter extends CommonVHPresenter {
    public final ExtendVideoHolderAbility p;
    public IPinchViewModel q;
    public InterfaceC1658360t9D r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7803t;
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        IHorizonView iHorizonView;
        super.LIZLLL(z);
        if (this.f7803t && (iHorizonView = this.k.LJIIIZ) != null) {
            iHorizonView.removeOnPageChangeListener((C1664820tJd) this.u.getValue());
        }
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        if (i == 0 && (feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(this.k.getFeedItemFragment())) != null) {
            feedSlidesPhotosVM.Ry(new C1662680tGB(null, this, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventHandlePresenter(C1662890tGW vhContext, ExtendVideoHolderAbility ability) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.p = ability;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, NitaOptAB.OPEN_ALL));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 126));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, new ATListenerS639S0100000_33(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.a, new View.OnLongClickListener() { // from class: X.0tG6
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1662630tG6.class.getName());
                return LIZ(this, view);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LIZ(X.ViewOnLongClickListenerC1662630tG6 r8, android.view.View r9) {
                /*
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4f
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4f
                    if (r0 == 0) goto L5b
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4f
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4f
                    if (r0 == 0) goto L5b
                    java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L4f
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4f
                    r2.<init>()     // Catch: java.lang.Exception -> L4f
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4f
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = ",3,"
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> L4f
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    r1 = 44
                    r2.append(r1)     // Catch: java.lang.Exception -> L4f
                    if (r9 == 0) goto L32
                    goto L34
                L32:
                    r0 = 0
                    goto L3c
                L34:
                    java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L4f
                L3c:
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    r2.append(r1)     // Catch: java.lang.Exception -> L4f
                    r2.append(r3)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L4f
                    X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L4f
                    r0.LIZ(r1)     // Catch: java.lang.Exception -> L4f
                    goto L5b
                L4f:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.ie.u.aw.ph.hor.hol.vi.nor.EventHandlePresenter$2"
                    java.lang.String r2 = "com_bytedance_ies_ugc_aweme_photos_horizon_holder_video_normal_EventHandlePresenter$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L5b:
                    com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.EventHandlePresenter r0 = r8.a
                    X.0tGE r0 = r0.n
                    X.0t8L<java.lang.Boolean> r0 = r0.c
                    java.lang.Object r1 = r0.getValue()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto La0
                    long r0 = android.os.SystemClock.uptimeMillis()
                    r4 = 3
                    r5 = 0
                    r7 = 0
                    r2 = r0
                    r6 = r5
                    android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r0, r2, r4, r5, r6, r7)
                    com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.EventHandlePresenter r0 = r8.a
                    X.0t9D r0 = r0.r
                    if (r0 == 0) goto L86
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    r0.as(r1)
                L86:
                    r1.recycle()
                    com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.EventHandlePresenter r0 = r8.a
                    com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r0.k
                    android.view.View$OnLongClickListener r0 = r0.LJIIL
                    if (r0 == 0) goto La0
                    boolean r0 = r0.onLongClick(r9)
                L95:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    if (r0 == 0) goto La2
                    boolean r0 = r0.booleanValue()
                    return r0
                La0:
                    r0 = 0
                    goto L95
                La2:
                    java.lang.NullPointerException r1 = new java.lang.NullPointerException
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLongClickListenerC1662630tG6.LIZ(X.0tG6, android.view.View):boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS43S0100000_6(this, 344));
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        IHorizonView iHorizonView;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (this.q == null) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            InterfaceC1660220tCD interfaceC1660220tCD = this.j.LIZJ;
            if (interfaceC1660220tCD instanceof C1661010tDU) {
                fragmentActivity = ((C1661010tDU) interfaceC1660220tCD).a;
            } else {
                fragmentActivity = null;
            }
            this.q = feedPinchService.getPinchViewModel(fragmentActivity, this.k.getEventType());
        }
        if (this.r == null) {
            FeedPinchService feedPinchService2 = FeedPinchService.INSTANCE;
            Fragment feedItemFragment = this.k.getFeedItemFragment();
            if (feedItemFragment == null) {
                feedItemFragment = this.k.getFragment();
            }
            this.r = feedPinchService2.getPinchItemViewModel(feedItemFragment);
        }
        if (this.p.LJII() && (iHorizonView = this.k.LJIIIZ) != null) {
            iHorizonView.addOnPageChangeListener((C1664820tJd) this.u.getValue());
        }
    }
}
