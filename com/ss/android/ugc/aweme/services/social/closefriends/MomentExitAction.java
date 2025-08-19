package com.ss.android.ugc.aweme.services.social.closefriends;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class MomentExitAction {

    public static final class BackToShoot extends MomentExitAction {
        public static final BackToShoot INSTANCE = new BackToShoot();
    }

    public static final class Scroll2FeedFirst extends MomentExitAction {
        public static final Scroll2FeedFirst INSTANCE = new Scroll2FeedFirst();
    }

    public static final class FinishSelf extends MomentExitAction {
        public final boolean isFromExchange;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isFromExchange)};
        }

        public final FinishSelf copy(boolean z) {
            return new FinishSelf(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FinishSelf) {
                return CheckNpe.checkEqual(((FinishSelf) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("MomentExitAction$FinishSelf:%s", getObjects());
        }

        public final boolean isFromExchange() {
            return this.isFromExchange;
        }

        public FinishSelf() {
            this(true);
        }

        public FinishSelf(boolean z) {
            this.isFromExchange = z;
        }
    }

    public static final class Scroll2Feed extends MomentExitAction {
        public final String convId;
        public final boolean isFromPublish;
        public final long replyShootMsgId;

        public final Scroll2Feed copy(String str, long j, boolean z) {
            return new Scroll2Feed(str, j, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Scroll2Feed)) {
                return false;
            }
            Scroll2Feed scroll2Feed = (Scroll2Feed) obj;
            return Intrinsics.areEqual(this.convId, scroll2Feed.convId) && this.replyShootMsgId == scroll2Feed.replyShootMsgId && this.isFromPublish == scroll2Feed.isFromPublish;
        }

        public int hashCode() {
            String str = this.convId;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.replyShootMsgId;
            return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.isFromPublish ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scroll2Feed(convId=");
            sb.append(this.convId);
            sb.append(", replyShootMsgId=");
            sb.append(this.replyShootMsgId);
            sb.append(", isFromPublish=");
            sb.append(this.isFromPublish);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getConvId() {
            return this.convId;
        }

        public final long getReplyShootMsgId() {
            return this.replyShootMsgId;
        }

        public final boolean isFromPublish() {
            return this.isFromPublish;
        }

        public Scroll2Feed() {
            this(null, 0L, true);
        }

        public Scroll2Feed(String str, long j, boolean z) {
            this.convId = str;
            this.replyShootMsgId = j;
            this.isFromPublish = z;
        }
    }
}
