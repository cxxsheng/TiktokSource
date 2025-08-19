package com.ss.android.ugc.aweme.following.ui.adapter;

import X.AbstractC19463110yY;
import X.AnonymousClass1106;
import X.C0XKV;
import X.C0XLZ;
import X.C19460710yA;
import X.C19463010yX;
import X.C3108012h;
import X.C509380JrZ;
import X.InterfaceC19299710Vs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.experiment.FollowerListReplaceRemoveWithMoreAB;
import com.ss.android.ugc.aweme.following.refactor.SelfFollowerItemViewHolderRefactor;
import com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment;
import com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import com.ss.android.ugc.aweme.profile.model.FollowListInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SelfFollowerListAdapter extends AbstractC19463110yY {
    public static final /* synthetic */ int I = 0;
    public final Function2<Integer, AnonymousClass1106, Unit> E;
    public final Fragment F;
    public final Lazy G;
    public final Lazy H;

    public final SelfFollowerRelationViewModel LLLZIL() {
        return (SelfFollowerRelationViewModel) this.G.getValue();
    }

    public final List<String> LLLZIIL(List<? extends Object> list) {
        String uid;
        AnonymousClass1106 anonymousClass1106;
        User user;
        ArrayList arrayList = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                if (!(obj instanceof AnonymousClass1106) || (anonymousClass1106 = (AnonymousClass1106) obj) == null || (user = anonymousClass1106.LIZIZ) == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                arrayList.add(uid);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC19463110yY
    public final void LLLZI(int i) {
        Integer value;
        if (C3108012h.LIZ) {
            if (LLLZIL().f10247t.getValue() == null || ((value = LLLZIL().f10247t.getValue()) != null && value.intValue() == 0)) {
                if (i == getItemCount() - 20) {
                    LifecycleOwner lifecycleOwner = this.y;
                    Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment");
                    ((FollowerRelationFragment) lifecycleOwner).onLoadMore();
                    return;
                }
                return;
            }
            if (i != getItemCount() - LLLZIL().fl1().LJI) {
                return;
            }
            LifecycleOwner lifecycleOwner2 = this.y;
            Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment");
            ((FollowerRelationFragment) lifecycleOwner2).onLoadMore();
        }
    }

    @Override // X.AbstractC19463110yY, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Object> list) {
        String revertAssistInfoTargetId = RelationService.INSTANCE.getRevertAssistInfoTargetId();
        if (revertAssistInfoTargetId != null && list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (obj instanceof AnonymousClass1106) {
                    AnonymousClass1106 anonymousClass1106 = (AnonymousClass1106) obj;
                    if (Intrinsics.areEqual(anonymousClass1106.LIZIZ.getUid(), revertAssistInfoTargetId)) {
                        RelationService.INSTANCE.addRevertAction(revertAssistInfoTargetId, obj, anonymousClass1106.LIZIZ.getUid(), Integer.valueOf(i), LLLZIIL(list), new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter$setData$1$1$1
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Object obj2, List<? extends String> list2) {
                                num.intValue();
                                this.this$0.LLLZL(obj2, str, list2);
                                return Unit.INSTANCE;
                            }
                        });
                        LLLZIL().zl1(revertAssistInfoTargetId);
                        return;
                    }
                }
                i = i2;
            }
        }
        super.setData(list);
    }

    @Override // X.AbstractC19463110yY
    public final RecyclerView.ViewHolder LLLLZLLLI(ViewGroup parent, String previousPage) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        return LLLZ(parent, previousPage);
    }

    @Override // X.AbstractC19463110yY, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 8) {
            final Fragment fragment = this.F;
            return new C0XKV(parent, fragment) { // from class: X.0XKW
                public final SelfFollowerRelationViewModel e;

                @Override // X.C0XKV
                public final int h2() {
                    Integer value = this.e.u.getValue();
                    if (value != null && value.intValue() == 5) {
                        return R.string.__res_0x7f113204;
                    }
                    return super.h2();
                }

                @Override // X.C0XKV
                public final int i2() {
                    Integer value = this.e.u.getValue();
                    if (value != null && value.intValue() == 5) {
                        return R.string.__res_0x7f113231;
                    }
                    return super.i2();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(parent);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    this.e = (SelfFollowerRelationViewModel) ViewModelProviders.of(fragment).get(SelfFollowerRelationViewModel.class);
                }
            };
        }
        return super.onCreateBasicViewHolder(parent, i);
    }

    @Override // X.AbstractC19463110yY
    public final RecyclerView.ViewHolder LLLZ(ViewGroup parent, String previousPage) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1206, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SelfFollowerItemViewHolderRefactor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, previousPage, this, this.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c1  */
    @Override // X.AbstractC19463110yY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLZLL(int r13, androidx.recyclerview.widget.RecyclerView.ViewHolder r14) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter.LLLLZLL(int, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // X.AbstractC19463110yY
    public final void LLLLZLLIL(Object payload, RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payload, "payload");
        String tag = (String) payload;
        SelfFollowerItemViewHolderRefactor selfFollowerItemViewHolderRefactor = (SelfFollowerItemViewHolderRefactor) holder;
        Object obj = this.mItems.get(i - LLLLZIL());
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
        User data = ((AnonymousClass1106) obj).LIZIZ;
        selfFollowerItemViewHolderRefactor.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C19460710yA<C19463010yX> c19460710yA = selfFollowerItemViewHolderRefactor.d;
        C19463010yX c19463010yX = new C19463010yX(data, selfFollowerItemViewHolderRefactor.getAdapterPosition());
        c19463010yX.LIZJ = selfFollowerItemViewHolderRefactor.j2();
        c19460710yA.LIZJ(c19463010yX, tag);
    }

    public final void LLLZL(Object obj, String str, List list) {
        int iIntValue;
        List<UserInfoFollowLabel> followLabelList;
        String uid;
        List<UserInfoFollowLabel> followLabelList2;
        List<UserInfoFollowLabel> followLabelList3;
        List<UserInfoFollowLabel> followLabelList4;
        if (obj != null && (obj instanceof AnonymousClass1106) && !(LLLZIL().e.getValue() instanceof C0XLZ)) {
            AnonymousClass1106 anonymousClass1106 = (AnonymousClass1106) obj;
            User user = anonymousClass1106.LIZIZ;
            SelfFollowerRelationViewModel selfFollowerRelationViewModelLLLZIL = LLLZIL();
            Integer value = selfFollowerRelationViewModelLLLZIL.f10247t.getValue();
            if (value == null && (value = selfFollowerRelationViewModelLLLZIL.f10247t.getValue()) == null) {
                iIntValue = 0;
            } else {
                iIntValue = value.intValue();
            }
            Intrinsics.checkNotNullParameter(user, "<this>");
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue == 4) {
                            FollowListInformationStruct followListInfoStruct = user.getFollowListInfoStruct();
                            if (followListInfoStruct != null && (followLabelList4 = followListInfoStruct.getFollowLabelList()) != null) {
                                if ((followLabelList4 instanceof Collection) && followLabelList4.isEmpty()) {
                                    return;
                                }
                                Iterator<T> it = followLabelList4.iterator();
                                while (it.hasNext()) {
                                    if (((UserInfoFollowLabel) it.next()).getLabelType() == 19) {
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        FollowListInformationStruct followListInfoStruct2 = user.getFollowListInfoStruct();
                        if (followListInfoStruct2 == null || (followLabelList3 = followListInfoStruct2.getFollowLabelList()) == null) {
                            return;
                        }
                        if ((followLabelList3 instanceof Collection) && followLabelList3.isEmpty()) {
                            return;
                        }
                        Iterator<T> it2 = followLabelList3.iterator();
                        while (it2.hasNext()) {
                            if (((UserInfoFollowLabel) it2.next()).getLabelType() == 18) {
                            }
                        }
                        return;
                    }
                } else {
                    FollowListInformationStruct followListInfoStruct3 = user.getFollowListInfoStruct();
                    if (followListInfoStruct3 == null || (followLabelList2 = followListInfoStruct3.getFollowLabelList()) == null) {
                        return;
                    }
                    if ((followLabelList2 instanceof Collection) && followLabelList2.isEmpty()) {
                        return;
                    }
                    Iterator<T> it3 = followLabelList2.iterator();
                    while (it3.hasNext()) {
                        if (((UserInfoFollowLabel) it3.next()).getLabelType() == 17) {
                        }
                    }
                    return;
                }
            } else {
                FollowListInformationStruct followListInfoStruct4 = user.getFollowListInfoStruct();
                if (followListInfoStruct4 == null || (followLabelList = followListInfoStruct4.getFollowLabelList()) == null) {
                    return;
                }
                if ((followLabelList instanceof Collection) && followLabelList.isEmpty()) {
                    return;
                }
                Iterator<T> it4 = followLabelList.iterator();
                while (it4.hasNext()) {
                    if (((UserInfoFollowLabel) it4.next()).getLabelType() == 16) {
                    }
                }
                return;
            }
            List<Object> listEl1 = LLLZIL().el1();
            RelationService relationService = RelationService.INSTANCE;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<Object> listEl12 = LLLZIL().el1();
            if (listEl12 != null) {
                int i = 0;
                for (Object obj2 : listEl12) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if ((obj2 instanceof AnonymousClass1106) && (uid = ((AnonymousClass1106) obj2).LIZIZ.getUid()) != null) {
                        linkedHashMap.put(uid, Integer.valueOf(i));
                    }
                    i = i2;
                }
            }
            int revertAssistInfoRightPosition = relationService.getRevertAssistInfoRightPosition(linkedHashMap, str, list);
            if (listEl1 == null || revertAssistInfoRightPosition < 0 || revertAssistInfoRightPosition > listEl1.size()) {
                return;
            }
            if (!(listEl1 instanceof Collection) || !listEl1.isEmpty()) {
                for (Object obj3 : listEl1) {
                    if ((obj3 instanceof AnonymousClass1106) && Intrinsics.areEqual(((AnonymousClass1106) obj3).LIZIZ.getUid(), anonymousClass1106.LIZIZ.getUid())) {
                        return;
                    }
                }
            }
            this.E.invoke(Integer.valueOf(revertAssistInfoRightPosition), obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFollowerListAdapter(FragmentActivity activity, SelfFollowerRelationFragment parent, boolean z, Function2 revert) {
        super(activity, parent, z);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(revert, "revert");
        this.E = revert;
        this.F = parent;
        this.G = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20((LifecycleOwner) parent, 422));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 328));
        this.H = lazy;
        if (FollowerListReplaceRemoveWithMoreAB.LIZIZ) {
            InterfaceC19299710Vs interfaceC19299710Vs = (InterfaceC19299710Vs) lazy.getValue();
            interfaceC19299710Vs.Kl0().observe(parent, new C509380JrZ(new ALambdaS511S0200000_38(this, interfaceC19299710Vs, 49)));
        }
    }
}
