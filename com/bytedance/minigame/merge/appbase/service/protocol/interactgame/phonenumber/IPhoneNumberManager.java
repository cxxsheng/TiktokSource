package com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber;

import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberConstant;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public interface IPhoneNumberManager {
    void getBindPhoneNumber(ExtendDataFetchListener<EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> extendDataFetchListener);

    void getLocalPhoneNumber(SimpleDataFetchListener<LocalPhoneNumber> simpleDataFetchListener, String str);

    void getLocalPhoneNumberToken(SimpleDataFetchListener<LocalPhoneNumberToken> simpleDataFetchListener, String str);

    public static final class EncryptedPhoneNumberInfo {
        public final String cloudId;
        public final String encryptedData;
        public final String iv;

        public final EncryptedPhoneNumberInfo copy(String iv, String encryptedData, String str) {
            Intrinsics.checkNotNullParameter(iv, "iv");
            Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
            return new EncryptedPhoneNumberInfo(iv, encryptedData, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EncryptedPhoneNumberInfo)) {
                return false;
            }
            EncryptedPhoneNumberInfo encryptedPhoneNumberInfo = (EncryptedPhoneNumberInfo) obj;
            return Intrinsics.areEqual(this.iv, encryptedPhoneNumberInfo.iv) && Intrinsics.areEqual(this.encryptedData, encryptedPhoneNumberInfo.encryptedData) && Intrinsics.areEqual(this.cloudId, encryptedPhoneNumberInfo.cloudId);
        }

        public int hashCode() {
            int iHashCode = ((this.iv.hashCode() * 31) + this.encryptedData.hashCode()) * 31;
            String str = this.cloudId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EncryptedPhoneNumberInfo(iv=");
            sb.append(this.iv);
            sb.append(", encryptedData=");
            sb.append(this.encryptedData);
            sb.append(", cloudId=");
            sb.append(this.cloudId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getCloudId() {
            return this.cloudId;
        }

        public final String getEncryptedData() {
            return this.encryptedData;
        }

        public final String getIv() {
            return this.iv;
        }

        public EncryptedPhoneNumberInfo(String iv, String encryptedData, String str) {
            Intrinsics.checkNotNullParameter(iv, "iv");
            Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
            this.iv = iv;
            this.encryptedData = encryptedData;
            this.cloudId = str;
        }
    }

    public static final class LocalPhoneNumber {
        public final int code;
        public final String phoneMask;

        private Object[] getObjects() {
            return new Object[]{this.phoneMask, Integer.valueOf(this.code)};
        }

        public final LocalPhoneNumber copy(String phoneMask, int i) {
            Intrinsics.checkNotNullParameter(phoneMask, "phoneMask");
            return new LocalPhoneNumber(phoneMask, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LocalPhoneNumber) {
                return CheckNpe.checkEqual(((LocalPhoneNumber) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IPhoneNumberManager$LocalPhoneNumber:%s,%s", getObjects());
        }

        public final int getCode() {
            return this.code;
        }

        public final String getPhoneMask() {
            return this.phoneMask;
        }

        public LocalPhoneNumber(String phoneMask, int i) {
            Intrinsics.checkNotNullParameter(phoneMask, "phoneMask");
            this.phoneMask = phoneMask;
            this.code = i;
        }
    }

    public static final class LocalPhoneNumberToken {
        public final int code;
        public final String from;
        public final String verifyToken;

        private Object[] getObjects() {
            return new Object[]{this.verifyToken, this.from, Integer.valueOf(this.code)};
        }

        public final LocalPhoneNumberToken copy(String verifyToken, String from, int i) {
            Intrinsics.checkNotNullParameter(verifyToken, "verifyToken");
            Intrinsics.checkNotNullParameter(from, "from");
            return new LocalPhoneNumberToken(verifyToken, from, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LocalPhoneNumberToken) {
                return CheckNpe.checkEqual(((LocalPhoneNumberToken) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IPhoneNumberManager$LocalPhoneNumberToken:%s,%s,%s", getObjects());
        }

        public final int getCode() {
            return this.code;
        }

        public final String getFrom() {
            return this.from;
        }

        public final String getVerifyToken() {
            return this.verifyToken;
        }

        public LocalPhoneNumberToken(String verifyToken, String from, int i) {
            Intrinsics.checkNotNullParameter(verifyToken, "verifyToken");
            Intrinsics.checkNotNullParameter(from, "from");
            this.verifyToken = verifyToken;
            this.from = from;
            this.code = i;
        }
    }
}
