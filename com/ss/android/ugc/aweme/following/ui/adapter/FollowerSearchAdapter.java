package com.ss.android.ugc.aweme.following.ui.adapter;

import X.C110E;
import X.C115O;
import X.C1352590lC2;
import X.C1830110xcE;
import X.C19321610bj;
import X.C19442610vF;
import X.C19460210y5;
import X.C19460310y6;
import X.C509370JrY;
import X.InterfaceC1082820eAv;
import X.InterfaceC1382030lxW;
import X.InterfaceC19299710Vs;
import X.InterfaceC19442910vI;
import X.InterfaceC19443510vO;
import X.InterfaceC781030Ude;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS30S0200000_17;
import Y.ACListenerS75S0100000_38;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.experiment.FollowerListReplaceRemoveWithMoreAB;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class FollowerSearchAdapter extends BaseAdapter<LocalBasicUser> {
    public String A;
    public final C19460210y5 B;
    public final Lazy C;
    public final LifecycleOwner x;
    public final Function0<Unit> y;
    public final Function0<Unit> z;

    public final List<String> LLLLZIL(List<? extends LocalBasicUser> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String uid = ((LocalBasicUser) it.next()).getUid();
                if (uid == null) {
                    uid = "";
                }
                arrayList.add(uid);
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<LocalBasicUser> list) {
        T mutableList;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        String revertAssistInfoTargetId = RelationService.INSTANCE.getRevertAssistInfoTargetId();
        if (revertAssistInfoTargetId != null) {
            if (list != 0) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    LocalBasicUser localBasicUser = (LocalBasicUser) obj;
                    if (Intrinsics.areEqual(localBasicUser.getUid(), revertAssistInfoTargetId)) {
                        RelationService.INSTANCE.addRevertAction(revertAssistInfoTargetId, localBasicUser, localBasicUser.getUid(), Integer.valueOf(i), LLLLZIL(list), new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter$setData$1$1$1
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Object obj2, List<? extends String> list2) {
                                num.intValue();
                                this.this$0.LLLLZLLIL(obj2, str, list2);
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        arrayList.add(obj);
                    }
                    i = i2;
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            } else {
                mutableList = 0;
            }
            objectRef.element = mutableList;
        }
        Collection collection = (Collection) objectRef.element;
        if ((collection == null || collection.isEmpty()) && list != 0 && (!list.isEmpty())) {
            this.y.invoke();
        }
        super.setData((List) objectRef.element);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1205, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final View a;
        public final View b;
        public final AvatarImageWithVerify c;
        public final ImageView d;
        public final TextView e;
        public final TextView f;
        public final FollowUserButton g;
        public final ImageView h;
        public final ImageView i;
        public final RemarkEditViewV2 j;
        public Pair<Boolean, String> k;
        public InterfaceC1082820eAv l;

        /* renamed from: m, reason: collision with root package name */
        public LocalBasicUser f10244m;
        public User n;
        public final C19442610vF o;
        public final Lazy p;
        public final /* synthetic */ FollowerSearchAdapter q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FollowerSearchAdapter followerSearchAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.q = followerSearchAdapter;
            this.a = view;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_layout);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lnb);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3pz_res_0x7f0ac0e0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3o9_res_0x7f0ac0c0);
            FollowUserButton followUserButton = (FollowUserButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            followUserButton.LIZ(R.drawable.__res_0x7f080ea7, R.drawable.__res_0x7f080eac, R.drawable.__res_0x7f080ea9);
            followUserButton.setUnFollowBgResId(R.drawable.__res_0x7f08528e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "apply(...)");
            this.g = followUserButton;
            this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vza);
            this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n3t);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mxc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.j = (RemarkEditViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            this.o = new C19442610vF((InterfaceC1382030lxW) followUserButton, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10xC
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZ() {
                    return 9;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZIZ() {
                    return 31;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int getChannelId() {
                    return 26;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterFrom() {
                    return "fans";
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getPreviousPage() {
                    return "personal_homepage";
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i, User user) throws Resources.NotFoundException {
                    String str;
                    Intrinsics.checkNotNullParameter(user, "user");
                    this.LIZ.g.LJIIIZ(i, user.getFollowerStatus());
                    if (i == 0) {
                        str = "follow_cancel";
                    } else {
                        str = "follow";
                    }
                    FollowUserEvent followUserEvent = new FollowUserEvent(str);
                    followUserEvent.LJJJJZI = "personal_homepage";
                    followUserEvent.LIZJ = "common_relation";
                    followUserEvent.LJJLI = "follow_button";
                    String uid = user.getUid();
                    followUserEvent.LJJJLL = uid;
                    followUserEvent.LLFII = uid;
                    followUserEvent.post();
                }
            }, false);
            this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, followerSearchAdapter, 58));
        }
    }

    public final void LLLLZLL(String str, String str2) {
        Object next;
        int iIndexOf;
        if (!Intrinsics.areEqual(str2, "click_fans_search_more")) {
            return;
        }
        Collection mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        Iterator it = mItems.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((LocalBasicUser) next).getUid(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LocalBasicUser localBasicUser = (LocalBasicUser) next;
        if (localBasicUser != null && (iIndexOf = this.mItems.indexOf(localBasicUser)) >= 0) {
            List<T> mItems2 = this.mItems;
            Intrinsics.checkNotNullExpressionValue(mItems2, "mItems");
            if (iIndexOf <= CollectionsKt__CollectionsKt.getLastIndex(mItems2)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.B.LIZ);
                eventMapBuilderNewBuilder.appendParam("to_user_id", localBasicUser.getUid());
                eventMapBuilderNewBuilder.appendParam("relation_tag", localBasicUser.getFollowStatus());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_remove_fans", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter", "com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter", "onRemoveFansClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                LocalBasicUser.Companion.getClass();
                User userLIZIZ = C115O.LIZIZ(localBasicUser);
                RelationService.INSTANCE.tryToShowRemoveFansSnackBar(userLIZIZ, "message_fans", this.x, new ALambdaS511S0200000_38(this, localBasicUser, 48), new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter$showRemoveFollowerBar$2
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str3, Object obj, List<? extends String> list) {
                        num.intValue();
                        this.this$0.LLLLZLLIL(obj, str3, list);
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS563S0200000_38(this, userLIZIZ, 59), localBasicUser, localBasicUser.getUid(), Integer.valueOf(iIndexOf), LLLLZIL(this.mItems), null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ;
        IImUserActiveService userActiveStatusService;
        ImageView imageView;
        Fragment fragment;
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter.ViewHolder");
        final ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        final LocalBasicUser localBasicUser = (LocalBasicUser) obj;
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(localBasicUser, "localBasicUser");
        viewHolder2.f10244m = localBasicUser;
        LocalBasicUser.Companion.getClass();
        User user = C115O.LIZIZ(localBasicUser);
        viewHolder2.n = user;
        Keva keva = C1352590lC2.LIZ;
        Intrinsics.checkNotNullParameter(user, "user");
        String strLIZ = C1352590lC2.LIZ(user.getUid());
        if (strLIZ != null) {
            user.userNotShow = C1352590lC2.LIZ.getInt(strLIZ, 0);
        }
        user.setFollowerStatus(1);
        viewHolder2.o.LJ(user);
        RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) viewHolder2.p.getValue();
        viewHolder2.getAdapterPosition();
        relationUserNameBlock.LIZ(user);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.itemView, new ACListenerS18S0200000_4(user, viewHolder2, 170));
        String second = null;
        if (viewHolder2.l == null) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                View view = viewHolder2.itemView;
                if (view != null) {
                    imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4l4_res_0x7f0ac68f);
                } else {
                    imageView = null;
                }
                UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.FOLLOWER_LIST_PULL;
                LifecycleOwner lifecycleOwner = viewHolder2.q.x;
                if (lifecycleOwner instanceof Fragment) {
                    fragment = (Fragment) lifecycleOwner;
                } else {
                    fragment = null;
                }
                activeStatusViewHolderHolderLIZIZ = userActiveStatusService.LIZIZ(imageView, userActiveFetchScene, fragment);
            } else {
                activeStatusViewHolderHolderLIZIZ = null;
            }
            viewHolder2.l = activeStatusViewHolderHolderLIZIZ;
        }
        LocalBasicUser localBasicUser2 = viewHolder2.f10244m;
        if (localBasicUser2 != null) {
            final FollowerSearchAdapter followerSearchAdapter = viewHolder2.q;
            InterfaceC1082820eAv interfaceC1082820eAv = viewHolder2.l;
            if (interfaceC1082820eAv != null) {
                interfaceC1082820eAv.LIZIZ(localBasicUser2.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.10xq
                    @Override // X.InterfaceC781030Ude
                    public final void LIZ(Pair<Boolean, String> pair) {
                        FollowerSearchAdapter.ViewHolder viewHolder3 = viewHolder2;
                        viewHolder3.k = pair;
                        C110E.LIZIZ(viewHolder3.f, viewHolder3.f10244m, followerSearchAdapter.A, pair.getSecond());
                    }
                });
            }
        }
        if (user.getAvatarThumb() != null) {
            viewHolder2.c.setUserData(new UserVerify(user.getAvatarThumb(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
        }
        viewHolder2.c.LIZJ();
        viewHolder2.itemView.getContext();
        C1830110xcE.LIZ(viewHolder2.d, user, false);
        C110E.LIZLLL(viewHolder2.e, localBasicUser, viewHolder2.q.A);
        TextView textView = viewHolder2.f;
        String str = viewHolder2.q.A;
        Pair<Boolean, String> pair = viewHolder2.k;
        if (pair != null) {
            second = pair.getSecond();
        }
        C110E.LIZIZ(textView, localBasicUser, str, second);
        String uid = localBasicUser.getUid();
        if (uid != null) {
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJII(uid, "fans", localBasicUser.getFollowStatus(), viewHolder2.f.getText().toString(), null, false, null, null);
        }
        C19442610vF c19442610vF = viewHolder2.o;
        final FollowerSearchAdapter followerSearchAdapter2 = viewHolder2.q;
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.10xr
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                if (followStatus != null) {
                    C110E.LIZLLL(viewHolder2.e, localBasicUser, followerSearchAdapter2.A);
                    C110E.LIZIZ(viewHolder2.f, localBasicUser, followerSearchAdapter2.A, null);
                    if (followStatus.isFollowSuccess()) {
                        localBasicUser.setFollowStatus(followStatus.getFollowStatus());
                    }
                }
            }
        };
        if (FollowerListReplaceRemoveWithMoreAB.LIZIZ) {
            ImageView imageView2 = viewHolder2.i;
            if (imageView2 != null) {
                ImageView imageView3 = viewHolder2.h;
                if (imageView3 != null) {
                    ViewExtensionsKt.makeGone(imageView3);
                }
                if (SharePrefCache.inst().getRemoveFollowerSwitch().getCache().booleanValue()) {
                    ViewExtensionsKt.LJIIIIZZ(imageView2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS75S0100000_38(viewHolder2, 18));
                    return;
                } else {
                    imageView2.getLayoutParams().width = UnitUtils.dp2px(8.0d);
                    ViewExtensionsKt.LJII(imageView2);
                    imageView2.setClickable(false);
                    return;
                }
            }
            return;
        }
        ImageView imageView4 = viewHolder2.h;
        if (imageView4 != null) {
            if (SharePrefCache.inst().getRemoveFollowerSwitch().getCache().booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS30S0200000_17(followerSearchAdapter2, viewHolder2, 3));
            } else {
                imageView4.getLayoutParams().width = UnitUtils.dp2px(8.0d);
                ViewExtensionsKt.LJII(imageView4);
                imageView4.setClickable(false);
            }
        }
        Drawable drawable = ContextCompat.getDrawable(viewHolder2.itemView.getContext(), R.drawable.__res_0x7f08302a);
        if (drawable == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewHolder2.itemView.getContext(), R.color.__res_0x7f060198));
        ImageView imageView5 = viewHolder2.h;
        if (imageView5 == null) {
            return;
        }
        imageView5.setImageDrawable(drawableMutate);
    }

    public FollowerSearchAdapter(LifecycleOwner lifecycleOwner, Function0<Unit> onRemoveAll, Function0<Unit> resetStatus) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onRemoveAll, "onRemoveAll");
        Intrinsics.checkNotNullParameter(resetStatus, "resetStatus");
        this.x = lifecycleOwner;
        this.y = onRemoveAll;
        this.z = resetStatus;
        this.A = "";
        this.B = new C19460210y5("fans", "personal_homepage", false);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 326));
        this.C = lazy;
        if (FollowerListReplaceRemoveWithMoreAB.LIZIZ) {
            InterfaceC19299710Vs interfaceC19299710Vs = (InterfaceC19299710Vs) lazy.getValue();
            interfaceC19299710Vs.Kl0().observe(lifecycleOwner, new C509370JrY(new ALambdaS511S0200000_38(this, interfaceC19299710Vs, 47)));
        }
    }

    public final void LLLLZLLIL(Object obj, String str, List list) {
        List<T> list2 = this.mItems;
        RelationService relationService = RelationService.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Collection mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        int i = 0;
        for (Object obj2 : mItems) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String uid = ((LocalBasicUser) obj2).getUid();
            if (uid != null) {
                linkedHashMap.put(uid, Integer.valueOf(i));
            }
            i = i2;
        }
        int revertAssistInfoRightPosition = relationService.getRevertAssistInfoRightPosition(linkedHashMap, str, list);
        if (obj != null && list2 != 0 && revertAssistInfoRightPosition >= 0 && (obj instanceof LocalBasicUser) && revertAssistInfoRightPosition <= list2.size()) {
            this.mItems.add(revertAssistInfoRightPosition, obj);
            if (this.mItems.size() == 1) {
                this.z.invoke();
            }
            notifyItemInserted(revertAssistInfoRightPosition);
        }
    }
}
