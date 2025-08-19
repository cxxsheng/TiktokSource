package com.ss.android.ugc.aweme.im.sdk.live;

import X.InterfaceC503460Ji1;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.live.model.LiveGroupData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes31.dex */
public final class IMSongGroupLiveViewModel extends ViewModel implements InterfaceC503460Ji1 {
    public static final /* synthetic */ int d = 0;
    public boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(425));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(3212));

    static {
        Reflection.getOrCreateKotlinClass(IMSongGroupLiveViewModel.class).getSimpleName();
    }

    public final void Zk1() {
        IMSongGroupLiveHintManager iMSongGroupLiveHintManager = IMSongGroupLiveHintManager.LIZ;
        CopyOnWriteArraySet groupIds = (CopyOnWriteArraySet) this.b.getValue();
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        IMSongGroupLiveHintManager.LJFF = groupIds;
        ((Set) IMSongGroupLiveHintManager.LIZIZ.getValue()).add(this);
        IMSongGroupLiveHintManager.LIZJ = true;
        QmiHandler.removeCallbacks2((Handler) IMSongGroupLiveHintManager.LJIIIZ.getValue(), IMSongGroupLiveHintManager.LJIIJ);
        long jCurrentTimeMillis = (System.currentTimeMillis() - IMSongGroupLiveHintManager.LIZLLL) - 600000;
        if (jCurrentTimeMillis < 0) {
            IMSongGroupLiveHintManager.LIZ(-jCurrentTimeMillis);
        } else {
            IMSongGroupLiveHintManager.LJ();
            IMSongGroupLiveHintManager.LIZ(0L);
        }
    }

    @Override // X.InterfaceC503460Ji1
    public final void mB(Map<String, LiveGroupData> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ((LiveData) this.c.getValue()).postValue(result);
    }

    public final void al1(List<? extends Conversation> list) {
        String conversationId;
        ArrayList arrayList = new ArrayList();
        for (Conversation conversation : list) {
            Conversation conversation2 = conversation;
            if (conversation2 != null && (ConversationExtKt.LLIIJLIL(conversation2) || ConversationExtKt.LLIIL(conversation2))) {
                if (IMSongGroupLiveHintManager.LIZJ(conversation2)) {
                    arrayList.add(conversation);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Conversation conversation3 = (Conversation) it.next();
            if (conversation3 != null) {
                conversationId = conversation3.getConversationId();
            } else {
                conversationId = null;
            }
            arrayList2.add(conversationId);
        }
        if (!Intrinsics.areEqual(arrayList2, this.b.getValue())) {
            ((CopyOnWriteArraySet) this.b.getValue()).clear();
            ((CopyOnWriteArraySet) this.b.getValue()).addAll(arrayList2);
            if (this.a) {
                Zk1();
            }
        }
    }

    public final void Yk1(boolean z, boolean z2) {
        boolean z3;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.a == z3) {
            return;
        }
        this.a = z3;
        if (z) {
            Zk1();
            return;
        }
        IMSongGroupLiveHintManager iMSongGroupLiveHintManager = IMSongGroupLiveHintManager.LIZ;
        ((Set) IMSongGroupLiveHintManager.LIZIZ.getValue()).remove(this);
        if (!IMSongGroupLiveHintManager.LIZJ) {
            return;
        }
        QmiHandler.removeCallbacks2((Handler) IMSongGroupLiveHintManager.LJIIIZ.getValue(), IMSongGroupLiveHintManager.LJIIJ);
    }
}
