package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import O.O;
import X.AbstractC2274651Dts;
import X.C0S6T;
import X.C0T36;
import X.C0U9U;
import X.C1360270lOQ;
import X.C1363400lTT;
import X.C1370950lfe;
import X.C1371270lgA;
import X.C1371380lgL;
import X.C1372660liP;
import X.C1382280lxv;
import X.C1G59;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C724810SOm;
import X.C732290ShE;
import X.C733600SjL;
import X.C734010Sk0;
import X.C738060SqX;
import X.C741000SvH;
import X.C762210ToO;
import X.C767190TwQ;
import X.C770900U5t;
import X.InterfaceC1363420lTV;
import X.InterfaceC1372670liQ;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC766270Tuw;
import X.InterfaceC769370Tzw;
import X.InterfaceC769380Tzx;
import X.InterfaceC771440U7v;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.property.VideoCoverEditTextTemplateHistoryAB;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.mob.PublishTextCoverMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS11S0202000_29;
import kotlin.jvm.internal.ALambdaS22S1210000_29;
import kotlin.jvm.internal.ALambdaS2S0002000_9;
import kotlin.jvm.internal.ALambdaS33S0102000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class NewCoverTextRootComponent extends UISlotComponent<InterfaceC769380Tzx, NewCoverTextRootScene, C1370950lfe, C770900U5t> implements InterfaceC680210QfQ, InterfaceC1363420lTV, InterfaceC769380Tzx {
    public static final /* synthetic */ KProperty<Object>[] P;
    public static final String Q;
    public Effect A;
    public InterfaceC679930Qey B;
    public final RenamedArrayMap C;
    public final RenamedArrayMap D;
    public final RenamedArrayMap E;
    public final RenamedArrayMap F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public final C738060SqX f13246J;
    public final List<Function0<Unit>> K;
    public final Lazy L;
    public final Function0<C1370950lfe> M;
    public final Function0<C770900U5t> N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13247O;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13248m;
    public EffectTextViewModel n;
    public final List<Effect> o;
    public C1363400lTT p;
    public C1371270lgA q;
    public final List<Effect> r;
    public final NextLiveData<PanelInfoModel> s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<List<C1371270lgA>> f13249t;
    public final Lazy u;
    public final Lazy v;
    public String w;
    public C733600SjL x;
    public C733600SjL y;
    public C1372660liP z;

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardModify(int i) {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1370950lfe> getDefaultStates() {
        return this.M;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C770900U5t> getSceneActions() {
        return this.N;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<NewCoverTextRootScene> getSceneInstance() {
        return new ALambdaS860S0100000_29(this, 887);
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, P[4]);
    }

    public final NewCoverTextRootScene B0() {
        return (NewCoverTextRootScene) this.L.getValue();
    }

    public final Pair<Integer, Integer> D0() {
        return (Pair) this.f13247O.getValue();
    }

    public final C734010Sk0 E0() {
        return (C734010Sk0) this.l.getValue(this, P[8]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, P[0]);
    }

    @Override // X.InterfaceC769380Tzx
    public final void hideKeyboard() {
        B0().LLJZIJLIL(Boolean.FALSE);
    }

    public final EditStickerAdaptApi x0() {
        return (EditStickerAdaptApi) this.f.getValue(this, P[2]);
    }

    public final TextTemplateEffectHelper z0() {
        return (TextTemplateEffectHelper) this.v.getValue();
    }

    public final void hidePanel() {
        if (this.a.isAdded(B0())) {
            this.a.hide(B0());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC769370Tzw) this.e.getValue(this, P[1])).Ja0(null);
        ((ArrayList) this.K).clear();
    }

    public final void LJJLIIIJ() {
        show();
        if (!this.a.isAdded(B0())) {
            C1382280lxv.LIZ(this.a, this.c, B0(), "NewCoverTextRootComponent");
        }
        this.a.show(B0());
    }

    public final void Og1() {
        C733600SjL c733600SjL;
        C733600SjL c733600SjL2 = this.x;
        if (c733600SjL2 != null && c733600SjL2.LJLIL() && (c733600SjL = this.x) != null) {
            c733600SjL.LJLIIL();
        }
        V0();
        this.w = null;
        this.x = null;
        this.z = null;
        this.G = null;
        this.A = null;
        if (VideoCoverEditTextTemplateHistoryAB.LIZ()) {
            setState(AFLambdaS362S0000000_9.get$arr$(490));
        } else {
            setState(AFLambdaS362S0000000_9.get$arr$(491));
        }
        NewCoverTextRootScene newCoverTextRootSceneB0 = B0();
        newCoverTextRootSceneB0.y = true;
        EditText editText = newCoverTextRootSceneB0.e;
        if (editText != null) {
            editText.setText("");
        }
    }

    public final void U0() {
        MutableLiveData<C1360270lOQ> mutableLiveData;
        C1360270lOQ value;
        List<Effect> list;
        EffectTextViewModel effectTextViewModel = this.n;
        if (effectTextViewModel != null && (mutableLiveData = effectTextViewModel.i) != null && (value = mutableLiveData.getValue()) != null && (list = value.LIZIZ) != null && (!list.isEmpty())) {
            setState(new ALambdaS913S0100000_29(this, 718));
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewCoverTextRootComponent$requestTextTemplateList$2(this, null), 2, null);
            z0().LJII(AFLambdaS387S0000000_29.get$arr$(265), new ALambdaS893S0100000_9(this, 786));
        }
    }

    public final void V0() {
        int iIndexOf = ArraysKt___ArraysKt.indexOf((int[]) C741000SvH.LIZLLL, 2);
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
        this.C.put(0, Integer.valueOf(ArraysKt___ArraysKt.indexOf(C741000SvH.LIZJ, fillMode)));
        this.E.put(0, Integer.valueOf(iIndexOf));
        this.D.put(0, -1);
        this.F.clear();
        this.I = "";
        this.H = "";
        C0T36.LJIIIIZZ().LJIJ(3, "default");
        setState(new ALambdaS33S0102000_29(fillMode, iIndexOf, -1, 3));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewCoverTextRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "adapterApi", "getAdapterApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverAdapterApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/newcover/InfiniCoverEditData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "coverPanelApi", "getCoverPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "tempalteBussinessApi", "getTempalteBussinessApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/business/TemplateBussinessApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "coverEditBusinessRootApi", "getCoverEditBusinessRootApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverEditBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "textTemplateApi", "getTextTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/text/CoverTextTemplateLogicComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(NewCoverTextRootComponent.class, "coverEditOperateUIComponent", "getCoverEditOperateUIComponent()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverEditOperateUIComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        P = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath());
        sb.append(File.separator);
        sb.append("effect/empty_text_template");
        Q = StringBuilderCache.release(sb);
    }

    public final void T0() {
        List<RecCoverTitleBean> value;
        InfiniCoverEditData infiniCoverEditData;
        String draftClipImageFilePath;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        CoverClipParams coverClipParams;
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<List<RecCoverTitleBean>> mutableLiveData;
        EffectTextViewModel effectTextViewModel2 = this.n;
        if (effectTextViewModel2 != null && (mutableLiveData = effectTextViewModel2.f) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value != null && !value.isEmpty()) {
            setState(new ALambdaS913S0100000_29(this, 715));
            return;
        }
        CoverClipParams pickFrameInfo = getCreationData().getEditorData().getPackData().get(0).getCoverModel().getPickFrameInfo();
        if ((pickFrameInfo == null || (draftClipImageFilePath = pickFrameInfo.getDraftClipImageFilePath()) == null) && ((infiniCoverEditData = (InfiniCoverEditData) this.g.getValue(this, P[3])) == null || (nleCoverEditDraftModel = infiniCoverEditData.getNleCoverEditDraftModel()) == null || (coverClipParams = nleCoverEditDraftModel.getCoverClipParams()) == null || (draftClipImageFilePath = coverClipParams.getDraftClipImageFilePath()) == null)) {
            draftClipImageFilePath = "";
        }
        if (draftClipImageFilePath.length() > 0 && FileUtils.LIZ(draftClipImageFilePath)) {
            EffectTextViewModel effectTextViewModel3 = this.n;
            if (effectTextViewModel3 != null) {
                effectTextViewModel3.al1((InfiniCoverEditData) this.g.getValue(this, P[3]), draftClipImageFilePath, new ALambdaS860S0100000_29(this, 885), new ALambdaS860S0100000_29(this, 886));
                return;
            }
            return;
        }
        if (!CoverFusionExperiment.INSTANCE.coverEditEnable() || (effectTextViewModel = this.n) == null) {
            return;
        }
        effectTextViewModel.g.postValue(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r5 = this;
            super.onCreate()
            android.app.Activity r0 = X.C2274291DtI.LJ(r5)
            X.0lTT r0 = X.C0S3X.LIZ(r0)
            r5.p = r0
            X.0lTT r0 = r5.p
            if (r0 == 0) goto L14
            r0.LIZIZ(r5)
        L14:
            boolean r0 = X.C724810SOm.LIZ()
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.setting.CoverFusionExperiment r0 = com.ss.android.ugc.aweme.setting.CoverFusionExperiment.INSTANCE
            boolean r0 = r0.coverEditEnable()
            if (r0 != 0) goto L2e
            java.lang.Class<com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi> r2 = com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi.class
            kotlin.jvm.internal.ALambdaS901S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS901S0100000_17
            r0 = 454(0x1c6, float:6.36E-43)
            r1.<init>(r5, r0)
            r5.whenReady(r5, r2, r1)
        L2e:
            X.0QfK r2 = r5.e
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent.P
            r0 = 1
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r5, r0)
            X.0Tzw r0 = (X.InterfaceC769370Tzw) r0
            r0.Ja0(r5)
            java.lang.String r3 = com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent.Q
            boolean r0 = com.ss.android.ugc.aweme.utils.FileUtils.LIZ(r3)
            if (r0 != 0) goto L61
            X.0HTt r2 = X.C445900HTt.LIZ     // Catch: java.lang.Exception -> L55
            android.content.Context r1 = X.C2274291DtI.LJFF(r5)     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = "empty_text_template"
            r2.getClass()     // Catch: java.lang.Exception -> L55
            X.C445900HTt.LIZ(r1, r0, r3)     // Catch: java.lang.Exception -> L55
            goto L61
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.t.inf.cov.new23.new30"
            java.lang.String r0 = "inres2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L61:
            X.1Dts r0 = r5.a
            android.view.View r0 = r0.getView()
            r1 = 0
            if (r0 == 0) goto Lf1
            android.content.Context r0 = r0.getContext()
        L6e:
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L93
            X.1Dts r0 = r5.a
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L7e
            android.content.Context r1 = r0.getContext()
        L7e:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel> r0 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel r0 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel) r0
            r5.n = r0
        L93:
            com.ss.android.ugc.aweme.setting.CoverTemplateRecommendExperience r0 = com.ss.android.ugc.aweme.setting.CoverTemplateRecommendExperience.INSTANCE
            boolean r0 = r0.enable()
            if (r0 == 0) goto Led
            boolean r0 = X.C0TRM.LJIJI()
            if (r0 == 0) goto Led
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.Integer r2 = r0.getRequestCode()
            com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken r0 = com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW
            int r1 = r0.getUniqueCode()
            if (r2 == 0) goto Led
            int r0 = r2.intValue()
            if (r0 != r1) goto Led
            android.app.Activity r3 = X.C2274291DtI.LJ(r5)
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Le9
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            if (r3 == 0) goto Le9
            java.lang.String r0 = "NewCoverTextRootComponent >>> preloadData >>> waiting to upload data"
            com.ss.android.ugc.aweme.setting.CoverDiagnoseExperienceKt.recommendCoverTemplateLog(r0)
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r3)
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel> r0 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel r0 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel) r0
            androidx.lifecycle.MutableLiveData r2 = r0.h
            kotlin.jvm.internal.ALambdaS913S0100000_29 r1 = new kotlin.jvm.internal.ALambdaS913S0100000_29
            r0 = 713(0x2c9, float:9.99E-43)
            r1.<init>(r5, r0)
            X.0GZW r0 = new X.0GZW
            r0.<init>(r1)
            r2.observe(r3, r0)
        Le9:
            r5.T0()
            return
        Led:
            r5.U0()
            goto Le9
        Lf1:
            r0 = r1
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent.onCreate():void");
    }

    public final void I0(String str) {
        String effectID;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        C733600SjL c733600SjL = this.x;
        if (c733600SjL == null || (c732290ShE = c733600SjL.L) == null || (textTemplateStickerModel = c732290ShE.LIZIZ) == null || (effectID = textTemplateStickerModel.getEffectID()) == null) {
            effectID = "";
        }
        NoteMobUtils.LJIIL(getCreationData(), effectID, "", str, C741000SvH.LIZIZ, C741000SvH.LIZ);
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardHide(int i) {
        C680160QfL c680160QfL = this.k;
        KProperty<?>[] kPropertyArr = P;
        InterfaceC1372670liQ interfaceC1372670liQ = (InterfaceC1372670liQ) c680160QfL.getValue(this, kPropertyArr[7]);
        if (interfaceC1372670liQ != null) {
            boolean z = true;
            if (VideoCoverEditUsePixelTemplateAB.LIZIZ() != 1) {
                z = false;
            }
            interfaceC1372670liQ.Dc0(z);
        }
        CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) this.f13248m.getValue(this, kPropertyArr[9]);
        if (coverEditOperateUIComponent != null) {
            coverEditOperateUIComponent.LJII(i);
        }
        this.f13246J.LJFF(i);
        NewCoverTextRootScene newCoverTextRootSceneB0 = B0();
        if (newCoverTextRootSceneB0.x) {
            newCoverTextRootSceneB0.LLJJL();
        }
    }

    public final void s0(Effect effect) {
        InterfaceC679930Qey interfaceC679930Qey;
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afc, C2274291DtI.LJFF(this));
        InterfaceC679930Qey interfaceC679930Qey2 = this.B;
        if (interfaceC679930Qey2 != null && interfaceC679930Qey2.isShowing() && (interfaceC679930Qey = this.B) != null) {
            interfaceC679930Qey.dismiss();
        }
        PublishTextCoverMobHelper.LIZLLL(effect.getName(), false, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.ArrayList] */
    public final void P0(PanelInfoModel panelInfoModel) {
        C1360270lOQ c1360270lOQ;
        List list;
        ?? EmptyList;
        List<Effect> effects;
        List<EffectCategoryModel> categoryList = panelInfoModel.getCategoryList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryList, 10));
        Iterator it = categoryList.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1360270lOQ((EffectCategoryModel) it.next(), new ArrayList()));
        }
        C1360270lOQ c1360270lOQ2 = (C1360270lOQ) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c1360270lOQ2 != null && (list = c1360270lOQ2.LIZIZ) != null) {
            CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
            if (categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null) {
                EmptyList = new ArrayList();
                for (Object obj : effects) {
                    Effect effect = (Effect) obj;
                    if (!((Boolean) TextPanelAndAdvanceSupportNewTextTemplate.LIZIZ.getValue()).booleanValue() || !C762210ToO.LIZ(effect)) {
                        EmptyList.add(obj);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(EmptyList);
        }
        if ((!arrayList.isEmpty()) && (c1360270lOQ = (C1360270lOQ) arrayList.get(0)) != null) {
            if (c1360270lOQ.LIZIZ.isEmpty()) {
                TextTemplateEffectHelper.LJFF(z0(), "videocover_template_text", AFLambdaS387S0000000_29.get$arr$(267), new ALambdaS893S0100000_9(this, 787));
            } else {
                ((ArrayList) this.o).clear();
                ((ArrayList) this.o).addAll(c1360270lOQ.LIZIZ);
            }
            setState(new ALambdaS913S0100000_29(this, 722));
            Iterator it2 = ((ArrayList) this.K).iterator();
            while (it2.hasNext()) {
                ((Function0) it2.next()).invoke();
            }
            ((ArrayList) this.K).clear();
        }
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardShow(int i) {
        if (this.f13246J.LIZLLL() <= 0) {
            this.f13246J.LJFF(i);
            C680160QfL c680160QfL = this.i;
            KProperty<?>[] kPropertyArr = P;
            InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) c680160QfL.getValue(this, kPropertyArr[5]);
            if (interfaceC766270Tuw != null) {
                interfaceC766270Tuw.lX(CoverExtKt.LJFF(C2274291DtI.LJFF(this), this.f13246J));
            }
            C767190TwQ c767190TwQLIZIZ = CoverExtKt.LIZIZ(C2274291DtI.LJFF(this), getCreationData(), ((InterfaceC771440U7v) this.j.getValue(this, kPropertyArr[6])).RA(), this.f13246J);
            if (c767190TwQLIZIZ != null) {
                A0().rL(null, c767190TwQLIZIZ, true, null);
            }
        }
        C680160QfL c680160QfL2 = this.f13248m;
        KProperty<?>[] kPropertyArr2 = P;
        CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) c680160QfL2.getValue(this, kPropertyArr2[9]);
        if (coverEditOperateUIComponent != null) {
            coverEditOperateUIComponent.onKeyboardShow(i);
        }
        InterfaceC1372670liQ interfaceC1372670liQ = (InterfaceC1372670liQ) this.k.getValue(this, kPropertyArr2[7]);
        if (interfaceC1372670liQ != null) {
            interfaceC1372670liQ.se0(true);
        }
        final NewCoverTextRootScene newCoverTextRootSceneB0 = B0();
        newCoverTextRootSceneB0.x = true;
        View viewLLJJJIL = newCoverTextRootSceneB0.LLJJJIL();
        if (viewLLJJJIL != null) {
            TimonTransmit.android_view_View_postDelayed(viewLLJJJIL, new Runnable() { // from class: X.0lPt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int length;
                    EditText editText = newCoverTextRootSceneB0.e;
                    if (editText != null) {
                        editText.requestFocus();
                    }
                    EditText editText2 = newCoverTextRootSceneB0.e;
                    if (editText2 != null) {
                        editText2.setCursorVisible(true);
                    }
                    EditText editText3 = newCoverTextRootSceneB0.e;
                    if (editText3 != null) {
                        Editable text = editText3.getText();
                        if (text != null) {
                            length = text.length();
                        } else {
                            length = 0;
                        }
                        editText3.setSelection(length);
                    }
                }
            }, 300L);
        }
        if (this.x == null) {
            String string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Q0(null, null, string, string2);
        }
    }

    @Override // X.InterfaceC769380Tzx
    public final void Yf(C733600SjL sticker) {
        String value;
        int iIndexOf;
        int iIntValue;
        TextStickerEditText.FillMode fillMode;
        List<Effect> list;
        String str;
        String effectID;
        String presetUUIDs;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        C732290ShE c732290ShE2;
        TextTemplateStickerModel textTemplateStickerModel2;
        C732290ShE c732290ShE3;
        TextTemplateStickerModel textTemplateStickerModel3;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C733600SjL c733600SjL = this.x;
        boolean inPixelTemplate = false;
        if (c733600SjL != null && Intrinsics.areEqual(c733600SjL.k, sticker.k)) {
            C733600SjL c733600SjL2 = this.x;
            if (c733600SjL2 != null && c733600SjL2.LJLIL()) {
                C1G59.LJIILIIL(C0S6T.LIZIZ, "NewCoverTextRootComponent#showKeyboard");
                B0().LLJZIJLIL(Boolean.TRUE);
                C733600SjL c733600SjL3 = this.x;
                if (c733600SjL3 != null && (c732290ShE3 = c733600SjL3.L) != null && (textTemplateStickerModel3 = c732290ShE3.LIZIZ) != null) {
                    inPixelTemplate = textTemplateStickerModel3.getInPixelTemplate();
                }
                if (inPixelTemplate) {
                    str = "cover_template";
                } else {
                    str = "text_template";
                }
                C741000SvH.LIZ = str;
                String str2 = "";
                if (inPixelTemplate) {
                    C733600SjL c733600SjL4 = this.x;
                    if (c733600SjL4 == null || (c732290ShE2 = c733600SjL4.L) == null || (textTemplateStickerModel2 = c732290ShE2.LIZIZ) == null || (presetUUIDs = textTemplateStickerModel2.getPresetUUIDs()) == null) {
                        presetUUIDs = "";
                    }
                } else {
                    C733600SjL c733600SjL5 = this.x;
                    if (c733600SjL5 == null || (c732290ShE = c733600SjL5.L) == null || (textTemplateStickerModel = c732290ShE.LIZIZ) == null || (effectID = textTemplateStickerModel.getEffectID()) == null) {
                        effectID = "";
                    }
                    presetUUIDs = "";
                    str2 = effectID;
                }
                NoteMobUtils.LJJIIJZLJL(getCreationData(), str2, presetUUIDs, C741000SvH.LIZ);
                InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) this.i.getValue(this, P[5]);
                if (interfaceC766270Tuw != null) {
                    interfaceC766270Tuw.Oj();
                    return;
                }
                return;
            }
            return;
        }
        C1G59.LJIILIIL(C0S6T.LIZIZ, "NewCoverTextRootComponent#enterEditStatus");
        this.x = sticker;
        this.C.clear();
        this.E.clear();
        this.D.clear();
        TextTemplateStickerModel textTemplateStickerModel4 = sticker.L.LIZIZ;
        TextContent textContent = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textTemplateStickerModel4.getTextList());
        String value2 = null;
        if (textContent != null) {
            value = textContent.getValue();
        } else {
            value = null;
        }
        this.w = value;
        Integer num = textTemplateStickerModel4.getTemplateAlignModes().get(0);
        if (num != null) {
            iIndexOf = num.intValue();
        } else {
            iIndexOf = ArraysKt___ArraysKt.indexOf(C741000SvH.LIZLLL, Integer.valueOf(this.f13246J.LIZ.getInt("last_cover_edit_last_align", 2)));
        }
        Integer num2 = textTemplateStickerModel4.getTemplateTextColors().get(0);
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = this.f13246J.LIZ.getInt("last_cover_edit_last_color", -1);
        }
        if (textTemplateStickerModel4.getTemplateTextModes().get(0) != null) {
            TextStickerEditText.FillMode[] fillModeArr = C741000SvH.LIZJ;
            Integer num3 = textTemplateStickerModel4.getTemplateTextModes().get(0);
            Intrinsics.checkNotNull(num3);
            fillMode = fillModeArr[num3.intValue()];
        } else {
            fillMode = TextStickerEditText.FillMode.getFillMode(this.f13246J.LIZ());
        }
        String str3 = textTemplateStickerModel4.getTemplateFontTypes().get(0);
        if (str3 == null) {
            str3 = "default";
        }
        C0T36.LJIIIIZZ().LJIJ(3, str3);
        this.C.put(0, Integer.valueOf(ArraysKt___ArraysKt.indexOf(C741000SvH.LIZJ, fillMode)));
        this.E.put(0, Integer.valueOf(iIndexOf));
        this.D.put(0, Integer.valueOf(iIntValue));
        setState(new ALambdaS11S0202000_29(fillMode, iIndexOf, iIntValue, sticker, 1));
        NewCoverTextRootScene newCoverTextRootSceneB0 = B0();
        TextContent textContent2 = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textTemplateStickerModel4.getTextList());
        if (textContent2 != null) {
            value2 = textContent2.getValue();
        }
        newCoverTextRootSceneB0.y = true;
        EditText editText = newCoverTextRootSceneB0.e;
        if (editText != null) {
            editText.setText(value2);
        }
        if (textTemplateStickerModel4.getEffectID().length() <= 0) {
            return;
        }
        boolean zIsRecentUsed = sticker.L.LIZIZ.isRecentUsed();
        String effectID2 = textTemplateStickerModel4.getEffectID();
        if (zIsRecentUsed) {
            list = this.r;
        } else {
            list = this.o;
        }
        if (list.isEmpty()) {
            ((ArrayList) this.K).add(new ALambdaS22S1210000_29(this, (NewCoverTextRootComponent) effectID2, (String) list, (List<Effect>) zIsRecentUsed, true));
        } else {
            u0(effectID2, list, zIsRecentUsed);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCoverTextRootComponent(ObjectContainer diContainer, C0U9U parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.fcr;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC769370Tzw.class);
        this.f = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniCoverEditData.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC766270Tuw.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC771440U7v.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC1372670liQ.class);
        this.l = C680170QfM.LIZIZ(diContainer, C734010Sk0.class);
        this.f13248m = C680170QfM.LIZIZ(diContainer, CoverEditOperateUIComponent.class);
        this.o = new ArrayList();
        this.r = new ArrayList();
        this.s = new NextLiveData<>();
        this.f13249t = new NextLiveData<>();
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(637));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 884));
        this.C = new RenamedArrayMap();
        this.D = new RenamedArrayMap();
        this.E = new RenamedArrayMap();
        this.F = new RenamedArrayMap();
        this.H = "";
        this.I = "";
        this.f13246J = new C738060SqX();
        this.K = new ArrayList();
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(639));
        this.M = AFLambdaS327S0000000_29.get$arr$(636);
        this.N = new ALambdaS849S0100000_18(this, 482);
        this.f13247O = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 549));
    }

    public static String F0(String str, boolean z) {
        FileReader fileReader;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        String asString2;
        JsonObject asJsonObject2;
        JsonElement jsonElement2;
        JsonObject asJsonObject3;
        JsonElement jsonElement3;
        String asString3;
        int i = 0;
        Throwable th = null;
        try {
            if (z) {
                new StringBuilder();
                fileReader = new FileReader(O.C(str, "/content.json"));
                try {
                    JsonArray asJsonArray = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonArray("children");
                    Intrinsics.checkNotNull(asJsonArray);
                    Iterator<JsonElement> it = asJsonArray.iterator();
                    while (it.hasNext()) {
                        JsonElement next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        JsonObject asJsonObject4 = next.getAsJsonObject().getAsJsonObject("text_params");
                        if (asJsonObject4 == null || (asJsonObject2 = asJsonObject4.getAsJsonObject()) == null || (jsonElement2 = asJsonObject2.get("richText")) == null || (asJsonObject3 = jsonElement2.getAsJsonObject()) == null || (jsonElement3 = asJsonObject3.get("text")) == null || (asString3 = jsonElement3.getAsString()) == null) {
                            i = i2;
                        } else {
                            CloseableKt.closeFinally(fileReader, null);
                            return asString3;
                        }
                    }
                    CloseableKt.closeFinally(fileReader, null);
                    return "";
                } finally {
                }
            } else {
                new StringBuilder();
                fileReader = new FileReader(O.C(str, "/content.json"));
                try {
                    JsonArray asJsonArray2 = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonObject("root").getAsJsonArray("children");
                    Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator<JsonElement> it2 = asJsonArray2.iterator();
                    while (it2.hasNext()) {
                        JsonElement next2 = it2.next();
                        JsonPrimitive asJsonPrimitive = next2.getAsJsonObject().getAsJsonPrimitive("type");
                        if (asJsonPrimitive != null) {
                            asString2 = asJsonPrimitive.getAsString();
                        } else {
                            asString2 = null;
                        }
                        if (Intrinsics.areEqual(asString2, "text")) {
                            arrayList.add(next2);
                        }
                    }
                    JsonObject asJsonObject5 = ((JsonElement) arrayList.get(0)).getAsJsonObject().getAsJsonObject("text_params");
                    if (asJsonObject5 != null && (asJsonObject = asJsonObject5.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("text")) != null && (asString = jsonElement.getAsString()) != null) {
                        if (asString.length() > 0) {
                            i = 1;
                        }
                        if (i != 0) {
                            CloseableKt.closeFinally(fileReader, null);
                            return asString;
                        }
                    }
                    CloseableKt.closeFinally(fileReader, null);
                    return "";
                } finally {
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.new23.new30", "gtetemdefstr", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            CloseableKt.closeFinally(fileReader, th);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.new30", "gtetemdefstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.new30", "gtetemdefstr", "java/lang/Exception", ProfileManager.VERSION);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC769380Tzx
    public final void Tc0(boolean z, boolean z2) {
        boolean inPixelTemplate;
        String str;
        String effectID;
        String presetUUIDs;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        int iIntValue;
        int iIntValue2;
        String value;
        C732290ShE c732290ShE2;
        TextTemplateStickerModel textTemplateStickerModel2;
        List<TextContent> textList;
        TextContent textContent;
        C732290ShE c732290ShE3;
        TextTemplateStickerModel textTemplateStickerModel3;
        C732290ShE c732290ShE4;
        TextTemplateStickerModel textTemplateStickerModel4;
        C733600SjL c733600SjL;
        C734010Sk0 c734010Sk0E0;
        if (this.x == null) {
            return;
        }
        if (z && Intrinsics.areEqual(this.G, C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a)) && (c734010Sk0E0 = E0()) != null) {
            C733600SjL c733600SjL2 = this.x;
            Intrinsics.checkNotNull(c733600SjL2);
            c734010Sk0E0.Cf1(c733600SjL2);
        }
        C733600SjL c733600SjL3 = this.x;
        if (c733600SjL3 != null && c733600SjL3.LJLIL() && (c733600SjL = this.x) != null) {
            c733600SjL.LJLIIL();
        }
        C733600SjL c733600SjL4 = this.x;
        if (c733600SjL4 != null && (c732290ShE4 = c733600SjL4.L) != null && (textTemplateStickerModel4 = c732290ShE4.LIZIZ) != null) {
            inPixelTemplate = textTemplateStickerModel4.getInPixelTemplate();
        } else {
            inPixelTemplate = false;
        }
        if (inPixelTemplate) {
            str = "cover_template";
        } else {
            str = "text_template";
        }
        C741000SvH.LIZ = str;
        if (inPixelTemplate) {
            C733600SjL c733600SjL5 = this.x;
            if (c733600SjL5 == null || (c732290ShE3 = c733600SjL5.L) == null || (textTemplateStickerModel3 = c732290ShE3.LIZIZ) == null || (presetUUIDs = textTemplateStickerModel3.getPresetUUIDs()) == null) {
                presetUUIDs = "";
            }
            effectID = "";
        } else {
            C733600SjL c733600SjL6 = this.x;
            if (c733600SjL6 == null || (c732290ShE = c733600SjL6.L) == null || (textTemplateStickerModel = c732290ShE.LIZIZ) == null || (effectID = textTemplateStickerModel.getEffectID()) == null) {
                effectID = "";
            }
            presetUUIDs = "";
        }
        CreationData creationData = getCreationData();
        Integer num = (Integer) this.D.get(0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        Integer num2 = (Integer) this.E.get(0);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 2;
        }
        String str2 = C741000SvH.LIZ;
        String str3 = this.w;
        C733600SjL c733600SjL7 = this.x;
        if (c733600SjL7 != null && (c732290ShE2 = c733600SjL7.L) != null && (textTemplateStickerModel2 = c732290ShE2.LIZIZ) != null && (textList = textTemplateStickerModel2.getTextList()) != null && (textContent = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textList)) != null) {
            value = textContent.getValue();
        } else {
            value = null;
        }
        NoteMobUtils.LJIL(creationData, iIntValue, iIntValue2, str2, str3, value, this.H, this.I, effectID, presetUUIDs);
        if (C0T36.LJIIIIZZ().LJIIL(3)) {
            Intrinsics.checkNotNullExpressionValue(C0T36.LJIIIIZZ().LJI(), "getFontList(...)");
            if (!((ArrayList) r5).isEmpty()) {
                C0T36.LJIIIIZZ().LJIJ(3, ((C1371380lgL) ((ArrayList) C0T36.LJIIIIZZ().LJI()).get(0)).LJ);
            }
        }
        this.w = null;
        this.x = null;
        this.z = null;
        this.G = null;
        this.A = null;
        if (VideoCoverEditTextTemplateHistoryAB.LIZ()) {
            setState(AFLambdaS362S0000000_9.get$arr$(488));
        } else {
            setState(AFLambdaS362S0000000_9.get$arr$(489));
        }
        NewCoverTextRootScene newCoverTextRootSceneB0 = B0();
        newCoverTextRootSceneB0.y = true;
        EditText editText = newCoverTextRootSceneB0.e;
        if (editText != null) {
            editText.setText("");
        }
        if (z2) {
            this.G = null;
        }
    }

    public final void N0(final long j, final long j2, final String str) {
        if (CreationReviewerExtKt.j(getCreationData())) {
            return;
        }
        CreativeMonitorExperiment.LJII("video_cover_editor_text_template_use", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent$mobApplyTimeForVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("dur_ms", System.currentTimeMillis() - j);
                creativeMobEvent.appendParam("dur_download_ms", j2 - j);
                creativeMobEvent.appendParam("dur_apply_ms", System.currentTimeMillis() - j2);
                creativeMobEvent.appendParam("text_template_id", str);
                return Unit.INSTANCE;
            }
        });
    }

    public final void u0(String str, List<? extends Effect> list, boolean z) {
        Object next;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Effect) next).getEffectId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Effect effect = (Effect) next;
        if (effect == null) {
            return;
        }
        int iIndexOf = list.indexOf(effect);
        int i = !z ? 1 : 0;
        if (iIndexOf >= 0) {
            this.z = new C1372660liP(effect, "", new ArrayList(), new ArrayList(), F0(effect.getUnzipPath(), C762210ToO.LIZ(effect)));
            if (VideoCoverEditTextTemplateHistoryAB.LIZ()) {
                setState(new ALambdaS2S0002000_9(i, iIndexOf, 2));
            } else {
                setState(new ALambdaS43S0001000_29(iIndexOf, 22));
            }
        }
    }

    public final void O0(final int i, final long j, final String str, final String str2) {
        if (CreationReviewerExtKt.j(getCreationData())) {
            return;
        }
        CreativeMonitorExperiment.LJII("video_cover_editor_text_template_download", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent$mobDownloadTimeForVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("dur_ms", System.currentTimeMillis() - j);
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("error_msg", str2);
                creativeMobEvent.appendParam("text_template_id", str);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x040d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0(java.lang.Integer r82, java.lang.Integer r83, java.lang.String r84, java.lang.String r85) {
        /*
            Method dump skipped, instructions count: 1540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent.Q0(java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String):void");
    }

    public final void t0(Effect effect, String str, List<String> list, List<String> list2, long j, boolean z, String str2) {
        String str3;
        String strOptString;
        C1371270lgA c1371270lgA;
        List<C1371270lgA> value;
        Object next;
        InterfaceC679930Qey interfaceC679930Qey;
        String strF0 = str2;
        InterfaceC679930Qey interfaceC679930Qey2 = this.B;
        if (interfaceC679930Qey2 != null && interfaceC679930Qey2.isShowing() && (interfaceC679930Qey = this.B) != null) {
            interfaceC679930Qey.dismiss();
        }
        C741000SvH.LIZ = "text_template";
        C741000SvH.LIZIZ = "text_template";
        InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) this.i.getValue(this, P[5]);
        if (interfaceC766270Tuw != null) {
            interfaceC766270Tuw.Nj0(CoverTemplateExpandState.COLLAPSE);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PublishTextCoverMobHelper.LIZLLL(effect.getName(), true, true);
        if (!Intrinsics.areEqual(this.A, effect)) {
            return;
        }
        if (strF0 == null) {
            strF0 = F0(effect.getUnzipPath(), C762210ToO.LIZ(effect));
        }
        C1372660liP c1372660liP = this.z;
        if (c1372660liP != null) {
            str3 = c1372660liP.LJ;
        } else {
            str3 = null;
        }
        this.z = new C1372660liP(effect, str, list, list2, strF0);
        try {
            strOptString = new JSONObject(effect.getExtra()).optString("source");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.new30", "changeTextTemplateSuccess", "java/lang/Exception", ProfileManager.VERSION);
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "__local__recent_use") && (value = this.f13249t.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1371270lgA) next).LIZ, effect.getEffectId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1371270lgA = (C1371270lgA) next;
        } else {
            c1371270lgA = null;
        }
        this.q = c1371270lgA;
        if (this.x == null) {
            NewCoverTextRootScene newCoverTextRootSceneB0 = B0();
            newCoverTextRootSceneB0.y = false;
            EditText editText = newCoverTextRootSceneB0.e;
            if (editText != null) {
                editText.setText(strF0);
            }
        } else {
            C734010Sk0 c734010Sk0E0 = E0();
            if (c734010Sk0E0 != null) {
                C733600SjL c733600SjL = this.x;
                Intrinsics.checkNotNull(c733600SjL);
                c734010Sk0E0.Cf1(c733600SjL);
            }
            this.y = this.x;
            this.x = null;
            if (!Intrinsics.areEqual(this.G, str3) && !Intrinsics.areEqual(this.G, C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a))) {
                String str4 = this.G;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                } else {
                    str5 = str4;
                }
                Q0(null, null, str5, str4);
            } else {
                NewCoverTextRootScene newCoverTextRootSceneB02 = B0();
                newCoverTextRootSceneB02.y = false;
                EditText editText2 = newCoverTextRootSceneB02.e;
                if (editText2 != null) {
                    editText2.setText(strF0);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C724810SOm.LIZ()) {
            A0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.EDIT_OR_PROCESS_TEXT_TEMPLATE.getNameId());
        }
        NoteMobUtils.LJJJJJ(getCreationData(), effect.getEffectId(), jCurrentTimeMillis2 - j, jCurrentTimeMillis - j, z);
    }
}
