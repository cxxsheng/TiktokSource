package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C05I4;
import X.C1750750vYE;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StrangerDescriptionState extends C05I4 {
    public final String signature;
    public final String status;
    public final Drawable tagDrawable;
    public final List<C1750750vYE> tagList;
    public final Integer tagTextColorRes;

    public final StrangerDescriptionState copy(String str, String str2, List<C1750750vYE> list, Drawable drawable, Integer num) {
        return new StrangerDescriptionState(str, str2, list, drawable, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrangerDescriptionState)) {
            return false;
        }
        StrangerDescriptionState strangerDescriptionState = (StrangerDescriptionState) obj;
        return Intrinsics.areEqual(this.signature, strangerDescriptionState.signature) && Intrinsics.areEqual(this.status, strangerDescriptionState.status) && Intrinsics.areEqual(this.tagList, strangerDescriptionState.tagList) && Intrinsics.areEqual(this.tagDrawable, strangerDescriptionState.tagDrawable) && Intrinsics.areEqual(this.tagTextColorRes, strangerDescriptionState.tagTextColorRes);
    }

    public int hashCode() {
        String str = this.signature;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1750750vYE> list = this.tagList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Drawable drawable = this.tagDrawable;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.tagTextColorRes;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrangerDescriptionState(signature=");
        sb.append(this.signature);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", tagList=");
        sb.append(this.tagList);
        sb.append(", tagDrawable=");
        sb.append(this.tagDrawable);
        sb.append(", tagTextColorRes=");
        sb.append(this.tagTextColorRes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Drawable getTagDrawable() {
        return this.tagDrawable;
    }

    public final List<C1750750vYE> getTagList() {
        return this.tagList;
    }

    public final Integer getTagTextColorRes() {
        return this.tagTextColorRes;
    }

    public StrangerDescriptionState() {
        this(null, "", null, null, null);
    }

    public StrangerDescriptionState(String str, String str2, List<C1750750vYE> list, Drawable drawable, Integer num) {
        this.signature = str;
        this.status = str2;
        this.tagList = list;
        this.tagDrawable = drawable;
        this.tagTextColorRes = num;
    }
}
