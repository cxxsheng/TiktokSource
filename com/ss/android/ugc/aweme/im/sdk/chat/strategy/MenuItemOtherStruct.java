package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import X.InterfaceC1735810vA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MenuItemOtherStruct implements Serializable, InterfaceC1735810vA8<MenuItemOtherStruct>, Parcelable {
    public static final Parcelable.Creator<MenuItemOtherStruct> CREATOR = new C445510HSg(MenuItemOtherStruct.class);

    @SerializedName("jump_info")
    public MenuAction action;

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("index_local")
    public Integer index;

    @SerializedName("item_type")
    public Integer itemType;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("menu_item_id")
    public String menuId;

    @SerializedName("sub_menu_item_list")
    public List<MenuItemOtherStruct> subMenuItems;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.index == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.index.intValue());
        }
        parcel.writeString(this.menuId);
        if (this.itemType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.itemType.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeTypedList(this.subMenuItems);
        parcel.writeParcelable(this.action, i);
        parcel.writeString(this.logExtra);
        parcel.writeMap(this.ext);
    }

    public MenuItemOtherStruct() {
    }

    public final MenuAction getAction() {
        return this.action;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Integer getItemType() {
        return this.itemType;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getMenuId() {
        return this.menuId;
    }

    public final List<MenuItemOtherStruct> getSubMenuItems() {
        return this.subMenuItems;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // X.InterfaceC1735810vA8
    public String buildIndex() {
        String str = this.menuId;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* renamed from: cloneDefault, reason: merged with bridge method [inline-methods] */
    public MenuItemOtherStruct m911cloneDefault() {
        MenuItemOtherStruct menuItemOtherStruct = new MenuItemOtherStruct();
        LIZ(menuItemOtherStruct, this);
        return menuItemOtherStruct;
    }

    public final String getMobMenuType() {
        Integer actionType;
        List<MenuItemOtherStruct> list = this.subMenuItems;
        if (list != null && !list.isEmpty()) {
            return "compound_menu";
        }
        MenuAction menuAction = this.action;
        if (menuAction != null && (actionType = menuAction.getActionType()) != null) {
            if (actionType.intValue() != 1 && actionType.intValue() != 2 && actionType.intValue() != 3 && actionType.intValue() != 4) {
                if (actionType.intValue() == 5) {
                    return "download_link_menu";
                }
                if (actionType.intValue() == 6) {
                    return "autoreply_menu";
                }
                return "";
            }
            return "url_menu";
        }
        return "";
    }

    public final void setAction(MenuAction menuAction) {
        this.action = menuAction;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setMenuId(String str) {
        this.menuId = str;
    }

    public final void setSubMenuItems(List<MenuItemOtherStruct> list) {
        this.subMenuItems = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    @Override // X.InterfaceC1735810vA8
    public void clearWithIndex(int i) {
        LIZ(this, null);
        this.index = Integer.valueOf(i);
    }

    public void fillDataWithIndexNode(MenuItemOtherStruct indexNode) {
        Intrinsics.checkNotNullParameter(indexNode, "indexNode");
        LIZ(this, indexNode);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC1735810vA8
    public MenuItemOtherStruct buildIndexNode(int i) {
        MenuItemOtherStruct menuItemOtherStructM911cloneDefault = (MenuItemOtherStruct) GsonUtil.LJII(MenuItemOtherStruct.class, GsonUtil.LJIIJJI(this));
        if (menuItemOtherStructM911cloneDefault == null) {
            menuItemOtherStructM911cloneDefault = m911cloneDefault();
        }
        menuItemOtherStructM911cloneDefault.index = Integer.valueOf(i);
        menuItemOtherStructM911cloneDefault.subMenuItems = null;
        return menuItemOtherStructM911cloneDefault;
    }

    public MenuItemOtherStruct(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.index = null;
        } else {
            this.index = Integer.valueOf(parcel.readInt());
        }
        this.menuId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.itemType = null;
        } else {
            this.itemType = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        this.subMenuItems = parcel.createTypedArrayList(CREATOR);
        this.action = (MenuAction) parcel.readParcelable(MenuAction.class.getClassLoader());
        this.logExtra = parcel.readString();
        this.ext = parcel.readHashMap(MenuItemOtherStruct.class.getClassLoader());
    }

    public static void LIZ(MenuItemOtherStruct menuItemOtherStruct, MenuItemOtherStruct menuItemOtherStruct2) {
        Integer num;
        String str;
        Integer num2;
        String str2;
        MenuAction menuAction;
        String str3;
        Map<String, String> map = null;
        if (menuItemOtherStruct2 != null) {
            num = menuItemOtherStruct2.index;
        } else {
            num = null;
        }
        menuItemOtherStruct.index = num;
        if (menuItemOtherStruct2 != null) {
            str = menuItemOtherStruct2.menuId;
        } else {
            str = null;
        }
        menuItemOtherStruct.menuId = str;
        if (menuItemOtherStruct2 != null) {
            num2 = menuItemOtherStruct2.itemType;
        } else {
            num2 = null;
        }
        menuItemOtherStruct.itemType = num2;
        if (menuItemOtherStruct2 != null) {
            str2 = menuItemOtherStruct2.title;
        } else {
            str2 = null;
        }
        menuItemOtherStruct.title = str2;
        if (menuItemOtherStruct2 != null) {
            menuAction = menuItemOtherStruct2.action;
        } else {
            menuAction = null;
        }
        menuItemOtherStruct.action = menuAction;
        if (menuItemOtherStruct2 != null) {
            str3 = menuItemOtherStruct2.logExtra;
        } else {
            str3 = null;
        }
        menuItemOtherStruct.logExtra = str3;
        if (menuItemOtherStruct2 != null) {
            map = menuItemOtherStruct2.ext;
        }
        menuItemOtherStruct.ext = map;
    }
}
