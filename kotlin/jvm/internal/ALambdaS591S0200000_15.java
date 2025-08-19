package kotlin.jvm.internal;

import X.C0PIE;
import X.C646040PFn;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.hybrid_impl.jsb.PerformXPlayPreCheckResultModel;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.theme.MultiLinkThemedCompetitionBusinessLayer;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvHomeFragment;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public class ALambdaS591S0200000_15 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS591S0200000_15(QuickInteractTask quickInteractTask, MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement, int i) {
        super(2);
        this.$t = i;
        this.l0 = quickInteractTask;
        this.l1 = multiLinkMicSeatGiftIconElement;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS591S0200000_15(QuickInteractTask quickInteractTask, MultiLinkThemedCompetitionBusinessLayer multiLinkThemedCompetitionBusinessLayer, int i) {
        super(2);
        this.$t = i;
        this.l0 = quickInteractTask;
        this.l1 = multiLinkThemedCompetitionBusinessLayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS591S0200000_15(PerformXPlayPreCheckResultModel performXPlayPreCheckResultModel, C0PIE c0pie, int i) {
        super(2);
        this.$t = i;
        this.l0 = performXPlayPreCheckResultModel;
        this.l1 = c0pie;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS591S0200000_15 aLambdaS591S0200000_15, Object obj, Object obj2) {
        JsonObject jsonObjectLIZ;
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C646040PFn c646040PFnLIZ = ((PerformXPlayPreCheckResultModel) aLambdaS591S0200000_15.l0).LIZ();
        if (c646040PFnLIZ != null && (jsonObjectLIZ = c646040PFnLIZ.LIZ()) != null) {
            jsonObjectLIZ.addProperty("code", Integer.valueOf(iIntValue));
            jsonObjectLIZ.addProperty("msg", msg);
        }
        ((C0PIE) aLambdaS591S0200000_15.l1).finishWithResult((PerformXPlayPreCheckResultModel) aLambdaS591S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS591S0200000_15 aLambdaS591S0200000_15, Object obj, Object obj2) throws NumberFormatException {
        CharSequence charSequence = (CharSequence) obj2;
        if (((Boolean) obj).booleanValue() && charSequence != null) {
            QuickInteractTask quickInteractTask = (QuickInteractTask) aLambdaS591S0200000_15.l0;
            quickInteractTask.getClass();
            quickInteractTask.LJFF = charSequence;
        }
        LinkMicQuickInteractView linkMicQuickInteractView = ((MultiLinkMicSeatGiftIconElement) aLambdaS591S0200000_15.l1).LIZIZ;
        if (linkMicQuickInteractView != null) {
            linkMicQuickInteractView.LIZJ((QuickInteractTask) aLambdaS591S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS591S0200000_15 aLambdaS591S0200000_15, Object obj, Object obj2) {
        CharSequence charSequence = (CharSequence) obj2;
        if (((Boolean) obj).booleanValue() && charSequence != null) {
            QuickInteractTask quickInteractTask = (QuickInteractTask) aLambdaS591S0200000_15.l0;
            quickInteractTask.getClass();
            quickInteractTask.LJFF = charSequence;
        }
        ((MultiLinkThemedCompetitionBusinessLayer) aLambdaS591S0200000_15.l1).LJIIJJI().LIZ((QuickInteractTask) aLambdaS591S0200000_15.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS591S0200000_15(SoloKtvHomeFragment soloKtvHomeFragment, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = soloKtvHomeFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS591S0200000_15(ScrollLyricConfigV2 scrollLyricConfigV2, ScrollLyricService scrollLyricService, int i) {
        super(2);
        this.$t = i;
        this.l0 = scrollLyricConfigV2;
        this.l1 = scrollLyricService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS591S0200000_15 aLambdaS591S0200000_15, Object obj, Object obj2) {
        final int iIntValue = ((Number) obj).intValue();
        TextView tv = (TextView) obj2;
        Intrinsics.checkNotNullParameter(tv, "tv");
        TextView textView = null;
        if (iIntValue == FirstLevelTab.OrderSongTab.getValue()) {
            String firstTabName = ((SoloKtvHomeFragment) aLambdaS591S0200000_15.l1).E.getFirstTabName();
            if (firstTabName != null && (!TextUtils.isEmpty(firstTabName))) {
                tv.setText(firstTabName);
            }
            View view = (View) aLambdaS591S0200000_15.l0;
            if (view != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0oo_res_0x7f0aadb4);
            }
            String firstCorner = ((SoloKtvHomeFragment) aLambdaS591S0200000_15.l1).E.getFirstCorner();
            if (firstCorner != null) {
                if (textView != null) {
                    textView.setText(firstCorner);
                }
                if (TextUtils.isEmpty(firstCorner)) {
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                } else if (textView != null) {
                    textView.setVisibility(0);
                }
            }
        } else if (iIntValue == FirstLevelTab.RealTimeChorusTab.getValue()) {
            View view2 = (View) aLambdaS591S0200000_15.l0;
            if (view2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0p__res_0x7f0aadf3);
            }
            String secondCorner = ((SoloKtvHomeFragment) aLambdaS591S0200000_15.l1).E.getSecondCorner();
            if (secondCorner != null) {
                if (textView != null) {
                    textView.setText(secondCorner);
                }
                if (TextUtils.isEmpty(secondCorner)) {
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                } else if (textView != null) {
                    textView.setVisibility(0);
                }
            }
            tv.setText(((SoloKtvHomeFragment) aLambdaS591S0200000_15.l1).E.getSecondTabName());
        }
        final SoloKtvHomeFragment soloKtvHomeFragment = (SoloKtvHomeFragment) aLambdaS591S0200000_15.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tv, new View.OnClickListener() { // from class: X.0Pge
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewEventTracker.onViewClick(view3);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view3);
                } else {
                    OperateMonitor.onClick(view3, ViewOnClickListenerC655490Pge.class.getName());
                    LIZ(this, view3);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC655490Pge r6, android.view.View r7) {
                /*
                    com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvHomeFragment r1 = r1
                    int r0 = r2
                    r1.xV(r0)
                    com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvHomeFragment r5 = r1
                    r5.getClass()
                    r0 = 2131398634(0x7f0a8fea, float:1.841807E38)
                    boolean r0 = com.bytedance.android.livesdk.utils.DoubleClickUtil.isDoubleClick(r0)
                    r4 = 0
                    if (r0 == 0) goto L7f
                    com.google.android.material.appbar.AppBarLayout r0 = r5.f6187J
                    if (r0 == 0) goto L7d
                    android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                L1e:
                    boolean r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
                    if (r0 == 0) goto L7b
                    androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r1
                    if (r1 == 0) goto L7b
                    androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r2 = r1.getBehavior()
                L2a:
                    boolean r0 = r2 instanceof com.google.android.material.appbar.AppBarLayout.Behavior
                    if (r0 == 0) goto L3c
                    com.google.android.material.appbar.ViewOffsetBehavior r2 = (com.google.android.material.appbar.ViewOffsetBehavior) r2
                    r1 = 0
                    if (r2 == 0) goto L3c
                    int r0 = r2.getTopAndBottomOffset()
                    if (r0 == 0) goto L7f
                    r2.setTopAndBottomOffset(r1)
                L3c:
                    com.bytedance.android.livesdk.rxbus.RxBus r3 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
                    X.0Ada r1 = r5.d
                    if (r1 == 0) goto L78
                    com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab.OrderSongTab
                    int r0 = r0.getValue()
                    java.util.List r0 = r1.Zi1(r0)
                    if (r0 == 0) goto L78
                    java.util.Iterator r2 = r0.iterator()
                L54:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L76
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    X.0Acj r0 = (X.C270860Acj) r0
                    boolean r0 = r0.LJII
                    if (r0 == 0) goto L54
                L65:
                    X.0Acj r1 = (X.C270860Acj) r1
                    if (r1 == 0) goto L78
                    java.lang.String r1 = r1.LIZ
                    if (r1 == 0) goto L78
                L6d:
                    X.0PgV r0 = new X.0PgV
                    r0.<init>(r1)
                    r3.LIZ(r0)
                    goto L7f
                L76:
                    r1 = r4
                    goto L65
                L78:
                    java.lang.String r1 = "recommend"
                    goto L6d
                L7b:
                    r2 = r4
                    goto L2a
                L7d:
                    r1 = r4
                    goto L1e
                L7f:
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcb
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcb
                    if (r0 == 0) goto Ld7
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcb
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcb
                    if (r0 == 0) goto Ld7
                    java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lcb
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcb
                    r2.<init>()     // Catch: java.lang.Exception -> Lcb
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lcb
                    r2.append(r0)     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r0 = ",2,"
                    r2.append(r0)     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lcb
                    r2.append(r0)     // Catch: java.lang.Exception -> Lcb
                    r1 = 44
                    r2.append(r1)     // Catch: java.lang.Exception -> Lcb
                    if (r7 == 0) goto Lb8
                    java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lcb
                Lb8:
                    r2.append(r4)     // Catch: java.lang.Exception -> Lcb
                    r2.append(r1)     // Catch: java.lang.Exception -> Lcb
                    r2.append(r3)     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lcb
                    X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lcb
                    r0.LIZ(r1)     // Catch: java.lang.Exception -> Lcb
                    return
                Lcb:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.l.sol.ka.v.SoloKtvHomeFragment$initView$tabInitTask$1$5"
                    java.lang.String r2 = "com_bytedance_android_live_soloktv_karaokestation_view_SoloKtvHomeFragment$initView$tabInitTask$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                Ld7:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC655490Pge.LIZ(X.0Pge, android.view.View):void");
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS591S0200000_15 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            java.lang.Number r10 = (java.lang.Number) r10
            int r5 = r10.intValue()
            java.lang.Number r11 = (java.lang.Number) r11
            int r8 = r11.intValue()
            if (r5 <= 0) goto La5
            if (r8 <= 0) goto La5
            java.lang.Object r1 = r9.l0
            com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2 r1 = (com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2) r1
            float r0 = (float) r5
            r1.LJ = r0
            int r0 = r1.LIZ
            if (r0 != 0) goto L21
            int r0 = r1.LJIIJJI
            int r0 = r8 / r0
            r1.LIZ = r0
        L21:
            int r0 = r1.LIZ
            int r0 = r8 - r0
            r1.LJIIL = r0
            java.lang.Object r7 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService r7 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService) r7
            X.0PYK r6 = r7.LJFF
            boolean r0 = r6 instanceof X.C0PYL
            if (r0 == 0) goto L5c
            X.0PYL r6 = (X.C0PYL) r6
            if (r6 == 0) goto L5c
            X.0Pie r0 = r7.LJ
            if (r0 == 0) goto L51
            java.lang.Long r1 = r0.LJ
            java.lang.Long r0 = r0.LJFF
            if (r1 == 0) goto L51
            if (r0 == 0) goto L51
            long r3 = r0.longValue()
            long r1 = r1.longValue()
            java.util.List<X.0PcR> r0 = r6.LIZIZ
            java.util.List r4 = com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService.LJIJ(r1, r3, r0)
            if (r4 != 0) goto L53
        L51:
            java.util.List<X.0PcR> r4 = r6.LIZIZ
        L53:
            X.0Pif r3 = r7.LIZLLL
            int r2 = r6.LIZJ
            long r0 = r6.LIZLLL
            r3.LJ(r2, r0, r4)
        L5c:
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService) r0
            kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r2 = r0.LJIILIIL
            if (r2 == 0) goto L6f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r2.invoke(r1, r0)
        L6f:
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService) r0
            X.0Pif r0 = r0.LIZLLL
            java.util.List r1 = r0.LIZLLL()
            if (r1 == 0) goto La5
            int r0 = r1.size()
            java.util.ListIterator r2 = r1.listIterator(r0)
        L83:
            boolean r0 = r2.hasPrevious()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r2.previous()
            X.0PcR r0 = (X.C652880PcR) r0
            int r1 = r0.LIZ
            r0 = 3
            if (r1 != r0) goto L83
            int r1 = r2.nextIndex()
        L98:
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService) r0
            com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view.ScrollLyricAdapterV2 r0 = r0.LJIJJ()
            if (r0 == 0) goto La5
            r0.notifyItemChanged(r1)
        La5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La8:
            r1 = -1
            goto L98
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS591S0200000_15.invoke$4(kotlin.jvm.internal.ALambdaS591S0200000_15, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
