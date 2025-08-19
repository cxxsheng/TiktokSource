package com.ss.android.ugc.aweme.im.business.chat.feature.menu;

import X.C1717860uhB;
import X.C1718730uia;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface InputMenuApi extends ExposeApi {
    public static final C1717860uhB Companion = C1717860uhB.LIZ;

    LiveData<C1718730uia> exposeState();

    LiveData<ServiceComponentConf> menuDataExpose();

    void show();
}
