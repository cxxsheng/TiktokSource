package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.rectitle;

import X.AbstractC2201941Azt;
import X.C05SY;
import X.C05XU;
import X.C0XNL;
import X.C1368605Hd;
import X.C1370830lfS;
import X.C515340K2v;
import X.C765800TuB;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RecTitleScene extends AbstractC2201941Azt implements View.OnClickListener {
    public final NCChooseEditActivityParams a;
    public final ICoverEditData b;
    public final NewCoverMob c;
    public final EffectTextManager d;
    public final C765800TuB e;
    public RecyclerView f;
    public View g;
    public RelativeLayout h;
    public C1368605Hd i;
    public final Lazy j;
    public final Lazy k;
    public final Function2<RecCoverTitleBean, Boolean, Unit> l;

    public final void LLJJIJIL() {
        List<RecCoverTitleBean> value;
        String draftClipImageFilePath;
        EffectTextManager effectTextManager;
        EffectTextViewModel effectTextViewModel;
        EffectTextViewModel effectTextViewModel2;
        EffectTextViewModel effectTextViewModel3;
        MutableLiveData<List<RecCoverTitleBean>> mutableLiveData;
        EffectTextManager effectTextManager2 = this.d;
        if (effectTextManager2 != null && (effectTextViewModel3 = effectTextManager2.c) != null && (mutableLiveData = effectTextViewModel3.f) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value != null && !value.isEmpty()) {
            C1368605Hd c1368605Hd = this.i;
            if (c1368605Hd != null) {
                c1368605Hd.LLLLIL(value);
                return;
            }
            return;
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.h;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            EffectTextManager effectTextManager3 = this.d;
            if (effectTextManager3 != null && (effectTextViewModel2 = effectTextManager3.c) != null && effectTextViewModel2.f12446t) {
                View view2 = this.g;
                if (view2 != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            CoverClipParams coverClipParams = this.a.getCoverClipParams();
            if (coverClipParams == null || (draftClipImageFilePath = coverClipParams.getDraftClipImageFilePath()) == null || (effectTextManager = this.d) == null || (effectTextViewModel = effectTextManager.c) == null) {
                return;
            }
            effectTextViewModel.al1(this.b, draftClipImageFilePath, new ALambdaS860S0100000_29(this, 670), new ALambdaS860S0100000_29(this, 671));
            return;
        }
        Object value2 = this.j.getValue();
        String creationId = this.b.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        String uploadPath = this.b.getUploadPath();
        if (uploadPath != null) {
            str = uploadPath;
        }
        ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 503);
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 672);
        value2.getClass();
        C1370830lfS.LIZ(creationId, str, aLambdaS913S0100000_29, aLambdaS860S0100000_29, true);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, RecTitleScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public static void LLJJIJIIJIL(RecTitleScene recTitleScene, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick(recTitleScene.getView()) && view != null && view.getId() == R.id.z_x_res_0x7f0aab36) {
            recTitleScene.LLJJIJIL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(recTitleScene.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.rectitle.RecTitleScene", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_rectitle_RecTitleScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        EffectTextViewModel effectTextViewModel;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vic);
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_t_res_0x7f0aab32);
        } else {
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_s_res_0x7f0aab31);
            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_u_res_0x7f0aab33);
            DmtStatusView.Builder builder = new DmtStatusView.Builder(onGetSceneContext());
            builder.useDefaultLoadingView();
            dmtStatusView.setBuilder(builder);
            dmtStatusView.showLoading();
        }
        this.h = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_r_res_0x7f0aab30);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_x_res_0x7f0aab36);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            if (CoverTextEditorOptimizeExperiment.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new RelativeLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.getDpInt(102)));
            }
            if (CoverTextEditorOptimizeExperiment.LIZ()) {
                i = 2;
            } else {
                i = 3;
            }
            recyclerView.setLayoutManager(new StaggeredGridLayoutManager(i, 0));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1368605Hd c1368605Hd = new C1368605Hd(context, this.l);
            recyclerView.setAdapter(c1368605Hd);
            this.i = c1368605Hd;
            if (CoverTextEditorOptimizeExperiment.LIZ()) {
                recyclerView.addItemDecoration(new C05XU());
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                }
            } else {
                recyclerView.addItemDecoration(new C05SY());
            }
        }
        EffectTextManager effectTextManager = this.d;
        if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null) {
            effectTextViewModel.b.observe(this, new AObjectS166S0100000_29(this, 206));
            C1368605Hd c1368605Hd2 = this.i;
            if (c1368605Hd2 != null) {
                c1368605Hd2.f = new ALambdaS913S0100000_29(effectTextViewModel, BuildConfig.VERSION_CODE);
            }
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context2);
            if (lifecycleOwner != null) {
                effectTextViewModel.f.observe(lifecycleOwner, new C515340K2v(new ALambdaS913S0100000_29(this, 505)));
            }
        }
        LLJJIJIL();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d202d, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public RecTitleScene(NCChooseEditActivityParams params, ICoverEditData publishEditModel, NewCoverMob newCoverMob, EffectTextManager effectTextManager, C765800TuB c765800TuB) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        this.a = params;
        this.b = publishEditModel;
        this.c = newCoverMob;
        this.d = effectTextManager;
        this.e = c765800TuB;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(518));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(517));
        this.l = new ALambdaS966S0100000_29(this, 26);
    }
}
