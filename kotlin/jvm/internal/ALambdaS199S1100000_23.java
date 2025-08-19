package kotlin.jvm.internal;

import X.C1002490c5M;
import X.C1025110cfq;
import X.InterfaceC1024300ceX;
import X.InterfaceC1024630cf4;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.preload.refactor.CacheVideoMethod;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedCacheBaseManager;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpRelation;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public class ALambdaS199S1100000_23 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadConfigLib: ");
        sb.append(aLambdaS199S1100000_23.s0);
        sb.append(" -> error !!!!!! \n ");
        sb.append((Throwable) aLambdaS199S1100000_23.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadLastLaunchLib: ");
        sb.append(aLambdaS199S1100000_23.s0);
        sb.append(" -> error !!!!!!  \n ");
        sb.append((Throwable) aLambdaS199S1100000_23.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("append response info error: content type = ");
        sb.append(aLambdaS199S1100000_23.s0);
        sb.append(", exception = ");
        sb.append(((Throwable) aLambdaS199S1100000_23.l1).getMessage());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("json recorded2: ");
        sb.append(aLambdaS199S1100000_23.s0);
        sb.append(" for key:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS199S1100000_23.l1).element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        try {
            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
            NLynxShotHelper.LJIIL((Bitmap) aLambdaS199S1100000_23.l1, aLambdaS199S1100000_23.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ut.NLynxShotHelper$findLynxAndScreenshotAndSave$saveFile$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1002490c5M c1002490c5M2 = NLynxShotHelper.LIZ;
            NLynxShotHelper.LJIILJJIL(2, e.getMessage());
        }
        ((Bitmap) aLambdaS199S1100000_23.l1).recycle();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        InterfaceC1024300ceX interfaceC1024300ceXLJII = ((FamiliarFeedCacheBaseManager) aLambdaS199S1100000_23.l1).LJII();
        if (interfaceC1024300ceXLJII != null) {
            interfaceC1024300ceXLJII.LIZIZ(CacheVideoMethod.FROM_VIDEO_CACHE, aLambdaS199S1100000_23.s0);
        }
        InterfaceC1024300ceX interfaceC1024300ceXLJII2 = ((FamiliarFeedCacheBaseManager) aLambdaS199S1100000_23.l1).LJII();
        if (interfaceC1024300ceXLJII2 != null) {
            interfaceC1024300ceXLJII2.LIZIZ(CacheVideoMethod.DOWNLOAD_VIDEO_URL, aLambdaS199S1100000_23.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        List<Member> list = (List) aLambdaS199S1100000_23.l1;
        String str = aLambdaS199S1100000_23.s0;
        for (Member member : list) {
            long uid = member.getUid();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            Intrinsics.checkNotNull(str);
            IMMember iMMember = (IMMember) GroupMemberManager.LJIJJLI().get(GroupMemberManager.LJ(uid, str));
            if (iMMember != null) {
                iMMember.setMember(member);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        List<Member> list = (List) aLambdaS199S1100000_23.l1;
        String str = aLambdaS199S1100000_23.s0;
        for (Member member : list) {
            long uid = member.getUid();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            Intrinsics.checkNotNull(str);
            IMMember iMMember = (IMMember) GroupMemberManager.LJIJJLI().get(GroupMemberManager.LJ(uid, str));
            if (iMMember != null) {
                iMMember.setMember(member);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        Integer numValueOf;
        InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
        Integer numValueOf2 = null;
        if (interfaceC1024630cf4LIZLLL != null) {
            numValueOf = Integer.valueOf(interfaceC1024630cf4LIZLLL.getCurrentPos());
        } else {
            numValueOf = null;
        }
        InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL2 = C1025110cfq.LIZLLL();
        if (interfaceC1024630cf4LIZLLL2 != null) {
            numValueOf2 = Integer.valueOf(interfaceC1024630cf4LIZLLL2.Sm0(aLambdaS199S1100000_23.s0));
        }
        if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            String str = aLambdaS199S1100000_23.s0;
            feedRecallHelper.getClass();
            FeedRecallHelper.LJIIIIZZ(str);
        } else if (numValueOf2 == null || numValueOf2.intValue() != -1) {
            ((FamiliarCompOpRelation) aLambdaS199S1100000_23.l1).LJLJJLL(aLambdaS199S1100000_23.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS199S1100000_23 aLambdaS199S1100000_23) {
        Integer numValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        List<Member> list = (List) aLambdaS199S1100000_23.l1;
        if (list != null) {
            String str = aLambdaS199S1100000_23.s0;
            for (Member member : list) {
                hashSet.add(String.valueOf(member.getUid()));
                long uid = member.getUid();
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                IMMember iMMember = (IMMember) GroupMemberManager.LJIJJLI().get(GroupMemberManager.LJ(uid, str));
                if (iMMember != null) {
                    iMMember.setMember(member);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
        Set<String> setKeySet = GroupMemberManager.LJIJJLI().keySet();
        if (setKeySet != null) {
            String str2 = aLambdaS199S1100000_23.s0;
            for (String str3 : setKeySet) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"_"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2 && TextUtils.equals((CharSequence) listSplit$default.get(0), str2) && !hashSet.contains(listSplit$default.get(1))) {
                    GroupMemberManager groupMemberManager3 = GroupMemberManager.LIZ;
                    IMMember iMMember2 = (IMMember) GroupMemberManager.LJIJJLI().get(str3);
                    if (iMMember2 != null) {
                        iMMember2.setMember(null);
                    }
                }
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update map cost time: ");
        sb.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
        sb.append(",  cost2: ");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb.append(", mGroupMemberMap2.size: ");
        GroupMemberManager groupMemberManager4 = GroupMemberManager.LIZ;
        Set setKeySet2 = GroupMemberManager.LJIJJLI().keySet();
        if (setKeySet2 != null) {
            numValueOf = Integer.valueOf(setKeySet2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S1100000_23(FamiliarFeedCacheBaseManager familiarFeedCacheBaseManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = familiarFeedCacheBaseManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S1100000_23(String str, FamiliarCompOpRelation familiarCompOpRelation, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = familiarCompOpRelation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S1100000_23(String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S1100000_23(String str, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS199S1100000_23(List list, List<? extends Member> list2, String str) {
        super(0);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS199S1100000_23(Bitmap bitmap, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bitmap;
        this.s0 = str;
    }
}
