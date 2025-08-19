package com.ss.android.ugc.aweme.im.abtest;

import X.C1728540uyP;
import X.C1736950vBy;
import X.C1737150vCI;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C579310Mh4;
import X.InterfaceC1123430fEQ;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class PushEnterChatStrategy {
    public static int LIZ;

    @JvmStatic
    public static final void LJFF() {
        PlatformAbility.LIZIZ.getApplication().LJ().subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(13), 20));
    }

    public static boolean LIZLLL() {
        boolean z;
        boolean zIsAppHot = PlatformAbility.LIZIZ.getApplication().isAppHot();
        if (!zIsAppHot && LIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isColdBoot=");
        sb.append(z);
        sb.append(", isAppHot=");
        sb.append(zIsAppHot);
        sb.append(", appExitTimes=");
        sb.append(LIZ);
        LJ(StringBuilderCache.release(sb));
        return z;
    }

    public static void LJ(String str) {
        IMLog.i("PushEnterChatStrategy", str);
    }

    public static boolean LIZ(C1737150vCI c1737150vCI) {
        final String str;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (c1737150vCI != null && (str = c1737150vCI.LIZIZ) != null) {
            IMExtKt.LJIJJLI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.abtest.PushEnterChatStrategy$chatTypeIsFormatChat$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Uri uri = Uri.parse(str);
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    String queryParameter = uri.getQueryParameter("client_chat_type");
                    T t2 = queryParameter;
                    if (queryParameter == null) {
                        t2 = "";
                    }
                    objectRef2.element = t2;
                    return Unit.INSTANCE;
                }
            }, (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
        }
        return Intrinsics.areEqual(objectRef.element, GeckoXAdapter.DEFAULT_BUCKET_ID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZJ(C1737150vCI c1737150vCI) {
        String str;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (c1737150vCI != null && (str = c1737150vCI.LIZIZ) != null) {
            IMExtKt.LJIJJLI(new ALambdaS178S1100000_1(str, (String) objectRef, (Ref.ObjectRef<String>) 30), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
        }
        return (String) objectRef.element;
    }

    public static Pair LIZIZ(int i, String str) {
        Activity activityLIZ = C1728540uyP.LIZ();
        C579310Mh4.LIZJ().getClass();
        int i2 = 13;
        if (C1736950vBy.LJI(activityLIZ, false, false)) {
            LJ("checkAndPickEnterFrom current activity is chat");
            C579310Mh4.LIZJ().getClass();
            SessionInfo sessionInfoLJJIZ = C1754270vdu.LIZIZ().LJJIZ(activityLIZ, false, false);
            if (sessionInfoLJJIZ != null && Intrinsics.areEqual(sessionInfoLJJIZ.getConversationId(), str)) {
                LJ("checkAndPickEnterFrom current is same conversation");
                if (i == 0 && activityLIZ != null) {
                    Intent intent = new Intent(activityLIZ, activityLIZ.getClass());
                    InterfaceC1123430fEQ ug = PlatformAbility.LIZIZ.getUg();
                    Application applicationLIZIZ = C1740710vI2.LIZIZ();
                    Intent intent2 = activityLIZ.getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                    ug.LJIJ(applicationLIZIZ, intent, intent2);
                }
                return new Pair(Boolean.FALSE, 13);
            }
            i2 = 14;
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(android.content.Context r82, java.lang.String r83, java.lang.String r84, java.lang.String r85, int r86, X.C1737150vCI r87, int r88) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.abtest.PushEnterChatStrategy.LJI(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, X.0vCI, int):boolean");
    }
}
