package com.ss.android.ugc.aweme.interaction.clonex.service;

import X.C0LKR;
import X.C1783520wP5;
import X.InterfaceC500160Jch;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeActivity;
import com.ss.android.ugc.aweme.interaction.clonex.compose.utils.ProfileNaviParamFactoryKt;
import com.ss.android.ugc.aweme.interaction.clonex.model.FriendInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.clonex.ICloneXService;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S3110000_12;
import kotlin.jvm.internal.ALambdaS0S4110000_12;
import kotlin.jvm.internal.ALambdaS0S4200000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS1S3600000_12;
import kotlin.jvm.internal.ALambdaS3S0700000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class CloneXServiceBridgeImpl implements ICloneXServiceBridge {
    public static volatile CloneXServiceBridgeImpl LIZIZ;
    public List<IMUser> LIZ = new ArrayList();

    public static CloneXServiceBridgeImpl LJIIL() {
        if (LIZIZ == null) {
            synchronized (CloneXServiceBridgeImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CloneXServiceBridgeImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static boolean LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(context);
        if (!zIsNetworkAvailable) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f112cfe).show();
        }
        return zIsNetworkAvailable;
    }

    public static List LJIILIIL(List list) {
        if (((ArrayList) list).isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Lazy lazy = CloneXApiService.LIZ;
        String uids = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        Intrinsics.checkNotNullParameter(uids, "uids");
        SsResponse<FriendInfo> ssResponseExecute = ((ICloneXApi) CloneXApiService.LIZ.getValue()).friendInfo(uids, 1, 1).execute();
        if (ssResponseExecute.isSuccessful()) {
            List<User> users = ssResponseExecute.body().getUsers();
            if (users == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return users;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJIIIIZZ(FragmentActivity context, String uid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearUserConfigCache uid:");
        sb.append(uid);
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12((Context) context, uid, 37));
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final Observable<List<User>> LJIIJ(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Observable<List<User>> observableDoOnNext = Observable.create(new ObservableOnSubscribe() { // from class: X.025D
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<User>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                objectRef.element = it;
            }
        }).doOnNext(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(455), 61));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CloneXServiceBridgeImpl$getFriendsList$job$1(this, num, objectRef, null), 2, null).invokeOnCompletion(new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 483));
        Intrinsics.checkNotNull(observableDoOnNext);
        return observableDoOnNext;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJI(Context context, User currentUser, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoVirtualChangeClothes ");
        sb.append(context);
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        ProfileNaviParam profileNaviParamLIZ = ProfileNaviParamFactoryKt.LIZ(bundle);
        profileNaviParamLIZ.setDestination(7);
        profileNaviParamLIZ.setUsers(CollectionsKt__CollectionsJVMKt.listOf(new UserStruct(currentUser)));
        profileNaviParamLIZ.setNightMode(TiktokSkinHelper.isNightMode());
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS485S0200000_12(context, profileNaviParamLIZ, 145));
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJII(Context context, User currentUser, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoVirtualChangeEmotion ");
        sb.append(context);
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ProfileNaviParam profileNaviParamLIZ = ProfileNaviParamFactoryKt.LIZ(bundle);
        profileNaviParamLIZ.setDestination(6);
        profileNaviParamLIZ.setUsers(CollectionsKt__CollectionsJVMKt.listOf(new UserStruct(currentUser)));
        profileNaviParamLIZ.setNightMode(TiktokSkinHelper.isNightMode());
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS485S0200000_12(context, profileNaviParamLIZ, 146));
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJFF(Context context, User destUser, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destUser, "destUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("进入im会话页 ");
        sb.append(destUser.getNickname());
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        IIMService iIMService = IMProxy.get();
        String strLJIJJ = iIMService.getConversationService().LJIJJ(destUser.getUid());
        IExternalConversationService conversationService = iIMService.getConversationService();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZLLL = strLJIJJ;
        c0lkr.LIZIZ = destUser.getUid();
        c0lkr.LJI = enterFrom;
        c0lkr.LJII = "click";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(15);
        businessExtra.setNeedHalfScreen(true);
        c0lkr.LJIIIIZZ = businessExtra;
        conversationService.LJIILL(context, c0lkr.LIZ(), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("进入im会话页 ");
        sb2.append(destUser.getNickname());
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZIZ(Context context, ArrayList<TopRecommendUserModel> topRecommend, TopRecommendUserModel topRecommendUserModel, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(topRecommend, "topRecommend");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//clonexavator/compose");
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParamParcelableList("top_recommend", topRecommend);
        smartRouteBuildRoute.withParam("click_recommend", topRecommendUserModel);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZLLL(CloneXAvatarComposeActivity context, User currentUser, User destUser, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(destUser, "destUser");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoCloneXRoomByUser ");
        sb.append(context);
        sb.append(",destUser=");
        sb.append(destUser.getUid());
        sb.append('-');
        sb.append(destUser.getNickname());
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS3S0700000_12(destUser, currentUser, (User) bundle, (Bundle) context, (Context) objectRef, (Ref.ObjectRef<String>) longRef, (Ref.LongRef) this, (CloneXServiceBridgeImpl) 1));
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJIIIZ(CloneXAvatarComposeActivity context, User currentUser, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoVirtualEditor ");
        sb.append(context);
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        ProfileNaviParam profileNaviParamLIZ = ProfileNaviParamFactoryKt.LIZ(bundle);
        profileNaviParamLIZ.setDestination(2);
        profileNaviParamLIZ.setEnterEditorSecondTab(str);
        profileNaviParamLIZ.setUsers(CollectionsKt__CollectionsJVMKt.listOf(new UserStruct(currentUser)));
        profileNaviParamLIZ.setNightMode(TiktokSkinHelper.isNightMode());
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS485S0200000_12(context, profileNaviParamLIZ, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZ(final Context context, final String enterFrom, final String enterMethod, final String str, final User currentUser, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", "gotoCreateVirtualAppearance");
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl$gotoCreateVirtual$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                execute.cloneXService().start(context, ProfileNaviParam.Companion.build(new ALambdaS0S3110000_12(enterMethod, enterFrom, str, currentUser, z, 0)), AFLambdaS365S0000000_12.get$arr$(456));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJIIJJI(Context context, User currentUser, User destUser, String enterFrom, String enterMethod, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(destUser, "destUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoCloneXRoomByUser ");
        sb.append(context);
        sb.append(",destUser=");
        sb.append(destUser.getUid());
        sb.append('-');
        sb.append(destUser.getNickname());
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS1S3600000_12(destUser, currentUser, (User) context, (Context) objectRef, (Ref.ObjectRef<String>) longRef, (Ref.LongRef) this, (CloneXServiceBridgeImpl) enterFrom, enterMethod, str, (String) 0));
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJ(final FragmentActivity context, final String enterFrom, final String enterMethod, final String str, final User currentUser, final User user, final String str2) {
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("goteVirtualTakeTo ");
        String nickname = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append('_');
        if (user != null) {
            nickname = user.getNickname();
        }
        sb.append(nickname);
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl$gotoVirtualTakeTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                ICloneXService.DefaultImpls.start$default(execute.cloneXService(), context, ProfileNaviParam.Companion.build(new ALambdaS0S4200000_12(enterMethod, enterFrom, str, user, currentUser, str2, 0)), null, 4, null);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZJ(final Context context, final User currentUser, final String enterFrom, final String enterMethod, final String str, String str2, final String str3, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoVirtualChangeFace ");
        sb.append(context);
        sb.append(",enterFrom=");
        sb.append(enterFrom);
        sb.append(",enterMethod=");
        sb.append(enterMethod);
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        if (!LJIILJJIL(context)) {
            return;
        }
        ProfileNaviServiceHelper.LJII(context);
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl$gotoVirtualChangeFace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                execute.cloneXService().start(context, ProfileNaviParam.Companion.build(new ALambdaS0S4110000_12(enterFrom, enterMethod, currentUser, str, str3, z, 0)), AFLambdaS365S0000000_12.get$arr$(459));
                return Unit.INSTANCE;
            }
        });
    }
}
