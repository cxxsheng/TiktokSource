package com.ss.android.ugc.aweme.album.als.search;

import X.AnonymousClass0453;
import X.C0QU4;
import X.C0QU5;
import X.C0QX2;
import X.C1250304o6;
import X.C1868270ybm;
import X.C2234501CQz;
import X.C2268221DjV;
import X.C675420QUn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class AlbumSearchEntranceScene extends UIScene<C0QU5, C1250304o6> {
    public final C0QU4 a;
    public ViewGroup b;
    public final Lazy c;
    public RecyclerView d;
    public C675420QUn e;
    public final ACListenerS40S0100000_2 f;

    public final DuxSearchBar LLJJIJIIJIL() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxSearchBar) value;
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        super.onStart();
        int i2 = this.a.LIZ.invoke().q;
        int i3 = 0;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i2 & 2) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z || z4) {
            i3 = 1;
        }
        if ((z2 || z3) && ((i = i3 + 1) == 2 || i > 1)) {
            return;
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = DimensUtilKt.LIZ(Float.valueOf(8.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public AlbumSearchEntranceScene(C0QU4 dependency) {
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.a = dependency;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 139));
        this.f = new ACListenerS40S0100000_2(this, 1417);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QU5) obj).LIZ;
            }
        }), new ALambdaS900S0100000_16(this, 89));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QU5) obj).LIZIZ;
            }
        }), new ALambdaS900S0100000_16(this, 90));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QU5) obj).LIZJ;
            }
        }), new ALambdaS900S0100000_16(this, 91));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QU5) obj).LIZLLL;
            }
        }), new ALambdaS900S0100000_16(this, 92));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxSearchBar duxSearchBarLLJJIJIIJIL = LLJJIJIIJIL();
        DuxLineInputView duxInputView = duxSearchBarLLJJIJIIJIL.getDuxInputView();
        DuxLineInputView.Config config = duxSearchBarLLJJIJIIJIL.getDuxInputView().getConfig();
        config.setMode(3);
        boolean zLIZ = AlbumSearchTagModelKt.LIZ(this.a.LIZ.invoke().g5);
        Float fValueOf = Float.valueOf(1.15f);
        ViewGroup viewGroup = null;
        if (zLIZ) {
            ViewGroup viewGroup2 = this.b;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                viewGroup = viewGroup2;
            }
            LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
            View view2 = new View(linearLayout.getRootView().getContext());
            view2.setBackground(new ColorDrawable(521541667));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DimensUtilKt.LIZ(Double.valueOf(0.5d)), DimensUtilKt.LIZ(16));
            layoutParams.gravity = 16;
            linearLayout.addView(view2, layoutParams);
            TextView textView = new TextView(linearLayout.getRootView().getContext());
            textView.setText("搜索");
            textView.setIncludeFontPadding(false);
            textView.setTextSize(1, 15.0f);
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode()) {
                C0QX2.LIZIZ(textView, fValueOf);
            }
            textView.setTextColor(-15329245);
            textView.setPadding(DimensUtilKt.LIZ(12), DimensUtilKt.LIZ(6), DimensUtilKt.LIZ(12), DimensUtilKt.LIZ(6));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 314));
            AnonymousClass0453.LIZ(textView, 550);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 16;
            linearLayout.addView(textView, layoutParams2);
            config.LJFF = linearLayout;
        }
        duxInputView.P1(config);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(duxSearchBarLLJJIJIIJIL.getDuxInputView().getEditText(), new View.OnLongClickListener() { // from class: X.050c
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view3) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view3);
                }
                OperateMonitor.onLongClick(view3, ViewOnLongClickListenerC13243050c.class.getName());
                return LIZ(this, view3);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13243050c viewOnLongClickListenerC13243050c, View view3) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13243050c.toString());
                        sb.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.sea.AlbumSearchEntranceScene$onViewCreated$1$2", "com_ss_android_ugc_aweme_album_als_search_AlbumSearchEntranceScene$onViewCreated$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13243050c.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        duxSearchBarLLJJIJIIJIL.getDuxInputView().setMode(3, this.f);
        RelativeLayout prefixContainer = duxSearchBarLLJJIJIIJIL.getDuxInputView().getPrefixContainer();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(prefixContainer, this.f);
        prefixContainer.setImportantForAccessibility(2);
        AppCompatEditText editText = duxSearchBarLLJJIJIIJIL.getDuxInputView().getEditText();
        editText.setTextSize(1, 15.0f);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode()) {
            C0QX2.LIZIZ(editText, fValueOf);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            viewLIZIZ = C2234501CQz.LIZIZ(container.getContext(), R.layout.__res_0x7f0d1ee5, container, false, -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.sea.alb18", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            C1868270ybm.LIZJ.LJII(e);
        }
        if (viewLIZIZ instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewLIZIZ;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ee5, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.b = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }
}
