package com.bytedance.contactsKit.internal.bean;

import X.C19441410v3;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes33.dex */
public final class ContactUploadBean implements Serializable {
    public static final C19441410v3 Companion = new Object() { // from class: X.10v3
    };
    public String name;

    @SerializedName("phone_number")
    @Expose
    public List<String> phoneNumber;

    public final String getName() {
        return this.name;
    }

    public final List<String> getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPhoneNumber(List<String> list) {
        this.phoneNumber = list;
    }

    public final boolean isNameSameToNumber(Regex regex) {
        String strReplace;
        List<String> list;
        String str = this.name;
        if (str == null || (strReplace = regex.replace(str, "")) == null) {
            strReplace = "";
        }
        if (strReplace.length() > 0 && (list = this.phoneNumber) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(regex.replace((String) it.next(), ""), strReplace)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
