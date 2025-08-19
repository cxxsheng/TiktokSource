package com.ss.android.ugc.aweme.tools.infini.recommend;

import X.C08VT;
import X.C0GOD;
import X.C0JX1;
import X.C0SHF;
import X.C0T4G;
import X.C0T54;
import X.C0TIU;
import X.C16YV;
import X.C16YW;
import X.C1875430ynK;
import X.C2268221DjV;
import X.C410370FwG;
import X.C500380Jd3;
import X.C530420KkP;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C703630Rc6;
import X.C731170SfQ;
import X.C731250SfY;
import X.C738390Sr4;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import X.RunnableC722220SEn;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.publish.AnchorControlInfoSwitch;
import com.ss.android.ugc.aweme.publish.FixSlidesRecommendDecodeFrame;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.recommend.RecommendFrameResult;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.recommend.InfiniRecommendFrameComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniRecommendFrameComponent extends LogicComponent<C0SHF> implements C0SHF, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final Lazy g;
    public final Lazy h;
    public final MutableLiveData<String> i;
    public final MutableLiveData<String> j;
    public final MutableLiveData<String> k;
    public final MutableLiveData<C1875430ynK> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<JediUnitEvent> f13453m;
    public final MutableLiveData<List<FrameItem>> n;
    public final Lazy o;
    public final C680160QfL p;
    public final String q;
    public final InfiniRecommendFrameComponent r;

    @Override // X.C0SHF
    public final LiveData B3() {
        return this.i;
    }

    @Override // X.C0SHF
    public final MutableLiveData FA0() {
        return this.j;
    }

    @Override // X.C0SHF
    public final MutableLiveData gA0() {
        return this.l;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.r;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SHF
    public final C694510R5y lG0() {
        return this.f13453m;
    }

    @Override // X.C0SHF
    public final MutableLiveData o21() {
        return this.k;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, s[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((C0JX1) this.o.getValue()).unRegisterRecommendFrameUploadListener();
    }

    public final InterfaceC756950Tfu s0() {
        return (InterfaceC756950Tfu) this.c.getValue(this, s[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniRecommendFrameComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniRecommendFrameComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniRecommendFrameComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniRecommendFrameComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniRecommendFrameComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniRecommendFrameComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C731250SfY c731250SfY;
        C694510R5y c694510R5yMQ;
        RecommendFrameResult recommendFrameResult;
        ICommonFeedService.ItemTypeForAnchor itemTypeForAnchor;
        super.onCreate();
        C0JX1 c0jx1 = (C0JX1) this.o.getValue();
        RecommendFrameResult recommendFrameResult2 = s0().getData().getRecommendFrameResult();
        if (recommendFrameResult2 == null) {
            c731250SfY = null;
        } else {
            c731250SfY = new C731250SfY(recommendFrameResult2.getServerAlgorithmUri(), recommendFrameResult2.getLocalAlgorithmUri(), recommendFrameResult2.getLocalFeature(), recommendFrameResult2.getCloudFeature(), recommendFrameResult2.getContentUnderstandingKey(), 24);
        }
        c0jx1.resetUploadFrameResultFromDraft(c731250SfY);
        ThreadExtensionKt.LIZIZ(AFLambdaS340S0000000_42.get$arr$(332));
        if (s0().getData().getRecommendFrameResult() != null && (recommendFrameResult = s0().getData().getRecommendFrameResult()) != null) {
            if (TextUtils.isEmpty(recommendFrameResult.getServerAlgorithmUri())) {
                this.f13453m.LJI(new JediUnitEvent());
            }
            String localFeature = recommendFrameResult.getLocalFeature();
            if (localFeature != null) {
                this.j.setValue(localFeature);
                this.l.setValue(new C1875430ynK(true, CollectionsKt__CollectionsKt.emptyList(), localFeature));
            }
            if (!TextUtils.isEmpty(recommendFrameResult.getServerAlgorithmUri())) {
                this.i.setValue(recommendFrameResult.getServerAlgorithmUri());
                if (((Boolean) FixSlidesRecommendDecodeFrame.LIZ.getValue()).booleanValue()) {
                    String serverAlgorithmUri = recommendFrameResult.getServerAlgorithmUri();
                    Intrinsics.checkNotNull(serverAlgorithmUri);
                    if (!TextUtils.isEmpty(serverAlgorithmUri)) {
                        if (AnchorControlInfoSwitch.LIZ()) {
                            Task.BACKGROUND_EXECUTOR.execute(new RunnableC722220SEn(getCreationData(), serverAlgorithmUri));
                            return;
                        }
                        ICommonFeedService iCommonFeedServiceLIZ = CommonFeedService.LIZ();
                        String creationId = getCreationData().getEditContextModel().getCreationId();
                        if (creationId == null) {
                            creationId = C500380Jd3.LIZ();
                        }
                        if (C0T54.LIZ(getCreationData()) instanceof C0T4G) {
                            itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.VIDEO;
                        } else {
                            itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.IMAGE;
                        }
                        iCommonFeedServiceLIZ.LJFF(new ICommonFeedService.ItemSignature(creationId, itemTypeForAnchor), serverAlgorithmUri, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(recommendFrameResult.getLocalAlgorithmUri())) {
                this.i.setValue(recommendFrameResult.getLocalAlgorithmUri());
                return;
            }
        }
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = s;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).Yh().observe(this, new AObjectS287S0100000_17(this, 122));
        C0GOD c0god = (C0GOD) this.p.getValue(this, kPropertyArr[5]);
        if (c0god != null && (c694510R5yMQ = c0god.MQ()) != null) {
            c694510R5yMQ.observe(this, new C08VT() { // from class: X.0SgP
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (!RecommendFrameCommonHelper.LIZLLL) {
                        try {
                            if (new File(RecommendFrameCommonHelper.LIZIZ).exists()) {
                                FileUtils.LJIJ(RecommendFrameCommonHelper.LIZIZ);
                            }
                            if (new File(RecommendFrameCommonHelper.LIZJ).exists()) {
                                FileUtils.LJIJ(RecommendFrameCommonHelper.LIZJ);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec2.rec11", "remfrafica", "java/lang/Exception", ProfileManager.VERSION);
                            PublishCheck.LJII("removeFrameFileCache " + e);
                        }
                    }
                }
            });
        }
    }

    public final void t0(String str) {
        this.j.setValue(str);
        if (s0().getData().getRecommendFrameResult() == null) {
            InfiniProjectData data = s0().getData();
            RecommendFrameResult recommendFrameResult = new RecommendFrameResult();
            recommendFrameResult.setLocalFeature(str);
            data.setRecommendFrameResult(recommendFrameResult);
            ToolsLogUtil.i(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "onLocalFeatureFinish( create new model )");
            return;
        }
        RecommendFrameResult recommendFrameResult2 = s0().getData().getRecommendFrameResult();
        if (recommendFrameResult2 != null) {
            recommendFrameResult2.setLocalFeature(str);
        }
        ToolsLogUtil.i(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "onLocalFeatureFinish( reset old model data )");
    }

    public InfiniRecommendFrameComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 682));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(313));
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f13453m = new C694510R5y<>();
        this.n = new MutableLiveData<>();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.p = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.q = "InfiniRecommendFrameComponent";
        this.r = this;
    }

    public final void u0(C731250SfY c731250SfY, long j) {
        ICommonFeedService.ItemTypeForAnchor itemTypeForAnchor;
        if (c731250SfY == null) {
            this.f13453m.LJI(new JediUnitEvent());
            return;
        }
        final String str = c731250SfY.LIZ;
        String str2 = c731250SfY.LIZIZ;
        s0().getData().setRecommendFrameResult(c731250SfY);
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId != null && C703630Rc6.LIZ()) {
            String shootWay = getCreationData().getEditReportModel().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            C0TIU.LIZIZ("infini", creationId, shootWay, new ALambdaS954S0100000_17(this, 86));
        }
        if (!C410370FwG.LIZ(c731250SfY.LIZLLL)) {
            ArrayList arrayList = new ArrayList();
            List<C731170SfQ> list = c731250SfY.LIZLLL;
            Intrinsics.checkNotNull(list);
            for (C731170SfQ c731170SfQ : list) {
                String str3 = c731170SfQ.LIZ;
                long j2 = c731170SfQ.LIZIZ;
                FrameItem frameItem = new FrameItem(str3, 1, -1, false, null, null);
                frameItem.setTimeStamp(j2);
                arrayList.add(frameItem);
            }
            this.n.setValue(arrayList);
        }
        if (str != null && creationId != null) {
            PublishCheck.LJI(creationId, str);
            PublishCheck.LIZJ(str, creationId, j / 1000.0f, null);
            PublishCheck.LIZLLL = str;
        }
        this.j.setValue(c731250SfY.LIZJ);
        if (!TextUtils.isEmpty(str)) {
            this.i.setValue(str);
            s0().getData().getAudioData().getMusicModel().setUploadPath(str);
            if (C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(getCreationData().getCommerceModel()) && getCreationData().getMiniAppModel().getMicroAppModel() == null) {
                C530420KkP.LIZIZ(new Runnable() { // from class: X.0SfM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object value = this.a.h.getValue();
                        Activity activityLJ = C2274291DtI.LJ(this.a);
                        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        InfiniRecommendFrameComponent infiniRecommendFrameComponent = this.a;
                        ObjectContainer objectContainer = infiniRecommendFrameComponent.a;
                        Activity activityLJ2 = C2274291DtI.LJ(infiniRecommendFrameComponent);
                        Intrinsics.checkNotNull(activityLJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        LifecycleOwner lifecycleOwnerLJIIIIZZ = C0R66.LJIIIIZZ(objectContainer, (ComponentActivity) activityLJ2);
                        final String str4 = str;
                        final InfiniRecommendFrameComponent infiniRecommendFrameComponent2 = this.a;
                        C0SI2 c0si2 = new C0SI2() { // from class: X.0SfR
                            @Override // X.C0SI2
                            public final String LIZ() {
                                String str5 = str4;
                                if (str5 == null) {
                                    return "";
                                }
                                return str5;
                            }

                            @Override // X.C0SI2
                            public final InterfaceC497740JXd getCallback() {
                                final InfiniRecommendFrameComponent infiniRecommendFrameComponent3 = infiniRecommendFrameComponent2;
                                return new InterfaceC497740JXd() { // from class: X.0SfS
                                    @Override // X.InterfaceC497740JXd
                                    public final void LIZ(CommerceModel commerceModel) {
                                        infiniRecommendFrameComponent3.getCreationData().setCommerceModel(commerceModel);
                                    }
                                };
                            }
                        };
                        value.getClass();
                        C192338106j.LIZ((FragmentActivity) activityLJ, lifecycleOwnerLJIIIIZZ, c0si2);
                    }
                });
            }
            if (AnchorControlInfoSwitch.LIZ()) {
                ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
                CreationData creationData = getCreationData();
                Intrinsics.checkNotNull(str);
                executorService.execute(new RunnableC722220SEn(creationData, str));
            } else {
                ICommonFeedService iCommonFeedServiceLIZ = CommonFeedService.LIZ();
                if (C0T54.LIZ(getCreationData()) instanceof C0T4G) {
                    itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.VIDEO;
                } else {
                    itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.IMAGE;
                }
                ICommonFeedService.ItemSignature itemSignature = new ICommonFeedService.ItemSignature(creationId, itemTypeForAnchor);
                Intrinsics.checkNotNull(str);
                iCommonFeedServiceLIZ.LJFF(itemSignature, str, null);
            }
            C16YV.LIZ(new C16YW() { // from class: X.0SfP
                @Override // X.C16YW
                public final C16F2 getCallback() {
                    final InfiniRecommendFrameComponent infiniRecommendFrameComponent = this.LIZ;
                    return new C16F2() { // from class: X.0SfX
                        @Override // X.C16F2
                        public final void onSuccess(String str4, String str5) {
                            infiniRecommendFrameComponent.getCreationData().getPoiExtraModel().setPoiIdsFromZipUri(str4);
                            infiniRecommendFrameComponent.getCreationData().getPoiExtraModel().setPoiAwemeTag(str5);
                        }
                    };
                }

                @Override // X.C16YW
                public final String LIZIZ() {
                    return this.LIZ.getCreationData().poiData;
                }

                @Override // X.C16YW
                public final boolean LIZ() {
                    return Intrinsics.areEqual(CreationReviewerExtKt.LJJIJLIJ(this.LIZ.getCreationData()), "upload");
                }
            }, str, creationId);
            Map<String, String> map = C738390Sr4.LIZ;
            map.put(getCreationData().getEditContextModel().getCreationId(), str);
            map.put("server_zip_uri", str);
            map.put("embedding_uri", "");
            if (!C410370FwG.LIZ(c731250SfY.LIZLLL) && !Intrinsics.areEqual("lv_sync", getCreationData().getEditReportModel().getShootWay())) {
                ArrayList<String> arrayList2 = AICoverManager.LIZ;
                List<C731170SfQ> list2 = c731250SfY.LIZLLL;
                Intrinsics.checkNotNull(list2);
                AICoverManager.LIZIZ(list2.size(), str, new ALambdaS490S0200000_17(c731250SfY, this, 367));
            }
        } else if (!TextUtils.isEmpty(str2)) {
            this.i.setValue(str2);
            Map<String, String> map2 = C738390Sr4.LIZ;
            map2.put("embedding_uri", str2);
            map2.put("server_zip_uri", "");
        }
        if (TextUtils.isEmpty(str)) {
            this.f13453m.LJI(new JediUnitEvent());
        }
    }
}
