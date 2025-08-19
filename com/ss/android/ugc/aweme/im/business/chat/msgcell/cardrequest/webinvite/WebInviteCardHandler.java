package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.webinvite;

import X.C1736770vBg;
import X.C20437514rK;
import X.C20453114tq;
import X.C20453214tr;
import X.C575520Max;
import X.C575530May;
import X.C576640Mcl;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WebInviteCardHandler extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(10026);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIZ(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LJIIIIZZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!super.LJIIIIZZ(message) && LIZJ(message) != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        ShareWebContent shareWebContent;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ instanceof ShareWebContent) {
            shareWebContent = (ShareWebContent) baseContentLIZ;
        } else {
            shareWebContent = null;
        }
        if (shareWebContent == null || message.getMsgType() != 26 || shareWebContent.getAweType() != 2606 || TextUtils.isEmpty(shareWebContent.getShareId())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        ShareWebContent shareWebContent;
        String shareId;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof ShareWebContent) || (shareWebContent = (ShareWebContent) baseContentLIZ) == null || (shareId = shareWebContent.getShareId()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return shareId;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long conversationShortId = messages.get(0).getConversationShortId();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messages, 10));
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((Message) it.next()).getMsgId()));
        }
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2));
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\"message_id_list\":");
        sb2.append(strRelease);
        sb2.append("}");
        Disposable disposableSubscribe = ChatRoomApiUtil.LIZ.getActivityInviteCardInfo(conversationShortId, StringBuilderCache.release(sb2)).subscribeOn(ImThreadManager.LIZLLL()).map(new AFunctionS446S0100000_13(new ALambdaS227S0300000_4((List) messages, (List<Message>) arrayList, (List<C20453114tq>) this, (WebInviteCardHandler) 17), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (WebInviteCardHandler) arrayList, (List<C20453114tq>) 49), 42), new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (WebInviteCardHandler) arrayList, (List<C20453114tq>) 50), 42));
        ArrayList arrayList3 = new ArrayList();
        Intrinsics.checkNotNull(disposableSubscribe);
        arrayList3.add(disposableSubscribe);
        return arrayList3;
    }

    public static boolean LJIILL(String str, String str2) {
        if (str == null || str.length() == 0) {
            return true;
        }
        return str.equals(str2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        ShareWebContent shareWebContent;
        String strLIZIZ;
        String strLIZLLL;
        String strLIZJ;
        String strLIZ;
        String strLIZ2;
        String str;
        String strLIZJ2;
        String str2;
        String strLIZIZ2;
        String str3;
        String strLIZLLL2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (obj instanceof C575520Max) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            String str4 = null;
            if ((baseContentLIZ instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContentLIZ) != null) {
                C575520Max c575520Max = (C575520Max) obj;
                if (!Intrinsics.areEqual(shareWebContent.getShareId(), c575520Max.LIZLLL())) {
                    return;
                }
                if (LJIILL(c575520Max.LIZ(), shareWebContent.getDesc()) && LJIILL(c575520Max.LIZIZ(), shareWebContent.getTitle()) && LJIILL(c575520Max.LIZJ(), shareWebContent.getImage())) {
                    C575530May c575530MayLJ = c575520Max.LJ();
                    ShareWebContent.UIExtraInfo uiExtraInfo = shareWebContent.getUiExtraInfo();
                    if (c575530MayLJ != null) {
                        strLIZ2 = c575530MayLJ.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    if (uiExtraInfo != null) {
                        str = uiExtraInfo.descColor;
                    } else {
                        str = null;
                    }
                    if (LJIILL(strLIZ2, str)) {
                        if (c575530MayLJ != null) {
                            strLIZJ2 = c575530MayLJ.LIZJ();
                        } else {
                            strLIZJ2 = null;
                        }
                        if (uiExtraInfo != null) {
                            str2 = uiExtraInfo.titleColor;
                        } else {
                            str2 = null;
                        }
                        if (LJIILL(strLIZJ2, str2)) {
                            if (c575530MayLJ != null) {
                                strLIZIZ2 = c575530MayLJ.LIZIZ();
                            } else {
                                strLIZIZ2 = null;
                            }
                            if (uiExtraInfo != null) {
                                str3 = uiExtraInfo.descColorNight;
                            } else {
                                str3 = null;
                            }
                            if (LJIILL(strLIZIZ2, str3)) {
                                if (c575530MayLJ != null) {
                                    strLIZLLL2 = c575530MayLJ.LIZLLL();
                                } else {
                                    strLIZLLL2 = null;
                                }
                                if (uiExtraInfo != null) {
                                    str4 = uiExtraInfo.titleColorNight;
                                }
                                if (LJIILL(strLIZLLL2, str4)) {
                                    return;
                                }
                            }
                        }
                    }
                }
                String strLIZ3 = c575520Max.LIZ();
                if (strLIZ3 != null) {
                    shareWebContent.setDesc(strLIZ3);
                }
                String strLIZIZ3 = c575520Max.LIZIZ();
                if (strLIZIZ3 != null) {
                    shareWebContent.setTitle(strLIZIZ3);
                }
                String strLIZJ3 = c575520Max.LIZJ();
                if (strLIZJ3 != null) {
                    shareWebContent.setImage(strLIZJ3);
                }
                C575530May c575530MayLJ2 = c575520Max.LJ();
                if (c575530MayLJ2 != null && (strLIZ = c575530MayLJ2.LIZ()) != null) {
                    if (shareWebContent.getUiExtraInfo() == null) {
                        shareWebContent.setUiExtraInfo(new ShareWebContent.UIExtraInfo());
                    }
                    ShareWebContent.UIExtraInfo uiExtraInfo2 = shareWebContent.getUiExtraInfo();
                    if (uiExtraInfo2 != null) {
                        uiExtraInfo2.descColor = strLIZ;
                    }
                }
                C575530May c575530MayLJ3 = c575520Max.LJ();
                if (c575530MayLJ3 != null && (strLIZJ = c575530MayLJ3.LIZJ()) != null) {
                    if (shareWebContent.getUiExtraInfo() == null) {
                        shareWebContent.setUiExtraInfo(new ShareWebContent.UIExtraInfo());
                    }
                    ShareWebContent.UIExtraInfo uiExtraInfo3 = shareWebContent.getUiExtraInfo();
                    if (uiExtraInfo3 != null) {
                        uiExtraInfo3.titleColor = strLIZJ;
                    }
                }
                C575530May c575530MayLJ4 = c575520Max.LJ();
                if (c575530MayLJ4 != null && (strLIZLLL = c575530MayLJ4.LIZLLL()) != null) {
                    if (shareWebContent.getUiExtraInfo() == null) {
                        shareWebContent.setUiExtraInfo(new ShareWebContent.UIExtraInfo());
                    }
                    ShareWebContent.UIExtraInfo uiExtraInfo4 = shareWebContent.getUiExtraInfo();
                    if (uiExtraInfo4 != null) {
                        uiExtraInfo4.titleColorNight = strLIZLLL;
                    }
                }
                C575530May c575530MayLJ5 = c575520Max.LJ();
                if (c575530MayLJ5 != null && (strLIZIZ = c575530MayLJ5.LIZIZ()) != null) {
                    if (shareWebContent.getUiExtraInfo() == null) {
                        shareWebContent.setUiExtraInfo(new ShareWebContent.UIExtraInfo());
                    }
                    ShareWebContent.UIExtraInfo uiExtraInfo5 = shareWebContent.getUiExtraInfo();
                    if (uiExtraInfo5 != null) {
                        uiExtraInfo5.descColorNight = strLIZIZ;
                    }
                }
                message.setContent(C20437514rK.LIZIZ(shareWebContent));
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJ);
            }
        }
    }
}
