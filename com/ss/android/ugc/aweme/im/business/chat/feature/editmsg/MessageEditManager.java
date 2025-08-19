package com.ss.android.ugc.aweme.im.business.chat.feature.editmsg;

import X.AbstractC1714740uc9;
import X.C1710350uV4;
import X.C1711310uWc;
import X.C1716740ufN;
import X.C514570Jzw;
import X.C576840Md5;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class MessageEditManager implements DI {
    public static final C576840Md5 l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10457m;
    public final InjectionAware a;
    public final MutableLiveData<Message> b;
    public AbstractC1714740uc9 c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final SessionInfo j;
    public volatile boolean k;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public final Message LJ() {
        return this.b.getValue();
    }

    public final EditingMsgApi LJFF() {
        return (EditingMsgApi) this.f.getValue(this, f10457m[2]);
    }

    public final InputApi LJI() {
        return (InputApi) this.d.getValue(this, f10457m[0]);
    }

    public final ListLogicApi LJII() {
        return (ListLogicApi) this.g.getValue(this, f10457m[3]);
    }

    public final void LIZ() {
        Message value = this.b.getValue();
        if (value != null) {
            this.b.setValue(null);
            int iSwitchPositionInAdapter = LJII().switchPositionInAdapter(LJII().getMessagePositionInAdapter(value));
            if (iSwitchPositionInAdapter >= 0 && iSwitchPositionInAdapter < LJII().getSizeInAdapter()) {
                LJII().notifyItemRangeChanged(iSwitchPositionInAdapter, 1, "edit");
            }
        }
    }

    public final boolean LIZLLL() {
        int iSwitchPositionInAdapter;
        Message value = this.b.getValue();
        if (value == null || (iSwitchPositionInAdapter = LJII().switchPositionInAdapter(LJII().getMessagePositionInAdapter(value))) < 0 || iSwitchPositionInAdapter > LJII().getSizeInAdapter() - 1) {
            return false;
        }
        LJII().notifyItemRangeChanged(iSwitchPositionInAdapter, 1, "edit");
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MessageEditManager.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MessageEditManager.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MessageEditManager.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MessageEditManager.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MessageEditManager.class, "groupSilentServiceLogic", "getGroupSilentServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupSilentServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MessageEditManager.class, "topMessageLogicApi", "getTopMessageLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/topmsg/TopMessageLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        f10457m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        l = new C576840Md5();
    }

    public final void LIZIZ(AbstractC1714740uc9 model) {
        MutableLiveData<C1711310uWc> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        this.c = model;
        GroupSilentServiceLogic groupSilentServiceLogic = (GroupSilentServiceLogic) this.h.getValue(this, f10457m[4]);
        if (groupSilentServiceLogic != null && (mutableLiveData = groupSilentServiceLogic.e) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514570Jzw(new ALambdaS918S0100000_34(this, 195)));
        }
    }

    public MessageEditManager(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = new MutableLiveData<>(null);
        this.d = injectionAware.LJIIIZ(this, InputApi.class, null);
        this.e = injectionAware.LJIIIZ(this, InputDrawerApi.class, null);
        this.f = injectionAware.LJIIIZ(this, EditingMsgApi.class, null);
        this.g = injectionAware.LJIIIZ(this, ListLogicApi.class, null);
        this.h = injectionAware.LJI(this, GroupSilentServiceLogic.class, null);
        this.i = injectionAware.LJI(this, TopMessageLogicApi.class, null);
        this.j = (SessionInfo) injectionAware.get(SessionInfo.class, null);
    }

    public final void LJIIIIZZ(Message message) {
        Long lValueOf;
        if (this.b.getValue() != null) {
            Message value = this.b.getValue();
            Long lValueOf2 = null;
            if (value != null) {
                lValueOf = Long.valueOf(value.getMsgId());
            } else {
                lValueOf = null;
            }
            if (message != null) {
                lValueOf2 = Long.valueOf(message.getMsgId());
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                LIZ();
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.j.getChatType()))) {
                    LJFF().clear(true);
                } else {
                    LJI().clear();
                }
            }
        }
        TopMessageLogicApi topMessageLogicApi = (TopMessageLogicApi) this.i.getValue(this, f10457m[5]);
        if (topMessageLogicApi != null) {
            topMessageLogicApi.refresh();
        }
    }

    public final void LJIIIZ(Message message, boolean z, C1716740ufN c1716740ufN) {
        if (message != null && C1710350uV4.LIZ(message)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start edit msg, uid:");
            sb.append(message.getMsgId());
            IMLog.i(StringBuilderCache.release(sb));
            if (this.b.getValue() != null) {
                LIZ();
            }
            this.b.setValue(message);
            LIZLLL();
            if (ImInputDrawerExp.LIZ(Integer.valueOf(this.j.getChatType()))) {
                LJFF().startEditMsg(message, z, c1716740ufN);
            } else {
                LJI().startEditMsg(message, z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0192  */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.bytedance.im.core.client.callback.IRequestListener, com.bytedance.im.core.client.callback.IRequestListener<com.bytedance.im.core.model.Message>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18, types: [X.0uc9] */
    /* JADX WARN: Type inference failed for: r2v20, types: [X.0uc9] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0ucz] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r25, java.util.List<X.C1717130ug0> r26, final com.bytedance.im.core.client.callback.IRequestListener<com.bytedance.im.core.model.Message> r27) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager.LIZJ(java.lang.String, java.util.List, com.bytedance.im.core.client.callback.IRequestListener):void");
    }
}
