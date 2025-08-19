package com.ss.android.ugc.aweme.discover.ui;

import X.C1181120gjT;
import X.C883510YeY;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MultiColumnViewModel extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy<Keva> f9482m = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(460));
    public static final Lazy<Integer> n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(286));
    public NextLiveData<C883510YeY> a;
    public final NextLiveData<Integer> b = new NextLiveData<>();
    public final NextLiveData<Integer> c;
    public final HashSet<String> d;
    public final HashMap<String, Integer> e;
    public final String f;
    public final Lazy g;
    public final AtomicBoolean h;
    public String i;
    public String j;
    public final Set<String> k;
    public final Lazy l;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    public static void cl1() {
        C1181120gjT.LIZ("MultiColumnViewModel", "[getDoubleColumnModeScene] return empty");
    }

    public final NextLiveData<C883510YeY> fl1() {
        NextLiveData<C883510YeY> nextLiveData = this.a;
        if (nextLiveData != null) {
            return nextLiveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("value");
        return null;
    }

    public final boolean gl1() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final int al1() {
        C883510YeY value = fl1().getValue();
        if (value != null) {
            return value.LIZ;
        }
        return 1;
    }

    public final boolean dl1() {
        Integer value;
        Integer value2 = this.b.getValue();
        if ((value2 != null && value2.intValue() == 1) || ((value = this.b.getValue()) != null && value.intValue() == 2)) {
            return true;
        }
        return false;
    }

    public final int el1() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (!iAccountUserServiceUserService.isLogin()) {
            return 0;
        }
        Keva keva = (Keva) this.g.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(iAccountUserServiceUserService.getCurUserId());
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final void il1() {
        hl1();
        fl1().setValue(new C883510YeY("userChange", 1, true, true, 4));
        this.b.setValue(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[switch] storeInt number:");
        sb.append(1);
        C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb));
        f9482m.getValue().storeInt("last_switch_column", 1);
    }

    public final int bl1() {
        String str;
        String strRelease;
        int iAl1;
        boolean z = MixMultiColumnExperiment.LIZIZ;
        C883510YeY value = fl1().getValue();
        Integer numValueOf = null;
        if (value != null) {
            str = value.LIZJ;
        } else {
            str = null;
        }
        C883510YeY value2 = fl1().getValue();
        if (value2 != null) {
            numValueOf = Integer.valueOf(value2.LIZ);
        }
        if (gl1() && SearchAutoMultiColumnExperiment.LIZ()) {
            iAl1 = al1();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("columnNumber:");
            sb.append(iAl1);
            strRelease = StringBuilderCache.release(sb);
        } else if (z && !Intrinsics.areEqual(str, "multiColumnExperiment")) {
            iAl1 = al1();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("columnNumber:");
            sb2.append(iAl1);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "fallbackTo0";
            iAl1 = 0;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[getDoubleColumnMode] expOpen:");
        sb3.append(z);
        sb3.append(" changeScene:");
        sb3.append(str);
        sb3.append(" valueNumber:");
        sb3.append(numValueOf);
        sb3.append(" result:");
        sb3.append(iAl1);
        sb3.append(' ');
        sb3.append(strRelease);
        C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb3));
        return iAl1;
    }

    public final void hl1() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        int i = 0;
        if (iAccountUserServiceUserService.isLogin()) {
            Keva keva = (Keva) this.g.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.f);
            sb.append(iAccountUserServiceUserService.getCurUserId());
            String strRelease = StringBuilderCache.release(sb);
            Keva keva2 = (Keva) this.g.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.f);
            sb2.append(iAccountUserServiceUserService.getCurUserId());
            keva.storeInt(strRelease, keva2.getInt(StringBuilderCache.release(sb2), 0) + 1);
            Keva keva3 = (Keva) this.g.getValue();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.f);
            sb3.append(iAccountUserServiceUserService.getCurUserId());
            i = keva3.getInt(StringBuilderCache.release(sb3), 0);
        }
        ll1(true);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[recordSwitchToSingle] recordSwitchToSingle times is: ");
        sb4.append(i);
        C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2 A[PHI: r5
      0x00a2: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String), (r5v5 java.lang.String) binds: [B:27:0x0113, B:20:0x00f6, B:11:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiColumnViewModel() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel.<init>():void");
    }

    public final boolean Yk1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[checkIsReSearch] query: ");
        sb.append(str);
        sb.append(" last query:");
        sb.append(this.j);
        sb.append(" hashCode:");
        sb.append(hashCode());
        C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb));
        if (str == null || str.length() == 0) {
            return false;
        }
        return TextUtils.equals(this.j, str);
    }

    public final void jl1(String keyWord) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateClickedQuery] ");
        sb.append(hashCode());
        sb.append(" updateClickedQuery ");
        sb.append(keyWord);
        C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb));
        this.j = keyWord;
    }

    public final void kl1(SearchResultParam searchResultParam) {
        if (searchResultParam == null) {
            return;
        }
        String keyword = searchResultParam.getKeyword();
        String searchSource = searchResultParam.getSearchSource();
        String doubleColumnModeScene = searchResultParam.getDoubleColumnModeScene();
        if (CollectionsKt___CollectionsKt.contains(this.k, searchSource) && StringExtKt.isNotNullOrEmpty(doubleColumnModeScene)) {
            if (keyword == null) {
                keyword = "";
            }
            jl1(keyword);
            C1181120gjT.LIZ("MultiColumnViewModel", "[updateClickedQueryAfterRequest() gs 或rs场景");
            return;
        }
        if (Zk1(searchResultParam)) {
            return;
        }
        jl1("");
    }

    public final void ll1(boolean z) {
        if (this.h.get() != z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updateSwitchToSingleClicked] updateSwitchToSingleClicked from: ");
            sb.append(!z);
            sb.append(" to: ");
            sb.append(z);
            C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb));
            this.h.set(z);
        }
    }

    public final boolean Zk1(SearchResultParam searchResultParam) {
        String keyword;
        String keyword2;
        String keyword3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[checkIsSearch] query: ");
        String guideSearchBaseWord = null;
        if (searchResultParam != null) {
            keyword = searchResultParam.getKeyword();
        } else {
            keyword = null;
        }
        sb.append(keyword);
        sb.append(" last query:");
        sb.append(this.j);
        sb.append(" hashCode:");
        sb.append(hashCode());
        C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb));
        if (searchResultParam != null) {
            keyword2 = searchResultParam.getKeyword();
        } else {
            keyword2 = null;
        }
        if (keyword2 == null || keyword2.length() == 0) {
            return false;
        }
        String str = this.j;
        if (searchResultParam != null) {
            keyword3 = searchResultParam.getKeyword();
        } else {
            keyword3 = null;
        }
        if (TextUtils.equals(str, keyword3)) {
            return true;
        }
        String str2 = this.j;
        if (searchResultParam != null) {
            guideSearchBaseWord = searchResultParam.getGuideSearchBaseWord();
        }
        if (TextUtils.equals(str2, guideSearchBaseWord)) {
            return true;
        }
        return false;
    }
}
