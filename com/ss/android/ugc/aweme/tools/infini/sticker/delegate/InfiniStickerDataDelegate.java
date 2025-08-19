package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.C0S02;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C731740SgL;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC729730Sd6;
import X.InterfaceC737360SpP;
import X.InterfaceC737820Sq9;
import X.InterfaceC741680SwN;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniStickerDataDelegate implements InterfaceC737360SpP, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737360SpP
    public final C0S02 K6() {
        return (C0S02) this.h.getValue();
    }

    @Override // X.InterfaceC737360SpP
    public final EditInfoStickerConfigure LIZIZ() {
        return (EditInfoStickerConfigure) this.g.getValue();
    }

    @Override // X.InterfaceC737360SpP
    public final InteractStickerStruct LJ() {
        return LJIILJJIL().getEditReportModel().getFlashMobStruct();
    }

    @Override // X.InterfaceC737360SpP
    public final boolean LJFF() {
        return CreationReviewerExtKt.F(LJIILJJIL());
    }

    @Override // X.InterfaceC737360SpP
    public final InfiniProjectStickerData LJIIL() {
        return LJIILJJIL().getEditorData().getProjectStickerData();
    }

    public final CreationData LJIILJJIL() {
        return (CreationData) this.b.getValue(this, i[0]);
    }

    @Override // X.InterfaceC737360SpP
    public final void LIZ() {
        LJIILJJIL().getEditorData().getProjectStickerData().setHashtagStickerStruct(null);
    }

    @Override // X.InterfaceC737360SpP
    public final boolean LJIIIZ() {
        if (!LJIILJJIL().getUiConfigData().getShowImageTemplatePanel() && !LJIILJJIL().getUiConfigData().getShowGenericTemplatePanel()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC737360SpP
    public final InteractStickerStruct LJIIJ() {
        return LJIILJJIL().getEditorData().getProjectStickerData().getLiveTagStruct();
    }

    @Override // X.InterfaceC737360SpP
    public final List<InteractStickerStruct> LJIIJJI() {
        return LJIILJJIL().getEditorData().getProjectStickerData().getExtraInteractArea();
    }

    @Override // X.InterfaceC737360SpP
    public final InteractStickerStruct LJJ() {
        return LJIILJJIL().getEditorData().getProjectStickerData().getHashtagStickerStruct();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniStickerDataDelegate.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniStickerDataDelegate.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniStickerDataDelegate.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniStickerDataDelegate.class, "shareToStoryApi", "getShareToStoryApi()Lcom/ss/android/ugc/aweme/tools/infini/forward/InfiniShareToStoryApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC737360SpP
    public final void LJI(InteractStickerStruct interactStickerStruct) {
        LJIILJJIL().getEditReportModel().setFlashMobStruct(interactStickerStruct);
    }

    @Override // X.InterfaceC737360SpP
    public final InfiniPackStickerData LIZLLL(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return LJIILIIL(packUuid).getData().getStickerData();
    }

    @Override // X.InterfaceC737360SpP
    public final InterfaceC737820Sq9 LJII(final String str) {
        C731740SgL c731740SgL = (C731740SgL) this.e.getValue();
        Function0<String> function0 = new Function0<String>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniStickerDataDelegate$poiStickerData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return str;
            }
        };
        c731740SgL.getClass();
        c731740SgL.LIZ = function0;
        return (C731740SgL) this.e.getValue();
    }

    @Override // X.InterfaceC737360SpP
    public final InfoStickerModel LJIIIIZZ(String str) {
        return LJIILIIL(str).getData().getStickerData().getInfoStickerModel();
    }

    public InfiniStickerDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC729730Sd6.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 716));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 715));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 714));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 717));
    }

    public final InterfaceC741680SwN LJIILIIL(String str) {
        Object next;
        if (str != null && str.length() != 0) {
            Iterator<T> it = ((InfiniWindowsPreviewApi) this.c.getValue(this, i[1])).Ae().LJJIJLIJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String uuid = ((InterfaceC741680SwN) next).getData().getUuid();
                    Intrinsics.checkNotNull(str);
                    if (Intrinsics.areEqual(uuid, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
            if (interfaceC741680SwN == null) {
                return ((InfiniWindowsPreviewApi) this.c.getValue(this, i[1])).r5();
            }
            return interfaceC741680SwN;
        }
        return ((InfiniWindowsPreviewApi) this.c.getValue(this, i[1])).r5();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013c A[PHI: r7
      0x013c: PHI (r7v8 float) = (r7v5 float), (r7v4 float) binds: [B:74:0x0138, B:79:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014e  */
    @Override // X.InterfaceC737360SpP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct> LIZJ(androidx.fragment.app.FragmentActivity r32) {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniStickerDataDelegate.LIZJ(androidx.fragment.app.FragmentActivity):java.util.List");
    }
}
