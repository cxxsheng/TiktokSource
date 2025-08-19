package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity;

import X.C0XNL;
import X.InterfaceC1876807Gp;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import java.util.Set;

/* loaded from: classes34.dex */
public class AutoFallbackHybridComponentContainer extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public String a;
    public Map<String, String> b;
    public HybridCard c;
    public ATListenerS614S0100000_3 d;
    public InterfaceC1876807Gp e;

    public void setListener(InterfaceC1876807Gp interfaceC1876807Gp) {
        this.e = interfaceC1876807Gp;
    }

    public void setParams(Map<String, String> map) {
        this.b = map;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.AutoFallbackHybridComponentContainer", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_AutoFallbackHybridComponentContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String str) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(str) && (map = this.b) != null && !map.isEmpty()) {
            Uri uri = Uri.parse(str);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            for (String str2 : this.b.keySet()) {
                if (!queryParameterNames.contains(str2)) {
                    builderBuildUpon.appendQueryParameter(str2, this.b.get(str2));
                }
            }
            str = builderBuildUpon.build().toString();
        }
        this.a = str;
        this.d = new ATListenerS614S0100000_3(this, 15);
        Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(str);
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx view create error. browser service is null, url is ");
            sb.append(this.a);
            ALogger.i("AutoFallbackHybridComponentContainer", StringBuilderCache.release(sb));
            return;
        }
        if (TextUtils.isEmpty(this.a)) {
            ALogger.i("AutoFallbackHybridComponentContainer", "view create error. url is null");
            return;
        }
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.c);
            this.c.release();
            this.c = null;
        }
        HybridCard hybridCard2 = iBaseBrowserService.getHybridCard(getContext(), uriCreateLynxSchemeByUrl, new CommonLifecycle() { // from class: X.07Gq
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String str3) {
                super.onInnerFallback(i, str3);
                AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lynx view load error. url is ");
                sb2.append(this.LIZ.a);
                String strRelease = StringBuilderCache.release(sb2);
                autoFallbackHybridComponentContainer.getClass();
                ALogger.i("AutoFallbackHybridComponentContainer", strRelease);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str3, String str4) {
                super.onLoadFail(view, str3, str4);
                AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("h5 view load error. url is ");
                sb2.append(str3);
                sb2.append(", msg is ");
                sb2.append(str4);
                String strRelease = StringBuilderCache.release(sb2);
                autoFallbackHybridComponentContainer.getClass();
                ALogger.i("AutoFallbackHybridComponentContainer", strRelease);
            }
        });
        this.c = hybridCard2;
        if (hybridCard2 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("view create error. component is null, url is ");
            sb2.append(this.a);
            ALogger.i("AutoFallbackHybridComponentContainer", StringBuilderCache.release(sb2));
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard2, this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, new FrameLayout.LayoutParams(-1, -1));
        addView(this.c, 0);
        this.c.load(null, null);
    }

    public AutoFallbackHybridComponentContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
