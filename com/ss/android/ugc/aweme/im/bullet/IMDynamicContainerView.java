package com.ss.android.ugc.aweme.im.bullet;

import X.AbstractC1866010yY8;
import X.C0XNL;
import X.C2214791BfW;
import X.C2323011Fpg;
import X.C2323031Fpi;
import X.InterfaceC1745860vQL;
import X.InterfaceC1747610vTA;
import X.InterfaceC2323081Fpn;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView;
import com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class IMDynamicContainerView extends HunterContainerView implements InterfaceC2323081Fpn, View.OnAttachStateChangeListener, InterfaceC1745860vQL, ByteXGenericLifecycleObserver {
    public String A;
    public long B;
    public int C;
    public int D;
    public boolean E;
    public ClientData F;
    public ImDynamicPatch G;
    public BusinessLoadLifecycle H;
    public Lifecycle H0;
    public IBulletLifeCycle I;

    /* renamed from: J, reason: collision with root package name */
    public String f10439J;
    public String K;
    public boolean L;
    public Lifecycle L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f10440O;
    public HashMap<String, Object> P;
    public final C2214791BfW P0;
    public Map<String, ? extends Object> Q;
    public String R;
    public String S;
    public String T;
    public boolean U;
    public boolean V;
    public final IBulletService V0;
    public LifecycleOwner W;
    public final String v;
    public C2323011Fpg w;
    public final C2323031Fpi x;
    public HunterDynamicData y;
    public int z;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onFirstScreenCallBack() {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(HunterContext hunterContext) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onJSRuntimeReady() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBulletStart(String str) {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBulletStart(String str, Uri uri) {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBusinessStart(ImDynamicPatch imDynamicPatch) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) {
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadLynxEnd() {
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadLynxStart() {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onMeasureUpdate(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onPageUpdate() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onLifecycleDestroy();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public void setContextFactory(ContextProviderFactory contextProviderFactory) {
    }

    public void setTimingInfo(Map<String, String> map) {
    }

    public long getAsyncInitDuration() {
        return this.B;
    }

    @Override // X.InterfaceC1745860vQL, com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public String getBundle() {
        return this.f10439J;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public String getCacheFrom() {
        return this.A;
    }

    @Override // X.InterfaceC1745860vQL
    public String getChannel() {
        return this.K;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public IBulletLifeCycle getMBulletLifeCycle() {
        return this.I;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public BusinessLoadLifecycle getMBusinessLoadLifecycle() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public ClientData getMClientData() {
        return this.F;
    }

    @Override // X.InterfaceC1745860vQL
    public int getMHeight() {
        return this.D;
    }

    public final C2323011Fpg getMImBulletLoadDurationHelper() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public ImDynamicPatch getMImDynamicPatch() {
        return this.G;
    }

    @Override // X.InterfaceC1745860vQL
    public boolean getMSampleLoad() {
        return this.N;
    }

    @Override // X.InterfaceC1745860vQL
    public int getMWidth() {
        return this.C;
    }

    public final String getScene() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public final void releaseView() {
        destroy();
    }

    public final void LJIL() {
        PlatformAbility.LIZIZ.getLocalTest().LIZIZ();
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public IBulletLifeCycle.Base getBulletLifecycle() {
        return new IBulletLifeCycle.Base() { // from class: X.1BoQ
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                this.a.LJIL();
            }
        };
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public IBulletPerfClient.Base getBulletPerfClient() {
        return new IBulletPerfClient.Base() { // from class: X.1Fq2
            @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
            public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) throws JSONException {
                String messageId;
                String str;
                MessageInfo messageInfo;
                Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                IMDynamicContainerView iMDynamicContainerView = this.LIZ;
                IBulletService iBulletService = iMDynamicContainerView.V0;
                ClientData mClientData = iMDynamicContainerView.getMClientData();
                String str2 = "";
                if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
                    messageId = "";
                }
                ImDynamicPatch mImDynamicPatch = this.LIZ.getMImDynamicPatch();
                if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
                    str2 = str;
                }
                iBulletService.LJIIJ(messageId, str2, "onSetup", "走到onSetup", "");
                IMDynamicContainerView iMDynamicContainerView2 = this.LIZ;
                iMDynamicContainerView2.V = true;
                iMDynamicContainerView2.onAttachedToWindow();
                this.LIZ.LJJ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public Uri getCurUri() {
        IHunterUri hunterUri = getHunterUri();
        if (hunterUri != null) {
            return hunterUri.getUri();
        }
        return null;
    }

    public long getTimestampStartBullet() {
        return this.w.c.optLong("timestamp_start_bullet");
    }

    @Override // X.InterfaceC1745860vQL
    public final Object LJ() {
        JSONObject jSONObject;
        Object objOpt;
        C2323011Fpg c2323011Fpg = this.w;
        if (c2323011Fpg == null || (jSONObject = c2323011Fpg.c) == null || (objOpt = jSONObject.opt("from_type")) == null) {
            return 0L;
        }
        return objOpt;
    }

    public final void LJJIII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        LJIIZILJ("pageScroll", jSONObject);
    }

    @Override // X.InterfaceC1745860vQL
    public ContextProviderFactory getContextFactory() {
        Object obj;
        HunterDynamicData hunterDynamicData = this.y;
        if (hunterDynamicData != null) {
            obj = hunterDynamicData.LJIIIIZZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof ContextProviderFactory)) {
            return null;
        }
        return (ContextProviderFactory) obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws JSONException {
        super.onDetachedFromWindow();
        if (!this.E) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            LJIIZILJ("pageScroll", jSONObject);
        }
        this.E = true;
    }

    public final boolean LJJIFFI() {
        if (!Intrinsics.areEqual(getCacheFrom(), "preloadScroll") && !Intrinsics.areEqual(getCacheFrom(), "preloadEnter") && !Intrinsics.areEqual(getCacheFrom(), "preloadIdle")) {
            return false;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onLifecycleDestroy() {
        String messageId;
        String str;
        MessageInfo messageInfo;
        IBulletService iBulletService = this.V0;
        ClientData mClientData = getMClientData();
        String str2 = "";
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
            str2 = str;
        }
        iBulletService.LJIIJ(messageId, str2, "onLifecycleDestroy", "走到onLifecycleDestroy", "");
        destroy();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() throws JSONException {
        String messageId;
        String str;
        MessageInfo messageInfo;
        IBulletService iBulletService = this.V0;
        ClientData mClientData = getMClientData();
        String str2 = "";
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
            str2 = str;
        }
        iBulletService.LJIIJ(messageId, str2, "onPause", "走到onPause", "");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "hide");
        LJIIZILJ("viewVisible", jSONObject);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() throws JSONException {
        String messageId;
        String str;
        MessageInfo messageInfo;
        IBulletService iBulletService = this.V0;
        ClientData mClientData = getMClientData();
        String str2 = "";
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
            str2 = str;
        }
        iBulletService.LJIIJ(messageId, str2, "onResume", "走到onResume", "");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        LJIIZILJ("viewVisible", jSONObject);
    }

    public final void LJJ() {
        Set<Object> set = this.P0.LIZ.get(InterfaceC2323081Fpn.class);
        if (set != null) {
            for (Object obj : set) {
                if (obj instanceof InterfaceC2323081Fpn) {
                    try {
                        ((InterfaceC2323081Fpn) obj).onFirstScreenCallBack();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.imd4", "adjsi", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th, "hunter " + InterfaceC2323081Fpn.class + ' ' + obj.getClass().getName() + " dispatch fail");
                    }
                }
            }
        }
        LJJI(getWidth(), getHeight());
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseEnd() {
        Set<Object> set = this.P0.LIZ.get(InterfaceC2323081Fpn.class);
        if (set != null) {
            for (Object obj : set) {
                if (obj instanceof InterfaceC2323081Fpn) {
                    try {
                        ((InterfaceC2323081Fpn) obj).onLoadClientDataParseEnd();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.imd4", "oloclidpaend", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th, "hunter " + InterfaceC2323081Fpn.class + ' ' + obj.getClass().getName() + " dispatch fail");
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseStart() {
        Set<Object> set = this.P0.LIZ.get(InterfaceC2323081Fpn.class);
        if (set != null) {
            for (Object obj : set) {
                if (obj instanceof InterfaceC2323081Fpn) {
                    try {
                        ((InterfaceC2323081Fpn) obj).onLoadClientDataParseStart();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.imd4", "oloclidpast", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th, "hunter " + InterfaceC2323081Fpn.class + ' ' + obj.getClass().getName() + " dispatch fail");
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseEnd() {
        Set<Object> set = this.P0.LIZ.get(InterfaceC2323081Fpn.class);
        if (set != null) {
            for (Object obj : set) {
                if (obj instanceof InterfaceC2323081Fpn) {
                    try {
                        ((InterfaceC2323081Fpn) obj).onLoadRawDataParseEnd();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.imd4", "oloradpaend", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th, "hunter " + InterfaceC2323081Fpn.class + ' ' + obj.getClass().getName() + " dispatch fail");
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseStart() {
        Set<Object> set = this.P0.LIZ.get(InterfaceC2323081Fpn.class);
        if (set != null) {
            for (Object obj : set) {
                if (obj instanceof InterfaceC2323081Fpn) {
                    try {
                        ((InterfaceC2323081Fpn) obj).onLoadRawDataParseStart();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.imd4", "oloradpast", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th, "hunter " + InterfaceC2323081Fpn.class + ' ' + obj.getClass().getName() + " dispatch fail");
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        String messageId;
        String str;
        MessageInfo messageInfo;
        String messageId2;
        String str2;
        MessageInfo messageInfo2;
        super.onAttachedToWindow();
        String str3 = "";
        if (getMImDynamicPatch() != null && this.V) {
            if (this.E) {
                IBulletService iBulletService = this.V0;
                ClientData mClientData = getMClientData();
                if (mClientData == null || (messageInfo2 = mClientData.getMessageInfo()) == null || (messageId2 = messageInfo2.getMessageId()) == null) {
                    messageId2 = "";
                }
                ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
                if (mImDynamicPatch != null && (str2 = mImDynamicPatch.card_type) != null) {
                    str3 = str2;
                }
                iBulletService.LJIIJ(messageId2, str3, "onAttachedToWindow", "onAttachedToWindow走到sendShowToFe", "");
                LJJIII();
            }
            this.E = false;
            return;
        }
        IBulletService iBulletService2 = this.V0;
        ClientData mClientData2 = getMClientData();
        if (mClientData2 == null || (messageInfo = mClientData2.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch2 = getMImDynamicPatch();
        if (mImDynamicPatch2 == null || (str = mImDynamicPatch2.card_type) == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHandleSetup: ");
        sb.append(this.V);
        sb.append(", mImDynamicPatch: ");
        sb.append(getMImDynamicPatch());
        iBulletService2.LJIIJ(messageId, str, "onAttachedToWindow", "isHandleSetup、mImDynamicPatch异常", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onTimingInfoBack(Map<String, Object> map) {
        BusinessLoadLifecycle.DefaultImpls.onTimingInfoBack(this, map);
    }

    @Override // X.InterfaceC1745860vQL
    public void setAsyncInitDuration(long j) {
        this.B = j;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setMBulletLifeCycle(IBulletLifeCycle iBulletLifeCycle) {
        this.I = iBulletLifeCycle;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setMBusinessLoadLifecycle(BusinessLoadLifecycle businessLoadLifecycle) {
        this.H = businessLoadLifecycle;
    }

    public void setMClientData(ClientData clientData) {
        this.F = clientData;
    }

    public void setMHeight(int i) {
        this.D = i;
    }

    public void setMImDynamicPatch(ImDynamicPatch imDynamicPatch) {
        this.G = imDynamicPatch;
    }

    public void setMSampleLoad(boolean z) {
        this.N = z;
    }

    public void setMWidth(int i) {
        this.C = i;
    }

    @Override // X.InterfaceC1745860vQL
    public void setPreloading(boolean z) {
        this.M = z;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setZoom(boolean z) {
        this.L = z;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onContainerIdCallBack(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindEnd(HunterBindParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewStart(HunterCreateViewParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void setBundle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f10439J = str;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setCacheFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.A = str;
    }

    public void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.K = str;
    }

    public final void setMImBulletLoadDurationHelper(C2323011Fpg c2323011Fpg) {
        Intrinsics.checkNotNullParameter(c2323011Fpg, "<set-?>");
        this.w = c2323011Fpg;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setTimestampStartBiz(long j) {
        C2323011Fpg c2323011Fpg = this.w;
        Long lValueOf = Long.valueOf(j);
        c2323011Fpg.a = true;
        c2323011Fpg.LIZLLL(lValueOf, "timestamp_start_business");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
        IMExtKt.LJIJJLI(new ALambdaS575S0200000_50(this, lynxInitDataWrapper, 38), new ALambdaS934S0100000_50(this, 150));
        HashMap<String, Object> map = this.P;
        if (map != null && lynxInitDataWrapper != null) {
            lynxInitDataWrapper.put("preserve_data", map);
        }
    }

    @Override // com.bytedance.ies.hunter.base.HunterContainerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bul.imd4", "com_ss_android_ugc_aweme_im_bullet_IMDynamicContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) throws JSONException {
        String messageId;
        String str;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.E) {
            IBulletService iBulletService = this.V0;
            ClientData mClientData = getMClientData();
            if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
                messageId = "";
            }
            ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
            if (mImDynamicPatch == null || (str = mImDynamicPatch.card_type) == null) {
                str = "";
            }
            iBulletService.LJIIJ(messageId, str, "onAttachedToWindow", "onAttachedToWindow走到sendShowToFe", "");
            LJJIII();
        }
        this.E = false;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams params) {
        String strLIZJ;
        BulletContext bulletContext;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ == HunterLoadParams.HunterLoadStatus.SUCCESS) {
            BulletContainerView bulletContainerView = getBulletContainerView();
            if (bulletContainerView != null && (bulletContext = bulletContainerView.getBulletContext()) != null) {
                bulletContext.getResourceContext();
            }
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1FqA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (Intrinsics.areEqual(this.a.T, IHunterView.LoadType.RELOAD_TEMPLATE.toString()) || Intrinsics.areEqual(this.a.T, IHunterView.LoadType.RELOAD_TEMPLATE_WITH_GLOBALPROPS.toString()) || ((Intrinsics.areEqual(this.a.T, IHunterView.LoadType.CACHE_ON_SHOW.toString()) && this.a.V) || Intrinsics.areEqual(this.a.T, "updateData"))) {
                        this.a.LJJ();
                    }
                }
            });
            IHunterUri hunterUri = getHunterUri();
            String strLIZJ2 = null;
            if (hunterUri != null) {
                strLIZJ = hunterUri.LIZJ("channel");
            } else {
                strLIZJ = null;
            }
            IHunterUri hunterUri2 = getHunterUri();
            if (hunterUri2 != null) {
                strLIZJ2 = hunterUri2.LIZJ("bundle");
            }
            InterfaceC1747610vTA hunter = PlatformAbility.LIZIZ.getHunter();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZJ);
            sb.append('/');
            sb.append(strLIZJ2);
            hunter.LIZLLL(StringBuilderCache.release(sb));
        }
        LJIL();
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams params) throws JSONException {
        String messageId;
        String str;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        IHunterView.LoadType loadType = params.LIZ;
        if (loadType == IHunterView.LoadType.CACHE_ON_SHOW) {
            onAttachedToWindow();
        }
        if (this.f10440O && !this.M) {
            LynxView lynxView = getLynxView();
            if (lynxView != null) {
                lynxView.startLynxRuntime();
            }
            this.f10440O = false;
        }
        this.T = loadType.toString();
        IBulletService iBulletService = this.V0;
        ClientData mClientData = getMClientData();
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch == null || (str = mImDynamicPatch.card_type) == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadType: ");
        sb.append(loadType);
        sb.append(" channel: ");
        sb.append(getChannel());
        sb.append(", bundle: ");
        sb.append(getBundle());
        iBulletService.LJIIJ(messageId, str, "bind", "bind走到onHunterLoadStart", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.fragment.app.Fragment] */
    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams params) {
        FragmentActivity fragmentActivity;
        List<Fragment> fragments;
        Object next;
        String messageId;
        String str;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        this.L0 = this.H0;
        LifecycleOwner lifecycleOwner = this.W;
        Lifecycle lifecycle = null;
        if (lifecycleOwner != null) {
            lifecycle = lifecycleOwner.getLifecycle();
        } else if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                if (supportFragmentManager != null && (fragments = supportFragmentManager.getFragments()) != null) {
                    Iterator it = fragments.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof AbstractC1866010yY8) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ?? r1 = (Fragment) next;
                    if (r1 == 0) {
                        if (fragmentActivity != null) {
                        }
                    } else {
                        fragmentActivity = r1;
                    }
                    lifecycle = fragmentActivity.getLifecycle();
                } else {
                    lifecycle = fragmentActivity.getLifecycle();
                }
            }
        } else {
            getContext();
        }
        this.H0 = lifecycle;
        IBulletService iBulletService = this.V0;
        ClientData mClientData = getMClientData();
        String str2 = "";
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
            str2 = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前lifecycle依赖的对象 cur:");
        sb.append(this.H0);
        sb.append("; pre: ");
        sb.append(this.L0);
        iBulletService.LJIIJ(messageId, str2, "bind", "onHunterBindStart触发", StringBuilderCache.release(sb));
        Lifecycle lifecycle2 = this.H0;
        if (lifecycle2 != null && !Intrinsics.areEqual(lifecycle2, this.L0)) {
            Lifecycle lifecycle3 = this.L0;
            if (lifecycle3 != null) {
                lifecycle3.removeObserver(this);
            }
            Lifecycle lifecycle4 = this.H0;
            if (lifecycle4 != null) {
                lifecycle4.addObserver(this);
            }
            removeOnAttachStateChangeListener(this);
            addOnAttachStateChangeListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012a  */
    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHunterProcessUri(com.bytedance.ies.hunter.base.IHunterUri r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView.onHunterProcessUri(com.bytedance.ies.hunter.base.IHunterUri):void");
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public final void LJIJJLI(String str, JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ("cardPlayStatus", params);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public final void setContainerSizeFlag(int i, int i2) {
        setMWidth(i);
        setMHeight(i2);
        this.z = 1;
    }

    public final boolean LJJII(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4 = null;
        if (map != null) {
            obj = map.get("raw_data_extra");
        } else {
            obj = null;
        }
        if (map2 != null) {
            obj2 = map2.get("raw_data_extra");
        } else {
            obj2 = null;
        }
        if (Intrinsics.areEqual(obj, obj2)) {
            if (map != null) {
                obj3 = map.get("update_data_extra");
            } else {
                obj3 = null;
            }
            if (map2 != null) {
                obj4 = map2.get("update_data_extra");
            }
            if (Intrinsics.areEqual(obj3, obj4)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDynamicContainerView(Context context, String scene) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.v = scene;
        this.w = new C2323011Fpg(scene);
        this.x = new C2323031Fpi(scene);
        this.A = "noCache";
        this.E = true;
        this.f10439J = "";
        this.K = "";
        this.R = "";
        this.S = "";
        this.T = IHunterView.LoadType.LOAD_URI.toString();
        this.P0 = new C2214791BfW();
        this.V0 = IMBulletService.LJIILIIL();
    }

    public final void LJJI(int i, int i2) {
        Set<Object> set = this.P0.LIZ.get(InterfaceC2323081Fpn.class);
        if (set != null) {
            for (Object obj : set) {
                if (obj instanceof InterfaceC2323081Fpn) {
                    try {
                        ((InterfaceC2323081Fpn) obj).onMeasureUpdate(i, i2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.imd4", "inv1meau", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th, "hunter " + InterfaceC2323081Fpn.class + ' ' + obj.getClass().getName() + " dispatch fail");
                    }
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        String messageId;
        MessageInfo messageInfo;
        super.onMeasure(i, i2);
        if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMeasure:messageId:");
            ClientData mClientData = getMClientData();
            if (mClientData != null && (messageInfo = mClientData.getMessageInfo()) != null) {
                messageId = messageInfo.getMessageId();
            } else {
                messageId = null;
            }
            sb.append(messageId);
            sb.append(" width:");
            sb.append(getMeasuredWidth());
            sb.append(" height:");
            sb.append(getMeasuredHeight());
            StringBuilderCache.release(sb);
            setMWidth(getMeasuredWidth());
            setMHeight(getMeasuredHeight());
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1FqC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMDynamicContainerView iMDynamicContainerView = this.a;
                    iMDynamicContainerView.LJJI(iMDynamicContainerView.getMeasuredWidth(), this.a.getMeasuredHeight());
                }
            });
        }
    }

    public final void LJJIIJ(int i, int i2) {
        String messageId;
        int iIntValue;
        Integer num;
        Integer num2;
        Bundle bundle;
        Bundle bundle2;
        MessageInfo messageInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setContainerSize:messageId:");
        ClientData mClientData = getMClientData();
        if (mClientData != null && (messageInfo = mClientData.getMessageInfo()) != null) {
            messageId = messageInfo.getMessageId();
        } else {
            messageId = null;
        }
        sb.append(messageId);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        StringBuilderCache.release(sb);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        int iIntValue2 = 0;
        if (i != -2) {
            if (i != -1) {
                if (i > 0) {
                    layoutParams.width = i;
                } else {
                    layoutParams.width = 0;
                }
            } else {
                layoutParams.width = -2;
                HunterDynamicData hunterDynamicData = this.y;
                if (hunterDynamicData != null && (bundle2 = hunterDynamicData.LJFF) != null) {
                    bundle2.putInt("lynx_preset_width_spec", 0);
                }
            }
        } else {
            ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
            if (mImDynamicPatch != null && (num = mImDynamicPatch.default_width) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            layoutParams.width = iIntValue;
        }
        if (i2 != -2) {
            if (i2 != -1) {
                if (i2 > 0) {
                    layoutParams.height = i2;
                } else {
                    layoutParams.height = 0;
                }
            } else {
                layoutParams.height = -2;
                HunterDynamicData hunterDynamicData2 = this.y;
                if (hunterDynamicData2 != null && (bundle = hunterDynamicData2.LJFF) != null) {
                    bundle.putInt("lynx_preset_height_spec", 0);
                }
            }
        } else {
            ImDynamicPatch mImDynamicPatch2 = getMImDynamicPatch();
            if (mImDynamicPatch2 != null && (num2 = mImDynamicPatch2.default_height) != null) {
                iIntValue2 = num2.intValue();
            }
            layoutParams.width = iIntValue2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    @Override // X.InterfaceC1745860vQL
    public final boolean LJII(ImDynamicPatch imDynamicPatch, ClientData clientData, Map<String, ? extends Object> map) {
        if (Intrinsics.areEqual(imDynamicPatch, getMImDynamicPatch()) && Intrinsics.areEqual(clientData, getMClientData()) && !LJJII(map, this.Q)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1745860vQL
    public final boolean LJIILIIL(ImDynamicPatch imDynamicPatch, ClientData clientData, Map<String, ? extends Object> map) {
        if (Intrinsics.areEqual(imDynamicPatch, getMImDynamicPatch()) && Intrinsics.areEqual(clientData, getMClientData()) && LJJII(map, this.Q)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b1  */
    @Override // X.InterfaceC1745860vQL, com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1745880vQN r31, androidx.lifecycle.LifecycleOwner r32, android.content.Context r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView.LIZIZ(X.0vQN, androidx.lifecycle.LifecycleOwner, android.content.Context):void");
    }
}
