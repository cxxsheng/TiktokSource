package com.ss.android.ugc.aweme.im.group.impl.business.create;

import X.C087S;
import X.C0UTT;
import X.C1832630xgI;
import X.C1832640xgJ;
import X.C1832660xgL;
import X.C1832670xgM;
import X.C1832700xgP;
import X.C1832900xgj;
import X.C963760b4t;
import X.C964140b5V;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("create_open_group_page_settings")
/* loaded from: classes31.dex */
public final class CreatePublicGroupPanelSettings {
    public static final C1832660xgL LIZ;

    @Group(isDefault = true)
    public static final C1832660xgL[] LIZIZ;
    public static final Lazy LIZJ;

    public static C1832660xgL[] LIZIZ() {
        return (C1832660xgL[]) LIZJ.getValue();
    }

    static {
        C1832670xgM c1832670xgM = new C1832670xgM("公开群主要用于兴趣沟通与内容讨论", "可以展示在个人主页", false);
        Boolean bool = Boolean.TRUE;
        C1832900xgj c1832900xgj = new C1832900xgj("群名称", bool, 1, "请取个群名称，如旅行攻略群", new C964140b5V(20, "最多输入20个字符"));
        C964140b5V c964140b5V = new C964140b5V(50, "最多输入50个字符");
        Boolean bool2 = Boolean.FALSE;
        C1832660xgL c1832660xgL = new C1832660xgL("base", "创建公开群", c1832670xgM, new C1832640xgJ(c1832900xgj, new C1832900xgj("群简介", bool2, 3, "请描述你的群聊，如：欢迎大家在群内多分享旅行攻略", c964140b5V), new C1832630xgI("在个人主页和直播间展示本群", bool2), null, null, null), CollectionsKt__CollectionsKt.arrayListOf("group_name", "group_desc", "show_at_profile"), new C1832700xgP("为维护群内信息生态健康，请阅读并遵守${link_text}", "《群聊公约》", "aweme://webview?url=https%3A%2F%2Ffe.amemv.com%2Fsocial%2Fpage%2Fsocial_stable%2Fpages%2Fim%2Findex.html"), new C0UTT("立即创建", bool), new C087S(600L));
        LIZ = c1832660xgL;
        LIZIZ = new C1832660xgL[]{c1832660xgL, new C1832660xgL("service_group_config", "创建公开群", new C1832670xgM("公开群主要用于兴趣沟通与内容讨论", "可以展示在个人主页", true), new C1832640xgJ(new C1832900xgj("群名称", bool, 1, "请取个群名称，如旅行攻略群", new C964140b5V(20, "最多输入20个字符")), new C1832900xgj("群简介", bool2, 3, "请描述你的群聊，如：欢迎大家在群内多分享旅行攻略", new C964140b5V(50, "最多输入50个字符")), new C1832630xgI("在个人主页和直播间展示本群", bool2), new C963760b4t("进群条件", null, null, Boolean.FALSE), null, new C963760b4t("群人数", null, null, Boolean.FALSE)), CollectionsKt__CollectionsKt.arrayListOf("group_name", "group_desc", "group_entry_limit", "group_member_count", "show_at_profile"), new C1832700xgP("为维护群内信息生态健康，请阅读并遵守${link_text}", "《群聊公约》", "aweme://webview?url=https%3A%2F%2Ffe.amemv.com%2Fsocial%2Fpage%2Fsocial_stable%2Fpages%2Fim%2Findex.html"), new C0UTT("立即创建", bool), new C087S(600L))};
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(356));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r0 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.lang.String r6) {
        /*
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
            r5 = 0
            r2 = 0
        Lc:
            if (r2 >= r3) goto L24
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L21
            java.util.List r0 = r1.LIZIZ()
            if (r0 == 0) goto L24
        L20:
            return r0
        L21:
            int r2 = r2 + 1
            goto Lc
        L24:
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
        L29:
            if (r5 >= r3) goto L3f
            r2 = r4[r5]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
            java.util.List r0 = r2.LIZIZ()
            if (r0 != 0) goto L20
        L3f:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            java.util.List r0 = r0.LIZIZ()
            return r0
        L46:
            int r5 = r5 + 1
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1832900xgj LIZJ(java.lang.String r7) {
        /*
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
            r6 = 0
            r2 = 0
        Lc:
            r5 = 0
            if (r2 >= r3) goto L2b
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L28
            X.0xgJ r0 = r1.LJ()
            if (r0 == 0) goto L2b
            X.0xgj r0 = r0.LIZJ()
            if (r0 == 0) goto L2b
        L27:
            return r0
        L28:
            int r2 = r2 + 1
            goto Lc
        L2b:
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
        L30:
            if (r6 >= r3) goto L4c
            r2 = r4[r6]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L59
            X.0xgJ r0 = r2.LJ()
            if (r0 == 0) goto L4c
            X.0xgj r0 = r0.LIZJ()
            if (r0 != 0) goto L27
        L4c:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            X.0xgJ r0 = r0.LJ()
            if (r0 == 0) goto L5c
            X.0xgj r5 = r0.LIZJ()
            return r5
        L59:
            int r6 = r6 + 1
            goto L30
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZJ(java.lang.String):X.0xgj");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C963760b4t LIZLLL(java.lang.String r7) {
        /*
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
            r6 = 0
            r2 = 0
        Lc:
            r5 = 0
            if (r2 >= r3) goto L2b
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L28
            X.0xgJ r0 = r1.LJ()
            if (r0 == 0) goto L2b
            X.0b4t r0 = r0.LIZLLL()
            if (r0 == 0) goto L2b
        L27:
            return r0
        L28:
            int r2 = r2 + 1
            goto Lc
        L2b:
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
        L30:
            if (r6 >= r3) goto L4c
            r2 = r4[r6]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L59
            X.0xgJ r0 = r2.LJ()
            if (r0 == 0) goto L4c
            X.0b4t r0 = r0.LIZLLL()
            if (r0 != 0) goto L27
        L4c:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            X.0xgJ r0 = r0.LJ()
            if (r0 == 0) goto L5c
            X.0b4t r5 = r0.LIZLLL()
            return r5
        L59:
            int r6 = r6 + 1
            goto L30
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZLLL(java.lang.String):X.0b4t");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1832900xgj LJ(java.lang.String r7) {
        /*
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
            r6 = 0
            r2 = 0
        Lc:
            r5 = 0
            if (r2 >= r3) goto L2b
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L28
            X.0xgJ r0 = r1.LJ()
            if (r0 == 0) goto L2b
            X.0xgj r0 = r0.LJ()
            if (r0 == 0) goto L2b
        L27:
            return r0
        L28:
            int r2 = r2 + 1
            goto Lc
        L2b:
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
        L30:
            if (r6 >= r3) goto L4c
            r2 = r4[r6]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L59
            X.0xgJ r0 = r2.LJ()
            if (r0 == 0) goto L4c
            X.0xgj r0 = r0.LJ()
            if (r0 != 0) goto L27
        L4c:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            X.0xgJ r0 = r0.LJ()
            if (r0 == 0) goto L5c
            X.0xgj r5 = r0.LJ()
            return r5
        L59:
            int r6 = r6 + 1
            goto L30
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LJ(java.lang.String):X.0xgj");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        r2 = r4[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2.LJI(), "base") == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        r0 = r2.LIZLLL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r0 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        return com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ.LIZLLL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        r4 = LIZIZ();
        r3 = r4.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r5 >= r3) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1832670xgM LJFF(java.lang.String r6) {
        /*
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
            r5 = 0
            r2 = 0
        Lc:
            if (r2 >= r3) goto L20
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L45
            X.0xgM r0 = r1.LIZLLL()
            if (r0 != 0) goto L41
        L20:
            X.0xgL[] r4 = LIZIZ()
            int r3 = r4.length
        L25:
            if (r5 >= r3) goto L3b
            r2 = r4[r5]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            X.0xgM r0 = r2.LIZLLL()
            if (r0 != 0) goto L41
        L3b:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            X.0xgM r0 = r0.LIZLLL()
        L41:
            return r0
        L42:
            int r5 = r5 + 1
            goto L25
        L45:
            int r2 = r2 + 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LJFF(java.lang.String):X.0xgM");
    }
}
