package com.bytedance.ies.ugc.aweme.novelapi.container;

import X.C0XNL;
import X.C1541590q6s;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class NovelBulletContainer {
    public static final a Companion = new a();
    public static final String TAG = "NovelBulletContainer";
    public final b bulletContainerView;
    public ContextProviderFactory contextProviderFactory;

    public static final class a {
    }

    /* loaded from: classes17.dex */
    public static final class b extends BulletContainerView {
        public boolean a;
        public final /* synthetic */ Context b;

        public final boolean getBinded() {
            return this.a;
        }

        @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            if (!this.a && getActivityWrapper() != null) {
                Context context = this.b;
                if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
                    IBulletActivityWrapper activityWrapper = getActivityWrapper();
                    if (activityWrapper != null) {
                        activityWrapper.LJFF((LifecycleOwner) this.b);
                    }
                    this.a = true;
                }
            }
        }

        public final void setBinded(boolean z) {
            this.a = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(context, null, 0);
            this.b = context;
        }

        @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, this);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.nov1.con.NovelBulletContainer$bulletContainerView$1", "com_bytedance_ies_ugc_aweme_novelapi_container_NovelBulletContainer$bulletContainerView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    }

    public static final class d implements IEvent {
        public final /* synthetic */ String LIZ;
        public final /* synthetic */ JSONObject LIZIZ;

        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
        public final String getName() {
            return this.LIZ;
        }

        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
        public final Object getParams() {
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject == null) {
                return new JSONObject();
            }
            return jSONObject;
        }

        public d(String str, JSONObject jSONObject) {
            this.LIZ = str;
            this.LIZIZ = jSONObject;
        }
    }

    public final View asView() {
        return this.bulletContainerView;
    }

    public final String sessionID() {
        return this.bulletContainerView.getSessionId();
    }

    public final void onDestroy() {
        IKitViewService kitView = this.bulletContainerView.getKitView();
        if (kitView != null) {
            IKitViewService.DefaultImpls.destroy$default(kitView, false, 1, null);
        }
    }

    public NovelBulletContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVar = new b(context);
        if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
            bVar.setActivityWrapper(new C1541590q6s((Activity) context));
        }
        this.bulletContainerView = bVar;
        this.contextProviderFactory = new ContextProviderFactory();
    }

    /* loaded from: classes14.dex */
    public static final class c extends IBulletLifeCycle.Base {
        public final /* synthetic */ Function1<Uri, Unit> a;
        public final /* synthetic */ Function2<Uri, Throwable, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Uri, Unit> function1, Function2<? super Uri, ? super Throwable, Unit> function2) {
            this.a = function1;
            this.b = function2;
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadStart(uri, iBulletContainer);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadStart, uri= ");
            sb.append(uri);
            ALog.i(NovelBulletContainer.TAG, StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLoadFail(uri, e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadFail, uri= ");
            sb.append(uri);
            ALog.i(NovelBulletContainer.TAG, StringBuilderCache.release(sb));
            this.b.invoke(uri, e);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadUriSuccess(uri, iKitViewService);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadUriSuccess, uri= ");
            sb.append(uri);
            ALog.i(NovelBulletContainer.TAG, StringBuilderCache.release(sb));
            this.a.invoke(uri);
        }
    }

    public final void sendEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.bulletContainerView.onEvent(new d(eventName, jSONObject));
    }

    public final void setLayoutParams(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.bulletContainerView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.bulletContainerView, layoutParams);
            return;
        }
        this.bulletContainerView.addOnLayoutChangeListener(new e(i, i2));
    }

    public static final class e implements View.OnLayoutChangeListener {
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public e(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            NovelBulletContainer.this.bulletContainerView.removeOnLayoutChangeListener(this);
            ViewGroup.LayoutParams layoutParams = NovelBulletContainer.this.bulletContainerView.getLayoutParams();
            if (layoutParams != null) {
                int i9 = this.b;
                int i10 = this.c;
                layoutParams.width = i9;
                layoutParams.height = i10;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(NovelBulletContainer.this.bulletContainerView, layoutParams);
            }
        }
    }

    public final void loadUrl(Uri uri, Function1<? super Uri, Unit> onLoadSuccess, Function2<? super Uri, ? super Throwable, Unit> onLoadFail, String initDataJson) {
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
        Intrinsics.checkNotNullParameter(onLoadFail, "onLoadFail");
        Intrinsics.checkNotNullParameter(initDataJson, "initDataJson");
        if (initDataJson.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ContextProviderFactory contextProviderFactory = this.contextProviderFactory;
            LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
            lynxInitDataWrapper.setInitData(initDataJson);
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapper);
        }
        this.bulletContainerView.loadUri(uri, null, this.contextProviderFactory, new c(onLoadSuccess, onLoadFail));
    }
}
