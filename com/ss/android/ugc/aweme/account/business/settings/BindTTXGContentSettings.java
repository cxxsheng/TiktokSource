package com.ss.android.ugc.aweme.account.business.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("afd_sync_master_switch_text")
/* loaded from: classes13.dex */
public final class BindTTXGContentSettings {

    @Group(isDefault = true, value = "默认文案")
    public static final BindTTXGContent LIZ;

    public static final class BindTTXGContent {

        @SerializedName("sync_authorization_popup_content_one")
        public final String syncAuthorizationOne;

        @SerializedName("sync_authorization_popup_content_two")
        public final String syncAuthorizationTwo;

        @SerializedName("unbind_toutiao_xigua_toast")
        public final String unbindTTXGMsg;

        public final BindTTXGContent copy(String str, String str2, String str3) {
            return new BindTTXGContent(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BindTTXGContent)) {
                return false;
            }
            BindTTXGContent bindTTXGContent = (BindTTXGContent) obj;
            return Intrinsics.areEqual(this.unbindTTXGMsg, bindTTXGContent.unbindTTXGMsg) && Intrinsics.areEqual(this.syncAuthorizationOne, bindTTXGContent.syncAuthorizationOne) && Intrinsics.areEqual(this.syncAuthorizationTwo, bindTTXGContent.syncAuthorizationTwo);
        }

        public int hashCode() {
            String str = this.unbindTTXGMsg;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.syncAuthorizationOne;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.syncAuthorizationTwo;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BindTTXGContent(unbindTTXGMsg=");
            sb.append(this.unbindTTXGMsg);
            sb.append(", syncAuthorizationOne=");
            sb.append(this.syncAuthorizationOne);
            sb.append(", syncAuthorizationTwo=");
            sb.append(this.syncAuthorizationTwo);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getSyncAuthorizationOne() {
            return this.syncAuthorizationOne;
        }

        public final String getSyncAuthorizationTwo() {
            return this.syncAuthorizationTwo;
        }

        public final String getUnbindTTXGMsg() {
            return this.unbindTTXGMsg;
        }

        public BindTTXGContent() {
            this(null, null, null);
        }

        public BindTTXGContent(String str, String str2, String str3) {
            this.unbindTTXGMsg = str;
            this.syncAuthorizationOne = str2;
            this.syncAuthorizationTwo = str3;
        }
    }

    @JvmStatic
    public static final BindTTXGContent LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BindTTXGContent bindTTXGContent = LIZ;
        BindTTXGContent bindTTXGContent2 = (BindTTXGContent) settingsManager.getValueSafely("afd_sync_master_switch_text", BindTTXGContent.class, bindTTXGContent);
        if (bindTTXGContent2 != null) {
            return bindTTXGContent2;
        }
        return bindTTXGContent;
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f116296);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f11627c);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f11627d);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LIZ = new BindTTXGContent(string, string2, string3);
    }
}
