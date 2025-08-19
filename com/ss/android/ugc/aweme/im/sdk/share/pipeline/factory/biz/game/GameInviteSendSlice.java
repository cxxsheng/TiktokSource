package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.game;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final class GameInviteSendSlice implements SendSliceFactory<BaseContent> {
    public static volatile GameInviteSendSlice LIZ;

    public static GameInviteSendSlice LJ() {
        if (LIZ == null) {
            synchronized (GameInviteSendSlice.class) {
                if (LIZ == null) {
                    LIZ = new GameInviteSendSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>> LIZLLL() {
        return new MonitorPipeLine<C579520MhP<BaseContent>, C579520MhP<BaseContent>>() { // from class: X.0MiF
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<BaseContent>> LIZLLL(C579520MhP<BaseContent> c579520MhP, final C1847130y3g shareContext) {
                String conversationId;
                BaseContent iMGameShareInviteContent;
                Long longOrNull;
                C579520MhP<BaseContent> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                final List<IMContact> list = shareContext.LJ;
                BaseContent baseContent = input.LIZ;
                final List<IImShareCallback> list2 = shareContext.LJFF;
                for (IMContact iMContact : list) {
                    if (iMContact instanceof IMConversation) {
                        conversationId = ((IMConversation) iMContact).getConversationId();
                    } else if (iMContact instanceof IMUser) {
                        IMUser iMUser = (IMUser) iMContact;
                        String uid = iMUser.getUid();
                        if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                            conversationId = C1754620veT.LIZIZ(longOrNull.longValue());
                            iMUser.getFollowStatus();
                        }
                    } else {
                        conversationId = null;
                    }
                    if (baseContent instanceof IMGameInviteV2Content) {
                        iMGameShareInviteContent = new IMGameShareInviteContent();
                        iMGameShareInviteContent.copyFrom(baseContent);
                    } else if (baseContent instanceof IMGameInviteContent) {
                        iMGameShareInviteContent = new IMGameInviteContent();
                        iMGameShareInviteContent.copyFrom(baseContent);
                    } else if (baseContent instanceof IMGameShareInviteContent) {
                        iMGameShareInviteContent = new IMGameShareInviteContent();
                        iMGameShareInviteContent.copyFrom(baseContent);
                    } else {
                        throw new RuntimeException("content illegal plz check");
                    }
                    iMGameShareInviteContent.setType(8200);
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
                    c1743650vMmLIZIZ.LJIIJ(baseContent);
                    c1743650vMmLIZIZ.LJI(shareContext.LIZ);
                    c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0MiG
                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation, List list3) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final /* synthetic */ void LJ(Conversation conversation, List list3, Map map) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message msg) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            List<IImShareCallback> list3 = list2;
                            C1847130y3g c1847130y3g = shareContext;
                            List<IMContact> list4 = list;
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                ((IImShareCallback) it.next()).onShareSuccessWithUser(c1847130y3g.LIZJ, list4);
                            }
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            Intrinsics.checkNotNullParameter(error, "error");
                            List<IImShareCallback> list3 = list2;
                            C1847130y3g c1847130y3g = shareContext;
                            List<IMContact> list4 = list;
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                ((IImShareCallback) it.next()).onShareFailedWithUser(c1847130y3g.LIZJ, list4, null);
                            }
                        }
                    });
                }
                Observable<C579520MhP<BaseContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if (!(t2 instanceof IMGameInviteV2Content) && !(t2 instanceof IMGameInviteContent) && !(t2 instanceof IMGameShareInviteContent)) {
            return false;
        }
        return true;
    }
}
