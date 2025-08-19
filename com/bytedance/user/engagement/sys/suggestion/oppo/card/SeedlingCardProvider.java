package com.bytedance.user.engagement.sys.suggestion.oppo.card;

import X.C0I0D;
import X.C0I0Z;
import X.C447300HZd;
import X.C463080Hz5;
import X.C463670I0c;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.SmpProcessInitCallback;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.PushImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.service.model.ServiceCardLifecycle;
import com.bytedance.user.engagement.sys.suggestion.oppo.card.SeedlingCardProvider;
import com.oplus.pantanal.seedling.SeedlingCardWidgetProvider;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SeedlingCardProvider extends SeedlingCardWidgetProvider {
    public static final C463670I0c Companion = new Object() { // from class: X.0I0c
    };
    public Function3<? super String, ? super String, ? super Bundle, Bundle> superCallDelegate = new Function3<String, String, Bundle, Bundle>() { // from class: com.bytedance.user.engagement.sys.suggestion.oppo.card.SeedlingCardProvider$superCallDelegate$1
        {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Bundle invoke(String str, String str2, Bundle bundle) {
            String method = str;
            Intrinsics.checkNotNullParameter(method, "method");
            return super/*com.oplus.pantanal.seedling.SeedlingCardWidgetProvider*/.call(method, str2, bundle);
        }
    };

    @Override // com.oplus.pantanal.seedling.SeedlingCardWidgetProvider, com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_user_engagement_sys_suggestion_oppo_card_SeedlingCardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    @Override // com.oplus.pantanal.seedling.observer.ISeedlingCardObserver
    public void onCardObserve(Context context, String clientName, List<SeedlingCard> cards) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(cards, "cards");
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onSubscribed(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onUnSubscribed(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
    }

    public void onCardClick(Bundle bundle) {
        String string;
        Context context;
        C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider onCardClick");
        if (bundle == null || (string = bundle.getString("uri")) == null || (context = getContext()) == null) {
            return;
        }
        try {
            String queryParameter = Uri.parse(string).getQueryParameter("card_info_key");
            if (queryParameter != null) {
                C0I0Z.LIZLLL(context, SeedlingCard.Companion.build(queryParameter), bundle);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.opp.car.see8", "ocarcl", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider onCardClick exception");
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onCardCreate(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider onCardCreate");
        if (!C0I0Z.LIZIZ("onCardCreate")) {
            C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("SeedingCardLifeCycleProxy onCardCreate， SeedlingCard: ", GsonUtils.LIZIZ(card)));
            synchronized (C0I0Z.LIZJ) {
                C0I0D c0i0d = C0I0Z.LIZ;
                if (c0i0d != null) {
                    c0i0d.onLifecycleEvent(ServiceCardLifecycle.CREATED, C0I0Z.LIZJ(card), null);
                } else {
                    ((ArrayList) C0I0Z.LIZIZ).add(new Triple(ServiceCardLifecycle.CREATED, C0I0Z.LIZJ(card), null));
                }
            }
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onDestroy(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider onDestroy");
        if (!C0I0Z.LIZIZ("onDestroy")) {
            C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("SeedingCardLifeCycleProxy onDestroy， SeedlingCard: ", GsonUtils.LIZIZ(card)));
            synchronized (C0I0Z.LIZJ) {
                C0I0D c0i0d = C0I0Z.LIZ;
                if (c0i0d != null) {
                    c0i0d.onLifecycleEvent(ServiceCardLifecycle.DESTROYED, C0I0Z.LIZJ(card), null);
                } else {
                    ((ArrayList) C0I0Z.LIZIZ).add(new Triple(ServiceCardLifecycle.DESTROYED, C0I0Z.LIZJ(card), null));
                }
            }
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onHide(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider onHide");
        if (!C0I0Z.LIZIZ("onHide")) {
            C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("SeedingCardLifeCycleProxy onHide， SeedlingCard: ", GsonUtils.LIZIZ(card)));
            synchronized (C0I0Z.LIZJ) {
                C0I0D c0i0d = C0I0Z.LIZ;
                if (c0i0d != null) {
                    c0i0d.onLifecycleEvent(ServiceCardLifecycle.HIDE, C0I0Z.LIZJ(card), null);
                } else {
                    ((ArrayList) C0I0Z.LIZIZ).add(new Triple(ServiceCardLifecycle.HIDE, C0I0Z.LIZJ(card), null));
                }
            }
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onShow(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider onShow");
        if (!C0I0Z.LIZIZ("onShow")) {
            C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("SeedingCardLifeCycleProxy onShow， SeedlingCard: ", GsonUtils.LIZIZ(card)));
            synchronized (C0I0Z.LIZJ) {
                C0I0D c0i0d = C0I0Z.LIZ;
                if (c0i0d != null) {
                    c0i0d.onLifecycleEvent(ServiceCardLifecycle.SHOW, C0I0Z.LIZJ(card), null);
                } else {
                    ((ArrayList) C0I0Z.LIZIZ).add(new Triple(ServiceCardLifecycle.SHOW, C0I0Z.LIZJ(card), null));
                }
            }
        }
    }

    public Bundle com_bytedance_user_engagement_sys_suggestion_oppo_card_SeedlingCardProvider__call$___twin___(final String method, final String str, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(method, "method");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider call");
        PushImpl pushImpl = C447300HZd.LIZ;
        Context context = getContext();
        SmpProcessInitCallback smpProcessInitCallback = new SmpProcessInitCallback() { // from class: X.0I0b
            @Override // com.bytedance.android.service.manager.alliance.SmpProcessInitCallback
            public final void onFinishInit() {
                SeedlingCardProvider.m650call$lambda0(this.LIZ, method, str, bundle);
            }
        };
        pushImpl.getClass();
        PushServiceManager.get().getIAllianceService().onSmpProcessStart(context, this, "oppo service card", smpProcessInitCallback);
        return null;
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onUpdateData(Context context, SeedlingCard card, Bundle data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(data, "data");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "SeedlingCardProvider onUpdateData");
        if (!C0I0Z.LIZIZ("onUpdateData")) {
            C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("SeedingCardLifeCycleProxy onUpdateData， SeedlingCard: ", GsonUtils.LIZIZ(card)));
            synchronized (C0I0Z.LIZJ) {
                C0I0D c0i0d = C0I0Z.LIZ;
                if (c0i0d != null) {
                    c0i0d.onLifecycleEvent(ServiceCardLifecycle.UPDATE, C0I0Z.LIZJ(card), C0I0Z.LIZ(data));
                } else {
                    ((ArrayList) C0I0Z.LIZIZ).add(new Triple(ServiceCardLifecycle.UPDATE, C0I0Z.LIZJ(card), C0I0Z.LIZ(data)));
                }
            }
        }
    }

    /* renamed from: call$lambda-0, reason: not valid java name */
    public static final void m650call$lambda0(SeedlingCardProvider this$0, String method, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(method, "$method");
        this$0.superCallDelegate.invoke(method, str, bundle);
        if (Intrinsics.areEqual(method, "onCardClick")) {
            this$0.onCardClick(bundle);
        }
    }

    public static Bundle com_bytedance_user_engagement_sys_suggestion_oppo_card_SeedlingCardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(SeedlingCardProvider seedlingCardProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, seedlingCardProvider.getClass().getCanonicalName());
        return seedlingCardProvider.com_bytedance_user_engagement_sys_suggestion_oppo_card_SeedlingCardProvider__call$___twin___(str, str2, bundle);
    }
}
