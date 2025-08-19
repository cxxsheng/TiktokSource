package com.ss.android.ugc.aweme.im.service.model;

import X.C1847180y3l;
import X.InterfaceC1847150y3i;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LongPressRealShareCompleteEvent implements Serializable {
    public static final C1847180y3l Companion = new Object() { // from class: X.0y3l
    };
    public transient SharePackage a;
    public String aid;
    public transient String b;
    public boolean canShowWhenCommentPanelShow;
    public IMContact contact;
    public List<? extends IMContact> contactList;
    public int customToastBottomMargin;
    public String enterFrom;
    public String enterMethod;
    public boolean isFromSearchMore;
    public boolean isMulti;
    public String itemType;
    public boolean showTakeMsg;
    public boolean showToast;
    public String tips;
    public InterfaceC1847150y3i toastClickCallback;

    public final InterfaceC1847150y3i getToastClickCallback() {
        return null;
    }

    public final String getAid() {
        return this.aid;
    }

    public final boolean getCanShowWhenCommentPanelShow() {
        return this.canShowWhenCommentPanelShow;
    }

    public final IMContact getContact() {
        return this.contact;
    }

    public final List<IMContact> getContactList() {
        return this.contactList;
    }

    public final int getCustomToastBottomMargin() {
        return this.customToastBottomMargin;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getPostscriptType() {
        return this.b;
    }

    public final SharePackage getSharePackage() {
        return this.a;
    }

    public final boolean getShowTakeMsg() {
        return this.showTakeMsg;
    }

    public final boolean getShowToast() {
        return this.showToast;
    }

    public final String getTips() {
        return this.tips;
    }

    public final boolean isFromSearchMore() {
        return this.isFromSearchMore;
    }

    public final boolean isMulti() {
        return this.isMulti;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setCanShowWhenCommentPanelShow(boolean z) {
        this.canShowWhenCommentPanelShow = z;
    }

    public final void setContact(IMContact iMContact) {
        this.contact = iMContact;
    }

    public final void setContactList(List<? extends IMContact> list) {
        this.contactList = list;
    }

    public final void setCustomToastBottomMargin(int i) {
        this.customToastBottomMargin = i;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFromSearchMore(boolean z) {
        this.isFromSearchMore = z;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public final void setMulti(boolean z) {
        this.isMulti = z;
    }

    public final void setPostscriptType(String str) {
        this.b = str;
    }

    public final void setSharePackage(SharePackage sharePackage) {
        this.a = sharePackage;
    }

    public final void setShowTakeMsg(boolean z) {
        this.showTakeMsg = z;
    }

    public final void setShowToast(boolean z) {
        this.showToast = z;
    }

    public final void setTips(String str) {
        this.tips = str;
    }

    public LongPressRealShareCompleteEvent(IMContact contact, String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.showToast = true;
        this.contact = contact;
        this.enterFrom = enterFrom;
        this.enterMethod = str;
        this.b = str2;
        this.itemType = "";
    }

    public LongPressRealShareCompleteEvent(IMContact contact, boolean z, String itemType, String enterFrom) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.showToast = true;
        this.contact = contact;
        this.isMulti = z;
        this.itemType = itemType;
        this.enterFrom = enterFrom;
    }

    public LongPressRealShareCompleteEvent(String str, IMContact contact, boolean z, String itemType, String enterFrom) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.showToast = true;
        this.tips = str;
        this.contact = contact;
        this.isMulti = z;
        this.itemType = itemType;
        this.enterFrom = enterFrom;
    }

    public LongPressRealShareCompleteEvent(IMContact contact, boolean z, String itemType, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.showToast = true;
        this.contact = contact;
        this.isMulti = z;
        this.itemType = itemType;
        this.enterFrom = enterFrom;
        this.aid = str;
    }

    public LongPressRealShareCompleteEvent(List<? extends IMContact> list, IMContact contact, boolean z, String itemType, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.showToast = true;
        this.contactList = list;
        this.contact = contact;
        this.isMulti = z;
        this.itemType = itemType;
        this.enterFrom = enterFrom;
        this.aid = str;
    }

    public LongPressRealShareCompleteEvent(List<? extends IMContact> list, IMContact contact, boolean z, String itemType, String enterFrom, String str, InterfaceC1847150y3i interfaceC1847150y3i) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.showToast = true;
        this.contactList = list;
        this.contact = contact;
        this.isMulti = z;
        this.itemType = itemType;
        this.enterFrom = enterFrom;
        this.aid = str;
    }

    public LongPressRealShareCompleteEvent(List<? extends IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3, String str4, InterfaceC1847150y3i interfaceC1847150y3i) {
        this.showToast = true;
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.enterMethod = str3;
        this.aid = str4;
    }
}
