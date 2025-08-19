package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.AbstractC21633419ej;
import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0M4G;
import X.C0O4K;
import X.C1024470ceo;
import X.C1BQH;
import X.C21626919dg;
import X.C21627919dq;
import X.C21634119eq;
import X.C2209211BRs;
import X.C565630M0g;
import X.C700290RSe;
import X.C788130Up6;
import X.InterfaceC21628319du;
import X.InterfaceC21634319es;
import Y.AObjectS84S0200000_29;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class MAStateManagerComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
    public static final C21627919dq b;
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 281));

    static {
        ArrayList arrayList = new ArrayList(4);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESTORE_INSTANCE_STATE, false, "onRestoreInstanceState"));
        arrayList.add(new C0O4K(104, 0, State.ON_SAVE_INSTANCE_STATE, false, "onSaveInstanceState"));
        b = new C21627919dq();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAStateManagerComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!C2209211BRs.LIZ(getActivity()).f.LIZJ("page_message") && !Intrinsics.areEqual(intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB"), "land_tab") && !StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(intent.getData()), (CharSequence) "//function_center", false, 2, (Object) null)) {
            TabRouteConfig tabRouteConfig = new TabRouteConfig("on_new_intent", "auto", "MAStateManagerComponent_onNewIntent", 0);
            C21627919dq c21627919dq = b;
            FragmentActivity activity = getActivity();
            c21627919dq.getClass();
            C21627919dq.LIZ(activity, tabRouteConfig);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean zBooleanValue;
        Bundle extras;
        String string;
        super.run(i, state, bundle, c039g, z);
        boolean z2 = false;
        if (i == 101) {
            ((AbstractC21633419ej) this.a.getValue()).Ll1(new TabRouteConfig("auto", "auto", "MAStateManagerComponent_beforeSuperOnCreate", 0));
            if (bundle != null) {
                C0M4G.LIZ(getActivity()).a = bundle.getBoolean("should_show_slide_setting");
                return;
            }
            return;
        }
        if (i == 102) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
            abstractC21647719h2LIZ.ul1(getActivity(), new AObjectS84S0200000_29(abstractC21647719h2LIZ, c21626919dgLIZ, 1));
            if (c21626919dgLIZ.a) {
                abstractC21647719h2LIZ.setShowPage("page_setting");
                return;
            }
            return;
        }
        if (i == 103) {
            if (bundle != null) {
                string = bundle.getString("previousTag");
                z2 = bundle.getBoolean("slide_switch_scanScroll");
            } else {
                string = null;
            }
            C1BQH c1bqhLIZ = C0M1D.LIZ(getActivity());
            if (c1bqhLIZ != null) {
                c1bqhLIZ.lR0(bundle);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeTab by onRestoreInstanceState, previousTag = ");
                sb.append(string);
                C700290RSe.LIZ(StringBuilderCache.release(sb), null);
                if ("FAMILIAR".equals(string)) {
                    C1024470ceo.LIZ = true;
                }
            }
            C565630M0g c565630M0g2 = AbstractC21647719h2.w;
            FragmentActivity activity2 = getActivity();
            c565630M0g2.getClass();
            C565630M0g.LIZ(activity2).Ol1("MAStateManagerComponent#onRestoreInstanceState", z2);
            return;
        }
        if (i == 104) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity3 = getActivity();
            c788130Up6.getClass();
            InterfaceC21628319du interfaceC21628319du = (InterfaceC21628319du) C788130Up6.LJFF(InterfaceC21628319du.class, activity3);
            if (interfaceC21628319du != null) {
                interfaceC21628319du.saveInstanceState(bundle);
            }
            String strSc = C0M1D.LIZ(getActivity()).sc();
            if (bundle != null) {
                bundle.putString("previousTag", strSc);
            }
            C700290RSe.LIZ("save previousTag = " + strSc, null);
            Intrinsics.checkNotNull(bundle);
            Pair<Boolean, String> value = ((AbstractC21633419ej) this.a.getValue()).a.getValue();
            if (value != null) {
                zBooleanValue = value.getFirst().booleanValue();
            } else {
                zBooleanValue = true;
            }
            bundle.putBoolean("slide_switch_scanScroll", zBooleanValue);
            bundle.putBoolean("should_show_slide_setting", ((AbstractC21633419ej) this.a.getValue()).pl1("page_setting"));
            bundle.putString("third_app_name", "");
            if (!ABManager.getInstance().getBooleanValue(true, "enable_main_use_fragments_cache", 31744, false)) {
                C21634119eq.LIZ(bundle);
            }
            bundle.putString("main_tab_top_page", null);
            Intent intent = getActivity().getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                if (extras.containsKey("id")) {
                    bundle.putString("last_extra_aweme_id", extras.getString("id"));
                }
                if (extras.containsKey("ids")) {
                    bundle.putString("last_extra_aweme_ids", extras.getString("ids"));
                }
                if (extras.containsKey("gd_label")) {
                    bundle.putString("last_gd_label", extras.getString("gd_label"));
                }
            }
        }
    }
}
