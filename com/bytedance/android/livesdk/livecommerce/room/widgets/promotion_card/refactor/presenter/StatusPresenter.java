package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C0ORT;
import X.C0OWF;
import X.C0XNL;
import X.C1879040yt9;
import X.C564320Lxz;
import X.C623270OPy;
import X.C623620ORh;
import X.InterfaceC623680ORn;
import X.InterfaceC624230OTq;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.largemode.LargeModeConfigHelper;
import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StatusPresenter extends AbstractC623640ORj implements TickListener {
    public String c;
    public C0OWF d;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        boolean z;
        super.onUnBind();
        C0OWF c0owf = this.d;
        if (c0owf != null) {
            synchronized (c0owf) {
                z = c0owf.b;
            }
            if (z && 1 != 0 && c0owf != null) {
                c0owf.LIZ();
                this.d = null;
            }
        }
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        QLiveData<C623620ORh> qLiveData;
        InterfaceC624230OTq interfaceC624230OTqEl1;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ;
        InterfaceC624230OTq interfaceC624230OTqEl12;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ2;
        InterfaceC624230OTq interfaceC624230OTqEl13;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ3;
        InterfaceC624230OTq interfaceC624230OTqEl14;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ4;
        InterfaceC624230OTq interfaceC624230OTqEl15;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ5;
        InterfaceC624230OTq interfaceC624230OTqEl16;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ6;
        QLiveData<ECUIPromotion> qLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && (qLiveData2 = explainCardViewModel.j) != null) {
            qLiveData2.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 12));
        }
        getQuery().find(R.id.iv_close).clickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.StatusPresenter$bind$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, StatusPresenter$bind$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(StatusPresenter$bind$2 statusPresenter$bind$2, View view) {
                ILiveRoomInfo iLiveRoomInfo;
                ECUIPromotion value;
                QLiveData<C0ORT<Unit>> qLiveData3;
                ExplainCardViewModel explainCardViewModel2 = statusPresenter$bind$2.a.b;
                if (explainCardViewModel2 != null && (qLiveData3 = explainCardViewModel2.k) != null) {
                    qLiveData3.setValue(new C0ORT<>(Unit.INSTANCE));
                }
                ExplainCardViewModel explainCardViewModel3 = statusPresenter$bind$2.a.b;
                String simpleName = null;
                try {
                    if (explainCardViewModel3 != null) {
                        iLiveRoomInfo = explainCardViewModel3.d;
                        QLiveData<ECUIPromotion> qLiveData4 = explainCardViewModel3.j;
                        if (qLiveData4 != null) {
                            value = qLiveData4.getValue();
                        }
                        UtilityKotlinExtentionsKt.LIZLLL(iLiveRoomInfo, value, new ALambdaS951S0100000_14(statusPresenter$bind$2.a, 26));
                        if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(statusPresenter$bind$2.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                            return;
                        }
                        return;
                    }
                    iLiveRoomInfo = null;
                    if (!ReplayContext.LJFF.LIZIZ) {
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.pre.StatusPresenter$bind$2", "com_bytedance_android_livesdk_livecommerce_room_widgets_promotion_card_refactor_presenter_StatusPresenter$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
                value = null;
                UtilityKotlinExtentionsKt.LIZLLL(iLiveRoomInfo, value, new ALambdaS951S0100000_14(statusPresenter$bind$2.a, 26));
            }
        });
        TextView textView = (TextView) getQuery().find(R.id._3h6_res_0x7f0abf9f).view();
        if (textView != null) {
            C1879040yt9.LIZIZ(LivePhotoEditExperiments.DEFAULT, textView);
        }
        View view = getQuery().find(R.id.iv_close).view();
        String strString = PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f11275d);
        if (view != null && strString != null) {
            ViewCompat.setAccessibilityDelegate(view, new C564320Lxz(strString, true));
        }
        ExplainCardViewModel explainCardViewModel2 = this.b;
        if (explainCardViewModel2 != null && (interfaceC624230OTqEl16 = explainCardViewModel2.el1()) != null && (componentLargeModeConfigLIZIZ6 = interfaceC624230OTqEl16.LIZIZ("ExplainCard", "ExplainCard.TopArea")) != null) {
            LargeModeConfigHelper.LIZ(getQuery().view(), componentLargeModeConfigLIZIZ6);
        }
        ExplainCardViewModel explainCardViewModel3 = this.b;
        if (explainCardViewModel3 != null && (interfaceC624230OTqEl15 = explainCardViewModel3.el1()) != null && (componentLargeModeConfigLIZIZ5 = interfaceC624230OTqEl15.LIZIZ("ExplainCard", "ExplainCard.TopArea.Close")) != null) {
            LargeModeConfigHelper.LIZ(getQuery().find(R.id.iv_close).view(), componentLargeModeConfigLIZIZ5);
        }
        View view2 = getQuery().find(R.id.oit).view();
        ExplainCardViewModel explainCardViewModel4 = this.b;
        if (explainCardViewModel4 != null && (interfaceC624230OTqEl14 = explainCardViewModel4.el1()) != null && (componentLargeModeConfigLIZIZ4 = interfaceC624230OTqEl14.LIZIZ("ExplainCard", "ExplainCard.TopArea.Tag")) != null) {
            LargeModeConfigHelper.LIZ(view2, componentLargeModeConfigLIZIZ4);
        }
        ExplainCardViewModel explainCardViewModel5 = this.b;
        if (explainCardViewModel5 != null && (interfaceC624230OTqEl13 = explainCardViewModel5.el1()) != null && (componentLargeModeConfigLIZIZ3 = interfaceC624230OTqEl13.LIZIZ("ExplainCard", "ExplainCard.TopArea.Tag.Text")) != null) {
            LargeModeConfigHelper.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3h6_res_0x7f0abf9f), componentLargeModeConfigLIZIZ3);
        }
        View view3 = getQuery().find(R.id.oiu).view();
        ExplainCardViewModel explainCardViewModel6 = this.b;
        if (explainCardViewModel6 != null && (interfaceC624230OTqEl12 = explainCardViewModel6.el1()) != null && (componentLargeModeConfigLIZIZ2 = interfaceC624230OTqEl12.LIZIZ("ExplainCard", "ExplainCard.TopArea.Tag")) != null) {
            LargeModeConfigHelper.LIZ(view3, componentLargeModeConfigLIZIZ2);
        }
        ExplainCardViewModel explainCardViewModel7 = this.b;
        if (explainCardViewModel7 != null && (interfaceC624230OTqEl1 = explainCardViewModel7.el1()) != null && (componentLargeModeConfigLIZIZ = interfaceC624230OTqEl1.LIZIZ("ExplainCard", "ExplainCard.TopArea.Tag.Text")) != null) {
            LargeModeConfigHelper.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3h6_res_0x7f0abf9f), componentLargeModeConfigLIZIZ);
        }
        ExplainCardViewModel explainCardViewModel8 = this.b;
        if (explainCardViewModel8 != null && (qLiveData = explainCardViewModel8.w) != null) {
            qLiveData.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 13));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(com.bytedance.android.ec.model.promotion.ECUIPromotion r13) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.StatusPresenter.U(com.bytedance.android.ec.model.promotion.ECUIPromotion):void");
    }

    @Override // com.bytedance.android.shopping.api.common.TickListener
    public final boolean onTick(long j) {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strString;
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.j) != null && (value = qLiveData.getValue()) != null) {
            Query queryFind = getQuery().find(R.id._3h6_res_0x7f0abf9f);
            if (value.isSecKill().booleanValue() && value.campaign.endTime > j && queryFind.isVisible()) {
                Context context = getQContext().context();
                long j2 = value.campaign.endTime - j;
                Intrinsics.checkNotNullParameter(context, "context");
                C623270OPy c623270OPy = new C623270OPy();
                if (j2 > 0) {
                    long j3 = j2 / 1000;
                    int i = ((int) j3) % 60;
                    long j4 = 60;
                    long j5 = j3 / j4;
                    int i2 = ((int) j5) % 60;
                    int i3 = (int) (j5 / j4);
                    int i4 = i3 % 24;
                    int i5 = i3 / 24;
                    if (i5 > 0) {
                        String.valueOf(i5);
                    }
                    if (i4 < 10) {
                        strValueOf = PluginResourcesKt.string(context, R.string.__res_0x7f117a47, Integer.valueOf(i4));
                    } else {
                        strValueOf = String.valueOf(i4);
                    }
                    c623270OPy.LIZ = strValueOf;
                    if (i2 < 10) {
                        strValueOf2 = PluginResourcesKt.string(context, R.string.__res_0x7f117a47, Integer.valueOf(i2));
                    } else {
                        strValueOf2 = String.valueOf(i2);
                    }
                    c623270OPy.LIZIZ = strValueOf2;
                    if (i < 10) {
                        strValueOf3 = PluginResourcesKt.string(context, R.string.__res_0x7f117a47, Integer.valueOf(i));
                    } else {
                        strValueOf3 = String.valueOf(i);
                    }
                    c623270OPy.LIZJ = strValueOf3;
                    if (i5 > 0) {
                        strString = PluginResourcesKt.string(context, R.string.__res_0x7f117a37, Integer.valueOf(i5), c623270OPy.LIZ, c623270OPy.LIZIZ, c623270OPy.LIZJ);
                    } else {
                        strString = PluginResourcesKt.string(context, R.string.__res_0x7f117a43, c623270OPy.LIZ, c623270OPy.LIZIZ, strValueOf3);
                    }
                    c623270OPy.LIZLLL = strString;
                } else {
                    c623270OPy.LIZ = PluginResourcesKt.string(context, R.string.__res_0x7f117a42);
                    c623270OPy.LIZIZ = PluginResourcesKt.string(context, R.string.__res_0x7f117a42);
                    c623270OPy.LIZJ = PluginResourcesKt.string(context, R.string.__res_0x7f117a42);
                }
                String str = c623270OPy.LIZLLL;
                if (str != null) {
                    getQuery().find(R.id._3h6_res_0x7f0abf9f).text(str);
                }
                return true;
            }
            if (queryFind.isVisible()) {
                U(value);
            }
        }
        return false;
    }
}
