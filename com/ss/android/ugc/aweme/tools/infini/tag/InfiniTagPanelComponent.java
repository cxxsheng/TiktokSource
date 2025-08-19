package com.ss.android.ugc.aweme.tools.infini.tag;

import X.AbstractC2274651Dts;
import X.C0SFS;
import X.C0T0N;
import X.C0TRM;
import X.C0U93;
import X.C1373290ljQ;
import X.C1894850zIe;
import X.C2274291DtI;
import X.C2318551FiU;
import X.C23659098s;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C728400Sax;
import X.C733290Siq;
import X.C736240Snb;
import X.C736840SoZ;
import X.C736940Soj;
import X.C736990Soo;
import X.C737650Sps;
import X.C739520Sst;
import X.C740200Stz;
import X.C741760SwV;
import X.C741780SwX;
import X.C741830Swc;
import X.C768780Tyz;
import X.C901003Xh;
import X.InterfaceC1882870yzK;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC736960Sol;
import X.InterfaceC738620SrR;
import X.InterfaceC741680SwN;
import X.InterfaceC767530Twy;
import Y.ACallableS52S0300000_17;
import Y.AConsumerS104S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.interact.animator.InteractStickerAnimatorHelper;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import com.ss.android.ugc.aweme.tag.datasource.TagPanelDataCenter;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.project.EditKitProjectOptimized;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS94S0201000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class InfiniTagPanelComponent extends UIStateComponent<InterfaceC736960Sol, C740200Stz, C741760SwV> implements InterfaceC736960Sol, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final String i;
    public final Function0<C740200Stz> j;
    public final Function0<C741760SwV> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13526m;
    public C1894850zIe n;
    public final TagPanelDataCenter o;
    public final CompositeDisposable p;
    public final HashMap<String, C2318551FiU> q;
    public final HashMap<String, String> r;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C740200Stz> getDefaultStates() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C741760SwV> getSceneActions() {
        return this.k;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, s[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C1894850zIe c1894850zIe = this.n;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        this.n = null;
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.h.getValue(this, s[4]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, s[1]);
    }

    public final InfiniTagPanelScene x0() {
        return (InfiniTagPanelScene) this.f13526m.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniTagPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniTagPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniTagPanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniTagPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniTagPanelComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void HC() {
        TagInteractionStickerStruct tagInteractionStickerStructLIZJ;
        final C736840SoZ c736840SoZInvoke;
        C736940Soj c736940Soj;
        C736240Snb c736240Snb;
        InterfaceC738620SrR tagStickerApi;
        final InfiniTagPanelScene infiniTagPanelSceneX0 = x0();
        final ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 813);
        if (infiniTagPanelSceneX0.getUiStates().getState().LIZJ) {
            if (infiniTagPanelSceneX0.LLJLIL().getStruct().type == 1 && Intrinsics.areEqual(infiniTagPanelSceneX0.LLJLIL().getStruct().title, infiniTagPanelSceneX0.i.getValue())) {
                C736840SoZ c736840SoZ = infiniTagPanelSceneX0.getUiStates().getState().LIZIZ;
                if (c736840SoZ != null && (tagStickerApi = infiniTagPanelSceneX0.LLJJJIL().hf0().getTagStickerApi()) != null) {
                    tagStickerApi.mA(c736840SoZ, c736840SoZ.j);
                }
                aLambdaS848S0100000_17.invoke();
            } else {
                TagInteractionStickerStruct struct = infiniTagPanelSceneX0.LLJLIL().getStruct();
                C736840SoZ c736840SoZ2 = infiniTagPanelSceneX0.getUiStates().getState().LIZIZ;
                if (c736840SoZ2 != null && (c736940Soj = c736840SoZ2.L) != null && (c736240Snb = c736940Soj.LIZIZ) != null) {
                    tagInteractionStickerStructLIZJ = c736240Snb.LIZJ();
                } else {
                    tagInteractionStickerStructLIZJ = null;
                }
                boolean z = !Intrinsics.areEqual(struct, tagInteractionStickerStructLIZJ);
                if (z) {
                    c736840SoZInvoke = infiniTagPanelSceneX0.getUiActions().LIZIZ.invoke(infiniTagPanelSceneX0.LLJLIL().getStruct());
                } else {
                    c736840SoZInvoke = infiniTagPanelSceneX0.getUiStates().getState().LIZIZ;
                }
                if (c736840SoZInvoke == null) {
                    infiniTagPanelSceneX0.LLJLLIL().LJ();
                    aLambdaS848S0100000_17.invoke();
                } else {
                    if (z) {
                        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIL = infiniTagPanelSceneX0.LLJJIJIL();
                        C733290Siq c733290Siq = c736840SoZInvoke.L.LIZ;
                        PointF pointFLJIIJ = interactStickerAnimatorHelperLLJJIJIL.LJIIJ(c733290Siq.LIZ, c733290Siq.LIZIZ);
                        C739520Sst c739520Sst = new C739520Sst(pointFLJIIJ.x, pointFLJIIJ.y, c736840SoZInvoke.LJJJJZI(), c736840SoZInvoke.LJJJJLI(), 16);
                        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIL2 = infiniTagPanelSceneX0.LLJJIJIL();
                        interactStickerAnimatorHelperLLJJIJIL2.getClass();
                        interactStickerAnimatorHelperLLJJIJIL2.LIZJ = c739520Sst;
                    } else {
                        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIL3 = infiniTagPanelSceneX0.LLJJIJIL();
                        C739520Sst positionInfo = infiniTagPanelSceneX0.LLJJIJIL().LIZIZ;
                        Intrinsics.checkNotNull(positionInfo);
                        interactStickerAnimatorHelperLLJJIJIL3.getClass();
                        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
                        interactStickerAnimatorHelperLLJJIJIL3.LIZJ = positionInfo;
                    }
                    infiniTagPanelSceneX0.LLJJIJIIJIL().LIZJ(new ALambdaS901S0100000_17(c736840SoZInvoke, 696));
                    TimonTransmit.android_view_View_post(infiniTagPanelSceneX0.LLJJIJIIJIL(), new Runnable() { // from class: X.0SwO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIL4 = infiniTagPanelSceneX0.LLJJIJIL();
                            ViewGroup viewGroup = infiniTagPanelSceneX0.c;
                            if (viewGroup == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                                viewGroup = null;
                            }
                            C741770SwW c741770SwWLLJLIL = infiniTagPanelSceneX0.LLJLIL();
                            C741770SwW c741770SwWLLJJIJIIJIL = infiniTagPanelSceneX0.LLJJIJIIJIL();
                            final C736840SoZ c736840SoZ3 = c736840SoZInvoke;
                            final InfiniTagPanelScene infiniTagPanelScene = infiniTagPanelSceneX0;
                            final Function0<Unit> function0 = aLambdaS848S0100000_17;
                            InteractStickerAnimatorHelper.LJI(interactStickerAnimatorHelperLLJJIJIL4, viewGroup, c741770SwWLLJLIL, c741770SwWLLJJIJIIJIL, 0, null, new AnimatorListenerAdapter() { // from class: X.0SwR
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c736840SoZ3.LJJJJJL().setVisible(true);
                                    infiniTagPanelScene.LLJJIJIIJIL().setVisibility(8);
                                    Function0<Unit> function02 = function0;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c736840SoZ3.LJJJJJL().setVisible(false);
                                    infiniTagPanelScene.LLJJIJIIJIL().setVisibility(0);
                                    infiniTagPanelScene.LLJLIL().setVisibility(8);
                                }
                            }, 216);
                        }
                    });
                }
            }
            infiniTagPanelSceneX0.LLJLLIL().LJ();
        } else {
            infiniTagPanelSceneX0.LLJLLIL().LJ();
            aLambdaS848S0100000_17.invoke();
        }
        ((InterfaceC429780GmT) this.g.getValue(this, s[3])).zo0().LIZJ((C741780SwX) this.l.getValue());
        setState(AFLambdaS373S0000000_17.get$arr$(245));
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi
    public final void Vg() throws Resources.NotFoundException {
        InterfaceC733950Sju interfaceC733950SjuM6;
        C0U93 c0u93LIZLLL;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!this.a.isAdded(x0())) {
            this.a.add(this.c, x0(), "InfiniTagPanelScene");
        }
        if (!this.a.isShowing(x0())) {
            this.a.show(x0());
        }
        u0().rV("showTagPanel", true);
        C680160QfL c680160QfL = this.f;
        KProperty<?>[] kPropertyArr = s;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.TagPanel);
        }
        InterfaceC732660Shp editStickerServiceApi = s0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (interfaceC733950SjuM6 = editStickerServiceApi.M6(u0().r5().getData().getUuid())) != null) {
            interfaceC733950SjuM6.LJII();
        }
        final InfiniTagPanelScene infiniTagPanelSceneX0 = x0();
        if (infiniTagPanelSceneX0.getUiStates().getState().LIZJ) {
            if (infiniTagPanelSceneX0.getUiStates().getState().LIZIZ == null) {
                infiniTagPanelSceneX0.LLJLLIL().LJI(jElapsedRealtime);
                ViewGroup viewGroup = infiniTagPanelSceneX0.c;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                    viewGroup = null;
                }
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelScene$showPanel$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        infiniTagPanelSceneX0.LLJLIL().LIZJ(new ALambdaS901S0100000_17(infiniTagPanelSceneX0, 697));
                        infiniTagPanelSceneX0.LLJLIL().setVisibility(0);
                    }
                });
            }
        } else {
            infiniTagPanelSceneX0.LLJLLIL().LJI(jElapsedRealtime);
        }
        ((InterfaceC429780GmT) this.g.getValue(this, kPropertyArr[3])).zo0().LIZIZ((C741780SwX) this.l.getValue());
        String strT0 = t0(u0().r5());
        if (strT0 == null) {
            strT0 = "";
        }
        if (!TextUtils.isEmpty(strT0) && !this.q.containsKey(strT0)) {
            C0T0N<C2318551FiU> c0t0n = new C0T0N<C2318551FiU>() { // from class: X.0SwZ
                @Override // X.C0T0N
                public final void onFailed(int i, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                }

                @Override // X.C0T0N
                public final void onSuccess(C2318551FiU c2318551FiU) {
                    C2318551FiU tagsInfo = c2318551FiU;
                    Intrinsics.checkNotNullParameter(tagsInfo, "tagsInfo");
                    InfiniTagPanelComponent infiniTagPanelComponent = this.LIZ;
                    infiniTagPanelComponent.getClass();
                    String strT02 = infiniTagPanelComponent.t0(infiniTagPanelComponent.u0().r5());
                    if (strT02 == null) {
                        strT02 = "";
                    }
                    if (!TextUtils.isEmpty(strT02) && !tagsInfo.LIZ().isEmpty() && !infiniTagPanelComponent.q.containsKey(strT02)) {
                        infiniTagPanelComponent.q.put(strT02, tagsInfo);
                    }
                    List<C1396610mL2> listLIZ = tagsInfo.LIZ();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C1396610mL2) it.next()).LJ());
                    }
                }
            };
            TagPanelDataCenter tagPanelDataCenter = this.o;
            String strT02 = t0(u0().r5());
            if (strT02 == null) {
                strT02 = "";
            }
            this.p.add(tagPanelDataCenter.LIZIZ("", "recommend", strT02).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(c0t0n, (C0T0N<C2318551FiU>) 685), 23), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(c0t0n, (C0T0N<C2318551FiU>) 686), 23)));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        String absolutePath;
        String draftDirFilePath;
        super.onCreate();
        if (C0TRM.LJI() && ABManager.getInstance().getBooleanValue(true, "enable_image_edit_page_extract", 31744, true)) {
            List<InterfaceC741680SwN> listLJJIJLIJ = u0().Ae().LJJIJLIJ();
            if ((listLJJIJLIJ instanceof Collection) && listLJJIJLIJ.isEmpty()) {
                return;
            }
            Iterator<T> it = listLJJIJLIJ.iterator();
            while (it.hasNext()) {
                if (!(!TextUtils.isEmpty(t0((InterfaceC741680SwN) it.next())))) {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2274291DtI.LJ(this));
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) == null) {
                        return;
                    }
                    List<InfiniPackData> packData = u0().Ae().getData().getPackData();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
                    Iterator<T> it2 = packData.iterator();
                    while (it2.hasNext()) {
                        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniPackData) it2.next()).getOriginDataList());
                        if (infiniClipOriginalData != null) {
                            draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                        } else {
                            draftDirFilePath = null;
                        }
                        arrayList.add(draftDirFilePath);
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            if (TextUtils.isEmpty((String) it3.next())) {
                                return;
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        String str = (String) it4.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(' ');
                        arrayList2.add(StringBuilderCache.release(sb));
                    }
                    ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 687);
                    C1894850zIe c1894850zIe = new C1894850zIe();
                    Task.callInBackground(new ACallableS52S0300000_17(c1894850zIe, new C0SFS(arrayList, absolutePath), aLambdaS901S0100000_17, 2));
                    this.n = c1894850zIe;
                    return;
                }
            }
        }
    }

    public final String t0(InterfaceC741680SwN interfaceC741680SwN) {
        if (EditKitProjectOptimized.LIZ()) {
            return this.r.get(interfaceC741680SwN.getData().getUuid());
        }
        return interfaceC741680SwN.LJIJI();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi
    public final void eI0(final C736840SoZ sticker) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        setState(new ALambdaS901S0100000_17(sticker, 684));
        TagInteractionStickerStruct struct = sticker.L.LIZIZ.LIZJ();
        CreationData creationData = getCreationData();
        int iIndexOf = u0().Ae().LJJIJLIJ().indexOf(u0().r5());
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(struct, "struct");
        CreativeMonitorExperiment.LJII("tag_reedit", new ALambdaS94S0201000_50(struct, creationData, iIndexOf, 8));
        Vg();
        SceneExtensionsKt.LIZJ(x0(), new Runnable() { // from class: X.0SwU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                final int iLIZLLL;
                final InfiniTagPanelScene infiniTagPanelSceneX0 = this.a.x0();
                final C736840SoZ sticker2 = sticker;
                infiniTagPanelSceneX0.getClass();
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                if (infiniTagPanelSceneX0.getUiStates().getState().LIZJ) {
                    PointF pointFLJIIJ = infiniTagPanelSceneX0.LLJJIJIL().LJIIJ(sticker2.LJIL(), sticker2.LJJ());
                    C739520Sst c739520Sst = new C739520Sst(pointFLJIIJ.x, pointFLJIIJ.y, sticker2.LJJJJZI(), sticker2.LJJJJLI(), 16);
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIL = infiniTagPanelSceneX0.LLJJIJIL();
                    interactStickerAnimatorHelperLLJJIJIL.getClass();
                    interactStickerAnimatorHelperLLJJIJIL.LIZIZ = c739520Sst;
                    TagInteractionStickerStruct tagInteractionStickerStructBuild = sticker2.L.LIZIZ.LIZJ().newBuilder().build();
                    infiniTagPanelSceneX0.LLJLIL().LIZJ(new ALambdaS901S0100000_17(tagInteractionStickerStructBuild, 694));
                    infiniTagPanelSceneX0.LLJJIJIIJIL().LIZJ(new ALambdaS901S0100000_17(tagInteractionStickerStructBuild, 695));
                    TimonTransmit.android_view_View_post(infiniTagPanelSceneX0.LLJJIJIIJIL(), new Runnable() { // from class: X.0SwQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIL2 = infiniTagPanelSceneX0.LLJJIJIL();
                            ViewGroup viewGroup = infiniTagPanelSceneX0.c;
                            if (viewGroup == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                                viewGroup = null;
                            }
                            View coreView = sticker2.LJJJJJL().LJJIII().getCoreView();
                            C741770SwW c741770SwWLLJJIJIIJIL = infiniTagPanelSceneX0.LLJJIJIIJIL();
                            final C736840SoZ c736840SoZ = sticker2;
                            final InfiniTagPanelScene infiniTagPanelScene = infiniTagPanelSceneX0;
                            InteractStickerAnimatorHelper.LJFF(interactStickerAnimatorHelperLLJJIJIL2, viewGroup, coreView, c741770SwWLLJJIJIIJIL, false, 0, new AnimatorListenerAdapter() { // from class: X.0SwP
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    infiniTagPanelScene.LLJLIL().setY(infiniTagPanelScene.LLJJIJIIJIL().getY());
                                    infiniTagPanelScene.LLJLIL().setVisibility(0);
                                    infiniTagPanelScene.LLJJIJIIJIL().setVisibility(8);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c736840SoZ.LJJJJJL().setVisible(false);
                                    infiniTagPanelScene.LLJLIL().setVisibility(8);
                                    infiniTagPanelScene.LLJJIJIIJIL().setVisibility(0);
                                }
                            }, 88);
                        }
                    });
                }
                TagInteractionStickerStruct struct2 = sticker2.L.LIZIZ.LIZJ();
                final C1G45 c1g45LLJLLIL = infiniTagPanelSceneX0.LLJLLIL();
                c1g45LLJLLIL.getClass();
                Intrinsics.checkNotNullParameter(struct2, "struct");
                if (c1g45LLJLLIL.c) {
                    c1g45LLJLLIL.j = false;
                    c1g45LLJLLIL.e.startTransition(new C696830REw());
                    C1375690lnI c1375690lnI = c1g45LLJLLIL.g;
                    if (c1375690lnI != null) {
                        c1375690lnI.LIZ(true);
                    }
                }
                final String str = struct2.title;
                if (str == null) {
                    str = "";
                }
                int i = struct2.type;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 8) {
                                iLIZLLL = c1g45LLJLLIL.LIZLLL(1);
                                C1378105Ku c1378105Ku = c1g45LLJLLIL.n;
                                if (c1378105Ku != null) {
                                    c1378105Ku.LIZJ(str);
                                }
                            } else {
                                iLIZLLL = c1g45LLJLLIL.LIZLLL(8);
                            }
                        } else {
                            iLIZLLL = c1g45LLJLLIL.LIZLLL(4);
                        }
                    } else {
                        iLIZLLL = c1g45LLJLLIL.LIZLLL(3);
                    }
                } else {
                    iLIZLLL = c1g45LLJLLIL.LIZLLL(2);
                }
                ViewPager viewPager = null;
                if (c1g45LLJLLIL.c) {
                    ViewPager viewPager2 = c1g45LLJLLIL.k;
                    if (viewPager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    } else {
                        viewPager = viewPager2;
                    }
                    viewPager.setCurrentItem(iLIZLLL, false);
                    if (iLIZLLL == c1g45LLJLLIL.LIZLLL(1)) {
                        TimonTransmit.android_view_View_post(c1g45LLJLLIL.b, new Runnable() { // from class: X.0lin
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                List<? extends View> list = c1g45LLJLLIL.q;
                                if (list == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("pageList");
                                    list = null;
                                }
                                View view = list.get(iLIZLLL);
                                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.tag.page.InfiniCustomTagInputContainerView");
                                final EditText editText = ((C430780Go5) view).getEditText();
                                editText.getText().replace(0, editText.getText().length(), str);
                                editText.requestFocus();
                                TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0li1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(editText);
                                        if (windowInsetsController != null) {
                                            windowInsetsController.show(WindowInsetsCompat.Type.ime());
                                        }
                                    }
                                });
                            }
                        });
                    }
                } else {
                    ViewPager viewPager3 = c1g45LLJLLIL.k;
                    if (viewPager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    } else {
                        viewPager = viewPager3;
                    }
                    viewPager.setCurrentItem(iLIZLLL, true);
                }
                c1g45LLJLLIL.LJFF(struct2.shootPositionTag);
            }
        });
    }

    @Override // X.InterfaceC736960Sol, com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi
    public void onGestureEvent(C736840SoZ sticker, TagPanelApi.TagStickerGestureEventType eventType) {
        C741830Swc c741830Swc;
        InteractStickerContentView interactStickerContentView;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = C737650Sps.LIZ[eventType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                TagInteractionStickerStruct struct = sticker.L.LIZIZ.LIZJ();
                CreationData creationData = getCreationData();
                int iIndexOf = u0().Ae().LJJIJLIJ().indexOf(u0().r5());
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(struct, "struct");
                CreativeMonitorExperiment.LJII("tag_delete", new ALambdaS94S0201000_50(struct, creationData, iIndexOf, 7));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        View viewLJJI = sticker.LJJI();
        View coreView = null;
        if ((viewLJJI instanceof C736990Soo) && (interactStickerContentView = (InteractStickerContentView) viewLJJI) != null) {
            coreView = interactStickerContentView.getCoreView();
        }
        if ((coreView instanceof C741830Swc) && (c741830Swc = (C741830Swc) coreView) != null) {
            Rect rectK20 = u0().k20();
            sticker.L.LIZIZ.LIZLLL((c741830Swc.getTranslationX() + (-c741830Swc.getOffsetX())) / rectK20.width());
            sticker.L.LIZIZ.LJ((c741830Swc.getTranslationY() + (-c741830Swc.getOffsetY())) / rectK20.height());
        }
        TagInteractionStickerStruct struct2 = sticker.L.LIZIZ.LIZJ();
        CreationData creationData2 = getCreationData();
        Integer numValueOf = Integer.valueOf(u0().Ae().LJJIJLIJ().indexOf(u0().r5()));
        Intrinsics.checkNotNullParameter(creationData2, "creationData");
        Intrinsics.checkNotNullParameter(struct2, "struct");
        CreativeMonitorExperiment.LJII("tag_drag", new ALambdaS272S0300000_50(struct2, creationData2, numValueOf, 23));
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi
    public final void uh0(C736840SoZ sticker, String pack) {
        boolean z;
        boolean z2;
        C741830Swc c741830Swc;
        InteractStickerContentView interactStickerContentView;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(pack, "pack");
        int width = sticker.LJJJJJL().LJJIII().getCoreView().getWidth();
        if (sticker.L.LIZIZ.LIZJ().orientation != 0) {
            z = true;
        } else {
            z = false;
        }
        float f = width;
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), Float.valueOf(f - C901003Xh.LIZ(5.0f)));
        Float fValueOf = Float.valueOf(C901003Xh.LIZ(5.0f));
        if (objLIZ == null) {
            objLIZ = fValueOf;
        }
        float fFloatValue = ((Number) objLIZ).floatValue();
        TagInteractionStickerStruct tagInteractionStickerStructLIZJ = sticker.L.LIZIZ.LIZJ();
        if (tagInteractionStickerStructLIZJ.orientation == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object objLIZ2 = C23659098s.LIZ(Boolean.valueOf(z2), 1);
        if (objLIZ2 == null) {
            objLIZ2 = 0;
        }
        tagInteractionStickerStructLIZJ.orientation = ((Number) objLIZ2).intValue();
        Rect rectK20 = u0().k20();
        float f2 = f * 0.5f;
        float fLIZ = (sticker.L.LIZIZ.LIZ() + (fFloatValue / rectK20.width())) - (f2 / rectK20.width());
        float f3 = C728400Sax.F;
        float fWidth = rectK20.width() - C728400Sax.E;
        float fWidth2 = (rectK20.width() * fLIZ) - f2;
        if (fWidth2 - f3 < 0.0f) {
            fLIZ += ((f3 - fWidth2) + C728400Sax.G) / rectK20.width();
        }
        float fWidth3 = (rectK20.width() * fLIZ) + f2;
        if (fWidth3 - fWidth > 0.0f) {
            fLIZ += ((fWidth - fWidth3) - C728400Sax.G) / rectK20.width();
        }
        sticker.LLFFF(fLIZ);
        sticker.LJJJJJL().LJJIIJ();
        View viewLJJI = sticker.LJJI();
        View coreView = null;
        if ((viewLJJI instanceof C736990Soo) && (interactStickerContentView = (InteractStickerContentView) viewLJJI) != null) {
            coreView = interactStickerContentView.getCoreView();
        }
        if ((coreView instanceof C741830Swc) && (c741830Swc = (C741830Swc) coreView) != null) {
            Rect rectK202 = u0().k20();
            sticker.L.LIZIZ.LIZLLL((c741830Swc.getTranslationX() + (-c741830Swc.getOffsetX())) / rectK202.width());
            sticker.L.LIZIZ.LJ((c741830Swc.getTranslationY() + (-c741830Swc.getOffsetY())) / rectK202.height());
        }
        TagInteractionStickerStruct struct = sticker.L.LIZIZ.LIZJ();
        CreationData creationData = getCreationData();
        int iIndexOf = u0().Ae().LJJIJLIJ().indexOf(u0().r5());
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(struct, "struct");
        CreativeMonitorExperiment.LJII("tag_adjust", new ALambdaS94S0201000_50(struct, creationData, iIndexOf, 9));
    }

    public InfiniTagPanelComponent(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = i;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.i = "InfiniTagPanelComponent";
        this.j = AFLambdaS315S0000000_17.get$arr$(335);
        this.k = new ALambdaS848S0100000_17(this, 818);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 814));
        this.f13526m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 815));
        this.o = new TagPanelDataCenter();
        this.p = new CompositeDisposable();
        this.q = new HashMap<>();
        this.r = new HashMap<>();
    }
}
