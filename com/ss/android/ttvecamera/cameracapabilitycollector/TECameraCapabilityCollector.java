package com.ss.android.ttvecamera.cameracapabilitycollector;

import X.C1766350vxO;
import X.C1767520vzH;
import X.C1768670w18;
import X.C1768750w1G;
import X.InterfaceC1768650w16;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes30.dex */
public final class TECameraCapabilityCollector {
    public static final Map<Integer, Capability> LIZLLL;
    public List<C1768670w18> LIZ;
    public InterfaceC1768650w16 LIZIZ;
    public boolean LIZJ;

    public enum Capability {
        DEPTH_OUTPUT,
        PREVIEW_SIZE,
        PICTURE_SIZE,
        FPS_RANGE,
        MANUAL_3A,
        HIGH_SPEED_VIDEO_FPS_RANGE,
        SUPPORT_APERTURES,
        LOGICAL_MULTI_CAMERA,
        SUPPORT_EXTENSIONS,
        FRONT_BACK_MULTICAM_COMBOS
    }

    public enum DataType {
        UNKNOWN,
        BOOLEAN,
        INTEGER,
        LONG,
        FLOAT,
        STRING
    }

    static {
        HashMap map = new HashMap();
        LIZLLL = map;
        map.put(8, Capability.DEPTH_OUTPUT);
        map.put(1, Capability.MANUAL_3A);
        map.put(11, Capability.LOGICAL_MULTI_CAMERA);
    }

    public final void LIZ() {
        String str;
        String str2;
        InterfaceC1768650w16 interfaceC1768650w16 = this.LIZIZ;
        List<C1768670w18> list = this.LIZ;
        interfaceC1768650w16.getClass();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1768670w18 c1768670w18 = (C1768670w18) it.next();
            switch (C1768750w1G.LIZIZ[c1768670w18.LIZ.ordinal()]) {
                case 1:
                    str = "te_record_camera_depth_capacity";
                    break;
                case 2:
                    str = "te_record_camera_support_preview_size";
                    break;
                case 3:
                    str = "te_record_camera_support_picture_size";
                    break;
                case 4:
                    str = "te_record_camera_support_fps_range";
                    break;
                case 5:
                    str = "te_record_camera_manual_3a_capability";
                    break;
                case 6:
                    str = "te_record_camera_high_speed_video_fps_range";
                    break;
                case 7:
                    str = "te_record_camera_support_apertures";
                    break;
                case 8:
                    str = "te_record_camera_logical_multi_camera_capacity";
                    break;
                case 9:
                    str = "te_record_camera_support_extensions";
                    break;
                case 10:
                    str = "te_record_camera_front_back_multicam_combos";
                    break;
                default:
                    C1766350vxO.LJ("TECameraCapabilityKBUpload", "key is null, capability is incorrect!");
                    continue;
            }
            int i = C1768750w1G.LIZ[c1768670w18.LIZIZ.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            C1767520vzH.LIZIZ(str, (String) c1768670w18.LIZJ);
                        }
                    } else {
                        if (((Boolean) c1768670w18.LIZJ).booleanValue()) {
                            str2 = "true";
                        } else {
                            str2 = "false";
                        }
                        C1767520vzH.LIZIZ(str, str2);
                    }
                } else {
                    double dDoubleValue = ((Double) c1768670w18.LIZJ).doubleValue();
                    if (C1767520vzH.LIZ != null) {
                        C1767520vzH.LIZ.LIZJ(dDoubleValue, str);
                    }
                }
            } else {
                C1767520vzH.LIZ(((Long) c1768670w18.LIZJ).longValue(), str);
            }
        }
        ((ArrayList) this.LIZ).clear();
    }
}
