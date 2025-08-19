package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371810lh2;
import X.AbstractC1371920lhD;
import X.AbstractC2274651Dts;
import X.AbstractC732600Shj;
import X.C0G5O;
import X.C0SG0;
import X.C0SH7;
import X.C0SMM;
import X.C0SPH;
import X.C1371900lhB;
import X.C1371910lhC;
import X.C1371930lhE;
import X.C1371940lhF;
import X.C1372010lhM;
import X.C1372030lhO;
import X.C1372400lhz;
import X.C208300kQ;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C2317371Fga;
import X.C383330Etk;
import X.C429210GlY;
import X.C445900HTt;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C705340Rer;
import X.C717730Ryq;
import X.C767190TwQ;
import X.InterfaceC1371980lhJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC719580S4j;
import X.InterfaceC722570SFw;
import X.InterfaceC726790SWc;
import X.InterfaceC732920SiF;
import X.InterfaceC733950Sju;
import X.InterfaceC741680SwN;
import Y.AObjectS289S0100000_29;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class NewInfiniSubtitleViewComponent extends UIStateComponent<InterfaceC719580S4j, C1372030lhO, C1372010lhM> implements InterfaceC719580S4j, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13517O;
    public static final String P;
    public final C680160QfL A;
    public final Lazy B;
    public C2312821FYf C;
    public final Lazy D;
    public Effect E;
    public SubtitlesTemplateInfo F;
    public SubtitlesTemplateInfo G;
    public SubtitlesTemplateInfo H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public String f13518J;
    public String K;
    public final String L;
    public final Lazy M;
    public final Lazy N;
    public final int a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final MutableLiveData<Boolean> d;
    public final C694510R5y<Unit> e;
    public final C692300Qyv<Boolean> f;
    public boolean g;
    public String h;
    public boolean i;
    public final C680150QfK j;
    public final C680160QfL k;
    public InfiniWindowsPreviewApi.LoopMode l;

    /* renamed from: m, reason: collision with root package name */
    public long f13519m;
    public Job n;
    public boolean o;
    public boolean p;
    public final C680160QfL q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13520t;
    public final C680150QfK u;
    public final C680150QfK v;
    public final C680150QfK w;
    public final C680150QfK x;
    public final C680160QfL y;
    public final C680160QfL z;

    @Override // X.InterfaceC719580S4j
    public final C705340Rer<Unit> L1() {
        return this.e;
    }

    @Override // X.InterfaceC719580S4j
    public final C692300Qyv Og() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC719580S4j
    public final LiveData<Boolean> y0() {
        return this.d;
    }

    public static abstract class RequestAndApplyTemplateError extends Error {

        public static final class ApplyTemplateError extends RequestAndApplyTemplateError {
            public static final ApplyTemplateError INSTANCE = new ApplyTemplateError();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof ApplyTemplateError);
            }

            public int hashCode() {
                return -738089905;
            }

            @Override // java.lang.Throwable
            public String toString() {
                return "ApplyTemplateError";
            }

            public ApplyTemplateError() {
                super("ApplyTemplateError");
            }
        }

        public static final class RequestSubtitleError extends RequestAndApplyTemplateError {
            public static final RequestSubtitleError INSTANCE = new RequestSubtitleError();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RequestSubtitleError);
            }

            public int hashCode() {
                return 1772553776;
            }

            @Override // java.lang.Throwable
            public String toString() {
                return "RequestSubtitleError";
            }

            public RequestSubtitleError() {
                super("RequestSubtitleError");
            }
        }

        public RequestAndApplyTemplateError(String str) {
            super(str);
        }
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1372010lhM> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 1140);
    }

    public final EditStickerAdaptApi B0() {
        return (EditStickerAdaptApi) this.s.getValue(this, f13517O[4]);
    }

    public final InfiniGesturesApi E0() {
        return (InfiniGesturesApi) this.x.getValue(this, f13517O[9]);
    }

    public final C0SG0 F0() {
        return (C0SG0) this.v.getValue(this, f13517O[7]);
    }

    public final InfiniSubtitlesStickerComponent I0() {
        return (InfiniSubtitlesStickerComponent) this.f13520t.getValue(this, f13517O[5]);
    }

    public final InfiniWindowsPreviewApi O0() {
        return (InfiniWindowsPreviewApi) this.j.getValue(this, f13517O[0]);
    }

    public final NewInfiniSubtitleScene P0() {
        return (NewInfiniSubtitleScene) this.M.getValue();
    }

    public final InterfaceC1371980lhJ Q0() {
        return (InterfaceC1371980lhJ) this.w.getValue(this, f13517O[8]);
    }

    public final Pair<Integer, Integer> T0() {
        return (Pair) this.I.getValue();
    }

    public final boolean V0() {
        if (I0().z0() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC719580S4j
    public final void Vb() {
        InfiniEditPageMobKt.LJI(getCreationData(), "main_reclick", false, null, true, 12);
    }

    public final void Z0() {
        O0().rW(C1371900lhB.LIZIZ);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.u.getValue(this, f13517O[6]);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1372030lhO> getDefaultStates() {
        return AFLambdaS327S0000000_29.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W);
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        String simpleName = NewInfiniSubtitleViewComponent.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final C0SPH z0() {
        return (C0SPH) this.q.getValue(this, f13517O[2]);
    }

    public final Effect A0() {
        SubtitlesTemplateInfo templateInfo;
        InfiniSubtitlesTemplateData subtitlesTemplate = O0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate != null && (templateInfo = subtitlesTemplate.getTemplateInfo()) != null) {
            return templateInfo.getEffect();
        }
        return null;
    }

    public final boolean Qe() {
        if (!this.g && Intrinsics.areEqual(Q0().getLanguage(), Q0().eN())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        SubtitlesTemplateInfo templateInfo;
        super.onResume();
        InfiniSubtitlesTemplateData subtitlesTemplate = O0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate != null) {
            templateInfo = subtitlesTemplate.getTemplateInfo();
        } else {
            templateInfo = null;
        }
        this.H = templateInfo;
    }

    public final float D0() {
        int iLLJLLL;
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            iLLJLLL = P0().LLJLLL() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            TextStickerEditText.FillMode[] fillModeArr = NewInfiniSubtitleScene.y2;
            iLLJLLL = NewInfiniSubtitleScene.G2;
        }
        return iLLJLLL;
    }

    public final void LLIL() {
        if (!O0().isPlaying()) {
            INLEPlayer iNLEPlayerLJIIIIZZ = C717730Ryq.LIZ(O0(), O0().r5().getData().getUuid()).LJIJJ.invoke().LJIIIIZZ();
            if (iNLEPlayerLJIIIIZZ != null) {
                iNLEPlayerLJIIIIZZ.LLIL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean U0() {
        MutableLiveData mutableLiveDataNZ0;
        Float f;
        C0SH7 c0sh7 = (C0SH7) this.z.getValue(this, f13517O[12]);
        if (c0sh7 != null && (mutableLiveDataNZ0 = c0sh7.nZ0()) != null && (f = (Float) mutableLiveDataNZ0.getValue()) != null && f.floatValue() > 0.0f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean W0() {
        MutableLiveData mutableLiveDataZu0;
        Float f;
        C0SH7 c0sh7 = (C0SH7) this.z.getValue(this, f13517O[12]);
        if (c0sh7 != null && (mutableLiveDataZu0 = c0sh7.Zu0()) != null && (f = (Float) mutableLiveDataZu0.getValue()) != null && f.floatValue() <= 0.0f) {
            return false;
        }
        return true;
    }

    public final void x0() {
        if (O0().r5().getData().getSubtitlesTemplate() == null) {
            O0().r5().getData().setSubtitlesTemplate(new InfiniSubtitlesTemplateData(null, null, null, null, new ConcurrentHashMap(), new ConcurrentHashMap(), new ConcurrentHashMap(), null, new ConcurrentHashMap()));
        }
    }

    public final String N0() {
        String strH40;
        if (this.p && StringExtKt.isNotNullOrEmpty(O0().r5().getEditor().LJIIJJI().LLIIZ(AudioParams.Type.EDITOR_MUSIC))) {
            strH40 = "我剪辑的音频";
        } else {
            InterfaceC722570SFw interfaceC722570SFw = (InterfaceC722570SFw) this.A.getValue(this, f13517O[13]);
            if (interfaceC722570SFw != null) {
                strH40 = interfaceC722570SFw.H40();
            } else {
                strH40 = null;
            }
        }
        if (strH40 == null) {
            strH40 = "";
        }
        if (Intrinsics.areEqual(strH40, "选择音乐")) {
            return "";
        }
        return strH40;
    }

    public final void d1() {
        UtteranceWithWords next;
        ArrayList<UtteranceWithWords> arrayListB61 = Q0().B61();
        if (arrayListB61 != null) {
            Iterator<UtteranceWithWords> it = arrayListB61.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringExtKt.isNotNullOrEmpty(next.getText())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            UtteranceWithWords utteranceWithWords = next;
            if (utteranceWithWords != null) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiO0 = O0();
                long startTime = utteranceWithWords.getStartTime() * 1000;
                C1372400lhz c1372400lhz = C1372400lhz.LIZIZ;
                infiniWindowsPreviewApiO0.tt0(startTime, c1372400lhz.toString(), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                O0().rW(c1372400lhz);
                setState(AFLambdaS387S0000000_29.get$arr$(395));
            }
        }
    }

    public final boolean g1() {
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL;
        INLEPlayer iNLEPlayerLIZLLL;
        INLEPlayer iNLEPlayerLIZLLL2;
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            InfiniMultiNLEHelper infiniMultiNLEHelperLJIL2 = O0().r5().LJIL();
            if (infiniMultiNLEHelperLJIL2 != null && (iNLEPlayerLIZLLL2 = infiniMultiNLEHelperLJIL2.LIZLLL()) != null && iNLEPlayerLIZLLL2.getDuration() / 1000.0f < C208300kQ.LIZ()) {
                return true;
            }
            return false;
        }
        if ((ABManager.getInstance().getBooleanValue(true, "show_subtitle_template_list_for_small_language_new", 31744, true) || Intrinsics.areEqual(Q0().eN(), "mandarin")) && (infiniMultiNLEHelperLJIL = O0().r5().LJIL()) != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null && iNLEPlayerLIZLLL.getDuration() / 1000.0f < C208300kQ.LIZ()) {
            return true;
        }
        return false;
    }

    public final void i1() {
        SubtitlesTemplateInfo templateInfo;
        SlotsType slotsType;
        InfiniSubtitlesTemplateData subtitlesTemplate = O0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate != null) {
            templateInfo = subtitlesTemplate.getTemplateInfo();
        } else {
            templateInfo = null;
        }
        this.G = templateInfo;
        Q0().bJ(false);
        Q0().lF(null);
        setState(new ALambdaS913S0100000_29(this, 1081));
        this.E = null;
        if (getState().LJJ && getState().LJIL) {
            if (SelectAudioTrackSubtitles.LIZLLL()) {
                if (SelectAudioTrackSubtitles.LJ() && g1()) {
                    Q0().Sk0();
                }
                setState(new ALambdaS913S0100000_29(this, 1082));
                return;
            }
            if (!SelectAudioTrackSubtitles.LIZJ()) {
                return;
            }
            String string = C0G5O.LIZ.getString(C0G5O.LIZ(), "ORIGINAL");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setState(new ALambdaS913S0100000_29(SlotsType.valueOf(string), 1083));
            b1(null, new ALambdaS860S0100000_29(this, 1143));
            return;
        }
        if (!getState().LJJ && !getState().LJIL) {
            setState(AFLambdaS387S0000000_29.get$arr$(400));
            return;
        }
        if (getState().LJIL) {
            slotsType = SlotsType.ORIGINAL;
        } else {
            slotsType = SlotsType.MUSIC;
        }
        setState(new ALambdaS913S0100000_29(slotsType, 1084));
        b1(null, new ALambdaS860S0100000_29(this, 1144));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniPackData data;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        AbstractC1371920lhD abstractC1371920lhD;
        super.onCreate();
        String str = P;
        if (!FileUtils.LIZ(str)) {
            try {
                C445900HTt c445900HTt = C445900HTt.LIZ;
                Context contextLJFF = C2274291DtI.LJFF(this);
                c445900HTt.getClass();
                C445900HTt.LIZJ(contextLJFF, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleViewComponent", "inres2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        O0().R9().observe(this, new C383330Etk(new ALambdaS913S0100000_29(this, 1066)));
        O0().L40().observe(this, new AObjectS289S0100000_29(this, 82));
        O0().Yh().observe(this, new C383330Etk(new ALambdaS913S0100000_29(this, 1068)));
        if (!this.o) {
            x0();
            C429210GlY value = O0().Ec().getValue();
            if (value != null && (interfaceC741680SwN = value.LIZ) != null && (data = interfaceC741680SwN.getData()) != null && (subtitlesTemplate = data.getSubtitlesTemplate()) != null) {
                Q0().uY0(subtitlesTemplate);
                if (Intrinsics.areEqual(Q0().eN(), "mandarin")) {
                    abstractC1371920lhD = C1371930lhE.LIZIZ;
                } else if (Intrinsics.areEqual(Q0().getLanguage(), "mandarin")) {
                    abstractC1371920lhD = C1371940lhF.LIZIZ;
                } else {
                    abstractC1371920lhD = C1371910lhC.LIZIZ;
                }
                setState(new ALambdaS502S0200000_29(this, abstractC1371920lhD, 178));
            }
            this.o = true;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "undoApi", "getUndoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "advanceApi", "getAdvanceApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "infiniSubtitlesStickerComponent", "getInfiniSubtitlesStickerComponent()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitlesStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "infiniSubtitleMusicChangeChecker", "getInfiniSubtitleMusicChangeChecker()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/utils/InfiniSubtitleMusicChangeChecker;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "subtitleRecognitionApi", "getSubtitleRecognitionApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/ui/v2/SubtitleRecognitionApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "infiniDataBindingApi", "getInfiniDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(NewInfiniSubtitleViewComponent.class, "infiniMusicEntranceApi", "getInfiniMusicEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/InfiniMusicEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        f13517O = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath());
        sb.append(File.separator);
        sb.append("effect/empty_subtitle_text_template");
        P = StringBuilderCache.release(sb);
    }

    public final void cancel() {
        if (!SelectAudioTrackSubtitles.LIZIZ()) {
            hide();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(null), 3, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        if (this.f13518J != null) {
            NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(O0().r5().getEditor().LIZ.LJIIIZ().getStage());
            if (O0().r5().getEditor().LIZ.LIZ()) {
                String uuid = O0().r5().getEditor().LIZ.LJII().LJ().getUUID();
                O0().r5().getEditor().LIZ.LJIIJ(this.f13518J);
                O0().r5().getEditor().LIZ.LJIJI(this.f13518J, uuid);
            } else {
                O0().r5().getEditor().LIZ.LJIIJ(this.f13518J);
                O0().r5().getEditor().LIZ.LJII().LIZ(O0().r5().getEditor().LIZ.LJII().LIZLLL());
            }
            NLEModel nLEModelLJJJJ2 = NLEModel.LJJJJ(O0().r5().getEditor().LIZ.LJIIIZ().getStage());
            UndoRedoApi undoRedoApi = (UndoRedoApi) this.k.getValue(this, f13517O[1]);
            if (undoRedoApi != null) {
                Intrinsics.checkNotNull(nLEModelLJJJJ);
                Intrinsics.checkNotNull(nLEModelLJJJJ2);
                undoRedoApi.Ew(nLEModelLJJJJ, nLEModelLJJJJ2);
            }
        }
        hide();
    }

    public final void hide() {
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniPackData data;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        InterfaceC726790SWc interfaceC726790SWc;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        F0().LIZJ(O0().Ae().getData().getAudioData(), O0().r5().getData());
        EditStickerAdaptApi editStickerAdaptApiB0 = B0();
        if (editStickerAdaptApiB0 != null && (liveDataCe = editStickerAdaptApiB0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJIII(true);
        }
        C2312821FYf c2312821FYf = this.C;
        if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.B.getValue()) != null) {
            interfaceC726790SWc.LIZ(c2312821FYf);
        }
        InfiniGesturesApi infiniGesturesApiE0 = E0();
        InfiniGesturesApi.GesturesMode gesturesMode = InfiniGesturesApi.GesturesMode.NORMAL;
        infiniGesturesApiE0.Kv(gesturesMode);
        ViewGroup viewGroup = null;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C2434031(null), 3, null);
        if (this.p) {
            C0SPH c0sphZ0 = z0();
            if (c0sphZ0 != null) {
                c0sphZ0.Rn();
            }
            this.p = false;
            O0().r5().getEditor().LJIIZILJ().endTransaction();
        } else {
            setState(AFLambdaS387S0000000_29.get$arr$(394));
            O0().rL(null, new C767190TwQ(true, 0.0f, 0.0f, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
            Z0();
            E0().Kv(gesturesMode);
            ViewGroup viewGroup2 = P0().n;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(8);
        }
        if (!this.b.isAdded(P0())) {
            return;
        }
        this.b.hide(P0());
        ((InterfaceC429780GmT) this.r.getValue(this, f13517O[3])).zo0().LIZJ((NewInfiniSubtitleViewComponent$backKeyListener$2$1) this.N.getValue());
        x0();
        C429210GlY value2 = O0().Ec().getValue();
        if (value2 != null && (interfaceC741680SwN = value2.LIZ) != null && (data = interfaceC741680SwN.getData()) != null && (subtitlesTemplate = data.getSubtitlesTemplate()) != null) {
            Q0().dc0(subtitlesTemplate);
        }
        this.d.setValue(Boolean.TRUE);
        this.f.LJFF(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1() {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent.c1():void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$cancel$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$cancel$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewInfiniSubtitleViewComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NewInfiniSubtitleViewComponent.this.Q0().qN(true, false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void X0(String str) {
        VideoEditPageMobHelper.LLII(getCreationData(), (int) (O0().Op0() / 1000), str);
    }

    public final void a1(SlotsType slotsType) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new NewInfiniSubtitleViewComponent$recognizeEmptyForPostSelect$1(slotsType, this, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$hide$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {580}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$hide$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2434031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2434031(Continuation<? super C2434031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewInfiniSubtitleViewComponent.this.new C2434031(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Job job = NewInfiniSubtitleViewComponent.this.n;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                InterfaceC1371980lhJ interfaceC1371980lhJQ0 = NewInfiniSubtitleViewComponent.this.Q0();
                this.label = 1;
                if (interfaceC1371980lhJQ0.stop() == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC719580S4j
    public final void LJJLIIIIJ(boolean z) throws Resources.NotFoundException {
        h1("default", null);
        O0().rL(null, new C767190TwQ(false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), D0(), 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, this.p, null, 229368), true, null);
        E0().Kv(InfiniGesturesApi.GesturesMode.DEALER_VIEW_ONLY);
    }

    public final void t0(String str) {
        if (SelectAudioTrackSubtitles.LJ() && g1()) {
            Q0().Sk0();
            PackEditor.LIZ(C717730Ryq.LIZ(O0(), O0().r5().getData().getUuid()));
            SubtitlesTemplateInfo subtitlesTemplateInfo = this.H;
            if (subtitlesTemplateInfo != null) {
                ArrayList<UtteranceWithWords> arrayListB61 = Q0().B61();
                Iterator<UtteranceWithWords> it = arrayListB61.iterator();
                while (it.hasNext()) {
                    it.next().setY(-0.7f);
                }
                I0().F0();
                I0().t0(subtitlesTemplateInfo, arrayListB61, T0());
                x0();
                InfiniSubtitlesTemplateData subtitlesTemplate = O0().r5().getData().getSubtitlesTemplate();
                if (subtitlesTemplate != null) {
                    subtitlesTemplate.setTemplateInfo(subtitlesTemplateInfo);
                }
                LLIL();
            }
            C717730Ryq.LIZ(O0(), O0().r5().getData().getUuid()).LIZIZ();
        }
        setState(new ALambdaS154S1100000_29(this, str, 20));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$cancel$3", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$cancel$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewInfiniSubtitleViewComponent.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InfiniSubtitlesTemplateData infiniSubtitlesTemplateDataCopy;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NewInfiniSubtitleViewComponent.this.Q0().qN(true, false);
                if (!NewInfiniSubtitleViewComponent.this.Q0().B61().isEmpty()) {
                    PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(NewInfiniSubtitleViewComponent.this.O0(), NewInfiniSubtitleViewComponent.this.O0().r5().getData().getUuid());
                    if (packEditorRuntimeLIZ != null) {
                        PackEditor.LIZ(packEditorRuntimeLIZ);
                    }
                    NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = NewInfiniSubtitleViewComponent.this;
                    if (Intrinsics.areEqual(newInfiniSubtitleViewComponent.F, newInfiniSubtitleViewComponent.H)) {
                        InfiniSubtitlesStickerComponent infiniSubtitlesStickerComponentI0 = NewInfiniSubtitleViewComponent.this.I0();
                        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = NewInfiniSubtitleViewComponent.this;
                        infiniSubtitlesStickerComponentI0.u0(newInfiniSubtitleViewComponent2.H, newInfiniSubtitleViewComponent2.Q0().B61(), NewInfiniSubtitleViewComponent.this.T0());
                    } else {
                        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent3 = NewInfiniSubtitleViewComponent.this;
                        SubtitlesTemplateInfo subtitlesTemplateInfo = newInfiniSubtitleViewComponent3.F;
                        if (subtitlesTemplateInfo != null) {
                            InfiniSubtitlesTemplateData subtitlesTemplate = newInfiniSubtitleViewComponent3.O0().r5().getData().getSubtitlesTemplate();
                            if (subtitlesTemplate != null) {
                                infiniSubtitlesTemplateDataCopy = subtitlesTemplate.copy(subtitlesTemplateInfo, subtitlesTemplate.currentLanguageOld, subtitlesTemplate.originalLanguageOld, subtitlesTemplate.currentSlotsType, subtitlesTemplate.slotToLanguage, subtitlesTemplate.subtitleResult, subtitlesTemplate.subtitleLists, subtitlesTemplate.faceInfo, subtitlesTemplate.miniDraftModelMap);
                            } else {
                                infiniSubtitlesTemplateDataCopy = null;
                            }
                            newInfiniSubtitleViewComponent3.I0().F0();
                            newInfiniSubtitleViewComponent3.I0().t0(subtitlesTemplateInfo, newInfiniSubtitleViewComponent3.Q0().B61(), newInfiniSubtitleViewComponent3.T0());
                            newInfiniSubtitleViewComponent3.O0().r5().getData().setSubtitlesTemplate(infiniSubtitlesTemplateDataCopy);
                        }
                    }
                    PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(NewInfiniSubtitleViewComponent.this.O0(), NewInfiniSubtitleViewComponent.this.O0().r5().getData().getUuid());
                    if (packEditorRuntimeLIZ2 != null) {
                        packEditorRuntimeLIZ2.LIZIZ();
                    }
                } else {
                    PackEditorRuntime packEditorRuntimeLIZ3 = C717730Ryq.LIZ(NewInfiniSubtitleViewComponent.this.O0(), NewInfiniSubtitleViewComponent.this.O0().r5().getData().getUuid());
                    if (packEditorRuntimeLIZ3 != null) {
                        PackEditor.LIZ(packEditorRuntimeLIZ3);
                    }
                    NewInfiniSubtitleViewComponent.this.I0().F0();
                    PackEditorRuntime packEditorRuntimeLIZ4 = C717730Ryq.LIZ(NewInfiniSubtitleViewComponent.this.O0(), NewInfiniSubtitleViewComponent.this.O0().r5().getData().getUuid());
                    if (packEditorRuntimeLIZ4 != null) {
                        packEditorRuntimeLIZ4.LIZIZ();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC719580S4j
    public final void KG(String subPanel, String str) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(subPanel, "subPanel");
        this.p = true;
        h1(subPanel, str);
        O0().r5().getEditor().LJIIZILJ().beginTransaction();
    }

    public final void b1(AbstractC1371810lh2 abstractC1371810lh2, Function0<Unit> function0) {
        setState(new ALambdaS913S0100000_29(abstractC1371810lh2, 1070));
        this.E = null;
        if (SelectAudioTrackSubtitles.LJ() && g1()) {
            this.E = A0();
            PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(O0(), O0().r5().getData().getUuid());
            if (packEditorRuntimeLIZ != null) {
                PackEditor.LIZ(packEditorRuntimeLIZ);
            }
            I0().F0();
            PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(O0(), O0().r5().getData().getUuid());
            if (packEditorRuntimeLIZ2 != null) {
                packEditorRuntimeLIZ2.LIZIZ();
            }
        }
        O0().r5().getData().setSubtitlesTemplate(null);
        this.n = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2(this, function0, null), 3, null);
    }

    public NewInfiniSubtitleViewComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = R.id.zgg;
        this.b = parentScene;
        this.c = diContainer;
        Boolean bool = Boolean.FALSE;
        this.d = new MutableLiveData<>(bool);
        this.e = new C694510R5y<>();
        this.f = new C692300Qyv<>(bool);
        this.h = "default";
        this.j = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.r = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.s = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f13520t = C680170QfM.LIZ(diContainer, InfiniSubtitlesStickerComponent.class);
        this.u = C680170QfM.LIZ(diContainer, CreationData.class);
        this.v = C680170QfM.LIZ(diContainer, C0SG0.class);
        this.w = C680170QfM.LIZ(diContainer, InterfaceC1371980lhJ.class);
        this.x = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.y = C680170QfM.LIZIZ(diContainer, C0SMM.class);
        C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.z = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.A = C680170QfM.LIZIZ(diContainer, InterfaceC722570SFw.class);
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 811));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1137));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1145));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(NewInfiniSubtitleViewComponent.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.L = StringBuilderCache.release(sb);
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1139));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1136));
    }

    public final void h1(String str, String str2) throws Resources.NotFoundException {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC726790SWc interfaceC726790SWc;
        if (!this.p) {
            O0().r5().getEditor().LIZ.LIZJ();
            O0().r5().getEditor().LIZ.LJFF();
        }
        this.f13518J = O0().r5().getEditor().LIZ.LJII().LIZLLL().getUUID();
        InterfaceC732920SiF infoStickerEditApi = B0().hf0().getInfoStickerEditApi();
        if (infoStickerEditApi != null) {
            infoStickerEditApi.rH(null);
        }
        Function0<InterfaceC733950Sju> value = B0().ce().getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJIII(false);
            if (this.C == null) {
                this.C = new C2312821FYf(700, new AbstractC732600Shj() { // from class: X.0Shk
                });
            }
            C2312821FYf c2312821FYf = this.C;
            if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.B.getValue()) != null) {
                interfaceC726790SWc.LJ(c2312821FYf);
            }
        }
        if (!this.b.isAdded(P0())) {
            this.b.add(this.a, P0(), this.L);
        } else {
            if (!this.b.isShowing(P0())) {
                this.b.show(P0());
            }
            View view = P0().getView();
            if (view != null) {
                view.setAlpha(0.0f);
            }
        }
        this.g = false;
        this.h = str;
        this.f.LJFF(Boolean.TRUE);
        ((InterfaceC429780GmT) this.r.getValue(this, f13517O[3])).zo0().LIZIZ((NewInfiniSubtitleViewComponent$backKeyListener$2$1) this.N.getValue());
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewInfiniSubtitleViewComponent$show$1(this, str, str2, null), 2, null);
    }

    public final void s0(Effect effect, final Function0<Unit> function0, Function0<Unit> function02) {
        Effect effect2 = effect;
        InfiniSubtitlesTemplateData subtitlesTemplate = O0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate != null) {
            subtitlesTemplate.setTemplateInfo(null);
        }
        boolean z = false;
        P0().x2 = false;
        if (effect2 != null) {
            if (!Intrinsics.areEqual(effect2.getEffectId(), "default")) {
                z = true;
            }
        } else {
            effect2 = effect;
            Effect effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            String str = P;
            effect2.setUnzipPath(str);
            effect2.setEffectId("default");
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            effect2.setResourceId(string);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("/extra.json");
            String strLJIIZILJ = FileHelper.LJIIZILJ(StringBuilderCache.release(sb));
            if (strLJIIZILJ == null) {
                strLJIIZILJ = "";
            }
            effect2.setSdkExtra(strLJIIZILJ);
        }
        if (!z) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final Effect effect4 = effect2;
            ((TextTemplateEffectHelper) this.D.getValue()).LIZJ(effect2, new ALambdaS893S0100000_9(function02, (Function0<Unit>) 995), AFLambdaS365S0000000_12.get$arr$(884), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$applyDefaultSubtitles$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect5, String str2, List<String> list, List<String> list2) {
                    String dependString = str2;
                    List<String> resId = list;
                    List<String> resPath = list2;
                    Intrinsics.checkNotNullParameter(effect5, "<unused var>");
                    Intrinsics.checkNotNullParameter(dependString, "dependString");
                    Intrinsics.checkNotNullParameter(resId, "resId");
                    Intrinsics.checkNotNullParameter(resPath, "resPath");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.this$0.H = new SubtitlesTemplateInfo(effect4, dependString, resId, resPath, null);
                    NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = this.this$0;
                    SubtitlesTemplateInfo subtitlesTemplateInfo = newInfiniSubtitleViewComponent.H;
                    if (subtitlesTemplateInfo != null) {
                        Effect effect6 = effect4;
                        PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
                        if (packEditorRuntimeLIZ != null) {
                            PackEditor.LIZ(packEditorRuntimeLIZ);
                        }
                        newInfiniSubtitleViewComponent.I0().F0();
                        ArrayList<UtteranceWithWords> arrayListB61 = newInfiniSubtitleViewComponent.Q0().B61();
                        Iterator<UtteranceWithWords> it = arrayListB61.iterator();
                        while (it.hasNext()) {
                            it.next().setY(-0.7f);
                        }
                        newInfiniSubtitleViewComponent.P0().LLLJL(effect6);
                        newInfiniSubtitleViewComponent.x0();
                        InfiniSubtitlesTemplateData subtitlesTemplate2 = newInfiniSubtitleViewComponent.O0().r5().getData().getSubtitlesTemplate();
                        if (subtitlesTemplate2 != null) {
                            subtitlesTemplate2.setTemplateInfo(subtitlesTemplateInfo);
                        }
                        newInfiniSubtitleViewComponent.I0().t0(subtitlesTemplateInfo, arrayListB61, newInfiniSubtitleViewComponent.T0());
                        PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
                        if (packEditorRuntimeLIZ2 != null) {
                            packEditorRuntimeLIZ2.LIZIZ();
                        }
                        newInfiniSubtitleViewComponent.LLIL();
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(this.this$0, 1135));
                    NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = this.this$0;
                    InfiniSubtitleMobKt.LJJIII(newInfiniSubtitleViewComponent2.getCreationData(), newInfiniSubtitleViewComponent2.Q0().hf(), effect4.getEffectId(), effect4.getName());
                    InfiniSubtitleMobKt.LJIIIIZZ(this.this$0.getCreationData(), false, jCurrentTimeMillis, jCurrentTimeMillis2, System.currentTimeMillis(), 0L);
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new NewInfiniSubtitleViewComponent$requestIntelligentPack$1(effect2, this, function02, function0, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(java.lang.Integer r17, java.lang.Integer r18, java.lang.String r19, int r20) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent.u0(java.lang.Integer, java.lang.Integer, java.lang.String, int):void");
    }
}
