package kotlin.jvm.internal;

import X.AnonymousClass1454;
import X.C1668970tQK;
import X.C1669160tQd;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdIdentifyHelper;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdPageObserverService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes28.dex */
public class ALambdaS168S0110000_33 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S0110000_33(Activity activity, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S0110000_33(LandscapeBaseComponent landscapeBaseComponent, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = landscapeBaseComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S0110000_33(Fragment fragment, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragment;
        this.z1 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS168S0110000_33 aLambdaS168S0110000_33, Object obj, Object obj2) {
        FragmentActivity activity;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Lazy lazy = FeedAdIdentifyHelper.LIZ;
        IFeedAdPageObserverService iFeedAdPageObserverServiceLIZIZ = FeedAdIdentifyHelper.LIZIZ();
        Fragment fragment = (Fragment) aLambdaS168S0110000_33.l0;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        iFeedAdPageObserverServiceLIZIZ.LIZIZ(iIntValue, activity, aweme, aLambdaS168S0110000_33.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS168S0110000_33 aLambdaS168S0110000_33, Object obj, Object obj2) {
        FragmentActivity activity;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Lazy lazy = FeedAdIdentifyHelper.LIZ;
        IFeedAdPageObserverService iFeedAdPageObserverServiceLIZIZ = FeedAdIdentifyHelper.LIZIZ();
        Fragment fragment = (Fragment) aLambdaS168S0110000_33.l0;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        iFeedAdPageObserverServiceLIZIZ.LIZLLL(iIntValue, activity, aweme, aLambdaS168S0110000_33.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS168S0110000_33 aLambdaS168S0110000_33, Object obj, Object obj2) {
        FragmentActivity activity;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Lazy lazy = FeedAdIdentifyHelper.LIZ;
        IFeedAdPageObserverService iFeedAdPageObserverServiceLIZIZ = FeedAdIdentifyHelper.LIZIZ();
        Fragment fragment = (Fragment) aLambdaS168S0110000_33.l0;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        iFeedAdPageObserverServiceLIZIZ.LIZJ(iIntValue, activity, aweme, aLambdaS168S0110000_33.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS168S0110000_33 aLambdaS168S0110000_33, Object obj, Object obj2) {
        FragmentActivity activity;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Lazy lazy = FeedAdIdentifyHelper.LIZ;
        IFeedAdPageObserverService iFeedAdPageObserverServiceLIZIZ = FeedAdIdentifyHelper.LIZIZ();
        Fragment fragment = (Fragment) aLambdaS168S0110000_33.l0;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        iFeedAdPageObserverServiceLIZIZ.LIZ(iIntValue, activity, aweme, aLambdaS168S0110000_33.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS168S0110000_33 aLambdaS168S0110000_33, Object obj, Object obj2) {
        FragmentActivity fragmentActivity;
        LandscapeListData landscapeListData = (LandscapeListData) obj;
        Intent intent = (Intent) obj2;
        Intrinsics.checkNotNullParameter(landscapeListData, "landscapeListData");
        LandscapeBaseComponent landscapeBaseComponent = (LandscapeBaseComponent) aLambdaS168S0110000_33.l0;
        boolean z = aLambdaS168S0110000_33.z1;
        landscapeBaseComponent.getClass();
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        Activity activityP = landscapeBaseComponent.a.getActivityP();
        if (activityP instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityP;
        } else {
            fragmentActivity = null;
        }
        anonymousClass1454.LJI(fragmentActivity, landscapeBaseComponent.a.getFeedParamP().getEventType(), landscapeBaseComponent.getCurrentAweme(), landscapeListData.LIZ());
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_exit_to_pinchview", 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_quit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent", "mobLandscapeModeExit", "()V", "0");
        }
        landscapeBaseComponent.LJLL(landscapeListData, intent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS168S0110000_33 aLambdaS168S0110000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        if (C1669160tQd.LIZ((Activity) aLambdaS168S0110000_33.l0)) {
            PadPIPHelper.LIZ.getClass();
            PadPIPHelper.LJIIIZ = true;
        } else {
            PadPIPHelper.LIZ.getClass();
            C1668970tQK.LJ("switch_on_fail", PadPIPHelper.LJIIJ, PadPIPHelper.LJIIJJI);
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "跳转失败");
        }
        if (aLambdaS168S0110000_33.z1) {
            C1668970tQK.LJFF("open");
        } else {
            C1668970tQK.LIZJ("open");
        }
        return Unit.INSTANCE;
    }
}
