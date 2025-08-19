package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.InterfaceC1728110uxi;
import X.InterfaceC1731210v2i;
import Y.ASListenerS23S0100000_34;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatRoomScrollTaskServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ReadOnlyProperty c;
    public final List<InterfaceC1731210v2i> d;
    public boolean e;
    public final ASListenerS23S0100000_34 f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatRoomScrollTaskServiceLogic.class, "chatList", "getChatList()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ListApi) this.c.getValue(this, g[0])).addOnScrollListener(this.f);
    }

    public final void LJIILLIIL(InterfaceC1731210v2i interfaceC1731210v2i) {
        if (interfaceC1731210v2i == null) {
            return;
        }
        ((ArrayList) this.d).add(interfaceC1731210v2i);
        if (!this.e) {
            interfaceC1731210v2i.execute();
        }
    }

    public final void LJIIZILJ(InterfaceC1731210v2i interfaceC1731210v2i) {
        if (interfaceC1731210v2i == null) {
            return;
        }
        ((ArrayList) this.d).remove(interfaceC1731210v2i);
        interfaceC1731210v2i.pause();
        interfaceC1731210v2i.recycle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomScrollTaskServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.d = new ArrayList();
        this.f = new ASListenerS23S0100000_34(this, 15);
    }
}
