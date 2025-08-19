package com.ss.android.ugc.pendant_base.playlet_tab;

import X.AbstractC21647719h2;
import X.C03FV;
import X.C1101980efp;
import X.C1102220egD;
import X.C1126450fJI;
import X.C1129840fOl;
import X.C1132830fTa;
import X.C1132990fTq;
import X.C1133410fUW;
import X.C1133560fUl;
import X.C1133660fUv;
import X.C1133740fV3;
import X.C1133750fV4;
import X.C1133950fVO;
import X.C1133960fVP;
import X.C1690660tzJ;
import X.C565630M0g;
import X.C711510Roo;
import X.C943380aY1;
import X.C943390aY2;
import X.InterfaceC1128020fLp;
import X.InterfaceC1128070fLu;
import X.InterfaceC1133380fUT;
import X.InterfaceC1133400fUV;
import X.InterfaceC1133570fUm;
import X.InterfaceC1133860fVF;
import X.InterfaceC1659530tB6;
import Y.ACListenerS62S0100000_25;
import Y.AObserverS255S0100000_25;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.playlet_tab.PlayletTabPendantComponent;
import com.ss.android.ugc.pendant_base.playlet_tab.network.IPlayletTabNetApi;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletTabPendantComponent extends AbsFeedComponent {
    public static volatile boolean o;
    public static volatile boolean p;
    public static volatile String q;
    public int j;
    public Disposable k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final C1133960fVP f14062m;
    public final C1133950fVO n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletTabPendantComponent";
    }

    public final C1133410fUW LJL() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null && (currentActivity = ActivityStack.getTopActivity()) == null) {
            currentActivity = LJJLIIJ();
        }
        return C711510Roo.LIZ(currentActivity);
    }

    public final void LJJZ() {
        C1133660fUv c1133660fUvLIZ;
        List<String> listLIZLLL;
        C943390aY2 value = C1133560fUl.LJ.getValue();
        if (value != null && (c1133660fUvLIZ = value.LIZ()) != null && (listLIZLLL = c1133660fUvLIZ.LIZLLL()) != null && listLIZLLL.contains("homepage_playlet_click")) {
            LJLJI("tab");
            p = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xilh_onDestroy, ");
        sb.append(C1133560fUl.LIZJ.getValue());
        sb.append(",,activity = ");
        sb.append(AppMonitor.INSTANCE.getCurrentActivity());
        C1129840fOl.LIZ("PlayletTabPendantComponent", StringBuilderCache.release(sb));
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        EventCenter.unregisterJsEventSubscriber("PLAYLET_TASK_PAGE_OPEN", this.f14062m);
        EventCenter.unregisterJsEventSubscriber("PLAYLET_TASK_PAGE_CLOSE", this.n);
        LJLJL("onDestroy");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJLJL("handlePauseP and isTaskPageIsShowing is false");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0fVP] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0fVO] */
    public PlayletTabPendantComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f14062m = new JsEventSubscriber() { // from class: X.0fVP
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1129840fOl.LIZJ("PlayletTabPendantComponent", "receive open js event");
            }
        };
        this.n = new JsEventSubscriber() { // from class: X.0fVO
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1129840fOl.LIZJ("PlayletTabPendantComponent", "receive close js event");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0fUd] */
    public final boolean LJLJJLL(final C1132990fTq c1132990fTq) {
        final ?? r4 = new InterfaceC1133380fUT() { // from class: X.0fUd
            @Override // X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LJ() {
                return null;
            }

            @Override // X.InterfaceC1133320fUN
            public final void LJFF(int i) {
            }

            @Override // X.InterfaceC1133320fUN
            public final void onFailed() {
            }

            @Override // X.InterfaceC1133320fUN
            public final void LIZJ(boolean z) {
                C1133410fUW c1133410fUWLJL;
                C1127330fKi c1127330fKiLJ = C1132830fTa.LJ(c1132990fTq, new ACListenerS62S0100000_25(this, 35), false);
                if (c1127330fKiLJ != null && (c1133410fUWLJL = this.LJL()) != null) {
                    InterfaceC1133990fVS interfaceC1133990fVS = (InterfaceC1133990fVS) c1133410fUWLJL.a.query(InterfaceC1133990fVS.class);
                    if (interfaceC1133990fVS != null) {
                        interfaceC1133990fVS.LJIILJJIL(c1127330fKiLJ);
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                C1133410fUW c1133410fUWLJL2 = this.LJL();
                if (c1133410fUWLJL2 != null) {
                    c1133410fUWLJL2.Yk1(null);
                }
            }
        };
        NormalizedExtendData normalizedExtendDataLIZIZ = C1132830fTa.LIZIZ(c1132990fTq, new ACListenerS62S0100000_25(this, 36), false);
        if (normalizedExtendDataLIZIZ != null) {
            final C1133410fUW c1133410fUWLJL = LJL();
            if (c1133410fUWLJL != null) {
                c1133410fUWLJL.bl1();
                InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) c1133410fUWLJL.a.query(InterfaceC1133860fVF.class);
                if (interfaceC1133860fVF != null) {
                    interfaceC1133860fVF.LLLLZLLLI(normalizedExtendDataLIZIZ, new C1126450fJI() { // from class: X.0fUo
                        public final InterfaceC1133320fUN LIZ = null;
                        public final InterfaceC1133320fUN LIZIZ = null;

                        @Override // X.C1126450fJI, X.InterfaceC1133380fUT
                        public final InterfaceC1133320fUN LIZLLL() {
                            return this.LIZIZ;
                        }

                        @Override // X.C1126450fJI, X.InterfaceC1133380fUT
                        public final InterfaceC1133320fUN LJ() {
                            return this.LIZ;
                        }

                        @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                        public final void onFailed() {
                            c1133410fUWLJL.bl1();
                            InterfaceC1133380fUT interfaceC1133380fUT = r4;
                            if (interfaceC1133380fUT != null) {
                                interfaceC1133380fUT.onFailed();
                            }
                        }

                        @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                        public final void LIZIZ(boolean z) {
                            c1133410fUWLJL.bl1();
                            InterfaceC1133380fUT interfaceC1133380fUT = r4;
                            if (interfaceC1133380fUT != null) {
                                interfaceC1133380fUT.LIZIZ(z);
                            }
                        }

                        @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                        public final void LIZJ(boolean z) {
                            c1133410fUWLJL.bl1();
                            InterfaceC1133380fUT interfaceC1133380fUT = r4;
                            if (interfaceC1133380fUT != null) {
                                interfaceC1133380fUT.LIZJ(z);
                            }
                        }
                    });
                    return true;
                }
                return true;
            }
            return true;
        }
        r4.LIZJ(false);
        return false;
    }

    public final void LJLJL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toInterceptVideoPlay isIntercept = ");
        sb.append(false);
        sb.append(", reason = ");
        sb.append(str);
        C1129840fOl.LIZJ("PlayletTabPendantComponent", StringBuilderCache.release(sb));
        InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "PlayletTabPendantComponent", LJJLIIJ(), false, true, null);
    }

    public final void LJLIL(String str) {
        boolean z;
        C1133660fUv c1133660fUvLIZ;
        List<String> listLIZLLL;
        C1133660fUv c1133660fUvLIZ2;
        C1133750fV4 c1133750fV4LJI;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            GoldBoosterDowngradeImpl.LIZ().handleLuckyDogSchema(str);
            C943390aY2 value = C1133560fUl.LJ.getValue();
            if (value != null && (c1133660fUvLIZ2 = value.LIZ()) != null && (c1133750fV4LJI = c1133660fUvLIZ2.LJI()) != null) {
                C1133740fV3.LIZ("ug_import_click", c1133750fV4LJI);
            }
            C1133410fUW c1133410fUWLJL = LJL();
            if (c1133410fUWLJL != null) {
                c1133410fUWLJL.Yk1(null);
            }
        }
        C943390aY2 value2 = C1133560fUl.LJ.getValue();
        if (value2 != null && (c1133660fUvLIZ = value2.LIZ()) != null && (listLIZLLL = c1133660fUvLIZ.LIZLLL()) != null && listLIZLLL.contains("pendant_click") && !p) {
            LJLJI("pendant");
            p = true;
        }
    }

    public final void LJLJI(String str) {
        if (q != null && Intrinsics.areEqual(q, AccountProxyService.userService().getCurUserId()) && Intrinsics.areEqual(str, "init")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestData is called, from = ");
        sb.append(str);
        C1129840fOl.LIZJ("PlayletTabPendantComponent", StringBuilderCache.release(sb));
        q = AccountProxyService.userService().getCurUserId();
        IPlayletTabNetApi iPlayletTabNetApi = C943380aY1.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("playlet_tab_scene", 1);
        this.k = C943380aY1.LIZ(jSONObject, new ALambdaS909S0100000_25(this, 310), new ALambdaS909S0100000_25(this, 311));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Object objCreateFailure;
        IVideoPendant iVideoPendantLIZIZ;
        C943390aY2 value;
        InterfaceC1133400fUV interfaceC1133400fUVLJJ;
        C1133660fUv c1133660fUvLIZ;
        String from;
        C943390aY2 value2;
        C1133660fUv c1133660fUvLIZ2;
        String strLJ;
        InterfaceC1133570fUm interfaceC1133570fUm;
        C1133660fUv c1133660fUvLIZ3;
        C1132990fTq c1132990fTqLIZJ;
        C1133410fUW c1133410fUWLJL;
        C1132990fTq data;
        C1133660fUv c1133660fUvLIZ4;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        MutableLiveData<C943390aY2> mutableLiveData = C1133560fUl.LJ;
        C943390aY2 value3 = mutableLiveData.getValue();
        String strCurrentShowTab = null;
        if (value3 != null && (c1133660fUvLIZ3 = value3.LIZ()) != null && (c1132990fTqLIZJ = c1133660fUvLIZ3.LIZJ()) != null && c1132990fTqLIZJ.LJ() != null && (c1133410fUWLJL = LJL()) != null) {
            C943390aY2 value4 = mutableLiveData.getValue();
            if (value4 != null && (c1133660fUvLIZ4 = value4.LIZ()) != null) {
                data = c1133660fUvLIZ4.LIZJ();
            } else {
                data = null;
            }
            Intrinsics.checkNotNull(data);
            Intrinsics.checkNotNullParameter(data, "data");
            InterfaceC1133570fUm interfaceC1133570fUm2 = (InterfaceC1133570fUm) c1133410fUWLJL.a.LJJ(InterfaceC1133570fUm.class);
            if (interfaceC1133570fUm2 != null) {
                interfaceC1133570fUm2.LLZLLIL(data);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xilh_handleResumeP, ");
        MutableLiveData<Float> mutableLiveData2 = C1133560fUl.LIZJ;
        sb.append(mutableLiveData2.getValue());
        C1129840fOl.LIZ("PlayletTabPendantComponent", StringBuilderCache.release(sb));
        Float value5 = mutableLiveData2.getValue();
        if (value5 != null) {
            float fFloatValue = value5.floatValue();
            C1133410fUW c1133410fUWLJL2 = LJL();
            if (c1133410fUWLJL2 != null && (interfaceC1133570fUm = (InterfaceC1133570fUm) c1133410fUWLJL2.a.LJJ(InterfaceC1133570fUm.class)) != null) {
                interfaceC1133570fUm.updateProgress(fFloatValue);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleResumeP progress = ");
            sb2.append(fFloatValue);
            C1129840fOl.LIZ("PlayletTabPendantComponent", StringBuilderCache.release(sb2));
        }
        try {
            String strLJIIIIZZ = PlayletTabService.LJJIJIIJI().LJIIIIZZ();
            PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
            if (playletTabLandingParamLJJI != null) {
                from = playletTabLandingParamLJJI.getFrom();
            } else {
                from = null;
            }
            if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0 && Intrinsics.areEqual(new JSONObject(strLJIIIIZZ).optString("task_name"), "ug_playlet_tab") && Intrinsics.areEqual(from, "task_tab") && (value2 = mutableLiveData.getValue()) != null && (c1133660fUvLIZ2 = value2.LIZ()) != null && (strLJ = c1133660fUvLIZ2.LJ()) != null) {
                GoldBoosterDowngradeImpl.LIZ().handleLuckyDogSchema(strLJ);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla28.pla101", "hjuttab", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C1129840fOl.LIZIZ("PlayletTabPendantComponent", "Error parsing extra params");
        }
        if (!AccountProxyService.userService().isLogin() || ((value = C1133560fUl.LJ.getValue()) != null && (c1133660fUvLIZ = value.LIZ()) != null && Intrinsics.areEqual(c1133660fUvLIZ.LJII(), Boolean.TRUE))) {
            C1133410fUW c1133410fUWLJL3 = LJL();
            if (c1133410fUWLJL3 != null) {
                c1133410fUWLJL3.Zk1();
            }
        } else {
            C1133410fUW c1133410fUWLJL4 = LJL();
            if (c1133410fUWLJL4 != null && (interfaceC1133400fUVLJJ = c1133410fUWLJL4.a.LJJ(InterfaceC1133570fUm.class)) != null) {
                interfaceC1133400fUVLJJ.show();
            }
        }
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.hidePendant(false, true);
        }
        LJLJI("init");
        if (LJJLIIJ() instanceof IMainActivity) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            }
            boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab, "homepage_playlet_stream");
            if (!p && zAreEqual) {
                LJJZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        String eventType = this.a.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        C1129840fOl.LIZ("PlayletTabPendantComponent", eventType);
        if (LJJLIIJ() instanceof IMainActivity) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            c565630M0g.getClass();
            C565630M0g.LIZ(fragmentActivityLJJLIIJ).Cl1(LJJLIIJ(), new AObserverS255S0100000_25(this, 13));
        }
        EventCenter.registerJsEventSubscriber("PLAYLET_TASK_PAGE_OPEN", this.f14062m);
        EventCenter.registerJsEventSubscriber("PLAYLET_TASK_PAGE_CLOSE", this.n);
        C1133410fUW c1133410fUWLJL = LJL();
        if (c1133410fUWLJL != null && (mutableLiveData = c1133410fUWLJL.c) != null) {
            mutableLiveData.observe(LJJLIIJ(), new C03FV(new ALambdaS909S0100000_25(this, 307)));
        }
        if (!o) {
            o = true;
            C1129840fOl.LIZ("PlayletTabPendantComponent", "init");
            C1133560fUl.LIZJ.observeForever(new C03FV(new ALambdaS909S0100000_25(this, 308)));
            C1133560fUl.LJ.observeForever(new C03FV(new ALambdaS909S0100000_25(this, 309)));
            Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
            if (obj == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getService not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
                C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj instanceof InterfaceC1128070fLu)) {
                obj = null;
            }
            InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
            if (interfaceC1128070fLu != null) {
                interfaceC1128070fLu.LIZ(new InterfaceC1128020fLp() { // from class: X.0fM2
                    @Override // X.InterfaceC1128020fLp
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1128020fLp
                    public final void onActivityResume(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1128020fLp
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1128020fLp
                    public final void LIZ(C1127460fKv newScene, C1127460fKv c1127460fKv) {
                        Intrinsics.checkNotNullParameter(newScene, "newScene");
                        C1127570fL6 c1127570fL6 = C1127570fL6.LIZLLL;
                        c1127570fL6.getClass();
                        if (C1127470fKw.LIZ(newScene, CollectionsKt___CollectionsKt.toList(C1127570fL6.LJ))) {
                            Object obj2 = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
                            if (obj2 == null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getService not found: ");
                                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
                                C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
                            }
                            if (!(obj2 instanceof InterfaceC1128070fLu)) {
                                obj2 = null;
                            }
                            InterfaceC1128070fLu interfaceC1128070fLu2 = (InterfaceC1128070fLu) obj2;
                            if (interfaceC1128070fLu2 != null) {
                                interfaceC1128070fLu2.LIZIZ(this);
                            }
                            PlayletTabPendantComponent playletTabPendantComponent = this.a;
                            playletTabPendantComponent.getClass();
                            C1129840fOl.LIZ("PlayletTabPendantComponent", "命中场景变化");
                            FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
                            if (floatLayerServiceLJI != null) {
                                floatLayerServiceLJI.LJFF(true, c1127570fL6, AFLambdaS383S0000000_25.get$arr$(645));
                            }
                            playletTabPendantComponent.LJLJI("init");
                        }
                    }
                });
            }
        }
    }
}
