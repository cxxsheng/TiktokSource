package com.ss.android.ugc.aweme.service.lite;

import X.C1166630gM6;
import X.InterfaceC1166690gMC;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public interface ISearchGoldService {
    public static final Companion Companion = Companion.LIZ;

    String getGoldTaskTypeParam();

    String getGoldTypeMobParam(String str);

    C1166630gM6 getSearchTaskModel();

    boolean hasSearchCoinTask(SearchResultParam searchResultParam, String str, String str2);

    ISearchTaskTipsPopupWindow initButtonTipsPopupWindow(Activity activity);

    void initSearchGoldBusiness(LifecycleOwner lifecycleOwner);

    boolean isRepeatSearch(String str);

    boolean isShowCoinIcon(String str, Boolean bool, String str2, String str3);

    boolean isShowing(FragmentActivity fragmentActivity);

    void registerCoinTaskRequestCallback(Function1<? super JSONObject, Unit> function1, FragmentActivity fragmentActivity);

    boolean toolABShowEntrance();

    void waitSearchTaskModel(InterfaceC1166690gMC<C1166630gM6> interfaceC1166690gMC);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static Map<String, String> LIZIZ;

        @JvmStatic
        public final void onLitePopupShowEvent() {
            System.currentTimeMillis();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public static String LIZ() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "搜索得金币";
            }
            return (String) callScope.getCallResult().value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
        @JvmStatic
        public final int getGoldCoinIconId() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f085533);
            }
            return ((Number) callScope.getCallResult().value).intValue();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.service.lite.ISearchGoldService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static int getGoldCoinIconId() {
            return ISearchGoldService.Companion.getGoldCoinIconId();
        }

        @JvmStatic
        public static String getSearchGoldCoinStr() {
            ISearchGoldService.Companion.getClass();
            return Companion.LIZ();
        }

        @JvmStatic
        public static void onLitePopupShowEvent() {
            ISearchGoldService.Companion.onLitePopupShowEvent();
        }

        @JvmStatic
        public static void clearLitePopupShowInfo() {
            ISearchGoldService.Companion.getClass();
            Map<String, String> map = Companion.LIZIZ;
            if (map != null) {
                ((LinkedHashMap) map).clear();
            }
        }

        @JvmStatic
        public static Map<String, String> createLitePopupShowInfo() {
            ISearchGoldService.Companion.getClass();
            Map<String, String> map = Companion.LIZIZ;
            if (map == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Companion.LIZIZ = linkedHashMap;
                return linkedHashMap;
            }
            return map;
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ String getGoldTypeMobParam$default(ISearchGoldService iSearchGoldService, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "search";
                }
                return iSearchGoldService.getGoldTypeMobParam(str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGoldTypeMobParam");
        }
    }
}
