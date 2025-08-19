package com.ss.android.ugc.aweme.discover.model;

import O.O;
import X.C1181120gjT;
import X.C1894850zIe;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.discover.api.SearchHistoryApi;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryDTO;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryDeleteBody;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPO;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPushBody;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryResponse;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public abstract class AbsCrossDeviceSearchHistoryManager implements ICrossDeviceSearchHistoryManager, IAccountService.ILoginOrLogoutListener {
    public static final Companion Companion = new Companion();
    public final IAccountService accountService;
    public final List<String> blackList;
    public String currentUserId;
    public final Lazy kevaRepo$delegate;
    public final int maxUserNum;
    public List<SearchHistoryPO> memorySearchHistory;
    public final List<C1894850zIe> taskTokenSources;
    public final Lazy gson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(197));
    public final Lazy typeToken$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(198));

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LIZLLL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJII(String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJIIIIZZ() {
    }

    public abstract String LJIJJLI();

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    public List<String> LJIJ() {
        return this.blackList;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return LJIJJLI();
    }

    public final boolean LJJIFFI() {
        return !Intrinsics.areEqual(this.currentUserId, "FAKE_USER");
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ICrossDeviceSearchHistoryManager
    public final List<SearchHistoryPO> LJFF() {
        ArrayList arrayList = new ArrayList(this.memorySearchHistory);
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.currentUserId);
        sb.append(" getCrossDeviceSearchHistory: ");
        sb.append(arrayList);
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        return arrayList;
    }

    public final String LJIL() {
        IAccountUserService iAccountUserServiceUserService;
        IAccountService iAccountService = this.accountService;
        if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null && iAccountUserServiceUserService.isLogin()) {
            String curUserId = this.accountService.userService().getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        return "FAKE_USER";
    }

    public AbsCrossDeviceSearchHistoryManager() {
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            iAccountServiceLIZLLL.addLoginOrLogoutListener(this);
        } else {
            iAccountServiceLIZLLL = null;
        }
        this.accountService = iAccountServiceLIZLLL;
        this.currentUserId = "FAKE_USER";
        this.taskTokenSources = new ArrayList();
        this.maxUserNum = 10;
        this.kevaRepo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 112));
        this.memorySearchHistory = new ArrayList();
        LJJIII(LJIL());
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public synchronized void LJIIIZ() {
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.currentUserId);
        sb.append(" clearSearchHistory");
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        if (LJJIFFI()) {
            Iterator<T> it = this.memorySearchHistory.iterator();
            while (it.hasNext()) {
                ((SearchHistoryPO) it.next()).setDeleted(true);
            }
        } else {
            this.memorySearchHistory.clear();
        }
        LJJIIJZLJL(this.memorySearchHistory);
        LJIIL();
    }

    public final void LJIIL() {
        if (!LJJIFFI()) {
            return;
        }
        List<SearchHistoryPO> list = this.memorySearchHistory;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SearchHistoryPO) obj).isDeleted()) {
                arrayList.add(obj);
            }
        }
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.currentUserId);
        sb.append(" start clearCloudSearchHistory request");
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        SearchHistoryApi.LIZ.getClass();
        SearchHistoryApi searchHistoryApiLIZ = SearchHistoryApi.Companion.LIZ();
        SearchHistoryDeleteBody searchHistoryDeleteBody = new SearchHistoryDeleteBody();
        searchHistoryDeleteBody.setSearchHistoryScene(LiveAudienceAvatarConfig.DEFAULT);
        searchHistoryDeleteBody.setDeleteAll(true);
        LJJ(searchHistoryApiLIZ.deleteSearchHistory(searchHistoryDeleteBody), new ALambdaS499S0200000_26(this, (AbsCrossDeviceSearchHistoryManager) arrayList, (List<SearchHistoryPO>) 12), new ALambdaS910S0100000_26(this, 62));
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final synchronized List<SearchHistory> LIZJ() {
        ArrayList arrayList;
        List<SearchHistoryPO> list = this.memorySearchHistory;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((SearchHistoryPO) obj).isDeleted()) {
                arrayList2.add(obj);
            }
        }
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            SearchHistoryPO searchHistoryPO = (SearchHistoryPO) it.next();
            SearchHistory searchHistory = new SearchHistory();
            searchHistory.LJIJ(searchHistoryPO.getWord());
            searchHistory.LJIJJLI(searchHistoryPO.getType());
            searchHistory.LJJ(searchHistoryPO.getTimestamp());
            searchHistory.LJIILJJIL(searchHistoryPO.getDeepThink());
            arrayList.add(searchHistory);
        }
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.currentUserId);
        sb.append(" getSearchHistory: ");
        sb.append(arrayList2);
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ICrossDeviceSearchHistoryManager
    public final void LJIIJ() {
        ArrayList arrayList = new ArrayList();
        if (LJJIFFI()) {
            List<SearchHistoryPO> list = this.memorySearchHistory;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!((SearchHistoryPO) obj).isSyncSuccessful()) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(LJJIIJ((SearchHistoryPO) it.next(), false));
                }
                Task<SearchHistoryResponse> taskLJJII = LJJII(arrayList3);
                LJJ(taskLJJII, new ALambdaS249S0300000_26((List) arrayList2, (List<SearchHistoryPO>) this, (AbsCrossDeviceSearchHistoryManager) arrayList3, (List<SearchHistoryDTO>) 3), new ALambdaS910S0100000_26(this, 61));
                if (taskLJJII != null) {
                    arrayList.add(taskLJJII);
                }
            }
        }
        Task<SearchHistoryResponse> taskLJIILJJIL = LJIILJJIL();
        if (taskLJIILJJIL != null) {
            arrayList.add(taskLJIILJJIL);
        }
        Task.whenAll(arrayList).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager$onInitSearchMiddlePage$3
            @Override // bolts.Continuation
            public final Object then(Task task) {
                AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager = this.this$0;
                if (absCrossDeviceSearchHistoryManager.LJJIFFI()) {
                    String strLJIJJLI = absCrossDeviceSearchHistoryManager.LJIJJLI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(absCrossDeviceSearchHistoryManager.currentUserId);
                    sb.append(" start fetchCloudSearchHistory request");
                    C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
                    SearchHistoryApi.LIZ.getClass();
                    absCrossDeviceSearchHistoryManager.LJJ(SearchHistoryApi.Companion.LIZ().fetchSearchHistory(LiveAudienceAvatarConfig.DEFAULT), new ALambdaS910S0100000_26(absCrossDeviceSearchHistoryManager, 64), new ALambdaS910S0100000_26(absCrossDeviceSearchHistoryManager, 65));
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bolts.Task<com.ss.android.ugc.aweme.discover.model.history.SearchHistoryResponse> LJIILJJIL() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager.LJIILJJIL():bolts.Task");
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public List<SearchHistory> LJIIJJI(int i) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LJIJJ(List list) {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList(list));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        return listSynchronizedList;
    }

    public final void LJJIII(String str) {
        this.currentUserId = str;
        synchronized (this) {
            LJIIZILJ(str);
            this.memorySearchHistory = LJIJI(str);
        }
    }

    public static SearchHistoryPO LJIILIIL(SearchHistory searchHistory) {
        SearchHistoryPO searchHistoryPO = new SearchHistoryPO();
        searchHistoryPO.setWord(searchHistory.LIZLLL());
        searchHistoryPO.setType(searchHistory.LJII());
        searchHistoryPO.setTimestamp(searchHistory.LJIIJ());
        searchHistoryPO.setDeepThink(searchHistory.LIZ());
        return searchHistoryPO;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public synchronized void LIZIZ(SearchHistory searchHistory) {
        if (searchHistory != null) {
            String strLIZLLL = searchHistory.LIZLLL();
            if (strLIZLLL != null) {
                String strLJIJJLI = LJIJJLI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.currentUserId);
                sb.append(" deleteSearchHistory: ");
                sb.append(strLIZLLL);
                C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
                LJIILLIIL(Boolean.valueOf(searchHistory.LJIILIIL()), strLIZLLL);
                LJIILJJIL();
            }
        }
    }

    public final void LJIILL(List<SearchHistoryPO> list) {
        List<SearchHistoryPO> list2 = this.memorySearchHistory;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!list.contains(obj)) {
                arrayList.add(obj);
            }
        }
        List<SearchHistoryPO> listLJIJJ = LJIJJ(arrayList);
        this.memorySearchHistory = listLJIJJ;
        LJJIIJZLJL(listLJIJJ);
    }

    public final Task<SearchHistoryResponse> LJJII(List<SearchHistoryDTO> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.currentUserId);
        sb.append(" start pushSearchHistory request: ");
        sb.append(list);
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        SearchHistoryApi.LIZ.getClass();
        SearchHistoryApi searchHistoryApiLIZ = SearchHistoryApi.Companion.LIZ();
        SearchHistoryPushBody searchHistoryPushBody = new SearchHistoryPushBody();
        searchHistoryPushBody.setWords(list);
        searchHistoryPushBody.setSearchHistoryScene(LiveAudienceAvatarConfig.DEFAULT);
        return searchHistoryApiLIZ.pushSearchHistory(searchHistoryPushBody);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public synchronized void LJI(SearchHistory searchHistory) {
        if (PrivacySearchManager.LIZIZ()) {
            return;
        }
        List<String> listLJIJ = LJIJ();
        if (listLJIJ != null && listLJIJ.contains(searchHistory.LJII())) {
            return;
        }
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.currentUserId);
        sb.append(" recordSearchHistory: ");
        sb.append(searchHistory.LIZLLL());
        sb.append(',');
        sb.append(searchHistory.LJIIIIZZ());
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        SearchHistoryPO searchHistoryPOLJIILIIL = LJIILIIL(searchHistory);
        LJJI(searchHistoryPOLJIILIIL);
        if (LJJIFFI()) {
            SearchHistoryDTO searchHistoryDTOLJJIIJ = LJJIIJ(searchHistoryPOLJIILIIL, true);
            LJJ(LJJII(CollectionsKt__CollectionsJVMKt.listOf(searchHistoryDTOLJJIIJ)), new ALambdaS249S0300000_26(searchHistoryPOLJIILIIL, this, searchHistoryDTOLJJIIJ, 4), new ALambdaS499S0200000_26(this, searchHistoryDTOLJJIIJ, 14));
        }
    }

    public final void LJJI(SearchHistoryPO searchHistoryPO) {
        if (searchHistoryPO.getTimestamp() == 0) {
            searchHistoryPO.setTimestamp(System.currentTimeMillis());
        }
        List<SearchHistoryPO> list = this.memorySearchHistory;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!searchHistoryPO.storeEquals((SearchHistoryPO) obj)) {
                arrayList.add(obj);
            }
        }
        List<SearchHistoryPO> listLJIJJ = LJIJJ(arrayList);
        listLJIJJ.add(0, searchHistoryPO);
        this.memorySearchHistory = listLJIJJ;
        LJJIIJZLJL(listLJIJJ);
    }

    public final void LJJIIJZLJL(List<SearchHistoryPO> list) {
        try {
            String json = ((Gson) this.gson$delegate.getValue()).toJson(list, (Type) this.typeToken$delegate.getValue());
            ((Keva) this.kevaRepo$delegate.getValue()).storeString(this.currentUserId, json);
            String strLJIJJLI = LJIJJLI();
            new StringBuilder();
            C1181120gjT.LIZLLL(strLJIJJLI, O.C(this.currentUserId, " cacheToDisk ", json));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.abs41", "udis3ca", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void LJIIZILJ(String userId) {
        SearchHistoryHelper.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(SearchHistoryHelper.LIZIZ(), 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userId);
        sb.append("_upgrade");
        if (!kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(StringBuilderCache.release(sb), false)) {
            List<SearchHistory> listLIZJ = NormalSearchHistoryManager.LJIIZILJ().LIZJ();
            Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZJ).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                SearchHistory searchHistory = (SearchHistory) next;
                List<String> listLJIJ = LJIJ();
                if (listLJIJ == null || !listLJIJ.contains(searchHistory.LJII())) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(LJIILIIL((SearchHistory) it2.next()));
            }
            LJJIIJZLJL(LJIJJ(arrayList2));
            SearchHistoryHelper.INSTANCE.getClass();
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(SearchHistoryHelper.LIZIZ(), 1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(userId);
            sb2.append("_upgrade");
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeBoolean(StringBuilderCache.release(sb2), true);
        }
    }

    public final List<SearchHistoryPO> LJIJI(String str) {
        boolean z;
        try {
            String string = ((Keva) this.kevaRepo$delegate.getValue()).getString(str, "");
            C1181120gjT.LIZLLL(LJIJJLI(), str + " getDiskCacheString " + string);
            if (string != null && !StringsKt__StringsKt.isBlank(string)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Object objFromJson = ((Gson) this.gson$delegate.getValue()).fromJson(string, (Type) this.typeToken$delegate.getValue());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                List<SearchHistoryPO> listLJIJJ = LJIJJ((List) objFromJson);
                C1181120gjT.LIZLLL(LJIJJLI(), str + " getDiskCacheList " + listLJIJJ);
                return listLJIJJ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.abs41", "gdis3cabus", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        return new ArrayList();
    }

    public static SearchHistoryDTO LJJIIJ(SearchHistoryPO searchHistoryPO, boolean z) {
        String str;
        SearchHistoryDTO searchHistoryDTO = new SearchHistoryDTO();
        searchHistoryDTO.setWord(searchHistoryPO.getWord());
        searchHistoryDTO.setType(searchHistoryPO.getType());
        searchHistoryDTO.setTimestamp(searchHistoryPO.getTimestamp());
        searchHistoryDTO.setDeepThink(searchHistoryPO.getDeepThink());
        searchHistoryDTO.setFrequentHist(searchHistoryPO.isFrequentHist());
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        searchHistoryDTO.setTimeCheck(str);
        return searchHistoryDTO;
    }

    public final void LJIILLIIL(Boolean bool, String str) {
        boolean zBooleanValue;
        List<SearchHistoryPO> list = this.memorySearchHistory;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((SearchHistoryPO) obj).getWord(), str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SearchHistoryPO searchHistoryPO = (SearchHistoryPO) it.next();
            searchHistoryPO.setDeleted(true);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            searchHistoryPO.setFrequentHist(zBooleanValue);
        }
        LJJIIJZLJL(this.memorySearchHistory);
        if (!LJJIFFI()) {
            LJIILL(arrayList);
        }
    }

    public final void LJJ(Task<SearchHistoryResponse> task, final Function1<? super List<SearchHistoryDTO>, Unit> function1, final Function1<? super String, Unit> function12) {
        C1894850zIe c1894850zIe = new C1894850zIe();
        this.taskTokenSources.add(c1894850zIe);
        task.continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager$handleCloudTask$1
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                String msg;
                if (task2.isFaulted()) {
                    function12.invoke(task2.getError().getMessage());
                } else if (task2.isCancelled()) {
                    function12.invoke("isCancelled");
                } else if (task2.isCompleted()) {
                    SearchHistoryResponse searchHistoryResponse = (SearchHistoryResponse) task2.getResult();
                    if (searchHistoryResponse != null && searchHistoryResponse.success()) {
                        function1.invoke(((SearchHistoryResponse) task2.getResult()).getData());
                    } else {
                        Function1<String, Unit> function13 = function12;
                        SearchHistoryResponse searchHistoryResponse2 = (SearchHistoryResponse) task2.getResult();
                        if (searchHistoryResponse2 == null || (msg = searchHistoryResponse2.getMsg()) == null) {
                            msg = "unknown";
                        }
                        function13.invoke(msg);
                    }
                }
                return Unit.INSTANCE;
            }
        }, c1894850zIe.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x0028, B:13:0x0033, B:15:0x0039, B:18:0x0043, B:20:0x004b, B:17:0x003f, B:21:0x0079), top: B:25:0x0001 }] */
    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void onAccountResult(int r5, boolean r6, int r7, com.ss.android.ugc.aweme.profile.model.User r8) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r2 = r4.LJIJJLI()     // Catch: java.lang.Throwable -> L90
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = r4.currentUserId     // Catch: java.lang.Throwable -> L90
            r1.append(r0)     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = " onAccountResult: type:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L90
            r1.append(r5)     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L90
            X.C1181120gjT.LIZLLL(r2, r0)     // Catch: java.lang.Throwable -> L90
            r0 = 1
            if (r5 == r0) goto L79
            r0 = 2
            if (r5 == r0) goto L28
            r0 = 3
            if (r5 == r0) goto L79
        L26:
            monitor-exit(r4)
            return
        L28:
            java.lang.String r0 = r4.LJIL()     // Catch: java.lang.Throwable -> L90
            r4.LJJIII(r0)     // Catch: java.lang.Throwable -> L90
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = r4.accountService     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L3f
            java.util.List r2 = r0.allUidList()     // Catch: java.lang.Throwable -> L90
            if (r2 != 0) goto L43
        L3f:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L90
        L43:
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L90
            int r0 = r4.maxUserNum     // Catch: java.lang.Throwable -> L90
            if (r1 <= r0) goto L26
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r2, r0)     // Catch: java.lang.Throwable -> L90
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L90
            kotlin.Lazy r0 = r4.kevaRepo$delegate     // Catch: java.lang.Throwable -> L90
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L90
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0     // Catch: java.lang.Throwable -> L90
            r0.erase(r3)     // Catch: java.lang.Throwable -> L90
            java.lang.String r2 = r4.LJIJJLI()     // Catch: java.lang.Throwable -> L90
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = r4.currentUserId     // Catch: java.lang.Throwable -> L90
            r1.append(r0)     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = " erase user: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L90
            r1.append(r3)     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L90
            X.C1181120gjT.LIZLLL(r2, r0)     // Catch: java.lang.Throwable -> L90
            goto L26
        L79:
            kotlin.Lazy r0 = r4.kevaRepo$delegate     // Catch: java.lang.Throwable -> L90
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> L90
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2     // Catch: java.lang.Throwable -> L90
            java.lang.String r1 = "FAKE_USER"
            java.lang.String r0 = ""
            r2.storeString(r1, r0)     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = r4.LJIL()     // Catch: java.lang.Throwable -> L90
            r4.LJJIII(r0)     // Catch: java.lang.Throwable -> L90
            goto L26
        L90:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager.onAccountResult(int, boolean, int, com.ss.android.ugc.aweme.profile.model.User):void");
    }
}
