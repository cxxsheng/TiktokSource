package com.ss.android.ugc.aweme.im.sdk.chat.gameinvite;

import X.C0FEA;
import X.C559630LqQ;
import Y.AActionS422S0200000_48;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGameInviteShareConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class OpenPlatformSchemaUtils {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("dfjzmoba");

    public static void LIZJ(IMGameShareInviteContent iMGameShareInviteContent, String str) {
        String str2;
        Map<String, String> extra = iMGameShareInviteContent.getExtra();
        Object obj = "";
        if (extra == null || (str2 = extra.get("link_id")) == null) {
            str2 = "";
        }
        Integer gameId = iMGameShareInviteContent.getGameId();
        if (gameId != null) {
            obj = gameId;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        eventMapBuilderNewBuilder.appendParam("link_id", str2);
        eventMapBuilderNewBuilder.appendParam("game_app_id", obj);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("camp_jump_loading", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils", "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils", "reportJumpLoading", "(Lcom/ss/android/ugc/aweme/im/sdk/chat/model/IMGameShareInviteContent;Ljava/lang/String;)V", "0");
    }

    public static Observable LIZ(Activity activity, IMGameShareInviteContent gameShareInviteContent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(gameShareInviteContent, "gameShareInviteContent");
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LoadingStatusCanCloseDialog loadingStatusCanCloseDialog = new LoadingStatusCanCloseDialog(activity, publishSubjectCreate);
        Observable map = Observable.just(TuplesKt.to(activity, gameShareInviteContent)).doOnNext(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(loadingStatusCanCloseDialog, gameShareInviteContent, 52), 31)).observeOn(ImThreadManager.LIZLLL()).flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS918S0100000_34(gameShareInviteContent, 802), 9)).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(gameShareInviteContent, loadingStatusCanCloseDialog, 53), 31)).takeUntil(publishSubjectCreate).doOnError(new AConsumerS135S0100000_48((Function1) new ALambdaS270S0300000_48(gameShareInviteContent, loadingStatusCanCloseDialog, activity, 10), 31)).doOnDispose(new AActionS422S0200000_48(gameShareInviteContent, loadingStatusCanCloseDialog, 0)).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(activity, 187), 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static int LIZIZ(Context context, String str) {
        List<String> listLIZIZ = ImGameInviteShareConfig.LIZ().LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = LIZ;
        }
        if (!CollectionsKt___CollectionsKt.contains(listLIZIZ, Uri.parse(str).getScheme())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("game scheme is not include in game whiteList ");
            sb.append(str);
            IMLog.i(StringBuilderCache.release(sb));
            String strLIZJ = ImGameInviteShareConfig.LIZ().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = C0FEA.LIZ(R.string.__res_0x7f114029);
            }
            DmtToast.makeNeutralToast(context, strLIZJ).show();
            return IMGameShareInviteContent.JumpGameResult.FAIL.getValue();
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            IMLog.i("open game app success");
            return IMGameShareInviteContent.JumpGameResult.SUCCESS.getValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.gam34.ope153", "jutthiapp", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            IMLog.LIZJ("open game app failed");
            return IMGameShareInviteContent.JumpGameResult.FAIL.getValue();
        }
    }
}
