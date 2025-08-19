package com.bytedance.im.core.client;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetUserMsgParams {
    public Function2<? super Boolean, ? super Boolean, Unit> callback;
    public final String from;
    public final Long lastNotConnectTime;
    public final int reason;
    public final boolean withAll;
    public final boolean withCmd;
    public final boolean withConsult;
    public final boolean withMarkRead;
    public final boolean withRecent;
    public final boolean withStrange;
    public final boolean withThread;
    public final boolean withThreadRead;

    public static final class Builder {
        public Function2<? super Boolean, ? super Boolean, Unit> callback;
        public String from = "";
        public Long lastNotConnectTime;
        public int reason;
        public boolean withAll;
        public boolean withCmd;
        public boolean withConsult;
        public boolean withMarkRead;
        public boolean withRecent;
        public boolean withStrange;
        public boolean withThread;
        public boolean withThreadRead;

        public final Builder withAll() {
            this.withAll = true;
            return this;
        }

        public final Builder withCmd() {
            this.withCmd = true;
            return this;
        }

        public final Builder withConsult() {
            this.withConsult = true;
            return this;
        }

        public final Builder withMarkRead() {
            this.withMarkRead = true;
            return this;
        }

        public final Builder withRecent() {
            this.withRecent = true;
            return this;
        }

        public final Builder withStrange() {
            this.withStrange = true;
            return this;
        }

        public final Builder withThread() {
            this.withThread = true;
            return this;
        }

        public final Function2<Boolean, Boolean, Unit> getCallback() {
            return this.callback;
        }

        public final String getFrom() {
            return this.from;
        }

        public final Long getLastNotConnectTime() {
            return this.lastNotConnectTime;
        }

        public final int getReason() {
            return this.reason;
        }

        public final boolean getWithAll() {
            return this.withAll;
        }

        public final boolean getWithCmd() {
            return this.withCmd;
        }

        public final boolean getWithConsult() {
            return this.withConsult;
        }

        public final boolean getWithMarkRead() {
            return this.withMarkRead;
        }

        public final boolean getWithRecent() {
            return this.withRecent;
        }

        public final boolean getWithStrange() {
            return this.withStrange;
        }

        public final boolean getWithThread() {
            return this.withThread;
        }

        public final boolean getWithThreadRead() {
            return this.withThreadRead;
        }

        public final GetUserMsgParams build() {
            return new GetUserMsgParams(this);
        }

        public final Builder withThreadRead() {
            this.withThreadRead = this.withThreadRead;
            return this;
        }

        public final Builder callback(Function2<? super Boolean, ? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callback = callback;
            return this;
        }

        public final Builder from(String enterFrom) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.from = enterFrom;
            return this;
        }

        public final Builder lastNotConnectTime(long j) {
            this.lastNotConnectTime = Long.valueOf(j);
            return this;
        }

        public Builder(int i) {
            this.reason = i;
        }
    }

    public final Function2<Boolean, Boolean, Unit> getCallback() {
        return this.callback;
    }

    public final String getFrom() {
        return this.from;
    }

    public final Long getLastNotConnectTime() {
        return this.lastNotConnectTime;
    }

    public final int getReason() {
        return this.reason;
    }

    public final boolean getWithAll() {
        return this.withAll;
    }

    public final boolean getWithCmd() {
        return this.withCmd;
    }

    public final boolean getWithConsult() {
        return this.withConsult;
    }

    public final boolean getWithMarkRead() {
        return this.withMarkRead;
    }

    public final boolean getWithRecent() {
        return this.withRecent;
    }

    public final boolean getWithStrange() {
        return this.withStrange;
    }

    public final boolean getWithThread() {
        return this.withThread;
    }

    public final boolean getWithThreadRead() {
        return this.withThreadRead;
    }

    public final void setCallback(Function2<? super Boolean, ? super Boolean, Unit> function2) {
        this.callback = function2;
    }

    public GetUserMsgParams(Builder builder) {
        this(builder.getReason(), builder.getFrom(), builder.getWithAll(), builder.getWithStrange(), builder.getWithRecent(), builder.getWithMarkRead(), builder.getWithCmd(), builder.getWithConsult(), builder.getCallback(), builder.getLastNotConnectTime(), builder.getWithThread(), builder.getWithThreadRead());
    }

    public GetUserMsgParams(int i, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Function2<? super Boolean, ? super Boolean, Unit> function2, Long l, boolean z7, boolean z8) {
        this.reason = i;
        this.from = str;
        this.withAll = z;
        this.withStrange = z2;
        this.withRecent = z3;
        this.withMarkRead = z4;
        this.withCmd = z5;
        this.withConsult = z6;
        this.callback = function2;
        this.lastNotConnectTime = l;
        this.withThread = z7;
        this.withThreadRead = z8;
    }
}
