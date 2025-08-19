package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.AbstractViewOnClickListenerC1702500uIP;
import X.C0MXR;
import X.C1710570uVQ;
import X.C1713510uaA;
import X.C1713520uaB;
import X.C1713570uaG;
import X.C19527011Ld;
import X.C304350Bpe;
import X.C568800MCl;
import X.InterfaceC1706810uPM;
import X.InterfaceC1710670uVa;
import X.InterfaceC1710720uVf;
import X.InterfaceC1713540uaD;
import X.InterfaceC1713580uaH;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterFirstFrameHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPureSplitAdapterBugSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPureSplitAdapterBugV2Setting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRemindFriendOpenPushExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShowFriendRemindOpenPushExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.RemindFriendOpenPushConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS25S0401000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class CellComposeAdapter extends BaseHiddenSupportAdapter<C1710570uVQ> implements DI {
    public final InjectionAware b;
    public final InterfaceC1713540uaD c;
    public final Set<String> d;
    public InterfaceC1710720uVf e;
    public final Set<InterfaceC1713580uaH> f;
    public final SessionInfo g;
    public final C304350Bpe h;
    public final C1713510uaA i;
    public final AdapterFirstFrameHelper j;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.getAdapterData().size();
    }

    public final void LLLLLIL() {
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("240");
        notifyDataSetChanged();
    }

    public final void LLLLL() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (((Boolean) ImPureSplitAdapterBugV2Setting.LIZ.getValue()).booleanValue()) {
            RecyclerView recyclerView3 = this.a;
            if (recyclerView3 != null && !recyclerView3.isComputingLayout()) {
                LLLLLIL();
                return;
            }
            RecyclerView recyclerView4 = this.a;
            if (recyclerView4 == null) {
                return;
            }
            TimonTransmit.android_view_View_post(recyclerView4, new Runnable() { // from class: X.0uaE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLLIL();
                }
            });
            return;
        }
        if (((Boolean) ImPureSplitAdapterBugSetting.LIZ.getValue()).booleanValue()) {
            RecyclerView recyclerView5 = this.a;
            if (recyclerView5 != null && !recyclerView5.isComputingLayout() && (recyclerView2 = this.a) != null && recyclerView2.getScrollState() == 0) {
                LLLLLIL();
                return;
            }
            RecyclerView recyclerView6 = this.a;
            if (recyclerView6 == null) {
                return;
            }
            TimonTransmit.android_view_View_post(recyclerView6, new Runnable() { // from class: X.0uaF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLLIL();
                }
            });
            return;
        }
        RecyclerView recyclerView7 = this.a;
        if (recyclerView7 != null && !recyclerView7.isComputingLayout() && (recyclerView = this.a) != null && recyclerView.getScrollState() == 0) {
            LLLLLIL();
            return;
        }
        RecyclerView recyclerView8 = this.a;
        if (recyclerView8 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView8, new Runnable() { // from class: X.0uaC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView9;
                RecyclerView recyclerView10 = this.a.a;
                if (recyclerView10 != null && !recyclerView10.isComputingLayout() && (recyclerView9 = this.a.a) != null && recyclerView9.getScrollState() == 0) {
                    this.a.LLLLLIL();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.j.LIZJ = recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewOnClickListenerC1702500uIP holder = (AbstractViewOnClickListenerC1702500uIP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractViewOnClickListenerC1702500uIP holder = (AbstractViewOnClickListenerC1702500uIP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.unbind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.getAdapterData().get((this.c.getAdapterData().size() - 1) - i).getType();
    }

    public final long LLLLJI(int i) {
        Message message = this.c.getAdapterData().get((this.c.getAdapterData().size() - 1) - i).LJIIIIZZ().LIZ;
        if (!TextUtils.isEmpty(message.getUuid())) {
            return message.getUuid().hashCode();
        }
        return message.getCreatedAt();
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        C304350Bpe c304350Bpe = this.h;
        c304350Bpe.getClass();
        if (((RemindFriendOpenPushConfig) ImRemindFriendOpenPushExperiment.LIZIZ.getValue()).getRelation() > 0 || ImShowFriendRemindOpenPushExperiment.LIZ()) {
            c304350Bpe.LIZ.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C1710570uVQ holder = (C1710570uVQ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onDetachedFromWindow();
        C1713510uaA c1713510uaA = this.i;
        c1713510uaA.getClass();
        Message message = holder.u;
        if (message != null) {
            C1713520uaB c1713520uaB = (C1713520uaB) ((LinkedHashMap) c1713510uaA.LIZ).get(message.getUuid());
            if (c1713520uaB != null) {
                c1713520uaB.LIZLLL = true;
                c1713520uaB.LIZJ = Math.max(c1713520uaB.LIZJ, SystemClock.elapsedRealtime() - c1713520uaB.LIZIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter
    public final void onHidden(boolean z) {
        LinearLayoutManager linearLayoutManager;
        super.onHidden(z);
        if (!z) {
            RecyclerView recyclerView = this.a;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof ChatLinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && this.a != null) {
                if (linearLayoutManager.getStackFromEnd()) {
                    if (linearLayoutManager.getReverseLayout()) {
                        linearLayoutManager.findFirstVisibleItemPosition();
                        return;
                    } else {
                        linearLayoutManager.findFirstVisibleItemPosition();
                        return;
                    }
                }
                if (linearLayoutManager.getReverseLayout()) {
                    linearLayoutManager.findLastVisibleItemPosition();
                    return;
                } else {
                    linearLayoutManager.findLastVisibleItemPosition();
                    return;
                }
            }
            ((LinkedHashMap) this.i.LIZ).clear();
            return;
        }
        this.d.clear();
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter
    public final void LLLLIL(RecyclerView.ViewHolder vh) {
        String uuid;
        Object next;
        C0MXR<?> c0mxrLJIIIIZZ;
        Message message;
        Intrinsics.checkNotNullParameter(vh, "vh");
        if (vh instanceof C1710570uVQ) {
            C1710570uVQ c1710570uVQ = (C1710570uVQ) vh;
            if ((!this.c.getAdapterData().isEmpty()) && Intrinsics.areEqual(this.c.getAdapterData().get(0).LJIIIIZZ().LIZ, c1710570uVQ.u)) {
                Iterator<InterfaceC1713580uaH> it = this.f.iterator();
                while (it.hasNext()) {
                    it.next().Vp0();
                }
                List<InterfaceC1706810uPM> adapterData = this.c.getAdapterData();
                if (adapterData != null) {
                    Iterator<T> it2 = adapterData.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((InterfaceC1706810uPM) next).LJIIIIZZ().LIZIZ()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC1706810uPM interfaceC1706810uPM = (InterfaceC1706810uPM) next;
                    if (interfaceC1706810uPM != null && (c0mxrLJIIIIZZ = interfaceC1706810uPM.LJIIIIZZ()) != null && (message = c0mxrLJIIIIZZ.LIZ) != null && Intrinsics.areEqual(c1710570uVQ.u, message)) {
                        Iterator<InterfaceC1713580uaH> it3 = this.f.iterator();
                        while (it3.hasNext()) {
                            it3.next().uD(message);
                        }
                    }
                }
            }
            this.i.LIZ(vh);
            Message message2 = c1710570uVQ.u;
            if (message2 != null && (uuid = message2.getUuid()) != null && !this.d.contains(uuid)) {
                this.d.add(uuid);
                Intrinsics.checkNotNullParameter(message2, "message");
                AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = c1710570uVQ.c;
                if ((abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) && abstractViewOnClickListenerC1702500uIP != null) {
                    ((BasicViewHolder) abstractViewOnClickListenerC1702500uIP).B3();
                }
                Iterator it4 = ((ArrayList) c1710570uVQ.l).iterator();
                while (it4.hasNext()) {
                    ((InterfaceC1710670uVa) it4.next()).logOnceWhenAttachToWindow(message2);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) throws JSONException {
        long jLLLLJI = LLLLJI(i);
        if (i > 0) {
            int i2 = i - 1;
            if (jLLLLJI == LLLLJI(i2)) {
                int itemCount = getItemCount();
                C0MXR<?> c0mxrLJIIIIZZ = this.c.getAdapterData().get(i).LJIIIIZZ();
                Message message = c0mxrLJIIIIZZ.LIZ;
                int itemCount2 = getItemCount();
                C0MXR<?> c0mxrLJIIIIZZ2 = this.c.getAdapterData().get(i2).LJIIIIZZ();
                Message message2 = c0mxrLJIIIIZZ2.LIZ;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reverse1", false);
                    jSONObject.put("size1", itemCount);
                    jSONObject.put("p1", c0mxrLJIIIIZZ);
                    jSONObject.put("reverse2", false);
                    jSONObject.put("size2", itemCount2);
                    jSONObject.put("p2", c0mxrLJIIIIZZ2);
                    jSONObject.put("reverse3", false);
                    jSONObject.put("item1", GsonUtil.LJIIJJI(message));
                    jSONObject.put("item2", GsonUtil.LJIIJJI(message2));
                    jSONObject.put("chatType", this.g.getChatType());
                    HashMap map = new HashMap();
                    map.put("error_stack", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    C568800MCl.LJIIJ("im_msg_list_same_item_id_exception", map);
                    IMLog.LIZJ("position=" + i + "im_msg_list_same_item_id_exception=" + jSONObject);
                    return jLLLLJI;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.cel1", "gitid", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return jLLLLJI;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1710570uVQ holder = (C1710570uVQ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder(holder, i, new ArrayList());
    }

    public final void LLLLLILLIL(int i, int i2) {
        RecyclerView.ItemAnimator itemAnimator;
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            itemAnimator = recyclerView2.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        if (!Intrinsics.areEqual(itemAnimator, (Object) null) && (recyclerView = this.a) != null) {
            recyclerView.setItemAnimator(null);
        }
        notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        AbstractViewOnClickListenerC1702500uIP<?> abstractViewOnClickListenerC1702500uIPLIZJ = this.j.LIZJ(new ALambdaS123S0201000_34(i, parent, this, 14));
        Intrinsics.checkNotNull(abstractViewOnClickListenerC1702500uIPLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellComposeViewHolder");
        return abstractViewOnClickListenerC1702500uIPLIZJ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLJIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C1710570uVQ holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        InterfaceC1706810uPM interfaceC1706810uPM = this.c.getAdapterData().get((this.c.getAdapterData().size() - 1) - i);
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.BIND_VIEW_HOLDER, new ALambdaS25S0401000_34(this, (CellComposeAdapter) interfaceC1706810uPM, (InterfaceC1706810uPM) i, (int) payloads, (List<Object>) holder, (C1710570uVQ) 2), new ALambdaS865S0100000_34(interfaceC1706810uPM, 415));
    }

    public CellComposeAdapter(InjectionAware injectionAware, C1713570uaG delegate, C19527011Ld c19527011Ld) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.b = injectionAware;
        this.c = delegate;
        setHasStableIds(true);
        this.d = new LinkedHashSet();
        this.f = new LinkedHashSet();
        SessionInfo sessionInfo = (SessionInfo) injectionAware.get(SessionInfo.class, null);
        this.g = sessionInfo;
        this.h = new C304350Bpe();
        this.i = new C1713510uaA();
        this.j = new AdapterFirstFrameHelper(c19527011Ld, sessionInfo, new ALambdaS865S0100000_34(this, 414));
    }
}
