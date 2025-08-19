package com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel;

import X.C0IRD;
import X.C0IRJ;
import X.C1723450uqC;
import X.C1730550v1e;
import X.C529980Kjh;
import X.C575280MaZ;
import X.InterfaceC1730600v1j;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class SpecificMsgListViewModel extends BaseMediaViewModel {
    public static final /* synthetic */ int s = 0;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 892));
    public int o = -1;
    public int p = 1;
    public boolean q = true;
    public boolean r = true;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1730600v1j dl1() {
        return (InterfaceC1730600v1j) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        dl1().unBind();
        this.r = true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel
    public final void onActivityStart() {
        super.onActivityStart();
        if (!this.q) {
            C0IRD c0ird = C0IRJ.LIZ;
            if (C0IRJ.LIZIZ) {
                el1(dl1().getMessageList(), true);
            }
        }
        this.q = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel
    public final void init() {
        Message lastMessage;
        C1730550v1e c1730550v1e;
        super.init();
        this.c.clear();
        this.r = true;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
            if (dl1().LIZJ().isEmpty()) {
                dl1().LIZJ().add(lastMessage);
            }
            InterfaceC1730600v1j interfaceC1730600v1jDl1 = dl1();
            if ((interfaceC1730600v1jDl1 instanceof C1730550v1e) && (c1730550v1e = (C1730550v1e) interfaceC1730600v1jDl1) != null && c1730550v1e.LJI) {
                el1(dl1().getMessageList(), false);
                return;
            } else {
                dl1().LIZ();
                return;
            }
        }
        this.d.postValue("fresh_finish");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
        if (list == null || list.size() < 20) {
            this.r = false;
        }
        el1(dl1().getMessageList(), false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
        el1(new ArrayList(), false);
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClearMessage ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void el1(List<Message> list, boolean z) {
        boolean z2;
        List<Integer> list2 = C575280MaZ.LIZ;
        int i = 4;
        List listLIZ = C575280MaZ.LIZ(list, this.i, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listLIZ.iterator();
        while (true) {
            z2 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Message message = (Message) next;
            if (message.getMsgType() != 111 || CommonExtKt.LJIILIIL(message)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Message message2 = (Message) next2;
            if (message2.getMsgType() != 116 || CommonExtKt.LJIILIIL(message2)) {
                arrayList2.add(next2);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleData mediaList ");
        sb.append(arrayList2.size());
        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, StringBuilderCache.release(sb), null);
        int i2 = this.o;
        if (i2 == -1) {
            i2 = 4;
        }
        List listTake = CollectionsKt___CollectionsKt.take(arrayList2, i2);
        if (z) {
            List<Message> list3 = this.c;
            Intrinsics.checkNotNullExpressionValue(list3, "<get-mediaMessage>(...)");
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Long.valueOf(((Message) it3.next()).getMsgId()));
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
            Iterator it4 = listTake.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Long.valueOf(((Message) it4.next()).getMsgId()));
            }
            if (arrayList3.size() == arrayList4.size()) {
                List<Pair> listZip = CollectionsKt___CollectionsKt.zip(arrayList3, arrayList4);
                if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                    for (Pair pair : listZip) {
                        if (((Number) pair.getFirst()).longValue() == ((Number) pair.getSecond()).longValue()) {
                        }
                    }
                }
                IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "handleData newMessage equal old", null);
                return;
            }
        }
        this.c.clear();
        this.c.addAll(listTake);
        if (list != null && list.size() >= 20 && this.r) {
            int size = this.c.size();
            int i3 = this.o;
            if (i3 != -1) {
                i = i3;
            }
            if (size < i) {
                dl1().LIZ();
                return;
            }
        }
        List<Message> list4 = this.c;
        if (list4 == null || list4.isEmpty()) {
            z2 = true;
        }
        if (z2) {
            this.d.postValue("fresh_finish");
            return;
        }
        if (!z) {
            cl1(this.c, new ALambdaS559S0200000_34(this, (SpecificMsgListViewModel) list, (List<Message>) 80));
        }
        this.d.postValue("fresh_finish");
    }
}
