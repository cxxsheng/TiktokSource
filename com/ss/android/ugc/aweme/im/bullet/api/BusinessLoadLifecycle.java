package com.ss.android.ugc.aweme.im.bullet.api;

import android.net.Uri;
import com.bytedance.im.core.proto.ImDynamicPatch;
import java.util.Map;

/* loaded from: classes47.dex */
public interface BusinessLoadLifecycle {

    public static final class DefaultImpls {
        public static void onTimingInfoBack(BusinessLoadLifecycle businessLoadLifecycle, Map<String, Object> map) {
        }
    }

    void onContainerIdCallBack(String str);

    void onFirstScreenCallBack();

    void onLoadBulletStart(String str);

    void onLoadBulletStart(String str, Uri uri);

    void onLoadBusinessStart(ImDynamicPatch imDynamicPatch);

    void onLoadClientDataParseEnd();

    void onLoadClientDataParseStart();

    void onLoadLynxEnd();

    void onLoadLynxStart();

    void onLoadRawDataParseEnd();

    void onLoadRawDataParseStart();

    void onMeasureUpdate(int i, int i2);

    void onPageUpdate();

    void onTimingInfoBack(Map<String, Object> map);
}
