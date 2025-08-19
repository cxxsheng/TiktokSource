package com.ss.android.ugc.aweme.singlecreation;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("tool_single_creation_activity_methods")
/* loaded from: classes40.dex */
public final class SingleCreationActivityMethods {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(888));

    public static final class Config {

        @SerializedName("disable_activity_lifecycle_owner")
        public final boolean disableActivityLifeCycleOwner;

        @SerializedName("disable_activity_activity_methods")
        public final boolean disableActivityMethods;

        @SerializedName("disable_activity_viewmodel")
        public final boolean disableActivityViewModel;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.disableActivityViewModel), Boolean.valueOf(this.disableActivityLifeCycleOwner), Boolean.valueOf(this.disableActivityMethods)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3) {
            return new Config(z, z2, z3);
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
            return CheckNpe.toStringFormat("SingleCreationActivityMethods$Config:%s,%s,%s", getObjects());
        }

        public final boolean getDisableActivityLifeCycleOwner() {
            return this.disableActivityLifeCycleOwner;
        }

        public final boolean getDisableActivityMethods() {
            return this.disableActivityMethods;
        }

        public final boolean getDisableActivityViewModel() {
            return this.disableActivityViewModel;
        }

        public Config() {
            this(false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3) {
            this.disableActivityViewModel = z;
            this.disableActivityLifeCycleOwner = z2;
            this.disableActivityMethods = z3;
        }
    }
}
