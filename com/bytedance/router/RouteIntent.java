package com.bytedance.router;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.util.Logger;
import com.bytedance.router.util.Util;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes44.dex */
public class RouteIntent {
    public long createTime;
    public int curInterceptorExecMode;
    public int enterAnim;
    public int exitAnim;
    public Bundle mAnimationBundle;
    public OpenResultCallback mCallback;
    public Uri mData;
    public Intent mExtraIntent;
    public String mHost;
    public OnActivityResultCallback mOnActivityResultCallback;
    public String mOriginUrl;
    public String mPath;
    public int mRequestCode;
    public String mScheme;
    public OpenStatusCallback mStatusCallback;
    public Uri mUri;
    public String mUrl;
    public boolean safeMode;

    public Bundle getAnimationBundle() {
        return this.mAnimationBundle;
    }

    public OpenResultCallback getCallback() {
        return this.mCallback;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Uri getData() {
        return this.mData;
    }

    public int getEnterAnim() {
        return this.enterAnim;
    }

    public int getExitAnim() {
        return this.exitAnim;
    }

    public Intent getExtra() {
        return this.mExtraIntent;
    }

    public String getHost() {
        return this.mHost;
    }

    public OnActivityResultCallback getOnActivityResultCallback() {
        return this.mOnActivityResultCallback;
    }

    public String getOriginUrl() {
        return this.mOriginUrl;
    }

    public String getPath() {
        return this.mPath;
    }

    public int getRequestCode() {
        return this.mRequestCode;
    }

    public String getScheme() {
        return this.mScheme;
    }

    public OpenStatusCallback getStatusCallback() {
        return this.mStatusCallback;
    }

    public Uri getUri() {
        return this.mUri;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public boolean isSafeMode() {
        return this.safeMode;
    }

    public static class Builder {
        public long createTime;
        public int enterAnim;
        public int exitAnim;
        public Bundle mAnimationBundle;
        public OpenResultCallback mCallback;
        public Uri mData;
        public Intent mExtraParams;
        public OpenStatusCallback mStatusCallback;
        public String mUrl;
        public boolean safeMode;

        public Builder withParam(String str, boolean z) {
            this.mExtraParams.putExtra(str, z);
            return this;
        }

        public Builder withParam(String str, boolean[] zArr) {
            this.mExtraParams.putExtra(str, zArr);
            return this;
        }

        public Builder withParam(String str, Bundle bundle) {
            this.mExtraParams.putExtra(str, bundle);
            return this;
        }

        public Builder withParam(String str, byte[] bArr) {
            this.mExtraParams.putExtra(str, bArr);
            return this;
        }

        public Builder withParam(String str, char c) {
            this.mExtraParams.putExtra(str, c);
            return this;
        }

        public Builder withParam(String str, char[] cArr) {
            this.mExtraParams.putExtra(str, cArr);
            return this;
        }

        public Builder withParam(String str, CharSequence charSequence) {
            this.mExtraParams.putExtra(str, charSequence);
            return this;
        }

        public Builder withParam(String str, CharSequence[] charSequenceArr) {
            this.mExtraParams.putExtra(str, charSequenceArr);
            return this;
        }

        public Builder withParam(String str, double d) {
            this.mExtraParams.putExtra(str, d);
            return this;
        }

        public Builder withParam(String str, double[] dArr) {
            this.mExtraParams.putExtra(str, dArr);
            return this;
        }

        public Builder withParam(String str, float[] fArr) {
            this.mExtraParams.putExtra(str, fArr);
            return this;
        }

        public Builder withParam(String str, long j) {
            this.mExtraParams.putExtra(str, j);
            return this;
        }

        public Builder withParam(String str, Serializable serializable) {
            this.mExtraParams.putExtra(str, serializable);
            return this;
        }

        public Builder withParam(String str, short s) {
            this.mExtraParams.putExtra(str, s);
            return this;
        }

        public Builder withParam(String str, String str2) {
            this.mExtraParams.putExtra(str, str2);
            return this;
        }

        public Builder withParam(Bundle bundle) {
            this.mExtraParams.putExtras(bundle);
            return this;
        }

        public Builder withParam(Intent intent) {
            this.mExtraParams.putExtras(intent);
            return this;
        }

        public Builder() {
            this.mUrl = "";
            this.mExtraParams = new Intent();
            this.enterAnim = -1;
            this.exitAnim = -1;
            this.mCallback = null;
            this.mStatusCallback = null;
            this.safeMode = false;
        }

        public RouteIntent build() {
            RouteIntent routeIntent = new RouteIntent();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Build RouteIntent url: ");
            sb.append(this.mUrl);
            Logger.d(StringBuilderCache.release(sb));
            RouteIntent.sliceParams2Intent(this.mExtraParams, this.mUrl, false);
            routeIntent.setOriginUrl(this.mUrl);
            routeIntent.setExtra(this.mExtraParams);
            routeIntent.setAnimation(this.enterAnim, this.exitAnim);
            routeIntent.setAnimationBundle(this.mAnimationBundle);
            routeIntent.setData(this.mData);
            routeIntent.setSafeMode(this.safeMode);
            routeIntent.setCreateTime(this.createTime);
            OpenResultCallback openResultCallback = this.mCallback;
            if (openResultCallback != null) {
                routeIntent.setCallback(openResultCallback);
            }
            OpenStatusCallback openStatusCallback = this.mStatusCallback;
            if (openStatusCallback != null) {
                routeIntent.setStatusCallback(openStatusCallback);
            }
            routeIntent.parseUrl();
            return routeIntent;
        }

        public Builder withBundleAnimation(Bundle bundle) {
            this.mAnimationBundle = bundle;
            return this;
        }

        public Builder withCallback(OpenResultCallback openResultCallback) {
            this.mCallback = openResultCallback;
            return this;
        }

        public Builder withCreateTime(long j) {
            this.createTime = j;
            return this;
        }

        public Builder withData(Uri uri) {
            this.mData = uri;
            return this;
        }

        public Builder withSafeMode(boolean z) {
            this.safeMode = z;
            return this;
        }

        public Builder withStatusCallback(OpenStatusCallback openStatusCallback) {
            this.mStatusCallback = openStatusCallback;
            return this;
        }

        public Builder withUrl(String str) {
            this.mUrl = str;
            return this;
        }

        public Builder addFlags(int i) {
            this.mExtraParams.addFlags(i);
            return this;
        }

        public Builder(String str) {
            this.mUrl = "";
            this.mExtraParams = new Intent();
            this.enterAnim = -1;
            this.exitAnim = -1;
            this.mCallback = null;
            this.mStatusCallback = null;
            this.safeMode = false;
            this.mUrl = str;
        }

        public Builder withAnimation(int i, int i2) {
            this.enterAnim = i;
            this.exitAnim = i2;
            return this;
        }

        public Builder withParam(String str, Parcelable parcelable) {
            this.mExtraParams.putExtra(str, parcelable);
            return this;
        }

        public Builder withParamCharSequenceList(String str, ArrayList<CharSequence> arrayList) {
            this.mExtraParams.putExtra(str, arrayList);
            return this;
        }

        public Builder withParamIntegerList(String str, ArrayList<Integer> arrayList) {
            this.mExtraParams.putExtra(str, arrayList);
            return this;
        }

        public Builder withParamParcelableList(String str, ArrayList<Parcelable> arrayList) {
            this.mExtraParams.putExtra(str, arrayList);
            return this;
        }

        public Builder withParamStringList(String str, ArrayList<String> arrayList) {
            this.mExtraParams.putExtra(str, arrayList);
            return this;
        }

        public Builder withParam(String str, float f) {
            this.mExtraParams.putExtra(str, f);
            return this;
        }

        public Builder withParam(String str, Parcelable[] parcelableArr) {
            this.mExtraParams.putExtra(str, parcelableArr);
            return this;
        }

        public Builder withParam(String str, byte b) {
            this.mExtraParams.putExtra(str, b);
            return this;
        }

        public Builder withParam(String str, int i) {
            this.mExtraParams.putExtra(str, i);
            return this;
        }

        public Builder withParam(String str, String[] strArr) {
            this.mExtraParams.putExtra(str, strArr);
            return this;
        }

        public Builder withParam(String str, long[] jArr) {
            this.mExtraParams.putExtra(str, jArr);
            return this;
        }

        public Builder withParam(String str, int[] iArr) {
            this.mExtraParams.putExtra(str, iArr);
            return this;
        }

        public Builder withParam(String str, short[] sArr) {
            this.mExtraParams.putExtra(str, sArr);
            return this;
        }
    }

    public boolean hasRequestCode() {
        if (this.mRequestCode != Integer.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public RouteIntent() {
        this.mOriginUrl = "";
        this.mUrl = "";
        this.mScheme = "";
        this.mHost = "";
        this.mPath = "";
        this.enterAnim = -1;
        this.exitAnim = -1;
        this.mRequestCode = Integer.MIN_VALUE;
    }

    public void parseUrl() {
        if (TextUtils.isEmpty(this.mUrl)) {
            return;
        }
        Uri uri = Uri.parse(this.mUrl);
        this.mUri = uri;
        this.mExtraIntent.setData(uri);
        this.mScheme = this.mUri.getScheme();
        this.mHost = this.mUri.getHost();
        String path = this.mUri.getPath();
        this.mPath = path;
        if (this.mScheme == null) {
            this.mScheme = "";
        }
        if (this.mHost == null) {
            this.mHost = "";
        }
        if (path == null) {
            this.mPath = "";
        }
    }

    public void setAnimationBundle(Bundle bundle) {
        this.mAnimationBundle = bundle;
    }

    public void setCallback(OpenResultCallback openResultCallback) {
        this.mCallback = openResultCallback;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setData(Uri uri) {
        this.mData = uri;
    }

    public void setExtra(Intent intent) {
        this.mExtraIntent = intent;
    }

    public void setOnActivityResultCallback(OnActivityResultCallback onActivityResultCallback) {
        this.mOnActivityResultCallback = onActivityResultCallback;
    }

    public void setRequestCode(int i) {
        this.mRequestCode = i;
    }

    public void setSafeMode(boolean z) {
        this.safeMode = z;
    }

    public void setStatusCallback(OpenStatusCallback openStatusCallback) {
        this.mStatusCallback = openStatusCallback;
    }

    public void setOriginUrl(String str) {
        this.mOriginUrl = str;
        if (!this.mUrl.equals(str)) {
            this.mUrl = this.mOriginUrl;
        }
    }

    public void setUrl(String str) {
        if (str == null) {
            return;
        }
        if (Util.isLegalUrl(str)) {
            if (!str.equals(this.mUrl)) {
                this.mUrl = str;
                parseUrl();
                sliceParams2Intent(this.mExtraIntent, this.mUrl, true);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("url is illegal!!!");
    }

    public void setAnimation(int i, int i2) {
        this.enterAnim = i;
        this.exitAnim = i2;
    }

    public static void sliceParams2Intent(Intent intent, String str, boolean z) {
        Map<String, String> mapSliceUrlParams;
        if (intent != null && (mapSliceUrlParams = Util.sliceUrlParams(str)) != null && mapSliceUrlParams.size() != 0) {
            for (Map.Entry<String, String> entry : mapSliceUrlParams.entrySet()) {
                if (z) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                } else if (!intent.hasExtra(entry.getKey())) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
