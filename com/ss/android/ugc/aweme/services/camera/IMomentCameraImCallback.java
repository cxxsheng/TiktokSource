package com.ss.android.ugc.aweme.services.camera;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public interface IMomentCameraImCallback {
    boolean checkParamsValid(Bundle bundle);

    void destroyMap();

    boolean enablePassiveSendLocation();

    boolean enableSendLocation();

    boolean enableVideo();

    View getBottomView(int i);

    int getBottomViewBlockedHeight();

    String getPublishTitle(boolean z, boolean z2);

    String getShootTitle();

    Object getValue(String str);

    boolean isShowAlbum();

    void onMomentInPublish();

    void randomAnim(boolean z);

    void randomClick(int i);

    void send(String str, MomentShootInfo momentShootInfo, boolean z, int i, boolean z2);

    void tryGetLocationData(Activity activity, ViewGroup viewGroup, Function1<? super ExchangeLocationModel, Unit> function1, Function0<Unit> function0);

    void tryMob(String str, HashMap<String, String> map, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ String getPublishTitle$default(IMomentCameraImCallback iMomentCameraImCallback, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z2 = false;
                }
                return iMomentCameraImCallback.getPublishTitle(z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPublishTitle");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void tryMob$default(IMomentCameraImCallback iMomentCameraImCallback, String str, HashMap map, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    map = null;
                }
                if ((i & 4) != 0) {
                    z = false;
                }
                iMomentCameraImCallback.tryMob(str, map, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryMob");
        }
    }
}
