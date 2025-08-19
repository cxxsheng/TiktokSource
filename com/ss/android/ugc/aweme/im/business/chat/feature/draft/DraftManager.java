package com.ss.android.ugc.aweme.im.business.chat.feature.draft;

import X.AbstractC1754990vf4;
import X.C1716740ufN;
import X.C1716940ufh;
import X.C1716960ufj;
import X.C1717120ufz;
import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1720520ulT;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C559630LqQ;
import X.InterfaceC1716930ufg;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImVoiceEnterFirstTimeNotShowRefPanel;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

@Deprecated(message = "input重构全量后，后组件 DraftManager 不再使用，see DraftServiceManager")
/* loaded from: classes29.dex */
public final class DraftManager implements DraftApi, DI {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final InjectionAware a;
    public final SessionInfo b;
    public SubDraftTitleComponent c;
    public C1716740ufN d;
    public final ReadOnlyProperty e;
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void initDraft(Function1<? super C1716740ufN, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public final MsgEditServiceLogic LIZ() {
        return (MsgEditServiceLogic) this.e.getValue(this, g[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void clearText() {
        saveDraft(null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final C1716740ufN getDraftResult() {
        if (this.c == null) {
            return null;
        }
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    public final Message getReferMessage() {
        InterfaceC1716930ufg interfaceC1716930ufg;
        SubDraftTitleComponent subDraftTitleComponent = this.c;
        if (subDraftTitleComponent == null || (interfaceC1716930ufg = subDraftTitleComponent.p) == null) {
            return null;
        }
        return interfaceC1716930ufg.getRefMsg();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    public final MsgRefInfoWrapper getReferenceInfo() {
        SubDraftTitleComponent subDraftTitleComponent = this.c;
        if (subDraftTitleComponent != null) {
            return subDraftTitleComponent.LJIJJ(new int[0]);
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DraftManager.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    public final void clear() {
        MessageEditManager messageEditManagerLJIILLIIL;
        saveDraft(null, null, null, null, null);
        SubDraftTitleComponent subDraftTitleComponent = this.c;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.clear();
        }
        MsgEditServiceLogic msgEditServiceLogicLIZ = LIZ();
        if (msgEditServiceLogicLIZ != null && (messageEditManagerLJIILLIIL = msgEditServiceLogicLIZ.LJIILLIIL()) != null) {
            messageEditManagerLJIILLIIL.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void clearReference() {
        SubDraftTitleComponent subDraftTitleComponent = this.c;
        if (subDraftTitleComponent != null) {
            InterfaceC1716930ufg interfaceC1716930ufg = subDraftTitleComponent.p;
            if (interfaceC1716930ufg instanceof C1716960ufj) {
                Intrinsics.checkNotNull(interfaceC1716930ufg, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgPanel4InputView");
                ((C1716960ufj) interfaceC1716930ufg).LIZJ();
                subDraftTitleComponent.LJIJI();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    public final boolean draftContentIsEmpty() {
        CharSequence charSequence;
        C1716740ufN c1716740ufN = this.d;
        if (c1716740ufN == null || (charSequence = c1716740ufN.LIZ) == null || charSequence.length() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void initSubDraftTitle() throws NumberFormatException {
        final SubDraftTitleComponent subDraftTitleComponent;
        int i;
        InterfaceC1716930ufg interfaceC1716930ufg;
        Conversation conversationLIZIZ = ((AbstractC1754990vf4) this.f.getValue()).LIZIZ();
        if (conversationLIZIZ != null && (subDraftTitleComponent = this.c) != null) {
            long jLJJLIIIJJI = ConversationExtKt.LJJLIIIJJI(conversationLIZIZ);
            if (jLJJLIIIJJI != -1) {
                C1745320vPT.LIZ().LJFF(jLJJLIIIJJI, conversationLIZIZ, new IRequestListener<Message>() { // from class: X.0ufP
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        subDraftTitleComponent.LJJIJ(-1L, null);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        InterfaceC1716930ufg interfaceC1716930ufg2;
                        Message message2 = message;
                        if (message2 != null && !message2.isRecalled() && !message2.isDeleted()) {
                            subDraftTitleComponent.LJJIII();
                            InterfaceC1716930ufg interfaceC1716930ufg3 = subDraftTitleComponent.p;
                            if (interfaceC1716930ufg3 != null) {
                                interfaceC1716930ufg3.bindView(message2);
                            }
                            subDraftTitleComponent.LJJIJIL();
                            SubDraftTitleComponent subDraftTitleComponent2 = subDraftTitleComponent;
                            subDraftTitleComponent2.getClass();
                            if (((Boolean) ImVoiceEnterFirstTimeNotShowRefPanel.LIZ.getValue()).booleanValue()) {
                                C576700Mcr c576700Mcr = C576700Mcr.LIZ;
                                int msgType = message2.getMsgType();
                                c576700Mcr.getClass();
                                if (!C576700Mcr.LIZIZ(msgType)) {
                                    subDraftTitleComponent2.clear();
                                    return;
                                }
                                return;
                            }
                            Integer num = subDraftTitleComponent2.E;
                            if (num == null || num.intValue() != 5 || (interfaceC1716930ufg2 = subDraftTitleComponent2.p) == null) {
                                return;
                            }
                            interfaceC1716930ufg2.hideNow();
                            return;
                        }
                        subDraftTitleComponent.LJJIJ(-1L, null);
                    }
                });
                return;
            }
            Pair<Integer, String> pairLJJLIIIJILLIZJL = ConversationExtKt.LJJLIIIJILLIZJL(conversationLIZIZ);
            int iIntValue = pairLJJLIIIJILLIZJL.getFirst().intValue();
            String second = pairLJJLIIIJILLIZJL.getSecond();
            if (!StringUtilKt.isNotNullOrEmpty(second)) {
                return;
            }
            subDraftTitleComponent.LJJIIJ(iIntValue);
            InterfaceC1716930ufg interfaceC1716930ufg2 = subDraftTitleComponent.p;
            if (interfaceC1716930ufg2 != null) {
                Intrinsics.checkNotNull(second);
                interfaceC1716930ufg2.bindView(second);
            }
            InterfaceC1716930ufg interfaceC1716930ufg3 = subDraftTitleComponent.p;
            if (interfaceC1716930ufg3 != null) {
                interfaceC1716930ufg3.onActivateStatusChange(false);
            }
            InputUI.Companion.getClass();
            int iLIZJ = C1716940ufh.LIZJ();
            if (C1720520ulT.LIZIZ) {
                i = R.drawable.im_selector_bg_input_has_sub_draft_title_younger;
            } else {
                i = R.drawable.im_selector_bg_input_has_sub_draft_title;
            }
            subDraftTitleComponent.LJJIJIIJIL(iLIZJ, i);
            Integer num = subDraftTitleComponent.E;
            if (num == null || num.intValue() != 5 || (interfaceC1716930ufg = subDraftTitleComponent.p) == null) {
                return;
            }
            interfaceC1716930ufg.hideNow();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void attachComponent(SubDraftTitleComponent subDraftTitleComponent) {
        Intrinsics.checkNotNullParameter(subDraftTitleComponent, "subDraftTitleComponent");
        this.c = subDraftTitleComponent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void initRecommendQuestion(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SubDraftTitleComponent subDraftTitleComponent = this.c;
        if (subDraftTitleComponent != null) {
            subDraftTitleComponent.LJJII(callback);
        }
    }

    public DraftManager(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = (SessionInfo) injectionAware.get(SessionInfo.class, null);
        this.e = injectionAware.LJI(this, MsgEditServiceLogic.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 228));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void initDraft(Function2<? super C1716740ufN, ? super Message, Unit> callBack) {
        final MessageEditManager messageEditManagerLJIILLIIL;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.b.getConversationId());
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no conversation draft init fail, cid: ");
            sb.append(this.b.getConversationId());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            callBack.invoke(null, null);
            return;
        }
        C1716740ufN c1716740ufNLIZ = C1717120ufz.LIZ(conversationLJII.getDraftContent());
        this.d = c1716740ufNLIZ;
        Long l = c1716740ufNLIZ.LIZIZ;
        if (l != null) {
            MsgEditServiceLogic msgEditServiceLogicLIZ = LIZ();
            if (msgEditServiceLogicLIZ != null && (messageEditManagerLJIILLIIL = msgEditServiceLogicLIZ.LJIILLIIL()) != null) {
                final long jLongValue = l.longValue();
                final ALambdaS257S0300000_34 aLambdaS257S0300000_34 = new ALambdaS257S0300000_34(this, (DraftManager) l, (Long) callBack, (Function2<? super C1716740ufN, ? super Message, Unit>) 4);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init edit msg, uid:");
                sb2.append(jLongValue);
                IMLog.i(StringBuilderCache.release(sb2));
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(messageEditManagerLJIILLIIL.j.getConversationId());
                if (conversationLJII2 == null) {
                    IMLog.i("init edit msg, conversation not found");
                    aLambdaS257S0300000_34.invoke(null);
                    return;
                } else {
                    C1745320vPT.LIZ().LJFF(jLongValue, conversationLJII2, new IRequestListener<Message>() { // from class: X.0uV3
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("init edit msg, get msg fail ");
                            sb3.append(jLongValue);
                            IMLog.i(StringBuilderCache.release(sb3));
                            aLambdaS257S0300000_34.invoke(null);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Message message) {
                            Message message2 = message;
                            if (message2 != null && !message2.isRecalled() && !message2.isDeleted()) {
                                messageEditManagerLJIILLIIL.LJIIIZ(message2, false, null);
                                aLambdaS257S0300000_34.invoke(message2);
                                return;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("init edit msg, msg recall or deleted ");
                            sb3.append(jLongValue);
                            IMLog.i(StringBuilderCache.release(sb3));
                            aLambdaS257S0300000_34.invoke(null);
                        }
                    });
                    return;
                }
            }
            callBack.invoke(null, null);
            return;
        }
        callBack.invoke(c1716740ufNLIZ, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void saveDraft(CharSequence charSequence, List<C1717130ug0> list, C1717210ug8 c1717210ug8, C1717200ug7 c1717200ug7, C1717220ug9 c1717220ug9) {
        Long lValueOf;
        boolean z;
        CharSequence charSequence2;
        Object[] spans;
        Long lValueOf2;
        MessageEditManager messageEditManagerLJIILLIIL;
        Message messageLJ;
        MessageEditManager messageEditManagerLJIILLIIL2;
        Message messageLJ2;
        Spanned spanned;
        Long l;
        CharSequence charSequence3;
        MessageEditManager messageEditManagerLJIILLIIL3;
        Message messageLJ3;
        Long l2;
        MessageEditManager messageEditManagerLJIILLIIL4;
        Message messageLJ4;
        SubDraftTitleComponent subDraftTitleComponent = this.c;
        Integer num = null;
        c1716740ufN = null;
        c1716740ufN = null;
        C1716740ufN c1716740ufN = null;
        num = null;
        num = null;
        num = null;
        if (subDraftTitleComponent != null && subDraftTitleComponent.LJIJJLI() != null) {
            return;
        }
        MsgEditServiceLogic msgEditServiceLogicLIZ = LIZ();
        if (msgEditServiceLogicLIZ != null && (messageEditManagerLJIILLIIL4 = msgEditServiceLogicLIZ.LJIILLIIL()) != null && (messageLJ4 = messageEditManagerLJIILLIIL4.LJ()) != null) {
            lValueOf = Long.valueOf(messageLJ4.getMsgId());
        } else {
            lValueOf = null;
        }
        if (charSequence != null && charSequence.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (z) {
            C1716740ufN c1716740ufN2 = this.d;
            if (c1716740ufN2 != null) {
                charSequence3 = c1716740ufN2.LIZ;
            } else {
                charSequence3 = null;
            }
            if (TextUtils.isEmpty(charSequence3)) {
                C1716740ufN c1716740ufN3 = this.d;
                if (c1716740ufN3 != null) {
                    l2 = c1716740ufN3.LIZIZ;
                } else {
                    l2 = null;
                }
                if (Intrinsics.areEqual(lValueOf, l2)) {
                    return;
                }
            }
            MsgEditServiceLogic msgEditServiceLogicLIZ2 = LIZ();
            if (msgEditServiceLogicLIZ2 != null && (messageEditManagerLJIILLIIL3 = msgEditServiceLogicLIZ2.LJIILLIIL()) != null && (messageLJ3 = messageEditManagerLJIILLIIL3.LJ()) != null) {
                c1716740ufN = new C1716740ufN("", Long.valueOf(messageLJ3.getMsgId()), 2, list, c1717210ug8, c1717200ug7, c1717220ug9);
            }
            this.d = c1716740ufN;
            AbstractC1754990vf4 abstractC1754990vf4 = (AbstractC1754990vf4) this.f.getValue();
            String strLIZIZ = C1717120ufz.LIZIZ(this.d);
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            abstractC1754990vf4.LJI(str);
            IMLog.i("saveDraft null");
            return;
        }
        C1716740ufN c1716740ufN4 = this.d;
        if (c1716740ufN4 != null) {
            charSequence2 = c1716740ufN4.LIZ;
        } else {
            charSequence2 = null;
        }
        if (Intrinsics.areEqual(charSequence, charSequence2)) {
            C1716740ufN c1716740ufN5 = this.d;
            if (c1716740ufN5 != null) {
                l = c1716740ufN5.LIZIZ;
            } else {
                l = null;
            }
            if (Intrinsics.areEqual(lValueOf, l)) {
                return;
            }
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("draft=");
            sb.append((Object) charSequence);
            sb.append(", spans=");
            if ((charSequence instanceof Spanned) && (spanned = (Spanned) charSequence) != null) {
                spans = spanned.getSpans(0, ((Spanned) charSequence).length(), Object.class);
            } else {
                spans = null;
            }
            sb.append(spans);
            IMLog.i(StringBuilderCache.release(sb));
            SpannableString spannableString = new SpannableString(charSequence);
            MsgEditServiceLogic msgEditServiceLogicLIZ3 = LIZ();
            if (msgEditServiceLogicLIZ3 != null && (messageEditManagerLJIILLIIL2 = msgEditServiceLogicLIZ3.LJIILLIIL()) != null && (messageLJ2 = messageEditManagerLJIILLIIL2.LJ()) != null) {
                lValueOf2 = Long.valueOf(messageLJ2.getMsgId());
            } else {
                lValueOf2 = null;
            }
            MsgEditServiceLogic msgEditServiceLogicLIZ4 = LIZ();
            if (msgEditServiceLogicLIZ4 != null && (messageEditManagerLJIILLIIL = msgEditServiceLogicLIZ4.LJIILLIIL()) != null && (messageLJ = messageEditManagerLJIILLIIL.LJ()) != null && Long.valueOf(messageLJ.getMsgId()) != null) {
                num = 2;
            }
            this.d = new C1716740ufN(spannableString, lValueOf2, num, list, c1717210ug8, c1717200ug7, c1717220ug9);
            AbstractC1754990vf4 abstractC1754990vf42 = (AbstractC1754990vf4) this.f.getValue();
            String strLIZIZ2 = C1717120ufz.LIZIZ(this.d);
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            abstractC1754990vf42.LJI(str);
            IMLog.i("saveDraft not null");
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.dr.DraftManager", "sadr", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }
}
