package com.ss.android.ugc.aweme.im.zoom;

import X.AbstractC1846960y3P;
import X.C1846730y32;
import X.C1846740y33;
import X.C20710715uI;
import X.C619270OAo;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.ss.android.ugc.aweme.im.abtest.ImBigFontModeLockAndMemOpt;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class IMViewZoomContextWrapper extends ContextThemeWrapper {
    public final Context LIZ;
    public final Resources LIZIZ;
    public final Resources.Theme LIZJ;
    public final float LIZLLL;
    public final C1846730y32 LJ;
    public final Boolean LJFF;
    public final Lazy LJI;

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = this.LIZIZ;
        if (resources == null) {
            return ((C20710715uI) this.LJI.getValue()).LIZIZ;
        }
        return resources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.LIZJ;
        if (theme == null) {
            return ((C20710715uI) this.LJI.getValue()).LIZJ;
        }
        return theme;
    }

    public final int hashCode() {
        return this.LIZ.hashCode() + Float.floatToIntBits(this.LJ.LIZIZ) + Float.floatToIntBits(this.LJ.LIZ);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "layout_inflater")) {
            return LayoutInflater.from(this.LIZ).cloneInContext(this);
        }
        return this.LIZ.getSystemService(name);
    }

    public IMViewZoomContextWrapper(Context delegate, AbstractC1846960y3P scene) throws IllegalAccessException, IllegalArgumentException {
        Resources resources;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = delegate;
        this.LIZLLL = 1.0f;
        this.LJ = new C1846730y32(new C1846740y33());
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 396));
        this.LJI = lazy;
        attachBaseContext(delegate);
        Object objLIZ = Reflect.LIZ().LIZ(delegate);
        if (objLIZ instanceof Integer) {
            Reflect.LIZ().LIZIZ(this, Integer.valueOf(((Number) objLIZ).intValue()));
        }
        if (ImBigFontModeLockAndMemOpt.LIZ()) {
            List<MediaViewSizeHelper> list = IMViewZoomHelper.LIZ;
            C1846730y32 c1846730y32LIZLLL = IMViewZoomHelper.LIZLLL(((C20710715uI) lazy.getValue()).LIZIZ, scene);
            this.LJ = c1846730y32LIZLLL;
            this.LIZLLL = c1846730y32LIZLLL.LIZIZ;
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setTo(delegate.getResources().getDisplayMetrics());
        Configuration configuration = new Configuration();
        configuration.setTo(delegate.getResources().getConfiguration());
        if (OldPluginService.createIPluginServicebyMonsterPlugin(false).isMiraResources(delegate.getResources())) {
            resources = OldPluginService.createIPluginServicebyMonsterPlugin(false).wrapperWithMira(new Resources(delegate.getAssets(), displayMetrics, configuration));
        } else {
            resources = new Resources(delegate.getAssets(), displayMetrics, configuration);
        }
        this.LIZIZ = resources;
        Intrinsics.checkNotNull(resources);
        Resources.Theme themeNewTheme = resources.newTheme();
        themeNewTheme.setTo(delegate.getTheme());
        this.LIZJ = themeNewTheme;
        List<MediaViewSizeHelper> list2 = IMViewZoomHelper.LIZ;
        Intrinsics.checkNotNull(resources);
        C1846730y32 c1846730y32LIZLLL2 = IMViewZoomHelper.LIZLLL(resources, scene);
        this.LJ = c1846730y32LIZLLL2;
        this.LIZLLL = c1846730y32LIZLLL2.LIZIZ;
        this.LJFF = Boolean.valueOf(C619270OAo.LIZ(this));
    }
}
