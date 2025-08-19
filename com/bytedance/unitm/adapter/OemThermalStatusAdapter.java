package com.bytedance.unitm.adapter;

import X.AbstractC20163113oA;
import X.C1282260jMb;
import X.C1290030jZ8;
import X.C20037413Ll;
import X.C20164113oK;
import X.InterfaceC20165613oZ;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.unitm.core.BaseThermalStatusGenerator;
import com.bytedance.unitm.util.TLog;
import com.douyin.janna.Janna;
import com.douyin.janna.api.CapabilityType;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public class OemThermalStatusAdapter extends BaseThermalStatusGenerator {
    public JannaAdapter mAdapter;

    public class JannaAdapter {
        public Janna janna;
        public InterfaceC20165613oZ listener;
        public MyHandler mHandler;
        public boolean mIsConnected;
        public boolean mIsConnecting;
        public boolean mIsRegisterNotifyAfterConnected;
        public List<Integer> eventIdList = new ArrayList<Integer>() { // from class: com.bytedance.unitm.adapter.OemThermalStatusAdapter.JannaAdapter.1
            {
                add(1);
            }
        };
        public int capability = 0;

        public boolean isConnected() {
            return this.mIsConnected;
        }

        public boolean isConnecting() {
            return this.mIsConnecting;
        }

        public void removeListener() {
            this.mIsRegisterNotifyAfterConnected = false;
            removeListenerInner();
        }

        private void registerListenerInner() {
            if ((this.capability & 4) > 0 && this.listener == null) {
                EventListener eventListener = new EventListener();
                this.listener = eventListener;
                this.janna.LIZLLL(eventListener, this.eventIdList);
                TLog.i("registerListenerInner");
            }
        }

        public void triggerLoopCheck() {
            TLog.i("triggerLoopCheck");
            if (QmiHandler.hasMessages2(this.mHandler, 2)) {
                QmiHandler.removeMessages2(this.mHandler, 2);
            }
            this.mHandler.sendEmptyMessageDelayed(2, 60000L);
        }

        private void removeListenerInner() {
            AbstractC20163113oA abstractC20163113oA;
            TLog.i("removeListenerInner");
            InterfaceC20165613oZ interfaceC20165613oZ = this.listener;
            if (interfaceC20165613oZ != null) {
                Janna janna = this.janna;
                List<Integer> list = this.eventIdList;
                if (janna.LIZ && (abstractC20163113oA = janna.LIZIZ.LIZIZ) != null && list != null) {
                    abstractC20163113oA.LJIJJ(interfaceC20165613oZ, list);
                }
                this.listener = null;
                return;
            }
            QmiHandler.removeMessages2(this.mHandler, 2);
        }

        public float getCurrentTemp() {
            C20164113oK c20164113oK = this.janna.LIZIZ;
            AbstractC20163113oA abstractC20163113oA = c20164113oK.LIZIZ;
            if (abstractC20163113oA != null) {
                if (abstractC20163113oA.LJI(CapabilityType.GET_PHONE_TEMP)) {
                    return c20164113oK.LIZIZ.LIZJ();
                }
                C1282260jMb.LIZ("PlatformAdapter", "get current temp fail, not has this capability");
                return -99.0f;
            }
            return -99.0f;
        }

        public void initCapability() {
            if (this.janna.LIZJ(CapabilityType.GET_PHONE_TEMP)) {
                this.capability |= 1;
                OemThermalStatusAdapter.this.mTemp = getCurrentTemp();
            }
            if (this.janna.LIZJ(CapabilityType.GET_THERMAL_STATUS_INFO)) {
                this.capability |= 2;
                OemThermalStatusAdapter.this.mStatus = this.janna.LIZ();
            }
            if (this.janna.LIZJ(CapabilityType.RECEIVE_THERMAL_STATUS_INFO)) {
                this.capability |= 4;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init oem capability ");
            sb.append(this.capability);
            TLog.i(StringBuilderCache.release(sb));
        }

        public class EventListener implements InterfaceC20165613oZ {
            public EventListener() {
            }

            @Override // X.InterfaceC20165613oZ
            public void onEvent(C20037413Ll c20037413Ll) {
                Bundle bundle;
                if (c20037413Ll.LIZ == 1) {
                    OemThermalStatusAdapter oemThermalStatusAdapter = OemThermalStatusAdapter.this;
                    float f = -99.0f;
                    Bundle bundle2 = c20037413Ll.LIZIZ;
                    if (bundle2 != null) {
                        f = bundle2.getFloat("thermal_temp", -99.0f);
                    }
                    oemThermalStatusAdapter.mTemp = f;
                    OemThermalStatusAdapter oemThermalStatusAdapter2 = OemThermalStatusAdapter.this;
                    int i = 0;
                    if (c20037413Ll.LIZ == 1 && (bundle = c20037413Ll.LIZIZ) != null) {
                        i = bundle.getInt("thermal_status", 0);
                    }
                    oemThermalStatusAdapter2.mStatus = i;
                    OemThermalStatusAdapter oemThermalStatusAdapter3 = OemThermalStatusAdapter.this;
                    BaseThermalStatusGenerator.IListener iListener = oemThermalStatusAdapter3.mListener;
                    if (iListener != null) {
                        iListener.onStatusGenerate(oemThermalStatusAdapter3.mStatus, oemThermalStatusAdapter3.mTemp);
                    }
                }
            }
        }

        public boolean registerListener(boolean z) {
            if (this.mIsConnected) {
                registerListenerInner();
            } else if (this.mIsConnecting && z) {
                this.mIsRegisterNotifyAfterConnected = true;
                return true;
            }
            return true;
        }

        public class MyHandler extends TransmitHandler {
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_bytedance_unitm_adapter_OemThermalStatusAdapter$JannaAdapter$MyHandler_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_bytedance_unitm_adapter_OemThermalStatusAdapter$JannaAdapter$MyHandler_fork_by_async_handleMessage(Message message) {
                int i = message.what;
                boolean z = true;
                if (i != 1) {
                    if (i == 2) {
                        JannaAdapter jannaAdapter = JannaAdapter.this;
                        OemThermalStatusAdapter oemThermalStatusAdapter = OemThermalStatusAdapter.this;
                        float f = oemThermalStatusAdapter.mTemp;
                        if ((jannaAdapter.capability & 1) > 0) {
                            oemThermalStatusAdapter.mTemp = jannaAdapter.getCurrentTemp();
                        }
                        JannaAdapter jannaAdapter2 = JannaAdapter.this;
                        if ((2 & jannaAdapter2.capability) > 0) {
                            OemThermalStatusAdapter.this.mStatus = jannaAdapter2.janna.LIZ();
                        } else {
                            OemThermalStatusAdapter oemThermalStatusAdapter2 = OemThermalStatusAdapter.this;
                            float f2 = oemThermalStatusAdapter2.mTemp;
                            if (f2 != -1.0f && f2 != -99.0f) {
                                if (f >= f2) {
                                    z = false;
                                }
                                oemThermalStatusAdapter2.mStatus = oemThermalStatusAdapter2.getThermalStatusFromTemp(f2, z);
                            }
                        }
                        OemThermalStatusAdapter oemThermalStatusAdapter3 = OemThermalStatusAdapter.this;
                        BaseThermalStatusGenerator.IListener iListener = oemThermalStatusAdapter3.mListener;
                        if (iListener != null) {
                            iListener.onStatusGenerate(oemThermalStatusAdapter3.mStatus, oemThermalStatusAdapter3.mTemp);
                        }
                        JannaAdapter.this.triggerLoopCheck();
                        return;
                    }
                    return;
                }
                JannaAdapter.this.initCapability();
                JannaAdapter jannaAdapter3 = JannaAdapter.this;
                if (jannaAdapter3.capability == 0) {
                    z = false;
                }
                jannaAdapter3.mIsConnected = z;
                jannaAdapter3.mIsConnecting = false;
                if (!jannaAdapter3.mIsRegisterNotifyAfterConnected) {
                    return;
                }
                jannaAdapter3.registerListener(false);
                JannaAdapter.this.mIsRegisterNotifyAfterConnected = false;
            }

            public MyHandler(Looper looper) {
                super(looper);
            }
        }

        public JannaAdapter(Context context, Looper looper) {
            Janna janna = C1290030jZ8.LIZ;
            this.janna = janna;
            janna.LIZIZ(context);
            MyHandler myHandler = new MyHandler(looper);
            QmiHandler.setName2(myHandler, "OemThermalStatusAdapter$JannaAdapter_<init>_mHandler");
            MyHandler myHandler2 = myHandler;
            this.mHandler = myHandler2;
            this.mIsConnecting = true;
            myHandler2.sendEmptyMessageDelayed(1, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public int getCurrentThermalStatus() {
        return this.mStatus;
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public boolean addStatusListener() {
        return this.mAdapter.registerListener(true);
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public void removeStatusListener() {
        this.mAdapter.removeListener();
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public float getCurrentTemp() {
        float currentTemp = this.mAdapter.getCurrentTemp();
        this.mTemp = currentTemp;
        return currentTemp;
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public boolean isEnable() {
        if (this.mAdapter.isConnected() && !this.mAdapter.isConnecting()) {
            return true;
        }
        return false;
    }

    public OemThermalStatusAdapter(Context context, Looper looper) {
        super(context, looper);
        this.mAdapter = new JannaAdapter(context, looper);
    }
}
