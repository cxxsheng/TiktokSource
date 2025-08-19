package com.ss.android.ugc.aweme.im.service.model;

import android.text.TextUtils;
import com.bd.im.model.IIMContact;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes31.dex */
public abstract class IMContact implements IIMContact, Serializable {
    public Map<String, Object> extraInfo;
    public boolean isDefaultSelected;
    public boolean isStickTop;
    public int relationListItemType;
    public UserSource userSource = UserSource.IM;

    public enum UserSource {
        IM,
        Flow
    }

    public abstract UrlModel getDisplayAvatar();

    public abstract String getDisplayName();

    public abstract String getNickName();

    public abstract String getSecUid();

    public String getSingleId() {
        return "";
    }

    public String getUidS() {
        return "";
    }

    public abstract String getUserName();

    public abstract String toUidString();

    public int getType() {
        return this.relationListItemType;
    }

    public UserSource getUserSource() {
        return this.userSource;
    }

    public boolean isDefaultSelected() {
        return this.isDefaultSelected;
    }

    public boolean isStickTop() {
        return this.isStickTop;
    }

    public void setDefaultSelected(boolean z) {
        this.isDefaultSelected = z;
    }

    public void setStickTop(boolean z) {
        this.isStickTop = z;
    }

    public void setType(int i) {
        this.relationListItemType = i;
    }

    public void setUserSource(UserSource userSource) {
        this.userSource = userSource;
    }

    public Object getExtra(String str) {
        Map<String, Object> map = this.extraInfo;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean userEquals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IMContact) {
            return TextUtils.equals(((IMContact) obj).getSecUid(), getSecUid());
        }
        return false;
    }

    public void putExtra(String str, Serializable serializable) {
        if (str != null && serializable != null) {
            if (this.extraInfo == null) {
                this.extraInfo = new HashMap();
            }
            this.extraInfo.put(str, serializable);
        }
    }
}
