package com.ss.android.ugc.aweme.social.camera.service;

import X.C0LD0;
import X.C2252381Cz3;
import X.C535300KsH;
import X.C543040LBj;
import X.C543350LCo;
import X.InterfaceC543340LCn;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraSkipPrepareEditorResourceExp;
import com.ss.android.ugc.aweme.social.camera.util.SocialCameraOpenUtil;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCameraRouterService implements InterfaceC543340LCn {
    public static final SocialCameraRouterService LIZ = new SocialCameraRouterService();

    @Override // X.InterfaceC543340LCn
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIIL() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIILL() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIJ() {
    }

    @Override // X.InterfaceC543340LCn
    public final void LIZ() {
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0LCy
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                if (Intrinsics.areEqual(host, "social")) {
                    if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                        path = uri.getPath();
                    }
                    if (Intrinsics.areEqual(path, "/camera")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Activity activityLIZ;
                Uri uri = null;
                if (context != null && (activityLIZ = C0WV8.LIZ(context)) != null) {
                    InterfaceC543340LCn interfaceC543340LCnLIZLLL = C2252381Cz3.LIZIZ.LIZLLL();
                    if (routeIntent != null) {
                        uri = routeIntent.getUri();
                    }
                    interfaceC543340LCnLIZLLL.LIZJ(activityLIZ, String.valueOf(uri));
                    return true;
                }
                return false;
            }
        });
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIIJJI(Creation creation) {
        ISocialCameraFlavorService iSocialCameraFlavorServiceLIZLLL;
        Intrinsics.checkNotNullParameter(creation, "creation");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialCameraFlavorService.class, false);
        if (serviceFromMap != null) {
            iSocialCameraFlavorServiceLIZLLL = (ISocialCameraFlavorService) serviceFromMap;
        } else {
            iSocialCameraFlavorServiceLIZLLL = DefaultSocialCameraFlavorService.LIZLLL();
        }
        iSocialCameraFlavorServiceLIZLLL.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC543340LCn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ(com.ss.android.ugc.aweme.services.composer.common.Creation r10) {
        /*
            r9 = this;
            r8 = 0
            if (r10 != 0) goto L4
            return r8
        L4:
            com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel r7 = r10.getFeatureConfigDraftModel()
            if (r7 == 0) goto L27
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType[] r6 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType.values()
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = r6.length
            r5.<init>(r0)
            int r4 = r6.length
            r3 = 0
        L16:
            if (r3 >= r4) goto L6e
            r2 = r6[r3]
            X.0LCo r1 = X.C543350LCo.LIZ
            r0 = 0
            com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature r0 = r1.LIZIZ(r2, r0)
            r5.add(r0)
            int r3 = r3 + 1
            goto L16
        L27:
            com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel r6 = r10.getFlowConfigDraftModel()
            if (r6 == 0) goto L93
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType[] r5 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType.values()
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = r5.length
            r4.<init>(r0)
            int r3 = r5.length
            r2 = 0
        L39:
            if (r2 >= r3) goto L49
            r1 = r5[r2]
            X.0LCo r0 = X.C543350LCo.LIZ
            com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow r0 = r0.LIZJ(r1)
            r4.add(r0)
            int r2 = r2 + 1
            goto L39
        L49:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L93
            java.util.Iterator r2 = r4.iterator()
        L53:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow r0 = (com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow) r0
            java.lang.String r1 = r0.name()
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L53
            goto L92
        L6e:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L27
            java.util.Iterator r2 = r5.iterator()
        L78:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature r0 = (com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature) r0
            java.lang.String r1 = r0.name()
            java.lang.String r0 = r7.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L78
        L92:
            r8 = 1
        L93:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.service.SocialCameraRouterService.LJIIZILJ(com.ss.android.ugc.aweme.services.composer.common.Creation):boolean");
    }

    public static void LJIJI(final String str, final Creation creation) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0LCs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                String str2 = str;
                Creation creation2 = creation;
                try {
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(" : ");
                    sb.append(GsonProvider.CC.get().getGson().toJson(creation2));
                    socialLog.LIZLLL("social_camera_router", StringBuilderCache.release(sb));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.se.SocialCameraRouterService$asyncLog$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                String str3 = str;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    SocialLog socialLog2 = SocialLog.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("asyncLog error ");
                    sb2.append(str3);
                    SocialLog.LJ(6, "social_camera_router", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
                }
            }
        });
    }

    public static void LJIJJ(Activity activity, Function1 function1) {
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, (Activity) function1, (Function1<? super AsyncAVService, Unit>) 296));
    }

    public static Triple LJIJJLI(SocialCameraConfig socialCameraConfig, Map map) {
        C543350LCo c543350LCo = C543350LCo.LIZ;
        return new Triple(c543350LCo.LIZ(socialCameraConfig.getCreationType(), map), c543350LCo.LIZIZ(socialCameraConfig.getFeatureType(), map), c543350LCo.LIZJ(socialCameraConfig.getFlowType()));
    }

    @Override // X.InterfaceC543340LCn
    public final String LIZLLL(String shootWay, String enterFrom) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return GsonUtil.toJson(new C0LD0(enterFrom, shootWay));
    }

    @Override // X.InterfaceC543340LCn
    public final void LJIILIIL(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        LJIJJ(activity, new ALambdaS485S0200000_12(creation, activity, 297));
    }

    @Override // X.InterfaceC543340LCn
    public final void LIZJ(Activity activity, String scheme) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        try {
            objCreateFailure = Uri.parse(scheme);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.se.SocialCameraRouterService", "openSocialCameraBySocialSchema", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null) {
            return;
        }
        SocialLog.LIZ.LIZLLL("social_camera_router", "openSocialCameraBySocialSchema uri: " + uri + ' ');
        String queryParameter = uri.getQueryParameter("social_camera_type");
        if (queryParameter == null) {
            queryParameter = UGCMonitor.TYPE_PHOTO;
        }
        LJIJJ(activity, new ALambdaS44S1300000_12(uri, (Uri) new LinkedHashMap(), (Map<String, Object>) queryParameter, (String) activity, (Activity) 22));
    }

    @Override // X.InterfaceC543340LCn
    public final void LJI(Activity activity, String scheme, SocialCameraConfig config) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            objCreateFailure = Uri.parse(scheme);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.se.SocialCameraRouterService", "openSocialCameraByScheme", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null) {
            return;
        }
        SocialLog.LIZ.LIZLLL("social_camera_router", "openSocialCameraByScheme config:" + config + "  uri: " + uri + ' ');
        LJIJJ(activity, new ALambdaS235S0300000_12(uri, config, activity, 80));
    }

    @Override // X.InterfaceC543340LCn
    public final Creation LJII(Creation creation, SocialCameraConfig config, Map<String, ? extends Object> map) {
        String enterFrom;
        String shootWay;
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(config, "config");
        SocialCameraOpenUtil.LIZ();
        Triple tripleLJIJJLI = LJIJJLI(config, map);
        ISocialCameraCreation iSocialCameraCreation = (ISocialCameraCreation) tripleLJIJJLI.getFirst();
        ISocialCameraFeature iSocialCameraFeature = (ISocialCameraFeature) tripleLJIJJLI.getSecond();
        ISocialCameraFlow iSocialCameraFlow = (ISocialCameraFlow) tripleLJIJJLI.getThird();
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mergeSocialCameraParams config: ");
        sb.append(config);
        socialLog.LIZLLL("social_camera_router", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mergeSocialCameraParams config: ");
        sb2.append(config);
        LJIJI(StringBuilderCache.release(sb2), creation);
        iSocialCameraCreation.LJII(creation);
        creation.setFeatureConfig(iSocialCameraFeature.LIZJ(creation.getFeatureConfig()));
        creation.setFlowConfig(iSocialCameraFlow.LIZIZ(creation.getFlowConfig()));
        creation.setFeatureConfigDraftModel(new FeatureConfigDraftModel(iSocialCameraFeature.name(), ""));
        creation.setFlowConfigDraftModel(new FlowConfigDraftModel(iSocialCameraFlow.name(), ""));
        creation.setCameraComposerDraftModel(new CameraComposerDraftModel(iSocialCameraCreation.LJIIJ(), ""));
        creation.setInfiniEditorComposerDraftModel(new InfiniEditorComposerDraftModel(iSocialCameraCreation.LJ(), ""));
        creation.setPublishComposerDraftModel(new PublishComposerDraftModel(iSocialCameraCreation.LIZ(), ""));
        creation.setAlbumComposerDraftModel(new AlbumComposerDraftModel(iSocialCameraCreation.LJI(), ""));
        String strLJIIJJI = iSocialCameraCreation.LJIIJJI();
        BizData bizData = creation.getBizData();
        if (bizData == null || (enterFrom = bizData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 == null || (shootWay = bizData2.getShootWay()) == null) {
            shootWay = "";
        }
        creation.setBizDataComposerDraftModel(new BizDataComposerDraftModel(strLJIIJJI, GsonUtil.toJson(new C0LD0(enterFrom, shootWay))));
        creation.setDataConfigComposerDraftModel(new DataConfigComposerDraftModel(iSocialCameraCreation.LIZIZ(), ""));
        return creation;
    }

    @Override // X.InterfaceC543340LCn
    public final void LJFF(Activity activity, String enterFrom, String shootWay, SocialCameraConfig config) {
        IExternalService orNull;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(config, "config");
        SocialCameraOpenUtil.LIZ();
        Creation creationLJIILLIIL = LJIILLIIL(enterFrom, shootWay, config, null);
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openStoryCamera enterFrom = ");
        sb.append(enterFrom);
        sb.append(" shootWay = ");
        sb.append(shootWay);
        sb.append(" config: ");
        sb.append(config);
        socialLog.LIZLLL("social_camera_router", StringBuilderCache.release(sb));
        creationLJIILLIIL.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(772)));
        SocialCameraOpenUtil.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openStoryCamera enterFrom = ");
        sb2.append(enterFrom);
        sb2.append(" shootWay = ");
        sb2.append(shootWay);
        sb2.append(" config: ");
        sb2.append(config);
        LJIJI(StringBuilderCache.release(sb2), creationLJIILLIIL);
        LJIILIIL(activity, creationLJIILLIIL);
        if (((Boolean) SocialCameraSkipPrepareEditorResourceExp.LIZ.getValue()).booleanValue() && (orNull = IExternalService.Companion.getOrNull()) != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
            iAVMobServiceProvideMobService.mobShoot(creationLJIILLIIL);
        }
    }

    @Override // X.InterfaceC543340LCn
    public final Creation LJIILLIIL(String enterFrom, String shootWay, SocialCameraConfig config, Map<String, ? extends Object> map) {
        String enterFrom2;
        String shootWay2;
        String tag;
        FeatureConfig featureConfigLIZLLL;
        FlowConfig flowConfigLIZJ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(config, "config");
        Triple tripleLJIJJLI = LJIJJLI(config, map);
        ISocialCameraCreation iSocialCameraCreation = (ISocialCameraCreation) tripleLJIJJLI.getFirst();
        ISocialCameraFeature iSocialCameraFeature = (ISocialCameraFeature) tripleLJIJJLI.getSecond();
        ISocialCameraFlow iSocialCameraFlow = (ISocialCameraFlow) tripleLJIJJLI.getThird();
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createSocialCameraCreation enterFrom = ");
        sb.append(enterFrom);
        sb.append(" shootWay = ");
        sb.append(shootWay);
        sb.append(" config: ");
        sb.append(config);
        socialLog.LIZLLL("social_camera_router", StringBuilderCache.release(sb));
        String tag2 = null;
        Creation creationLJIIIZ = iSocialCameraCreation.LJIIIZ(new C535300KsH(enterFrom, shootWay, null));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createSocialCameraCreation enterFrom = ");
        sb2.append(enterFrom);
        sb2.append(" shootWay = ");
        sb2.append(shootWay);
        sb2.append(" config: ");
        sb2.append(config);
        LJIJI(StringBuilderCache.release(sb2), creationLJIIIZ);
        creationLJIIIZ.setFeatureConfigDraftModel(new FeatureConfigDraftModel(iSocialCameraFeature.name(), ""));
        creationLJIIIZ.setFlowConfigDraftModel(new FlowConfigDraftModel(iSocialCameraFlow.name(), ""));
        if (C2252381Cz3.LIZIZ.LIZIZ().LJFF() && C543040LBj.LIZ.get()) {
            ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
            FeatureConfigDraftModel featureConfigDraftModel = creationLJIIIZ.getFeatureConfigDraftModel();
            if (featureConfigDraftModel != null) {
                tag = featureConfigDraftModel.getTag();
            } else {
                tag = null;
            }
            Function1 function1LIZ = C543040LBj.LIZ(featureConfigType, tag);
            if (function1LIZ == null || (featureConfigLIZLLL = (FeatureConfig) function1LIZ.invoke(creationLJIIIZ.getFeatureConfigDraftModel())) == null) {
                featureConfigLIZLLL = iSocialCameraFeature.LIZLLL();
            }
            creationLJIIIZ.setFeatureConfig(featureConfigLIZLLL);
            ComposerType.FlowConfigType flowConfigType = ComposerType.FlowConfigType.INSTANCE;
            FlowConfigDraftModel flowConfigDraftModel = creationLJIIIZ.getFlowConfigDraftModel();
            if (flowConfigDraftModel != null) {
                tag2 = flowConfigDraftModel.getTag();
            }
            Function1 function1LIZ2 = C543040LBj.LIZ(flowConfigType, tag2);
            if (function1LIZ2 == null || (flowConfigLIZJ = (FlowConfig) function1LIZ2.invoke(creationLJIIIZ.getFlowConfigDraftModel())) == null) {
                flowConfigLIZJ = iSocialCameraFlow.LIZJ();
            }
            creationLJIIIZ.setFlowConfig(flowConfigLIZJ);
        } else {
            creationLJIIIZ.setFeatureConfig(iSocialCameraFeature.LIZLLL());
            creationLJIIIZ.setFlowConfig(iSocialCameraFlow.LIZJ());
        }
        creationLJIIIZ.setCameraComposerDraftModel(new CameraComposerDraftModel(iSocialCameraCreation.LJIIJ(), ""));
        creationLJIIIZ.setInfiniEditorComposerDraftModel(new InfiniEditorComposerDraftModel(iSocialCameraCreation.LJ(), ""));
        creationLJIIIZ.setPublishComposerDraftModel(new PublishComposerDraftModel(iSocialCameraCreation.LIZ(), ""));
        creationLJIIIZ.setAlbumComposerDraftModel(new AlbumComposerDraftModel(iSocialCameraCreation.LJI(), ""));
        String strLJIIJJI = iSocialCameraCreation.LJIIJJI();
        BizData bizData = creationLJIIIZ.getBizData();
        if (bizData == null || (enterFrom2 = bizData.getEnterFrom()) == null) {
            enterFrom2 = "";
        }
        BizData bizData2 = creationLJIIIZ.getBizData();
        if (bizData2 == null || (shootWay2 = bizData2.getShootWay()) == null) {
            shootWay2 = "";
        }
        creationLJIIIZ.setBizDataComposerDraftModel(new BizDataComposerDraftModel(strLJIIJJI, GsonUtil.toJson(new C0LD0(enterFrom2, shootWay2))));
        creationLJIIIZ.setDataConfigComposerDraftModel(new DataConfigComposerDraftModel(iSocialCameraCreation.LIZIZ(), ""));
        return creationLJIIIZ;
    }

    @Override // X.InterfaceC543340LCn
    public final void LJ(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> cameraConfigRegister, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> editConfigRegister, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> publishConfigRegister, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> albumConfigRegister, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> bizDataRegister, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> dataConfigRegister, Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> featureRegister, Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> flowRegister) {
        Intrinsics.checkNotNullParameter(cameraConfigRegister, "cameraConfigRegister");
        Intrinsics.checkNotNullParameter(editConfigRegister, "editConfigRegister");
        Intrinsics.checkNotNullParameter(publishConfigRegister, "publishConfigRegister");
        Intrinsics.checkNotNullParameter(albumConfigRegister, "albumConfigRegister");
        Intrinsics.checkNotNullParameter(bizDataRegister, "bizDataRegister");
        Intrinsics.checkNotNullParameter(dataConfigRegister, "dataConfigRegister");
        Intrinsics.checkNotNullParameter(featureRegister, "featureRegister");
        Intrinsics.checkNotNullParameter(flowRegister, "flowRegister");
        SocialLog.LIZ.LIZLLL("social_camera_router", "registerDefaultConfig");
        EnumEntries<SocialCameraCreationType> entries = SocialCameraCreationType.getEntries();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10));
        Iterator<SocialCameraCreationType> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(C543350LCo.LIZ.LIZ(it.next(), null));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((ISocialCameraCreation) it2.next()).LJFF(cameraConfigRegister, editConfigRegister, publishConfigRegister, albumConfigRegister, bizDataRegister, dataConfigRegister);
            i = 10;
        }
        EnumEntries<SocialCameraFeatureType> entries2 = SocialCameraFeatureType.getEntries();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries2, i));
        Iterator<SocialCameraFeatureType> it3 = entries2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(C543350LCo.LIZ.LIZIZ(it3.next(), null));
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            ((ISocialCameraFeature) it4.next()).LIZ(featureRegister);
        }
        EnumEntries<SocialCameraFlowType> entries3 = SocialCameraFlowType.getEntries();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries3, i));
        Iterator<SocialCameraFlowType> it5 = entries3.iterator();
        while (it5.hasNext()) {
            arrayList3.add(C543350LCo.LIZ.LIZJ(it5.next()));
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            ((ISocialCameraFlow) it6.next()).LIZ(flowRegister);
        }
    }
}
