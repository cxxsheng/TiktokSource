package kotlin.jvm.internal;

import X.C1723450uqC;
import X.C1744330vNs;
import X.C1748140vU1;
import X.C1754740vef;
import X.C1754850veq;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC393790FPi;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMDeleteSessionTipsExpr;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleSetResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ALambdaS4S2201000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2201000_34 aLambdaS4S2201000_34, Object obj) {
        Throwable th = (Throwable) obj;
        C1744330vNs c1744330vNs = (C1744330vNs) aLambdaS4S2201000_34.l3;
        c1744330vNs.getClass();
        c1744330vNs.LIZJ = System.currentTimeMillis();
        IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, "set user chat bubble error!");
        Function1 function1 = (Function1) aLambdaS4S2201000_34.l2;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        C1744330vNs c1744330vNs2 = (C1744330vNs) aLambdaS4S2201000_34.l3;
        String str = aLambdaS4S2201000_34.s0;
        HashMap map = new HashMap();
        int i = aLambdaS4S2201000_34.i4;
        String str2 = aLambdaS4S2201000_34.s1;
        map.put("set_type", String.valueOf(i));
        map.put("conversation_id", str2);
        map.put("error_code", String.valueOf(ObjectExtKt.getErrorCode(-1, th)));
        c1744330vNs2.LIZ(str, "set", th.getMessage(), map, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S2201000_34 aLambdaS4S2201000_34, Object obj) {
        final String str;
        if (((Boolean) obj).booleanValue()) {
            final Context context = (Context) aLambdaS4S2201000_34.l2;
            final String str2 = aLambdaS4S2201000_34.s0;
            final int i = aLambdaS4S2201000_34.i4;
            final Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
            if (i == 14) {
                str = "folding_box";
            } else {
                str = "message";
            }
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession$Companion$deleteAndQuit$quitGroupWithConfirmDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String strLJJJLZIJ;
                    Integer numValueOf;
                    String str3;
                    Member member;
                    String str4 = C1848800y6N.LIZ;
                    String cid = str2;
                    String enterFrom = str;
                    Intrinsics.checkNotNullParameter(cid, "cid");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("enter_from", enterFrom);
                    c1849320y7D.LJJIFFI("chat_type", "group");
                    c1849320y7D.LJJIFFI("enter_method", "long_press");
                    c1849320y7D.LJJIFFI("conversation_id", cid);
                    Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(cid);
                    if (conversationLJII2 != null) {
                        strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII2);
                    } else {
                        strLJJJLZIJ = "";
                    }
                    c1849320y7D.LJJIFFI("group_type", strLJJJLZIJ);
                    if (conversationLJII2 != null && (member = conversationLJII2.getMember()) != null) {
                        numValueOf = Integer.valueOf(member.getRole());
                    } else {
                        numValueOf = null;
                    }
                    int value = GroupRole.OWNER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value) {
                        str3 = "owner";
                    } else {
                        int value2 = GroupRole.MANAGER.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value2) {
                            str3 = "admin";
                        } else {
                            str3 = "user";
                        }
                    }
                    c1849320y7D.LJJIFFI("user_role", str3);
                    C1866710yZG.LJFF("group_quit_click", c1849320y7D.builder());
                    InterfaceC393790FPi interfaceC393790FPiQuit = C1838840xqJ.LIZIZ.quit();
                    Context context2 = context;
                    String str5 = str;
                    final int i2 = i;
                    Conversation conversation = conversationLJII;
                    final String str6 = str2;
                    interfaceC393790FPiQuit.LJ(context2, str5, conversation, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession$Companion$deleteAndQuit$quitGroupWithConfirmDialog$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            C1754850veq.LIZ(i2, str6, "long_press", true);
                            return Unit.INSTANCE;
                        }
                    }, null);
                    return Unit.INSTANCE;
                }
            };
            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ()) {
                function0.invoke();
            } else {
                C1754740vef c1754740vef = C1754740vef.LIZ;
                final String str3 = str;
                Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession$Companion$deleteAndQuit$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        String conversationId;
                        if (num.intValue() <= 0) {
                            function0.invoke();
                        } else {
                            C1754850veq.LIZ(i, str2, "long_press", true);
                            InterfaceC393790FPi interfaceC393790FPiQuit = C1838840xqJ.LIZIZ.quit();
                            Conversation conversation = conversationLJII;
                            if (conversation != null) {
                                conversationId = conversation.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            final Conversation conversation2 = conversationLJII;
                            final String str4 = str3;
                            interfaceC393790FPiQuit.LIZJ(conversationId, new IRequestListener<String>() { // from class: X.0FPf
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    ChatProfileLogger.LJI(conversation2, str4, false);
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(String str5) {
                                    ChatProfileLogger.LJI(conversation2, str4, true);
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                };
                c1754740vef.getClass();
                C1754740vef.LJ(context, str2, true, function1);
            }
        } else {
            GroupSession.Companion.LIZLLL((Context) aLambdaS4S2201000_34.l2, aLambdaS4S2201000_34.s0, aLambdaS4S2201000_34.i4, aLambdaS4S2201000_34.s1, (Conversation) aLambdaS4S2201000_34.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2201000_34 aLambdaS4S2201000_34, Object obj) {
        int iIntValue;
        ChatBubbleSetResponse chatBubbleSetResponse = (ChatBubbleSetResponse) obj;
        C1744330vNs c1744330vNs = (C1744330vNs) aLambdaS4S2201000_34.l3;
        c1744330vNs.getClass();
        c1744330vNs.LIZJ = System.currentTimeMillis();
        boolean z = true;
        if (chatBubbleSetResponse.status_code != 0) {
            Function1 function1 = (Function1) aLambdaS4S2201000_34.l2;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            ChatBubbleHelper.LJIILIIL(aLambdaS4S2201000_34.s0, true);
            String str = aLambdaS4S2201000_34.s0;
            Integer numLJJLIIIJLLLLLLLZ = chatBubbleSetResponse.LJJLIIIJLLLLLLLZ();
            Long lLJJLIIIJLJLI = chatBubbleSetResponse.LJJLIIIJLJLI();
            int i = aLambdaS4S2201000_34.i4;
            User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
            if (numLJJLIIIJLLLLLLLZ != null) {
                iIntValue = numLJJLIIIJLLLLLLLZ.intValue();
            } else {
                iIntValue = UserPublishActiveness.INVALID_VALUE;
            }
            curUser.setImBubbleSource(iIntValue);
            long jLongValue = -1;
            if (i != 0) {
                if (i == 1) {
                    curUser.setImBubbleId(Long.parseLong(str));
                }
            } else {
                curUser.setImBubbleId(-1L);
            }
            if (lLJJLIIIJLJLI != null) {
                jLongValue = lLJJLIIIJLJLI.longValue();
            }
            curUser.setImBubbleExp(jLongValue);
            Function1 function12 = (Function1) aLambdaS4S2201000_34.l2;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
        }
        C1744330vNs c1744330vNs2 = (C1744330vNs) aLambdaS4S2201000_34.l3;
        if (chatBubbleSetResponse.status_code != 0) {
            z = false;
        }
        String str2 = aLambdaS4S2201000_34.s0;
        HashMap map = new HashMap();
        int i2 = aLambdaS4S2201000_34.i4;
        String str3 = aLambdaS4S2201000_34.s1;
        map.put("set_type", String.valueOf(i2));
        map.put("conversation_id", str3);
        if (chatBubbleSetResponse.status_code != 0) {
            map.put("error_code", String.valueOf(chatBubbleSetResponse.error_code));
        }
        c1744330vNs2.LIZ(str2, "set", chatBubbleSetResponse.message, map, z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2201000_34(Context context, String str, int i, String str2, Conversation conversation, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = context;
        this.s0 = str;
        this.i4 = i;
        this.s1 = str2;
        this.l3 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2201000_34(C1744330vNs c1744330vNs, C1744330vNs c1744330vNs2, Function1<? super Boolean, Unit> function1, String str, int i, String str2) {
        super(1);
        this.$t = str2;
        this.l3 = c1744330vNs;
        this.l2 = c1744330vNs2;
        this.s0 = function1;
        this.i4 = str;
        this.s1 = i;
    }
}
