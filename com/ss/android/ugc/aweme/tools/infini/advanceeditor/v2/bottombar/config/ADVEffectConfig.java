package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C0SPD;
import X.C0SPE;
import X.C0SPH;
import X.C0SRO;
import X.C0SRQ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C712040Rpf;
import X.C712050Rpg;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEffectConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680150QfK q;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825c0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.EFFECT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILJJIL() {
        Lazy lazy = AdvKevaHelper.LIZ;
        return AdvKevaHelper.LIZ(BottomBarLocalPosition.EFFECT, LIZLLL());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return CreationReviewerExtKt.o(LIZLLL());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        String string = LJ().getString(R.string.__res_0x7f110320);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        String string = LJ().getString(R.string.__res_0x7f110320);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEffectConfig.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEffectConfig.class, "advEditorApi", "getAdvEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEffectConfig.class, "effectPanelApi", "getEffectPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorEffectPanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEffectConfig.class, "consoleApi", "getConsoleApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorConsoleAPI;", 0);
        Reflection.property1(propertyReference1Impl4);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public ADVEffectConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZ(diContainer, C0SPH.class);
        this.p = C680170QfM.LIZIZ(diContainer, C0SRO.class);
        this.q = C680170QfM.LIZ(diContainer, C0SPD.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        System.currentTimeMillis();
        List<C712040Rpf> effectList = ((InfiniWindowsPreviewApi) this.o.getValue(this, r[0])).r5().getEditor().LJI().getEffectList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : effectList) {
            if (obj instanceof C712050Rpg) {
                arrayList.add(obj);
            }
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS542S0200000_17(this, (ADVEffectConfig) arrayList, (List<? extends C712040Rpf>) 46));
        if (arrayList.isEmpty()) {
            C680150QfK c680150QfK = this.o;
            KProperty<?>[] kPropertyArr = r;
            if (!C0SRQ.LIZJ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0]))) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11031f, LJ());
                return;
            }
            ThreadExtensionKt.postOnUIThread(32L, new ALambdaS848S0100000_17(this, 386));
            ((InfiniWindowsPreviewApi) this.o.getValue(this, kPropertyArr[0])).r5().getData().getAdvanceEditEffectData();
            C0SRO c0sro = (C0SRO) this.p.getValue(this, kPropertyArr[2]);
            if (c0sro != null) {
                ADVEditorSupportEffect.LIZ.getClass();
                c0sro.oY0(0, ADVEditorSupportEffect.LIZIZ());
            }
            ThreadExtensionKt.postOnUIThread(100L, new ALambdaS848S0100000_17(this, 387));
        } else {
            C0SPE c0speLIZIZ = LIZIZ();
            if (c0speLIZIZ != null) {
                c0speLIZIZ.oh1(EditMode.EFFECT);
            }
            LIZJ().Pr(BottomBarMenu.EFFECT, null);
        }
        C680150QfK c680150QfK2 = this.q;
        KProperty<?>[] kPropertyArr2 = r;
        if (((C0SPD) c680150QfK2.getValue(this, kPropertyArr2[3])).isPlaying()) {
            ((C0SPD) this.q.getValue(this, kPropertyArr2[3])).pause();
        }
        AdvKevaHelper.LIZJ().storeBoolean("show_effect_new", true);
    }
}
