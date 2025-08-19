package com.ss.android.ugc.aweme.share.improve.ui.download;

import X.InterfaceC1094210eTI;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.utils.CommandAndUrlZipperKt;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class ShareDownloadExtensionsKt {
    public static void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final float f = 0.75f;
        final float f2 = 1.0f;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.07lq
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    view2.setAlpha(f2);
                    return false;
                }
                view2.setAlpha(f);
                return false;
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0013 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZ(X.InterfaceC1094210eTI r2, boolean r3) {
        /*
            java.lang.String r0 = "channel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r2 = r2.key()
            int r0 = r2.hashCode()
            r1 = 2131253813(0x7f085a35, float:1.8124339E38)
            switch(r0) {
                case -929929834: goto L64;
                case -791575966: goto L56;
                case 3616: goto L48;
                case 92896879: goto L3c;
                case 108102557: goto L2e;
                case 113011944: goto L20;
                case 1395773741: goto L14;
                default: goto L13;
            }
        L13:
            return r1
        L14:
            java.lang.String r0 = "save_album"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            r1 = 2131247399(0x7f084127, float:1.811133E38)
            return r1
        L20:
            java.lang.String r0 = "weibo"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            if (r3 == 0) goto L72
            r1 = 2131253816(0x7f085a38, float:1.8124345E38)
            return r1
        L2e:
            java.lang.String r0 = "qzone"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            if (r3 == 0) goto L76
            r1 = 2131253788(0x7f085a1c, float:1.8124288E38)
            return r1
        L3c:
            java.lang.String r0 = "album"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            r1 = 2131253660(0x7f08599c, float:1.8124029E38)
            return r1
        L48:
            java.lang.String r0 = "qq"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            if (r3 == 0) goto L7a
            r1 = 2131253780(0x7f085a14, float:1.8124272E38)
            return r1
        L56:
            java.lang.String r0 = "weixin"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            if (r3 != 0) goto L13
            r1 = 2131253744(0x7f0859f0, float:1.8124199E38)
            return r1
        L64:
            java.lang.String r0 = "weixin_moments"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            if (r3 == 0) goto L7e
            r1 = 2131253814(0x7f085a36, float:1.812434E38)
            return r1
        L72:
            r1 = 2131253817(0x7f085a39, float:1.8124347E38)
            return r1
        L76:
            r1 = 2131253789(0x7f085a1d, float:1.812429E38)
            return r1
        L7a:
            r1 = 2131253781(0x7f085a15, float:1.8124274E38)
            return r1
        L7e:
            r1 = 2131253815(0x7f085a37, float:1.8124343E38)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt.LIZ(X.0eTI, boolean):int");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final int LIZIZ(InterfaceC1094210eTI channel, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        String strKey = channel.key();
        switch (strKey.hashCode()) {
            case -929929834:
                if (strKey.equals("weixin_moments")) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061903);
                }
                break;
            case -791575966:
                if (strKey.equals("weixin")) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061903);
                }
                break;
            case 3616:
                if (strKey.equals("qq")) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0618fb);
                }
                break;
            case 92896879:
                if (strKey.equals("album")) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060156);
                }
                break;
            case 108102557:
                if (strKey.equals("qzone")) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0618fc);
                }
                break;
            case 113011944:
                if (strKey.equals("weibo")) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061904);
                }
                break;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061903);
    }

    public static final void LJ(final Context context, Observable<Command> commandObservable, final String desc, final String channel, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commandObservable, "commandObservable");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(channel, "channel");
        CommandAndUrlZipperKt.LIZIZ(commandObservable, new Function1<Command, Unit>() { // from class: com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt$realShareCommand$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Command command) {
                String strReplace$default;
                Command it = command;
                Intrinsics.checkNotNullParameter(it, "it");
                String tokenTemplate = it.getTokenTemplate();
                if (tokenTemplate != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(tokenTemplate, "{0}", desc, false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                String str2 = "";
                if (strReplace$default == null) {
                    strReplace$default = "";
                }
                ShareProxyService.extService().LJJIII(context, strReplace$default, str);
                String commmandV2 = it.getCommmandV2();
                if (commmandV2 == null) {
                    commmandV2 = "";
                }
                String command2 = it.getCommand();
                if (command2 == null) {
                    command2 = "";
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) commmandV2, (CharSequence) command2, false, 2, (Object) null)) {
                    ShareExtService shareExtServiceExtService = ShareProxyService.extService();
                    Context context2 = context;
                    String command3 = it.getCommand();
                    if (command3 != null) {
                        str2 = command3;
                    }
                    shareExtServiceExtService.markLocalCommand(context2, str2);
                } else {
                    ShareExtService shareExtServiceExtService2 = ShareProxyService.extService();
                    Context context3 = context;
                    String commmandV22 = it.getCommmandV2();
                    if (commmandV22 != null) {
                        str2 = commmandV22;
                    }
                    shareExtServiceExtService2.markLocalCommand(context3, str2);
                }
                ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(channel), context);
                return Unit.INSTANCE;
            }
        }, AFLambdaS326S0000000_28.get$arr$(498));
    }

    public static final void LIZLLL(Boolean bool, Boolean bool2, Aweme aweme, String enterFrom, String panelType, String platform, Function1<? super EventMapBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(platform, "platform");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (bool != null) {
            eventMapBuilderNewBuilder.appendParam("is_video_share", bool.booleanValue() ? 1 : 0);
        }
        if (bool2 != null) {
            eventMapBuilderNewBuilder.appendParam("is_code_share", bool2.booleanValue() ? 1 : 0);
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.authorUserId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("panel_type", panelType);
        eventMapBuilderNewBuilder.appendParam("platform", platform);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt", "com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt", "mobDownloadPanelShow", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", ProfileManager.VERSION);
    }

    public static final void LIZJ(boolean z, boolean z2, Aweme aweme, String enterFrom, String panelType, String platform, String target, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(target, "target");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_video_share", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_code_share", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_downloading", z3 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_download_finish", z4 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.authorUserId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("target", target);
        eventMapBuilderNewBuilder.appendParam("panel_type", panelType);
        eventMapBuilderNewBuilder.appendParam("platform", platform);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt", "com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt", "mobDownloadPanelClick", "(ZZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", ProfileManager.VERSION);
    }
}
