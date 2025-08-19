package kotlin.jvm.internal;

import X.C112U;
import X.C1758230vkI;
import X.C194760111n;
import android.widget.TextView;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationSearchState;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS51S0001000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0001000_38(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        TextView desc = (TextView) obj;
        Intrinsics.checkNotNullParameter(desc, "desc");
        desc.setText(aLambdaS51S0001000_38.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        SelfFollowerRelationSearchState setState = (SelfFollowerRelationSearchState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS51S0001000_38.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        C1758230vkI setState = (C1758230vkI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS51S0001000_38.i0;
        setState.getClass();
        return new C1758230vkI(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        EventMapBuilder mobFriendsInfoListLoad = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobFriendsInfoListLoad, "$this$mobFriendsInfoListLoad");
        mobFriendsInfoListLoad.appendParam("count", 0);
        mobFriendsInfoListLoad.appendParam("origin_count", aLambdaS51S0001000_38.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        C112U setFamiliarFriendCount = (C112U) obj;
        Intrinsics.checkNotNullParameter(setFamiliarFriendCount, "$this$setFamiliarFriendCount");
        return C112U.LIZ(setFamiliarFriendCount, new FriendSearchHint(String.valueOf(aLambdaS51S0001000_38.i0), 6), null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(new ALambdaS27S0001000_12(aLambdaS51S0001000_38.i0, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(new ALambdaS51S0001000_38(aLambdaS51S0001000_38.i0, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS51S0001000_38(aLambdaS51S0001000_38.i0, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        SmartRoute openCollectionPage = (SmartRoute) obj;
        Intrinsics.checkNotNullParameter(openCollectionPage, "$this$openCollectionPage");
        openCollectionPage.withParam("use_pager_style", true);
        openCollectionPage.withParam("enter_from", "personal_homepage");
        openCollectionPage.withParam("collection_sub_tab_id", aLambdaS51S0001000_38.i0);
        return openCollectionPage;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S0001000_38 aLambdaS51S0001000_38, Object obj) {
        C194760111n setPayloadState = (C194760111n) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return C194760111n.LJIIIIZZ(setPayloadState, false, 0, null, false, 0, 0L, 0L, false, 0, 0, null, null, 0, null, false, false, 0, aLambdaS51S0001000_38.i0, 0, 3932159);
    }
}
