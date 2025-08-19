package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CameraComposerSettings {
    public final Basic basic;

    @SerializedName("old_schema_check")
    public final OldSchemaCheck oldSchemaCheck;

    @SerializedName("required_param_check")
    public final RequiredParamCheck requiredParamCheck;

    @SerializedName("schema_safe_check")
    public final SchemaSafeCheck schemaSafeCheck;

    @SerializedName("schema_valid_check")
    public final SchemaValidCheck schemaValidCheck;

    @SerializedName("shoot_way_check")
    public final ShootWayCheck shootWayCheck;

    public final CameraComposerSettings copy(Basic basic, RequiredParamCheck requiredParamCheck, ShootWayCheck shootWayCheck, OldSchemaCheck oldSchemaCheck, SchemaSafeCheck schemaSafeCheck, SchemaValidCheck schemaValidCheck) {
        return new CameraComposerSettings(basic, requiredParamCheck, shootWayCheck, oldSchemaCheck, schemaSafeCheck, schemaValidCheck);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraComposerSettings)) {
            return false;
        }
        CameraComposerSettings cameraComposerSettings = (CameraComposerSettings) obj;
        return Intrinsics.areEqual(this.basic, cameraComposerSettings.basic) && Intrinsics.areEqual(this.requiredParamCheck, cameraComposerSettings.requiredParamCheck) && Intrinsics.areEqual(this.shootWayCheck, cameraComposerSettings.shootWayCheck) && Intrinsics.areEqual(this.oldSchemaCheck, cameraComposerSettings.oldSchemaCheck) && Intrinsics.areEqual(this.schemaSafeCheck, cameraComposerSettings.schemaSafeCheck) && Intrinsics.areEqual(this.schemaValidCheck, cameraComposerSettings.schemaValidCheck);
    }

    public int hashCode() {
        Basic basic = this.basic;
        int iHashCode = (basic == null ? 0 : basic.hashCode()) * 31;
        RequiredParamCheck requiredParamCheck = this.requiredParamCheck;
        int iHashCode2 = (iHashCode + (requiredParamCheck == null ? 0 : requiredParamCheck.hashCode())) * 31;
        ShootWayCheck shootWayCheck = this.shootWayCheck;
        int iHashCode3 = (iHashCode2 + (shootWayCheck == null ? 0 : shootWayCheck.hashCode())) * 31;
        OldSchemaCheck oldSchemaCheck = this.oldSchemaCheck;
        int iHashCode4 = (iHashCode3 + (oldSchemaCheck == null ? 0 : oldSchemaCheck.hashCode())) * 31;
        SchemaSafeCheck schemaSafeCheck = this.schemaSafeCheck;
        int iHashCode5 = (iHashCode4 + (schemaSafeCheck == null ? 0 : schemaSafeCheck.hashCode())) * 31;
        SchemaValidCheck schemaValidCheck = this.schemaValidCheck;
        return iHashCode5 + (schemaValidCheck != null ? schemaValidCheck.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraComposerSettings(basic=");
        sb.append(this.basic);
        sb.append(", requiredParamCheck=");
        sb.append(this.requiredParamCheck);
        sb.append(", shootWayCheck=");
        sb.append(this.shootWayCheck);
        sb.append(", oldSchemaCheck=");
        sb.append(this.oldSchemaCheck);
        sb.append(", schemaSafeCheck=");
        sb.append(this.schemaSafeCheck);
        sb.append(", schemaValidCheck=");
        sb.append(this.schemaValidCheck);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Basic getBasic() {
        return this.basic;
    }

    public final OldSchemaCheck getOldSchemaCheck() {
        return this.oldSchemaCheck;
    }

    public final RequiredParamCheck getRequiredParamCheck() {
        return this.requiredParamCheck;
    }

    public final SchemaSafeCheck getSchemaSafeCheck() {
        return this.schemaSafeCheck;
    }

    public final SchemaValidCheck getSchemaValidCheck() {
        return this.schemaValidCheck;
    }

    public final ShootWayCheck getShootWayCheck() {
        return this.shootWayCheck;
    }

    public CameraComposerSettings() {
        this(null, null, null, null, null, null);
    }

    public CameraComposerSettings(Basic basic, RequiredParamCheck requiredParamCheck, ShootWayCheck shootWayCheck, OldSchemaCheck oldSchemaCheck, SchemaSafeCheck schemaSafeCheck, SchemaValidCheck schemaValidCheck) {
        this.basic = basic;
        this.requiredParamCheck = requiredParamCheck;
        this.shootWayCheck = shootWayCheck;
        this.oldSchemaCheck = oldSchemaCheck;
        this.schemaSafeCheck = schemaSafeCheck;
        this.schemaValidCheck = schemaValidCheck;
    }
}
