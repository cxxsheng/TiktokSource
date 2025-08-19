package com.bytedance.im.core.model;

import X.AbstractC1834280xix;
import X.C14O5;
import X.C14O6;
import X.C1720530ulU;
import X.C1720540ulV;
import X.C1749690vWW;
import X.C1834170xim;
import X.C1834200xip;
import X.C1834330xj2;
import X.C1834350xj4;
import X.C20430714qE;
import X.C375450Eh2;
import X.C396890FaW;
import X.C399290FeO;
import X.C399330FeS;
import X.C399350FeU;
import X.C399360FeV;
import X.RunnableC20394514kO;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical$handleClick$1$1$onItemClick$1;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IConversationModel {
    void D1(boolean z, boolean z2, boolean z3, C1834350xj4 c1834350xj4);

    void F1(long j, String str, IRequestListener iRequestListener);

    void J2(long j, long j2, Map map, C20430714qE c20430714qE);

    void K(long j, int i, IRequestListener iRequestListener);

    void LJJLIIIJL(long j, String str);

    void LJLLILLLL(String str, String str2, C375450Eh2 c375450Eh2);

    void LJLLL(List list, C399290FeO c399290FeO);

    void LLI(C1749690vWW c1749690vWW);

    void LLIIL(Map<String, String> map, IRequestListener iRequestListener);

    void LLILL(Map<String, String> map, IRequestListener<Conversation> iRequestListener);

    void LLJJI(String str, Map map, C1834200xip c1834200xip);

    void LLJJJIL(String str, IRequestListener<List<Member>> iRequestListener);

    void LLJLIL(String str, String str2, C14O5 c14o5);

    void LLLJ(List list, Map map, C1834330xj2 c1834330xj2);

    void LLLLIL(String str, int i, Member member, IRequestListener<Boolean> iRequestListener);

    void LLLLLIL(String str, Map map, IRequestListener2 iRequestListener2);

    void LLLLZLL(SpeakPermissionMode speakPermissionMode, C399360FeV c399360FeV);

    void M1(long j, String str);

    void O1(String str, String str2, RunnableC20394514kO runnableC20394514kO, boolean z);

    void O2(boolean z, ThreadProfileLogical$handleClick$1$1$onItemClick$1 threadProfileLogical$handleClick$1$1$onItemClick$1);

    void V0(IRequestListener<List<Member>> iRequestListener);

    void V1(String str, AbstractC1834280xix abstractC1834280xix);

    void Y(C1720540ulV c1720540ulV);

    void a0(String str, C1834170xim c1834170xim);

    void addConversationBots(String str, long j, List<Long> list, Map<String, String> map, IRequestListener<List<ChatBot>> iRequestListener);

    void createSubInfo(CreateConversationBean createConversationBean, IRequestListener<ConversationSubInfo> iRequestListener);

    void d2(long j, List list, Map map, C396890FaW c396890FaW);

    void e3(List list, int i, IRequestListener iRequestListener);

    void f1(C1720530ulU c1720530ulU);

    void g(boolean z, C399350FeU c399350FeU);

    String getConversationId();

    void j0(C14O6 c14o6, String str);

    void m(String str);

    void mute(boolean z, IRequestListener<Conversation> iRequestListener);

    void o0(IConversationObserver iConversationObserver);

    void o1(List list, C399330FeS c399330FeS);

    void q0(String str, AbstractC1834280xix abstractC1834280xix);

    void removeConversationBots(String str, long j, List<Long> list, Map<String, String> map, IRequestListener<List<ChatBot>> iRequestListener);

    void saveDraft(String str);

    void stickTop(boolean z, IRequestListener<Conversation> iRequestListener);

    void unregister();

    void updateConversation(Conversation conversation);

    void updateLocal(Map<String, String> map, Runnable runnable);

    void x2(List list, AbstractC1834280xix abstractC1834280xix);
}
