package com.ss.android.ugc.aweme.tools.infini.subtitle;

import X.C680150QfK;
import X.C680170QfM;
import X.C717730Ryq;
import X.C732290ShE;
import X.C733590SjK;
import X.C733600SjL;
import X.C733610SjM;
import X.C733620SjN;
import X.C733960Sjv;
import X.C734050Sk4;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC719600S4l;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC741680SwN;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSubtitlesStickerComponent extends LogicComponent<InterfaceC719600S4l> implements InterfaceC719600S4l, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSubtitlesStickerComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final EditStickerAdaptApi B0() {
        return (EditStickerAdaptApi) this.c.getValue(this, d[1]);
    }

    public final InfiniWindowsPreviewApi D0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, d[0]);
    }

    public final void F0() {
        InterfaceC734140SkD textStickerApi;
        C733610SjM c733610SjMZ0 = z0();
        if (c733610SjMZ0 != null && (textStickerApi = B0().hf0().getTextStickerApi()) != null) {
            textStickerApi.o71(c733610SjMZ0, 0);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSubtitlesStickerComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSubtitlesStickerComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final C733610SjM z0() {
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJJIIJZLJL;
        InterfaceC732660Shp editStickerServiceApi = B0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (listLJJIIJZLJL = interfaceC733950SjuXw0.LJJIIJZLJL(23)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJIIJZLJL) {
                if (obj instanceof C733610SjM) {
                    arrayList.add(obj);
                }
            }
            return (C733610SjM) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }
        return null;
    }

    public final List<C733600SjL> x0() {
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJJIIJZLJL;
        InterfaceC732660Shp editStickerServiceApi = B0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (listLJJIIJZLJL = interfaceC733950SjuXw0.LJJIIJZLJL(23)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJIIJZLJL) {
                if (obj instanceof C733600SjL) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (C733590SjK.LIZJ(((C733600SjL) next).L.LIZIZ)) {
                    arrayList2.add(next);
                }
            }
            return arrayList2;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[PHI: r3 r4 r5 r6
      0x0039: PHI (r3v9 java.lang.Integer) = (r3v3 java.lang.Integer), (r3v10 java.lang.Integer) binds: [B:51:0x0076, B:23:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r4v8 java.lang.Integer) = (r4v2 java.lang.Integer), (r4v9 java.lang.Integer) binds: [B:51:0x0076, B:23:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r5v7 java.lang.String) = (r5v1 java.lang.String), (r5v8 java.lang.String) binds: [B:51:0x0076, B:23:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r6v6 java.lang.String) = (r6v0 java.lang.String), (r6v7 java.lang.String) binds: [B:51:0x0076, B:23:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0055 A[PHI: r3 r4 r5 r6 r7 r8
      0x0055: PHI (r3v7 java.lang.Integer) = (r3v5 java.lang.Integer), (r3v8 java.lang.Integer) binds: [B:57:0x007e, B:33:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r4v6 java.lang.Integer) = (r4v4 java.lang.Integer), (r4v7 java.lang.Integer) binds: [B:57:0x007e, B:33:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r5v5 java.lang.String) = (r5v3 java.lang.String), (r5v6 java.lang.String) binds: [B:57:0x007e, B:33:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r6v4 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:57:0x007e, B:33:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:57:0x007e, B:33:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r8v2 java.lang.Float) = (r8v0 java.lang.Float), (r8v3 java.lang.Float) binds: [B:57:0x007e, B:33:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006d A[PHI: r3
      0x006d: PHI (r3v1 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v12 java.lang.Integer), (r3v12 java.lang.Integer) binds: [B:42:0x006a, B:10:0x0017, B:12:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0071 A[PHI: r3 r4
      0x0071: PHI (r3v2 java.lang.Integer) = (r3v1 java.lang.Integer), (r3v11 java.lang.Integer), (r3v11 java.lang.Integer) binds: [B:45:0x006e, B:15:0x0023, B:17:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r4v1 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v10 java.lang.Integer), (r4v10 java.lang.Integer) binds: [B:45:0x006e, B:15:0x0023, B:17:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0075 A[PHI: r3 r4 r5
      0x0075: PHI (r3v3 java.lang.Integer) = (r3v2 java.lang.Integer), (r3v10 java.lang.Integer), (r3v10 java.lang.Integer) binds: [B:48:0x0072, B:20:0x002f, B:22:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r4v2 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v9 java.lang.Integer), (r4v9 java.lang.Integer) binds: [B:48:0x0072, B:20:0x002f, B:22:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v8 java.lang.String), (r5v8 java.lang.String) binds: [B:48:0x0072, B:20:0x002f, B:22:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0079 A[PHI: r3 r4 r5 r6
      0x0079: PHI (r3v4 java.lang.Integer) = (r3v3 java.lang.Integer), (r3v9 java.lang.Integer), (r3v9 java.lang.Integer) binds: [B:51:0x0076, B:25:0x003b, B:27:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0079: PHI (r4v3 java.lang.Integer) = (r4v2 java.lang.Integer), (r4v8 java.lang.Integer), (r4v8 java.lang.Integer) binds: [B:51:0x0076, B:25:0x003b, B:27:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0079: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v7 java.lang.String), (r5v7 java.lang.String) binds: [B:51:0x0076, B:25:0x003b, B:27:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0079: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v6 java.lang.String), (r6v6 java.lang.String) binds: [B:51:0x0076, B:25:0x003b, B:27:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007d A[PHI: r3 r4 r5 r6 r7
      0x007d: PHI (r3v5 java.lang.Integer) = (r3v4 java.lang.Integer), (r3v8 java.lang.Integer), (r3v8 java.lang.Integer) binds: [B:54:0x007a, B:30:0x0047, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r4v4 java.lang.Integer) = (r4v3 java.lang.Integer), (r4v7 java.lang.Integer), (r4v7 java.lang.Integer) binds: [B:54:0x007a, B:30:0x0047, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String), (r5v6 java.lang.String) binds: [B:54:0x007a, B:30:0x0047, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String), (r6v5 java.lang.String) binds: [B:54:0x007a, B:30:0x0047, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String), (r7v4 java.lang.String) binds: [B:54:0x007a, B:30:0x0047, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C734060Sk5 A0() {
        /*
            r10 = this;
            X.0SjM r1 = r10.z0()
            X.0Sk5 r2 = new X.0Sk5
            r9 = 0
            if (r1 == 0) goto L69
            X.0ShE r0 = r1.L
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L69
            java.lang.Integer r3 = r0.getTextColor()
        L15:
            X.0ShE r0 = r1.L
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L6d
            java.lang.Integer r4 = r0.getTextMode()
        L21:
            X.0ShE r0 = r1.L
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L71
            java.lang.String r5 = r0.getFontType()
        L2d:
            X.0ShE r0 = r1.L
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L75
            java.lang.String r6 = r0.getSubtitlesId()
        L39:
            X.0ShE r0 = r1.L
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L79
            java.lang.String r7 = r0.getSubtitlesTemplateId()
        L45:
            X.0ShE r0 = r1.L
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L7d
            float r0 = r0.getOffsetX()
            java.lang.Float r8 = java.lang.Float.valueOf(r0)
        L55:
            X.0ShE r0 = r1.L
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L65
            float r0 = r0.getOffsetY()
            java.lang.Float r9 = java.lang.Float.valueOf(r0)
        L65:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
        L69:
            r3 = r9
            if (r1 == 0) goto L6d
            goto L15
        L6d:
            r4 = r9
            if (r1 == 0) goto L71
            goto L21
        L71:
            r5 = r9
            if (r1 == 0) goto L75
            goto L2d
        L75:
            r6 = r9
            if (r1 == 0) goto L79
            goto L39
        L79:
            r7 = r9
            if (r1 == 0) goto L7d
            goto L45
        L7d:
            r8 = r9
            if (r1 == 0) goto L65
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent.A0():X.0Sk5");
    }

    public InfiniSubtitlesStickerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
    }

    public final void I0(UtteranceWithWords subtitles) {
        Object next;
        InterfaceC734140SkD textStickerApi;
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        C733610SjM c733610SjMZ0 = z0();
        if (c733610SjMZ0 != null) {
            String stickerUUID = subtitles.getStickerUUID();
            Iterator<T> it = c733610SjMZ0.V0.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C732290ShE) next).LIZIZ.getUuid(), stickerUUID)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C732290ShE c732290ShE = (C732290ShE) next;
            if (c732290ShE != null && (textStickerApi = B0().hf0().getTextStickerApi()) != null) {
                textStickerApi.r61(c732290ShE, c733610SjMZ0);
            }
        }
    }

    @Override // X.InterfaceC719600S4l
    public final void jc(String slotId) {
        C733600SjL c733600SjL;
        C732290ShE c732290ShELLILL;
        String currentSlotsType;
        String currentLanguage;
        String originalLanguage;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        ArrayList<UtteranceWithWords> subtitleList;
        InfiniSubtitlesTemplateData subtitlesTemplate2;
        ArrayList<UtteranceWithWords> subtitleList2;
        UtteranceWithWords next;
        LanguageData languageData;
        LanguageData languageData2;
        List<C733600SjL> listTG;
        Object next2;
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        InterfaceC734140SkD textStickerApi = B0().hf0().getTextStickerApi();
        UtteranceWithWords utteranceWithWords = null;
        if (textStickerApi != null && (listTG = textStickerApi.TG()) != null) {
            Iterator<T> it = listTG.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof C733610SjM) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            c733600SjL = (C733600SjL) next2;
        } else {
            c733600SjL = null;
        }
        C733610SjM c733610SjM = (C733610SjM) c733600SjL;
        if (c733610SjM == null || (c732290ShELLILL = c733610SjM.LLILL(slotId)) == null) {
            return;
        }
        InterfaceC734140SkD textStickerApi2 = B0().hf0().getTextStickerApi();
        if (textStickerApi2 != null) {
            textStickerApi2.r61(c732290ShELLILL, c733610SjM);
        }
        InfiniSubtitlesTemplateData subtitlesTemplate3 = D0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate3 != null) {
            currentSlotsType = subtitlesTemplate3.getCurrentSlotsType();
        } else {
            currentSlotsType = null;
        }
        InfiniSubtitlesTemplateData subtitlesTemplate4 = D0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate4 != null && (languageData2 = subtitlesTemplate4.getLanguageData(currentSlotsType)) != null) {
            currentLanguage = languageData2.getCurrentLanguage();
        } else {
            currentLanguage = null;
        }
        InfiniSubtitlesTemplateData subtitlesTemplate5 = D0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate5 != null && (languageData = subtitlesTemplate5.getLanguageData(currentSlotsType)) != null) {
            originalLanguage = languageData.getOriginalLanguage();
        } else {
            originalLanguage = null;
        }
        if (currentLanguage != null && (subtitlesTemplate2 = D0().r5().getData().getSubtitlesTemplate()) != null && (subtitleList2 = subtitlesTemplate2.getSubtitleList(currentSlotsType, currentLanguage)) != null) {
            Iterator<UtteranceWithWords> it2 = subtitleList2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(next.getStickerUUID(), c732290ShELLILL.LIZIZ.getUuid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            UtteranceWithWords utteranceWithWords2 = next;
            if (utteranceWithWords2 != null) {
                utteranceWithWords2.setVisible(false);
            }
        }
        if (originalLanguage != null && (subtitlesTemplate = D0().r5().getData().getSubtitlesTemplate()) != null && (subtitleList = subtitlesTemplate.getSubtitleList(currentSlotsType, originalLanguage)) != null) {
            Iterator<UtteranceWithWords> it3 = subtitleList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                UtteranceWithWords next3 = it3.next();
                if (Intrinsics.areEqual(next3.getStickerUUID(), c732290ShELLILL.LIZIZ.getUuid())) {
                    utteranceWithWords = next3;
                    break;
                }
            }
            UtteranceWithWords utteranceWithWords3 = utteranceWithWords;
            if (utteranceWithWords3 != null) {
                utteranceWithWords3.setVisible(false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0153, code lost:
    
        r3 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x015b, code lost:
    
        if (r3.hasNext() == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x015d, code lost:
    
        r2 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0170, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2.getStickerUUID(), r6.getUuid()) == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0172, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0174, code lost:
    
        if (r2 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0176, code lost:
    
        r2.setVisible(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0179, code lost:
    
        if (r8 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x017b, code lost:
    
        r3 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0183, code lost:
    
        if (r3.hasNext() == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0185, code lost:
    
        r2 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0198, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2.getStickerUUID(), r6.getUuid()) == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x019a, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x019b, code lost:
    
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x019d, code lost:
    
        if (r7 == null) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019f, code lost:
    
        r7.setVisible(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01a2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01a3, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01c6, code lost:
    
        if (r2 != null) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02bb  */
    @Override // X.InterfaceC719600S4l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xa(com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r23) {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent.xa(com.ss.android.ugc.aweme.editSticker.model.StickerItemModel):void");
    }

    public final void E0(C733600SjL sticker, Pair<Integer, Integer> surfaceViewSize) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        String str = sticker.j;
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        B0().jy().getEditor().LJI(textTemplateStickerModel.getUuid(), str, new ALambdaS95S0400000_17(this, (InfiniSubtitlesStickerComponent) textTemplateStickerModel, (TextTemplateStickerModel) surfaceViewSize, (Pair<Integer, Integer>) sticker, (C733600SjL) 17));
    }

    public final void t0(SubtitlesTemplateInfo templateInfo, List<UtteranceWithWords> list, Pair<Integer, Integer> surfaceViewSize) {
        boolean z;
        Intrinsics.checkNotNullParameter(templateInfo, "templateInfo");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int i = 0;
        for (UtteranceWithWords utteranceWithWords : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            UtteranceWithWords utteranceWithWords2 = utteranceWithWords;
            TextTemplateStickerModel textTemplateStickerModelLIZJ = C734050Sk4.LIZJ(utteranceWithWords2);
            textTemplateStickerModelLIZJ.setSubtitlesId(string);
            int canvasHeightOnSurface = D0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
            textTemplateStickerModelLIZJ.setCenterX(C733960Sjv.LIZJ(textTemplateStickerModelLIZJ.getOffsetX(), surfaceViewSize.getFirst().intValue(), true));
            textTemplateStickerModelLIZJ.setCenterY(C733960Sjv.LIZLLL(textTemplateStickerModelLIZJ.getOffsetY(), canvasHeightOnSurface, true));
            String resourceId = templateInfo.getEffect().getResourceId();
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            s0(resourceId, templateInfo, textTemplateStickerModelLIZJ, surfaceViewSize, z);
            utteranceWithWords2.setStickerUUID(textTemplateStickerModelLIZJ.getUuid());
            i = i2;
        }
    }

    public final void u0(SubtitlesTemplateInfo subtitlesTemplateInfo, List dataList, Pair surfaceViewSize) {
        String uuid;
        List<C732290ShE> list;
        List<C732290ShE> list2;
        ArrayList arrayList;
        Object next;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        C733610SjM c733610SjMZ0 = z0();
        InterfaceC741680SwN interfaceC741680SwNR5 = D0().r5();
        if (interfaceC741680SwNR5 == null || (data = interfaceC741680SwNR5.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        int i = 10;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((UtteranceWithWords) it.next()).getStickerUUID());
        }
        if (c733610SjMZ0 != null && (list2 = c733610SjMZ0.V0) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list2) {
                if (arrayList2.contains(((C732290ShE) obj).LIZIZ.getUuid())) {
                    arrayList3.add(obj);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                C732290ShE c732290ShE = (C732290ShE) it2.next();
                Iterator it3 = dataList.iterator();
                while (true) {
                    arrayList = null;
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (Intrinsics.areEqual(((UtteranceWithWords) next).getStickerUUID(), c732290ShE.LIZIZ.getUuid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                UtteranceWithWords utteranceWithWords = (UtteranceWithWords) next;
                if (utteranceWithWords != null) {
                    TextContent textContent = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) c732290ShE.LIZIZ.getTextList());
                    if (textContent != null) {
                        textContent.setValue(utteranceWithWords.getText());
                    }
                    InterfaceC732900SiD editor = B0().jy().getEditor();
                    String uuid2 = c732290ShE.LIZIZ.getUuid();
                    String text = utteranceWithWords.getText();
                    if (text == null) {
                        text = "";
                    }
                    ArrayList<Highlight> highlight = utteranceWithWords.getHighlight();
                    if (highlight != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(highlight, i));
                        Iterator<Highlight> it4 = highlight.iterator();
                        while (it4.hasNext()) {
                            Highlight next2 = it4.next();
                            arrayList.add(new Pair(Integer.valueOf(next2.getStartIndex()), Integer.valueOf(next2.getStartIndex() + next2.getLength())));
                        }
                    }
                    editor.LJIJJLI(utteranceWithWords.getStartTime(), utteranceWithWords.getEndTime(), uuid2, uuid, text, arrayList);
                }
                i = 10;
            }
        }
        if (subtitlesTemplateInfo != null && c733610SjMZ0 != null && (list = c733610SjMZ0.V0) != null) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, i));
            Iterator<T> it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList4.add(((C732290ShE) it5.next()).LIZIZ.getUuid());
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : dataList) {
                if (!arrayList4.contains(((UtteranceWithWords) obj2).getStickerUUID())) {
                    arrayList5.add(obj2);
                }
            }
            t0(subtitlesTemplateInfo, arrayList5, surfaceViewSize);
        }
    }

    @Override // X.InterfaceC719600S4l
    public final void Ai(int i, int i2, String str, String packUUID) {
        List<C732290ShE> list;
        List<StickerItemModel> list2;
        Object next;
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
        InfoStickerModel infoStickerModel = C717730Ryq.LIZIZ(D0(), packUUID).getData().getStickerData().getInfoStickerModel();
        Object obj = null;
        if (infoStickerModel != null && (list2 = infoStickerModel.stickers) != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((StickerItemModel) next).uuid, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            StickerItemModel stickerItemModel = (StickerItemModel) next;
            if (stickerItemModel != null) {
                stickerItemModel.startTime = i;
                stickerItemModel.endTime = i2;
            }
        }
        C733610SjM c733610SjMZ0 = z0();
        if (c733610SjMZ0 != null && (list = c733610SjMZ0.V0) != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                C732290ShE c732290ShE = (C732290ShE) next2;
                if (str != null && Intrinsics.areEqual(c732290ShE.LIZIZ.getUuid(), str)) {
                    obj = next2;
                    break;
                }
            }
            C732290ShE c732290ShE2 = (C732290ShE) obj;
            if (c732290ShE2 != null) {
                B0().jy().getEditor().LJLJJL(i, i2, c732290ShE2.LIZIZ.getUuid(), c733610SjMZ0.j);
                c732290ShE2.LIZIZ.setStartTime(i);
                c732290ShE2.LIZIZ.setEndTime(i2);
            }
        }
    }

    public final void s0(String templateId, SubtitlesTemplateInfo templateInfo, TextTemplateStickerModel model, Pair surfaceViewSize, boolean z) {
        String uuid;
        String unzipPath;
        int layer;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        NLEEditor nLEEditor;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(templateInfo, "templateInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        InterfaceC741680SwN interfaceC741680SwNR52 = D0().r5();
        String str = "";
        if (interfaceC741680SwNR52 == null || (data = interfaceC741680SwNR52.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        model.getDependResIDList().addAll(templateInfo.getResId());
        model.getDependResPathList().addAll(templateInfo.getResPath());
        Effect effect = templateInfo.getEffect();
        if (effect == null || (unzipPath = effect.getUnzipPath()) == null) {
            unzipPath = "";
        }
        model.setPath(unzipPath);
        model.setEffectID(templateInfo.getEffect().getEffectId());
        model.setSubtitlesTemplateId(templateId);
        model.setNeedExtraBoundingBoxPadding(Boolean.TRUE);
        InterfaceC732900SiD editor2 = B0().jy().getEditor();
        String path = model.getPath();
        if (path != null) {
            str = path;
        }
        List<String> dependResIDList = model.getDependResIDList();
        List<String> dependResPathList = model.getDependResPathList();
        float fLJIIIIZZ = C733960Sjv.LJIIIIZZ(model.getOffsetX());
        float fLJIIIZ = C733960Sjv.LJIIIZ(model.getOffsetY());
        Map<Integer, String> textMap = model.getTextMap();
        if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ()) {
            layer = C733620SjN.LIZ;
        } else {
            layer = model.getLayer();
        }
        model.setUuid(editor2.LJJIZ(str, dependResIDList, dependResPathList, fLJIIIIZZ, fLJIIIZ, textMap, layer, uuid, Float.valueOf(model.getScale()), Float.valueOf(model.getRotation()), Long.valueOf(model.getStartTime()), Long.valueOf(model.getEndTime()), model.getHighlightList(), templateInfo.getContentJson(), model.getSubtitlesId(), model.getSubtitlesTemplateId(), model.getTextColor(), null, null, null, null, null, null, ""));
        if (z && (interfaceC741680SwNR5 = D0().r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (nLEEditor = editor.LIZ) != null) {
            nLEEditor.LIZJ();
        }
        C733600SjL c733600SjLUn = null;
        if (C733590SjK.LIZ(model)) {
            InterfaceC734140SkD textStickerApi = B0().hf0().getTextStickerApi();
            if (textStickerApi != null) {
                c733600SjLUn = textStickerApi.g30(model, uuid, AFLambdaS373S0000000_17.get$arr$(72));
            }
        } else {
            InterfaceC734140SkD textStickerApi2 = B0().hf0().getTextStickerApi();
            if (textStickerApi2 != null) {
                c733600SjLUn = textStickerApi2.Un(model, uuid, AFLambdaS373S0000000_17.get$arr$(71));
            }
        }
        B0().jy().getEditor().LJI(model.getUuid(), uuid, new ALambdaS95S0400000_17(this, (InfiniSubtitlesStickerComponent) model, (TextTemplateStickerModel) surfaceViewSize, (Pair<Integer, Integer>) c733600SjLUn, (C733600SjL) 16));
    }
}
