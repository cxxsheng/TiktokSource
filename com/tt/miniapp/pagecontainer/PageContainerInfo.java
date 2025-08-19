package com.tt.miniapp.pagecontainer;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PageContainerInfo {
    public final int TIMELINE_REPORTER_COUNTER;
    public long curHideTs;
    public PageContainerInterceptedReason curInterceptedReason;
    public long curShowTs;
    public final ArrayList<PageContainerInfoItem> records;
    public final String routeId;
    public boolean state;
    public final int webId;

    public final ArrayList<PageContainerInfoItem> getRecords$miniapp_basic_release() {
        return this.records;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final boolean getState() {
        return this.state;
    }

    public final int getWebId() {
        return this.webId;
    }

    public final Boolean needInterception() {
        return Boolean.valueOf(this.state);
    }

    public final void hide() {
        this.curHideTs = System.currentTimeMillis();
        this.state = false;
        recordOnce();
    }

    private final synchronized void recordOnce() {
        ArrayList<PageContainerInfoItem> arrayList = this.records;
        PageContainerInfoItem pageContainerInfoItem = new PageContainerInfoItem();
        pageContainerInfoItem.setShowTs(this.curShowTs);
        pageContainerInfoItem.setHideTs(this.curHideTs);
        pageContainerInfoItem.setReason(this.curInterceptedReason);
        arrayList.add(pageContainerInfoItem);
    }

    public final void show() {
        this.curShowTs = System.currentTimeMillis();
        this.curHideTs = 0L;
        this.curInterceptedReason = null;
        this.state = true;
    }

    public final synchronized JSONArray getTimelineRecords() {
        JSONArray jSONArray;
        String value;
        jSONArray = new JSONArray();
        for (PageContainerInfoItem pageContainerInfoItem : CollectionsKt___CollectionsKt.take(this.records, this.TIMELINE_REPORTER_COUNTER)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showTs", pageContainerInfoItem.getShowTs());
            jSONObject.put("hideTs", pageContainerInfoItem.getHideTs());
            PageContainerInterceptedReason reason = pageContainerInfoItem.getReason();
            if (reason != null) {
                value = reason.getValue();
            } else {
                value = null;
            }
            jSONObject.put(MiPushCommandMessage.KEY_REASON, value);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public final void setState(boolean z) {
        this.state = z;
    }

    public final void setIntercepted(PageContainerInterceptedReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.curHideTs = System.currentTimeMillis();
        this.state = false;
        this.curInterceptedReason = reason;
        recordOnce();
    }

    public PageContainerInfo(int i, String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.webId = i;
        this.routeId = routeId;
        this.records = new ArrayList<>();
        this.TIMELINE_REPORTER_COUNTER = 5;
    }
}
