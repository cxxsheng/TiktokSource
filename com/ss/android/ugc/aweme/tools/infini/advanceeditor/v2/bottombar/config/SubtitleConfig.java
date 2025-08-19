package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C680150QfK;
import X.C680170QfM;
import X.C724500SNh;
import X.InterfaceC729650Scy;
import android.view.View;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SubtitleConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final InterfaceC729650Scy p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "自动字幕";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825d3;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "自动字幕";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.SUBTITLE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SubtitleConfig.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        if (!this.p.Dh1() || !CreationReviewerExtKt.LJIILLIIL(LIZLLL()) || CreationReviewerExtKt.Z(LIZLLL()) || !CreativeLoginDSLKt.LJFF()) {
            return false;
        }
        C680150QfK c680150QfK = this.o;
        KProperty<?>[] kPropertyArr = r;
        if (InfiniPackDataReviewerExtKt.LJJLIIIJJI(((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).r5().getData()) || ((InfiniWindowsPreviewApi) this.o.getValue(this, kPropertyArr[0])).Op0() / 1000 > ABManager.getInstance().getIntValue(true, "subtitle_feature_max_duration", 31744, 1800000)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        LIZJ().uC0().LIZIZ((C724500SNh) this.q.getValue());
    }

    public SubtitleConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        Object objLJII = diContainer.LJII(null, InterfaceC729650Scy.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.p = (InterfaceC729650Scy) objLJII;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(246));
    }
}
