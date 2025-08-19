package com.ss.android.ugc.aweme.im.group.impl.business.create.config.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_create_group_panel_top_cell_config")
/* loaded from: classes31.dex */
public final class IMCreateGroupPanelTopCellSetting {

    @Group(isDefault = true)
    public static final CreateGroupPanelTopCellConfig LIZ = new CreateGroupPanelTopCellConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(358));

    public static final class CreateGroupPanelTopCellConfig implements Serializable {

        @SerializedName("f2f_group_create_entrance")
        public CreateGroupPanelTopCellItem f2fGroupCreateEntrance;

        @SerializedName("group_list_entrance")
        public CreateGroupPanelTopCellItem groupListEntrance;

        @SerializedName("public_group_create_entrance")
        public CreateGroupPanelTopCellItem publicGroupCreateEntrance;

        public final CreateGroupPanelTopCellItem getF2fGroupCreateEntrance() {
            return this.f2fGroupCreateEntrance;
        }

        public final CreateGroupPanelTopCellItem getGroupListEntrance() {
            return this.groupListEntrance;
        }

        public final CreateGroupPanelTopCellItem getPublicGroupCreateEntrance() {
            return this.publicGroupCreateEntrance;
        }

        public final void setF2fGroupCreateEntrance(CreateGroupPanelTopCellItem createGroupPanelTopCellItem) {
            this.f2fGroupCreateEntrance = createGroupPanelTopCellItem;
        }

        public final void setGroupListEntrance(CreateGroupPanelTopCellItem createGroupPanelTopCellItem) {
            this.groupListEntrance = createGroupPanelTopCellItem;
        }

        public final void setPublicGroupCreateEntrance(CreateGroupPanelTopCellItem createGroupPanelTopCellItem) {
            this.publicGroupCreateEntrance = createGroupPanelTopCellItem;
        }
    }

    public static final class CreateGroupPanelTopCellItem implements Serializable {

        @SerializedName("sub_title")
        public String subTitle;
        public String title;

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setSubTitle(String str) {
            this.subTitle = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }
    }
}
