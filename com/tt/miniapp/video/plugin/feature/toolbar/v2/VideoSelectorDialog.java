package com.tt.miniapp.video.plugin.feature.toolbar.v2;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.Resolution;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalSelectorDialog;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public class VideoSelectorDialog {

    public interface VideoSelectorDialogCallback<T> {
        void onSelected(T t2);
    }

    public <T> void showMoreDialog(MiniAppContext miniAppContext, boolean z, boolean z2, boolean z3, Resolution resolution, final VideoSelectorDialogCallback<T> videoSelectorDialogCallback) {
        if (miniAppContext == null) {
            BdpLogger.e("VideoSelectorDialog", "showMoreDialog, miniAppContext is null");
            return;
        }
        if (miniAppContext.getApplicationContext() == null) {
            BdpLogger.e("VideoSelectorDialog", "showMoreDialog, miniAppContext.getApplicationContext() is null");
            return;
        }
        FragmentActivity currentNotFinishedActivity = miniAppContext.getCurrentNotFinishedActivity();
        if (currentNotFinishedActivity == null) {
            BdpLogger.e("VideoSelectorDialog", "showMoreDialog, activity is null");
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (z3) {
            arrayList.add(new NormalSelectorDialog.SelectorData(1, miniAppContext.getApplicationContext().getString(R.string.__res_0x7f11596a)));
        }
        if (z) {
            arrayList.add(new NormalSelectorDialog.SelectorData(2, miniAppContext.getApplicationContext().getString(R.string.__res_0x7f115b52)));
        }
        if (z2) {
            arrayList.add(new NormalSelectorDialog.SelectorData(3, VideoResolutionHelper.getLabelText(miniAppContext.getApplicationContext(), resolution)));
        }
        if (arrayList.isEmpty()) {
            BdpLogger.e("VideoSelectorDialog", "showMoreDialog, dataList is empty");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new NormalSelectorDialog(currentNotFinishedActivity, arrayList, null, new Function1<Integer, Unit>() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSelectorDialog.1
                @Override // kotlin.jvm.functions.Function1
                public Unit invoke(Integer num) {
                    VideoSelectorDialogCallback videoSelectorDialogCallback2 = videoSelectorDialogCallback;
                    if (videoSelectorDialogCallback2 != null) {
                        videoSelectorDialogCallback2.onSelected(num);
                        return null;
                    }
                    return null;
                }
            }));
        }
    }
}
