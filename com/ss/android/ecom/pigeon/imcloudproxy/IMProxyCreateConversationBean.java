package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMProxyCreateConversationBean {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public List<Long> LIZLLL;
    public Map<String, String> LJ;
    public List<IMProxyCreateConversationMemberBean> LJFF = CollectionsKt__CollectionsKt.emptyList();

    public final String getAvatarUrl() {
        return null;
    }

    public final String getDescription() {
        return null;
    }

    public final String getName() {
        return null;
    }

    public final int getConversationType() {
        return this.LIZIZ;
    }

    public final List<Long> getIds() {
        return this.LIZLLL;
    }

    public final int getInbox() {
        return this.LIZ;
    }

    public final Map<String, String> getMap() {
        return this.LJ;
    }

    public final List<IMProxyCreateConversationMemberBean> getMemberBeanList() {
        return this.LJFF;
    }

    public final String getUniqueId() {
        return this.LIZJ;
    }

    public final void setConversationType(int i) {
        this.LIZIZ = i;
    }

    public final void setIds(List<Long> list) {
        this.LIZLLL = list;
    }

    public final void setInbox(int i) {
        this.LIZ = i;
    }

    public final void setMap(Map<String, String> map) {
        this.LJ = map;
    }

    public final void setUniqueId(String str) {
        this.LIZJ = str;
    }

    public final void setMemberBeanList(List<IMProxyCreateConversationMemberBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJFF = list;
    }
}
