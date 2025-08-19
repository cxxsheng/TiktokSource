package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.utils;

import X.C0MPA;
import X.C1723280upv;
import X.C1723290upw;
import X.C1723300upx;
import X.C1729600v07;
import X.C1730290v1E;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C20437114rG;
import X.C514510Jzq;
import X.InterfaceC557060LmH;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ImActionInfo;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.utils.ChatLocalMessageSender;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ChatLocalMessageSender {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('_');
        sb.append(num);
        sb.append("_show_time");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZJ(final C1723280upv notice, final Conversation conversation) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (conversation != null) {
            String strLJIIIIZZ = notice.LJIIIIZZ();
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            int i = 0;
            if (strLJIIIIZZ.length() != 0) {
                final Ref.IntRef intRef = new Ref.IntRef();
                Integer numLJI = notice.LJI();
                if (numLJI != null && (iIntValue = numLJI.intValue()) > 0) {
                    String localKV = conversation.getLocalKV(LIZ(1, notice.LJIIIZ()));
                    if (localKV != null) {
                        i = Integer.parseInt(localKV);
                    }
                    intRef.element = i;
                    IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_REQUEST;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("maxShowTimes=");
                    sb.append(iIntValue);
                    sb.append(", localKV[");
                    sb.append(LIZ(1, notice.LJIIIZ()));
                    sb.append("]=");
                    sb.append(intRef.element);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (intRef.element >= iIntValue) {
                        return;
                    }
                }
                Task.BACKGROUND_EXECUTOR.execute(new Runnable() { // from class: X.0upu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue2;
                        SystemContent.Key[] keyArr;
                        String str;
                        Integer numLIZJ;
                        int iIntValue3;
                        boolean z;
                        boolean z2;
                        SystemContent.Key key;
                        Map<String, String> extra;
                        SystemContent systemContent = new SystemContent();
                        C1723280upv c1723280upv = notice;
                        Integer numLJIIIZ = c1723280upv.LJIIIZ();
                        if (numLJIIIZ != null) {
                            iIntValue2 = numLJIIIZ.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        systemContent.setType(iIntValue2);
                        systemContent.setTips(c1723280upv.LJIIIIZZ());
                        List<SystemContent.Key> listLJII = c1723280upv.LJII();
                        if (listLJII != null) {
                            keyArr = (SystemContent.Key[]) listLJII.toArray(new SystemContent.Key[0]);
                        } else {
                            keyArr = null;
                        }
                        systemContent.setTemplate(keyArr);
                        List<SystemContent.Key> listLJII2 = c1723280upv.LJII();
                        if (listLJII2 != null && (key = (SystemContent.Key) CollectionsKt___CollectionsKt.firstOrNull((List) listLJII2)) != null && (extra = key.getExtra()) != null) {
                            str = extra.get(Scene.SCENE_SERVICE);
                        } else {
                            str = null;
                        }
                        systemContent.setScene(str);
                        InterfaceC557060LmH.LIZ.getClass();
                        C0MPA.LIZ();
                        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                        builderLIZ.msgType(1);
                        if (notice.LIZJ() != null && ((numLIZJ = notice.LIZJ()) == null || numLIZJ.intValue() != 0)) {
                            Integer numLIZJ2 = notice.LIZJ();
                            if (numLIZJ2 != null) {
                                iIntValue3 = numLIZJ2.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            Pair[] pairArr = new Pair[2];
                            if ((iIntValue3 & 1) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            pairArr[0] = TuplesKt.to("delete_after_quit", String.valueOf(z));
                            if ((iIntValue3 & 2) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            pairArr[1] = TuplesKt.to("delete_after_reply", String.valueOf(z2));
                            builderLIZ.LIZ.localExt = MapsKt__MapsKt.mutableMapOf(pairArr);
                        } else if (notice.LIZ() || notice.LIZIZ()) {
                            builderLIZ.LIZ.localExt = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("delete_after_quit", String.valueOf(notice.LIZ())), TuplesKt.to("delete_after_reply", String.valueOf(notice.LIZIZ())));
                        }
                        Integer numLJFF = notice.LJFF();
                        if (numLJFF == null || numLJFF.intValue() != 1) {
                            builderLIZ.conversation(conversation);
                        }
                        Message messageBuild = builderLIZ.build();
                        C1723280upv c1723280upv2 = notice;
                        Conversation conversation2 = conversation;
                        messageBuild.setMsgStatus(5);
                        messageBuild.putLocalCache(-1, Boolean.TRUE);
                        Integer numLJFF2 = c1723280upv2.LJFF();
                        if (numLJFF2 != null && numLJFF2.intValue() == 1) {
                            messageBuild.setConversationId(conversation2.getConversationId());
                            messageBuild.setConversationShortId(conversation2.getConversationShortId());
                            messageBuild.setConversationType(conversation2.getConversationType());
                            messageBuild.setOrderIndex(-1L);
                            messageBuild.setIndex(-1L);
                            messageBuild.setIndexInConversationV2(-1L);
                            messageBuild.addLocalExt("s:message_index_is_local", ProfileManager.VERSION);
                            messageBuild.addLocalExt("s:message_index_is_first", ProfileManager.VERSION);
                        }
                        if (notice.LIZLLL() != null) {
                            messageBuild.setExt(notice.LIZLLL());
                        }
                        Integer numLJI2 = notice.LJI();
                        if (numLJI2 != null && numLJI2.intValue() > 0) {
                            final C1723280upv c1723280upv3 = notice;
                            final Ref.IntRef intRef2 = intRef;
                            final Conversation conversation3 = conversation;
                            C1736770vBg.LIZ(messageBuild, null, new IRequestListener<Message>() { // from class: X.0K4D
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Message message) {
                                    String strLIZ = ChatLocalMessageSender.LIZ(1, c1723280upv3.LJIIIZ());
                                    IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_CHAT_REQUEST;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("insertNotice called updateLocalKV(");
                                    sb2.append(strLIZ);
                                    sb2.append(", ");
                                    sb2.append(intRef2.element + 1);
                                    sb2.append(')');
                                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                    ConversationExtKt.LLLII(conversation3, strLIZ, String.valueOf(intRef2.element + 1), true);
                                }
                            }, null);
                        } else {
                            C1736770vBg.LIZ(messageBuild, null, null, null);
                        }
                        Integer numLJIIIZ2 = notice.LJIIIZ();
                        if (numLJIIIZ2 != null && numLJIIIZ2.intValue() == 135) {
                            ConversationExtKt.LLLFZ(conversation, "guide_notice_sent_time", String.valueOf(System.currentTimeMillis()), null);
                        }
                    }
                });
            }
        }
    }

    @JvmStatic
    public static final void LIZLLL(MutableLiveData<InfoOtherResponse> mutableLiveData, Conversation conversation, LifecycleOwner lifecycleOwner) {
        if (conversation == null || conversation.isGroupChat() || mutableLiveData == null || lifecycleOwner == null) {
            return;
        }
        mutableLiveData.observe(lifecycleOwner, new C514510Jzq(new ALambdaS918S0100000_34(conversation, 180)));
    }

    @JvmStatic
    public static final void LIZIZ(List<C1723290upw> messageInfoList, final Conversation conversation, ListLogicApi listLogicApi) {
        final int iLIZIZ;
        Integer numValueOf;
        Integer numValueOf2;
        boolean z;
        int iIntValue;
        Integer intOrNull;
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(messageInfoList, "messageInfoList");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(listLogicApi, "listLogicApi");
        Map map = null;
        if (messageInfoList.isEmpty()) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "messageInfoList empty", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C1723290upw c1723290upw : messageInfoList) {
            if (c1723290upw != null) {
                if (c1723290upw.LJI() == 1) {
                    ImActionInfo imActionInfoLIZIZ = c1723290upw.LIZIZ();
                    if (imActionInfoLIZIZ != null) {
                        arrayList2.add(imActionInfoLIZIZ);
                    }
                } else {
                    arrayList.add(c1723290upw);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            List<Message> adapterList = listLogicApi.getAdapterList();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("noticeDebug, resp size = ");
            sb.append(arrayList.size());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final C1723290upw c1723290upw2 = (C1723290upw) it.next();
                C1723300upx c1723300upxLJ = c1723290upw2.LJ();
                boolean z2 = false;
                if (c1723300upxLJ != null && (iLIZLLL = c1723300upxLJ.LIZLLL()) > 0) {
                    List<Message> listTake = CollectionsKt___CollectionsKt.take(adapterList, iLIZLLL);
                    if (!(listTake instanceof Collection) || !listTake.isEmpty()) {
                        for (Message message : listTake) {
                            if (message.getMsgType() == c1723290upw2.LJFF() && C1731290v2q.LIZJ(message) == c1723290upw2.LIZ() && !C1729600v07.LJJII(message)) {
                                IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "skipped a message with aweType: " + c1723290upw2.LIZ(), map);
                                IMLog.LIZJ("noticeDebug, return1");
                                break;
                            }
                        }
                    }
                }
                C1723300upx c1723300upxLJ2 = c1723290upw2.LJ();
                if (c1723300upxLJ2 != null) {
                    iLIZIZ = c1723300upxLJ2.LIZIZ();
                } else {
                    iLIZIZ = 0;
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                if (iLIZIZ > 0) {
                    String strLIZ = LIZ(c1723290upw2.LJFF(), Integer.valueOf(c1723290upw2.LIZ()));
                    String localKV = conversation.getLocalKV(strLIZ);
                    if (localKV != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(localKV)) != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    intRef.element = iIntValue;
                    IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_REQUEST;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("maxShowTimes=");
                    sb2.append(iLIZIZ);
                    sb2.append(", localKV[");
                    sb2.append(strLIZ);
                    sb2.append("]=");
                    sb2.append(intRef.element);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), map);
                    if (intRef.element >= iLIZIZ) {
                        IMLog.LIZJ("noticeDebug, return2");
                    }
                }
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                builderLIZ.msgType(c1723290upw2.LJFF());
                builderLIZ.content(c1723290upw2.LIZJ());
                C1723300upx c1723300upxLJ3 = c1723290upw2.LJ();
                if (c1723300upxLJ3 != null && (numValueOf2 = Integer.valueOf(c1723300upxLJ3.LIZ())) != null && numValueOf2.intValue() != 0) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_CHAT_REQUEST;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("exitStrategy=");
                    sb3.append(numValueOf2);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), map);
                    Pair[] pairArr = new Pair[2];
                    if ((numValueOf2.intValue() & 1) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pairArr[0] = TuplesKt.to("delete_after_quit", String.valueOf(z));
                    if ((numValueOf2.intValue() & 2) != 0) {
                        z2 = true;
                    }
                    pairArr[1] = TuplesKt.to("delete_after_reply", String.valueOf(z2));
                    builderLIZ.LIZ.localExt = MapsKt__MapsKt.mutableMapOf(pairArr);
                }
                C1723300upx c1723300upxLJ4 = c1723290upw2.LJ();
                if (c1723300upxLJ4 != null) {
                    numValueOf = Integer.valueOf(c1723300upxLJ4.LJ());
                    if (numValueOf != null && numValueOf.intValue() != 1) {
                        IMModuleTag iMModuleTag3 = IMModuleTag.ENTER_CHAT_REQUEST;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("showPosition=");
                        sb4.append(numValueOf);
                        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                        builderLIZ.conversation(conversation);
                    }
                } else {
                    numValueOf = null;
                }
                Message messageBuild = builderLIZ.build();
                messageBuild.setMsgStatus(5);
                messageBuild.putLocalCache(-1, Boolean.TRUE);
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    messageBuild.setConversationId(conversation.getConversationId());
                    messageBuild.setConversationShortId(conversation.getConversationShortId());
                    messageBuild.setConversationType(conversation.getConversationType());
                    messageBuild.setOrderIndex(-1L);
                    messageBuild.setIndex(-1L);
                    messageBuild.setIndexInConversationV2(-1L);
                    messageBuild.addLocalExt("s:message_index_is_local", ProfileManager.VERSION);
                    messageBuild.addLocalExt("s:message_index_is_first", ProfileManager.VERSION);
                }
                Map<String, String> mapLIZLLL = c1723290upw2.LIZLLL();
                if (mapLIZLLL != null) {
                    messageBuild.setExt(mapLIZLLL);
                }
                IMLog.LIZJ("noticeDebug, real insert");
                map = null;
                C1736770vBg.LIZ(messageBuild, null, new IRequestListener<Message>() { // from class: X.0K4C
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.LIZJ("noticeDebug, real insert3");
                        IMModuleTag iMModuleTag4 = IMModuleTag.ENTER_CHAT_REQUEST;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("addMessage failed with error: ");
                        sb5.append(iMError);
                        IMLog2.LIZJ(iMModuleTag4, StringBuilderCache.release(sb5));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        IMLog.LIZJ("noticeDebug, real insert1");
                        if (iLIZIZ > 0) {
                            IMLog.LIZJ("noticeDebug, real insert2");
                            IMModuleTag iMModuleTag4 = IMModuleTag.ENTER_CHAT_REQUEST;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("insertMessage called updateLocalKV(");
                            sb5.append(intRef.element + 1);
                            sb5.append(')');
                            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb5), null);
                            ConversationExtKt.LLLII(conversation, ChatLocalMessageSender.LIZ(c1723290upw2.LJFF(), Integer.valueOf(c1723290upw2.LIZ())), String.valueOf(intRef.element + 1), true);
                        }
                    }
                }, null);
            }
        }
        if (!arrayList2.isEmpty()) {
            C1730290v1E.LIZ(UserActionType.ENTER_CONVERSATION, arrayList2, conversation, listLogicApi);
        }
    }
}
