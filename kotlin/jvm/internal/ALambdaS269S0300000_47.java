package kotlin.jvm.internal;

import X.AbstractC2222941Bsf;
import X.C1C0G;
import X.C1C0L;
import X.C1F2C;
import X.C2221951Br4;
import X.C2222001Br9;
import X.C2222011BrA;
import X.C2222501Brx;
import X.C2222511Bry;
import X.C2222921Bsd;
import X.C2222931Bse;
import X.C2223141Bsz;
import X.C342801Ep;
import X.InterfaceC1241404mf;
import X.InterfaceC2221041Bpb;
import X.InterfaceC2223221Bt7;
import X.RunnableC2221901Bqz;
import android.app.Activity;
import android.app.Application;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content.ChapterContentReaderPage;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.cpapi.impl.handler.innerability.guidewindow.UpdateExitGuideWindowInfoApiHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback;
import com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity$mobClickModuleSize$1;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import com.ttreader.tthtmlparser.dyreader.TTEpubChapter;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes43.dex */
public class ALambdaS269S0300000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(PangolinAdSdkServiceImpl pangolinAdSdkServiceImpl, Application application, PangolinAdSdkServiceInitCallback pangolinAdSdkServiceInitCallback, int i) {
        super(1);
        this.$t = i;
        this.l2 = pangolinAdSdkServiceImpl;
        this.l0 = application;
        this.l1 = pangolinAdSdkServiceInitCallback;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPool.postMain(new ALambdaS164S0400000_47((ChapterContentReaderPage) aLambdaS269S0300000_47.l1, (GeneralElement) aLambdaS269S0300000_47.l2, it, (C2222921Bsd) aLambdaS269S0300000_47.l0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        ((PangolinAdSdkServiceImpl) aLambdaS269S0300000_47.l2).init((Application) aLambdaS269S0300000_47.l0, (PangolinAdSdkServiceInitCallback) aLambdaS269S0300000_47.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        Pipeline pipeline = (Pipeline) obj;
        ExtKt.LIZJ("BSTModelManager", new ALambdaS878S0100000_47(aLambdaS269S0300000_47, 0));
        Set<C1F2C> set = ((BSTNodeCreatorManager) aLambdaS269S0300000_47.l2).LIZ.get((Activity) aLambdaS269S0300000_47.l0);
        if (set != null) {
            set.remove((C1F2C) aLambdaS269S0300000_47.l1);
        }
        BSTNodeCreatorManager bSTNodeCreatorManager = (BSTNodeCreatorManager) aLambdaS269S0300000_47.l2;
        C1F2C c1f2c = (C1F2C) aLambdaS269S0300000_47.l1;
        bSTNodeCreatorManager.getClass();
        BSTNodeCreatorManager.LJ(c1f2c, pipeline);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        ExtKt.LIZJ("BSTModelManager", new ALambdaS221S1100000_47(aLambdaS269S0300000_47, (String) obj, 0));
        Set<C1F2C> set = ((BSTNodeCreatorManager) aLambdaS269S0300000_47.l2).LIZ.get((Activity) aLambdaS269S0300000_47.l0);
        if (set != null) {
            set.remove((C1F2C) aLambdaS269S0300000_47.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        ExtKt.LIZJ("BSTModelManager", new ALambdaS221S1100000_47(aLambdaS269S0300000_47, (String) obj, 1));
        Set<C1F2C> set = ((BSTNodeCreatorManager) aLambdaS269S0300000_47.l2).LIZ.get((Activity) aLambdaS269S0300000_47.l0);
        if (set != null) {
            set.remove((C1F2C) aLambdaS269S0300000_47.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ConcurrentHashMap<String, AbstractC2222941Bsf<View>> concurrentHashMap = ((PageFactory) aLambdaS269S0300000_47.l2).LJIILIIL;
        String elementId = ((PageElement) aLambdaS269S0300000_47.l0).getElementId();
        UUID uuid = (UUID) aLambdaS269S0300000_47.l1;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        concurrentHashMap.put(elementId, new C2222931Bse(uuid, it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ConcurrentHashMap<String, AbstractC2222941Bsf<View>> concurrentHashMap = ((PageFactory) aLambdaS269S0300000_47.l2).LJIILIIL;
        String elementId = ((PageElement) aLambdaS269S0300000_47.l0).getElementId();
        UUID uuid = (UUID) aLambdaS269S0300000_47.l1;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        concurrentHashMap.put(elementId, new C2222931Bse(uuid, it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        Canvas it = (Canvas) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TTEpubChapter tTEpubChapter = ((C2222501Brx) aLambdaS269S0300000_47.l0).LIZJ;
        int i = ((C2222511Bry) aLambdaS269S0300000_47.l1).LJ;
        final C2223141Bsz c2223141Bsz = (C2223141Bsz) aLambdaS269S0300000_47.l2;
        tTEpubChapter.DrawPage(it, i, true, true, new InterfaceC2223221Bt7() { // from class: X.1Brs
            @Override // X.InterfaceC2223221Bt7
            public final /* synthetic */ void LIZJ() {
            }

            @Override // X.InterfaceC2223221Bt7
            public final /* synthetic */ void LIZLLL() {
            }

            @Override // X.InterfaceC2223221Bt7
            public final /* synthetic */ void LJ() {
            }

            @Override // X.InterfaceC2223221Bt7
            public final /* synthetic */ void LJFF() {
            }

            @Override // X.InterfaceC2223221Bt7
            public final int LIZ() {
                return c2223141Bsz.LJFF;
            }

            @Override // X.InterfaceC2223221Bt7
            public final void LIZIZ(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.dux.toast.PopupToast] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        if (((PostTabSerialStyleComponent) aLambdaS269S0300000_47.l2).f) {
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS269S0300000_47.l1;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS269S0300000_47.l0;
            final PostTabSerialStyleComponent postTabSerialStyleComponent = (PostTabSerialStyleComponent) aLambdaS269S0300000_47.l2;
            objectRef.element = DuxToastV2.LJ(duxToastV2, fragmentActivity, new InterfaceC1241404mf() { // from class: X.1Br5
                @Override // X.InterfaceC1241404mf
                public final void LIZ(PopupToast toast) {
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    Disposable disposable = postTabSerialStyleComponent.g;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    postTabSerialStyleComponent.f = false;
                    C2221951Br4 c2221951Br4 = PostTabSerialStyleComponent.f11878m;
                    IDuxToastOperation iDuxToastOperation = objectRef.element;
                    c2221951Br4.getClass();
                    C2221951Br4.LIZ(iDuxToastOperation);
                }
            }, true, true, null, 48);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        ((PostTabSerialStyleComponent) aLambdaS269S0300000_47.l2).f = false;
        C2221951Br4 c2221951Br4 = PostTabSerialStyleComponent.f11878m;
        IDuxToastOperation iDuxToastOperation = (IDuxToastOperation) ((Ref.ObjectRef) aLambdaS269S0300000_47.l1).element;
        c2221951Br4.getClass();
        C2221951Br4.LIZ(iDuxToastOperation);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS269S0300000_47.l0;
        String string = fragmentActivity.getString(R.string.__res_0x7f1170c9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        IDuxToastOperation iDuxToastOperationLJFF = duxToastV2.LJFF(fragmentActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
        if (iDuxToastOperationLJFF != null) {
            iDuxToastOperationLJFF.makeShow(3000, 17);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        ((Ref.BooleanRef) aLambdaS269S0300000_47.l1).element = true;
        ((HandlerThread) aLambdaS269S0300000_47.l0).quit();
        if (((DiskManagerActivity) aLambdaS269S0300000_47.l2).y1 && C342801Ep.LIZ) {
            DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS269S0300000_47.l2;
            IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
            diskManagerActivity.X3("all");
            ((DiskManagerActivity) aLambdaS269S0300000_47.l2).X4(C2222011BrA.LIZ);
        } else {
            C2222011BrA.LIZ.getClass();
            C2222011BrA.LJFF = 0.0d;
            DiskManagerActivity diskManagerActivity2 = (DiskManagerActivity) aLambdaS269S0300000_47.l2;
            IStorageManagerService iStorageManagerService2 = DiskManagerActivity.v2;
            diskManagerActivity2.X3("all");
            ((DiskManagerActivity) aLambdaS269S0300000_47.l2).o4().setText("0KB");
            DiskManagerActivity diskManagerActivity3 = (DiskManagerActivity) aLambdaS269S0300000_47.l2;
            diskManagerActivity3.a4((DuxButton) diskManagerActivity3.p.getValue(), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS269S0300000_47.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((UpdateExitGuideWindowInfoApiHandler) aLambdaS269S0300000_47.l2).getCurrentApiRuntime();
        C1C0L c1c0l = new C1C0L();
        c1c0l.LIZ.put("taskId", ((C1C0G) aLambdaS269S0300000_47.l1).LIZIZ);
        c1c0l.LIZ.put("logId", (String) obj);
        c1c0l.LIZ.put("result", Boolean.TRUE);
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onUpdateExitGuideWindowInfoResult", new BdpCpApiInvokeParam(c1c0l.LIZ)).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS269S0300000_47 aLambdaS269S0300000_47, Object obj) {
        ArrayList arrayList;
        int size;
        File fileLIZIZ;
        double dLIZ;
        String strRelease;
        String str;
        String module;
        String module2;
        String module3;
        String module4;
        String module5;
        String module6;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
        int i = 1;
        if (storageList != null) {
            DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS269S0300000_47.l2;
            arrayList = new ArrayList();
            for (Object obj2 : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj2;
                String str2 = diskDeepCleanActivity.g;
                if (interfaceC2221041Bpb != null) {
                    module4 = interfaceC2221041Bpb.getModule();
                } else {
                    module4 = null;
                }
                if (!Intrinsics.areEqual(str2, module4)) {
                    String str3 = diskDeepCleanActivity.h;
                    if (interfaceC2221041Bpb != null) {
                        module5 = interfaceC2221041Bpb.getModule();
                    } else {
                        module5 = null;
                    }
                    if (!Intrinsics.areEqual(str3, module5)) {
                        String str4 = diskDeepCleanActivity.i;
                        if (interfaceC2221041Bpb != null) {
                            module6 = interfaceC2221041Bpb.getModule();
                        } else {
                            module6 = null;
                        }
                        if (Intrinsics.areEqual(str4, module6)) {
                        }
                    }
                }
                arrayList.add(obj2);
            }
        } else {
            arrayList = null;
        }
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS269S0300000_47.l1;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        intRef.element = size;
        if (arrayList != null) {
            Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS269S0300000_47.l0;
            DiskDeepCleanActivity diskDeepCleanActivity2 = (DiskDeepCleanActivity) aLambdaS269S0300000_47.l2;
            Ref.IntRef intRef3 = (Ref.IntRef) aLambdaS269S0300000_47.l1;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) it2.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("name:");
                if (interfaceC2221041Bpb2 != null) {
                    fileLIZIZ = interfaceC2221041Bpb2.LIZIZ();
                } else {
                    fileLIZIZ = null;
                }
                sb.append(fileLIZIZ);
                StringBuilderCache.release(sb);
                if (interfaceC2221041Bpb2 instanceof IStorageManagerService.StorageClearScene) {
                    ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb2).markerClearScene("DiskDeepCleanActivity.cleanCache");
                }
                if (interfaceC2221041Bpb2 != null) {
                    dLIZ = interfaceC2221041Bpb2.LIZ();
                    interfaceC2221041Bpb2.LIZJ();
                } else {
                    dLIZ = 0.0d;
                }
                int i2 = intRef2.element + 1;
                intRef2.element = i2;
                int i3 = intRef3.element;
                diskDeepCleanActivity2.getClass();
                boolean z = C342801Ep.LIZ;
                if (z && i3 > 0 && i2 >= 0 && i2 <= i3) {
                    diskDeepCleanActivity2.P1.post(new RunnableC2221901Bqz(diskDeepCleanActivity2, i2, i3));
                }
                if (z) {
                    double dDoubleValue = dLIZ / new BigDecimal(1048576.0d).setScale(i, 4).doubleValue();
                    C2222001Br9.LIZ.getClass();
                    double d = C2222001Br9.LJI;
                    if (d > dDoubleValue) {
                        C2222001Br9.LJI = d - dDoubleValue;
                    }
                    if (interfaceC2221041Bpb2 != null) {
                        module = interfaceC2221041Bpb2.getModule();
                    } else {
                        module = null;
                    }
                    if (Intrinsics.areEqual(module, diskDeepCleanActivity2.g)) {
                        double d2 = C2222001Br9.LIZLLL;
                        if (d2 > dDoubleValue) {
                            C2222001Br9.LIZLLL = d2 - dDoubleValue;
                        }
                    }
                    if (interfaceC2221041Bpb2 != null) {
                        module2 = interfaceC2221041Bpb2.getModule();
                    } else {
                        module2 = null;
                    }
                    if (Intrinsics.areEqual(module2, diskDeepCleanActivity2.h)) {
                        double d3 = C2222001Br9.LJ;
                        if (d3 > dDoubleValue) {
                            C2222001Br9.LJ = d3 - dDoubleValue;
                        }
                    }
                    if (interfaceC2221041Bpb2 != null) {
                        module3 = interfaceC2221041Bpb2.getModule();
                    } else {
                        module3 = null;
                    }
                    if (Intrinsics.areEqual(module3, diskDeepCleanActivity2.i)) {
                        double d4 = C2222001Br9.LJFF;
                        if (d4 > dDoubleValue) {
                            C2222001Br9.LJFF = d4 - dDoubleValue;
                        }
                    }
                }
                if (interfaceC2221041Bpb2 != null) {
                    double dLIZ2 = interfaceC2221041Bpb2.LIZ() / new BigDecimal(1048576.0d).setScale(1, 4).doubleValue();
                    double dDoubleValue2 = dLIZ / new BigDecimal(1048576.0d).setScale(1, 4).doubleValue();
                    String absolutePath = interfaceC2221041Bpb2.LIZIZ().getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) absolutePath, new String[]{"com.ss.android.ugc.aweme/"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() < 2) {
                        strRelease = "";
                    } else {
                        String str5 = (String) listSplit$default.get(listSplit$default.size() - 1);
                        if (StringsKt__StringsKt.contains$default((CharSequence) listSplit$default.get(0), (CharSequence) "/storage", false, 2, (Object) null)) {
                            str = "external/";
                        } else {
                            str = "internal/";
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(str5);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    if (dLIZ2 > 0.0d) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("clean_module", strRelease);
                        eventMapBuilderNewBuilder.appendParam("clean_size", Double.valueOf(dLIZ2));
                        eventMapBuilderNewBuilder.appendParam("before_clean_size", Double.valueOf(dDoubleValue2));
                        eventMapBuilderNewBuilder.appendParam("is_new_version", ProfileManager.VERSION);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("clean_cache_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity", "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity", "mobClickModuleDetailSize", "(Lcom/bytedance/storage/IStorage;D)V", "0");
                    }
                }
                i = 1;
            }
        }
        OldPluginService.createIPluginServicebyMonsterPlugin(false).uninstallAllPlugin(false);
        DiskDeepCleanActivity diskDeepCleanActivity3 = (DiskDeepCleanActivity) aLambdaS269S0300000_47.l2;
        String str6 = diskDeepCleanActivity3.e;
        C2222001Br9.LIZ.getClass();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DiskDeepCleanActivity$mobClickModuleSize$1(diskDeepCleanActivity3, str6, (long) C2222001Br9.LJI, null), 2, null);
        ((DiskDeepCleanActivity) aLambdaS269S0300000_47.l2).E4();
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(Ref.BooleanRef booleanRef, HandlerThread handlerThread, DiskManagerActivity diskManagerActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = handlerThread;
        this.l2 = diskManagerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(BSTNodeCreatorManager bSTNodeCreatorManager, C1F2C c1f2c, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l2 = bSTNodeCreatorManager;
        this.l1 = c1f2c;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(ChapterContentReaderPage chapterContentReaderPage, GeneralElement generalElement, C2222921Bsd c2222921Bsd, int i) {
        super(1);
        this.$t = i;
        this.l1 = chapterContentReaderPage;
        this.l2 = generalElement;
        this.l0 = c2222921Bsd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(DiskDeepCleanActivity diskDeepCleanActivity, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l2 = diskDeepCleanActivity;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(PageFactory pageFactory, PageElement pageElement, UUID uuid, int i) {
        super(1);
        this.$t = i;
        this.l2 = pageFactory;
        this.l0 = pageElement;
        this.l1 = uuid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS269S0300000_47(PostTabSerialStyleComponent postTabSerialStyleComponent, PostTabSerialStyleComponent postTabSerialStyleComponent2, Ref.ObjectRef<IDuxToastOperation> objectRef, FragmentActivity fragmentActivity) {
        super(1);
        this.$t = fragmentActivity;
        this.l2 = postTabSerialStyleComponent;
        this.l1 = postTabSerialStyleComponent2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(ApiInvokeInfo apiInvokeInfo, UpdateExitGuideWindowInfoApiHandler updateExitGuideWindowInfoApiHandler, C1C0G c1c0g, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l2 = updateExitGuideWindowInfoApiHandler;
        this.l1 = c1c0g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS269S0300000_47(C2222501Brx c2222501Brx, C2222511Bry c2222511Bry, C2223141Bsz c2223141Bsz, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2222501Brx;
        this.l1 = c2222511Bry;
        this.l2 = c2223141Bsz;
    }
}
