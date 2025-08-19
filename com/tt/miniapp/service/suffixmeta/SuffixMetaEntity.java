package com.tt.miniapp.service.suffixmeta;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import java.util.List;

/* loaded from: classes4.dex */
public class SuffixMetaEntity implements Parcelable {
    public static final Parcelable.Creator<SuffixMetaEntity> CREATOR = new Parcelable.Creator<SuffixMetaEntity>() { // from class: com.tt.miniapp.service.suffixmeta.SuffixMetaEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuffixMetaEntity[] newArray(int i) {
            return new SuffixMetaEntity[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuffixMetaEntity createFromParcel(Parcel parcel) {
            return new SuffixMetaEntity(parcel);
        }
    };
    public boolean allowSecondPageShowBottomBar;
    public boolean awemeAllowFollowCallback;
    public String awemeSecUserId;
    public String awemeUserId;
    public String corpName;
    public boolean diskCache;
    public String employeeListJson;
    public List<String> ignoreQueryKey;
    public LaunchSceneConfig launchSceneConfig;
    public int mAppSwitch;
    public int mLivePlayNativeOrH5;
    public int mNativeOrH5;
    public boolean needPrivacyPhoneConfirm;
    public List<String> pageHash;
    public boolean privacyConfigured;
    public List<String> shareChannelBlockList;
    public String shieldPage;
    public int useWebVideoWhenRenderInBrowser;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class Employee implements Parcelable {
        public static final Parcelable.Creator<Employee> CREATOR = new Parcelable.Creator<Employee>() { // from class: com.tt.miniapp.service.suffixmeta.SuffixMetaEntity.Employee.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Employee[] newArray(int i) {
                return new Employee[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Employee createFromParcel(Parcel parcel) {
                return new Employee(parcel);
            }
        };
        public String avatar;
        public String awemeShortId;
        public int awemeUid;
        public int certType;
        public int followCount;
        public String nickName;
        public int order;
        public String secUid;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Employee() {
        }

        public Employee(Parcel parcel) {
            this.order = parcel.readInt();
            this.avatar = parcel.readString();
            this.followCount = parcel.readInt();
            this.nickName = parcel.readString();
            this.awemeUid = parcel.readInt();
            this.certType = parcel.readInt();
            this.awemeShortId = parcel.readString();
            this.secUid = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.order);
            parcel.writeString(this.avatar);
            parcel.writeInt(this.followCount);
            parcel.writeString(this.nickName);
            parcel.writeInt(this.awemeUid);
            parcel.writeInt(this.certType);
            parcel.writeString(this.awemeShortId);
            parcel.writeString(this.secUid);
        }
    }

    public static class LaunchSceneConfig implements Parcelable {
        public static final Parcelable.Creator<LaunchSceneConfig> CREATOR = new Parcelable.Creator<LaunchSceneConfig>() { // from class: com.tt.miniapp.service.suffixmeta.SuffixMetaEntity.LaunchSceneConfig.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LaunchSceneConfig[] newArray(int i) {
                return new LaunchSceneConfig[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LaunchSceneConfig createFromParcel(Parcel parcel) {
                return new LaunchSceneConfig(parcel);
            }
        };
        public List<String> allowList;
        public List<String> downloadAllowList;
        public List<String> downloadGrayList;
        public List<String> grayList;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LaunchSceneConfig() {
        }

        public LaunchSceneConfig(Parcel parcel) {
            this.allowList = parcel.createStringArrayList();
            this.grayList = parcel.createStringArrayList();
            this.downloadAllowList = parcel.createStringArrayList();
            this.downloadGrayList = parcel.createStringArrayList();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeStringList(this.allowList);
            parcel.writeStringList(this.grayList);
            parcel.writeStringList(this.downloadAllowList);
            parcel.writeStringList(this.downloadGrayList);
        }
    }

    public enum PROPERTY {
        ignoreQueryKey("ignore_query_key"),
        pageHash("page_hash"),
        shieldPage("shield_page");

        public String name;

        public String getName() {
            return this.name;
        }

        PROPERTY(String str) {
            this.name = str;
        }
    }

    public String getCorpName() {
        return this.corpName;
    }

    public SuffixMetaEntity() {
        this.mNativeOrH5 = Integer.MIN_VALUE;
        this.mLivePlayNativeOrH5 = Integer.MIN_VALUE;
        this.useWebVideoWhenRenderInBrowser = Integer.MIN_VALUE;
    }

    public boolean isGameLiveSwitchOn() {
        if ((this.mAppSwitch & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean isUseWebVideoWhenRenderInBrowser(boolean z) {
        BdpLogger.i("SuffixMetaEntity", "isUseWebVideoWhenRenderInBrowser: ", Integer.valueOf(this.useWebVideoWhenRenderInBrowser));
        if (this.useWebVideoWhenRenderInBrowser == 1) {
            return true;
        }
        return z;
    }

    public boolean isUseWebLivePlayer(boolean z) {
        if (this.mLivePlayNativeOrH5 == Integer.MIN_VALUE) {
            BdpLogger.i("SuffixMetaEntity", "isUseWebLivePlayer Not acquired nativeOrH5 value，Use the default values of the configuration");
            return z;
        }
        BdpLogger.i("SuffixMetaEntity", "isUseWebLivePlayer Rear meta Whether the data is cached locally", Boolean.valueOf(this.diskCache));
        if (this.mLivePlayNativeOrH5 != 1) {
            return false;
        }
        return true;
    }

    public boolean isUseWebVideo(boolean z) {
        if (this.mNativeOrH5 == Integer.MIN_VALUE) {
            BdpLogger.i("SuffixMetaEntity", "isUseWebVideo Not acquired nativeOrH5 value，Use the default values of the configuration");
            return z;
        }
        BdpLogger.i("SuffixMetaEntity", "isUseWebVideo Rear meta Whether the data is cached locally", Boolean.valueOf(this.diskCache));
        if (this.mNativeOrH5 != 1) {
            return false;
        }
        return true;
    }

    public SuffixMetaEntity(Parcel parcel) {
        this.mNativeOrH5 = Integer.MIN_VALUE;
        this.mLivePlayNativeOrH5 = Integer.MIN_VALUE;
        this.useWebVideoWhenRenderInBrowser = Integer.MIN_VALUE;
        this.shieldPage = parcel.readString();
        this.ignoreQueryKey = parcel.createStringArrayList();
        this.pageHash = parcel.createStringArrayList();
        this.shareChannelBlockList = parcel.createStringArrayList();
        this.mNativeOrH5 = parcel.readInt();
        this.useWebVideoWhenRenderInBrowser = parcel.readInt();
        this.launchSceneConfig = (LaunchSceneConfig) parcel.readParcelable(ClassLoaderUtil.getApplicationClassLoader());
        this.corpName = parcel.readString();
        this.employeeListJson = parcel.readString();
        this.needPrivacyPhoneConfirm = Boolean.parseBoolean(parcel.readString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.shieldPage);
        parcel.writeStringList(this.ignoreQueryKey);
        parcel.writeStringList(this.pageHash);
        parcel.writeStringList(this.shareChannelBlockList);
        parcel.writeInt(this.mNativeOrH5);
        parcel.writeInt(this.useWebVideoWhenRenderInBrowser);
        parcel.writeParcelable(this.launchSceneConfig, 1);
        parcel.writeString(this.corpName);
        parcel.writeString(this.employeeListJson);
        parcel.writeString(String.valueOf(this.needPrivacyPhoneConfirm));
    }
}
