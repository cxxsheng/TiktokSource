package com.ss.android.ugc.aweme.im.group.impl.business.create.entrance;

import X.C12ZW;
import X.C1839570xrU;
import X.C1840170xsS;
import X.C817760Vvn;
import X.InterfaceC1838970xqW;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PswWeChatCreateOrInviteGroupEntrance extends CommonEntrance {
    public final String createSource;
    public final boolean isCreateGroup;
    public final boolean shouldJumpToThird;

    public final String getCreateSource() {
        return this.createSource;
    }

    public final boolean getShouldJumpToThird() {
        return this.shouldJumpToThird;
    }

    public final boolean isCreateGroup() {
        return this.isCreateGroup;
    }

    public PswWeChatCreateOrInviteGroupEntrance() {
        this(null, null, true, true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public Integer getAvatarResource() {
        return Integer.valueOf(R.drawable.im_ic_share_wechat_new);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public String getNameString() {
        return C817760Vvn.LJFF(R.string.__res_0x7f1149ee);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance
    public void bindContentView(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(this, view, interfaceC1838970xqW, 101));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance, com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        C1840170xsS pageData;
        ContactParams contactParams;
        C1839570xrU c1839570xrU;
        TextView textView;
        Intrinsics.checkNotNullParameter(context, "context");
        View contentView = super.getContentView(context, interfaceC1838970xqW);
        if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null && (c1839570xrU = contactParams.LIZ) != null && c1839570xrU.LIZLLL && contentView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.si5)) != null) {
            textView.setTextColor(C12ZW.LIZIZ(R.color.TextPrimary, context));
        }
        return contentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0128 A[PHI: r8
      0x0128: PHI (r8v2 com.ss.android.ugc.aweme.im.service.model.ShareParams) = 
      (r8v1 com.ss.android.ugc.aweme.im.service.model.ShareParams)
      (r8v8 com.ss.android.ugc.aweme.im.service.model.ShareParams)
     binds: [B:101:0x0125, B:92:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012c A[PHI: r7 r8
      0x012c: PHI (r7v1 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams) = 
      (r7v0 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams)
      (r7v17 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams)
     binds: [B:104:0x0129, B:95:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r8v3 com.ss.android.ugc.aweme.im.service.model.ShareParams) = 
      (r8v2 com.ss.android.ugc.aweme.im.service.model.ShareParams)
      (r8v7 com.ss.android.ugc.aweme.im.service.model.ShareParams)
     binds: [B:104:0x0129, B:95:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0239 A[PHI: r1
      0x0239: PHI (r1v8 java.lang.Boolean) = (r1v7 java.lang.Boolean), (r1v15 java.lang.Boolean) binds: [B:188:0x0236, B:172:0x01ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x023f A[PHI: r7
      0x023f: PHI (r7v6 java.lang.Boolean) = (r7v5 java.lang.Boolean), (r7v10 java.lang.Boolean) binds: [B:192:0x023c, B:161:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0243 A[PHI: r1 r7
      0x0243: PHI (r1v5 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams) = 
      (r1v4 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams)
      (r1v17 com.ss.android.ugc.aweme.im.service.model.CreateGroupParams)
     binds: [B:195:0x0240, B:164:0x01ea] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r7v7 java.lang.Boolean) = (r7v6 java.lang.Boolean), (r7v9 java.lang.Boolean) binds: [B:195:0x0240, B:164:0x01ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037 A[PHI: r1
      0x0037: PHI (r1v20 java.lang.String) = (r1v0 java.lang.String), (r1v21 java.lang.String) binds: [B:51:0x0089, B:22:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startGroupInvitePswDialog(android.content.Context r13, X.InterfaceC1838970xqW r14) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswWeChatCreateOrInviteGroupEntrance.startGroupInvitePswDialog(android.content.Context, X.0xqW):void");
    }

    public PswWeChatCreateOrInviteGroupEntrance(Map<String, String> map, String str, boolean z, boolean z2) {
        super(map, null);
        this.createSource = str;
        this.shouldJumpToThird = z;
        this.isCreateGroup = z2;
    }
}
