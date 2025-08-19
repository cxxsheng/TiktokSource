package com.ss.android.ugc.aweme.social.camera.publish;

import X.C0GHA;
import X.C0L9S;
import X.C0SG4;
import X.C0TAR;
import X.C0TC1;
import X.C0TC6;
import X.C0TD1;
import X.C0TDG;
import X.C0TJ4;
import X.C0TQY;
import X.C0TSE;
import X.C2268221DjV;
import X.C2402091Itw;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C747290TCy;
import X.C763150Tpu;
import X.InterfaceC1386410m4a;
import X.InterfaceC497690JWy;
import X.InterfaceC679930Qey;
import X.InterfaceC730710Seg;
import X.InterfaceC746600TAh;
import X.InterfaceC747300TCz;
import X.InterfaceC748630TIc;
import X.InterfaceC748640TId;
import X.InterfaceC748750TIo;
import X.InterfaceC756950Tfu;
import X.InterfaceC765020Tsv;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.familiar.EditActionHook;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.DealStaticToLiveTaskWhenPublish;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.next.task.NextException;
import com.ss.android.ugc.gamora.editor.next.task.TaskNavigator;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS8S0100200_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class EditBottomBarStrategy implements InterfaceC747300TCz {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final C747290TCy a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final TaskNavigator f12704m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a.LIZIZ;
    }

    public final CreationData LIZ() {
        return (CreationData) this.b.getValue(this, n[0]);
    }

    public final InterfaceC748750TIo LIZIZ() {
        return (InterfaceC748750TIo) this.c.getValue(this, n[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditBottomBarStrategy.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditBottomBarStrategy.class, "handleDataApi", "getHandleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/mob/InfiniHandleDataApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditBottomBarStrategy.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditBottomBarStrategy.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EditBottomBarStrategy.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EditBottomBarStrategy.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(EditBottomBarStrategy.class, "infiniBottomBarApi", "getInfiniBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(EditBottomBarStrategy.class, "prePublishApi", "getPrePublishApi()Lcom/ss/android/ugc/aweme/tools/infini/prepublish/PrePublishApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(EditBottomBarStrategy.class, "publishDataPrefetchApi", "getPublishDataPrefetchApi()Lcom/ss/android/ugc/aweme/tools/infini/prefetch/PublishDataPrefetchApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(EditBottomBarStrategy.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0181  */
    @Override // X.InterfaceC747300TCz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean jg() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy.jg():boolean");
    }

    public EditBottomBarStrategy(C747290TCy param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = C680170QfM.LIZ(param.LIZIZ, CreationData.class);
        this.c = C680170QfM.LIZ(param.LIZIZ, InterfaceC748750TIo.class);
        this.d = C680170QfM.LIZ(param.LIZIZ, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(param.LIZIZ, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZIZ(param.LIZIZ, InterfaceC730710Seg.class);
        this.g = C680170QfM.LIZ(param.LIZIZ, C0SG4.class);
        this.h = C680170QfM.LIZIZ(param.LIZIZ, C0TSE.class);
        this.i = C680170QfM.LIZIZ(param.LIZIZ, InterfaceC748640TId.class);
        this.j = C680170QfM.LIZIZ(param.LIZIZ, InterfaceC748630TIc.class);
        this.k = C680170QfM.LIZIZ(param.LIZIZ, InfiniNextApi.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 315));
        this.f12704m = new TaskNavigator(new C0TJ4() { // from class: X.0TIm
            @Override // X.C0TJ4
            public final void LIZIZ() {
                final EditBottomBarStrategy editBottomBarStrategy = this.LIZ;
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0TIn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (EditorPerfOptSwitch.LIZ().getPublishGoNextDialogOpt()) {
                            ((InterfaceC679930Qey) editBottomBarStrategy.l.getValue()).dismiss();
                        } else {
                            ((InterfaceC679930Qey) editBottomBarStrategy.l.getValue()).dismiss();
                        }
                    }
                });
            }

            @Override // X.C0TJ4
            public final void LIZ() {
                Function1<C0TD1, Unit> function1 = this.LIZ.a.LIZLLL;
                if (function1 != null) {
                    function1.invoke(new C0TD1(1, 2));
                }
            }

            @Override // X.C0TJ4
            public final void LIZJ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                NextException nextException = new NextException("InfiniNext", throwable);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(nextException, "");
                ToolsLogUtil.e(ToolsLogBusiness.InfiniFramework.LIZIZ, "onChainError ", throwable);
            }
        }, "go_next");
    }

    public final void LIZJ(long j) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        EditActionHook actionHook;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        String taskId;
        int aiType;
        C763150Tpu c763150Tpu = C763150Tpu.LIZIZ;
        InterfaceC1386410m4a interfaceC1386410m4aLJ = c763150Tpu.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("edit", "real_publish_strategy", LIZ().getEditReportModel().getShootWay());
        }
        C0TC6.LIZ("EditBottomBarStrategy#realQuickPublish");
        Function1<C0TD1, Unit> function1 = this.a.LIZLLL;
        if (function1 != null) {
            function1.invoke(new C0TD1(0, 2));
        }
        CreationData creationData = null;
        if (ChargeContentModelExtKt.isPaidToWatchEnabled(LIZ().getPublishModel().getChargeInfo())) {
            LIZ().getPublishModel().setChargeInfo(null);
        }
        ((InfiniWindowsPreviewApi) this.d.getValue(this, n[2])).mj(C2402091Itw.LIZIZ);
        AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
        if (AILivePhotoEditToolbarExperiment.LIZIZ() && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LIZ())) != null && aigcLivePhotoInfoLJJIIJ.taskIsRunning()) {
            C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(LIZ());
            if (aigcLivePhotoInfoLJJIIJ2 != null) {
                taskId = aigcLivePhotoInfoLJJIIJ2.getTaskId();
            } else {
                taskId = null;
            }
            boolean z = !DealStaticToLiveTaskWhenPublish.LIZ();
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(LIZ());
            if (aigcLivePhotoInfoLJJIIJ3 != null) {
                aiType = aigcLivePhotoInfoLJJIIJ3.getAiType();
            } else {
                aiType = 6;
            }
            c0ghaLIZIZ.LJIILJJIL(aiType, "publish", taskId, z, CreationReviewerExtKt.w(LIZ()));
        }
        QuickPublishBtnConfig quickPublishBtnConfig = LIZ().getUiConfigData().getQuickPublishBtnConfig();
        if (quickPublishBtnConfig != null && (actionHook = quickPublishBtnConfig.getActionHook()) != null) {
            Intent intent = new Intent();
            CreationData creationDataLIZ = LIZ();
            if (creationDataLIZ instanceof Parcelable) {
                creationData = creationDataLIZ;
            }
            intent.putExtra("creation_data", (Parcelable) creationData);
            Function2<Object, Object, Unit> hook = actionHook.getHook();
            if (hook != null) {
                hook.invoke(C0TC1.LIZ(this), intent);
                return;
            }
            return;
        }
        AVPerformance.a.start("tool_performance_click_to_publish", "start");
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        C0L9S.LIZ().LJ(new ALambdaS849S0100000_18(this, 316));
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            C430840GoB c430840GoB = new C430840GoB();
            c430840GoB.LIZ.putString("shoot_way", LIZ().getEditReportModel().getShootWay());
            c430840GoB.LIZ.putString("content_source", CreationReviewerExtKt.LJJIJLIJ(LIZ()));
            c430840GoB.LIZ.putString("content_type", CreationReviewerExtKt.LJJIL(LIZ()));
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C0TC1.LIZ(this), "video_edit_page", "quick_publish", c430840GoB.LIZ)), new ALambdaS849S0100000_18(this, 317));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jLJ = C0TQY.LJ(1, 0, LIZ(), j);
        C0TAR c0tarPublishService = c763150Tpu.publishService();
        if (c0tarPublishService == null) {
            return;
        }
        c0tarPublishService.LJ(LIZ(), new InterfaceC746600TAh() { // from class: com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy$realQuickPublish$4
            @Override // X.InterfaceC746600TAh
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC746600TAh
            public final void start() {
                AVPerformance.a.step("tool_performance_click_to_publish", "prepareGoPublish");
            }

            @Override // X.InterfaceC746600TAh
            public final void LIZ() {
                int iJX = 0;
                long jLJ2 = C0TQY.LJ(2, 0, this.LIZ.LIZ(), jLJ);
                EditBottomBarStrategy editBottomBarStrategy = this.LIZ;
                ALambdaS8S0100200_18 aLambdaS8S0100200_18 = new ALambdaS8S0100200_18(editBottomBarStrategy, jCurrentTimeMillis, jLJ2, 1);
                editBottomBarStrategy.getClass();
                ALambdaS491S0200000_18 aLambdaS491S0200000_18 = new ALambdaS491S0200000_18(editBottomBarStrategy, (EditBottomBarStrategy) aLambdaS8S0100200_18, (Function1<? super CreationData, Unit>) 106);
                InfiniNextApi infiniNextApi = (InfiniNextApi) editBottomBarStrategy.k.getValue(editBottomBarStrategy, EditBottomBarStrategy.n[9]);
                if (infiniNextApi != null) {
                    iJX = infiniNextApi.JX(editBottomBarStrategy.f12704m, false, true, aLambdaS491S0200000_18);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EditBottomBarStrategy#prePublishActionWithDialog expectedCostTime=");
                sb.append(iJX);
                sb.append(" SHOW_DIALOG_LIMIT_MS=");
                InfiniNextComponent.I.getClass();
                int i = InfiniNextComponent.K;
                sb.append(i);
                C0TC6.LIZ(StringBuilderCache.release(sb));
                if (iJX > i) {
                    ((InterfaceC679930Qey) editBottomBarStrategy.l.getValue()).show();
                }
                AVPerformance.a.step("tool_performance_click_to_publish", "shortCutPublish");
                C0TDG.LIZ();
            }
        });
    }
}
