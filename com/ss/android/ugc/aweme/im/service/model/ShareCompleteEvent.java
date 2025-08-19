package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC20859116d8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ShareCompleteEvent implements Serializable {
    public String aid;
    public String buttonName;
    public String buttonType;
    public boolean canShowWhenCommentPanelShow;
    public IMContact contact;
    public List<IMContact> contactList;
    public int customToastBottomMargin;
    public String enterFrom;
    public String enterMethod;
    public boolean isFromSearchMore;
    public boolean isMulti;
    public boolean isWithCreateGroup;
    public String itemType;
    public transient String postscriptType;
    public transient SharePackage sharePackage;
    public boolean showTakeMsg;
    public boolean showToast;
    public String tips;
    public InterfaceC20859116d8 toastClickCallback;

    public InterfaceC20859116d8 getToastClickCallback() {
        return this.toastClickCallback;
    }

    public ShareCompleteEvent() {
        this.showToast = true;
    }

    public boolean changeSnackbarBottomOffset() {
        try {
            return JSONObjectProtectorUtils.getBoolean(new JSONObject(this.sharePackage.getExtras().getString("im_extra")), "change_snackbar_bottom_offset");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.mo.sha70", "chasna3botoff1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public int snackbarTottomOffset() {
        try {
            return JSONObjectProtectorUtils.getInt(new JSONObject(this.sharePackage.getExtras().getString("im_extra")), "snackbar_bottom_offset");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.mo.sha70", "sna3tot1off1", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }

    public ShareCompleteEvent(IMContact iMContact, boolean z, String str, String str2) {
        this.showToast = true;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
    }

    public ShareCompleteEvent(IMContact iMContact, String str, String str2, String str3) {
        this.showToast = true;
        this.contact = iMContact;
        this.enterFrom = str;
        this.enterMethod = str2;
        this.postscriptType = str3;
        this.itemType = "";
    }

    public ShareCompleteEvent(IMContact iMContact, boolean z, String str, String str2, String str3) {
        this.showToast = true;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.aid = str3;
    }

    public ShareCompleteEvent(String str, IMContact iMContact, boolean z, String str2, String str3) {
        this.showToast = true;
        this.tips = str;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str2;
        this.enterFrom = str3;
    }

    public ShareCompleteEvent(List<IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3) {
        this.showToast = true;
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.aid = str3;
    }

    public ShareCompleteEvent(List<IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3, InterfaceC20859116d8 interfaceC20859116d8) {
        this.showToast = true;
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.aid = str3;
        this.toastClickCallback = interfaceC20859116d8;
    }

    public ShareCompleteEvent(List<IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3, String str4, InterfaceC20859116d8 interfaceC20859116d8) {
        this.showToast = true;
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.enterMethod = str3;
        this.aid = str4;
        this.toastClickCallback = interfaceC20859116d8;
    }

    public ShareCompleteEvent(List<IMContact> list, IMContact iMContact, boolean z, String str, String str2, String str3, String str4, boolean z2, InterfaceC20859116d8 interfaceC20859116d8) {
        this.showToast = true;
        this.contactList = list;
        this.contact = iMContact;
        this.isMulti = z;
        this.itemType = str;
        this.enterFrom = str2;
        this.enterMethod = str3;
        this.aid = str4;
        this.isWithCreateGroup = z2;
        this.toastClickCallback = interfaceC20859116d8;
    }
}
