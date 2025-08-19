package com.ss.android.ugc.aweme.live;

import X.C039V;
import X.C1302930jtw;
import X.C1409160mfH;
import X.C14NK;
import X.C14OE;
import X.C1621630sBy;
import X.C18BC;
import X.C1DQ0;
import X.C2268171DjQ;
import X.C2329561G0p;
import X.C788230UpG;
import X.C788240UpH;
import X.C927800a8t;
import X.InterfaceC20531815Fp;
import X.InterfaceC2329571G0q;
import X.InterfaceC278830Apa;
import X.InterfaceC460630Hv8;
import X.InterfaceC925600a5L;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter;
import com.bytedance.android.ec.live.api.commerce.IHostCommerceService;
import com.bytedance.android.ec.live.api.commerce.LiveECCommerce;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.livesdk.impl.liveentrance.liveminimize.LiveMinimizeService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.live.activity.GiftAdActivity;
import com.ss.android.ugc.aweme.live.game.LiveBgBrowseActivity;
import com.ss.android.ugc.aweme.live.game.LiveBgMirrorActivity;
import com.ss.android.ugc.aweme.live.game.LiveBroadcastGameQRCodeActivity;
import com.ss.android.ugc.aweme.live.livesearch.LiveSearchHelper;
import com.ss.android.ugc.aweme.live.multiprocess.LiveMultiProcessChildService;
import com.ss.android.ugc.aweme.live.profile.LiveDynamicActivity;
import com.ss.android.ugc.aweme.paas_adapter.CommerceConfigDefault;
import com.ss.android.ugc.aweme.paas_adapter.ICommerceConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public class LiveInnerService implements ILiveInnerService {
    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public InterfaceC2329571G0q getPluginService() {
        return C2329561G0p.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public String getLiveDomain() {
        return Live.getLiveDomain();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public InterfaceC20531815Fp getLiveSearchHelper() {
        return new LiveSearchHelper();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public Resources getResources() {
        return C1621630sBy.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public boolean openLiveRecord() {
        return openLiveRecordBySchema(null, null);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public IHostFeed getFeedUrlService() {
        return (IHostFeed) C14OE.a.feedUrlService();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public Class getLivePlayActivity() {
        if (C1409160mfH.LIZ()) {
            return LivePlayActivityV2.class;
        }
        return LivePlayActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public InterfaceC278830Apa getMinimizeService() {
        C927800a8t c927800a8t = C927800a8t.b;
        return (InterfaceC278830Apa) C927800a8t.b.LIZ(LiveMinimizeService.class);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public C18BC getLivePlayService() {
        if (C2268171DjQ.a == null) {
            synchronized (C2268171DjQ.class) {
                if (C2268171DjQ.a == null) {
                    C2268171DjQ.a = new C2268171DjQ();
                }
            }
        }
        return C2268171DjQ.a;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public IHostCommerceServiceLive getCommerceService() {
        ICommerceConfig iCommerceConfigLIZIZ;
        IHostCommerceServiceLive iHostCommerceServiceLive;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceConfig.class, false);
        if (serviceFromMap != null) {
            iCommerceConfigLIZIZ = (ICommerceConfig) serviceFromMap;
        } else {
            iCommerceConfigLIZIZ = CommerceConfigDefault.LIZIZ();
        }
        iCommerceConfigLIZIZ.LIZ();
        C1DQ0.LIZ(IaC.INSTANCE).getIntegration_control().LIZ.getClass();
        try {
            iHostCommerceServiceLive = (IHostCommerceServiceLive) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.adapter.impl.CommerceServiceAdapterDelegate").getConstructor(IHostCommerceServiceAdapter.class).newInstance(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.livecommerce.room.service.CommerceServiceDelegate").getConstructor(IHostCommerceService.class).newInstance(LiveECCommerce.getCommerceInstanceWithReflect()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv474", "clivhoscom7ser", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            iHostCommerceServiceLive = null;
        }
        Intrinsics.checkNotNull(iHostCommerceServiceLive);
        return iHostCommerceServiceLive;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public void setStartLivePageSize2Camera(int i) {
        Live.setStartLivePageSize2Camera(i);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public Intent getBillingProxyActivityIntent(Context context) {
        return new Intent(context, (Class<?>) LiveBillingProxyActivity.class);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public void postReportLiveFeedEvent(String str) {
        EventBusWrapper.post(new C039V(str));
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public boolean addPrivacyAgreeListener(C14NK c14nk) {
        if (c14nk != null) {
            ((LinkedList) C788240UpH.LIZ).add(new C788230UpG(c14nk, String.valueOf(c14nk.hashCode())));
            return true;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0HvA] */
    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public void killChildProcess(final Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            InterfaceC460630Hv8 interfaceC460630Hv8 = C1302930jtw.LIZ;
            if (interfaceC460630Hv8 != null) {
                interfaceC460630Hv8.LJJJ();
            } else if (activity instanceof Activity) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new ServiceConnection() { // from class: X.0HvA
                    public AsyncContext _async_context;

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                        ALogger.i("MultiprocessActivityHelper", "killChildProcess onServiceDisconnected");
                        ContextWrapper contextWrapper = (ContextWrapper) activity;
                        ServiceConnection serviceConnection = objectRef.element;
                        Intrinsics.checkNotNull(serviceConnection);
                        contextWrapper.unbindService(serviceConnection);
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            ALogger.i("MultiprocessActivityHelper", "killChildProcess onServiceConnected");
                            AbstractBinderC460640Hv9.LLJJ(iBinder).LJJJ();
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                };
                C1302930jtw.LIZ((Activity) activity, new Intent(activity, (Class<?>) LiveMultiProcessChildService.class), (ServiceConnection) objectRef.element);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.multiprocess.MultiProcessActivityHelper", "killChildProcess", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("MultiprocessActivityHelper", "killChildProcess", e);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public void removePrivacyAgreeListener(C14NK c14nk) {
        if (c14nk != null) {
            int i = 0;
            while (true) {
                LinkedList linkedList = (LinkedList) C788240UpH.LIZ;
                if (i < linkedList.size()) {
                    if (Intrinsics.areEqual(((C788230UpG) linkedList.get(i)).LIZ, String.valueOf(c14nk.hashCode()))) {
                        linkedList.remove(i);
                        return;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public Class getHostActivity(int i) {
        if (i != 1) {
            if (i != 5) {
                if (i != 6) {
                    if (i != 32) {
                        if (i != 33) {
                            switch (i) {
                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                    return LiveBgMirrorActivity.class;
                                case 24:
                                    return LivePreviewTransparentActivity.class;
                                case MotionEventCompat.AXIS_TILT /* 25 */:
                                    if (C1409160mfH.LIZ()) {
                                        return LivePlayActivityV2.class;
                                    }
                                    return LivePlayActivity.class;
                                default:
                                    switch (i) {
                                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                            return GameDetailHostActivity.class;
                                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                            return LiveBgBrowseActivity.class;
                                        case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                            return LiveSubBroadcastActivity.class;
                                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                            return LiveMultiProcessMiddleActivity.class;
                                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                            return LiveMediaRecordActivity.class;
                                        default:
                                            return null;
                                    }
                            }
                        }
                        return LiveBroadcastGameQRCodeActivity.class;
                    }
                    return LiveDynamicActivity.class;
                }
                return LiveBgBroadcastActivity.class;
            }
            Lazy lazy = ServiceCache.LIZ;
            if (((Integer) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_new_live_stream_reuse_new_activity", 0)).intValue() == 1) {
                return TransparentLiveBroadcastActivity.class;
            }
            return LiveBroadcastActivity.class;
        }
        return GiftAdActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public boolean openLiveRecordBySchema(String str, Context context) {
        if (context instanceof Activity) {
            return Live.openLiveRecordBySchema(str, (Activity) context);
        }
        return Live.openLiveRecordBySchema(str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveInnerService
    public void openDynamicActivity(Context context, long j, Bundle bundle) {
        int i = LiveDynamicActivity.f;
        Intent intent = new Intent(context, (Class<?>) LiveDynamicActivity.class);
        intent.putExtra("anchor_id", j);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
