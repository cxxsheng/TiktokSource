package com.bytedance.locallife.aweme.groupon.container.impl.ability.tabgroupbuy;

import X.C1012640cLj;
import X.C1111104Gc;
import X.C982080bYR;
import X.C996820bwD;
import X.InterfaceC973680bKt;
import X.InterfaceC987370bgy;
import Y.ACListenerS36S0200000_23;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GroupBuyTabTopLeftView implements InterfaceC987370bgy {
    public final InterfaceC973680bKt LIZ;
    public final C982080bYR LIZIZ;
    public final View LIZJ;
    public final TextView LIZLLL;
    public final ImageView LJ;
    public final View LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC987370bgy
    public final View getRootView() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC987370bgy
    public final View N2() {
        TextView tvCityName = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(tvCityName, "tvCityName");
        return tvCityName;
    }

    @Override // X.InterfaceC987370bgy
    public final void LIZ(boolean z) {
        Resources resources = this.LIZJ.getResources();
        if (resources == null) {
            return;
        }
        if (z) {
            this.LIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.ConstTextInverse));
            this.LJ.setImageDrawable((Drawable) this.LJII.getValue());
        } else {
            this.LIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextReverse));
            this.LJ.setImageDrawable((Drawable) this.LJI.getValue());
        }
    }

    @Override // X.InterfaceC987370bgy
    public final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TextView textView = this.LIZLLL;
        if (name.length() > 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) name.subSequence(0, 4));
            sb.append("...");
            name = StringBuilderCache.release(sb);
        }
        textView.setText(name);
    }

    public GroupBuyTabTopLeftView(Context context, InterfaceC973680bKt c2Context, C982080bYR c982080bYR) {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.LIZ = c2Context;
        this.LIZIZ = c982080bYR;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d14f3, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZJ = viewInflate;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2dc_res_0x7f0ab891);
        this.LIZLLL = textView;
        this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m4h);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i2q);
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 110));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 111));
        TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
        if (GrouponTopToolEntranceExp.LIZ(c2Context.getPageType())) {
            f = 15.0f;
        } else {
            f = 17.0f;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS36S0200000_23(this, context, 1));
        textView.setTypeface(C1012640cLj.LIZ(context));
        if (NearbyLargeFontModeCompat.LIZ()) {
            C1111104Gc.LIZJ(textView, f);
        }
        if (GrouponTopToolEntranceExp.LIZ(c2Context.getPageType())) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(DimensUtilKt.LIZIZ(14), 0, DimensUtilKt.LIZIZ(8), 0);
            textView.setTextSize(f);
            C996820bwD.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1);
        }
    }
}
