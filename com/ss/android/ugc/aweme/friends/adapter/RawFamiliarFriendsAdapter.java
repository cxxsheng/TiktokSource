package com.ss.android.ugc.aweme.friends.adapter;

import X.C05AE;
import X.C05KL;
import X.C1292204ur;
import X.C1362860lSb;
import X.C15NY;
import X.C1754620veT;
import X.C1849310y7C;
import X.C1918960zvX;
import X.C19353610gt;
import X.C19424710sM;
import X.C19425210sR;
import X.C19425310sS;
import X.C19425510sU;
import X.C19425610sV;
import X.C19425710sW;
import X.C19425810sX;
import X.C20553215Nv;
import X.InterfaceC1861020yQ5;
import X.InterfaceC19374710kI;
import X.InterfaceC19437710uS;
import X.InterfaceC194781112i;
import Y.ACListenerS32S0200000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0200000_38;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.UserVerify;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class RawFamiliarFriendsAdapter extends BaseAdapter<Object> {
    public final FragmentManager A;
    public final Set<String> B;
    public Disposable C;
    public Set<String> D;
    public boolean E;
    public RecyclerView F;
    public final LifecycleOwner x;
    public final InterfaceC194781112i y;
    public final C19425210sR z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.F = recyclerView;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof RawFriendListItemViewHolder) {
            RawFriendListItemViewHolder rawFriendListItemViewHolder = (RawFriendListItemViewHolder) holder;
            rawFriendListItemViewHolder.u = true;
            rawFriendListItemViewHolder.q2();
        }
        C19353610gt.LIZJ("friend_list").LJIILLIIL();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof RawFriendListItemViewHolder) {
            ((RawFriendListItemViewHolder) holder).u = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int itemViewType = super.getItemViewType(i);
        if (itemViewType == Integer.MIN_VALUE) {
            return itemViewType;
        }
        Object obj = this.mItems.get(i);
        if (!(obj instanceof C19425310sS) && !(obj instanceof C19425810sX) && !(obj instanceof C19425510sU)) {
            if (obj instanceof FriendList) {
                return 2;
            }
            if (obj instanceof C19425610sV) {
                return 4;
            }
            if (!(obj instanceof C19425710sW)) {
                return itemViewType;
            }
            return 5;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(final List<Object> list) {
        Integer numValueOf;
        final int iComputeHorizontalScrollOffset;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetData: ");
        if (list != 0) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.i("FamiliarFriendsVM", StringBuilderCache.release(sb));
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        if (list != 0 && !list.isEmpty()) {
            List listEmptyList = this.mItems;
            if ((listEmptyList != null || (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) != null) && !listEmptyList.isEmpty()) {
                RecyclerView recyclerView = this.F;
                final int iComputeVerticalScrollOffset = -1;
                if (recyclerView != null && (layoutManager2 = recyclerView.getLayoutManager()) != null && layoutManager2.canScrollHorizontally()) {
                    iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                } else {
                    iComputeHorizontalScrollOffset = -1;
                }
                RecyclerView recyclerView2 = this.F;
                if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null && layoutManager.canScrollVertically()) {
                    iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
                }
                this.C = Observable.just(list).map(new AFunctionS470S0100000_38(new ALambdaS896S0100000_12(new C19424710sM(listEmptyList, list), 350), 19)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<DiffUtil.DiffResult, Unit>() { // from class: com.ss.android.ugc.aweme.friends.adapter.RawFamiliarFriendsAdapter.setData.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DiffUtil.DiffResult diffResult) {
                        RecyclerView recyclerView3;
                        RawFamiliarFriendsAdapter rawFamiliarFriendsAdapter = RawFamiliarFriendsAdapter.this;
                        rawFamiliarFriendsAdapter.mItems = list;
                        diffResult.dispatchUpdatesTo(rawFamiliarFriendsAdapter);
                        if (iComputeHorizontalScrollOffset * iComputeVerticalScrollOffset == 0 && (recyclerView3 = RawFamiliarFriendsAdapter.this.F) != null) {
                            recyclerView3.scrollToPosition(0);
                        }
                        return Unit.INSTANCE;
                    }
                }, 87), new AConsumerS125S0100000_38((Function1) AFLambdaS362S0000000_9.get$arr$(137), 87));
                return;
            }
            this.mItems = list;
            notifyDataSetChanged();
            return;
        }
        this.mItems = null;
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            RecyclerView.ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(parent, i);
                            Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                            return viewHolderOnCreateViewHolder;
                        }
                        final LifecycleOwner lifecycleOwner = this.x;
                        final FragmentManager fragmentManager = this.A;
                        final FrameLayout frameLayout = new FrameLayout(parent.getContext());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
                        return new RecyclerView.ViewHolder(lifecycleOwner, fragmentManager, frameLayout) { // from class: X.0FFJ
                            public final FrameLayout a;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                Fragment fragment;
                                super(frameLayout);
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                                Intrinsics.checkNotNullParameter(fragmentManager, "fm");
                                Intrinsics.checkNotNullParameter(frameLayout, "root");
                                this.a = frameLayout;
                                Context context = this.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                C391230FFm c391230FFm = new C391230FFm(context);
                                c391230FFm.setCardMarginTop(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                MateListGuideVM mateListGuideVMLIZ = null;
                                if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
                                    mateListGuideVMLIZ = C0FFI.LIZ(fragment);
                                }
                                frameLayout.addView(c391230FFm);
                                c391230FFm.LIZIZ(mateListGuideVMLIZ);
                            }
                        };
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1325, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C05KL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.A);
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1326, parent, false);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.10sP
                };
            }
            LifecycleOwner lifecycleOwner2 = this.x;
            InterfaceC194781112i interfaceC194781112i = this.y;
            C19425210sR c19425210sR = this.z;
            Bundle bundle = new Bundle();
            bundle.putInt("avatar_size", (int) FunctoolsKt.LIZJ(56));
            bundle.putInt("avatar_parent_size", (int) FunctoolsKt.LIZJ(60));
            RawFriendListItemViewHolder rawFriendListItemViewHolder = new RawFriendListItemViewHolder(lifecycleOwner2, parent, interfaceC194781112i, c19425210sR, bundle);
            rawFriendListItemViewHolder.B = this.B;
            rawFriendListItemViewHolder.v = this.D;
            return rawFriendListItemViewHolder;
        }
        return new C1292204ur(parent, this.x, this.A);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strRelease;
        String uid;
        String uid2;
        UrlModel avatarThumb;
        String customVerify;
        String enterpriseVerifyReason;
        Integer numValueOf;
        String weiboVerify;
        UserCertInfo accountCertInfoStruct;
        int i2;
        InterfaceC19437710uS interfaceC19437710uS;
        String strLIZIZ;
        int i3 = 0;
        String str = "friends_list";
        String secUid = null;
        if (viewHolder instanceof RawFriendListItemViewHolder) {
            final RawFriendListItemViewHolder rawFriendListItemViewHolder = (RawFriendListItemViewHolder) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendList");
            final FriendList item = (FriendList) obj;
            rawFriendListItemViewHolder.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            rawFriendListItemViewHolder.n = item;
            rawFriendListItemViewHolder.p = item.getUser();
            rawFriendListItemViewHolder.i.setBackgroundResource(R.drawable.__res_0x7f0820dd);
            rawFriendListItemViewHolder.i.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(rawFriendListItemViewHolder.itemView.getContext().getResources(), R.color.TextPrimary));
            Lazy lazy = IMSendMessageLinkUtils.LIZ;
            DmtTextView dmtTextView = rawFriendListItemViewHolder.k;
            User user = rawFriendListItemViewHolder.p;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            IMSendMessageLinkUtils.LIZIZ(dmtTextView, uid);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rawFriendListItemViewHolder.k, new ACListenerS40S0100000_2(rawFriendListItemViewHolder, 2256));
            rawFriendListItemViewHolder.p2("show");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (item.usedForRecent) {
                str = "friends_list_recent_visit";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            User user2 = item.getUser();
            if (user2 != null) {
                uid2 = user2.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
            eventMapBuilderNewBuilder.appendParam("index", rawFriendListItemViewHolder.getAdapterPosition() + 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder", "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/friends/adapter/FriendList;)V", "0");
            rawFriendListItemViewHolder.getAdapterPosition();
            User user3 = item.getUser();
            if (user3 != null) {
                user3.getUid();
            }
            User user4 = item.getUser();
            if (user4 != null) {
                avatarThumb = user4.getAvatarThumb();
                customVerify = user4.getCustomVerify();
                enterpriseVerifyReason = user4.getEnterpriseVerifyReason();
                numValueOf = Integer.valueOf(user4.getVerificationType());
                weiboVerify = user4.getWeiboVerify();
                accountCertInfoStruct = user4.getAccountCertInfoStruct();
            } else {
                avatarThumb = null;
                customVerify = null;
                enterpriseVerifyReason = null;
                numValueOf = null;
                weiboVerify = null;
                accountCertInfoStruct = null;
            }
            UserVerify userVerify = new UserVerify(avatarThumb, customVerify, enterpriseVerifyReason, numValueOf, weiboVerify, accountCertInfoStruct);
            ((InterfaceC19374710kI) rawFriendListItemViewHolder.F.getValue()).LIZIZ(new C1918960zvX(user4));
            rawFriendListItemViewHolder.f10256m = userVerify;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rawFriendListItemViewHolder.itemView, R.id.left);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (user4 == null || (strLIZIZ = UserNameUtils.LIZIZ(user4, "")) == null) {
                    strLIZIZ = "用户";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append("头像");
                C05AE.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, StringBuilderCache.release(sb));
            }
            DmtTextView dmtTextView2 = rawFriendListItemViewHolder.e;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = rawFriendListItemViewHolder.q;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(8);
            }
            rawFriendListItemViewHolder.f.setText("");
            ImageView imageView = (ImageView) rawFriendListItemViewHolder.x.getValue();
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            User user5 = item.getUser();
            if (user5 != null) {
                rawFriendListItemViewHolder.m2(user5, "bindItem");
                ((InterfaceC19374710kI) rawFriendListItemViewHolder.G.getValue()).LIZIZ(new C1918960zvX(user5));
                rawFriendListItemViewHolder.u2();
                rawFriendListItemViewHolder.i2(user5, "bindOnChange");
                String strLIZJ = C1754620veT.LIZJ(user5.getUid());
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rawFriendListItemViewHolder.itemView, R.id.y_m);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    if (rawFriendListItemViewHolder.q == null) {
                        rawFriendListItemViewHolder.q = C20553215Nv.LIZIZ.LJIILLIIL();
                    }
                    StreakUIConfigParams.Companion.getClass();
                    C1849310y7C c1849310y7C = new C1849310y7C();
                    c1849310y7C.LIZ.setIconWidth(14);
                    c1849310y7C.LIZ.setIconHeight(18);
                    c1849310y7C.LIZ.setIcon2TextMargin(2);
                    c1849310y7C.LIZ.setTextSizeSp(14);
                    C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, strLIZJ, "friend_list", false, c1849310y7C.LIZ, 32);
                    DmtTextView dmtTextView3 = rawFriendListItemViewHolder.e;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(8);
                    }
                    InterfaceC1861020yQ5 interfaceC1861020yQ52 = rawFriendListItemViewHolder.q;
                    if (interfaceC1861020yQ52 != null) {
                        interfaceC1861020yQ52.setViewVisibility(0);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    InterfaceC1861020yQ5 interfaceC1861020yQ53 = rawFriendListItemViewHolder.q;
                    if (interfaceC1861020yQ53 != null) {
                        interfaceC1861020yQ53.LIZ(c15ny);
                    }
                }
            }
            ILightInteractionService interactionService = IMProxy.get().getInteractionService();
            User user6 = item.getUser();
            if (user6 != null) {
                secUid = user6.getSecUid();
            }
            EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = interactionService.LJIIIIZZ("friend_list", secUid);
            rawFriendListItemViewHolder.w = entryLightInteractionConfLJIIIIZZ;
            if (entryLightInteractionConfLJIIIIZZ != null) {
                CharSequence charSequenceLJIIIZ = IMProxy.get().getInteractionService().LJIIIZ(rawFriendListItemViewHolder.w, rawFriendListItemViewHolder.i.getLineHeight());
                if (charSequenceLJIIIZ.length() > 0) {
                    rawFriendListItemViewHolder.i.setText(charSequenceLJIIIZ);
                    C1362860lSb.LIZJ(rawFriendListItemViewHolder.i);
                }
            }
            if (IMProxy.get().isImReduction()) {
                rawFriendListItemViewHolder.i.setVisibility(8);
                rawFriendListItemViewHolder.h.setVisibility(8);
            } else {
                rawFriendListItemViewHolder.i.setVisibility(0);
                rawFriendListItemViewHolder.h.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rawFriendListItemViewHolder.itemView, new DebounceOnClickListener() { // from class: X.10sN
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (NoDoubleClickUtils.isDoubleClick(v)) {
                        return;
                    }
                    rawFriendListItemViewHolder.l2(item.getUser());
                }
            });
            UIUtils.expandClickRegion(rawFriendListItemViewHolder.k, 0, -((int) UIUtils.dip2Px(rawFriendListItemViewHolder.itemView.getContext(), 12.0f)), 0, (int) UIUtils.dip2Px(rawFriendListItemViewHolder.itemView.getContext(), 12.0f));
            ImageView imageView2 = rawFriendListItemViewHolder.j;
            if (item.usedForRecent) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView2.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rawFriendListItemViewHolder.j, new ACListenerS32S0200000_19(item, rawFriendListItemViewHolder, 29));
            ImageView imageView3 = rawFriendListItemViewHolder.l;
            if (item.usedForRecent) {
                i3 = 8;
            }
            imageView3.setVisibility(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rawFriendListItemViewHolder.l, new ACListenerS50S0200000_38(rawFriendListItemViewHolder, item, 16));
            rawFriendListItemViewHolder.j2();
            User user7 = item.getUser();
            if (user7 != null && (interfaceC19437710uS = (InterfaceC19437710uS) rawFriendListItemViewHolder.D.getValue()) != null) {
                interfaceC19437710uS.LIZIZ(user7);
                return;
            }
            return;
        }
        if (viewHolder instanceof C1292204ur) {
            C1292204ur c1292204ur = (C1292204ur) viewHolder;
            Object obj2 = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            c1292204ur.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1292204ur.itemView, R.id.f_k_res_0x7f0a2c72);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1292204ur.itemView, R.id.m_1_res_0x7f0a5951);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null);
            }
            if (obj2 instanceof C19425810sX) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1292204ur.itemView, R.id._3pu_res_0x7f0ac0da);
                if (textView == null) {
                    return;
                }
                textView.setText(R.string.__res_0x7f1133e5);
                return;
            }
            if (obj2 instanceof C19425310sS) {
                C19425310sS c19425310sS = (C19425310sS) obj2;
                if (c19425310sS.LIZ.length() == 0) {
                    i3 = 1;
                }
                String str2 = "互关";
                if (i3 != 0) {
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1292204ur.itemView, R.id._3pu_res_0x7f0ac0da);
                    if (textView2 == null) {
                        return;
                    }
                    if (!MateListUtils.LJ()) {
                        str2 = "朋友";
                    }
                    textView2.setText(str2);
                    return;
                }
                if (MateListUtils.LJ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("我的");
                    if (!MateListUtils.LJ()) {
                        str2 = "朋友";
                    }
                    sb2.append(str2);
                    sb2.append((char) 65288);
                    sb2.append(c19425310sS.LIZ);
                    sb2.append(" 人) ");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    String str3 = c19425310sS.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str3);
                    sb3.append(" 位");
                    if (!MateListUtils.LJ()) {
                        str2 = "朋友";
                    }
                    sb3.append(str2);
                    strRelease = StringBuilderCache.release(sb3);
                }
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1292204ur.itemView, R.id._3pu_res_0x7f0ac0da);
                if (textView3 == null) {
                    return;
                }
                textView3.setText(strRelease);
                return;
            }
            if (!(obj2 instanceof C19425510sU)) {
                return;
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1292204ur.itemView, R.id._3pu_res_0x7f0ac0da);
            if (textView4 != null) {
                textView4.setText(R.string.__res_0x7f1133fe);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(c1292204ur, 2251));
            return;
        }
        if (!(viewHolder instanceof C05KL)) {
            return;
        }
        boolean z = !this.E;
        viewHolder.getClass();
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "friends_list");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_close_friends_btn_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.friends.friendlist.RawCFAdvancedViewHolder", "com.ss.android.ugc.aweme.friends.friendlist.RawCFAdvancedViewHolder", "bind", "(Z)V", "0");
        }
        this.E = true;
    }

    public RawFamiliarFriendsAdapter(RawFamiliarFriendsFragment owner, InterfaceC194781112i scene, C19425210sR holderParam, FragmentManager fm) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(holderParam, "holderParam");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.x = owner;
        this.y = scene;
        this.z = holderParam;
        this.A = fm;
        this.B = new LinkedHashSet();
        new LinkedHashMap();
    }
}
