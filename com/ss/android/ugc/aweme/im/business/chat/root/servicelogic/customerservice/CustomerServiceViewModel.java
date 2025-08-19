package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.customerservice;

import X.C0FEA;
import X.C0K16;
import X.C0MPA;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1736770vBg;
import X.C1736950vBy;
import X.C1745020vOz;
import X.C20433414qf;
import X.C20437114rG;
import X.C579310Mh4;
import X.InterfaceC557060LmH;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMRedundantNoticeOffline;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CustomerServiceViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public SessionInfo b;
    public WeakReference<Context> c;
    public volatile boolean d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(224));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(523));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(522));

    public final boolean al1() {
        if (IMRedundantNoticeOffline.LIZ() || this.d) {
            return false;
        }
        boolean zLJFF = PrivateConfigManager.LJFF(this.b, (IMUser) ((LiveData) this.e.getValue()).getValue());
        Message message = (Message) ((LiveData) this.f.getValue()).getValue();
        if (!zLJFF || message == null || !message.isSelf() || C1729600v07.LJJIIZ(message)) {
            return false;
        }
        if ((message.getMsgStatus() != 2 && message.getMsgStatus() != 5) || System.currentTimeMillis() - message.getCreatedAt() < ((Number) this.a.getValue()).intValue()) {
            return false;
        }
        return true;
    }

    public final void Yk1() {
        String conversationId;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.b;
        Context context = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        String string = Uri.parse("aweme://im/parse_schema").buildUpon().appendQueryParameter("type", GeckoXAdapter.DEFAULT_BUCKET_ID).appendQueryParameter("rule", "0").appendQueryParameter("source", "2").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() == 0) {
            WeakReference<Context> weakReference = this.c;
            if (weakReference != null) {
                context = weakReference.get();
            }
            C1745020vOz.LJII(context, R.string.__res_0x7f1145f0, 0, 12);
            return;
        }
        SystemContent systemContent = new SystemContent();
        systemContent.setType(9999);
        systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f113e3d));
        SystemContent.Key key = new SystemContent.Key();
        key.setAction(4);
        key.setLink(string);
        key.setKey(ProfileManager.VERSION);
        key.setName(C0FEA.LIZ(R.string.__res_0x7f113e3c));
        systemContent.setTemplate(new SystemContent.Key[]{key});
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversationLJII);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
        builderLIZ.msgType(1);
        builderLIZ.LIZ.localExt = MapsKt__MapsJVMKt.mapOf(new Pair("AUTO_REPLAY_TAG_KEY", ProfileManager.VERSION));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        C1736770vBg.LIZ(messageBuild, null, null, null);
        this.d = true;
    }

    public static boolean Zk1(Message message) {
        if (message == null) {
            return false;
        }
        if (C1729600v07.LJJIIZ(message) && (message.getMsgType() != 1 || !Intrinsics.areEqual(message.getLocalExt().get("AUTO_REPLAY_TAG_KEY"), ProfileManager.VERSION))) {
            return false;
        }
        return true;
    }

    public final void cl1(IMUser imUser) {
        Message lastMessage;
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        if (this.b == null) {
            return;
        }
        if (((LiveData) this.e.getValue()).getValue() == null) {
            ((LiveData) this.e.getValue()).postValue(imUser);
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.b;
        Intrinsics.checkNotNull(sessionInfo);
        Conversation conversationLJII = c20433414qfLIZ.LJII(sessionInfo.getConversationId());
        Message lastMessage2 = null;
        if (conversationLJII != null) {
            lastMessage = conversationLJII.getLastMessage();
        } else {
            lastMessage = null;
        }
        if (Zk1(lastMessage)) {
            LiveData liveData = (LiveData) this.f.getValue();
            if (conversationLJII != null) {
                lastMessage2 = conversationLJII.getLastMessage();
            }
            liveData.postValue(lastMessage2);
        }
    }

    public final void dl1(List<Message> list) {
        if (list == null || ((LiveData) this.f.getValue()).getValue() != null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Zk1((Message) next)) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        ((LiveData) this.f.getValue()).postValue(arrayList2.get(0));
    }

    public final void bl1(FragmentActivity activity, SessionInfo session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = session;
        this.c = new WeakReference<>(activity);
        C579310Mh4.LIZJ().getClass();
        LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity);
        ((LiveData) this.f.getValue()).observe(lifecycleOwnerLIZLLL, new AObjectS151S0100000_13(this, 77));
        ((LiveData) this.e.getValue()).observe(lifecycleOwnerLIZLLL, new C0K16(new ALambdaS897S0100000_13(this, 413)));
    }
}
