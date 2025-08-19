package com.ss.android.ugc.aweme.sticker.text2.edit.adveditor;

import X.C0S4R;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C718060RzN;
import X.C728120SaV;
import X.C731290Sfc;
import X.C733560SjH;
import X.C733600SjL;
import X.C733610SjM;
import X.C733960Sjv;
import X.C734130SkC;
import X.C734390Skc;
import X.C734680Sl5;
import X.C734690Sl6;
import X.C734710Sl8;
import X.C734770SlE;
import X.C737200Sp9;
import X.C737340SpN;
import X.C738060SqX;
import X.C740220Su1;
import X.InterfaceC1882870yzK;
import X.InterfaceC2308151FGg;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC737250SpE;
import X.InterfaceC738070SqY;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.gamora.editor.v2.sticker.commerce.EditPageCommerceHelperKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.model.BaseStickerModel;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorTextStickerAbilityComponent extends LogicComponent<ADVEditorTextStickerAbilityApi> implements ADVEditorTextStickerAbilityApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C738060SqX f;
    public Map<String, TextStickerModel> g;
    public final String h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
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

    public final InterfaceC734140SkD B0() {
        return (InterfaceC734140SkD) this.c.getValue(this, i[1]);
    }

    public final EditStickerAdaptApi x0() {
        return (EditStickerAdaptApi) this.b.getValue(this, i[0]);
    }

    public final InterfaceC737250SpE z0() {
        return (InterfaceC737250SpE) this.d.getValue(this, i[2]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC733950Sju A0() {
        String str;
        C731290Sfc c731290Sfc;
        InterfaceC732660Shp editStickerServiceApi = x0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null) {
            Pair pair = (Pair) x0().Ak().getValue();
            if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
                str = "";
            }
            return editStickerServiceApi.M6(str);
        }
        return null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C689040Qtf<Boolean> c689040QtfLIZ;
        super.onCreate();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = x0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null && (c689040QtfLIZ = interfaceC738070SqYLJIIIIZZ.LIZ()) != null) {
            c689040QtfLIZ.observe(this, new AObjectS287S0100000_17(this, 43));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorTextStickerAbilityComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorTextStickerAbilityComponent.class, "textStickerApi", "getTextStickerApi()Lcom/ss/android/ugc/aweme/sticker/TextStickerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorTextStickerAbilityComponent.class, "readTextEffectApi", "getReadTextEffectApi()Lcom/ss/android/ugc/aweme/sticker/ReadTextEffectApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorTextStickerAbilityComponent.class, "pauseImageHelper", "getPauseImageHelper()Lcom/ss/android/ugc/aweme/sticker/text2/edit/ui/PauseImageHelper;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final Pair<Integer, Integer> PN() {
        Pair<Integer, Integer> pair;
        int iIntValue;
        int duration = x0().jy().LJIIJJI().getDuration();
        int playProgress = x0().jy().LJIIJJI().getPlayProgress();
        int i2 = duration - playProgress;
        if (i2 > 3000) {
            pair = TuplesKt.to(Integer.valueOf(playProgress), Integer.valueOf(playProgress + 3000));
        } else if (i2 >= 100) {
            pair = TuplesKt.to(Integer.valueOf(playProgress), Integer.valueOf(playProgress + i2));
        } else {
            pair = null;
        }
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calcNewStickerTimeRange: ");
        int iIntValue2 = -1;
        if (pair != null) {
            iIntValue = pair.getFirst().intValue();
        } else {
            iIntValue = -1;
        }
        sb.append(iIntValue);
        sb.append("ms->");
        if (pair != null) {
            iIntValue2 = pair.getSecond().intValue();
        }
        sb.append(iIntValue2);
        sb.append("ms");
        ToolsLogUtil.i(c718060RzN, "ADVEditorTextStickerAbilityComponent", StringBuilderCache.release(sb));
        return pair;
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final boolean He0(boolean z) {
        boolean zLJIILL;
        InterfaceC733950Sju interfaceC733950SjuA0 = A0();
        if (interfaceC733950SjuA0 != null) {
            zLJIILL = interfaceC733950SjuA0.LJIILL();
            if (!zLJIILL) {
            }
            return zLJIILL;
        }
        zLJIILL = false;
        if (z) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114e59, C2274291DtI.LJ(this));
        }
        return zLJIILL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final TextStickerModel Hs(String nleSlotId) {
        Intrinsics.checkNotNullParameter(nleSlotId, "nleSlotId");
        Map<String, TextStickerModel> map = this.g;
        if (map != null) {
            return map.get(nleSlotId);
        }
        return null;
    }

    public ADVEditorTextStickerAbilityComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC734140SkD.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC737250SpE.class);
        this.e = C680170QfM.LIZIZ(diContainer, C737340SpN.class);
        this.f = new C738060SqX();
        this.h = "ADVEditorTextStickerAbilityComponent";
    }

    public static TextStickerModel t0(TextStickerModel textStickerModel) {
        Object objCreateFailure;
        TextStickerData textStickerDataLIZJ = C734130SkC.LIZJ(textStickerModel);
        Gson gsonLJ = CukaieManifest.LJ();
        try {
            objCreateFailure = gsonLJ.fromJson(gsonLJ.toJson(textStickerDataLIZJ), TextStickerData.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex8.edi.adv3.adv4", "deecoptesti", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        TextStickerData textStickerData = (TextStickerData) objCreateFailure;
        if (textStickerData == null) {
            return null;
        }
        return C734130SkC.LIZLLL(textStickerData);
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final void fD0(TextStickerModel model) {
        Map<String, TextStickerModel> map;
        String stickerNleUuid;
        TextStickerModel textStickerModelT0;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = x0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ == null || !interfaceC738070SqYLJIIIIZZ.LIZIZ() || model.isPlaceholder() || (map = this.g) == null || (stickerNleUuid = model.getStickerNleUuid()) == null || (textStickerModelT0 = t0(model)) == null) {
            return;
        }
        map.put(stickerNleUuid, textStickerModelT0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C733600SjL s0(TextTemplateStickerModel model) {
        InterfaceC734140SkD interfaceC734140SkDB0;
        String str;
        C731290Sfc c731290Sfc;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!He0(true) || (interfaceC734140SkDB0 = B0()) == null) {
            return null;
        }
        Pair pair = (Pair) x0().Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        return interfaceC734140SkDB0.Un(model, str, new ALambdaS490S0200000_17(this, model, 106));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final TextStickerV2 qQ0(TextStickerModel textStickerModel) {
        InterfaceC734140SkD interfaceC734140SkDB0;
        String str;
        C731290Sfc c731290Sfc;
        Intrinsics.checkNotNullParameter(textStickerModel, "textStickerModel");
        if (!He0(true) || (interfaceC734140SkDB0 = B0()) == null) {
            return null;
        }
        Pair pair = (Pair) x0().Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        TextStickerV2 textStickerV2LG = interfaceC734140SkDB0.lG(textStickerModel, str, new ALambdaS490S0200000_17(this, textStickerModel, 105));
        interfaceC734140SkDB0.yI0(textStickerV2LG);
        return textStickerV2LG;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0086 A[PHI: r6
      0x0086: PHI (r6v7 java.lang.String) = (r6v4 java.lang.String), (r6v8 java.lang.String) binds: [B:26:0x0067, B:22:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e A[PHI: r3 r5
      0x009e: PHI (r3v2 java.util.List<java.lang.String>) = (r3v0 java.util.List<java.lang.String>), (r3v3 java.util.List<java.lang.String>) binds: [B:11:0x0017, B:9:0x0011] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r5v3 com.ss.android.ugc.tools.sticker.text.TextStickerModel) = 
      (r5v1 com.ss.android.ugc.tools.sticker.text.TextStickerModel)
      (r5v4 com.ss.android.ugc.tools.sticker.text.TextStickerModel)
     binds: [B:11:0x0017, B:9:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C734680Sl5 ha0(com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r8) {
        /*
            r7 = this;
            r5 = 0
            if (r8 == 0) goto L13
            X.0SFP r0 = r8.LLIILII()
            if (r0 == 0) goto L13
            com.ss.android.ugc.tools.sticker.text.TextStickerModel r5 = r0.LIZIZ
            if (r5 == 0) goto L13
            java.util.List r3 = r5.getTextList()
            if (r3 != 0) goto L9e
        L13:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            if (r5 != 0) goto L9e
            X.0SqX r0 = r7.f
            int r0 = r0.LIZJ()
        L1f:
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r6 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.getFillMode(r0)
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_NONE
            if (r6 != r0) goto L29
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r6 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.MODE_TEXT_COLOR
        L29:
            java.lang.String r0 = "let(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            if (r5 == 0) goto L8c
            int r1 = r5.getTextColor()
            int r0 = r5.getAlignMode()
        L38:
            X.0Skc r4 = new X.0Skc
            r4.<init>(r6, r1, r0)
            r2 = 0
            if (r5 == 0) goto L46
            java.lang.String r6 = r5.getFontType()
            if (r6 != 0) goto L86
        L46:
            X.0SqX r0 = r7.f
            com.bytedance.keva.Keva r6 = r0.LIZ
            java.lang.String r0 = "last_selected_font_type_edit"
            java.lang.String r1 = "default"
            java.lang.String r6 = r6.getString(r0, r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            r0 = r0 ^ 1
            if (r0 != 0) goto L67
            X.0T36 r0 = X.C0T36.LJIIIIZZ()
            java.lang.String r6 = r0.LIZLLL(r2)
        L67:
            if (r5 != 0) goto L86
            int r0 = X.C740940SvB.LIZ
        L6b:
            X.0Sl6 r1 = new X.0Sl6
            r1.<init>(r6, r0)
            if (r8 == 0) goto L80
            X.0SFP r0 = r8.LLIILII()
            if (r0 == 0) goto L80
            com.ss.android.ugc.tools.sticker.text.TextStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L80
            boolean r2 = r0.isPlaceholder()
        L80:
            X.0Sl5 r0 = new X.0Sl5
            r0.<init>(r3, r4, r1, r2)
            return r0
        L86:
            float r0 = r5.getFontSize()
            int r0 = (int) r0
            goto L6b
        L8c:
            X.0SqX r0 = r7.f
            com.bytedance.keva.Keva r2 = r0.LIZ
            java.lang.String r1 = "last_selected_font_color_edit"
            r0 = -1
            int r1 = r2.getInt(r1, r0)
            X.0SqX r0 = r7.f
            int r0 = r0.LIZIZ()
            goto L38
        L9e:
            int r0 = r5.getTextMode()
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerAbilityComponent.ha0(com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2):X.0Sl5");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Float, Float> u0(BaseStickerModel baseStickerModel) {
        StickerContainer container;
        float fLIZIZ;
        C734710Sl8 c734710Sl8LJJIIZI;
        C731290Sfc c731290Sfc;
        String str;
        String str2;
        C734710Sl8 c734710Sl8LJJIIZI2;
        C731290Sfc c731290Sfc2;
        float fLJ = 0.5f;
        String str3 = "";
        StickerContainer container2 = null;
        if (C0S4R.LIZ()) {
            EditStickerAdaptApi editStickerAdaptApiX0 = x0();
            Pair pair = (Pair) x0().Ak().getValue();
            if (pair == null || (c731290Sfc2 = (C731290Sfc) pair.getFirst()) == null || (str2 = c731290Sfc2.LIZJ) == null) {
                str2 = "";
            }
            InterfaceC733950Sju interfaceC733950SjuM6 = editStickerAdaptApiX0.M6(str2);
            if (interfaceC733950SjuM6 != null && (c734710Sl8LJJIIZI2 = interfaceC733950SjuM6.LJJIIZI()) != null) {
                fLIZIZ = c734710Sl8LJJIIZI2.LJIILL(baseStickerModel.getCenterX());
            } else {
                fLIZIZ = 0.5f;
            }
        } else {
            float centerX = baseStickerModel.getCenterX();
            InterfaceC733950Sju interfaceC733950SjuA0 = A0();
            if (interfaceC733950SjuA0 != null) {
                container = interfaceC733950SjuA0.getContainer();
            } else {
                container = null;
            }
            fLIZIZ = C734770SlE.LIZIZ(centerX, container);
        }
        if (C0S4R.LIZ()) {
            EditStickerAdaptApi editStickerAdaptApiX02 = x0();
            Pair pair2 = (Pair) x0().Ak().getValue();
            if (pair2 != null && (c731290Sfc = (C731290Sfc) pair2.getFirst()) != null && (str = c731290Sfc.LIZJ) != null) {
                str3 = str;
            }
            InterfaceC733950Sju interfaceC733950SjuM62 = editStickerAdaptApiX02.M6(str3);
            if (interfaceC733950SjuM62 != null && (c734710Sl8LJJIIZI = interfaceC733950SjuM62.LJJIIZI()) != null) {
                fLJ = c734710Sl8LJJIIZI.LJIILIIL(baseStickerModel.getCenterY());
            }
        } else {
            float centerY = baseStickerModel.getCenterY();
            InterfaceC733950Sju interfaceC733950SjuA02 = A0();
            if (interfaceC733950SjuA02 != null) {
                container2 = interfaceC733950SjuA02.getContainer();
            }
            fLJ = C734770SlE.LJ(centerY, container2);
        }
        return TuplesKt.to(Float.valueOf(fLIZIZ), Float.valueOf(fLJ));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014a  */
    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void OE0(X.InterfaceC738050SqW r23) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerAbilityComponent.OE0(X.0SqW):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01bd A[PHI: r6
      0x01bd: PHI (r6v4 ??) = (r6v3 ??), (r6v6 ??) binds: [B:146:0x01bd, B:93:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[PHI: r5 r7
      0x0058: PHI (r5v2 com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel) = 
      (r5v1 com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel)
      (r5v9 com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel)
     binds: [B:19:0x0055, B:12:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r7v1 java.util.List) = (r7v0 java.util.List), (r7v3 java.util.List) binds: [B:19:0x0055, B:12:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088 A[PHI: r11 r12
      0x0088: PHI (r11v3 int) = (r11v0 int), (r11v4 int) binds: [B:47:0x00ba, B:33:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r12v4 int) = (r12v1 int), (r12v5 int) binds: [B:47:0x00ba, B:33:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[PHI: r11 r12
      0x008e: PHI (r11v2 int) = (r11v0 int), (r11v3 int) binds: [B:47:0x00ba, B:35:0x008c] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r12v3 int) = (r12v1 int), (r12v4 int) binds: [B:47:0x00ba, B:35:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9 A[PHI: r12
      0x00b9: PHI (r12v1 int) = (r12v0 int), (r12v5 int), (r12v5 int) binds: [B:44:0x00b6, B:30:0x0076, B:32:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017a  */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0Sl4] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C734670Sl4 Li1(X.C733600SjL r21) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerAbilityComponent.Li1(X.0SjL):X.0Sl4");
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final void Qp(TextStickerV2 sticker, final C737200Sp9 c737200Sp9) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC737250SpE interfaceC737250SpEZ0 = z0();
        if (interfaceC737250SpEZ0 != null) {
            interfaceC737250SpEZ0.ef0(sticker, true, true, true, new InterfaceC2308151FGg() { // from class: X.0Skj
                @Override // X.InterfaceC2308151FGg
                public final void onCancel() {
                    InterfaceC734470Skk interfaceC734470Skk = c737200Sp9;
                    if (interfaceC734470Skk != null) {
                        interfaceC734470Skk.onCancel();
                    }
                }

                @Override // X.InterfaceC2308151FGg
                public final void onFail() {
                    InterfaceC734470Skk interfaceC734470Skk = c737200Sp9;
                    if (interfaceC734470Skk != null) {
                        interfaceC734470Skk.onFail();
                    }
                }

                @Override // X.InterfaceC2308151FGg
                public final void onSuccess() {
                    InterfaceC734470Skk interfaceC734470Skk = c737200Sp9;
                    if (interfaceC734470Skk != null) {
                        interfaceC734470Skk.onSuccess();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final void pj(ADVEditorTextStickerAbilityApi.RemoveStickerFrom from, C733600SjL sticker) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC734140SkD interfaceC734140SkDB0 = B0();
        if (interfaceC734140SkDB0 == null) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            EditPageCommerceHelperKt.LIZIZ(fragmentActivity, C733560SjH.LIZ(sticker.S.getReadTextList()));
        }
        if (sticker instanceof C733610SjM) {
            interfaceC734140SkDB0.r61(sticker.L, (C733610SjM) sticker);
        } else {
            interfaceC734140SkDB0.o71(sticker, from.getFromCode());
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final TextStickerV2 Y71(ADVEditorTextStickerAbilityApi.CopyStickerFrom from, TextStickerV2 sticker) {
        TextStickerModel textStickerModelT0;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!He0(true) || (textStickerModelT0 = t0(sticker.LLIILII().LIZIZ)) == null) {
            return null;
        }
        textStickerModelT0.setStickerNleUuid(null);
        textStickerModelT0.setHasReadTextAudio(false);
        textStickerModelT0.setAudioTrackIndex(-1);
        textStickerModelT0.setNleAudioTrackUuid("");
        textStickerModelT0.setAudioTrackDuration(0);
        textStickerModelT0.setAudioTrackFilePath(null);
        textStickerModelT0.setAudioText(null);
        textStickerModelT0.setAudioPathList(new ArrayList());
        textStickerModelT0.setSpeakerID(null);
        TextStickerV2 textStickerV2QQ0 = qQ0(textStickerModelT0);
        VideoEditPageMobHelper.LJJ(x0().jy().LIZLLL(), from);
        return textStickerV2QQ0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final TextStickerV2 ap0(TextStickerV2 updateSticker, C734680Sl5 editorData) {
        Intrinsics.checkNotNullParameter(updateSticker, "updateSticker");
        Intrinsics.checkNotNullParameter(editorData, "editorData");
        InterfaceC734140SkD interfaceC734140SkDB0 = B0();
        if (interfaceC734140SkDB0 == null) {
            return updateSticker;
        }
        TextStickerModel textStickerModel = updateSticker.LLIILII().LIZIZ;
        textStickerModel.setTextMode(editorData.LIZIZ.LIZ.getFlag());
        textStickerModel.setTextColor(editorData.LIZIZ.LIZIZ);
        textStickerModel.setFontType(editorData.LIZJ.LIZ);
        textStickerModel.setFontSize(editorData.LIZJ.LIZIZ);
        textStickerModel.setAlignMode(editorData.LIZIZ.LIZJ);
        textStickerModel.setTextList(editorData.LIZ);
        textStickerModel.setAlpha(editorData.LIZIZ.LIZLLL);
        textStickerModel.setPlaceholder(editorData.LIZLLL);
        textStickerModel.setUseDefaultFontBackup(true);
        C734130SkC.LIZIZ(textStickerModel);
        interfaceC734140SkDB0.Bg(updateSticker);
        if (updateSticker.F) {
            interfaceC734140SkDB0.yI0(updateSticker);
        }
        interfaceC734140SkDB0.mI(updateSticker, true);
        interfaceC734140SkDB0.t11(updateSticker, true);
        return updateSticker;
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final TextStickerV2 gd1(TextStickerV2 updateSticker, Function1 nleExtraGet) {
        Intrinsics.checkNotNullParameter(updateSticker, "updateSticker");
        Intrinsics.checkNotNullParameter(nleExtraGet, "nleExtraGet");
        InterfaceC734140SkD interfaceC734140SkDB0 = B0();
        if (interfaceC734140SkDB0 == null) {
            return updateSticker;
        }
        for (ITextStickerNLEExtraAdapter iTextStickerNLEExtraAdapter : C728120SaV.LIZ()) {
            try {
                iTextStickerNLEExtraAdapter.LIZ(updateSticker, (String) nleExtraGet.invoke(iTextStickerNLEExtraAdapter.LIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex30", "ext4testi", "java/lang/Exception", ProfileManager.VERSION);
                if (e instanceof ITextStickerNLEExtraAdapter.Break) {
                    break;
                }
            }
        }
        TextStickerModel textStickerModel = updateSticker.LLIILII().LIZIZ;
        textStickerModel.setUseDefaultFontBackup(true);
        C734130SkC.LIZIZ(textStickerModel);
        interfaceC734140SkDB0.Bg(updateSticker);
        if (updateSticker.F) {
            interfaceC734140SkDB0.yI0(updateSticker);
        }
        interfaceC734140SkDB0.mI(updateSticker, true);
        interfaceC734140SkDB0.t11(updateSticker, true);
        return updateSticker;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0127, code lost:
    
        r7 = "";
     */
    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C733600SjL Sj(com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi.CopyStickerFrom r37, X.C733600SjL r38) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerAbilityComponent.Sj(com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi$CopyStickerFrom, X.0SjL):X.0SjL");
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final C733600SjL fh1(ADVEditorTextStickerAbilityApi.CopyStickerFrom from, C733600SjL sticker) {
        Object objCreateFailure;
        String strLJJJJIZL;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!He0(true)) {
            return null;
        }
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        Gson gsonLJ = CukaieManifest.LJ();
        try {
            objCreateFailure = gsonLJ.fromJson(gsonLJ.toJson(textTemplateStickerModel), TextTemplateStickerModel.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex8.edi.adv3.adv4", "copyTextTemplateSticker", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        TextTemplateStickerModel textTemplateStickerModel2 = (TextTemplateStickerModel) objCreateFailure;
        if (textTemplateStickerModel2 == null) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        textTemplateStickerModel2.setUuid(string);
        textTemplateStickerModel2.setHasReadTextAudio(false);
        textTemplateStickerModel2.setAudioTrackIndex(-1);
        textTemplateStickerModel2.setNleAudioTrackUuid("");
        textTemplateStickerModel2.setTemplateOriginalSlotId("");
        textTemplateStickerModel2.setAudioTrackDuration(0);
        textTemplateStickerModel2.setAudioTrackFilePath(null);
        textTemplateStickerModel2.setAudioText(null);
        textTemplateStickerModel2.setAudioPathList(new ArrayList<>());
        textTemplateStickerModel2.setSpeakerID(null);
        List<NLEStyText> style = sticker.L.LIZIZ.getStyle();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(style, 10));
        for (NLEStyText nLEStyText : style) {
            if (nLEStyText != null) {
                strLJJJJIZL = nLEStyText.LJJJJIZL();
            } else {
                strLJJJJIZL = null;
            }
            arrayList.add(new NLEStyText(strLJJJJIZL));
        }
        textTemplateStickerModel2.setStyle(arrayList);
        textTemplateStickerModel2.setUuid(x0().jy().getEditor().LJIJJ(textTemplateStickerModel2.getPath(), textTemplateStickerModel2.getDependResIDList(), textTemplateStickerModel2.getDependResPathList(), C733960Sjv.LJIIIIZZ(textTemplateStickerModel2.getOffsetX()), C733960Sjv.LJIIIZ(textTemplateStickerModel2.getOffsetY()), textTemplateStickerModel2.getTextMap(), textTemplateStickerModel2.getLayer(), textTemplateStickerModel2.getTemplateTextModes(), textTemplateStickerModel2.getTemplateTextColors(), textTemplateStickerModel2.getTemplateAlignModes(), textTemplateStickerModel2.getTemplateFontTypes(), textTemplateStickerModel2.getPresetUUIDs(), null, textTemplateStickerModel2.getStyle(), Float.valueOf(textTemplateStickerModel2.getScale()), Float.valueOf(textTemplateStickerModel2.getRotation()), textTemplateStickerModel2.getEffectID(), textTemplateStickerModel2.getTabId(), Long.valueOf(textTemplateStickerModel2.getStartTime()), Long.valueOf(textTemplateStickerModel2.getEndTime())));
        C733600SjL c733600SjLS0 = s0(textTemplateStickerModel2);
        VideoEditPageMobHelper.LJJ(x0().jy().LIZLLL(), from);
        return c733600SjLS0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final TextStickerV2 yV0(C734680Sl5 editorData, C740220Su1 c740220Su1) {
        int i2;
        String str;
        C731290Sfc c731290Sfc;
        Intrinsics.checkNotNullParameter(editorData, "editorData");
        if (!He0(true)) {
            return null;
        }
        Pair<Integer, Integer> pairPN = PN();
        if (pairPN == null) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), "当前位置无法添加");
            return null;
        }
        InterfaceC734140SkD interfaceC734140SkDB0 = B0();
        if (interfaceC734140SkDB0 == null) {
            return null;
        }
        int flag = editorData.LIZIZ.LIZ.getFlag();
        C734690Sl6 c734690Sl6 = editorData.LIZJ;
        String str2 = c734690Sl6.LIZ;
        float f = c734690Sl6.LIZIZ;
        C734390Skc c734390Skc = editorData.LIZIZ;
        TextStickerModel textStickerModel = new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, flag, c734390Skc.LIZIZ, false, c734390Skc.LIZJ, editorData.LIZ, f, str2, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
        textStickerModel.setAlpha(editorData.LIZIZ.LIZLLL);
        textStickerModel.setPlaceholder(editorData.LIZLLL);
        textStickerModel.setUseDefaultFontBackup(true);
        C734130SkC.LIZIZ(textStickerModel);
        textStickerModel.setNeedBoarderLine(false);
        textStickerModel.setStartTime(pairPN.getFirst().intValue());
        textStickerModel.setEndTime(pairPN.getSecond().intValue());
        if (pairPN.getSecond().intValue() - pairPN.getFirst().intValue() == 3000) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        textStickerModel.setTimeRangeType(i2);
        Pair pair = (Pair) x0().Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        TextStickerV2 textStickerV2LG = interfaceC734140SkDB0.lG(textStickerModel, str, new ALambdaS901S0100000_17(c740220Su1, 229));
        interfaceC734140SkDB0.yI0(textStickerV2LG);
        return textStickerV2LG;
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final void aq(ADVEditorTextStickerAbilityApi.RemoveStickerFrom from, TextStickerV2 sticker, boolean z) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC734140SkD interfaceC734140SkDB0 = B0();
        if (interfaceC734140SkDB0 == null) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            EditPageCommerceHelperKt.LIZIZ(fragmentActivity, C733560SjH.LIZ(sticker.R.getReadTextList()));
        }
        if (z) {
            fD0(sticker.LLIILII().LIZIZ);
        }
        interfaceC734140SkDB0.p41(sticker, from.getFromCode());
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final void AV0(C733600SjL textSticker, int i2, int i3, String packUuid) {
        Intrinsics.checkNotNullParameter(textSticker, "textSticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        textSticker.LLIIJLIL(i2, i3);
        textSticker.D = 3;
        TextTemplateStickerModel textTemplateStickerModel = textSticker.L.LIZIZ;
        if (textTemplateStickerModel.getHasReadTextAudio()) {
            x0().jy().getEditor().LJIILL().LJ(i2, i3, r0.LJLLILLLL(packUuid), true, textTemplateStickerModel, packUuid);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi
    public final void Fb1(TextStickerV2 textSticker, int i2, int i3, String packUuid) {
        Intrinsics.checkNotNullParameter(textSticker, "textSticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        textSticker.LLIIJLIL(i2, i3);
        textSticker.D = 3;
        TextStickerModel textStickerModel = textSticker.LLIILII().LIZIZ;
        if (textStickerModel.getHasReadTextAudio()) {
            x0().jy().getEditor().LJIILL().LJIIL(i2, r0.LJLLILLLL(packUuid), textStickerModel, packUuid);
        }
    }
}
