package kotlin.jvm.internal;

import X.C530420KkP;
import X.InterfaceC19929012rV;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SceneSafeLifecycleDispatcher;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate;
import com.tt.miniapp.card.MiniAppCardClient;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class ALambdaS322S0300000_49 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS322S0300000_49 aLambdaS322S0300000_49) {
        ((Fragment) aLambdaS322S0300000_49.l2).startActivity((Intent) aLambdaS322S0300000_49.l0, (Bundle) aLambdaS322S0300000_49.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS322S0300000_49 aLambdaS322S0300000_49) {
        ((androidx.fragment.app.Fragment) aLambdaS322S0300000_49.l2).startActivity((Intent) aLambdaS322S0300000_49.l0, (Bundle) aLambdaS322S0300000_49.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS322S0300000_49 aLambdaS322S0300000_49) {
        super/*android.app.Activity*/.onSaveInstanceState((Bundle) aLambdaS322S0300000_49.l1, (PersistableBundle) aLambdaS322S0300000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS322S0300000_49 aLambdaS322S0300000_49) {
        ((SCRecordPageAbilityDelegate) aLambdaS322S0300000_49.l2).a.onSaveInstanceState((Bundle) aLambdaS322S0300000_49.l1, (PersistableBundle) aLambdaS322S0300000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS322S0300000_49 aLambdaS322S0300000_49) {
        ((MiniAppCardClient) aLambdaS322S0300000_49.l2).getCanvasRenderer().dispatchTouch((View) aLambdaS322S0300000_49.l1, (MotionEvent) aLambdaS322S0300000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS322S0300000_49 aLambdaS322S0300000_49) {
        if (C530420KkP.LIZ()) {
            SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = (SceneSafeLifecycleDispatcher) aLambdaS322S0300000_49.l2;
            SceneSafeLifecycleDispatcher.State state = sceneSafeLifecycleDispatcher.LIZIZ;
            if (state == SceneSafeLifecycleDispatcher.State.NONE) {
                SceneSafeLifecycleDispatcher.State state2 = SceneSafeLifecycleDispatcher.State.ACTIVITY_CREATED;
                if (state != state2) {
                    sceneSafeLifecycleDispatcher.LIZIZ = state2;
                    sceneSafeLifecycleDispatcher.LIZ.LIZ((Activity) aLambdaS322S0300000_49.l0, (Bundle) aLambdaS322S0300000_49.l1);
                }
                return Unit.INSTANCE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke onDestroyView() first, current state ");
            sb.append(((SceneSafeLifecycleDispatcher) aLambdaS322S0300000_49.l2).LIZIZ);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        throw new IllegalStateException("onActivityCreated must run on ui thread");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS322S0300000_49 r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS322S0300000_49.invoke$2(kotlin.jvm.internal.ALambdaS322S0300000_49):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS322S0300000_49(SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate, Bundle bundle, PersistableBundle persistableBundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = sCRecordPageAbilityDelegate;
        this.l1 = bundle;
        this.l0 = persistableBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS322S0300000_49(Fragment fragment, Intent intent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = fragment;
        this.l0 = intent;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS322S0300000_49(MiniAppCardClient miniAppCardClient, View view, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l2 = miniAppCardClient;
        this.l1 = view;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS322S0300000_49(androidx.fragment.app.Fragment fragment, Intent intent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = fragment;
        this.l0 = intent;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS322S0300000_49(List list, Map map, InterfaceC19929012rV interfaceC19929012rV, int i) {
        super(0);
        this.$t = i;
        this.l2 = list;
        this.l1 = map;
        this.l0 = interfaceC19929012rV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS322S0300000_49(SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher, Activity activity, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = sceneSafeLifecycleDispatcher;
        this.l0 = activity;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS322S0300000_49(SCreationPreventionActivity sCreationPreventionActivity, Bundle bundle, PersistableBundle persistableBundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = sCreationPreventionActivity;
        this.l1 = bundle;
        this.l0 = persistableBundle;
    }
}
