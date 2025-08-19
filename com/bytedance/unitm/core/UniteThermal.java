package com.bytedance.unitm.core;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unitm.api.IActionManager;
import com.bytedance.unitm.api.IThermalMitigation;
import com.bytedance.unitm.api.IThermalStatusDetailListener;
import com.bytedance.unitm.api.IThermalStatusManager;
import com.bytedance.unitm.api.SimpleThermalMitigation;
import com.bytedance.unitm.api.ThermalStatus;
import com.bytedance.unitm.util.TLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes36.dex */
public class UniteThermal {
    public static volatile UniteThermal mInstance;
    public IActionManager actionManager;
    public Context context;
    public UniteThermalStatusListener listener;
    public List<IThermalMitigation> thermalMitigationList = new ArrayList();
    public IThermalStatusManager thermalStatusManager;

    public IActionManager getActionManager() {
        return this.actionManager;
    }

    public IThermalStatusManager getThermalStatusManager() {
        return this.thermalStatusManager;
    }

    public class UniteThermalStatusListener implements IThermalStatusDetailListener {
        public int lastStatus = -1;

        @Override // com.bytedance.unitm.api.IThermalStatusDetailListener
        public String getDescription() {
            return "Unite thermalListener";
        }

        public UniteThermalStatusListener() {
        }

        @Override // com.bytedance.unitm.api.IThermalStatusDetailListener
        public void onThermalStatusChanged(ThermalStatus thermalStatus) {
            if (thermalStatus != null && !UniteThermal.this.thermalMitigationList.isEmpty() && thermalStatus.status != this.lastStatus) {
                synchronized (UniteThermal.this.thermalMitigationList) {
                    int i = thermalStatus.status;
                    int i2 = this.lastStatus;
                    if (i > i2) {
                        Iterator<IThermalMitigation> it = UniteThermal.this.thermalMitigationList.iterator();
                        while (it.hasNext()) {
                            it.next().handleThermalStatusIncrease(thermalStatus);
                        }
                    } else if (i < i2) {
                        Iterator<IThermalMitigation> it2 = UniteThermal.this.thermalMitigationList.iterator();
                        while (it2.hasNext()) {
                            it2.next().handleThermalStatusDecrease(thermalStatus);
                        }
                    }
                }
                this.lastStatus = thermalStatus.status;
            }
        }
    }

    public static UniteThermal getInstance(Context context) {
        if (mInstance == null && context != null) {
            synchronized (UniteThermal.class) {
                if (mInstance == null) {
                    mInstance = new UniteThermal(context.getApplicationContext());
                }
            }
        }
        return mInstance;
    }

    public UniteThermal(Context context) {
        this.context = context;
        this.thermalStatusManager = new ThermalStatusManager(context);
        this.actionManager = new ActionManager(context);
        if (TLog.sDebug) {
            this.thermalMitigationList.add(new SimpleThermalMitigation());
        }
        UniteThermalStatusListener uniteThermalStatusListener = new UniteThermalStatusListener();
        this.listener = uniteThermalStatusListener;
        this.thermalStatusManager.addThermalStatusDetailListener(uniteThermalStatusListener);
    }

    public void registerThermalMitigation(IThermalMitigation iThermalMitigation) {
        String description;
        synchronized (this.thermalMitigationList) {
            if (!this.thermalMitigationList.contains(iThermalMitigation)) {
                this.thermalMitigationList.add(iThermalMitigation);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register mitigation:");
                if (iThermalMitigation != null) {
                    description = iThermalMitigation.getDescription();
                } else {
                    description = "null";
                }
                sb.append(description);
                TLog.i(StringBuilderCache.release(sb));
            }
        }
    }

    public void unregisterThermalMitigation(IThermalMitigation iThermalMitigation) {
        String description;
        synchronized (this.thermalMitigationList) {
            if (this.thermalMitigationList.contains(iThermalMitigation)) {
                this.thermalMitigationList.remove(iThermalMitigation);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregister mitigation:");
                if (iThermalMitigation != null) {
                    description = iThermalMitigation.getDescription();
                } else {
                    description = "null";
                }
                sb.append(description);
                TLog.i(StringBuilderCache.release(sb));
            }
        }
    }
}
