package com.ss.android.ugc.aweme.friends.adapter;

import X.AbstractC19405910pK;
import X.C0XNL;
import X.C194776112d;
import X.C19512111Fk;
import X.C549970Laq;
import X.C550520Lbj;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class FriendsSearchAdapter extends BaseAdapter<Object> {
    public final String A;
    public String B;
    public Set<String> C;
    public final Set<String> D;
    public final Fragment x;
    public final Bundle y;
    public final String z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int itemViewType = super.getItemViewType(i);
        if (itemViewType == Integer.MIN_VALUE) {
            return itemViewType;
        }
        if (this.mItems.get(i) instanceof IMUser) {
            return 2;
        }
        if (!(this.mItems.get(i) instanceof C550520Lbj)) {
            return itemViewType;
        }
        return 4;
    }

    /* loaded from: classes6.dex */
    public static final class GeneralSearchViewHolder extends RecyclerView.ViewHolder {
        public final Fragment a;
        public final C549970Laq b;
        public final View c;
        public final View d;
        public final TextView e;
        public final Lazy f;

        public final void h2(final C550520Lbj data) {
            Intrinsics.checkNotNullParameter(data, "data");
            int i = 8;
            if (data.LIZJ) {
                this.c.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter$GeneralSearchViewHolder$bind$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, FriendsSearchAdapter$GeneralSearchViewHolder$bind$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(FriendsSearchAdapter$GeneralSearchViewHolder$bind$1 friendsSearchAdapter$GeneralSearchViewHolder$bind$1, View view) {
                        String simpleName;
                        friendsSearchAdapter$GeneralSearchViewHolder$bind$1.getClass();
                        C194776112d.LJ(((FamiliarFriendSearchViewModel) friendsSearchAdapter$GeneralSearchViewHolder$bind$1.a.f.getValue()).c, AFLambdaS396S0000000_38.get$arr$(218));
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", friendsSearchAdapter$GeneralSearchViewHolder$bind$1.a.b.LIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show_more_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter", "com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter$GeneralSearchViewHolder$bind$1", "com_ss_android_ugc_aweme_friends_adapter_FriendsSearchAdapter$GeneralSearchViewHolder$bind$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(friendsSearchAdapter$GeneralSearchViewHolder$bind$1.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ada.FriendsSearchAdapter$GeneralSearchViewHolder$bind$1", "com_ss_android_ugc_aweme_friends_adapter_FriendsSearchAdapter$GeneralSearchViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                this.c.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.divider);
            if (data.LIZIZ) {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
            TextView textView = this.e;
            SpannableString spannableString = new SpannableString(this.itemView.getContext().getString(R.string.__res_0x7f1133c6, data.LIZ));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060180)), spannableString.length() - data.LIZ.length(), spannableString.length(), 17);
            textView.setText(spannableString);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter$GeneralSearchViewHolder$bind$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, FriendsSearchAdapter$GeneralSearchViewHolder$bind$3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(FriendsSearchAdapter$GeneralSearchViewHolder$bind$3 friendsSearchAdapter$GeneralSearchViewHolder$bind$3, View view) {
                    String simpleName;
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(friendsSearchAdapter$GeneralSearchViewHolder$bind$3.a.itemView.getContext(), "//search");
                    smartRouteBuildRoute.withParam("enter_from", friendsSearchAdapter$GeneralSearchViewHolder$bind$3.a.b.LIZ);
                    smartRouteBuildRoute.withParam("previous_page", friendsSearchAdapter$GeneralSearchViewHolder$bind$3.a.b.LIZIZ);
                    smartRouteBuildRoute.withParam("keyword", data.LIZ);
                    smartRouteBuildRoute.open();
                    final FriendsSearchAdapter.GeneralSearchViewHolder generalSearchViewHolder = friendsSearchAdapter$GeneralSearchViewHolder$bind$3.a;
                    TimonTransmit.android_view_View_postDelayed(generalSearchViewHolder.itemView, new Runnable() { // from class: com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter$GeneralSearchViewHolder$bind$3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C194776112d.LJ(((FamiliarFriendSearchViewModel) generalSearchViewHolder.f.getValue()).c, AFLambdaS396S0000000_38.get$arr$(219));
                        }
                    }, 300L);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(friendsSearchAdapter$GeneralSearchViewHolder$bind$3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ada.FriendsSearchAdapter$GeneralSearchViewHolder$bind$3", "com_ss_android_ugc_aweme_friends_adapter_FriendsSearchAdapter$GeneralSearchViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeneralSearchViewHolder(Fragment mFragment, C549970Laq mMobParams, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(mMobParams, "mMobParams");
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.a = mFragment;
            this.b = mMobParams;
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h4i);
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jw__res_0x7f0a4375);
            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kuo);
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 283));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView.ViewHolder r13) {
        /*
            r12 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            super.onViewAttachedToWindow(r13)
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0W5j r0 = r0.LJIIJJI()
            com.ss.android.ugc.aweme.setting.PrivacySettingManager r0 = r0.LJIIIIZZ()
            boolean r0 = r0.canBeSearchedByPhoneNumberEnable()
            if (r0 == 0) goto L87
            boolean r0 = r13 instanceof X.AbstractC19405910pK
            r4 = 0
            if (r0 == 0) goto L87
            java.util.List<T> r1 = r12.mItems
            if (r1 == 0) goto L8e
            int r0 = r13.getAdapterPosition()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
        L29:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r3
        L2f:
            java.util.Set<java.lang.String> r1 = r12.D
            if (r3 == 0) goto L39
            java.lang.String r0 = r3.getUid()
            if (r0 != 0) goto L3b
        L39:
            java.lang.String r0 = ""
        L3b:
            boolean r0 = r1.add(r0)
            if (r0 == 0) goto L87
            java.lang.String r5 = "search_friend_result_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "search_keyword"
            java.lang.String r0 = r12.B
            r2.appendParam(r1, r0)
            if (r3 == 0) goto L8a
            java.lang.String r1 = r3.getUid()
        L54:
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto L63
            int r0 = r3.getFollowStatus()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L63:
            java.lang.String r0 = "relation_tag"
            r2.appendParam(r0, r4)
            if (r3 == 0) goto L88
            boolean r0 = r3.isRedPhoneNumber()
            r1 = 1
            if (r0 != r1) goto L88
        L71:
            java.lang.String r0 = "is_from_phone_num"
            r2.appendParam(r0, r1)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter"
            java.lang.String r8 = "com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter"
            java.lang.String r9 = "onViewAttachedToWindow"
            java.lang.String r10 = "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
        L87:
            return
        L88:
            r1 = 0
            goto L71
        L8a:
            r1 = r4
            goto L54
        L8c:
            r3 = r4
            goto L2f
        L8e:
            r3 = r4
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter.onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public FriendsSearchAdapter(RawFamiliarFriendsFragment mFragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.x = mFragment;
        this.y = bundle;
        String string = bundle.getString("previous_page");
        this.z = string == null ? "" : string;
        String string2 = bundle.getString("enter_from");
        this.A = string2 == null ? "" : string2;
        this.B = "";
        this.D = new LinkedHashSet();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AbstractC19405910pK) {
            AbstractC19405910pK abstractC19405910pK = (AbstractC19405910pK) holder;
            abstractC19405910pK.h2(this.C);
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            abstractC19405910pK.i2((IMUser) obj, this.B);
            return;
        }
        if (!(holder instanceof GeneralSearchViewHolder)) {
            return;
        }
        Object obj2 = this.mItems.get(i);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter.GeneralSearch");
        ((GeneralSearchViewHolder) holder).h2((C550520Lbj) obj2);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 2) {
            if (i != 4) {
                RecyclerView.ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(parent, i);
                Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                return viewHolderOnCreateViewHolder;
            }
            Fragment fragment = this.x;
            C549970Laq c549970Laq = new C549970Laq(this.A, this.z);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d131e, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new GeneralSearchViewHolder(fragment, c549970Laq, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        Fragment fragment2 = this.x;
        Bundle bundle = new Bundle();
        bundle.putString("previous_page", this.z);
        bundle.putString("enter_from", this.A);
        bundle.putInt("avatar_size", (int) FunctoolsKt.LIZJ(56));
        bundle.putInt("avatar_parent_size", (int) FunctoolsKt.LIZJ(60));
        AbstractC19405910pK abstractC19405910pKCreateSearchIMUserViewHolder = c19512111Fk.createSearchIMUserViewHolder(fragment2, parent, i, bundle);
        Bundle bundle2 = this.y;
        if (bundle2 == null || !bundle2.getBoolean("hide_item_right_action") || (view = abstractC19405910pKCreateSearchIMUserViewHolder.itemView) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right)) == null) {
            return abstractC19405910pKCreateSearchIMUserViewHolder;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        return abstractC19405910pKCreateSearchIMUserViewHolder;
    }
}
