package kotlin.jvm.internal;

import X.C0KKS;
import X.C10W6;
import X.C192374107t;
import X.C19292310Sw;
import X.C194776112d;
import X.C20701015sj;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.identify.PandaIdentityInfo;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorFeatureDSL;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS62S0210000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S0210000_38 aLambdaS62S0210000_38, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        C194776112d.LJ(((FamiliarFriendSearchViewModel) aLambdaS62S0210000_38.l1).d, new ALambdaS922S0100000_38((List) aLambdaS62S0210000_38.l0, (List<? extends SearchUser>) 521));
        C194776112d.LJ(((FamiliarFriendSearchViewModel) aLambdaS62S0210000_38.l1).c, new ALambdaS105S0110000_38(aLambdaS62S0210000_38.z2, (boolean) aLambdaS62S0210000_38.l0, (List<? extends IMUser>) 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0210000_38 aLambdaS62S0210000_38, Object obj) {
        long jLongValue;
        String str;
        FavoritesFolderInfo safeInfo = (FavoritesFolderInfo) obj;
        Intrinsics.checkNotNullParameter(safeInfo, "safeInfo");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((FavoritesFolderInfoViewHolderV2) aLambdaS62S0210000_38.l1).h, "//user/my_collection_activity");
        Bundle bundle = new Bundle();
        FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) aLambdaS62S0210000_38.l0;
        boolean z = aLambdaS62S0210000_38.z2;
        bundle.putInt("user_favorites_type_key", 0);
        Long id = favoritesFolderInfo.getId();
        if (id != null) {
            jLongValue = id.longValue();
        } else {
            jLongValue = 0;
        }
        bundle.putLong("folder_id", jLongValue);
        bundle.putLong("state_enter_from", 1L);
        bundle.putBoolean("is_my_profile", z);
        if (z) {
            str = "folder_page";
        } else {
            str = "folder_other_page";
        }
        bundle.putString("enter_from", str);
        bundle.putSerializable("current_selected_folder_info", safeInfo);
        bundle.putBoolean("is_from_profile_sub_tab", true);
        bundle.putBoolean("is_from_other_homepage_tab", !z);
        bundle.putString("tab_name", C19292310Sw.LIZIZ(16));
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS62S0210000_38 aLambdaS62S0210000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS62S0210000_38.z2) {
            PandaIdentityInfo pandaIdentityInfo = (PandaIdentityInfo) aLambdaS62S0210000_38.l1;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS62S0210000_38.l0;
            pandaIdentityInfo.getClass();
            User curUser = AccountProxyService.userService().getCurUser();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://qrcodev2");
            C20701015sj c20701015sj = new C20701015sj();
            c20701015sj.LIZIZ(C10W6.LJII(curUser), "personal_homepage");
            c20701015sj.LIZ(C10W6.LJFF(curUser), C10W6.LJI(curUser), C192374107t.LIZJ(curUser));
            smartRouteBuildRoute.withParam("extra_params", c20701015sj.LIZ);
            smartRouteBuildRoute.open();
        } else {
            PandaIdentityInfo pandaIdentityInfo2 = (PandaIdentityInfo) aLambdaS62S0210000_38.l1;
            pandaIdentityInfo2.LJJLJLI(pandaIdentityInfo2.f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S0210000_38 aLambdaS62S0210000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(new ALambdaS511S0200000_38((XPoiCreationEditMethod) aLambdaS62S0210000_38.l1, (C0KKS) aLambdaS62S0210000_38.l0, 101));
        feature.sticker(new ALambdaS105S0110000_38((XPoiCreationEditMethod) aLambdaS62S0210000_38.l1, aLambdaS62S0210000_38.z2, 15));
        feature.filter(AFLambdaS396S0000000_38.get$arr$(358));
        feature.quickSave(AFLambdaS396S0000000_38.get$arr$(359));
        feature.imageAdjust(AFLambdaS396S0000000_38.get$arr$(360));
        feature.tag(new ALambdaS105S0110000_38((XPoiCreationEditMethod) aLambdaS62S0210000_38.l1, aLambdaS62S0210000_38.z2, 16));
        feature.hdr(AFLambdaS396S0000000_38.get$arr$(361));
        feature.effect(new ALambdaS105S0110000_38((XPoiCreationEditMethod) aLambdaS62S0210000_38.l1, aLambdaS62S0210000_38.z2, 17));
        feature.autoCaption(AFLambdaS396S0000000_38.get$arr$(362));
        feature.voiceChange(AFLambdaS396S0000000_38.get$arr$(349));
        feature.settings(AFLambdaS396S0000000_38.get$arr$(350));
        feature.share(AFLambdaS396S0000000_38.get$arr$(351));
        feature.unifyTrimCrop(AFLambdaS396S0000000_38.get$arr$(352));
        feature.pinch(AFLambdaS396S0000000_38.get$arr$(353));
        feature.background(AFLambdaS396S0000000_38.get$arr$(354));
        feature.editorDraft(AFLambdaS396S0000000_38.get$arr$(355));
        feature.thumbs(AFLambdaS396S0000000_38.get$arr$(356));
        feature.progressBar(AFLambdaS396S0000000_38.get$arr$(357));
        feature.autoPlay(new ALambdaS511S0200000_38((XPoiCreationEditMethod) aLambdaS62S0210000_38.l1, (C0KKS) aLambdaS62S0210000_38.l0, 100));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0210000_38(FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2, FavoritesFolderInfo favoritesFolderInfo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = favoritesFolderInfoViewHolderV2;
        this.l0 = favoritesFolderInfo;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0210000_38(XPoiCreationEditMethod xPoiCreationEditMethod, C0KKS c0kks, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = xPoiCreationEditMethod;
        this.l0 = c0kks;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0210000_38(FamiliarFriendSearchViewModel familiarFriendSearchViewModel, FamiliarFriendSearchViewModel familiarFriendSearchViewModel2, List<? extends IMUser> list, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = familiarFriendSearchViewModel;
        this.l0 = familiarFriendSearchViewModel2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0210000_38(boolean z, PandaIdentityInfo pandaIdentityInfo, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = pandaIdentityInfo;
        this.l0 = fragmentActivity;
    }
}
