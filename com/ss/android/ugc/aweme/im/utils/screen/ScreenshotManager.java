package com.ss.android.ugc.aweme.im.utils.screen;

import X.C0IF6;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ScreenshotManager implements ByteXGenericLifecycleObserver {
    public ChatLinearLayoutManager b;
    public String c;
    public Disposable d;
    public ListLogicApi e;
    public int a = -1;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 949));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            startObserver();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            stopObserver();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void startObserver() {
        IMLog.i("ScreenshotManager startObserver");
        ((C0IF6) this.f.getValue()).LIZLLL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void stopObserver() {
        IMLog.i("ScreenshotManager stopObserver");
        ((C0IF6) this.f.getValue()).LJ();
    }

    public final void LIZ(String str, int i, ChatLinearLayoutManager chatLinearLayoutManager, Boolean bool, boolean z, ListLogicApi listLogicApi) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(listLogicApi, "listLogicApi");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScreenshotManager registerScreenShotCidAndChatRoomId cid");
        sb.append(str);
        sb.append(" chatId");
        sb.append(i);
        sb.append(" isHalfChatPanel");
        sb.append(bool);
        sb.append(" loadByFullFragment");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (!(!SettingsManager.getInstance().getBooleanValue("im_once_text_sceen_open_setting", true)) && ImTextOnceViewShowExperiment.LIZIZ) {
            this.c = str;
            this.a = i;
            this.b = chatLinearLayoutManager;
            if (!Intrinsics.areEqual(bool, Boolean.TRUE) && !z) {
                IMLog.i("ScreenshotManager initRegister");
                ((C0IF6) this.f.getValue()).LIZLLL();
                Observable<Activity> observableObserveOn = PlatformAbility.LIZIZ.getApplication().LJII().observeOn(ImThreadManager.LIZLLL());
                if (observableObserveOn != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 895), 115));
                } else {
                    disposableSubscribe = null;
                }
                this.d = disposableSubscribe;
            } else {
                startObserver();
            }
            this.e = listLogicApi;
        }
    }
}
