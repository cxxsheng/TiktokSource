package com.bytedance.minigame.merge.appbase.auth.ui;

import android.app.Activity;
import android.view.View;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.minigame.merge.appbase.auth.util.AuthDialogUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class BaseView {
    public final Activity activity;
    public AuthViewEventListener mEventListener;
    public AppAuthResultListener mResultListener;
    public boolean mSingleAuth;
    public final AuthViewProperty property;

    /* loaded from: classes9.dex */
    public interface AuthViewEventListener {

        public static final class DefaultImpls {
        }

        void onAuthEvent(AuthEvent authEvent, JSONObject jSONObject);
    }

    public abstract View render();

    public void updateMultiItemWidth(int i) {
    }

    public final AuthViewEventListener getMEventListener() {
        return this.mEventListener;
    }

    public final AppAuthResultListener getMResultListener() {
        return this.mResultListener;
    }

    public final boolean getMSingleAuth() {
        return this.mSingleAuth;
    }

    public final void adjustMultiPermissionDialogStyle() {
        int maxWidth;
        float fDip2Px;
        if (this.property.permissionInfo.size() > 1) {
            AuthDialogUtil.DialogStyle adjustMultiPermissionDialogStyle = AuthDialogUtil.getAdjustMultiPermissionDialogStyle(this.activity);
            if (adjustMultiPermissionDialogStyle.getMaxWidth() <= 0) {
                maxWidth = DevicesUtil.getScreenWidth(this.activity);
                fDip2Px = UIUtils.dip2Px(this.activity, 32.0f);
            } else {
                maxWidth = adjustMultiPermissionDialogStyle.getMaxWidth();
                fDip2Px = UIUtils.dip2Px(this.activity, 32.0f);
            }
            updateMultiItemWidth(maxWidth - ((int) fDip2Px));
            return;
        }
        this.mSingleAuth = true;
    }

    public final void setMEventListener(AuthViewEventListener authViewEventListener) {
        this.mEventListener = authViewEventListener;
    }

    public final void setMResultListener(AppAuthResultListener appAuthResultListener) {
        this.mResultListener = appAuthResultListener;
    }

    public final void setMSingleAuth(boolean z) {
        this.mSingleAuth = z;
    }

    public final void setEventListener(AuthViewEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mEventListener = listener;
    }

    public final void setResultListener(AppAuthResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mResultListener = listener;
    }

    public final void onShow(JSONObject jSONObject) {
        AuthViewEventListener authViewEventListener = this.mEventListener;
        if (authViewEventListener != null) {
            authViewEventListener.onAuthEvent(AuthEvent.EVENT_ON_POPUP_SHOW, jSONObject);
        }
    }

    public BaseView(Activity activity, AuthViewProperty property) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.activity = activity;
        this.property = property;
    }
}
