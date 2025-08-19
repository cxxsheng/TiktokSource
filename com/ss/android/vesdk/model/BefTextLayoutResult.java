package com.ss.android.vesdk.model;

import X.C1764190vtu;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;

/* loaded from: classes30.dex */
public class BefTextLayoutResult {
    public Bitmap bitmap;
    public int height;
    public int lineCount;
    public int width;

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public int getHeight() {
        return this.height;
    }

    public int getLineCount() {
        return this.lineCount;
    }

    public int getWidth() {
        return this.width;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setLineCount(int i) {
        this.lineCount = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public static BefTextLayoutResult readFromByteArray(byte[][] bArr) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        byte[] bArr2 = bArr[0];
        C1764190vtu c1764190vtu = new C1764190vtu(bArr2);
        BefTextLayoutResult befTextLayoutResult = new BefTextLayoutResult();
        if (bArr2.length != 0) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr2, 0, bArr2.length);
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
        }
        befTextLayoutResult.setBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
        befTextLayoutResult.setWidth(c1764190vtu.LIZJ());
        befTextLayoutResult.setHeight(c1764190vtu.LIZJ());
        befTextLayoutResult.setLineCount(c1764190vtu.LIZJ());
        return befTextLayoutResult;
    }
}
