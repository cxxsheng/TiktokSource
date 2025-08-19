package com.tt.miniapp.video.plugin.feature.toolbar.v2;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.video.VideoPlaybackRateInfo;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalSelectorDialog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class VideoSpeedControlPanel implements IVideoSpeedControlPanel {
    public static final Companion Companion = new Companion();
    public final Context context;
    public FrameLayout frameLayout;
    public boolean isShowing;
    public List<NormalControlPanelLayout.PanelData> mSpeedDataList;
    public OnSpeedSelectListener onSpeedSelectListener;
    public float speed;

    public static final class Companion {
    }

    public enum Layout {
        FULLSCREEN,
        NORMAL,
        SMALL
    }

    public interface OnDismissListener {
        void onDismiss();
    }

    public interface OnSpeedSelectListener {
        void onSpeedSelect(float f);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public FrameLayout getFrameLayout() {
        return this.frameLayout;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public OnSpeedSelectListener getOnSpeedSelectListener() {
        return this.onSpeedSelectListener;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public float getSpeed() {
        return this.speed;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void dismiss() {
        FrameLayout frameLayout = getFrameLayout();
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout");
        ((NormalControlPanelLayout) frameLayout).dismiss();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public OnDismissListener getOnDismissListener() {
        FrameLayout frameLayout = getFrameLayout();
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout");
        return ((NormalControlPanelLayout) frameLayout).getOnDismissListener();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public boolean isShowing() {
        FrameLayout frameLayout = getFrameLayout();
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout");
        return ((NormalControlPanelLayout) frameLayout).isShowing();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public String getLabel() {
        for (NormalControlPanelLayout.PanelData panelData : this.mSpeedDataList) {
            if (Intrinsics.areEqual(panelData.getValue(), Float.valueOf(getSpeed()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(panelData.getPrimaryText());
                sb.append(panelData.getSecondaryText());
                return StringBuilderCache.release(sb);
            }
        }
        return "1X";
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void setOnSpeedSelectListener(OnSpeedSelectListener onSpeedSelectListener) {
        this.onSpeedSelectListener = onSpeedSelectListener;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void setShowing(boolean z) {
        this.isShowing = z;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void setSpeed(float f) {
        this.speed = f;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void setFrameLayout(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.frameLayout = frameLayout;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void setOnDismissListener(OnDismissListener onDismissListener) {
        FrameLayout frameLayout = getFrameLayout();
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout");
        ((NormalControlPanelLayout) frameLayout).setOnDismissListener(onDismissListener);
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void show(Layout fullscreen) throws Throwable {
        Intrinsics.checkNotNullParameter(fullscreen, "fullscreen");
        FrameLayout frameLayout = getFrameLayout();
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout");
        ((NormalControlPanelLayout) frameLayout).show(this.mSpeedDataList, Float.valueOf(getSpeed()), new ALambdaS931S0100000_47(this, 124));
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public void showDialog(MiniAppContext miniAppContext) {
        FragmentActivity currentNotFinishedActivity;
        if (miniAppContext != null && (currentNotFinishedActivity = miniAppContext.getCurrentNotFinishedActivity()) != null) {
            List<NormalControlPanelLayout.PanelData> list = this.mSpeedDataList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (NormalControlPanelLayout.PanelData panelData : list) {
                Object value = panelData.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(panelData.getPrimaryText());
                sb.append(panelData.getSecondaryText());
                arrayList.add(new NormalSelectorDialog.SelectorData(value, StringBuilderCache.release(sb)));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new NormalSelectorDialog(currentNotFinishedActivity, arrayList, Float.valueOf(getSpeed()), new ALambdaS931S0100000_47(this, 125)));
        }
    }

    public VideoSpeedControlPanel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.frameLayout = new NormalControlPanelLayout(context);
        this.speed = 1.0f;
        this.mSpeedDataList = CollectionsKt__CollectionsKt.listOf((Object[]) new NormalControlPanelLayout.PanelData[]{new NormalControlPanelLayout.PanelData(Float.valueOf(2.0f), "2", null, "x", null), new NormalControlPanelLayout.PanelData(Float.valueOf(1.5f), "1.5", null, "x", null), new NormalControlPanelLayout.PanelData(Float.valueOf(1.25f), "1.25", null, "x", null), new NormalControlPanelLayout.PanelData(Float.valueOf(1.0f), ProfileManager.VERSION, null, "x", context.getString(R.string.__res_0x7f115b55)), new NormalControlPanelLayout.PanelData(Float.valueOf(0.75f), "0.75", null, "x", null)});
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel
    public JSONArray changePlaybackRateList(JSONArray jSONArray) {
        NormalControlPanelLayout.PanelData panelData;
        HashSet<Double> hashSetCheckAndConvert = VideoPlaybackRateInfo.INSTANCE.checkAndConvert(jSONArray);
        if (hashSetCheckAndConvert == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(hashSetCheckAndConvert.size());
        Iterator<Double> it = hashSetCheckAndConvert.iterator();
        while (it.hasNext()) {
            double dDoubleValue = it.next().doubleValue();
            if (dDoubleValue == 0.25d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(0.25f), "0.25", null, "x", null);
            } else if (dDoubleValue == 0.5d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(0.5f), "0.5", null, "x", null);
            } else if (dDoubleValue == 0.75d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(0.75f), "0.75", null, "x", null);
            } else if (dDoubleValue == 1.0d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(1.0f), ProfileManager.VERSION, null, "x", this.context.getString(R.string.__res_0x7f115b55));
            } else if (dDoubleValue == 1.25d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(1.25f), "1.25", null, "x", null);
            } else if (dDoubleValue == 1.5d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(1.5f), "1.5", null, "x", null);
            } else if (dDoubleValue == 1.75d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(1.75f), "1.75", null, "x", null);
            } else if (dDoubleValue == 2.0d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(2.0f), "2", null, "x", null);
            } else if (dDoubleValue == 2.5d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(2.5f), "2.5", null, "x", null);
            } else if (dDoubleValue == 2.75d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(2.75f), "2.75", null, "x", null);
            } else if (dDoubleValue == 3.0d) {
                panelData = new NormalControlPanelLayout.PanelData(Float.valueOf(3.0f), "3", null, "x", null);
            }
            arrayList.add(panelData);
        }
        List<NormalControlPanelLayout.PanelData> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel$changePlaybackRateList$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Object value = ((NormalControlPanelLayout.PanelData) t3).getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Float");
                Object value2 = ((NormalControlPanelLayout.PanelData) t2).getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Float");
                return ComparisonsKt__ComparisonsKt.compareValues((Float) value, (Float) value2);
            }
        });
        boolean z = !Arrays.equals(this.mSpeedDataList.toArray(new NormalControlPanelLayout.PanelData[0]), listSortedWith.toArray(new NormalControlPanelLayout.PanelData[0]));
        this.mSpeedDataList = listSortedWith;
        if (z) {
            return jSONArray;
        }
        return null;
    }
}
