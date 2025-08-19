package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler;

import X.AbstractC1714740uc9;
import X.C1708540uS9;
import X.C1714710uc6;
import X.C1716000ueB;
import X.C1716060ueH;
import X.C192900hw;
import X.C19527011Ld;
import X.C582130Mlc;
import X.InterfaceC1709060uSz;
import X.InterfaceC1714450ubg;
import X.InterfaceC1714660uc1;
import X.InterfaceC1745940vQT;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicLoadingService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.GroupChatAILoadingService;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImOnUpdateMsgCrashFix;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.ThreadInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadRootMsgServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatListHandlerContext extends C1714710uc6 implements DI {
    public static final /* synthetic */ KProperty<Object>[] C3;
    public final ReadOnlyProperty A;
    public final Map<String, Message> B;
    public final List<InterfaceC1709060uSz> C;
    public boolean C1;
    public int C2;
    public final MutableLiveData<Object> D;
    public final MutableLiveData<List<Message>> E;
    public final MutableLiveData<C1716060ueH> F;
    public final MutableLiveData<Message> G;
    public int G2;
    public final MutableLiveData<Integer> H;
    public boolean H0;
    public boolean H1;
    public int H2;
    public final MutableLiveData<String> I;

    /* renamed from: J, reason: collision with root package name */
    public final Set<InterfaceC1714450ubg> f10450J;
    public final AbstractSet<InterfaceC1714660uc1> K;
    public int L;
    public boolean L0;
    public boolean L1;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public long f10451O;
    public UrgeInfoViewModel P;
    public boolean P0;
    public int P1;
    public int P2;
    public Message Q;
    public RecyclerView R;
    public String S;
    public InterfaceC1745940vQT T;
    public int T1;
    public int T2;
    public AwemePreloadHandler U;
    public C582130Mlc V;
    public int V0;
    public int V1;
    public int V2;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f10452X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10453Y;
    public boolean Z;
    public final InjectionAware a;
    public final ConcurrentHashMap<String, CellInteract> b;
    public boolean b1;
    public int b2;
    public final CopyOnWriteArrayList<CellInteract> c;
    public AbstractC1714740uc9 d;
    public C1716000ueB e;
    public final IMUser f;
    public final Context g;
    public boolean g1;
    public int g2;
    public final FragmentActivity h;
    public final Fragment i;
    public final CellAdapterController j;
    public final SessionInfo k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10454m;
    public final ReadOnlyProperty n;
    public final ReadOnlyProperty o;
    public int o3;
    public final ReadOnlyProperty p;
    public boolean p1;
    public int p2;
    public final ReadOnlyProperty q;
    public final ReadOnlyProperty r;
    public final ReadOnlyProperty s;

    /* renamed from: t, reason: collision with root package name */
    public final C19527011Ld f10455t;
    public final ReadOnlyProperty u;
    public boolean u1;
    public int u2;
    public final C1708540uS9 v;
    public boolean v1;
    public int v2;
    public final ReadOnlyProperty w;
    public final ReadOnlyProperty x;
    public boolean x1;
    public int x2;
    public final ReadOnlyProperty y;
    public boolean y1;
    public int y2;
    public final ReadOnlyProperty z;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public final InputApi LIZ() {
        return (InputApi) this.u.getValue(this, C3[7]);
    }

    public final ListLogicApi LIZIZ() {
        return (ListLogicApi) this.r.getValue(this, C3[5]);
    }

    public final AbstractC1714740uc9 LIZJ() {
        AbstractC1714740uc9 abstractC1714740uc9 = this.d;
        if (abstractC1714740uc9 != null) {
            return abstractC1714740uc9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageModel");
        return null;
    }

    public final MsgEditServiceLogic LIZLLL() {
        return (MsgEditServiceLogic) this.p.getValue(this, C3[3]);
    }

    public final void LJIIJ() {
        Message messageLJIILL;
        if (this.j.LJIJI(AdapterController.TypeEnum.IN_MEMORY) > 0 && (messageLJIILL = this.j.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY)) != null) {
            this.f10451O = messageLJIILL.getOrderIndex();
        }
    }

    public final boolean LJ() {
        boolean z = false;
        if (C192900hw.LIZ && this.o.getValue(this, C3[2]) == null) {
            return false;
        }
        PanelApi panelApi = (PanelApi) this.o.getValue(this, C3[2]);
        if (panelApi != null && panelApi.getPanelType() == -1) {
            z = true;
        }
        return !z;
    }

    public final Collection<InterfaceC1714660uc1> LJIIL() {
        if (((Boolean) ImOnUpdateMsgCrashFix.LIZ.getValue()).booleanValue()) {
            AbstractSet<InterfaceC1714660uc1> abstractSet = this.K;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(abstractSet, 10));
            Iterator<InterfaceC1714660uc1> it = abstractSet.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            return arrayList;
        }
        return this.K;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatListHandlerContext.class, "offlineNotificationServiceLogic", "getOfflineNotificationServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/OfflineNotificationServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatListHandlerContext.class, "titleApi", "getTitleApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChatListHandlerContext.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChatListHandlerContext.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChatListHandlerContext.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChatListHandlerContext.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ChatListHandlerContext.class, "groupChatAILoadingService", "getGroupChatAILoadingService()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/vh/ai/loading/GroupChatAILoadingService;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ChatListHandlerContext.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ChatListHandlerContext.class, "threadRootMsgServiceLogic", "getThreadRootMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/thread/ThreadRootMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ChatListHandlerContext.class, "threadInfoServiceLogic", "getThreadInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/ThreadInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ChatListHandlerContext.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/AbsSingleServiceCombineLogic;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ChatListHandlerContext.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ChatListHandlerContext.class, "aiLoadingSenderLogic", "getAiLoadingSenderLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/vh/ai/loading/BasicLoadingService;", 0);
        Reflection.property1(propertyReference1Impl13);
        C3 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
    }

    public final void LJIIJJI(boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set isNewestData: ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.V0 = z ? 1 : 0;
        this.P0 = z;
    }

    public ChatListHandlerContext(InjectionAware injectionAware) {
        AbstractSet<InterfaceC1714660uc1> hashSet;
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = new ConcurrentHashMap<>();
        this.c = new CopyOnWriteArrayList<>();
        this.f = (IMUser) injectionAware.get(IMUser.class, "mine");
        this.g = (Context) injectionAware.get(Context.class, null);
        this.h = (FragmentActivity) injectionAware.get(FragmentActivity.class, null);
        this.i = (Fragment) injectionAware.get(Fragment.class, null);
        Object obj = injectionAware.get(AdapterController.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController");
        CellAdapterController cellAdapterController = (CellAdapterController) obj;
        this.j = cellAdapterController;
        this.k = (SessionInfo) injectionAware.get(SessionInfo.class, null);
        this.l = injectionAware.LJI(this, OfflineNotificationServiceLogic.class, null);
        this.f10454m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 198));
        this.n = injectionAware.LJI(this, TitleApi.class, null);
        this.o = injectionAware.LJI(this, PanelApi.class, null);
        this.p = injectionAware.LJI(this, MsgEditServiceLogic.class, null);
        this.q = injectionAware.LJI(this, ListApi.class, null);
        this.r = injectionAware.LJI(this, ListLogicApi.class, null);
        this.s = injectionAware.LJI(this, GroupChatAILoadingService.class, null);
        this.f10455t = (C19527011Ld) injectionAware.get(C19527011Ld.class, null);
        this.u = injectionAware.LJI(this, InputApi.class, null);
        this.v = new C1708540uS9((SessionInfo) injectionAware.get(SessionInfo.class, null), (Fragment) injectionAware.get(Fragment.class, null), cellAdapterController);
        this.w = injectionAware.LJI(this, ThreadRootMsgServiceLogic.class, null);
        this.x = injectionAware.LJI(this, ThreadInfoServiceLogic.class, null);
        this.y = injectionAware.LJI(this, AbsSingleServiceCombineLogic.class, null);
        this.z = injectionAware.LJI(this, BaseChatBusinessServiceLogic.class, null);
        this.A = injectionAware.LJI(this, BasicLoadingService.class, null);
        this.B = new LinkedHashMap();
        this.C = new ArrayList();
        this.D = new MutableLiveData<>(new Object());
        this.E = new MutableLiveData<>(new ArrayList());
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.H = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.f10450J = new LinkedHashSet();
        if (((Boolean) ImOnUpdateMsgCrashFix.LIZ.getValue()).booleanValue()) {
            hashSet = new ConcurrentHashSet<>();
        } else {
            hashSet = new HashSet<>();
        }
        this.K = hashSet;
        this.S = "";
        this.W = true;
        this.f10452X = true;
        this.Z = true;
        this.V0 = -1;
        this.p1 = true;
        this.u1 = true;
        this.C1 = true;
        this.H1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(java.util.List<com.bytedance.im.core.model.Message> r11) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext.LJI(java.util.List):boolean");
    }

    public static boolean LJFF(CellInteract origin, CellInteract cellInteract) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(cellInteract, "new");
        if (!Intrinsics.areEqual(origin.b.LIZ, cellInteract.b.LIZ) && !Intrinsics.areEqual(origin.b.LIZ.getUniqueId(), cellInteract.b.LIZ.getUniqueId())) {
            return false;
        }
        return true;
    }

    public final void LJII(List<Message> changeList, List<Message> messages, int i) {
        Intrinsics.checkNotNullParameter(changeList, "changeList");
        Intrinsics.checkNotNullParameter(messages, "messages");
        int i2 = 2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i2 = 1;
                    } else {
                        i2 = 5;
                    }
                } else {
                    i2 = 4;
                }
            } else {
                i2 = 3;
            }
        }
        this.F.setValue(new C1716060ueH(messages, i2, changeList));
    }

    public final boolean LJIIIIZZ(String from, boolean z, IRequestListener<List<Message>> iRequestListener, int i) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToBottom from=");
        sb.append(from);
        sb.append(" mModel.isUpToNewest()=");
        sb.append(LIZJ().LJIILIIL());
        sb.append(" isNewestData=");
        sb.append(this.P0);
        sb.append(" isShowPopWindow=false force =");
        sb.append(z);
        RecyclerView.LayoutManager layoutManager2 = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!z && !LJI(null)) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isUpToNewest = ");
        sb2.append(LIZJ().LJIILIIL());
        sb2.append(", isNewestDataInt = ");
        sb2.append(this.V0);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        int i2 = this.V0;
        if (i2 == 1) {
            RecyclerView recyclerView = this.R;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof ChatLinearLayoutManager) {
                RecyclerView recyclerView2 = this.R;
                if (recyclerView2 != null) {
                    recyclerView2.stopScroll();
                }
                if (i >= 0) {
                    RecyclerView recyclerView3 = this.R;
                    if (recyclerView3 != null) {
                        recyclerView3.scrollBy(0, i);
                    }
                } else {
                    RecyclerView recyclerView4 = this.R;
                    if (recyclerView4 != null) {
                        layoutManager2 = recyclerView4.getLayoutManager();
                    }
                    ChatLinearLayoutManager chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager2;
                    Intrinsics.checkNotNull(chatLinearLayoutManager);
                    chatLinearLayoutManager.scrollToBottom(from);
                }
                this.p1 = true;
                if (this.P0) {
                    LJIIJ();
                }
                return true;
            }
        } else if (i2 == 0) {
            if (iRequestListener == null) {
                LIZJ().LJII(LIZJ().LJFF(), "scrollToBottom", false);
            } else {
                LIZJ().LJIIIIZZ("scrollToBottom", false, iRequestListener, LIZJ().LJFF());
                return false;
            }
        }
        return false;
    }
}
