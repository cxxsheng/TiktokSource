package com.ss.android.ugc.aweme.miniapp_api.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CollectedMicroAppListModel extends AbstractC1023460cdB<MicroAppInfo, CollectedMicroAppListResponse> {
    public static final Companion Companion = new Companion();
    public int cursor;
    public boolean mHasMore;
    public final ArrayList<MicroAppInfo> mMicroAppInfos;
    public final String secUid;
    public final String uid;

    public static final class Companion {
    }

    @Override // X.AbstractC1023460cdB
    public List<MicroAppInfo> getItems() {
        return this.mMicroAppInfos;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // X.AbstractC1023460cdB
    public boolean isHasMore() {
        return this.mHasMore;
    }

    public CollectedMicroAppListModel() {
        this("", "");
    }

    public CollectedMicroAppListModel(String str) {
        this(str, "");
    }

    private final void fetchList(final int i) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.miniapp_api.model.CollectedMicroAppListModel.fetchList.1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return MicroAppApi.getCollectedMicroAppList(i, 20, this.getUid(), this.getSecUid());
            }
        }, 0);
    }

    @Override // X.C0G80
    public boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        fetchList(this.cursor);
    }

    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        fetchList(0);
    }

    @Override // X.C0G80
    public void handleData(CollectedMicroAppListResponse collectedMicroAppListResponse) {
        boolean zBooleanValue;
        int iIntValue = 0;
        if (collectedMicroAppListResponse != null && !CollectionUtils.isEmpty(collectedMicroAppListResponse.getCollectedMicroAppList())) {
            Boolean hasMore = collectedMicroAppListResponse.getHasMore();
            if (hasMore != null) {
                zBooleanValue = hasMore.booleanValue();
            } else {
                zBooleanValue = true;
            }
            this.mHasMore = zBooleanValue;
            Integer cursor = collectedMicroAppListResponse.getCursor();
            if (cursor != null) {
                iIntValue = cursor.intValue();
            }
            this.cursor = iIntValue;
            if (this.mListQueryType == 1) {
                this.mMicroAppInfos.clear();
            }
            ArrayList<MicroAppInfo> arrayList = this.mMicroAppInfos;
            List<MicroAppInfo> collectedMicroAppList = collectedMicroAppListResponse.getCollectedMicroAppList();
            if (collectedMicroAppList == null) {
                collectedMicroAppList = new ArrayList<>();
            }
            arrayList.addAll(collectedMicroAppList);
            return;
        }
        this.mHasMore = false;
        if (this.mListQueryType == 1) {
            this.mMicroAppInfos.clear();
        }
    }

    public CollectedMicroAppListModel(String str, String str2) {
        this.uid = str;
        this.secUid = str2;
        this.mMicroAppInfos = new ArrayList<>();
    }
}
