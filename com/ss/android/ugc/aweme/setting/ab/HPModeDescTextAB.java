package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;

@ABKey("hpmode_desctext_ab")
/* loaded from: classes13.dex */
public final class HPModeDescTextAB {

    @Group(isDefault = true)
    public static final HOModeTextConfig LIZ = new HOModeTextConfig();

    public static final class HOModeTextConfig {

        @SerializedName("superiorit_list")
        public String[] superioritList = {"1.更快的速度、更流畅的播放体验\n", "2.减少手机耗电、避免过热\n", "3.节省内存、减少设备负载"};

        @SerializedName("desc_list")
        public String[] descList = {"极速性能模式下将会为您关闭部分非核心功能:\n", "1.关闭首页电商类短视频推荐\n", "2.关闭首页主播开播时头像动效提醒\n", "3.关闭热点榜单\n", "4.关闭首页视频中地理位置信息等提示按钮\n", "5.关闭首页音乐滚动动效\n", "6.关闭首页视频底部热点区域\n", "7.关闭首页好友视频快捷评论框\n", "8.关闭首页视频分享按钮为好友头像\n", "9.关闭首页互动类短视频\n", "10.减少其他设备性能损耗"};

        public final String[] getDescList() {
            return this.descList;
        }

        public final String[] getSuperioritList() {
            return this.superioritList;
        }

        public final void setDescList(String[] strArr) {
            this.descList = strArr;
        }

        public final void setSuperioritList(String[] strArr) {
            this.superioritList = strArr;
        }
    }
}
