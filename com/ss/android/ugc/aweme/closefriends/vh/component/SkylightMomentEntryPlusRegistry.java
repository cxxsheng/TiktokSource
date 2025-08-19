package com.ss.android.ugc.aweme.closefriends.vh.component;

import X.AbstractC1852350yC6;
import X.C0XNL;
import X.C1852040yBb;
import X.C1852430yCE;
import X.C1852440yCF;
import X.C1852860yCv;
import X.C2319041FjH;
import X.InterfaceC1401760mTL;
import Y.ATListenerS612S0100000_1;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class SkylightMomentEntryPlusRegistry implements SkylightComponentRegistry {
    public static volatile SkylightMomentEntryPlusRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightMomentEntryPlusRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightMomentEntryPlusRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightMomentEntryPlusRegistry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852440yCF getGroup() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852430yCE getPriority() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final AbstractC1852350yC6 create() {
        return new SkylightVHComponent<C1852040yBb>() { // from class: X.0yCv
            public ImageView LJIIJJI;
            public boolean LJIIL;
            public final boolean LJIILIIL = true;

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIILIIL;
            }

            @Override // X.AbstractC1852350yC6
            public final void LJJLIIIJJIZ() {
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.m_b_res_0x7f0a58e7);
                this.LJIIJJI = imageView;
                if (imageView != null) {
                    imageView.setBackgroundResource(R.drawable.__res_0x7f0848f6);
                }
            }

            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                return new C1852040yBb(c0bii);
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            public final void LJJZZI(int i) {
                if (i == 2) {
                    IMExtKt.LJIIL(UnitUtils.dp2px(14.5d), this.LJIIJJI);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent, X.AbstractC1852350yC6
            public final void LJJLIIIJILLIZJL(UpdateStateFrom from) {
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJLIIIJILLIZJL(from);
                ImageView imageView = this.LJIIJJI;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                this.LJIIL = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
            @Override // X.AbstractC1852350yC6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJJLL(X.C0BII r6) {
                /*
                    r5 = this;
                    boolean r0 = r6 instanceof X.C1852870yCw
                    if (r0 == 0) goto La
                    X.0yCw r6 = (X.C1852870yCw) r6
                L6:
                    r4 = 0
                    if (r6 != 0) goto Lc
                    return r4
                La:
                    r6 = 0
                    goto L6
                Lc:
                    java.lang.Class<X.0yBa> r0 = X.InterfaceC1852030yBa.class
                    X.0mTK r2 = r5.LJJJZ(r0)
                    X.0yBa r2 = (X.InterfaceC1852030yBa) r2
                    r1 = 1
                    if (r2 == 0) goto L65
                    java.lang.Object r0 = r6.LIZJ
                    boolean r0 = r2.LJJIJIL(r0)
                    if (r0 != r1) goto L65
                    r3 = 1
                L20:
                    java.lang.Class<X.0yD7> r0 = X.InterfaceC1852980yD7.class
                    X.0mTK r0 = r5.LJJJZ(r0)
                    X.0yD7 r0 = (X.InterfaceC1852980yD7) r0
                    if (r0 == 0) goto L63
                    java.lang.Integer r2 = r0.LJJIIJZLJL(r6)
                    com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo$TopWindowType r0 = com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo.TopWindowType.CloseFriend
                    int r1 = r0.getType()
                    if (r2 == 0) goto L63
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L63
                    r2 = 1
                L3d:
                    if (r3 != 0) goto L62
                    int r1 = r6.LIZIZ
                    com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModelType r0 = com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModelType.TYPE_BUSINESS
                    int r0 = r0.getValue()
                    if (r1 != r0) goto L62
                    java.lang.String r1 = r6.LIZ
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    java.lang.String r0 = r0.getCurUserId()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L62
                    boolean r0 = X.C8284035j.LIZ()
                    if (r0 == 0) goto L62
                    if (r2 == 0) goto L62
                    r4 = 1
                L62:
                    return r4
                L63:
                    r2 = 0
                    goto L3d
                L65:
                    r3 = 0
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1852860yCv.LJJLL(X.0BII):boolean");
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            public final void LJJZZIII(C1852040yBb state, UpdateStateFrom from) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJZZIII(state, from);
                ImageView imageView = this.LJIIJJI;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                final ImageView imageView2 = this.LJIIJJI;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                        imageView2.setImageResource(R.drawable.__res_0x7f08105b);
                    } else {
                        imageView2.setImageResource(R.drawable.__res_0x7f08105a);
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView2, new ATListenerS612S0100000_1(imageView2, 2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.closefriends.vh.component.SkylightMomentEntryPlusComponent$setRightDownIcon$1$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, SkylightMomentEntryPlusComponent$setRightDownIcon$1$2.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(SkylightMomentEntryPlusComponent$setRightDownIcon$1$2 skylightMomentEntryPlusComponent$setRightDownIcon$1$2, View view) {
                            String simpleName;
                            skylightMomentEntryPlusComponent$setRightDownIcon$1$2.getClass();
                            IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(C2319041FjH.LIZIZ, null, new MomentPageEnterParamsBuilder(AFLambdaS387S0000000_29.get$arr$(64)), 67108864, null, 8, null);
                            C1852860yCv c1852860yCv = skylightMomentEntryPlusComponent$setRightDownIcon$1$2.a;
                            c1852860yCv.getClass();
                            InterfaceC1401760mTL interfaceC1401760mTL = (InterfaceC1401760mTL) c1852860yCv.LJJJZ(InterfaceC1401760mTL.class);
                            if (interfaceC1401760mTL != null) {
                                interfaceC1401760mTL.LJFF(true);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(skylightMomentEntryPlusComponent$setRightDownIcon$1$2.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.vh.com3.SkylightMomentEntryPlusComponent$setRightDownIcon$1$2", "com_ss_android_ugc_aweme_closefriends_vh_component_SkylightMomentEntryPlusComponent$setRightDownIcon$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    TimonTransmit.android_view_View_post(LJJLIIIIJ(), new Runnable() { // from class: X.0lOj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Rect rect = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(imageView2, rect);
                            float f = 4;
                            rect.top -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            float f2 = 8;
                            rect.bottom += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            rect.left -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            rect.right += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            LJJLIIIIJ().setTouchDelegate(new TouchDelegate(rect, imageView2));
                        }
                    });
                }
                if (from == UpdateStateFrom.BIND && !this.LJIIL) {
                    this.LJIIL = true;
                    InterfaceC1401760mTL interfaceC1401760mTL = (InterfaceC1401760mTL) LJJJZ(InterfaceC1401760mTL.class);
                    if (interfaceC1401760mTL != null) {
                        interfaceC1401760mTL.LJFF(false);
                    }
                }
            }
        };
    }

    public SkylightMomentEntryPlusRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJ;
        this.LIZIZ = C1852430yCE.LJ;
    }
}
