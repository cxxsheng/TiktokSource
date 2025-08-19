package com.ss.android.ugc.aweme.social.camera.service;

import X.C011Z;
import X.C1336310klm;
import X.C3075011a;
import X.C3076011b;
import X.C597002Ej;
import X.C597102Ek;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.camera.exp.FollowShootCutSameText;
import com.ss.android.ugc.aweme.social.camera.exp.FollowShootTakeSameText;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.social.feed.component.SocialCameraFollowShootFeedComponent;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SocialCameraFollowShootService implements ISocialCameraFollowShootService {
    public static final SocialCameraFollowShootService LIZ = new SocialCameraFollowShootService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(624));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SocialCameraFollowShootService$enterFromWhiteList$2) new Function0<List<String>>() { // from class: com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService$enterFromWhiteList$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object[]] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            String[] strArr = C597002Ej.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr2 = C597002Ej.LIZ;
            ?? r0 = (Object[]) settingsManager.getValueSafely("social_camera_follow_shoot_enter_from_white_list", String[].class, strArr2);
            if (r0 != 0) {
                strArr2 = r0;
            }
            return ArraysKt___ArraysKt.toMutableList(strArr2);
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((SocialCameraFollowShootService$pageWhiteList$2) new Function0<List<String>>() { // from class: com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService$pageWhiteList$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object[]] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            String[] strArr = C597102Ek.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr2 = C597102Ek.LIZ;
            ?? r0 = (Object[]) settingsManager.getValueSafely("social_camera_follow_shoot_page_white_list", String[].class, strArr2);
            if (r0 != 0) {
                strArr2 = r0;
            }
            return ArraysKt___ArraysKt.toMutableList(strArr2);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((SocialCameraFollowShootService$anchorIdBlackList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService$anchorIdBlackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = C011Z.LIZ;
            String[] strArr2 = (String[]) settingsManager.getValueSafely("social_camera_follow_anchor_id_black_list", String[].class, strArr);
            if (strArr2 != null) {
                return strArr2;
            }
            return strArr;
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((SocialCameraFollowShootService$effectIdBlackList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService$effectIdBlackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = C3075011a.LIZ;
            String[] strArr2 = (String[]) settingsManager.getValueSafely("social_camera_follow_effect_id_black_list", String[].class, strArr);
            if (strArr2 != null) {
                return strArr2;
            }
            return strArr;
        }
    });
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((SocialCameraFollowShootService$mvIdBlackList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService$mvIdBlackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = C3076011b.LIZ;
            String[] strArr2 = (String[]) settingsManager.getValueSafely("social_camera_follow_mv_id_black_list", String[].class, strArr);
            if (strArr2 != null) {
                return strArr2;
            }
            return strArr;
        }
    });

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final Pair<String, String> LJIIIIZZ(String str) {
        return LJIIJJI(LJIILIIL(str));
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final boolean LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return LJIIZILJ(aweme);
    }

    public static void LJIILLIIL(String str) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forbid jump social camera, reason: ");
        sb.append(str);
        socialLog.LIZLLL("SocialCameraFollowShootService", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final Pair<String, String> LJIIJJI(Aweme aweme) {
        String str;
        if (LJIIZILJ(aweme)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        return new Pair<>("if_social_diff", str);
    }

    public static Aweme LJIILIIL(String str) {
        Object next;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null) {
            return awemeById;
        }
        Iterator it = ((ArrayList) SocialCameraFollowShootFeedComponent.k).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Aweme) next;
    }

    public static String LJIILL(ISocialCameraFollowShootService.Page page) {
        switch (C1336310klm.LIZ[page.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return BrandService.INSTANCE.getString((String) FollowShootTakeSameText.LIZ.getValue());
            case 8:
            case 9:
                return BrandService.INSTANCE.getString((String) FollowShootCutSameText.LIZ.getValue());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static boolean LJIIZILJ(Aweme aweme) {
        Object obj;
        Integer numValueOf;
        AnchorInfo anchorInfo;
        String extra;
        if (aweme == null) {
            return false;
        }
        if (ABManager.getInstance().getBooleanValue(true, "enable_social_camera_follow_shoot_ignore_server", 31744, false)) {
            numValueOf = 1;
        } else {
            Integer num = aweme.cacheSocialCameraFollow;
            if (num != null) {
                numValueOf = Integer.valueOf(num.intValue());
            } else {
                Object obj2 = null;
                try {
                    anchorInfo = aweme.getAnchorInfo();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.se.SocialCameraFollowShootServiceKt", "getSocialCameraFollow", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                if (anchorInfo == null || (extra = anchorInfo.getExtra()) == null) {
                    return false;
                }
                Integer numValueOf2 = Integer.valueOf(new JSONObject(extra).optInt("social_camera_follow"));
                aweme.cacheSocialCameraFollow = numValueOf2;
                Result.m1866constructorimpl(numValueOf2);
                obj = numValueOf2;
                if (!Result.m1872isFailureimpl(obj)) {
                    obj2 = obj;
                }
                numValueOf = (Integer) obj2;
            }
        }
        if (numValueOf == null || numValueOf.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static String LJIILJJIL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append(str2);
        sb.append("\":\"([^\"]+)\"");
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb)).matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final void LIZJ(View view, ISocialCameraFollowShootService.Page page) {
        Intrinsics.checkNotNullParameter(page, "page");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeFollowBtnState page: ");
        sb.append(page);
        socialLog.LIZLLL("SocialCameraFollowShootService", StringBuilderCache.release(sb));
        if (view == null) {
            return;
        }
        LIZIZ(view, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vpt), page);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.dux.button.DuxButton r8, com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService.Page r9) {
        /*
            r7 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.utils.SocialLog r2 = com.ss.android.ugc.aweme.utils.SocialLog.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "changeFollowBtnState page: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SocialCameraFollowShootService"
            r2.LIZLLL(r0, r1)
            if (r8 != 0) goto L1f
            return
        L1f:
            android.content.Context r6 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.String r0 = LJIILL(r9)
            r8.setText(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.camera.exp.FollowShootButtonColor.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r1.length()
            if (r0 <= 0) goto L4b
            r0 = 1
            r5 = 0
            if (r0 == 0) goto L4b
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.Throwable -> L53
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L53
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L53
            goto L66
        L4b:
            r0 = 2131105366(0x7f061656, float:1.7823253E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r6, r0)
            goto L75
        L53:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.so.cam1.se.SocialCameraFollowShootService"
            java.lang.String r0 = "getFollowBtnColor"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L66:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L6d
            r5 = r1
        L6d:
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L4b
            int r0 = r5.intValue()
        L75:
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r8.setBackgroundTintList(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService.LJFF(com.bytedance.dux.button.DuxButton, com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService$Page):void");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final void LIZIZ(View view, TextView textView, ISocialCameraFollowShootService.Page page) {
        Context context;
        Intrinsics.checkNotNullParameter(page, "page");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeFollowBtnState page: ");
        sb.append(page);
        socialLog.LIZLLL("SocialCameraFollowShootService", StringBuilderCache.release(sb));
        if (view != null && (context = view.getContext()) != null) {
            if (textView != null) {
                textView.setText(LJIILL(page));
            }
            view.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f08171c));
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final boolean LJ(String str, String str2, ISocialCameraFollowShootService.EnterFrom enterFrom) {
        Aweme awemeLJIILIIL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!LJIJ(this, str2, enterFrom, null, null, null, null, 60) || (awemeLJIILIIL = LJIILIIL(str)) == null) {
            return false;
        }
        return LJIIZILJ(awemeLJIILIIL);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final void LJII(EventMapBuilder builder, String str, boolean z) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Pair<String, String> pairLJIIIIZZ = LJIIIIZZ(str);
        builder.appendParam(pairLJIIIIZZ.getFirst(), pairLJIIIIZZ.getSecond());
        if (z && LJIIZILJ(LJIILIIL(str))) {
            builder.appendParam("is_social_camera", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final void LJIIJ(EventMapBuilder builder, boolean z, Aweme aweme) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Pair<String, String> pairLJIIJJI = LJIIJJI(aweme);
        builder.appendParam(pairLJIIJJI.getFirst(), pairLJIIJJI.getSecond());
        if (z && LJIIZILJ(aweme)) {
            builder.appendParam("is_social_camera", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final boolean LIZ(String str, String str2, ISocialCameraFollowShootService.EnterFrom enterFrom) {
        Object objCreateFailure;
        Aweme awemeLJIILIIL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        try {
            objCreateFailure = Uri.parse(str2).getQuery();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.se.SocialCameraFollowShootService", "needJumpSocialCameraByUri", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str3 = (String) objCreateFailure;
        if (str3 == null || !LJIJ(this, LJIILJJIL(str3, "shoot_way"), enterFrom, null, null, LJIILJJIL(str3, "effect_id"), LJIILJJIL(str3, "mv_id"), 12) || (awemeLJIILIIL = LJIILIIL(str)) == null) {
            return false;
        }
        return LJIIZILJ(awemeLJIILIIL);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final boolean LJIIIZ(String str, String str2, ISocialCameraFollowShootService.EnterFrom enterFrom) {
        AnchorInfo anchorInfo;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!LJIJ(this, str2, enterFrom, null, str, null, null, 52)) {
            return false;
        }
        if (ABManager.getInstance().getBooleanValue(true, "enable_social_camera_follow_shoot_ignore_server", 31744, false)) {
            return true;
        }
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) SocialCameraFollowShootFeedComponent.k);
        String id = null;
        if (aweme != null && LJIIZILJ(aweme) && (anchorInfo = aweme.getAnchorInfo()) != null) {
            id = anchorInfo.getId();
        }
        return Intrinsics.areEqual(id, str);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    public final boolean LJI(String str, String str2, String str3, String str4, ISocialCameraFollowShootService.Page page) {
        Intrinsics.checkNotNullParameter(page, "page");
        Aweme awemeLJIILIIL = LJIILIIL(str);
        if (awemeLJIILIIL == null) {
            return false;
        }
        return LIZLLL(awemeLJIILIIL, str2, str3, str4, page);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService.Page r19) {
        /*
            r14 = this;
            java.lang.String r0 = "page"
            r9 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = 0
            if (r15 != 0) goto Lb
            return r5
        Lb:
            r12 = 0
            if (r16 == 0) goto L4b
            android.net.Uri r0 = android.net.Uri.parse(r16)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = r0.getQuery()     // Catch: java.lang.Throwable -> L1a
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1a
            goto L2d
        L1a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.so.cam1.se.SocialCameraFollowShootService"
            java.lang.String r2 = "needChangeFollowBtnToSocial"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L34
            r1 = r12
        L34:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L4b
            java.lang.String r0 = "shoot_way"
            java.lang.String r7 = LJIILJJIL(r1, r0)
            java.lang.String r0 = "effect_id"
            java.lang.String r11 = LJIILJJIL(r1, r0)
            java.lang.String r0 = "mv_id"
            java.lang.String r12 = LJIILJJIL(r1, r0)
            goto L4d
        L4b:
            r7 = r12
            r11 = r12
        L4d:
            if (r17 == 0) goto L51
            r7 = r17
        L51:
            r8 = 0
            if (r18 == 0) goto L56
            r12 = r18
        L56:
            r13 = 10
            r6 = r14
            r10 = r8
            boolean r0 = LJIJ(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r0 != 0) goto L61
            return r5
        L61:
            boolean r0 = LJIIZILJ(r15)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService$Page):boolean");
    }

    public static boolean LJIJ(SocialCameraFollowShootService socialCameraFollowShootService, String str, ISocialCameraFollowShootService.EnterFrom enterFrom, ISocialCameraFollowShootService.Page page, String str2, String str3, String str4, int i) {
        if ((i & 2) != 0) {
            enterFrom = null;
        }
        if ((i & 4) != 0) {
            page = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        socialCameraFollowShootService.getClass();
        if (enterFrom != null && !((List) LIZJ.getValue()).contains(enterFrom.getValue())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFrom ");
            sb.append(enterFrom);
            sb.append(" not in white list");
            LJIILLIIL(StringBuilderCache.release(sb));
            return false;
        }
        if (page != null && !((List) LIZLLL.getValue()).contains(page.getValue())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("page ");
            sb2.append(page);
            sb2.append(" not in white list");
            LJIILLIIL(StringBuilderCache.release(sb2));
            return false;
        }
        if (str != null && !ArraysKt___ArraysKt.contains((String[]) LIZIZ.getValue(), str)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("shootWay ");
            sb3.append(str);
            sb3.append(" not in white list");
            LJIILLIIL(StringBuilderCache.release(sb3));
            return false;
        }
        if (str2 != null && ArraysKt___ArraysKt.contains((String[]) LJ.getValue(), str2)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("anchorInfoId ");
            sb4.append(str2);
            sb4.append(" in black list");
            LJIILLIIL(StringBuilderCache.release(sb4));
            return false;
        }
        if (str3 != null && ArraysKt___ArraysKt.contains((String[]) LJFF.getValue(), str3)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("effect id ");
            sb5.append(str3);
            sb5.append(" in black list");
            LJIILLIIL(StringBuilderCache.release(sb5));
            return false;
        }
        if (str4 != null && ArraysKt___ArraysKt.contains((String[]) LJI.getValue(), str4)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("mvId id ");
            sb6.append(str4);
            sb6.append(" in black list");
            LJIILLIIL(StringBuilderCache.release(sb6));
            return false;
        }
        return true;
    }
}
