package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C1056630dUg;
import X.C1351600lAR;
import X.C1968607gf;
import X.C777202tz;
import X.InterfaceC21634319es;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.SubscriberExceptionEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MAEventBusComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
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
        return "MAEventBusComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        EventBusWrapper.post(new C1056630dUg(intent));
        return false;
    }

    @Subscribe
    public final void onMobEnterFromEvent(C1351600lAR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0M4G.LIZ(getActivity()).Zk1(event.LIZ);
    }

    @Subscribe
    public final void onMobRequestIdEvent(C1968607gf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0M4G.LIZ(getActivity()).h = event.LIZ;
    }

    @Subscribe
    public final void onSubscriberExceptionEvent(SubscriberExceptionEvent event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.causingEvent != null && event.causingSubscriber != null) {
            CrashlyticsWrapper.log("Could not dispatch event: " + event.causingEvent.getClass() + " to subscribing class " + event.causingSubscriber.getClass());
        }
        if (C777202tz.LIZ().LJ() && event.causingEvent != null && event.causingSubscriber != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("causingEvent", event.causingEvent.getClass().getName());
                jSONObject2.put("causingEvent", event.causingEvent.getClass().getName());
                jSONObject2.put("causingSubscriber", event.causingSubscriber.getClass().getName());
                jSONObject2.put("thread", ThreadMethodProxy.currentThread().getName());
                ApmAgent.monitorEvent("aweme_event_bus_subscriber_invoke_exception", jSONObject, null, jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.abi.mai5.mae", "osub6exce", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(event.throwable);
            }
        }
        Throwable th = event.throwable;
        if (th != null) {
            CrashlyticsWrapper.logException(th);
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
