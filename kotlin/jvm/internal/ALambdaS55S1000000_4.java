package kotlin.jvm.internal;

import X.AnonymousClass1106;
import X.C2342908zw;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import com.ss.android.ugc.aweme.plugin.xground.ground.CloudGameInfo;
import com.ss.android.ugc.aweme.plugin.xground.ground.CloudGameInfoResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ALambdaS55S1000000_4 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S1000000_4(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual((String) obj, aLambdaS55S1000000_4.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return aLambdaS55S1000000_4.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        ((HashMap) obj).put("text", aLambdaS55S1000000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(aLambdaS55S1000000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) throws JSONException {
        C2342908zw mobAsync = (C2342908zw) obj;
        Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
        mobAsync.LIZIZ("enter_from", aLambdaS55S1000000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(aLambdaS55S1000000_4.s0, "getSecUid")) {
            return it.getSecUid();
        }
        return it.getUid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        final Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            DuxToast.showText(it, aLambdaS55S1000000_4.s0);
        } else {
            final String str = aLambdaS55S1000000_4.s0;
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.07lM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToast.showText(it, str);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        String str = (String) obj;
        Event event = new Event("studio.RingToneRecordCallback", System.currentTimeMillis(), null);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("requestId", aLambdaS55S1000000_4.s0);
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("filePath", str);
        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
        EventCenter.enqueueEvent(event);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        String uid;
        User author;
        FollowFeed it = (FollowFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(uid, aLambdaS55S1000000_4.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it);
        String str = aLambdaS55S1000000_4.s0;
        Iterator it2 = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if ((next instanceof AnonymousClass1106) && Intrinsics.areEqual(((AnonymousClass1106) next).LIZIZ.getUid(), str)) {
                if (i != -1) {
                    mutableList.remove(i);
                }
            } else {
                i++;
            }
        }
        return mutableList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        String str = aLambdaS55S1000000_4.s0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!Intrinsics.areEqual(obj2, str)) {
                arrayList.add(obj2);
            }
        }
        FriendListFileCache.LIZ(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS55S1000000_4 aLambdaS55S1000000_4, Object obj) {
        String schemeUrl;
        CloudGameInfoResponse it = (CloudGameInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<CloudGameInfo> data = it.getData();
        if (data != null) {
            String str = aLambdaS55S1000000_4.s0;
            for (CloudGameInfo cloudGameInfo : data) {
                if (Intrinsics.areEqual(cloudGameInfo.getId(), str) && (schemeUrl = cloudGameInfo.getSchemeUrl()) != null && schemeUrl.length() != 0) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    return cloudGameInfo.getSchemeUrl();
                }
            }
        }
        throw new IllegalStateException();
    }
}
