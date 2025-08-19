package com.ss.android.ugc.aweme.api.commonsubscribe.api.bean;

import X.C394760FTb;
import X.InterfaceC390210FBo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class Subcategory implements Serializable, InterfaceC390210FBo<Subcategory> {

    @SerializedName("action_type")
    public int actionType;

    @SerializedName(Constants.APP_ID)
    public int appId;

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("channel_list")
    public List<SubscribeChannel> channelList;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("subcategory_id")
    public String id;

    @SerializedName("is_button_linkage")
    public boolean isButtonLinkage;

    @SerializedName("subcategory_name")
    public String name;

    @SerializedName("subcategory_desc")
    public String subcategoryDesc;

    @SerializedName("unsub_can_set")
    public boolean unSubCanSet;

    @SerializedName("update_time")
    public long updateTime;

    public static /* synthetic */ void getActionType$annotations() {
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final int getAppId() {
        return this.appId;
    }

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final List<SubscribeChannel> getChannelList() {
        return this.channelList;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSubcategoryDesc() {
        return this.subcategoryDesc;
    }

    public final boolean getUnSubCanSet() {
        return this.unSubCanSet;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final boolean isButtonLinkage() {
        return this.isButtonLinkage;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC390210FBo
    public Subcategory clone() {
        List<SubscribeChannel> listLIZ;
        Subcategory subcategory = new Subcategory();
        subcategory.id = this.id;
        subcategory.name = this.name;
        subcategory.iconUrl = this.iconUrl;
        subcategory.unSubCanSet = this.unSubCanSet;
        subcategory.isButtonLinkage = this.isButtonLinkage;
        List<SubscribeChannel> list = this.channelList;
        if (list != null) {
            listLIZ = C394760FTb.LIZ(list);
        } else {
            listLIZ = null;
        }
        subcategory.channelList = listLIZ;
        subcategory.updateTime = this.updateTime;
        subcategory.bizExtra = this.bizExtra;
        subcategory.appId = this.appId;
        subcategory.subcategoryDesc = this.subcategoryDesc;
        subcategory.actionType = this.actionType;
        return subcategory;
    }

    public final void setActionType(int i) {
        this.actionType = i;
    }

    public final void setAppId(int i) {
        this.appId = i;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setButtonLinkage(boolean z) {
        this.isButtonLinkage = z;
    }

    public final void setChannelList(List<SubscribeChannel> list) {
        this.channelList = list;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSubcategoryDesc(String str) {
        this.subcategoryDesc = str;
    }

    public final void setUnSubCanSet(boolean z) {
        this.unSubCanSet = z;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void update(Subcategory subcategory) {
        Object next;
        if (subcategory == null) {
            return;
        }
        this.id = subcategory.id;
        this.name = subcategory.name;
        this.iconUrl = subcategory.iconUrl;
        this.unSubCanSet = subcategory.unSubCanSet;
        this.isButtonLinkage = subcategory.isButtonLinkage;
        List<SubscribeChannel> list = subcategory.channelList;
        if (list != null) {
            for (SubscribeChannel subscribeChannel : list) {
                List<SubscribeChannel> list2 = this.channelList;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((SubscribeChannel) next).getId(), subscribeChannel.getId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    SubscribeChannel subscribeChannel2 = (SubscribeChannel) next;
                    if (subscribeChannel2 != null) {
                        subscribeChannel2.update(subscribeChannel);
                    }
                }
            }
        }
        this.updateTime = subcategory.updateTime;
        this.bizExtra = subcategory.bizExtra;
        this.appId = subcategory.appId;
        this.subcategoryDesc = subcategory.subcategoryDesc;
        this.actionType = subcategory.actionType;
    }
}
