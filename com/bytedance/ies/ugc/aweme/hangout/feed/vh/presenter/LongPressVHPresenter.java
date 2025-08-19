package com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter;

import X.AbstractC19258810Fz;
import X.C1AIX;
import X.C20293114Lu;
import Y.ATListenerS650S0100000_46;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.panel.ui.ActionPanel;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.LongPressVHPresenter;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LongPressVHPresenter extends AbstractC19258810Fz {
    public static final int q = UnitUtils.dp2px(44);
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7690m;
    public final Lazy n;
    public ActionPanel o;
    public final C20293114Lu p;

    @Override // X.AbstractC19258810Fz
    public final void LIZLLL() {
    }

    @Override // X.AbstractC19258810Fz
    public final void LJ() {
        ActionPanel actionPanel = this.o;
        if (actionPanel != null) {
            actionPanel.LIZ();
        }
    }

    public final Point LJI() {
        return (Point) this.f7690m.getValue();
    }

    public final Rect LJII() {
        return (Rect) this.n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressVHPresenter(final View itemView, C1AIX vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(19));
        this.f7690m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(20));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(21));
        this.p = (C20293114Lu) CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, this.g);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS650S0100000_46(this, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.1AIv
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2181421AIv.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC2181421AIv viewOnLongClickListenerC2181421AIv, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC2181421AIv.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.vh.pre.LongPressVHPresenter$2", "com_bytedance_ies_ugc_aweme_hangout_feed_vh_presenter_LongPressVHPresenter$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (HangoutUtilsKt.LJIIIZ(viewOnLongClickListenerC2181421AIv.a.i)) {
                    Context context = viewOnLongClickListenerC2181421AIv.a.e;
                    DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f113876)).show();
                } else {
                    LongPressVHPresenter longPressVHPresenter = viewOnLongClickListenerC2181421AIv.a;
                    View view2 = itemView;
                    Aweme aweme = longPressVHPresenter.i;
                    if (aweme != null) {
                        view2.getLocalVisibleRect(longPressVHPresenter.LJII());
                        if (longPressVHPresenter.LJII().height() >= LongPressVHPresenter.q) {
                            C2181401AIt c2181401AIt = new C2181401AIt("outer_long_press");
                            C2181431AIw c2181431AIw = new C2181431AIw(aweme, (Rect) longPressVHPresenter.l.getValue(), longPressVHPresenter.LJI(), new ALambdaS163S0400000_46(view2, longPressVHPresenter, aweme, c2181401AIt, 0), new ALambdaS877S0100000_46(longPressVHPresenter, 56));
                            longPressVHPresenter.c.LIZIZ().invoke(c2181431AIw.LIZIZ);
                            longPressVHPresenter.LJI().x -= longPressVHPresenter.LJII().left;
                            longPressVHPresenter.LJI().y -= longPressVHPresenter.LJII().top;
                            view2.getGlobalVisibleRect(longPressVHPresenter.LJII());
                            longPressVHPresenter.LJI().x += longPressVHPresenter.LJII().left;
                            longPressVHPresenter.LJI().y += longPressVHPresenter.LJII().top;
                            ActionPanel actionPanel = longPressVHPresenter.o;
                            if (actionPanel == null) {
                                actionPanel = new ActionPanel(longPressVHPresenter.c, c2181431AIw.LIZIZ.width());
                                longPressVHPresenter.o = actionPanel;
                            }
                            actionPanel.LIZIZ(c2181431AIw, c2181401AIt);
                        }
                    }
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
