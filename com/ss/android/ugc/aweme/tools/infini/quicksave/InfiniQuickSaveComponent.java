package com.ss.android.ugc.aweme.tools.infini.quicksave;

import X.AbstractC2274651Dts;
import X.C05WL;
import X.C0GLT;
import X.C0S82;
import X.C0SG4;
import X.C0SZ4;
import X.C0TSE;
import X.C1395270mIs;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C526680KeN;
import X.C679730Qee;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C733480Sj9;
import X.C756030TeQ;
import X.C756070TeU;
import X.C756090TeW;
import X.C817760Vvn;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC748750TIo;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import X.InterfaceC762920TpX;
import X.InterfaceC765020Tsv;
import Y.ADListenerS706S0100000_17;
import android.app.Activity;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.model.BottomListItemType;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationSlotState;
import com.ss.android.ugc.aweme.tools.infini.im.ui.SaveLocalProgressDialogForNoteInEditPage;
import com.ss.android.ugc.aweme.tools.infini.quicksave.mob.InfiniSaveLocalMobHelper;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.view.DMTBottomListDialog;
import com.ss.android.ugc.gamora.editor.dialog.SaveSettingsDialogKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS147S1200000_18;
import kotlin.jvm.internal.ALambdaS34S1101000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes11.dex */
public final class InfiniQuickSaveComponent extends LogicComponent<InterfaceC762920TpX> implements InterfaceC762920TpX, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer a;
    public final InfiniQuickSaveComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public int j;
    public boolean k;
    public DMTBottomListDialog l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13451m;
    public final Lazy n;
    public Job o;
    public double p;
    public Task<CreationData, String> q;
    public SaveLocalProgressDialogForNoteInEditPage r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13452t;
    public final MutableLiveData<Integer> u;
    public final MutableLiveData<Boolean> v;
    public final MutableLiveData<Boolean> w;
    public final MutableLiveData<CreationData> x;
    public final Lazy y;
    public final String z;

    @Override // X.InterfaceC762920TpX
    public final MutableLiveData Be() {
        return this.v;
    }

    @Override // X.InterfaceC762920TpX
    public final MutableLiveData Gc() {
        return this.x;
    }

    @Override // X.InterfaceC762920TpX
    public final MutableLiveData KM() {
        return this.w;
    }

    @Override // X.InterfaceC762920TpX
    public final MutableLiveData UG0() {
        return this.u;
    }

    @Override // X.InterfaceC762920TpX
    public final MutableLiveData Xf() {
        return this.f13452t;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.z;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC762920TpX
    public final MutableLiveData r4() {
        return this.s;
    }

    public final EditStickerAdaptApi Bg1() {
        return (EditStickerAdaptApi) this.d.getValue(this, A[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, A[2]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, A[0]);
    }

    public final InterfaceC756060TeT u0() {
        return (InterfaceC756060TeT) this.h.getValue(this, A[7]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.f.getValue(this, A[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        UploadSaveModel saveModel;
        super.onResume();
        PublishModel publishModel = getCreationData().getPublishModel();
        if (publishModel != null && (saveModel = publishModel.getSaveModel()) != null) {
            saveModel.setWatermarkStrategy(0);
        }
    }

    public final boolean B0() {
        DMTBottomListDialog dMTBottomListDialog = this.l;
        if (dMTBottomListDialog == null) {
            return false;
        }
        Intrinsics.checkNotNull(dMTBottomListDialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.view.DMTBottomListDialog");
        List<C756090TeW> data = dMTBottomListDialog.getData();
        if (!(data instanceof Collection) || !data.isEmpty()) {
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                if (((C756090TeW) it.next()).LIZLLL == BottomListItemType.SAVE_SELECT_PART_MATERIAL) {
                    return true;
                }
            }
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "handleDataApi", "getHandleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/mob/InfiniHandleDataApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "aiCreationApi", "getAiCreationApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "aiCreationRootApi", "getAiCreationRootApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/root/InfiniAigcEditRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniQuickSaveComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2 A[EDGE_INSN: B:30:0x00b2->B:28:0x00b2 BREAK  A[LOOP:0: B:24:0x00a0->B:31:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F0() {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType r7 = com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType.ALL_PACKS_TO_LOCAL_VIDEO
            X.0Tfu r4 = r11.vd0()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5 = r11.getCreationData()
            X.0Tfu r0 = r11.vd0()
            java.util.List r6 = r0.LJJIJLIJ()
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r11.ik()
            android.graphics.Rect r0 = r0.k20()
            int r0 = r0.width()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r11.ik()
            android.graphics.Rect r0 = r0.k20()
            int r0 = r0.height()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r8 = kotlin.TuplesKt.to(r1, r0)
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r11.Bg1()
            X.0Sp3 r0 = r0.hf0()
            X.0SZ4 r0 = r0.getInfoStickerApi()
            if (r0 == 0) goto L4a
            java.util.List r9 = r0.b60()
            if (r9 != 0) goto L4e
        L4a:
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L4e:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r11.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZZZ(r0)
            r10 = 1
            if (r0 != 0) goto L86
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r11.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.c(r0)
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r11.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r1 = r0.getPackData()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L9c
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9c
        L7c:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r11.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.d(r0)
            if (r0 != 0) goto Lb2
        L86:
            X.0Qee r3 = new X.0Qee
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            com.ss.android.ugc.aweme.view.DMTBottomListDialog r2 = r11.l
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.view.DMTBottomListDialog
            r0 = 0
            if (r1 == 0) goto L98
            if (r2 == 0) goto L98
            java.lang.String r0 = r2.getClickDownloadSource()
        L98:
            r11.A0(r3, r0)
            return
        L9c:
            java.util.Iterator r1 = r1.iterator()
        La0:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLI(r0)
            if (r0 != 0) goto La0
        Lb2:
            r10 = 0
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent.F0():void");
    }

    @Override // X.InterfaceC762920TpX
    public final void Tt(boolean z) {
        this.v.postValue(Boolean.valueOf(z));
    }

    public final boolean D0(String str) {
        if (((IAVCameraService) this.y.getValue()).canAddCameraWidgetPop(C2274291DtI.LJ(this), "video_edit_page", str, "local")) {
            ((IAVCameraService) this.y.getValue()).openAddCameraWidgetPop(C2274291DtI.LJ(this), "video_edit_page", str, "local");
            return true;
        }
        return false;
    }

    public final void E0(String str) {
        List<C733480Sj9> listEmptyList;
        InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
        InterfaceC756950Tfu interfaceC756950TfuVd0 = vd0();
        CreationData creationData = getCreationData();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(interfaceC741680SwNR5);
        InfiniSaveLocalType infiniSaveLocalType = InfiniSaveLocalType.NORMAL;
        Pair pair = TuplesKt.to(Integer.valueOf(ik().k20().width()), Integer.valueOf(ik().k20().height()));
        C0SZ4 infoStickerApi = Bg1().hf0().getInfoStickerApi();
        if (infoStickerApi == null || (listEmptyList = infoStickerApi.b60()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        A0(new C679730Qee(interfaceC756950TfuVd0, creationData, listListOf, infiniSaveLocalType, pair, listEmptyList), str);
    }

    public final void N0(String str) throws Resources.NotFoundException {
        String string;
        if (B0() || CreationReviewerExtKt.LLIFFJFJJ(getCreationData())) {
            this.l = null;
        }
        if (this.l == null) {
            Activity activityLJ = C2274291DtI.LJ(this);
            List<C756090TeW> listX0 = x0(C2274291DtI.LJ(this));
            Resources resources = C2274291DtI.LJ(this).getResources();
            if (resources == null || (string = resources.getString(R.string.__res_0x7f117754)) == null) {
                string = "";
            }
            C756090TeW c756090TeW = new C756090TeW(string, R.drawable.__res_0x7f08064b, BottomListItemType.SAVE_ALL_PART_MATERIAL, null, 18);
            String string2 = C2274291DtI.LJ(this).getString(R.string.__res_0x7f11775e);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            DMTBottomListDialog dMTBottomListDialog = new DMTBottomListDialog(activityLJ, listX0, c756090TeW, new C05WL(string2), new ALambdaS143S1100000_18(this, str, 50), AFLambdaS316S0000000_18.get$arr$(655), AFLambdaS316S0000000_18.get$arr$(656));
            this.l = dMTBottomListDialog;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dMTBottomListDialog, new ADListenerS706S0100000_17(this, 2));
        }
        DMTBottomListDialog dMTBottomListDialog2 = this.l;
        if ((dMTBottomListDialog2 instanceof DMTBottomListDialog) && dMTBottomListDialog2 != null) {
            dMTBottomListDialog2.setClickDownloadSource(str);
        }
        DMTBottomListDialog dMTBottomListDialog3 = this.l;
        if (dMTBottomListDialog3 != null) {
            ik().rV("save_local_panel", true);
            dMTBottomListDialog3.showSheet();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(java.lang.String r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent.I0(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a2, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJZ(r0.getData()) != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C756090TeW> x0(android.app.Activity r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent.x0(android.app.Activity):java.util.List");
    }

    public final void z0(long j, String str) {
        ThreadExtensionKt.LIZLLL(0L, AFLambdaS309S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        s0(str, false);
    }

    public final void s0(String str, boolean z) {
        if (Intrinsics.areEqual(str, getCreationData().getEditContextModel().getCreationId()) && Intrinsics.areEqual(this.f13452t.getValue(), Boolean.TRUE)) {
            if (C756070TeU.LIZ()) {
                Job job = this.o;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.o = null;
                this.p = 0.0d;
                this.u.postValue(100);
                this.q = null;
                SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage = this.r;
                if (saveLocalProgressDialogForNoteInEditPage != null) {
                    saveLocalProgressDialogForNoteInEditPage.finishLoading(100, "100%", null);
                }
                this.r = null;
            }
            this.f13452t.postValue(Boolean.FALSE);
            if (!z) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniQuickSaveComponent$clearSaveLocalLoading$1(this, null), 3, null);
        }
    }

    public InfiniQuickSaveComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.g = C680170QfM.LIZ(diContainer, C0SG4.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC748750TIo.class);
        C680170QfM.LIZIZ(diContainer, C0GLT.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC756060TeT.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.k = true;
        this.f13451m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 681));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 680));
        this.s = new MutableLiveData<>();
        this.f13452t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
        this.w = new MutableLiveData<>();
        this.x = new MutableLiveData<>();
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(509));
        this.z = "InfiniQuickSaveComponent";
    }

    @Override // X.InterfaceC762920TpX
    public final void t80(int i, String str) {
        boolean zIsLogin;
        SlipAIResultType slipAIResultTypeV0;
        InterfaceC497690JWy accountService;
        InfiniSaveLocalMobHelper.LIZIZ(getCreationData());
        getCreationData().getEditReportModel().setHasUsedQuickSave(Boolean.TRUE);
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            C430840GoB c430840GoB = new C430840GoB();
            c430840GoB.LIZ.putString("content_source", "upload");
            c430840GoB.LIZ.putString("content_type", "multi_photo");
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C2274291DtI.LJ(this), "infini_edit_page", "save_local", c430840GoB.LIZ)), new ALambdaS849S0100000_18(this, 748));
            return;
        }
        AICreationSlotState aICreationSlotStateR0 = null;
        if (CreationReviewerExtKt.LLJJI(getCreationData())) {
            InterfaceC756060TeT interfaceC756060TeTU0 = u0();
            if (interfaceC756060TeTU0 != null) {
                slipAIResultTypeV0 = interfaceC756060TeTU0.v0();
            } else {
                slipAIResultTypeV0 = null;
            }
            InterfaceC756060TeT interfaceC756060TeTU02 = u0();
            if (interfaceC756060TeTU02 != null) {
                aICreationSlotStateR0 = interfaceC756060TeTU02.r0();
            }
            if (slipAIResultTypeV0 != SlipAIResultType.ORIGINAL && aICreationSlotStateR0 != null) {
                int i2 = C756030TeQ.LIZ[aICreationSlotStateR0.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), C817760Vvn.LJFF(R.string.__res_0x7f1103a7));
                        return;
                    }
                } else {
                    CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), C817760Vvn.LJFF(R.string.__res_0x7f1103a8));
                    return;
                }
            }
        }
        C1395270mIs.LIZLLL(0L, new ALambdaS34S1101000_18(this, i, str, 0));
    }

    public final void A0(C679730Qee saveLocalParams, String str) {
        String str2;
        FragmentActivity fragmentActivity;
        String musicId;
        Intrinsics.checkNotNullParameter(saveLocalParams, "saveLocalParams");
        SaveLocalModel saveLocalModel = saveLocalParams.LIZIZ.getSaveLocalModel();
        Intrinsics.checkNotNull(saveLocalModel);
        int i = C526680KeN.LIZ[saveLocalParams.LIZLLL.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "image_collection_video";
        } else if (saveLocalParams.LIZJ.size() == 1) {
            str2 = "image_collection_current_image";
        } else {
            str2 = "image_collection";
        }
        saveLocalModel.setSaveLocalCreationType(str2);
        if (CreationReviewerExtKt.g(saveLocalParams.LIZIZ)) {
            SaveLocalModel saveLocalModel2 = saveLocalParams.LIZIZ.getSaveLocalModel();
            Intrinsics.checkNotNull(saveLocalModel2);
            saveLocalModel2.setSaveLocalCreationType(UGCMonitor.TYPE_VIDEO);
        }
        if (CreationReviewerExtKt.LLZZZIL(saveLocalParams.LIZIZ)) {
            SaveLocalModel saveLocalModel3 = saveLocalParams.LIZIZ.getSaveLocalModel();
            Intrinsics.checkNotNull(saveLocalModel3);
            saveLocalModel3.setSaveLocalCreationType("single_image");
        }
        SaveLocalModel saveLocalModel4 = saveLocalParams.LIZIZ.getSaveLocalModel();
        Intrinsics.checkNotNull(saveLocalModel4);
        saveLocalModel4.setSaveLocalType("no_block");
        SaveLocalModel saveLocalModel5 = saveLocalParams.LIZIZ.getSaveLocalModel();
        Intrinsics.checkNotNull(saveLocalModel5);
        saveLocalModel5.setHasEdit(C0S82.LIZIZ);
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (InterfaceC741680SwN interfaceC741680SwN : saveLocalParams.LIZJ) {
            if (!z2 && InfiniPackDataReviewerExtKt.LJIJ(interfaceC741680SwN.getData())) {
                z2 = true;
            }
            if (!z4 && saveLocalParams.LIZIZ.getEditorData().getAutoEnhanceInfo().isOn()) {
                z4 = true;
            }
            if (!z5 && InfiniPackDataReviewerExtKt.LJJII(interfaceC741680SwN.getData())) {
                z5 = true;
            }
            if (!z6 && InfiniPackDataReviewerExtKt.LJIIJJI(interfaceC741680SwN.getData())) {
                z6 = true;
            }
            if (!z && interfaceC741680SwN.getData().getAudioEffectData() != null) {
                z = true;
            }
            if (!z3 && InfiniPackDataReviewerExtKt.LJIILIIL(interfaceC741680SwN.getData())) {
                z3 = true;
            }
        }
        if (z) {
            SaveLocalModel saveLocalModel6 = saveLocalParams.LIZIZ.getSaveLocalModel();
            if (saveLocalModel6 != null) {
                Integer num = C0S82.LIZ;
                saveLocalModel6.setHasEdit(num);
                saveLocalModel6.setHasAudioEffect(num);
            }
            sb.append(1);
        } else {
            sb.append(0);
        }
        if (z3) {
            SaveLocalModel saveLocalModel7 = saveLocalParams.LIZIZ.getSaveLocalModel();
            if (saveLocalModel7 != null) {
                Integer num2 = C0S82.LIZ;
                saveLocalModel7.setHasEdit(num2);
                saveLocalModel7.setHasEffect(num2);
            }
            sb.append(1);
        } else {
            sb.append(0);
        }
        if (z2) {
            SaveLocalModel saveLocalModel8 = saveLocalParams.LIZIZ.getSaveLocalModel();
            if (saveLocalModel8 != null) {
                Integer num3 = C0S82.LIZ;
                saveLocalModel8.setHasEdit(num3);
                saveLocalModel8.setHasFilter(num3);
            }
            sb.append(1);
        } else {
            sb.append(0);
        }
        if (z4) {
            SaveLocalModel saveLocalModel9 = saveLocalParams.LIZIZ.getSaveLocalModel();
            if (saveLocalModel9 != null) {
                Integer num4 = C0S82.LIZ;
                saveLocalModel9.setHasEdit(num4);
                saveLocalModel9.setHasAutoEnhanceOn(num4);
            }
            sb.append(1);
        } else {
            sb.append(0);
        }
        AVMusic music = saveLocalParams.LIZIZ.getEditorData().getAudioData().getMusic();
        if (music != null && (musicId = music.getMusicId()) != null && musicId.length() != 0) {
            SaveLocalModel saveLocalModel10 = saveLocalParams.LIZIZ.getSaveLocalModel();
            if (saveLocalModel10 != null) {
                Integer num5 = C0S82.LIZ;
                saveLocalModel10.setHasEdit(num5);
                saveLocalModel10.setHasMusic(num5);
            }
            sb.append(1);
        } else {
            sb.append(0);
        }
        sb.append(0);
        if (z5) {
            SaveLocalModel saveLocalModel11 = saveLocalParams.LIZIZ.getSaveLocalModel();
            if (saveLocalModel11 != null) {
                Integer num6 = C0S82.LIZ;
                saveLocalModel11.setHasEdit(num6);
                saveLocalModel11.setHasSticker(num6);
            }
            sb.append(1);
        } else {
            sb.append(0);
        }
        sb.append(0);
        if (z6) {
            SaveLocalModel saveLocalModel12 = saveLocalParams.LIZIZ.getSaveLocalModel();
            if (saveLocalModel12 != null) {
                Integer num7 = C0S82.LIZ;
                saveLocalModel12.setHasEdit(num7);
                saveLocalModel12.setHasCrop(num7);
            }
            sb.append(1);
        } else {
            sb.append(0);
        }
        SaveLocalModel saveLocalModel13 = saveLocalParams.LIZIZ.getSaveLocalModel();
        if (saveLocalModel13 != null) {
            saveLocalModel13.setEditOperations(sb.toString());
        }
        InfiniSaveLocalMobHelper.LIZLLL(saveLocalParams);
        Activity activityLJ = C2274291DtI.LJ(this);
        if (!(activityLJ instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLJ) == null || fragmentActivity.isFinishing()) {
            return;
        }
        SaveSettingsDialogKt.LIZIZ(fragmentActivity, new ALambdaS147S1200000_18(this, saveLocalParams, str, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t0(java.lang.String r21, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r22, java.util.List<? extends X.InterfaceC741680SwN> r23, com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType r24, boolean r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent.t0(java.lang.String, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.util.List, com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
