package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C0SPH;
import X.C0SRO;
import X.C0SRQ;
import X.C680150QfK;
import X.C680170QfM;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class GraphicEffectConfig extends AbsBottomBarItemConfig {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13139t;
    public final ObjectContainer n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final C680150QfK r;
    public final C680150QfK s;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "画面效果";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825c3;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "画面效果";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.GRAPHIC_EFFECT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return CreationReviewerExtKt.o(LIZLLL());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GraphicEffectConfig.class, "advEditorApi", "getAdvEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GraphicEffectConfig.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f13139t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public GraphicEffectConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 390));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 388));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 389));
        this.r = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.s = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        BottomBarMobHelper.LJIIIIZZ(LIZLLL(), "画面");
        C680150QfK c680150QfK = this.s;
        KProperty<?>[] kPropertyArr = f13139t;
        if (!C0SRQ.LIZJ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1]))) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11031f, LJ());
            return;
        }
        if (C0SRQ.LIZLLL((InfiniWindowsPreviewApi) this.s.getValue(this, kPropertyArr[1]))) {
            FragmentActivity fragmentActivityLJ = LJ();
            String string = LJ().getString(R.string.__res_0x7f110322);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ADVEditorSupportEffect.LIZ.getClass();
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(ADVEditorSupportEffect.LIZ().LJI())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            CreativeStyleToastFactory.LIZJ(fragmentActivityLJ, str);
            return;
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.s.getValue(this, kPropertyArr[1]);
        long jFc1 = infiniWindowsPreviewApi.fc1();
        if (!C0SRQ.LJIIIIZZ(infiniWindowsPreviewApi, jFc1, 100000 + jFc1, null)) {
            FragmentActivity fragmentActivityLJ2 = LJ();
            String string2 = LJ().getString(R.string.__res_0x7f110323);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ADVEditorSupportEffect.LIZ.getClass();
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(ADVEditorSupportEffect.LIZJ())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            CreativeStyleToastFactory.LIZJ(fragmentActivityLJ2, str2);
            return;
        }
        LIZJ().Pr(BottomBarMenu.GRAPHIC_EFFECT, null);
        ADVEditorSupportEffect.LIZ.getClass();
        String strLJIIJJI = ADVEditorSupportEffect.LIZ().LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "basis";
        }
        Pair pair = TuplesKt.to(strLJIIJJI, 0);
        ((C0SRO) this.o.getValue()).oY0(((Number) pair.getSecond()).intValue(), (String) pair.getFirst());
        ((C0SPH) this.r.getValue(this, kPropertyArr[0])).pause();
    }
}
