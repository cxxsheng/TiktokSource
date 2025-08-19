package com.ss.android.ugc.aweme.im.sdk.searchshare.adapter;

import X.AbstractC1842950xww;
import X.AbstractC1843000xx1;
import X.C08NT;
import X.C0FQE;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754970vf2;
import X.C1842980xwz;
import X.C397360FbH;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes31.dex */
public class SearchShareListAdapter extends AbstractC1842950xww<IMContact> {
    public final Lazy C;
    public C08NT D;
    public IImShareCallback E;
    public Function2<? super Integer, ? super Integer, Boolean> F;
    public boolean G;
    public Callback<RelationPanelData> H;
    public ITipParams I;

    /* renamed from: J, reason: collision with root package name */
    public List<Triple<IMContact, Integer, Integer>> f10854J;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> K;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> L;
    public RecyclerView M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public WeakReference<LinearLayoutManager> f10855O;

    @Override // X.AbstractC1842950xww
    public Function3<Integer, Integer, View, Unit> LLLLZLLLI() {
        return this.K;
    }

    public Function3<Integer, Integer, View, Unit> LLLZLZ() {
        return this.L;
    }

    @Override // X.AbstractC1842950xww, X.AbstractC1843740xyD, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return super.getItemCount();
    }

    public SearchShareListViewModel LLLZZ() {
        return (SearchShareListViewModel) this.C.getValue();
    }

    @Override // X.AbstractC1842950xww
    public final boolean LLLZ() {
        EnterRelationParams enterRelationParams;
        String str;
        SearchShareListViewModel searchShareListViewModelLLLZZ = LLLZZ();
        if (searchShareListViewModelLLLZZ == null || (enterRelationParams = searchShareListViewModelLLLZZ.r) == null || (str = enterRelationParams.H2) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1842950xww
    public final boolean LLLZI() {
        EnterRelationParams enterRelationParams;
        String str;
        SearchShareListViewModel searchShareListViewModelLLLZZ = LLLZZ();
        if (searchShareListViewModelLLLZZ == null || (enterRelationParams = searchShareListViewModelLLLZZ.r) == null || (str = enterRelationParams.y2) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.M = null;
        super.onDetachedFromRecyclerView(recyclerView);
        this.f10855O = null;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.M = recyclerView;
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            layoutManager = null;
        }
        this.f10855O = new WeakReference<>(layoutManager);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchShareListAdapter(LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SearchShareListViewModel.class);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 25));
        this.K = new ALambdaS1021S0100000_36(this, 11);
        this.L = new ALambdaS644S0200000_36(this, owner, 6);
        this.N = true;
    }

    @Override // X.AbstractC1842950xww, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<IMContact> currentList = getCurrentList();
        if (currentList != null && !currentList.isEmpty() && i >= LLLLZIL()) {
            Integer numValueOf = Integer.valueOf(i - LLLLZIL());
            int iIntValue = numValueOf.intValue();
            if (iIntValue >= 0 && iIntValue < currentList.size()) {
                numValueOf.intValue();
                return 2147483644;
            }
            return super.getBasicItemViewType(i);
        }
        return super.getBasicItemViewType(i);
    }

    public final boolean LLLZL(int i) {
        SearchShareListViewModel searchShareListViewModelLLLZZ;
        List<IMContact> arrayList;
        IMContact item = getItem(i);
        if (item == null || (searchShareListViewModelLLLZZ = LLLZZ()) == null) {
            return false;
        }
        List<IMContact> value = searchShareListViewModelLLLZZ.i.getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(item)) {
            arrayList.remove(item);
        } else {
            if (arrayList.size() >= searchShareListViewModelLLLZZ.o) {
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114b26, 0, 12);
                return false;
            }
            arrayList.add(item);
        }
        searchShareListViewModelLLLZZ.i.postValue(arrayList);
        if (!arrayList.contains(item)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final boolean LLLZIL(IMContact contact) {
        SharePackage sharePackageSl1;
        Intrinsics.checkNotNullParameter(contact, "contact");
        IMUser iMUserLIZJ = C397360FbH.LIZJ(contact, "SearchShareListAdapter-checkFoll");
        if (iMUserLIZJ != null && !C1754970vf2.LIZ()) {
            String uid = iMUserLIZJ.getUid();
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            if (!Intrinsics.areEqual(uid, strLIZ) && iMUserLIZJ.getFollowStatus() != 2) {
                SearchShareListViewModel searchShareListViewModelLLLZZ = LLLZZ();
                if (searchShareListViewModelLLLZZ == null || (sharePackageSl1 = searchShareListViewModelLLLZZ.sl1()) == null) {
                    return false;
                }
                String itemType = sharePackageSl1.getItemType();
                switch (itemType.hashCode()) {
                    case -913038159:
                        if (itemType.equals("story_video")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d7);
                            break;
                        }
                        break;
                    case 102340:
                        if (itemType.equals("gif")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f113ead);
                            break;
                        }
                        break;
                    case 110986:
                        if (itemType.equals("pic")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d4);
                            break;
                        }
                        break;
                    case 401060824:
                        if (itemType.equals("share_merge")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d5);
                            break;
                        }
                        break;
                    case 1806822421:
                        if (itemType.equals("share_location")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d3);
                            break;
                        }
                        break;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.AbstractC1842950xww
    public AbstractC1843000xx1 LLLZIIL(final ViewGroup parent, final LifecycleOwner owner) {
        final boolean z;
        ShowType showType;
        EnterRelationParams enterRelationParams;
        ListParams listParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        SearchShareListViewModel searchShareListViewModelLLLZZ = LLLZZ();
        int i = 0;
        if (searchShareListViewModelLLLZZ != null && searchShareListViewModelLLLZZ.E && PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            z = true;
        } else {
            z = false;
        }
        SearchShareListViewModel searchShareListViewModelLLLZZ2 = LLLZZ();
        if (searchShareListViewModelLLLZZ2 != null && searchShareListViewModelLLLZZ2.G) {
            return new SearchShareMemberListViewHolder(owner, parent, z) { // from class: X.0xx3
                @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
                public final void j2(IMContact item, List sharedList) {
                    Set<String> set;
                    Intrinsics.checkNotNullParameter(sharedList, "sharedList");
                    Intrinsics.checkNotNullParameter(item, "item");
                    super.j2(item, sharedList);
                    String secUid = null;
                    if (item instanceof IMUser) {
                        secUid = item.getSecUid();
                    }
                    SearchShareListViewModel searchShareListViewModelL2 = l2();
                    if (searchShareListViewModelL2 != null && (set = searchShareListViewModelL2.H) != null && CollectionsKt___CollectionsKt.contains(set, secUid)) {
                        DmtTextView dmtTextView = this.h;
                        if (dmtTextView != null) {
                            dmtTextView.setEnabled(false);
                        }
                        DmtTextView dmtTextView2 = this.h;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060198));
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder, X.AbstractC1843000xx1
                public final void h2(int i2, Object obj, Object obj2) {
                    IMContact item = (IMContact) obj;
                    Intrinsics.checkNotNullParameter(item, "item");
                    super.h2(item, (IMContact) obj2, i2);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
                /* renamed from: i2 */
                public final void h2(IMContact item, IMContact iMContact, int i2) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    super.h2(item, iMContact, i2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(owner, parent, z, 8, 0);
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                }
            };
        }
        SearchShareListViewModel searchShareListViewModelLLLZZ3 = LLLZZ();
        if (searchShareListViewModelLLLZZ3 != null && searchShareListViewModelLLLZZ3.B) {
            return new SearchShareMemberListViewHolder(owner, parent, z) { // from class: X.0xwy
                public final ImageView q;

                @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder, X.AbstractC1843000xx1
                public final /* bridge */ /* synthetic */ void h2(int i2, Object obj, Object obj2) {
                    h2((IMContact) obj, (IMContact) obj2, i2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(owner, parent, z, R.layout.__res_0x7f0d1a22);
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dh3);
                    this.q = imageView;
                    SearchShareListViewModel searchShareListViewModelL2 = l2();
                    if (searchShareListViewModelL2 != null && searchShareListViewModelL2.B && imageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2905));
                    }
                    SearchShareListViewModel searchShareListViewModelL22 = l2();
                    if (searchShareListViewModelL22 != null && searchShareListViewModelL22.E && PlatformAbility.LIZIZ.getApplication().isNightMode() && imageView != null) {
                        imageView.setImageResource(R.drawable.im_bg_member_selected_light);
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
                /* renamed from: i2 */
                public final void h2(IMContact item, IMContact iMContact, int i2) {
                    List<IMContact> listEmptyList;
                    MutableLiveData<List<IMContact>> mutableLiveData;
                    Intrinsics.checkNotNullParameter(item, "item");
                    super.h2(item, iMContact, i2);
                    SearchShareListViewModel searchShareListViewModelL2 = l2();
                    if (searchShareListViewModelL2 != null && searchShareListViewModelL2.B) {
                        DmtTextView dmtTextView = this.h;
                        Intrinsics.checkNotNullExpressionValue(dmtTextView, "<get-mShareBtn>(...)");
                        C1707880uR5.LJ(dmtTextView);
                        ImageView imageView = this.q;
                        if (imageView != null) {
                            C1707880uR5.LJFF(imageView);
                        }
                        View view = this.j;
                        if (view != null) {
                            C1707880uR5.LIZLLL(view);
                        }
                        SearchShareListViewModel searchShareListViewModelL22 = l2();
                        if (searchShareListViewModelL22 == null || (mutableLiveData = searchShareListViewModelL22.i) == null || (listEmptyList = mutableLiveData.getValue()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ImageView imageView2 = this.q;
                        if (imageView2 != null) {
                            C1707880uR5.LJFF(imageView2);
                            imageView2.setSelected(listEmptyList.contains(item));
                        }
                    }
                }
            };
        }
        SearchShareListViewModel searchShareListViewModelLLLZZ4 = LLLZZ();
        if (searchShareListViewModelLLLZZ4 != null && (enterRelationParams = searchShareListViewModelLLLZZ4.r) != null && (listParams = enterRelationParams.a) != null) {
            showType = listParams.LJIIJJI;
        } else {
            showType = null;
        }
        if (showType == ShowType.SHORT_NEW) {
            return new C1842980xwz(owner, parent, z);
        }
        return new SearchShareMemberListViewHolder(owner, parent, z, 8, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060 A[PHI: r1
      0x0060: PHI (r1v4 android.content.Context) = (r1v3 android.content.Context), (r1v5 android.content.Context) binds: [B:25:0x005e, B:22:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, final int r9, java.util.List<java.lang.Object> r10) {
        /*
            r7 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r8 instanceof X.C1842980xwz
            if (r0 == 0) goto L6a
            r2 = r8
            X.0xx1 r2 = (X.AbstractC1843000xx1) r2
            com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel r0 = r7.LLLZZ()
            r3 = 0
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r6 = r0.r
        L1a:
            com.im.platform.PlatformAbility r5 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r1 = r5.getShare()
            if (r6 == 0) goto L7e
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r6.b
        L24:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r1.extractAwemeFromSharePackage(r0)
            if (r4 != 0) goto L46
            if (r6 == 0) goto L7c
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r6.b
            if (r0 == 0) goto L7c
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L7c
            java.lang.String r0 = "item_id_string"
            java.lang.Object r1 = r1.get(r0)
        L3c:
            X.0vNQ r0 = r5.getAweme()
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAwemeById(r1)
        L46:
            androidx.lifecycle.LifecycleOwner r1 = r7.y
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L50
            android.content.Context r1 = (android.content.Context) r1
            if (r1 != 0) goto L60
        L50:
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            com.bytedance.ies.ugc.aha.util.component.ActivityUtil r0 = r0.activity()
            android.app.Activity r1 = r0.LIZIZ()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L68
            if (r1 == 0) goto L68
        L60:
            com.im.platform.aweme.ug.IShareAbility r0 = r5.getShare()
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getAwemeCover(r1, r4)
        L68:
            r2.f3814m = r3
        L6a:
            super.onBindViewHolder(r8, r9, r10)
            boolean r0 = r7.N
            if (r0 == 0) goto L7b
            android.view.View r1 = r8.itemView
            X.0xwv r0 = new X.0xwv
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L7b:
            return
        L7c:
            r1 = r3
            goto L3c
        L7e:
            r0 = r3
            goto L24
        L80:
            r6 = r3
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a6 A[Catch: Exception -> 0x02c5, TRY_ENTER, TryCatch #0 {Exception -> 0x02c5, blocks: (B:86:0x026c, B:88:0x027c, B:90:0x0284, B:92:0x0288, B:94:0x0291, B:97:0x029a, B:101:0x02a6, B:105:0x02bf, B:102:0x02b1, B:104:0x02b5), top: B:121:0x026c }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02b1 A[Catch: Exception -> 0x02c5, TryCatch #0 {Exception -> 0x02c5, blocks: (B:86:0x026c, B:88:0x027c, B:90:0x0284, B:92:0x0288, B:94:0x0291, B:97:0x029a, B:101:0x02a6, B:105:0x02bf, B:102:0x02b1, B:104:0x02b5), top: B:121:0x026c }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a0  */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLZLL(com.ss.android.ugc.aweme.im.service.model.IMContact r19, com.ss.android.ugc.aweme.sharer.ui.SharePackage r20, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r21, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback r22, com.ss.android.ugc.aweme.sharer.ui.ITipParams r23) {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter.LLLZLL(com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback, com.ss.android.ugc.aweme.sharer.ui.ITipParams):boolean");
    }
}
