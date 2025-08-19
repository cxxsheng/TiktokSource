package com.bytedance.ies.im.core.client;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import X.C1748690vUu;
import X.C20433414qf;
import X.C20433614qh;
import X.C399330FeS;
import X.C399360FeV;
import X.InterfaceC1710110uUg;
import X.RunnableC20394514kO;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IConversationModel;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical$handleClick$1$1$onItemClick$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationModelImpl extends AbstractC1754990vf4 {
    public final String LIZIZ;
    public final Lazy LIZJ;
    public Conversation LIZLLL;

    @Override // X.AbstractC1754990vf4
    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIIL() {
        LJIJJ().unregister();
    }

    @Override // X.AbstractC1754990vf4
    public final Conversation LIZIZ() {
        Conversation conversationLJII = C20433414qf.LIZIZ.LJII(this.LIZIZ);
        if (conversationLJII == null) {
            return this.LIZLLL;
        }
        return conversationLJII;
    }

    public final IConversationModel LJIJJ() {
        return (IConversationModel) this.LIZJ.getValue();
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIILIIL(Conversation conversation) {
        LJIJJ().updateConversation(conversation);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJFF(InterfaceC1710110uUg observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJIJJ().o0(observer);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJI(String draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        LJIJJ().saveDraft(draft);
    }

    public final void LJIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJIJJ().j0(null, key);
    }

    public final void LJJI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LJIJJ().m(conversationId);
    }

    public ConversationModelImpl(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZIZ = conversationId;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 26));
    }

    public final Member LJIJJLI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (C1748690vUu.LJ(uid) <= 0) {
            return null;
        }
        return C20433614qh.LJ().LLJILJILJ(this.LIZIZ, uid);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJ(boolean z, IRequestListener<Conversation> iRequestListener) {
        LJIJJ().mute(z, iRequestListener);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIIIZ(List list, C399330FeS c399330FeS) {
        LJIJJ().o1(list, c399330FeS);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIIJ(List list, AbstractC1834280xix abstractC1834280xix) {
        LJIJJ().x2(list, abstractC1834280xix);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIIJJI(boolean z, AbstractC1834280xix abstractC1834280xix) {
        LJIJJ().stickTop(z, abstractC1834280xix);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIIZILJ(boolean z, ThreadProfileLogical$handleClick$1$1$onItemClick$1 threadProfileLogical$handleClick$1$1$onItemClick$1) {
        LJIJJ().O2(z, threadProfileLogical$handleClick$1$1$onItemClick$1);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIILJJIL(Map<String, String> ext, IRequestListener<Conversation> iRequestListener) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        LJIJJ().LLILL(ext, iRequestListener);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIILL(String name, AbstractC1834280xix abstractC1834280xix) {
        Intrinsics.checkNotNullParameter(name, "name");
        LJIJJ().V1(name, abstractC1834280xix);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIILLIIL(Map<String, String> ext, IRequestListener<Conversation> iRequestListener) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        LJIJJ().LLIIL(ext, iRequestListener);
    }

    @Override // X.AbstractC1754990vf4
    public final void LJII(SpeakPermissionMode mode, C399360FeV listener) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIJJ().LLLLZLL(mode, listener);
    }

    public final void LJIJI(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LJIJJ().LLJLIL(key, value, null);
    }

    public final void LJJ(Map<String, String> ext, final IRequestListener<Conversation> iRequestListener) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        LJIJJ().updateLocal(ext, new Runnable() { // from class: X.14kP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IRequestListener<Conversation> iRequestListener2 = iRequestListener;
                if (iRequestListener2 != null) {
                    iRequestListener2.onSuccess(C20433414qf.LIZIZ.LJII(this.LIZIZ));
                }
            }
        });
    }

    @Override // X.AbstractC1754990vf4
    public final void LJIIIIZZ(String uid, String alias, IRequestListener iRequestListener) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(alias, "alias");
        long jLJFF = C1748690vUu.LJFF(uid, iRequestListener);
        if (jLJFF <= 0) {
            return;
        }
        LJIJJ().F1(jLJFF, alias, iRequestListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.14kO] */
    public final void LJIJ(String key, String value, final IRequestListener<Conversation> iRequestListener, boolean z) {
        RunnableC20394514kO runnableC20394514kO;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (iRequestListener != null) {
            runnableC20394514kO = new Runnable() { // from class: X.14kO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    iRequestListener.onSuccess(C20433414qf.LIZIZ.LJII(this.LIZIZ));
                }
            };
        } else {
            runnableC20394514kO = null;
        }
        LJIJJ().O1(key, value, runnableC20394514kO, z);
    }
}
