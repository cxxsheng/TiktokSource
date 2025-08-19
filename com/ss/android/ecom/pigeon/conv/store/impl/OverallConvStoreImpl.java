package com.ss.android.ecom.pigeon.conv.store.impl;

import X.C0LTK;
import X.C0LTL;
import X.C1100630ede;
import X.InterfaceC1100100ecn;
import X.InterfaceC1100940ee9;
import com.GlobalProxyLancet;
import com.ss.android.ecom.pigeon.conv.store.IConvStore;
import com.ss.android.ecom.pigeon.conv.store.impl.OverallConvStoreImpl;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class OverallConvStoreImpl implements InterfaceC1100940ee9 {
    public final IMProxyClient LIZ;
    public final InterfaceC1100100ecn LIZIZ;
    public final Lazy LIZJ;
    public final C0LTL LIZLLL;
    public final OverallConvStoreImpl$observerForIMCloud$1 LJ;

    public final Map<Integer, C0LTK> LIZJ() {
        return (Map) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1100940ee9
    public final void onLogin() {
        this.LIZ.getConversationListModel().addObserver(this.LJ);
        this.LIZ.registerGlobal(this.LIZLLL);
    }

    @Override // X.InterfaceC1100940ee9
    public final void onLogout() {
        this.LIZ.getConversationListModel().removeObserver(this.LJ);
        this.LIZ.removeGlobal(this.LIZLLL);
    }

    @Override // X.InterfaceC1100940ee9
    public final void LIZIZ(IConvStore<?> store) {
        Intrinsics.checkNotNullParameter(store, "store");
        synchronized (this) {
            LIZJ().remove(Integer.valueOf(store.getInboxType()));
        }
    }

    @Override // X.InterfaceC1100940ee9
    public final void LIZ(IConvStore store, C1100630ede convObserver) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(convObserver, "convObserver");
        synchronized (this) {
            LIZJ().put(Integer.valueOf(store.getInboxType()), convObserver);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0LTL] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ecom.pigeon.conv.store.impl.OverallConvStoreImpl$observerForIMCloud$1] */
    public OverallConvStoreImpl(IMProxyClient proxyClient, InterfaceC1100100ecn depend) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZ = proxyClient;
        this.LIZIZ = depend;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(39));
        this.LIZLLL = new IMProxyReadInfoUpdateListener() { // from class: X.0LTL
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener
            public final void onQueryRadInfo() {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener
            public final void onConReadInfoUpdate(List<String> cid) {
                Intrinsics.checkNotNullParameter(cid, "cid");
                OverallConvStoreImpl overallConvStoreImpl = this.LIZ;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = cid.iterator();
                while (it.hasNext()) {
                    IMProxyConversation conversation = overallConvStoreImpl.LIZ.getConversationListModel().getConversation((String) it.next());
                    if (conversation != null) {
                        arrayList.add(conversation);
                    }
                }
                OverallConvStoreImpl overallConvStoreImpl2 = this.LIZ;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    IMProxyConversation iMProxyConversation = (IMProxyConversation) it2.next();
                    C0LTK c0ltk = overallConvStoreImpl2.LIZJ().get(Integer.valueOf(iMProxyConversation.getInboxType()));
                    if (c0ltk != null) {
                        c0ltk.onUpdateConversation(iMProxyConversation, 10000);
                    }
                }
            }
        };
        this.LJ = new IMProxyConversationObserver() { // from class: com.ss.android.ecom.pigeon.conv.store.impl.OverallConvStoreImpl$observerForIMCloud$1
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onQueryConversation(Map<String, IMProxyConversation> map) {
                BuildersKt__Builders_commonKt.launch$default(this.LIZ.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new OverallConvStoreImpl$observerForIMCloud$1$onQueryConversation$1(this.LIZ, null), 2, null);
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onCreateConversation(IMProxyConversation conversation) {
                C0LTK c0ltk;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                int inboxType = conversation.getInboxType();
                OverallConvStoreImpl overallConvStoreImpl = this.LIZ;
                synchronized (overallConvStoreImpl) {
                    c0ltk = overallConvStoreImpl.LIZJ().get(Integer.valueOf(inboxType));
                }
                if (c0ltk != null) {
                    c0ltk.onCreateConversation(conversation);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onDeleteConversation(IMProxyConversation conversation) {
                C0LTK c0ltk;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                int inboxType = conversation.getInboxType();
                OverallConvStoreImpl overallConvStoreImpl = this.LIZ;
                synchronized (overallConvStoreImpl) {
                    c0ltk = overallConvStoreImpl.LIZJ().get(Integer.valueOf(inboxType));
                }
                if (c0ltk != null) {
                    c0ltk.onDeleteConversation(conversation);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onDissolveConversation(IMProxyConversation conversation) {
                C0LTK c0ltk;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                int inboxType = conversation.getInboxType();
                OverallConvStoreImpl overallConvStoreImpl = this.LIZ;
                synchronized (overallConvStoreImpl) {
                    c0ltk = overallConvStoreImpl.LIZJ().get(Integer.valueOf(inboxType));
                }
                if (c0ltk != null) {
                    c0ltk.onDissolveConversation(conversation);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onQueryConversationPage(Map<String, IMProxyConversation> map, boolean z) {
                BuildersKt__Builders_commonKt.launch$default(this.LIZ.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1(this.LIZ, z, null), 2, null);
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onAddMembers(IMProxyConversation conversation, List<? extends IMProxyMember> members) {
                C0LTK c0ltk;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(members, "members");
                int inboxType = conversation.getInboxType();
                OverallConvStoreImpl overallConvStoreImpl = this.LIZ;
                synchronized (overallConvStoreImpl) {
                    c0ltk = overallConvStoreImpl.LIZJ().get(Integer.valueOf(inboxType));
                }
                if (c0ltk != null) {
                    c0ltk.onAddMembers(conversation, members);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onRemoveMembers(IMProxyConversation conversation, List<? extends IMProxyMember> members) {
                C0LTK c0ltk;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(members, "members");
                int inboxType = conversation.getInboxType();
                OverallConvStoreImpl overallConvStoreImpl = this.LIZ;
                synchronized (overallConvStoreImpl) {
                    c0ltk = overallConvStoreImpl.LIZJ().get(Integer.valueOf(inboxType));
                }
                if (c0ltk != null) {
                    c0ltk.onRemoveMembers(conversation, members);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
            public final void onUpdateConversation(IMProxyConversation conversation, int i) {
                C0LTK c0ltk;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                int inboxType = conversation.getInboxType();
                OverallConvStoreImpl overallConvStoreImpl = this.LIZ;
                synchronized (overallConvStoreImpl) {
                    c0ltk = overallConvStoreImpl.LIZJ().get(Integer.valueOf(inboxType));
                }
                if (c0ltk != null) {
                    c0ltk.onUpdateConversation(conversation, i);
                }
            }
        };
    }
}
