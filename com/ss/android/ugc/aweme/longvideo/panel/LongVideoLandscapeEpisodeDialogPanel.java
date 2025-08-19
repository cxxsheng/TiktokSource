package com.ss.android.ugc.aweme.longvideo.panel;

import X.AnonymousClass0944;
import X.C092T;
import X.C2314008vH;
import X.C2314108vI;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.vh.SmoothScrollToCenterLayoutManager;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LongVideoLandscapeEpisodeDialogPanel extends AbsRightDialogPanel {
    public final AnonymousClass0944 infoParams;
    public DialogInterface.OnShowListener onShowListener;
    public final C2314108vI panelParams;
    public RecyclerView recyclerView;

    @Override // com.ss.android.ugc.aweme.longvideo.panel.AbsRightDialogPanel
    public String getInfoType() {
        return "episode";
    }

    private final int getTitleLayout() {
        if (this.panelParams.LJI) {
            return R.layout.__res_0x7f0d2c57;
        }
        return R.layout.__res_0x7f0d2c94;
    }

    private final View getContentView() {
        AlbumInfoStruct albumInfoStruct;
        Integer numValueOf;
        AlbumInfoStruct albumInfoStruct2;
        LVideoBriefStruct lVideoBriefStruct = this.infoParams.a;
        C092T c092t = null;
        if (lVideoBriefStruct != null) {
            albumInfoStruct = lVideoBriefStruct.albumInfo;
        } else {
            albumInfoStruct = null;
        }
        FpsRecyclerView fpsRecyclerView = new FpsRecyclerView(getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fpsRecyclerView, new ViewGroup.LayoutParams(-1, -2));
        LVideoBriefStruct lVideoBriefStruct2 = this.infoParams.a;
        if (lVideoBriefStruct2 != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
            numValueOf = Integer.valueOf(albumInfoStruct2.pattern);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            if (albumInfoStruct != null) {
                c092t = new C092T(this, C2314008vH.LIZJ(3, this.infoParams.b), this.infoParams, this.panelParams);
            }
            fpsRecyclerView.setAdapter(c092t);
            fpsRecyclerView.setLayoutManager(new SmoothScrollToCenterLayoutManager(fpsRecyclerView.getContext()));
        } else {
            if (albumInfoStruct != null) {
                c092t = new C092T(this, C2314008vH.LIZJ(2, this.infoParams.b), this.infoParams, this.panelParams);
            }
            fpsRecyclerView.setAdapter(c092t);
            fpsRecyclerView.setLayoutManager(new GridLayoutManager(fpsRecyclerView.getContext(), 4));
            float f = 16;
            fpsRecyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        setAnchorPosition(fpsRecyclerView);
        return fpsRecyclerView;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.onShowListener = onShowListener;
    }

    @Override // com.ss.android.ugc.aweme.longvideo.panel.AbsRightDialogPanel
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

    private final View getTitleView(FrameLayout frameLayout) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getTitleLayout(), frameLayout, false);
        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new Runnable() { // from class: X.03e4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f4k);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void setAnchorPosition(RecyclerView recyclerView) {
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        Aweme aweme = this.panelParams.LIZ;
        if (aweme != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                str = episodeInfoStructNew.episodeId;
            } else {
                str = null;
            }
            C2314008vH.LJIIIIZZ(recyclerView, str, this.infoParams.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.panel.AbsRightDialogPanel
    public void initTopTitle(FrameLayout topTitleContainer) throws Throwable {
        Intrinsics.checkNotNullParameter(topTitleContainer, "topTitleContainer");
        View titleView = getTitleView(topTitleContainer);
        topTitleContainer.addView(titleView);
        Intrinsics.checkNotNull(titleView);
        bindTopTitle(titleView);
    }

    private final void bindTopTitle(View view) {
        LVideoBriefStruct lVideoBriefStruct = this.infoParams.a;
        if (lVideoBriefStruct != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(C2314008vH.LJ(lVideoBriefStruct, false));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0oe_res_0x7f0aadaa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C2314008vH.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.infoParams, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoLandscapeEpisodeDialogPanel(AnonymousClass0944 infoParams, C2314108vI panelParams) {
        super(panelParams);
        Intrinsics.checkNotNullParameter(infoParams, "infoParams");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.infoParams = infoParams;
        this.panelParams = panelParams;
    }

    public final void scrollToSelectItem(List<EpisodeInfoStructNew> list, Aweme aweme) {
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                str = episodeInfoStructNew.episodeId;
            } else {
                str = null;
            }
            C2314008vH.LJIIIZ(recyclerView, str, list);
        }
    }
}
