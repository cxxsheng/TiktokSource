package com.bytedance.android.shopping.anchorv4.dto.business;

import X.C329630CpK;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VideoHolderItem implements Serializable {
    public C329630CpK localVideoModel;

    @SerializedName("tab_name")
    public final String tabName;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoModel video;

    public final String getTabName() {
        return this.tabName;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public VideoHolderItem() {
        this(null, null);
    }

    public final C329630CpK getVideoModel(PlayerViewScene scene) {
        VideoModel videoModel;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.localVideoModel == null && (videoModel = this.video) != null) {
            PlayAbilityUtil.LIZ.getClass();
            this.localVideoModel = PlayAbilityUtil.LIZ(videoModel, scene);
        }
        return this.localVideoModel;
    }

    public VideoHolderItem(String str, VideoModel videoModel) {
        this.tabName = str;
        this.video = videoModel;
    }
}
