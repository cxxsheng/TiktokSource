package com.ss.android.ugc.aweme.im.sdk.module.session;

import X.C1760210vnU;
import X.C1851220yAH;
import X.C1853500yDx;
import X.C8284035j;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "后续重构实验开启无问题后下掉此处实现")
/* loaded from: classes31.dex */
public final class StoryColorRingUtil {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(552));

    public static Integer LIZJ(String str) {
        C1760210vnU c1760210vnULJIILIIL;
        if (str == null || (c1760210vnULJIILIIL = C1853500yDx.LIZIZ.LJIILIIL(str)) == null || !(!c1760210vnULJIILIIL.LIZIZ)) {
            return null;
        }
        return Integer.valueOf(c1760210vnULJIILIIL.LIZLLL);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r4 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo r12) {
        /*
            boolean r1 = com.ss.android.ugc.aweme.im.sdk.relations.vh.EnableSkylightVHRefactor.LIZ()
            r3 = 0
            r0 = 0
            if (r1 == 0) goto L48
            boolean r1 = r12 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r12 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo) r12
            com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo r4 = LIZ(r12, r0)
            if (r4 != 0) goto L3d
        L14:
            return r3
        L15:
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo
            if (r0 == 0) goto L14
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo r12 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo) r12
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo r4 = new com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo
            r5 = 0
            java.lang.String r10 = r12.LJIILLIIL(r3)
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon r0 = r12.LJIILJJIL()
            if (r0 == 0) goto L46
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.setting.IMLiveStaticBorderExp.LIZ()
            if (r0 == 0) goto L46
            r11 = 1
        L34:
            r12 = 31
            r6 = r5
            r7 = r5
            r8 = r5
            r9 = r5
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
        L3d:
            X.0yDx r1 = X.C1853500yDx.LIZIZ
            com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene r0 = com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene.SKY_LINE
            int r0 = r1.LJIIJ(r0, r4)
            return r0
        L46:
            r11 = 0
            goto L34
        L48:
            boolean r1 = r12 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo
            if (r1 == 0) goto L7a
            java.util.Map<java.lang.String, java.lang.Integer> r1 = com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
        L5e:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "getColorRingStyle style = "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r1 = "skylight_color_ring"
            com.ss.android.agilelogger.ALog.d(r1, r2)
            if (r0 == 0) goto L79
            int r3 = r0.intValue()
        L79:
            return r3
        L7a:
            boolean r1 = r12 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo
            if (r1 == 0) goto L5e
            java.util.Map<java.lang.String, java.lang.Integer> r1 = com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LIZ
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo r12 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo) r12
            java.lang.String r0 = r12.LJIILLIIL(r3)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LIZIZ(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo):int");
    }

    public static boolean LIZLLL(int i, String iconId) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        if (C8284035j.LIZ() && !CloseFriendsRelationService.LIZIZ.LIZ()) {
            C1851220yAH.LIZ.getClass();
            if (!C1851220yAH.LIZJ(i, 1, iconId)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJFF(int i, String str) {
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onColorRingStyleChange uid = ");
        sb.append(str);
        sb.append(", style = ");
        sb.append(i);
        ALog.d("skylight_color_ring", StringBuilderCache.release(sb));
        LIZ.put(str, Integer.valueOf(i));
    }

    public static SkylightColorRingInfo LIZ(IconInfo iconInfo, String str) {
        String strRelease;
        Intrinsics.checkNotNullParameter(iconInfo, "<this>");
        if (iconInfo.LJJI() == TopWindowType.CloseFriend.getType()) {
            strRelease = AccountProxyService.userService().getCurUserId();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iconInfo.LJJI());
            sb.append('_');
            sb.append(AccountProxyService.userService().getCurUserId());
            strRelease = StringBuilderCache.release(sb);
        }
        int iLJJI = iconInfo.LJJI();
        Boolean boolLJIJJLI = iconInfo.LJIJJLI();
        C1851220yAH c1851220yAH = C1851220yAH.LIZ;
        int iLJJI2 = iconInfo.LJJI();
        String strValueOf = String.valueOf(iconInfo.LJJIFFI());
        c1851220yAH.getClass();
        return new SkylightColorRingInfo(str, Integer.valueOf(iLJJI), boolLJIJJLI, Boolean.valueOf(C1851220yAH.LIZLLL(iLJJI2, strValueOf)), Boolean.valueOf(LIZLLL(iconInfo.LJJI(), String.valueOf(iconInfo.LJJIFFI()))), strRelease, false, 64);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f1  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(android.view.View r32, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo r33) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil.LJ(android.view.View, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo):boolean");
    }
}
