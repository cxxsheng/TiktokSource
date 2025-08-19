package com.bytedance.ug.sdk.luckydog.service;

import android.os.Bundle;

/* loaded from: classes19.dex */
public interface ILuckyDogContainerLifeCycleListener {
    void onPageCreated(String str, Bundle bundle);

    void onPageDestroy(String str, Bundle bundle);

    void onPageHide(String str, Bundle bundle);

    void onPageShow(String str, Bundle bundle);
}
