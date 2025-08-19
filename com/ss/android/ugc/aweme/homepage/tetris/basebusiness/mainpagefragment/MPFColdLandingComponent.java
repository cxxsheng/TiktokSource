package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4K;
import X.C1256880ihf;
import X.C1BSG;
import X.C2209511BSw;
import X.InterfaceC21634319es;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DeleteLandTabParamsAfterUsed;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFColdLandingComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
    public static final /* synthetic */ Collection e;
    public final C2209511BSw a = new C2209511BSw();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(340));
    public final List<C1BSG> c = new ArrayList();
    public final C1256880ihf d = new IAccountService.ILoginOrLogoutListener() { // from class: X.0ihf
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "MFColdLandingComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            Intent intent;
            if (z && i != 1) {
                Lazy lazy = DeleteLandTabParamsAfterUsed.LIZ;
                if (!((Boolean) DeleteLandTabParamsAfterUsed.LIZ.getValue()).booleanValue() || (intent = this.a.getActivity().getIntent()) == null) {
                    return;
                }
                String stringExtra = intent.getStringExtra("uri_string");
                if (stringExtra != null) {
                    Uri uri = Uri.parse(stringExtra);
                    if (Intrinsics.areEqual("land_tab", uri.getHost()) || Intrinsics.areEqual("land_tab", uri.getPath())) {
                        intent.removeExtra("uri_string");
                    }
                }
                if (Intrinsics.areEqual("land_tab", intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB"))) {
                    intent.removeExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
                }
                if (GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "land_tab_params") != null) {
                    intent.removeExtra("land_tab_params");
                }
                Uri data = intent.getData();
                if (data != null) {
                    String host = data.getHost();
                    String path = data.getPath();
                    if (Intrinsics.areEqual("land_tab", host) || Intrinsics.areEqual("land_tab", path)) {
                        intent.setData(null);
                    }
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(5);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeOnViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(105, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFColdLandingComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return false;
    }

    public final IBootLandingService LLI() {
        return (IBootLandingService) this.b.getValue();
    }

    public static void LLFZ(String str, String str2, LaunchMode launchMode) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", str);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
        eventMapBuilderNewBuilder.appendParam("launch_mode", launchMode.name());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cold_landing_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFColdLandingComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFColdLandingComponent", "coldLandingStartEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/routemonitorapi/LaunchMode;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0266  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.1BSD, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r24, com.ss.android.ugc.aweme.tetris.State r25, android.os.Bundle r26, X.C039G r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFColdLandingComponent.run(int, com.ss.android.ugc.aweme.tetris.State, android.os.Bundle, X.039G, boolean):void");
    }
}
