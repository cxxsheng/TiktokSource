package com.ss.android.ugc.aweme.lancet;

import android.app.ActivityManager;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class ViewClickLancet {
    public static boolean isUserMonkey;
    public static boolean isUserMonkeyInitialized;

    public static boolean isUserMonkeyFunc(IUITrackerService iUITrackerService) {
        if (iUITrackerService.enableLocaltestCheck()) {
            return ActivityManager.isUserAMonkey();
        }
        if (!isUserMonkeyInitialized) {
            isUserMonkey = ActivityManager.isUserAMonkey();
            isUserMonkeyInitialized = true;
        }
        return isUserMonkey;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            new OnClickListenerDelegate((View) This.get(), onClickListener);
        }
        Origin.callVoid();
    }
}
