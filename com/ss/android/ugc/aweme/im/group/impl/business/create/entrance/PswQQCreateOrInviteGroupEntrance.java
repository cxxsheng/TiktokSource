package com.ss.android.ugc.aweme.im.group.impl.business.create.entrance;

import X.C817760Vvn;
import X.InterfaceC1838970xqW;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PswQQCreateOrInviteGroupEntrance extends CommonEntrance {
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public Integer getAvatarResource() {
        return Integer.valueOf(R.drawable.im_icon_share_qq);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public String getNameString() {
        return C817760Vvn.LJFF(R.string.__res_0x7f1149ed);
    }

    public PswQQCreateOrInviteGroupEntrance() {
        this(null);
    }

    public PswQQCreateOrInviteGroupEntrance(Map<String, String> map) {
        super(map, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance, com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        Intrinsics.checkNotNullParameter(context, "context");
        return super.getContentView(context, interfaceC1838970xqW);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindContentView(android.view.View r11, X.InterfaceC1838970xqW r12) {
        /*
            r10 = this;
            r7 = r12
            r5 = r10
            super.bindContentView(r11, r7)
            if (r7 == 0) goto L52
            X.0xsS r0 = r7.getPageData()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment r0 = r0.LIZ
            com.ss.android.ugc.aweme.im.service.model.ContactParams r4 = r0.r
        L11:
            java.util.Map r0 = r5.getMobExt()
            if (r0 == 0) goto L1d
            java.util.Map r8 = kotlin.collections.MapsKt.toMutableMap(r0)
            if (r8 != 0) goto L22
        L1d:
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
        L22:
            if (r4 == 0) goto L6b
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r4.LJIIJJI
            if (r0 == 0) goto L54
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L30:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getKey()
            boolean r0 = r8.containsKey(r0)
            if (r0 != 0) goto L30
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r8.put(r1, r0)
            goto L30
        L52:
            r4 = 0
            goto L11
        L54:
            X.0xrG r0 = r4.LJIILL
            if (r0 == 0) goto L79
            boolean r1 = r0.LIZ
            r0 = 1
            if (r1 != r0) goto L79
            X.0xrG r0 = r4.LJIILL
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.im.service.model.CreateGroupParams r0 = r0.LIZIZ
            if (r0 == 0) goto L6b
            java.lang.String r6 = r0.getUuid()
            if (r6 != 0) goto L6d
        L6b:
            java.lang.String r6 = ""
        L6d:
            if (r11 == 0) goto L78
            Y.ACListenerS0S1300000_2 r4 = new Y.ACListenerS0S1300000_2
            r9 = 3
            r4.<init>(r5, r6, r7, r8, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r11, r4)
        L78:
            return
        L79:
            java.lang.String r6 = r4.LJIILJJIL
            if (r6 != 0) goto L6d
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswQQCreateOrInviteGroupEntrance.bindContentView(android.view.View, X.0xqW):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1 A[PHI: r7
      0x00d1: PHI (r7v1 java.lang.Boolean) = (r7v0 java.lang.Boolean), (r7v5 java.lang.Boolean), (r7v5 java.lang.Boolean) binds: [B:32:0x0060, B:17:0x002c, B:19:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0119 A[PHI: r1
      0x0119: PHI (r1v4 java.lang.Boolean) = (r1v3 java.lang.Boolean), (r1v6 java.lang.Boolean) binds: [B:84:0x0116, B:79:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011f A[PHI: r1
      0x011f: PHI (r1v1 java.lang.Boolean) = (r1v0 java.lang.Boolean), (r1v8 java.lang.Boolean) binds: [B:88:0x011c, B:71:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0121 A[PHI: r6 r7
      0x0121: PHI (r6v1 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams) = 
      (r6v0 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams)
      (r6v3 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams)
     binds: [B:61:0x00d2, B:63:0x00d6] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r7v2 java.lang.Boolean) = (r7v1 java.lang.Boolean), (r7v4 java.lang.Boolean) binds: [B:61:0x00d2, B:63:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setQQForShareGroup(android.content.Context r11, java.lang.String r12, X.InterfaceC1838970xqW r13, java.util.Map<java.lang.String, java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswQQCreateOrInviteGroupEntrance.setQQForShareGroup(android.content.Context, java.lang.String, X.0xqW, java.util.Map):void");
    }
}
