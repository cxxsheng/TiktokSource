package com.ss.android.ugc.aweme.main.tetris.ad.component;

import X.C039G;
import X.C0O4K;
import X.C0UEC;
import X.C895903Vi;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class MASyncInfoComponent extends BaseComponent<C0UEC> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MASyncInfoComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBroadCastEvent(C895903Vi event) {
        String string;
        Intrinsics.checkNotNull(event);
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject jSONObject = event.LIZIZ;
            if (jSONObject != null && (string = JSONObjectProtectorUtils.getString(jSONObject, "eventName")) != null && TextUtils.equals("start_video_upgrade", string)) {
                Task.call(new Callable() { // from class: X.0Vmm
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        AccountProxyService.get().userService().queryUser("CommerceSync_syncInfo");
                        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
                        if (iAnchorListManagerLJIIIIZZ != null) {
                            iAnchorListManagerLJIIIIZZ.LJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.commerce.utils.CommerceSync$Companion$syncInfo$2$1$1
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 1;
                                }
                            });
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                }, ThreadPoolHelper.getIOExecutor());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.ut.com389", "syi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
        } else if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
