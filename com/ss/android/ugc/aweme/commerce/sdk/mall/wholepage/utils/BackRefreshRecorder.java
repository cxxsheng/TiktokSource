package com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.ECMallDisableBackRefreshModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BackRefreshRecorder {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(586));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(585));
    public static BackRefreshRecordModel LIZJ;

    public static final class BackRefreshRecordModel {
        public long disableBackRefreshTimeStamp;
        public long firstBackRefreshTime;
        public int invalidRetainCount;
        public int totalExitCount;
        public int validRetainCount;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.firstBackRefreshTime), Integer.valueOf(this.totalExitCount), Integer.valueOf(this.validRetainCount), Integer.valueOf(this.invalidRetainCount), Long.valueOf(this.disableBackRefreshTimeStamp)};
        }

        public final BackRefreshRecordModel copy(long j, int i, int i2, int i3, long j2) {
            return new BackRefreshRecordModel(j, i, i2, i3, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BackRefreshRecordModel) {
                return CheckNpe.checkEqual(((BackRefreshRecordModel) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("BackRefreshRecorder$BackRefreshRecordModel:%s,%s,%s,%s,%s", getObjects());
        }

        public final long getDisableBackRefreshTimeStamp() {
            return this.disableBackRefreshTimeStamp;
        }

        public final long getFirstBackRefreshTime() {
            return this.firstBackRefreshTime;
        }

        public final int getInvalidRetainCount() {
            return this.invalidRetainCount;
        }

        public final int getTotalExitCount() {
            return this.totalExitCount;
        }

        public final int getValidRetainCount() {
            return this.validRetainCount;
        }

        public final void setDisableBackRefreshTimeStamp(long j) {
            this.disableBackRefreshTimeStamp = j;
        }

        public final void setFirstBackRefreshTime(long j) {
            this.firstBackRefreshTime = j;
        }

        public final void setInvalidRetainCount(int i) {
            this.invalidRetainCount = i;
        }

        public final void setTotalExitCount(int i) {
            this.totalExitCount = i;
        }

        public final void setValidRetainCount(int i) {
            this.validRetainCount = i;
        }

        public BackRefreshRecordModel(long j, int i, int i2, int i3, long j2) {
            this.firstBackRefreshTime = j;
            this.totalExitCount = i;
            this.validRetainCount = i2;
            this.invalidRetainCount = i3;
            this.disableBackRefreshTimeStamp = j2;
        }
    }

    public static ECMallDisableBackRefreshModel LIZJ() {
        return (ECMallDisableBackRefreshModel) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        if (LIZJ().getDisableBackRefresh() && !LIZJ().getUsePitaya()) {
            return true;
        }
        return false;
    }

    public static BackRefreshRecordModel LIZIZ() {
        String string;
        BackRefreshRecordModel backRefreshRecordModel = LIZJ;
        if (backRefreshRecordModel == null) {
            try {
                Keva keva = (Keva) LIZ.getValue();
                if (keva != null) {
                    string = keva.getString("mall_back_refresh_record_data", "");
                } else {
                    string = null;
                }
                Object objFromJson = new Gson().fromJson(string, BackRefreshRecordModel.class);
                Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.BackRefreshRecorder.BackRefreshRecordModel");
                backRefreshRecordModel = (BackRefreshRecordModel) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.wholepage.ut.BackRefreshRecorder", "ensureRecord", "java/lang/Exception", ProfileManager.VERSION);
                backRefreshRecordModel = new BackRefreshRecordModel(0L, 0, 0, 0, 0L);
            }
            LIZJ = backRefreshRecordModel;
        }
        return backRefreshRecordModel;
    }
}
