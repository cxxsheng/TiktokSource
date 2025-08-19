package com.ss.android.ugc.aweme.im.business.chat.feature.push;

import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.SingleRecallNoticeServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UnderAgeDialogServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleRecallNoticeServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ListLogicApi) this.c.getValue(this, e[0])).registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uNR
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onLoadOlderMessage(List<Message> list) {
                C0FTI.LIZ(list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                C0FTI.LIZ(list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                SingleRecallNoticeServiceLogic singleRecallNoticeServiceLogic = this.a;
                singleRecallNoticeServiceLogic.getClass();
                if (list != null) {
                    for (Message message : list) {
                        if (message.getMsgType() == 1 && !message.isSelf() && !message.isRecalled() && message.getMsgType() == 1) {
                            try {
                                SystemContent systemContent = (SystemContent) C576640Mcl.LIZ(message);
                                if (systemContent.getType() == 132 && "inv".equals(systemContent.getDirection())) {
                                    C559610LqO.LIZJ(message);
                                    UnderAgeDialogServiceLogic underAgeDialogServiceLogic = (UnderAgeDialogServiceLogic) singleRecallNoticeServiceLogic.d.getValue(singleRecallNoticeServiceLogic, SingleRecallNoticeServiceLogic.e[1]);
                                    if (underAgeDialogServiceLogic != null) {
                                        underAgeDialogServiceLogic.LJIJI(8);
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.ut.MessageUtil", "isRemindOpenPushMsg", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                    if ((list instanceof Collection) && list.isEmpty()) {
                        return;
                    }
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!((Message) it.next()).isSelf()) {
                            SingleRecallNoticeServiceLogic singleRecallNoticeServiceLogic2 = this.a;
                            C0FTI.LIZIZ(((ListLogicApi) singleRecallNoticeServiceLogic2.c.getValue(singleRecallNoticeServiceLogic2, SingleRecallNoticeServiceLogic.e[0])).getMessageList());
                            return;
                        }
                    }
                }
            }
        }, false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleRecallNoticeServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleRecallNoticeServiceLogic.class, "underAgeDialogServiceLogic", "getUnderAgeDialogServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/UnderAgeDialogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleRecallNoticeServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.d = getInjectionAware().LJI(this, UnderAgeDialogServiceLogic.class, null);
    }
}
