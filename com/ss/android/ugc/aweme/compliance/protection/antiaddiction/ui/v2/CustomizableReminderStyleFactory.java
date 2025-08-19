package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2;

import X.C1316710kGA;
import X.C1316920kGV;
import X.C1317600kHb;
import X.C1317900kI5;
import X.InterfaceC1317890kI4;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CustomizableReminderStyleFactory implements InterfaceC1317890kI4 {
    public final C1317600kHb LIZ;
    public final C1316920kGV LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1317890kI4
    public final void LIZ(C1316710kGA c1316710kGA) {
        ((C1317900kI5) this.LIZJ.getValue()).LIZ(c1316710kGA);
    }

    public CustomizableReminderStyleFactory(C1317600kHb persistence, C1316920kGV cacheManager) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
        this.LIZ = persistence;
        this.LIZIZ = cacheManager;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 151));
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01a1, code lost:
    
        r0 = r21.LIZ.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a7, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01a9, code lost:
    
        r3 = r0.LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01b4, code lost:
    
        return new com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.style.custom.CustomUserSleepUxStyle(r1, r22, r2, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r0.LIZLLL() == true) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r0.LIZLLL() == true) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (r21.LIZIZ.LIZ() != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        r0 = r22.LJIIIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r0 == 2) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r0 == 16) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (r0 == 4) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r0 == 5) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append("当前事件不支持自定义素材 ");
        r0.append(r22);
        X.C1316930kGW.LJ(com.bytedance.memoryx.StringBuilderCache.release(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        r2 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        if (r2 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        r1 = r2.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
    
        if (r1 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
    
        if (r3 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.isBlank(r3) != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008b, code lost:
    
        if (r0 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0093, code lost:
    
        if (r21.LIZIZ.LIZ() != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        r13 = r21.LIZIZ;
        r13.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, "awemeId");
        r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) ((java.util.LinkedHashMap) r13.LIZIZ).get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
    
        if (r0 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("未缓存自定义防沉迷提醒的 Aweme 数据 ");
        r1.append(r3);
        X.C1316930kGW.LJ(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
    
        r0 = (X.C1317900kI5) r21.LIZJ.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
    
        if (r3 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        r3 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ce, code lost:
    
        return r0.LIZIZ(r22, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cf, code lost:
    
        r13 = r0.getStatus();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d3, code lost:
    
        if (r13 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d9, code lost:
    
        if (r13.isDelete() != true) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00dc, code lost:
    
        r13 = r0.getStatus();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if (r13 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e6, code lost:
    
        if (r13.isSelfSee() != true) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ef, code lost:
    
        if (com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ.LIZ(r0) != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f1, code lost:
    
        r15 = new X.C1318010kIG("customized", r0, "", 2, 0);
        r0 = X.C1317910kI6.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0102, code lost:
    
        if (r0 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0104, code lost:
    
        r14 = r0.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0108, code lost:
    
        r13 = new com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010a, code lost:
    
        if (r14 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010c, code lost:
    
        r0 = r14.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0110, code lost:
    
        r13[0] = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0112, code lost:
    
        if (r14 == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0114, code lost:
    
        r0 = r14.LIZLLL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0118, code lost:
    
        r13[1] = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x011a, code lost:
    
        if (r14 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x011c, code lost:
    
        r0 = r14.LJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0120, code lost:
    
        r13[2] = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0122, code lost:
    
        if (r14 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0124, code lost:
    
        r4 = r14.LJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0128, code lost:
    
        r13[3] = r4;
        r0 = (X.C1318000kIF) kotlin.sequences.SequencesKt___SequencesKt.firstOrNull(kotlin.sequences.SequencesKt___SequencesKt.flatMapIterable(kotlin.sequences.SequencesKt___SequencesKt.filterNotNull(kotlin.collections.CollectionsKt___CollectionsKt.asSequence(kotlin.collections.CollectionsKt__CollectionsKt.listOf((java.lang.Object[]) r13))), kotlin.jvm.internal.AFLambdaS386S0000000_28.get$arr$(42)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0149, code lost:
    
        if (r14 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014b, code lost:
    
        r2 = X.C1316750kGE.LIZIZ(r2, r0, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014f, code lost:
    
        if (r2 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0155, code lost:
    
        if (r22.LJIIIZ() != 2) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015c, code lost:
    
        return new com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.style.custom.CustomCancellableUxStyle(r1, r22, r2, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x015d, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0161, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0163, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0169, code lost:
    
        if (r22.LJIIIZ() != 4) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0170, code lost:
    
        return new com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.style.custom.CustomUserRestUxStyle(r1, r22, r2, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0175, code lost:
    
        if (r22.LJIIIZ() == 5) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x017b, code lost:
    
        if (r22.LJIIIZ() == 16) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x017d, code lost:
    
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append("当前事件不支持自定义素材 ");
        r0.append(r22);
        X.C1316930kGW.LJ(com.bytedance.memoryx.StringBuilderCache.release(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0190, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0193, code lost:
    
        r0 = r21.LIZ.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0199, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x019b, code lost:
    
        r3 = r0.LIZ();
     */
    @Override // X.InterfaceC1317890kI4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1316710kGA LIZIZ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.CustomizableReminderStyleFactory.LIZIZ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent, java.lang.String):X.0kGA");
    }
}
