package com.ss.android.ugc.aweme.tools.infini.subtitle.work;

import X.C0S1S;
import X.C0SG0;
import X.C0T36;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitleData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSubtitleDataComponent extends LogicComponent<InterfaceC383470Ety> implements InterfaceC383470Ety, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final InfiniSubtitleDataComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public InfoStickerModel f;
    public InfoStickerModel g;
    public InterfaceC741680SwN h;
    public InfiniSubtitleData i;
    public InfiniSubtitleData j;
    public List<UtteranceWithWords> k;
    public List<UtteranceWithWords> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13524m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final String getLanguage() {
        InfiniSubtitleData infiniSubtitleData = this.i;
        if (infiniSubtitleData != null) {
            return infiniSubtitleData.getTranslationLanguage();
        }
        return null;
    }

    public final InfoStickerModel t0() {
        InfoStickerModel infoStickerModel = this.f;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            return null;
        }
        return infoStickerModel;
    }

    public final InterfaceC741680SwN x0() {
        InterfaceC741680SwN interfaceC741680SwN = this.h;
        if (interfaceC741680SwN != null) {
            return interfaceC741680SwN;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workingPack");
        return null;
    }

    public final boolean A0() {
        Boolean boolIsMandarinTranslation;
        InfiniSubtitleData infiniSubtitleData = this.i;
        if (infiniSubtitleData != null && (boolIsMandarinTranslation = infiniSubtitleData.isMandarinTranslation()) != null) {
            return boolIsMandarinTranslation.booleanValue();
        }
        return false;
    }

    public final boolean B0() {
        if (this.f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
        }
        InfoStickerModel infoStickerModel = this.f;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel = null;
        }
        return !infoStickerModel.hasSubtitle();
    }

    public final List<StickerItemModel> s0() {
        InfoStickerModel infoStickerModel = this.f;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel = null;
        }
        List<StickerItemModel> stickers = infoStickerModel.stickers;
        Intrinsics.checkNotNullExpressionValue(stickers, "stickers");
        return stickers;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSubtitleDataComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSubtitleDataComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSubtitleDataComponent.class, "infiniSubtitleMusicChangeChecker", "getInfiniSubtitleMusicChangeChecker()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/utils/InfiniSubtitleMusicChangeChecker;", 0);
        Reflection.property1(propertyReference1Impl3);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final boolean D0() {
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = n;
        return ((C0SG0) c680150QfK.getValue(this, kPropertyArr[2])).LIZIZ(((InfiniWindowsPreviewApi) this.c.getValue(this, kPropertyArr[0])).Ae().getData().getAudioData(), ((InfiniWindowsPreviewApi) this.c.getValue(this, kPropertyArr[0])).r5().getData());
    }

    public final void z0() {
        Boolean enableMandarinTranslation;
        Boolean boolIsMandarinTranslation;
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) this.c.getValue(this, n[0])).r5();
        Intrinsics.checkNotNullParameter(interfaceC741680SwNR5, "<set-?>");
        this.h = interfaceC741680SwNR5;
        InfoStickerModel infoStickerModel = x0().getData().getStickerData().getInfoStickerModel();
        if (infoStickerModel == null) {
            infoStickerModel = new InfoStickerModel((String) this.f13524m.getValue());
        }
        this.f = infoStickerModel;
        InfiniPackStickerData stickerData = x0().getData().getStickerData();
        InfoStickerModel infoStickerModel2 = this.f;
        String translationLanguage = null;
        if (infoStickerModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel2 = null;
        }
        stickerData.setInfoStickerModel(infoStickerModel2);
        InfoStickerModel infoStickerModel3 = this.f;
        if (infoStickerModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel3 = null;
        }
        if (infoStickerModel3.mFontType == null) {
            C0T36.LJIIIIZZ().LJIJJ(1, true);
            String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(1);
            InfoStickerModel infoStickerModel4 = this.f;
            if (infoStickerModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                infoStickerModel4 = null;
            }
            Intrinsics.checkNotNull(strLIZLLL);
            C0S1S.LJ(strLIZLLL, infoStickerModel4);
        }
        InfoStickerModel infoStickerModel5 = this.f;
        if (infoStickerModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel5 = null;
        }
        this.g = new InfoStickerModel(infoStickerModel5);
        InfiniSubtitleData subtitleData = x0().getData().getSubtitleData();
        if (subtitleData == null) {
            subtitleData = new InfiniSubtitleData(null, null, null);
        }
        this.i = subtitleData;
        x0().getData().setSubtitleData(this.i);
        InfiniSubtitleData infiniSubtitleData = new InfiniSubtitleData(null, null, null);
        this.j = infiniSubtitleData;
        InfiniSubtitleData infiniSubtitleData2 = this.i;
        if (infiniSubtitleData2 != null) {
            enableMandarinTranslation = infiniSubtitleData2.getEnableMandarinTranslation();
        } else {
            enableMandarinTranslation = null;
        }
        infiniSubtitleData.setEnableMandarinTranslation(enableMandarinTranslation);
        InfiniSubtitleData infiniSubtitleData3 = this.j;
        if (infiniSubtitleData3 != null) {
            InfiniSubtitleData infiniSubtitleData4 = this.i;
            if (infiniSubtitleData4 != null) {
                boolIsMandarinTranslation = infiniSubtitleData4.isMandarinTranslation();
            } else {
                boolIsMandarinTranslation = null;
            }
            infiniSubtitleData3.setMandarinTranslation(boolIsMandarinTranslation);
        }
        InfiniSubtitleData infiniSubtitleData5 = this.j;
        if (infiniSubtitleData5 != null) {
            InfiniSubtitleData infiniSubtitleData6 = this.i;
            if (infiniSubtitleData6 != null) {
                translationLanguage = infiniSubtitleData6.getTranslationLanguage();
            }
            infiniSubtitleData5.setTranslationLanguage(translationLanguage);
        }
    }

    public InfiniSubtitleDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, C0SG0.class);
        this.k = CollectionsKt__CollectionsKt.emptyList();
        this.l = CollectionsKt__CollectionsKt.emptyList();
        this.f13524m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 812));
    }

    public final int u0(boolean z) {
        List<UtteranceWithWords> list;
        if (!z) {
            list = this.l;
        } else {
            list = this.k;
        }
        Iterator<T> it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((UtteranceWithWords) it.next()).getText().length();
        }
        return length;
    }
}
