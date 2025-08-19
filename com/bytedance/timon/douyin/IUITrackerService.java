package com.bytedance.timon.douyin;

import X.InterfaceC1248840iUh;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;

/* loaded from: classes21.dex */
public interface IUITrackerService {
    void beginViewClick(View view, String str);

    void collectJSBInfo(String str, String str2, String str3, String str4);

    void collectMiniAppJSBInfo(String str, String str2, String str3, String str4, String str5);

    boolean enableClickHook();

    boolean enableJsbHook();

    boolean enableLocaltestCheck();

    void endViewClick();

    JSBInfoData getJSBInfo();

    void removeJSBInfo();

    void reportUIActionEvent(Activity activity, String str);

    void reportUIActionEvent(Dialog dialog, String str);

    void reportUIActionEvent(Fragment fragment, String str);

    void setPageUrlGetter(InterfaceC1248840iUh interfaceC1248840iUh);
}
