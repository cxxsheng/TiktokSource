package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import X.AbstractC2274651Dts;
import X.AbstractC767230TwU;
import X.C0G9S;
import X.C0IFI;
import X.C0SM9;
import X.C0U20;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2325508x8;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C739860StR;
import X.C762060To9;
import X.C762120ToF;
import X.C766150Tuk;
import X.C766180Tun;
import X.C766200Tup;
import X.C766220Tur;
import X.C766240Tut;
import X.C766250Tuu;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC732680Shr;
import X.InterfaceC739850StQ;
import X.InterfaceC753170TZo;
import X.InterfaceC766160Tul;
import X.InterfaceC766270Tuw;
import Y.AObjectS288S0100000_18;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUpdateType;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUtils;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverUpdateSource;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.aweme.creative.CoverClipParams;
import defpackage.p2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.ALambdaS22S0100001_18;
import kotlin.jvm.internal.ALambdaS29S0100001_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CoverSelectorOperateUIComponent extends UISlotComponent<InterfaceC739850StQ, C766250Tuu, C766240Tut, C766200Tup> implements InterfaceC680210QfQ, INLEListenerVideoOutput, InterfaceC739850StQ, INLEListenerCommon {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final p2<C766150Tuk> j;
    public final Lazy k;
    public SurfaceView l;

    /* renamed from: m, reason: collision with root package name */
    public long f13252m;
    public String n;
    public float o;
    public C762120ToF p;
    public final C680160QfL q;
    public CoverClipParams r;
    public List<C766180Tun> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13253t;
    public final MutableLiveData<C0IFI> u;
    public final Function0<C766240Tut> v;
    public final Function0<C766200Tup> w;
    public final Lazy x;
    public final Lazy y;

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
    public final void LLLILZLLLI(int i, long j) {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C766240Tut> getDefaultStates() {
        return this.v;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C766200Tup> getSceneActions() {
        return this.w;
    }

    @Override // X.InterfaceC739850StQ
    public final MutableLiveData zg0() {
        return this.u;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, z[0]);
    }

    public final InterfaceC732680Shr t0() {
        return (InterfaceC732680Shr) this.g.getValue(this, z[4]);
    }

    public final NewCoverMob u0() {
        return (NewCoverMob) this.e.getValue(this, z[2]);
    }

    public final InterfaceC766160Tul x0() {
        return (InterfaceC766160Tul) this.k.getValue();
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, z[1]);
    }

    @Override // X.InterfaceC739850StQ
    public final int YX() {
        View viewFindViewById = this.a.findViewById(R.id.ezd);
        if (viewFindViewById != null) {
            return viewFindViewById.getHeight();
        }
        Lazy lazy = UtilsKt.LIZ;
        return UnitUtils.dp2px(72);
    }

    @Override // X.InterfaceC739850StQ
    public final boolean xH0() {
        if ((!this.j.LIZIZ.isEmpty()) || (!this.j.LIZ.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = z;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[3])).ii1().LIZJ((InterfaceC429660GmH) this.x.getValue());
        UndoRedoApi undoRedoApi = (UndoRedoApi) this.h.getValue(this, kPropertyArr[5]);
        if (undoRedoApi != null) {
            undoRedoApi.yX((C0SM9) this.y.getValue());
        }
        x0().LJII();
        C2268221DjV.LIZ().LJIIJ();
        AppCoverGenericTemplateService.LIZ.LJIILL();
        ((LinkedHashMap) C0G9S.LIZIZ).clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "mob", "getMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "fusionRenderBorderApi", "getFusionRenderBorderApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/FusionRenderBorderApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "undoRedoComponentApi", "getUndoRedoComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "coverPanelApi", "getCoverPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CoverSelectorOperateUIComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        String nleString;
        int previewDrawWidth;
        int previewDrawHeight;
        C694510R5y c694510R5yBr0;
        InfiniPackCoverModel coverModel;
        InfiniPackCoverModel coverModel2;
        CoverClipParams pickFrameInfo;
        PackDataList packData;
        InfiniPackData infiniPackData;
        InfiniPackSyntheticData syntheticData;
        PackDataList packData2;
        InfiniPackData infiniPackData2;
        InfiniPackSyntheticData syntheticData2;
        PackDataList packData3;
        InfiniPackData infiniPackData3;
        super.onCreate();
        this.l = new SurfaceView(C2274291DtI.LJFF(this));
        InfiniProjectDataBackup projectDataBackup = getCreationData().getEditorData().getProjectDataBackup();
        CoverClipParams coverClipParams = null;
        if (projectDataBackup != null && (packData3 = projectDataBackup.getPackData()) != null && (infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) packData3)) != null) {
            nleString = infiniPackData3.getNleString();
        } else {
            nleString = null;
        }
        int iWidth = z0().k20().width();
        int iHeight = z0().k20().height();
        InfiniProjectDataBackup projectDataBackup2 = getCreationData().getEditorData().getProjectDataBackup();
        boolean zIsRecommendPic = false;
        if (projectDataBackup2 != null && (packData2 = projectDataBackup2.getPackData()) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) packData2)) != null && (syntheticData2 = infiniPackData2.getSyntheticData()) != null) {
            previewDrawWidth = syntheticData2.getPreviewDrawWidth();
        } else {
            previewDrawWidth = 0;
        }
        InfiniProjectDataBackup projectDataBackup3 = getCreationData().getEditorData().getProjectDataBackup();
        if (projectDataBackup3 != null && (packData = projectDataBackup3.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) packData)) != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            previewDrawHeight = syntheticData.getPreviewDrawHeight();
        } else {
            previewDrawHeight = 0;
        }
        C762120ToF c762120ToFLIZ = CoverSelectorUtils.LIZ(iWidth, iHeight, previewDrawWidth, previewDrawHeight);
        this.p = c762120ToFLIZ;
        InterfaceC766160Tul interfaceC766160TulX0 = x0();
        SurfaceView surfaceView = this.l;
        Intrinsics.checkNotNull(surfaceView);
        interfaceC766160TulX0.LIZIZ(nleString, surfaceView, c762120ToFLIZ.LIZ, c762120ToFLIZ.LIZIZ, this);
        x0().LIZJ();
        this.f13252m = x0().LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSelectorOperateUIComponent initVEFrame >>> NLE initialized via NLECoverOperator. \npreviewApi.previewSize().width() = ");
        sb.append(z0().k20().width());
        sb.append(", \n,previewApi.previewSize().height() = ");
        sb.append(z0().k20().height());
        sb.append(",\ndisplaySize.width = ");
        sb.append(c762120ToFLIZ.LIZ);
        sb.append(", \n,displaySize.height = ");
        sb.append(c762120ToFLIZ.LIZIZ);
        C739860StR.LIZ(StringBuilderCache.release(sb));
        InfiniPackData infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData4 != null && (coverModel2 = infiniPackData4.getCoverModel()) != null && (pickFrameInfo = coverModel2.getPickFrameInfo()) != null) {
            coverClipParams = (CoverClipParams) C2325508x8.LIZ(C2325508x8.LIZJ(pickFrameInfo), CoverClipParams.class);
        }
        this.r = coverClipParams;
        InfiniPackData infiniPackData5 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData5 != null && (coverModel = infiniPackData5.getCoverModel()) != null) {
            zIsRecommendPic = coverModel.isRecommendPic();
        }
        this.f13253t = zIsRecommendPic;
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = z;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[3])).ii1().LIZIZ((InterfaceC429660GmH) this.x.getValue());
        UndoRedoApi undoRedoApi = (UndoRedoApi) this.h.getValue(this, kPropertyArr[5]);
        if (undoRedoApi != null) {
            undoRedoApi.zb0((C0SM9) this.y.getValue());
        }
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.q.getValue(this, kPropertyArr[7]);
        if (editStickerAdaptApi != null && (c694510R5yBr0 = editStickerAdaptApi.Br0()) != null) {
            c694510R5yBr0.observe(this, new AObjectS288S0100000_18(this, 44));
        }
    }

    public final void I0(long j, Function0<Unit> function0) {
        x0().LJI(j, new ALambdaS543S0200000_18(this, (CoverSelectorOperateUIComponent) function0, (Function0<Unit>) 55));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverSelectorOperateUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, NewCoverMob.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC732680Shr.class);
        this.h = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC766270Tuw.class);
        this.j = new p2<>();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(569));
        this.o = -1.0f;
        this.q = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.u = new MutableLiveData<>();
        this.v = AFLambdaS316S0000000_18.get$arr$(568);
        this.w = new ALambdaS849S0100000_18(this, 486);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1005));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 485));
    }

    public final void B0(boolean z2, C766180Tun c766180Tun) {
        String draftClipImageFilePath;
        long previewCoverStartTimeInMilliseconds;
        boolean previewCoverFromAlbum;
        String previewCoverOriginPath;
        boolean z3;
        CoverClipParams coverClipParams = this.r;
        if (coverClipParams == null || (draftClipImageFilePath = coverClipParams.getDraftClipImageFilePath()) == null) {
            draftClipImageFilePath = "";
        }
        CoverClipParams coverClipParams2 = this.r;
        if (coverClipParams2 != null) {
            previewCoverStartTimeInMilliseconds = coverClipParams2.getPreviewCoverStartTimeInMilliseconds();
        } else {
            previewCoverStartTimeInMilliseconds = 0;
        }
        CoverClipParams coverClipParams3 = this.r;
        if (coverClipParams3 != null) {
            previewCoverFromAlbum = coverClipParams3.getPreviewCoverFromAlbum();
        } else {
            previewCoverFromAlbum = false;
        }
        CoverClipParams coverClipParams4 = this.r;
        if (coverClipParams4 != null) {
            previewCoverOriginPath = coverClipParams4.getPreviewCoverOriginPath();
        } else {
            previewCoverOriginPath = null;
        }
        if (previewCoverFromAlbum) {
            if (previewCoverOriginPath != null) {
                draftClipImageFilePath = previewCoverOriginPath;
            }
            Bitmap bitmapLIZIZ = CoverSelectorUtils.LIZIZ(draftClipImageFilePath);
            if (bitmapLIZIZ != null) {
                s0(this, bitmapLIZIZ, draftClipImageFilePath, true, null, 8);
            }
            z3 = false;
        } else {
            if (StringExtKt.isNotNullOrEmpty(draftClipImageFilePath) && getCreationData().getPublishModel().isCoverImageEdited()) {
                Bitmap bitmapLIZIZ2 = CoverSelectorUtils.LIZIZ(draftClipImageFilePath);
                if (bitmapLIZIZ2 != null) {
                    D0(bitmapLIZIZ2, previewCoverStartTimeInMilliseconds / this.f13252m, this.f13253t);
                }
            } else if (c766180Tun != null && StringExtKt.isNotNullOrEmpty(c766180Tun.LIZ)) {
                if (CoverSelectorUtils.LIZIZ(c766180Tun.LIZ) != null) {
                    float f = c766180Tun.LIZLLL;
                    String str = c766180Tun.LIZ;
                    F0(str, (long) (this.f13252m * f), false, z2, true, 0, new CoverSelectorOperateUIComponent$updateRecommendCover$1(str, this, f, z2));
                }
                draftClipImageFilePath = c766180Tun.LIZ;
                z3 = true;
            } else {
                CreationData creationData = getCreationData();
                Intrinsics.checkNotNullParameter(creationData, "<this>");
                if (creationData.getPublishMobData().isEditAwemeAfterPublish() && !getCreationData().getPublishModel().isCoverImageEdited()) {
                    Bitmap bitmapLIZIZ3 = CoverSelectorUtils.LIZIZ(draftClipImageFilePath);
                    if (bitmapLIZIZ3 != null) {
                        D0(bitmapLIZIZ3, 0.0f, false);
                    }
                } else {
                    I0(0L, new ALambdaS849S0100000_18(this, 484));
                }
            }
            z3 = false;
        }
        if (z2) {
            z0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.EDIT_COVER_ADJUSTMENT.getNameId());
            z0().r5().getEditor().LJIIZILJ().LLFF();
        }
        C0IFI c0ifi = new C0IFI(draftClipImageFilePath, previewCoverStartTimeInMilliseconds / this.f13252m, z2, z3, previewCoverFromAlbum);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSelectorOperateUIComponent >>> updateCoverPackData  cutParams = ");
        sb.append(c0ifi);
        C739860StR.LIZ(StringBuilderCache.release(sb));
        this.u.setValue(c0ifi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(float f, CoverUpdateSource coverUpdateSource) {
        C762120ToF c762120ToF;
        int i;
        MutableLiveData mutableLiveDataIB0;
        C762060To9 c762060To9;
        Rect rect;
        Pair pair;
        SurfaceView surfaceViewLIZIZ;
        I0((long) (this.f13252m * f), null);
        this.o = f;
        Bitmap bitmapLJ = x0().LJ();
        setState(new ALambdaS902S0100000_18(bitmapLJ, 520));
        int i2 = C766220Tur.LIZ[coverUpdateSource.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            Q0(bitmapLJ, (long) (this.f13252m * f), false, new ALambdaS22S0100001_18(this, f, 0));
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC767230TwU activeWindow = z0().FW0().getActiveWindow();
                    if (activeWindow != null && (surfaceViewLIZIZ = activeWindow.LIZIZ()) != null) {
                        C0U20.LIZJ(surfaceViewLIZIZ, false);
                    }
                    InterfaceC732680Shr interfaceC732680ShrT0 = t0();
                    if (interfaceC732680ShrT0 != null && (mutableLiveDataIB0 = interfaceC732680ShrT0.iB0()) != null && (c762060To9 = (C762060To9) mutableLiveDataIB0.getValue()) != null && (rect = c762060To9.LIZ) != null && this.p != null) {
                        int iWidth = rect.width();
                        int iHeight = rect.height();
                        float f2 = iWidth;
                        float f3 = iHeight;
                        float f4 = f2 / f3;
                        C762120ToF c762120ToF2 = this.p;
                        Intrinsics.checkNotNull(c762120ToF2);
                        int i3 = c762120ToF2.LIZ;
                        Intrinsics.checkNotNull(this.p);
                        float f5 = i3 / r0.LIZIZ;
                        if (f5 < f4) {
                            pair = TuplesKt.to(Integer.valueOf(iWidth), Integer.valueOf((int) (f2 / f5)));
                        } else {
                            pair = TuplesKt.to(Integer.valueOf((int) (f3 * f5)), Integer.valueOf(iHeight));
                        }
                        int iIntValue = ((Number) pair.getFirst()).intValue();
                        int iIntValue2 = ((Number) pair.getSecond()).intValue();
                        C762120ToF c762120ToF3 = this.p;
                        Intrinsics.checkNotNull(c762120ToF3);
                        int i4 = c762120ToF3.LIZJ;
                        C762120ToF c762120ToF4 = this.p;
                        Intrinsics.checkNotNull(c762120ToF4);
                        c762120ToF = new C762120ToF(iIntValue, iIntValue2, i4, c762120ToF4.LIZLLL);
                    } else {
                        c762120ToF = this.p;
                    }
                    int i5 = -1;
                    if (c762120ToF != null) {
                        i = c762120ToF.LIZ;
                        i5 = c762120ToF.LIZIZ;
                    } else {
                        i = -1;
                    }
                    SurfaceView surfaceView = this.l;
                    if (surfaceView != null) {
                        ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
                        layoutParams.width = i;
                        layoutParams.height = i5;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, layoutParams);
                        C0U20.LIZJ(surfaceView, true);
                    }
                    t0().ml0(false);
                    return;
                }
                I0((long) (this.f13252m * f), new ALambdaS29S0100001_18(this, f, 0));
                return;
            }
            Q0(bitmapLJ, (long) (this.f13252m * f), false, new ALambdaS22S0100001_18(this, f, 2));
            u0().LJIIL();
        }
    }

    public final void D0(Bitmap bitmap, final float f, boolean z2) {
        setState(new ALambdaS88S0110000_18(bitmap, z2, 15));
        setState(new Function1<C766240Tut, C766240Tut>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent$onlyUpdateSelectorUI$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C766240Tut invoke(C766240Tut c766240Tut) {
                C766240Tut setState = c766240Tut;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C766240Tut.LIZ(setState, null, null, null, f, null, 111);
            }
        });
        setState(AFLambdaS375S0000000_18.get$arr$(209));
    }

    public final void A0(float f, CoverSelectorUpdateType coverSelectorUpdateType, String str) {
        C766180Tun c766180Tun;
        InfiniPackCoverModel coverModel;
        InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) this.i.getValue(this, z[6]);
        if (interfaceC766270Tuw != null) {
            interfaceC766270Tuw.Nj0(CoverTemplateExpandState.COLLAPSE);
        }
        int i = C766220Tur.LIZIZ[coverSelectorUpdateType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                List<C766180Tun> list = this.s;
                CoverClipParams coverClipParams = null;
                if (list != null) {
                    c766180Tun = (C766180Tun) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    c766180Tun = null;
                }
                B0(false, c766180Tun);
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
                if (infiniPackData != null && (coverModel = infiniPackData.getCoverModel()) != null) {
                    CoverClipParams coverClipParams2 = this.r;
                    if (coverClipParams2 != null) {
                        coverClipParams = (CoverClipParams) C2325508x8.LIZ(C2325508x8.LIZJ(coverClipParams2), CoverClipParams.class);
                    }
                    coverModel.setPickFrameInfo(coverClipParams);
                    return;
                }
                return;
            }
            this.n = str;
            Bitmap bitmapLIZIZ = CoverSelectorUtils.LIZIZ(str);
            if (bitmapLIZIZ != null) {
                setState(new ALambdaS902S0100000_18(bitmapLIZIZ, 516));
            }
            O0(true, false, false, str, -1, 0L);
            return;
        }
        Bitmap bitmapLIZIZ2 = CoverSelectorUtils.LIZIZ(str);
        if (bitmapLIZIZ2 != null) {
            D0(bitmapLIZIZ2, f, false);
        }
        O0(false, false, false, str, -1, (long) (f * this.f13252m));
    }

    public final void E0(float f, CoverSelectorUpdateType coverSelectorUpdateType, String str) {
        C766150Tuk c766150TukPeek;
        String str2;
        CoverSelectorUpdateType coverSelectorUpdateType2;
        float f2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordCoverUpdateAction >>> type = ");
        sb.append(coverSelectorUpdateType);
        sb.append(", toPercent = ");
        sb.append(f);
        sb.append(", toFilePath = ");
        sb.append(str);
        C739860StR.LIZ(StringBuilderCache.release(sb));
        p2<C766150Tuk> p2Var = this.j;
        if (!p2Var.LIZ.isEmpty()) {
            c766150TukPeek = p2Var.LIZ.peek();
        } else {
            c766150TukPeek = null;
        }
        C766150Tuk c766150Tuk = c766150TukPeek;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recordCoverUpdateAction >>> currAction = ");
        sb2.append(c766150Tuk);
        C739860StR.LIZ(StringBuilderCache.release(sb2));
        if (c766150Tuk != null) {
            str2 = c766150Tuk.LJI;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            return;
        }
        ActionType actionType = ActionType.EDIT_COVER_UPDATE;
        String nameId = actionType.getNameId();
        if (c766150Tuk == null || (coverSelectorUpdateType2 = c766150Tuk.LIZJ) == null) {
            coverSelectorUpdateType2 = CoverSelectorUpdateType.INIT;
        }
        if (c766150Tuk != null) {
            f2 = c766150Tuk.LJ;
        } else {
            f2 = -1.0f;
        }
        if (c766150Tuk == null || (str3 = c766150Tuk.LJI) == null) {
            str3 = "";
        }
        C766150Tuk c766150Tuk2 = new C766150Tuk(nameId, coverSelectorUpdateType2, coverSelectorUpdateType, f2, f, str3, str);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("recordCoverUpdateAction >>> created coverAction = ");
        sb3.append(c766150Tuk2);
        C739860StR.LIZ(StringBuilderCache.release(sb3));
        z0().r5().getEditor().LJIIZILJ().LJLZ(null, null, actionType.getNameId());
        p2<C766150Tuk> p2Var2 = this.j;
        p2Var2.LIZ.push(c766150Tuk2);
        p2Var2.LIZIZ.clear();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
    public final void LLIIIL(int i, long j, float f, String str) {
        if (i != 4101) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSelectorOperateUIComponent onCallback >>> seekDone seekDone seekDone ,  type");
        sb.append(i);
        sb.append(" , ext = ");
        sb.append(j);
        sb.append(", f = ");
        sb.append(f);
        C739860StR.LIZ(StringBuilderCache.release(sb));
    }

    public final void Q0(Bitmap bitmap, final long j, final boolean z2, final Function1<? super String, Unit> function1) {
        StringBuilder sb = StringBuilderCache.get();
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
        }
        sb.append(interfaceC753170TZoLJJIIJ.LJIIL(creationId));
        sb.append("new_clip_");
        sb.append(System.currentTimeMillis());
        sb.append("_cover.jpeg");
        final String strRelease = StringBuilderCache.release(sb);
        CoverSelectorUtils.LJ(bitmap, strRelease, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent$updatePreViewTrack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = this.this$0;
                String str = strRelease;
                long j2 = j;
                boolean z3 = z2;
                ALambdaS181S1100000_4 aLambdaS181S1100000_4 = new ALambdaS181S1100000_4((Function1) function1, (Function1<? super String, Unit>) str, (String) 21);
                KProperty<Object>[] kPropertyArr = CoverSelectorOperateUIComponent.z;
                coverSelectorOperateUIComponent.F0(str, j2, z3, false, false, -1, aLambdaS181S1100000_4);
                return Unit.INSTANCE;
            }
        });
    }

    public static void s0(CoverSelectorOperateUIComponent coverSelectorOperateUIComponent, Bitmap bitmap, String str, boolean z2, Function0 function0, int i) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        coverSelectorOperateUIComponent.n = str;
        if (!z2) {
            coverSelectorOperateUIComponent.Q0(bitmap, (long) (coverSelectorOperateUIComponent.o * coverSelectorOperateUIComponent.f13252m), true, new ALambdaS888S0100000_4(function0, (Function0<Unit>) 761));
        }
        coverSelectorOperateUIComponent.setState(new ALambdaS902S0100000_18(bitmap, 515));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0(boolean r13, boolean r14, boolean r15, java.lang.String r16, int r17, long r18) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r12.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            r0 = r18
            r7 = r16
            r11 = r13
            if (r2 == 0) goto L75
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel r2 = r2.getCoverModel()
            if (r2 == 0) goto L75
            com.ss.ugc.aweme.creative.CoverClipParams r3 = r2.getPickFrameInfo()
            if (r3 == 0) goto L75
            r3.setPreviewCoverStartTimeInMilliseconds(r0)
            r3.setPreviewCoverFromAlbum(r11)
            r3.setPreviewCoverOriginPath(r7)
            r3.setDraftClipImageFilePath(r7)
            kotlin.Pair r2 = X.C524530Kau.LIZ(r7)
            java.lang.Object r2 = r2.getFirst()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3.setDraftCoverWidth(r2)
            kotlin.Pair r2 = X.C524530Kau.LIZ(r7)
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3.setDraftCoverHeight(r2)
            kotlin.Pair r2 = X.C524530Kau.LIZ(r7)
            java.lang.Object r2 = r2.getFirst()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3.setPreviewCoverOriginWidth(r2)
            kotlin.Pair r2 = X.C524530Kau.LIZ(r7)
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3.setPreviewCoverOriginHeight(r2)
        L75:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = r12.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r2 = r2.getEditorData()
            java.util.List r2 = r2.getPackData()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r2)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            r10 = r15
            r9 = r14
            if (r2 == 0) goto Laf
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel r3 = r2.getCoverModel()
            if (r3 == 0) goto Laf
            if (r11 != 0) goto Lfe
            r2 = 1
        L94:
            r3.setPicAdjust(r2)
            r2 = r17
            r3.setRecommendCoverIndex(r2)
            java.lang.String r2 = java.lang.String.valueOf(r0)
            r3.setCoverTimestamp(r2)
            if (r9 == 0) goto Lf1
            if (r10 == 0) goto Lf6
            java.lang.String r2 = "recommend_default"
        La9:
            r3.setVideoCoverSource(r2)
            r3.setRecommendPic(r10)
        Laf:
            X.0IFI r6 = new X.0IFI
            float r4 = (float) r0
            long r2 = r12.f13252m
            float r5 = (float) r2
            float r8 = r4 / r5
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "CoverSelectorOperateUIComponent >>> updateCoverPackData  cutParams = "
            r3.append(r2)
            r3.append(r6)
            java.lang.String r2 = ", timeMs = "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = ",totalTimeline = "
            r3.append(r0)
            long r0 = r12.f13252m
            r3.append(r0)
            java.lang.String r0 = ". timeMs / totalTimeline.toFloat() = "
            r3.append(r0)
            long r1 = r12.f13252m
            float r0 = (float) r1
            float r4 = r4 / r0
            r3.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            X.C739860StR.LIZ(r0)
            androidx.lifecycle.MutableLiveData<X.0IFI> r0 = r12.u
            r0.setValue(r6)
            return
        Lf1:
            if (r10 == 0) goto Lf6
            java.lang.String r2 = "recommend_pic"
            goto La9
        Lf6:
            if (r11 == 0) goto Lfb
            java.lang.String r2 = "upload"
            goto La9
        Lfb:
            java.lang.String r2 = "pic_adjust"
            goto La9
        Lfe:
            r2 = 0
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent.O0(boolean, boolean, boolean, java.lang.String, int, long):void");
    }

    public final void F0(String str, long j, boolean z2, boolean z3, boolean z4, int i, Function0<Unit> function0) {
        Iterator<T> it = z0().r5().getEditor().LJIIJ().LLJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC732090Sgu) it.next()).LJIJJLI(str);
        }
        z0().r5().getEditor().LJIJI();
        z0().LLIL();
        O0(z2, z3, z4, str, i, j);
        function0.invoke();
    }
}
