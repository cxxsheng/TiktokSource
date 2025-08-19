package com.sina.weibo.sdk.api;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.utils.LogUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class BaseMediaObject implements Parcelable {
    public String actionUrl;
    public String description;
    public String identify;
    public String schema;
    public byte[] thumbData;
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract int getObjType();

    public abstract BaseMediaObject toExtraMediaObject(String str);

    public abstract String toExtraMediaString();

    public BaseMediaObject() {
    }

    public boolean checkArgs() {
        int length;
        String str = this.actionUrl;
        if (str != null && str.length() <= 512) {
            String str2 = this.identify;
            if (str2 != null && str2.length() <= 512) {
                byte[] bArr = this.thumbData;
                if (bArr != null && bArr.length <= 32768) {
                    String str3 = this.title;
                    if (str3 != null && str3.length() <= 512) {
                        String str4 = this.description;
                        if (str4 != null && str4.length() <= 1024) {
                            return true;
                        }
                        LogUtil.e("Weibo.BaseMediaObject", "checkArgs fail, description is invalid");
                        return false;
                    }
                    LogUtil.e("Weibo.BaseMediaObject", "checkArgs fail, title is invalid");
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkArgs fail, thumbData is invalid,size is ");
                byte[] bArr2 = this.thumbData;
                if (bArr2 != null) {
                    length = bArr2.length;
                } else {
                    length = -1;
                }
                sb.append(length);
                sb.append("! more then 32768.");
                LogUtil.e("Weibo.BaseMediaObject", StringBuilderCache.release(sb));
                return false;
            }
            LogUtil.e("Weibo.BaseMediaObject", "checkArgs fail, identify is invalid");
            return false;
        }
        LogUtil.e("Weibo.BaseMediaObject", "checkArgs fail, actionUrl is invalid");
        return false;
    }

    public BaseMediaObject(Parcel parcel) {
        this.actionUrl = parcel.readString();
        this.schema = parcel.readString();
        this.identify = parcel.readString();
        this.title = parcel.readString();
        this.description = parcel.readString();
        this.thumbData = parcel.createByteArray();
    }

    public final void setThumbImage(Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                if (byteArrayOutputStream2 != null) {
                }
                throw th;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                this.thumbData = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Exception e2) {
                e = e2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LogUtil.e("Weibo.BaseMediaObject", "put thumb failed");
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                try {
                    byteArrayOutputStream2.close();
                    throw th;
                } catch (IOException e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    throw th;
                }
            }
        } catch (IOException e4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.actionUrl);
        parcel.writeString(this.schema);
        parcel.writeString(this.identify);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeByteArray(this.thumbData);
    }
}
