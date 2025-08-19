package com.tt.miniapp.component.nativeview.liveplayer.util;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LivePlayerUtil {
    public static final LivePlayerUtil INSTANCE = new LivePlayerUtil();

    public final MediaService.ScreenOrientation convertDegreeToOrientation(int i) {
        if (i != -90) {
            if (i != 0) {
                if (i != 90) {
                    return MediaService.ScreenOrientation.PORTRAIT;
                }
                return MediaService.ScreenOrientation.REVERSE_LANDSCAPE;
            }
            return MediaService.ScreenOrientation.PORTRAIT;
        }
        return MediaService.ScreenOrientation.LANDSCAPE;
    }

    public final ITTLivePlayer.Orientation convertDisplayOrientation(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ITTLivePlayer.Orientation orientation = ITTLivePlayer.Orientation.HORIZONTAL;
        if (!TextUtils.equals(str, orientation.getValue())) {
            return ITTLivePlayer.Orientation.VERTICAL;
        }
        return orientation;
    }

    public final ITTLivePlayer.ObjectFit convertObjectFit(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ITTLivePlayer.ObjectFit objectFit = ITTLivePlayer.ObjectFit.FILLCROP;
        if (!TextUtils.equals(str, objectFit.getValue())) {
            return ITTLivePlayer.ObjectFit.CONTAIN;
        }
        return objectFit;
    }

    public final boolean isExpectScreenOrientation(Context context, MediaService.ScreenOrientation screenOrientation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenOrientation, "screenOrientation");
        if (context.getResources().getConfiguration().orientation == 2) {
            if (screenOrientation != MediaService.ScreenOrientation.LANDSCAPE && screenOrientation != MediaService.ScreenOrientation.REVERSE_LANDSCAPE && screenOrientation != MediaService.ScreenOrientation.SENSOR_LANDSCAPE) {
                return false;
            }
            return true;
        }
        if (screenOrientation != MediaService.ScreenOrientation.PORTRAIT && screenOrientation != MediaService.ScreenOrientation.REVERSE_PORTRAIT && screenOrientation != MediaService.ScreenOrientation.SENSOR_PORTRAIT) {
            return false;
        }
        return true;
    }
}
