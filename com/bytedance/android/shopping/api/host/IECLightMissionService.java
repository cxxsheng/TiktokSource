package com.bytedance.android.shopping.api.host;

import android.app.Activity;
import android.view.MotionEvent;

/* loaded from: classes53.dex */
public interface IECLightMissionService {
    void checkLongLinkTask();

    void clearLongLinkTask();

    void dispatchShopPageTouchEvent(MotionEvent motionEvent, Object obj);

    Object getLifeCycleObserver(Activity activity);

    void removeObserver(Activity activity, Object obj);

    void setPageType(Integer num, String str);
}
