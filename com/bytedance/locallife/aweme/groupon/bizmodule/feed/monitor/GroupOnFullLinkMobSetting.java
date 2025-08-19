package com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_c2_full_link_mob_setting")
/* loaded from: classes17.dex */
public final class GroupOnFullLinkMobSetting {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(64));

    public static final class Config {

        @SerializedName("post_opt")
        public final boolean postOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.postOpt)};
        }

        public final Config copy(boolean z) {
            return new Config(z);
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
            return CheckNpe.toStringFormat("GroupOnFullLinkMobSetting$Config:%s", getObjects());
        }

        public final boolean getPostOpt() {
            return this.postOpt;
        }

        public Config() {
            this(true);
        }

        public Config(boolean z) {
            this.postOpt = z;
        }
    }
}
