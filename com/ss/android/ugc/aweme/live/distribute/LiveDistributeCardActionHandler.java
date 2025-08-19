package com.ss.android.ugc.aweme.live.distribute;

import X.AbstractC922680a0d;
import X.C2249061Cth;
import X.C620150ODy;
import X.C923160a1P;
import X.C925510a5C;
import X.C937500aOX;
import X.C940490aTM;
import X.C941030aUE;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.appointment.api.LiveAppointmentApi;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse;
import com.ss.android.ugc.aweme.live.share.LiveShareTicketApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS48S0210000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveDistributeCardActionHandler {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LJI() {
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber;
        Observable<LiveSubscriberJsEvent> observableObserveOn;
        ILiveBrowserService liveBrowserService = Live.getService().getLiveBrowserService();
        if (liveBrowserService != null && (observableRegisterJsEventSubscriber = liveBrowserService.registerJsEventSubscriber("ticket_buy_success")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null) {
            final AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(218);
            Observable<LiveSubscriberJsEvent> observableFilter = observableObserveOn.filter(new Predicate(aFLambdaS380S0000000_22) { // from class: X.0aTU
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS380S0000000_22, "function");
                    this.a = aFLambdaS380S0000000_22;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null) {
                return observableFilter.map(new AFunctionS455S0100000_22(AFLambdaS380S0000000_22.get$arr$(219), 15));
            }
            return null;
        }
        return null;
    }

    public static void LIZ(Uri.Builder builder, HashMap map) {
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("action_type", "click");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public static void LJFF(String str, HashMap map) {
        String queryParameter;
        Uri uriBuild;
        Uri uri = Uri.parse(str);
        if (uri != null) {
            queryParameter = uri.getQueryParameter("url");
        } else {
            queryParameter = null;
        }
        boolean z = false;
        if (queryParameter != null && queryParameter.length() > 0) {
            z = true;
        }
        if (z) {
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
            Intrinsics.checkNotNull(builderBuildUpon);
            LIZ(builderBuildUpon, map);
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            uriBuild = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).appendQueryParameter("url", string).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            for (String str2 : uri.getQueryParameterNames()) {
                if (!TextUtils.equals(str2, "url")) {
                    uriBuild = Uri.parse(uriBuild.toString()).buildUpon().appendQueryParameter(str2, uri.getQueryParameter(str2)).build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                }
            }
        } else {
            Uri.Builder builderBuildUpon2 = uri.buildUpon();
            Intrinsics.checkNotNull(builderBuildUpon2);
            LIZ(builderBuildUpon2, map);
            uriBuild = builderBuildUpon2.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(uriBuild.toString());
    }

    public static Observable LJ(long j, Context context, HashMap params, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String str = (String) params.get("enter_from_merge");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = (String) params.get("enter_method");
        if (str3 != null) {
            str2 = str3;
        }
        if (z) {
            LiveAppointmentApi.LIZ.getClass();
            return C940490aTM.LIZ().cancelOneAppointment(j, 1, null, null, str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(214), 222)).doOnError(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(215), 222));
        }
        LiveAppointmentApi.LIZ.getClass();
        Observable<C941030aUE<Object>> observableMakeOneAppointment = C940490aTM.LIZ().makeOneAppointment(j, 1, null, null, str, str2);
        LiveShareTicketApi.LIZ.getClass();
        Observable<LiveShareTicketResponse> ticketParams = C925510a5C.LIZ().getTicketParams(0L, j);
        final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(87);
        return Observable.zip(observableMakeOneAppointment, ticketParams, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.0aTT
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                this.LIZ = aFLambdaS435S0000000_22;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS109S0100000_22((Function1) new ALambdaS48S0210000_22(context, (Context) z, (boolean) params, (HashMap<String, String>) 8), 222)).doOnError(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(216), 222)).map(new AFunctionS455S0100000_22(AFLambdaS380S0000000_22.get$arr$(217), 15));
    }

    public static void LIZJ(Context context, Episode episode, String enterFromMerge, String enterMethod, HashMap map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LIZLLL(context, episode, enterFromMerge, enterMethod, false, map);
    }

    public static void LIZIZ(Context context, Room room, String enterFromMerge, String enterMethod, HashMap map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (room == null) {
            return;
        }
        C923160a1P c923160a1P = new C923160a1P(context, room);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = enterFromMerge;
        abstractC922680a0d.LJFF = enterMethod;
        Bundle bundle = new Bundle();
        bundle.putString("live.intent.extra.PULL_STREAM_DATA", room.getMultiStreamData());
        bundle.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
        Bundle bundle2 = new Bundle();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    bundle2.putString((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
        c923160a1P.LIZIZ.LJII = bundle;
        C620150ODy.LIZ.LIZJ(c923160a1P);
    }

    public static void LIZLLL(Context context, Episode episode, String str, String str2, boolean z, HashMap map) {
        String str3;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        if (episode == null) {
            return;
        }
        C937500aOX c937500aOX = new C937500aOX(context, episode.id);
        EpisodeVideo episodeVideo = episode.video;
        if (episodeVideo != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
            str3 = episodeVideoModelContainer.json;
        } else {
            str3 = null;
        }
        c937500aOX.LIZJ = str3;
        c937500aOX.LIZLLL = Boolean.valueOf(z);
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", str);
        bundle.putString("enter_method", str2);
        Bundle bundle2 = new Bundle();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    bundle2.putString((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        bundle.putBundle("replay_log_params", bundle2);
        c937500aOX.LJFF = bundle;
        C620150ODy.LIZ.LJIIIIZZ(c937500aOX, bundle);
    }
}
