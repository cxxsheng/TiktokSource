package com.bytedance.minigame.merge.appbase.service.protocol.account;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AccountService extends ContextService<BdpAppContext> {
    public abstract IPhoneNumberManager getPhoneNumberManager();

    public abstract void getServerUserInfo(boolean z, boolean z2, boolean z3, SimpleDataFetchListener<ServerUserInfo> simpleDataFetchListener);

    public static final class ServerUserInfo {

        @SerializedName("cloud_id")
        public final String cloudId;

        @SerializedName("did")
        public String did;

        @SerializedName("encrypted_data")
        public final String encryptedData;

        @SerializedName("iv")
        public final String iv;

        @SerializedName("phone_number")
        public final String phoneNumber;

        @SerializedName("raw_data")
        public final String rawData;

        @SerializedName("real_name_authentication_status")
        public final String realNameAuthenticationStatus;

        @SerializedName("signature")
        public final String signature;

        @SerializedName("user_info")
        public final JSONObject userInfo;

        public final ServerUserInfo copy(JSONObject userInfo, String rawData, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new ServerUserInfo(userInfo, rawData, str, str2, str3, str4, str5, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ServerUserInfo)) {
                return false;
            }
            ServerUserInfo serverUserInfo = (ServerUserInfo) obj;
            return Intrinsics.areEqual(this.userInfo, serverUserInfo.userInfo) && Intrinsics.areEqual(this.rawData, serverUserInfo.rawData) && Intrinsics.areEqual(this.encryptedData, serverUserInfo.encryptedData) && Intrinsics.areEqual(this.iv, serverUserInfo.iv) && Intrinsics.areEqual(this.signature, serverUserInfo.signature) && Intrinsics.areEqual(this.realNameAuthenticationStatus, serverUserInfo.realNameAuthenticationStatus) && Intrinsics.areEqual(this.cloudId, serverUserInfo.cloudId) && Intrinsics.areEqual(this.phoneNumber, serverUserInfo.phoneNumber) && Intrinsics.areEqual(this.did, serverUserInfo.did);
        }

        public int hashCode() {
            int iHashCode = ((this.userInfo.hashCode() * 31) + this.rawData.hashCode()) * 31;
            String str = this.encryptedData;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.iv;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.signature;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.realNameAuthenticationStatus;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cloudId;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.phoneNumber;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.did;
            return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ServerUserInfo(userInfo=");
            sb.append(this.userInfo);
            sb.append(", rawData=");
            sb.append(this.rawData);
            sb.append(", encryptedData=");
            sb.append(this.encryptedData);
            sb.append(", iv=");
            sb.append(this.iv);
            sb.append(", signature=");
            sb.append(this.signature);
            sb.append(", realNameAuthenticationStatus=");
            sb.append(this.realNameAuthenticationStatus);
            sb.append(", cloudId=");
            sb.append(this.cloudId);
            sb.append(", phoneNumber=");
            sb.append(this.phoneNumber);
            sb.append(", did=");
            sb.append(this.did);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getCloudId() {
            return this.cloudId;
        }

        public final String getDid() {
            return this.did;
        }

        public final String getEncryptedData() {
            return this.encryptedData;
        }

        public final String getIv() {
            return this.iv;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public final String getRawData() {
            return this.rawData;
        }

        public final String getRealNameAuthenticationStatus() {
            return this.realNameAuthenticationStatus;
        }

        public final String getSignature() {
            return this.signature;
        }

        public final JSONObject getUserInfo() {
            return this.userInfo;
        }

        public final void setDid(String str) {
            this.did = str;
        }

        public ServerUserInfo(JSONObject userInfo, String rawData, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            this.userInfo = userInfo;
            this.rawData = rawData;
            this.encryptedData = str;
            this.iv = str2;
            this.signature = str3;
            this.realNameAuthenticationStatus = str4;
            this.cloudId = str5;
            this.phoneNumber = str6;
            this.did = str7;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
