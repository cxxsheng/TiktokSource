package com.ss.android.ugc.route_monitor.impl.route_out.control.bean;

import X.AbstractC1254170idI;
import X.C1250900iY1;
import X.C1254500idp;
import X.C1254550idu;
import X.InterfaceC1254620ie1;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ControlRule {
    public static final C1254500idp Companion = new C1254500idp();
    public int action;
    public RuleExtraData extraData;
    public int priority;
    public int strategyType;
    public List<RuleConditionBean> validCondition;
    public String certId = "";
    public String ruleId = "";

    public final int getAction() {
        return this.action;
    }

    public final String getCertId() {
        return this.certId;
    }

    public final RuleExtraData getExtraData() {
        return this.extraData;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getRuleId() {
        return this.ruleId;
    }

    public final int getStrategyType() {
        return this.strategyType;
    }

    public final List<RuleConditionBean> getValidCondition() {
        return this.validCondition;
    }

    public final boolean actionIsDialogIntercept() {
        if (this.action == 800) {
            return true;
        }
        return false;
    }

    public final boolean actionIsIntercept() {
        if (this.action == 900) {
            return true;
        }
        return false;
    }

    public final boolean actionIsUserAlertConfirm() {
        if (this.action != 500 && !actionIsDialogIntercept()) {
            return false;
        }
        return true;
    }

    public String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJsonObject$route_monitor_release());
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJsonObject().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String getLastPositionCertId() {
        Object next;
        Object value;
        String string;
        List<RuleConditionBean> list = this.validCondition;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((RuleConditionBean) next).getKey(), "lastCertId")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RuleConditionBean ruleConditionBean = (RuleConditionBean) next;
            if (ruleConditionBean != null && (value = ruleConditionBean.getValue()) != null && (string = value.toString()) != null) {
                return string;
            }
            return "";
        }
        return "";
    }

    public final JSONObject toJsonObject$route_monitor_release() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("certId", this.certId);
            jSONObject2.put("ruleId", this.ruleId);
            jSONObject2.put("priority", this.priority);
            jSONObject2.put("action", this.action);
            jSONObject2.put("strategyType", this.strategyType);
            JSONArray jSONArray = new JSONArray();
            List<RuleConditionBean> list = this.validCondition;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((RuleConditionBean) it.next()).toJsonObject$route_monitor_release());
                }
            }
            jSONObject2.put("validCondition", jSONArray);
            RuleExtraData ruleExtraData = this.extraData;
            if (ruleExtraData == null || (jSONObject = ruleExtraData.toJsonObject$route_monitor_release()) == null) {
                jSONObject = new JSONObject();
            }
            jSONObject2.put("extraData", jSONObject);
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.ControlRule", "toJsonObject$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return jSONObject2;
        }
    }

    private final InterfaceC1254620ie1 getRouteOutUserAlertCallback(final AbstractC1254170idI abstractC1254170idI) {
        return new InterfaceC1254620ie1() { // from class: X.0idK
            @Override // X.InterfaceC1254620ie1
            public final void LIZ(ControlRule controlRule) {
                abstractC1254170idI.LIZ(controlRule, true);
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportRouteOutUserAlertShowFailed() called with: reason = ");
                sb.append("activity is null");
                sb.append(", rule = ");
                sb.append(controlRule.toJsonObject$route_monitor_release());
                logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1254620ie1
            public final void LIZIZ(ControlRule controlRule) {
                abstractC1254170idI.LIZ(controlRule, true);
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportRouteOutUserAlertAgreed() called with: rule = ");
                sb.append(controlRule.toJsonObject$route_monitor_release());
                logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1254620ie1
            public final void LIZJ(ControlRule controlRule) {
                abstractC1254170idI.LIZ(controlRule, false);
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportRouteOutUserAlertDeny() called with: rule = ");
                sb.append(controlRule.toJsonObject$route_monitor_release());
                logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1254620ie1
            public final void LIZLLL(ControlRule controlRule) {
                abstractC1254170idI.LIZ(controlRule, false);
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportRouteOutUserAlertCanceled() called with: rule = ");
                sb.append(controlRule.toJsonObject$route_monitor_release());
                logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1254620ie1
            public final void LJ(ControlRule controlRule) {
                abstractC1254170idI.LIZLLL(controlRule);
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportRouteOutUserAlertShow() called with: rule = ");
                sb.append(controlRule.toJsonObject$route_monitor_release());
                logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
            }
        };
    }

    public final boolean match(C1254550idu c1254550idu) {
        List<RuleConditionBean> list = this.validCondition;
        if (list != null) {
            Iterator<RuleConditionBean> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().match(this, c1254550idu)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void execRule(Activity activity, AbstractC1254170idI abstractC1254170idI) {
        int i = this.action;
        if (i != 100) {
            if (i != 500) {
                if (i != 700) {
                    if (i != 800) {
                        if (i == 900) {
                            abstractC1254170idI.LIZ(this, false);
                            return;
                        }
                        return;
                    }
                    C1250900iY1.LIZ().LJIILIIL().LJI(activity, this, getRouteOutUserAlertCallback(abstractC1254170idI));
                    return;
                }
            } else {
                C1250900iY1.LIZ().LJIILIIL().LJIIIIZZ(activity, this, getRouteOutUserAlertCallback(abstractC1254170idI));
                return;
            }
        }
        abstractC1254170idI.LIZ(this, true);
    }
}
