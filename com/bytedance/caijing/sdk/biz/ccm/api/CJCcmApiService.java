package com.bytedance.caijing.sdk.biz.ccm.api;

import android.app.Activity;
import android.content.Context;
import com.bytedance.caijing.sdk.biz.ccm.api.host.ICJSideBarListener;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public interface CJCcmApiService extends ICJService {
    CcmEntryInfo getEntryInfo(String str);

    ICJSideBarListener getSideBarListener();

    void initInMainProcess();

    void onReceiveByteSyncEvent(String str, long j, long j2, long j3, String str2);

    void openCcmWidgetInstallGuide(Context context, Function2<? super Integer, ? super String, Unit> function2);

    void preloadBeforeRouter();

    void startCcmHomeActivity(Activity activity, String str);
}
