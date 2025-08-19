package com.ss.android.ugc.aweme.im.format.rips.longclick;

import X.C0MW9;
import X.C1703270uJe;
import X.C1703280uJf;
import X.C1706580uOz;
import X.C1709400uTX;
import X.C1711350uWg;
import X.C1751770vZs;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatLongClickFunBtnServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final CompositeDisposable c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        this.c.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLongClickFunBtnServiceLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLongClickFunBtnServiceLogic.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        new LongClickFuncBtn() { // from class: X.0uOp
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.jg1;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f1132ef;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (this.LIZIZ) {
                    return R.drawable.__res_0x7f082059;
                }
                return R.drawable.__res_0x7f08205a;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                if (this.LIZIZ) {
                    return "format_like";
                }
                return "format_like_cancel";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJI();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                this.LIZIZ = !Intrinsics.areEqual(C1708980uSr.LJ(currentMsg), ProfileManager.VERSION);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                if (!this.LIZIZ) {
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(btn.getContext(), R.string.__res_0x7f11b489);
                    return;
                }
                C1708980uSr.LJIJ(message, ProfileManager.VERSION);
                C1709650uTw c1709650uTw = C1706420uOj.q;
                String conversationId = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                c1709650uTw.getClass();
                C1709650uTw.LIZIZ(message, conversationId, false);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("press_type", "long_press");
                HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
                if (mapLJFF != null) {
                    for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Context context = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) RipsDslKt.getRipsService(context, FormatLoggerServiceLogic.class, RipsScene.ChatRoom);
                if (formatLoggerServiceLogic != null) {
                    formatLoggerServiceLogic.LJIJI(message, "format_message_like", linkedHashMap);
                }
            }
        };
        new LongClickFuncBtn() { // from class: X.0uOo
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.jg0;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f1132ed;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (this.LIZIZ) {
                    return R.drawable.__res_0x7f082057;
                }
                return R.drawable.__res_0x7f082058;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                if (this.LIZIZ) {
                    return "format_dislike";
                }
                return "format_dislike_cancel";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJII();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                boolean z;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                String strLJ = C1708980uSr.LJ(currentMsg);
                if (!Intrinsics.areEqual(strLJ, "2") && !Intrinsics.areEqual(strLJ, "3")) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZIZ = z;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                if (Intrinsics.areEqual(C1708980uSr.LJ(message), "2")) {
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(btn.getContext(), R.string.__res_0x7f11b489);
                    return;
                }
                Context context = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) RipsDslKt.getRipsService(context, FormatLoggerServiceLogic.class, RipsScene.ChatRoom);
                if (this.LIZIZ) {
                    C1708980uSr.LJIJ(message, "3");
                    C1709650uTw c1709650uTw = C1706420uOj.q;
                    String conversationId = message.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    c1709650uTw.getClass();
                    C1709650uTw.LIZIZ(message, conversationId, true);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("press_type", "long_press");
                    if (formatLoggerServiceLogic != null) {
                        formatLoggerServiceLogic.LJIJI(message, "format_message_dislike", linkedHashMap);
                    }
                }
                C1709650uTw c1709650uTw2 = C1706420uOj.q;
                Context context2 = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c1709650uTw2.getClass();
                if (C1709650uTw.LIZ(message, context2)) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("feedback_method", "dislike_feedback");
                    linkedHashMap2.put("action_type", "show");
                    if (formatLoggerServiceLogic != null) {
                        formatLoggerServiceLogic.LJIJI(message, "format_feedback_popup", linkedHashMap2);
                    }
                }
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLongClickRecallItemClick(C1703280uJf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LIZIZ("FormatLongClickFunBtnServiceLogic", "onLongClickRecallItemClick");
        LJIILLIIL(event.LIZIZ, event.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLongClickFunBtnServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new CompositeDisposable();
        this.d = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
    }

    @Subscribe
    public final void onLongClickCopyItemClick(C0MW9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = event.LIZ;
        if (sessionInfo != null && sessionInfo.isFormatChat()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap<String, String> mapLJFF = C1709400uTX.LJFF(event.LIZIZ);
            if (mapLJFF != null) {
                for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ((FormatLoggerServiceLogic) this.e.getValue(this, f[1])).LJIJI(event.LIZIZ, "format_message_copy", linkedHashMap);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLongClickDeleteItemClick(C1703270uJe event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LIZIZ("FormatLongClickFunBtnServiceLogic", "onLongClickDeleteItemClick");
        SessionInfo sessionInfo = event.LIZ;
        Message message = event.LIZIZ;
        LJIILLIIL(message, sessionInfo);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("delete_type", "single");
        HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
        if (mapLJFF != null) {
            for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ((FormatLoggerServiceLogic) this.e.getValue(this, f[1])).LJIJI(message, "format_delete_message", linkedHashMap);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMultiChoiceDeleteItemClick(C1706580uOz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMultiChoiceDeleteItemClick selected msg size is ");
        sb.append(event.LIZIZ.size());
        IMLog.LIZIZ("FormatLongClickFunBtnServiceLogic", StringBuilderCache.release(sb));
        SessionInfo sessionInfo = event.LIZ;
        List<Message> list = event.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            arrayList.add(Long.valueOf(message.getMsgId()));
            LJIILLIIL(message, sessionInfo);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("delete_type", "multi");
        linkedHashMap.put("message_id_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ((FormatLoggerServiceLogic) this.e.getValue(this, f[1])).LJIJ("format_delete_message", linkedHashMap);
    }

    public final void LJIILLIIL(Message message, SessionInfo sessionInfo) {
        FormatRoom value;
        Owner owner;
        long jLongValue;
        String str;
        Long digitalId;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        C1711350uWg c1711350uWg = ((FormatPlayServiceLogic) this.d.getValue(this, f[0])).e;
        if (c1711350uWg != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null) {
            value = interfaceC1162704ZyKl1.getValue();
        } else {
            value = null;
        }
        if (sessionInfo != null && sessionInfo.isFormatChat() && value != null && (owner = value.getOwner()) != null) {
            long userId = owner.getUserId();
            FormatRoom.FormatUser formatInfo = value.getFormatInfo();
            if (formatInfo != null && (digitalId = formatInfo.getDigitalId()) != null) {
                jLongValue = digitalId.longValue();
            } else {
                jLongValue = 0;
            }
            String reqId = C1709400uTX.LJIIIZ(message);
            if (message.isSelf()) {
                str = "user";
            } else {
                str = "assistant";
            }
            FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
            Intrinsics.checkNotNullParameter(reqId, "reqId");
            Disposable disposableSubscribe = C1751770vZs.LIZ.deleteHistory(userId, jLongValue, reqId, str).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(211), 81), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(212), 81));
            if (disposableSubscribe != null) {
                DisposableKt.bind(disposableSubscribe, this.c);
            }
        }
    }
}
