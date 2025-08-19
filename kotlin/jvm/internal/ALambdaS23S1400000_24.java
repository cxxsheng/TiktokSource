package kotlin.jvm.internal;

import X.C1082370eAC;
import X.C1082520eAR;
import X.C10881047g;
import X.C21629519e6;
import X.C2255431D9m;
import X.InterfaceC550250LbI;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.model.PrivacySettingParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.IMFastChatFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class ALambdaS23S1400000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S1400000_24 aLambdaS23S1400000_24, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((List) aLambdaS23S1400000_24.l4).addAll(it);
        C1082520eAR.LIZ((C1082370eAC) aLambdaS23S1400000_24.l3, "list_null", (Function1) aLambdaS23S1400000_24.l2, (Aweme) aLambdaS23S1400000_24.l1, aLambdaS23S1400000_24.s0, (List) aLambdaS23S1400000_24.l4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S1400000_24 aLambdaS23S1400000_24, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((List) aLambdaS23S1400000_24.l4).addAll(it);
        C1082520eAR.LIZ((C1082370eAC) aLambdaS23S1400000_24.l3, "list_null", (Function1) aLambdaS23S1400000_24.l2, (Aweme) ((Ref.ObjectRef) aLambdaS23S1400000_24.l1).element, aLambdaS23S1400000_24.s0, (List) aLambdaS23S1400000_24.l4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S1400000_24 aLambdaS23S1400000_24, Object obj) {
        List<String> emojiList;
        AwemeEmojiReplyResponse awemeEmojiReplyResponse = (AwemeEmojiReplyResponse) obj;
        ((FriendFeedEmojiBar) aLambdaS23S1400000_24.l4).LIZLLL(true, aLambdaS23S1400000_24.s0, awemeEmojiReplyResponse);
        if (!((Ref.BooleanRef) aLambdaS23S1400000_24.l2).element && IMFastChatKeepShowExp.LIZ() && awemeEmojiReplyResponse != null && (emojiList = awemeEmojiReplyResponse.getEmojiList()) != null && (!emojiList.isEmpty())) {
            Fragment fragment = ((VideoItemParams) aLambdaS23S1400000_24.l3).fragment;
            Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
            IMFastChatFragmentVM iMFastChatFragmentVMLIZ = C10881047g.LIZ(fragment);
            if (iMFastChatFragmentVMLIZ != null) {
                iMFastChatFragmentVMLIZ.bl1((Aweme) aLambdaS23S1400000_24.l1, awemeEmojiReplyResponse);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S1400000_24 aLambdaS23S1400000_24, Object obj) {
        String aid;
        int i;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C2255431D9m.LIZ(new PrivacySettingParam(((Fragment) aLambdaS23S1400000_24.l2).getView(), ((Fragment) aLambdaS23S1400000_24.l2).getFragmentManager(), (Aweme) aLambdaS23S1400000_24.l1, (Aweme) aLambdaS23S1400000_24.l3, aLambdaS23S1400000_24.s0, ((InterfaceC550250LbI) aLambdaS23S1400000_24.l4).D8(), 3, (Fragment) aLambdaS23S1400000_24.l2));
        Aweme aweme = (Aweme) aLambdaS23S1400000_24.l1;
        String eventType = ((InterfaceC550250LbI) aLambdaS23S1400000_24.l4).LJJIL().getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("type", "outside_button");
        if (aweme != null) {
            i = aweme.isMeteor;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_meteormode", i);
        eventMapBuilderNewBuilder.appendParam("enter_method", "published");
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("is_new_story", C21629519e6.LJJJZ(aweme) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.DetailFeedStatistics", "com.ss.android.ugc.aweme.DetailFeedStatistics", "mobPrivateSettingClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1400000_24(Fragment fragment, Aweme aweme, Aweme aweme2, String str, InterfaceC550250LbI interfaceC550250LbI, int i) {
        super(1);
        this.$t = i;
        this.l2 = fragment;
        this.l1 = aweme;
        this.l3 = aweme2;
        this.s0 = str;
        this.l4 = interfaceC550250LbI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S1400000_24(List list, List<IMContact> list2, C1082370eAC c1082370eAC, Function1<? super List<IMContact>, Unit> function1, Ref.ObjectRef<Aweme> objectRef, String str) {
        super(1);
        this.$t = str;
        this.l4 = list;
        this.l3 = list2;
        this.l2 = c1082370eAC;
        this.l1 = function1;
        this.s0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S1400000_24(List list, List<IMContact> list2, C1082370eAC c1082370eAC, Function1<? super List<IMContact>, Unit> function1, Aweme aweme, String str) {
        super(1);
        this.$t = str;
        this.l4 = list;
        this.l3 = list2;
        this.l2 = c1082370eAC;
        this.l1 = function1;
        this.s0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1400000_24(FriendFeedEmojiBar friendFeedEmojiBar, String str, Ref.BooleanRef booleanRef, VideoItemParams videoItemParams, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l4 = friendFeedEmojiBar;
        this.s0 = str;
        this.l2 = booleanRef;
        this.l3 = videoItemParams;
        this.l1 = aweme;
    }
}
