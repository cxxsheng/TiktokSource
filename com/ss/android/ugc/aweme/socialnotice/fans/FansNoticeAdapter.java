package com.ss.android.ugc.aweme.socialnotice.fans;

import X.C110U;
import X.C19437410uP;
import X.C19437810uT;
import X.InterfaceC2240651Cg8;
import X.ViewOnClickListenerC2242151CiY;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class FansNoticeAdapter extends BaseAdapter<Object> {
    public static final Map<Integer, Integer> L = new LinkedHashMap();
    public final boolean A;
    public final boolean B;
    public final Function3<Integer, User, String, Unit> C;
    public final Function1<Integer, Unit> D;
    public final Function2<Integer, View, Unit> E;
    public final Function1<Integer, Boolean> F;
    public final Map<String, BaseNotice> G;
    public RecyclerView H;
    public final Set<String> I;

    /* renamed from: J, reason: collision with root package name */
    public final Map<String, Boolean> f12717J;
    public String K;
    public final C19437410uP x;
    public final String y;
    public final String z;

    public final List<Object> getItems() {
        List<T> list = this.mItems;
        if (list == 0) {
            return new ArrayList();
        }
        return list;
    }

    public final List<String> LLLLZIL() {
        List<Object> items = getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(LLLLZLL(it.next()));
        }
        return arrayList;
    }

    public final Object LLLLZLLIL(int i) {
        return CollectionsKt___CollectionsKt.getOrNull(getItems(), i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (LLLLZLLIL(i) instanceof C110U) {
            return 1002;
        }
        return 10001;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.H = null;
    }

    public static String LLLLZLL(Object obj) {
        String nid;
        if (obj instanceof BaseNotice) {
            nid = ((BaseNotice) obj).getNid();
        } else {
            if (!(obj instanceof C110U)) {
                return "";
            }
            nid = ((C110U) obj).LIZ;
        }
        if (nid == null) {
            return "";
        }
        return nid;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.H = recyclerView;
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof FansHolder) {
            ((FansHolder) holder).V2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLZLLLI(List<?> list) {
        BaseNotice baseNotice;
        FollowNotice followNotice;
        User user;
        String secUid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNoticeData: list.size=");
        Integer numValueOf = null;
        if (list != 0) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        if (list != 0 && !list.isEmpty()) {
            IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof BaseNotice) && (baseNotice = (BaseNotice) obj) != null && (followNotice = baseNotice.getFollowNotice()) != null && (user = followNotice.getUser()) != null && (secUid = user.getSecUid()) != null) {
                    arrayList.add(secUid);
                }
            }
            experimentService.LJJLIIIJ(listListOf, CollectionsKt___CollectionsKt.toList(arrayList));
            this.mItems = list;
            notifyDataSetChanged();
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        DmtTextView dmtTextView = new DmtTextView(parent.getContext());
        dmtTextView.setGravity(17);
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        dmtTextView.setTextSize(13.0f);
        dmtTextView.setText(R.string.__res_0x7f11226e);
        builderNewBuilder.setEmptyView(dmtTextView);
        dmtStatusView.setBuilder(builderNewBuilder);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    public final void LLLZ(String str, Function1<? super User, Unit> syncAction) {
        BaseNotice baseNotice;
        FollowNotice followNotice;
        User user;
        String uid;
        Intrinsics.checkNotNullParameter(syncAction, "syncAction");
        int i = 0;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            for (Object obj : getItems()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if ((obj instanceof BaseNotice) && (baseNotice = (BaseNotice) obj) != null && (followNotice = baseNotice.getFollowNotice()) != null && (user = followNotice.getUser()) != null && (uid = user.getUid()) != null && Intrinsics.areEqual(uid, str)) {
                    syncAction.invoke(user);
                    return;
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            r7 = this;
            int r1 = r7.getBasicItemViewType(r9)
            java.lang.Object r4 = r7.LLLLZLLIL(r9)
            if (r4 != 0) goto Lb
            return
        Lb:
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r1 != r0) goto L6f
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)
            r6 = r8
            com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder r6 = (com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder) r6
            java.util.List r0 = r7.LLLLZIL()
            r6.V = r0
            java.lang.String r0 = LLLLZLL(r4)
            r6.W = r0
            java.lang.String r0 = r7.K
            r6.e = r0
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice
            r5 = 1
            if (r0 == 0) goto L43
            r3 = r4
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r3 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r3
            boolean r0 = r3.isUnRead
            r2 = r0 ^ 1
            if (r2 != 0) goto L87
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice> r1 = r7.G
            java.lang.String r0 = r3.getNid()
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L87
        L43:
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice> r3 = r7.G
            r2 = r4
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r2 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r2
            X.12fH r0 = com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams r1 = new com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams
            r1.<init>()
            java.lang.String r0 = r7.y
            r1.setEnterFrom(r0)
            java.lang.String r0 = r7.z
            com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams r0 = r1.setPreviousPage(r0)
            r6.c = r3
            r6.h2(r2, r5, r0)
            boolean r0 = com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyModelStatusMonitorExp.LIZ()
            if (r0 == 0) goto L6f
            int r0 = com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper.LJI()
            X.C194880116d.LIZIZ(r2, r5, r0)
        L6f:
            boolean r0 = r8 instanceof X.ViewOnClickListenerC2242151CiY
            if (r0 == 0) goto L86
            X.1CiY r8 = (X.ViewOnClickListenerC2242151CiY) r8
            boolean r0 = r8.x2()
            if (r0 == 0) goto L86
            boolean r0 = r7.B
            if (r0 == 0) goto L86
            X.110N r0 = new X.110N
            r0.<init>()
            r8.d = r0
        L86:
            return
        L87:
            r5 = r2
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.10uc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.110Q] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        FansHolder fansHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1002) {
            final DmtDefaultView dmtDefaultView = new DmtDefaultView(parent.getContext(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 145, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(parent.getContext());
            builder.title(R.string.__res_0x7f113f83);
            builder.desc(R.string.__res_0x7f113f82);
            dmtDefaultView.setStatus(builder.build());
            fansHolder = new RecyclerView.ViewHolder(dmtDefaultView) { // from class: X.110Q
            };
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d04fc, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            FansHolder fansHolder2 = new FansHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.f12717J, this.I, this.A, this.z, this.x, L, this.H, new Object() { // from class: X.10uc
            });
            fansHolder2.s = new ALambdaS893S0100000_9(this, 629);
            fansHolder = fansHolder2;
        }
        if (fansHolder instanceof ViewOnClickListenerC2242151CiY) {
            FansHolder fansHolder3 = fansHolder;
            if (fansHolder3.x2()) {
                fansHolder3.d = new InterfaceC2240651Cg8() { // from class: X.110P
                    @Override // X.InterfaceC2240651Cg8
                    public final void LIZ(int i2, View view, INoticeMobParams iNoticeMobParams) {
                        this.LIZ.E.invoke(Integer.valueOf(i2), view);
                    }
                };
            }
        }
        return fansHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FansNoticeAdapter(C19437410uP param, String mEnterFrom, String mPreviousPage, boolean z, boolean z2, Function3<? super Integer, ? super User, ? super String, Unit> removeFans, Function1<? super Integer, Unit> removeFansNotice, Function2<? super Integer, ? super View, Unit> showDeleteDialog, Function1<? super Integer, Boolean> checkIsAboveExpandItem) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        Intrinsics.checkNotNullParameter(removeFans, "removeFans");
        Intrinsics.checkNotNullParameter(removeFansNotice, "removeFansNotice");
        Intrinsics.checkNotNullParameter(showDeleteDialog, "showDeleteDialog");
        Intrinsics.checkNotNullParameter(checkIsAboveExpandItem, "checkIsAboveExpandItem");
        this.x = param;
        this.y = mEnterFrom;
        this.z = mPreviousPage;
        this.A = z;
        this.B = z2;
        this.C = removeFans;
        this.D = removeFansNotice;
        this.E = showDeleteDialog;
        this.F = checkIsAboveExpandItem;
        EventBusWrapper.safeRegisterOnCreate(this, param.LIZIZ);
        this.G = new HashMap();
        new HashSet();
        this.I = new HashSet();
        this.f12717J = new LinkedHashMap();
    }
}
