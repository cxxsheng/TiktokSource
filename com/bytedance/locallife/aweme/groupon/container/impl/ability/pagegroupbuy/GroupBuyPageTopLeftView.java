package com.bytedance.locallife.aweme.groupon.container.impl.ability.pagegroupbuy;

import X.C1012640cLj;
import X.C1111104Gc;
import X.C975750bOE;
import X.C988060bi5;
import X.InterfaceC973680bKt;
import X.InterfaceC987370bgy;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GroupBuyPageTopLeftView implements InterfaceC987370bgy {
    public final View LIZ;
    public final ImageView LIZIZ;
    public final LinearLayout LIZJ;
    public final TextView LIZLLL;
    public final ImageView LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC987370bgy
    public final View getRootView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC987370bgy
    public final View N2() {
        TextView tvCityName = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(tvCityName, "tvCityName");
        return tvCityName;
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

    @Override // X.InterfaceC987370bgy
    public final void LIZ(boolean z) {
        Resources resources = this.LIZ.getResources();
        if (resources == null) {
            return;
        }
        if (z) {
            this.LIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.ConstTextInverse));
            this.LIZIZ.setImageDrawable((Drawable) this.LJIIIIZZ.getValue());
            this.LJ.setImageDrawable((Drawable) this.LJI.getValue());
        } else {
            this.LIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextReverse));
            this.LIZIZ.setImageDrawable((Drawable) this.LJII.getValue());
            this.LJ.setImageDrawable((Drawable) this.LJFF.getValue());
        }
    }

    public GroupBuyPageTopLeftView(final Context context, final InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d14f2, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZ = viewInflate;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m4f);
        this.LIZIZ = imageView;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pi__res_0x7f0a6786);
        this.LIZJ = linearLayout;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2db_res_0x7f0ab890);
        this.LIZLLL = textView;
        this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m4g);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 108));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 109));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 106));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 107));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(c2Context, 347));
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(c2Context.getPageType());
        final C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ != null ? nearbyEnterStatusHelperLIZ.LIZ() : null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.0bs0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC994210bs0.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC994210bs0 viewOnClickListenerC994210bs0, View view) {
                String str;
                String str2;
                NearbyPageType pageType = c2Context.getPageType();
                C988060bi5 c988060bi5 = c988060bi5LIZ;
                String simpleName = null;
                if (c988060bi5 != null) {
                    str = c988060bi5.LIZLLL;
                    str2 = c988060bi5.LIZJ;
                } else {
                    str = null;
                    str2 = null;
                }
                C994330bsC.LJII(pageType, str, str2);
                NearbyPageType pageType2 = c2Context.getPageType();
                Intrinsics.checkNotNull(view);
                C994330bsC.LJI(pageType2, view);
                Context context2 = context;
                NearbyPageType pageType3 = c2Context.getPageType();
                LinearLayout llCityChange = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(llCityChange, "llCityChange");
                C1008530cF6.LIZ(context2, pageType3, null, C1008860cFd.LIZLLL(llCityChange, "c77925.d575588", null, null, false, false, 60));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC994210bs0.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.abi.pagegroupbuy.GroupBuyPageTopLeftView$2", "com_bytedance_locallife_aweme_groupon_container_impl_ability_pagegroupbuy_GroupBuyPageTopLeftView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        textView.setTypeface(C1012640cLj.LIZ(context));
        if (NearbyLargeFontModeCompat.LIZ()) {
            C1111104Gc.LIZJ(textView, 17.0f);
        }
    }
}
