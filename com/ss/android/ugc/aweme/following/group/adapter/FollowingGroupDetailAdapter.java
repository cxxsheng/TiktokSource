package com.ss.android.ugc.aweme.following.group.adapter;

import X.AnonymousClass0965;
import X.C08CP;
import X.C1034290cue;
import X.C1830110xcE;
import X.C19442610vF;
import X.C19460310y6;
import X.C194818113t;
import X.C838190Wne;
import X.C851110XKg;
import X.InterfaceC194819113u;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupDetailViewModel;
import com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.UserCallbackType;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS596S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowingGroupDetailAdapter extends BaseAdapter<User> {
    public final boolean A;
    public final boolean B;
    public final FragmentActivity x;
    public final FragmentActivity y;
    public final Lazy z;

    public final FollowingGroupDetailViewModel LLLLZIL() {
        return (FollowingGroupDetailViewModel) this.z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        if (super.getBasicItemCount() == 0) {
            return 0;
        }
        return super.getBasicItemCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<User> list) {
        if (list != 0 && !list.isEmpty()) {
            List listEmptyList = this.mItems;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.mItems = list;
            if (listEmptyList != null && !listEmptyList.isEmpty()) {
                DiffUtil.calculateDiff(new AnonymousClass0965(listEmptyList, list)).dispatchUpdatesTo(this);
                return;
            } else {
                notifyDataSetChanged();
                return;
            }
        }
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            list2.clear();
        }
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b0e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new FollowingGroupDetailHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class FollowingGroupDetailHolder extends RecyclerView.ViewHolder {
        public final TextView a;
        public final FollowUserButton b;
        public final ImageView c;
        public final ImageView d;
        public final LinearLayout e;
        public final Lazy f;
        public final Lazy g;
        public final Lazy h;
        public User i;
        public C838190Wne j;
        public final /* synthetic */ FollowingGroupDetailAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FollowingGroupDetailHolder(FollowingGroupDetailAdapter followingGroupDetailAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.k = followingGroupDetailAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.b = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3o9_res_0x7f0ac0c0);
            this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lnb);
            this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n3t);
            this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf);
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, followingGroupDetailAdapter, 52));
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, followingGroupDetailAdapter, 53));
            this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS545S0200000_20(this, followingGroupDetailAdapter, 60));
        }

        public final void h2(View view, User user) {
            String uid = user.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            String secUid = user.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJFF("follow_group_detail", this.k.LLLLZIL().a.LIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("follow_group_name", this.k.LLLLZIL().a.LIZJ), TuplesKt.to("follow_group_type", this.k.LLLLZIL().a.LIZIZ)));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "follow_group_detail");
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_user_id", str);
            smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        String secondaryGroupListText;
        Intrinsics.checkNotNullParameter(holder, "holder");
        FollowingGroupDetailHolder followingGroupDetailHolder = (FollowingGroupDetailHolder) holder;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        User item = (User) obj;
        followingGroupDetailHolder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        ((C19442610vF) followingGroupDetailHolder.h.getValue()).LJ(item);
        C1034290cue c1034290cue = (C1034290cue) followingGroupDetailHolder.f.getValue();
        followingGroupDetailHolder.getAdapterPosition();
        c1034290cue.LIZ(item);
        RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) followingGroupDetailHolder.g.getValue();
        followingGroupDetailHolder.getAdapterPosition();
        relationUserNameBlock.LIZ(item);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(followingGroupDetailHolder.itemView, new ACListenerS6S0300000_4(followingGroupDetailHolder.k, followingGroupDetailHolder, item, 36));
        followingGroupDetailHolder.i = item;
        if (followingGroupDetailHolder.k.B) {
            FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct = item.getFollowingListSecondaryInfoStruct();
            if (followingListSecondaryInfoStruct != null) {
                secondaryGroupListText = followingListSecondaryInfoStruct.getSecondaryGroupListText();
            } else {
                secondaryGroupListText = null;
            }
            if (!TextUtils.isEmpty(secondaryGroupListText)) {
                followingGroupDetailHolder.a.setVisibility(0);
                followingGroupDetailHolder.a.setText(secondaryGroupListText);
            } else {
                followingGroupDetailHolder.a.setVisibility(8);
            }
        } else {
            String signature = item.getSignature();
            if (!TextUtils.isEmpty(signature)) {
                followingGroupDetailHolder.a.setVisibility(0);
                followingGroupDetailHolder.a.setText(signature);
            } else {
                followingGroupDetailHolder.a.setVisibility(8);
            }
        }
        ArrayList arrayList = new ArrayList();
        String str = followingGroupDetailHolder.k.LLLLZIL().a.LIZIZ;
        if (Intrinsics.areEqual(str, "system")) {
            if (RelationService.INSTANCE.remarkNameService().LIZ(item)) {
                arrayList.add("remark_name");
            }
        } else if (Intrinsics.areEqual(str, "custom")) {
            if (RelationService.INSTANCE.remarkNameService().LIZ(item)) {
                arrayList.add("remark_name");
            }
            arrayList.add("select_item_remove");
        }
        ImageView imageView = followingGroupDetailHolder.d;
        if (arrayList.size() == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(followingGroupDetailHolder.d, new ACListenerS42S0100000_4(followingGroupDetailHolder, 295));
        C838190Wne c838190Wne = followingGroupDetailHolder.j;
        if (c838190Wne != null) {
            c838190Wne.LIZ = item;
        } else {
            Context context = followingGroupDetailHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageView moreSelectView = followingGroupDetailHolder.d;
            Intrinsics.checkNotNullExpressionValue(moreSelectView, "moreSelectView");
            c838190Wne = new C838190Wne(item, context, moreSelectView, arrayList, new ALambdaS596S0200000_20(followingGroupDetailHolder.k, followingGroupDetailHolder, 3));
        }
        followingGroupDetailHolder.j = c838190Wne;
        if (followingGroupDetailHolder.k.A) {
            followingGroupDetailHolder.e.setVisibility(8);
        } else {
            followingGroupDetailHolder.e.setVisibility(0);
        }
        followingGroupDetailHolder.itemView.getContext();
        C1830110xcE.LIZ(followingGroupDetailHolder.c, item, false);
        Map<Integer, String> map = C19460310y6.LIZ;
        String str2 = followingGroupDetailHolder.k.LLLLZIL().a.LIZ;
        String str3 = followingGroupDetailHolder.k.LLLLZIL().a.LIZIZ;
        String str4 = followingGroupDetailHolder.k.LLLLZIL().a.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "follow_group_detail");
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("follow_group_type", str3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("follow_group_name", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("following_item_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowingGroupDetailCellShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public FollowingGroupDetailAdapter(FragmentActivity activity, String groupType, Long l) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        this.x = activity;
        this.y = activity;
        this.z = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 414));
        this.A = C851110XKg.LIZ(l, groupType);
        if (Intrinsics.areEqual(groupType, "system") && l != null && (l.longValue() == 404 || l.longValue() == 401 || l.longValue() == 403 || l.longValue() == 402)) {
            z = true;
        } else {
            z = false;
        }
        this.B = z;
        new C194818113t(C08CP.LIZ(new ALambdaS904S0100000_20(this, 179)), new InterfaceC194819113u() { // from class: X.0XLi
            @Override // X.InterfaceC194819113u
            public final /* synthetic */ void LIZIZ(User user, UserCallbackType userCallbackType) {
            }

            @Override // X.InterfaceC194819113u
            public final User LIZ(String str) {
                Collection collection = this.LIZ.mItems;
                Object obj = null;
                if (collection == null) {
                    return null;
                }
                Iterator it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    User user = (User) next;
                    if (user != null && Intrinsics.areEqual(user.getUid(), str)) {
                        obj = next;
                        break;
                    }
                }
                return (User) obj;
            }
        });
    }
}
