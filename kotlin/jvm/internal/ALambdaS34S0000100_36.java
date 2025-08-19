package kotlin.jvm.internal;

import X.C1750190vXK;
import X.C1820720xN5;
import X.C1847250y3s;
import X.C1854740yFx;
import X.C1855030yGQ;
import X.C1855070yGU;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveListViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.model.FollowBothUserItem;
import com.ss.android.ugc.aweme.im.sdk.group.model.FollowBothUserModel;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS34S0000100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0000100_36(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        boolean z;
        if (((C1820720xN5) obj).LIZ == aLambdaS34S0000100_36.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855070yGU.LIZIZ.LIZIZ().LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 1), false);
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 32), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("approveIncentive error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveChatPrivateInviteViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 35), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("approveIncentive error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveChatGroupInviteViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 38), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("approveIncentive error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveChatGroupReceiveViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 41), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("approveIncentive error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveChatPrivateInviteViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("private_invite_send", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 3), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend sendPrivateInvite error, error=");
        sb.append(th.getMessage());
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("private_invite_send", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 18), false);
        int i = IncentiveListViewHolder.f10635t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPrivateInvite error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveListViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 23), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("approveIncentive error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveTopbarLogic", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 26), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("approveIncentive error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveChatGroupInviteViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 29), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("approveIncentive error, error=");
        sb.append(th.getMessage());
        IMLog.i("IncentiveChatGroupReceiveViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        C1854740yFx c1854740yFx = (C1854740yFx) obj;
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        c1855070yGU.LIZIZ().LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1854740yFx, aLambdaS34S0000100_36.j0, 0), true);
        Integer num = c1854740yFx.LIZ;
        if (num != null && num.intValue() == 0) {
            c1855070yGU.LJIIIIZZ().LJJIIZ(false, c1854740yFx.LIZ(), c1854740yFx.LJFF(), c1854740yFx.LIZIZ(), c1854740yFx.LIZJ(), c1854740yFx.LIZLLL());
        } else {
            String strLJ = c1854740yFx.LJ();
            if (strLJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJ);
                IMLog.i("IncentiveChatGroupReceiveViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        IMIncentiveChatInvitePanelServiceImpl.LJIIIIZZ = true;
        C1855070yGU.LIZIZ.LIZIZ().LIZ("group_invite_send", null, new ALambdaS60S0100100_36(aLambdaS34S0000100_36.j0, th, 10), false);
        C1847250y3s.LJ(-1, null, "token", "group", "send_invite", th.getMessage());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send group invite fail, error=");
        sb.append(th.getMessage());
        IMLog.e("IncentiveChatService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        FollowBothUserModel followBothUserModel = (FollowBothUserModel) obj;
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().saveSingleChatFetchFollowBothTime(String.valueOf(aLambdaS34S0000100_36.j0), System.currentTimeMillis());
        if (followBothUserModel.LJJLIIIJLJLI() != null) {
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            String strValueOf = String.valueOf(aLambdaS34S0000100_36.j0);
            ArrayList<FollowBothUserItem> arrayListLJJLIIIJLJLI = followBothUserModel.LJJLIIIJLJLI();
            Intrinsics.checkNotNull(arrayListLJJLIIIJLJLI);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIIJLJLI, 10));
            Iterator<FollowBothUserItem> it = arrayListLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                String secUid = it.next().getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                arrayList.add(secUid);
            }
            String json = GsonUtil.toJson(arrayList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            iMKevaConfigLIZ.saveSingleChatBothFollowUids(strValueOf, json);
        }
        if (followBothUserModel.LJJLIIIJLLLLLLLZ() != null) {
            Long lLJJLIIIJLLLLLLLZ = followBothUserModel.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNull(lLJJLIIIJLLLLLLLZ);
            if (lLJJLIIIJLLLLLLLZ.longValue() > 0) {
                IMKevaConfig.Companion.getClass();
                IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
                String strValueOf2 = String.valueOf(aLambdaS34S0000100_36.j0);
                Long lLJJLIIIJLLLLLLLZ2 = followBothUserModel.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNull(lLJJLIIIJLLLLLLLZ2);
                iMKevaConfigLIZ2.saveSingleChatFetchFollowBothInterval(strValueOf2, lLJJLIIIJLLLLLLLZ2.longValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S0000100_36 aLambdaS34S0000100_36, Object obj) {
        FollowBothUserModel followBothUserModel = (FollowBothUserModel) obj;
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().saveSingleChatFetchFollowBothTime(String.valueOf(aLambdaS34S0000100_36.j0), System.currentTimeMillis());
        if (followBothUserModel.LJJLIIIJLJLI() != null) {
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            String strValueOf = String.valueOf(aLambdaS34S0000100_36.j0);
            ArrayList<FollowBothUserItem> arrayListLJJLIIIJLJLI = followBothUserModel.LJJLIIIJLJLI();
            Intrinsics.checkNotNull(arrayListLJJLIIIJLJLI);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIIJLJLI, 10));
            Iterator<FollowBothUserItem> it = arrayListLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                String secUid = it.next().getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                arrayList.add(secUid);
            }
            String json = GsonUtil.toJson(arrayList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            iMKevaConfigLIZ.saveSingleChatBothFollowUids(strValueOf, json);
        }
        if (followBothUserModel.LJJLIIIJLLLLLLLZ() != null) {
            Long lLJJLIIIJLLLLLLLZ = followBothUserModel.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNull(lLJJLIIIJLLLLLLLZ);
            if (lLJJLIIIJLLLLLLLZ.longValue() > 0) {
                IMKevaConfig.Companion.getClass();
                IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
                String strValueOf2 = String.valueOf(aLambdaS34S0000100_36.j0);
                Long lLJJLIIIJLLLLLLLZ2 = followBothUserModel.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNull(lLJJLIIIJLLLLLLLZ2);
                iMKevaConfigLIZ2.saveSingleChatFetchFollowBothInterval(strValueOf2, lLJJLIIIJLLLLLLLZ2.longValue());
            }
        }
        return Unit.INSTANCE;
    }
}
