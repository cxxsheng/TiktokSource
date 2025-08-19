package com.bytedance.im.core.internal.utils;

import X.C1831390xeI;
import X.InterfaceC375220Egf;
import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TestUtils extends MultiInstanceBaseObject implements InterfaceC375220Egf {
    public final StringBuffer a;

    public static final class Companion {
    }

    @Override // X.InterfaceC375220Egf
    public final StringBuffer s1() {
        return this.a;
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestUtils(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new StringBuffer();
    }

    public final void g3(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.a.append(string);
    }

    @Override // X.InterfaceC375220Egf
    public final List<Message> getConversationAllMessage(final String str) {
        return (List) executeReadBlock("TestUtils.getConversationAllMessage", DbType.MSG, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.TestUtils.getConversationAllMessage.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return TestUtils.this.getIMMsgDaoDelegate().getConversationAllMessage(str);
            }
        });
    }

    @Override // X.InterfaceC375220Egf
    public final void LJJIJL(final String str, final String str2) {
        executeWrite("testRealDeleteMsg", DbType.MSG, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.TestUtils$testRealDeleteMsg$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Boolean.valueOf(this.a.getIMMsgDaoDelegate().LJJIJL(str, str2));
            }
        });
    }

    @Override // X.InterfaceC375220Egf
    public final void getConversation(final String cid, final IRequestListener<Conversation> callback) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getDebugConfigUtils().isDebug() && !TextUtils.isEmpty(cid)) {
            DbTaskParams dbTaskParams = new DbTaskParams("TestUtils_getConversation", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.TestUtils$getConversation$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return this.a.getIMConversationDaoReadDelegate().i3(cid);
                }
            });
            dbTaskParams.LJFF = new ITaskCallback() { // from class: com.bytedance.im.core.internal.utils.TestUtils.getConversation.1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    callback.onSuccess(obj);
                }
            };
            executeDB(dbTaskParams);
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "mode error";
        callback.onFailure(iMError);
    }

    public final void h3(long j, Conversation conversation, Message message) {
        Message.Builder builder = new Message.Builder(getModuleDepend());
        builder.conversation(conversation);
        builder.msgType(message.getMsgType());
        builder.content(message.getContent());
        Message messageBuild = builder.build();
        messageBuild.setOrderIndex(j);
        final ALambdaS315S0300000_41 aLambdaS315S0300000_41 = new ALambdaS315S0300000_41(this, conversation, messageBuild, 6);
        executeWrite("buildLocalTestMsg", DbType.MSG, DbExePriority.NORMAL, new ITaskRunnable(aLambdaS315S0300000_41) { // from class: com.bytedance.im.core.internal.utils.TestUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS315S0300000_41, "function");
                this.a = aLambdaS315S0300000_41;
            }

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final /* synthetic */ Object LJLJLLL() {
                return this.a.invoke();
            }
        });
    }

    @Override // X.InterfaceC375220Egf
    public final void W0(final C1831390xeI callback, final int i, int i2) {
        int i3 = i2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getDebugConfigUtils().isDebug()) {
            Conversation conversation = (Conversation) executeReadBlock("TestUtilsbuildLocalTestData", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.TestUtils$buildLocalTestData$conversation$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return this.a.getIMConversationDaoDelegate().getLatestSingleConversation();
                }
            });
            if (conversation != null) {
                final Message lastMessage = conversation.getLastMessage();
                if (i > i3) {
                    i3 = i;
                }
                final int i4 = i3 / i;
                final int i5 = i3 % i;
                final int i6 = getSPUtils().a.getInt("local_conv_num", 0);
                if (1 <= i) {
                    final int i7 = 1;
                    while (true) {
                        final Conversation conversation2 = conversation;
                        final int i8 = i7;
                        DbTaskParams dbTaskParams = new DbTaskParams("TestUtils_buildLocalTestData", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.TestUtils$buildConversation$1
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                TestUtils testUtils = this.a;
                                int i9 = i7;
                                Conversation conversation3 = conversation2;
                                int i10 = i4;
                                int i11 = i5;
                                int i12 = i;
                                Message message = lastMessage;
                                Intrinsics.checkNotNull(message);
                                int i13 = i6;
                                testUtils.getClass();
                                long j = 1;
                                for (int i14 = 0; i14 < i10; i14++) {
                                    testUtils.h3(j, conversation3, message);
                                    j++;
                                }
                                if (i9 == i12) {
                                    if (i11 != 0) {
                                        for (int i15 = 0; i15 < i11; i15++) {
                                            testUtils.h3(j, conversation3, message);
                                            j++;
                                        }
                                    }
                                    testUtils.getSPUtils().a.putInt("local_conv_num", i12 + i13);
                                }
                                if (testUtils.getIMConversationDaoDelegate().hasLocalConversation(conversation3.getConversationId())) {
                                    testUtils.getIMConversationDaoDelegate().updateConversation(conversation3);
                                } else {
                                    conversation3.setLegalUid(testUtils.getUid());
                                    conversation3.setLegalFrom("TestUtils");
                                    testUtils.getIMConversationDaoDelegate().insertConversation(conversation3);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        dbTaskParams.LJFF = new ITaskCallback() { // from class: com.bytedance.im.core.internal.utils.TestUtils$buildConversation$2
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj) {
                                callback.onSuccess(Float.valueOf((i8 * 100.0f) / i));
                            }
                        };
                        dbTaskParams.LJI = getExecutorFactory().LLIILII();
                        executeDB(dbTaskParams);
                        if (i8 != i) {
                            i7 = i8 + 1;
                            conversation = conversation2;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZJ = "conversation is null";
                callback.onFailure(iMError);
            }
        } else {
            IMError iMError2 = IMError.LIZIZ().LIZ;
            iMError2.LIZJ = "mode error";
            callback.onFailure(iMError2);
        }
    }
}
