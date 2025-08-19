package com.ss.android.ugc.aweme.notification.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.C1294110jfi;
import X.C158S;
import X.C194884116h;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes33.dex */
public class NoticeModel extends AbstractC1023460cdB<BaseNotice, NoticeResponse> {
    public long mMaxTime;
    public long mMinTime;
    public final C194884116h mNoticePresenter;
    public int mNoticeType;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<BaseNotice> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((NoticeResponse) t2).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((NoticeResponse) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI() {
        T t2 = this.mData;
        if (((NoticeResponse) t2).items != null) {
            Iterator<BaseNotice> it = ((NoticeResponse) t2).items.iterator();
            while (it.hasNext()) {
                it.next().logPbBean = ((NoticeResponse) this.mData).logPbBean;
            }
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.notification.model.NoticeModel$1, reason: invalid class name */
    public class AnonymousClass1 implements Callable<NoticeResponse> {
        public final /* synthetic */ long val$maxTime;
        public final /* synthetic */ long val$minTime;
        public final /* synthetic */ int val$noticeType;
        public final /* synthetic */ Integer val$topGroup;

        @Override // java.util.concurrent.Callable
        public final NoticeResponse call() {
            try {
                int iLIZIZ = PlatformAbility.LIZIZ.getContact().LIZIZ();
                NoticeLogger$ListLogger.LIZIZ(this.val$maxTime, this.val$minTime, 20, this.val$noticeType, this.val$topGroup, iLIZIZ, C1294110jfi.LIZIZ());
                return C158S.LIZIZ(this.val$maxTime, this.val$minTime, 20, this.val$noticeType, this.val$topGroup, iLIZIZ, C1294110jfi.LIZIZ(), false, -1, false, "", -1, "", 0, 0L, 0, 0, 0);
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.mo.NoticeModel$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e);
            }
        }

        public AnonymousClass1(long j, long j2, int i, Integer num) {
            this.val$maxTime = j;
            this.val$minTime = j2;
            this.val$noticeType = i;
            this.val$topGroup = num;
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null) {
            if (objArr.length == 3 || objArr.length == 5) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long j = this.mMaxTime;
        long j2 = this.mMinTime;
        int iIntValue = ((Integer) objArr[1]).intValue();
        Integer num = (Integer) objArr[2];
        this.mNoticeType = iIntValue;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new AnonymousClass1(j, j2, iIntValue, num), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        this.mMaxTime = 0L;
        this.mMinTime = 0L;
        int iIntValue = ((Integer) objArr[1]).intValue();
        Integer num = (Integer) objArr[2];
        this.mNoticeType = iIntValue;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new AnonymousClass1(0L, 0L, iIntValue, num), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r6) throws org.json.JSONException {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r6 = (com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse) r6
            com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger.LIZJ(r6)
            r4 = 1
            r3 = 0
            if (r6 == 0) goto L97
            java.util.List r0 = r6.getItems()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L97
            r0 = 0
        L14:
            r5.mIsNewDataEmpty = r0
            if (r0 == 0) goto L8e
            r2 = 0
        L19:
            int r1 = r5.mListQueryType
            if (r1 == r4) goto L7c
            r0 = 4
            if (r1 != r0) goto L51
            boolean r0 = r5.mIsNewDataEmpty
            if (r0 != 0) goto L74
            T r0 = r5.mData
            com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r0 = (com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse) r0
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L3d
            T r0 = r5.mData
            com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r0 = (com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse) r0
            java.util.List r1 = r0.getItems()
            java.util.List r0 = r6.getItems()
            r1.addAll(r0)
        L3d:
            T r1 = r5.mData
            com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r1 = (com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse) r1
            boolean r0 = r6.hasMore
            r1.setHasMore(r0)
            long r0 = r6.maxTime
            r5.mMaxTime = r0
            long r0 = r6.minTime
            r5.mMinTime = r0
            r5.LJIIJJI()
        L51:
            int r1 = r5.mNoticeType
            r0 = 0
            com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZJ(r6, r1, r0)
            if (r6 == 0) goto L71
            java.util.List r0 = r6.getItems()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r6.logPbBean
            if (r0 == 0) goto L71
            java.lang.String r1 = r0.getImprId()
        L6b:
            int r0 = r5.mNoticeType
            X.C1321750kOI.LIZ(r0, r2, r1)
        L70:
            return
        L71:
            java.lang.String r1 = ""
            goto L6b
        L74:
            T r0 = r5.mData
            com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r0 = (com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse) r0
            r0.setHasMore(r3)
            goto L51
        L7c:
            r5.mData = r6
            boolean r0 = r5.mIsNewDataEmpty
            if (r0 != 0) goto L51
            long r0 = r6.maxTime
            r5.mMaxTime = r0
            long r0 = r6.minTime
            r5.mMinTime = r0
            r5.LJIIJJI()
            goto L51
        L8e:
            java.util.List r0 = r6.getItems()
            int r2 = r0.size()
            goto L19
        L97:
            r0 = 1
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.model.NoticeModel.handleData(java.lang.Object):void");
    }
}
