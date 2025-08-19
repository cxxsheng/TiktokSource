package com.tt.miniapp.video.plugin.feature.toolbar.v2;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.ttvideoengine.Resolution;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalSelectorDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ResolutionPanel {
    public static final Companion Companion = new Companion();
    public final Context context;
    public NormalControlPanelLayout frameLayout;
    public boolean isShowing;
    public OnResolutionSelectListener onResolutionSelectListener;

    public static final class Companion {
    }

    public interface OnResolutionSelectListener {
        void onResolutionSelect(Resolution resolution);
    }

    public final Context getContext() {
        return this.context;
    }

    public final NormalControlPanelLayout getFrameLayout() {
        return this.frameLayout;
    }

    public final OnResolutionSelectListener getOnResolutionSelectListener() {
        return this.onResolutionSelectListener;
    }

    public final void dismiss() {
        this.frameLayout.dismiss();
    }

    public final VideoSpeedControlPanel.OnDismissListener getOnDismissListener() {
        return this.frameLayout.getOnDismissListener();
    }

    public final boolean isShowing() {
        return this.frameLayout.isShowing();
    }

    public final void setOnResolutionSelectListener(OnResolutionSelectListener onResolutionSelectListener) {
        this.onResolutionSelectListener = onResolutionSelectListener;
    }

    public final void setShowing(boolean z) {
        this.isShowing = z;
    }

    public final void setFrameLayout(NormalControlPanelLayout normalControlPanelLayout) {
        Intrinsics.checkNotNullParameter(normalControlPanelLayout, "<set-?>");
        this.frameLayout = normalControlPanelLayout;
    }

    public final void setOnDismissListener(VideoSpeedControlPanel.OnDismissListener onDismissListener) {
        this.frameLayout.setOnDismissListener(onDismissListener);
    }

    public ResolutionPanel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.frameLayout = new NormalControlPanelLayout(context);
    }

    private final List<NormalControlPanelLayout.PanelData> getResolutionDataList(VideoResolutionHelper.ResolutionInfo[] resolutionInfoArr) {
        ArrayList arrayList = new ArrayList();
        for (VideoResolutionHelper.ResolutionInfo resolutionInfo : resolutionInfoArr) {
            String itemText = VideoResolutionHelper.getItemText(this.context, resolutionInfo.resolution);
            if (itemText != null) {
                Resolution resolution = resolutionInfo.resolution;
                Intrinsics.checkNotNullExpressionValue(resolution, "resolutionInfo.resolution");
                arrayList.add(new NormalControlPanelLayout.PanelData(resolution, itemText, Float.valueOf(15.0f), null, null));
            }
        }
        return arrayList;
    }

    public final boolean show(Resolution resolution, VideoResolutionHelper.ResolutionInfo[] supportResolutions) throws Throwable {
        Intrinsics.checkNotNullParameter(supportResolutions, "supportResolutions");
        VideoResolutionHelper.ResolutionInfo[] newResolutionArray = VideoResolutionHelper.sortAndFilter(supportResolutions);
        Intrinsics.checkNotNullExpressionValue(newResolutionArray, "newResolutionArray");
        if (newResolutionArray.length == 0) {
            BdpLogger.e("ResolutionPanel", "show: resolutionArray is empty");
            return false;
        }
        NormalControlPanelLayout normalControlPanelLayout = this.frameLayout;
        List<NormalControlPanelLayout.PanelData> resolutionDataList = getResolutionDataList(newResolutionArray);
        Object obj = resolution;
        if (resolution == null) {
            obj = new Object();
        }
        normalControlPanelLayout.show(resolutionDataList, obj, new ALambdaS931S0100000_47(this, 122));
        return true;
    }

    public final void showDialog(MiniAppContext miniAppContext, Resolution currentResolution, VideoResolutionHelper.ResolutionInfo[] supportResolutions) {
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
        Intrinsics.checkNotNullParameter(supportResolutions, "supportResolutions");
        FragmentActivity currentNotFinishedActivity = miniAppContext.getCurrentNotFinishedActivity();
        if (currentNotFinishedActivity == null) {
            return;
        }
        VideoResolutionHelper.ResolutionInfo[] newResolutionArray = VideoResolutionHelper.sortAndFilter(supportResolutions);
        Intrinsics.checkNotNullExpressionValue(newResolutionArray, "newResolutionArray");
        if (newResolutionArray.length == 0) {
            BdpLogger.e("ResolutionPanel", "showDialog: resolutionArray is empty");
            return;
        }
        ArrayList arrayList = new ArrayList(newResolutionArray.length);
        for (VideoResolutionHelper.ResolutionInfo resolutionInfo : newResolutionArray) {
            Resolution resolution = resolutionInfo.resolution;
            String itemText = VideoResolutionHelper.getItemText(this.context, resolution);
            if (itemText == null) {
                itemText = "";
            }
            arrayList.add(new NormalSelectorDialog.SelectorData(resolution, itemText));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new NormalSelectorDialog(currentNotFinishedActivity, arrayList, currentResolution, new ALambdaS931S0100000_47(this, 123)));
    }
}
