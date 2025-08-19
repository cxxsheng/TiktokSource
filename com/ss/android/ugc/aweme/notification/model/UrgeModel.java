package com.ss.android.ugc.aweme.notification.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.message.model.UrgeListResponse;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.api.UrgeApiManager;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes22.dex */
public class UrgeModel extends AbstractC1023460cdB<UrgeUserStruct, UrgeListResponse> {
    public long cursor;
    public int mRequestType;
    public int userType;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<UrgeUserStruct> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((UrgeListResponse) t2).LJJLIIIJLLLLLLLZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((UrgeListResponse) t2).LJJLJ() == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: com.ss.android.ugc.aweme.notification.model.UrgeModel$1, reason: invalid class name */
    public class AnonymousClass1 implements Callable<UrgeListResponse> {
        public final /* synthetic */ long val$cursor;
        public final /* synthetic */ int val$requestType;
        public final /* synthetic */ int val$userType;

        @Override // java.util.concurrent.Callable
        public final UrgeListResponse call() {
            try {
                if (this.val$requestType == 0) {
                    return UrgeApiManager.LIZIZ(this.val$userType, this.val$cursor);
                }
                return UrgeApiManager.LIZ(this.val$userType, this.val$cursor);
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.mo.UrgeModel$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e);
            }
        }

        public AnonymousClass1(int i, long j, int i2) {
            this.val$requestType = i;
            this.val$cursor = j;
            this.val$userType = i2;
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        int iIntValue = ((Integer) objArr[1]).intValue();
        if (this.mRequestType == 0 && iIntValue == 1) {
            this.userType = 0;
            this.mRequestType = iIntValue;
        }
        long j = this.cursor;
        int i = this.userType;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new AnonymousClass1(this.mRequestType, j, i), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        int iIntValue = ((Integer) objArr[1]).intValue();
        this.mRequestType = iIntValue;
        this.cursor = 0L;
        this.userType = 0;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new AnonymousClass1(iIntValue, 0L, 0), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.message.model.UrgeListResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        ?? r6 = (UrgeListResponse) obj;
        if (r6 != 0 && !CollectionUtils.isEmpty(r6.LJJLIIIJLLLLLLLZ())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                if (!z) {
                    int size = ((UrgeListResponse) this.mData).LJJLIIIJLLLLLLLZ().size();
                    int size2 = r6.LJJLIIIJLLLLLLLZ().size();
                    if (size >= 5000) {
                        ((UrgeListResponse) this.mData).setHasMore(0);
                    } else if (size2 + size >= 5000) {
                        ((UrgeListResponse) this.mData).LJJLIIIJLLLLLLLZ().addAll(r6.LJJLIIIJLLLLLLLZ().subList(0, 5000 - size));
                        ((UrgeListResponse) this.mData).setHasMore(0);
                    } else {
                        ((UrgeListResponse) this.mData).LJJLIIIJLLLLLLLZ().addAll(r6.LJJLIIIJLLLLLLLZ());
                        ((UrgeListResponse) this.mData).setHasMore(r6.LJJLJ());
                    }
                    this.cursor = r6.getTimestamp();
                    this.userType = r6.LJJLIIJ();
                    return;
                }
                ((UrgeListResponse) this.mData).setHasMore(0);
                return;
            }
            return;
        }
        this.mData = r6;
        if (z) {
            return;
        }
        this.cursor = r6.getTimestamp();
        this.userType = r6.LJJLIIJ();
    }
}
