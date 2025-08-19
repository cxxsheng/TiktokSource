package kotlin.jvm.internal;

import X.C0GK2;
import X.C0GTL;
import X.C0GV9;
import X.C1387700m6f;
import X.C2397761Imx;
import X.C411480Fy3;
import X.C418770GNk;
import X.C419500GQf;
import X.C421000GVz;
import X.C421110GWk;
import X.InterfaceC411460Fy1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingManager;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.sticker.repository.internals.categorical.HotEffectLocalCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.ugc.aweme.creation.album.AlbumSelectState;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS20S0010000_9 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0010000_9(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        ExifPermissionSettingManager.LIZJ(!aLambdaS20S0010000_9.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        int i;
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        if (aLambdaS20S0010000_9.z0) {
            i = -100029;
        } else {
            i = 0;
        }
        stepEndAndReport.param("error_code", i);
        stepEndAndReport.param("status", aLambdaS20S0010000_9.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_create_role", !aLambdaS20S0010000_9.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        C421000GVz setState = (C421000GVz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS20S0010000_9.z0;
        List<C421110GWk> list = setState.LIZIZ;
        setState.getClass();
        return new C421000GVz(z, list);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        C0GV9 setState = (C0GV9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GV9.LIZ(setState, null, null, null, false, aLambdaS20S0010000_9.z0, null, null, 1007);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C419500GQf.LIZ(setState, null, null, null, null, null, null, null, null, aLambdaS20S0010000_9.z0, false, null, null, null, false, 16127);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        C0GTL setState = (C0GTL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS20S0010000_9.z0;
        setState.getClass();
        return new C0GTL(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        AlbumSelectState albumSelectState;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        if (aLambdaS20S0010000_9.z0) {
            album.setChooseScene(51);
            album.setColumnCount(3);
        }
        if (aLambdaS20S0010000_9.z0) {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO;
        } else {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_SINGLE_PHOTO_AND_VIDEO;
        }
        album.setSelectState(Integer.valueOf(albumSelectState.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        HotEffectLocalCache hotEffectLocalCache = HotEffectLocalCache.LIZ;
        boolean z = aLambdaS20S0010000_9.z0;
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
        int i = 0;
        if (str != null) {
            AVFresco.INSTANCE.getClass();
            if (AVFresco.LIZIZ(str, z)) {
                i = 2;
            }
        }
        if (HotEffectLocalCache.LIZJ(effect)) {
            i++;
        }
        return TuplesKt.to(effect.getEffectId(), Integer.valueOf(i));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        String str;
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("status", 0);
        stepEndAndReport.param("error_code", 0);
        if (aLambdaS20S0010000_9.z0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        stepEndAndReport.param("has_download", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        C418770GNk postState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C418770GNk.LIZ(postState, null, null, 0L, null, null, null, null, null, null, null, false, false, false, Boolean.valueOf(aLambdaS20S0010000_9.z0), null, false, null, null, null, 0, null, false, 0, 8380415);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        C418770GNk postState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C418770GNk.LIZ(postState, null, null, 0L, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, 0, null, aLambdaS20S0010000_9.z0, 0, 6291455);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report local memory permission status: ");
        sb.append(aLambdaS20S0010000_9.z0);
        sb.append(" fail! msg: ");
        sb.append(((Throwable) obj).getMessage());
        C1387700m6f.LJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        AlbumSelectState albumSelectState;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        if (aLambdaS20S0010000_9.z0) {
            album.setChooseScene(51);
        }
        if (aLambdaS20S0010000_9.z0) {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO;
        } else {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_SINGLE_PHOTO_AND_VIDEO;
        }
        album.setSelectState(Integer.valueOf(albumSelectState.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        String str;
        String str2;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            if (aLambdaS20S0010000_9.z0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str2 = serverTimeExtra.logid;
            } else {
                str2 = null;
            }
            settingChecker.LIZ(new C411480Fy3("decrease_recommend_user", str, str2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS20S0010000_9 aLambdaS20S0010000_9, Object obj) {
        AlbumSelectState albumSelectState;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        if (aLambdaS20S0010000_9.z0) {
            album.setChooseScene(51);
            album.setColumnCount(3);
        }
        if (aLambdaS20S0010000_9.z0) {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO;
        } else {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_SINGLE_PHOTO_AND_VIDEO;
        }
        album.setSelectState(Integer.valueOf(albumSelectState.getValue()));
        return Unit.INSTANCE;
    }
}
