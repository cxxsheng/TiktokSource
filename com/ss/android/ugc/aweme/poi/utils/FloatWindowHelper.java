package com.ss.android.ugc.aweme.poi.utils;

import X.C2329561G0p;
import android.app.Activity;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FloatWindowHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        LiveOuterService.LLLLLLIL().LLIILZL();
        return C2329561G0p.LIZ.hasPluginLoaded();
    }

    public static Integer LIZ() {
        if (LIZIZ()) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                return iLiveVideoFloatWindowService.getFloatWindowBottomMargin();
            }
            return null;
        }
        return 0;
    }

    public static boolean LIZJ() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        if (LIZIZ() && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            return iLiveVideoFloatWindowService.checkWindowConflict();
        }
        return false;
    }

    public static void LIZLLL() {
        Event event = new Event("event_live_life_valid_action", System.currentTimeMillis(), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", "miniwindow");
        event.setMapParams(linkedHashMap);
        EventCenter.enqueueEvent(event);
    }

    public static void LJI() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        if (LIZIZ() && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null && iLiveVideoFloatWindowService.isFloatWindowShowing()) {
            ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).stopShowFloat();
        }
    }

    public static void LJ(Activity activity, InnerContextEntity.InnerFloatExtra extra) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (LIZIZ()) {
            extra.setBusinessLine(FloatWindowBusinessLine.Life);
            ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).startShowFloat(activity, extra);
        }
    }

    public static void LJFF(Fragment fragment, FrameLayout rootView, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (LIZIZ()) {
            innerFloatExtra.setOnClickListener(new ALambdaS853S0100000_22(innerFloatExtra.getOnClickListener(), (Function0<Boolean>) 769));
            ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).showFloatWindow(fragment, rootView, innerFloatExtra);
        }
    }
}
