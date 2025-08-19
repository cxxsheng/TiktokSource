package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.deepthink;

import X.C0KOO;
import X.C0XNL;
import X.C1186140grZ;
import X.C1200530hEm;
import X.C1201850hGu;
import X.C1201900hGz;
import X.C1201910hH0;
import X.C1202110hHK;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1202630hIA;
import X.C897670Z3i;
import X.C938603ev;
import X.InterfaceC1202430hHq;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS256S0100000_26;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchAiDeepThinkModule implements InterfaceC1202430hHq {
    public final FragmentActivity a;
    public final Lazy b;
    public final Lazy c;
    public final DeepThinkButton d;
    public final DeepThinkButton e;
    public final SmartImageView f;
    public C1186140grZ g;
    public boolean h;

    public final C1200530hEm LIZ() {
        return (C1200530hEm) this.c.getValue();
    }

    public final SearchAiViewModel LIZIZ() {
        return (SearchAiViewModel) this.b.getValue();
    }

    @Override // X.InterfaceC1202430hHq
    public final void LLLLII() {
        this.d.setVisibility(0);
        LJFF();
        this.f.setVisibility(8);
    }

    @Override // X.InterfaceC1202430hHq
    public final void LLLLLZIL() {
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(0);
    }

    @Override // X.InterfaceC1202430hHq
    public final void c7() {
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
    }

    @Override // X.InterfaceC1202430hHq
    public final void u() {
        C1186140grZ c1186140grZ;
        C1186140grZ c1186140grZ2 = this.g;
        if (c1186140grZ2 != null && c1186140grZ2.isShowing() && (c1186140grZ = this.g) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1186140grZ);
        }
    }

    public final void LJFF() {
        NextLiveData nextLiveData;
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        if (searchAiViewModelLIZIZ != null && (nextLiveData = searchAiViewModelLIZIZ.d) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && this.d.getVisibility() == 0) {
            this.e.setVisibility(0);
            if (!this.h) {
                LJI(false);
                this.h = true;
                return;
            }
            return;
        }
        this.e.setVisibility(8);
    }

    public final void LJ() {
        Object value;
        C1201910hH0 c1201910hH0;
        List<C1201910hH0> listLJFF;
        Object next;
        NextLiveData nextLiveData;
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        String strLIZJ = null;
        if (searchAiViewModelLIZIZ != null && (nextLiveData = searchAiViewModelLIZIZ.e) != null) {
            value = nextLiveData.getValue();
        } else {
            value = null;
        }
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        C1201900hGz c1201900hGzLIZ = SearchAiDeepThinkConfigSettings.LIZ();
        if (c1201900hGzLIZ != null && (listLJFF = c1201900hGzLIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1201910hH0) next).LIZLLL(), value)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1201910hH0 = (C1201910hH0) next;
        } else {
            c1201910hH0 = null;
        }
        DeepThinkButton deepThinkButton = this.e;
        if (c1201910hH0 != null) {
            strLIZJ = c1201910hH0.LIZJ();
        }
        deepThinkButton.setTitle(strLIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r2.LIZIZ()
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.d
            if (r0 == 0) goto L6d
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r1 = r2.d
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton$ButtonStyle r0 = com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton.ButtonStyle.SELECTED_STYLE
            r1.setStyle(r0)
            androidx.fragment.app.FragmentActivity r0 = r2.a
            boolean r0 = X.C0Z8X.LIZ(r0)
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto L9c
            java.lang.String r1 = r0.LIZJ()
        L34:
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r0 = r2.d
            r0.setIconUrl(r1)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            java.lang.String r0 = "SearchAiDeepThinkModule"
            r1.callerId(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
            r1.actualImageScaleType(r0)
            com.bytedance.lighten.loader.SmartImageView r0 = r2.f
            r1.into(r0)
            X.0hNr r0 = new X.0hNr
            r0.<init>()
            r1.display(r0)
            r2.LJFF()
            return
        L5d:
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto L9c
            java.lang.String r1 = r0.LIZJ()
            goto L34
        L6d:
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r1 = r2.d
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton$ButtonStyle r0 = com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton.ButtonStyle.UNSELECTED_STYLE
            r1.setStyle(r0)
            androidx.fragment.app.FragmentActivity r0 = r2.a
            boolean r0 = X.C0Z8X.LIZ(r0)
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto L9c
            java.lang.String r1 = r0.LIZIZ()
            goto L34
        L8c:
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto L9c
            java.lang.String r1 = r0.LIZLLL()
            goto L34
        L9c:
            r1 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.deepthink.SearchAiDeepThinkModule.LIZJ():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL() {
        boolean zBooleanValue;
        String str;
        String enterFrom;
        SearchAiViewModel searchAiViewModelLIZIZ;
        SearchAIInputEditBar searchAIInputEditBar;
        NextLiveData<InputMode> nextLiveData;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        NextLiveData nextLiveData2;
        NextLiveData nextLiveData3;
        Boolean bool;
        SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (nextLiveData3 = searchAiViewModelLIZIZ2.d) != null && (bool = (Boolean) nextLiveData3.getValue()) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        SearchAiViewModel searchAiViewModelLIZIZ3 = LIZIZ();
        if (searchAiViewModelLIZIZ3 != null && (nextLiveData2 = searchAiViewModelLIZIZ3.d) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE)) {
            str = "click_model_on";
        } else {
            str = "click_model_off";
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        C1200530hEm c1200530hEmLIZ = LIZ();
        InputMode value = null;
        if (c1200530hEmLIZ != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1202110hHK.LIZ("ai_chat", str, boolValueOf, C897670Z3i.LIZIZ("a1128.b91781.c16225", LIZIZ()), enterFrom);
        if (!zBooleanValue) {
            SearchAiViewModel searchAiViewModelLIZIZ4 = LIZIZ();
            if (searchAiViewModelLIZIZ4 != null && (nextLiveData = searchAiViewModelLIZIZ4.r) != null) {
                value = nextLiveData.getValue();
            }
            if (value == InputMode.MANUAL && (searchAiViewModelLIZIZ = LIZIZ()) != null && (searchAIInputEditBar = searchAiViewModelLIZIZ.E) != null) {
                searchAIInputEditBar.LJIILLIIL();
            }
        }
        C1201850hGu.a.getClass();
        C1201850hGu.dl1(!zBooleanValue, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(boolean z) {
        C1201910hH0 c1201910hH0;
        String strLIZJ;
        Boolean bool;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        NextLiveData nextLiveData;
        String strLIZJ2;
        Boolean bool2;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        NextLiveData nextLiveData2;
        List<C1201910hH0> listLJFF;
        Object next;
        Object value;
        NextLiveData nextLiveData3;
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        C1201900hGz c1201900hGzLIZ = SearchAiDeepThinkConfigSettings.LIZ();
        String enterFrom = null;
        if (c1201900hGzLIZ != null && (listLJFF = c1201900hGzLIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1201910hH0 c1201910hH02 = (C1201910hH0) next;
                    SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
                    if (searchAiViewModelLIZIZ != null && (nextLiveData3 = searchAiViewModelLIZIZ.e) != null) {
                        value = nextLiveData3.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(value, c1201910hH02.LIZLLL())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1201910hH0 = (C1201910hH0) next;
        } else {
            c1201910hH0 = null;
        }
        if (z) {
            if (c1201910hH0 != null) {
                strLIZJ2 = c1201910hH0.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
            if (searchAiViewModelLIZIZ2 != null && (nextLiveData2 = searchAiViewModelLIZIZ2.d) != null) {
                bool2 = (Boolean) nextLiveData2.getValue();
            } else {
                bool2 = null;
            }
            C1200530hEm c1200530hEmLIZ = LIZ();
            if (c1200530hEmLIZ != null && (c1202560hI3Yk12 = c1200530hEmLIZ.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                enterFrom = enterMobParams2.getEnterFrom();
            }
            C1202110hHK.LIZIZ("ai_chat", strLIZJ2, bool2, C897670Z3i.LIZIZ("a1128.b91781.c16225", LIZIZ()), enterFrom);
            return;
        }
        if (c1201910hH0 != null) {
            strLIZJ = c1201910hH0.LIZJ();
        } else {
            strLIZJ = null;
        }
        SearchAiViewModel searchAiViewModelLIZIZ3 = LIZIZ();
        if (searchAiViewModelLIZIZ3 != null && (nextLiveData = searchAiViewModelLIZIZ3.d) != null) {
            bool = (Boolean) nextLiveData.getValue();
        } else {
            bool = null;
        }
        C1200530hEm c1200530hEmLIZ2 = LIZ();
        if (c1200530hEmLIZ2 != null && (c1202560hI3Yk1 = c1200530hEmLIZ2.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        }
        C1202110hHK.LJ("ai_chat", strLIZJ, bool, C897670Z3i.LIZIZ("a1128.b91781.c16225", LIZIZ()), enterFrom);
    }

    public SearchAiDeepThinkModule(ConstraintLayout bottomLayout) {
        NextLiveData nextLiveData;
        NextLiveData nextLiveData2;
        MutableLiveData<Boolean> mutableLiveData;
        C1202560hI3 c1202560hI3Yk1;
        C1202610hI8 c1202610hI8;
        C1202560hI3 c1202560hI3Yk12;
        C1202610hI8 c1202610hI82;
        Intrinsics.checkNotNullParameter(bottomLayout, "bottomLayout");
        Context context = bottomLayout.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        this.a = fragmentActivity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 685));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 684));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id.ftf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DeepThinkButton deepThinkButton = (DeepThinkButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = deepThinkButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id.fth);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DeepThinkButton deepThinkButton2 = (DeepThinkButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = deepThinkButton2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id.ftd);
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        smartImageView.setTranslationX(C938603ev.LIZ(8));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "also(...)");
        this.f = smartImageView;
        C1200530hEm c1200530hEmLIZ = LIZ();
        if (c1200530hEmLIZ != null && (c1202560hI3Yk12 = c1200530hEmLIZ.Yk1()) != null && (c1202610hI82 = c1202560hI3Yk12.LIZJ) != null) {
            C1202630hIA.LIZIZ(c1202610hI82.LJIILIIL);
        }
        C1200530hEm c1200530hEmLIZ2 = LIZ();
        if (c1200530hEmLIZ2 != null && (c1202560hI3Yk1 = c1200530hEmLIZ2.Yk1()) != null && (c1202610hI8 = c1202560hI3Yk1.LIZJ) != null) {
            C1202630hIA.LIZ(c1202610hI8.LJIILJJIL);
            C1202630hIA.LIZJ(fragmentActivity);
        }
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        if (searchAiViewModelLIZIZ != null && (mutableLiveData = searchAiViewModelLIZIZ.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LLLLII();
        } else {
            LLLLLZIL();
        }
        LIZJ();
        LJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(deepThinkButton, new ACListenerS40S0100000_2(this, 3678));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 3679));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(deepThinkButton2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.deepthink.SearchAiDeepThinkModule.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass5.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZ(AnonymousClass5 anonymousClass5, View view) {
                Integer num;
                NextLiveData nextLiveData3;
                anonymousClass5.getClass();
                String simpleName = null;
                if (!C0KOO.LIZ()) {
                    SearchAiDeepThinkModule searchAiDeepThinkModule = SearchAiDeepThinkModule.this;
                    SearchAiDeepThinkModule searchAiDeepThinkModule2 = SearchAiDeepThinkModule.this;
                    FragmentActivity fragmentActivity2 = searchAiDeepThinkModule2.a;
                    SearchAiViewModel searchAiViewModelLIZIZ2 = searchAiDeepThinkModule2.LIZIZ();
                    if (searchAiViewModelLIZIZ2 != null && (nextLiveData3 = searchAiViewModelLIZIZ2.e) != null) {
                        num = (Integer) nextLiveData3.getValue();
                    } else {
                        num = null;
                    }
                    searchAiDeepThinkModule.g = new C1186140grZ(fragmentActivity2, num, new ALambdaS910S0100000_26(SearchAiDeepThinkModule.this, 341), new ALambdaS857S0100000_26(SearchAiDeepThinkModule.this, 683));
                    SearchAiDeepThinkModule searchAiDeepThinkModule3 = SearchAiDeepThinkModule.this;
                    C1186140grZ c1186140grZ = searchAiDeepThinkModule3.g;
                    if (c1186140grZ != null) {
                        c1186140grZ.LIZ(0, 0, searchAiDeepThinkModule3.e);
                    }
                    SearchAiDeepThinkModule.this.LJI(true);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.deepthink.SearchAiDeepThinkModule$5", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_module_deepthink_SearchAiDeepThinkModule$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (nextLiveData2 = searchAiViewModelLIZIZ2.d) != null) {
            nextLiveData2.observe(fragmentActivity, new AObserverS256S0100000_26(this, 60));
        }
        SearchAiViewModel searchAiViewModelLIZIZ3 = LIZIZ();
        if (searchAiViewModelLIZIZ3 != null && (nextLiveData = searchAiViewModelLIZIZ3.e) != null) {
            nextLiveData.observe(fragmentActivity, new AObserverS256S0100000_26(this, 61));
        }
        TimonTransmit.android_view_View_postDelayed(bottomLayout, new Runnable() { // from class: X.0hID
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Boolean bool;
                C1202560hI3 c1202560hI3Yk13;
                EnterMobParams enterMobParams;
                NextLiveData nextLiveData3;
                SearchAiViewModel searchAiViewModelLIZIZ4 = this.a.LIZIZ();
                String enterFrom = null;
                if (searchAiViewModelLIZIZ4 != null && (nextLiveData3 = searchAiViewModelLIZIZ4.d) != null) {
                    bool = (Boolean) nextLiveData3.getValue();
                } else {
                    bool = null;
                }
                C1200530hEm c1200530hEmLIZ3 = this.a.LIZ();
                if (c1200530hEmLIZ3 != null && (c1202560hI3Yk13 = c1200530hEmLIZ3.Yk1()) != null && (enterMobParams = c1202560hI3Yk13.LIZ) != null) {
                    enterFrom = enterMobParams.getEnterFrom();
                }
                C1202110hHK.LIZLLL("ai_chat", enterFrom, bool, C897670Z3i.LIZIZ("a1128.b91781.c16225", this.a.LIZIZ()));
            }
        }, 100L);
    }
}
