package com.ss.android.ugc.aweme.feed.quick.helper;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C20523615Cl;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.popview.AfterSharePopViewTrigger;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.settings.PushGuidePopViewExperiment;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class AfterSharePushGuideHelper {
    public static final AfterSharePushGuideHelper LIZ = new AfterSharePushGuideHelper();
    public static final Context LIZIZ = AppContextManager.INSTANCE.getApplicationContext();
    public static final List<ShareCompleteEvent> LIZJ = new ArrayList();
    public static WeakReference<Function1<Boolean, Unit>> LIZLLL;

    public static Map LIZIZ(PushGuideHeaderContentModel pushGuideHeaderContentModel) throws JSONException {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("event_author_name", pushGuideHeaderContentModel.getTitle());
            jSONObject2.put("event_author_avatar_url", pushGuideHeaderContentModel.getAvatarUrl());
            jSONObject.put("string_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.h.AfterSharePushGuideHelper", "buildSelectFriendModelExtraData", "org/json/JSONException", ProfileManager.VERSION);
        }
        map.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[PHI: r12
      0x0059: PHI (r12v3 java.lang.String) = (r12v1 java.lang.String), (r12v4 java.lang.String) binds: [B:20:0x0057, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(android.content.Context r18, com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent r19) {
        /*
            r0 = r19
            com.ss.android.ugc.aweme.im.service.model.IMContact r2 = r0.contact
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            r3 = 2131827105(0x7f1119a1, float:1.9287113E38)
            r9 = 0
            java.lang.String r13 = ""
            r0 = r18
            if (r1 == 0) goto L7f
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            com.ss.android.ugc.aweme.im.service.model.IMUser r2 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r2
            r1.getClass()
            com.ss.android.ugc.aweme.profile.model.User r2 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion.LIZLLL(r2)
            com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel r4 = new com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel
            java.lang.String r1 = ""
            java.lang.String r5 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r2, r1)
            if (r0 == 0) goto L2b
            java.lang.String r6 = r0.getString(r3)
            if (r6 != 0) goto L2c
        L2b:
            r6 = r13
        L2c:
            r7 = 0
            r10 = 0
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r2.getAvatarThumb()
            if (r1 == 0) goto L40
            java.util.List r1 = r1.getUrlList()
            if (r1 == 0) goto L40
            java.lang.Object r9 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            java.lang.String r9 = (java.lang.String) r9
        L40:
            java.lang.String r11 = "only_friend"
            r8 = 2147483647(0x7fffffff, float:NaN)
            r12 = r7
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
        L49:
            com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel r11 = new com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel
            if (r0 == 0) goto L56
            r1 = 2131827104(0x7f1119a0, float:1.9287111E38)
            java.lang.String r12 = r0.getString(r1)
            if (r12 != 0) goto L59
        L56:
            r12 = r13
            if (r0 == 0) goto L63
        L59:
            r1 = 2131827103(0x7f11199f, float:1.928711E38)
            java.lang.String r0 = r0.getString(r1)
            if (r0 == 0) goto L63
            r13 = r0
        L63:
            r14 = 0
            r17 = 0
            java.lang.String r18 = "all"
            r15 = 2147483647(0x7fffffff, float:NaN)
            r16 = r14
            r19 = r14
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = 2
            com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel[] r1 = new com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel[r0]
            r1[r17] = r4
            r0 = 1
            r1[r0] = r11
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            return r0
        L7f:
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r1 == 0) goto Lb7
            com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel r4 = new com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel
            com.ss.android.ugc.aweme.im.service.model.IMConversation r2 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r2
            java.lang.String r5 = r2.getConversationName()
            if (r5 != 0) goto L8e
            r5 = r13
        L8e:
            if (r0 == 0) goto L96
            java.lang.String r6 = r0.getString(r3)
            if (r6 != 0) goto L97
        L96:
            r6 = r13
        L97:
            r7 = 0
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r2.getConversationAvatar()
            if (r1 == 0) goto Laa
            java.util.List r1 = r1.getUrlList()
            if (r1 == 0) goto Laa
            java.lang.Object r9 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            java.lang.String r9 = (java.lang.String) r9
        Laa:
            java.lang.String r11 = "only_friend"
            r8 = 2147483647(0x7fffffff, float:NaN)
            r10 = 1
            r4 = r4
            r9 = r9
            r12 = r7
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L49
        Lb7:
            X.15Eb r1 = com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel.Companion
            r1.getClass()
            com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel r4 = X.C20527815Eb.LIZ()
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.helper.AfterSharePushGuideHelper.LIZ(android.content.Context, com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent):java.util.List");
    }

    public final void LIZJ(ShareCompleteEvent data, Context context, Function1<? super Boolean, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context == null) {
            return;
        }
        while ((context instanceof ContextWrapper) && !(context instanceof FragmentActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof FragmentActivity) {
            List<Fragment> fragments = ((FragmentActivity) context).getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            LIZLLL(data, (Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) fragments), callback);
        }
    }

    public final void LIZLLL(ShareCompleteEvent data, Fragment fragment, Function1<? super Boolean, Unit> function1) throws JSONException {
        Context context;
        Map mapLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, String> mapLIZIZ2 = null;
        if (PushGuidePopViewExperiment.LIZ() && fragment != null) {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Bundle bundle = new Bundle();
            List listLIZ = LIZ(fragmentActivityRequireActivity, data);
            if (!listLIZ.isEmpty() && (mapLIZIZ = LIZIZ((PushGuideHeaderContentModel) listLIZ.get(0))) != null) {
                for (Map.Entry entry : mapLIZIZ.entrySet()) {
                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                }
            }
            AfterSharePopViewTrigger afterSharePopViewTrigger = AfterSharePopViewTrigger.LIZ;
            afterSharePopViewTrigger.getClass();
            PopViewManager.LJIIIIZZ(fragmentActivityRequireActivity, new String[]{C0LNW.LIZ(afterSharePopViewTrigger)}, new ALambdaS873S0100000_42(bundle, 203));
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivityRequireActivity, fragmentActivityRequireActivity), afterSharePopViewTrigger);
            return;
        }
        if (!PushService.createIPushApibyMonsterPlugin(false).isPitayaReady()) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        C20523615Cl c20523615Cl = C20523615Cl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(data.enterFrom);
        sb.append("after_share");
        c20523615Cl.LIZ("after_share_im", StringBuilderCache.release(sb), new AfterSharePushGuideHelper$onAfterShare$1(this));
        if (data.isFromSearchMore) {
            ((ArrayList) LIZJ).add(data);
            LIZLLL = new WeakReference<>(function1);
            return;
        }
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        List<PushGuideHeaderContentModel> listLIZ2 = LIZ(context, data);
        if (!listLIZ2.isEmpty()) {
            mapLIZIZ2 = LIZIZ(listLIZ2.get(0));
        }
        c20523615Cl.LIZIZ("after_share_im", fragment, listLIZ2, mapLIZIZ2, function1, null);
    }
}
