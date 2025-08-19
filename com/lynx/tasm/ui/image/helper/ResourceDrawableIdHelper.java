package com.lynx.tasm.ui.image.helper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public class ResourceDrawableIdHelper {
    public static volatile ResourceDrawableIdHelper sResourceDrawableIdHelper;
    public final Map<String, Integer> mResourceDrawableIdMap = new HashMap();

    public synchronized void clear() {
        this.mResourceDrawableIdMap.clear();
    }

    public static ResourceDrawableIdHelper getInstance() {
        if (sResourceDrawableIdHelper == null) {
            synchronized (ResourceDrawableIdHelper.class) {
                if (sResourceDrawableIdHelper == null) {
                    sResourceDrawableIdHelper = new ResourceDrawableIdHelper();
                }
            }
        }
        return sResourceDrawableIdHelper;
    }

    public Drawable getResourceDrawable(Context context, String str) {
        int resourceDrawableId = getResourceDrawableId(context, str);
        if (resourceDrawableId > 0) {
            return context.getResources().getDrawable(resourceDrawableId);
        }
        return null;
    }

    public Uri getResourceDrawableUri(Context context, String str) {
        int resourceDrawableId = getResourceDrawableId(context, str);
        if (resourceDrawableId > 0) {
            return new Uri.Builder().scheme("res").path(String.valueOf(resourceDrawableId)).build();
        }
        return Uri.EMPTY;
    }

    public int getResourceDrawableId(Context context, String str) {
        if (str != null && !str.isEmpty()) {
            String strReplace = str.toLowerCase().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "_");
            try {
                return Integer.parseInt(strReplace);
            } catch (NumberFormatException unused) {
                synchronized (this) {
                    if (this.mResourceDrawableIdMap.containsKey(strReplace)) {
                        return this.mResourceDrawableIdMap.get(strReplace).intValue();
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), strReplace, "drawable", context.getPackageName());
                    this.mResourceDrawableIdMap.put(strReplace, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
                    return iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
                }
            }
        }
        return 0;
    }
}
