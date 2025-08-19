package com.ss.cast.source;

import X.C2212121BbD;
import X.RunnableC2212521Bbr;
import Y.ARunnableS178S0200000_47;
import Y.ARunnableS383S0100000_47;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.Constants;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.bean.GetStateSetting;
import com.byted.cast.common.config.ConfigManager;
import com.byted.cast.common.source.IClient;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.utils.ServiceInfoUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.source.Experiment;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class Experiment {
    public final int[] LIZ = Constants.BDLINK_DEFAULT_PORT_ARRAY;
    public ICastSource LIZIZ;
    public ICastSource LIZJ;
    public IClient LIZLLL;
    public final SourceMonitor LJ;
    public final CastLogger LJFF;
    public C2212121BbD LJI;
    public final ContextManager.CastContext LJII;

    public interface AppendBDLinkInfoListener {
        void onFailure(int i, ServiceInfo serviceInfo);

        void onSuccess(ServiceInfo serviceInfo);
    }

    public interface DetectListener {
        void onFailure(int i, ServiceInfo serviceInfo);

        void onSuccess(ServiceInfo serviceInfo);
    }

    public void disableQueryPlayState() {
        Dispatcher.getInstance().runOnByteCastThread(new Runnable() { // from class: X.1Bbt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Experiment experiment = this.a;
                ICastSource iCastSource = experiment.LIZIZ;
                if (iCastSource == null) {
                    experiment.LJFF.w("Experiment", "bdlink disableQueryPlayState fail, bdlink source is null.");
                } else {
                    iCastSource.disableQueryPlayState();
                }
            }
        });
    }

    public void enableQueryPlayState() {
        Dispatcher.getInstance().runOnByteCastThread(new Runnable() { // from class: X.1Bbs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Experiment experiment = this.a;
                ICastSource iCastSource = experiment.LIZIZ;
                if (iCastSource == null) {
                    experiment.LJFF.w("Experiment", "bdlink enableQueryPlayState fail, bdlink source is null.");
                } else {
                    iCastSource.enableQueryPlayState();
                }
            }
        });
    }

    public Experiment(ContextManager.CastContext castContext) {
        this.LJII = castContext;
        ContextManager.getMonitor(castContext);
        this.LJFF = ContextManager.getLogger(castContext);
        this.LJ = SourceMonitor.getSourceMonitor(castContext);
    }

    public void setGetStateSetting(GetStateSetting getStateSetting) {
        ConfigManager configManager;
        ContextManager.CastContext castContext = this.LJII;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        configManager.getInitConfig().setGetStateSetting(getStateSetting);
    }

    public void tryAppendBDLinkInfo(final ServiceInfo serviceInfo, final AppendBDLinkInfoListener appendBDLinkInfoListener) {
        if (appendBDLinkInfoListener == null) {
            return;
        }
        if (serviceInfo != null && !TextUtils.isEmpty(serviceInfo.ip)) {
            if (ServiceInfoUtils.isSupportBdLink(serviceInfo)) {
                Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bby
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        appendBDLinkInfoListener.onSuccess(serviceInfo);
                    }
                });
                return;
            } else {
                Dispatcher.getInstance().enqueue(new RunnableC2212521Bbr(this, appendBDLinkInfoListener, serviceInfo));
                return;
            }
        }
        Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bbx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                appendBDLinkInfoListener.onFailure(1, serviceInfo);
            }
        });
    }

    public void detectService(final ServiceInfo serviceInfo, final DetectListener detectListener, final boolean z, int i, int i2) throws JSONException {
        final int i3 = i2;
        final int i4 = i;
        CastLogger castLogger = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectService useNetDetect is ");
        sb.append(z);
        sb.append(", connectTimeoutMills is ");
        sb.append(i4);
        sb.append(", readTimeoutMills is ");
        sb.append(i3);
        sb.append(", serviceInfo is ");
        sb.append(serviceInfo);
        castLogger.i("Experiment", StringBuilderCache.release(sb));
        this.LJ.LJIILLIIL(serviceInfo, 0, "start");
        if (i4 <= 0) {
            i4 = 1000;
        }
        if (i3 <= 0) {
            i3 = 1000;
        }
        if (detectListener == null) {
            this.LJFF.w("Experiment", "detectListener is null");
        } else if (serviceInfo == null) {
            Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(detectListener, 15));
            this.LJ.LJIILLIIL(null, 3, "failure");
        } else {
            Dispatcher.getInstance().runOnByteCastThread(new Runnable() { // from class: X.1Bbq
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Map<String, String> map;
                    Experiment experiment = this.a;
                    final Experiment.DetectListener detectListener2 = detectListener;
                    ServiceInfo serviceInfo2 = serviceInfo;
                    boolean z2 = z;
                    int i5 = i4;
                    int i6 = i3;
                    C2212121BbD c2212121BbD = experiment.LJI;
                    if (c2212121BbD == null) {
                        Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfo2, 6));
                        experiment.LJ.LJIILLIIL(serviceInfo2, 4, "failure");
                        return;
                    }
                    C2212261BbR c2212261BbRLIZJ = c2212121BbD.LIZJ(serviceInfo2);
                    if (c2212261BbRLIZJ == null) {
                        Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfo2, 7));
                        experiment.LJ.LJIILLIIL(serviceInfo2, 1, "failure");
                        return;
                    }
                    if (!z2) {
                        Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfo2, 8));
                        experiment.LJ.LJIILLIIL(serviceInfo2, 0, "success");
                        return;
                    }
                    if (TextUtils.equals(c2212261BbRLIZJ.LIZJ, "BDLink")) {
                        experiment.LJFF.i("Experiment", "detect use bdlink");
                        ICastSource iCastSource = experiment.LIZIZ;
                        if (iCastSource == null) {
                            Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfo2, 10));
                            experiment.LJ.LJIILLIIL(serviceInfo2, 5, "failure");
                            return;
                        } else {
                            if (iCastSource.detect(serviceInfo2, i5, i6) == 0) {
                                Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfo2, 11));
                                experiment.LJ.LJIILLIIL(serviceInfo2, 0, "success");
                                return;
                            }
                            IClient iClient = experiment.LIZLLL;
                            if (iClient != null) {
                                iClient.onDeviceOffline(serviceInfo2);
                            }
                            Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfo2, 12));
                            experiment.LJ.LJIILLIIL(serviceInfo2, 2, "failure");
                            return;
                        }
                    }
                    if (TextUtils.equals(c2212261BbRLIZJ.LIZJ, "BDDLNA")) {
                        final ServiceInfo serviceInfoDeepCopy = c2212261BbRLIZJ.LJ.deepCopy();
                        if (serviceInfoDeepCopy != null) {
                            Map<String, String> map2 = serviceInfoDeepCopy.deviceParams;
                            if (map2 != null) {
                                Map<String, String> map3 = serviceInfo2.deviceParams;
                                if (map3 != null) {
                                    map2.putAll(map3);
                                }
                            } else {
                                serviceInfoDeepCopy.deviceParams = serviceInfo2.deviceParams;
                            }
                        }
                        experiment.LJFF.i("Experiment", "detect use dlna");
                        ICastSource iCastSource2 = experiment.LIZJ;
                        if (iCastSource2 == null) {
                            Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfoDeepCopy, 13));
                            experiment.LJ.LJIILLIIL(serviceInfoDeepCopy, 5, "failure");
                            return;
                        }
                        final int iDetect = iCastSource2.detect(serviceInfoDeepCopy, i5, i6);
                        if (ContextManager.getConfigManager(experiment.LJII).getInitConfig().isEnablePrivateProtPlayOpt() && (map = serviceInfoDeepCopy.deviceParams) != null && Boolean.parseBoolean(map.get("isSupportBdle"))) {
                            if (iDetect == 0) {
                                Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfoDeepCopy, 4));
                                experiment.LJ.LJIILLIIL(serviceInfoDeepCopy, 0, "success");
                                return;
                            } else {
                                serviceInfoDeepCopy.deviceParams.put("isSupportBdle", "false");
                                iDetect = experiment.LIZJ.detect(serviceInfoDeepCopy, i5, i6);
                            }
                        }
                        if (iDetect == 0) {
                            Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfoDeepCopy, 5));
                            experiment.LJ.LJIILLIIL(serviceInfoDeepCopy, 0, "success");
                            return;
                        } else {
                            Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bbz
                                @Override // java.lang.Runnable
                                public final void run() {
                                    detectListener2.onFailure(iDetect, serviceInfoDeepCopy);
                                }
                            });
                            experiment.LJ.LJIILLIIL(serviceInfoDeepCopy, iDetect, "failure");
                            return;
                        }
                    }
                    CastLogger castLogger2 = experiment.LJFF;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("type is ");
                    sb2.append(c2212261BbRLIZJ.LIZJ);
                    sb2.append(", needn't net detect");
                    castLogger2.i("Experiment", StringBuilderCache.release(sb2));
                    Dispatcher.getInstance().runOnMainThread(new ARunnableS178S0200000_47(detectListener2, serviceInfo2, 9));
                    experiment.LJ.LJIILLIIL(serviceInfo2, 0, "success");
                }
            });
        }
    }
}
