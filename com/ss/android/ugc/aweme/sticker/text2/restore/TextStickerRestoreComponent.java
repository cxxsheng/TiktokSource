package com.ss.android.ugc.aweme.sticker.text2.restore;

import X.C0S4R;
import X.C2268221DjV;
import X.C680160QfL;
import X.C680170QfM;
import X.C733290Siq;
import X.C733350Siw;
import X.C733920Sjr;
import X.C734130SkC;
import X.C734710Sl8;
import X.C736350Snm;
import X.C736460Snx;
import X.C743850Szs;
import X.C744300T1l;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC734300SkT;
import X.InterfaceC737140Sp3;
import X.InterfaceC737380SpR;
import Y.AObjectS351S0200000_17;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes10.dex */
public final class TextStickerRestoreComponent extends LogicComponent<InterfaceC737380SpR> implements InterfaceC737380SpR, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final Function1<C733350Siw, C733350Siw> b;
    public final Lazy c;
    public final Lazy d;
    public final C680160QfL e;
    public final Lazy f;
    public final Lazy g;
    public final CreationData h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12837m;
    public final TextStickerRestoreComponent n;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.n;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f12837m;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.e.getValue(this, o[0]);
    }

    public final C733350Siw t0() {
        return (C733350Siw) this.k.getValue();
    }

    public final EditStickerAdaptApi x0() {
        return (EditStickerAdaptApi) this.i.getValue();
    }

    public final InterfaceC734140SkD z0() {
        return (InterfaceC734140SkD) this.c.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextStickerRestoreComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    public final Pair<Integer, Integer> u0() {
        int iLIZJ;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        C734710Sl8 c734710Sl8LJJIIZI;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
        InterfaceC732660Shp editStickerServiceApi2;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        C734710Sl8 c734710Sl8LJJIIZI2;
        if (C0S4R.LIZ()) {
            EditStickerAdaptApi editStickerAdaptApiX0 = x0();
            int iLIZ = 0;
            if (editStickerAdaptApiX0 != null && (interfaceC737140Sp3Hf02 = editStickerAdaptApiX0.hf0()) != null && (editStickerServiceApi2 = interfaceC737140Sp3Hf02.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw02 = editStickerServiceApi2.Xw0()) != null && (c734710Sl8LJJIIZI2 = interfaceC733950SjuXw02.LJJIIZI()) != null) {
                iLIZJ = c734710Sl8LJJIIZI2.LIZJ();
            } else {
                iLIZJ = 0;
            }
            EditStickerAdaptApi editStickerAdaptApiX02 = x0();
            if (editStickerAdaptApiX02 != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiX02.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (c734710Sl8LJJIIZI = interfaceC733950SjuXw0.LJJIIZI()) != null) {
                iLIZ = c734710Sl8LJJIIZI.LIZ();
            }
            return new Pair<>(Integer.valueOf(iLIZJ), Integer.valueOf(iLIZ));
        }
        C736350Snm.LIZ.getClass();
        return new Pair<>(Integer.valueOf(C736350Snm.LJIIJJI(null)), Integer.valueOf(C736350Snm.LJII(null)));
    }

    public /* synthetic */ TextStickerRestoreComponent(ObjectContainer objectContainer) {
        this(AFLambdaS373S0000000_17.get$arr$(86), objectContainer);
    }

    @Override // X.InterfaceC737380SpR
    public final void LJIIZILJ(Context context) {
        List<StickerItemModel> list;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        List<StickerItemModel> list2;
        StickerItemModel stickerItemModel;
        String str;
        LiveData<String> liveDataInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = (Bundle) this.g.getValue();
        if (bundle != null && (stickerItemModel = (StickerItemModel) bundle.getParcelable("extra_forward_text_sticker")) != null && (str = stickerItemModel.extra) != null && str.length() != 0 && (liveDataInvoke = t0().LIZJ.invoke(1560560)) != null) {
            liveDataInvoke.observe(this, new AObjectS351S0200000_17(this, stickerItemModel, 4));
        }
        boolean zQe = z0().Qe();
        s0(null);
        InfoStickerModel infoStickerModelInvoke = t0().LJ.invoke("");
        if (infoStickerModelInvoke != null && (list2 = infoStickerModelInvoke.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((StickerItemModel) obj).isTextSticker()) {
                    arrayList.add(obj);
                }
            }
            A0(null, arrayList);
        }
        InfoStickerModel infoStickerModelInvoke2 = t0().LJ.invoke("");
        if (infoStickerModelInvoke2 != null && (list = infoStickerModelInvoke2.stickers) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((StickerItemModel) obj2).isNeedRestoreTextTemplate()) {
                    arrayList2.add(obj2);
                }
            }
            CreationData creationData = this.h;
            if (creationData != null && (editorData = creationData.getEditorData()) != null && (packData = editorData.getPackData()) != null) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    B0(((InfiniPackData) it.next()).getUuid(), arrayList2);
                }
            }
        }
        z0().Wd0(zQe);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0158  */
    @Override // X.InterfaceC737380SpR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ol(java.lang.String r66) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent.ol(java.lang.String):void");
    }

    public final void s0(String str) {
        TextStickerData textStickerData;
        Bundle bundle = (Bundle) this.g.getValue();
        TextStickerData textStickerData2 = null;
        if (bundle != null) {
            textStickerData2 = (TextStickerData) bundle.getParcelable("text_sticker_data");
        }
        if (textStickerData2 != null) {
            InterfaceC734140SkD interfaceC734140SkDZ0 = z0();
            TextStickerModel textStickerModelLIZLLL = C734130SkC.LIZLLL(textStickerData2);
            textStickerModelLIZLLL.setScale(1.0f);
            interfaceC734140SkDZ0.lG(textStickerModelLIZLLL, str, AFLambdaS373S0000000_17.get$arr$(70));
        }
        Bundle bundle2 = (Bundle) this.g.getValue();
        if (bundle2 != null && (textStickerData = (TextStickerData) bundle2.getParcelable("default_sticker_text")) != null) {
            InterfaceC734140SkD interfaceC734140SkDZ02 = z0();
            TextStickerModel textStickerModelLIZLLL2 = C734130SkC.LIZLLL(textStickerData);
            textStickerModelLIZLLL2.setScale(1.0f);
            interfaceC734140SkDZ02.lG(textStickerModelLIZLLL2, str, AFLambdaS373S0000000_17.get$arr$(70));
        }
        if (!TextUtils.isEmpty(t0().LIZLLL.invoke())) {
            InfoStickerModel infoStickerModelInvoke = t0().LJ.invoke("");
            if (infoStickerModelInvoke != null && infoStickerModelInvoke.hasAnimTimestampSticker()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new TextStickerString(t0().LIZLLL.invoke()), new ArrayList());
            Pair pair = new Pair(t0().LIZLLL.invoke(), new ArrayList());
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new TextStickerTextWrap(linkedHashMap, pair, ((String) pair.getFirst()).length(), false, false));
            InterfaceC734140SkD interfaceC734140SkDZ03 = z0();
            TextStickerModel textStickerModel = new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag(), -1, false, 2, C744300T1l.LJIILLIIL(arrayListArrayListOf), 24.0f, "default", 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
            C734130SkC.LIZIZ(textStickerModel);
            interfaceC734140SkDZ03.lG(textStickerModel, str, AFLambdaS373S0000000_17.get$arr$(88));
        }
    }

    @Override // X.InterfaceC737380SpR
    public final void c6(String str, List textTemplateParams) {
        Intrinsics.checkNotNullParameter(textTemplateParams, "textTemplateParams");
        B0(str, textTemplateParams);
    }

    @Override // X.InterfaceC737380SpR
    public final void ON0(String packUuid, List<? extends StickerItemModel> textStickers) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(textStickers, "textStickers");
        if (textStickers.isEmpty()) {
            s0(packUuid);
        } else {
            mT(packUuid, textStickers);
        }
    }

    public TextStickerRestoreComponent(Function1 configBuilder, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        this.a = diContainer;
        this.b = configBuilder;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC734140SkD.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC734300SkT.class);
        this.e = C680170QfM.LIZIZ(diContainer, IEditPageEventsDelegate.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 314));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 315));
        this.h = (CreationData) diContainer.LJIILIIL(null, CreationData.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 318));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 319));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 317));
        this.f12837m = "TextStickerRestoreComponent";
        this.n = this;
    }

    @Override // X.InterfaceC737380SpR
    public final void mT(String packUuid, List<? extends StickerItemModel> textStickers) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(textStickers, "textStickers");
        ArrayList arrayList = new ArrayList();
        for (Object obj : textStickers) {
            StickerItemModel stickerItemModel = (StickerItemModel) obj;
            if (stickerItemModel.isTextSticker() || stickerItemModel.type == 31) {
                arrayList.add(obj);
            }
        }
        A0(packUuid, arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : textStickers) {
            if (((StickerItemModel) obj2).isNeedRestoreTextTemplate()) {
                arrayList2.add(obj2);
            }
        }
        B0(packUuid, arrayList2);
    }

    @Override // X.InterfaceC737380SpR
    public final void V11(final String str, List stickers) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        final C733920Sjr c733920SjrLIZ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        EditStickerAdaptApi editStickerAdaptApiX0 = x0();
        if (editStickerAdaptApiX0 != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiX0.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (c733920SjrLIZ = interfaceC733950SjuXw0.LIZ()) != null) {
            Iterator it = stickers.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                String str2 = stickerItemModel.extra;
                if (str2 != null && str2.length() != 0) {
                    try {
                        objCreateFailure = (TextTemplateStickerModel) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, TextTemplateStickerModel.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex8.res3.tex13", "autoAddTextTemplate", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    final TextTemplateStickerModel textTemplateStickerModel = (TextTemplateStickerModel) objCreateFailure;
                    if (textTemplateStickerModel != null) {
                        String effectID = textTemplateStickerModel.getEffectID();
                        if (effectID.length() != 0) {
                            ((TextTemplateEffectHelper) this.j.getValue()).LJ(effectID, null, new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent$autoAddTextTemplate$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:11:0x00ba  */
                                @Override // kotlin.jvm.functions.Function4
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.effectmanager.effect.model.Effect r32, java.lang.String r33, java.util.List<java.lang.String> r34, java.util.List<java.lang.String> r35) {
                                    /*
                                        Method dump skipped, instructions count: 1128
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent$autoAddTextTemplate$1$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public final void A0(String str, List list) {
        Pair<Integer, Integer> pairU0;
        InfiniPreviewMode previewMode;
        int canvasHeightOnSurface;
        InfiniPreviewMode previewMode2;
        int i;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732900SiD editor;
        Object objCreateFailure;
        TextStickerModel textStickerModelLIZLLL;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringExtKt.isNotNullOrEmpty(((StickerItemModel) obj).extra)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            try {
                objCreateFailure = (TextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, TextStickerData.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex8.res3.tex13", "res7testifdract3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            TextStickerData textStickerData = (TextStickerData) objCreateFailure;
            if (textStickerData != null) {
                textStickerModelLIZLLL = C734130SkC.LIZLLL(textStickerData);
                int i2 = stickerItemModel.type;
                if (i2 == 31) {
                    textStickerModelLIZLLL.setTextStickerType(Integer.valueOf(i2));
                }
                textStickerModelLIZLLL.setEnablePan(stickerItemModel.enablePan);
                textStickerModelLIZLLL.setEnableRotate(stickerItemModel.enableRotate);
                textStickerModelLIZLLL.setEnableScale(stickerItemModel.enableScale);
                textStickerModelLIZLLL.setCreateTimeStamp(stickerItemModel.createTimeStamp);
                textStickerModelLIZLLL.setTimeRangeType(stickerItemModel.timeRangeType);
                textStickerModelLIZLLL.setHasEditTime(stickerItemModel.hasEditTime);
                textStickerModelLIZLLL.setNeedBoarderLine(stickerItemModel.needBoarderLine);
                if (CreationReviewerExtKt.Z(this.h)) {
                    textStickerModelLIZLLL.setDisallowAllInteraction(true);
                }
                textStickerModelLIZLLL.setNeedBoarderLine(stickerItemModel.needBoarderLine);
            } else {
                textStickerModelLIZLLL = null;
            }
            arrayList2.add(textStickerModelLIZLLL);
        }
        List<TextStickerModel> list2 = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.filterNotNull(arrayList2));
        EditStickerAdaptApi editStickerAdaptApiX0 = x0();
        if (editStickerAdaptApiX0 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiX0.jy()) != null && (editor = iEditPageEventsDelegateJy.getEditor()) != null) {
            editor.LJ(SequencesKt___SequencesKt.toHashSet(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(list2), AFLambdaS373S0000000_17.get$arr$(89))), AFLambdaS353S0000000_1.get$arr$(426))), str);
        }
        for (TextStickerModel textStickerModel : list2) {
            EditStickerAdaptApi editStickerAdaptApiX02 = x0();
            if (editStickerAdaptApiX02 != null && str != null && editStickerAdaptApiX02.jy().LJIIJJI().Wd() && editStickerAdaptApiX02.jy().LIZLLL().LJLJJLL()) {
                if (C0S4R.LIZ()) {
                    pairU0 = u0();
                } else {
                    C736350Snm c736350Snm = C736350Snm.LIZ;
                    InterfaceC732660Shp editStickerServiceApi = editStickerAdaptApiX02.hf0().getEditStickerServiceApi();
                    Intrinsics.checkNotNull(editStickerServiceApi);
                    StickerContainer container = editStickerServiceApi.Xw0().getContainer();
                    c736350Snm.getClass();
                    Integer numValueOf = Integer.valueOf(C736350Snm.LJIIJJI(container));
                    InterfaceC732660Shp editStickerServiceApi2 = editStickerAdaptApiX02.hf0().getEditStickerServiceApi();
                    Intrinsics.checkNotNull(editStickerServiceApi2);
                    pairU0 = TuplesKt.to(numValueOf, Integer.valueOf(C736350Snm.LJII(editStickerServiceApi2.Xw0().getContainer())));
                }
                int iIntValue = pairU0.getFirst().intValue();
                int iIntValue2 = pairU0.getSecond().intValue();
                PreviewRenderInfo previewRenderInfoRd = editStickerAdaptApiX02.jy().LJIIJJI().Rd(str);
                if (previewRenderInfoRd != null) {
                    previewMode = previewRenderInfoRd.getPreviewMode();
                } else {
                    previewMode = null;
                }
                InfiniPreviewMode.FILL fill = InfiniPreviewMode.FILL.INSTANCE;
                int i3 = 0;
                if (Intrinsics.areEqual(previewMode, fill)) {
                    C736460Snx c736460SnxJd = editStickerAdaptApiX02.jy().LJIIJJI().Jd(IPreviewApiDelegate.WindowSizeStrategy.NOTE);
                    if (c736460SnxJd != null) {
                        i = c736460SnxJd.LIZLLL;
                    } else {
                        i = 0;
                    }
                    float f = (iIntValue2 * 9.0f) / 16;
                    float f2 = iIntValue;
                    float f3 = (int) ((i * 9.0f) / 16.0f);
                    textStickerModel.setNormalizedCenterX((((((textStickerModel.getNormalizedCenterX() * f2) - ((iIntValue - r5) / 2)) / f3) * f) - ((f - f2) / 2)) / f2);
                    textStickerModel.setScale(textStickerModel.getScale() * (f / f3));
                }
                PreviewRenderInfo previewRenderInfoRd2 = editStickerAdaptApiX02.jy().LJIIJJI().Rd(str);
                if (previewRenderInfoRd2 != null) {
                    canvasHeightOnSurface = previewRenderInfoRd2.getCanvasHeightOnSurface();
                } else {
                    canvasHeightOnSurface = 0;
                }
                PreviewRenderInfo previewRenderInfoRd3 = editStickerAdaptApiX02.jy().LJIIJJI().Rd(str);
                if (previewRenderInfoRd3 != null) {
                    previewMode2 = previewRenderInfoRd3.getPreviewMode();
                } else {
                    previewMode2 = null;
                }
                if (!Intrinsics.areEqual(previewMode2, fill)) {
                    C736460Snx c736460SnxJd2 = editStickerAdaptApiX02.jy().LJIIJJI().Jd(IPreviewApiDelegate.WindowSizeStrategy.NOTE);
                    if (c736460SnxJd2 != null) {
                        i3 = c736460SnxJd2.LIZLLL;
                    }
                    canvasHeightOnSurface = i3;
                }
                if (!C0S4R.LIZ()) {
                    textStickerModel.setNormalizedCenterY(((textStickerModel.getNormalizedCenterY() * canvasHeightOnSurface) + ((iIntValue2 - canvasHeightOnSurface) / 2)) / iIntValue2);
                }
            }
            tE0(textStickerModel, str, AFLambdaS373S0000000_17.get$arr$(90));
        }
        if (!list.isEmpty()) {
            t0().LIZ.invoke(str, 99);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B0(java.lang.String r20, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent.B0(java.lang.String, java.util.List):void");
    }

    @Override // X.InterfaceC737380SpR
    public final void tE0(TextStickerModel textStickerModel, String str, Function1<? super C733290Siq, C733290Siq> config) {
        Intrinsics.checkNotNullParameter(textStickerModel, "textStickerModel");
        Intrinsics.checkNotNullParameter(config, "config");
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model centerX:");
        sb.append(textStickerModel.getCenterX());
        sb.append(" centerY:");
        sb.append(textStickerModel.getCenterY());
        sb.append(" fontSize:");
        sb.append(textStickerModel.getFontSize());
        sb.append(" fontType:");
        sb.append(textStickerModel.getFontType());
        c743850Szs.LJIILLIIL("TextStickerRestore", "restoreTextSticker", StringBuilderCache.release(sb));
        if (textStickerModel.getUseVERender()) {
            z0().Xa0(textStickerModel);
        } else {
            z0().lG(textStickerModel, str, config);
        }
    }
}
