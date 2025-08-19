package kotlin.jvm.internal;

import X.C1139710feg;
import X.C1AWD;
import X.C1AWT;
import X.C1AWW;
import X.C1AWX;
import X.C777450UUy;
import X.InterfaceC2184951AWk;
import android.util.LruCache;
import android.view.animation.RotateAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.miniluna.idl.user.GetMySubscriptionsResponse;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresherV1;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.incentive_social.sendgold.ui.CustomSendGoldFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS55S2100000_46 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S2100000_46 aLambdaS55S2100000_46, Object obj) {
        GetMySubscriptionsResponse getMySubscriptionsResponse = (GetMySubscriptionsResponse) obj;
        if (Intrinsics.areEqual(aLambdaS55S2100000_46.s1, ((VipRefresherV1) aLambdaS55S2100000_46.l2).LJIILL())) {
            VipRefresherV1 vipRefresherV1 = (VipRefresherV1) aLambdaS55S2100000_46.l2;
            Intrinsics.checkNotNull(getMySubscriptionsResponse);
            vipRefresherV1.LJIJI(getMySubscriptionsResponse);
        }
        C777450UUy c777450UUyLJJLIIIJLJLI = getMySubscriptionsResponse.LJJLIIIJLJLI();
        if (c777450UUyLJJLIIIJLJLI != null) {
            MusicKVUtils.LJFF(c777450UUyLJJLIIIJLJLI, aLambdaS55S2100000_46.s0);
        }
        EventBusWrapper.post(new Object() { // from class: X.1AlZ
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S2100000_46 aLambdaS55S2100000_46, Object obj) {
        String strLIZ;
        String aid;
        String authorUid;
        String aid2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteStruct liteInfoV23;
        CustomSendGoldFragment customSendGoldFragment = (CustomSendGoldFragment) aLambdaS55S2100000_46.l2;
        customSendGoldFragment.isSuccess = true;
        C1AWT c1awt = (C1AWT) ((C1139710feg) obj).LIZ();
        String aid3 = null;
        if (c1awt != null) {
            strLIZ = c1awt.LIZ();
        } else {
            strLIZ = null;
        }
        customSendGoldFragment.mEffectId = customSendGoldFragment.parseEffectId(strLIZ);
        RotateAnimation rotateAnimation = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).animation;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        LruCache<String, C1AWX> lruCache = C1AWW.LIZ;
        Aweme aweme = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mAweme;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C1AWW.LIZJ(aid);
        Aweme aweme2 = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mAweme;
        if (aweme2 != null && (liteInfoV23 = aweme2.getLiteInfoV2()) != null) {
            liteInfoV23.isLiteVideoInteractionItem = true;
        }
        Aweme aweme3 = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mAweme;
        if (aweme3 != null && (liteInfoV22 = aweme3.getLiteInfoV2()) != null) {
            liteInfoV22.showCoinTab = true;
        }
        Aweme aweme4 = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mAweme;
        if (aweme4 != null && (liteInfoV2 = aweme4.getLiteInfoV2()) != null) {
            liteInfoV2.canDoneLiteVideoInteraction = false;
        }
        CustomSendGoldFragment customSendGoldFragment2 = (CustomSendGoldFragment) aLambdaS55S2100000_46.l2;
        String str = customSendGoldFragment2.mEventType;
        Aweme aweme5 = customSendGoldFragment2.mAweme;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme6 = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mAweme;
        if (aweme6 != null) {
            aid2 = aweme6.getAid();
        } else {
            aid2 = null;
        }
        C1AWD.LJI(((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).isFromTaskPage() ? 1 : 0, str, authorUid, aid2);
        ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).hideSoftInput();
        ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).dismiss();
        Function0<Unit> function0 = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mSendGoldCallback;
        if (function0 != null) {
            function0.invoke();
        }
        InterfaceC2184951AWk interfaceC2184951AWk = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mGiftPanelCallback;
        if (interfaceC2184951AWk != null) {
            interfaceC2184951AWk.LIZIZ();
        }
        String str2 = CustomSendGoldFragment.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customSendGold success, aid=");
        Aweme aweme7 = ((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).mAweme;
        if (aweme7 != null) {
            aid3 = aweme7.getAid();
        }
        sb.append(aid3);
        sb.append(", authorId=");
        sb.append(aLambdaS55S2100000_46.s0);
        sb.append(", toUserId=");
        sb.append(aLambdaS55S2100000_46.s1);
        sb.append(", amountNum=");
        sb.append(((CustomSendGoldFragment) aLambdaS55S2100000_46.l2).curAmount);
        ALog.i(str2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S2100000_46(String str, VipRefresherV1 vipRefresherV1, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = vipRefresherV1;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S2100000_46(CustomSendGoldFragment customSendGoldFragment, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = customSendGoldFragment;
        this.s0 = str;
        this.s1 = str2;
    }
}
