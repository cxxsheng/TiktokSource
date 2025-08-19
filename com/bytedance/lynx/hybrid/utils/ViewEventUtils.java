package com.bytedance.lynx.hybrid.utils;

import X.C1571160qsZ;
import com.GlobalProxyLancet;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.utils.ViewEventUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ViewEventUtils {
    public static final TransmitHandler LIZ;
    public static final ConcurrentHashMap<String, State> LIZIZ;

    public enum State {
        PAUSED,
        DESTROYED,
        RESUMED
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewEventUtils_<clinit>_handler");
        LIZ = transmitHandler;
        LIZIZ = new ConcurrentHashMap<>();
    }

    public static void LIZ(HybridContext hybridContext) throws JSONException {
        String containerId;
        if (hybridContext != null && (containerId = hybridContext.getContainerId()) != null) {
            LIZIZ.put(containerId, State.DESTROYED);
            IKitView iKitViewLIZIZ = hybridContext.LIZIZ();
            if (iKitViewLIZIZ != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "destroy");
                iKitViewLIZIZ.sendEventByJSON("viewDisappearedWithType", jSONObject);
            }
        }
    }

    public static void LIZJ(HybridContext hybridContext) {
        String containerId;
        if (hybridContext != null && (containerId = hybridContext.getContainerId()) != null) {
            ConcurrentHashMap<String, State> concurrentHashMap = LIZIZ;
            State state = concurrentHashMap.get(containerId);
            if (state != null) {
                int i = C1571160qsZ.LIZJ[state.ordinal()];
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        concurrentHashMap.put(containerId, State.RESUMED);
                        return;
                    }
                } else {
                    return;
                }
            }
            IKitView iKitViewLIZIZ = hybridContext.LIZIZ();
            if (iKitViewLIZIZ != null) {
                iKitViewLIZIZ.LJ("viewAppeared", null);
            }
        }
    }

    public static void LIZIZ(final HybridContext hybridContext) {
        final String containerId;
        if (hybridContext != null && (containerId = hybridContext.getContainerId()) != null) {
            IKitView iKitViewLIZIZ = hybridContext.LIZIZ();
            if (iKitViewLIZIZ != null) {
                iKitViewLIZIZ.LJ("viewDisappeared", null);
            }
            ConcurrentHashMap<String, State> concurrentHashMap = LIZIZ;
            State state = concurrentHashMap.get(containerId);
            if (state != null) {
                int i = C1571160qsZ.LIZ[state.ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        concurrentHashMap.put(containerId, State.PAUSED);
                        return;
                    }
                } else {
                    return;
                }
            }
            concurrentHashMap.put(containerId, State.PAUSED);
            LIZ.postDelayed(new Runnable() { // from class: X.0qsY
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean c = false;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    TransmitHandler transmitHandler = ViewEventUtils.LIZ;
                    ConcurrentHashMap<String, ViewEventUtils.State> concurrentHashMap2 = ViewEventUtils.LIZIZ;
                    ViewEventUtils.State state2 = concurrentHashMap2.get(containerId);
                    if (state2 != null) {
                        int i2 = C1571160qsZ.LIZIZ[state2.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                if (this.c) {
                                    IKitView iKitViewLIZIZ2 = hybridContext.LIZIZ();
                                    if (iKitViewLIZIZ2 != null) {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("type", "appResignActive");
                                        iKitViewLIZIZ2.sendEventByJSON("viewDisappearedWithType", jSONObject);
                                    }
                                } else {
                                    IKitView iKitViewLIZIZ3 = hybridContext.LIZIZ();
                                    if (iKitViewLIZIZ3 != null) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("type", "covered");
                                        iKitViewLIZIZ3.sendEventByJSON("viewDisappearedWithType", jSONObject2);
                                    }
                                }
                                IKitView iKitViewLIZIZ4 = hybridContext.LIZIZ();
                                if (iKitViewLIZIZ4 != null) {
                                    iKitViewLIZIZ4.LJ("viewAppeared", null);
                                }
                            }
                        } else {
                            IKitView iKitViewLIZIZ5 = hybridContext.LIZIZ();
                            if (iKitViewLIZIZ5 != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("type", "covered");
                                iKitViewLIZIZ5.sendEventByJSON("viewDisappearedWithType", jSONObject3);
                            }
                        }
                        concurrentHashMap2.remove(containerId);
                    }
                }
            }, 500L);
        }
    }
}
