package kotlin.jvm.internal;

import X.AnonymousClass0944;
import X.C092P;
import X.C2310708uk;
import X.C2342908zw;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodeAutoPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.SVLandscapePageCastDataPresenter;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ALambdaS30S2100000_4 extends Lambda implements Function1 {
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
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S2100000_4 aLambdaS30S2100000_4, Object obj) {
        AnonymousClass0944 info = (AnonymousClass0944) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        C092P.LIZ(aLambdaS30S2100000_4.s0, info);
        ((OEpisodeAutoPlayPresenter) aLambdaS30S2100000_4.l2).LLLIILIL(aLambdaS30S2100000_4.s1, info.b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S2100000_4 aLambdaS30S2100000_4, Object obj) {
        AnonymousClass0944 info = (AnonymousClass0944) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        C092P.LIZ(aLambdaS30S2100000_4.s0, info);
        ((OLandscapeCastIconPresenter.LongVideoCastPlayerListener) aLambdaS30S2100000_4.l2).LIZ(aLambdaS30S2100000_4.s1, info.b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS30S2100000_4 aLambdaS30S2100000_4, Object obj) {
        AnonymousClass0944 info = (AnonymousClass0944) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        C092P.LIZ(aLambdaS30S2100000_4.s0, info);
        ((C2310708uk) aLambdaS30S2100000_4.l2).LLLIILIL(aLambdaS30S2100000_4.s1, info.b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS30S2100000_4 aLambdaS30S2100000_4, Object obj) {
        AnonymousClass0944 info = (AnonymousClass0944) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        C092P.LIZ(aLambdaS30S2100000_4.s0, info);
        ((SVLandscapePageCastDataPresenter) aLambdaS30S2100000_4.l2).f0(aLambdaS30S2100000_4.s1, info.b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S2100000_4 aLambdaS30S2100000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS30S2100000_4.l2);
        creativeMobEvent.appendParam("search_word", aLambdaS30S2100000_4.s1);
        creativeMobEvent.appendParam("search_click_method", aLambdaS30S2100000_4.s0);
        AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, (AvAlbumModel) aLambdaS30S2100000_4.l2);
        if (ArraysKt___ArraysKt.contains(AvAlbumMobUtilsKt.LIZ, aLambdaS30S2100000_4.s0)) {
            creativeMobEvent.appendParam("enter_from", "recommend_related_picture");
            creativeMobEvent.appendParam("enter_method", aLambdaS30S2100000_4.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S2100000_4 aLambdaS30S2100000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumModel avAlbumModel = (AvAlbumModel) aLambdaS30S2100000_4.l2;
        if (avAlbumModel != null) {
            String str = aLambdaS30S2100000_4.s1;
            String str2 = aLambdaS30S2100000_4.s0;
            AvAlbumMobUtilsKt.LIZ(creativeMobEvent, avAlbumModel);
            creativeMobEvent.appendParamIfNotEmpty("tab_name", str);
            creativeMobEvent.appendParamIfNotEmpty("enter_from", str2);
            AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, avAlbumModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS30S2100000_4 aLambdaS30S2100000_4, Object obj) throws JSONException {
        int i;
        Integer numValueOf;
        C2342908zw mobAsync = (C2342908zw) obj;
        Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
        mobAsync.LIZIZ("enter_from", aLambdaS30S2100000_4.s1);
        mobAsync.LIZIZ("group_id", aLambdaS30S2100000_4.s0);
        Boolean bool = (Boolean) aLambdaS30S2100000_4.l2;
        if (bool == null) {
            numValueOf = null;
        } else {
            if (bool.booleanValue()) {
                i = 1;
            } else {
                i = 0;
            }
            numValueOf = Integer.valueOf(i);
        }
        mobAsync.LIZ(numValueOf, "is_model_from_local_cache");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2100000_4(String str, OEpisodeAutoPlayPresenter oEpisodeAutoPlayPresenter, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = oEpisodeAutoPlayPresenter;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2100000_4(AvAlbumModel avAlbumModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = avAlbumModel;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2100000_4(String str, OLandscapeCastIconPresenter.LongVideoCastPlayerListener longVideoCastPlayerListener, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = longVideoCastPlayerListener;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2100000_4(String str, SVLandscapePageCastDataPresenter sVLandscapePageCastDataPresenter, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = sVLandscapePageCastDataPresenter;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2100000_4(String str, C2310708uk c2310708uk, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c2310708uk;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2100000_4(String str, String str2, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = bool;
    }
}
