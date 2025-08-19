package kotlin.jvm.internal;

import X.AnonymousClass0905;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ALambdaS3S2101000_4 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2101000_4 aLambdaS3S2101000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS3S2101000_4.l2);
        creativeMobEvent.appendParam("primary_category_name", aLambdaS3S2101000_4.s0);
        creativeMobEvent.appendParam("secondary_category_num", aLambdaS3S2101000_4.s1);
        creativeMobEvent.appendParam("secondary_category_display_sequence", aLambdaS3S2101000_4.i3);
        AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, (AvAlbumModel) aLambdaS3S2101000_4.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2101000_4 aLambdaS3S2101000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS3S2101000_4.l2);
        creativeMobEvent.appendParam("primary_category_name", aLambdaS3S2101000_4.s0);
        creativeMobEvent.appendParam("secondary_category_num", aLambdaS3S2101000_4.s1);
        creativeMobEvent.appendParam("secondary_category_display_sequence", aLambdaS3S2101000_4.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2101000_4 aLambdaS3S2101000_4, Object obj) throws JSONException {
        String aid;
        String uid;
        Integer num;
        User author;
        AnonymousClass0905 mob = (AnonymousClass0905) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.LIZIZ("enter_from", aLambdaS3S2101000_4.s0);
        Aweme aweme = (Aweme) aLambdaS3S2101000_4.l2;
        Object objValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mob.LIZIZ("group_id", aid);
        Aweme aweme2 = (Aweme) aLambdaS3S2101000_4.l2;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        mob.LIZIZ("author_id", uid);
        mob.LIZIZ("enter_method", aLambdaS3S2101000_4.s1);
        Aweme aweme3 = (Aweme) aLambdaS3S2101000_4.l2;
        if (aweme3 != null && (num = aweme3.duration) != null) {
            objValueOf = Integer.valueOf(num.intValue() / 1000);
        }
        mob.LIZ(objValueOf, "item_duration");
        mob.LIZ(Integer.valueOf(PadCommonServiceImpl.LIZJ().isInPadLandscapeMode() ? 1 : 0), "is_pad_landscape");
        mob.LIZ(Integer.valueOf(aLambdaS3S2101000_4.i3), "is_pause");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2101000_4(String str, Aweme aweme, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l2 = aweme;
        this.s1 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2101000_4(AvAlbumModel avAlbumModel, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = avAlbumModel;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i;
    }
}
