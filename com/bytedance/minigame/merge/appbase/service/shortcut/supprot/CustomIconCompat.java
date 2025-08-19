package com.bytedance.minigame.merge.appbase.service.shortcut.supprot;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes30.dex */
public class CustomIconCompat {
    public int mInt1;
    public int mInt2;
    public Object mObj1;
    public final int mType;

    public Icon toIcon() {
        int i = this.mType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                return Icon.createWithAdaptiveBitmap((Bitmap) this.mObj1);
                            }
                            return Icon.createWithBitmap(createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1));
                        }
                        throw new IllegalArgumentException("Unknown type");
                    }
                    return Icon.createWithContentUri((String) this.mObj1);
                }
                return Icon.createWithData((byte[]) this.mObj1, this.mInt1, this.mInt2);
            }
            return Icon.createWithResource((Context) this.mObj1, this.mInt1);
        }
        return Icon.createWithBitmap((Bitmap) this.mObj1);
    }

    public CustomIconCompat(int i) {
        this.mType = i;
    }

    public static CustomIconCompat createWithAdaptiveBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            CustomIconCompat customIconCompat = new CustomIconCompat(5);
            customIconCompat.mObj1 = bitmap;
            return customIconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    public static CustomIconCompat createWithBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            CustomIconCompat customIconCompat = new CustomIconCompat(1);
            customIconCompat.mObj1 = bitmap;
            return customIconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    public static CustomIconCompat createWithContentUri(Uri uri) {
        if (uri != null) {
            return createWithContentUri(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    public static byte[] loadIconSync(final String str) {
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnIO();
        return (byte[]) chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, byte[]>() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomIconCompat.1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public byte[] call(Object obj, Flow flow) {
                return BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).get(null, str, BdpFromSource.merge).bytes();
            }
        }).getOrNull(600L, TimeUnit.MILLISECONDS);
    }

    public static CustomIconCompat createWithContentUri(String str) {
        if (str != null) {
            CustomIconCompat customIconCompat = new CustomIconCompat(4);
            customIconCompat.mObj1 = str;
            return customIconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    public static CustomIconCompat createWithUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                HostAppInfoUtil.getHostApplication();
                byte[] bArrLoadIconSync = loadIconSync(str);
                if (bArrLoadIconSync != null && bArrLoadIconSync.length > 0) {
                    return createWithBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrLoadIconSync, 0, bArrLoadIconSync.length));
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.sup3.cus45", "cwur", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("CustomIconCompat", e);
                return null;
            }
        }
        throw new IllegalArgumentException("url must not be empty.");
    }

    public void addToShortcutIntent(Intent intent) {
        int i = this.mType;
        if (i != 1) {
            if (i != 2) {
                if (i == 5) {
                    intent.putExtra("android.intent.extra.shortcut.ICON", createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1));
                    return;
                }
                throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
            intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext((Context) this.mObj1, this.mInt1));
            return;
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", (Bitmap) this.mObj1);
    }

    public static Bitmap createLegacyIconFromAdaptiveIcon(Bitmap bitmap) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        float f4 = 0.010416667f * f;
        paint.setColor(0);
        paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
        canvas.drawCircle(f2, f2, f3, paint);
        paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
        canvas.drawCircle(f2, f2, f3, paint);
        paint.clearShadowLayer();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2, (-(bitmap.getHeight() - iMin)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static CustomIconCompat createWithResource(Context context, int i) {
        if (context != null) {
            CustomIconCompat customIconCompat = new CustomIconCompat(2);
            customIconCompat.mInt1 = i;
            customIconCompat.mObj1 = context;
            return customIconCompat;
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    public static CustomIconCompat createWithData(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            CustomIconCompat customIconCompat = new CustomIconCompat(3);
            customIconCompat.mObj1 = bArr;
            customIconCompat.mInt1 = i;
            customIconCompat.mInt2 = i2;
            return customIconCompat;
        }
        throw new IllegalArgumentException("Data must not be null.");
    }
}
