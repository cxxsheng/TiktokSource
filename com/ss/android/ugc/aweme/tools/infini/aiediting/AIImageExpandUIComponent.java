package com.ss.android.ugc.aweme.tools.infini.aiediting;

import X.AbstractC2274651Dts;
import X.C0QS0;
import X.C0SOG;
import X.C0TWZ;
import X.C0U93;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C2274291DtI;
import X.C505430JlC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683890QlM;
import X.C760650Tls;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC760660Tlt;
import X.InterfaceC761440Tn9;
import X.InterfaceC761450TnA;
import X.InterfaceC761990To2;
import X.InterfaceC767530Twy;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS451S0100000_18;
import Y.AObjectS288S0100000_18;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.experiment.SupportAIImageExpandOptMetaInfo;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS30S0500000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class AIImageExpandUIComponent extends UISlotComponent<InterfaceC761450TnA, AIImageExpandScene, C683890QlM, C0QS0> implements InterfaceC761450TnA, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public long g;
    public final String h;
    public final Function0<C683890QlM> i;
    public final Function0<C0QS0> j;
    public final Lazy k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Integer> f13164m;
    public CompositeDisposable n;
    public long o;

    public static final class ImageExpandException extends Exception {
        public final String message;
        public final int statusCode;

        public final ImageExpandException copy(int i, String str) {
            return new ImageExpandException(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImageExpandException)) {
                return false;
            }
            ImageExpandException imageExpandException = (ImageExpandException) obj;
            return this.statusCode == imageExpandException.statusCode && Intrinsics.areEqual(this.message, imageExpandException.message);
        }

        public int hashCode() {
            int i = this.statusCode * 31;
            String str = this.message;
            return i + (str == null ? 0 : str.hashCode());
        }

        @Override // java.lang.Throwable
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageExpandException(statusCode=");
            sb.append(this.statusCode);
            sb.append(", message=");
            sb.append(this.message);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public ImageExpandException(int i, String str) {
            this.statusCode = i;
            this.message = str;
        }
    }

    @Override // X.InterfaceC761450TnA
    public final MutableLiveData Iq0() {
        return this.l;
    }

    @Override // X.InterfaceC761450TnA
    public final MutableLiveData e61() {
        return this.f13164m;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C683890QlM> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QS0> getSceneActions() {
        return this.j;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, p[4]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        s0();
        this.n.dispose();
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, p[0]);
    }

    public final void s0() {
        if (Intrinsics.areEqual(this.l.getValue(), Boolean.FALSE)) {
            return;
        }
        t0();
        this.n.dispose();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIImageExpandUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIImageExpandUIComponent.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIImageExpandUIComponent.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIImageExpandUIComponent.class, "eraseApi", "getEraseApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIImageExpandUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIImageExpandUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        u0().Ec().observe(this, new C505430JlC(new ALambdaS902S0100000_18(this, 444)));
        if (this.a.LIZLLL(InfiniNextApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniNextApi.class, new ALambdaS902S0100000_18(this, 443));
        }
        if (SupportAIImageExpandOptMetaInfo.LIZ()) {
            u0().az0().observe(this, new AObjectS288S0100000_18(this, 29));
        }
    }

    public final void t0() {
        C0U93 c0u93LJFF;
        C680160QfL c680160QfL = this.f;
        KProperty<?>[] kPropertyArr = p;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[5]);
        if (interfaceC767530Twy != null && (c0u93LJFF = C768780Tyz.LJFF(interfaceC767530Twy)) != null) {
            c0u93LJFF.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.AI_EXPAND);
        }
        this.l.setValue(Boolean.FALSE);
        ((InterfaceC760660Tlt) this.c.getValue(this, kPropertyArr[1])).rp("image", false);
        u0().rV("ai_image_expand_requesting", false);
        setState(AFLambdaS371S0000000_16.get$arr$(418));
    }

    @Override // X.InterfaceC761450TnA
    public final void zy() {
        AIImageRecoveryData recoveryData;
        InterfaceC741680SwN interfaceC741680SwNR5 = u0().r5();
        if (interfaceC741680SwNR5.getData().getAiImageExpandData().getStatus() != 1 || (recoveryData = interfaceC741680SwNR5.getData().getAiImageExpandData().getRecoveryData()) == null) {
            return;
        }
        u0().RC(InfiniWindowsPreviewApi.PackFrom.AI_IMAGE_EXPAND, new ALambdaS491S0200000_18(interfaceC741680SwNR5, recoveryData, 122));
        InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = interfaceC741680SwNR5.getEditor().LJIIJ().LJJLIIIIJ();
        interfaceC732090SguLJJLIIIIJ.LJJIIZ(recoveryData.getTransformDecoration());
        ClipGenericTemplateDecoration genericTemplateDecoration = recoveryData.getGenericTemplateDecoration();
        if (genericTemplateDecoration != null) {
            interfaceC732090SguLJJLIIIIJ.LJJIIZ(genericTemplateDecoration);
        }
        ClipTrimDecoration trimDecoration = recoveryData.getTrimDecoration();
        if (trimDecoration != null) {
            interfaceC732090SguLJJLIIIIJ.LJJIIZ(trimDecoration);
        }
        interfaceC741680SwNR5.getData().setAiImageExpandData(new AIImageExpandData(0, null, null, null));
        this.f13164m.setValue(0);
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.d.getValue(this, p[2]);
        if (interfaceC761440Tn9 != null) {
            interfaceC761440Tn9.mF0(u0().r5(), InfiniAIEditConflictType.AI_EXPAND);
        }
        hide();
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [T, com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration] */
    /* JADX WARN: Type inference failed for: r15v0, types: [T, com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration] */
    @Override // X.InterfaceC761450TnA
    public final void DT0() {
        final InfiniClipOriginalData infiniClipOriginalData;
        Object next;
        LivePhotoDraftModel livePhotoModel;
        C0U93 c0u93LJFF;
        if (!NetworkUtils.isNetworkAvailable(C2274291DtI.LJFF(this))) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), "网络错误，请稍后重试");
            return;
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.f.getValue(this, p[5]);
        if (interfaceC767530Twy != null && (c0u93LJFF = C768780Tyz.LJFF(interfaceC767530Twy)) != null) {
            c0u93LJFF.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.AI_EXPAND);
        }
        show();
        final InterfaceC741680SwN interfaceC741680SwNR5 = u0().r5();
        InfiniPackData data = u0().r5().getData();
        final PackEditorRuntime editor = u0().r5().getEditor();
        Pair pair = TuplesKt.to(Integer.valueOf(editor.LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface()), Integer.valueOf(editor.LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface()));
        InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = editor.LJIIJ().LJJLIIIIJ();
        if ((C0TWZ.LIZJ(getCreationData().getLivePhotoModel()) && (livePhotoModel = getCreationData().getLivePhotoModel()) != null && livePhotoModel.getMode() == 3) || InfiniPackDataReviewerExtKt.LJJLIIIJJI(u0().r5().getData())) {
            Iterator<T> it = data.getOriginDataList().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            infiniClipOriginalData = (InfiniClipOriginalData) next;
            if (infiniClipOriginalData == null) {
                infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) data.getOriginDataList());
            }
        } else {
            infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) data.getOriginDataList());
        }
        C760650Tls c760650Tls = new C760650Tls(infiniClipOriginalData.getDraftDirFilePath(), infiniClipOriginalData.getRotatedWidth(), infiniClipOriginalData.getRotatedHeight());
        if (!((File) this.k.getValue()).exists()) {
            ((File) this.k.getValue()).mkdirs();
        }
        final ?? LJIL = interfaceC732090SguLJJLIIIIJ.LJIL();
        final ?? LJJJ = interfaceC732090SguLJJLIIIIJ.LJJJ();
        final ClipTrimDecoration clipTrimDecorationLJJIJ = interfaceC732090SguLJJLIIIIJ.LJJIJ();
        final ClipGenericTemplateDecoration clipGenericTemplateDecorationLJIILIIL = interfaceC732090SguLJJLIIIIJ.LJIILIIL();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LJIL;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = LJJJ;
        this.l.setValue(Boolean.TRUE);
        ((InterfaceC760660Tlt) this.c.getValue(this, p[1])).rp("image", true);
        u0().rV("ai_image_expand_requesting", true);
        setState(AFLambdaS371S0000000_16.get$arr$(419));
        final float fLJLLJ = editor.LJIIJ().LJLLJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((File) this.k.getValue()).getAbsolutePath());
        sb.append(File.separator);
        sb.append(System.currentTimeMillis());
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        this.g = System.currentTimeMillis();
        if (!this.n.isDisposed()) {
            this.n.dispose();
        }
        this.n = new CompositeDisposable();
        this.o = this.g;
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS99S0100000_12((Function1) AFLambdaS375S0000000_18.get$arr$(189), 108));
        }
        this.n.add(Observable.create(new ObservableOnSubscribe() { // from class: X.0SBe
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> it2) {
                T t2;
                Intrinsics.checkNotNullParameter(it2, "it");
                float f = fLJLLJ;
                if (f >= 1.0f) {
                    t2 = (T) new ClipTransformDecoration(0.0f, 0.0f, LJIL.getFitScale() * 0.66f, 1.0f, false, false, 0.0f, 0.0f);
                } else if (f < 0.3f) {
                    t2 = (T) new ClipTransformDecoration(0.0f, 0.0f, Math.max(LJIL.getFitScale() * 0.33f, LJIL.getScale()), 1.0f, false, false, 0.0f, 0.0f);
                } else {
                    t2 = null;
                }
                INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ();
                ArrayList arrayList = new ArrayList();
                Ref.ObjectRef<ClipTransformDecoration> objectRef3 = objectRef;
                if (t2 != null) {
                    objectRef3.element = t2;
                    arrayList.add(t2);
                }
                it2.onNext(iNLEMainTrackEditorRuntimeLJIIJ.LJLIIL(arrayList));
                it2.onComplete();
            }
        }).flatMap(new AFunctionS451S0100000_18(new ALambdaS235S0300000_12(this, (AIImageExpandUIComponent) file, (File) pair, (Pair<Integer, Integer>) 98), 13)).observeOn(Schedulers.io()).flatMap(new AFunctionS451S0100000_18(new ALambdaS30S0500000_18(this, (AIImageExpandUIComponent) objectRef, (Ref.ObjectRef<ClipTransformDecoration>) objectRef2, (Ref.ObjectRef<ClipCropDecoration>) c760650Tls, (C760650Tls) file, (File) 2), 13)).map(new AFunctionS451S0100000_18(new ALambdaS241S0300000_18(pair, (Pair<Integer, Integer>) this, (AIImageExpandUIComponent) infiniClipOriginalData, (InfiniClipOriginalData) 62), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new Function1<ClipComposer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent$onImageExpand$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ClipComposer clipComposer) {
                String recommendMaterialId;
                String str;
                C0SOG second;
                ClipComposer clipComposer2 = clipComposer;
                this.this$0.u0().RC(InfiniWindowsPreviewApi.PackFrom.AI_IMAGE_EXPAND, new ALambdaS491S0200000_18(interfaceC741680SwNR5, clipComposer2, BuildConfig.VERSION_CODE));
                ClipGenericTemplateDecoration clipGenericTemplateDecoration = clipGenericTemplateDecorationLJIILIIL;
                if (clipGenericTemplateDecoration != null) {
                    recommendMaterialId = clipGenericTemplateDecoration.getRecommendMaterialId();
                } else {
                    recommendMaterialId = null;
                }
                Pair<InterfaceC741680SwN, C0SOG> pairLIZLLL = this.this$0.u0().Y2().LIZLLL();
                if (pairLIZLLL != null && (second = pairLIZLLL.getSecond()) != null) {
                    str = second.LIZ;
                } else {
                    str = null;
                }
                if (recommendMaterialId != null && StringExtKt.isNotNullOrEmpty(recommendMaterialId) && str != null && StringExtKt.isNotNullOrEmpty(str)) {
                    interfaceC741680SwNR5.getEditor().LJIIJ().LJJLIIIIJ().LJIJI(recommendMaterialId, this.this$0.h);
                }
                interfaceC741680SwNR5.getData().setAiImageExpandData(new AIImageExpandData(1, new AIImageRecoveryData(((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR5.getEditor().LJIIJ().LLJ())).LJJIJIIJI(), infiniClipOriginalData, LJIL, LJJJ, clipGenericTemplateDecorationLJIILIIL, clipTrimDecorationLJJIJ), null, clipComposer2.getFileUrl()));
                this.this$0.f13164m.setValue(1);
                this.this$0.x0(0, System.currentTimeMillis() - this.this$0.g, "");
                this.this$0.t0();
                AIImageExpandUIComponent aIImageExpandUIComponent = this.this$0;
                InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) aIImageExpandUIComponent.d.getValue(aIImageExpandUIComponent, AIImageExpandUIComponent.p[2]);
                if (interfaceC761440Tn9 != null) {
                    interfaceC761440Tn9.Dr0(this.this$0.u0().r5(), new InfiniAIEditConflictData(InfiniAIEditConflictType.AI_EXPAND, null));
                }
                return Unit.INSTANCE;
            }
        }, 108), new AConsumerS99S0100000_12((Function1) new ALambdaS902S0100000_18(this, 446), 108)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIImageExpandUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        int status;
        InfiniPackData data;
        AIImageExpandData aiImageExpandData;
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC760660Tlt.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC761990To2.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.h = "AIImageExpandUIComponent";
        this.i = AFLambdaS314S0000000_16.get$arr$(764);
        this.j = new ALambdaS849S0100000_18(this, 401);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 400));
        this.l = new MutableLiveData<>();
        InterfaceC741680SwN interfaceC741680SwNR5 = u0().r5();
        if (interfaceC741680SwNR5 != null && (data = interfaceC741680SwNR5.getData()) != null && (aiImageExpandData = data.getAiImageExpandData()) != null) {
            status = aiImageExpandData.getStatus();
        } else {
            status = 0;
        }
        this.f13164m = new MutableLiveData<>(Integer.valueOf(status));
        this.n = new CompositeDisposable();
    }

    public final void x0(int i, long j, String str) {
        InfiniMobUtils.Companion.EventBuilder eventBuilderLIZ = InfiniMobUtils.Companion.LIZ(getCreationData());
        eventBuilderLIZ.LIZJ();
        eventBuilderLIZ.LIZ();
        eventBuilderLIZ.LIZIZ();
        InfiniMobUtils.Companion.EventBuilder.LIZLLL(eventBuilderLIZ);
        InfiniMobUtils.Companion.EventBuilder.LJIIIZ(eventBuilderLIZ);
        eventBuilderLIZ.LJ();
        eventBuilderLIZ.LJI(Integer.valueOf(i), "status");
        eventBuilderLIZ.LJII("errorMsg", str);
        eventBuilderLIZ.LJI(Long.valueOf(j), "duration");
        eventBuilderLIZ.LJFF("ai_image_expand_success_rate");
    }
}
