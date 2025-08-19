package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1706640uP5;
import X.InterfaceC1708010uRI;
import X.InterfaceC1709060uSz;
import X.InterfaceC1728110uxi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatStreamOpenChatLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatOpenTopicLogic extends RipsServiceLogic implements InterfaceC1708010uRI, InterfaceC1709060uSz {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final SessionInfo f;
    public final ReadOnlyProperty g;
    public Message h;
    public final CompositeDisposable i;
    public TopicCardStyle j;

    @Override // X.InterfaceC1708010uRI
    public final void LIZ() {
    }

    public final ListLogicApi LJIILLIIL() {
        return (ListLogicApi) this.g.getValue(this, k[3]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((FormatEngineServiceLogic) this.c.getValue(this, k[0])).LJIILLIIL(this);
        LJIILLIIL().addMemoryMsgInterceptor(this);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        FormatEngineServiceLogic formatEngineServiceLogic = (FormatEngineServiceLogic) this.c.getValue(this, k[0]);
        formatEngineServiceLogic.getClass();
        formatEngineServiceLogic.d.remove(this);
        LJIIZILJ();
        EventBusWrapper.unregister(this);
        this.i.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatOpenTopicLogic.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatOpenTopicLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatOpenTopicLogic.class, "formatStreamOpenChatLogic", "getFormatStreamOpenChatLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatStreamOpenChatLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatOpenTopicLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void LJIIZILJ() {
        String uuid;
        if (this.h == null) {
            return;
        }
        Iterator<T> it = LJIILLIIL().getMemoryMsgList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String uuid2 = ((Message) next).getUuid();
            Message message = this.h;
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid2, uuid)) {
                if (next != null) {
                    LJIILLIIL().refresh(CollectionsKt__CollectionsJVMKt.listOf(next), 3, "format_open_topic");
                }
            }
        }
        this.h = null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1706640uP5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIIZILJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatOpenTopicLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, FormatStreamOpenChatLogic.class, null);
        this.f = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.g = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.i = new CompositeDisposable();
        this.j = TopicCardStyle.NORMAL;
    }

    @Override // X.InterfaceC1709060uSz
    public final void LJIIIZ(List<Message> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Message message = this.h;
        if (message == null || Intrinsics.areEqual(message.getLocalExtValue("ext_format_topic_has_been_clicked"), ProfileManager.VERSION) || list.contains(message) || list.size() == 0) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Message message2 = (Message) obj;
            if (message2.getOrderIndex() > 0 && message2.getOrderIndex() < message.getOrderIndex()) {
                list.add(i, message);
                IMLog iMLog = IMLog.LIZ;
                return;
            }
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0108 A[PHI: r4
      0x0108: PHI (r4v2 long) = (r4v1 long), (r4v5 long), (r4v5 long) binds: [B:54:0x0104, B:23:0x005e, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0uR2] */
    @Override // X.InterfaceC1708010uRI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.aweme.im.format.model.FormatRoom r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatOpenTopicLogic.LJII(com.ss.android.ugc.aweme.im.format.model.FormatRoom):void");
    }
}
