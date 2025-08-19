package com.ss.android.ugc.awemepushapi;

/* loaded from: classes38.dex */
public interface IBasePushPermissionLoadStrategy<T> {
    PermissionType getPermissionType();

    IPushPermissionUIGuideLoadListener<T> getPushPermissionUIComponentLoadListener();

    public static final class DefaultImpls {
        public static <T> PermissionType getPermissionType(IBasePushPermissionLoadStrategy<T> iBasePushPermissionLoadStrategy) {
            return PermissionType.PERMISSION_TYPE_CUSTOMIZED;
        }
    }
}
