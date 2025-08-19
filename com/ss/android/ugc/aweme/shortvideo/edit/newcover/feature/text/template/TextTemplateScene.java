package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.template;

import X.AbstractC1371610lgi;
import X.AbstractC2201941Azt;
import X.C0XNL;
import X.C1360230lOM;
import X.C1360270lOQ;
import X.C1360500lOn;
import X.C515350K2w;
import X.InterfaceC1359850lNk;
import Y.ASListenerS0S0001000_29;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class TextTemplateScene extends AbstractC2201941Azt implements View.OnClickListener {
    public final EffectTextManager a;
    public RecyclerView b;
    public RelativeLayout c;
    public RelativeLayout d;
    public GridLayoutManager e;
    public C1360230lOM f;
    public final RecyclerView.RecycledViewPool g = new RecyclerView.RecycledViewPool();

    public final void LLJJIJIL() {
        TextTemplateEffectHelper textTemplateEffectHelperLIZLLL;
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<C1360270lOQ> mutableLiveData;
        C1360270lOQ value;
        EffectTextManager effectTextManager = this.a;
        if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null && (mutableLiveData = effectTextViewModel.i) != null && (value = mutableLiveData.getValue()) != null) {
            LLJJJ(value);
            return;
        }
        RelativeLayout relativeLayout = this.c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        EffectTextManager effectTextManager2 = this.a;
        if (effectTextManager2 == null || (textTemplateEffectHelperLIZLLL = effectTextManager2.LIZLLL()) == null) {
            return;
        }
        textTemplateEffectHelperLIZLLL.LJII(new ALambdaS913S0100000_29(this, 507), new ALambdaS913S0100000_29(this, 508));
    }

    public TextTemplateScene(EffectTextManager effectTextManager) {
        this.a = effectTextManager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, TextTemplateScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public final void LLJJJ(C1360270lOQ c1360270lOQ) {
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<C1360270lOQ> mutableLiveData;
        if (c1360270lOQ == null) {
            return;
        }
        EffectTextManager effectTextManager = this.a;
        if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null && (mutableLiveData = effectTextViewModel.i) != null) {
            mutableLiveData.setValue(c1360270lOQ);
        }
        C1360230lOM c1360230lOM = this.f;
        if (c1360230lOM != null) {
            c1360230lOM.LLLLIL(c1360270lOQ);
        }
        C1360230lOM c1360230lOM2 = this.f;
        if (c1360230lOM2 != null) {
            c1360230lOM2.notifyDataSetChanged();
        }
    }

    public static void LLJJIJIIJIL(TextTemplateScene textTemplateScene, View view) {
        String simpleName;
        textTemplateScene.getClass();
        if (view != null && view.getId() == R.id.z_x_res_0x7f0aab36 && !NoDoubleClickUtils.isDoubleClick(textTemplateScene.getView())) {
            textTemplateScene.LLJJIJIL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(textTemplateScene.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.tem.TextTemplateScene", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_template_TextTemplateScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        EffectTextViewModel effectTextViewModel;
        SimpleItemAnimator simpleItemAnimator;
        EffectTextViewModel effectTextViewModel2;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData2;
        AbstractC1371610lgi value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ee_res_0x7f0aac16);
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_s_res_0x7f0aab31);
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_r_res_0x7f0aab30);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_x_res_0x7f0aab36);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_u_res_0x7f0aab33);
        DmtStatusView.Builder builder = new DmtStatusView.Builder(onGetSceneContext());
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        dmtStatusView.showLoading();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 4, 1, false);
        gridLayoutManager.setRecycleChildrenOnDetach(true);
        this.e = gridLayoutManager;
        new C1360500lOn(view.getContext());
        EffectTextManager effectTextManager = this.a;
        String strLIZIZ = null;
        if (effectTextManager != null) {
            effectTextViewModel = effectTextManager.c;
        } else {
            effectTextViewModel = null;
        }
        C1360230lOM c1360230lOM = new C1360230lOM(effectTextViewModel, "");
        c1360230lOM.c = new InterfaceC1359850lNk() { // from class: X.0lOl
            @Override // X.InterfaceC1359850lNk
            public final void LIZ() {
                EffectTextManager effectTextManager2 = this.LIZ.a;
                if (effectTextManager2 != null) {
                    effectTextManager2.LIZ();
                }
            }

            @Override // X.InterfaceC1359850lNk
            public final void LIZIZ(Effect effect) {
                EffectTextManager effectTextManager2;
                Intrinsics.checkNotNullParameter(effect, "effect");
                if (!NoDoubleClickUtils.LIZ(this.LIZ.b, 500L) && (effectTextManager2 = this.LIZ.a) != null) {
                    effectTextManager2.LJFF("", null, effect);
                }
            }
        };
        EffectTextManager effectTextManager2 = this.a;
        if (effectTextManager2 != null) {
            EffectTextViewModel effectTextViewModel3 = effectTextManager2.c;
            if (effectTextViewModel3 != null && (mutableLiveData2 = effectTextViewModel3.j) != null && (value = mutableLiveData2.getValue()) != null) {
                strLIZIZ = value.LIZ;
            }
            strLIZIZ = EffectTextManager.LIZIZ(strLIZIZ);
        }
        c1360230lOM.LLLLJI(strLIZIZ);
        this.f = c1360230lOM;
        EffectTextManager effectTextManager3 = this.a;
        if (effectTextManager3 != null && (effectTextViewModel2 = effectTextManager3.c) != null && (mutableLiveData = effectTextViewModel2.j) != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData.observe((ComponentActivity) activity, new C515350K2w(new ALambdaS913S0100000_29(this, 506)));
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(5);
            recyclerView.setRecycledViewPool(this.g);
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(this.e);
            recyclerView.setAdapter(this.f);
            recyclerView.setImportantForAccessibility(2);
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ra
                public final int a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    int i = this.a;
                    int i2 = (i * 5) / 4;
                    int i3 = childAdapterPosition % 4;
                    int i4 = i3 + 1;
                    outRect.left = (i * i4) - (i3 * i2);
                    outRect.right = (i2 * i4) - (i4 * i);
                    if (childAdapterPosition >= 4) {
                        outRect.top = i;
                    }
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS0S0001000_29(0));
        }
        LLJJIJIL();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d202f, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
