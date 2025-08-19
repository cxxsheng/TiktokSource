package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$TaskStaticExtra {

    @SerializedName("action_bar_conf")
    public HuolongguoTaskListApi$ActionBarStaticDataEntry actionBarConf;

    @SerializedName("emoji_names")
    public final List<String> emojiNames;

    @SerializedName("floating_bar_conf")
    public Map<Integer, HuolongguoTaskListApi$FloatingBarStaticDataEntry> floatingBarConfMap;

    @SerializedName("hot_task_info")
    public HuolongguoTaskListApi$HotTaskStaticInfo hotTaskInfo;

    @SerializedName("rain_id")
    public final String rainId;

    @SerializedName("scheme")
    public String scheme;

    @SerializedName("task_merge_page")
    public final HuolongguoTaskListApi$TaskMergePageEntry taskMergePage;

    public final HuolongguoTaskListApi$ActionBarStaticDataEntry getActionBarConf() {
        return this.actionBarConf;
    }

    public final List<String> getEmojiNames() {
        return this.emojiNames;
    }

    public final Map<Integer, HuolongguoTaskListApi$FloatingBarStaticDataEntry> getFloatingBarConfMap() {
        return this.floatingBarConfMap;
    }

    public final HuolongguoTaskListApi$HotTaskStaticInfo getHotTaskInfo() {
        return this.hotTaskInfo;
    }

    public final String getRainId() {
        return this.rainId;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final HuolongguoTaskListApi$TaskMergePageEntry getTaskMergePage() {
        return this.taskMergePage;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }

    public final void setActionBarConf(HuolongguoTaskListApi$ActionBarStaticDataEntry huolongguoTaskListApi$ActionBarStaticDataEntry) {
        this.actionBarConf = huolongguoTaskListApi$ActionBarStaticDataEntry;
    }

    public final void setFloatingBarConfMap(Map<Integer, HuolongguoTaskListApi$FloatingBarStaticDataEntry> map) {
        this.floatingBarConfMap = map;
    }

    public final void setHotTaskInfo(HuolongguoTaskListApi$HotTaskStaticInfo huolongguoTaskListApi$HotTaskStaticInfo) {
        this.hotTaskInfo = huolongguoTaskListApi$HotTaskStaticInfo;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }
}
