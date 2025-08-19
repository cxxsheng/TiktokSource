package kotlin.jvm.internal;

import X.C2186041AaF;
import X.C2193771Ami;
import X.C2193971An2;
import X.C2198251Atw;
import android.os.SystemClock;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricExtKt;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.UpdateLyricsMethod;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.shortlyrics.ShortLyricViewController;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS50S0200100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S0200100_46 aLambdaS50S0200100_46, Object obj) {
        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel = (ProfileNaviMultipleRolesViewModel) aLambdaS50S0200100_46.l1;
        profileNaviMultipleRolesViewModel.setStateImmediate(new ALambdaS50S0200100_46(profileNaviMultipleRolesViewModel, (C2186041AaF) aLambdaS50S0200100_46.l0, aLambdaS50S0200100_46.j2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS50S0200100_46 aLambdaS50S0200100_46, Object obj) {
        String name;
        Throwable th = (Throwable) obj;
        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel = (ProfileNaviMultipleRolesViewModel) aLambdaS50S0200100_46.l1;
        C2186041AaF c2186041AaF = (C2186041AaF) aLambdaS50S0200100_46.l0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS50S0200100_46.j2;
        Intrinsics.checkNotNull(th);
        profileNaviMultipleRolesViewModel.getClass();
        Effect effect = c2186041AaF.LIZ;
        String str = "";
        if (effect == null || (name = effect.getName()) == null) {
            name = "";
        }
        String strLIZJ = c2186041AaF.LIZJ();
        String message = th.getMessage();
        if (message != null) {
            str = message;
        }
        EventHelper.LIZIZ(2, name, strLIZJ, str, Long.valueOf(jCurrentTimeMillis));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0200100_46 aLambdaS50S0200100_46, Object obj) {
        EventHelper.LIZIZ(3, ((Effect) aLambdaS50S0200100_46.l0).getName(), null, null, Long.valueOf(System.currentTimeMillis() - aLambdaS50S0200100_46.j2));
        ((ProfileNaviMultipleRolesViewModel) aLambdaS50S0200100_46.l1).setStateImmediate(AFLambdaS405S0000000_46.get$arr$(49));
        ((ProfileNaviMultipleRolesViewModel) aLambdaS50S0200100_46.l1).setStateImmediate(new ALambdaS930S0100000_46((Effect) aLambdaS50S0200100_46.l0, 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS50S0200100_46 aLambdaS50S0200100_46, Object obj) {
        C2193771Ami c2193771Ami = C2193771Ami.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortLyricViewController#initLyricsViewWhenHasLyrics: error, trackPlayable: ");
        sb.append((TrackPlayable) aLambdaS50S0200100_46.l0);
        sb.append(",postLyricEmptyValue, lyricStatus: ");
        sb.append(LyricExtKt.LIZIZ((TrackPlayable) aLambdaS50S0200100_46.l0));
        sb.append("duration: ");
        sb.append(SystemClock.elapsedRealtime() - aLambdaS50S0200100_46.j2);
        c2193771Ami.LIZIZ(StringBuilderCache.release(sb), null, (Throwable) obj);
        if (Intrinsics.areEqual(((ShortLyricViewController) aLambdaS50S0200100_46.l1).LIZIZ, (TrackPlayable) aLambdaS50S0200100_46.l0)) {
            ((ShortLyricViewController) aLambdaS50S0200100_46.l1).LJI((TrackPlayable) aLambdaS50S0200100_46.l0, UpdateLyricsMethod.INIT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0200100_46 aLambdaS50S0200100_46, Object obj) {
        String name;
        C2186041AaF lastAction;
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel = (ProfileNaviMultipleRolesViewModel) aLambdaS50S0200100_46.l1;
        C2186041AaF c2186041AaF = (C2186041AaF) aLambdaS50S0200100_46.l0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS50S0200100_46.j2;
        profileNaviMultipleRolesViewModel.getClass();
        Effect effect = c2186041AaF.LIZ;
        if (effect == null || (name = effect.getName()) == null) {
            name = "";
        }
        EventHelper.LIZIZ(2, name, c2186041AaF.LIZJ(), null, Long.valueOf(jCurrentTimeMillis));
        if (setStateImmediate.getSelectedAction().LIZJ == 2) {
            lastAction = setStateImmediate.getSelectedAction();
        } else {
            lastAction = setStateImmediate.getLastAction();
        }
        C2186041AaF c2186041AaF2 = (C2186041AaF) aLambdaS50S0200100_46.l0;
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, new C2186041AaF(c2186041AaF2.LIZIZ, 2, c2186041AaF2.LIZ), lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS50S0200100_46 aLambdaS50S0200100_46, Object obj) throws JSONException {
        C2193971An2 c2193971An2 = (C2193971An2) ((C2198251Atw) obj).LIZ;
        if (c2193971An2 == null) {
            TrackPlayable trackPlayable = (TrackPlayable) aLambdaS50S0200100_46.l0;
            C2193771Ami c2193771Ami = C2193771Ami.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShortLyricViewController#initLyricsViewWhenHasLyrics, lyricsRepo == null, ");
            sb.append(trackPlayable);
            c2193771Ami.LIZJ(StringBuilderCache.release(sb), null);
        } else if (!Intrinsics.areEqual(((ShortLyricViewController) aLambdaS50S0200100_46.l1).LIZIZ, (TrackPlayable) aLambdaS50S0200100_46.l0)) {
            C2193771Ami c2193771Ami2 = C2193771Ami.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShortLyricViewController#initLyricsViewWhenHasLyrics: trackPlayable changed, trackPlayable: ");
            sb2.append((TrackPlayable) aLambdaS50S0200100_46.l0);
            c2193771Ami2.LIZJ(StringBuilderCache.release(sb2), null);
        } else {
            C2193771Ami c2193771Ami3 = C2193771Ami.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ShortLyricViewController#initLyricsViewWhenHasLyrics: success, trackPlayable: ");
            sb3.append((TrackPlayable) aLambdaS50S0200100_46.l0);
            sb3.append(",lyricStatus: ");
            sb3.append(c2193971An2.LIZ);
            sb3.append(", duration: ");
            sb3.append(SystemClock.elapsedRealtime() - aLambdaS50S0200100_46.j2);
            c2193771Ami3.LIZJ(StringBuilderCache.release(sb3), null);
            ((ShortLyricViewController) aLambdaS50S0200100_46.l1).LJII(c2193971An2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0200100_46(ShortLyricViewController shortLyricViewController, TrackPlayable trackPlayable, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = shortLyricViewController;
        this.l0 = trackPlayable;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0200100_46(Effect effect, long j, ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.j2 = j;
        this.l1 = profileNaviMultipleRolesViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0200100_46(ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel, C2186041AaF c2186041AaF, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileNaviMultipleRolesViewModel;
        this.l0 = c2186041AaF;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0200100_46(TrackPlayable trackPlayable, long j, ShortLyricViewController shortLyricViewController, int i) {
        super(1);
        this.$t = i;
        this.l0 = trackPlayable;
        this.j2 = j;
        this.l1 = shortLyricViewController;
    }
}
