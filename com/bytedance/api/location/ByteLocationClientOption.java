package com.bytedance.api.location;

import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.entity.LocationExtraBean;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.service.BDLocationExtraDataServer;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;

/* loaded from: classes41.dex */
public final class ByteLocationClientOption {
    public long LIZ;
    public final LocationOption LIZIZ;
    public volatile int LIZJ;
    public int LIZLLL;
    public long LJI;
    public String LJII;
    public LocationExtraBean LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIL;
    public Object LJIILIIL;
    public long LJIILJJIL;
    public LocationTraceLogger LJIILL;
    public String LJIILLIIL;
    public BDLocationExtraDataServer LJIIZILJ;
    public LocationMode LJ = LocationMode.Battery_Saving;
    public long LJFF = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public int LJIIJ = 1;
    public boolean LJIIJJI = true;

    public enum LocationMode {
        Battery_Saving,
        Device_Sensors,
        Hight_Accuracy
    }

    public final String LIZ() {
        int i = this.LIZJ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i != 6) {
                                return String.valueOf(this.LIZJ);
                            }
                            return "end";
                        }
                        return "cancel";
                    }
                    return "requesting_both";
                }
                return "requesting_gps";
            }
            return "requesting_network";
        }
        return "init";
    }

    public ByteLocationClientOption(LocationOption locationOption) {
        this.LIZIZ = locationOption;
    }
}
