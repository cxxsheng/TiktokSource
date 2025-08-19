package com.ss.android.ugc.aweme.im.sdk.group.utils;

import X.C1723450uqC;
import X.C1750380vXd;
import X.C1845760y1T;
import X.C580120MiN;
import X.InterfaceC1732920v5T;
import Y.AContinuationS661S0100000_9;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS62S0500000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class ShareAction {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String conversationId, Function1 function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        String strLJJJJLL = ConversationExtKt.LJJJJLL(C1723450uqC.LIZ().LJII(conversationId));
        if (!TextUtils.isEmpty(strLJJJJLL)) {
            function1.invoke(strLJJJJLL);
        } else {
            C1750380vXd.LIZ.generateGroupNumber(conversationId).continueWith(new AContinuationS661S0100000_9(function1, 5), Task.UI_THREAD_EXECUTOR);
        }
    }

    @JvmStatic
    public static final boolean LIZLLL(ShareParams shareParams, Function2<? super Boolean, ? super Aweme, Unit> function2) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(shareParams.c);
        if (awemeExtractAwemeFromSharePackage == null) {
            awemeExtractAwemeFromSharePackage = platformAbility.getAweme().getAwemeById(shareParams.a);
        }
        BaseContent baseContent = null;
        platformAbility.getPlayable().LIZ(awemeExtractAwemeFromSharePackage, null);
        SharePackage sharePackage = shareParams.c;
        List<IMContact> list = shareParams.b;
        String str = shareParams.e;
        Serializable serializable = shareParams.d;
        if (serializable instanceof BaseContent) {
            baseContent = (BaseContent) serializable;
        }
        boolean zLJFF = C1845760y1T.LJFF(list, str, sharePackage, baseContent, shareParams.f, shareParams.i);
        SharePackage sharePackage2 = shareParams.c;
        if (sharePackage2 != null) {
            List<IMContact> list2 = shareParams.b;
            Intrinsics.checkNotNull(list2);
            C580120MiN.LIZIZ(sharePackage2, string, list2);
        }
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(zLJFF), awemeExtractAwemeFromSharePackage);
        }
        return zLJFF;
    }

    @JvmStatic
    public static final void LIZIZ(Context context, ShareParams shareParams, Function2<? super Boolean, ? super Aweme, Unit> shareResultCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intrinsics.checkNotNullParameter(shareResultCallback, "shareResultCallback");
        LIZJ(context, shareParams, null, shareResultCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    @JvmStatic
    public static final void LIZJ(Context context, ShareParams shareParams, Function2<? super Boolean, ? super Aweme, Unit> function2, Function2<? super Boolean, ? super Aweme, Unit> shareResultCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intrinsics.checkNotNullParameter(shareResultCallback, "shareResultCallback");
        List<IMContact> list = shareParams.b;
        if (list != null && !list.isEmpty()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            ?? ExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(shareParams.c);
            objectRef.element = ExtractAwemeFromSharePackage;
            if (ExtractAwemeFromSharePackage == 0) {
                objectRef.element = platformAbility.getAweme().getAwemeById(shareParams.a);
            }
            InterfaceC1732920v5T privacy = platformAbility.getPrivacy();
            Aweme aweme = (Aweme) objectRef.element;
            List<IMContact> list2 = shareParams.b;
            Intrinsics.checkNotNull(list2);
            privacy.LJIIIZ(aweme, list2, new ALambdaS62S0500000_36(context, (Context) shareParams, (ShareParams) function2, shareResultCallback, (Function2<? super Boolean, ? super Aweme, Unit>) objectRef, (Ref.ObjectRef<Aweme>) 2));
            return;
        }
        IMLog.i("list is null or empty");
    }
}
