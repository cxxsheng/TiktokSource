package com.bytedance.bdp.app.miniapp.bdpservice.anchor;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class BdpAnchorConfig {

    public static final class Builder {
        public final Builder setAction(String action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return this;
        }

        public final Builder setBackgroundColor(String str) {
            return this;
        }

        public final Builder setChannel(String str) {
            return this;
        }

        public final Builder setExtra(String str) {
            return this;
        }

        public final Builder setTitle(String str) {
            return this;
        }

        public final BdpAnchorConfig build() {
            return new BdpAnchorConfig(this);
        }
    }

    public BdpAnchorConfig(Builder builder) {
        builder.getClass();
    }
}
