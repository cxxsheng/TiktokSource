package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public final /* synthetic */ class CloseFriendsTypeItemFilter$getFilter$4 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public CloseFriendsTypeItemFilter$getFilter$4(Object obj) {
        super(1, obj, CloseFriendsTypeItemFilter.class, "closeFriendsFilter", "closeFriendsFilter(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Boolean invoke(int i) {
        boolean z;
        this.receiver.getClass();
        if (i != PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS.getValue() && i != PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS.getValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
