package com.bytedance.android.xr.business.effect.panel.view;

import X.C1823090xQu;
import X.InterfaceC1826330xW8;
import X.ViewOnTouchListenerC1302204wT;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.interaction.model.XRStickerActionFrom;
import com.bytedance.android.xr.interaction.model.XRStickerActionType;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XRStickerClearView implements InterfaceC1826330xW8 {
    public final View LIZ;
    public Function0<Boolean> LIZIZ;
    public C1823090xQu LIZJ;
    public long LIZLLL;

    @Override // X.InterfaceC1826330xW8
    public final void LIZ() {
    }

    static {
        new Object() { // from class: X.0xFH
        };
    }

    @Override // X.InterfaceC1826330xW8
    public final void LIZIZ() {
        this.LIZ.setContentDescription("清除效果");
    }

    @Override // X.InterfaceC1826330xW8
    public final void setOnClickListener(final View.OnClickListener observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new View.OnClickListener() { // from class: X.0xJq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1818710xJq.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1818710xJq viewOnClickListenerC1818710xJq, View view) {
                String str;
                Map<Long, String> map;
                String str2;
                String resourceId;
                Effect effect;
                Map<Long, String> map2;
                String resourceId2;
                C1823080xQt c1823080xQtLIZJ;
                Effect effect2;
                viewOnClickListenerC1818710xJq.getClass();
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onClearClick remote: ");
                sb.append(viewOnClickListenerC1818710xJq.a.LIZIZ.invoke().booleanValue());
                sb.append(", clearLastSelfUseEffect: ");
                String simpleName = null;
                if (viewOnClickListenerC1818710xJq.a.LIZJ != null) {
                    str = C1823090xQu.LJI;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(",clearLastOtherUseEffect: ");
                if (viewOnClickListenerC1818710xJq.a.LIZJ != null) {
                    map = C1823090xQu.LIZLLL;
                } else {
                    map = null;
                }
                sb.append(map);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] XRStickerClearView", StringBuilderCache.release(sb), 1);
                if (viewOnClickListenerC1818710xJq.a.LIZIZ.invoke().booleanValue()) {
                    if (viewOnClickListenerC1818710xJq.a.LIZJ != null && (map2 = C1823090xQu.LIZLLL) != null) {
                        String str3 = (String) ((LinkedHashMap) map2).get(Long.valueOf(viewOnClickListenerC1818710xJq.a.LIZLLL));
                        if (str3 != null) {
                            if (viewOnClickListenerC1818710xJq.a.LIZJ != null && (c1823080xQtLIZJ = C1823090xQu.LIZJ(str3)) != null && (effect2 = c1823080xQtLIZJ.LIZJ) != null) {
                                resourceId2 = effect2.getResourceId();
                            } else {
                                resourceId2 = null;
                            }
                            C1822970xQi c1822970xQi = new C1822970xQi(1, XRStickerBusinessMethod.OTHER.getValue(), XRStickerActionFrom.SELF.getValue(), 0L, XRStickerActionType.CANCEL.getValue(), null, null, resourceId2, str3, null, null, 13141);
                            OperationManager operationManager = OperationManager.LIZ;
                            OperationManager.LIZLLL(c1822970xQi);
                        }
                    }
                } else {
                    if (viewOnClickListenerC1818710xJq.a.LIZJ != null && (str2 = C1823090xQu.LJI) != null) {
                        C1823080xQt c1823080xQtLIZJ2 = C1823090xQu.LIZJ(str2);
                        if (c1823080xQtLIZJ2 != null && (effect = c1823080xQtLIZJ2.LIZJ) != null) {
                            resourceId = effect.getResourceId();
                        } else {
                            resourceId = null;
                        }
                        simpleName = null;
                        C1822970xQi c1822970xQi2 = new C1822970xQi(1, XRStickerBusinessMethod.SELF.getValue(), XRStickerActionFrom.SELF.getValue(), 0L, XRStickerActionType.CANCEL.getValue(), null, null, resourceId, str2, null, null, 13141);
                        OperationManager operationManager2 = OperationManager.LIZ;
                        OperationManager.LIZLLL(c1822970xQi2);
                    }
                    observer.onClick(view);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC1818710xJq.toString());
                        sb2.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ef.pa.v.XRStickerClearView$setOnClickListener$1", "com_bytedance_android_xr_business_effect_panel_view_XRStickerClearView$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public XRStickerClearView(View clearView) {
        Intrinsics.checkNotNullParameter(clearView, "clearView");
        this.LIZ = clearView;
        this.LIZIZ = (XRStickerClearView$remoteMode$1) new Function0<Boolean>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerClearView$remoteMode$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.FALSE;
            }
        };
        this.LIZLLL = -1L;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(clearView, new ViewOnTouchListenerC1302204wT(200L));
    }
}
