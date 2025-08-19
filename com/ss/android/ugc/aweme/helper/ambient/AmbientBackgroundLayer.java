package com.ss.android.ugc.aweme.helper.ambient;

import X.C1175330ga8;
import X.C1177450gdY;
import X.C1177600gdn;
import X.C2184908aS;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.absettings.AmbientResultBackgroundImageScale;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundGradientConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AmbientBackgroundLayer {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public ViewGroup LIZIZ;
    public C1177600gdn LIZJ;
    public C1177600gdn LIZLLL;
    public C1177600gdn LJ;
    public C1177600gdn LJFF;
    public C1177600gdn LJI;

    public final void LIZJ() {
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        SearchAmbientOptimizeSettings.LIZIZ(new ALambdaS857S0100000_26(this, 306));
    }

    public final void LIZ() {
        ViewGroup viewGroup = this.LIZIZ;
        viewGroup.addView(LJIIJ(this.LIZJ));
        viewGroup.addView(LJIIJ(this.LIZLLL));
        viewGroup.addView(LJIIJ(this.LJ));
        View viewLJIIJ = LJIIJ(this.LJFF);
        if (viewLJIIJ != null) {
            viewGroup.addView(viewLJIIJ);
        }
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        SearchAmbientOptimizeSettings.LIZIZ(new ALambdaS551S0200000_26(this, viewGroup, 29));
    }

    public static View LJIIJ(C1177600gdn c1177600gdn) {
        if (c1177600gdn != null) {
            return c1177600gdn.getTargetView();
        }
        return null;
    }

    public final void LIZLLL(BackgroundColorConfig backgroundColorConfig) {
        View viewLJIIJ;
        if (backgroundColorConfig != null && (viewLJIIJ = LJIIJ(this.LIZJ)) != null) {
            viewLJIIJ.setBackgroundColor(C1175330ga8.LJ(backgroundColorConfig.getColor()));
        }
    }

    public final void LJIIIZ(BackgroundGradientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        SearchAmbientOptimizeSettings.LIZIZ(new ALambdaS551S0200000_26(config, this, 30));
    }

    public final void LJFF(BackgroundGradientConfig backgroundGradientConfig) {
        View viewLJIIJ;
        if (backgroundGradientConfig != null && (viewLJIIJ = LJIIJ(this.LIZLLL)) != null) {
            viewLJIIJ.setBackground(LIZIZ(Integer.valueOf(backgroundGradientConfig.getGradientLayoutType()), new int[]{C1175330ga8.LJ(backgroundGradientConfig.getStartColor()), C1175330ga8.LJ(backgroundGradientConfig.getCenterColor()), C1175330ga8.LJ(backgroundGradientConfig.getEndColor())}));
        }
    }

    public AmbientBackgroundLayer(Context context, ViewGroup mContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        this.LIZ = context;
        this.LIZIZ = mContainer;
        if (SearchAmbientOptimizeSettings.LJ) {
            mContainer.setVisibility(4);
        }
    }

    public static GradientDrawable LIZIZ(Integer num, int[] iArr) {
        GradientDrawable.Orientation orientation;
        if (num == null || num.intValue() == 0) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        } else if (num.intValue() == 1) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (num.intValue() == 2) {
            orientation = GradientDrawable.Orientation.TL_BR;
        } else if (num.intValue() == 3) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        return new GradientDrawable(orientation, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig r4, boolean r5) {
        /*
            r3 = this;
            r2 = 0
            if (r5 == 0) goto L28
            X.0gdn r0 = r3.LIZJ
            android.view.View r0 = LJIIJ(r0)
            if (r0 == 0) goto Le
            r0.setBackgroundColor(r2)
        Le:
            if (r4 == 0) goto L3e
        L10:
            java.lang.String r1 = r4.getColor()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L3e
            X.0gdn r0 = r3.LIZJ
            android.view.View r0 = LJIIJ(r0)
            if (r0 == 0) goto L27
            r0.setVisibility(r2)
        L27:
            return
        L28:
            if (r4 == 0) goto L3e
            X.0gdn r0 = r3.LIZJ
            android.view.View r1 = LJIIJ(r0)
            if (r1 == 0) goto L10
            java.lang.String r0 = r4.getColor()
            int r0 = X.C1175330ga8.LJ(r0)
            r1.setBackgroundColor(r0)
            goto L10
        L3e:
            X.0gdn r0 = r3.LIZJ
            android.view.View r1 = LJIIJ(r0)
            if (r1 == 0) goto L27
            r0 = 4
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.AmbientBackgroundLayer.LJ(com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig, boolean):void");
    }

    public final void LJI(BackgroundGradientConfig backgroundGradientConfig, boolean z) {
        View viewLJIIJ;
        if (z) {
            View viewLJIIJ2 = LJIIJ(this.LIZLLL);
            if (viewLJIIJ2 != null) {
                viewLJIIJ2.setBackground(null);
            }
        } else if (backgroundGradientConfig != null && (viewLJIIJ = LJIIJ(this.LIZLLL)) != null) {
            viewLJIIJ.setBackground(LIZIZ(Integer.valueOf(backgroundGradientConfig.getGradientLayoutType()), new int[]{C1175330ga8.LJ(backgroundGradientConfig.getStartColor()), C1175330ga8.LJ(backgroundGradientConfig.getCenterColor()), C1175330ga8.LJ(backgroundGradientConfig.getEndColor())}));
        }
        if (C1177450gdY.LJIIJJI(backgroundGradientConfig)) {
            View viewLJIIJ3 = LJIIJ(this.LIZLLL);
            if (viewLJIIJ3 != null) {
                viewLJIIJ3.setVisibility(0);
                return;
            }
            return;
        }
        View viewLJIIJ4 = LJIIJ(this.LIZLLL);
        if (viewLJIIJ4 == null) {
            return;
        }
        viewLJIIJ4.setVisibility(4);
    }

    public final void LJII(BackgroundImageConfig backgroundImageConfig, boolean z) {
        ScaleType scaleTypeLIZJ;
        if (backgroundImageConfig != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) backgroundImageConfig.getImageUrl());
            lightenImageRequestBuilderLoad.into((SmartImageView) LJIIJ(this.LJ));
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            if (z) {
                scaleTypeLIZJ = C1175330ga8.LIZJ(backgroundImageConfig.getImageLayoutType());
                lightenImageRequestBuilderLoad.actualImageScaleType(scaleTypeLIZJ);
            } else {
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                scaleTypeLIZJ = null;
            }
            if (AmbientResultBackgroundImageScale.LIZ()) {
                lightenImageRequestBuilderLoad.display(new C2184908aS(scaleTypeLIZJ));
            } else {
                lightenImageRequestBuilderLoad.display();
            }
            lightenImageRequestBuilderLoad.display();
        }
    }

    public final void LJIIJJI(Function1 operation, boolean z) {
        List listListOf;
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (z) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.LIZIZ, LJIIJ(this.LIZJ), LJIIJ(this.LIZLLL), LJIIJ(this.LJ)});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJIIJ(this.LIZJ), LJIIJ(this.LIZLLL), LJIIJ(this.LJ)});
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            operation.invoke(it.next());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.ss.android.ugc.aweme.helper.ambient.AmbientBackgroundLayer r6, com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig r7, boolean r8, boolean r9, int r10) {
        /*
            r0 = r10 & 2
            r3 = 0
            if (r0 == 0) goto L6
            r8 = 0
        L6:
            r2 = 4
            r0 = r10 & 4
            if (r0 == 0) goto Lc
            r9 = 0
        Lc:
            r5 = 1
            r4 = 0
            if (r9 == 0) goto L35
            X.0gdn r0 = r6.LJ
            android.view.View r0 = LJIIJ(r0)
            if (r0 == 0) goto L1b
            r0.setBackground(r4)
        L1b:
            if (r7 == 0) goto L78
        L1d:
            com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils r1 = com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils.INSTANCE
            java.lang.String r0 = r7.getImageUrl()
            boolean r0 = r1.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L78
            X.0gdn r0 = r6.LJ
            android.view.View r0 = LJIIJ(r0)
            if (r0 == 0) goto L34
            r0.setVisibility(r3)
        L34:
            return
        L35:
            if (r7 == 0) goto L78
            java.lang.String r0 = r7.getImageUrl()
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            X.0gdn r0 = r6.LJ
            android.view.View r0 = LJIIJ(r0)
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            r1.into(r0)
            r1.autoPlayAnimations(r5)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            if (r8 == 0) goto L6e
            java.lang.Integer r0 = r7.getImageLayoutType()
            com.bytedance.lighten.core.ScaleType r4 = X.C1175330ga8.LIZJ(r0)
            r1.actualImageScaleType(r4)
        L5f:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.AmbientResultBackgroundImageScale.LIZ()
            if (r0 == 0) goto L74
            X.08aS r0 = new X.08aS
            r0.<init>(r4)
            r1.display(r0)
            goto L1d
        L6e:
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.FIT_XY
            r1.actualImageScaleType(r0)
            goto L5f
        L74:
            r1.display()
            goto L1d
        L78:
            X.0gdn r0 = r6.LJ
            android.view.View r0 = LJIIJ(r0)
            if (r0 == 0) goto L34
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.AmbientBackgroundLayer.LJIIIIZZ(com.ss.android.ugc.aweme.helper.ambient.AmbientBackgroundLayer, com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig, boolean, boolean, int):void");
    }
}
