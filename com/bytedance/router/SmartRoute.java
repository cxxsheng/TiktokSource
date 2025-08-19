package com.bytedance.router;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.util.EventReporter;
import com.bytedance.router.util.Logger;
import com.bytedance.router.util.Util;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes44.dex */
public class SmartRoute {
    public Bundle mAnimationBundle;
    public OpenResultCallback mCallback;
    public Context mContext;
    public Uri mData;
    public OpenExceptionCallback mOpenExceptionCallback;
    public boolean mSafeMode;
    public OpenStatusCallback mStatusCallback;
    public String mUrl = "";
    public int enterAnim = -1;
    public int exitAnim = -1;
    public Intent mExtraParams = new Intent();
    public long mCreateTime = SystemClock.uptimeMillis();

    public SmartRoute withParam(String str, Bundle bundle) {
        this.mExtraParams.putExtra(str, bundle);
        return this;
    }

    public SmartRoute withParam(String str, byte b) {
        this.mExtraParams.putExtra(str, b);
        return this;
    }

    public SmartRoute withParam(String str, char c) {
        this.mExtraParams.putExtra(str, c);
        return this;
    }

    public SmartRoute withParam(String str, CharSequence[] charSequenceArr) {
        this.mExtraParams.putExtra(str, charSequenceArr);
        return this;
    }

    public SmartRoute withParam(String str, double d) {
        this.mExtraParams.putExtra(str, d);
        return this;
    }

    public SmartRoute withParam(String str, double[] dArr) {
        this.mExtraParams.putExtra(str, dArr);
        return this;
    }

    public SmartRoute withParam(String str, float[] fArr) {
        this.mExtraParams.putExtra(str, fArr);
        return this;
    }

    public SmartRoute withParam(String str, int i) {
        this.mExtraParams.putExtra(str, i);
        return this;
    }

    public SmartRoute withParam(String str, int[] iArr) {
        this.mExtraParams.putExtra(str, iArr);
        return this;
    }

    public SmartRoute withParam(String str, long j) {
        this.mExtraParams.putExtra(str, j);
        return this;
    }

    public SmartRoute withParam(String str, Parcelable parcelable) {
        this.mExtraParams.putExtra(str, parcelable);
        return this;
    }

    public SmartRoute withParam(String str, Parcelable[] parcelableArr) {
        this.mExtraParams.putExtra(str, parcelableArr);
        return this;
    }

    public SmartRoute withParam(String str, Serializable serializable) {
        this.mExtraParams.putExtra(str, serializable);
        return this;
    }

    public SmartRoute withParam(String str, short s) {
        this.mExtraParams.putExtra(str, s);
        return this;
    }

    public SmartRoute withParam(String str, String str2) {
        this.mExtraParams.putExtra(str, str2);
        return this;
    }

    public SmartRoute withParam(Bundle bundle) {
        this.mExtraParams.putExtras(bundle);
        return this;
    }

