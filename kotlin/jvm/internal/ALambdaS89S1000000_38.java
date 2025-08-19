package kotlin.jvm.internal;

import X.C0LW9;
import X.C112U;
import X.C1631820sSP;
import X.C19290610Sf;
import X.C19332810dX;
import X.C19342310f4;
import X.C194777112e;
import X.C556160Lkp;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.LruCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListPayload;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import com.ss.android.ugc.aweme.horizon.music.MusicBeatsFetcher;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS89S1000000_38 extends Lambda implements Function1 {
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
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1000000_38(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) throws SQLException {
        ((SQLiteDatabase) obj).execSQL(aLambdaS89S1000000_38.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        C19332810dX setState = (C19332810dX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C19332810dX.LIZ(setState, aLambdaS89S1000000_38.s0, false, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        RecUserUser it = (RecUserUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getUid(), aLambdaS89S1000000_38.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        C19290610Sf updatePageData = (C19290610Sf) obj;
        Intrinsics.checkNotNullParameter(updatePageData, "$this$updatePageData");
        String str = aLambdaS89S1000000_38.s0;
        if (str == null) {
            str = "";
        }
        updatePageData.getClass();
        updatePageData.LJIIJ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        C556160Lkp.LIZ.LJJJJJ();
        C19342310f4 c19342310f4LIZ = BasicUserService.LIZ.LIZ(aLambdaS89S1000000_38.s0);
        if (c19342310f4LIZ != null) {
            c19342310f4LIZ.LIZ(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        RawFriendListPayload setPayloadState = (RawFriendListPayload) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return setPayloadState.copy(setPayloadState.searchState, setPayloadState.remarkNameUser, aLambdaS89S1000000_38.s0, setPayloadState.followStatusChangedUser, setPayloadState.followerStatusChangedUser, setPayloadState.markFriendStatusChangedUser);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        C112U setFamiliarFriendCount = (C112U) obj;
        Intrinsics.checkNotNullParameter(setFamiliarFriendCount, "$this$setFamiliarFriendCount");
        FriendSearchHint friendSearchHint = setFamiliarFriendCount.LIZ;
        String str = aLambdaS89S1000000_38.s0;
        Intrinsics.checkNotNull(str);
        return C112U.LIZ(setFamiliarFriendCount, FriendSearchHint.LIZ(friendSearchHint, str), null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        C112U setFamiliarFriendCount = (C112U) obj;
        Intrinsics.checkNotNullParameter(setFamiliarFriendCount, "$this$setFamiliarFriendCount");
        return C112U.LIZ(setFamiliarFriendCount, new FriendSearchHint(aLambdaS89S1000000_38.s0, 6), null, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        Object objLIZJ = ((C1631820sSP) obj).LIZJ();
        if (objLIZJ != null) {
            String str = aLambdaS89S1000000_38.s0;
            LruCache<String, C0LW9> lruCache = MusicBeatsFetcher.LIZ;
            MusicBeatsFetcher.LIZ.put(str, objLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        EventMapBuilder mobFloatGuideEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobFloatGuideEvent, "$this$mobFloatGuideEvent");
        mobFloatGuideEvent.appendParam("status", aLambdaS89S1000000_38.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        C19290610Sf updatePageData = (C19290610Sf) obj;
        Intrinsics.checkNotNullParameter(updatePageData, "$this$updatePageData");
        String str = aLambdaS89S1000000_38.s0;
        if (str == null) {
            str = "";
        }
        updatePageData.getClass();
        updatePageData.LJIIJJI = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        List userList = (List) obj;
        Intrinsics.checkNotNullParameter(userList, "userList");
        Iterator it = userList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (TextUtils.equals(((LocalBasicUser) it.next()).getSecUid(), aLambdaS89S1000000_38.s0)) {
                it.remove();
                break;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS89S1000000_38 aLambdaS89S1000000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        List<IMUser> list = reduce.LJIIJ;
        String str = aLambdaS89S1000000_38.s0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!Intrinsics.areEqual(((IMUser) obj2).getUid(), str)) {
                arrayList.add(obj2);
            }
        }
        List<String> list2 = reduce.LJIIIZ;
        String str2 = aLambdaS89S1000000_38.s0;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            if (!Intrinsics.areEqual(obj3, str2)) {
                arrayList2.add(obj3);
            }
        }
        return C194777112e.LIZ(reduce, null, 0L, false, false, false, false, false, false, false, arrayList2, arrayList, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }
}
