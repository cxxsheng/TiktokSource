package com.vivo.external_livephoto;

import X.InterfaceC1789740wZ7;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public class VivoLivePhotoFactory {
    public static final String TAG = "VivoLivePhotoFactory";

    public static InterfaceC1789740wZ7 create(Context context) throws InstantiationException {
        String[] strArrSplit = "2.4.10".split("\\.");
        String str = strArrSplit[0];
        str.getClass();
        if (!str.equals(ProfileManager.VERSION)) {
            if (str.equals("2")) {
                return reflect("com.vivo.external_livephoto.v2.VivoLivePhotoV2", context);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown version.");
            sb.append(strArrSplit[0]);
            throw new InstantiationException(StringBuilderCache.release(sb));
        }
        return reflect("com.vivo.external_livephoto.v1.VivoLivePhotoV1", context);
    }

    public static InterfaceC1789740wZ7 reflect(String str, Context context) throws NoSuchMethodException, SecurityException {
        try {
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getConstructor(Context.class);
            constructor.setAccessible(true);
            return (InterfaceC1789740wZ7) constructor.newInstance(context);
        } catch (Exception unused) {
            return null;
        }
    }
}
