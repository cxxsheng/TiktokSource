package com.bytedance.bdp.serviceapi.hostimpl.devtool;

import android.app.Application;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpDevToolService extends IBdpService {
    boolean boeSkipDomainCheck();

    boolean boeSkipHttpCheck();

    DevEnvEntity getDevEnvEntity();

    void initCoverage();

    boolean initWrangler(Application application);

    boolean isUseWebLivePlayer();

    boolean isUseWebVideo();

    ReflectResult reflectInChildProcess(JSONObject jSONObject);

    ReflectResult reflectInMainProcess(JSONObject jSONObject);

    boolean skipFeedPlayScene();

    boolean skipLiveCastWhiteCheck();

    public static final class DevEnvEntity implements Parcelable {
        public static final Parcelable.Creator<DevEnvEntity> CREATOR = new Creator();
        public final boolean isBoe;
        public final boolean isPpe;
        public final String lane;

        public static final class Creator implements Parcelable.Creator<DevEnvEntity> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DevEnvEntity createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DevEnvEntity(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DevEnvEntity[] newArray(int i) {
                return new DevEnvEntity[i];
            }
        }

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isBoe), Boolean.valueOf(this.isPpe), this.lane};
        }

        public final DevEnvEntity copy(boolean z, boolean z2, String lane) {
            Intrinsics.checkNotNullParameter(lane, "lane");
            return new DevEnvEntity(z, z2, lane);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DevEnvEntity) {
                return CheckNpe.checkEqual(((DevEnvEntity) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("BdpDevToolService$DevEnvEntity:%s,%s,%s", getObjects());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeInt(this.isBoe ? 1 : 0);
            out.writeInt(this.isPpe ? 1 : 0);
            out.writeString(this.lane);
        }

        public final String getLane() {
            return this.lane;
        }

        public final boolean isBoe() {
            return this.isBoe;
        }

        public final boolean isPpe() {
            return this.isPpe;
        }

        public DevEnvEntity() {
            this(false, false, "prod");
        }

        public DevEnvEntity(boolean z, boolean z2, String lane) {
            Intrinsics.checkNotNullParameter(lane, "lane");
            this.isBoe = z;
            this.isPpe = z2;
            this.lane = lane;
        }
    }

    /* loaded from: classes33.dex */
    public static final class ReflectResult implements Parcelable {
        public static final Parcelable.Creator<ReflectResult> CREATOR = new Creator();
        public final int code;
        public final String message;

        public static final class Creator implements Parcelable.Creator<ReflectResult> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReflectResult createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ReflectResult(parcel.readInt(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReflectResult[] newArray(int i) {
                return new ReflectResult[i];
            }
        }

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.code), this.message};
        }

        public final ReflectResult copy(int i, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ReflectResult(i, message);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ReflectResult) {
                return CheckNpe.checkEqual(((ReflectResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("BdpDevToolService$ReflectResult:%s,%s", getObjects());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeInt(this.code);
            out.writeString(this.message);
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public ReflectResult(int i, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = i;
            this.message = message;
        }
    }
}
