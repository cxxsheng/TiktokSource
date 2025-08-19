package com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg;

import X.C1716830ufW;
import X.C1724620us5;
import X.C1733220v5x;
import X.C1737530vCu;
import X.C1743650vMm;
import X.C1743660vMn;
import X.InterfaceC1709990uUU;
import X.InterfaceC1728110uxi;
import X.InterfaceC580460Miv;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.TypingLogRecord;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class SendMsgServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final DraftServiceManager h;
    public final SessionInfo i;
    public final ReadOnlyProperty j;
    public final Lazy k;
    public final TypingLogRecord l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10468m;
    public boolean n;
    public final MutableLiveData<Pair<Long, String>> o;
    public int p;

    public final QuickReplyApi LJIILLIIL() {
        return (QuickReplyApi) this.e.getValue(this, q[2]);
    }

    public final RecommendQuestionApi LJIIZILJ() {
        return (RecommendQuestionApi) this.g.getValue(this, q[4]);
    }

    public final RefMsgApi LJIJ() {
        return (RefMsgApi) this.d.getValue(this, q[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SendMsgServiceLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SendMsgServiceLogic.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SendMsgServiceLogic.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SendMsgServiceLogic.class, "editMsgApi", "getEditMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SendMsgServiceLogic.class, "recommendQuestionApi", "getRecommendQuestionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/b2c/recommendquestion/RecommendQuestionApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SendMsgServiceLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void onChannelClick(int i) {
        if (i != 3) {
            if (i == 5) {
                LJJ(5, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic.onChannelClick.2
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstAudioClickTime());
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((SessionInfo.MessageRelatedRecorder) obj).setFirstAudioClickTime(((Number) obj2).longValue());
                    }
                });
                return;
            }
            return;
        }
        LJJ(3, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic.onChannelClick.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstCameraClickTime());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((SessionInfo.MessageRelatedRecorder) obj).setFirstCameraClickTime(((Number) obj2).longValue());
            }
        });
    }

    public final boolean LJIJI(SessionInfo sessionInfo) {
        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
        if (!ImTextOnceViewShowExperiment.LIZ(sessionInfo.isGroupChat()) || TextOnceViewHelper.LJ(sessionInfo.getConversationId(), sessionInfo.getSingleChatFromUser(), sessionInfo.isGroupChat(), false, sessionInfo)) {
            return false;
        }
        return true;
    }

    public final void LJIJJ(int i) {
        if (!C1716830ufW.LIZ) {
            return;
        }
        if (i != -2) {
            if (i != 1) {
                if (i == 2) {
                    LJJ(7, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic$onPanelChange$2
                        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstPlusPanelShowTime());
                        }

                        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                        public void set(Object obj, Object obj2) {
                            ((SessionInfo.MessageRelatedRecorder) obj).setFirstPlusPanelShowTime(((Number) obj2).longValue());
                        }
                    });
                    return;
                }
                return;
            }
            LJJ(0, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic$onPanelChange$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstEmojiPanelShowTime());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((SessionInfo.MessageRelatedRecorder) obj).setFirstEmojiPanelShowTime(((Number) obj2).longValue());
                }
            });
            return;
        }
        LJJ(28, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic$onPanelChange$3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstKeyBoardShowTime());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((SessionInfo.MessageRelatedRecorder) obj).setFirstKeyBoardShowTime(((Number) obj2).longValue());
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendMsgServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.d = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.e = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.f = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.g = getInjectionAware().LJIIIZ(this, RecommendQuestionApi.class, null);
        this.h = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.i = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.j = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 311));
        this.l = new TypingLogRecord();
        this.o = new MutableLiveData<>();
        this.p = -1;
    }

    public final void LJIJJLI(String str, final Function1<? super Boolean, Unit> function1) {
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZ.LIZIZ = this.i.getConversationId();
        c1743650vMmLIZIZ.LJIIJ((C1733220v5x) GsonUtil.LJ(ImBulletViewContent.class, str));
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0Egl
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
            public final void LIZ(Conversation conversation, Message message) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        });
    }

    public final void LJJ(int i, MutablePropertyReference1Impl mutablePropertyReference1Impl) {
        if (i == this.p) {
            return;
        }
        long jLIZ = C1737530vCu.LIZ();
        this.i.appendLogExtras(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("input_method_use_time", String.valueOf(jLIZ))));
        this.i.getMessageRelatedRecorder().setFirst(mutablePropertyReference1Impl, jLIZ);
        this.p = i;
    }

    public final void LJIL(InterfaceC580460Miv interfaceC580460Miv, BaseContent baseContent, C1724620us5 params, Map<String, String> map, Map<String, String> map2, final Function0<Unit> function0) {
        C1743650vMm c1743650vMmLJ = interfaceC580460Miv.LJ(this.i.getConversationId());
        c1743650vMmLJ.LJIIJ(baseContent);
        Intrinsics.checkNotNullParameter(params, "params");
        MessageTask messageTask = c1743650vMmLJ.LIZ;
        messageTask.LJIIIIZZ = params;
        messageTask.LJFF = map;
        if (map2 != null) {
            messageTask.LJII = map2;
        }
        c1743650vMmLJ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uUq
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map3) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) throws JSONException {
                String str;
                String strRelease;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, " sendTextMsg 2 success", null);
                SendMsgServiceLogic sendMsgServiceLogic = this.LIZ;
                if (sendMsgServiceLogic.i.isGroupChat() && msg.isAMentioningMsgForSending()) {
                    Member member = conversation.getMember();
                    if (C1711230uWU.LIZJ(member)) {
                        str = ProfileManager.VERSION;
                    } else if (C1711230uWU.LIZIZ(member)) {
                        str = "0";
                    } else {
                        str = "2";
                    }
                    String str2 = "";
                    if (member == null) {
                        strRelease = C0FQE.LIZ();
                        strRelease.toString();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append(member.getUid());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    List<Long> singleMentionIdsForSending = msg.getSingleMentionIdsForSending();
                    if (singleMentionIdsForSending != null) {
                        HashMap map3 = new HashMap();
                        String enterFromForMob = sendMsgServiceLogic.i.getEnterFromForMob();
                        if (enterFromForMob != null) {
                            str2 = enterFromForMob;
                        }
                        map3.put("enter_from", str2);
                        Iterator<Long> it = singleMentionIdsForSending.iterator();
                        while (it.hasNext()) {
                            C1854550yFe.LJZL(0, "send_at_message_response", conversation.getConversationId(), strRelease, str, it.next().toString(), map3);
                        }
                    }
                    List<Integer> batchMentionIdsForSending = msg.getBatchMentionIdsForSending();
                    if (batchMentionIdsForSending != null) {
                        for (Integer num : batchMentionIdsForSending) {
                            String conversationId = conversation.getConversationId();
                            Intrinsics.checkNotNull(num);
                            C1854550yFe.LJZL(num.intValue(), "send_at_message_response", conversationId, strRelease, str, "", null);
                        }
                    }
                } else {
                    SessionInfo sessionInfo = sendMsgServiceLogic.i;
                    if (sessionInfo instanceof SingleSessionInfo) {
                        C1724700usD.LIZLLL(((SingleSessionInfo) sessionInfo).getImAdLog());
                        if (sendMsgServiceLogic.i.getScene() == 24) {
                            ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
                            chatRoomEvent.LIZ = "event_message";
                            EventBusWrapper.post(chatRoomEvent);
                        }
                        PetAIMsgAtUtil.LJFF(conversation, msg, sendMsgServiceLogic.i);
                    }
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
                IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send text msg failed, error: ");
                sb.append(error);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }
        });
        this.i.removeLogExtra("has_draft");
        this.i.removeLogExtra("paste_input");
    }
}
