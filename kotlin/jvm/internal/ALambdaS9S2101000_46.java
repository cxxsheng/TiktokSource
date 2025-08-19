package kotlin.jvm.internal;

import X.C1139710feg;
import X.C1AWD;
import X.C1AWT;
import X.C1AWW;
import X.C1AWX;
import X.C2197561Asp;
import X.InterfaceC2184951AWk;
import android.util.LruCache;
import android.view.animation.RotateAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.incentive_social.sendgold.ui.SendGoldFragment;
import java.lang.ref.SoftReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS9S2101000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S2101000_46 aLambdaS9S2101000_46, Object obj) {
        GuideUseLunaDialogInfoResponse it = (GuideUseLunaDialogInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS9S2101000_46.s0;
        String str2 = aLambdaS9S2101000_46.s1;
        int i = aLambdaS9S2101000_46.i3;
        it.setLunaSongId(str);
        it.setMediaType(str2);
        it.setIncludes(Integer.valueOf(i));
        ((Function1) aLambdaS9S2101000_46.l2).invoke(it);
        if (it.status_code == 0 && (it.getSingleSongInfo() != null || it.getSongInfos() != null || it.getLyricInfo() != null)) {
            C2197561Asp.LIZ = new SoftReference<>(it);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S2101000_46 aLambdaS9S2101000_46, Object obj) {
        String strLIZ;
        String aid;
        String authorUid;
        String aid2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteStruct liteInfoV23;
        SendGoldFragment sendGoldFragment = (SendGoldFragment) aLambdaS9S2101000_46.l2;
        sendGoldFragment.isSuccess = true;
        C1AWT c1awt = (C1AWT) ((C1139710feg) obj).LIZ();
        String aid3 = null;
        if (c1awt != null) {
            strLIZ = c1awt.LIZ();
        } else {
            strLIZ = null;
        }
        sendGoldFragment.mEffectId = sendGoldFragment.parseEffectId(strLIZ);
        RotateAnimation rotateAnimation = ((SendGoldFragment) aLambdaS9S2101000_46.l2).animation;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        LruCache<String, C1AWX> lruCache = C1AWW.LIZ;
        Aweme aweme = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mAweme;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C1AWW.LIZJ(aid);
        Aweme aweme2 = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mAweme;
        if (aweme2 != null && (liteInfoV23 = aweme2.getLiteInfoV2()) != null) {
            liteInfoV23.isLiteVideoInteractionItem = true;
        }
        Aweme aweme3 = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mAweme;
        if (aweme3 != null && (liteInfoV22 = aweme3.getLiteInfoV2()) != null) {
            liteInfoV22.showCoinTab = true;
        }
        Aweme aweme4 = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mAweme;
        if (aweme4 != null && (liteInfoV2 = aweme4.getLiteInfoV2()) != null) {
            liteInfoV2.canDoneLiteVideoInteraction = false;
        }
        SendGoldFragment sendGoldFragment2 = (SendGoldFragment) aLambdaS9S2101000_46.l2;
        String str = sendGoldFragment2.mEventType;
        Aweme aweme5 = sendGoldFragment2.mAweme;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme6 = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mAweme;
        if (aweme6 != null) {
            aid2 = aweme6.getAid();
        } else {
            aid2 = null;
        }
        C1AWD.LJI(((SendGoldFragment) aLambdaS9S2101000_46.l2).isFromTaskPage() ? 1 : 0, str, authorUid, aid2);
        Function0<Unit> function0 = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mSendGoldCallback;
        if (function0 != null) {
            function0.invoke();
        }
        InterfaceC2184951AWk interfaceC2184951AWk = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mGiftPanelCallback;
        if (interfaceC2184951AWk != null) {
            interfaceC2184951AWk.LIZIZ();
        }
        ((SendGoldFragment) aLambdaS9S2101000_46.l2).dismiss();
        String str2 = SendGoldFragment.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGold success, aid=");
        Aweme aweme7 = ((SendGoldFragment) aLambdaS9S2101000_46.l2).mAweme;
        if (aweme7 != null) {
            aid3 = aweme7.getAid();
        }
        sb.append(aid3);
        sb.append(", authorId=");
        sb.append(aLambdaS9S2101000_46.s0);
        sb.append(", toUserId=");
        sb.append(aLambdaS9S2101000_46.s1);
        sb.append(", amountNum=");
        sb.append(((SendGoldFragment) aLambdaS9S2101000_46.l2).curChooseAmount);
        sb.append(", giftType=");
        sb.append(aLambdaS9S2101000_46.i3);
        ALog.i(str2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S2101000_46(SendGoldFragment sendGoldFragment, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = sendGoldFragment;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S2101000_46(Function1 function1, Function1<? super GuideUseLunaDialogInfoResponse, Unit> function12, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = function1;
        this.s0 = function12;
        this.s1 = str;
        this.i3 = str2;
    }
}
