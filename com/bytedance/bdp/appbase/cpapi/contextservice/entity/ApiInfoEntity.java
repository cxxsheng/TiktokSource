package com.bytedance.bdp.appbase.cpapi.contextservice.entity;

import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiInfoEntity {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final PermissionInfoEntity LIZLLL;
    public final ForeBackStrategyInfoEntity LJ;
    public final LoginStatusInfoEntity LJFF;
    public final boolean syncCall;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final ApiInfoEntity copy(String api, String scheduler, int i, PermissionInfoEntity permissionInfo, ForeBackStrategyInfoEntity foreBackStrategyInfo, LoginStatusInfoEntity loginStatusInfoEntity) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(permissionInfo, "permissionInfo");
        Intrinsics.checkNotNullParameter(foreBackStrategyInfo, "foreBackStrategyInfo");
        Intrinsics.checkNotNullParameter(loginStatusInfoEntity, "loginStatusInfoEntity");
        return new ApiInfoEntity(api, scheduler, i, permissionInfo, foreBackStrategyInfo, loginStatusInfoEntity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApiInfoEntity) {
            return CheckNpe.checkEqual(((ApiInfoEntity) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ApiInfoEntity:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getApi() {
        return this.LIZ;
    }

    public final ForeBackStrategyInfoEntity getForeBackStrategyInfo() {
        return this.LJ;
    }

    public final LoginStatusInfoEntity getLoginStatusInfoEntity() {
        return this.LJFF;
    }

    public final PermissionInfoEntity getPermissionInfo() {
        return this.LIZLLL;
    }

    public final int getPoolCount() {
        return this.LIZJ;
    }

    public final String getScheduler() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ApiInfoEntity(String api, String scheduler, PermissionInfoEntity permissionInfo, ForeBackStrategyInfoEntity foreBackStrategyInfo, LoginStatusInfoEntity loginStatusInfoEntity) {
        this(api, scheduler, -1, permissionInfo, foreBackStrategyInfo, loginStatusInfoEntity);
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(permissionInfo, "permissionInfo");
        Intrinsics.checkNotNullParameter(foreBackStrategyInfo, "foreBackStrategyInfo");
        Intrinsics.checkNotNullParameter(loginStatusInfoEntity, "loginStatusInfoEntity");
    }

    public ApiInfoEntity(String api, String scheduler, int i, PermissionInfoEntity permissionInfo, ForeBackStrategyInfoEntity foreBackStrategyInfo, LoginStatusInfoEntity loginStatusInfoEntity) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(permissionInfo, "permissionInfo");
        Intrinsics.checkNotNullParameter(foreBackStrategyInfo, "foreBackStrategyInfo");
        Intrinsics.checkNotNullParameter(loginStatusInfoEntity, "loginStatusInfoEntity");
        this.LIZ = api;
        this.LIZIZ = scheduler;
        this.LIZJ = i;
        this.LIZLLL = permissionInfo;
        this.LJ = foreBackStrategyInfo;
        this.LJFF = loginStatusInfoEntity;
        this.syncCall = Intrinsics.areEqual(scheduler, SyncSampleEntry.TYPE);
    }
}
