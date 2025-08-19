package com.ss.android.ugc.aweme.modules.videoInfo.panel;

import X.AnonymousClass0944;
import X.C092T;
import X.C1214150hak;
import X.C1686330tsK;
import X.C1DW4;
import X.C2314008vH;
import X.C2314108vI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS144S0100000_4;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoEpisodeAdapter;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.vh.SmoothScrollToCenterLayoutManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.vm.LongVideoViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS149S0101000_1;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class LongVideoEpisodeDialogPanel extends AbsBottomDialogPanel {
    public final AnonymousClass0944 infoParams;
    public final Lazy longVideoVM$delegate;
    public FpsRecyclerView mContentView;
    public final Observer<C1686330tsK> observer;
    public DialogInterface.OnShowListener onShowListener;
    public final C2314108vI panelParams;

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public String getInfoType() {
        return "episode";
    }

    public final Observer<C1686330tsK> getObserver() {
        return this.observer;
    }

    private final LongVideoViewModel getLongVideoVM() {
        return (LongVideoViewModel) this.longVideoVM$delegate.getValue();
    }

    private final View getContentView() {
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct2;
        Integer numValueOf;
        AlbumInfoStruct albumInfoStruct3;
        Integer numValueOf2;
        View view;
        View rootView;
        final FrameLayout frameLayout;
        LVideoBriefStruct lVideoBriefStruct2 = this.infoParams.a;
        LongVideoEpisodeAdapter longVideoEpisodeAdapter = null;
        C092T c092t = null;
        C092T c092t2 = null;
        List<EpisodeInfoStructNew> list = null;
        LongVideoEpisodeAdapter longVideoEpisodeAdapter2 = null;
        List<EpisodeInfoStructNew> list2 = null;
        if (lVideoBriefStruct2 != null) {
            albumInfoStruct = lVideoBriefStruct2.albumInfo;
        } else {
            albumInfoStruct = null;
        }
        FpsRecyclerView fpsRecyclerView = new FpsRecyclerView(getContext(), null);
        this.mContentView = fpsRecyclerView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fpsRecyclerView, new FrameLayout.LayoutParams(-1, -2));
        if (getMIsInPadLandscapeOptimizeMode() && (view = getView()) != null && (rootView = view.getRootView()) != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._01l_res_0x7f0aafd1)) != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0924
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height;
                    View rootView2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View view2 = this.a.getView();
                    if (view2 != null && (rootView2 = view2.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.v_e_res_0x7f0a918a)) != null) {
                        height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                    } else {
                        height = 0;
                    }
                    int height2 = frameLayout.getHeight();
                    FpsRecyclerView fpsRecyclerView2 = this.a.mContentView;
                    if (fpsRecyclerView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fpsRecyclerView2, new FrameLayout.LayoutParams(-1, height - height2));
                    }
                }
            });
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (Intrinsics.areEqual(this.panelParams.LIZIZ, "livesdk_co_play")) {
            LVideoBriefStruct lVideoBriefStruct3 = this.infoParams.a;
            if (lVideoBriefStruct3 != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null && (numValueOf2 = Integer.valueOf(albumInfoStruct3.pattern)) != null && numValueOf2.intValue() == 1) {
                if (albumInfoStruct != null) {
                    c092t = new C092T(this, C2314008vH.LIZJ(3, this.infoParams.b), this.infoParams, this.panelParams);
                }
                fpsRecyclerView.setAdapter(c092t);
                fpsRecyclerView.setLayoutManager(new SmoothScrollToCenterLayoutManager(fpsRecyclerView.getContext()));
                return fpsRecyclerView;
            }
            if (albumInfoStruct != null) {
                c092t2 = new C092T(this, C2314008vH.LIZJ(2, this.infoParams.b), this.infoParams, this.panelParams);
            }
            fpsRecyclerView.setAdapter(c092t2);
            fpsRecyclerView.setLayoutManager(new GridLayoutManager(fpsRecyclerView.getContext(), 5));
            float f = 16;
            fpsRecyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return fpsRecyclerView;
        }
        AnonymousClass0944 value = getLongVideoVM().b.getValue();
        if (value != null && (lVideoBriefStruct = value.a) != null && (albumInfoStruct2 = lVideoBriefStruct.albumInfo) != null && (numValueOf = Integer.valueOf(albumInfoStruct2.pattern)) != null && numValueOf.intValue() == 1) {
            if (albumInfoStruct != null) {
                if (value != null) {
                    list = value.b;
                }
                longVideoEpisodeAdapter2 = new LongVideoEpisodeAdapter(activity, albumInfoStruct, C2314008vH.LIZJ(3, list));
            }
            fpsRecyclerView.setAdapter(longVideoEpisodeAdapter2);
            fpsRecyclerView.setLayoutManager(new SmoothScrollToCenterLayoutManager(fpsRecyclerView.getContext()));
        } else {
            if (albumInfoStruct != null) {
                if (value != null) {
                    list2 = value.b;
                }
                longVideoEpisodeAdapter = new LongVideoEpisodeAdapter(activity, albumInfoStruct, C2314008vH.LIZJ(2, list2));
            }
            fpsRecyclerView.setAdapter(longVideoEpisodeAdapter);
            fpsRecyclerView.setLayoutManager(new GridLayoutManager(fpsRecyclerView.getContext(), 5));
            if (IPadUIService.LIZ.getInstance().LIZ()) {
                IPadCommonServiceDelegate.INSTANCE.executeOperationInDifferentMode(new ALambdaS832S0100000_1(fpsRecyclerView, 355), new ALambdaS149S0101000_1(fpsRecyclerView, 5, 4));
            } else {
                IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS832S0100000_1(fpsRecyclerView, 356), new ALambdaS149S0101000_1(fpsRecyclerView, 5, 5));
            }
        }
        setAnchorPosition(fpsRecyclerView);
        return fpsRecyclerView;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.onShowListener = onShowListener;
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initContent(FrameLayout contentContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        contentContainer.addView(getContentView());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(this.onShowListener);
        return dialogOnCreateDialog;
    }

    private final View getTitleView(FrameLayout frameLayout) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2c94, frameLayout, false);
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initTopTitle(FrameLayout topTitleContainer) {
        Intrinsics.checkNotNullParameter(topTitleContainer, "topTitleContainer");
        View titleView = getTitleView(topTitleContainer);
        if (C1DW4.LIZIZ.LIZIZ()) {
            C1214150hak.LJFF(titleView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            C1214150hak.LJFF(titleView, 0);
        }
        topTitleContainer.addView(titleView);
        Intrinsics.checkNotNull(titleView);
        bindTopTitle(titleView);
    }

    private final void bindTopTitle(View view) {
        this.infoParams.getClass();
        LVideoBriefStruct lVideoBriefStruct = this.infoParams.a;
        if (lVideoBriefStruct != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(C2314008vH.LJ(lVideoBriefStruct, false));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f4k);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3204));
            if (C1DW4.LIZIZ.LIZIZ()) {
                C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0oe_res_0x7f0aadaa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C2314008vH.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.infoParams, Intrinsics.areEqual(this.panelParams.LIZIZ, "livesdk_co_play"));
    }

    private final void setAnchorPosition(RecyclerView recyclerView) {
        Aweme aweme;
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        if (Intrinsics.areEqual(this.panelParams.LIZIZ, "livesdk_co_play")) {
            Aweme aweme2 = this.panelParams.LIZ;
            if (aweme2 != null) {
                LVideoBriefStruct lVideoBriefStruct = aweme2.lvideoBrief;
                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                    str = episodeInfoStructNew.episodeId;
                } else {
                    str = null;
                }
                C2314008vH.LJIIIIZZ(recyclerView, str, this.infoParams.b);
                return;
            }
            return;
        }
        C1686330tsK value = getRelatedVideoViewModel().d.getValue();
        if (value == null || (aweme = value.a) == null) {
            return;
        }
        if (IPadUIService.LIZ.getInstance().LIZ()) {
            IPadCommonServiceDelegate.INSTANCE.executeOperationInDifferentMode(new ALambdaS279S0300000_4(recyclerView, aweme, this, 36), new ALambdaS279S0300000_4(recyclerView, aweme, this, 37));
        } else {
            IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS279S0300000_4(recyclerView, aweme, this, 38), new ALambdaS279S0300000_4(recyclerView, aweme, this, 39));
        }
    }

    public final void scrollToSelectItem(List<EpisodeInfoStructNew> list, Aweme aweme) {
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FpsRecyclerView fpsRecyclerView = this.mContentView;
        if (fpsRecyclerView != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                str = episodeInfoStructNew.episodeId;
            } else {
                str = null;
            }
            C2314008vH.LJIIIZ(fpsRecyclerView, str, list);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoEpisodeDialogPanel(AnonymousClass0944 infoParams, C2314108vI panelParams) {
        super(panelParams);
        Intrinsics.checkNotNullParameter(infoParams, "infoParams");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.infoParams = infoParams;
        this.panelParams = panelParams;
        this.longVideoVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 589));
        this.observer = new AObjectS144S0100000_4(this, 249);
    }
}
