package kotlin.jvm.internal;

import X.C0LKR;
import X.C1754270vdu;
import android.content.Context;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS0S3310000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public boolean z6;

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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3310000_8 aLambdaS0S3310000_8, Object obj) {
        String uid;
        int iValueOf;
        IMUser iMUser = (IMUser) obj;
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = (Context) aLambdaS0S3310000_8.l3;
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        c0lkr.LIZIZ = uid;
        c0lkr.LIZJ = aLambdaS0S3310000_8.s2;
        c0lkr.LJI = aLambdaS0S3310000_8.s0;
        c0lkr.LJII = aLambdaS0S3310000_8.s1;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        boolean z = aLambdaS0S3310000_8.z6;
        Map map = (Map) aLambdaS0S3310000_8.l4;
        businessExtra.setEnterFromEnum(11);
        businessExtra.setNeedHalfScreen(z);
        int i = 0;
        if (iMUser != null) {
            iValueOf = Integer.valueOf(iMUser.getFollowStatus());
        } else {
            iValueOf = 0;
        }
        businessExtra.setRelationTag(iValueOf);
        if (Intrinsics.areEqual(map.get("enter_chat_enum"), "47")) {
            businessExtra.setEnterFromEnum(47);
        }
        if (StringExtKt.isNotNullOrEmpty((String) map.get("friend_launch_push"))) {
            String str = (String) map.get("friend_launch_push");
            if (str != null) {
                switch (str.hashCode()) {
                    case -841777831:
                        if (str.equals("friend_miss_feed_push")) {
                            i = 6;
                            break;
                        }
                        break;
                    case -677205827:
                        if (str.equals("from_online_flame_push")) {
                            i = 7;
                            break;
                        }
                        break;
                    case -572604968:
                        if (str.equals("friend_interactive_push")) {
                            i = 4;
                            break;
                        }
                        break;
                    case 1772472288:
                        if (str.equals("friend_miss_video_push")) {
                            i = 5;
                            break;
                        }
                        break;
                }
            }
            businessExtra.setScene(i);
        }
        c0lkr.LJIIIIZZ = businessExtra;
        c0lkr.LIZIZ((Map) aLambdaS0S3310000_8.l5);
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3310000_8 aLambdaS0S3310000_8, Object obj) {
        String uid;
        int followStatus;
        IMUser iMUser = (IMUser) obj;
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = (Context) aLambdaS0S3310000_8.l3;
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        c0lkr.LIZIZ = uid;
        c0lkr.LIZJ = aLambdaS0S3310000_8.s2;
        c0lkr.LJI = aLambdaS0S3310000_8.s0;
        c0lkr.LJII = aLambdaS0S3310000_8.s1;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        boolean z = aLambdaS0S3310000_8.z6;
        Map map = (Map) aLambdaS0S3310000_8.l4;
        businessExtra.setEnterFromEnum(46);
        businessExtra.setNeedHalfScreen(z);
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = 0;
        }
        businessExtra.setRelationTag(Integer.valueOf(followStatus));
        businessExtra.setScene(4);
        if (Intrinsics.areEqual(map.get("friend_launch_push"), "from_online_flame_push")) {
            businessExtra.setScene(7);
        }
        c0lkr.LJIIIIZZ = businessExtra;
        c0lkr.LIZIZ((Map) aLambdaS0S3310000_8.l5);
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3310000_8(Context context, Context context2, String str, String str2, String str3, Map<String, String> map, boolean z, Map<String, String> map2) {
        super(1);
        this.$t = map2;
        this.l3 = context;
        this.s2 = context2;
        this.s0 = str;
        this.s1 = str2;
        this.l5 = str3;
        this.z6 = map;
        this.l4 = z;
    }
}
