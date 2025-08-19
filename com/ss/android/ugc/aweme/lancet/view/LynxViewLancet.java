package com.ss.android.ugc.aweme.lancet.view;

import X.C2265801Dfb;
import X.C2372271Hmw;
import android.app.Activity;
import com.bytedance.common.jato.view.InflateType;
import com.bytedance.common.jato.view.ViewInfo;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class LynxViewLancet {
    public static void onLynxViewCreateAfter() {
        ViewInfoManager.getInstance().markInflateEnd();
    }

    public static void onLynxViewCreateBefore(String str) {
        String name;
        Activity topActivity = ActivityStack.getTopActivity();
        ViewInfoManager<ViewInfo> viewInfoManager = ViewInfoManager.getInstance();
        String str2 = C2265801Dfb.LIZ;
        if (topActivity == null) {
            name = "";
        } else {
            name = topActivity.getClass().getName();
        }
        viewInfoManager.markInflateStart(str2, name, str, InflateType.create, -1, new C2372271Hmw() { // from class: X.0jXv
        });
    }

    public LynxBaseUI createUI(String str, boolean z) {
        onLynxViewCreateBefore(str);
        try {
            return (LynxBaseUI) Origin.call();
        } finally {
            onLynxViewCreateAfter();
        }
    }
}
