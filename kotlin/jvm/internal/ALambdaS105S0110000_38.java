package kotlin.jvm.internal;

import X.AnonymousClass1137;
import X.C03WC;
import X.C09B3;
import X.C100S;
import X.C10W0;
import X.C113D;
import X.C113Q;
import X.C19252810Dr;
import X.C19262210Hh;
import X.C19300410Vz;
import X.C19423010s5;
import X.C19423110s6;
import X.C194774112b;
import X.C194777112e;
import X.C194814113p;
import X.C194917117o;
import X.C382470EsM;
import X.C382590EsY;
import X.C382600EsZ;
import X.C556160Lkp;
import X.C964150b5W;
import X.InterfaceC778360UYl;
import X.InterfaceC847830X7q;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.content.Context;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModel;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModelKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectSureExp;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod;
import com.ss.android.ugc.aweme.profile.api.ProfileLikePrivacyConfigApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.RelationReasonPresenter;
import com.ss.android.ugc.aweme.profile.settings.RelationReasonFakeRefreshSetting;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction;
import com.ss.android.ugc.aweme.profile.ui.header.ProfileSignatureView;
import com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorCustomStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorEffectDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorHashTagStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorInfoStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorTagDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorTextStickerDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.socialrelation.model.SRException;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ALambdaS105S0110000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(boolean z, C19300410Vz c19300410Vz, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c19300410Vz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(boolean z, AnonymousClass1137 anonymousClass1137, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = anonymousClass1137;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(boolean z, MateObdListVM mateObdListVM, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = mateObdListVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(boolean z, ProfileMoreTaIsFriendAction profileMoreTaIsFriendAction, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = profileMoreTaIsFriendAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(boolean z, ProfileSignatureView profileSignatureView, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = profileSignatureView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(boolean z, ReduceRecommendDialog reduceRecommendDialog, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = reduceRecommendDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S0110000_38(boolean z, boolean z2, List<? extends IMUser> list) {
        super(1);
        this.$t = list;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S0110000_38(boolean z, boolean z2, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.z1 = z;
        this.l0 = z2;
    }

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
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CloseFriendsManageViewModel closeFriendsManageViewModel = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
        closeFriendsManageViewModel.bl1(CloseFriendsManageViewModelKt.LIZIZ(closeFriendsManageViewModel.i, it, aLambdaS105S0110000_38.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FeatureEditorCustomStickerDSL customSticker = (FeatureEditorCustomStickerDSL) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS105S0110000_38.l0;
        Boolean boolValueOf = Boolean.valueOf(!aLambdaS105S0110000_38.z1);
        xPoiCreationEditMethod.getClass();
        customSticker.setEnable(XPoiCreationEditMethod.LIZ(boolValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS105S0110000_38.l0;
        Boolean boolValueOf = Boolean.valueOf(!aLambdaS105S0110000_38.z1);
        xPoiCreationEditMethod.getClass();
        textSticker.setEnable(XPoiCreationEditMethod.LIZ(boolValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FeatureEditorHashTagStickerDSL hashTagSticker = (FeatureEditorHashTagStickerDSL) obj;
        Intrinsics.checkNotNullParameter(hashTagSticker, "$this$hashTagSticker");
        XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS105S0110000_38.l0;
        Boolean boolValueOf = Boolean.valueOf(!aLambdaS105S0110000_38.z1);
        xPoiCreationEditMethod.getClass();
        hashTagSticker.setEnable(XPoiCreationEditMethod.LIZ(boolValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FeatureEditorTagDSL tag = (FeatureEditorTagDSL) obj;
        Intrinsics.checkNotNullParameter(tag, "$this$tag");
        XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS105S0110000_38.l0;
        Boolean boolValueOf = Boolean.valueOf(!aLambdaS105S0110000_38.z1);
        xPoiCreationEditMethod.getClass();
        tag.setEnable(XPoiCreationEditMethod.LIZ(boolValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FeatureEditorEffectDSL effect = (FeatureEditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS105S0110000_38.l0;
        Boolean boolValueOf = Boolean.valueOf(!aLambdaS105S0110000_38.z1);
        xPoiCreationEditMethod.getClass();
        effect.setEnable(XPoiCreationEditMethod.LIZ(boolValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS105S0110000_38.z1) {
            ((ProfileSignatureView) aLambdaS105S0110000_38.l0).LJJII(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(new ALambdaS86S0110000_16(aLambdaS105S0110000_38.z1, (boolean) aLambdaS105S0110000_38.l0, (Pair<Integer, Integer>) 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(new ALambdaS86S0110000_16(aLambdaS105S0110000_38.z1, (boolean) aLambdaS105S0110000_38.l0, (Pair<Integer, Integer>) 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(new ALambdaS86S0110000_16(aLambdaS105S0110000_38.z1, (boolean) aLambdaS105S0110000_38.l0, (Pair<Integer, Integer>) 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FamiliarUserList familiarUserList = (FamiliarUserList) obj;
        if (!aLambdaS105S0110000_38.z1 && ((AnonymousClass1137) aLambdaS105S0110000_38.l0).LJI == 1) {
            List<String> listLJJLIIIJLLLLLLLZ = familiarUserList.LJJLIIIJLLLLLLLZ();
            if (listLJJLIIIJLLLLLLLZ == null) {
                listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
            }
            FriendListFileCache.LIZ(listLJJLIIIJLLLLLLLZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(reduce, null, 0L, false, true, aLambdaS105S0110000_38.z1, false, false, false, false, null, (List) aLambdaS105S0110000_38.l0, 903);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(reduce, null, 0L, false, false, aLambdaS105S0110000_38.z1, false, false, false, false, null, (List) aLambdaS105S0110000_38.l0, 911);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        Throwable th = (Throwable) obj;
        C194814113p c194814113p = (C194814113p) aLambdaS105S0110000_38.l0;
        Intrinsics.checkNotNull(th);
        boolean z = aLambdaS105S0110000_38.z1;
        c194814113p.LJ = false;
        c194814113p.LIZ.LIZIZ(th, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        C09B3<C194917117o> c09b3Cl1 = ((MateObdListVM) aLambdaS105S0110000_38.l0).cl1();
        MateObdListVM.NetworkState networkState = MateObdListVM.NetworkState.ERROR;
        if (aLambdaS105S0110000_38.z1) {
            message = th.getMessage();
        } else {
            message = "";
        }
        c09b3Cl1.setValue(new C194917117o(networkState, message, th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS105S0110000_38.l0;
        Boolean boolValueOf = Boolean.valueOf(!aLambdaS105S0110000_38.z1);
        xPoiCreationEditMethod.getClass();
        infoSticker.setEnable(XPoiCreationEditMethod.LIZ(boolValueOf));
        infoSticker.setEnableDynamicSticker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(new ALambdaS105S0110000_38(aLambdaS105S0110000_38.z1, (boolean) aLambdaS105S0110000_38.l0, (Pair<Integer, Integer>) 23));
        album.feature(AFLambdaS396S0000000_38.get$arr$(523));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.feature(AFLambdaS396S0000000_38.get$arr$(524));
        album.basic(new ALambdaS105S0110000_38(aLambdaS105S0110000_38.z1, (boolean) aLambdaS105S0110000_38.l0, (Pair<Integer, Integer>) 25));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.feature(AFLambdaS396S0000000_38.get$arr$(532));
        album.basic(new ALambdaS105S0110000_38(aLambdaS105S0110000_38.z1, (boolean) aLambdaS105S0110000_38.l0, (Pair<Integer, Integer>) 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        List<InterfaceC778360UYl> list = (List) obj;
        if (aLambdaS105S0110000_38.z1) {
            ((MateObdListVM) aLambdaS105S0110000_38.l0).f = list;
        } else {
            InterfaceC847830X7q<InterfaceC778360UYl> data = ((MateObdListVM) aLambdaS105S0110000_38.l0).getData();
            Intrinsics.checkNotNull(list);
            data.LJII(list);
        }
        ((MateObdListVM) aLambdaS105S0110000_38.l0).cl1().setValue(new C194917117o(MateObdListVM.NetworkState.SUCCESS, (String) null, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS105S0110000_38.l0;
        Boolean boolValueOf = Boolean.valueOf(!aLambdaS105S0110000_38.z1);
        xPoiCreationEditMethod.getClass();
        sticker.setEnable(XPoiCreationEditMethod.LIZ(boolValueOf));
        sticker.infoSticker(new ALambdaS105S0110000_38((XPoiCreationEditMethod) aLambdaS105S0110000_38.l0, aLambdaS105S0110000_38.z1, 11));
        sticker.customSticker(new ALambdaS105S0110000_38((XPoiCreationEditMethod) aLambdaS105S0110000_38.l0, aLambdaS105S0110000_38.z1, 12));
        sticker.textSticker(new ALambdaS105S0110000_38((XPoiCreationEditMethod) aLambdaS105S0110000_38.l0, aLambdaS105S0110000_38.z1, 13));
        sticker.hashTagSticker(new ALambdaS105S0110000_38((XPoiCreationEditMethod) aLambdaS105S0110000_38.l0, aLambdaS105S0110000_38.z1, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        List<FriendList> listLIZ;
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        if (c382600EsZ.LIZ instanceof C382590EsY) {
            CloseFriendsManageViewModel closeFriendsManageViewModel = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
            C113D c113d = closeFriendsManageViewModel.i;
            SRException sRExceptionLIZ = c382600EsZ.LIZ();
            List<Object> list = c113d.LIZ;
            boolean z = c113d.LIZIZ;
            boolean z2 = c113d.LIZLLL;
            boolean z3 = c113d.LJ;
            C113Q c113q = c113d.LJFF;
            c113d.getClass();
            closeFriendsManageViewModel.bl1(C113D.LIZ(list, z, sRExceptionLIZ, z2, z3, c113q));
        } else if (aLambdaS105S0110000_38.z1) {
            List list2 = (List) c382600EsZ.LIZIZ();
            if (list2 != null) {
                listLIZ = CollectionsKt___CollectionsKt.sortedWith(C100S.LIZ(list2), CloseFriendsManageViewModel.n);
                if (listLIZ == null) {
                }
                CloseFriendsManageViewModel closeFriendsManageViewModel2 = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
                closeFriendsManageViewModel2.bl1(CloseFriendsManageViewModelKt.LIZIZ(closeFriendsManageViewModel2.i, listLIZ, false));
            }
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
            CloseFriendsManageViewModel closeFriendsManageViewModel22 = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
            closeFriendsManageViewModel22.bl1(CloseFriendsManageViewModelKt.LIZIZ(closeFriendsManageViewModel22.i, listLIZ, false));
        } else {
            List list3 = (List) c382600EsZ.LIZIZ();
            if (list3 != null) {
                listLIZ = C100S.LIZ(list3);
                if (listLIZ == null) {
                }
                CloseFriendsManageViewModel closeFriendsManageViewModel222 = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
                closeFriendsManageViewModel222.bl1(CloseFriendsManageViewModelKt.LIZIZ(closeFriendsManageViewModel222.i, listLIZ, false));
            }
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
            CloseFriendsManageViewModel closeFriendsManageViewModel2222 = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
            closeFriendsManageViewModel2222.bl1(CloseFriendsManageViewModelKt.LIZIZ(closeFriendsManageViewModel2222.i, listLIZ, false));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        ProfileLikePrivacyConfigApi.ProfileLikePrivacyConfig profileLikePrivacyConfig = (ProfileLikePrivacyConfigApi.ProfileLikePrivacyConfig) obj;
        if (profileLikePrivacyConfig != null && profileLikePrivacyConfig.LJJLIIIJLJLI()) {
            ((BaseMyProfileGuideWidget) aLambdaS105S0110000_38.l0).LJII(aLambdaS105S0110000_38.z1);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("if_show", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("like_privacy_card_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget", "com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget$requestLikePrivacyShouldShow$1", "invoke", "(Lcom/ss/android/ugc/aweme/profile/api/ProfileLikePrivacyConfigApi$ProfileLikePrivacyConfig;)V", "0");
        } else {
            ((BaseMyProfileGuideWidget) aLambdaS105S0110000_38.l0).LJI().Zk1(AFLambdaS413S0000000_53.get$arr$(318));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS105S0110000_38.z1) {
            str = "将不再为你推荐可能认识的人";
        } else {
            str = "将为你减少推荐可能认识的人";
        }
        DuxToast.showText(((ReduceRecommendDialog) aLambdaS105S0110000_38.l0).getContext(), str);
        ((ReduceRecommendDialog) aLambdaS105S0110000_38.l0).setConfirm(true);
        ((ReduceRecommendDialog) aLambdaS105S0110000_38.l0).mob("decrease");
        if (((ReduceRecommendDialog) aLambdaS105S0110000_38.l0).getScene() == 0) {
            int i = C19423010s5.LIZLLL;
            Keva keva = C19423110s6.LIZ().LIZJ;
            keva.storeInt("REDUCE_RECOMMEND_TIMES", keva.getInt("REDUCE_RECOMMEND_TIMES", 0) + 1);
        }
        Function0<Unit> rightBtnClickCallBack = ((ReduceRecommendDialog) aLambdaS105S0110000_38.l0).getRightBtnClickCallBack();
        if (rightBtnClickCallBack != null) {
            rightBtnClickCallBack.invoke();
        }
        ((ReduceRecommendDialog) aLambdaS105S0110000_38.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        List<FavoritesFolderInfo> listFilterFolder;
        C19252810Dr c19252810Dr = (C19252810Dr) obj;
        List<FavoritesFolderInfo> listLJFF = c19252810Dr.LJFF();
        if (listLJFF != null) {
            listFilterFolder = ((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).filterFolder(listLJFF);
        } else {
            listFilterFolder = null;
        }
        ((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).internalCursor = c19252810Dr.LIZIZ();
        ((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).hasMore = c19252810Dr.LJII();
        if (listFilterFolder != null && !listFilterFolder.isEmpty()) {
            if (C382470EsM.LIZ(((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).getFoldersAdapter().a, listFilterFolder)) {
                if (!aLambdaS105S0110000_38.z1) {
                    ((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).getFoldersAdapter().LLLLIL(listFilterFolder, true);
                } else {
                    ((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).getFoldersAdapter().LLLLIL(listFilterFolder, false);
                }
            }
        } else if (!aLambdaS105S0110000_38.z1) {
            ((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).getFoldersAdapter().LLLLIL(new ArrayList(), true);
        }
        ((ChooseFavoritesFolderDialog) aLambdaS105S0110000_38.l0).toggleEmptyView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        InfiniIMShareModel infiniIMShareModel = (InfiniIMShareModel) aLambdaS105S0110000_38.l0;
        if (infiniIMShareModel != null && infiniIMShareModel.isSocialEffect()) {
            camera.setCustomTag(CollectionsKt__CollectionsJVMKt.listOf("IMSocialSpecialEffectRecordComponent"));
        }
        camera.feature(new ALambdaS105S0110000_38((InfiniIMShareModel) aLambdaS105S0110000_38.l0, aLambdaS105S0110000_38.z1, 29));
        camera.basic(new ALambdaS922S0100000_38((InfiniIMShareModel) aLambdaS105S0110000_38.l0, 925));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        Pair pair = (Pair) obj;
        ((CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0).f8910m = (C194774112b) pair.getSecond();
        ((CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0).al1((List) pair.getFirst(), ((Payload) pair.getSecond()).getHasMore().getValue());
        CloseFriendsManageViewModel closeFriendsManageViewModel = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
        if (closeFriendsManageViewModel.k.LIZIZ && aLambdaS105S0110000_38.z1 && closeFriendsManageViewModel.f8910m.getHasMore().getValue()) {
            final CloseFriendsManageViewModel closeFriendsManageViewModel2 = (CloseFriendsManageViewModel) aLambdaS105S0110000_38.l0;
            closeFriendsManageViewModel2.getClass();
            C03WC.LIZ(Observable.create(new ObservableOnSubscribe() { // from class: X.113B
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Pair<List<FriendList>, C194774112b>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    CloseFriendsManageViewModel closeFriendsManageViewModel3 = closeFriendsManageViewModel2;
                    closeFriendsManageViewModel3.b.gl1(it, closeFriendsManageViewModel3.l, null, null, 10);
                }
            }).map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(closeFriendsManageViewModel2, 148), 5)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(closeFriendsManageViewModel2, 149), 24), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(closeFriendsManageViewModel2, 150), 24)), closeFriendsManageViewModel2.j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        String string;
        String strLIZIZ;
        Integer numLIZ;
        C10W0 c10w0 = (C10W0) obj;
        if (c10w0 != null && (numLIZ = c10w0.LIZ()) != null && numLIZ.intValue() == 0) {
            if (aLambdaS105S0110000_38.z1) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116ea8);
                IUserService iUserService = C556160Lkp.LIZ;
                User user = ((C19300410Vz) aLambdaS105S0110000_38.l0).c;
                Intrinsics.checkNotNull(user);
                iUserService.LJJIJ(new C964150b5W(user.getUid(), 1));
                ((C19300410Vz) aLambdaS105S0110000_38.l0).LIZJ(1);
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116d5c);
                IUserService iUserService2 = C556160Lkp.LIZ;
                User user2 = ((C19300410Vz) aLambdaS105S0110000_38.l0).c;
                Intrinsics.checkNotNull(user2);
                iUserService2.LJJIJ(new C964150b5W(user2.getUid(), 2));
                ((C19300410Vz) aLambdaS105S0110000_38.l0).LIZJ(2);
            }
            RelationReasonPresenter relationReasonPresenter = new RelationReasonPresenter();
            if (RelationReasonFakeRefreshSetting.LIZ()) {
                relationReasonPresenter.LJJJJLL(1, ((C19300410Vz) aLambdaS105S0110000_38.l0).c, aLambdaS105S0110000_38.z1);
            } else {
                relationReasonPresenter.LJJJLZIJ(((C19300410Vz) aLambdaS105S0110000_38.l0).c, "ProfileMoreTaIsFriendAction_markFriend");
            }
        } else {
            C19300410Vz c19300410Vz = (C19300410Vz) aLambdaS105S0110000_38.l0;
            c19300410Vz.LIZJ(c19300410Vz.f);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            if (c10w0 != null && (strLIZIZ = c10w0.LIZIZ()) != null && strLIZIZ.length() != 0) {
                string = c10w0.LIZIZ();
            } else {
                string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116fed);
            }
            DuxToast.showFailToast(applicationContext, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        String string;
        String strLIZIZ;
        Integer numLIZ;
        C10W0 c10w0 = (C10W0) obj;
        if (c10w0 != null && (numLIZ = c10w0.LIZ()) != null && numLIZ.intValue() == 0) {
            if (aLambdaS105S0110000_38.z1) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116ea8);
                IUserService iUserService = C556160Lkp.LIZ;
                User user = ((ProfileMoreTaIsFriendAction) aLambdaS105S0110000_38.l0).c;
                Intrinsics.checkNotNull(user);
                iUserService.LJJIJ(new C964150b5W(user.getUid(), 1));
                ((ProfileMoreTaIsFriendAction) aLambdaS105S0110000_38.l0).LJFF(1);
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116d5c);
                IUserService iUserService2 = C556160Lkp.LIZ;
                User user2 = ((ProfileMoreTaIsFriendAction) aLambdaS105S0110000_38.l0).c;
                Intrinsics.checkNotNull(user2);
                iUserService2.LJJIJ(new C964150b5W(user2.getUid(), 2));
                ((ProfileMoreTaIsFriendAction) aLambdaS105S0110000_38.l0).LJFF(2);
            }
            RelationReasonPresenter relationReasonPresenter = new RelationReasonPresenter();
            if (RelationReasonFakeRefreshSetting.LIZ()) {
                relationReasonPresenter.LJJJJLL(1, ((ProfileMoreTaIsFriendAction) aLambdaS105S0110000_38.l0).c, aLambdaS105S0110000_38.z1);
            } else {
                relationReasonPresenter.LJJJLZIJ(((ProfileMoreTaIsFriendAction) aLambdaS105S0110000_38.l0).c, "ProfileMoreTaIsFriendAction_markFriend");
            }
        } else {
            ProfileMoreTaIsFriendAction profileMoreTaIsFriendAction = (ProfileMoreTaIsFriendAction) aLambdaS105S0110000_38.l0;
            profileMoreTaIsFriendAction.LJFF(profileMoreTaIsFriendAction.d);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            if (c10w0 != null && (strLIZIZ = c10w0.LIZIZ()) != null && strLIZIZ.length() != 0) {
                string = c10w0.LIZIZ();
            } else {
                string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116fed);
            }
            DuxToast.showFailToast(applicationContext, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        List<FavoritesFolderInfo> listFilterFolder;
        C19252810Dr c19252810Dr = (C19252810Dr) obj;
        List<FavoritesFolderInfo> listLJFF = c19252810Dr.LJFF();
        if (listLJFF != null) {
            listFilterFolder = ((ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0).filterFolder(listLJFF);
        } else {
            listFilterFolder = null;
        }
        ((ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0).internalCursor = c19252810Dr.LIZIZ();
        ((ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0).hasMore = c19252810Dr.LJII();
        if (listFilterFolder != null && !listFilterFolder.isEmpty()) {
            if (C382470EsM.LIZ(((ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0).getAdapter().a, listFilterFolder)) {
                if (!aLambdaS105S0110000_38.z1) {
                    ((ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0).getAdapter().LLLLIL(listFilterFolder, true);
                } else {
                    ((ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0).getAdapter().LLLLIL(listFilterFolder, false);
                }
            }
        } else if (!aLambdaS105S0110000_38.z1) {
            Lazy lazy = ProfileCollectSureExp.LIZ;
            if (ProfileCollectSureExp.LJFF) {
                C19262210Hh adapter = ((ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0).getAdapter();
                ArrayList arrayList = new ArrayList();
                ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2 = (ChooseFavoritesFolderDialogV2) aLambdaS105S0110000_38.l0;
                FavoritesFolderInfo favoritesFolderInfo = new FavoritesFolderInfo();
                favoritesFolderInfo.setName(chooseFavoritesFolderDialogV2.getContext().getString(R.string.__res_0x7f117c0d));
                favoritesFolderInfo.setFake(true);
                arrayList.add(favoritesFolderInfo);
                adapter.LLLLIL(arrayList, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS105S0110000_38 aLambdaS105S0110000_38, Object obj) {
        IMStartEditPageParam startEditPageParam;
        InfiniIMShareModel infiniIMShareModel;
        IMStartEditPageParam startEditPageParam2;
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        InfiniIMShareModel infiniIMShareModel2 = (InfiniIMShareModel) aLambdaS105S0110000_38.l0;
        if (infiniIMShareModel2 != null && (startEditPageParam2 = infiniIMShareModel2.getStartEditPageParam()) != null) {
            Boolean boolValueOf = Boolean.valueOf(startEditPageParam2.getOptEncode());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                feature.encodeSetting(AFLambdaS371S0000000_16.get$arr$(400));
            }
        }
        feature.scan(AFLambdaS396S0000000_38.get$arr$(727));
        feature.music(AFLambdaS396S0000000_38.get$arr$(728));
        feature.album(AFLambdaS396S0000000_38.get$arr$(729));
        feature.effect(new ALambdaS900S0100000_16((InfiniIMShareModel) aLambdaS105S0110000_38.l0, 907));
        feature.beauty(AFLambdaS396S0000000_38.get$arr$(730));
        feature.filter(AFLambdaS396S0000000_38.get$arr$(731));
        feature.speed(AFLambdaS396S0000000_38.get$arr$(732));
        feature.countDown(AFLambdaS396S0000000_38.get$arr$(723));
        if (ImVideoPublishExperimentWrapper.LIZ() && ((infiniIMShareModel = (InfiniIMShareModel) aLambdaS105S0110000_38.l0) == null || !infiniIMShareModel.isSocialEffect())) {
            feature.livePhoto(AFLambdaS396S0000000_38.get$arr$(724));
        }
        feature.toolbar(AFLambdaS371S0000000_16.get$arr$(397));
        feature.setRotateContent(Boolean.valueOf(aLambdaS105S0110000_38.z1));
        InfiniIMShareModel infiniIMShareModel3 = (InfiniIMShareModel) aLambdaS105S0110000_38.l0;
        if (infiniIMShareModel3 != null && (startEditPageParam = infiniIMShareModel3.getStartEditPageParam()) != null) {
            Boolean boolValueOf2 = Boolean.valueOf(startEditPageParam.getForceUseIncreaseMode());
            if (boolValueOf2.booleanValue()) {
                InfiniIMShareModel infiniIMShareModel4 = (InfiniIMShareModel) aLambdaS105S0110000_38.l0;
                boolValueOf2.booleanValue();
                feature.advanceSettings(AFLambdaS396S0000000_38.get$arr$(725));
                feature.customStorage(AFLambdaS396S0000000_38.get$arr$(726));
                feature.ratio(new ALambdaS922S0100000_38(infiniIMShareModel4, 924));
            }
        }
        feature.cameraPrompt(AFLambdaS371S0000000_16.get$arr$(398));
        feature.uiAdjust(AFLambdaS371S0000000_16.get$arr$(399));
        Boolean bool = Boolean.FALSE;
        feature.setCanUseGlCache(bool);
        feature.setNeedRestoreFromCrash(bool);
        Boolean bool2 = Boolean.TRUE;
        feature.setBlockShowMicPermission(bool2);
        feature.setAIGCEnableShootMode(bool2);
        feature.setHandsFreeChangeRecordDuration(bool);
        feature.setForceSetPhotoRecordMode(bool2);
        feature.setDisableRecordDockerTips(bool2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(XPoiCreationEditMethod xPoiCreationEditMethod, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = xPoiCreationEditMethod;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(MateObdListVM mateObdListVM, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = mateObdListVM;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(ChooseFavoritesFolderDialog chooseFavoritesFolderDialog, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = chooseFavoritesFolderDialog;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(InfiniIMShareModel infiniIMShareModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniIMShareModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(BaseMyProfileGuideWidget baseMyProfileGuideWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseMyProfileGuideWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = chooseFavoritesFolderDialogV2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(C194814113p c194814113p, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c194814113p;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0110000_38(CloseFriendsManageViewModel closeFriendsManageViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = closeFriendsManageViewModel;
        this.z1 = z;
    }
}
