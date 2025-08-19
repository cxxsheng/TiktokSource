package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy;

import X.C1215100hcH;
import X.C1215110hcI;
import X.C1215120hcJ;
import X.C1215130hcK;
import X.C1215140hcL;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.CommandStrategy;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiPopupNoticeUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ShowTipsCommand implements CommandStrategy, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final View b;
    public final List<C1215120hcJ> c;
    public final C1215100hcH d;
    public String e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.CommandStrategy
    public final CommandStrategy.CMDCode LIZIZ() {
        return CommandStrategy.CMDCode.SHOW_TIPS;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ((ArrayList) this.c).clear();
        EventCenter.unregisterJsEventSubscriber("search_ai_deep_answer_render_finish", this.d);
        this.a.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C1215120hcJ c1215120hcJ = (C1215120hcJ) CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.c);
        if (c1215120hcJ != null) {
            LIZJ(c1215120hcJ);
        }
        ((ArrayList) this.c).clear();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.CommandStrategy
    public final void LIZ(C1215120hcJ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (this.a.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
            ((ArrayList) this.c).add(command);
        } else {
            LIZJ(command);
        }
    }

    public final void LIZJ(final C1215120hcJ c1215120hcJ) {
        final C1215130hcK c1215130hcKLJ;
        C1215110hcI c1215110hcILIZ;
        String strLIZJ;
        String strLIZIZ;
        String strLIZJ2;
        C1215130hcK c1215130hcKLJ2;
        C1215110hcI c1215110hcILIZ2;
        String strLIZ;
        C1215110hcI c1215110hcILIZ3;
        Long lLIZJ = c1215120hcJ.LIZJ();
        if (lLIZJ != null && System.currentTimeMillis() / 1000 >= lLIZJ.longValue()) {
            return;
        }
        String strLIZLLL = null;
        if (StringExtKt.isNotNullOrEmpty(this.e)) {
            String str = this.e;
            C1215140hcL c1215140hcLLIZIZ = c1215120hcJ.LIZIZ();
            if (c1215140hcLLIZIZ != null && (c1215110hcILIZ3 = c1215140hcLLIZIZ.LIZ()) != null) {
                strLIZ = c1215110hcILIZ3.LIZ();
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(str, strLIZ)) {
                return;
            }
        }
        C1215140hcL c1215140hcLLIZIZ2 = c1215120hcJ.LIZIZ();
        if (c1215140hcLLIZIZ2 != null && (c1215110hcILIZ2 = c1215140hcLLIZIZ2.LIZ()) != null) {
            c1215130hcKLJ = c1215110hcILIZ2.LJ();
        } else {
            c1215130hcKLJ = null;
        }
        C1215140hcL c1215140hcLLIZIZ3 = c1215120hcJ.LIZIZ();
        if (c1215140hcLLIZIZ3 != null) {
            c1215110hcILIZ = c1215140hcLLIZIZ3.LIZ();
        } else {
            c1215110hcILIZ = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", "click_tips");
        if (c1215110hcILIZ != null && (c1215130hcKLJ2 = c1215110hcILIZ.LJ()) != null) {
            strLIZJ = c1215130hcKLJ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("click_detail", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
        if (c1215110hcILIZ != null) {
            strLIZIZ = c1215110hcILIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_id", strLIZIZ);
        if (c1215110hcILIZ != null) {
            strLIZJ2 = c1215110hcILIZ.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_keyword", strLIZJ2);
        if (c1215110hcILIZ != null) {
            strLIZLLL = c1215110hcILIZ.LIZLLL();
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("token_type", "ai_chat_integration");
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c740254");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.ShowTipsCommand", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.ShowTipsCommand", "mobSearchResultShow", "(Lcom/ss/android/ugc/aweme/search/ai/specificbiz/container/module/synccommand/Command;)V", "0");
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.ShowTipsCommand$handleTipsCommand$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZJ3;
                String strLIZ2;
                try {
                    SearchAiPopupNoticeUtils searchAiPopupNoticeUtils = SearchAiPopupNoticeUtils.LIZ;
                    FragmentActivity fragmentActivity2 = this.a.a;
                    C1215130hcK c1215130hcK = c1215130hcKLJ;
                    if (c1215130hcK == null || (strLIZJ3 = c1215130hcK.LIZJ()) == null) {
                        strLIZJ3 = "";
                    }
                    View view = this.a.b;
                    C1215130hcK c1215130hcK2 = c1215130hcKLJ;
                    if (c1215130hcK2 != null) {
                        strLIZ2 = c1215130hcK2.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    ALambdaS300S0300000_26 aLambdaS300S0300000_26 = new ALambdaS300S0300000_26(this.a, c1215120hcJ, c1215130hcKLJ, 16);
                    AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(478);
                    searchAiPopupNoticeUtils.getClass();
                    SearchAiPopupNoticeUtils.LIZ(fragmentActivity2, strLIZJ3, strLIZ2, aLambdaS300S0300000_26, view, aFLambdaS396S0000000_38);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.synccommand.commandstrategy.ShowTipsCommand$handleTipsCommand$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    Ensure.ensureNotReachHere(e);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hcH, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public ShowTipsCommand(FragmentActivity activity, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = recyclerView;
        this.c = new ArrayList();
        ?? r1 = new JsEventSubscriber() { // from class: X.0hcH
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("pre_search_id");
                } else {
                    string = null;
                }
                this.a.e = string;
            }
        };
        this.d = r1;
        activity.getLifecycle().addObserver(this);
        EventCenter.registerJsEventSubscriber("search_ai_deep_answer_render_finish", r1);
    }
}
