package kotlin.jvm.internal;

import X.C1389190m94;
import X.C1713006gX;
import X.C1972707hK;
import X.C288390BBy;
import X.C882420Ycn;
import Y.AConsumerS90S0100000_2;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.relateinsert.RelateLiveInsertPresenter;
import com.bytedance.android.livesdk.live.api.FeedInnerInterposeApi;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.FeedInterposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS29S2100000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S2100000_2 aLambdaS29S2100000_2, Object obj) {
        HashMap<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C1389190m94 viewModel = ((PaymentSettingKeyboardFragment) aLambdaS29S2100000_2.l2).getViewModel();
        if (viewModel != null && (map = viewModel.j) != null) {
            creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        creativeMobEvent.appendParam("page_name", aLambdaS29S2100000_2.s1);
        creativeMobEvent.appendParam("content_type", aLambdaS29S2100000_2.s0);
        creativeMobEvent.appendParam("button_name", "finish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S2100000_2 aLambdaS29S2100000_2, Object obj) {
        String aid;
        String authorUid;
        EventMapBuilder mobAsync = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
        mobAsync.appendParam("enter_from", aLambdaS29S2100000_2.s1);
        Aweme aweme = (Aweme) aLambdaS29S2100000_2.l2;
        String requestId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mobAsync.appendParam("group_id", aid);
        Aweme aweme2 = (Aweme) aLambdaS29S2100000_2.l2;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        mobAsync.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = (Aweme) aLambdaS29S2100000_2.l2;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        }
        mobAsync.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        mobAsync.appendParam("btn_type", aLambdaS29S2100000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S2100000_2 aLambdaS29S2100000_2, Object obj) {
        long roomId;
        Observable<C288390BBy<FeedInterposeData, Extra>> observableSubscribeOn;
        Observable<C288390BBy<FeedInterposeData, Extra>> observableObserveOn;
        RelateLiveInsertPresenter relateLiveInsertPresenter = (RelateLiveInsertPresenter) aLambdaS29S2100000_2.l2;
        String enterFromMerge = aLambdaS29S2100000_2.s0;
        String enterMethod = aLambdaS29S2100000_2.s1;
        relateLiveInsertPresenter.getClass();
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ALogger.d("RelateLiveInsertPresenter_", "startFetchRoom");
        Disposable disposable = relateLiveInsertPresenter.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = null;
        relateLiveInsertPresenter.LJ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(enterFromMerge);
        sb.append('-');
        sb.append(enterMethod);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(enterFromMerge);
        sb2.append('_');
        sb2.append(enterMethod);
        String strRelease2 = StringBuilderCache.release(sb2);
        long j = relateLiveInsertPresenter.LIZIZ.getLong("live.intent.extra.ROOM_ID", 0L);
        String uidStrFromBundle = UserIdCompat.Companion.readUidStrFromBundle(relateLiveInsertPresenter.LIZIZ, "anchor_id", "0");
        boolean zLIZ = PadConfigUtils.LIZ();
        boolean zLJIIL = OrientationUtils.LJIIL();
        C1713006gX.LIZLLL().getClass();
        FeedInnerInterposeApi feedInnerInterposeApi = (FeedInnerInterposeApi) LiveClient.get().getService(FeedInnerInterposeApi.class);
        if (feedInnerInterposeApi != null) {
            Room room = relateLiveInsertPresenter.LJI;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            Observable<C288390BBy<FeedInterposeData, Extra>> observableFeedInnerInterpose = feedInnerInterposeApi.feedInnerInterpose(1L, strRelease2, 1L, "loadmore", roomId, 1L, j, uidStrFromBundle, strRelease, zLIZ, zLJIIL);
            if (observableFeedInnerInterpose != null && (observableSubscribeOn = observableFeedInnerInterpose.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(relateLiveInsertPresenter, 75), 48), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(45), 48));
            }
        }
        relateLiveInsertPresenter.LJ = disposableSubscribe;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2100000_2(PaymentSettingKeyboardFragment paymentSettingKeyboardFragment, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = paymentSettingKeyboardFragment;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2100000_2(String str, Aweme aweme, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = aweme;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2100000_2(RelateLiveInsertPresenter relateLiveInsertPresenter, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = relateLiveInsertPresenter;
        this.s0 = str;
        this.s1 = str2;
    }
}
