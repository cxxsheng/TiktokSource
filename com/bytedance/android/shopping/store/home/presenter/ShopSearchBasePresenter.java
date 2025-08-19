package com.bytedance.android.shopping.store.home.presenter;

import X.C610000NpT;
import X.C612430NtO;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public abstract class ShopSearchBasePresenter extends QPresenter implements ByteXGenericLifecycleObserver {
    public ShopSearchViewModel a;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SearchMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SearchMode[] $VALUES;
        public static final SearchMode BUTTON;
        public static final SearchMode HISTORY;
        public static final SearchMode KEYBOARD;
        public final int type;

        public static EnumEntries<SearchMode> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static SearchMode[] values() {
            return (SearchMode[]) $VALUES.clone();
        }

        static {
            SearchMode searchMode = new SearchMode("KEYBOARD", 0, 0);
            KEYBOARD = searchMode;
            SearchMode searchMode2 = new SearchMode("BUTTON", 1, 1);
            BUTTON = searchMode2;
            SearchMode searchMode3 = new SearchMode("HISTORY", 2, 2);
            HISTORY = searchMode3;
            SearchMode[] searchModeArr = {searchMode, searchMode2, searchMode3};
            $VALUES = searchModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(searchModeArr);
        }

        public static SearchMode valueOf(String str) {
            return (SearchMode) Enum.valueOf(SearchMode.class, str);
        }

        public SearchMode(String str, int i, int i2) {
            this.type = i2;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        this.a = (ShopSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ShopSearchViewModel.class);
    }

    public final void T(SearchMode searchMode) {
        String string;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(searchMode, "searchMode");
        ShopSearchViewModel shopSearchViewModel = this.a;
        ShopSearchViewModel shopSearchViewModel2 = null;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        String value = shopSearchViewModel.e.getValue();
        if (value != null) {
            string = StringsKt__StringsKt.trim((CharSequence) value).toString();
        } else {
            string = null;
        }
        if (C612430NtO.LIZ[searchMode.ordinal()] == 1) {
            str = "search_history";
        } else {
            str = "normal_search";
        }
        if (TextUtils.isEmpty(string)) {
            if (searchMode == SearchMode.BUTTON) {
                str = "search_button";
            } else if (searchMode == SearchMode.KEYBOARD) {
                str = "default_search_keyword";
            }
            ShopSearchViewModel shopSearchViewModel3 = this.a;
            if (shopSearchViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel3 = null;
            }
            String strValueOf = String.valueOf(shopSearchViewModel3.d.getValue());
            if (!TextUtils.isEmpty(strValueOf) && !Intrinsics.areEqual(ResourceHelper.Companion.getString(getQContext().context(), R.string.__res_0x7f111901, new Object[0]), strValueOf)) {
                string = strValueOf;
            }
        }
        if (!TextUtils.isEmpty(string)) {
            ShopSearchViewModel shopSearchViewModel4 = this.a;
            if (shopSearchViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel4 = null;
            }
            shopSearchViewModel4.e.setValue(string);
            ShopSearchViewModel shopSearchViewModel5 = this.a;
            if (shopSearchViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel5 = null;
            }
            ECShopSearchParam eCShopSearchParam = shopSearchViewModel5.c;
            if (string == null) {
                str2 = "";
            } else {
                str2 = string;
            }
            eCShopSearchParam.setSearchKeyword(str2);
            ShopSearchViewModel shopSearchViewModel6 = this.a;
            if (shopSearchViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel6 = null;
            }
            shopSearchViewModel6.c.setSearchSource(str);
            ShopSearchViewModel shopSearchViewModel7 = this.a;
            if (shopSearchViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel7 = null;
            }
            shopSearchViewModel7.c.setFromSug(false);
            QContext qContext = getQContext();
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = qContext.activity();
            }
            ShopSearchViewModel shopSearchViewModel8 = this.a;
            if (shopSearchViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel8 = null;
            }
            ECShopSearchParam eCShopSearchParam2 = shopSearchViewModel8.c;
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            C610000NpT.LIZ(fragmentActivityFindFragmentActivity, eCShopSearchParam2, btmSDK.createJumpSourceBtmToken("a1.b8121.c478706.d826529", pageFinderVia, null));
            ShopSearchViewModel shopSearchViewModel9 = this.a;
            if (shopSearchViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                shopSearchViewModel2 = shopSearchViewModel9;
            }
            shopSearchViewModel2.g.setValue(string);
        }
    }
}
