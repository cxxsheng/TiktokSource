package com.bytedance.caijing.sdk.biz.outerpay.api.host;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import com.android.ttcjpaysdk.network.ITTCJPayCallback;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface CJOuterPayHostService extends ICJService {

    public interface HostBootTypeChangeListener {
        void onChange(int i);
    }

    public interface HostTeenTimeLockListener {
        void onTimeLockStart(int i);

        void onTimeLockStop(int i);
    }

    void addHostBootTypeChangeListener(HostBootTypeChangeListener hostBootTypeChangeListener);

    void addHostTeenTimeLockListener(HostTeenTimeLockListener hostTeenTimeLockListener);

    void addSplashADListener();

    void clearPreloadCacheData(String str);

    JSONObject getCacheExtra();

    Activity[] getHostActivityStack();

    Drawable getHostLoadingDrawable();

    Activity getHostPreviousActivity();

    Activity[] getHostStartedActivities();

    boolean getOuterPayCacheData(String str, ITTCJPayCallback iTTCJPayCallback);

    void hostShowPrivacyPolicyDialog(Activity activity, DialogInterface.OnDismissListener onDismissListener);

    boolean isAppBackGround();

    boolean isExemptionPayTimeLock();

    boolean isOuterBdPayNormal();

    boolean isPrefetching();

    boolean isUserAgreePrivacyPolicy();

    void removeHostBootTypeChangeListener(HostBootTypeChangeListener hostBootTypeChangeListener);

    void removeHostTeenTimeLockListener(HostTeenTimeLockListener hostTeenTimeLockListener);

    void removeSplashADListener();

    void setBlockTimeLockPageShow(boolean z);
}
