package kotlin.jvm.internal;

import X.C10H8;
import X.C19368410jH;
import X.InterfaceC19440810ux;
import Y.ACallableS29S0110000_38;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class ALambdaS149S0110000_38 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS149S0110000_38 aLambdaS149S0110000_38) {
        InterfaceC19440810ux interfaceC19440810ux = (InterfaceC19440810ux) ((ACallableS29S0110000_38) aLambdaS149S0110000_38.l0).l0;
        if (interfaceC19440810ux != null) {
            interfaceC19440810ux.LIZ(aLambdaS149S0110000_38.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS149S0110000_38 aLambdaS149S0110000_38) {
        if (aLambdaS149S0110000_38.z1) {
            EventBusWrapper.post(new C19368410jH(((User) aLambdaS149S0110000_38.l0).getUid()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS149S0110000_38 aLambdaS149S0110000_38) {
        if (aLambdaS149S0110000_38.z1) {
            EventBusWrapper.post(new C19368410jH(((User) aLambdaS149S0110000_38.l0).getUid()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS149S0110000_38 aLambdaS149S0110000_38) {
        String str;
        ChooseFavoritesFolderDialog chooseFavoritesFolderDialog = (ChooseFavoritesFolderDialog) aLambdaS149S0110000_38.l0;
        chooseFavoritesFolderDialog.isLoading = false;
        chooseFavoritesFolderDialog.getFoldersAdapter().c = false;
        if (!aLambdaS149S0110000_38.z1) {
            C10H8.LJII(((ChooseFavoritesFolderDialog) aLambdaS149S0110000_38.l0).internalCursor, null);
        } else {
            ChooseFavoritesFolderDialog chooseFavoritesFolderDialog2 = (ChooseFavoritesFolderDialog) aLambdaS149S0110000_38.l0;
            long j = chooseFavoritesFolderDialog2.internalCursor;
            boolean useVerticalStyle = chooseFavoritesFolderDialog2.getUseVerticalStyle();
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("is_auto", "0");
            pairArr[1] = TuplesKt.to("folder_cnt", String.valueOf(j));
            if (useVerticalStyle) {
                str = "vertical";
            } else {
                str = "horizontal";
            }
            pairArr[2] = TuplesKt.to("slide_method", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_favorite_panel_slide", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderPanelSlide", "(JZ)V", ProfileManager.VERSION);
        }
        Runnable runnable = ((ChooseFavoritesFolderDialog) aLambdaS149S0110000_38.l0).preloadMoreDelayTask;
        if (runnable != null) {
            runnable.run();
            ((ChooseFavoritesFolderDialog) aLambdaS149S0110000_38.l0).preloadMoreDelayTask = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0110000_38(ACallableS29S0110000_38 aCallableS29S0110000_38, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = aCallableS29S0110000_38;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0110000_38(ChooseFavoritesFolderDialog chooseFavoritesFolderDialog, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = chooseFavoritesFolderDialog;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0110000_38(boolean z, User user, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = user;
    }
}
