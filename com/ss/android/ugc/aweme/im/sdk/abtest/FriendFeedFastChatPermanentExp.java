package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("im_friend_post_fast_chat_permanent")
/* loaded from: classes18.dex */
public final class FriendFeedFastChatPermanentExp {

    @Group(isDefault = true, value = "默认配置")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(494));

    public static final class Config {

        @SerializedName("block_fast_comment")
        public final int blockFastComment;

        @SerializedName("enter_show")
        public int enterShow;

        @SerializedName("avatar")
        public final int avatar = 1;

        @SerializedName("permanent")
        public final int permanent = 1;

        public final int getAvatar() {
            return this.avatar;
        }

        public final int getBlockFastComment() {
            return this.blockFastComment;
        }

        public final int getEnterShow() {
            return this.enterShow;
        }

        public final int getPermanent() {
            return this.permanent;
        }

        public final void setEnterShow(int i) {
            this.enterShow = i;
        }
    }

    public static boolean LIZ() {
        if (((Config) LIZIZ.getValue()).getEnterShow() != 0) {
            return true;
        }
        return false;
    }
}
