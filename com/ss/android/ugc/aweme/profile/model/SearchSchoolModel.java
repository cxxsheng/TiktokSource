package com.ss.android.ugc.aweme.profile.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.profile.api.SchoolApiManager;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes22.dex */
public class SearchSchoolModel extends AbstractC1023460cdB<SchoolStruct.School, SchoolStruct> {
    public String keyWords;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<SchoolStruct.School> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((SchoolStruct) t2).LJJLIIIJLJLI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((SchoolStruct) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    /* renamed from: com.ss.android.ugc.aweme.profile.model.SearchSchoolModel$1, reason: invalid class name */
    public class AnonymousClass1 implements Callable {
        public final /* synthetic */ int val$count = 20;
        public final /* synthetic */ String val$keyWords;
        public final /* synthetic */ int val$page;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            String str = this.val$keyWords;
            int i = this.val$page;
            int i2 = this.val$count;
            SchoolApiManager.SchoolApi schoolApi = SchoolApiManager.LIZ;
            try {
                if (TextUtils.isEmpty(str)) {
                    return SchoolApiManager.LIZ.schoolList(i, i2).get();
                }
                return SchoolApiManager.LIZ.searchSchool(str, i, i2).get();
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.api.sch16", "seasch2", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e);
            }
        }

        public AnonymousClass1(String str, int i) {
            this.val$keyWords = str;
            this.val$page = i;
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null) {
            if (objArr.length == 2 || objArr.length == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        String str = (String) objArr[1];
        this.keyWords = str;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new AnonymousClass1(str, 0), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        int page;
        String str = this.keyWords;
        if (isDataEmpty()) {
            page = 0;
        } else {
            page = ((SchoolStruct) this.mData).getPage();
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new AnonymousClass1(str, page), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.profile.model.SchoolStruct] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        ?? r4 = (SchoolStruct) obj;
        int i = this.mListQueryType;
        boolean z = true;
        if (i != 1) {
            if (i == 4 && this.mData != 0) {
                if (r4 != 0 && !CollectionUtils.isEmpty(r4.LJJLIIIJLJLI())) {
                    z = false;
                }
                this.mIsNewDataEmpty = z;
                if (z) {
                    ((SchoolStruct) this.mData).setHasMore(false);
                    return;
                }
                if (((SchoolStruct) this.mData).LJJLIIIJLJLI() != null) {
                    ((SchoolStruct) this.mData).LJJLIIIJLJLI().addAll(r4.LJJLIIIJLJLI());
                }
                ((SchoolStruct) this.mData).setHasMore(r4.isHasMore());
                ((SchoolStruct) this.mData).setPage(r4.getPage());
                return;
            }
            return;
        }
        this.mData = r4;
    }
}
