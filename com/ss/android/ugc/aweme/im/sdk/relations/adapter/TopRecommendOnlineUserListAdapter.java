package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.AbstractC1852350yC6;
import X.AbstractC1859050yMu;
import X.C0B7U;
import X.C1748690vUu;
import X.C1848000y55;
import X.C1849790y7y;
import X.C1850170y8a;
import X.C1850200y8d;
import X.C1850210y8e;
import X.C1850270y8k;
import X.C1850310y8o;
import X.C1850330y8q;
import X.C1850370y8u;
import X.C1850410y8y;
import X.C1850590y9G;
import X.C1850600y9H;
import X.C1850630y9K;
import X.C1850660y9N;
import X.C1850730y9U;
import X.C1850750y9W;
import X.C1850760y9X;
import X.C1850790y9a;
import X.C1850800y9b;
import X.C1850820y9d;
import X.C1850830y9e;
import X.C1850840y9f;
import X.C1850910y9m;
import X.C1851020y9x;
import X.C1851440yAd;
import X.C1851600yAt;
import X.C1852390yCA;
import X.C1852590yCU;
import X.C1858930yMi;
import X.C1865870yXu;
import X.C240100pY;
import X.InterfaceC1850640y9L;
import X.InterfaceC1850850y9g;
import X.InterfaceC1850900y9l;
import X.InterfaceC1852290yC0;
import X.InterfaceC1852750yCk;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS468S0100000_36;
import Y.AOSubscribeS763S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ActiveUserListAnimSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTopOnlineSetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ActiveStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BirthdayInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.MentionFeedInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.PromotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfRecommendInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfVirtualAvatarInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ShareAwemeFeedInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ShareFeedInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarGuide;
import com.ss.android.ugc.aweme.im.sdk.relations.vh.EnableSkylightVHRefactor;
import com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.ShareFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopRecommendOnlineUserListViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.VirtualSelfViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class TopRecommendOnlineUserListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C0B7U, InterfaceC1850640y9L, InterfaceC1852750yCk, WeakHandler.IHandler, InterfaceC1850850y9g {
    public static boolean j;
    public final DI a;
    public final AtomicInteger b;
    public List<BaseInfo> c;
    public RecyclerView d;
    public Disposable e;
    public final WeakHandler f;
    public String g;
    public static Boolean h = Boolean.FALSE;
    public static Integer i = -1;
    public static final Lazy<Drawable> k = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(640));
    public static final Lazy<Drawable> l = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(639));

    @Override // X.InterfaceC1850850y9g
    public final TopRecommendOnlineUserListAdapter LLJJJJLIIL() {
        return this;
    }

    @Override // X.InterfaceC1852750yCk
    public final void LJIJJLI() {
        LLLLJI();
    }

    @Override // X.InterfaceC1852320yC3
    public final DI LLLFF() {
        return this.a;
    }

    public TopRecommendOnlineUserListAdapter() {
        this(null);
    }

    @Override // X.InterfaceC1852750yCk
    public final List<BaseInfo> getData() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // X.InterfaceC1852320yC3
    public final void LJJJJZ() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Jjl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // X.InterfaceC1852750yCk
    public final void LJJIFFI() {
        HashMap<String, Pair<Boolean, String>> map = BaseUserViewHolder.E;
        BaseUserViewHolder.E = new HashMap<>();
        HashSet<String> hashSet = C1851600yAt.s;
        C1851600yAt.s = new HashSet<>();
        HashMap<String, Pair<Boolean, String>> map2 = TopRecommendOnlineUserListViewHolder.f10841t;
        TopRecommendOnlineUserListViewHolder.f10841t = new HashMap<>();
    }

    @Override // X.C0B7U
    public final List<Long> LLJLILLLLZIIL() {
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL;
        Long lLJIIIIZZ;
        ArrayList arrayList = new ArrayList();
        for (BaseInfo baseInfo : this.c) {
            if ((baseInfo instanceof RecommendFriendsInfo) && (recommendFriendSubIconLJIILJJIL = ((RecommendFriendsInfo) baseInfo).LJIILJJIL()) != null && C1850600y9H.LIZIZ(recommendFriendSubIconLJIILJJIL.LJIIIZ()) && (lLJIIIIZZ = recommendFriendSubIconLJIILJJIL.LJIIIIZZ()) != null) {
                arrayList.add(Long.valueOf(lLJIIIIZZ.longValue()));
            }
        }
        return arrayList;
    }

    public final void LLLLJI() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2));
                if (childViewHolder instanceof C1852390yCA) {
                    Iterator<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> it = ((HViewHolder) childViewHolder).b.iterator();
                    while (it.hasNext()) {
                        it.next().LJJLJ();
                    }
                }
            }
        }
    }

    public final void scrollToTop() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        boolean zLLLLIL = LLLLIL();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getMoment().LJJL()) {
            if (zLLLLIL && !platformAbility.getFriends().LJIIJJI() && (recyclerView2 = this.d) != null) {
                recyclerView2.scrollToPosition(0);
                return;
            }
            return;
        }
        if (!zLLLLIL || (recyclerView = this.d) == null) {
            return;
        }
        recyclerView.scrollToPosition(0);
    }

    public final boolean LLLLIL() {
        boolean z;
        boolean z2;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null && recyclerView2.isInLayout()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = !z2;
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notComputingLayout=");
        sb.append(z3);
        sb.append(", notInLayout=");
        sb.append(z4);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!z3 || !z4) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1852750yCk
    public final void LJLLLLLL() {
        Integer numValueOf;
        Integer num = i;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = i;
            Intrinsics.checkNotNull(num2);
            if (num2.intValue() > -1) {
                Integer num3 = i;
                Intrinsics.checkNotNull(num3);
                if (num3.intValue() < ((ArrayList) this.c).size()) {
                    if (!ImTopOnlineSetting.LIZ()) {
                        List<BaseInfo> list = this.c;
                        Integer num4 = i;
                        Intrinsics.checkNotNull(num4);
                        BaseInfo baseInfo = (BaseInfo) ((ArrayList) list).get(num4.intValue());
                        WeakHandler weakHandler = this.f;
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        messageObtain.obj = new C1850830y9e("tryNotifyItemChange", baseInfo, "status");
                        weakHandler.sendMessage(messageObtain);
                    } else {
                        Integer num5 = i;
                        Intrinsics.checkNotNull(num5);
                        notifyItemChanged(num5.intValue(), "status");
                    }
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryNotifyItemChange ");
            sb.append(iIntValue);
            sb.append(", ");
            List<BaseInfo> list2 = this.c;
            if (list2 != null) {
                numValueOf = Integer.valueOf(((ArrayList) list2).size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        i = -1;
    }

    @Override // X.InterfaceC1852750yCk
    public final void LLLIIII(boolean z) {
        if (z) {
            LLLLJI();
        }
    }

    @Override // X.InterfaceC1852750yCk
    public void onChatEvent(boolean z) {
        if (z) {
            LLLLJI();
        }
    }

    @Override // X.InterfaceC1850640y9L
    public final int LJJLIIIIJ(BaseInfo baseInfo) {
        if (baseInfo == null) {
            return -1;
        }
        return this.c.indexOf(baseInfo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.d = recyclerView;
        EventBusWrapper.register(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.d = null;
        EventBusWrapper.unregister(this);
    }

    public TopRecommendOnlineUserListAdapter(DI di) {
        this.a = di;
        this.b = new AtomicInteger(0);
        this.c = new ArrayList();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "TopRecommendOnlineUserListAdapter_<init>_weakHandler");
        this.f = weakHandler;
        this.g = "";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1851020y9x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = event.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFriends().LJJI();
        if (i2 != 1) {
            int i3 = event.LIZ;
            platformAbility.getFriends().LJIILLIIL();
            if (i3 != 0) {
                int i4 = event.LIZ;
                platformAbility.getFriends().LJIIL();
                if (i4 != 6) {
                    return;
                }
            }
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Jjm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1852390yCA) {
            Iterator<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> it = ((HViewHolder) holder).b.iterator();
            while (it.hasNext()) {
                it.next().LJJJLIIL();
            }
        } else if (holder instanceof C1850630y9K) {
            ((C1850630y9K) holder).n();
        } else if (holder instanceof C1851600yAt) {
            holder.getClass();
        } else {
            if (!(holder instanceof C1849790y7y)) {
                return;
            }
            holder.getClass();
        }
    }

    @Override // X.InterfaceC1852750yCk
    public final void LJJLIIIJLJLI(BaseInfo baseInfo) {
        if (baseInfo == null) {
            return;
        }
        if (ImTopOnlineSetting.LIZ()) {
            int iIndexOf = ((ArrayList) this.c).indexOf(baseInfo);
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyItemDataChanged: index=");
            sb.append(iIndexOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (iIndexOf >= 0) {
                notifyItemChanged(iIndexOf);
                return;
            }
            return;
        }
        WeakHandler weakHandler = this.f;
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = new C1850830y9e("notifyItemDataChanged", baseInfo, null);
        weakHandler.sendMessage(messageObtain);
    }

    @Override // X.InterfaceC1852750yCk
    public final void LLIL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        boolean z = C240100pY.LIZ;
        if (!C240100pY.LIZ) {
            return;
        }
        ((LinkedHashMap) SkylightBuryComponent.LJIIL).clear();
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2));
                if (childViewHolder instanceof C1852390yCA) {
                    HViewHolder hViewHolder = (HViewHolder) childViewHolder;
                    hViewHolder.getClass();
                    Iterator<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> it = hViewHolder.b.iterator();
                    while (it.hasNext()) {
                        it.next().LJJLIIJ(source);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1852750yCk
    public final void LLJJL(BaseInfo baseInfo) {
        if (baseInfo == null) {
            return;
        }
        if (ImTopOnlineSetting.LIZ()) {
            int iIndexOf = ((ArrayList) this.c).indexOf(baseInfo);
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyItemDataRemoved: index=");
            sb.append(iIndexOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (iIndexOf >= 0) {
                Disposable disposable = this.e;
                if (disposable != null && !disposable.isDisposed()) {
                    IMLog2.LIZJ(iMModuleTag, "notifyItemDataRemoved warning, dispose setdata");
                    Disposable disposable2 = this.e;
                    if (disposable2 != null && !disposable2.isDisposed()) {
                        disposable2.dispose();
                        IMLog2.LJIIJ(iMModuleTag, "try dispose", null);
                    }
                }
                ((ArrayList) this.c).remove(iIndexOf);
                notifyItemRemoved(iIndexOf);
                return;
            }
            return;
        }
        WeakHandler weakHandler = this.f;
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = new C1850830y9e("notifyItemDataRemoved", baseInfo, null);
        weakHandler.sendMessage(messageObtain);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C1852390yCA) {
            Iterator<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> it = ((HViewHolder) holder).b.iterator();
            while (it.hasNext()) {
                it.next().LJJJLZIJ();
            }
        } else {
            if (holder instanceof C1850630y9K) {
                ((C1850630y9K) holder).detachView();
                return;
            }
            if (holder instanceof C1851600yAt) {
                C1851600yAt c1851600yAt = (C1851600yAt) holder;
                c1851600yAt.getClass();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (!platformAbility.getMoment().LJJIJL()) {
                    platformAbility.getMoment().LJJJJJ(c1851600yAt.q);
                }
                EventBusWrapper.unregister(c1851600yAt);
                return;
            }
            if (!(holder instanceof C1849790y7y)) {
                return;
            }
            holder.getClass();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i2) {
        if (((ArrayList) this.c).get(i2) instanceof OnlineListPrivacySetting) {
            return 2;
        }
        if (((ArrayList) this.c).get(i2) instanceof SchoolDailyShoot) {
            return 9;
        }
        if (((ArrayList) this.c).get(i2) instanceof PromotInfo) {
            return 4;
        }
        if (((ArrayList) this.c).get(i2) instanceof IconInfo) {
            BaseInfo baseInfo = (BaseInfo) ((ArrayList) this.c).get(i2);
            if (baseInfo != null && C1851440yAd.LIZ(baseInfo)) {
                return 27;
            }
            return 23;
        }
        if (((ArrayList) this.c).get(i2) instanceof LiveInfo) {
            return 8;
        }
        if (((ArrayList) this.c).get(i2) instanceof BirthdayInfo) {
            if (PlatformAbility.LIZIZ.getProfile().LIZ()) {
                return 21;
            }
            return 7;
        }
        if (((ArrayList) this.c).get(i2) instanceof SelfVirtualAvatarInfo) {
            return 22;
        }
        if (((ArrayList) this.c).get(i2) instanceof ActiveStatusInfo) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getProfile().LIZ()) {
                boolean z = C1848000y55.LIZ;
                if (platformAbility.getProfile().LIZ()) {
                    return 19;
                }
                return 5;
            }
            return 5;
        }
        if (((ArrayList) this.c).get(i2) instanceof VirtualAvatarGuide) {
            return 20;
        }
        if (((ArrayList) this.c).get(i2) instanceof ChallengeInfoWrap) {
            return 10;
        }
        if (((ArrayList) this.c).get(i2) instanceof SelfRecommendInfo) {
            return 11;
        }
        if (((ArrayList) this.c).get(i2) instanceof ShareFeedInfo) {
            return 25;
        }
        if (((ArrayList) this.c).get(i2) instanceof ShareAwemeFeedInfo) {
            return 26;
        }
        if (((ArrayList) this.c).get(i2) instanceof MentionFeedInfo) {
            return 24;
        }
        return 0;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C1850790y9a c1850790y9a;
        C1850830y9e c1850830y9e;
        BaseInfo baseInfo;
        C1850830y9e c1850830y9e2;
        BaseInfo baseInfo2;
        if (message == null) {
            return;
        }
        int i2 = message.what;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    Object obj = message.obj;
                    if (!(obj instanceof C1850830y9e) || (c1850830y9e2 = (C1850830y9e) obj) == null || (baseInfo2 = c1850830y9e2.LIZIZ) == null) {
                        return;
                    }
                    int iIndexOf = ((ArrayList) this.c).indexOf(baseInfo2);
                    IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "adapterHandleMsg2", MapsKt__MapsKt.mapOf(TuplesKt.to("what", Integer.valueOf(i2)), TuplesKt.to("index", Integer.valueOf(iIndexOf)), TuplesKt.to("ssid", Integer.valueOf(this.b.get())), TuplesKt.to("from", c1850830y9e2.LIZ)));
                    if (iIndexOf > 0) {
                        ((ArrayList) this.c).remove(iIndexOf);
                        notifyItemRemoved(iIndexOf);
                        this.b.incrementAndGet();
                        return;
                    }
                    return;
                }
                return;
            }
            Object obj2 = message.obj;
            if (!(obj2 instanceof C1850830y9e) || (c1850830y9e = (C1850830y9e) obj2) == null || (baseInfo = c1850830y9e.LIZIZ) == null) {
                return;
            }
            int iIndexOf2 = ((ArrayList) this.c).indexOf(baseInfo);
            IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "adapterHandleMsg1", MapsKt__MapsKt.mapOf(TuplesKt.to("what", Integer.valueOf(i2)), TuplesKt.to("index", Integer.valueOf(iIndexOf2)), TuplesKt.to("ssid", Integer.valueOf(this.b.get())), TuplesKt.to("from", c1850830y9e.LIZ), TuplesKt.to("payload", c1850830y9e.LIZJ)));
            if (iIndexOf2 > 0) {
                notifyItemChanged(iIndexOf2, c1850830y9e.LIZJ);
                this.b.incrementAndGet();
                return;
            }
            return;
        }
        Object obj3 = message.obj;
        if ((obj3 instanceof C1850790y9a) && (c1850790y9a = (C1850790y9a) obj3) != null) {
            if (!LLLLIL()) {
                IMLog2.LIZJ(IMModuleTag.TOP_ONLINE, "adapterHandleMsg: update canceled by isRecyclerViewIdle");
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            IMLog2.LJIIJ(iMModuleTag, "adapterHandleMsg", MapsKt__MapsKt.mapOf(TuplesKt.to("what", Integer.valueOf(i2)), TuplesKt.to("old", c1850790y9a.LIZLLL), TuplesKt.to("ssid", Integer.valueOf(this.b.get())), TuplesKt.to("from", c1850790y9a.LIZ)));
            if (c1850790y9a.LIZJ != null) {
                Integer num = c1850790y9a.LIZLLL;
                int i3 = this.b.get();
                if (num != null && num.intValue() == i3) {
                    this.c = new ArrayList(c1850790y9a.LIZIZ);
                    c1850790y9a.LIZJ.dispatchUpdatesTo(this);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adapterHandleMsg:anim canceled, old=");
                    sb.append(c1850790y9a.LIZLLL);
                    sb.append(", now=");
                    sb.append(this.b.get());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    this.c = new ArrayList(c1850790y9a.LIZIZ);
                    notifyDataSetChanged();
                }
            } else {
                if (C1748690vUu.LIZIZ(c1850790y9a.LIZIZ)) {
                    this.c = new ArrayList(c1850790y9a.LIZIZ);
                }
                notifyDataSetChanged();
            }
            if (c1850790y9a.LJ) {
                scrollToTop();
            }
            this.b.incrementAndGet();
            IMLog2.LJIIJ(iMModuleTag, "adapterHandleMsg: what=" + i2 + ", ssid=" + this.b.get() + ", from=" + c1850790y9a.LIZ, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0322  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, final int r12) {
        /*
            Method dump skipped, instructions count: 990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.adapter.TopRecommendOnlineUserListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C1850800y9b.LJIIIIZZ) {
            C1850800y9b.LJIIIZ = jCurrentTimeMillis;
            C1850800y9b.LJIIIIZZ = false;
        }
        if (EnableSkylightVHRefactor.LIZ()) {
            C1850800y9b.LJIILIIL = System.currentTimeMillis();
            int i3 = C1852390yCA.f;
            if (!C1852590yCU.LIZIZ) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a4f, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewLIZ, "inflate(...)");
            } else {
                Context context = parent.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                viewLIZ = C1865870yXu.LIZ((Activity) context, R.layout.__res_0x7f0d1a4f, "IMTopRecommendOnlineSkylightNitaView");
                if (viewLIZ != null) {
                    IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "ImSkylightPreloader getView success", null);
                } else {
                    IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "ImSkylightPreloader getView fail", null);
                    viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a4f, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewLIZ, "inflate(...)");
                }
            }
            C1850800y9b.LJIIL += System.currentTimeMillis() - C1850800y9b.LJIILIIL;
            C1852390yCA c1852390yCA = new C1852390yCA(parent, viewLIZ, this, CollectionsKt__CollectionsKt.emptyList());
            C1850800y9b.LJIIJJI += System.currentTimeMillis() - C1850800y9b.LJIILIIL;
            return c1852390yCA;
        }
        switch (i2) {
            case 2:
                int i4 = C1849790y7y.f;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                int i5 = C1850730y9U.d;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1c17, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1849790y7y(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            case 3:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
            case 18:
            default:
                HashMap<String, Pair<Boolean, String>> map = TopRecommendOnlineUserListViewHolder.f10841t;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map2 = BaseUserViewHolder.E;
                TopRecommendOnlineUserListViewHolder topRecommendOnlineUserListViewHolder = new TopRecommendOnlineUserListViewHolder(C1850910y9m.LIZ(parent), this);
                topRecommendOnlineUserListViewHolder.b = this;
                return topRecommendOnlineUserListViewHolder;
            case 4:
                String str = C1850660y9N.k;
                HashMap<String, Pair<Boolean, String>> map3 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                C1850660y9N c1850660y9N = new C1850660y9N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(this, "provider");
                c1850660y9N.b = this;
                return c1850660y9N;
            case 5:
                int i6 = TopListActiveStatusViewHolder.K;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map4 = BaseUserViewHolder.E;
                TopListActiveStatusViewHolder topListActiveStatusViewHolder = new TopListActiveStatusViewHolder(C1850910y9m.LIZ(parent), this);
                topListActiveStatusViewHolder.b = this;
                return topListActiveStatusViewHolder;
            case 7:
                int i7 = C1850410y8y.I;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map5 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                C1850410y8y c1850410y8y = new C1850410y8y(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this);
                c1850410y8y.b = this;
                return c1850410y8y;
            case 8:
                WeakReference<View> weakReference = C1850590y9G.f3822O;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map6 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                C1850590y9G.f3822O = new WeakReference<>(parent);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                C1850590y9G c1850590y9G = new C1850590y9G(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this);
                c1850590y9G.b = this;
                return c1850590y9G;
            case 9:
                int i8 = SchoolDailyViewHolder.p;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
                return new SchoolDailyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            case 10:
                int i9 = C1850750y9W.h;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a59, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                return new C1850750y9W(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
            case 11:
                int i10 = C1850170y8a.L;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map7 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                C1850170y8a c1850170y8a = new C1850170y8a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, this);
                c1850170y8a.b = this;
                return c1850170y8a;
            case 16:
                int i11 = C1850270y8k.M;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map8 = BaseUserViewHolder.E;
                C1850270y8k c1850270y8k = new C1850270y8k(C1850910y9m.LIZ(parent), this);
                c1850270y8k.b = this;
                return c1850270y8k;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                int i12 = C1850310y8o.P;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map9 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
                C1850310y8o c1850310y8o = new C1850310y8o(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, this);
                c1850310y8o.b = this;
                return c1850310y8o;
            case 19:
                int i13 = C1850330y8q.N;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map10 = BaseUserViewHolder.E;
                C1850330y8q c1850330y8q = new C1850330y8q(C1850910y9m.LIZ(parent), this);
                c1850330y8q.b = this;
                return c1850330y8q;
            case 20:
                int i14 = VirtualAvatarEntryViewHolder.n;
                HashMap<String, Pair<Boolean, String>> map11 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9);
                return new VirtualAvatarEntryViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9);
            case 21:
                int i15 = C1850370y8u.R;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map12 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10);
                C1850370y8u c1850370y8u = new C1850370y8u(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10, this);
                c1850370y8u.b = this;
                return c1850370y8u;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                int i16 = VirtualSelfViewHolder.P;
                Intrinsics.checkNotNullParameter(this, "callback");
                HashMap<String, Pair<Boolean, String>> map13 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11);
                VirtualSelfViewHolder virtualSelfViewHolder = new VirtualSelfViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11, this);
                virtualSelfViewHolder.b = this;
                return virtualSelfViewHolder;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                HashSet<String> hashSet = C1851600yAt.s;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5c, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate12);
                return new C1851600yAt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate12);
            case 24:
                int i17 = C1850210y8e.Q;
                HashMap<String, Pair<Boolean, String>> map14 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate13);
                C1850210y8e c1850210y8e = new C1850210y8e(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate13);
                Intrinsics.checkNotNullParameter(this, "provider");
                c1850210y8e.b = this;
                return c1850210y8e;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                int i18 = ShareFeedViewHolder.H;
                HashMap<String, Pair<Boolean, String>> map15 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate14);
                ShareFeedViewHolder shareFeedViewHolder = new ShareFeedViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate14);
                Intrinsics.checkNotNullParameter(this, "provider");
                shareFeedViewHolder.b = this;
                return shareFeedViewHolder;
            case 26:
                int i19 = C1850200y8d.Q;
                HashMap<String, Pair<Boolean, String>> map16 = BaseUserViewHolder.E;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate15);
                C1850200y8d c1850200y8d = new C1850200y8d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate15);
                Intrinsics.checkNotNullParameter(this, "provider");
                c1850200y8d.b = this;
                return c1850200y8d;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                int i20 = C1850760y9X.f3823t;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5c, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16);
                return new C1850760y9X(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i2, List<Object> payloads) {
        PromotInfo promotInfo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() > 0) {
            if (Intrinsics.areEqual(payloads.get(0), "status")) {
                if (holder instanceof TopRecommendOnlineUserListViewHolder) {
                    boolean z = ((ArrayList) this.c).get(i2) instanceof RecommendFriendsInfo;
                    ((TopRecommendOnlineUserListViewHolder) holder).j2();
                    return;
                }
                if (holder instanceof C1850660y9N) {
                    Object obj = ((ArrayList) this.c).get(i2);
                    if ((obj instanceof PromotInfo) && (promotInfo = (PromotInfo) obj) != null) {
                        promotInfo.d = false;
                    }
                    C1850660y9N c1850660y9N = (C1850660y9N) holder;
                    PromotInfo promotInfo2 = c1850660y9N.f;
                    if (promotInfo2 != null) {
                        if (promotInfo2.d) {
                            return;
                        } else {
                            promotInfo2.d = true;
                        }
                    }
                    c1850660y9N.i2("online_board_cell_show");
                    return;
                }
                if (!(holder instanceof BaseUserViewHolder)) {
                    return;
                }
                ((BaseUserViewHolder) holder).D2(1);
                return;
            }
            super.onBindViewHolder(holder, i2, payloads);
            return;
        }
        super.onBindViewHolder(holder, i2, payloads);
    }

    @Override // X.C0B7U
    public final void LLILII(int i2, int i3, Context context, AbstractC1859050yMu session) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.LJIIIIZZ() == null) {
            session.LJJJIL(new HashMap<>());
        }
        HashMap<String, String> mapLJIIIIZZ = session.LJIIIIZZ();
        if (mapLJIIIIZZ != null) {
            if (i3 != 1) {
                if (i3 == 2) {
                    mapLJIIIIZZ.put("enter_method", "online_board_click_head");
                }
            } else {
                mapLJIIIIZZ.put("enter_method", "click_online_board_cell");
            }
            mapLJIIIIZZ.put("enter_from", "message");
        }
        if (session.p != null) {
            C1858930yMi.LIZ(context, i2, session.LJIIZILJ(), "doAction");
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("enter_from", "message"), new Pair("message_page_from", C1850840y9f.LIZ));
            C1850840y9f.LIZIZ = "message";
            session.p.LIZ(context, session, i3, i2, mapMutableMapOf);
        } else {
            C1858930yMi.LIZ(context, i2, session.LJIIZILJ(), "getAction==null");
        }
        session.LJJJJLL(0);
        if (!EnableSkylightVHRefactor.LIZ()) {
            notifyItemChanged(i2);
        }
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAction ");
        sb.append(i2);
        sb.append(", ");
        List<BaseInfo> list = this.c;
        if (list != null) {
            numValueOf = Integer.valueOf(((ArrayList) list).size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1852750yCk
    public final void LJLJJL(int i2, final String str, List list, final boolean z) {
        boolean z2;
        RecommendFriendsInfo recommendFriendsInfo;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(list, "list");
        this.g = str;
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        final List<BaseInfo> data = getData();
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setData ");
        sb.append(z);
        sb.append(", from=");
        sb.append(str);
        sb.append(", priority=");
        sb.append(i2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        HashSet<String> hashSet = C1851600yAt.s;
        C1851600yAt.s = new HashSet<>();
        HashMap<String, Pair<Boolean, String>> map = BaseUserViewHolder.E;
        BaseUserViewHolder.E = new HashMap<>();
        HashMap<String, Pair<Boolean, String>> map2 = TopRecommendOnlineUserListViewHolder.f10841t;
        TopRecommendOnlineUserListViewHolder.f10841t = new HashMap<>();
        List userList = CollectionsKt___CollectionsJvmKt.filterIsInstance(arrayList, RecommendFriendsInfo.class);
        Intrinsics.checkNotNullParameter(userList, "userList");
        ArrayList arrayList2 = (ArrayList) C1850820y9d.LIZ;
        arrayList2.clear();
        arrayList2.addAll(userList);
        Iterator it = ((ArrayList) C1850820y9d.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1850900y9l) it.next()).onChange();
        }
        if (((Number) ActiveUserListAnimSwitchSettings.LIZ.getValue()).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            IMModuleTag iMModuleTag2 = IMModuleTag.TOP_ONLINE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setData 1 ");
            sb2.append(Integer.valueOf(arrayList.size()));
            sb2.append(", ");
            List<BaseInfo> list2 = this.c;
            if (list2 != null) {
                numValueOf2 = Integer.valueOf(((ArrayList) list2).size());
            } else {
                numValueOf2 = null;
            }
            sb2.append(numValueOf2);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            if (!ImTopOnlineSetting.LIZ()) {
                WeakHandler weakHandler = this.f;
                Message messageObtain = Message.obtain();
                messageObtain.what = 0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append("_disable_anim");
                messageObtain.obj = new C1850790y9a(StringBuilderCache.release(sb3), arrayList, false, 12);
                weakHandler.sendMessage(messageObtain);
                return;
            }
            this.c = new ArrayList(arrayList);
            notifyDataSetChanged();
            return;
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) data);
        if (objFirstOrNull instanceof RecommendFriendsInfo) {
            recommendFriendsInfo = (RecommendFriendsInfo) objFirstOrNull;
        } else {
            recommendFriendsInfo = null;
        }
        if (ListUtils.isEmpty(data) || (recommendFriendsInfo != null && (recommendFriendsInfo.f10812t || recommendFriendsInfo.u))) {
            IMModuleTag iMModuleTag3 = IMModuleTag.TOP_ONLINE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setData 2 ");
            sb4.append(Integer.valueOf(arrayList.size()));
            sb4.append(", ");
            if (data != null) {
                numValueOf = Integer.valueOf(data.size());
            } else {
                numValueOf = null;
            }
            sb4.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
            if ((!data.isEmpty()) && !ImTopOnlineSetting.LIZ()) {
                WeakHandler weakHandler2 = this.f;
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 0;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append("_no_anim");
                messageObtain2.obj = new C1850790y9a(StringBuilderCache.release(sb5), arrayList, z, 12);
                weakHandler2.sendMessage(messageObtain2);
                return;
            }
            this.c = new ArrayList(arrayList);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C1850800y9b.LJ) {
                C1850800y9b.LJFF = jCurrentTimeMillis;
                C1850800y9b.LJ = false;
            }
            if (C1850800y9b.LJI) {
                C1850800y9b.LJII = "fake";
                C1850800y9b.LJI = false;
            }
            notifyDataSetChanged();
            if (!z) {
                return;
            }
            scrollToTop();
            return;
        }
        if (i2 == 0) {
            Disposable disposable = this.e;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
                IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "try dispose", null);
            }
        } else if (this.e != null) {
            IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "disposable != null, cancel update", null);
            return;
        }
        final int i3 = this.b.get();
        this.e = Observable.create(new AOSubscribeS763S0100000_12(arrayList, 14)).subscribeOn(Schedulers.computation()).map(new AFunctionS468S0100000_36(new ALambdaS485S0200000_12(this, (TopRecommendOnlineUserListAdapter) data, (List<BaseInfo>) 140), 5)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new Function1<DiffUtil.DiffResult, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.adapter.TopRecommendOnlineUserListAdapter$setData$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DiffUtil.DiffResult diffResult) {
                Integer numValueOf3;
                Integer numValueOf4;
                DiffUtil.DiffResult diffResult2 = diffResult;
                IMModuleTag iMModuleTag4 = IMModuleTag.TOP_ONLINE;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("setData dispatchUpdatesTo, ");
                List<BaseInfo> list3 = arrayList;
                if (list3 != null) {
                    numValueOf3 = Integer.valueOf(list3.size());
                } else {
                    numValueOf3 = null;
                }
                sb6.append(numValueOf3);
                sb6.append(", ");
                List<BaseInfo> list4 = data;
                if (list4 != null) {
                    numValueOf4 = Integer.valueOf(list4.size());
                } else {
                    numValueOf4 = null;
                }
                sb6.append(numValueOf4);
                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb6), null);
                if (!ImTopOnlineSetting.LIZ()) {
                    WeakHandler weakHandler3 = this.f;
                    Message messageObtain3 = Message.obtain();
                    String str2 = str;
                    List<BaseInfo> list5 = arrayList;
                    int i4 = i3;
                    boolean z3 = z;
                    messageObtain3.what = 0;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(str2);
                    sb7.append("_with_anim");
                    messageObtain3.obj = new C1850790y9a(StringBuilderCache.release(sb7), list5, diffResult2, Integer.valueOf(i4), z3);
                    weakHandler3.sendMessage(messageObtain3);
                } else {
                    this.c = new ArrayList(arrayList);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (C1850800y9b.LJ) {
                        C1850800y9b.LJFF = jCurrentTimeMillis2;
                        C1850800y9b.LJ = false;
                    }
                    if (C1850800y9b.LJI) {
                        C1850800y9b.LJII = "not_fake";
                        C1850800y9b.LJI = false;
                    }
                    diffResult2.dispatchUpdatesTo(this);
                    if (z) {
                        this.scrollToTop();
                    }
                }
                this.e = null;
                return Unit.INSTANCE;
            }
        }, 59), new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12(this, 467), 59));
    }
}
