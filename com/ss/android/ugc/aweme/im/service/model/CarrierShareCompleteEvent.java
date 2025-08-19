package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC1847170y3k;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public class CarrierShareCompleteEvent implements Serializable {
    public String aid;
    public boolean canShowWhenCommentPanelShow;
    public IMContact contact;
    public List<IMContact> contactList;
    public int customToastBottomMargin;
    public String enterFrom;
    public String enterMethod;
    public boolean isFromSearchMore;
    public boolean isMulti;
    public String itemType;
    public transient SharePackage sharePackage;
    public boolean showTakeMsg;
    public String tips;
    public InterfaceC1847170y3k toastClickCallback;

    public CarrierShareCompleteEvent(IMContact iMContact, boolean z, String str, String str2) {
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
    }

    public CarrierShareCompleteEvent(String str, IMContact iMContact, boolean z, String str2, String str3) {
        this.tips = str;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str2;
        this.enterFrom = str3;
    }

    public CarrierShareCompleteEvent(IMContact iMContact, boolean z, String str, String str2, String str3) {
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.aid = str3;
    }

    public CarrierShareCompleteEvent(List<IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3) {
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.aid = str3;
    }

    public CarrierShareCompleteEvent(List<IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3, InterfaceC1847170y3k interfaceC1847170y3k) {
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.aid = str3;
        this.toastClickCallback = interfaceC1847170y3k;
    }

    public CarrierShareCompleteEvent(List<IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3, String str4, InterfaceC1847170y3k interfaceC1847170y3k) {
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.enterMethod = str3;
        this.aid = str4;
        this.toastClickCallback = interfaceC1847170y3k;
    }
}
