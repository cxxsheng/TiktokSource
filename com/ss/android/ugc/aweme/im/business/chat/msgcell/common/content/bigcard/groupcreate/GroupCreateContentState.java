package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate;

import X.C05I4;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupCreateContentState extends C05I4 {
    public final String groupType;
    public final boolean isSocialGroup;
    public final boolean isWallpaperSet;
    public final Function3<Integer, String, View, Unit> onClickListener;
    public final Function1<String, Unit> onReportMob;

    public final GroupCreateContentState copy(boolean z, String str, boolean z2, Function3<? super Integer, ? super String, ? super View, Unit> function3, Function1<? super String, Unit> function1) {
        return new GroupCreateContentState(z, str, z2, function3, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupCreateContentState)) {
            return false;
        }
        GroupCreateContentState groupCreateContentState = (GroupCreateContentState) obj;
        return this.isWallpaperSet == groupCreateContentState.isWallpaperSet && Intrinsics.areEqual(this.groupType, groupCreateContentState.groupType) && this.isSocialGroup == groupCreateContentState.isSocialGroup && Intrinsics.areEqual(this.onClickListener, groupCreateContentState.onClickListener) && Intrinsics.areEqual(this.onReportMob, groupCreateContentState.onReportMob);
    }

    public int hashCode() {
        int i = (this.isWallpaperSet ? 1231 : 1237) * 31;
        String str = this.groupType;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.isSocialGroup ? 1231 : 1237)) * 31;
        Function3<Integer, String, View, Unit> function3 = this.onClickListener;
        int iHashCode2 = (iHashCode + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function1<String, Unit> function1 = this.onReportMob;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupCreateContentState(isWallpaperSet=");
        sb.append(this.isWallpaperSet);
        sb.append(", groupType=");
        sb.append(this.groupType);
        sb.append(", isSocialGroup=");
        sb.append(this.isSocialGroup);
        sb.append(", onClickListener=");
        sb.append(this.onClickListener);
        sb.append(", onReportMob=");
        sb.append(this.onReportMob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final Function3<Integer, String, View, Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public final Function1<String, Unit> getOnReportMob() {
        return this.onReportMob;
    }

    public final boolean isSocialGroup() {
        return this.isSocialGroup;
    }

    public final boolean isWallpaperSet() {
        return this.isWallpaperSet;
    }

    public GroupCreateContentState() {
        this(false, "", false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupCreateContentState(boolean z, String str, boolean z2, Function3<? super Integer, ? super String, ? super View, Unit> function3, Function1<? super String, Unit> function1) {
        this.isWallpaperSet = z;
        this.groupType = str;
        this.isSocialGroup = z2;
        this.onClickListener = function3;
        this.onReportMob = function1;
    }
}
