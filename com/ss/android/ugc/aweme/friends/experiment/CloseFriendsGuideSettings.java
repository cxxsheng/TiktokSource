package com.ss.android.ugc.aweme.friends.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("closefriends_guide_settings_explain_text")
/* loaded from: classes23.dex */
public final class CloseFriendsGuideSettings {

    @Group(isDefault = true, value = "Default")
    public static final CloseFriendsGuideContent LIZ = new CloseFriendsGuideContent(null, null, null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(126));

    public static final class CloseFriendsGuideContent {

        @SerializedName("function_description_1")
        public final String functionDescription1;

        @SerializedName("function_description_2")
        public final String functionDescription2;

        @SerializedName("function_description_3")
        public final String functionDescription3;

        @SerializedName("function_title_1")
        public final String functionTitle1;

        @SerializedName("function_title_2")
        public final String functionTitle2;

        @SerializedName("function_title_3")
        public final String functionTitle3;

        @SerializedName("guide_title")
        public final String guideTitle;

        public final CloseFriendsGuideContent copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            return new CloseFriendsGuideContent(str, str2, str3, str4, str5, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloseFriendsGuideContent)) {
                return false;
            }
            CloseFriendsGuideContent closeFriendsGuideContent = (CloseFriendsGuideContent) obj;
            return Intrinsics.areEqual(this.guideTitle, closeFriendsGuideContent.guideTitle) && Intrinsics.areEqual(this.functionTitle1, closeFriendsGuideContent.functionTitle1) && Intrinsics.areEqual(this.functionTitle2, closeFriendsGuideContent.functionTitle2) && Intrinsics.areEqual(this.functionTitle3, closeFriendsGuideContent.functionTitle3) && Intrinsics.areEqual(this.functionDescription1, closeFriendsGuideContent.functionDescription1) && Intrinsics.areEqual(this.functionDescription2, closeFriendsGuideContent.functionDescription2) && Intrinsics.areEqual(this.functionDescription3, closeFriendsGuideContent.functionDescription3);
        }

        public int hashCode() {
            String str = this.guideTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.functionTitle1;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.functionTitle2;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.functionTitle3;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.functionDescription1;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.functionDescription2;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.functionDescription3;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CloseFriendsGuideContent(guideTitle=");
            sb.append(this.guideTitle);
            sb.append(", functionTitle1=");
            sb.append(this.functionTitle1);
            sb.append(", functionTitle2=");
            sb.append(this.functionTitle2);
            sb.append(", functionTitle3=");
            sb.append(this.functionTitle3);
            sb.append(", functionDescription1=");
            sb.append(this.functionDescription1);
            sb.append(", functionDescription2=");
            sb.append(this.functionDescription2);
            sb.append(", functionDescription3=");
            sb.append(this.functionDescription3);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getFunctionDescription1() {
            return this.functionDescription1;
        }

        public final String getFunctionDescription2() {
            return this.functionDescription2;
        }

        public final String getFunctionDescription3() {
            return this.functionDescription3;
        }

        public final String getFunctionTitle1() {
            return this.functionTitle1;
        }

        public final String getFunctionTitle2() {
            return this.functionTitle2;
        }

        public final String getFunctionTitle3() {
            return this.functionTitle3;
        }

        public final String getGuideTitle() {
            return this.guideTitle;
        }

        public CloseFriendsGuideContent() {
            this(null, null, null, null, null, null, null);
        }

        public CloseFriendsGuideContent(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.guideTitle = str;
            this.functionTitle1 = str2;
            this.functionTitle2 = str3;
            this.functionTitle3 = str4;
            this.functionDescription1 = str5;
            this.functionDescription2 = str6;
            this.functionDescription3 = str7;
        }
    }

    public static CloseFriendsGuideContent LIZ() {
        return (CloseFriendsGuideContent) LIZIZ.getValue();
    }
}
