package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC1652906Sm;
import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C123A;
import X.C197347123a;
import X.C197348123b;
import X.C197407125i;
import X.InterfaceC1652806Sl;
import X.InterfaceC197421125w;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostStateService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class CloudGameNetworkListenerHelper extends AbstractC197420125v implements IHostStateService.OnNetworkStateListener {
    public final C123A c;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        HostProxy.getHostService().getHostStateService().unregisterNetworkStateListener(this);
    }

    @Override // X.AbstractC197420125v
    public final void LJ() {
        int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connectType: ");
        sb.append(effectiveConnectionType);
        C197347123a.LIZLLL("CloudGameNetwork", StringBuilderCache.release(sb));
        C123A c123a = this.c;
        ALambdaS183S0101000_39 aLambdaS183S0101000_39 = new ALambdaS183S0101000_39(effectiveConnectionType, this, 6);
        c123a.getClass();
        if (!c123a.LIZ) {
            c123a.LIZ = true;
            aLambdaS183S0101000_39.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameNetworkListenerHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new C123A();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostStateService.OnNetworkStateListener
    public final void onNetworkStateChanged(int i, int i2) {
        final Context context;
        if (i == 2 && i2 == 1) {
            CloudGameDialogHelper cloudGameDialogHelper = this.a.LJ;
            InterfaceC197421125w interfaceC197421125w = cloudGameDialogHelper.a.LIZ;
            if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
                AbstractC1652906Sm abstractC1652906Sm = new AbstractC1652906Sm(context) { // from class: X.06Sq
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ilf).setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ill).setVisibility(8);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.imf);
                        textView.setText(R.string.__res_0x7f1134d9);
                        Intrinsics.checkNotNull(textView);
                        C19670511qu.LJI(textView, C826900WPd.LIZIZ(16.0f));
                    }

                    @Override // X.AbstractC1652906Sm, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.g.cl.pag.CloudGameNetSwitchTips", "com_bytedance_gamecp_cloudgame_impl_page_CloudGameNetSwitchTips_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                abstractC1652906Sm.setAction(new InterfaceC1652806Sl() { // from class: X.1238
                    @Override // X.InterfaceC1652806Sl
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1652806Sl
                    public final void onCloseClick() {
                    }

                    @Override // X.InterfaceC1652806Sl
                    public final void onShow() {
                    }
                });
                cloudGameDialogHelper.a.LJIJJLI.LJIILL(abstractC1652906Sm, 5000L, true, false, null);
            }
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJII(Integer num, String str, boolean z) throws JSONException {
        C197407125i c197407125iLIZ;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w)) != null) {
            c197407125iLIZ.e.a.LJJJ("ttlive_cg_net_status", MapsKt__MapsKt.mapOf(TuplesKt.to("success", Boolean.valueOf(z)), TuplesKt.to("netWorkLevel", Integer.valueOf(TTNetInit.getEffectiveConnectionType()))));
        }
        HostProxy.getHostService().getHostStateService().registerNetworkStateListener(this);
    }
}
