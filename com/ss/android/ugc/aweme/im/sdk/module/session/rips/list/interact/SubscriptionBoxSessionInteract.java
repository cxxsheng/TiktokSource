package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1859050yMu;
import X.AbstractC1861480yQp;
import X.AnonymousClass1591;
import X.C1496605mj;
import X.C1857680yKh;
import X.C1859550yNi;
import X.C1859600yNn;
import X.C1860220yOn;
import X.C1863170yTY;
import X.C1863180yTZ;
import X.C1866560yZ1;
import X.C1866710yZG;
import X.C959700ayL;
import X.InterfaceC1857260yK1;
import X.InterfaceC1857730yKm;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageSession;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SubscriptionBoxSessionInteract extends AbstractC1861480yQp implements InterfaceC1857260yK1 {
    public final HashMap<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10759m;
    public String n;
    public boolean o;
    public int p;
    public final C1863170yTY q;

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        SubscriptionMessageSession subscriptionMessageSession = new SubscriptionMessageSession();
        subscriptionMessageSession.LJJJIL(this.l);
        return subscriptionMessageSession;
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        UnreadState unreadState;
        String str = this.a;
        int i = this.b;
        AppImageUri appImageUri = AppImageUri.parse(R.drawable.im_ic_im_subscription_message_box);
        String str2 = this.n;
        if (str2 == null) {
            str2 = "";
        }
        ContentState contentState = new ContentState(str2, CollectionsKt__CollectionsKt.emptyList());
        String strLJI = C1859550yNi.LJI(this.h, this.n);
        if (this.f10759m) {
            unreadState = new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0);
        } else {
            unreadState = new UnreadState(this.p, UnreadState.UnreadStyle.Dot, 0, 0);
        }
        return new C1857680yKh(str, i, "订阅消息", appImageUri, contentState, strLJI, unreadState, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SubscriptionBoxSessionInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                int i2;
                String str3;
                int iLIZLLL;
                View itemView = view;
                View view3 = view2;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Map<String, ? extends String> extraParam = map;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(extraParam, "extraParam");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action:");
                sb.append(iIntValue2);
                sb.append(",pos:");
                sb.append(iIntValue);
                IMLog.i("SubscriptionBoxSessionData", StringBuilderCache.release(sb));
                Context context = view3.getContext();
                if (iIntValue2 != 0) {
                    if (iIntValue2 == 1 || iIntValue2 == 2) {
                        SubscriptionBoxSessionInteract subscriptionBoxSessionInteract = this.this$0;
                        AnonymousClass1591 anonymousClass1591 = subscriptionBoxSessionInteract.j;
                        if (anonymousClass1591 != null) {
                            UnreadState unreadStateLIZIZ = subscriptionBoxSessionInteract.LJIIJ().LIZIZ();
                            if (unreadStateLIZIZ != null) {
                                iLIZLLL = unreadStateLIZIZ.LIZLLL();
                            } else {
                                iLIZLLL = 0;
                            }
                            anonymousClass1591.LIZJ(new C1859600yNn((String) null, -1, iIntValue, (String) null, (String) null, iLIZLLL, "inner_message", false, "0", (String) null, this.this$0.LJIIIZ(), this.this$0.LJIJI(), (String) null, (String) null, (Map) extraParam, (String) null, 91264));
                        }
                        HashMap<String, String> extraParams = this.this$0.l;
                        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                        C1866710yZG.LJFF("subscription_box_click", extraParams);
                        C1496605mj.LIZ(context);
                        SubscriptionBoxSessionInteract subscriptionBoxSessionInteract2 = this.this$0;
                        subscriptionBoxSessionInteract2.p = 0;
                        subscriptionBoxSessionInteract2.LJIIZILJ();
                    }
                } else if (context != null) {
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    SubscriptionBoxSessionInteract subscriptionBoxSessionInteract3 = this.this$0;
                    if (subscriptionBoxSessionInteract3.f10759m) {
                        i2 = R.drawable.__res_0x7f082859;
                        str3 = "接收提醒";
                    } else {
                        i2 = R.drawable.__res_0x7f082853;
                        str3 = "不再接收";
                    }
                    ALambdaS872S0100000_41 aLambdaS872S0100000_41 = new ALambdaS872S0100000_41(subscriptionBoxSessionInteract3, 179);
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(i2, str3, false, aLambdaS872S0100000_41);
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context.getString(R.string.__res_0x7f113e57), true, new ALambdaS561S0200000_36(context, this.this$0, BuildConfig.VERSION_CODE));
                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                }
                return Unit.INSTANCE;
            }
        }, false, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        if (!this.o) {
            LifecycleOwner lifecycleOwner = mobContext.LIZIZ;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(this.q);
            }
            this.o = true;
        }
        SessionPageEventUtils.LJIILIIL(this.a, this.l);
        SessionPageEventUtils.LJ(new C1859600yNn((String) null, -1, this.g, (String) null, this.a, 0, "other", false, (String) null, (String) null, LJIIIZ(), mobContext.LIZLLL, mobContext.LJ, (String) null, (Map) null, (String) null, 98944));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yTY] */
    public SubscriptionBoxSessionInteract(C1863180yTZ data, HashMap<String, String> extraParams) {
        super("subscription_message", -1, data.LIZLLL, 0, 8);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.l = extraParams;
        this.f10759m = data.LJ;
        this.n = C959700ayL.LIZ(data.LIZ, data.LIZIZ);
        this.p = data.LJFF;
        this.q = new ByteXGenericLifecycleObserver() { // from class: X.0yTY
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onStart();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onStop();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onStart() {
                this.a.getClass();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onStop() {
                this.a.getClass();
            }
        };
    }
}
