package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("viewer_visitor_settings_explain_text")
/* loaded from: classes13.dex */
public final class BrowserRecordAndProfileVisitorDescSettings {
    public static final String LIZ;

    @Group(isDefault = true, value = "默认文案")
    public static final BrowserRecordAndProfileVisitorDescContent LIZIZ;

    public static final class BrowserRecordAndProfileVisitorDescContent {

        @SerializedName("viewer_setting_explain_text")
        public final String browserRecordDesc;

        @SerializedName("visitor_setting_explain_text")
        public final String profileVisitorDesc;

        public final BrowserRecordAndProfileVisitorDescContent copy(String str, String str2) {
            return new BrowserRecordAndProfileVisitorDescContent(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BrowserRecordAndProfileVisitorDescContent)) {
                return false;
            }
            BrowserRecordAndProfileVisitorDescContent browserRecordAndProfileVisitorDescContent = (BrowserRecordAndProfileVisitorDescContent) obj;
            return Intrinsics.areEqual(this.browserRecordDesc, browserRecordAndProfileVisitorDescContent.browserRecordDesc) && Intrinsics.areEqual(this.profileVisitorDesc, browserRecordAndProfileVisitorDescContent.profileVisitorDesc);
        }

        public int hashCode() {
            String str = this.browserRecordDesc;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.profileVisitorDesc;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BrowserRecordAndProfileVisitorDescContent(browserRecordDesc=");
            sb.append(this.browserRecordDesc);
            sb.append(", profileVisitorDesc=");
            sb.append(this.profileVisitorDesc);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBrowserRecordDesc() {
            return this.browserRecordDesc;
        }

        public final String getProfileVisitorDesc() {
            return this.profileVisitorDesc;
        }

        public BrowserRecordAndProfileVisitorDescContent() {
            this(null, null);
        }

        public BrowserRecordAndProfileVisitorDescContent(String str, String str2) {
            this.browserRecordDesc = str;
            this.profileVisitorDesc = str2;
        }
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f117e03);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f117e04);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZ = string2;
        String string3 = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f117e30);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LIZIZ = new BrowserRecordAndProfileVisitorDescContent(string, string3);
    }
}
