package com.ss.android.ugc.aweme.discover.model;

import O.O;
import X.C1167180gMz;
import X.C1181120gjT;
import X.C1221010hlo;
import X.C1260110ims;
import X.C2201991Azy;
import X.C896060Yyn;
import android.text.TextUtils;
import android.util.Pair;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.absettings.FixSearchHistoryAnrExp;
import com.ss.android.ugc.aweme.discover.presenter.SearchLiveStatusApi;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.search.history.SearchFrequentHistoryHelper;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class NormalSearchHistoryManager implements ISearchHistoryManager, IAccountService.ILoginOrLogoutListener {
    public static String IS_NORMAL_SEARCH_HISTORY_WORD_CHANGED = "IS_NORMAL_SEARCH_HISTORY_WORD_CHANGED";
    public static String TAG = "NormalSearchHistoryManagerTAG";
    public static String UN_LOGIN_USER_ID = "FAKE_USER";
    public static NormalSearchHistoryManager sManager;
    public IAccountService accountService;
    public List<Pair<String, List<SearchHistory>>> allLocalHistory;
    public List<SearchHistory> currentUserLocalHistory;
    public Gson gson;
    public String mCustomKey;
    public int mMaxCacheNumber = ABManager.getInstance().getIntValue(true, "max_history_item_store_limit", 31744, 100);
    public int mMaxUserCacheNumber = 10;
    public int mHistoryShowingLimit = 10;

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJII(String str, boolean z) {
    }

    public String LJIILIIL() {
        return "recent_history";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NormalSearchHistoryManager";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public String getKey() {
        String str = this.mCustomKey;
        if (str != null) {
            return str;
        }
        return "recent_history_v2";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final synchronized List<SearchHistory> LIZJ() {
        return new ArrayList(this.currentUserLocalHistory);
    }

    public static NormalSearchHistoryManager LJIIZILJ() {
        if (sManager == null) {
            synchronized (NormalSearchHistoryManager.class) {
                if (sManager == null) {
                    sManager = new NormalSearchHistoryManager();
                }
            }
        }
        return sManager;
    }

    public void LJIILLIIL() {
        this.gson = new Gson();
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        this.accountService = iAccountServiceLIZLLL;
        iAccountServiceLIZLLL.addLoginOrLogoutListener(this);
        this.allLocalHistory = LJIILL();
        LJIIL();
    }

    public NormalSearchHistoryManager() {
        LJIILLIIL();
    }

    public static void LJIJI() {
        C1181120gjT.LJFF(TAG, "onSearchHistoryChanged");
        if (((Boolean) FixSearchHistoryAnrExp.LIZ.getValue()).booleanValue()) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0gN0
                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.postSticky(new C1167180gMz());
                }
            });
        } else {
            EventBusWrapper.postSticky(new C1167180gMz());
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final synchronized void LJIIIZ() {
        C1181120gjT.LJFF(TAG, "clearSearchHistory");
        this.currentUserLocalHistory.clear();
        SearchWordTypeManager.LIZ().clear();
        SearchWordTypeManager.LIZJ().clear();
        LJJI();
        LJIJI();
    }

    public final List<SearchHistory> LJIILJJIL() {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOldSearchHistory()");
        sb.append(C2201991Azy.LJ().LIZLLL(SearchHistory.class, LJIILIIL()));
        C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
        return C2201991Azy.LJ().LIZLLL(SearchHistory.class, LJIILIIL());
    }

    public final void LJJI() {
        try {
            String json = this.gson.toJson(this.allLocalHistory, new TypeToken<List<Pair<String, List<MusicSearchHistory>>>>() { // from class: com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager.1
            }.getType());
            C1181120gjT.LJFF(TAG, O.C("updateSearchHistoryInSp store ", json));
            C2201991Azy.LJ().LJIIIIZZ(getKey(), json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.nor12", "useahisinsp", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJIIIIZZ() {
        Set<String> stringSet;
        C1181120gjT.LJFF(TAG, "deleteAllSearchFrequentHistory");
        String strLIZ = SearchFrequentHistoryHelper.LIZ();
        if (strLIZ == null) {
            stringSet = new LinkedHashSet<>();
        } else {
            stringSet = SearchFrequentHistoryHelper.LIZIZ().getStringSet(strLIZ, new LinkedHashSet());
            Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
        }
        for (String str : stringSet) {
            if (!str.isEmpty()) {
                ((SearchLiveStatusApi) C1260110ims.LIZIZ.create(SearchLiveStatusApi.class)).deleteHistoryWord(str).continueWith((Continuation<String, TContinuationResult>) C896060Yyn.a, Task.UI_THREAD_EXECUTOR);
            }
        }
        String strLIZ2 = SearchFrequentHistoryHelper.LIZ();
        if (strLIZ2 != null) {
            SearchFrequentHistoryHelper.LIZIZ().erase(strLIZ2);
        }
    }

    public final synchronized void LJIIL() {
        String curUserId;
        C1181120gjT.LJFF(TAG, "ensureCurrentUserLocalHistory");
        IAccountUserService iAccountUserServiceUserService = this.accountService.userService();
        if (iAccountUserServiceUserService.isLogin()) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = UN_LOGIN_USER_ID;
        }
        Iterator<Pair<String, List<SearchHistory>>> it = this.allLocalHistory.iterator();
        this.currentUserLocalHistory = Collections.synchronizedList(new ArrayList());
        while (it.hasNext()) {
            Pair<String, List<SearchHistory>> next = it.next();
            if (next != null && TextUtils.equals((CharSequence) next.first, curUserId)) {
                this.currentUserLocalHistory.addAll((Collection) next.second);
                it.remove();
            }
        }
        this.allLocalHistory.add(0, new Pair<>(curUserId, this.currentUserLocalHistory));
        if (this.mMaxUserCacheNumber > 0 && this.allLocalHistory.size() > this.mMaxUserCacheNumber) {
            this.allLocalHistory.remove(r1.size() - 1);
        }
        LJJI();
    }

    public final synchronized void LJIJJLI() {
        Iterator<Pair<String, List<SearchHistory>>> it = this.allLocalHistory.iterator();
        SearchWordTypeManager.LIZ().clear();
        SearchWordTypeManager.LIZJ().clear();
        while (it.hasNext()) {
            Pair<String, List<SearchHistory>> next = it.next();
            if (next != null && TextUtils.equals((CharSequence) next.first, UN_LOGIN_USER_ID)) {
                C1181120gjT.LJFF(TAG, "removeFakeUserHistory");
                if (next.second != null) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeFakeUserHistory:size");
                    sb.append(((List) next.second).size());
                    C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
                }
                it.remove();
            }
        }
    }

    public final List<Pair<String, List<SearchHistory>>> LJIILL() {
        try {
            String strLIZJ = C2201991Azy.LJ().LIZJ(getKey(), "");
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSearchHistoryInSp: ");
            sb.append(strLIZJ);
            C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(strLIZJ)) {
                List<SearchHistory> listLJIILJJIL = LJIILJJIL();
                C1181120gjT.LJFF(TAG, "deleteOldSearchHistory");
                C1221010hlo c1221010hloLJ = C2201991Azy.LJ();
                c1221010hloLJ.LJ().remove(LJIILIIL()).apply();
                ArrayList arrayList = new ArrayList();
                this.allLocalHistory = arrayList;
                arrayList.add(new Pair(UN_LOGIN_USER_ID, listLJIILJJIL));
            } else {
                this.allLocalHistory = (List) this.gson.fromJson(strLIZJ, new TypeToken<List<Pair<String, List<SearchHistory>>>>() { // from class: com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager.2
                }.getType());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.nor12", "gseahisinsp", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        if (this.allLocalHistory == null) {
            this.allLocalHistory = new ArrayList();
        }
        String str2 = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSearchHistoryInSp finally get ");
        sb2.append(this.allLocalHistory.toString());
        C1181120gjT.LJFF(str2, StringBuilderCache.release(sb2));
        return this.allLocalHistory;
    }

    public NormalSearchHistoryManager(String str) {
        this.mCustomKey = str;
        LJIILLIIL();
    }

    public static void LJIL(SearchHistory searchHistory) {
        if (searchHistory == null) {
            C1181120gjT.LJFF(TAG, "removeSearchHistoryUid: history == null");
            return;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeSearchHistoryUid:");
        sb.append(searchHistory.LIZLLL());
        sb.append("type:");
        sb.append(searchHistory.LJIIIIZZ());
        C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
        searchHistory.LJIL(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final synchronized List<SearchHistory> LJIIJJI(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (SearchHistory searchHistory : this.currentUserLocalHistory) {
            if (searchHistory.LJIIIIZZ() == i) {
                arrayList.add(searchHistory);
            }
            if (i == 0 && arrayList.size() == this.mHistoryShowingLimit) {
                break;
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final synchronized void LIZIZ(SearchHistory searchHistory) {
        if (searchHistory == null) {
            C1181120gjT.LJFF(TAG, "deleteSearchHistory history is null");
            return;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteSearchHistory: ");
        sb.append(searchHistory.LIZLLL());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(searchHistory.LJIIIIZZ());
        C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
        Lazy lazy = SearchWordTypeManager.LIZ;
        SearchWordTypeManager.LIZLLL(searchHistory.LIZLLL());
        LJIL(searchHistory);
        LJJ(searchHistory);
        LJJI();
        LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LIZLLL(String keyword) {
        C1181120gjT.LJFF("deleteSearchFrequentHistory", keyword);
        if (SearchFrequentHistoryHelper.LIZJ(keyword)) {
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            ((SearchLiveStatusApi) C1260110ims.LIZIZ.create(SearchLiveStatusApi.class)).deleteHistoryWord(keyword).continueWith((Continuation<String, TContinuationResult>) C896060Yyn.a, Task.UI_THREAD_EXECUTOR);
        } else if (keyword == null) {
            return;
        }
        String strLIZ = SearchFrequentHistoryHelper.LIZ();
        if (strLIZ != null) {
            Set<String> stringSet = SearchFrequentHistoryHelper.LIZIZ().getStringSet(strLIZ, new LinkedHashSet());
            if (stringSet.contains(keyword)) {
                stringSet.remove(keyword);
                SearchFrequentHistoryHelper.LIZIZ().storeStringSet(strLIZ, stringSet);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final synchronized void LJI(SearchHistory searchHistory) {
        if (PrivacySearchManager.LIZIZ()) {
            return;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordSearchHistory: ");
        sb.append(searchHistory.LIZLLL());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(searchHistory.LJIIIIZZ());
        C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
        LJIL(searchHistory);
        if (LJJ(searchHistory)) {
            this.currentUserLocalHistory.add(0, searchHistory);
            if (this.mMaxCacheNumber > 0) {
                while (this.currentUserLocalHistory.size() > this.mMaxCacheNumber) {
                    this.currentUserLocalHistory.remove(r1.size() - 1);
                }
            }
        }
        if (searchHistory.LJIIJ() == 0) {
            searchHistory.LJJ(System.currentTimeMillis());
        }
        LJIJJ(searchHistory);
        LJJI();
        LJIJI();
    }

    public void LJIJJ(SearchHistory searchHistory) {
        String curUserId;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordNormalSearchHisotroyIsChanged");
        sb.append(searchHistory.LIZLLL());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(searchHistory.LJIIIIZZ());
        C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
        if (searchHistory.LJIIJJI() == null || searchHistory.LJIIJJI().isEmpty()) {
            searchHistory.LJJI("not_center_history");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        IAccountUserService iAccountUserServiceUserService = this.accountService.userService();
        if (iAccountUserServiceUserService.isLogin()) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = UN_LOGIN_USER_ID;
        }
        sb2.append(curUserId);
        sb2.append(IS_NORMAL_SEARCH_HISTORY_WORD_CHANGED);
        C2201991Azy.LJ().LJIIJ(Boolean.TRUE, StringBuilderCache.release(sb2));
    }

    public final synchronized boolean LJJ(SearchHistory searchHistory) {
        if (searchHistory == null) {
            C1181120gjT.LJFF(TAG, "removeSpecificSearchHistoryFromCurrentUserList: history is null");
            return false;
        }
        Iterator<SearchHistory> it = this.currentUserLocalHistory.iterator();
        boolean z = true;
        while (it.hasNext()) {
            SearchHistory next = it.next();
            if (LJIJ(next, searchHistory)) {
                if (TextUtils.equals(searchHistory.LJII(), "hot_search_board")) {
                    z = false;
                } else {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeSpecificSearchHistoryFromCurrentUserList: ");
                    sb.append(next.LIZLLL());
                    sb.append("type:");
                    sb.append(next.LJIIIIZZ());
                    C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
                    it.remove();
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff A[PHI: r7
      0x00ff: PHI (r7v1 boolean) = (r7v0 boolean), (r7v3 boolean) binds: [B:90:0x00fb, B:22:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIJ(com.ss.android.ugc.aweme.discover.model.SearchHistory r8, com.ss.android.ugc.aweme.discover.model.SearchHistory r9) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager.LJIJ(com.ss.android.ugc.aweme.discover.model.SearchHistory, com.ss.android.ugc.aweme.discover.model.SearchHistory):boolean");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final synchronized void onAccountResult(int i, boolean z, int i2, User user) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountResult: type:");
        sb.append(i);
        C1181120gjT.LJFF(str, StringBuilderCache.release(sb));
        if (i != 2) {
            if (i == 1 || i == 3) {
                LJIJJLI();
                LJJI();
            }
        }
        this.allLocalHistory.clear();
        this.allLocalHistory = LJIILL();
        LJIIL();
    }
}
