package com.ss.android.ugc.aweme.im.sdk;

import X.C1743650vMm;
import X.C1743660vMn;
import X.C1744080vNT;
import X.C1B0S;
import X.C20848016bL;
import X.InterfaceC1709990uUU;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.internal.IMiniAppService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MiniAppServiceImpl implements IMiniAppService {
    public static volatile MiniAppServiceImpl LIZ;

    public static MiniAppServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (MiniAppServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMiniAppService
    public final void LIZ(IMGameShareInviteContent content, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C20848016bL.LIZIZ.LIZ(content, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMiniAppService
    public final void LIZJ(SharePackage sharePackage, List<? extends IMContact> memberList, String extraText, Callback<RelationPanelData> callback) {
        String strLJIJJ;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(extraText, "extraText");
        C1B0S.LIZ.getClass();
        if (sharePackage != null) {
            IMCloudGameInviteContent iMCloudGameInviteContentFromSharePackage = IMCloudGameInviteContent.Companion.fromSharePackage(sharePackage);
            if (iMCloudGameInviteContentFromSharePackage != null && iMCloudGameInviteContentFromSharePackage.isValid()) {
                C1744080vNT.LJI(sharePackage, iMCloudGameInviteContentFromSharePackage, LinkScene.OUT_SHARE);
                ArrayList<String> arrayList = new ArrayList<>();
                for (IMContact iMContact : memberList) {
                    if (iMContact instanceof IMUser) {
                        IMUser iMUser = (IMUser) iMContact;
                        String secUid = iMUser.getSecUid();
                        if (secUid == null) {
                            secUid = "";
                        }
                        arrayList.add(secUid);
                        strLJIJJ = IMInternalProxy.get().getConversationService().LJIJJ(iMUser.getUid());
                    } else if (iMContact instanceof IMConversation) {
                        strLJIJJ = ((IMConversation) iMContact).getConversationId();
                    }
                    C1B0S c1b0s = C1B0S.LIZ;
                    Intrinsics.checkNotNull(strLJIJJ);
                    c1b0s.getClass();
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = strLJIJJ;
                    c1743650vMmLIZIZ.LJIIJ(iMCloudGameInviteContentFromSharePackage);
                    c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.16bJ
                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message msg) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            IMLog.e("IMGameManager", "onSendSuccess");
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            Intrinsics.checkNotNullParameter(error, "error");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSendFailed e=");
                            sb.append(error.getStatusMsg());
                            IMLog.e("IMGameManager", StringBuilderCache.release(sb));
                        }
                    });
                    IMInternalProxy.get().getMessageService().LJIIJJI(strLJIJJ, extraText);
                }
                if (callback != null) {
                    RelationPanelData relationPanelData = new RelationPanelData();
                    relationPanelData.setShareStatus(1);
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("selected_users", arrayList);
                    relationPanelData.setExtra(bundle);
                    callback.run(relationPanelData);
                    return;
                }
                return;
            }
            IMLog.e("IMGameManager", "sendGameInviteMsg conversationId is empty");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ae A[LOOP:2: B:158:0x02a8->B:160:0x02ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0156  */
    @Override // com.ss.android.ugc.aweme.im.internal.IMiniAppService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r32, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent r33, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r34, android.view.View r35, com.bytedance.im.core.model.Message r36) {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.MiniAppServiceImpl.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, android.view.View, com.bytedance.im.core.model.Message):void");
    }
}
