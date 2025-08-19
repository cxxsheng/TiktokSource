package com.bytedance.bdp.serviceapi.defaults.i18n;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.Locale;

/* loaded from: classes4.dex */
public interface BdpI18nService extends IBdpService {
    boolean doAppBundleSplitInstallAction(Context context);

    Locale getInitLocale();

    boolean isEnableAppBundleMode();

    boolean isEnableI18nNetRequest();

    boolean isEnableOpenSchemaAnimation();

    boolean isMediaPlaybackRequiresUserGesture();

    String replaceMicroAppCallName();

    String replaceOpenApiDomain();

    String replaceSnssdkApiDomain();
}
