package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.C0SFP;
import X.C0SOF;
import X.C0T36;
import X.C0UD2;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C675000QSx;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C734130SkC;
import X.C734250SkO;
import X.C734270SkQ;
import X.C734370Ska;
import X.C736160SnT;
import X.C736460Snx;
import X.C736560So7;
import X.C736570So8;
import X.C738060SqX;
import X.C738990Ss2;
import X.C760300TlJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC732660Shp;
import X.InterfaceC734140SkD;
import X.InterfaceC738150Sqg;
import X.InterfaceC738680SrX;
import X.InterfaceC739710StC;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.AConsumerS104S0100000_17;
import Y.AOSubscribeS366S0200000_17;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.editor.TextComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewWindowSizeManager;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes10.dex */
public final class InfiniNativeTextEditComponent extends LogicComponent<InterfaceC739710StC> implements C0UD2, InterfaceC739710StC, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13438m;
    public final Lazy n;
    public C2312821FYf o;
    public final Lazy p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniNativeTextEditApi";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC739710StC
    public final C694510R5y En0() {
        return (C694510R5y) this.k.getValue();
    }

    @Override // X.InterfaceC739710StC
    public final C692300Qyv Kh0() {
        return (C692300Qyv) this.l.getValue();
    }

    @Override // X.InterfaceC739710StC
    public final C692300Qyv WW() {
        return (C692300Qyv) this.j.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, q[3]);
    }

    @Override // X.InterfaceC739710StC
    public final C694510R5y jn0() {
        return (C694510R5y) this.i.getValue();
    }

    @Override // X.InterfaceC739710StC
    public final C692300Qyv pw() {
        return (C692300Qyv) this.f13438m.getValue();
    }

    public final EditStickerAdaptApi t0() {
        return (EditStickerAdaptApi) this.c.getValue(this, q[1]);
    }

    @Override // X.InterfaceC739710StC
    public final C692300Qyv tR0() {
        return (C692300Qyv) this.n.getValue();
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, q[0]);
    }

    @Override // X.InterfaceC739710StC
    public final Integer Ij() {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return Integer.valueOf(nativeTextData.getFontColor());
        }
        return null;
    }

    @Override // X.InterfaceC739710StC
    public final NativeTextContentData Oy() {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return nativeTextData.getTextContent();
        }
        return null;
    }

    @Override // X.InterfaceC739710StC
    public final Float Qj1() {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return Float.valueOf(nativeTextData.getFontSize());
        }
        return null;
    }

    @Override // X.InterfaceC739710StC
    public final InfiniNativeTextData R10() {
        return x0().r5().getData().getNativeTextData();
    }

    @Override // X.InterfaceC739710StC
    public final TextStickerEditText.FillMode a40() {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return nativeTextData.getFontMode();
        }
        return null;
    }

    @Override // X.InterfaceC739710StC
    public final Integer bR0() {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return Integer.valueOf(nativeTextData.getFontAlignType());
        }
        return null;
    }

    @Override // X.InterfaceC739710StC
    public final String d70() {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return nativeTextData.getFontType();
        }
        return null;
    }

    @Override // X.InterfaceC739710StC
    public final int fW0() {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return nativeTextData.getBackgroundColor();
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public final boolean D0() {
        List<InfiniPackData> packData = getCreationData().getEditorData().getPackData();
        int size = packData.size();
        int iLIZJ = CoverExtKt.LIZJ(getCreationData());
        if (iLIZJ >= 0 && iLIZJ < size && !C760300TlJ.LIZIZ(packData.get(CoverExtKt.LIZJ(getCreationData())))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC739710StC
    public final int VQ() {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS490S0200000_17(this, intRef, 361));
        t0().hf0().waitWhenReady(InterfaceC738680SrX.class, new ALambdaS901S0100000_17(intRef2, 630));
        return intRef.element + intRef2.element;
    }

    @Override // X.InterfaceC739710StC
    public final int fV0() {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS490S0200000_17(this, intRef, 360));
        t0().hf0().waitWhenReady(InterfaceC738150Sqg.class, new ALambdaS901S0100000_17(intRef2, 629));
        return intRef.element + intRef2.element;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS901S0100000_17(this, 631));
        ((InfiniGesturesApi) this.d.getValue(this, q[2])).mk0((C736160SnT) this.p.getValue());
        NativeTextMobHelper.LIZ.clear();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C2312821FYf c2312821FYf = this.o;
        if (c2312821FYf != null) {
            t0().jy().getGestureService().LIZ(c2312821FYf);
        }
        ((InfiniGesturesApi) this.d.getValue(this, q[2])).mk0(null);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextStickerV2 u0() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS490S0200000_17(this, (InfiniNativeTextEditComponent) objectRef, (Ref.ObjectRef<TextStickerV2>) 362));
        t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS490S0200000_17(this, (InfiniNativeTextEditComponent) objectRef, (Ref.ObjectRef<TextStickerV2>) 363));
        return (TextStickerV2) objectRef.element;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniNativeTextEditComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniNativeTextEditComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniNativeTextEditComponent.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniNativeTextEditComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniNativeTextEditComponent.class, "musicApi", "getMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniNativeTextEditComponent.class, "draftApi", "getDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniNativeTextEditComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl7);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.C0UD2
    public final void j0() {
        NativeTextContentData nativeTextContentData;
        Object objCreateFailure;
        Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
        for (InterfaceC741680SwN interfaceC741680SwN : x0().Ae().LJJIJLIJ()) {
            InfiniNativeTextData nativeTextData = interfaceC741680SwN.getData().getNativeTextData();
            if (nativeTextData != null) {
                try {
                    objCreateFailure = (TextExtraStruct[]) gson.fromJson(nativeTextData.getTextContent().getExtraListString(), TextExtraStruct[].class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.nativetext.InfiniNativeTextEditComponent", "launchByOtherRestoreScene", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Object[] objArr = (Object[]) objCreateFailure;
                if (objArr != null) {
                    NativeTextContentData textContent = nativeTextData.getTextContent();
                    interfaceC741680SwN.getData().setNativeTextData(nativeTextData.copy(textContent.copy(textContent.contentOfEachLine, ArraysKt___ArraysKt.toList(objArr), textContent.extraListString, textContent.contentHeight), nativeTextData.uuid, nativeTextData.templateItem, nativeTextData.fontSize, nativeTextData.fontType, nativeTextData.fontColor, nativeTextData.fontBgColor, nativeTextData.backgroundColor, nativeTextData.fontMode, nativeTextData.fontAlignType, nativeTextData.tempCoverPathWithNoTemplate, nativeTextData.publishInteractStruct));
                }
            }
        }
        C692300Qyv c692300Qyv = (C692300Qyv) this.f13438m.getValue();
        InfiniNativeTextData nativeTextData2 = x0().r5().getData().getNativeTextData();
        if (nativeTextData2 == null || (nativeTextContentData = nativeTextData2.getTextContent()) == null) {
            nativeTextContentData = new NativeTextContentData(CollectionsKt__CollectionsJVMKt.listOf(""), CollectionsKt__CollectionsKt.emptyList(), "", 0);
        }
        c692300Qyv.LJFF(nativeTextContentData);
        ((C694510R5y) this.k.getValue()).LJI(Boolean.TRUE);
    }

    @Override // X.InterfaceC739710StC
    public final Object Iz0(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new InfiniNativeTextEditComponent$updatePublishInteractStruct$2(this, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC739710StC
    public final void Lx(NativeTextTemplateModel nativeTextTemplateModel) {
        Scheduler schedulerMainThread;
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData == null) {
            return;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS366S0200000_17(this, nativeTextTemplateModel, 1));
        if (nativeTextTemplateModel == null) {
            schedulerMainThread = Schedulers.io();
        } else {
            schedulerMainThread = AndroidSchedulers.mainThread();
        }
        observableCreate.subscribeOn(schedulerMainThread).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS241S0300000_18(this, nativeTextTemplateModel, nativeTextData, 110), 20));
    }

    public InfiniNativeTextEditComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(307));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(309));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 656));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(308));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 659));
        this.f13438m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 658));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 657));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 660));
    }

    @Override // X.InterfaceC739710StC
    public final void LI(NativeTextContentData content) {
        TextStickerModel textStickerModel;
        TextStickerModel textStickerModel2;
        Intrinsics.checkNotNullParameter(content, "content");
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData == null) {
            return;
        }
        TextStickerV2 textStickerV2U0 = u0();
        if (textStickerV2U0 != null) {
            C0SFP c0sfpLLIILII = textStickerV2U0.LLIILII();
            if (c0sfpLLIILII != null && (textStickerModel2 = c0sfpLLIILII.LIZIZ) != null) {
                textStickerModel2.setTextList(content.getContentOfEachLine());
            }
            C0SFP c0sfpLLIILII2 = textStickerV2U0.LLIILII();
            if (c0sfpLLIILII2 != null && (textStickerModel = c0sfpLLIILII2.LIZIZ) != null) {
                textStickerModel.setTextExtraList(content.getExtraList());
            }
        }
        InfiniNativeTextData infiniNativeTextDataCopy = nativeTextData.copy(content, nativeTextData.uuid, nativeTextData.templateItem, nativeTextData.fontSize, nativeTextData.fontType, nativeTextData.fontColor, nativeTextData.fontBgColor, nativeTextData.backgroundColor, nativeTextData.fontMode, nativeTextData.fontAlignType, nativeTextData.tempCoverPathWithNoTemplate, nativeTextData.publishInteractStruct);
        x0().r5().getData().setNativeTextData(infiniNativeTextDataCopy);
        if (textStickerV2U0 != null) {
            t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS240S0300000_17(textStickerV2U0, this, infiniNativeTextDataCopy, 153));
        }
        ((C692300Qyv) this.f13438m.getValue()).LJFF(content);
    }

    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        int iHashCode;
        NativeTextContentData nativeTextContentData;
        int backgroundColor;
        Intrinsics.checkNotNullParameter(composer, "composer");
        for (PackComposer packComposer : composer.getPacks()) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = x0();
            String uuid = packComposer.getUuid();
            if (uuid == null) {
                uuid = "";
            }
            InterfaceC741680SwN interfaceC741680SwNWp0 = infiniWindowsPreviewApiX0.wp0(uuid);
            TextComposer text = packComposer.getText();
            if (interfaceC741680SwNWp0 != null && text != null) {
                t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS240S0300000_17(interfaceC741680SwNWp0, this, packComposer, 152));
            }
        }
        NativeTextMobHelper.LJI(getCreationData());
        ((C694510R5y) this.k.getValue()).LJI(Boolean.TRUE);
        C692300Qyv c692300Qyv = (C692300Qyv) this.l.getValue();
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            iHashCode = nativeTextData.hashCode();
        } else {
            iHashCode = 0;
        }
        c692300Qyv.LJFF(Integer.valueOf(iHashCode));
        C692300Qyv c692300Qyv2 = (C692300Qyv) this.f13438m.getValue();
        InfiniNativeTextData nativeTextData2 = x0().r5().getData().getNativeTextData();
        if (nativeTextData2 == null || (nativeTextContentData = nativeTextData2.getTextContent()) == null) {
            nativeTextContentData = new NativeTextContentData(CollectionsKt__CollectionsJVMKt.listOf(""), CollectionsKt__CollectionsKt.emptyList(), "", 0);
        }
        c692300Qyv2.LJFF(nativeTextContentData);
        C692300Qyv c692300Qyv3 = (C692300Qyv) this.n.getValue();
        InfiniNativeTextData nativeTextData3 = x0().r5().getData().getNativeTextData();
        if (nativeTextData3 != null) {
            backgroundColor = nativeTextData3.getBackgroundColor();
        } else {
            backgroundColor = ViewCompat.MEASURED_STATE_MASK;
        }
        c692300Qyv3.LJFF(Integer.valueOf(backgroundColor));
    }

    @Override // X.InterfaceC739710StC
    public final void ot(int i) {
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData == null) {
            return;
        }
        InfiniNativeTextData infiniNativeTextDataCopy = nativeTextData.copy(nativeTextData.textContent, nativeTextData.uuid, nativeTextData.templateItem, nativeTextData.fontSize, nativeTextData.fontType, nativeTextData.fontColor, nativeTextData.fontBgColor, i, nativeTextData.fontMode, nativeTextData.fontAlignType, nativeTextData.tempCoverPathWithNoTemplate, nativeTextData.publishInteractStruct);
        x0().r5().getData().setNativeTextData(infiniNativeTextDataCopy);
        Iterator<T> it = x0().r5().getEditor().LJIIJ().LLJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC732090Sgu) it.next()).LJJ(i, null);
        }
        z0(infiniNativeTextDataCopy.getFontColor(), infiniNativeTextDataCopy.getFontBgColor(), infiniNativeTextDataCopy.getBackgroundColor());
        ((C692300Qyv) this.n.getValue()).LJFF(Integer.valueOf(i));
    }

    @Override // X.InterfaceC739710StC
    public final void ie0(InfiniNativeTextData targetBizData) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(targetBizData, "targetBizData");
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            Long lValueOf2 = null;
            Float f = null;
            Integer num = null;
            InfiniNativeTextData infiniNativeTextDataCopy = nativeTextData.copy(nativeTextData.textContent, nativeTextData.uuid, nativeTextData.templateItem, nativeTextData.fontSize, nativeTextData.fontType, nativeTextData.fontColor, nativeTextData.fontBgColor, nativeTextData.backgroundColor, nativeTextData.fontMode, nativeTextData.fontAlignType, nativeTextData.tempCoverPathWithNoTemplate, nativeTextData.publishInteractStruct);
            if (infiniNativeTextDataCopy != null) {
                InfiniNativeTextData infiniNativeTextDataCopy2 = targetBizData.copy(targetBizData.textContent, targetBizData.uuid, targetBizData.templateItem, targetBizData.fontSize, targetBizData.fontType, targetBizData.fontColor, targetBizData.fontBgColor, targetBizData.backgroundColor, targetBizData.fontMode, targetBizData.fontAlignType, targetBizData.tempCoverPathWithNoTemplate, targetBizData.publishInteractStruct);
                x0().r5().getData().setNativeTextData(infiniNativeTextDataCopy2);
                NativeTextTemplateModel templateItem = infiniNativeTextDataCopy2.getTemplateItem();
                if (templateItem != null) {
                    lValueOf = Long.valueOf(templateItem.getTemplateId());
                } else {
                    lValueOf = null;
                }
                NativeTextTemplateModel templateItem2 = infiniNativeTextDataCopy.getTemplateItem();
                if (templateItem2 != null) {
                    lValueOf2 = Long.valueOf(templateItem2.getTemplateId());
                }
                if ((!Intrinsics.areEqual(lValueOf, lValueOf2)) && templateItem != null) {
                    Lx(templateItem);
                }
                NativeTextContentData textContent = infiniNativeTextDataCopy2.getTextContent();
                if ((!Intrinsics.areEqual(textContent, infiniNativeTextDataCopy.getTextContent())) && textContent != null) {
                    LI(textContent);
                }
                Float fValueOf = Float.valueOf(infiniNativeTextDataCopy2.getFontSize());
                if (fValueOf.floatValue() != infiniNativeTextDataCopy.getFontSize()) {
                    f = fValueOf;
                }
                String fontType = infiniNativeTextDataCopy2.getFontType();
                if (!(!Intrinsics.areEqual(fontType, infiniNativeTextDataCopy.getFontType()))) {
                    fontType = null;
                }
                TextStickerEditText.FillMode fontMode = infiniNativeTextDataCopy2.getFontMode();
                if (fontMode == infiniNativeTextDataCopy.getFontMode()) {
                    fontMode = null;
                }
                Integer numValueOf = Integer.valueOf(infiniNativeTextDataCopy2.getFontColor());
                if (numValueOf.intValue() == infiniNativeTextDataCopy.getFontColor()) {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(infiniNativeTextDataCopy2.getFontAlignType());
                if (numValueOf2.intValue() != infiniNativeTextDataCopy.getFontAlignType()) {
                    num = numValueOf2;
                }
                E70(f, fontType, fontMode, numValueOf, num);
                if (f != null) {
                    f.floatValue();
                }
                if (numValueOf != null) {
                    numValueOf.intValue();
                }
                if (num != null) {
                    num.intValue();
                }
                Integer numValueOf3 = Integer.valueOf(infiniNativeTextDataCopy2.getBackgroundColor());
                if (numValueOf3.intValue() != infiniNativeTextDataCopy.getBackgroundColor()) {
                    ot(numValueOf3.intValue());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(TextStickerV2 textStickerV2, int i) {
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736570So8 c736570So8;
        C736460Snx c736460Snx;
        float fWidth = textStickerV2.f14098Y.LJJIII().LIZLLL(null).width();
        C736560So7 fullScreenHelper = x0().FW0().getFullScreenHelper();
        if (fullScreenHelper != null && (infiniPreviewWindowSizeManager = fullScreenHelper.LIZJ) != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZLLL) != null && (c736460Snx = (C736460Snx) c736570So8.getValue()) != null) {
            float f = c736460Snx.LIZJ;
            float fLIZJ = (C0SOF.LIZJ() * 41.0f) / f;
            float f2 = fWidth / f;
            float f3 = 0.5f;
            if (i != 1) {
                if (i == 3) {
                    f3 = (1 - fLIZJ) - (f2 * 0.5f);
                }
            } else {
                f3 = fLIZJ + (f2 * 0.5f);
            }
            textStickerV2.f14098Y.LIZLLL(f3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(TextStickerV2 textStickerV2, int i) {
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736570So8 c736570So8;
        C736460Snx c736460Snx;
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager2;
        C736570So8 c736570So82;
        C736460Snx c736460Snx2;
        C736560So7 fullScreenHelper = x0().FW0().getFullScreenHelper();
        if (fullScreenHelper != null && (infiniPreviewWindowSizeManager = fullScreenHelper.LIZJ) != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZLLL) != null && (c736460Snx = (C736460Snx) c736570So8.getValue()) != null) {
            int i2 = c736460Snx.LIZLLL;
            C736560So7 fullScreenHelper2 = x0().FW0().getFullScreenHelper();
            if (fullScreenHelper2 != null && (infiniPreviewWindowSizeManager2 = fullScreenHelper2.LIZJ) != null && (c736570So82 = infiniPreviewWindowSizeManager2.LIZLLL) != null && (c736460Snx2 = (C736460Snx) c736570So82.getValue()) != null) {
                int i3 = c736460Snx2.LIZJ;
                float fLIZJ = i2 - ((C0SOF.LIZJ() * 148.0f) * 2);
                if (fLIZJ >= 0.0f && i > fLIZJ) {
                    float fHeight = textStickerV2.f14098Y.LJJIII().LIZLLL(null).height();
                    while (fHeight > fLIZJ && (!textStickerV2.LLIILII().LIZIZ.getTextList().isEmpty())) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) textStickerV2.LLIILII().LIZIZ.getTextList());
                        CollectionsKt__MutableCollectionsKt.removeLast(mutableList);
                        textStickerV2.LLIILII().LIZIZ.setTextList(CollectionsKt___CollectionsKt.toList(mutableList));
                        fHeight = textStickerV2.f14098Y.LJJIII().LIZLLL(C734250SkO.LIZ(textStickerV2.LLIILII().LIZIZ)).height();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) CollectionsKt___CollectionsKt.last((List) textStickerV2.LLIILII().LIZIZ.getTextList()));
                    sb.append("...");
                    String strRelease = StringBuilderCache.release(sb);
                    List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) textStickerV2.LLIILII().LIZIZ.getTextList());
                    CollectionsKt__MutableCollectionsKt.removeLast(mutableList2);
                    mutableList2.add(strRelease);
                    textStickerV2.LLIILII().LIZIZ.setTextList(CollectionsKt___CollectionsKt.toList(mutableList2));
                    C734270SkQ c734270SkQLIZ = C734250SkO.LIZ(textStickerV2.LLIILII().LIZIZ);
                    float fLIZJ2 = i3 - (C0SOF.LIZJ() * 41.0f);
                    float fLIZJ3 = C0SOF.LIZJ() * 41.0f;
                    RectF rectFLIZLLL = textStickerV2.f14098Y.LJJIII().LIZLLL(c734270SkQLIZ);
                    while (true) {
                        if ((rectFLIZLLL.right <= fLIZJ2 && rectFLIZLLL.left >= fLIZJ3) || strRelease.length() < 4) {
                            break;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        String strSubstring = strRelease.substring(0, strRelease.length() - 4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb2.append(strSubstring);
                        sb2.append("...");
                        strRelease = StringBuilderCache.release(sb2);
                        CollectionsKt__MutableCollectionsKt.removeLast(mutableList2);
                        mutableList2.add(strRelease);
                        textStickerV2.LLIILII().LIZIZ.setTextList(CollectionsKt___CollectionsKt.toList(mutableList2));
                        rectFLIZLLL = textStickerV2.f14098Y.LJJIII().LIZLLL(C734250SkO.LIZ(textStickerV2.LLIILII().LIZIZ));
                    }
                    t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS901S0100000_17(textStickerV2, 632));
                }
            }
        }
    }

    public final void z0(int i, int i2, int i3) {
        ((C738060SqX) this.h.getValue()).LIZ.storeInt("native_text_font_color", i);
        ((C738060SqX) this.h.getValue()).LIZ.storeInt("native_text_font_bg_color", i2);
        ((C738060SqX) this.h.getValue()).LIZ.storeInt("native_text_edit_bg_color", i3);
    }

    public final TextStickerV2 s0(String str, InterfaceC734140SkD interfaceC734140SkD, InfiniNativeTextData infiniNativeTextData) {
        Integer num;
        int flag;
        int iLIZ;
        TextStickerV2 textStickerV2U0 = u0();
        if (textStickerV2U0 != null) {
            interfaceC734140SkD.d8(textStickerV2U0);
        }
        C0T36.LJIIIIZZ().LJIJ(0, infiniNativeTextData.getFontType());
        if (ABManager.getInstance().getBooleanValue(true, "native_text_text_sticker_use_custom_sticker_type", 31744, true)) {
            num = 31;
        } else {
            num = null;
        }
        if (infiniNativeTextData.getFontMode() == TextStickerEditText.FillMode.MODE_TEXT_COLOR) {
            flag = 6;
        } else {
            flag = infiniNativeTextData.getFontMode().getFlag();
        }
        switch (C738990Ss2.LIZ[infiniNativeTextData.getFontMode().ordinal()]) {
            case 1:
                if (ABManager.getInstance().getBooleanValue(true, "fix_text_sticker_with_stoke_color_bug", 31744, true)) {
                    iLIZ = infiniNativeTextData.getFontColor();
                    break;
                } else {
                    iLIZ = C734370Ska.LIZ(infiniNativeTextData.getFontColor());
                    break;
                }
            case 2:
            case 3:
                iLIZ = infiniNativeTextData.getFontColor();
                break;
            case 4:
            case 5:
            case 6:
                iLIZ = C734370Ska.LIZ(infiniNativeTextData.getFontColor());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String fontType = infiniNativeTextData.getFontType();
        TextStickerModel textStickerModel = new TextStickerModel(num, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, -2, 0, 0, flag, iLIZ, false, infiniNativeTextData.getFontAlignType(), infiniNativeTextData.getTextContent().getContentOfEachLine(), infiniNativeTextData.getFontSize(), fontType, C675000QSx.LIZ(infiniNativeTextData.getFontSize(), C2274291DtI.LJFF(this)), false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, true, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
        textStickerModel.setTextExtraList(infiniNativeTextData.getTextContent().getExtraList());
        C734130SkC.LIZIZ(textStickerModel);
        TextStickerV2 textStickerV2LG = interfaceC734140SkD.lG(textStickerModel, str, AFLambdaS373S0000000_17.get$arr$(236));
        ThreadExtensionKt.postOnUiThread(new ALambdaS291S0300000_17(this, textStickerV2LG, infiniNativeTextData, 18));
        return textStickerV2LG;
    }

    @Override // X.InterfaceC739710StC
    public final void E70(Float f, String str, TextStickerEditText.FillMode fillMode, Integer num, Integer num2) {
        C0SFP c0sfpLLIILII;
        TextStickerModel textStickerModel;
        C0SFP c0sfpLLIILII2;
        TextStickerModel textStickerModel2;
        C0SFP c0sfpLLIILII3;
        TextStickerModel textStickerModel3;
        C0SFP c0sfpLLIILII4;
        TextStickerModel textStickerModel4;
        C0SFP c0sfpLLIILII5;
        TextStickerModel textStickerModel5;
        C0SFP c0sfpLLIILII6;
        TextStickerModel textStickerModel6;
        C0SFP c0sfpLLIILII7;
        TextStickerModel textStickerModel7;
        C0SFP c0sfpLLIILII8;
        TextStickerModel textStickerModel8;
        C0SFP c0sfpLLIILII9;
        TextStickerModel textStickerModel9;
        TextStickerModel textStickerModel10;
        TextStickerModel textStickerModel11;
        String str2 = str;
        TextStickerEditText.FillMode fillMode2 = fillMode;
        InfiniNativeTextData nativeTextData = x0().r5().getData().getNativeTextData();
        if (nativeTextData == null) {
            return;
        }
        TextStickerV2 textStickerV2U0 = u0();
        Float fQj1 = Qj1();
        Intrinsics.checkNotNull(fQj1);
        float fFloatValue = fQj1.floatValue();
        String strD70 = d70();
        Intrinsics.checkNotNull(strD70);
        TextStickerEditText.FillMode fillModeA40 = a40();
        Intrinsics.checkNotNull(fillModeA40);
        Integer numIj = Ij();
        Intrinsics.checkNotNull(numIj);
        int iIntValue = numIj.intValue();
        Integer numBR0 = bR0();
        Intrinsics.checkNotNull(numBR0);
        int iIntValue2 = numBR0.intValue();
        InfiniNativeTextData nativeTextData2 = x0().r5().getData().getNativeTextData();
        if (nativeTextData2 != null) {
            nativeTextData2.getFontBgColor();
        }
        if (f != null) {
            fFloatValue = f.floatValue();
            if (textStickerV2U0 != null) {
                C0SFP c0sfpLLIILII10 = textStickerV2U0.LLIILII();
                if (c0sfpLLIILII10 != null && (textStickerModel11 = c0sfpLLIILII10.LIZIZ) != null) {
                    textStickerModel11.setFontSize(fFloatValue);
                }
                C0SFP c0sfpLLIILII11 = textStickerV2U0.LLIILII();
                if (c0sfpLLIILII11 != null && (textStickerModel10 = c0sfpLLIILII11.LIZIZ) != null) {
                    textStickerModel10.setStrokeWidth(C675000QSx.LIZ(fFloatValue, C2274291DtI.LJFF(this)));
                }
            }
        }
        int iLIZ = 0;
        if (str2 != null) {
            C0T36.LJIIIIZZ().LJIJ(0, str2);
            if (textStickerV2U0 != null && (c0sfpLLIILII9 = textStickerV2U0.LLIILII()) != null && (textStickerModel9 = c0sfpLLIILII9.LIZIZ) != null) {
                textStickerModel9.setFontType(str2);
                C734130SkC.LIZIZ(textStickerModel9);
            }
        } else {
            str2 = strD70;
        }
        if (num != null) {
            iIntValue = num.intValue();
            if (textStickerV2U0 != null && (c0sfpLLIILII8 = textStickerV2U0.LLIILII()) != null && (textStickerModel8 = c0sfpLLIILII8.LIZIZ) != null) {
                textStickerModel8.setTextColor(iIntValue);
            }
        }
        if (fillMode2 != null) {
            if (fillMode2 == TextStickerEditText.FillMode.MODE_TEXT_COLOR) {
                if (textStickerV2U0 != null && (c0sfpLLIILII7 = textStickerV2U0.LLIILII()) != null && (textStickerModel7 = c0sfpLLIILII7.LIZIZ) != null) {
                    textStickerModel7.setTextMode(6);
                }
            } else if (textStickerV2U0 != null && (c0sfpLLIILII6 = textStickerV2U0.LLIILII()) != null && (textStickerModel6 = c0sfpLLIILII6.LIZIZ) != null) {
                textStickerModel6.setTextMode(fillMode2.getFlag());
            }
        } else {
            fillMode2 = fillModeA40;
        }
        switch (C738990Ss2.LIZ[fillMode2.ordinal()]) {
            case 1:
                if (ABManager.getInstance().getBooleanValue(true, "fix_text_sticker_with_stoke_color_bug", 31744, true)) {
                    if (textStickerV2U0 != null && (c0sfpLLIILII2 = textStickerV2U0.LLIILII()) != null && (textStickerModel2 = c0sfpLLIILII2.LIZIZ) != null) {
                        textStickerModel2.setTextColor(iIntValue);
                        break;
                    }
                } else {
                    iLIZ = C734370Ska.LIZ(iIntValue);
                    if (textStickerV2U0 != null && (c0sfpLLIILII = textStickerV2U0.LLIILII()) != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null) {
                        textStickerModel.setTextColor(iLIZ);
                        break;
                    }
                }
                break;
            case 2:
            case 3:
                if (textStickerV2U0 != null && (c0sfpLLIILII3 = textStickerV2U0.LLIILII()) != null && (textStickerModel3 = c0sfpLLIILII3.LIZIZ) != null) {
                    textStickerModel3.setTextColor(iIntValue);
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
                iLIZ = C734370Ska.LIZ(iIntValue);
                if (textStickerV2U0 != null && (c0sfpLLIILII5 = textStickerV2U0.LLIILII()) != null && (textStickerModel5 = c0sfpLLIILII5.LIZIZ) != null) {
                    textStickerModel5.setTextColor(iLIZ);
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
            if (textStickerV2U0 != null && (c0sfpLLIILII4 = textStickerV2U0.LLIILII()) != null && (textStickerModel4 = c0sfpLLIILII4.LIZIZ) != null) {
                textStickerModel4.setAlignMode(iIntValue2);
            }
        }
        InfiniNativeTextData infiniNativeTextDataCopy = nativeTextData.copy(nativeTextData.textContent, nativeTextData.uuid, nativeTextData.templateItem, fFloatValue, str2, iIntValue, iLIZ, nativeTextData.backgroundColor, fillMode2, iIntValue2, nativeTextData.tempCoverPathWithNoTemplate, nativeTextData.publishInteractStruct);
        z0(iIntValue, iLIZ, infiniNativeTextDataCopy.getBackgroundColor());
        x0().r5().getData().setNativeTextData(infiniNativeTextDataCopy);
        if (textStickerV2U0 != null) {
            t0().hf0().waitWhenReady(InterfaceC734140SkD.class, new ALambdaS240S0300000_17(this, textStickerV2U0, infiniNativeTextDataCopy, 154));
        }
        ((C692300Qyv) this.l.getValue()).LJFF(Integer.valueOf(infiniNativeTextDataCopy.hashCode()));
    }
}
