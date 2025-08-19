package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar;

import X.C05I4;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SayHelloState extends C05I4 {
    public final List<Emoji> emoji;
    public final String helloTips;
    public final boolean visible;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.visible), this.emoji, this.helloTips};
    }

    public final SayHelloState copy(boolean z, List<? extends Emoji> emoji, String helloTips) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(helloTips, "helloTips");
        return new SayHelloState(z, emoji, helloTips);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SayHelloState) {
            return CheckNpe.checkEqual(((SayHelloState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SayHelloState:%s,%s,%s", getObjects());
    }

    public final List<Emoji> getEmoji() {
        return this.emoji;
    }

    public final String getHelloTips() {
        return this.helloTips;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public SayHelloState() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), "打个招呼，开始聊天吧");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SayHelloState(boolean z, List<? extends Emoji> emoji, String helloTips) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(helloTips, "helloTips");
        this.visible = z;
        this.emoji = emoji;
        this.helloTips = helloTips;
    }
}
