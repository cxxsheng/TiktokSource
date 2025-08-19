package com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.sky_view_providers;

import X.C1009740cH3;
import X.C109X;
import X.C19251410Dd;
import X.C1ER5;
import X.InterfaceC1009770cH6;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SkyViewHybridProvider implements SkyViewProvider {
    public final C19251410Dd a;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final boolean IQ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void WR(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final String fz() {
        return "hideSkylight";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void gF(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void jT() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void qN() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void vg(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void yo(View view, String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider, X.InterfaceC994480bsR
    public final String f1() {
        return this.a.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final boolean kJ() {
        if (this.a.LJI) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final String CR() {
        String strInvoke;
        Function0<String> function0 = this.a.LJ;
        if (function0 == null || (strInvoke = function0.invoke()) == null) {
            return "";
        }
        return strInvoke;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Ln(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public SkyViewHybridProvider(C19251410Dd skyLightConfig) {
        Intrinsics.checkNotNullParameter(skyLightConfig, "skyLightConfig");
        this.a = skyLightConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJ(View view) {
        if (view instanceof InterfaceC1009770cH6) {
            ((InterfaceC1009770cH6) view).LIZ("updateData", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final Drawable KQ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = null;
        try {
            drawable = ResourcesCompat.getDrawable(context.getResources(), this.a.LIZJ, null);
            return drawable;
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sky.sky6.sky13", "gtopba", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            C109X.LIZIZ("SkyViewHybridProvider", "skylight top background not found");
            return drawable;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Gf(C1ER5 controller, View view) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Ot(View view, List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJ(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void II(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (view instanceof InterfaceC1009770cH6) {
            ((InterfaceC1009770cH6) view).LIZ("didClose", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final View ec(Context context, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new C1009740cH3(context, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void CO(Context context, String str, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (view instanceof InterfaceC1009770cH6) {
            ((InterfaceC1009770cH6) view).LIZ("didOpen", str);
        }
    }
}
