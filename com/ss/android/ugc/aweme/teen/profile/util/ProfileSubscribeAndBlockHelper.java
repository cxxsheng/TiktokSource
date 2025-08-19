package com.ss.android.ugc.aweme.teen.profile.util;

import X.AnonymousClass0871;
import X.AnonymousClass0873;
import X.C08SM;
import X.C0VSS;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1309060k3p;
import X.C1309070k3q;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1972707hK;
import Y.AConsumerS92S0100000_4;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1110000_4;
import kotlin.jvm.internal.ALambdaS18S2300000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ProfileSubscribeAndBlockHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(final User user, final String str) {
        Intrinsics.checkNotNullParameter(user, "user");
        final boolean z = !ModelExtKt.LJII(user);
        final boolean zLJIIIZ = ModelExtKt.LJIIIZ(user);
        String uid = user.getUid();
        String secUid = user.getSecUid();
        Consumer consumer = new Consumer() { // from class: X.08mT
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String str2;
                if (((BaseResponse) obj).status_code == 0) {
                    String uid2 = user.getUid();
                    if (uid2 == null) {
                        uid2 = "";
                    }
                    if (z) {
                        str2 = "block";
                    } else {
                        str2 = "unblock";
                    }
                    C1298460jmj.LIZ.onEvent("teen_block_finish", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "profile_more"), TuplesKt.to("action_type", str2), TuplesKt.to("author_id", uid2)));
                    if (z) {
                        DmtToast.makeNeutralToast(UiExtKt.LJI(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11896e)).show();
                        if (zLJIIIZ) {
                            C1309060k3p.LIZ.getClass();
                            C1309070k3q.LIZIZ(false);
                            return;
                        }
                        return;
                    }
                    String str3 = str;
                    if (str3 == null) {
                        return;
                    }
                    DmtToast.makeNeutralToast(UiExtKt.LJI(), str3).show();
                }
            }
        };
        AnonymousClass0871<T> anonymousClass0871 = new Consumer() { // from class: X.0871
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DmtToast.makeNeutralToast(UiExtKt.LJI(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            }
        };
        if (uid != null && secUid != null) {
            TeenProfileApi.LIZ.getClass();
            TeenProfileApi.Companion.LIZ().blockAuthor(secUid, z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS10S1110000_4(consumer, (Consumer<BaseResponse>) uid, (String) z, true), 48), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(anonymousClass0871, (Consumer<Throwable>) 738), 48));
        }
    }

    public static Disposable LJ(final String str, String str2, final boolean z, HashMap mobMap, final AConsumerS99S0100000_12 onNext, AConsumerS99S0100000_12 onError) {
        String str3;
        int i;
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (str != null && str2 != null) {
            if (z) {
                str3 = "follow";
            } else {
                str3 = "follow_cancel";
            }
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) mobMap);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent(str3, mapBuilder);
            final C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
            if (z) {
                i = 5;
            } else {
                i = 6;
            }
            c1311310k7SLIZJ.LIZLLL = i;
            c1311310k7SLIZJ.LJFF = 3;
            c1311310k7SLIZJ.LJI = str;
            TeenProfileApi.LIZ.getClass();
            return TeenProfileApi.Companion.LIZ().subscribeAuthor(str2, z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.teen.profile.util.ProfileSubscribeAndBlockHelper$subscribeUser$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    String str4;
                    BaseResponse baseResponse2 = baseResponse;
                    onNext.accept(baseResponse2);
                    int i2 = 1;
                    if (baseResponse2 != null && baseResponse2.status_code == 0) {
                        C1309070k3q c1309070k3q = C1309060k3p.LIZ;
                        boolean z2 = z;
                        c1309070k3q.getClass();
                        C1309070k3q.LIZIZ(z2);
                        EventBusWrapper.post(new SubscribeAndBlockEvent(str, z, false, "teen_other_follow_button"));
                        C1311300k7R.LIZIZ(c1311310k7SLIZJ.LIZ);
                    } else {
                        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                            i2 = 2;
                        }
                        String str5 = c1311310k7SLIZJ.LIZ;
                        Integer numValueOf = Integer.valueOf(i2);
                        if (baseResponse2 != null) {
                            str4 = baseResponse2.status_msg;
                        } else {
                            str4 = null;
                        }
                        C1311300k7R.LIZ(numValueOf, str5, str4);
                    }
                    return Unit.INSTANCE;
                }
            }, 48), new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4((Consumer) onError, (Consumer<Throwable>) c1311310k7SLIZJ, (C1311310k7S) 116), 48));
        }
        return null;
    }

    public static void LIZ(Context context, String enterMethod, Aweme aweme, User user, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(user, "user");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "others_homepage"), TuplesKt.to("enter_method", enterMethod));
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (!c1305620jyH.hasLogin()) {
            String strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118969);
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", strLJIILJJIL);
            c0vss.LIZ.putString("impr_id", user.getRequestId());
            c0vss.LIZ.putString("log_pb", C1972707hK.LIZ.LJFF(user.getRequestId()));
            c1305620jyH.showLogin(context, "others_homepage", "click_follow", c0vss.LIZ, new ALambdaS18S2300000_4(aweme, (Aweme) user, (User) mapHashMapOf, (HashMap<String, String>) str, str2, (String) 1));
            return;
        }
        LIZLLL(aweme, user, mapHashMapOf, str, new AnonymousClass0873(str2), C08SM.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.disposables.Disposable LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.profile.model.User r11, java.util.HashMap r12, final java.lang.String r13, final io.reactivex.functions.Consumer r14, io.reactivex.functions.Consumer r15) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.util.ProfileSubscribeAndBlockHelper.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User, java.util.HashMap, java.lang.String, io.reactivex.functions.Consumer, io.reactivex.functions.Consumer):io.reactivex.disposables.Disposable");
    }
}
