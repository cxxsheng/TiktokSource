package kotlin.jvm.internal;

import X.C113H;
import X.C113I;
import X.C113L;
import X.C113P;
import X.C1384205Nd;
import X.C19343610fH;
import X.C381900ErR;
import X.C382580EsX;
import X.C382600EsZ;
import X.C382900Et3;
import android.os.SystemClock;
import android.widget.EditText;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.api.bean.FetchUserMobileKeyResponse;
import com.ss.android.ugc.aweme.friends.friendlist.FriendsListUtils;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListNewArchRepo;
import com.ss.android.ugc.aweme.friends.friendlist.v2.MutualListRepo;
import com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailMobExtension;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.remark.model.RemarkTipsResponse;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public class ALambdaS62S0100100_38 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S0100100_38 aLambdaS62S0100100_38, Object obj) {
        Throwable th = (Throwable) obj;
        RemarkEditDialogDelegate remarkEditDialogDelegate = (RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0;
        long j = aLambdaS62S0100100_38.j1;
        remarkEditDialogDelegate.getClass();
        RemarkEditDialogDelegate.LJ(j, false);
        RemarkEditDialogDelegate remarkEditDialogDelegate2 = (RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0;
        remarkEditDialogDelegate2.LJIIJJI = false;
        if (remarkEditDialogDelegate2.LJIIL) {
            remarkEditDialogDelegate2.LJFF();
        }
        RemarkEditDialogDelegate remarkEditDialogDelegate3 = (RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS62S0100100_38.j1);
        sb.append(", 请求服务端失败：");
        Intrinsics.checkNotNull(th);
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        String strRelease = StringBuilderCache.release(sb);
        remarkEditDialogDelegate3.getClass();
        RemarkEditDialogDelegate.LIZJ(strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S0100100_38 aLambdaS62S0100100_38, Object obj) {
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        if (Intrinsics.areEqual(c382600EsZ.LIZIZ, C382900Et3.LIZIZ)) {
            FriendListNewArchRepo friendListNewArchRepo = (FriendListNewArchRepo) aLambdaS62S0100100_38.l0;
            long j = aLambdaS62S0100100_38.j1;
            Intrinsics.checkNotNull(c382600EsZ);
            friendListNewArchRepo.getClass();
            C382580EsX.LIZIZ(c382600EsZ, new ALambdaS62S0100100_38(j, friendListNewArchRepo, 4));
            C382580EsX.LIZ(c382600EsZ, new ALambdaS922S0100000_38(friendListNewArchRepo, 474));
        } else {
            FriendListNewArchRepo friendListNewArchRepo2 = (FriendListNewArchRepo) aLambdaS62S0100100_38.l0;
            long j2 = aLambdaS62S0100100_38.j1;
            Intrinsics.checkNotNull(c382600EsZ);
            friendListNewArchRepo2.getClass();
            C382580EsX.LIZIZ(c382600EsZ, new ALambdaS62S0100100_38(j2, friendListNewArchRepo2, 3));
            C382580EsX.LIZ(c382600EsZ, AFLambdaS396S0000000_38.get$arr$(221));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS62S0100100_38 aLambdaS62S0100100_38, Object obj) {
        C381900ErR it = (C381900ErR) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadByCache, success size=");
        sb.append(it.LIZ.size());
        RelationLog.i("friend_list_log", StringBuilderCache.release(sb));
        FriendsListMonitor.LIZJ(it.LIZIZ.size(), it.LIZ.size(), true, SystemClock.elapsedRealtime() - aLambdaS62S0100100_38.j1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadByCache, success size=");
        sb2.append(it.LIZ.size());
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb2));
        if (!it.LIZ.isEmpty()) {
            FriendListNewArchRepo friendListNewArchRepo = (FriendListNewArchRepo) aLambdaS62S0100100_38.l0;
            friendListNewArchRepo.getClass();
            friendListNewArchRepo.LIZJ(new C113I(new C113H(it.LIZ, it.LIZIZ, it.LIZJ, true)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS62S0100100_38 aLambdaS62S0100100_38, Object obj) {
        C381900ErR it = (C381900ErR) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadByApi, success size=");
        sb.append(it.LIZ.size());
        RelationLog.i("friend_list_log", StringBuilderCache.release(sb));
        FriendsListMonitor.LIZJ(it.LIZIZ.size(), it.LIZ.size(), false, SystemClock.elapsedRealtime() - aLambdaS62S0100100_38.j1);
        ((FriendListNewArchRepo) aLambdaS62S0100100_38.l0).getClass();
        C113H c113h = new C113H(it.LIZ, it.LIZIZ, it.LIZJ, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadByApi, success size=");
        sb2.append(it.LIZ.size());
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb2));
        ((FriendListNewArchRepo) aLambdaS62S0100100_38.l0).LIZJ(new C113I(c113h));
        ((FriendListNewArchRepo) aLambdaS62S0100100_38.l0).LIZJ(C113L.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS62S0100100_38 aLambdaS62S0100100_38, Object obj) {
        String str;
        Pair pair = (Pair) obj;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = (RawFamiliarFriendsViewModel) aLambdaS62S0100100_38.l0;
        if (!rawFamiliarFriendsViewModel.K && rawFamiliarFriendsViewModel.D) {
            rawFamiliarFriendsViewModel.K = true;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS62S0100100_38.j1;
            int size = ((List) pair.getFirst()).size();
            ((RawFamiliarFriendsViewModel) aLambdaS62S0100100_38.l0).getClass();
            if (FriendsListUtils.LIZ().isMutualData()) {
                str = "mutual_follow";
            } else {
                str = "old_friend";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("count", size);
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("data_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friends_list_data_first_frame_monitor_android", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "monitorFriendsListFirstFrame", "(IJLjava/lang/String;)V", "0");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS62S0100100_38 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r5
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r2 = "duration"
            long r0 = r4.j1
            r5.appendParam(r2, r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailMobExtension r0 = (com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailMobExtension) r0
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r0.getDetailFeedContext()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam r0 = (com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam) r0
            com.ss.android.ugc.aweme.rv.ICategory r3 = r0.getCategory()
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.inspire.model.InspireCategory
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.inspire.model.InspireCategory r3 = (com.ss.android.ugc.aweme.inspire.model.InspireCategory) r3
            if (r3 == 0) goto L2e
            java.lang.String r1 = r3.getName()
            if (r1 != 0) goto L30
        L2e:
            java.lang.String r1 = ""
        L30:
            java.lang.String r0 = "category_name"
            r5.appendParam(r0, r1)
            r2 = -1
            if (r3 == 0) goto L74
            int r1 = r3.getId()
        L3c:
            java.lang.String r0 = "category_id"
            r5.appendParam(r0, r1)
            java.lang.String r1 = "content"
            java.lang.String r0 = "feed"
            r5.appendParam(r1, r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailMobExtension r0 = (com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailMobExtension) r0
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r0.getDetailFeedContext()
            com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext r0 = r0.dataContext()
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent r0 = r0.currentData()
            if (r0 == 0) goto L66
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L66
            int r2 = r0.size()
        L66:
            java.lang.String r0 = "count"
            r5.appendParam(r0, r2)
            java.lang.String r1 = "type"
            r0 = 0
            r5.appendParam(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L74:
            r1 = -1
            goto L3c
        L76:
            r3 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS62S0100100_38.invoke$7(kotlin.jvm.internal.ALambdaS62S0100100_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS62S0100100_38 aLambdaS62S0100100_38, Object obj) {
        int size;
        List<? extends User> list;
        List<String> list2;
        int size2;
        List<? extends User> list3;
        List<String> list4;
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        int size3 = 0;
        if (Intrinsics.areEqual(c382600EsZ.LIZIZ, C382900Et3.LIZIZ)) {
            MutualListRepo mutualListRepo = (MutualListRepo) aLambdaS62S0100100_38.l0;
            long j = aLambdaS62S0100100_38.j1;
            Intrinsics.checkNotNull(c382600EsZ);
            mutualListRepo.getClass();
            C382580EsX.LIZIZ(c382600EsZ, new ALambdaS922S0100000_38(mutualListRepo, 480));
            C382580EsX.LIZ(c382600EsZ, new ALambdaS922S0100000_38(mutualListRepo, 481));
            C381900ErR c381900ErR = (C381900ErR) c382600EsZ.LIZIZ();
            if (c381900ErR != null && (list4 = c381900ErR.LIZIZ) != null) {
                size2 = list4.size();
            } else {
                size2 = 0;
            }
            C381900ErR c381900ErR2 = (C381900ErR) c382600EsZ.LIZIZ();
            if (c381900ErR2 != null && (list3 = c381900ErR2.LIZ) != null) {
                size3 = list3.size();
            }
            FriendsListMonitor.LIZLLL(new C113P(SystemClock.elapsedRealtime() - j, size2, "mutual_follow", size3, true, false, c382600EsZ.LIZJ()));
        } else {
            MutualListRepo mutualListRepo2 = (MutualListRepo) aLambdaS62S0100100_38.l0;
            long j2 = aLambdaS62S0100100_38.j1;
            Intrinsics.checkNotNull(c382600EsZ);
            mutualListRepo2.getClass();
            C382580EsX.LIZIZ(c382600EsZ, new ALambdaS922S0100000_38(mutualListRepo2, 479));
            C382580EsX.LIZ(c382600EsZ, AFLambdaS396S0000000_38.get$arr$(224));
            C381900ErR c381900ErR3 = (C381900ErR) c382600EsZ.LIZIZ();
            if (c381900ErR3 != null && (list2 = c381900ErR3.LIZIZ) != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            C381900ErR c381900ErR4 = (C381900ErR) c382600EsZ.LIZIZ();
            if (c381900ErR4 != null && (list = c381900ErR4.LIZ) != null) {
                size3 = list.size();
            }
            FriendsListMonitor.LIZLLL(new C113P(SystemClock.elapsedRealtime() - j2, size, "mutual_follow", size3, true, true, c382600EsZ.LIZJ()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0100100_38 aLambdaS62S0100100_38, Object obj) {
        DuxAlertDialog duxAlertDialog;
        EditText editTextLIZ;
        String mkey;
        BaseResponse baseResponse = (BaseResponse) obj;
        RemarkEditDialogDelegate remarkEditDialogDelegate = (RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0;
        long j = aLambdaS62S0100100_38.j1;
        remarkEditDialogDelegate.getClass();
        RemarkEditDialogDelegate.LJ(j, true);
        ((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJIIJJI = false;
        if (baseResponse instanceof RemarkTipsResponse) {
            RemarkTipsResponse remarkTipsResponse = (RemarkTipsResponse) baseResponse;
            String mkey2 = remarkTipsResponse.getMkey();
            if (mkey2 != null && (!StringsKt__StringsKt.isBlank(mkey2))) {
                ((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJI = C19343610fH.LIZIZ.LJIILJJIL().LIZIZ(mkey2);
            }
            String strLJJLIIIJLJLI = remarkTipsResponse.LJJLIIIJLJLI();
            if (strLJJLIIIJLJLI != null && (!StringsKt__StringsKt.isBlank(strLJJLIIIJLJLI))) {
                ((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJII = strLJJLIIIJLJLI;
            }
            String strLJJLIIIJLLLLLLLZ = remarkTipsResponse.LJJLIIIJLLLLLLLZ();
            if (strLJJLIIIJLLLLLLLZ != null && (!StringsKt__StringsKt.isBlank(strLJJLIIIJLLLLLLLZ))) {
                ((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJIIIIZZ = strLJJLIIIJLLLLLLLZ;
            }
        }
        if ((baseResponse instanceof FetchUserMobileKeyResponse) && (mkey = ((FetchUserMobileKeyResponse) baseResponse).getMkey()) != null && (true ^ StringsKt__StringsKt.isBlank(mkey))) {
            ((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJI = C19343610fH.LIZIZ.LJIILJJIL().LIZIZ(mkey);
        }
        RemarkEditDialogDelegate remarkEditDialogDelegate2 = (RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0;
        remarkEditDialogDelegate2.LIZIZ();
        C1384205Nd c1384205Nd = remarkEditDialogDelegate2.LIZLLL;
        if (c1384205Nd != null && (editTextLIZ = RemarkEditDialogDelegate.LIZ(c1384205Nd)) != null) {
            editTextLIZ.setText(remarkEditDialogDelegate2.LJ);
            editTextLIZ.setSelection(editTextLIZ.length());
        }
        remarkEditDialogDelegate2.LJI();
        if (StringUtilsKt.isNonNullOrEmpty(remarkEditDialogDelegate2.LJIIIZ) && (duxAlertDialog = remarkEditDialogDelegate2.LIZJ) != null) {
            String str = remarkEditDialogDelegate2.LJIIIZ;
            if (str == null) {
                str = "";
            }
            duxAlertDialog.setMessage(str, false);
        }
        RemarkEditDialogDelegate remarkEditDialogDelegate3 = (RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0;
        if (remarkEditDialogDelegate3.LJIIL) {
            remarkEditDialogDelegate3.LJFF();
        }
        RemarkEditDialogDelegate remarkEditDialogDelegate4 = (RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS62S0100100_38.j1);
        sb.append(", 请求服务端成功，通讯录名称: ");
        sb.append(((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJI);
        sb.append(", 附言: ");
        sb.append(((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJII);
        sb.append(", 朋友申请: ");
        sb.append(((RemarkEditDialogDelegate) aLambdaS62S0100100_38.l0).LJIIIIZZ);
        String strRelease = StringBuilderCache.release(sb);
        remarkEditDialogDelegate4.getClass();
        RemarkEditDialogDelegate.LIZJ(strRelease);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0100100_38(long j, FriendListNewArchRepo friendListNewArchRepo, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = friendListNewArchRepo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0100100_38(long j, RecordInspireDetailMobExtension recordInspireDetailMobExtension, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = recordInspireDetailMobExtension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0100100_38(RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = rawFamiliarFriendsViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0100100_38(FriendListNewArchRepo friendListNewArchRepo, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = friendListNewArchRepo;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0100100_38(MutualListRepo mutualListRepo, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = mutualListRepo;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0100100_38(RemarkEditDialogDelegate remarkEditDialogDelegate, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = remarkEditDialogDelegate;
        this.j1 = j;
    }
}
