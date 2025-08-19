package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C0SMM;
import X.C680150QfK;
import X.C680170QfM;
import X.C723310SIs;
import X.C724500SNh;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SplitConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "分割";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825d0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "分割";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.SPLIT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SplitConfig.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SplitConfig.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public SplitConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.p = C680170QfM.LIZ(diContainer, C0SMM.class);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(242));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(241));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) throws Exception {
        BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
        if (bottomBarMenu != null) {
            int i = C723310SIs.LIZ[bottomBarMenu.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    return;
                }
                LIZJ().aT0().LIZIZ((C724500SNh) this.r.getValue());
                return;
            }
            LIZJ().fB0().LIZIZ((C724500SNh) this.q.getValue());
            C680150QfK c680150QfK = this.o;
            KProperty<?>[] kPropertyArr = s;
            ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).r5().getEditor().LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipTrimDecoration.class));
            ((C0SMM) this.p.getValue(this, kPropertyArr[1])).vY(((InfiniWindowsPreviewApi) this.o.getValue(this, kPropertyArr[0])).r5(), "video_spilt", DataBindingBizType.TYPE_FILTER);
            ((C0SMM) this.p.getValue(this, kPropertyArr[1])).vY(((InfiniWindowsPreviewApi) this.o.getValue(this, kPropertyArr[0])).r5(), "video_spilt", DataBindingBizType.TYPE_ADJUSTMENT);
        }
    }
}
