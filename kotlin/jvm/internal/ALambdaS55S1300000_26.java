package kotlin.jvm.internal;

import X.AnonymousClass1136;
import X.C1189720gxL;
import X.C1189730gxM;
import X.C1208440hRX;
import X.C1209030hSU;
import X.C1209130hSe;
import X.C1225270hsg;
import X.C1690690tzM;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot.SearchAiCopilotStateProvider;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS55S1300000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S1300000_26 aLambdaS55S1300000_26, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = ((TextView) aLambdaS55S1300000_26.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (ThirdApkUtils.isAppInstall(context, "com.ss.android.yumme.video")) {
            Aweme aweme = (Aweme) aLambdaS55S1300000_26.l1;
            Context context2 = ((TextView) aLambdaS55S1300000_26.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1225270hsg.LIZIZ(context2, aweme, aLambdaS55S1300000_26.s0);
        } else {
            Context context3 = ((TextView) aLambdaS55S1300000_26.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Aweme aweme2 = (Aweme) aLambdaS55S1300000_26.l1;
            String str = aLambdaS55S1300000_26.s0;
            AnonymousClass1136.LIZIZ(str, aweme2, (User) aLambdaS55S1300000_26.l3, context3, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS55S1300000_26 aLambdaS55S1300000_26, Object obj) {
        C1209130hSe c1209130hSe;
        IUserDomainNativeStorage iUserDomainNativeStorage = (IUserDomainNativeStorage) ((SearchAiCopilotStateProvider) aLambdaS55S1300000_26.l3).LJIIIZ.getValue();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_ai_popup_");
        sb.append(aLambdaS55S1300000_26.s0);
        String strRelease = StringBuilderCache.release(sb);
        SearchAiCopilotStateProvider searchAiCopilotStateProvider = (SearchAiCopilotStateProvider) aLambdaS55S1300000_26.l3;
        C1208440hRX c1208440hRX = (C1208440hRX) aLambdaS55S1300000_26.l2;
        String str = null;
        if (c1208440hRX != null) {
            c1209130hSe = c1208440hRX.LIZLLL;
        } else {
            c1209130hSe = null;
        }
        iUserDomainNativeStorage.setUserDomainStorageItem(curUserId, strRelease, searchAiCopilotStateProvider.LJII(c1209130hSe, aLambdaS55S1300000_26.s0), null, null, null);
        Context context = ((SearchAiCopilotStateProvider) aLambdaS55S1300000_26.l3).LIZ;
        C1209030hSU c1209030hSU = (C1209030hSU) aLambdaS55S1300000_26.l1;
        if (c1209030hSU != null) {
            str = c1209030hSU.LIZJ;
        }
        if (context != null && str != null) {
            SmartRouter.buildRoute(context, str).open();
        }
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S1300000_26 aLambdaS55S1300000_26, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ((Function1) aLambdaS55S1300000_26.l3).invoke((C1189720gxL) aLambdaS55S1300000_26.l2);
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS55S1300000_26.l1;
        String str = aLambdaS55S1300000_26.s0;
        if (str == null) {
            str = "//search";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, str);
        smartRouteBuildRoute.withParam("enter_from", ((C1189720gxL) aLambdaS55S1300000_26.l2).LIZ);
        String str2 = ((C1189720gxL) aLambdaS55S1300000_26.l2).LIZIZ;
        if (str2 != null) {
            smartRouteBuildRoute.withParam("spu_id", str2);
        }
        String str3 = ((C1189720gxL) aLambdaS55S1300000_26.l2).LIZJ;
        if (str3 != null) {
            smartRouteBuildRoute.withParam("group_id", str3);
        }
        String str4 = ((C1189720gxL) aLambdaS55S1300000_26.l2).LJI;
        if (str4 != null) {
            smartRouteBuildRoute.withParam("life_homepage_fresh_type", str4);
        }
        String str5 = ((C1189720gxL) aLambdaS55S1300000_26.l2).LJII;
        if (str5 != null) {
            smartRouteBuildRoute.withParam("sale_channel", str5);
        }
        if (!TextUtils.isEmpty(((C1189720gxL) aLambdaS55S1300000_26.l2).LJIIIIZZ)) {
            smartRouteBuildRoute.withParam("mob_params_extra", ((C1189720gxL) aLambdaS55S1300000_26.l2).LJIIIIZZ);
        }
        smartRouteBuildRoute.withParam("enter_from_second", ((C1189720gxL) aLambdaS55S1300000_26.l2).LIZLLL);
        smartRouteBuildRoute.withParam("search_style", "life_mall_search");
        smartRouteBuildRoute.withParam("video_ph_word", ((C1189720gxL) aLambdaS55S1300000_26.l2).LJFF);
        smartRouteBuildRoute.withParam("display_hint", ((C1189720gxL) aLambdaS55S1300000_26.l2).LJ);
        smartRouteBuildRoute.withParam("hide_scan_view", true);
        smartRouteBuildRoute.withParam("trending_words_from", "search_bar_outer");
        smartRouteBuildRoute.open();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS55S1300000_26 aLambdaS55S1300000_26, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ((Function1) aLambdaS55S1300000_26.l3).invoke((C1189730gxM) aLambdaS55S1300000_26.l2);
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS55S1300000_26.l1;
        String str = aLambdaS55S1300000_26.s0;
        if (str == null) {
            str = "//search";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, str);
        smartRouteBuildRoute.withParam("enter_from", ((C1189730gxM) aLambdaS55S1300000_26.l2).LIZ);
        String str2 = ((C1189730gxM) aLambdaS55S1300000_26.l2).LIZIZ;
        if (str2 != null) {
            smartRouteBuildRoute.withParam("spu_id", str2);
        }
        String str3 = ((C1189730gxM) aLambdaS55S1300000_26.l2).LIZJ;
        if (str3 != null) {
            smartRouteBuildRoute.withParam("group_id", str3);
        }
        String str4 = ((C1189730gxM) aLambdaS55S1300000_26.l2).LJI;
        if (str4 != null) {
            smartRouteBuildRoute.withParam("life_homepage_fresh_type", str4);
        }
        String str5 = ((C1189730gxM) aLambdaS55S1300000_26.l2).LJII;
        if (str5 != null) {
            smartRouteBuildRoute.withParam("sale_channel", str5);
        }
        if (!TextUtils.isEmpty(((C1189730gxM) aLambdaS55S1300000_26.l2).LJIIIIZZ)) {
            smartRouteBuildRoute.withParam("mob_params_extra", ((C1189730gxM) aLambdaS55S1300000_26.l2).LJIIIIZZ);
        }
        smartRouteBuildRoute.withParam("enter_from_second", ((C1189730gxM) aLambdaS55S1300000_26.l2).LIZLLL);
        smartRouteBuildRoute.withParam("search_style", "life_mall_search");
        smartRouteBuildRoute.withParam("video_ph_word", ((C1189730gxM) aLambdaS55S1300000_26.l2).LJFF);
        smartRouteBuildRoute.withParam("display_hint", ((C1189730gxM) aLambdaS55S1300000_26.l2).LJ);
        smartRouteBuildRoute.withParam("hide_scan_view", true);
        smartRouteBuildRoute.withParam("trending_words_from", "search_bar_outer");
        smartRouteBuildRoute.open();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS55S1300000_26 aLambdaS55S1300000_26, Object obj) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Long lValueOf;
        int currentPosition;
        String string7;
        Serializable serializable;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((FragmentActivity) aLambdaS55S1300000_26.l1, "//search/visual");
        Bundle bundle = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle != null) {
            string = bundle.getString("group_id");
        } else {
            string = null;
        }
        smartRouteBuildRoute.withParam("group_id", string);
        Bundle bundle2 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle2 != null) {
            string2 = bundle2.getString("author_id");
        } else {
            string2 = null;
        }
        smartRouteBuildRoute.withParam("author_id", string2);
        Bundle bundle3 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle3 != null) {
            string3 = bundle3.getString("enter_from");
        } else {
            string3 = null;
        }
        smartRouteBuildRoute.withParam("enter_from", string3);
        Bundle bundle4 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle4 != null) {
            string4 = bundle4.getString("enter_from_second");
        } else {
            string4 = null;
        }
        smartRouteBuildRoute.withParam("enter_from_second", string4);
        Bundle bundle5 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle5 != null) {
            string5 = bundle5.getString("search_from");
        } else {
            string5 = null;
        }
        smartRouteBuildRoute.withParam("search_from", string5);
        Bundle bundle6 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle6 != null) {
            string6 = bundle6.getString("federation_info");
        } else {
            string6 = null;
        }
        smartRouteBuildRoute.withParam("federation_info", string6);
        Bundle bundle7 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle7 != null) {
            lValueOf = Long.valueOf(bundle7.getLong("click_search_at"));
        } else {
            lValueOf = null;
        }
        smartRouteBuildRoute.withParam("click_search_at", lValueOf);
        smartRouteBuildRoute.withParam("page_type", "result");
        smartRouteBuildRoute.withParam("show_bg", 1);
        smartRouteBuildRoute.withParam("show_selector", 1);
        smartRouteBuildRoute.withParam("support_publish", 0);
        smartRouteBuildRoute.withParam("scan_data", new ScanHistory("", 0L, aLambdaS55S1300000_26.s0, null, null));
        Integer num = (Integer) aLambdaS55S1300000_26.l3;
        if (num != null) {
            currentPosition = num.intValue();
        } else {
            currentPosition = (int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        }
        smartRouteBuildRoute.withParam("item_play_time", currentPosition);
        Bundle bundle8 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle8 != null) {
            string7 = bundle8.getString("entrance_tag_name");
        } else {
            string7 = null;
        }
        smartRouteBuildRoute.withParam("entrance_tag_name", string7);
        Bundle bundle9 = (Bundle) aLambdaS55S1300000_26.l2;
        if (bundle9 != null) {
            serializable = bundle9.getSerializable("tag_info");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof SearchVTagInfo)) {
            serializable = null;
        }
        smartRouteBuildRoute.withParam("search_vtag", serializable);
        smartRouteBuildRoute.open();
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS55S1300000_26(Function1 function1, Function1<? super C1189730gxM, Unit> function12, C1189730gxM c1189730gxM, FragmentActivity fragmentActivity, String str) {
        super(1);
        this.$t = str;
        this.l3 = function1;
        this.l2 = function12;
        this.l1 = c1189730gxM;
        this.s0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S1300000_26(TextView textView, Aweme aweme, String str, User user, int i) {
        super(1);
        this.$t = i;
        this.l2 = textView;
        this.l1 = aweme;
        this.s0 = str;
        this.l3 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S1300000_26(SearchAiCopilotStateProvider searchAiCopilotStateProvider, String str, C1208440hRX c1208440hRX, C1209030hSU c1209030hSU, int i) {
        super(1);
        this.$t = i;
        this.l3 = searchAiCopilotStateProvider;
        this.s0 = str;
        this.l2 = c1208440hRX;
        this.l1 = c1209030hSU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS55S1300000_26(Function1 function1, Function1<? super C1189720gxL, Unit> function12, C1189720gxL c1189720gxL, FragmentActivity fragmentActivity, String str) {
        super(1);
        this.$t = str;
        this.l3 = function1;
        this.l2 = function12;
        this.l1 = c1189720gxL;
        this.s0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S1300000_26(FragmentActivity fragmentActivity, Bundle bundle, String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l2 = bundle;
        this.s0 = str;
        this.l3 = num;
    }
}
