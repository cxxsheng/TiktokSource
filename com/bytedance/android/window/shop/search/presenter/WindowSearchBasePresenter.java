package com.bytedance.android.window.shop.search.presenter;

import X.C612420NtN;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.window.shop.search.activity.WindowSearchResultActivity;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import com.bytedance.android.window.shop.search.viewmodel.WindowSearchViewModel;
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
public abstract class WindowSearchBasePresenter extends QPresenter implements ByteXGenericLifecycleObserver {
    public WindowSearchViewModel a;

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
        this.a = (WindowSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), WindowSearchViewModel.class);
    }

    public final void T(SearchMode searchMode) {
        String string;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(searchMode, "searchMode");
        WindowSearchViewModel windowSearchViewModel = this.a;
        WindowSearchViewModel windowSearchViewModel2 = null;
        if (windowSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel = null;
        }
        String value = windowSearchViewModel.e.getValue();
        if (value != null) {
            string = StringsKt__StringsKt.trim((CharSequence) value).toString();
        } else {
            string = null;
        }
        if (C612420NtN.LIZ[searchMode.ordinal()] == 1) {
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
            WindowSearchViewModel windowSearchViewModel3 = this.a;
            if (windowSearchViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                windowSearchViewModel3 = null;
            }
            String strValueOf = String.valueOf(windowSearchViewModel3.d.getValue());
            if (!TextUtils.isEmpty(strValueOf) && !Intrinsics.areEqual(ResourceHelper.Companion.getString(getQContext().context(), R.string.__res_0x7f1118fe, new Object[0]), strValueOf)) {
                string = strValueOf;
            }
        }
        if (!TextUtils.isEmpty(string)) {
            WindowSearchViewModel windowSearchViewModel4 = this.a;
            if (windowSearchViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                windowSearchViewModel4 = null;
            }
            windowSearchViewModel4.e.setValue(string);
            WindowSearchViewModel windowSearchViewModel5 = this.a;
            if (windowSearchViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                windowSearchViewModel5 = null;
            }
            ECWindowSearchParam eCWindowSearchParam = windowSearchViewModel5.c;
            if (string == null) {
                str2 = "";
            } else {
                str2 = string;
            }
            eCWindowSearchParam.setSearchKeyword(str2);
            WindowSearchViewModel windowSearchViewModel6 = this.a;
            if (windowSearchViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                windowSearchViewModel6 = null;
            }
            windowSearchViewModel6.c.setSearchSource(str);
            WindowSearchViewModel windowSearchViewModel7 = this.a;
            if (windowSearchViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                windowSearchViewModel7 = null;
            }
            windowSearchViewModel7.c.setFromSug(false);
            QContext qContext = getQContext();
            FragmentActivity activity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(activity instanceof FragmentActivity) || activity == null) {
                activity = qContext.activity();
            }
            WindowSearchViewModel windowSearchViewModel8 = this.a;
            if (windowSearchViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                windowSearchViewModel8 = null;
            }
            ECWindowSearchParam searchParam = windowSearchViewModel8.c;
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1.b8121.c478706.d826529", pageFinderVia, null);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(searchParam, "searchParam");
            Intent intent = new Intent(activity, (Class<?>) WindowSearchResultActivity.class);
            intent.putExtra("search_param", searchParam);
            intent.putExtra("source_btm_token", strCreateJumpSourceBtmToken);
            intent.putExtra("is_from_search_activity", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 1);
            activity.overridePendingTransition(0, 0);
            WindowSearchViewModel windowSearchViewModel9 = this.a;
            if (windowSearchViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                windowSearchViewModel2 = windowSearchViewModel9;
            }
            windowSearchViewModel2.f.setValue(string);
        }
    }
}