    public SmartRoute withParam(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.mExtraParams.putExtras(extras);
        }
        return this;
    }

    private RouteIntent buildRouteIntent() {
        RouteIntent.Builder builder = new RouteIntent.Builder();
        builder.withUrl(this.mUrl);
        builder.withParam(this.mExtraParams);
        builder.addFlags(this.mExtraParams.getFlags());
        builder.withAnimation(this.enterAnim, this.exitAnim);
        builder.withBundleAnimation(this.mAnimationBundle);
        builder.withCallback(this.mCallback);
        builder.withStatusCallback(this.mStatusCallback);
        builder.withData(this.mData);
        builder.withSafeMode(this.mSafeMode);
        builder.withCreateTime(this.mCreateTime);
        return builder.build();
    }

    public Intent buildIntent() {
        RouteManager.getInstance().setTempOpenExceptionCallback(this.mOpenExceptionCallback);
        RouteManager.getInstance().setTempStatusCallback(this.mStatusCallback);
        if (!TextUtils.isEmpty(this.mUrl) && Util.isLegalUrl(this.mUrl)) {
            return RouteManager.getInstance().buildIntent(this.mContext, buildRouteIntent());
        }
        Logger.e("SmartRoute#buildIntent error!!!");
        CallbackCenter.onFail(this.mCallback, this.mUrl, "SmartRoute#buildIntent error!");
        EventReporter.reportSmartRouterResult("buildIntent", false, this.mUrl, "SmartRoute#buildIntent error", "", this.mCreateTime);
        return null;
    }

    public void open() {
        RouteManager.getInstance().setTempOpenExceptionCallback(this.mOpenExceptionCallback);
        RouteManager.getInstance().setTempStatusCallback(this.mStatusCallback);
        if (this.mContext != null && !TextUtils.isEmpty(this.mUrl) && Util.isLegalUrl(this.mUrl)) {
            RouteManager.getInstance().open(this.mContext, buildRouteIntent());
        } else {
            Logger.e("SmartRoute#open error");
            CallbackCenter.onFail(this.mCallback, this.mUrl, "SmartRoute#open error");
            EventReporter.reportSmartRouterResult("open", false, this.mUrl, "SmartRoute#open error", "", this.mCreateTime);
        }
    }

    public SmartRoute withBundleAnimation(Bundle bundle) {
        this.mAnimationBundle = bundle;
        return this;
    }

    public SmartRoute withCallback(OpenResultCallback openResultCallback) {
        this.mCallback = openResultCallback;
        return this;
    }

    public SmartRoute withParam(Uri uri) {
        this.mData = uri;
        return this;
    }

    public SmartRoute withSafeMode(boolean z) {
        this.mSafeMode = z;
        return this;
    }

    public SmartRoute withStatusCallback(OpenStatusCallback openStatusCallback) {
        this.mStatusCallback = openStatusCallback;
        return this;
    }

    public SmartRoute withTempOpenExceptionCallback(OpenExceptionCallback openExceptionCallback) {
        this.mOpenExceptionCallback = openExceptionCallback;
        return this;
    }

    public SmartRoute withUrl(String str) {
        this.mUrl = str;
        return this;
    }

    public SmartRoute addFlags(int i) {
        this.mExtraParams.addFlags(i);
        return this;
    }

    public void open(int i) {
        open(i, null);
    }

    public SmartRoute(Context context) {
        this.mContext = context;
    }

    public SmartRoute withAnimation(int i, int i2) {
        this.enterAnim = i;
        this.exitAnim = i2;
        return this;
    }

    public SmartRoute withParam(String str, CharSequence charSequence) {
        this.mExtraParams.putExtra(str, charSequence);
        return this;
    }

    public SmartRoute withParamCharSequenceList(String str, ArrayList<CharSequence> arrayList) {
        this.mExtraParams.putCharSequenceArrayListExtra(str, arrayList);
        return this;
    }

    public SmartRoute withParamIntegerList(String str, ArrayList<Integer> arrayList) {
        this.mExtraParams.putIntegerArrayListExtra(str, arrayList);
        return this;
    }

    public SmartRoute withParamParcelableList(String str, ArrayList<? extends Parcelable> arrayList) {
        this.mExtraParams.putParcelableArrayListExtra(str, arrayList);
        return this;
    }

    public SmartRoute withParamStringList(String str, ArrayList<String> arrayList) {
        this.mExtraParams.putStringArrayListExtra(str, arrayList);
        return this;
    }

    public SmartRoute withParam(String str, boolean[] zArr) {
        this.mExtraParams.putExtra(str, zArr);
        return this;
    }

    public SmartRoute withParam(String str, byte[] bArr) {
        this.mExtraParams.putExtra(str, bArr);
        return this;
    }

    private void sliceParams2Intent(Intent intent, String str) {
        Map<String, String> mapSliceUrlParams = Util.sliceUrlParams(str);
        if (mapSliceUrlParams != null && mapSliceUrlParams.size() != 0) {
            for (Map.Entry<String, String> entry : mapSliceUrlParams.entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
    }

    public SmartRoute withParam(String str, long[] jArr) {
        this.mExtraParams.putExtra(str, jArr);
        return this;
    }

    public void open(int i, OnActivityResultCallback onActivityResultCallback) {
        if (i != Integer.MIN_VALUE) {
            RouteManager.getInstance().setTempOpenExceptionCallback(this.mOpenExceptionCallback);
            RouteManager.getInstance().setTempStatusCallback(this.mStatusCallback);
            if (this.mContext != null && !TextUtils.isEmpty(this.mUrl) && Util.isLegalUrl(this.mUrl) && (this.mContext instanceof Activity)) {
                RouteIntent routeIntentBuildRouteIntent = buildRouteIntent();
                routeIntentBuildRouteIntent.setRequestCode(i);
                routeIntentBuildRouteIntent.setOnActivityResultCallback(onActivityResultCallback);
                RouteManager.getInstance().open(this.mContext, routeIntentBuildRouteIntent);
                return;
            }
            CallbackCenter.onFail(this.mCallback, this.mUrl, "SmartRoute#open(int requestCode) error!");
            Logger.e("SmartRoute#open(int requestCode) error");
            EventReporter.reportSmartRouterResult("open", false, this.mUrl, "SmartRoute#open(int requestCode) error", "", this.mCreateTime);
            return;
        }
        throw new IllegalArgumentException("requestCode must not be Integer.MIN_VALUE:-2147483648 !!!");
    }

    public SmartRoute withParam(String str, char[] cArr) {
        this.mExtraParams.putExtra(str, cArr);
        return this;
    }

    public SmartRoute withParam(String str, String[] strArr) {
        this.mExtraParams.putExtra(str, strArr);
        return this;
    }

    public SmartRoute withParam(String str, short[] sArr) {
        this.mExtraParams.putExtra(str, sArr);
        return this;
    }

    public SmartRoute withParam(String str, boolean z) {
        this.mExtraParams.putExtra(str, z);
        return this;
    }

    public SmartRoute withParam(String str, float f) {
        this.mExtraParams.putExtra(str, f);
        return this;
    }
}
