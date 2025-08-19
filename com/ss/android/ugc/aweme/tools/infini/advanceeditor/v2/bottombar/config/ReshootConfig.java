package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C680170QfM;
import X.C724500SNh;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ReshootConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "重新拍摄";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825cc;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "重新拍摄";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.RESHOOT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReshootConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL() {
        /*
            r5 = this;
            kotlin.Lazy r0 = r5.o
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider r0 = (com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider) r0
            boolean r0 = r0.isMultiRecord()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C759160TjT.LIZLLL(r0)
            r4 = 1
            r3 = 0
            r2 = 0
            if (r0 == 0) goto L65
            kotlin.Lazy r0 = r5.o
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider r0 = (com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider) r0
            boolean r0 = r0.containsAddClipsPath()
            if (r0 != 0) goto L65
            kotlin.Lazy r0 = r5.o
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider r0 = (com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider) r0
            X.0T3x r0 = r0.getEditModel()
            if (r0 == 0) goto L63
            boolean r0 = r0.LJIILLIIL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L3d:
            boolean r0 = X.C759160TjT.LIZLLL(r0)
            if (r0 != 0) goto L65
            r1 = 1
        L44:
            kotlin.Lazy r0 = r5.o
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider r0 = (com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider) r0
            X.0T3x r0 = r0.getEditModel()
            if (r0 == 0) goto L5a
            boolean r0 = r0.Bm()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L5a:
            boolean r0 = X.C759160TjT.LIZLLL(r3)
            if (r1 == 0) goto L67
            if (r0 != 0) goto L67
            return r4
        L63:
            r0 = r3
            goto L3d
        L65:
            r1 = 0
            goto L44
        L67:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ReshootConfig.LJIILL():boolean");
    }

    public ReshootConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 394));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(236));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) throws Exception {
        LJFF().dF0(ADVEditorLegacyApi.QuitFrom.RESHOOT);
        LIZJ().fB0().LIZIZ((C724500SNh) this.p.getValue());
        BottomBarMobHelper.LJIILIIL(LIZLLL());
    }
}
