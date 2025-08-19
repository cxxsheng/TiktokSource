package com.ss.android.ugc.aweme.share.utils;

import X.C1093370eRw;
import X.C1094630eTy;
import X.C1094720eU7;
import X.C1109570es4;
import X.C1440650nU4;
import X.C20648215kD;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV3;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.command.ShareCommandApi;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareCommandManager {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static String LIZIZ(int i) {
        if (i < 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('{');
            sb.append(i);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('{');
        sb2.append(i + 1);
        sb2.append('}');
        return StringBuilderCache.release(sb2);
    }

    public static String LIZ(String str) {
        if (str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case 3059573:
                if (!str.equals("copy")) {
                    return "";
                }
                return "un_auto";
            case 328678635:
                if (!str.equals("share_publish_video")) {
                    return "";
                }
                return "auto";
            case 409478171:
                if (!str.equals("share_video")) {
                    return "";
                }
                return "auto";
            case 1505171575:
                if (!str.equals("copy_code")) {
                    return "";
                }
                return "un_auto";
            default:
                return "";
        }
    }

    public static void LIZLLL(C1094720eU7 config, Context context, C1094630eTy c1094630eTy) {
        Maybe maybeLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        CommandMessage commandMessage = config.LJI;
        if (commandMessage instanceof CommandMessageV1) {
            Intrinsics.checkNotNull(commandMessage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.backflow.command.CommandMessageV1");
            C1440650nU4 c1440650nU4 = new C1440650nU4(((CommandMessageV1) commandMessage).getSchema());
            for (Map.Entry<String, String> entry : config.LIZIZ.entrySet()) {
                c1440650nU4.LIZLLL(entry.getKey(), entry.getValue());
            }
            CommandMessage commandMessage2 = config.LJI;
            Intrinsics.checkNotNull(commandMessage2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.backflow.command.CommandMessageV1");
            String strLJ = c1440650nU4.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
            ((CommandMessageV1) commandMessage2).setSchema(strLJ);
        }
        LIZ = System.currentTimeMillis();
        C20648215kD.LJ(config.LJIILJJIL, "share_command_click_button", null, 6);
        C20648215kD c20648215kD = config.LJIILJJIL;
        c20648215kD.LIZJ("share_command_gen_command", c20648215kD.toString());
        HashMap map = new HashMap();
        String str = config.LJIILL;
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        map.put("schema_type", Integer.valueOf(config.LJFF));
        C1093370eRw.LIZIZ(map);
        Command command = config.LJIIL;
        if (command != null && command.getCommand() != null && command.getCommmandV2() != null && command.getTokenTemplate() != null) {
            LIZJ(config, context, command, c1094630eTy);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("async get share command success, command: ");
            sb.append(command);
            CrashlyticsWrapper.log(4, "ShareCommandManager", StringBuilderCache.release(sb));
            return;
        }
        CommandMessage commandMessage3 = config.LJI;
        if (commandMessage3 instanceof CommandMessageV2) {
            Intrinsics.checkNotNull(commandMessage3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.backflow.command.CommandMessageV2");
            CommandMessageV2 commandMessageV2 = (CommandMessageV2) commandMessage3;
            ShareCommandApi shareCommandApi = C1109570es4.LIZ;
            int i = config.LJFF;
            String objectId = commandMessageV2.getObjectId();
            maybeLIZ = C1109570es4.LIZ(i, "", commandMessageV2.getShareScene(), objectId, "", config.LJIIJJI, commandMessageV2.getActivityInfo());
        } else if (commandMessage3 instanceof CommandMessageV3) {
            Intrinsics.checkNotNull(commandMessage3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.backflow.command.CommandMessageV3");
            CommandMessageV3 commandMessageV3 = (CommandMessageV3) commandMessage3;
            ShareCommandApi shareCommandApi2 = C1109570es4.LIZ;
            maybeLIZ = C1109570es4.LIZ(config.LJFF, commandMessageV3.getSchema(), commandMessageV3.getShareScene(), commandMessageV3.getObjectId(), LIZ(config.LJII), config.LJIIJJI, commandMessageV3.getActivityInfo());
        } else {
            Intrinsics.checkNotNull(commandMessage3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.backflow.command.CommandMessageV1");
            CommandMessageV1 commandMessageV1 = (CommandMessageV1) commandMessage3;
            ShareCommandApi shareCommandApi3 = C1109570es4.LIZ;
            maybeLIZ = C1109570es4.LIZ(config.LJFF, commandMessageV1.getSchema(), "", commandMessageV1.getObjectId(), LIZ(config.LJII), config.LJIIJJI, commandMessageV1.getActivityInfo());
        }
        Maybe<T> maybeSubscribeOn = maybeLIZ.LJIILL(TimeUnit.SECONDS).LJIIJJI().subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        Maybe maybeObserveOn = maybeSubscribeOn.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeObserveOn, "observeOn(...)");
        maybeObserveOn.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS265S0300000_42(config, context, c1094630eTy, 16), 98), new AConsumerS129S0100000_42((Function1) new ALambdaS265S0300000_42(config, c1094630eTy, context, 17), 98));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final X.C1094720eU7 r18, android.content.Context r19, com.ss.android.ugc.aweme.feed.share.command.Command r20, final X.C1094630eTy r21) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.utils.ShareCommandManager.LIZJ(X.0eU7, android.content.Context, com.ss.android.ugc.aweme.feed.share.command.Command, X.0eTy):void");
    }
}
