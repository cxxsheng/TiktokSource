package com.ss.android.ugc.aweme.tools.external.ma;

import X.AbstractC21647719h2;
import X.AbstractC2209641BTj;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C0VSS;
import X.C1004320c8J;
import X.C1318760kJT;
import X.C16EX;
import X.C1BKR;
import X.C1BQP;
import X.C1BSN;
import X.C565630M0g;
import X.C746420T9p;
import X.C788130Up6;
import X.InterfaceC1347870l4Q;
import X.InterfaceC21634319es;
import X.InterfaceC2251791Cy6;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.service.PublishLandingHomeService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainPageRefactorService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.IScanService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent;
import com.ss.ugc.aweme.creation.BizData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class MAPublishComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es, WeakHandler.IHandler, InterfaceC1347870l4Q, InterfaceC2251791Cy6 {
    public static final /* synthetic */ Collection f;
    public IPublishDialogFragment a;
    public WeakHandler b;
    public boolean c = true;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 973));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 971));

    static {
        ArrayList arrayList = new ArrayList(4);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestory"));
        arrayList.add(new C0O4K(104, 0, State.ON_ACTIVITY_RESULT, false, "onActivityResult"));
    }

    @Override // X.InterfaceC2251791Cy6
    public final void LJJLIIIJL() {
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPublishComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LLII() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService r0 = r0.getLandingService()
            boolean r2 = r0.isLandingFamiliarTab()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MAPublishComponent#landingFamiliarTab = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3 = 0
            X.C700290RSe.LIZ(r0, r3)
            com.ss.android.ugc.aweme.main.landing.publish.IPublishLandingService r0 = com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl.LJI()
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L5a
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            android.content.Intent r1 = r0.getIntent()
            if (r1 == 0) goto L57
            java.lang.String r0 = "publish_bundle"
            android.os.Bundle r2 = com.GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(r1, r0)
            r1 = 0
            if (r2 == 0) goto L57
            java.lang.String r0 = "publish_is_story"
            boolean r0 = r2.getBoolean(r0, r1)
            if (r0 == 0) goto L57
        L43:
            java.lang.String r2 = "FAMILIAR"
        L45:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "MAPublishComponent#getLandingTabName = "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            X.C700290RSe.LIZ(r0, r3)
            return r2
        L57:
            java.lang.String r2 = "RECOMMEND"
            goto L45
        L5a:
            if (r2 != 0) goto L5f
            java.lang.String r2 = "FOLLOW"
            goto L45
        L5f:
            boolean r0 = com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper.LIZ()
            if (r0 != 0) goto L43
            java.lang.String r2 = X.C1271850j5o.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent.LLII():java.lang.String");
    }

    @Subscribe
    public final void processPublish(C746420T9p event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LLIIIL(event.LIZ, false);
    }

    @Subscribe(priority = -1, sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPublishMessage(C1004320c8J publishMessage) {
        Intrinsics.checkNotNullParameter(publishMessage, "publishMessage");
        if (publishMessage.LIZ == -1) {
            TabRouteConfig tabRouteConfig = new TabRouteConfig("on_publish_message", "after_publish", "MAPublishComponent_onPublishMessage", 0);
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            C565630M0g.LIZ(activity).Hl1(tabRouteConfig, "page_feed", false);
        }
        EventBus.getDefault().removeStickyEvent(publishMessage);
    }

    public final void LLI(Intent intent) {
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        MobClickCombiner.onEvent(getActivity().getApplicationContext(), "protect", "record_on");
        if (intent.getBooleanExtra("show_no_splash_ad", false)) {
            MainPageRefactorService.createIMainPageRefactorServicebyMonsterPlugin(false).setStartWithoutSplash(true);
        }
        final Serializable serializableExtra = intent.getSerializableExtra("EXTRA_AV_RECORD_CONFIG");
        if (serializableExtra != null && (serializableExtra instanceof RecordConfig)) {
            RecordConfig.Builder builder = new RecordConfig.Builder((RecordConfig) serializableExtra);
            if (!intent.getBooleanExtra("extra_record_from_system", false)) {
                builder.fromOtherPlatform(false);
            }
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                orNull.asyncService(getActivity(), "from_3rd_platform", new SimpleServiceLoadCallback(this) { // from class: X.0l1h
                    public final /* synthetic */ MAPublishComponent LIZIZ;

                    {
                        this.LIZIZ = this;
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        ShootScanConfig shootScanConfig;
                        Intrinsics.checkNotNullParameter(service, "service");
                        if (SearchVisionScanNewPageEnable.INSTANCE.getEnable() && (shootScanConfig = ((RecordConfig) serializableExtra).getShootScanConfig()) != null && shootScanConfig.getEnterScan()) {
                            IScanService iScanServiceScanService = service.uiService().scanService();
                            MAPublishComponent mAPublishComponent = this.LIZIZ;
                            RecordConfig recordConfig = (RecordConfig) serializableExtra;
                            iScanServiceScanService.startScan(mAPublishComponent.getActivity(), recordConfig);
                            iScanServiceScanService.mobShootEvent(recordConfig);
                            return;
                        }
                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                        MAPublishComponent mAPublishComponent2 = this.LIZIZ;
                        RecordConfig recordConfig2 = (RecordConfig) serializableExtra;
                        iRecordServiceRecordService.startRecord(mAPublishComponent2.getActivity(), recordConfig2);
                        iRecordServiceRecordService.mobShootEvent(recordConfig2);
                    }
                });
            }
        }
        final Serializable serializableExtra2 = intent.getSerializableExtra("EXTRA_AV_RECORD_CREATION_CONFIG");
        if (serializableExtra2 != null && (serializableExtra2 instanceof Creation)) {
            if (!intent.getBooleanExtra("extra_record_from_system", false)) {
                BizData bizData = ((Creation) serializableExtra2).getBizData();
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null) {
                    mainShootBizData.setFromOtherPlatform(Boolean.FALSE);
                }
            }
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 != null) {
                orNull2.asyncService(getActivity(), "from_3rd_platform", new SimpleServiceLoadCallback() { // from class: X.0kzz
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        service.uiService().recordService().startRecord(this.LIZ.getActivity(), (Creation) serializableExtra2);
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        boolean zProcessChangeBanMusic;
        Intrinsics.checkNotNullParameter(intent, "intent");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            zProcessChangeBanMusic = orNull.publishService().processChangeBanMusic(getActivity(), intent);
        } else {
            zProcessChangeBanMusic = false;
        }
        if (zProcessChangeBanMusic || LLIIIL(intent, false)) {
            return true;
        }
        if (intent.getBooleanExtra("is_moment_publish_landing", false)) {
            if (!intent.getBooleanExtra("has_main", true)) {
                intent.setAction("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.LAUNCHER");
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_moment_publish_landing", true);
            C16EX c16ex = new C16EX(2, 0, null, bundle);
            TabRouteConfig tabRouteConfigLJIIIIZZ = C1BQP.LJIIIIZZ(intent);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, activity);
            if (c1bsn != null) {
                c1bsn.Zx0(c16ex, tabRouteConfigLJIIIIZZ);
            }
            return true;
        }
        boolean booleanExtra = getActivity().getIntent().getBooleanExtra("enter_record_from_other_platform", false);
        Intent intent2 = getActivity().getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        LLFZ(intent2, booleanExtra);
        return false;
    }

    public final void LLFZ(final Intent intent, boolean z) {
        if (z) {
            if (AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
                String string = getActivity().getString(R.string.__res_0x7f1181fe);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String eventType = C0M4G.LIZ(getActivity()).getEventType();
                if (eventType != null) {
                    FragmentActivity activity = getActivity();
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putString("login_title", string);
                    AccountProxyService.showLogin(activity, eventType, "click_system_camera", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0l28
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            this.a.LLI(intent);
                        }
                    });
                    return;
                }
                return;
            }
            LLI(intent);
        }
    }

    @Override // X.InterfaceC1347870l4Q
    public final void gL0(C16EX c16ex, boolean z) {
        Intent intent;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        if (z) {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent4 = activity.getIntent()) != null) {
                intent4.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", LLII());
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (intent3 = activity2.getIntent()) != null) {
                intent3.putExtra("extra_outer_share_publish", true);
                return;
            }
            return;
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (intent2 = activity3.getIntent()) != null) {
            intent2.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", LLII());
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && (intent = activity4.getIntent()) != null) {
            intent.putExtra("extra_outer_share_publish", true);
        }
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((C1318760kJT) value).bl1(c16ex, "changeToTargetTabAfterPublish");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010c  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLIIIL(android.content.Intent r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent.LLIIIL(android.content.Intent, boolean):boolean");
    }

    public final boolean LLIIII(Object obj, String str, String str2) {
        if (!Intrinsics.areEqual(((AbstractC2209641BTj) this.d.getValue()).sc(), "USER")) {
            if (C1BKR.LIZIZ.LJIILLIIL(obj, str)) {
                if (str2 != null) {
                    PublishLandingHomeService.LIZ.getClass();
                    PublishLandingHomeService.Companion.LIZ().LIZIZ();
                    return true;
                }
                return true;
            }
            if (Intrinsics.areEqual(str2, "hangout_tab_note")) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IExternalService orNull;
        IInfoService iInfoServiceInfoService;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS553S0200000_28 aLambdaS553S0200000_28 = new ALambdaS553S0200000_28(this, bundle, 98);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZ("publish_component", aLambdaS553S0200000_28);
            ALog.i("Tools-Client.draftCheckPoint", "start TetrisExecutor");
            TetrisExecutor.LIZJ("publish_component", new ALambdaS859S0100000_28(this, 972), true);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC1347870l4Q.class, this, activity);
            return;
        }
        if (i == 102) {
            if (this.c && (orNull = IExternalService.Companion.getOrNull()) != null && (iInfoServiceInfoService = orNull.infoService()) != null) {
                iInfoServiceInfoService.calculateAdaptPlan(getActivity());
            }
            this.c = false;
            return;
        }
        if (i == 103) {
            EventBus.getDefault().unregister(this);
        } else if (i == 104) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.getInt("onActivityResult_requestCode");
            Intrinsics.checkNotNull(c039g, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tetris.model.ActivityResultModel");
        }
    }
}
