package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class Gold {
    public final transient Bitmap goldImageBitmap;
    public final String goldImageUrl;
    public final String goldSchema;
    public final String goldTag;
    public final String widgetTitle;

    public final Gold copy(String str, Bitmap bitmap, String str2, String widgetTitle, String goldSchema) {
        Intrinsics.checkNotNullParameter(widgetTitle, "widgetTitle");
        Intrinsics.checkNotNullParameter(goldSchema, "goldSchema");
        return new Gold(str, bitmap, str2, widgetTitle, goldSchema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gold)) {
            return false;
        }
        Gold gold = (Gold) obj;
        return Intrinsics.areEqual(this.goldImageUrl, gold.goldImageUrl) && Intrinsics.areEqual(this.goldImageBitmap, gold.goldImageBitmap) && Intrinsics.areEqual(this.goldTag, gold.goldTag) && Intrinsics.areEqual(this.widgetTitle, gold.widgetTitle) && Intrinsics.areEqual(this.goldSchema, gold.goldSchema);
    }

    public int hashCode() {
        String str = this.goldImageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bitmap bitmap = this.goldImageBitmap;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str2 = this.goldTag;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.widgetTitle.hashCode()) * 31) + this.goldSchema.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Gold(goldImageUrl=");
        sb.append(this.goldImageUrl);
        sb.append(", goldImageBitmap=");
        sb.append(this.goldImageBitmap);
        sb.append(", goldTag=");
        sb.append(this.goldTag);
        sb.append(", widgetTitle=");
        sb.append(this.widgetTitle);
        sb.append(", goldSchema=");
        sb.append(this.goldSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Bitmap getGoldImageBitmap() {
        return this.goldImageBitmap;
    }

    public final String getGoldImageUrl() {
        return this.goldImageUrl;
    }

    public final String getGoldSchema() {
        return this.goldSchema;
    }

    public final String getGoldTag() {
        return this.goldTag;
    }

    public final String getWidgetTitle() {
        return this.widgetTitle;
    }

    public Gold(String str, Bitmap bitmap, String str2, String widgetTitle, String goldSchema) {
        Intrinsics.checkNotNullParameter(widgetTitle, "widgetTitle");
        Intrinsics.checkNotNullParameter(goldSchema, "goldSchema");
        this.goldImageUrl = str;
        this.goldImageBitmap = bitmap;
        this.goldTag = str2;
        this.widgetTitle = widgetTitle;
        this.goldSchema = goldSchema;
    }
}
