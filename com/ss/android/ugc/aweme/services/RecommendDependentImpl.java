package com.ss.android.ugc.aweme.services;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.face2face.Face2FacePermissionActivity;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.friends.service.IRecommendDependentService;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendDependentImpl extends BaseRecommendDependentImpl {
    public static volatile RecommendDependentImpl singletonServiceImplInstanceOfSPI;

    public static RecommendDependentImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (RecommendDependentImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new RecommendDependentImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IRecommendDependentService createIRecommendDependentServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendDependentService.class, z);
        if (serviceFromMap != null) {
            return (IRecommendDependentService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.services.BaseRecommendDependentImpl, com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void inviteFriends(Activity activity, TokenShareDialogParams tokenShareDialogParams) {
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        if (activity != null) {
            CommandServiceImpl.LIZJ().inviteFriends(activity, tokenShareDialogParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.BaseRecommendDependentImpl, com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void inviteFriendsByChannel(Activity activity, TokenShareDialogParams tokenShareDialogParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        CommandServiceImpl.LIZJ().inviteFriendsByChannel(activity, tokenShareDialogParams);
    }

    @Override // com.ss.android.ugc.aweme.services.BaseRecommendDependentImpl
    public void addFriendFaceToFace(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intent intent = new Intent(context, (Class<?>) Face2FacePermissionActivity.class);
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("enter_type", -1);
        intent.putExtra("face_to_face_enter_from_log", "");
        intent.putExtra("face_to_face_enter_method_log", "");
        intent.putExtra("ext_mob_params", (Serializable) null);
        intent.putExtra("ext_params", (Serializable) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.BaseRecommendDependentImpl, com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void inviteFriendsWithoutPanel(Activity activity, TokenShareDialogParams tokenShareDialogParams, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        CommandServiceImpl.LIZJ().LJJIFFI(activity, tokenShareDialogParams, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.BaseRecommendDependentImpl
    public void inviteFriendsByChannel(String channel, Activity activity, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str2 == null) {
            str2 = "";
        }
        TokenShareDialogParams tokenShareDialogParams = new TokenShareDialogParams(str2, "", 0, false, -1, null, null);
        tokenShareDialogParams.setTargetChannelKey(channel);
        CommandServiceImpl.LIZJ().inviteFriendsByChannel(activity, tokenShareDialogParams);
    }
}
