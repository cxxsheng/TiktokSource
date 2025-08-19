package com.ss.android.ugc.aweme.im.business.chat.feature.draft;

import X.AbstractC1754990vf4;
import X.C1716740ufN;
import X.C1716850ufY;
import X.C1717120ufz;
import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C20433414qf;
import X.C559630LqQ;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class DraftServiceManager implements DraftApi, DI {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final InjectionAware a;
    public final ReadOnlyProperty b;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public C1716740ufN e;
    public final SessionInfo f;
    public final MutableLiveData<Pair<C1716740ufN, Message>> g;
    public final MutableLiveData h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void clearReference() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void clearText() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注refrenceInfo的行为")
    public final MsgRefInfoWrapper getReferenceInfo() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    @Deprecated(message = "新版本调用不到")
    public final void initDraft(Function1<? super C1716740ufN, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    @Deprecated(message = "重构后组件 DraftServiceLogic 不再使用")
    public final void initSubDraftTitle() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final C1716740ufN getDraftResult() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public final MsgEditServiceLogic LIZ() {
        return (MsgEditServiceLogic) this.d.getValue(this, j[2]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    public final void clear() {
        MessageEditManager messageEditManagerLJIILLIIL;
        saveDraft(null, null, null, null, null);
        MsgEditServiceLogic msgEditServiceLogicLIZ = LIZ();
        if (msgEditServiceLogicLIZ != null && (messageEditManagerLJIILLIIL = msgEditServiceLogicLIZ.LJIILLIIL()) != null) {
            messageEditManagerLJIILLIIL.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    public final boolean draftContentIsEmpty() {
        CharSequence charSequence;
        C1716740ufN c1716740ufN = this.e;
        if (c1716740ufN == null || (charSequence = c1716740ufN.LIZ) == null || charSequence.length() == 0) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DraftServiceManager.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DraftServiceManager.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DraftServiceManager.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi, X.InterfaceC1719440ujj
    public final Message getReferMessage() {
        LiveData<C1716850ufY> liveDataRefMsgEvent;
        C1716850ufY value;
        RefMsgApi refMsgApi = (RefMsgApi) this.c.getValue(this, j[1]);
        if (refMsgApi != null && (liveDataRefMsgEvent = refMsgApi.refMsgEvent()) != null && (value = liveDataRefMsgEvent.getValue()) != null) {
            return value.b;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    @Deprecated(message = "view绑定，临时方案，后续应该彻底拆分SubDraftTitleComponent,重构后inputDrawerUI 不再使用")
    public final void attachComponent(SubDraftTitleComponent subDraftTitleComponent) {
        Intrinsics.checkNotNullParameter(subDraftTitleComponent, "subDraftTitleComponent");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    @Deprecated(message = "非必要，在重构input的实现类中不再用")
    public final void initRecommendQuestion(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public final void LIZIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.getHalfFastReplyInfo() == null) {
            initDraft(new ALambdaS971S0100000_34(this, 16));
        }
    }

    public DraftServiceManager(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = injectionAware.LJI(this, InputDrawerApi.class, null);
        this.c = injectionAware.LJI(this, RefMsgApi.class, null);
        this.d = injectionAware.LJI(this, MsgEditServiceLogic.class, null);
        this.f = (SessionInfo) injectionAware.get(SessionInfo.class, null);
        MutableLiveData<Pair<C1716740ufN, Message>> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 229));
        IMLog2.LJIIJ(IMModuleTag.InputDraft, "DraftServiceManager init", null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi
    public final void initDraft(final Function2<? super C1716740ufN, ? super Message, Unit> callBack) throws NumberFormatException {
        String conversationId;
        String conversationId2;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no conversation draft init fail, cid: ");
            SessionInfo sessionInfo2 = this.f;
            if (sessionInfo2 != null) {
                conversationId2 = sessionInfo2.getConversationId();
            } else {
                conversationId2 = null;
            }
            sb.append(conversationId2);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            callBack.invoke(null, null);
            return;
        }
        final long jLJJLIIIJJI = ConversationExtKt.LJJLIIIJJI(conversationLJII);
        C1716740ufN c1716740ufNLIZ = C1717120ufz.LIZ(conversationLJII.getDraftContent());
        this.e = c1716740ufNLIZ;
        final Long l = c1716740ufNLIZ.LIZIZ;
        Pair<Integer, String> pairLJJLIIIJILLIZJL = ConversationExtKt.LJJLIIIJILLIZJL(conversationLJII);
        pairLJJLIIIJILLIZJL.getFirst().intValue();
        pairLJJLIIIJILLIZJL.getSecond();
        if (jLJJLIIIJJI != -1) {
            IMModuleTag iMModuleTag = IMModuleTag.InputDraft;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refMsgId:");
            sb2.append(jLJJLIIIJJI);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            C1745320vPT.LIZ().LJFF(jLJJLIIIJJI, conversationLJII, new IRequestListener<Message>() { // from class: X.0uV8
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.a.clear();
                    callBack.invoke(null, null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    boolean z;
                    Message message2 = message;
                    if (message2 != null && message2.isRecalled()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1716740ufN c1716740ufNLIZ2 = null;
                    if (z || (message2 != null && message2.isDeleted())) {
                        this.a.clear();
                        callBack.invoke(null, null);
                        return;
                    }
                    Function2<C1716740ufN, Message, Unit> function2 = callBack;
                    C1716740ufN c1716740ufN = this.a.e;
                    if (c1716740ufN != null) {
                        c1716740ufNLIZ2 = C1716740ufN.LIZ(c1716740ufN, Long.valueOf(jLJJLIIIJJI), 1, BuildConfig.VERSION_CODE);
                    }
                    function2.invoke(c1716740ufNLIZ2, message2);
                }
            });
            return;
        }
        if (l != null) {
            IMModuleTag iMModuleTag2 = IMModuleTag.InputDraft;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("editMsgId:");
            sb3.append(l);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("init edit msg, uid:");
            sb4.append(l);
            IMLog.i(StringBuilderCache.release(sb4));
            C1745320vPT.LIZ().LJFF(l.longValue(), conversationLJII, new IRequestListener<Message>() { // from class: X.0uV7
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("init edit msg, get msg fail ");
                    sb5.append(l);
                    IMLog.i(StringBuilderCache.release(sb5));
                    this.clear();
                    callBack.invoke(null, null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    Message message2 = message;
                    C1716740ufN c1716740ufNLIZ2 = null;
                    if (message2 != null && !message2.isRecalled() && !message2.isDeleted()) {
                        Function2<C1716740ufN, Message, Unit> function2 = callBack;
                        C1716740ufN c1716740ufN = this.e;
                        if (c1716740ufN != null) {
                            c1716740ufNLIZ2 = C1716740ufN.LIZ(c1716740ufN, null, 2, 123);
                        }
                        function2.invoke(c1716740ufNLIZ2, message2);
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("init edit msg, msg recall or deleted ");
                    sb5.append(l);
                    IMLog.i(StringBuilderCache.release(sb5));
                    this.clear();
                    callBack.invoke(null, null);
                }
            });
            return;
        }
        callBack.invoke(this.e, null);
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
        MsgEditServiceLogic msgEditServiceLogicLIZ = LIZ();
        Integer num = null;
        c1716740ufN = null;
        c1716740ufN = null;
        C1716740ufN c1716740ufN = null;
        num = null;
        num = null;
        num = null;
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
            C1716740ufN c1716740ufN2 = this.e;
            if (c1716740ufN2 != null) {
                charSequence3 = c1716740ufN2.LIZ;
            } else {
                charSequence3 = null;
            }
            if (TextUtils.isEmpty(charSequence3)) {
                C1716740ufN c1716740ufN3 = this.e;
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
            this.e = c1716740ufN;
            AbstractC1754990vf4 abstractC1754990vf4 = (AbstractC1754990vf4) this.i.getValue();
            String strLIZIZ = C1717120ufz.LIZIZ(this.e);
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            abstractC1754990vf4.LJI(str);
            IMLog.i("saveDraft null");
            return;
        }
        C1716740ufN c1716740ufN4 = this.e;
        if (c1716740ufN4 != null) {
            charSequence2 = c1716740ufN4.LIZ;
        } else {
            charSequence2 = null;
        }
        if (Intrinsics.areEqual(charSequence, charSequence2)) {
            C1716740ufN c1716740ufN5 = this.e;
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
            this.e = new C1716740ufN(spannableString, lValueOf2, num, list, c1717210ug8, c1717200ug7, c1717220ug9);
            AbstractC1754990vf4 abstractC1754990vf42 = (AbstractC1754990vf4) this.i.getValue();
            String strLIZIZ2 = C1717120ufz.LIZIZ(this.e);
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            abstractC1754990vf42.LJI(str);
            IMLog.i("saveDraft not null");
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.dr.dra66", "sadr", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }
}
