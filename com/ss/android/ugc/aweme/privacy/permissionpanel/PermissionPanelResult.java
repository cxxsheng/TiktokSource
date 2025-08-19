package com.ss.android.ugc.aweme.privacy.permissionpanel;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PermissionPanelResult {
    public int LIZ;
    public int LIZIZ;
    public List<? extends User> LIZJ;
    public List<String> LIZLLL;
    public List<? extends User> LJ;
    public PermissionDialogExitWay LJFF;
    public NearbyPermission LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public static final class Builder {
        public final PermissionPanelResult result = new PermissionPanelResult();

        public final PermissionPanelResult build() {
            return this.result;
        }

        public final Builder dontShareUserList(List<String> list) {
            this.result.LIZLLL = list;
            return this;
        }

        public final Builder excludeUserList(List<? extends User> list) {
            this.result.LIZJ = list;
            return this;
        }

        public final Builder fromPermission(int i) {
            this.result.LIZIZ = i;
            return this;
        }

        public final Builder needUpdateCloseFriendsPermission(boolean z) {
            this.result.LJII = z;
            return this;
        }

        public final Builder needUpdateDontSharePermission(boolean z) {
            this.result.LJIIIIZZ = z;
            return this;
        }

        public final Builder partSeeUserList(List<? extends User> list) {
            this.result.LJ = list;
            return this;
        }

        public final Builder permission(int i) {
            this.result.LIZ = i;
            return this;
        }

        public final Builder exitMethod(PermissionDialogExitWay exitMethod) {
            Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
            PermissionPanelResult permissionPanelResult = this.result;
            permissionPanelResult.getClass();
            permissionPanelResult.LJFF = exitMethod;
            return this;
        }

        public final Builder nearbyPublishMode(NearbyPermission nearbyPublishMode) {
            Intrinsics.checkNotNullParameter(nearbyPublishMode, "nearbyPublishMode");
            PermissionPanelResult permissionPanelResult = this.result;
            permissionPanelResult.getClass();
            permissionPanelResult.LJI = nearbyPublishMode;
            return this;
        }
    }

    public PermissionPanelResult() {
        PermissionItemType permissionItemType = PermissionItemType.NONE;
        this.LIZ = permissionItemType.getValue();
        this.LIZIZ = permissionItemType.getValue();
        this.LJFF = PermissionDialogExitWay.AUTO;
        this.LJI = NearbyPermission.ALLOW;
    }
}
