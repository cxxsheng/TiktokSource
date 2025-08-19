package com.bytedance.ies.ugc.aweme.cube.impl;

import X.AbstractC1526910pjC;
import X.C1007370cDE;
import X.C1225040hsJ;
import X.C1509930pHo;
import X.C1516630pSc;
import X.C1526580pif;
import X.C1527070pjS;
import X.C1534090pum;
import X.C1GEU;
import X.C1GEX;
import X.C1GF0;
import X.C1GF2;
import X.C20854016cJ;
import X.C2287981EaH;
import X.C2287991EaI;
import X.C2333101GEf;
import X.C2333131GEi;
import X.C2333291GEy;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.PoiLynxKitSettings;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.LoadType;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.cube.debug.CubeLynxTagView;
import com.bytedance.ies.ugc.aweme.cube.delegate.PoiLynxDelegate;
import com.bytedance.ies.ugc.aweme.cube.delegate.PoiLynxViewClientDelegate;
import com.bytedance.ies.ugc.aweme.cube.delegate.PoiResourceLoaderCallbackDelegate;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.TimingHandler;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "use CubeInstance instead")
/* loaded from: classes47.dex */
public final class PoiLynxKitDelegateImpl implements IPoiLynxKitDelegate {
    public static final /* synthetic */ int LJJIJ = 0;
    public final WeakReference<Context> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public Function0<Unit> LIZLLL;
    public final long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public final long LJIILL;
    public C2333291GEy LJIILLIIL;
    public final C1526580pif LJIIZILJ;
    public final LynxKitView LJIJ;
    public final AtomicReference<DelegateStatus> LJIJI;
    public final PoiLynxViewClientDelegate LJIJJ;
    public final PoiResourceLoaderCallbackDelegate LJIJJLI;
    public ResourceInfo LJIL;
    public final BulletContext LJJ;
    public final CubeContext LJJI;
    public int LJJIFFI;
    public int LJJII;
    public final ViewTreeObserver.OnGlobalLayoutListener LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final C1GEX LJJIIZ;
    public boolean LJJIIZI;

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void addCubeListener(ICubeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final C2333131GEi getCubeTiming() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final boolean isPreloadSuccess() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void load(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1) {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void preload(CubeInternalSchemaModel cubeInternalSchemaModel, LoadType loadType, Function1<? super LynxLoadConfig, Unit> function1) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void removeCubeListener(ICubeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateDataWithGlobalProps(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> data, String str, Map<String, Object> globalProps) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateScreenMetrics(int i, int i2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final C2333291GEy getConfig() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final CubeContext getCubeContext() {
        return this.LJJI;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final ResourceInfo getResourceInfo() {
        return this.LJIL;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final boolean isJsRuntimeReady() {
        return this.LJJIIZI;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final String getContainerID() {
        return this.LJJ.getSessionId();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final CubeConfig getCubeConfig() {
        return this.LJJI.LJIJI;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void onHide() {
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null) {
            lynxKitView.onHide();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void onShow() throws JSONException {
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null) {
            lynxKitView.onShow();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void reload() {
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null) {
            lynxKitView.reload();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final ContextProviderFactory contextProviderFactory() {
        return (ContextProviderFactory) this.LJJIIJ.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final DelegateStatus getDelegateStatus() {
        DelegateStatus delegateStatus = this.LJIJI.get();
        Intrinsics.checkNotNullExpressionValue(delegateStatus, "get(...)");
        return delegateStatus;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final boolean isSyncFlushEnabled() {
        C1526580pif c1526580pif = this.LJIIZILJ;
        if (c1526580pif != null) {
            return c1526580pif.LJIILL;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final View realView() {
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null) {
            return lynxKitView.realView();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final int getAsyncLayoutThreadStrategy() {
        C1527070pjS c1527070pjS;
        Integer num;
        C1526580pif c1526580pif = this.LJIIZILJ;
        if (c1526580pif != null && (c1527070pjS = c1526580pif.LIZ) != null && (num = c1527070pjS.LIZIZ) != null) {
            return num.intValue();
        }
        return ThreadStrategyForRendering.ALL_ON_UI.id();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void syncFlush() {
        LynxView lynxView;
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            lynxView.syncFlush();
            lynxView.requestLayout();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void addTagView() {
        LynxView lynxView;
        String string;
        int i = CubeLynxTagView.a;
        View viewRealView = realView();
        if (viewRealView instanceof LynxView) {
            lynxView = (LynxView) viewRealView;
        } else {
            lynxView = null;
        }
        C1GF0 c1gf0 = new C1GF0();
        LynxEnv.inst().getLynxVersion();
        String str = "unknown";
        ResourceInfo resourceInfo = this.LJIL;
        if (resourceInfo != null && (string = Long.valueOf(resourceInfo.getVersion()).toString()) != null) {
            str = string;
        }
        c1gf0.LIZ = str;
        C20854016cJ.LIZ(lynxView, c1gf0);
    }

    public final JSONObject LIZ() throws JSONException {
        String name;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cube_key", this.LIZIZ);
        Boolean bool = C2333101GEf.LJ.get(this.LJJ.getSessionId());
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        jSONObject.put("is_precreate", C1007370cDE.LIZLLL(bool));
        jSONObject.put("is_preload", C1007370cDE.LIZLLL(C2333101GEf.LJFF.get(this.LJJ.getSessionId())));
        Context context = this.LJJ.getContext();
        if (context != null) {
            name = context.getClass().getName();
        } else {
            name = null;
        }
        jSONObject.put("activity_class", name);
        jSONObject.put("current_thread", C1007370cDE.LIZ());
        jSONObject.put("session_id", this.LJJ.getSessionId());
        return jSONObject;
    }

    public final void LJ() {
        LynxView lynxViewRealView;
        long jLongValue;
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
            Long l = C2333101GEf.LIZLLL.get(this.LJJ.getSessionId());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            extraTimingInfo.mOpenTime = jLongValue;
            Long l2 = C2333101GEf.LIZIZ.get(this.LJJ.getSessionId());
            if (l2 == null) {
                l2 = 0L;
            }
            extraTimingInfo.mContainerInitStart = l2.longValue();
            Long l3 = C2333101GEf.LIZJ.get(this.LJJ.getSessionId());
            if (l3 == null) {
                l3 = 0L;
            }
            extraTimingInfo.mContainerInitEnd = l3.longValue();
            extraTimingInfo.mPrepareTemplateStart = 0L;
            extraTimingInfo.mPrepareTemplateEnd = 0L;
            lynxViewRealView.setExtraTiming(extraTimingInfo);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void destroy() throws JSONException {
        String str;
        ViewTreeObserver viewTreeObserver;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy -> current url = ");
        C2333291GEy c2333291GEy = this.LJIILLIIL;
        if (c2333291GEy != null) {
            str = c2333291GEy.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", current status = ");
        sb.append(this.LJIJI.get());
        sb.append(", lynxView = ");
        sb.append(this.LJIJ);
        sb.append(", cube instance = ");
        sb.append(this);
        ALog.i("Cube", StringBuilderCache.release(sb));
        AtomicReference<DelegateStatus> atomicReference = this.LJIJI;
        DelegateStatus delegateStatus = DelegateStatus.DESTROYED;
        DelegateStatus andSet = atomicReference.getAndSet(delegateStatus);
        Intrinsics.checkNotNullExpressionValue(andSet, "getAndSet(...)");
        DelegateStatus delegateStatus2 = andSet;
        if (delegateStatus2 == delegateStatus) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Wrong status ");
            sb2.append(delegateStatus2);
            LIZIZ(false, delegateStatus2, StringBuilderCache.release(sb2));
            return;
        }
        EventBusWrapper.unregister(this);
        View viewRealView = realView();
        if (viewRealView != null && (viewTreeObserver = viewRealView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJJIII);
        }
        this.LJIL = null;
        this.LJIJJLI.getDelegates().clear();
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null) {
            C1534090pum.LIZ.remove(lynxKitView);
            IKitViewService.DefaultImpls.destroy$default(lynxKitView, false, 1, null);
        }
        LIZIZ(true, delegateStatus2, null);
        String sessionId = this.LJJ.getSessionId();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2333101GEf.LIZ.remove(sessionId);
        ConcurrentHashMap<String, Long> concurrentHashMap = C2333101GEf.LIZIZ;
        concurrentHashMap.remove(sessionId);
        concurrentHashMap.remove(sessionId);
        C2333101GEf.LIZLLL.remove(sessionId);
        if (!CubeSettings.LIZ()) {
            this.LJIJJ.getDelegates().clear();
            C1509930pHo.LIZ(this.LJJ.getSessionId()).removeAll();
            C1509930pHo.LIZJ(this.LJJ.getSessionId());
            BulletContextManager.Companion.getInstance().removeContext(this.LJJ);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void load() throws Throwable {
        String str;
        C2333291GEy c2333291GEy = this.LJIILLIIL;
        if (c2333291GEy != null) {
            str = c2333291GEy.LIZ;
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load -> current url = ");
        sb.append(str);
        sb.append(", current status = ");
        sb.append(this.LJIJI.get());
        sb.append(", lynxView = ");
        sb.append(this.LJIJ);
        sb.append(", cube instance = ");
        sb.append(this);
        ALog.i("Cube", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            AtomicReference<DelegateStatus> atomicReference = this.LJIJI;
            DelegateStatus delegateStatus = DelegateStatus.INIT;
            DelegateStatus delegateStatus2 = DelegateStatus.LOADING;
            while (!atomicReference.compareAndSet(delegateStatus, delegateStatus2)) {
                if (atomicReference.get() != delegateStatus) {
                    this.LJI = System.currentTimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Wrong status ");
                    sb2.append(this.LJIJI.get());
                    LIZJ(false, new CubeLynxError(-1, StringBuilderCache.release(sb2), null));
                    return;
                }
            }
            this.LJFF = System.currentTimeMillis();
            LynxKitView lynxKitView = this.LJIJ;
            if (lynxKitView != null) {
                lynxKitView.load(str, this.LJJIIZ);
                return;
            }
            return;
        }
        this.LJI = System.currentTimeMillis();
        LIZJ(false, new CubeLynxError(-1, "url is null or empty", null));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void setConfig(C2333291GEy c2333291GEy) {
        this.LJIILLIIL = c2333291GEy;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void setOnSizeChangedListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void addLynxViewClient(IPoiLynxViewClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LJIJJ.getDelegates().add(client);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void addResourceLoaderCallback(IPoiResourceLoaderCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LJIJJLI.getDelegates().add(cb);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBulletBroadCastEvent(C1225040hsJ broadCastEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        sendEvent(broadCastEvent.LIZ, broadCastEvent.LIZIZ);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final LynxBaseUI findLynxUIById(String id) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findUIByIdSelector(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final View findViewByIdSelector(String id) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findViewByIdSelector(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void layoutLynxUI(String id) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            lynxBaseUIFindUIByIdSelector.layout();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void measureLynxUI(String id) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            lynxBaseUIFindUIByIdSelector.measure();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void reloadTemplate(Map<String, ? extends Object> data) {
        LynxView lynxViewRealView;
        Intrinsics.checkNotNullParameter(data, "data");
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            lynxViewRealView.reloadTemplate(TemplateData.fromMap(data));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void resetData(Map<String, ? extends Object> data) {
        LynxView lynxViewRealView;
        Intrinsics.checkNotNullParameter(data, "data");
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            lynxViewRealView.resetData(TemplateData.fromMap(data));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1GF2, java.lang.Object] */
    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final IPoiLynxKitDelegate config(Function1<? super C1GF2, Unit> block) throws JSONException {
        String str;
        String str2;
        LynxView lynxViewRealView;
        AbstractC1526910pjC delegate;
        PoiLynxDelegate poiLynxDelegate;
        String str3;
        Intrinsics.checkNotNullParameter(block, "block");
        this.LJIIJ = System.currentTimeMillis();
        ?? r1 = new Object() { // from class: X.1GF2
        };
        block.invoke(r1);
        this.LJIILLIIL = new C2333291GEy(r1);
        if (this.LJIJI.get() != DelegateStatus.DESTROYED && this.LJIJI.get() != DelegateStatus.FAIL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll((Map) PoiLynxKitSettings.LIZ.getValue());
            linkedHashMap.put("containerID", this.LJJ.getSessionId());
            C2333291GEy c2333291GEy = this.LJIILLIIL;
            if (c2333291GEy != null && (str3 = c2333291GEy.LIZ) != null) {
                JSONObject jSONObject = new JSONObject();
                Uri uri = Uri.parse(str3);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str4 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str4);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    jSONObject.put(str4, queryParameter);
                }
                linkedHashMap.put("queryItems", jSONObject);
                if (uri.getBooleanQueryParameter("need_loc_permission_prop", false)) {
                    linkedHashMap.put("location_permission", Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled()));
                }
                ((ContextProviderFactory) this.LJJIIJ.getValue()).registerHolder(Uri.class, uri);
            }
            LynxKitView lynxKitView = this.LJIJ;
            String str5 = null;
            if (lynxKitView != null && (delegate = lynxKitView.getDelegate()) != null && (delegate instanceof PoiLynxDelegate) && (poiLynxDelegate = (PoiLynxDelegate) delegate) != null) {
                poiLynxDelegate.putCustomGlobalProps(linkedHashMap);
            }
            LynxKitView lynxKitView2 = this.LJIJ;
            if (lynxKitView2 != null && (lynxViewRealView = lynxKitView2.realView()) != null) {
                lynxViewRealView.updateGlobalProps(linkedHashMap);
                str = ProfileManager.VERSION;
                str2 = null;
            } else {
                str = "0";
                str2 = "lynx view is null";
            }
            C2333291GEy c2333291GEy2 = this.LJIILLIIL;
            if (c2333291GEy2 != null) {
                str5 = c2333291GEy2.LIZ;
            }
            String str6 = this.LIZJ;
            JSONObject jSONObjectLIZ = LIZ();
            jSONObjectLIZ.put("status", str);
            if (str2 != null) {
                jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, str2);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data_size", linkedHashMap.size());
            jSONObject2.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
            PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, str5, jSONObject2, jSONObjectLIZ, str6);
            poiLynxKitReportInfo.setEventName("cube_instance_update_global_props");
            C1GEU.LIZIZ(poiLynxKitReportInfo);
            this.LJIIJJI = System.currentTimeMillis();
            return this;
        }
        this.LJIIJJI = System.currentTimeMillis();
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void sendEvent(String eventName, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        WritableMap writableMapLIZIZ = C1516630pSc.LIZIZ(jSONObject);
        LynxKitView lynxKitView = this.LJIJ;
        if (lynxKitView != null) {
            lynxKitView.sendEvent(eventName, writableMapLIZIZ);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void hitTestV2(String id, MotionEvent ev) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            ((C2287991EaI) this.LJJIIJZLJL.getValue()).LIZ(ev, lynxBaseUIFindUIByIdSelector);
        }
    }

    public final void LIZJ(boolean z, CubeLynxError cubeLynxError) throws JSONException {
        String str;
        String str2 = this.LIZJ;
        C2333291GEy c2333291GEy = this.LJIILLIIL;
        if (c2333291GEy != null) {
            str = c2333291GEy.LIZ;
        } else {
            str = null;
        }
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
        if (cubeLynxError != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, cubeLynxError.getErrorMsg());
        }
        jSONObjectLIZ.put("res_memory", C1007370cDE.LIZLLL(Boolean.valueOf(this.LJJ.getResourceContext().LIZLLL)));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", this.LJI - this.LJFF);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, str, jSONObject, jSONObjectLIZ, str2);
        poiLynxKitReportInfo.setEventName("cube_instance_load_url");
        C1GEU.LIZIZ(poiLynxKitReportInfo);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void hitTest(String id, MotionEvent ev) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() != 1) {
            return;
        }
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null || (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) == null || !lynxBaseUIFindUIByIdSelector.containsPoint(ev.getX(), ev.getY())) {
            return;
        }
        C2287981EaH.LIZ(lynxBaseUIFindUIByIdSelector.hitTest(ev.getX(), ev.getY()));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateGlobalProps(Map<String, ? extends Object> data, CubeInternalSchemaModel cubeInternalSchemaModel) throws JSONException {
        String str;
        String schema;
        String strRelease;
        long jCurrentTimeMillis;
        String schema2;
        LynxView lynxViewRealView;
        AbstractC1526910pjC delegate;
        PoiLynxDelegate poiLynxDelegate;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGlobalProps -> current url = ");
        C2333291GEy c2333291GEy = this.LJIILLIIL;
        String str2 = null;
        if (c2333291GEy != null) {
            str = c2333291GEy.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", current status = ");
        sb.append(this.LJIJI.get());
        sb.append(", new url = ");
        if (cubeInternalSchemaModel != null) {
            schema = cubeInternalSchemaModel.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        sb.append(", lynxView = ");
        sb.append(this.LJIJ);
        sb.append(", cube instance = ");
        sb.append(this);
        ALog.i("Cube", StringBuilderCache.release(sb));
        boolean z = false;
        if (this.LJIJI.get() != DelegateStatus.DESTROYED && this.LJIJI.get() != DelegateStatus.FAIL) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (cubeInternalSchemaModel == null || (schema2 = cubeInternalSchemaModel.getSchema()) == null) {
                C2333291GEy c2333291GEy2 = this.LJIILLIIL;
                if (c2333291GEy2 != null) {
                    schema2 = c2333291GEy2.LIZ;
                } else {
                    schema2 = null;
                }
            }
            C2333291GEy c2333291GEy3 = this.LJIILLIIL;
            if (c2333291GEy3 != null) {
                c2333291GEy3.LIZ = schema2;
            }
            LynxKitView lynxKitView = this.LJIJ;
            if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll((Map) PoiLynxKitSettings.LIZ.getValue());
                linkedHashMap.put("containerID", this.LJJ.getSessionId());
                if (schema2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    Uri uri = Uri.parse(schema2);
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    for (String str3 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str3);
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        jSONObject.put(str3, queryParameter);
                    }
                    linkedHashMap.put("queryItems", jSONObject);
                    if (uri.getBooleanQueryParameter("need_loc_permission_prop", false)) {
                        linkedHashMap.put("location_permission", Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled()));
                    }
                }
                linkedHashMap.putAll(data);
                LynxKitView lynxKitView2 = this.LJIJ;
                if (lynxKitView2 != null && (delegate = lynxKitView2.getDelegate()) != null && (delegate instanceof PoiLynxDelegate) && (poiLynxDelegate = (PoiLynxDelegate) delegate) != null) {
                    poiLynxDelegate.putCustomGlobalProps(linkedHashMap);
                }
                lynxViewRealView.updateGlobalProps(linkedHashMap);
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            z = true;
            strRelease = null;
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Wrong status ");
            sb2.append(this.LJIJI.get());
            strRelease = StringBuilderCache.release(sb2);
            jCurrentTimeMillis = 0;
        }
        C2333291GEy c2333291GEy4 = this.LJIILLIIL;
        if (c2333291GEy4 != null) {
            str2 = c2333291GEy4.LIZ;
        }
        String str4 = this.LIZJ;
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
        if (strRelease != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, strRelease);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data_size", data.size());
        jSONObject2.put("duration", jCurrentTimeMillis);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, str2, jSONObject2, jSONObjectLIZ, str4);
        poiLynxKitReportInfo.setEventName("cube_instance_update_global_props");
        C1GEU.LIZIZ(poiLynxKitReportInfo);
    }

    public final void LIZIZ(boolean z, DelegateStatus delegateStatus, String str) throws JSONException {
        String str2;
        C2333291GEy c2333291GEy = this.LJIILLIIL;
        if (c2333291GEy != null) {
            str2 = c2333291GEy.LIZ;
        } else {
            str2 = null;
        }
        String str3 = this.LIZJ;
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
        jSONObjectLIZ.put("pre_status", delegateStatus.name());
        jSONObjectLIZ.put("is_used", C1007370cDE.LIZLLL(C2333101GEf.LJI.get(this.LJJ.getSessionId())));
        if (str != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stay_duration", System.currentTimeMillis() - this.LJFF);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, str2, jSONObject, jSONObjectLIZ, str3);
        poiLynxKitReportInfo.setEventName("cube_instance_exit");
        C1GEU.LIZIZ(poiLynxKitReportInfo);
    }

    public final void LIZLLL(boolean z, ResourceInfo resourceInfo, Throwable th) throws JSONException {
        File file;
        String lowerCase;
        String str;
        String extension;
        String filePath;
        String str2 = null;
        if (resourceInfo != null && (filePath = resourceInfo.getFilePath()) != null && (!StringsKt__StringsKt.isBlank(filePath))) {
            file = new File(filePath);
        } else {
            file = null;
        }
        String str3 = this.LIZJ;
        C2333291GEy c2333291GEy = this.LJIILLIIL;
        if (c2333291GEy != null) {
            str2 = c2333291GEy.LIZ;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", this.LJIIL);
        if (file != null) {
            LoaderUtil.INSTANCE.getClass();
            jSONObject.put("res_size", LoaderUtil.LIZJ(file));
        }
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
        if (resourceInfo != null) {
            jSONObjectLIZ.put("res_url", resourceInfo.getFilePath());
            jSONObjectLIZ.put("res_version", String.valueOf(resourceInfo.getVersion()));
            if (file != null && (extension = FilesKt__UtilsKt.getExtension(file)) != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = extension.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = "unknown";
            }
            jSONObjectLIZ.put("res_type", lowerCase);
            if (resourceInfo.isFromMemory()) {
                str = "memory";
            } else if (resourceInfo.isCache()) {
                str = "disk";
            } else {
                str = "remote";
            }
            jSONObjectLIZ.put("type", str);
            String statisticFrom = resourceInfo.getStatisticFrom();
            if (Intrinsics.areEqual(statisticFrom, "gecko") || Intrinsics.areEqual(statisticFrom, "geckoUpdate")) {
                jSONObjectLIZ.put("gecko_sdk_version", resourceInfo.getSdkVersion());
            }
        }
        if (th != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, th.getMessage());
        }
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, str2, jSONObject, jSONObjectLIZ, str3);
        poiLynxKitReportInfo.setEventName("cube_instance_resource_fetch");
        C1GEU.LIZIZ(poiLynxKitReportInfo);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateData(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> data, String str) throws JSONException {
        String str2;
        Object objCreateFailure;
        String message;
        boolean z;
        LynxKitView lynxKitView;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData -> current url = ");
        C2333291GEy c2333291GEy = this.LJIILLIIL;
        String str3 = null;
        if (c2333291GEy != null) {
            str2 = c2333291GEy.LIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", current status = ");
        sb.append(this.LJIJI.get());
        sb.append(", lynxView = ");
        sb.append(this.LJIJ);
        sb.append(", cube instance = ");
        sb.append(this);
        ALog.i("Cube", StringBuilderCache.release(sb));
        Ref.LongRef longRef = new Ref.LongRef();
        if (this.LJIJI.get() != DelegateStatus.DESTROYED && this.LJIJI.get() != DelegateStatus.FAIL) {
            try {
                lynxKitView = this.LJIJ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.im.poi155", "ud", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (lynxKitView != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                lynxKitView.updateData(data);
                longRef.element = System.currentTimeMillis() - jCurrentTimeMillis;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALog.e("Cube", "updateData error", thM1869exceptionOrNullimpl);
                    message = thM1869exceptionOrNullimpl.getMessage();
                } else {
                    message = null;
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    z = true;
                    message = null;
                } else {
                    z = false;
                }
                C2333291GEy c2333291GEy2 = this.LJIILLIIL;
                if (c2333291GEy2 != null) {
                    str3 = c2333291GEy2.LIZ;
                }
                String str4 = this.LIZJ;
                JSONObject jSONObjectLIZ = LIZ();
                jSONObjectLIZ.put("status", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
                if (message != null) {
                    jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, message);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data_size", data.size());
                jSONObject.put("duration", longRef.element);
                PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, str3, jSONObject, jSONObjectLIZ, str4);
                poiLynxKitReportInfo.setEventName("cube_instance_update_data");
                C1GEU.LIZIZ(poiLynxKitReportInfo);
                return;
            }
            throw new IllegalStateException("lynx kit view is null");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Wrong status ");
        sb2.append(this.LJIJI.get());
        StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0125  */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1GEX] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PoiLynxKitDelegateImpl(java.lang.ref.WeakReference r15, java.lang.String r16, java.lang.String r17, kotlin.jvm.functions.Function1 r18) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.cube.impl.PoiLynxKitDelegateImpl.<init>(java.lang.ref.WeakReference, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
