package kotlin.jvm.internal;

import X.C03RD;
import X.C8150030f;
import X.C855560XaZ;
import X.C992003nX;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.EzSingletonManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanPrivilegePresenterNew;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalGuidePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalViewPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalVisiblePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.uimodule.DanVerticalStyle2;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserver;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ALambdaS178S1100000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(C992003nX c992003nX, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c992003nX;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(C855560XaZ c855560XaZ, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c855560XaZ;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(Fragment fragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(JsonObject jsonObject, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jsonObject;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(BatmanManagerDefaultImpl batmanManagerDefaultImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = batmanManagerDefaultImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(CoinPendantView coinPendantView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = coinPendantView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bundle;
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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        ((JsonObject) aLambdaS178S1100000_1.l1).addProperty("client_extra", aLambdaS178S1100000_1.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        C855560XaZ c855560XaZ = (C855560XaZ) aLambdaS178S1100000_1.l1;
        String str = aLambdaS178S1100000_1.s0;
        if (str == null) {
            str = c855560XaZ.LJ;
        }
        c855560XaZ.LIZ(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS178S1100000_1.s0);
        sb.append(", outState: ");
        sb.append((Bundle) aLambdaS178S1100000_1.l1);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$1(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Object liveSettingValue;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveSettingValue = liveService.getLiveSettingValue(aLambdaS178S1100000_1.s0, aLambdaS178S1100000_1.l1)) == null) {
            return aLambdaS178S1100000_1.l1;
        }
        return liveSettingValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveData  接收到数据  receivedYataSession=");
        sb.append(aLambdaS178S1100000_1.s0);
        sb.append("  receivedProtocolId=");
        sb.append((Long) aLambdaS178S1100000_1.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        CopyOnWriteArrayList<C03RD> copyOnWriteArrayList = AppLogEventObserver.LIZ;
        String str = aLambdaS178S1100000_1.s0;
        JSONObject jSONObject = (JSONObject) aLambdaS178S1100000_1.l1;
        Iterator<C03RD> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().onEventV3(str, jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (Context) aLambdaS178S1100000_1.l1, aLambdaS178S1100000_1.s0, null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Uri uri = Uri.parse(aLambdaS178S1100000_1.s0);
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS178S1100000_1.l1;
        String queryParameter = uri.getQueryParameter("share_id");
        T t2 = queryParameter;
        if (queryParameter == null) {
            t2 = "";
        }
        objectRef.element = t2;
        return Unit.INSTANCE;
    }

    public static final Object invoke$37(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        FragmentActivity fragmentActivityRequireActivity = ((Fragment) aLambdaS178S1100000_1.l1).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) fragmentActivityRequireActivity, aLambdaS178S1100000_1.s0, 36)).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        QLiveData<String> qLiveData;
        ShareFissionFeedVM shareFissionFeedVMLIZ = ((C992003nX) aLambdaS178S1100000_1.l1).LIZ();
        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.i) != null) {
            qLiveData.setValue(aLambdaS178S1100000_1.s0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (Context) aLambdaS178S1100000_1.l1, aLambdaS178S1100000_1.s0, null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$11(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$12(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$13(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$14(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$15(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$16(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$17(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$18(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$19(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch time management by schema: ");
        sb.append(aLambdaS178S1100000_1.s0);
        ALog.i("ManageTimeActivity", StringBuilderCache.release(sb));
        SmartRouter.buildRoute((Context) aLambdaS178S1100000_1.l1, aLambdaS178S1100000_1.s0).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch time management by schema: ");
        sb.append(aLambdaS178S1100000_1.s0);
        ALog.i("GuardianItemClick", StringBuilderCache.release(sb));
        SmartRouter.buildRoute((Context) aLambdaS178S1100000_1.l1, aLambdaS178S1100000_1.s0).open();
        return Unit.INSTANCE;
    }

    public static final Object invoke$22(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$23(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$24(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("303特征赋值, key = ");
        sb.append(aLambdaS178S1100000_1.s0);
        sb.append(", value = ");
        sb.append(((JSONObject) aLambdaS178S1100000_1.l1).opt(aLambdaS178S1100000_1.s0));
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$31(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$32(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$33(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        TextView textView = ((BatmanManagerDefaultImpl) aLambdaS178S1100000_1.l1).LJIJI;
        Intrinsics.checkNotNull(textView);
        StringBuilder sb = StringBuilderCache.get();
        TextView textView2 = ((BatmanManagerDefaultImpl) aLambdaS178S1100000_1.l1).LJIJI;
        Intrinsics.checkNotNull(textView2);
        sb.append((Object) textView2.getText());
        sb.append('\n');
        sb.append(aLambdaS178S1100000_1.s0);
        textView.setText(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object invoke$35(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$36(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        float f;
        TextView expandTimerTextView$coin_release = ((CoinPendantView) aLambdaS178S1100000_1.l1).getExpandTimerTextView$coin_release();
        if (expandTimerTextView$coin_release != null) {
            expandTimerTextView$coin_release.setText(aLambdaS178S1100000_1.s0);
        }
        TextView expandTimerTextView$coin_release2 = ((CoinPendantView) aLambdaS178S1100000_1.l1).getExpandTimerTextView$coin_release();
        if (expandTimerTextView$coin_release2 != null) {
            if (aLambdaS178S1100000_1.s0.length() >= 3) {
                f = 10.0f;
            } else {
                f = 12.0f;
            }
            expandTimerTextView$coin_release2.setTextSize(1, f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Receive One Message, url=");
        sb.append(aLambdaS178S1100000_1.s0);
        sb.append(", webview=");
        sb.append(((WebView) aLambdaS178S1100000_1.l1).getClass().getName());
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$5(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$6(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    public static final Object invoke$7(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS178S1100000_1.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS178S1100000_1.s0);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        String str = aLambdaS178S1100000_1.s0;
        View view = (View) aLambdaS178S1100000_1.l1;
        qGroupPresenter.add(new DanVerticalViewPresenter());
        qGroupPresenter.add(new DanPrivilegePresenterNew());
        DanVerticalGuidePresenter danVerticalGuidePresenter = new DanVerticalGuidePresenter();
        qGroupPresenter.add(new DanVerticalVisiblePresenter(str, danVerticalGuidePresenter, view));
        qGroupPresenter.add(danVerticalGuidePresenter);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = CollectionsKt__CollectionsKt.mutableListOf(new DanVerticalStyle2(qGroupPresenter));
        }
        return (List) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS178S1100000_1 aLambdaS178S1100000_1) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aLambdaS178S1100000_1.s0);
        eventMapBuilder.appendParam("sequence", CollectionsKt___CollectionsKt.joinToString$default(((C8150030f) aLambdaS178S1100000_1.l1).LIZIZ, null, null, null, 0, null, null, 63, null));
        eventMapBuilder.appendParam("pitaya_sequence", CollectionsKt___CollectionsKt.joinToString$default(((C8150030f) aLambdaS178S1100000_1.l1).LIZJ, null, null, null, 0, null, null, 63, null));
        eventMapBuilder.appendParam("pitaya_error_code", ((C8150030f) aLambdaS178S1100000_1.l1).LIZLLL);
        eventMapBuilder.appendParam("is_first", Boolean.valueOf(((C8150030f) aLambdaS178S1100000_1.l1).LJ));
        eventMapBuilder.appendParam("filter_sequence", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((C8150030f) aLambdaS178S1100000_1.l1).LJFF));
        eventMapBuilder.appendParam("sequence_length", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((C8150030f) aLambdaS178S1100000_1.l1).LJI));
        eventMapBuilder.appendParam("sequence_type", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((C8150030f) aLambdaS178S1100000_1.l1).LJII));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("real_time_sequence_coverage", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.monitor.SequenceCoverageStatisticProxy", "com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.monitor.SequenceCoverageStatisticProxy$sequenceStatisticImpl$1$post$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS178S1100000_1(String str, String str2, Object obj) {
        super(0);
        this.$t = obj;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(String str, Context context, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(String str, View view, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(String str, WebView webView, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(String str, C8150030f c8150030f, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c8150030f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(String str, Long l, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS178S1100000_1(String str, String str2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S1100000_1(String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }
}
