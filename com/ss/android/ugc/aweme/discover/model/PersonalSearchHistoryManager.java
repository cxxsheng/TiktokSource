package com.ss.android.ugc.aweme.discover.model;

import X.C1166820gMP;
import X.C2201991Azy;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.absettings.SearchUserIconV4;
import com.ss.android.ugc.aweme.experiment.ShowSearchIconIInProfilePageV3;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PersonalSearchHistoryManager extends AbstractSearchHistoryManager {
    public static final PersonalSearchHistoryManager INSTANCE = new PersonalSearchHistoryManager();
    public static String KEY_RECENT_HISTORY_PERSONAL = "recent_history_others_homepage";
    public static String ROOT_KEY = "rook_key";
    public static final Lazy gson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(199));
    public static List<Pair<String, List<SearchHistory>>> searchHistoryLists;

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final String getKey() {
        return KEY_RECENT_HISTORY_PERSONAL;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final List<SearchHistory> LIZJ() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJ() {
        List<Pair<String, List<SearchHistory>>> list = searchHistoryLists;
        if (list != null) {
            INSTANCE.LJIJ(list);
        }
        searchHistoryLists = null;
    }

    public final List<Pair<String, List<SearchHistory>>> LJIILJJIL() {
        List<Pair<String, List<SearchHistory>>> list = searchHistoryLists;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            return list;
        }
        try {
            Type type = new TypeToken<List<Pair<? extends String, ? extends List<SearchHistory>>>>() { // from class: com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager$getRootList$type$1
            }.getType();
            List<Pair<String, List<SearchHistory>>> list2 = (List) ((Gson) gson$delegate.getValue()).fromJson(C2201991Azy.LJ().LIZJ(ROOT_KEY, "[]"), type);
            Intrinsics.checkNotNull(list2);
            return list2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.per59", "grooli", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new ArrayList();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final List<SearchHistory> LJIIJJI(int i) {
        return new ArrayList();
    }

    public final void LJIJ(List<Pair<String, List<SearchHistory>>> list) {
        C2201991Azy.LJ().LJIIIIZZ(ROOT_KEY, GsonProtectorUtils.toJson((Gson) gson$delegate.getValue(), list, new TypeToken<List<Pair<? extends String, ? extends List<SearchHistory>>>>() { // from class: com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager$setSearchHistoryList$type$1
        }.getType()));
    }

    public static void LJIIZILJ(boolean z) {
        if (!SearchUserIconV4.LIZ() || !z) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1178e3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            EventBusWrapper.post(new C1166820gMP(string));
        }
    }

    public final void LJIILIIL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<Pair<String, List<SearchHistory>>> listLJIILJJIL = LJIILJJIL();
        if (!TextUtils.isEmpty(uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append(':');
            sb.append(uid);
            Pair pairLJIILLIIL = LJIILLIIL(StringBuilderCache.release(sb), listLJIILJJIL);
            if (pairLJIILLIIL != null) {
                ((List) pairLJIILLIIL.getSecond()).clear();
            }
            LJIJ(listLJIILJJIL);
        }
    }

    public final List<SearchHistory> LJIILL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<Pair<String, List<SearchHistory>>> listLJIILJJIL = LJIILJJIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(':');
        sb.append(uid);
        Pair pairLJIILLIIL = LJIILLIIL(StringBuilderCache.release(sb), listLJIILJJIL);
        if (pairLJIILLIIL != null) {
            return (List) pairLJIILLIIL.getSecond();
        }
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZIZ(SearchHistory history) {
        Intrinsics.checkNotNullParameter(history, "history");
        List<Pair<String, List<SearchHistory>>> listLJIILJJIL = LJIILJJIL();
        if (!TextUtils.isEmpty(history.LJIIIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append(':');
            sb.append(history.LJIIIZ());
            Pair pairLJIILLIIL = LJIILLIIL(StringBuilderCache.release(sb), listLJIILJJIL);
            if (pairLJIILLIIL != null) {
                Iterator it = ((List) pairLJIILLIIL.getSecond()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SearchHistory searchHistory = (SearchHistory) it.next();
                    if (searchHistory.LJIIIIZZ() == history.LJIIIIZZ() && TextUtils.equals(searchHistory.LIZLLL(), history.LIZLLL())) {
                        it.remove();
                        break;
                    }
                }
            }
            LJIJ(listLJIILJJIL);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJI(SearchHistory history) {
        Intrinsics.checkNotNullParameter(history, "history");
        if (PrivacySearchManager.LIZIZ()) {
            return;
        }
        List<Pair<String, List<SearchHistory>>> listLJIILJJIL = LJIILJJIL();
        if (!TextUtils.isEmpty(history.LJIIIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append(':');
            sb.append(history.LJIIIZ());
            String strRelease = StringBuilderCache.release(sb);
            Pair<String, List<SearchHistory>> pairLJIILLIIL = LJIILLIIL(strRelease, listLJIILJJIL);
            if (pairLJIILLIIL == null) {
                pairLJIILLIIL = new Pair<>(strRelease, new ArrayList());
                if (listLJIILJJIL.size() >= 20) {
                    listLJIILJJIL.remove(0);
                }
                listLJIILJJIL.add(pairLJIILLIIL);
            }
            List<SearchHistory> second = pairLJIILLIIL.getSecond();
            if (second.size() >= 10) {
                second.remove(second.size() - 1);
            }
            Iterator<SearchHistory> it = second.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().equals(history)) {
                    second.remove(history);
                    break;
                }
            }
            history.LJJ(System.currentTimeMillis());
            second.add(0, history);
            LJIJ(listLJIILJJIL);
        }
    }

    public static Pair LJIILLIIL(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (TextUtils.equals((CharSequence) pair.getFirst(), str)) {
                return pair;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJII(String uid, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (ShowSearchIconIInProfilePageV3.LIZIZ()) {
            return;
        }
        boolean zIsMe = AccountProxyService.get().userService().isMe(uid);
        if (z) {
            LJIIZILJ(zIsMe);
            return;
        }
        if (LJIILL(uid).isEmpty()) {
            LJIIZILJ(zIsMe);
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (zIsMe) {
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
                i = R.string.__res_0x7f1178e5;
            } else {
                i = R.string.__res_0x7f1178e4;
            }
        } else {
            i = R.string.__res_0x7f1178e7;
        }
        String string = applicationContext.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1166820gMP c1166820gMP = new C1166820gMP(string);
        if (SearchUserIconV4.LIZ()) {
            return;
        }
        EventBusWrapper.post(c1166820gMP);
    }
}
