package com.bytedance.android.livesdk.utils.landscape;

import X.C079H;
import X.C079J;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* loaded from: classes34.dex */
public final class LandscapeNewStyleUtils {
    public static final LandscapeNewStyleUtils LIZ = new LandscapeNewStyleUtils();
    public static boolean LIZIZ;
    public static boolean LIZJ;

    @JvmStatic
    public static final int LIZ() {
        Integer value;
        C079H c079h = new SettingKey<Integer>() { // from class: X.079H
        };
        if (c079h != null && (value = c079h.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (!LIZJ) {
            if (LIZIZ || new SettingKey<Boolean>() { // from class: X.079I
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (C079J.LIZ.getValue().booleanValue()) {
            return true;
        }
        return LIZIZ();
    }

    @JvmStatic
    public static final boolean isNewLandscapeInMedia(DataCenter dataCenter) {
        IRoom iRoom = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        }
        return isNewLandscapeInMedia(iRoom);
    }

    @JvmStatic
    public static final boolean isNewLandscapeInMedia(IRoom iRoom) {
        boolean zIsMediaRoom;
        if (iRoom != null) {
            zIsMediaRoom = iRoom.isMediaRoom();
        } else {
            zIsMediaRoom = LIZJ;
        }
        if (zIsMediaRoom && C079J.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }
}
