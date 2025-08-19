package com.ss.android.ugc.aweme.im.share.sharelist;

import X.AbstractC1081750e9C;
import X.C1034450cuu;
import X.C1081380e8b;
import X.C1082130e9o;
import X.C1082140e9p;
import X.C1082240e9z;
import X.C1082360eAB;
import X.C1082370eAC;
import X.C1082410eAG;
import X.C1748690vUu;
import X.C1749190vVi;
import X.C1837340xnt;
import X.C1848800y6N;
import X.C1856520yIp;
import X.C23474091p;
import X.C522410KUa;
import X.C559630LqQ;
import X.C970203k1;
import X.InterfaceC1034370cum;
import X.InterfaceC1034380cun;
import X.InterfaceC1727610uwu;
import Y.ACListenerS61S0100000_24;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelFixRecentShareAfterRemove;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactsListAdapter;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeMoreContact;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeRecentContact;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeWeChatContact;
import com.ss.android.ugc.aweme.im.share.sharelist.viewholder.incentive.IncentiveIconAnimation;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class IMShareContactsListAdapter extends RecyclerView.Adapter<AbstractC1081750e9C> implements InterfaceC1034370cum {
    public static final /* synthetic */ int e = 0;
    public final C1034450cuu a;
    public final C1082370eAC b;
    public final RecyclerView c;
    public final Lazy d;

    public final List<IMContact> getData() {
        return (List) this.d.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        IMContact iMContact = getData().get(i);
        if (iMContact instanceof IMShareFakeMoreContact) {
            return 3;
        }
        if (iMContact instanceof IMShareFakeRecentContact) {
            return 4;
        }
        if (iMContact instanceof IMShareFakeWeChatContact) {
            return 2;
        }
        return 1;
    }

    public C1082140e9p LLLLJI(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c23, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1082140e9p(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b, new C970203k1(C23474091p.LIZ(R.id.icon, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), CollectionsKt__CollectionsJVMKt.listOf(C23474091p.LIZ(R.id.icon, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate))));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1082240e9z c1082240e9z;
        AbstractC1081750e9C holder = (AbstractC1081750e9C) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof C1082240e9z) && (c1082240e9z = (C1082240e9z) holder) != null) {
            IncentiveIconAnimation incentiveIconAnimation = c1082240e9z.f2930m;
            if (incentiveIconAnimation != null) {
                AnimatorSet animatorSet = incentiveIconAnimation.LIZIZ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ((ArrayList) IncentiveIconAnimation.LIZLLL).remove(incentiveIconAnimation);
            }
            c1082240e9z.f2930m = null;
        }
    }

    public C1082240e9z LLLLIL(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC1727610uwu detailFeed = PlatformAbility.LIZIZ.getDetailFeed();
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLIZJ = detailFeed.LIZJ(context);
        if (viewLIZJ == null) {
            viewLIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c20, parent, false);
        }
        Intrinsics.checkNotNull(viewLIZJ);
        C1082240e9z c1082240e9z = new C1082240e9z(viewLIZJ, new C970203k1(C23474091p.LIZ(R.id.yn4, viewLIZJ), CollectionsKt__CollectionsJVMKt.listOf(C23474091p.LIZ(R.id.yn4, viewLIZJ))), this.a, this.b, this);
        c1082240e9z.e = this.c;
        return c1082240e9z;
    }

    public C1082130e9o LLLLL(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c26, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1082130e9o(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new C970203k1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{C23474091p.LIZ(R.id.afr, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), C23474091p.LIZ(R.id.bgn, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), C23474091p.LIZ(R.id.aft, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate)})), this.a, this.b, this);
    }

    @Override // X.InterfaceC1034370cum
    public final void LLILZLL(IMContact iMContact) {
        Object next;
        Object next2;
        int iIndexOf;
        IMShareFakeRecentContact iMShareFakeRecentContact;
        List<IMContact> recentList;
        List<IMContact> data = getData();
        Iterator<T> it = getData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next, iMContact)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) data, next));
        int iIntValue = numValueOf.intValue();
        if (iIntValue >= 0 && iIntValue < getData().size()) {
            int iIntValue2 = numValueOf.intValue();
            getData().remove(iIntValue2);
            notifyItemRemoved(iIntValue2);
            if (((Boolean) IMSharePanelFixRecentShareAfterRemove.LIZ.getValue()).booleanValue()) {
                Iterator<T> it2 = getData().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof IMShareFakeRecentContact) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                IMContact iMContact2 = (IMContact) next2;
                if (iMContact2 != null && (iIndexOf = getData().indexOf(iMContact2)) != -1) {
                    if ((iMContact2 instanceof IMShareFakeRecentContact) && (iMShareFakeRecentContact = (IMShareFakeRecentContact) iMContact2) != null && (recentList = iMShareFakeRecentContact.getRecentList()) != null) {
                        TypeIntrinsics.asMutableCollection(recentList).remove(iMContact);
                    }
                    notifyItemChanged(iIndexOf);
                }
            }
        }
    }

    @Override // X.InterfaceC1034370cum
    public final void LJLI(IMContact iMContact) {
        List<IMContact> recentList;
        if ((iMContact instanceof IMShareFakeRecentContact) && (recentList = ((IMShareFakeRecentContact) iMContact).getRecentList()) != null && !recentList.isEmpty()) {
            for (IMContact iMContact2 : recentList) {
                InterfaceC1034380cun interfaceC1034380cun = this.b.LJIIIIZZ;
                if (interfaceC1034380cun != null) {
                    interfaceC1034380cun.LIZIZ(iMContact2, true);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getData());
            int size = recentList.size();
            int size2 = mutableList.size();
            int i = 0;
            while (true) {
                if (i < size2) {
                    if (mutableList.get(i) instanceof IMShareFakeWeChatContact) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            if (size < i || i <= 0) {
                size = i;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : mutableList) {
                if (!(obj instanceof IMShareFakeRecentContact) && !(obj instanceof IMShareFakeWeChatContact) && !recentList.contains(obj)) {
                    arrayList2.add(obj);
                }
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            int i2 = 0;
            for (Object obj2 : mutableList) {
                if (recentList.contains(obj2)) {
                    arrayList.add(obj2);
                    mutableList2.add(i2, obj2);
                    recentList.remove(obj2);
                    i2++;
                }
            }
            if (C1748690vUu.LIZIZ(recentList)) {
                arrayList.addAll(recentList);
                mutableList2.addAll(i2, recentList);
            }
            if (size >= 0) {
                if (size < mutableList2.size()) {
                    mutableList2.add(size, new IMShareFakeWeChatContact());
                } else if (mutableList2.size() > 0 && (mutableList2.get(mutableList2.size() - 1) instanceof IMShareFakeMoreContact)) {
                    mutableList2.add(mutableList2.size() - 1, new IMShareFakeWeChatContact());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("insertWeChatFriends indexOfWeChat=");
                    sb.append(size);
                    sb.append(" list.size=");
                    sb.append(mutableList2.size());
                    C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : mutableList2) {
                IMContact iMContact3 = (IMContact) obj3;
                ArrayList<String> arrayList4 = IMShareContactListRefactorExp.LIZ;
                if (IMShareContactListRefactorExp.LIZIZ(this.b.LJIIL)) {
                    if (!C1856520yIp.LIZIZ(iMContact3)) {
                        arrayList3.add(obj3);
                    }
                } else {
                    ImSharePanelPopoverHelper.LIZ.getClass();
                    if (!ImSharePanelPopoverHelper.LIZJ(iMContact3)) {
                        arrayList3.add(obj3);
                    }
                }
            }
            C1034450cuu c1034450cuu = this.a;
            if (c1034450cuu != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c1034450cuu.Yk1((IMContact) it.next());
                }
            }
            getData().clear();
            getData().addAll(arrayList3);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        List<Long> listEmptyList;
        HashMap map;
        String str;
        String str2;
        boolean z;
        Bundle extras;
        Bundle extras2;
        Map<String, String> mapLIZIZ;
        C1034450cuu c1034450cuu;
        LinkedHashSet<IMContact> linkedHashSet;
        LinkedHashSet<IMContact> linkedHashSet2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder.getAdapterPosition() < getData().size()) {
            IMContact iMContact = getData().get(holder.getAdapterPosition());
            SharePackage sharePackage = this.b.LIZLLL;
            IncentiveFeedShareTask.Companion.getClass();
            IncentiveFeedShareTask incentiveFeedShareTaskLIZ = C1082410eAG.LIZ(sharePackage);
            if (incentiveFeedShareTaskLIZ == null || (listEmptyList = incentiveFeedShareTaskLIZ.getFriendWhiteList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1034450cuu c1034450cuu2 = this.a;
            if (c1034450cuu2 == null || (linkedHashSet2 = c1034450cuu2.e) == null || !linkedHashSet2.contains(iMContact)) {
                String string = null;
                if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null && (mapLIZIZ = C1837340xnt.LIZIZ(extras2, "share_icon_flip_params")) != null) {
                    map = new HashMap(mapLIZIZ);
                } else {
                    map = null;
                }
                if (listEmptyList.contains(Long.valueOf(C522410KUa.LJ(C1749190vVi.LIZIZ(iMContact)))) && map != null) {
                    map.put("is_incentive_share", ProfileManager.VERSION);
                }
                if ((!this.b.LJIJJ.isEmpty()) && map != null) {
                    map.putAll(this.b.LJIJJ);
                }
                String str3 = C1848800y6N.LIZ;
                Integer numValueOf = Integer.valueOf(holder.getAdapterPosition());
                Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(sharePackage);
                boolean z2 = holder instanceof C1082130e9o;
                if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                    string = extras.getString("enter_from");
                }
                C1848800y6N.LJLJL(numValueOf, iMContact, awemeExtractAwemeFromSharePackage, z2, string, "click_share_button", map);
                int adapterPosition = holder.getAdapterPosition() + 1;
                C1082370eAC c1082370eAC = this.b;
                SharePackage sharePackage2 = c1082370eAC.LIZLLL;
                if (sharePackage2 != null) {
                    if (iMContact instanceof IMShareFakeRecentContact) {
                        str = "最近分享";
                    } else if (iMContact instanceof IMShareFakeMoreContact) {
                        str = C1081380e8b.LIZ;
                    } else {
                        str = "head";
                    }
                    String str4 = c1082370eAC.LJIIL;
                    if (str4 == null) {
                        str4 = "";
                    }
                    C1034450cuu c1034450cuu3 = this.a;
                    if (c1034450cuu3 == null || (str2 = c1034450cuu3.h) == null) {
                        str2 = "";
                    }
                    if (c1034450cuu3 != null && !c1034450cuu3.g) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1082360eAB.LIZJ(str4, sharePackage2, str2, str, adapterPosition, "row1", z, iMContact);
                }
            }
            if (iMContact != null && (c1034450cuu = this.a) != null && (linkedHashSet = c1034450cuu.e) != null && !linkedHashSet.contains(iMContact)) {
                linkedHashSet.add(iMContact);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        AbstractC1081750e9C viewHolder2 = (AbstractC1081750e9C) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        viewHolder2.i2(getData().get(i));
        TimonTransmit.android_view_View_post(viewHolder2.itemView, new Runnable() { // from class: X.0eA6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayoutManager linearLayoutManager;
                int iFindLastVisibleItemPosition;
                String string;
                Bundle extras;
                RecyclerView.LayoutManager layoutManager;
                LinearLayoutManager linearLayoutManager2;
                int iFindLastVisibleItemPosition2;
                IMShareContactsListAdapter iMShareContactsListAdapter = this.a;
                int i2 = i;
                iMShareContactsListAdapter.getClass();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                RecyclerView.LayoutManager layoutManager2 = null;
                if (platformAbility.getShare().needCheckReport()) {
                    RecyclerView recyclerView = iMShareContactsListAdapter.c;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                        if (linearLayoutManager2.getStackFromEnd()) {
                            iFindLastVisibleItemPosition2 = linearLayoutManager2.findFirstVisibleItemPosition();
                        } else {
                            iFindLastVisibleItemPosition2 = linearLayoutManager2.findLastVisibleItemPosition();
                        }
                        if (iFindLastVisibleItemPosition2 == i2) {
                            platformAbility.getShare().onContactRendEnd();
                        }
                    }
                }
                if (!C1754270vdu.LJFF().LJ()) {
                    return;
                }
                RecyclerView recyclerView2 = this.a.c;
                if (recyclerView2 != null) {
                    layoutManager2 = recyclerView2.getLayoutManager();
                }
                if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                    if (linearLayoutManager.getStackFromEnd()) {
                        iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    } else {
                        iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    }
                    if (iFindLastVisibleItemPosition == i) {
                        C1754270vdu.LJFF().LJIIJJI("has_user");
                        Set<String> set = C1847670y4Y.LIZ;
                        SharePackage sharePackage = this.a.b.LIZLLL;
                        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
                            string = "";
                        }
                        C1847670y4Y.LJIIJ(1, string, false, null, null, Boolean.TRUE);
                    }
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return LLLLIL(parent);
                }
                return LLLLL(parent);
            }
            return LLLLJI(parent);
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c29, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final C1034450cuu c1034450cuu = this.a;
        final C1082370eAC c1082370eAC = this.b;
        final C970203k1 c970203k1 = new C970203k1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, CollectionsKt__CollectionsJVMKt.listOf(C23474091p.LIZ(R.id.x05, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate)));
        return new AbstractC1081750e9C(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1034450cuu, c1082370eAC, c970203k1) { // from class: X.0e9n
            public final RemoteImageView g;
            public final TextView h;
            public final TextView i;

            @Override // X.AbstractC1081750e9C
            public final void i2(IMContact contact) {
                Intrinsics.checkNotNullParameter(contact, "contact");
                if (!(contact instanceof IMShareFakeWeChatContact)) {
                    return;
                }
                super.i2(contact);
                RemoteImageView remoteImageView = this.g;
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                remoteImageView.setActualImageResource(platformAbility.getRelation().LJIIL());
                this.h.setText(platformAbility.getRelation().LJJJJIZL());
                String strLJJIIZI = platformAbility.getRelation().LJJIIZI();
                if (IMExtensionsKt.isNonNullOrEmpty(strLJJIIZI)) {
                    this.i.setVisibility(0);
                    this.i.setText(strLJJIIZI);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS61S0100000_24(this, 105));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                boolean z;
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1082370eAC, c1034450cuu, c970203k1);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                Intrinsics.checkNotNullParameter(c1082370eAC, "config");
                RemoteImageView image = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x05);
                this.g = image;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x0__res_0x7f0a9cc2);
                this.h = textView;
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33p_res_0x7f0ac30a);
                this.i = textView2;
                if (this.a.LJI) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (!ZoomUtils.LJIIIZ(context)) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        if (platformAbility.getShare().enableElderMode()) {
                            View itemView = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            C1856690yJ6.LIZJ(itemView, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                            if (textView != null) {
                                C1856690yJ6.LIZIZ(textView, Float.valueOf(18.0f));
                            }
                            Intrinsics.checkNotNullExpressionValue(image, "image");
                            C1856690yJ6.LIZJ(image, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                            if (textView2 != null) {
                                C1856690yJ6.LIZIZ(textView2, Float.valueOf(13.0f));
                                return;
                            }
                            return;
                        }
                        float bigFontScale = platformAbility.getShare().getBigFontScale();
                        if (bigFontScale == platformAbility.getFont().LIZLLL()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (this.a.LJIJ) {
                                View view = this.itemView;
                                if (view != null) {
                                    C1856690yJ6.LIZJ(view, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                                }
                            } else {
                                View view2 = this.itemView;
                                if (view2 != null) {
                                    C1856690yJ6.LIZJ(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                                }
                                Intrinsics.checkNotNullExpressionValue(image, "image");
                                C1856690yJ6.LIZJ(image, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                            }
                            if (textView != null) {
                                C1856690yJ6.LIZIZ(textView, Float.valueOf(14.0f));
                            }
                            if (textView2 == null) {
                                return;
                            }
                            C1856690yJ6.LIZIZ(textView2, Float.valueOf(12.0f));
                            return;
                        }
                        if (bigFontScale != platformAbility.getFont().LJ()) {
                            return;
                        }
                        if (this.a.LJIJ) {
                            View view3 = this.itemView;
                            if (view3 != null) {
                                C1856690yJ6.LIZJ(view3, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                            }
                            if (textView != null) {
                                C1856690yJ6.LIZIZ(textView, Float.valueOf(14.0f));
                            }
                            if (textView2 == null) {
                                return;
                            }
                            C1856690yJ6.LIZIZ(textView2, Float.valueOf(12.0f));
                            return;
                        }
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        C1856690yJ6.LIZJ(itemView2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                        Intrinsics.checkNotNullExpressionValue(image, "image");
                        C1856690yJ6.LIZJ(image, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        if (textView != null) {
                            C1856690yJ6.LIZIZ(textView, Float.valueOf(15.0f));
                        }
                        if (textView2 == null) {
                            return;
                        }
                        C1856690yJ6.LIZIZ(textView2, Float.valueOf(13.0f));
                    }
                }
            }
        };
    }

    public IMShareContactsListAdapter(C1034450cuu c1034450cuu, C1082370eAC config, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = c1034450cuu;
        this.b = config;
        this.c = recyclerView;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(282));
    }
}
