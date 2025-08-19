package com.ss.android.ugc.aweme.profile.model;

import X.C1008460cEz;
import Y.ACallableS13S1000000_31;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.profile.api.CollegeApiManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public class CollegeSearchModel implements WeakHandler.IHandler {
    public volatile boolean isSearching;
    public Map<String, CollegeModel> mCollegeCache;
    public String mCurrentSchool;
    public final WeakHandler mHandler;
    public SearchCollegeListener mSearchListener;

    public interface SearchCollegeListener {
        void onCheckCollegeResult(boolean z);

        void onSearchCollegeFail();

        void onSearchCollegeSuccess(List<String> list);
    }

    public CollegeSearchModel() {
        this(null);
    }

    public CollegeSearchModel(SearchCollegeListener searchCollegeListener) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "CollegeSearchModel_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mCollegeCache = new HashMap();
        this.mSearchListener = searchCollegeListener;
    }

    public final void LIZ(String str) {
        if (this.isSearching) {
            return;
        }
        this.isSearching = true;
        this.mCurrentSchool = str;
        Map<String, CollegeModel> map = this.mCollegeCache;
        if (map != null && map.get(str) != null && !CollectionUtils.isEmpty(this.mCollegeCache.get(str).collegeList)) {
            this.mCollegeCache.get(str);
            SearchCollegeListener searchCollegeListener = this.mSearchListener;
            if (searchCollegeListener != null) {
                searchCollegeListener.onCheckCollegeResult(true);
            }
            this.isSearching = false;
            return;
        }
        WeakHandler weakHandler = this.mHandler;
        CollegeApiManager.CollegeApi collegeApi = CollegeApiManager.LIZ;
        C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS13S1000000_31(str, 4), 1);
    }

    public final void LIZIZ(String str) {
        if (this.isSearching) {
            return;
        }
        this.isSearching = true;
        this.mCurrentSchool = str;
        Map<String, CollegeModel> map = this.mCollegeCache;
        if (map != null && map.get(str) != null && !CollectionUtils.isEmpty(this.mCollegeCache.get(str).collegeList)) {
            List<String> list = this.mCollegeCache.get(str).collegeList;
            SearchCollegeListener searchCollegeListener = this.mSearchListener;
            if (searchCollegeListener != null) {
                searchCollegeListener.onSearchCollegeSuccess(list);
            }
            this.isSearching = false;
            return;
        }
        WeakHandler weakHandler = this.mHandler;
        CollegeApiManager.CollegeApi collegeApi = CollegeApiManager.LIZ;
        C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS13S1000000_31(str, 4), 0);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        List<String> list;
        Object obj = message.obj;
        if (obj instanceof Exception) {
            if (message.what == 0) {
                SearchCollegeListener searchCollegeListener = this.mSearchListener;
                if (searchCollegeListener != null) {
                    searchCollegeListener.onSearchCollegeFail();
                }
            } else {
                SearchCollegeListener searchCollegeListener2 = this.mSearchListener;
                if (searchCollegeListener2 != null) {
                    searchCollegeListener2.onCheckCollegeResult(false);
                }
            }
            this.isSearching = false;
            return;
        }
        int i = message.what;
        if (this.mSearchListener == null) {
            this.isSearching = false;
            return;
        }
        CollegeModel collegeModel = (CollegeModel) obj;
        if (collegeModel != null) {
            list = collegeModel.collegeList;
        } else {
            list = null;
        }
        if (CollectionUtils.isEmpty(list)) {
            if (i == 0) {
                this.mSearchListener.onSearchCollegeFail();
            } else {
                this.mSearchListener.onCheckCollegeResult(false);
            }
        } else {
            this.mCollegeCache.put(this.mCurrentSchool, collegeModel);
            if (i == 0) {
                this.mSearchListener.onSearchCollegeSuccess(list);
            } else {
                this.mSearchListener.onCheckCollegeResult(true);
            }
        }
        this.isSearching = false;
    }
}
