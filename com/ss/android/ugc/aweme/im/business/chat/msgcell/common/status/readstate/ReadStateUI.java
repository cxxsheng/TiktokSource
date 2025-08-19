package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate;

import X.C0MYD;
import X.C1706850uPQ;
import X.C1706920uPX;
import X.C1707880uR5;
import X.C1717290ugG;
import X.C1723450uqC;
import X.C20433414qf;
import X.C2171008Vt;
import X.InterfaceC1706870uPS;
import X.InterfaceC2170908Vs;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes29.dex */
public final class ReadStateUI extends BasicReadSendStatusUI implements InterfaceC1706870uPS {
    public final Context i;
    public final SessionInfo j;
    public DmtTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f10493m;
    public ImageView n;
    public final CopyOnWriteArrayList<Long> o;
    public final Lazy p;
    public final int q;
    public final double r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10494t;
    public final Lazy u;
    public boolean v;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LIZJ(Message msg, C1717290ugG statusUIState) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(statusUIState, "statusUIState");
    }

    public final boolean LJIIIZ(Message message) {
        SessionInfo sessionInfo;
        if (((Boolean) this.f10494t.getValue()).booleanValue() || ((sessionInfo = this.j) != null && sessionInfo.isSingleChat() && !LJIIIIZZ(message))) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ(C1706920uPX c1706920uPX) {
        Boolean boolValueOf;
        if (c1706920uPX == null) {
            return false;
        }
        SessionInfo sessionInfo = this.j;
        IMUser singleChatFromUser = null;
        if (sessionInfo != null) {
            boolValueOf = Boolean.valueOf(sessionInfo.isSingleChat());
        } else {
            boolValueOf = null;
        }
        SessionInfo sessionInfo2 = this.j;
        if (sessionInfo2 != null) {
            singleChatFromUser = sessionInfo2.getSingleChatFromUser();
        }
        if (!C1706850uPQ.LJFF(boolValueOf, singleChatFromUser)) {
            return false;
        }
        if (c1706920uPX.LIZIZ() != 12 && c1706920uPX.LIZIZ() != 11) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1706870uPS
    public final void onReadStateGone(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ui receieve gone change ");
        sb.append(this);
        sb.append(' ');
        sb.append(from);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        View view = this.d;
        if (view != null) {
            C1707880uR5.LIZIZ(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LJFF(View rootView) {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        IMLog2.LIZ(IMModuleTag.READ_STATE_REFACTOR, "on view init", null);
        this.f10493m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ppr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nex);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._23d_res_0x7f0abcad);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._23c_res_0x7f0abcac);
        SessionInfo sessionInfo = this.j;
        if (sessionInfo != null && sessionInfo.isGroupChat() && (linearLayout = this.f10493m) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 336));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._23b_res_0x7f0abcab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            IMExtKt.setBottomMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ZoomUtils.LJI(this.i, 6));
            IMExtKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ZoomUtils.LJI(this.i, 6));
        }
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ney);
    }

    public final void LJI(C1706920uPX c1706920uPX) {
        boolean z;
        ListLogicApi listLogicApi;
        if (c1706920uPX == null) {
            return;
        }
        View view = this.d;
        if (view != null && view.getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        if (z && LJIIIIZZ(c1706920uPX.LIZ) && (listLogicApi = (ListLogicApi) this.p.getValue()) != null && listLogicApi.getInBottom()) {
            IMLog2.LJIIJ(IMModuleTag.READ_STATE_REFACTOR, "bind status view scroll to btm", null);
            ListLogicApi listLogicApi2 = (ListLogicApi) this.p.getValue();
            if (listLogicApi2 != null) {
                listLogicApi2.scrollToBottom("read_state_ui", true, null, -1);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZIZ(new ALambdaS559S0200000_34(this, c1706920uPX, 42));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind status view cost = ");
        sb.append(jCurrentTimeMillis2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LJIIJJI(C1706920uPX c1706920uPX) {
        if (this.o.size() <= 3 && (c1706920uPX.LIZJ() <= 0 || ((c1706920uPX.LIZJ() > 0 && c1706920uPX.LIZJ() < this.o.size()) || ((c1706920uPX.LIZJ() > 0 && c1706920uPX.LIZJ() < this.o.size()) || (c1706920uPX.LIZJ() != 0 && c1706920uPX.LIZJ() > this.o.size()))))) {
            LJII(c1706920uPX, c1706920uPX.LIZIZ);
            return;
        }
        ImageView imageView = this.n;
        if (imageView != null) {
            C1707880uR5.LJFF(imageView);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Long lValueOf;
        C1706920uPX t2 = (C1706920uPX) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (LJIIIZ(t2.LIZ)) {
            onReadStateGone("on change");
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ui receieve visiable change ");
        Message message = t2.LIZ;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(' ');
        sb.append(Integer.valueOf(t2.LIZIZ()));
        sb.append(' ');
        sb.append(Integer.valueOf(t2.LIZJ()));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LJI(t2);
    }

    public final boolean LJIIIIZZ(Message message) {
        String conversationId;
        ListLogicApi listLogicApi;
        Long lValueOf;
        ListLogicApi listLogicApi2;
        List<Message> listEmptyList;
        List<Message> adapterList;
        if (message == null) {
            return true;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.j;
        String uuid = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if ((conversationLJII != null && (lValueOf = Long.valueOf(conversationLJII.getLastMessageOrderIndex())) != null) || ((listLogicApi = (ListLogicApi) this.p.getValue()) != null && (lValueOf = Long.valueOf(listLogicApi.realGetLastInBottomOrderIndex())) != null)) {
            long jLongValue = lValueOf.longValue();
            IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("messageInLast ");
            sb.append(jLongValue);
            sb.append(' ');
            sb.append(message.getOrderIndex());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (message.getOrderIndex() < jLongValue && ((listLogicApi2 = (ListLogicApi) this.p.getValue()) == null || (adapterList = listLogicApi2.getAdapterList()) == null || adapterList.indexOf(message) != 0)) {
                ListLogicApi listLogicApi3 = (ListLogicApi) this.p.getValue();
                if (listLogicApi3 == null || (listEmptyList = listLogicApi3.getAdapterList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Message messageLIZ = C1706850uPQ.LIZ(listEmptyList);
                if (messageLIZ != null) {
                    uuid = messageLIZ.getUuid();
                }
                if (!Intrinsics.areEqual(uuid, message.getUuid())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI, X.C0MYI
    public final void LIZ(Message msg, InterfaceC2170908Vs controller) {
        Integer numValueOf;
        String uuid;
        Message message;
        List<Long> readers;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(controller, "controller");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach start cache reader ");
        SessionInfo sessionInfo = this.j;
        C1706920uPX c1706920uPXYk1 = null;
        if (sessionInfo != null && (readers = sessionInfo.getReaders()) != null) {
            numValueOf = Integer.valueOf(readers.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (LJIIIZ(msg)) {
            onReadStateGone("attach");
            return;
        }
        String uuid2 = msg.getUuid();
        ReadStateViewModelV2 readStateViewModelV2 = (ReadStateViewModelV2) this.s.getValue();
        if (readStateViewModelV2 != null && (message = readStateViewModelV2.Yk1().LIZ) != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(uuid2, uuid)) {
            ReadStateViewModelV2 readStateViewModelV22 = (ReadStateViewModelV2) this.s.getValue();
            if (readStateViewModelV22 != null) {
                c1706920uPXYk1 = readStateViewModelV22.Yk1();
            }
            LJI(c1706920uPXYk1);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("msg id not equal ");
        sb2.append(msg.getMsgId());
        onReadStateGone(StringBuilderCache.release(sb2));
    }

    public final void LJII(C1706920uPX c1706920uPX, List list) {
        int size;
        long j;
        Object next;
        if (list != null && !list.isEmpty()) {
            if (list.size() < this.o.size()) {
                this.o.clear();
            }
            this.o.size();
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (this.o.size() < this.q && !this.o.contains(Long.valueOf(jLongValue))) {
                    this.o.add(Long.valueOf(jLongValue));
                    z = true;
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Long> it2 = this.o.iterator();
            while (it2.hasNext()) {
                Long next2 = it2.next();
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        long jLongValue2 = ((Number) next).longValue();
                        if (next2 != null && jLongValue2 == next2.longValue()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Long l = (Long) next;
                if (l != null) {
                    arrayList.add(Long.valueOf(l.longValue()));
                }
            }
            if (!z) {
                IMLog.i("loadReadStateAvatar 用户数据未发生变化");
                ImageView imageView = this.n;
                if (imageView != null) {
                    C1707880uR5.LJFF(imageView);
                    return;
                }
                return;
            }
            if (this.v) {
                List list2 = CollectionsKt___CollectionsKt.toList(c1706920uPX.LIZLLL);
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                if ((!list2.isEmpty()) && size > 0) {
                    final int iLJ = ZoomUtils.LJ(this.i, this.r) * 2;
                    final Bitmap[] bitmapArr = new Bitmap[size];
                    final AtomicInteger atomicInteger = new AtomicInteger(size);
                    final int i = 0;
                    do {
                        IMUser iMUser = (IMUser) list2.get(i);
                        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                        UrlModel avatarThumb = iMUser.getAvatarThumb();
                        ConsumerC consumerC = new ConsumerC() { // from class: X.0LkX
                            @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                            public final void accept(Object obj) {
                                int width;
                                Bitmap bitmap = (Bitmap) obj;
                                if (bitmap != null) {
                                    bitmapArr[i] = bitmap;
                                }
                                if (atomicInteger.decrementAndGet() == 0) {
                                    ImageView imageView2 = this.n;
                                    if (imageView2 != null) {
                                        C1707880uR5.LJFF(imageView2);
                                    }
                                    Bitmap[] bitmapArr2 = bitmapArr;
                                    if (bitmap != null) {
                                        width = bitmap.getWidth();
                                    } else {
                                        width = 0;
                                    }
                                    Bitmap bitmapLIZ = C555960LkV.LIZ(bitmapArr2, Math.max(width, iLJ));
                                    ImageView imageView3 = this.n;
                                    if (imageView3 != null) {
                                        imageView3.setImageBitmap(bitmapLIZ);
                                    }
                                }
                            }
                        };
                        imFrescoUtils.getClass();
                        ImFrescoUtils.LJ(iLJ, iLJ, consumerC, avatarThumb, "ReadStateController0");
                        i++;
                    } while (i < size);
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    String uid = ((IMUser) it4.next()).getUid();
                    if (uid != null) {
                        j = Long.parseLong(uid);
                    } else {
                        j = -1;
                    }
                    arrayList2.add(Long.valueOf(j));
                }
                boolean z2 = !C1706850uPQ.LJI(c1706920uPX.LIZIZ, arrayList2);
                this.v = z2;
                if (z2) {
                    return;
                }
            }
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.u.getValue(), null, null, new ReadStateUI$loadBitmap$2(this, arrayList, null), 3, null);
            return;
        }
        ImageView imageView2 = this.n;
        if (imageView2 != null) {
            C1707880uR5.LIZLLL(imageView2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateUI(C0MYD sendStatusInitializer, C2171008Vt stateContext, FragmentActivity systemContext, SessionInfo sessionInfo) {
        Context context;
        super(sendStatusInitializer, stateContext);
        Intrinsics.checkNotNullParameter(sendStatusInitializer, "sendStatusInitializer");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        Intrinsics.checkNotNullParameter(systemContext, "systemContext");
        this.i = systemContext;
        this.j = sessionInfo;
        LinearLayout linearLayout = this.f10493m;
        if (linearLayout != null && (context = linearLayout.getContext()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        }
        this.o = new CopyOnWriteArrayList<>();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 499));
        this.q = 3;
        this.r = 7.5d;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 501));
        this.f10494t = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, LivePhotoEditExperiments.DEFAULT));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(389));
        this.v = true;
    }
}
