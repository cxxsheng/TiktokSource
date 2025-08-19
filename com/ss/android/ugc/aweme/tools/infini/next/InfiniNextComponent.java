package com.ss.android.ugc.aweme.tools.infini.next;

import X.AbstractC2274651Dts;
import X.AbstractC748810TIu;
import X.C0GKD;
import X.C0L9S;
import X.C0S80;
import X.C0SG4;
import X.C0TAR;
import X.C0TD2;
import X.C0TDG;
import X.C0TJ4;
import X.C0TMY;
import X.C0TQY;
import X.C0TSE;
import X.C0TXP;
import X.C0U8H;
import X.C1395270mIs;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2402091Itw;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C526130KdU;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C744300T1l;
import X.C748620TIb;
import X.C748790TIs;
import X.C748920TJf;
import X.C754890Tca;
import X.C760300TlJ;
import X.C763150Tpu;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC497690JWy;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC739710StC;
import X.InterfaceC741680SwN;
import X.InterfaceC746600TAh;
import X.InterfaceC748630TIc;
import X.InterfaceC748640TId;
import X.InterfaceC748750TIo;
import X.InterfaceC748860TIz;
import X.InterfaceC756950Tfu;
import X.InterfaceC765020Tsv;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.familiar.EditActionHook;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.payload.PayloadType;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageChanges;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.next.task.NextException;
import com.ss.android.ugc.gamora.editor.next.task.TaskNavigator;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS0S0110200_18;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS6S0110100_18;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniNextComponent extends LogicComponent<InfiniNextApi> implements InterfaceC680210QfQ, InfiniNextApi, InterfaceC1882870yzK {
    public static final C748620TIb I;

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13440J;
    public static final int K;
    public static final int L;
    public boolean A;
    public boolean B;
    public long C;
    public boolean D;
    public final PublishAnchorDataProcessor E;
    public final C748920TJf F;
    public final Lazy G;
    public final TaskNavigator H;
    public final ObjectContainer a;
    public final String b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<InfiniNextApi.LeaveEditEvent> e;
    public final MutableLiveData<CreationData> f;
    public final MutableLiveData<Boolean> g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13441m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public InterfaceC741680SwN s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13442t;
    public final C680150QfK u;
    public final C680150QfK v;
    public final C680150QfK w;
    public final C680160QfL x;
    public final C680160QfL y;
    public final C680150QfK z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final MutableLiveData Jk1() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final MutableLiveData Ks() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final MutableLiveData Mj0() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final void P10() {
        B0();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final MutableLiveData e5() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final MutableLiveData fw0() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.u.getValue(this, f13440J[11]);
    }

    public final InterfaceC730710Seg t0() {
        return (InterfaceC730710Seg) this.k.getValue(this, f13440J[3]);
    }

    public final InterfaceC748750TIo u0() {
        return (InterfaceC748750TIo) this.j.getValue(this, f13440J[2]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.v.getValue(this, f13440J[12]);
    }

    public final InterfaceC739710StC x0() {
        return (InterfaceC739710StC) this.q.getValue(this, f13440J[9]);
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, f13440J[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC429780GmT) this.w.getValue(this, f13440J[13])).ii1().LIZJ(this.F);
        C2268221DjV.LIZ().LJIIZILJ().LJJIZ(getCreationData().getEditContextModel().getCreationId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final void AK() {
        AbstractC748810TIu abstractC748810TIu;
        MutableLiveData mutableLiveDataF51 = u0().F51();
        if (mutableLiveDataF51 == null || (abstractC748810TIu = (AbstractC748810TIu) mutableLiveDataF51.getValue()) == null) {
            abstractC748810TIu = C748790TIs.LIZIZ;
        }
        if (abstractC748810TIu.LIZ > -2) {
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "realGoToPublish without copy");
            this.d.setValue(1);
            D0(new ALambdaS46S0100100_18(this, System.currentTimeMillis(), 16), false);
        } else {
            u0().cN();
            this.d.setValue(1);
            D0(new ALambdaS46S0100100_18(this, System.currentTimeMillis(), 16), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final void sD0() {
        AbstractC748810TIu abstractC748810TIu;
        MutableLiveData mutableLiveDataF51 = u0().F51();
        if (mutableLiveDataF51 == null || (abstractC748810TIu = (AbstractC748810TIu) mutableLiveDataF51.getValue()) == null) {
            abstractC748810TIu = C748790TIs.LIZIZ;
        }
        if (abstractC748810TIu.LIZ > -2) {
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "realGoToPublish without copy");
            this.d.setValue(1);
            D0(new ALambdaS46S0100100_18(this, System.currentTimeMillis(), 17), false);
        } else {
            u0().cN();
            this.d.setValue(1);
            D0(new ALambdaS46S0100100_18(this, System.currentTimeMillis(), 17), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0() {
        List<String> contentOfEachLine;
        Object next;
        List<TextExtraStruct> listEmptyList;
        NativeTextContentData nativeTextContentDataOy;
        C692300Qyv c692300QyvPw;
        NativeTextContentData nativeTextContentData;
        String text = getCreationData().getPublishModel().getText();
        Iterator<T> it = getCreationData().getEditorData().getPackData().iterator();
        while (true) {
            contentOfEachLine = null;
            if (it.hasNext()) {
                next = it.next();
                if (C760300TlJ.LIZIZ((InfiniPackData) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC739710StC interfaceC739710StCX0 = x0();
        if (interfaceC739710StCX0 != null && (c692300QyvPw = interfaceC739710StCX0.pw()) != null && (nativeTextContentData = (NativeTextContentData) c692300QyvPw.getValue()) != null) {
            contentOfEachLine = nativeTextContentData.getContentOfEachLine();
        }
        String strLJIIZILJ = C744300T1l.LJIIZILJ(contentOfEachLine);
        InterfaceC739710StC interfaceC739710StCX02 = x0();
        if (interfaceC739710StCX02 == null || (nativeTextContentDataOy = interfaceC739710StCX02.Oy()) == null || (listEmptyList = nativeTextContentDataOy.getExtraList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((text == null || text.length() == 0) && next != null && !TextUtils.isEmpty(strLJIIZILJ)) {
            getCreationData().getPublishModel().setText(strLJIIZILJ);
            getCreationData().getPublishModel().setTextExtra(CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        PackDataList packData;
        super.onCreate();
        ((InterfaceC429780GmT) this.w.getValue(this, f13440J[13])).ii1().LIZIZ(this.F);
        z0().Yh().observe(this, new C526130KdU(new ALambdaS902S0100000_18(this, 726)));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = getCreationData().getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((InfiniPackData) it.next()).getOriginDataList().iterator();
            while (it2.hasNext()) {
                arrayList.add(F0((InfiniClipOriginalData) it2.next()));
            }
        }
        InfiniProjectDataBackup projectDataBackup = getCreationData().getEditorData().getProjectDataBackup();
        if (projectDataBackup != null && (packData = projectDataBackup.getPackData()) != null) {
            Iterator<InfiniPackData> it3 = packData.iterator();
            while (it3.hasNext()) {
                Iterator<T> it4 = it3.next().getOriginDataList().iterator();
                while (it4.hasNext()) {
                    arrayList.add(F0((InfiniClipOriginalData) it4.next()));
                }
            }
        }
        C2268221DjV.LIZ().LJLLILLLL().LIZJ(arrayList);
        if (C0GKD.LIZ() && this.a.LIZLLL(C0TD2.class)) {
            whenReadyOrThrowInternal(this.a, C0TD2.class, new ALambdaS902S0100000_18(this, 724));
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.0TIb] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniNextComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniNextComponent.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniNextComponent.class, "handleDataApi", "getHandleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/mob/InfiniHandleDataApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniNextComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniNextComponent.class, "prePublishApi", "getPrePublishApi()Lcom/ss/android/ugc/aweme/tools/infini/prepublish/PrePublishApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniNextComponent.class, "publishDataPrefetchApi", "getPublishDataPrefetchApi()Lcom/ss/android/ugc/aweme/tools/infini/prefetch/PublishDataPrefetchApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniNextComponent.class, "commerceApi", "getCommerceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/commerce/EditPageCommerceApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniNextComponent.class, "infiniBottomBarApi", "getInfiniBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniNextComponent.class, "payloadApi", "getPayloadApi()Lcom/ss/android/ugc/aweme/payload/PayloadApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniNextComponent.class, "nativeTextApi", "getNativeTextApi()Lcom/ss/android/ugc/aweme/tools/infini/nativetext/NativeTextEditApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniNextComponent.class, "aiSearchCustomCoverApi", "getAiSearchCustomCoverApi()Lcom/ss/android/ugc/aweme/tools/infini/flow/AISearchCustomCoverApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniNextComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniNextComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniNextComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniNextComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniNextComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InfiniNextComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        f13440J = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17};
        I = new Object() { // from class: X.0TIb
        };
        K = 1100;
        L = CameraPositionSearchWaitTime.DEFAULT;
    }

    public static C0TMY F0(InfiniClipOriginalData infiniClipOriginalData) {
        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType;
        String originResourcePath = infiniClipOriginalData.getOriginResourcePath();
        if (infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE) {
            iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.IMAGE;
        } else {
            iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.VIDEO;
        }
        String draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
        if (draftDirFilePath.length() <= 0) {
            draftDirFilePath = infiniClipOriginalData.getOriginResourcePath();
        }
        return new C0TMY(originResourcePath, iMetadataCacheManager$MediaType, draftDirFilePath);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(CreationData creationData) {
        MutableLiveData mutableLiveDataYk0;
        AVNationalTask aVNationalTask;
        C0S80 c0s80 = (C0S80) this.n.getValue(this, f13440J[6]);
        if (c0s80 != null && (mutableLiveDataYk0 = c0s80.Yk0()) != null && (aVNationalTask = (AVNationalTask) mutableLiveDataYk0.getValue()) != null) {
            C754890Tca.LIZIZ(creationData, aVNationalTask);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    public final void BW0(boolean z) {
        AbstractC748810TIu abstractC748810TIu;
        InterfaceC730710Seg interfaceC730710SegT0;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        MutableLiveData<Boolean> mutableLiveData = this.g;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        CreativeMonitorExperiment.LJII("video_edit_page_next_button_click", new ALambdaS46S0100100_18(this, System.currentTimeMillis() - this.C, 18));
        boolean z2 = false;
        this.D = false;
        if (this.B) {
            C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "onClickNext: ignore");
            return;
        }
        InterfaceC730710Seg interfaceC730710SegT02 = t0();
        if (interfaceC730710SegT02 != null) {
            interfaceC730710SegT02.LJJIJLIJ();
        }
        C680160QfL c680160QfL = this.f13441m;
        KProperty<?>[] kPropertyArr = f13440J;
        InterfaceC748630TIc interfaceC748630TIc = (InterfaceC748630TIc) c680160QfL.getValue(this, kPropertyArr[5]);
        if (interfaceC748630TIc != null) {
            interfaceC748630TIc.Yp0();
        }
        u0().ed0();
        B0();
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        if (Intrinsics.areEqual(getCreationData().getEditReportModel().getTemplateModelStickerEdited(), bool) || ((interfaceC730710SegT0 = t0()) != null && (liveDataCe = interfaceC730710SegT0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && interfaceC733950SjuInvoke.LJJJJJ())) {
            z2 = true;
        }
        editReportModel.setTemplateModelStickerEdited(Boolean.valueOf(z2));
        if (CreationReviewerExtKt.LLZZLLIL(getCreationData())) {
            z0().Kg1();
        }
        if (CreationReviewerExtKt.LLLJ(getCreationData())) {
            z0().Kg1();
        }
        C0TXP c0txp = (C0TXP) this.p.getValue(this, kPropertyArr[8]);
        if (c0txp != null) {
            c0txp.gK0("go_publish", PayloadType.TYPE_INSTANT);
        }
        MutableLiveData mutableLiveDataF51 = u0().F51();
        if (mutableLiveDataF51 == null || (abstractC748810TIu = (AbstractC748810TIu) mutableLiveDataF51.getValue()) == null) {
            abstractC748810TIu = C748790TIs.LIZIZ;
        }
        if (abstractC748810TIu.LIZ > -2) {
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "realGoToPublish without copy");
            A0(this, z);
        } else {
            u0().cN();
            A0(this, z);
        }
        InterfaceC748860TIz interfaceC748860TIz = (InterfaceC748860TIz) this.r.getValue(this, kPropertyArr[10]);
        if (interfaceC748860TIz != null) {
            interfaceC748860TIz.cancelFetchCoverInfo();
        }
    }

    public final void D0(Function1 function1, boolean z) {
        if (JX(this.H, false, z, new ALambdaS491S0200000_18(this, (InfiniNextComponent) function1, (Function1<? super CreationData, Unit>) 243)) > K) {
            ((InterfaceC679930Qey) this.G.getValue()).show();
        }
    }

    public static final void A0(InfiniNextComponent infiniNextComponent, boolean z) {
        infiniNextComponent.d.setValue(1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realGoToPublish: start ");
        sb.append(jCurrentTimeMillis);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        infiniNextComponent.B = true;
        infiniNextComponent.D0(new ALambdaS6S0110100_18(infiniNextComponent, jCurrentTimeMillis, z, 0), false);
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [X.0TJf] */
    public InfiniNextComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfiniNextComponent";
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZ(diContainer, C0SG4.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC748750TIo.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC748640TId.class);
        this.f13441m = C680170QfM.LIZIZ(diContainer, InterfaceC748630TIc.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0S80.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.p = C680170QfM.LIZIZ(diContainer, C0TXP.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC739710StC.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC748860TIz.class);
        this.f13442t = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(646));
        this.u = C680170QfM.LIZ(diContainer, CreationData.class);
        this.v = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.w = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.x = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.y = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.z = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.D = true;
        this.E = new PublishAnchorDataProcessor();
        this.F = new InterfaceC429680GmJ() { // from class: X.0TJf
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429680GmJ
            public final boolean onActivityResult(int i, int i2, Intent intent) throws NumberFormatException {
                boolean z;
                List<AVChallenge> arrayList;
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                int iIntValue4;
                List arrayList2;
                List arrayList3;
                int iIntValue5;
                List arrayList4;
                List arrayList5;
                boolean zBooleanValue = false;
                if (i != 1 || intent == null) {
                    return false;
                }
                if (i2 == 0) {
                    String stringExtra = intent.getStringExtra("creation_model_creation_id");
                    if (stringExtra != null && stringExtra.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String string = null;
                    if (!z) {
                        CreationData creationData = (CreationData) C761880Tnr.LIZ().LIZ(stringExtra, C717890Rz6.LIZ).LIZ(CreationData.class);
                        if (creationData != null) {
                            InfiniNextComponent infiniNextComponent = this.a;
                            Object value = infiniNextComponent.f13442t.getValue();
                            CreationData originCreationData = infiniNextComponent.getCreationData();
                            value.getClass();
                            Intrinsics.checkNotNullParameter(originCreationData, "originCreationData");
                            originCreationData.setPOIModel(creationData.getPOIModel());
                            originCreationData.getEditChallengeModel().setChallengeList(creationData.getEditChallengeModel().getChallengeList());
                            originCreationData.getPoiExtraModel().setDefaultSelectStickerPoi(creationData.getPoiExtraModel().getDefaultSelectStickerPoi());
                            originCreationData.setCommerceModel(creationData.getCommerceModel());
                            EditPermissionModel editPermissionModel = creationData.getEditPermissionModel();
                            AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.PUBLISH_PAGE_BACK_EDIT_PAGE_FOR_PASS;
                            originCreationData.setEditPermissionModel(editPermissionModel, awemePermissionModifierTag);
                            originCreationData.setAnchorNoteModel(creationData.getAnchorNoteModel());
                            originCreationData.getMiniAppModel().setMicroAppModel(null);
                            originCreationData.getMiniAppModel().setMicroAppExtraInfo(creationData.getMiniAppModel().getMicroAppExtraInfo());
                            originCreationData.setPublishModel(creationData.getPublishModel());
                            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("publish model handle newest data, ");
                            PublishModel publishModel = originCreationData.getPublishModel();
                            if (publishModel != null) {
                                string = publishModel.toString();
                            }
                            sb.append(string);
                            ToolsLogUtil.i(c1339120kqJ, "PublishModel", StringBuilderCache.release(sb));
                            originCreationData.publishExternalModel = creationData.publishExternalModel;
                            originCreationData.nearbyModel = creationData.nearbyModel;
                            originCreationData.setShareModel(creationData.getShareModel());
                            originCreationData.setQuickStoryModel(creationData.getQuickStoryModel(), awemePermissionModifierTag);
                            originCreationData.getEditReportModel().setVideoQualityParams(creationData.getEditReportModel().getVideoQualityParams());
                            infiniNextComponent.I0(creationData.getEditorData().getPackData(), CoverExtKt.LIZLLL(creationData));
                        }
                    } else {
                        if (EnableLargeTransaction.LIZ()) {
                            LargeTransaction.LIZ.LJ(C2274291DtI.LJ(this.a), intent, null);
                        }
                        PublishPageChanges publishPageChanges = (PublishPageChanges) intent.getParcelableExtra("extra_publish_data_changes");
                        if (publishPageChanges != null) {
                            InfiniNextComponent infiniNextComponent2 = this.a;
                            if (publishPageChanges.z.size() > 1) {
                                C680160QfL c680160QfL = infiniNextComponent2.y;
                                KProperty<?>[] kPropertyArr = InfiniNextComponent.f13440J;
                                C0U8H c0u8h = (C0U8H) c680160QfL.getValue(infiniNextComponent2, kPropertyArr[15]);
                                if (c0u8h != null) {
                                    c0u8h.LLLLLLLZIL("", false, false, false, -1);
                                }
                                EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) infiniNextComponent2.x.getValue(infiniNextComponent2, kPropertyArr[14]);
                                if (editSlideSlipBottomStickerApi != null) {
                                    editSlideSlipBottomStickerApi.LLLLLLLZIL("", false, false, true, -1);
                                }
                            }
                            Object value2 = infiniNextComponent2.f13442t.getValue();
                            CreationData originCreationData2 = infiniNextComponent2.getCreationData();
                            value2.getClass();
                            Intrinsics.checkNotNullParameter(originCreationData2, "originCreationData");
                            originCreationData2.setPOIModel(publishPageChanges.b);
                            EditChallengeModel editChallengeModel = originCreationData2.getEditChallengeModel();
                            List<AVChallenge> list = publishPageChanges.e;
                            if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                                arrayList = new ArrayList<>();
                            }
                            editChallengeModel.setChallengeList(arrayList);
                            originCreationData2.getPoiExtraModel().setDefaultSelectStickerPoi(publishPageChanges.c);
                            originCreationData2.setCommerceModel(publishPageChanges.k);
                            EditPermissionModel editPermissionModel2 = originCreationData2.getEditPermissionModel();
                            AwemePermissionModifierTag awemePermissionModifierTag2 = AwemePermissionModifierTag.PUBLISH_PAGE_BACK_EDIT_PAGE_CONVERT_FOR_PASS;
                            String creationId = originCreationData2.getEditContextModel().getCreationId();
                            if (creationId == null) {
                                creationId = C500380Jd3.LIZ();
                            }
                            C1FTD c1ftd = new C1FTD(awemePermissionModifierTag2, creationId, null);
                            Intrinsics.checkNotNull(editPermissionModel2);
                            Integer num = publishPageChanges.j;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            C748930TJg.LJIIJ(iIntValue, c1ftd, editPermissionModel2);
                            C747830TFa.LIZ(originCreationData2.getPrivateType());
                            Integer num2 = publishPageChanges.l;
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            editPermissionModel2.setCommentSetting(iIntValue2);
                            editPermissionModel2.setDownloadType(String.valueOf(publishPageChanges.f12501m));
                            editPermissionModel2.setShareToDailyType(publishPageChanges.v);
                            editPermissionModel2.setDuetType(publishPageChanges.f12502t);
                            Integer num3 = publishPageChanges.u;
                            if (num3 != null) {
                                iIntValue3 = num3.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            editPermissionModel2.setCommentPermissionStatus(iIntValue3);
                            Integer num4 = publishPageChanges.w;
                            if (num4 != null) {
                                iIntValue4 = num4.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            editPermissionModel2.setDanType(iIntValue4);
                            List<User> list2 = publishPageChanges.n;
                            if (list2 == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) == null) {
                                arrayList2 = new ArrayList();
                            }
                            C748930TJg.LJII(c1ftd, editPermissionModel2, arrayList2);
                            List<User> list3 = publishPageChanges.o;
                            if (list3 == null || (arrayList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) list3)) == null) {
                                arrayList3 = new ArrayList();
                            }
                            C748930TJg.LJIIIZ(c1ftd, editPermissionModel2, arrayList3);
                            Integer num5 = publishPageChanges.p;
                            if (num5 != null) {
                                iIntValue5 = num5.intValue();
                            } else {
                                iIntValue5 = 0;
                            }
                            editPermissionModel2.setAllowRecommend(iIntValue5);
                            Boolean bool = publishPageChanges.s;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            }
                            editPermissionModel2.setShouldHideInMyWorks(zBooleanValue);
                            QuickStoryModel quickStoryModel = originCreationData2.getQuickStoryModel();
                            Integer num6 = publishPageChanges.E;
                            if (num6 == null) {
                                String creationId2 = originCreationData2.getEditContextModel().getCreationId();
                                if (creationId2 == null) {
                                    creationId2 = C500380Jd3.LIZ();
                                }
                                C1FTD c1ftd2 = new C1FTD(awemePermissionModifierTag2, creationId2, null);
                                Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
                                C748940TJh.LIZIZ.LJJIIJZLJL(c1ftd2, quickStoryModel);
                            } else {
                                String creationId3 = originCreationData2.getEditContextModel().getCreationId();
                                if (creationId3 == null) {
                                    creationId3 = C500380Jd3.LIZ();
                                }
                                C748930TJg.LJIIJJI(num6.intValue(), new C1FTD(awemePermissionModifierTag2, creationId3, C535410KsS.LIZIZ()), quickStoryModel);
                            }
                            String creationId4 = originCreationData2.getEditContextModel().getCreationId();
                            if (creationId4 == null) {
                                creationId4 = C500380Jd3.LIZ();
                            }
                            C1FTD c1ftd3 = new C1FTD(awemePermissionModifierTag2, creationId4, C535410KsS.LIZIZ());
                            List<String> list4 = publishPageChanges.F;
                            if (list4 == null || (arrayList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4)) == null) {
                                arrayList4 = new ArrayList();
                            }
                            C748930TJg.LJIIIIZZ(c1ftd3, quickStoryModel, arrayList4);
                            Lazy lazy = PublishPrivacyParamsOpt.LIZ;
                            if (PublishPrivacyParamsOpt.LIZ(C0TMK.LIZIZ(originCreationData2))) {
                                EditPermissionModel editPermissionModel3 = originCreationData2.getEditPermissionModel();
                                Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
                                String creationId5 = originCreationData2.getEditContextModel().getCreationId();
                                if (creationId5 == null) {
                                    creationId5 = C500380Jd3.LIZ();
                                }
                                C1FTD c1ftd4 = new C1FTD(awemePermissionModifierTag2, creationId5, C535410KsS.LIZIZ());
                                List<String> list5 = publishPageChanges.F;
                                if (list5 == null || (arrayList5 = CollectionsKt___CollectionsKt.toMutableList((Collection) list5)) == null) {
                                    arrayList5 = new ArrayList();
                                }
                                C748930TJg.LJI(c1ftd4, editPermissionModel3, arrayList5);
                            }
                            AnchorNoteModel anchorNoteModel = publishPageChanges.x;
                            if (anchorNoteModel == null) {
                                anchorNoteModel = new AnchorNoteModel("", "", "", new ArrayList());
                            }
                            originCreationData2.setAnchorNoteModel(anchorNoteModel);
                            originCreationData2.getMiniAppModel().setMicroAppModel(null);
                            originCreationData2.getMiniAppModel().setMicroAppExtraInfo(publishPageChanges.B);
                            originCreationData2.setPublishModel(publishPageChanges.a);
                            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("publish model handle newest data, ");
                            PublishModel publishModel2 = originCreationData2.getPublishModel();
                            if (publishModel2 != null) {
                                string = publishModel2.toString();
                            }
                            sb2.append(string);
                            ToolsLogUtil.i(c1339120kqJ2, "PublishModel", StringBuilderCache.release(sb2));
                            originCreationData2.publishExternalModel = publishPageChanges.h;
                            originCreationData2.nearbyModel = publishPageChanges.i;
                            originCreationData2.setShareModel(publishPageChanges.A);
                            originCreationData2.setCreation(publishPageChanges.D);
                            infiniNextComponent2.I0(publishPageChanges.z, publishPageChanges.d);
                            VideoQualityParams videoQualityParams = publishPageChanges.G;
                            if (videoQualityParams != null) {
                                infiniNextComponent2.getCreationData().getEditReportModel().setVideoQualityParams(videoQualityParams);
                            }
                            Map<String, String> map = publishPageChanges.H;
                            if (map != null) {
                                infiniNextComponent2.getCreationData().getEditReportModel().getVegaAnchorTrackInfo().clear();
                                infiniNextComponent2.getCreationData().getEditReportModel().getVegaAnchorTrackInfo().putAll(map);
                            }
                        }
                    }
                }
                this.a.getCreationData().getEditorData().setEditorPrePage("infini_publish");
                this.a.getCreationData().getEditorData().getTimeStamp().recordActivityResume();
                this.a.A = true;
                return true;
            }
        };
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 360));
        this.H = new TaskNavigator(new C0TJ4() { // from class: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prePublishActionNavigator$1
            @Override // X.C0TJ4
            public final void LIZ() {
                this.LIZ.c.postValue(Boolean.TRUE);
            }

            @Override // X.C0TJ4
            public final void LIZIZ() {
                C1395270mIs.LIZLLL(0L, new ALambdaS849S0100000_18(this.LIZ, 741));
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

    /* JADX WARN: Removed duplicated region for block: B:67:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(java.util.List<com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData> r9, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r10) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent.I0(java.util.List, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c1  */
    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Rs(final long r11, final boolean r13) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent.Rs(long, boolean):void");
    }

    public static final void E0(final InfiniNextComponent infiniNextComponent, long j, final boolean z) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        EditActionHook actionHook;
        infiniNextComponent.f.setValue(infiniNextComponent.getCreationData());
        infiniNextComponent.d.setValue(2);
        CreationData creationData = null;
        if (ChargeContentModelExtKt.isPaidToWatchEnabled(infiniNextComponent.getCreationData().getPublishModel().getChargeInfo())) {
            infiniNextComponent.getCreationData().getPublishModel().setChargeInfo(null);
        }
        infiniNextComponent.z0().mj(C2402091Itw.LIZIZ);
        QuickPublishBtnConfig quickPublishBtnConfig = infiniNextComponent.getCreationData().getUiConfigData().getQuickPublishBtnConfig();
        if (quickPublishBtnConfig != null && (actionHook = quickPublishBtnConfig.getActionHook()) != null) {
            Intent intent = new Intent();
            CreationData creationData2 = infiniNextComponent.getCreationData();
            if (creationData2 instanceof Parcelable) {
                creationData = creationData2;
            }
            intent.putExtra("creation_data", (Parcelable) creationData);
            Function2<Object, Object, Unit> hook = actionHook.getHook();
            if (hook != null) {
                hook.invoke(C2274291DtI.LJ(infiniNextComponent), intent);
                return;
            }
            return;
        }
        AVPerformance.a.start("tool_performance_click_to_publish", "start");
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        C0L9S.LIZ().LJ(new ALambdaS849S0100000_18(infiniNextComponent, 742));
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            C430840GoB c430840GoB = new C430840GoB();
            c430840GoB.LIZ.putString("shoot_way", infiniNextComponent.getCreationData().getEditReportModel().getShootWay());
            c430840GoB.LIZ.putString("content_source", CreationReviewerExtKt.LJJIJLIJ(infiniNextComponent.getCreationData()));
            c430840GoB.LIZ.putString("content_type", CreationReviewerExtKt.LJJIL(infiniNextComponent.getCreationData()));
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C2274291DtI.LJ(infiniNextComponent), "video_edit_page", "quick_publish", c430840GoB.LIZ)), new ALambdaS849S0100000_18(infiniNextComponent, 743));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jLJ = C0TQY.LJ(1, 0, infiniNextComponent.getCreationData(), j);
        C0TAR c0tarPublishService = C763150Tpu.LIZIZ.publishService();
        if (c0tarPublishService == null) {
            return;
        }
        c0tarPublishService.LJ(infiniNextComponent.getCreationData(), new InterfaceC746600TAh() { // from class: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$quickPublish$realQuickPublish$4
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
                long jLJ2 = C0TQY.LJ(2, 0, this.LIZ.getCreationData(), jLJ);
                InfiniNextComponent infiniNextComponent2 = this.LIZ;
                infiniNextComponent2.D0(new ALambdaS0S0110200_18(infiniNextComponent2, jCurrentTimeMillis, z, jLJ2, 1), true);
                AVPerformance.a.step("tool_performance_click_to_publish", "shortCutPublish");
                C0TDG.LIZ();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    @Override // com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int JX(final com.ss.android.ugc.gamora.editor.next.task.TaskNavigator r35, boolean r36, boolean r37, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.shortvideo.infini.CreationData, kotlin.Unit> r38) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent.JX(com.ss.android.ugc.gamora.editor.next.task.TaskNavigator, boolean, boolean, kotlin.jvm.functions.Function1):int");
    }
}
