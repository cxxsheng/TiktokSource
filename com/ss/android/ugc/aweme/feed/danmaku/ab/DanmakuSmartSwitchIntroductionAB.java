package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

@ABKey("danmaku_smart_switch_introduction")
/* loaded from: classes14.dex */
public final class DanmakuSmartSwitchIntroductionAB {

    @Group(isDefault = true, value = "默认值")
    public static final Config LIZ = new Config("什么是智能防遮？", "开启后，会根据视频遮挡程度，减少弹幕展示数量，提供更沉浸观看体验", "https://p3.douyinpic.com/aweme-client-static-resource/danmaku_smart_switch_panel_20250530.png~tplv-obj.image");
    public static final Lazy LIZIZ = FeedDescExternalKt.LIZLLL(AFLambdaS318S0000000_20.get$arr$(281));

    public static final class Config {

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public final String content;

        @SerializedName("cover_link_android")
        public final String cover;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        private Object[] getObjects() {
            return new Object[]{this.title, this.content, this.cover};
        }

        public final Config copy(String title, String content, String cover) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(cover, "cover");
            return new Config(title, content, cover);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("DanmakuSmartSwitchIntroductionAB$Config:%s,%s,%s", getObjects());
        }

        public final String getContent() {
            return this.content;
        }

        public final String getCover() {
            return this.cover;
        }

        public final String getTitle() {
            return this.title;
        }

        public Config() {
            this("什么是智能防遮？", "开启后，会根据视频遮挡程度，减少弹幕展示数量，提供更沉浸观看体验", "https://p3.douyinpic.com/aweme-client-static-resource/danmaku_smart_switch_panel_20250530.png~tplv-obj.image");
        }

        public Config(String title, String content, String cover) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(cover, "cover");
            this.title = title;
            this.content = content;
            this.cover = cover;
        }
    }
}
