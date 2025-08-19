package com.ss.android.ugc.aweme.closefriends.doublecamera.controller;

import X.C1400930mS0;
import X.C1400970mS4;
import X.C963800b4x;
import X.InterfaceC1400940mS1;
import X.ViewOnTouchListenerC1401020mS9;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS44S2100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class DoubleCameraController {
    public static final long LIZ = ViewConfiguration.getLongPressTimeout();
    public static final Map<String, C963800b4x> LIZIZ = new LinkedHashMap();
    public static Integer[] LIZJ = {0, 0, 0, 0};
    public static float LIZLLL;

    static {
        AFLambdaS327S0000000_29.get$arr$(185);
    }

    public static void LIZIZ() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) LIZIZ).entrySet()) {
            if (StringsKt__StringsJVMKt.endsWith$default((String) entry.getKey(), "_moment_feed", false, 2, null)) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LIZIZ.remove(it.next());
        }
    }

    public static C963800b4x LIZJ(String str, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str == null) {
            new C963800b4x(0);
        }
        Map<String, C963800b4x> map = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(scene);
        C963800b4x c963800b4x = (C963800b4x) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (c963800b4x == null) {
            return new C963800b4x(0);
        }
        return c963800b4x;
    }

    public static void LIZ(C1400930mS0 composeViewBindModel, final InterfaceC1400940mS1 interfaceC1400940mS1) {
        Intrinsics.checkNotNullParameter(composeViewBindModel, "composeViewBindModel");
        if (interfaceC1400940mS1 == null) {
            return;
        }
        final String str = composeViewBindModel.LIZ;
        final String str2 = composeViewBindModel.LIZJ;
        int i = composeViewBindModel.LIZLLL;
        boolean z = composeViewBindModel.LJ;
        View.OnTouchListener onTouchListener = composeViewBindModel.LJII;
        String str3 = composeViewBindModel.LJFF;
        C963800b4x c963800b4xLIZJ = LIZJ(str, str2);
        if (str != null) {
            LIZLLL(str, str2, c963800b4xLIZJ);
        }
        final Function0<Unit> function0 = composeViewBindModel.LJIIJ;
        final Function0<Boolean> function02 = composeViewBindModel.LJIIJJI;
        final View backgroundView = interfaceC1400940mS1.getBackgroundView();
        if (backgroundView != null) {
            TimonTransmit.android_view_View_post(backgroundView, new Runnable() { // from class: X.0mS2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
                    DoubleCameraController.LIZJ = new Integer[]{0, 0, Integer.valueOf(backgroundView.getWidth()), Integer.valueOf(backgroundView.getHeight())};
                }
            });
            if (onTouchListener != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(backgroundView, onTouchListener);
            }
        }
        final View dragView = interfaceC1400940mS1.getDragView();
        if (dragView != null) {
            float screenWidth = ScreenUtil.INSTANCE.getScreenWidth();
            float fDip2Px = (screenWidth - (UIUtils.dip2Px(UGFileUtilsKt.getContext(), 0.0f) * 2)) * MomentUtilsInnerKt.LJI();
            dragView.getLayoutParams().width = (int) fDip2Px;
            dragView.getLayoutParams().height = (int) (fDip2Px / 0.75f);
            C963800b4x c963800b4xLIZJ2 = LIZJ(str, str2);
            InterfaceC1400940mS1.LLZL.getClass();
            float fDip2Px2 = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 18.0f);
            Integer num = c963800b4xLIZJ2.LIZ;
            if (num != null && num.intValue() == 1) {
                fDip2Px2 = (screenWidth - fDip2Px) - fDip2Px2;
            }
            dragView.setX(fDip2Px2);
            dragView.setY(((int) UIUtils.dip2Px(r10.getApplicationContext(), 18.0f)) + C1400970mS4.LIZIZ);
            TimonTransmit.android_view_View_post(dragView, new Runnable() { // from class: X.0mS3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
                    dragView.getHeight();
                    DoubleCameraController.LIZLLL = dragView.getWidth();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dragView, new View.OnClickListener() { // from class: X.0mRz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1400920mRz.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(X.ViewOnClickListenerC1400920mRz r13, android.view.View r14) {
                    /*
                        Method dump skipped, instructions count: 296
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1400920mRz.LIZ(X.0mRz, android.view.View):void");
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dragView, new ViewOnTouchListenerC1401020mS9(AFLambdaS327S0000000_29.get$arr$(183), AFLambdaS327S0000000_29.get$arr$(184), new ALambdaS44S2100000_29(str, str2, interfaceC1400940mS1, 0), new ALambdaS913S0100000_29(interfaceC1400940mS1, 124), function02));
        }
        interfaceC1400940mS1.LIZJ(i, str2, z, str3, composeViewBindModel.LJIIIIZZ, composeViewBindModel.LJIIIZ);
    }

    public static void LIZLLL(String str, String scene, C963800b4x recoverMsg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(recoverMsg, "recoverMsg");
        if (str == null) {
            return;
        }
        Map<String, C963800b4x> map = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(scene);
        map.put(StringBuilderCache.release(sb), recoverMsg);
    }
}
