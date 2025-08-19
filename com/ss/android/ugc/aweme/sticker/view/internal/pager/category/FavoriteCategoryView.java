package com.ss.android.ugc.aweme.sticker.view.internal.pager.category;

import X.C0R3E;
import X.C0RSW;
import X.C0X0R;
import X.C0XNL;
import X.C1361190lPu;
import X.C1369710lde;
import X.C1369720ldf;
import X.C1825260xUP;
import X.InterfaceC1825340xUX;
import X.InterfaceC1826730xWm;
import X.InterfaceC288860BDt;
import X.InterfaceC700130RRo;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes31.dex */
public class FavoriteCategoryView implements InterfaceC1825340xUX<C1369710lde, Fragment> {
    public final LifecycleOwner LIZ;
    public final InterfaceC288860BDt LIZIZ;
    public final InterfaceC700130RRo LIZJ;
    public final C1361190lPu LIZLLL;

    @Override // X.InterfaceC1825340xUX
    public InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        FavoriteFragment favoriteFragment = new FavoriteFragment();
        favoriteFragment.setData(i, requiredDependency, optionalDependency, viewPool);
        return favoriteFragment;
    }

    public FavoriteCategoryView(LifecycleOwner lifecycleOwner, InterfaceC288860BDt processor, InterfaceC700130RRo stickerDataManager, C0R3E preferences) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = processor;
        this.LIZJ = stickerDataManager;
        this.LIZLLL = new C1361190lPu(lifecycleOwner, preferences, new ALambdaS840S0100000_9(this, 264), new ALambdaS893S0100000_9(this, 673));
    }

    @Override // X.InterfaceC1825340xUX
    public final C1369710lde LIZ(final FragmentActivity activity, EffectCategoryModel model, TabLayout tabLayout, final Function0 onClick) throws Resources.NotFoundException {
        String uri;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        final C1369710lde targetView = C1369720ldf.LIZ(activity);
        UrlModel icon = model.getIcon();
        if (icon != null && (uri = icon.getUri()) != null && uri.length() != 0 && (!false)) {
            String uri2 = icon.getUri();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.white);
            if (uri2 != null && uri2.length() != 0) {
                targetView.b.setVisibility(8);
                targetView.a.setVisibility(0);
                if (StringsKt__StringsJVMKt.startsWith$default(uri2, "res://", false, 2, null)) {
                    targetView.a.setImageDrawable(C0X0R.LIZLLL(R.drawable.__res_0x7f08311a, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, targetView.getContext()));
                } else {
                    AVFrescoHelper.bindImage(targetView.a, uri2);
                }
            }
        } else {
            targetView.setText(model.getName());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(targetView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.sticker.view.internal.pager.category.FavoriteCategoryView$tabView$1$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FavoriteCategoryView$tabView$1$3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(FavoriteCategoryView$tabView$1$3 favoriteCategoryView$tabView$1$3, View view) {
                String simpleName;
                if (!favoriteCategoryView$tabView$1$3.a.LIZIZ.isLogin()) {
                    InterfaceC288860BDt interfaceC288860BDt = favoriteCategoryView$tabView$1$3.a.LIZIZ;
                    interfaceC288860BDt.LIZIZ(activity, "", 241, interfaceC288860BDt.LIZ(), new ALambdaS840S0100000_9(favoriteCategoryView$tabView$1$3.a, 265));
                } else {
                    onClick.invoke();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(favoriteCategoryView$tabView$1$3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.pager.cat.FavoriteCategoryView$tabView$1$3", "com_ss_android_ugc_aweme_sticker_view_internal_pager_category_FavoriteCategoryView$tabView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ViewCompat.setAccessibilityDelegate(targetView, new AccessibilityDelegateCompat() { // from class: X.0RIg
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setText(targetView.getContext().getString(R.string.__res_0x7f1185f1));
                info.setClassName(Button.class.getName());
            }
        });
        C1361190lPu c1361190lPu = this.LIZLLL;
        c1361190lPu.getClass();
        if (c1361190lPu.e == null) {
            c1361190lPu.e = tabLayout;
            c1361190lPu.c.invoke().observe(c1361190lPu.a, c1361190lPu);
        }
        return targetView;
    }
}
