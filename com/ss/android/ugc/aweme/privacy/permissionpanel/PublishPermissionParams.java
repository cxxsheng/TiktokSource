package com.ss.android.ugc.aweme.privacy.permissionpanel;

import X.C0TJK;
import android.content.DialogInterface;
import android.widget.PopupWindow;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPermissionParams extends C0TJK {
    public boolean LJIL = true;
    public boolean LJJ;
    public Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;

    public static final class Builder {
        public final PublishPermissionParams params = new PublishPermissionParams();

        public final PublishPermissionParams build() {
            return this.params;
        }

        public final Builder aweme(Aweme aweme) {
            this.params.LIZJ = aweme;
            return this;
        }

        public final Builder awemeId(String str) {
            this.params.LIZIZ = str;
            return this;
        }

        public final Builder banDismissAfterClick(boolean z) {
            this.params.getClass();
            return this;
        }

        public final Builder blockPermissionChangeAction(Function0<Boolean> function0) {
            this.params.LJIIJJI = function0;
            return this;
        }

        public final Builder bottomWindowAnimRes(int i) {
            this.params.LJII = i;
            return this;
        }

        public final Builder fromSocialCamera(boolean z) {
            this.params.LJJII = z;
            return this;
        }

        public final Builder hasScheduledPublish(boolean z) {
            this.params.LJIJ = z;
            return this;
        }

        public final Builder initAdvancedSettingsAction(Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3) {
            this.params.LJJI = function3;
            return this;
        }

        public final Builder initPermission(int i) {
            this.params.LJ = i;
            return this;
        }

        public final Builder isPaidToWatch(boolean z) {
            this.params.LJIIZILJ = z;
            return this;
        }

        public final Builder lifecycleOwner(LifecycleOwner lifecycleOwner) {
            this.params.LIZ = lifecycleOwner;
            return this;
        }

        public final Builder needRequestPartSee(boolean z) {
            this.params.LJIJI = z;
            return this;
        }

        public final Builder needShowAdvanceSettingsItem(boolean z) {
            this.params.LJIIJ = z;
            return this;
        }

        public final Builder needShowHeaderText(boolean z) {
            this.params.LJIIIZ = z;
            return this;
        }

        public final Builder needShowPanelDescription(boolean z) {
            this.params.LJJIFFI = z;
            return this;
        }

        public final Builder needShowPanelFooter(boolean z) {
            this.params.LJI = z;
            return this;
        }

        public final Builder needStore(boolean z) {
            this.params.LJIL = z;
            return this;
        }

        public final Builder onDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.params.LJIJJLI = onDismissListener;
            return this;
        }

        public final Builder onResultListener(Function1<? super PermissionPanelResult, Unit> function1) {
            this.params.LJIILIIL = function1;
            return this;
        }

        public final Builder shouldShowCloseFriendsGuide(boolean z) {
            this.params.LJJ = z;
            return this;
        }

        public final Builder extraMobMap(Map<String, ? extends Object> extraMap) {
            Intrinsics.checkNotNullParameter(extraMap, "extraMap");
            PublishPermissionParams publishPermissionParams = this.params;
            publishPermissionParams.getClass();
            publishPermissionParams.LJIJJ = extraMap;
            return this;
        }

        public final Builder isNeedTopBar(boolean z) {
            this.params.LJIIIIZZ = Boolean.valueOf(z);
            return this;
        }

        public final Builder permissionAwemeType(PermissionAwemeType permissionAwemeType) {
            Intrinsics.checkNotNullParameter(permissionAwemeType, "permissionAwemeType");
            PublishPermissionParams publishPermissionParams = this.params;
            publishPermissionParams.getClass();
            publishPermissionParams.LIZLLL = permissionAwemeType;
            return this;
        }

        public final Builder scene(PermissionPanelScene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            PublishPermissionParams publishPermissionParams = this.params;
            publishPermissionParams.getClass();
            publishPermissionParams.LJFF = scene;
            return this;
        }

        public final Builder disablePermissionItemTypeList(List<? extends PermissionItemType> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            PublishPermissionParams publishPermissionParams = this.params;
            List<PermissionItemType> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) types);
            publishPermissionParams.getClass();
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            publishPermissionParams.LJIIL = mutableList;
            return this;
        }

        public final Builder dontShareSelectUidList(List<String> uidList) {
            Intrinsics.checkNotNullParameter(uidList, "uidList");
            PublishPermissionParams publishPermissionParams = this.params;
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) uidList);
            publishPermissionParams.getClass();
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            publishPermissionParams.LJIILJJIL = mutableList;
            return this;
        }

        public final Builder excludeUserList(List<? extends User> userList) {
            Intrinsics.checkNotNullParameter(userList, "userList");
            PublishPermissionParams publishPermissionParams = this.params;
            List<User> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) userList);
            publishPermissionParams.getClass();
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            publishPermissionParams.LJIILL = mutableList;
            return this;
        }

        public final Builder partSeeUserList(List<? extends User> userList) {
            Intrinsics.checkNotNullParameter(userList, "userList");
            PublishPermissionParams publishPermissionParams = this.params;
            List<User> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) userList);
            publishPermissionParams.getClass();
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            publishPermissionParams.LJIILLIIL = mutableList;
            return this;
        }
    }
}
