package com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.datamodel;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenGuidePageAgeScopeInfoItem {

    @SerializedName("age_scope")
    public final int ageScope;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TeenGuidePageAgeScopeInfoItem copy(int i, String str, String str2) {
        return new TeenGuidePageAgeScopeInfoItem(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenGuidePageAgeScopeInfoItem)) {
            return false;
        }
        TeenGuidePageAgeScopeInfoItem teenGuidePageAgeScopeInfoItem = (TeenGuidePageAgeScopeInfoItem) obj;
        return this.ageScope == teenGuidePageAgeScopeInfoItem.ageScope && Intrinsics.areEqual(this.description, teenGuidePageAgeScopeInfoItem.description) && Intrinsics.areEqual(this.title, teenGuidePageAgeScopeInfoItem.title);
    }

    public int hashCode() {
        int i = this.ageScope * 31;
        String str = this.description;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenGuidePageAgeScopeInfoItem(ageScope=");
        sb.append(this.ageScope);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAgeScope() {
        return this.ageScope;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public TeenGuidePageAgeScopeInfoItem() {
        this(-1, "", "");
    }

    public final String getAgeScopeStr(Context context) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            int i = this.ageScope;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        string = "";
                    } else {
                        string = context.getResources().getString(R.string.__res_0x7f118923);
                    }
                } else {
                    string = context.getResources().getString(R.string.__res_0x7f118924);
                }
            } else {
                string = context.getResources().getString(R.string.__res_0x7f118922);
            }
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee83.gu.dat59.TeenGuidePageAgeScopeInfoItem", "gagesco1str2", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public TeenGuidePageAgeScopeInfoItem(int i, String str, String str2) {
        this.ageScope = i;
        this.description = str;
        this.title = str2;
    }
}
