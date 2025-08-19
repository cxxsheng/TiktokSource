package com.ss.android.ugc.aweme.specact.xtab.container;

import X.C0UMW;
import X.C1157360g79;
import X.C14YD;
import X.C14YE;
import X.C14YH;
import X.C1993107kc;
import X.C1FO0;
import X.C1FO2;
import X.C1FO3;
import X.C1FO8;
import X.C2310121FNv;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS36S0100000_50;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper;
import com.ss.android.ugc.aweme.campaign_impl.FlowerRouterOpenHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy;
import com.ss.android.ugc.aweme.specact.xtab.XTabUgServiceImpl;
import com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.ug.xtab.IXTabUgService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.SoftReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FlowerBulletCampaignView extends C2310121FNv {
    public final String f;
    public final boolean g;
    public boolean h;
    public final AtomicBoolean i;
    public SoftReference<FragmentActivity> j;
    public FrameLayout k;
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12749m;
    public final AtomicBoolean n;
    public String o;
    public String p;
    public int q;
    public String r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12750t;
    public final Lazy u;
    public final Function0<Unit> v;
    public final C1FO0 w;
    public final Lazy x;
    public boolean y;
    public IMotionDetector z;

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final void LJIIJ() {
        this.h = true;
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final AtomicBoolean LIZIZ() {
        return this.i;
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final BulletContainerView LJIIZILJ() {
        return this.c;
    }

    public final String LJJII() {
        return this.b.getCurrentTabName();
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final void LIZ() {
        IXTabUgService iXTabUgServiceLIZJ;
        CampaignLogger.INSTANCE.d("FlowerXtabView", LJIJ("clearOOMTimeRecord"));
        if (this.f12749m) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXTabUgService.class, false);
            if (serviceFromMap != null) {
                iXTabUgServiceLIZJ = (IXTabUgService) serviceFromMap;
            } else {
                iXTabUgServiceLIZJ = XTabUgServiceImpl.LIZJ();
            }
            iXTabUgServiceLIZJ.LIZ();
        }
    }

    @Override // X.InterfaceC2310091FNs
    public final void LJIIJJI() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("FlowerXtabView", LJIJ("onPageHide"));
        LJJIIZ(false);
        XTabPageDowngradeDetector xTabPageDowngradeDetector = (XTabPageDowngradeDetector) this.f12750t.getValue();
        xTabPageDowngradeDetector.getClass();
        campaignLogger.d("XTab_Campaign_Downgrade", "onPageHide");
        xTabPageDowngradeDetector.LIZIZ = false;
        CampaignPageReleaseStrategy.SceneConfig sceneConfig = (CampaignPageReleaseStrategy.SceneConfig) xTabPageDowngradeDetector.LJ.getValue();
        if (sceneConfig != null && sceneConfig.getReleaseStrategy() == 2) {
            campaignLogger.i("XTab_Campaign_Downgrade", "start observe memory level");
            CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
            CampaignPageReleaseMemoryMonitor.LIZ((C14YD) xTabPageDowngradeDetector.LIZLLL.getValue());
        }
        xTabPageDowngradeDetector.LIZ();
        this.e = false;
        LJJ();
    }

    public final void LJJ() {
        try {
            IMotionDetector iMotionDetector = this.z;
            if (iMotionDetector != null) {
                iMotionDetector.stop();
            }
            this.z = null;
            CampaignLogger.INSTANCE.d("FlowerXtabView", LJIJ("destroyShakeListener success"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.xt.con.flo6", "desshalis", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroyShakeListener error = ");
            sb.append(e.getMessage());
            campaignLogger.e("FlowerXtabView", LJIJ(StringBuilderCache.release(sb)));
        }
    }

    @Override // X.InterfaceC2310091FNs
    public final void onDestroy() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("FlowerXtabView", LJIJ("onDestroy"));
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        this.c = null;
        XTabPageDowngradeDetector xTabPageDowngradeDetector = (XTabPageDowngradeDetector) this.f12750t.getValue();
        xTabPageDowngradeDetector.getClass();
        campaignLogger.i("XTab_Campaign_Downgrade", "xtab detector release");
        CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
        CampaignPageReleaseMemoryMonitor.LJFF((C14YD) xTabPageDowngradeDetector.LIZLLL.getValue());
        Object listener = this.u.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<Function2<String, Boolean, Unit>> list = C1993107kc.LIZ;
        synchronized (list) {
            ((ArrayList) list).remove(listener);
        }
        LJJ();
    }

    public final void LJJI() {
        String str;
        CampaignLogger.INSTANCE.d("FlowerXtabView", LJIJ("ensureInitFlowerView START"));
        DmtStatusView dmtStatusView = this.l;
        int i = 0;
        if (dmtStatusView != null) {
            dmtStatusView.setStatus(0);
        }
        try {
            ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
            if (iLuckyDogServiceProviderLJIILJJIL != null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                iLuckyDogServiceProviderLJIILJJIL.LJIILIIL((Application) applicationContext, null, "FlowerXtabView");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.xt.con.flo6", "ensdogsdkin", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("FlowerXtabView", "Exception when init dog sdk " + e);
        }
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIILLIIL(LJJII(), "start", null, null, "bullet");
        String str2 = this.a;
        if (str2 != null) {
            final String redirectSchema = C1157360g79.LIZ().getRedirectSchema(str2);
            ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL2 = LuckyDogServiceProviderImpl.LJIILJJIL();
            if (iLuckyDogServiceProviderLJIILJJIL2 != null) {
                iLuckyDogServiceProviderLJIILJJIL2.LJFF(LJJIII(redirectSchema), this.f);
            }
            if (redirectSchema != null) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FO1
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 387
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1FO1.run():void");
                    }
                });
            } else {
                DmtStatusView dmtStatusView2 = this.l;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.setStatus(2);
                }
                CampaignLogger.INSTANCE.e("FlowerXtabView", "get real schema error");
                LJJIIJZLJL("get real schema error");
            }
            int i2 = 1;
            if (StringExtKt.isNotNullOrEmpty(redirectSchema) && !Intrinsics.areEqual(redirectSchema, str2)) {
                i = 1;
            }
            if (redirectSchema == null) {
                i2 = -1;
            } else {
                if (Intrinsics.areEqual(redirectSchema, str2)) {
                    i2 = -2;
                }
                str = redirectSchema;
                C1FO2.LIZ(i, i2, str2, str, LJJIII(redirectSchema));
                return;
            }
            if (redirectSchema == null) {
                str = "";
            } else {
                str = redirectSchema;
            }
            C1FO2.LIZ(i, i2, str2, str, LJJIII(redirectSchema));
            return;
        }
        CampaignLogger.INSTANCE.w("FlowerXtabView", "schema is null");
        LJJIIJZLJL("schema is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ca A[PHI: r9
      0x00ca: PHI (r9v7 java.lang.String) = (r9v5 java.lang.String), (r9v3 java.lang.String) binds: [B:27:0x00f4, B:23:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c9  */
    @Override // X.InterfaceC2310091FNs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView.LJIILLIIL():void");
    }

    public final void LJJIIJZLJL(String str) {
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIILLIIL(LJJII(), "failed", str, null, null);
        FrameTabReporter.LJII(LJJII(), "failed", str, "", null);
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final void k1(String newSchema) {
        Intrinsics.checkNotNullParameter(newSchema, "newSchema");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSchema:");
        sb.append(newSchema);
        campaignLogger.i("FlowerXtabView", LJIJ(StringBuilderCache.release(sb)));
        this.a = newSchema;
    }

    public static String LJJIII(String str) {
        Object objCreateFailure;
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                if (uri == null || (objCreateFailure = uri.getQueryParameter("ug_activity_id")) == null) {
                    objCreateFailure = "";
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.xt.con.flo6", "gugacidfsc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CampaignLogger.INSTANCE.w("FlowerXtabView", "getUgActivityIdFromSchema cause ex:" + thM1869exceptionOrNullimpl);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            String str2 = (String) objCreateFailure;
            if (str2 != null) {
                return str2;
            }
        }
        CampaignLogger.INSTANCE.w("FlowerXtabView", "getUgActivityIdFromSchema schema is null");
        return "";
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final void LJI(String from) {
        int releaseStrategy;
        CampaignPageReleaseStrategy.SceneConfig nativeCall;
        Intrinsics.checkNotNullParameter(from, "from");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyDowngradeForce from ");
        sb.append(from);
        campaignLogger.i("FlowerXtabView", LJIJ(StringBuilderCache.release(sb)));
        this.p = "native_call";
        CampaignPageReleaseStrategy.XTabSceneList xTabSceneList = CampaignPageReleaseStrategy.LIZJ().getXTabSceneList();
        int iIntValue = 0;
        if (xTabSceneList != null && (nativeCall = xTabSceneList.getNativeCall()) != null) {
            releaseStrategy = nativeCall.getReleaseStrategy();
        } else {
            releaseStrategy = 0;
        }
        this.q = releaseStrategy;
        String strLIZ = CampaignPageReleaseStrategy.LIZ(from);
        this.r = strLIZ;
        Integer numLIZIZ = CampaignPageReleaseStrategy.LIZIZ(strLIZ);
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        }
        this.s = iIntValue;
        LJIL(XTabPageDowngradeDetector.State.DOWNGRADE);
    }

    @Override // X.InterfaceC2310091FNs
    public final boolean LJIILIIL(boolean z) {
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            if (bulletContainerView.hasKitView() && !z) {
                CampaignLogger.INSTANCE.i("FlowerXtabView", LJIJ("refreshPage. send event"));
                this.v.invoke();
                return true;
            }
            CampaignLogger.INSTANCE.i("FlowerXtabView", LJIJ("refreshPage. reLoadUri"));
            bulletContainerView.reLoadUri();
            C1FO3.LIZ(this.d);
            return true;
        }
        CampaignLogger.INSTANCE.w("FlowerXtabView", LJIJ("refreshPage failed. try rebuild campaignView"));
        LJJI();
        return false;
    }

    public final void LJJIIZ(boolean z) {
        if (this.c != null && this.n.compareAndSet(true, true)) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPageVisibilityChangeEvent. visible:");
            sb.append(z);
            campaignLogger.d("FlowerXtabView", LJIJ(StringBuilderCache.release(sb)));
            if (z) {
                BulletContainerView bulletContainerView = this.c;
                if (bulletContainerView != null) {
                    bulletContainerView.onEnterForeground();
                    return;
                }
                return;
            }
            BulletContainerView bulletContainerView2 = this.c;
            if (bulletContainerView2 == null) {
                return;
            }
            bulletContainerView2.onEnterBackground();
            return;
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendPageVisibilityChangeEvent ignore. isLoadSuccess: ");
        sb2.append(this.n.get());
        sb2.append(", bulletContainerView: ");
        sb2.append(this.c);
        campaignLogger2.w("FlowerXtabView", LJIJ(StringBuilderCache.release(sb2)));
    }

    public final void LJIL(XTabPageDowngradeDetector.State state) {
        if (C0UMW.LIZ[state.ordinal()] == 1) {
            IFlowerRouterOpenHelper iFlowerRouterOpenHelperLJ = FlowerRouterOpenHelper.LJ();
            if (iFlowerRouterOpenHelperLJ != null) {
                String str = this.o;
                if (str == null) {
                    str = "";
                }
                if (iFlowerRouterOpenHelperLJ.isLuckyDogSchema(str)) {
                    CampaignLogger.INSTANCE.d("FlowerXtabView", "luckyDogSchema, do not recycle memory");
                    return;
                }
            }
            Npth.addTag("ug_activity_downgrade", "true");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.w("FlowerXtabView", LJIJ("applyDowngrade. downgrade VALID"));
            BulletContainerView bulletContainerView = this.c;
            if (bulletContainerView != null) {
                if (bulletContainerView.hasKitView()) {
                    bulletContainerView.removeKitView();
                    String actId = this.d;
                    String scene = this.p;
                    int i = this.q;
                    String memLevel = this.r;
                    int i2 = this.s;
                    Intrinsics.checkNotNullParameter(actId, "actId");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(memLevel, "memLevel");
                    CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
                    C14YH c14yhLIZJ = CampaignPageReleaseMemoryMonitor.LIZJ();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("act_id", actId);
                    eventMapBuilderNewBuilder.appendParam("page_type", "xtab");
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
                    eventMapBuilderNewBuilder.appendParam("strategy", i);
                    eventMapBuilderNewBuilder.appendParam("mem_level", memLevel);
                    eventMapBuilderNewBuilder.appendParam("mem_threshold", i2);
                    eventMapBuilderNewBuilder.appendParam("total_mem_java", c14yhLIZJ.LIZ);
                    eventMapBuilderNewBuilder.appendParam("avail_mem_java", c14yhLIZJ.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("total_mem_sys", c14yhLIZJ.LIZJ);
                    eventMapBuilderNewBuilder.appendParam("avail_mem_sys", c14yhLIZJ.LIZLLL);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("campaign_page_downgrade", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.common.CampaignPageDowngradeMobHelper", "com.ss.android.ugc.aweme.specact.common.CampaignPageDowngradeMobHelper", "mobDowngradeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "0");
                    C14YE.LIZ(this.q, this.p, this.r, "xTab");
                    campaignLogger.d("FlowerXtabView", LJIJ("applyDowngrade. remove kitView success"));
                    return;
                }
                campaignLogger.d("FlowerXtabView", LJIJ("applyDowngrade. kitView is not exist. needn't remove"));
                return;
            }
            return;
        }
        CampaignLogger.INSTANCE.i("FlowerXtabView", LJIJ("applyDowngrade. INVALID"));
        Npth.addTag("ug_activity_downgrade", "false");
        LJIJJ();
    }

    @Override // X.InterfaceC2310091FNs
    public final View LJIILL(FragmentActivity activity, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        CampaignLogger.INSTANCE.d("FlowerXtabView", LJIJ("onCreateView"));
        this.j = new SoftReference<>(activity);
        this.k = new FrameLayout(context);
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setColorMode(0);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.SOLID, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4041));
        builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.addView(dmtStatusView);
        }
        dmtStatusView.setVisibility(0);
        dmtStatusView.setStatus(1);
        this.l = dmtStatusView;
        LJJI();
        Object listener = this.u.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<Function2<String, Boolean, Unit>> list = C1993107kc.LIZ;
        synchronized (list) {
            if (!((ArrayList) list).contains(listener)) {
                ((ArrayList) list).add(listener);
            }
        }
        Npth.addTag("ug_activity_downgrade", "false");
        return C2310121FNv.LJIJI(context, this.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(com.bytedance.ies.bullet.ui.common.BulletContainerView r13, android.net.Uri r14) {
        /*
            r12 = this;
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadUriInner#loadUri execute. uri="
            r1.append(r0)
            r7 = r14
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = r12.LJIJ(r0)
            java.lang.String r5 = "FlowerXtabView"
            r2.i(r5, r0)
            r8 = 0
            X.1FO0 r9 = r12.w     // Catch: java.lang.Exception -> L26
            r10 = 2
            r6 = r13
            r11 = r8
            com.bytedance.ies.bullet.core.container.IBulletContainer.DefaultImpls.loadUri$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L26
            return
        L26:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.spe.xt.con.flo6"
            java.lang.String r2 = "louriinn"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "exception when load uri "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.e(r5, r0)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r12.LJJIIJZLJL(r0)
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r1 = r12.l
            if (r1 == 0) goto L60
            r0 = 2
            r1.setStatus(r0)
        L60:
            java.lang.String r4 = r12.d
            com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper r3 = com.ss.android.ugc.aweme.campaign_impl.FlowerRouterOpenHelper.LJ()
            r2 = 0
            if (r3 == 0) goto L81
            java.lang.String r1 = r7.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r1 = r3.isLuckyDogSchema(r1)
            r0 = 1
            if (r1 != r0) goto L81
            java.lang.String r1 = "ug"
        L7b:
            r0 = -10086(0xffffffffffffd89a, float:NaN)
            X.C1FO2.LIZIZ(r0, r2, r4, r1)
            return
        L81:
            java.lang.String r1 = "flower"
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView.LJJIIJ(com.bytedance.ies.bullet.ui.common.BulletContainerView, android.net.Uri):void");
    }

    public final boolean LJJIFFI(ViewGroup viewGroup, final C1FO8 c1fo8) {
        boolean z;
        Object objCreateFailure;
        AppBarLayout appBarLayout;
        String strKk = this.b.Kk();
        if (strKk.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) this.x.getValue(), viewGroup, new Object[]{strKk});
                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.view.View");
                objCreateFailure = (View) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.xt.con.flo6", "finvbna", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                CampaignLogger.INSTANCE.w("FlowerXtabView", "findViewByName. containerView is not LynxView");
                objCreateFailure = null;
            }
            final View view = (View) objCreateFailure;
            if (view instanceof RecyclerView) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("findScrollViewAndRegisterListener. find recyclerView by name [");
                sb.append(strKk);
                sb.append(']');
                campaignLogger.d("FlowerXtabView", StringBuilderCache.release(sb));
                ((RecyclerView) view).addOnScrollListener(new ASListenerS36S0100000_50(c1fo8, 1));
                return true;
            }
            if (view instanceof ScrollView) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("findScrollViewAndRegisterListener. find ScrollView by name [");
                sb2.append(strKk);
                sb2.append(']');
                campaignLogger2.d("FlowerXtabView", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(view.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1FO5
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    public final void onScrollChanged() {
                        c1fo8.LIZ(view.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view));
                    }
                });
                return true;
            }
            if (view instanceof AppBarLayout) {
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("findScrollViewAndRegisterListener. find AppBarLayout by name [");
                sb3.append(strKk);
                sb3.append(']');
                campaignLogger3.d("FlowerXtabView", StringBuilderCache.release(sb3));
                ((AppBarLayout) view).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1FO6
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                        c1fo8.LIZ(0, -i);
                    }
                });
                return true;
            }
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("findScrollViewAndRegisterListener. illegal resultView ");
            sb4.append(view);
            sb4.append(" with name [");
            sb4.append(strKk);
            sb4.append(']');
            campaignLogger4.w("FlowerXtabView", StringBuilderCache.release(sb4));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a06);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof AppBarLayout) && (appBarLayout = (AppBarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            CampaignLogger.INSTANCE.d("FlowerXtabView", "findScrollViewAndRegisterListener. find AppBarLayout by ID");
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1FO7
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    c1fo8.LIZ(0, -i);
                }
            });
            return true;
        }
        CampaignLogger.INSTANCE.w("FlowerXtabView", "findScrollViewAndRegisterListener. scrollView not found.");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c1  */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.1FO0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FlowerBulletCampaignView(java.lang.String r8, final X.C1FO4 r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = "campaignContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "mTabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r7.<init>(r8, r9)
            r7.f = r10
            java.lang.String r1 = LJJIII(r8)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r7.d = r1
            r3 = 0
            r2 = 1
            if (r8 == 0) goto L45
            java.lang.String r6 = "1"
            java.lang.String r5 = "iscam1shaena"
            java.lang.String r4 = "c.s.a.u.aw.spe.xt.xta2"
            android.net.Uri r1 = android.net.Uri.parse(r8)     // Catch: java.lang.Exception -> Lbb
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> Lbb
            java.lang.String r0 = "campaign_shake_disable"
            java.lang.String r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r1, r0)     // Catch: java.lang.Exception -> Lbb
            if (r0 == 0) goto Lc1
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L38 java.lang.Exception -> Lbb
            goto L40
        L38:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Exception -> Lbb
            goto Lc1
        L40:
            if (r0 == r2) goto Lc1
            r0 = 1
        L43:
            r7.g = r0
        L45:
            com.ss.android.ugc.campaign.log.CampaignLogger r4 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Init, schema:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = r7.LJIJ(r0)
            java.lang.String r0 = "FlowerXtabView"
            r4.i(r0, r1)
            java.lang.String r1 = r7.d
            java.lang.String r0 = "actID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "ug_activity_id"
            com.bytedance.crash.Npth.addTag(r0, r1)
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r2)
            r7.i = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r3)
            r7.n = r0
            java.lang.String r0 = ""
            r7.p = r0
            r7.r = r0
            kotlin.jvm.internal.ALambdaS872S0100000_41 r1 = new kotlin.jvm.internal.ALambdaS872S0100000_41
            r0 = 209(0xd1, float:2.93E-43)
            r1.<init>(r7, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r7.f12750t = r0
            kotlin.jvm.internal.ALambdaS575S0200000_50 r1 = new kotlin.jvm.internal.ALambdaS575S0200000_50
            r0 = 60
            r1.<init>(r7, r9, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r7.u = r0
            kotlin.jvm.internal.ALambdaS881S0100000_50 r1 = new kotlin.jvm.internal.ALambdaS881S0100000_50
            r0 = 284(0x11c, float:3.98E-43)
            r1.<init>(r7, r0)
            r7.v = r1
            X.1FO0 r0 = new X.1FO0
            r0.<init>()
            r7.w = r0
            r0 = 322(0x142, float:4.51E-43)
            kotlin.jvm.internal.AFLambdaS340S0000000_42 r0 = kotlin.jvm.internal.AFLambdaS340S0000000_42.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS340S0000000_42 r0 = (kotlin.jvm.internal.AFLambdaS340S0000000_42) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r7.x = r0
            r7.y = r2
            return
        Lbb:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
        Lc1:
            r0 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView.<init>(java.lang.String, X.1FO4, java.lang.String):void");
    }
}
