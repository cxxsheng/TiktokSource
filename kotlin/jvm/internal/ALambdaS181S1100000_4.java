package kotlin.jvm.internal;

import X.C0XAX;
import X.C2340401Gcd;
import X.C2340411Gce;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.livesdk.interactivity.service.textrender.utils.UserDslBadgeUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper$sendEvent$1$1;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper$sendEvent$2$1;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.EntStyle;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXPrivilegePresenterNew;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXVerticalViewPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.uimodule.JXDanVerticalEntraceModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.teen.profile.author.view.TeenProfileAuthorHeadView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class ALambdaS181S1100000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(View view, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveLocalLifeTopBarFunctionView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveLocalLifeTopBarFunctionView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(TeenProfileAuthorHeadView teenProfileAuthorHeadView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenProfileAuthorHeadView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS181S1100000_4(Function1 function1, Function1<? super String, Unit> function12, String str) {
        super(0);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        Function1 function1 = (Function1) aLambdaS181S1100000_4.l1;
        if (function1 != null) {
            function1.invoke(aLambdaS181S1100000_4.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        Function1 function1 = (Function1) aLambdaS181S1100000_4.l1;
        if (function1 != null) {
            function1.invoke(aLambdaS181S1100000_4.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putFeature: ");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append('=');
        sb.append(aLambdaS181S1100000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putFeature: ");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", type=");
        sb.append((FeatureType) aLambdaS181S1100000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new KMPLiveTabMobHelper$sendEvent$1$1(aLambdaS181S1100000_4.s0, (Map) aLambdaS181S1100000_4.l1, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new KMPLiveTabMobHelper$sendEvent$2$1(aLambdaS181S1100000_4.s0, (Map) aLambdaS181S1100000_4.l1, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        SmartRouter.buildRoute(((View) aLambdaS181S1100000_4.l1).getContext(), aLambdaS181S1100000_4.s0).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putFeature: ");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", type=");
        sb.append((FeatureType) aLambdaS181S1100000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDictFeature: name=");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", value=");
        sb.append((JSONObject) aLambdaS181S1100000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNumberFeature: name=");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", value=");
        sb.append((Number) aLambdaS181S1100000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFeature: name=");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", value=");
        sb.append(aLambdaS181S1100000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(" rule not match due to app id -> appIdRule: ");
        sb.append(UserDslBadgeUtils.LJII((List) aLambdaS181S1100000_4.l1));
        sb.append(", appId: ");
        sb.append(UserDslBadgeUtils.LIZIZ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(" rule not match due to version -> versionRule: ");
        sb.append(UserDslBadgeUtils.LJII((List) aLambdaS181S1100000_4.l1));
        sb.append(", version: ");
        sb.append(UserDslBadgeUtils.LIZJ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView = (LiveLocalLifeTopBarFunctionView) aLambdaS181S1100000_4.l1;
        String str = aLambdaS181S1100000_4.s0;
        liveLocalLifeTopBarFunctionView.getClass();
        if (str == null || str.length() == 0) {
            str = "sslocal://webview?url=https://ffh.jinritemai.com/falcon/e_commerce/rn/order_collector_new/&hide_nav_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff";
        }
        HostServiceUtilsKt.LJJJJI().openSchema(liveLocalLifeTopBarFunctionView.getContext(), str);
        C2340411Gce.LIZ("live_life_order_entrance_click", null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        EntStyle entStyle = (EntStyle) aLambdaS181S1100000_4.l1;
        String str = aLambdaS181S1100000_4.s0;
        qGroupPresenter.add(new DanJXVerticalViewPresenter(entStyle));
        qGroupPresenter.add(new DanJXPrivilegePresenterNew());
        qGroupPresenter.add(new C0XAX(str));
        return CollectionsKt__CollectionsJVMKt.listOf(new JXDanVerticalEntraceModule(qGroupPresenter));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView = (com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView) aLambdaS181S1100000_4.l1;
        String str = aLambdaS181S1100000_4.s0;
        liveLocalLifeTopBarFunctionView.getClass();
        if (str == null || str.length() == 0) {
            str = "sslocal://webview?url=https://ffh.jinritemai.com/falcon/e_commerce/rn/order_collector_new/&hide_nav_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff";
        }
        SmartRouter.buildRoute(liveLocalLifeTopBarFunctionView.getContext(), str).open();
        C2340401Gcd.LIZ("live_life_order_entrance_click", null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        String string;
        Context context = ((TeenProfileAuthorHeadView) aLambdaS181S1100000_4.l1).getContext();
        Context context2 = ((TeenProfileAuthorHeadView) aLambdaS181S1100000_4.l1).getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f118971, aLambdaS181S1100000_4.s0);
        } else {
            string = null;
        }
        DmtToast.makeNeutralToast(context, string).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDictFeature: name=");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", error is ");
        sb.append(((Exception) aLambdaS181S1100000_4.l1).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNumberFeature: name=");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", error is ");
        sb.append(((Exception) aLambdaS181S1100000_4.l1).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStringFeature: name=");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", error is ");
        sb.append(((Exception) aLambdaS181S1100000_4.l1).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFeature: name=");
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(", error is ");
        sb.append(((Exception) aLambdaS181S1100000_4.l1).getMessage());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS181S1100000_4 aLambdaS181S1100000_4) {
        ?? EmptyList;
        StringBuilder sb = new StringBuilder();
        sb.append(aLambdaS181S1100000_4.s0);
        sb.append(" rule not match due to ab -> abParams: [");
        Map map = (Map) aLambdaS181S1100000_4.l1;
        if (map != null) {
            EmptyList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) entry.getKey());
                sb2.append(": (need: ");
                sb2.append((String) entry.getValue());
                sb2.append(", local: ");
                sb2.append(UserDslBadgeUtils.LJFF((String) entry.getKey()));
                sb2.append(')');
                EmptyList.add(StringBuilderCache.release(sb2));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        sb.append(TextUtils.join("\n", (Iterable) EmptyList));
        sb.append(']');
        return sb.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS181S1100000_4(String str, String str2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS181S1100000_4(String str, String str2, List<Long> list) {
        super(0);
        this.$t = list;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(String str, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(String str, Number number, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = number;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(String str, FeatureType featureType, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = featureType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(String str, Object obj, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1100000_4(EntStyle entStyle, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = entStyle;
        this.s0 = str;
    }
}
