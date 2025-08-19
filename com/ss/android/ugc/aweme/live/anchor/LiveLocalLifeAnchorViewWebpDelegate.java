package com.ss.android.ugc.aweme.live.anchor;

import X.C2211431Ba6;
import X.C2211451Ba8;
import X.C2339811Gbg;
import X.C2341181Gdt;
import X.C2343671Ghu;
import X.C535450KsW;
import X.C857530Xdk;
import X.C944460aZl;
import X.InterfaceC1618650s7A;
import X.InterfaceC2341101Gdl;
import Y.ACListenerS87S0100000_51;
import Y.AConsumerS138S0100000_51;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.anchor.LifeAnchorDynamicIconManager;
import com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeAnchorViewWebpDelegate;
import com.ss.android.ugc.aweme.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveLocalLifeAnchorViewWebpDelegate implements InterfaceC1618650s7A {
    public final Context LIZ;
    public final Bundle LIZIZ;
    public final String LIZJ;
    public final ILivePreviewBusinessBridge LIZLLL;
    public final C944460aZl LJ;
    public InterfaceC2341101Gdl LJFF;
    public final List<View.OnClickListener> LJI;
    public Disposable LJII;

    @Override // X.InterfaceC1618650s7A
    public final View getView() {
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01e0 A[PHI: r5
      0x01e0: PHI (r5v1 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v3 boolean) binds: [B:66:0x01cb, B:68:0x01d1, B:73:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f8 A[LOOP:0: B:79:0x01f2->B:81:0x01f8, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeAnchorViewWebpDelegate.LIZIZ():void");
    }

    @Override // X.InterfaceC1618650s7A
    public final void LIZ(View.OnClickListener onClickListener) {
        ((ArrayList) this.LJI).add(onClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1Gdh] */
    public LiveLocalLifeAnchorViewWebpDelegate(Context context, Bundle params, String uniqueKey, ILivePreviewBusinessBridge iLivePreviewBusinessBridge) {
        C2211451Ba8 c2211451Ba8LJIJ;
        List listListOf;
        C2211451Ba8 c2211451Ba8LJIJ2;
        C2211431Ba6 c2211431Ba6LIZ;
        String strLIZ;
        C2211451Ba8 c2211451Ba8LJIJ3;
        C2211431Ba6 c2211431Ba6LIZ2;
        String strLIZ2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2211431Ba6 c2211431Ba6LIZ3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = context;
        this.LIZIZ = params;
        this.LIZJ = uniqueKey;
        this.LIZLLL = iLivePreviewBusinessBridge;
        C944460aZl c944460aZl = new C944460aZl(context);
        this.LJ = c944460aZl;
        this.LJI = new ArrayList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c944460aZl, new ViewGroup.LayoutParams(-2, -2));
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu != null) {
            c2211451Ba8LJIJ = c2343671Ghu.LJIJ();
        } else {
            c2211451Ba8LJIJ = null;
        }
        String str = "";
        String strLIZIZ = (c2211451Ba8LJIJ == null || (c2211431Ba6LIZ3 = c2211451Ba8LJIJ.LIZ()) == null || (strLIZIZ = c2211431Ba6LIZ3.LIZIZ()) == null) ? "" : strLIZIZ;
        ((SimpleDraweeView) c944460aZl.LIZ(R.id.kd5)).setImageRequest(ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f083349).build());
        if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
            DraweeView draweeView = (DraweeView) c944460aZl.LIZ(R.id.kd5);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLIZIZ);
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c944460aZl, new ACListenerS87S0100000_51(this, 7));
        if (((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).getEnterDebugEnable() && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey)) != null && !liveLocalLifeViewModelLIZ.l) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c944460aZl, new View.OnLongClickListener() { // from class: X.0B7d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC287140B7d.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC287140B7d viewOnLongClickListenerC287140B7d, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ3 = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC287140B7d.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ3);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.an.LiveLocalLifeAnchorViewWebpDelegate$2", "com_ss_android_ugc_aweme_live_anchor_LiveLocalLifeAnchorViewWebpDelegate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC287140B7d.getClass();
                    IPoiLiveDebugService iPoiLiveDebugService = (IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class);
                    LiveLocalLifeAnchorViewWebpDelegate liveLocalLifeAnchorViewWebpDelegate = viewOnLongClickListenerC287140B7d.a;
                    iPoiLiveDebugService.showLiveLifeDebugDialogFragment(liveLocalLifeAnchorViewWebpDelegate.LIZ, liveLocalLifeAnchorViewWebpDelegate.LIZJ);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        c944460aZl.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeAnchorViewWebpDelegate.3
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) throws NumberFormatException {
                ViewGroup viewGroup;
                Observable<Unit> observableObserveVHSelect;
                Observable observableLJ;
                Intrinsics.checkNotNullParameter(v, "v");
                ViewParent parent = v.getParent();
                Disposable disposableSubscribe = null;
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(LiveLocalLifeAnchorViewWebpDelegate.this.LIZJ);
                if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
                    Disposable disposable = LiveLocalLifeAnchorViewWebpDelegate.this.LJII;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    LiveLocalLifeAnchorViewWebpDelegate liveLocalLifeAnchorViewWebpDelegate = LiveLocalLifeAnchorViewWebpDelegate.this;
                    ILivePreviewBusinessBridge iLivePreviewBusinessBridge2 = liveLocalLifeAnchorViewWebpDelegate.LIZLLL;
                    if (iLivePreviewBusinessBridge2 != null && (observableObserveVHSelect = iLivePreviewBusinessBridge2.observeVHSelect()) != null && (observableLJ = RxUtilKt.LJ(observableObserveVHSelect)) != null) {
                        disposableSubscribe = observableLJ.subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(LiveLocalLifeAnchorViewWebpDelegate.this, 203), 34));
                    }
                    liveLocalLifeAnchorViewWebpDelegate.LJII = disposableSubscribe;
                    return;
                }
                LiveLocalLifeAnchorViewWebpDelegate.this.LIZIZ();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                C2339811Gbg c2339811Gbg;
                LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC2341101Gdl interfaceC2341101Gdl = LiveLocalLifeAnchorViewWebpDelegate.this.LJFF;
                if (interfaceC2341101Gdl != null) {
                    interfaceC2341101Gdl.stop();
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(LiveLocalLifeAnchorViewWebpDelegate.this.LIZJ);
                if (liveLocalLifeViewModelLIZ2 != null) {
                    liveLocalLifeViewModelLIZ2.y = null;
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(LiveLocalLifeAnchorViewWebpDelegate.this.LIZJ);
                if (liveLocalLifeViewModelLIZ3 != null && (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ3.f) != null) {
                    liveLocalLifeCardDSLEngine.LIZJ();
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(LiveLocalLifeAnchorViewWebpDelegate.this.LIZJ);
                if (liveLocalLifeViewModelLIZ4 != null && (c2339811Gbg = liveLocalLifeViewModelLIZ4.g) != null) {
                    c2339811Gbg.LIZJ();
                }
                Disposable disposable = LiveLocalLifeAnchorViewWebpDelegate.this.LJII;
                if (disposable != null) {
                    disposable.dispose();
                }
                LiveLocalLifeAnchorViewWebpDelegate.this.LJII = null;
            }
        });
        C2341181Gdt c2341181Gdt = new C2341181Gdt(c944460aZl);
        c2341181Gdt.LIZ.setController(c2341181Gdt);
        this.LJFF = c944460aZl.getController();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null) {
            liveLocalLifeViewModelLIZ2.y = this.LJFF;
        }
        InterfaceC2341101Gdl interfaceC2341101Gdl = this.LJFF;
        if (interfaceC2341101Gdl != 0) {
            C2343671Ghu c2343671Ghu2 = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
            if (!TextUtils.isEmpty((c2343671Ghu2 == null || (c2211451Ba8LJIJ3 = c2343671Ghu2.LJIJ()) == null || (c2211431Ba6LIZ2 = c2211451Ba8LJIJ3.LIZ()) == null || (strLIZ2 = c2211431Ba6LIZ2.LIZ()) == null) ? "" : strLIZ2)) {
                C2343671Ghu c2343671Ghu3 = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                if (c2343671Ghu3 != null && (c2211451Ba8LJIJ2 = c2343671Ghu3.LJIJ()) != null && (c2211431Ba6LIZ = c2211451Ba8LJIJ2.LIZ()) != null && (strLIZ = c2211431Ba6LIZ.LIZ()) != null) {
                    str = strLIZ;
                }
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf("https://p26-life-live.byteimg.com/tos-cn-i-vbpty2kpcb/live_icon_v1.webp~tplv-vbpty2kpcb-image.image");
            }
            interfaceC2341101Gdl.LIZIZ(new C535450KsW(listListOf, uniqueKey) { // from class: X.1Gdh
                public final String LIZIZ;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC535460KsX
                public final <T> T LIZ() {
                    List<String> list;
                    T t2;
                    LifeAnchorDynamicIconManager lifeAnchorDynamicIconManager;
                    List<String> listLIZIZ;
                    Map<String, C2341081Gdj> map;
                    String str2;
                    C2341081Gdj c2341081Gdj;
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(this.LIZIZ);
                    if (liveLocalLifeViewModelLIZ3 != null && (lifeAnchorDynamicIconManager = (LifeAnchorDynamicIconManager) liveLocalLifeViewModelLIZ3.F.getValue()) != null && !C2342311Gfi.LIZJ()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getDynamicIcon => ");
                        sb.append(jCurrentTimeMillis);
                        sb.append(", currRoomReqDynamicIconCount => ");
                        sb.append(lifeAnchorDynamicIconManager.LJ);
                        ALog.d("LifeAnchorDynamicIconManager", StringBuilderCache.release(sb));
                        if (lifeAnchorDynamicIconManager.LJ == 0) {
                            lifeAnchorDynamicIconManager.LJ = 1;
                        } else {
                            C406060FpJ c406060FpJ = lifeAnchorDynamicIconManager.LIZJ;
                            Iterator it = ((ArrayList) lifeAnchorDynamicIconManager.LIZ).iterator();
                            C1484910odS c1484910odSLIZIZ = null;
                            while (it.hasNext()) {
                                C2341141Gdp c2341141Gdp = (C2341141Gdp) it.next();
                                String strLIZ3 = c2341141Gdp.LIZ();
                                C2341161Gdr c2341161GdrLIZJ = c2341141Gdp.LIZJ();
                                if (strLIZ3 != null && c2341161GdrLIZJ != null && c406060FpJ != null && (map = c406060FpJ.LIZ) != null) {
                                    C2341081Gdj c2341081Gdj2 = map.get(strLIZ3);
                                    if (c2341081Gdj2 == null) {
                                        str2 = strLIZ3;
                                        c2341081Gdj2 = new C2341081Gdj(strLIZ3, 0L, 0L, 0, 0);
                                        c2341081Gdj2.LJFF(lifeAnchorDynamicIconManager.LIZ(c2341161GdrLIZJ));
                                        map.put(str2, c2341081Gdj2);
                                    } else {
                                        str2 = strLIZ3;
                                    }
                                    C2341081Gdj c2341081Gdj3 = c2341081Gdj2;
                                    if (c2341081Gdj3 == null) {
                                        continue;
                                    } else {
                                        if (c2341081Gdj3.LIZIZ() < jCurrentTimeMillis) {
                                            c2341081Gdj3.LJFF(lifeAnchorDynamicIconManager.LIZ(c2341161GdrLIZJ));
                                            c2341081Gdj3.LJII(0);
                                            c2341081Gdj3.LJI(0);
                                            c2341081Gdj3.LJ(0L);
                                        }
                                        if (c2341081Gdj3.LIZLLL() < c2341161GdrLIZJ.LIZJ() && c2341081Gdj3.LIZ() < jCurrentTimeMillis) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("maybe atmosphereKey => ");
                                            sb2.append(str2);
                                            sb2.append(", {");
                                            sb2.append(lifeAnchorDynamicIconManager.LIZLLL);
                                            sb2.append(", ");
                                            sb2.append(str2);
                                            sb2.append('}');
                                            ALog.d("LifeAnchorDynamicIconManager", StringBuilderCache.release(sb2));
                                            if (!TextUtils.equals(lifeAnchorDynamicIconManager.LIZLLL, str2)) {
                                                String str3 = lifeAnchorDynamicIconManager.LIZLLL;
                                                if (str3 != null && str3.length() != 0 && (c2341081Gdj = c406060FpJ.LIZ.get(lifeAnchorDynamicIconManager.LIZLLL)) != null && c2341081Gdj.LIZJ() > c2341081Gdj.LIZLLL()) {
                                                    c2341081Gdj.LJII(c2341081Gdj.LIZJ());
                                                }
                                                lifeAnchorDynamicIconManager.LIZLLL = str2;
                                                c2341081Gdj3.LJI(c2341081Gdj3.LIZLLL() + 1);
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                String strLIZ4 = c2341141Gdp.LIZ();
                                                if (strLIZ4 == null) {
                                                    strLIZ4 = "";
                                                }
                                                linkedHashMap.put("coupon_notice_type", strLIZ4);
                                                Map<String, String> mapLIZLLL = c2341141Gdp.LIZLLL();
                                                if (mapLIZLLL != null) {
                                                    linkedHashMap.putAll(mapLIZLLL);
                                                }
                                                C2340401Gcd.LIZ("live_life_icon_notice_show", linkedHashMap, false);
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("currAtmosphereType => ");
                                                sb3.append(lifeAnchorDynamicIconManager.LIZLLL);
                                                sb3.append(", totalPlayedTimes => ");
                                                sb3.append(c2341081Gdj3.LIZLLL());
                                                ALog.d("LifeAnchorDynamicIconManager", StringBuilderCache.release(sb3));
                                            }
                                            c1484910odSLIZIZ = c2341141Gdp.LIZIZ();
                                            if (c1484910odSLIZIZ != null) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            lifeAnchorDynamicIconManager.LIZJ = c406060FpJ;
                            lifeAnchorDynamicIconManager.LIZIZ(c406060FpJ);
                            if (c1484910odSLIZIZ != null && (listLIZIZ = c1484910odSLIZIZ.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                                T t3 = (T) C535450KsW.LIZIZ(listLIZIZ);
                                if (t3 != null) {
                                    return t3;
                                }
                            }
                        }
                        list = this.LIZ;
                        if (list == null) {
                        }
                    } else {
                        list = this.LIZ;
                        if (list == null && (t2 = (T) C535450KsW.LIZIZ(list)) != null) {
                            return t2;
                        }
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    this.LIZIZ = uniqueKey;
                }
            });
        }
    }
}
