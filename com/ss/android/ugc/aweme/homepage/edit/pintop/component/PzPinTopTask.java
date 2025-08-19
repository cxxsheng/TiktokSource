package com.ss.android.ugc.aweme.homepage.edit.pintop.component;

import X.C1009540cGj;
import X.C1BP6;
import X.C1BPH;
import X.C1D5G;
import X.C2208281BOd;
import X.C2208371BOm;
import X.C2208391BOo;
import X.C781740Uen;
import X.C810890Vki;
import X.C853790XUo;
import X.InterfaceC1676930tdA;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC2208541BPd;
import X.InterfaceC2208551BPe;
import X.InterfaceC983050ba0;
import android.app.Activity;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.EditPanelAdaptLargeFontExp;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import com.ss.android.ugc.aweme.homepage.multitabs.ui.maintabconfig.DragType;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PzPinTopTask implements InterfaceC983050ba0 {
    public final InterfaceC1790950wb4 LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;
    public final C2208371BOm LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Map<String, Object> LJI;

    @Override // X.InterfaceC983050ba0
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC983050ba0
    public final String LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC983050ba0
    public final String getComponentId() {
        String strId = this.LIZ.id();
        if (strId == null) {
            return "";
        }
        return strId;
    }

    @Override // X.InterfaceC983050ba0
    public final void LIZIZ() {
        InterfaceC1791130wbM engine;
        InterfaceC1791130wbM engine2;
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IHomePizzaAbility homePizzaAbility = ezHomePage.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine2 = homePizzaAbility.getEngine()) != null) {
            engine2.M7(this.LIZ);
        }
        IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
        if (homePizzaAbility2 != null && (engine = homePizzaAbility2.getEngine()) != null) {
            engine.z9(this.LIZ);
        }
        C1BP6.LIZIZ.LJ();
    }

    public final Pair<Integer, PinTopFailedReason> LJII() {
        Iterator it = this.LIZLLL.LIZJ().iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                C2208391BOo c2208391BOo = (C2208391BOo) it.next();
                if (c2208391BOo.LIZJ == DragType.FIXED && c2208391BOo.LIZLLL) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        int i3 = i2 - 1;
        if (EzHomePage.getTopTabAbility() == null) {
            return TuplesKt.to(-1, PinTopFailedReason.UNKNOWN);
        }
        List listLIZJ = this.LIZLLL.LIZJ();
        Iterator it2 = listLIZJ.iterator();
        int i4 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(((C2208391BOo) it2.next()).LIZ, this.LJ)) {
                if (i4 >= 0) {
                    int size = listLIZJ.size();
                    for (int i5 = i4 + 1; i5 < size; i5++) {
                        if (!((C2208391BOo) listLIZJ.get(i5)).LIZLLL) {
                            i++;
                        }
                    }
                    if (i4 + i >= i3) {
                        return TuplesKt.to(-1, PinTopFailedReason.ALREADY_IN_RIGHT_POSITION);
                    }
                    return TuplesKt.to(Integer.valueOf(i3), PinTopFailedReason.SUCCESS);
                }
            } else {
                i4++;
            }
        }
        return TuplesKt.to(-1, PinTopFailedReason.TAB_NOT_EXIST);
    }

    @Override // X.InterfaceC983050ba0
    public final Object getExtra(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((LinkedHashMap) this.LJI).get(key);
    }

    public final Object LJIIIIZZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<Object, Object> mapLJIIJ = this.LIZ.LJIIJ();
        if (mapLJIIJ != null) {
            return mapLJIIJ.get(key);
        }
        return null;
    }

    @Override // X.InterfaceC983050ba0
    public final void LJI(C1009540cGj params) {
        Set<Map.Entry<String, Object>> setEntrySet;
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(params, "params");
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.ka(this.LIZ);
        }
        C1BP6.LIZIZ.LIZ();
        String enterFrom = params.LIZIZ;
        String str = params.LIZJ;
        String componentId = this.LIZ.id();
        String type = this.LIZ.type();
        String str2 = params.LJ;
        if (str2 == null) {
            str2 = "";
        }
        int i = this.LJFF;
        Map<String, Object> map = params.LIZLLL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("biz_id", str);
        eventMapBuilder.appendParam("component_id", componentId);
        eventMapBuilder.appendParam("component_type", type);
        eventMapBuilder.appendParam("modified_by", str2);
        eventMapBuilder.appendParam("tab_order", i);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_tab_component_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.PinTopTabMob", "com.ss.android.ugc.aweme.homepage.edit.mob.PinTopTabMob", "mobEditTabComponentShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "0");
    }

    public final void LJIIIZ(InterfaceC2208551BPe callback) {
        boolean z;
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            callback.LIZ(PinTopFailedReason.UNKNOWN, null);
            return;
        }
        if (!C1BP6.LIZIZ.LJI()) {
            callback.LIZ(PinTopFailedReason.NO_EDIT_ABILITY, null);
            return;
        }
        if (C1BPH.LIZJ.LIZLLL()) {
            callback.LIZ(PinTopFailedReason.PROCESSING_RENDER, null);
            return;
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC1676930tdA mFBarContainerAbility = ezHomePage.getMFBarContainerAbility(null);
        if (mFBarContainerAbility != null && mFBarContainerAbility.LY0() && !C853790XUo.LIZ()) {
            if (!AccountProxyService.userService().isLogin()) {
                callback.LIZ(PinTopFailedReason.USER_NOT_LOGIN, null);
                return;
            }
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ.isElderModeEnable()) {
                callback.LIZ(PinTopFailedReason.IN_ELDER_MODE, null);
                return;
            }
            if (iLargeFontModeServiceLIZ.isLargeFontMode() && !EditPanelAdaptLargeFontExp.LIZ()) {
                callback.LIZ(PinTopFailedReason.IN_LARGE_FONT_MODE, null);
                return;
            }
            C2208371BOm c2208371BOm = this.LIZLLL;
            if (c2208371BOm == null || !c2208371BOm.LJ()) {
                callback.LIZ(PinTopFailedReason.UNKNOWN, null);
            }
            PinTopFailedReason second = LJII().getSecond();
            if (second != PinTopFailedReason.SUCCESS) {
                callback.LIZ(second, null);
                return;
            }
            IHomePizzaAbility homePizzaAbility = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
                engine.LIZLLL(this.LIZ, new ALambdaS930S0100000_46(callback, 478));
                return;
            } else {
                callback.LIZ(PinTopFailedReason.UNKNOWN, null);
                return;
            }
        }
        callback.LIZ(PinTopFailedReason.TITLE_CONTAINER_NOT_SHOW, null);
    }

    @Override // X.InterfaceC983050ba0
    public final PinTopFailedReason LJ(C1009540cGj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.LIZIZ;
        String str2 = params.LIZJ;
        String strId = this.LIZ.id();
        String strType = this.LIZ.type();
        String str3 = params.LJ;
        if (str3 == null) {
            str3 = "";
        }
        C810890Vki.LIZ(str, str2, this.LJFF, strId, strType, "confirm", str3, params.LIZLLL);
        if (!C1BP6.LIZIZ.LJI()) {
            return PinTopFailedReason.NO_EDIT_ABILITY;
        }
        if (C1BPH.LIZJ.LIZLLL()) {
            return PinTopFailedReason.PROCESSING_RENDER;
        }
        if (!AccountProxyService.userService().isLogin()) {
            return PinTopFailedReason.USER_NOT_LOGIN;
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ.isElderModeEnable()) {
            return PinTopFailedReason.IN_ELDER_MODE;
        }
        if (iLargeFontModeServiceLIZ.isLargeFontMode() && !EditPanelAdaptLargeFontExp.LIZ()) {
            return PinTopFailedReason.IN_LARGE_FONT_MODE;
        }
        C2208371BOm c2208371BOm = this.LIZLLL;
        c2208371BOm.getClass();
        c2208371BOm.LIZJ = C2208281BOd.LIZ();
        c2208371BOm.LIZIZ = C2208281BOd.LIZ();
        C2208371BOm c2208371BOm2 = this.LIZLLL;
        int i = 0;
        if (c2208371BOm2 != null && c2208371BOm2.LJ()) {
            Pair<Integer, PinTopFailedReason> pairLJII = LJII();
            int iIntValue = pairLJII.getFirst().intValue();
            PinTopFailedReason second = pairLJII.getSecond();
            if (second != PinTopFailedReason.SUCCESS) {
                return second;
            }
            C2208371BOm c2208371BOm3 = this.LIZLLL;
            if (c2208371BOm3 == null) {
                return PinTopFailedReason.UNKNOWN;
            }
            Iterator it = c2208371BOm3.LIZJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((C2208391BOo) it.next()).LIZ, this.LJ)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                String strId2 = this.LIZ.id();
                if (strId2 == null) {
                    strId2 = "pin_top";
                }
                mPFHomeTabBubbleAbility.df0(strId2);
            }
            C2208371BOm c2208371BOm4 = this.LIZLLL;
            c2208371BOm4.getClass();
            List listLIZJ = c2208371BOm4.LIZJ();
            if (i != -1 && iIntValue != -1 && i < listLIZJ.size() && iIntValue < listLIZJ.size()) {
                listLIZJ.add(iIntValue, listLIZJ.remove(i));
            }
            Map linkedHashMap = params.LIZLLL;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put("component_id", this.LIZ.id());
            C2208371BOm c2208371BOm5 = this.LIZLLL;
            MultiTabChangeEvent.Reason reason = MultiTabChangeEvent.Reason.MAIN_TAB_PIN_TOP;
            String strType2 = this.LIZ.type();
            if (strType2 == null) {
                strType2 = "other";
            }
            if (c2208371BOm5.LIZIZ(reason, new C781740Uen(strType2, linkedHashMap)).getFirst().booleanValue()) {
                return PinTopFailedReason.SUCCESS;
            }
            return PinTopFailedReason.CHANGE_TAB_FAILED;
        }
        return PinTopFailedReason.UNKNOWN;
    }

    @Override // X.InterfaceC983050ba0
    public final void LIZLLL(final InterfaceC2208541BPd interfaceC2208541BPd, final C1009540cGj params) {
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(params, "params");
        final String strId = this.LIZ.id();
        InterfaceC2208541BPd interfaceC2208541BPd2 = new InterfaceC2208541BPd() { // from class: X.1BPa
            @Override // X.InterfaceC2208541BPd
            public final void onSuccess() {
                InterfaceC2208541BPd interfaceC2208541BPd3 = interfaceC2208541BPd;
                if (interfaceC2208541BPd3 != null) {
                    interfaceC2208541BPd3.onSuccess();
                }
                C557501ze.LIZ(0, 0, strId, "");
            }

            @Override // X.InterfaceC2208541BPd
            public final void LJ(PinTopFailedReason reason, String str) {
                String strRelease;
                Intrinsics.checkNotNullParameter(reason, "reason");
                InterfaceC2208541BPd interfaceC2208541BPd3 = interfaceC2208541BPd;
                if (interfaceC2208541BPd3 != null) {
                    interfaceC2208541BPd3.LJ(reason, str);
                }
                if (str == null) {
                    String strName = reason.name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    strRelease = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(strRelease, "toLowerCase(...)");
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    String strName2 = reason.name();
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    String lowerCase = strName2.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    sb.append(lowerCase);
                    sb.append(": ");
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                }
                C557501ze.LIZ(1, reason.getErrorCode(), strId, strRelease);
            }
        };
        PinTopFailedReason pinTopFailedReasonLJ = LJ(params);
        if (pinTopFailedReasonLJ == PinTopFailedReason.SUCCESS) {
            interfaceC2208541BPd2.onSuccess();
            LIZIZ();
            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.1BPb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    final PzPinTopTask pzPinTopTask = this;
                    final C1009540cGj c1009540cGj = params;
                    pzPinTopTask.getClass();
                    if (C1BP6.LIZIZ.LJFF()) {
                        str = "调整成功，长按可再次排序";
                    } else {
                        str = "调整成功";
                    }
                    C1022180cb7 c1022180cb7 = new C1022180cb7(pzPinTopTask.LJ, str, 5);
                    c1022180cb7.LIZIZ = "pintop_success_bubble";
                    InterfaceC1005100c9Z interfaceC1005100c9Z = new InterfaceC1005100c9Z() { // from class: X.1BPc
                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failMessage) {
                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            String enterFromByType;
                            String str2 = "";
                            if (!Intrinsics.areEqual(c1009540cGj.LIZIZ, "")) {
                                str2 = c1009540cGj.LIZIZ;
                            } else {
                                int i = c1009540cGj.LIZ;
                                if (i != -1) {
                                    C2208691BPs.LIZ.getClass();
                                    String strLIZJ = C2208691BPs.LIZJ(i);
                                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                    if (topTabAbility != null && (enterFromByType = topTabAbility.getEnterFromByType(strLIZJ)) != null) {
                                        str2 = enterFromByType;
                                    }
                                }
                            }
                            PzPinTopTask pzPinTopTask2 = pzPinTopTask;
                            C1013750cNW.LIZ(str2, pzPinTopTask2.LJ, pzPinTopTask2.LIZ.id(), c1009540cGj.LIZLLL);
                        }
                    };
                    C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility != null) {
                        mPFHomeTabBubbleAbility.Cb0(c1022180cb7, interfaceC1005100c9Z);
                    }
                }
            });
            return;
        }
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(mainActivity, "调整失败!", 1));
        }
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.z9(this.LIZ);
        }
        C1BP6.LIZIZ.LJ();
        interfaceC2208541BPd2.LJ(pinTopFailedReasonLJ, null);
    }

    @Override // X.InterfaceC983050ba0
    public final void LJFF(C1009540cGj params, PinTopDismissReason dismissReason) {
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.z9(this.LIZ);
        }
        String str = params.LIZIZ;
        String str2 = params.LIZJ;
        String strId = this.LIZ.id();
        String strType = this.LIZ.type();
        String mobType = dismissReason.getMobType();
        String str3 = params.LJ;
        if (str3 == null) {
            str3 = "";
        }
        C810890Vki.LIZ(str, str2, this.LJFF, strId, strType, mobType, str3, params.LIZLLL);
        C1BP6.LIZIZ.LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PzPinTopTask(X.InterfaceC1790950wb4 r5, java.lang.String r6, java.lang.String r7, java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
        /*
            r4 = this;
            java.lang.String r0 = "component"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "targetTabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "loc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4.<init>()
            r4.LIZ = r5
            r4.LIZIZ = r6
            r4.LIZJ = r8
            java.lang.String r3 = r5.type()
            if (r3 != 0) goto L20
            java.lang.String r3 = "other"
        L20:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r1 = "component_id"
            java.lang.String r0 = r5.id()
            r2.put(r1, r0)
            X.0Uen r1 = new X.0Uen
            r1.<init>(r3, r2)
            X.1BOm r0 = new X.1BOm
            r0.<init>(r1)
            r4.LIZLLL = r0
            X.1BTA r0 = X.C1BTA.LIZIZ
            java.lang.String r0 = r0.LJIJJLI(r6)
            java.lang.String r1 = "homepage_hot_container"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L49
            r1 = r6
        L49:
            r4.LJ = r1
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L66
            int r1 = r0.getTabCount()
            int r0 = r0.getTabPosition(r6)
            if (r0 < 0) goto L66
            int r1 = r1 - r0
        L5c:
            r4.LJFF = r1
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.LJI = r0
            return
        L66:
            r1 = -1
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask.<init>(X.0wb4, java.lang.String, java.lang.String, java.util.Map):void");
    }
}
