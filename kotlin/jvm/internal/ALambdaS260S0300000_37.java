package kotlin.jvm.internal;

import X.AbstractC1870310yf4;
import X.C0R93;
import X.C1869320ydT;
import X.C1874110ylC;
import X.C1876970ypo;
import X.C1876980ypp;
import X.C1878580ysP;
import X.C1879590yu2;
import X.C1879630yu6;
import X.C1881890yxk;
import X.C1882390yyY;
import X.C1884720z2J;
import X.C1886380z4z;
import X.C1886430z54;
import X.C1898100zNt;
import X.C1898240zO7;
import X.C1898250zO8;
import X.C1898260zO9;
import X.C1900810zSG;
import X.C1901110zSk;
import X.C1901140zSn;
import X.C1901160zSp;
import X.C1908480zed;
import X.C1908530zei;
import X.C1908960zfP;
import X.C1909640zgV;
import X.C1914680zod;
import X.C1916670zrq;
import X.C404250FmO;
import X.C756170Tee;
import X.InterfaceC1869540ydp;
import X.InterfaceC1886370z4y;
import X.InterfaceC1886640z5P;
import X.InterfaceC1901150zSo;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.animation.glflymic.GLPathAnimationTasklet;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.page.PageStage;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_PARSE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoDebugPlugin;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.view.CubeContainerView;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.node.InpaintingUploadResourceTask;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessUIComponent;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.DataRequestManager;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.DataSearchManager;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionSearch;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes32.dex */
public class ALambdaS260S0300000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS260S0300000_37(C1901160zSp c1901160zSp, Context context, InterfaceC1901150zSo interfaceC1901150zSo, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1901160zSp;
        this.l0 = context;
        this.l1 = interfaceC1901150zSo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS260S0300000_37(IImageModel iImageModel, GLPathAnimationTasklet gLPathAnimationTasklet, EPointF ePointF, int i) {
        super(1);
        this.$t = i;
        this.l0 = iImageModel;
        this.l2 = gLPathAnimationTasklet;
        this.l1 = ePointF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(DitoViewModel ditoViewModel, DitoViewModel ditoViewModel2, Ref.ObjectRef<C1914680zod> objectRef, C1908480zed c1908480zed) {
        super(1);
        this.$t = c1908480zed;
        this.l2 = ditoViewModel;
        this.l0 = ditoViewModel2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS260S0300000_37(DitoDebugPlugin ditoDebugPlugin, Ref.BooleanRef booleanRef, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = ditoDebugPlugin;
        this.l1 = booleanRef;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(NodeHolder nodeHolder, NodeHolder nodeHolder2, StretchNode stretchNode, Map.Entry<String, ? extends Object> entry) {
        super(1);
        this.$t = entry;
        this.l2 = nodeHolder;
        this.l0 = nodeHolder2;
        this.l1 = stretchNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS260S0300000_37(PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, CKGenericTemplateModel cKGenericTemplateModel, C1876970ypo c1876970ypo, int i) {
        super(1);
        this.$t = i;
        this.l2 = pixelPlasticAlbumChosenImpl;
        this.l0 = cKGenericTemplateModel;
        this.l1 = c1876970ypo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS260S0300000_37(InfiniMvDataRouter infiniMvDataRouter, CKGenericTemplateModel cKGenericTemplateModel, C1876970ypo c1876970ypo, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniMvDataRouter;
        this.l0 = cKGenericTemplateModel;
        this.l1 = c1876970ypo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(DataRequestManager dataRequestManager, DataRequestManager dataRequestManager2, InfiniPackData infiniPackData, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = dataRequestManager;
        this.l0 = dataRequestManager2;
        this.l1 = infiniPackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(DataRequestManager dataRequestManager, DataRequestManager dataRequestManager2, InfiniPackData infiniPackData, Function2<? super String, ? super List<ShootPositionCommon.ShootPosition>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = dataRequestManager;
        this.l0 = dataRequestManager2;
        this.l1 = infiniPackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(ChapterDetail chapterDetail, ChapterDetail chapterDetail2, ChapterProcessUIComponent chapterProcessUIComponent, List<? extends ChapterDetail> list) {
        super(1);
        this.$t = list;
        this.l0 = chapterDetail;
        this.l2 = chapterDetail2;
        this.l1 = chapterProcessUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(ChapterDetail chapterDetail, ChapterDetail chapterDetail2, List<? extends ChapterDetail> list, ChapterDetailProcessUIComponent chapterDetailProcessUIComponent) {
        super(1);
        this.$t = chapterDetailProcessUIComponent;
        this.l0 = chapterDetail;
        this.l1 = chapterDetail2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(ChapterDetail chapterDetail, ChapterDetail chapterDetail2, List<? extends ChapterDetail> list, ChapterProcessUIComponent chapterProcessUIComponent) {
        super(1);
        this.$t = chapterProcessUIComponent;
        this.l0 = chapterDetail;
        this.l1 = chapterDetail2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap<String, NodeHolder> concurrentHashMap2, C1869320ydT c1869320ydT, Map<String, StretchNode> map) {
        super(1);
        this.$t = map;
        this.l0 = concurrentHashMap;
        this.l1 = concurrentHashMap2;
        this.l2 = c1869320ydT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS260S0300000_37(Ref.BooleanRef booleanRef, ECImageLoadConfig eCImageLoadConfig, C1886380z4z c1886380z4z, int i) {
        super(1);
        this.$t = i;
        this.l2 = booleanRef;
        this.l1 = eCImageLoadConfig;
        this.l0 = c1886380z4z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJJIJIIJI().setValue(new C1908530zei("DATA_PARSE_SUCCESS", ((C1909640zgV) obj).LIZ, null, (C1908480zed) aLambdaS260S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element, 4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        DitoExtUtilsKt.LJIIJ((DitoViewModel) aLambdaS260S0300000_37.l2, DATA_PARSE_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJJIJIIJI().setValue(new C1908530zei("DATA_PARSE_ERROR", null, th, (C1908480zed) aLambdaS260S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        Map map = (Map) obj;
        CubeContainerView cubeContainerView = (CubeContainerView) aLambdaS260S0300000_37.l2;
        CubeInternalSchemaModel cubeInternalSchemaModel = (CubeInternalSchemaModel) aLambdaS260S0300000_37.l1;
        Map linkedHashMap = (Map) aLambdaS260S0300000_37.l0;
        cubeContainerView.getClass();
        if (map != null && !map.isEmpty()) {
            cubeContainerView.LIZIZ();
            IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
            if (iPoiLynxKitDelegate != null) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                IPoiLynxKitDelegate.DefaultImpls.updateDataWithGlobalProps$default(iPoiLynxKitDelegate, cubeInternalSchemaModel, map, null, linkedHashMap, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_status", 0);
        ((AlbumAutoFilmChosenResultImpl) aLambdaS260S0300000_37.l2).LJ(creativeMobEvent);
        creativeMobEvent.appendParam("video_cnt", ((Ref.IntRef) aLambdaS260S0300000_37.l1).element);
        creativeMobEvent.appendParam("pic_cnt", ((Ref.IntRef) aLambdaS260S0300000_37.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        Map map = (Map) obj;
        com.bytedance.ies.ugc.aweme.cube.CubeContainerView cubeContainerView = (com.bytedance.ies.ugc.aweme.cube.CubeContainerView) aLambdaS260S0300000_37.l2;
        com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel = (com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel) aLambdaS260S0300000_37.l1;
        Map linkedHashMap = (Map) aLambdaS260S0300000_37.l0;
        cubeContainerView.getClass();
        if (map != null && !map.isEmpty()) {
            cubeContainerView.LIZIZ();
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
            if (iPoiLynxKitDelegate != null) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                IPoiLynxKitDelegate.DefaultImpls.updateDataWithGlobalProps$default(iPoiLynxKitDelegate, cubeInternalSchemaModel, map, null, linkedHashMap, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        ChapterDetail chapterDetail = (ChapterDetail) aLambdaS260S0300000_37.l0;
        return C1898260zO9.LIZ(postState, false, null, null, null, new C1898240zO7(chapterDetail, ((List) aLambdaS260S0300000_37.l1).indexOf(chapterDetail), null, C1898100zNt.LIZ((ChapterDetail) aLambdaS260S0300000_37.l0, ((ChapterDetailProcessUIComponent) aLambdaS260S0300000_37.l2).s0())), false, null, 223);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        List list = (List) obj;
        C1881890yxk c1881890yxkLIZIZ = ((DataRequestManager) aLambdaS260S0300000_37.l2).LIZIZ.LIZIZ(((InfiniPackData) aLambdaS260S0300000_37.l0).getUuid());
        if (c1881890yxkLIZIZ != null) {
            c1881890yxkLIZIZ.LIZ = false;
        }
        Function2 function2 = (Function2) aLambdaS260S0300000_37.l1;
        String uuid = ((InfiniPackData) aLambdaS260S0300000_37.l0).getUuid();
        Intrinsics.checkNotNull(list);
        function2.invoke(uuid, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        C1881890yxk c1881890yxkLIZIZ = ((DataRequestManager) aLambdaS260S0300000_37.l2).LIZIZ.LIZIZ(((InfiniPackData) aLambdaS260S0300000_37.l0).getUuid());
        if (c1881890yxkLIZIZ != null) {
            c1881890yxkLIZIZ.LIZ = false;
        }
        ((Function1) aLambdaS260S0300000_37.l1).invoke(((InfiniPackData) aLambdaS260S0300000_37.l0).getUuid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        ((DataSearchManager) aLambdaS260S0300000_37.l2).LIZIZ = null;
        ((Function2) aLambdaS260S0300000_37.l1).invoke(((InfiniPackData) aLambdaS260S0300000_37.l0).getUuid(), ((DataSearchManager) aLambdaS260S0300000_37.l2).LIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJJIJIIJI().setValue(new C1908530zei("DATA_PARSE_SUCCESS", ((C1909640zgV) obj).LIZ, null, (C1908480zed) aLambdaS260S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        ECImageLoadConfig eCImageLoadConfig;
        C404250FmO c404250FmO;
        InterfaceC1886640z5P interfaceC1886640z5PLIZJ;
        String str;
        InterfaceC1886370z4y appendFirstUrlQueryParams = (InterfaceC1886370z4y) obj;
        Intrinsics.checkNotNullParameter(appendFirstUrlQueryParams, "$this$appendFirstUrlQueryParams");
        if (!appendFirstUrlQueryParams.LIZJ("ec_edited")) {
            if (((Ref.BooleanRef) aLambdaS260S0300000_37.l2).element) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            appendFirstUrlQueryParams.LIZ("ec_edited", str);
        }
        ImageExperiments imageExperiments = ImageExperiments.LIZ;
        imageExperiments.getClass();
        if (((Boolean) ImageExperiments.LJIJ.getValue()).booleanValue() && (((eCImageLoadConfig = (ECImageLoadConfig) aLambdaS260S0300000_37.l1) == null || eCImageLoadConfig.LIZ) && !appendFirstUrlQueryParams.LIZJ("ec_rgb565") && (c404250FmO = (C404250FmO) ImageExperiments.LJIJI.getValue(imageExperiments, ImageExperiments.LIZIZ[0])) != null)) {
            C1886380z4z c1886380z4z = (C1886380z4z) aLambdaS260S0300000_37.l0;
            if (c1886380z4z != null) {
                interfaceC1886640z5PLIZJ = C1884720z2J.LIZJ(c1886380z4z);
            } else {
                interfaceC1886640z5PLIZJ = null;
            }
            if (C1886430z54.LIZIZ(c404250FmO, c1886380z4z, interfaceC1886640z5PLIZJ)) {
                appendFirstUrlQueryParams.LIZ("ec_rgb565", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        C1908530zei it = (C1908530zei) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoDebugPlugin) aLambdaS260S0300000_37.l2).LJI();
        if (Intrinsics.areEqual(it.LIZ, "API_REQUEST_ERROR")) {
            IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
            if (iPoiDebugService != null) {
                iPoiDebugService.setCheckMobEnable(false, false);
            }
            ((Ref.BooleanRef) aLambdaS260S0300000_37.l1).element = true;
        } else if (Intrinsics.areEqual(it.LIZ, "DATA_REFRESH")) {
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS260S0300000_37.l0;
            int i = intRef.element + 1;
            intRef.element = i;
            if (i == 2) {
                IPoiDebugService iPoiDebugService2 = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
                if (iPoiDebugService2 != null) {
                    iPoiDebugService2.setCheckMobEnable(false, false);
                }
                ((Ref.BooleanRef) aLambdaS260S0300000_37.l1).element = true;
            }
        }
        IPoiDebugService iPoiDebugService3 = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
        if (iPoiDebugService3 != null) {
            iPoiDebugService3.onDitoRequestProcess(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        InterfaceC1869540ydp vmRuntime;
        Map map = (Map) obj;
        TempoView tempoView = ((NodeHolder) aLambdaS260S0300000_37.l2).LJIILIIL;
        if (tempoView != null && (vmRuntime = tempoView.getVmRuntime()) != null) {
            vmRuntime.LJII(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(((StretchNode) aLambdaS260S0300000_37.l0).getInstanceId(), String.valueOf(((Map.Entry) aLambdaS260S0300000_37.l1).getValue()), map)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aLambdaS260S0300000_37.l1;
        int i = 0;
        for (Object obj2 : it) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj2;
            if (i < list.size()) {
                C1878580ysP c1878580ysP = (C1878580ysP) list.get(i);
                c1878580ysP.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1878580ysP.LIZJ = str;
            }
            i = i2;
        }
        ((InpaintingUploadResourceTask) aLambdaS260S0300000_37.l2).c.LIZ.invoke((List) aLambdaS260S0300000_37.l1);
        ((C0R93) aLambdaS260S0300000_37.l0).LIZIZ(null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) throws InterruptedException {
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl = (PixelPlasticAlbumChosenImpl) aLambdaS260S0300000_37.l2;
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) aLambdaS260S0300000_37.l0;
        List<C756170Tee> list = ((C1876970ypo) aLambdaS260S0300000_37.l1).LIZLLL;
        pixelPlasticAlbumChosenImpl.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1876980ypp c1876980yppLJIIL = null;
        if (!ExtensionKt.LJI(cKGenericTemplateModel)) {
            c1876980yppLJIIL = pixelPlasticAlbumChosenImpl.LJIIL(cKGenericTemplateModel, list, null);
        }
        C1876970ypo c1876970ypo = new C1876970ypo(true, 1, PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS, list, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, c1876980yppLJIIL, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4608);
        Result.m1866constructorimpl(c1876970ypo);
        it.resumeWith(c1876970ypo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        AVMusic aVMusic;
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                C1900810zSG.LJIIIIZZ((AVMusic) it.next());
            }
            List<AVMusic> listLIZ = C1901110zSk.LIZ(0, mutableList, false);
            C1901160zSp c1901160zSp = (C1901160zSp) aLambdaS260S0300000_37.l2;
            c1901160zSp.LIZ = listLIZ;
            Context context = (Context) aLambdaS260S0300000_37.l0;
            if (listLIZ != null) {
                aVMusic = listLIZ.get(0);
            } else {
                aVMusic = null;
            }
            InterfaceC1901150zSo interfaceC1901150zSo = (InterfaceC1901150zSo) aLambdaS260S0300000_37.l1;
            c1901160zSp.getClass();
            C1879590yu2.LIZJ(context, aVMusic, new C1901140zSn(interfaceC1901150zSo, c1901160zSp, true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        ChapterDetail chapterDetail = (ChapterDetail) aLambdaS260S0300000_37.l0;
        C1898240zO7 c1898240zO7 = new C1898240zO7(chapterDetail, -1, Boolean.FALSE, C1898100zNt.LIZ(chapterDetail, ((ChapterProcessUIComponent) aLambdaS260S0300000_37.l2).s0()));
        List list = (List) aLambdaS260S0300000_37.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ChapterDetail) it.next()).getTimestamp()));
        }
        return C1898250zO8.LIZ(postState, false, arrayList, null, null, c1898240zO7, null, false, null, 3835);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        ChapterDetail chapterDetail = (ChapterDetail) aLambdaS260S0300000_37.l0;
        C1898240zO7 c1898240zO7 = new C1898240zO7(chapterDetail, ((List) aLambdaS260S0300000_37.l1).indexOf(chapterDetail), null, C1898100zNt.LIZ((ChapterDetail) aLambdaS260S0300000_37.l0, ((ChapterProcessUIComponent) aLambdaS260S0300000_37.l2).s0()));
        List list = (List) aLambdaS260S0300000_37.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ChapterDetail) it.next()).getTimestamp()));
        }
        return C1898250zO8.LIZ(postState, false, arrayList, null, null, null, c1898240zO7, false, null, 3579);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) throws InterruptedException {
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniMvDataRouter infiniMvDataRouter = (InfiniMvDataRouter) aLambdaS260S0300000_37.l2;
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) aLambdaS260S0300000_37.l0;
        List<C756170Tee> list = ((C1876970ypo) aLambdaS260S0300000_37.l1).LIZLLL;
        infiniMvDataRouter.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1876980ypp c1876980yppLJFF = null;
        if (!ExtensionKt.LJI(cKGenericTemplateModel)) {
            c1876980yppLJFF = infiniMvDataRouter.LJFF(cKGenericTemplateModel, list, null);
        }
        C1876970ypo c1876970ypo = new C1876970ypo(true, 1, PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS, list, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, c1876980yppLJFF, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4608);
        Result.m1866constructorimpl(c1876970ypo);
        it.resumeWith(c1876970ypo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        ShootPositionSearch.ShootPositionSearchResponse shootPositionSearchResponse = (ShootPositionSearch.ShootPositionSearchResponse) obj;
        DataSearchManager dataSearchManager = (DataSearchManager) aLambdaS260S0300000_37.l2;
        dataSearchManager.LIZIZ = null;
        C1882390yyY c1882390yyY = dataSearchManager.LIZ;
        List<ShootPositionCommon.ShootPosition> list = c1882390yyY.LIZIZ;
        List<ShootPositionCommon.ShootPosition> listEmptyList = shootPositionSearchResponse.positionList;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        list.addAll(listEmptyList);
        long j = shootPositionSearchResponse.nextCursor;
        boolean z = !shootPositionSearchResponse.hasMore;
        String keyword = c1882390yyY.LIZ;
        c1882390yyY.getClass();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        dataSearchManager.LIZ = new C1882390yyY(keyword, z, j, list);
        Function3 function3 = (Function3) aLambdaS260S0300000_37.l1;
        String uuid = ((InfiniPackData) aLambdaS260S0300000_37.l0).getUuid();
        C1882390yyY c1882390yyY2 = ((DataSearchManager) aLambdaS260S0300000_37.l2).LIZ;
        function3.invoke(uuid, c1882390yyY2.LIZIZ, Boolean.valueOf(c1882390yyY2.LIZLLL));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        ((DitoViewModel) aLambdaS260S0300000_37.l2).getClass();
        DitoExtUtilsKt.LJIIJ((DitoViewModel) aLambdaS260S0300000_37.l2, API_REQUEST_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJJIJIIJI().setValue(new C1908530zei("API_REQUEST_ERROR", null, th, (C1908480zed) aLambdaS260S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element, 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发生错误(doOnError)：");
        sb.append(th.getMessage());
        c1916670zrq.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        DitoExtUtilsKt.LJIIJ((DitoViewModel) aLambdaS260S0300000_37.l2, DATA_PARSE_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJJIJIIJI().setValue(new C1908530zei("DATA_PARSE_ERROR", null, th, (C1908480zed) aLambdaS260S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element, 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        ((DitoViewModel) aLambdaS260S0300000_37.l2).getClass();
        DitoExtUtilsKt.LJIIJ((DitoViewModel) aLambdaS260S0300000_37.l2, API_REQUEST_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJJIJIIJI().setValue(new C1908530zei("API_REQUEST_ERROR", null, th, (C1908480zed) aLambdaS260S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element, 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        String sessionType;
        DitoPageInfo pageInfo;
        String pageKey;
        DitoPage dynamicNode = (DitoPage) obj;
        Intrinsics.checkNotNullParameter(dynamicNode, "dynamicNode");
        ((DitoViewModel) aLambdaS260S0300000_37.l2).x = dynamicNode;
        Dito dito = Dito.LIZ;
        DitoPageInfo pageInfo2 = dynamicNode.getPageInfo();
        if (pageInfo2 != null && (pageKey = pageInfo2.getPageKey()) != null) {
            DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS260S0300000_37.l2;
            ditoViewModel.getClass();
            ditoViewModel.e = pageKey;
        }
        DitoPageInfo pageInfo3 = dynamicNode.getPageInfo();
        if (pageInfo3 != null) {
            sessionType = pageInfo3.getSessionType();
        } else {
            sessionType = null;
        }
        if (!TextUtils.isEmpty(sessionType) && (pageInfo = dynamicNode.getPageInfo()) != null) {
            pageInfo.getSessionType();
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ((DitoViewModel) aLambdaS260S0300000_37.l2).r).get("body");
        if (copyOnWriteArrayList != null) {
            arrayList.addAll(copyOnWriteArrayList);
        }
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJIL().setValue(new C1908960zfP());
        DitoViewModel ditoViewModel2 = (DitoViewModel) aLambdaS260S0300000_37.l2;
        C1909640zgV c1909640zgVLIZIZ = ditoViewModel2.j.LIZIZ(dynamicNode, ditoViewModel2.q, ditoViewModel2.r);
        DitoViewModel ditoViewModel3 = (DitoViewModel) aLambdaS260S0300000_37.l2;
        C1908480zed c1908480zed = (C1908480zed) aLambdaS260S0300000_37.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS260S0300000_37.l0;
        ditoViewModel3.g.LJIL().setValue(new C1908960zfP(null, null, false));
        if (dynamicNode.hasRoot()) {
            ditoViewModel3.g.LJJIJIIJI().setValue(new C1908530zei("DATA_REFRESH", dynamicNode, null, c1908480zed, (C1914680zod) objectRef.element, 4));
        } else {
            ditoViewModel3.g.LJJIJIIJI().setValue(new C1908530zei("DATA_UPDATE", dynamicNode, null, c1908480zed, (C1914680zod) objectRef.element, 4));
        }
        c1909640zgVLIZIZ.LIZLLL = arrayList;
        return c1909640zgVLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        NodeHolder nodeHolder;
        AbstractC1870310yf4 abstractC1870310yf4LIZLLL;
        View viewLJIILL;
        StretchNode stretchNode;
        StretchNode currentStretchNode = (StretchNode) obj;
        Intrinsics.checkNotNullParameter(currentStretchNode, "currentStretchNode");
        String id = currentStretchNode.getId();
        if (!currentStretchNode.getLazyBuildView() && (nodeHolder = (NodeHolder) ((ConcurrentHashMap) aLambdaS260S0300000_37.l0).get(id)) != null && (abstractC1870310yf4LIZLLL = ((C1869320ydT) aLambdaS260S0300000_37.l1).LIZ.LIZLLL(currentStretchNode.getTagName())) != null) {
            String parentId = currentStretchNode.getParentId();
            NodeHolder nodeHolder2 = null;
            if ((parentId == null || (stretchNode = (StretchNode) ((Map) aLambdaS260S0300000_37.l2).get(parentId)) == null || (nodeHolder2 = (NodeHolder) ((ConcurrentHashMap) aLambdaS260S0300000_37.l0).get(stretchNode.getId())) == null) && (viewLJIILL = nodeHolder.LJIILL()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIILL, new FrameLayout.LayoutParams(-2, -2));
            }
            if (!abstractC1870310yf4LIZLLL.LJFF() && nodeHolder2 != null) {
                nodeHolder2.LJIIJ(nodeHolder, currentStretchNode);
            }
            if (!abstractC1870310yf4LIZLLL.LJFF() && nodeHolder2 != null) {
                nodeHolder2.LJII(nodeHolder);
                nodeHolder2.LIZIZ(nodeHolder);
                nodeHolder2.LIZ(nodeHolder);
            }
            nodeHolder.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniMvDataRouter infiniMvDataRouter = (InfiniMvDataRouter) aLambdaS260S0300000_37.l2;
        List list = (List) aLambdaS260S0300000_37.l1;
        List list2 = (List) aLambdaS260S0300000_37.l0;
        infiniMvDataRouter.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(InfiniMvDataRouter.LJ((C1879630yu6) obj2, (PixelRequireMaterial) list2.get(i)));
            i = i2;
        }
        if (list.size() == arrayList.size()) {
            C1876970ypo c1876970ypo = new C1876970ypo(true, 1, PixelPlasticAlbumChosenImpl.DownloadResult.COPY_SUCCESS, arrayList, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, null, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4864);
            Result.m1866constructorimpl(c1876970ypo);
            it.resumeWith(c1876970ypo);
        } else {
            C1876970ypo c1876970ypo2 = new C1876970ypo(false, 1, PixelPlasticAlbumChosenImpl.DownloadResult.COPY_FAIL, arrayList, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, null, null, null, 0L, 7936);
            Result.m1866constructorimpl(c1876970ypo2);
            it.resumeWith(c1876970ypo2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        Object obj2;
        String sessionType;
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        DitoPage dynamicNode = (DitoPage) obj;
        Intrinsics.checkNotNullParameter(dynamicNode, "dynamicNode");
        ((DitoViewModel) aLambdaS260S0300000_37.l2).x = dynamicNode;
        Dito dito = Dito.LIZ;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行中 ");
        DitoPageInfo pageInfo2 = dynamicNode.getPageInfo();
        if (pageInfo2 != null && (data = pageInfo2.getData()) != null) {
            obj2 = data.get("chunk_name");
        } else {
            obj2 = null;
        }
        sb.append(obj2);
        c1916670zrq.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        DitoPageInfo pageInfo3 = dynamicNode.getPageInfo();
        if (pageInfo3 != null) {
            sessionType = pageInfo3.getSessionType();
        } else {
            sessionType = null;
        }
        if (!TextUtils.isEmpty(sessionType) && (pageInfo = dynamicNode.getPageInfo()) != null) {
            pageInfo.getSessionType();
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ((DitoViewModel) aLambdaS260S0300000_37.l2).r).get("body");
        if (copyOnWriteArrayList != null) {
            arrayList.addAll(copyOnWriteArrayList);
        }
        ((DitoViewModel) aLambdaS260S0300000_37.l2).g.LJIL().setValue(new C1908960zfP());
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS260S0300000_37.l2;
        C1909640zgV c1909640zgVLIZIZ = ditoViewModel.j.LIZIZ(dynamicNode, ditoViewModel.q, ditoViewModel.r);
        DitoViewModel ditoViewModel2 = (DitoViewModel) aLambdaS260S0300000_37.l2;
        C1908480zed c1908480zed = (C1908480zed) aLambdaS260S0300000_37.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS260S0300000_37.l0;
        ditoViewModel2.g.LJIL().setValue(new C1908960zfP(null, null, false));
        if (dynamicNode.hasRoot()) {
            ditoViewModel2.g.LJJIJIIJI().setValue(new C1908530zei("DATA_REFRESH", dynamicNode, null, c1908480zed, (C1914680zod) objectRef.element, 4));
        } else {
            ditoViewModel2.g.LJJIJIIJI().setValue(new C1908530zei("DATA_UPDATE", dynamicNode, null, c1908480zed, (C1914680zod) objectRef.element, 4));
        }
        c1909640zgVLIZIZ.LIZLLL = arrayList;
        return c1909640zgVLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, X.0zod] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        DitoPage ditoPage;
        ?? r9 = (C1914680zod) obj;
        ((DitoViewModel) aLambdaS260S0300000_37.l2).getClass();
        ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element = r9;
        if (r9 != 0 && (ditoPage = r9.LIZ) != null && ditoPage.hasRoot()) {
            ((DitoViewModel) aLambdaS260S0300000_37.l2).LJIJI(r9);
        }
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS260S0300000_37.l2;
        PageStage pageStage = PageStage.PARSE;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.E = pageStage;
        ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37((DitoViewModel) aLambdaS260S0300000_37.l2, (C1914680zod) r9, 39);
        if (r9 != 0) {
            DitoViewModel ditoViewModel2 = (DitoViewModel) aLambdaS260S0300000_37.l2;
            C1908480zed c1908480zed = (C1908480zed) aLambdaS260S0300000_37.l1;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS260S0300000_37.l0;
            ditoViewModel2.D.putAll(r9.LIZIZ);
            DitoPage ditoPage2 = r9.LIZ;
            if (ditoPage2 != null) {
                ditoViewModel2.g.LJJIJIIJI().setValue(new C1908530zei("API_REQUEST_SUCCESS", ditoPage2, null, c1908480zed, (C1914680zod) objectRef.element, 4));
                return Unit.INSTANCE;
            }
            aLambdaS562S0200000_37.invoke();
            throw new KotlinNothingValueException();
        }
        aLambdaS562S0200000_37.invoke();
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS260S0300000_37 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS260S0300000_37.invoke$1(kotlin.jvm.internal.ALambdaS260S0300000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, X.0zod] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS260S0300000_37 aLambdaS260S0300000_37, Object obj) {
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        List<String> list;
        Map<String, DitoNode> nodes;
        List<String> list2;
        DitoPage ditoPage;
        ?? r13 = (C1914680zod) obj;
        ((DitoViewModel) aLambdaS260S0300000_37.l2).getClass();
        ((Ref.ObjectRef) aLambdaS260S0300000_37.l0).element = r13;
        if (r13 != 0 && (ditoPage = r13.LIZ) != null && ditoPage.hasRoot()) {
            ((DitoViewModel) aLambdaS260S0300000_37.l2).LJIJI(r13);
        }
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS260S0300000_37.l2;
        PageStage pageStage = PageStage.PARSE;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.E = pageStage;
        ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37((DitoViewModel) aLambdaS260S0300000_37.l2, (C1914680zod) r13, 38);
        if (r13 != 0) {
            DitoViewModel ditoViewModel2 = (DitoViewModel) aLambdaS260S0300000_37.l2;
            C1908480zed c1908480zed = (C1908480zed) aLambdaS260S0300000_37.l1;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS260S0300000_37.l0;
            ditoViewModel2.D.putAll(r13.LIZIZ);
            DitoPage ditoPage2 = r13.LIZ;
            if (ditoPage2 != null) {
                if (ditoViewModel2.v) {
                    Map<String, List<String>> layout = ditoPage2.getLayout();
                    if (layout != null && !layout.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z || (nodes = ditoPage2.getNodes()) == null || nodes.isEmpty() || ((list2 = ditoPage2.getLayout().get("root")) != null && list2.isEmpty())) {
                        ditoViewModel2.x = ditoPage2;
                        Dito dito = Dito.LIZ;
                        ditoViewModel2.D.putAll(r13.LIZIZ);
                        ditoViewModel2.v = false;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dito request return ditopage invalid, layout: ");
                        Map<String, List<String>> layout2 = ditoPage2.getLayout();
                        Integer numValueOf3 = null;
                        if (layout2 != null) {
                            numValueOf = Integer.valueOf(layout2.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(", nodes: ");
                        Map<String, DitoNode> nodes2 = ditoPage2.getNodes();
                        if (nodes2 != null) {
                            numValueOf2 = Integer.valueOf(nodes2.size());
                        } else {
                            numValueOf2 = null;
                        }
                        sb.append(numValueOf2);
                        sb.append(", root: ");
                        Map<String, List<String>> layout3 = ditoPage2.getLayout();
                        if (layout3 != null && (list = layout3.get("root")) != null) {
                            numValueOf3 = Integer.valueOf(list.size());
                        }
                        sb.append(numValueOf3);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                ditoViewModel2.g.LJJIJIIJI().setValue(new C1908530zei("API_REQUEST_SUCCESS", ditoPage2, null, c1908480zed, (C1914680zod) objectRef.element, 4));
                ((DitoViewModel) aLambdaS260S0300000_37.l2).v = false;
                return Unit.INSTANCE;
            }
            aLambdaS562S0200000_37.invoke();
            throw new KotlinNothingValueException();
        }
        aLambdaS562S0200000_37.invoke();
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(DataSearchManager dataSearchManager, DataSearchManager dataSearchManager2, Function3<? super String, ? super List<ShootPositionCommon.ShootPosition>, ? super Boolean, Unit> function3, InfiniPackData infiniPackData) {
        super(1);
        this.$t = infiniPackData;
        this.l2 = dataSearchManager;
        this.l1 = dataSearchManager2;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(DataSearchManager dataSearchManager, DataSearchManager dataSearchManager2, Function2<? super String, ? super List<ShootPositionCommon.ShootPosition>, Unit> function2, InfiniPackData infiniPackData) {
        super(1);
        this.$t = infiniPackData;
        this.l2 = dataSearchManager;
        this.l1 = dataSearchManager2;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(com.bytedance.ies.ugc.aweme.cube.CubeContainerView cubeContainerView, com.bytedance.ies.ugc.aweme.cube.CubeContainerView cubeContainerView2, com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l2 = cubeContainerView;
        this.l1 = cubeContainerView2;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(InpaintingUploadResourceTask inpaintingUploadResourceTask, InpaintingUploadResourceTask inpaintingUploadResourceTask2, List<C1878580ysP> list, C0R93 c0r93) {
        super(1);
        this.$t = c0r93;
        this.l2 = inpaintingUploadResourceTask;
        this.l1 = inpaintingUploadResourceTask2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(DitoViewModel ditoViewModel, DitoViewModel ditoViewModel2, C1908480zed c1908480zed, Ref.ObjectRef<C1914680zod> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = ditoViewModel;
        this.l1 = ditoViewModel2;
        this.l0 = c1908480zed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(InfiniMvDataRouter infiniMvDataRouter, InfiniMvDataRouter infiniMvDataRouter2, List<? extends C1879630yu6> list, List<PixelRequireMaterial> list2) {
        super(1);
        this.$t = list2;
        this.l2 = infiniMvDataRouter;
        this.l1 = infiniMvDataRouter2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS260S0300000_37(CubeContainerView cubeContainerView, CubeContainerView cubeContainerView2, CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l2 = cubeContainerView;
        this.l1 = cubeContainerView2;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS260S0300000_37(AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l2 = albumAutoFilmChosenResultImpl;
        this.l1 = intRef;
        this.l0 = intRef2;
    }
}
