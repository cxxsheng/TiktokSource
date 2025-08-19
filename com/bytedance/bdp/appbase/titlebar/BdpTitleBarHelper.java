package com.bytedance.bdp.appbase.titlebar;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class BdpTitleBarHelper {
    public static final BdpTitleBarHelper INSTANCE = new BdpTitleBarHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BdpTitleBarHelper$ab2Enable$2) new Function0<Integer>() { // from class: com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper$ab2Enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_navigation_bar_ui_v3");
            int iOptInt = 4;
            if (settingJson != null) {
                iOptInt = settingJson.optInt("type", 4);
            }
            return Integer.valueOf(iOptInt);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BdpTitleBarHelper$hasDrag$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper$hasDrag$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_xscreen_drag_config");
            boolean zOptBoolean = true;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("enable", true);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });

    public final void configTitleBarWithHeight(final Context context, final View view, final View view2) {
        if (context != null && view != null && view2 != null) {
            Runnable runnable = new Runnable() { // from class: X.0J7V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (view2.getVisibility() != 0 || marginLayoutParams.topMargin != 0) {
                        view2.setVisibility(0);
                        BdpTitleBarHelper bdpTitleBarHelper = BdpTitleBarHelper.INSTANCE;
                        Context context2 = context;
                        bdpTitleBarHelper.getClass();
                        marginLayoutParams2.height = DevicesUtil.getStatusBarHeight(context2);
                        view2.requestLayout();
                        marginLayoutParams.topMargin = 0;
                        view.requestLayout();
                    }
                }
            };
            BdpPool.runOnMain(runnable);
            TimonTransmit.android_view_View_post(view, runnable);
        }
    }

    public static void LIZ(Context context, View view, View view2) {
        if (context != null && view != null && view2 != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (view2.getVisibility() != 8 || marginLayoutParams.topMargin != 0) {
                view2.setVisibility(8);
                marginLayoutParams.topMargin = 0;
                view.requestLayout();
            }
        }
    }
}
