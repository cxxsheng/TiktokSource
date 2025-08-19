package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.vp;

import X.AbstractC19258810Fz;
import X.C1317804yz;
import X.C1317904z0;
import X.C1327790kY2;
import X.C1AIX;
import X.C778850Ua8;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class DisLikeCoverVHPresenter extends AbstractC19258810Fz {
    public final FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7732m;

    @Override // X.AbstractC19258810Fz
    public final void LJFF() {
        super.LJFF();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.l);
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC19258810Fz
    public final void LIZLLL() {
        String aid;
        if (this.i == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.l);
        this.l.addView((View) this.f7732m.getValue());
        Set<String> set = C778850Ua8.LIZ;
        Aweme aweme = this.i;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (CollectionsKt___CollectionsKt.contains(set, aid)) {
            this.l.setVisibility(0);
        } else {
            this.l.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new View.OnClickListener() { // from class: X.04fM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1196104fM.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1196104fM viewOnClickListenerC1196104fM, View view) {
                String simpleName;
                viewOnClickListenerC1196104fM.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1196104fM.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.vie.vp.DisLikeCoverVHPresenter$onBind$1", "com_bytedance_ies_ugc_aweme_learning_feed_card_viewholder_vp_DisLikeCoverVHPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.l, new View.OnLongClickListener() { // from class: X.050Y
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C050Y.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C050Y c050y, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c050y.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.vie.vp.DisLikeCoverVHPresenter$onBind$2", "com_bytedance_ies_ugc_aweme_learning_feed_card_viewholder_vp_DisLikeCoverVHPresenter$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c050y.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        EventBusWrapper.register(this);
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(this.l);
        c1317904z0LIZ.LIZ(R.color.__res_0x7f061186);
        c1317904z0LIZ.LIZJ.setCornerRadius(this.h.LJI);
        c1317904z0LIZ.LIZJ();
    }

    @Subscribe
    public final void onShowUnLikeCoverEvent(C1327790kY2 event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && this.k) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = this.i;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                this.l.setVisibility(0);
                this.l.bringToFront();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisLikeCoverVHPresenter(View itemView, C1AIX vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ix_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f7732m = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(itemView, this, 10));
    }
}
