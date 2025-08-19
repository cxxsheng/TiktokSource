package com.ss.android.ugc.aweme.im.sdk.group.adapter;

import X.AbstractC396590Fa2;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748520vUd;
import X.C20433414qf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.viewholder.GroupMemberSelectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.MultiTabAddManagerViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class GroupMemberSelectAdapter extends BaseSelectListAdapter<IMContact> {
    public final EnterRelationParams F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10707J;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> K;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.K;
    }

    public final GroupMemberListViewModel LLLZIL() {
        return (GroupMemberListViewModel) this.H.getValue();
    }

    public final MultiTabAddManagerViewModel LLLZL() {
        return (MultiTabAddManagerViewModel) this.I.getValue();
    }

    public final LifecycleOwner getLifecycleOwner() {
        return (LifecycleOwner) this.G.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof GroupMemberSelectViewHolder) {
            ((GroupMemberSelectViewHolder) holder).onViewAttachedToWindow();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new GroupMemberSelectViewHolder(parent, (Fragment) this.f10707J.getValue(), LLLZIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberSelectAdapter(LifecycleOwner owner, Fragment fragment, final boolean z, EnterRelationParams enterRelationParams) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = enterRelationParams;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS533S0200000_8(fragment, owner, 42));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(getLifecycleOwner(), Reflection.getOrCreateKotlinClass(GroupMemberListViewModel.class), fragment, 8));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 279));
        this.f10707J = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(fragment, 278));
        this.K = new Function3<Integer, Integer, View, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.adapter.GroupMemberSelectAdapter$mActionListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, View view) {
                boolean z2;
                GroupMemberListViewModel groupMemberListViewModelLLLZIL;
                GroupMemberListViewModel groupMemberListViewModelLLLZIL2;
                GroupMemberSelectAdapter groupMemberSelectAdapter;
                GroupMemberListViewModel groupMemberListViewModelLLLZIL3;
                List<? extends IMContact> list;
                int iQl1;
                int size;
                GroupMemberListViewModel groupMemberListViewModelLLLZIL4;
                List<IMContact> listPl1;
                List<? extends IMContact> list2;
                Map<String, String> localExt;
                String str;
                Integer intOrNull;
                int iQl12;
                MultiTabAddManagerViewModel multiTabAddManagerViewModelLLLZL;
                Map<String, String> localExt2;
                String str2;
                Integer intOrNull2;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                View view2 = view;
                Intrinsics.checkNotNullParameter(view2, "view");
                GroupMemberSelectAdapter groupMemberSelectAdapter2 = this.this$0;
                Function1<? super T, Unit> function1 = groupMemberSelectAdapter2.A;
                if (function1 != 0) {
                    function1.invoke(groupMemberSelectAdapter2.getItem(iIntValue2));
                }
                if (iIntValue == 0 || iIntValue == 1 || iIntValue == 2) {
                    MultiTabAddManagerViewModel multiTabAddManagerViewModelLLLZL2 = this.this$0.LLLZL();
                    if (multiTabAddManagerViewModelLLLZL2 != null && multiTabAddManagerViewModelLLLZL2.f == 41) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int iIntValue3 = 3;
                    String str3 = null;
                    if (z2) {
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        MultiTabAddManagerViewModel multiTabAddManagerViewModelLLLZL3 = this.this$0.LLLZL();
                        if (multiTabAddManagerViewModelLLLZL3 != null) {
                            str3 = multiTabAddManagerViewModelLLLZL3.f10742t;
                        }
                        Conversation conversationLJII = c20433414qfLIZ.LJII(str3);
                        if (conversationLJII != null && (localExt2 = conversationLJII.getLocalExt()) != null && (str2 = localExt2.get("adminLimit")) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                            iIntValue3 = intOrNull2.intValue();
                        }
                        MultiTabAddManagerViewModel multiTabAddManagerViewModelLLLZL4 = this.this$0.LLLZL();
                        if (multiTabAddManagerViewModelLLLZL4 != null) {
                            iQl12 = multiTabAddManagerViewModelLLLZL4.ql1();
                        } else {
                            iQl12 = 0;
                        }
                        this.this$0.LLLZL();
                        if (iQl12 < iIntValue3 || ((multiTabAddManagerViewModelLLLZL = this.this$0.LLLZL()) != null && multiTabAddManagerViewModelLLLZL.Dl1(this.this$0.getItem(iIntValue2)))) {
                            IMContact item = this.this$0.getItem(iIntValue2);
                            if (item != null) {
                                GroupMemberSelectAdapter groupMemberSelectAdapter3 = this.this$0;
                                MultiTabAddManagerViewModel multiTabAddManagerViewModelLLLZL5 = groupMemberSelectAdapter3.LLLZL();
                                if (multiTabAddManagerViewModelLLLZL5 != null) {
                                    multiTabAddManagerViewModelLLLZL5.wl1(item);
                                }
                                groupMemberSelectAdapter3.notifyItemChanged(iIntValue2);
                            }
                        } else {
                            C1745020vOz.LJIIIIZZ(view2.getContext(), view2.getContext().getString(R.string.__res_0x7f113bff, Integer.valueOf(iIntValue3)), 0, 12);
                        }
                    } else {
                        GroupMemberListViewModel groupMemberListViewModelLLLZIL5 = this.this$0.LLLZIL();
                        if (groupMemberListViewModelLLLZIL5 != null && groupMemberListViewModelLLLZIL5.f == 9) {
                            C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
                            GroupMemberListViewModel groupMemberListViewModelLLLZIL6 = this.this$0.LLLZIL();
                            if (groupMemberListViewModelLLLZIL6 != null) {
                                str3 = groupMemberListViewModelLLLZIL6.f10742t;
                            }
                            Conversation conversationLJII2 = c20433414qfLIZ2.LJII(str3);
                            if (conversationLJII2 != null && (localExt = conversationLJII2.getLocalExt()) != null && (str = localExt.get("adminLimit")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                                iIntValue3 = intOrNull.intValue();
                            }
                            GroupMemberListViewModel groupMemberListViewModelLLLZIL7 = this.this$0.LLLZIL();
                            if (groupMemberListViewModelLLLZIL7 != null) {
                                iQl1 = groupMemberListViewModelLLLZIL7.ql1();
                            } else {
                                iQl1 = 0;
                            }
                            GroupMemberListViewModel groupMemberListViewModelLLLZIL8 = this.this$0.LLLZIL();
                            if (groupMemberListViewModelLLLZIL8 != null && (list2 = groupMemberListViewModelLLLZIL8.w) != null) {
                                size = list2.size();
                            } else {
                                size = 0;
                            }
                            if (iQl1 + size < iIntValue3 || ((groupMemberListViewModelLLLZIL4 = this.this$0.LLLZIL()) != null && (listPl1 = groupMemberListViewModelLLLZIL4.pl1()) != null && CollectionsKt___CollectionsKt.contains(listPl1, this.this$0.getItem(iIntValue2)))) {
                                IMContact item2 = this.this$0.getItem(iIntValue2);
                                if (item2 != null) {
                                    GroupMemberSelectAdapter groupMemberSelectAdapter4 = this.this$0;
                                    GroupMemberListViewModel groupMemberListViewModelLLLZIL9 = groupMemberSelectAdapter4.LLLZIL();
                                    if (groupMemberListViewModelLLLZIL9 != null) {
                                        groupMemberListViewModelLLLZIL9.wl1(item2);
                                    }
                                    groupMemberSelectAdapter4.notifyItemChanged(iIntValue2);
                                }
                            } else {
                                C1745020vOz.LJIIIIZZ(view2.getContext(), view2.getContext().getString(R.string.__res_0x7f113bff, Integer.valueOf(iIntValue3)), 0, 12);
                            }
                        } else {
                            GroupMemberListViewModel groupMemberListViewModelLLLZIL10 = this.this$0.LLLZIL();
                            if ((groupMemberListViewModelLLLZIL10 != null && groupMemberListViewModelLLLZIL10.f == 14) || (((groupMemberListViewModelLLLZIL = this.this$0.LLLZIL()) != null && groupMemberListViewModelLLLZIL.f == 19) || ((groupMemberListViewModelLLLZIL2 = this.this$0.LLLZIL()) != null && groupMemberListViewModelLLLZIL2.f == 18))) {
                                if (z) {
                                    IMContact item3 = this.this$0.getItem(iIntValue2);
                                    if (item3 != null) {
                                        String uidS = item3.getUidS();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("sslocal://webcast_profile?type=half&user_id=");
                                        sb.append(uidS);
                                        C1726060uuP.LIZIZ(StringBuilderCache.release(sb), "group_member_select");
                                    }
                                } else {
                                    IMContact item4 = this.this$0.getItem(iIntValue2);
                                    if (item4 != null) {
                                        GroupMemberSelectAdapter groupMemberSelectAdapter5 = this.this$0;
                                        IMMember iMMember = (IMMember) item4;
                                        IMUser imUser = iMMember.getImUser();
                                        if (imUser != null) {
                                            Context contextLIZJ = C1740710vI2.LIZJ();
                                            Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
                                            GroupMemberListViewModel groupMemberListViewModelLLLZIL11 = groupMemberSelectAdapter5.LLLZIL();
                                            if (groupMemberListViewModelLLLZIL11 != null) {
                                                str3 = groupMemberListViewModelLLLZIL11.f10742t;
                                            }
                                            C1748520vUd.LIZJ(contextLIZJ, imUser, str3, "GroupMemberSelectAdapter-mActionListener", iMMember);
                                        }
                                    }
                                }
                            } else {
                                GroupMemberListViewModel groupMemberListViewModelLLLZIL12 = this.this$0.LLLZIL();
                                if (groupMemberListViewModelLLLZIL12 != null && groupMemberListViewModelLLLZIL12.f == 26) {
                                    IMContact item5 = this.this$0.getItem(iIntValue2);
                                    if (item5 != null && ((groupMemberListViewModelLLLZIL3 = (groupMemberSelectAdapter = this.this$0).LLLZIL()) == null || (list = groupMemberListViewModelLLLZIL3.x) == null || !list.contains(item5))) {
                                        GroupMemberListViewModel groupMemberListViewModelLLLZIL13 = groupMemberSelectAdapter.LLLZIL();
                                        if (groupMemberListViewModelLLLZIL13 != null) {
                                            groupMemberListViewModelLLLZIL13.wl1(item5);
                                        }
                                        groupMemberSelectAdapter.notifyItemChanged(iIntValue2);
                                    }
                                } else {
                                    IMContact item6 = this.this$0.getItem(iIntValue2);
                                    if (item6 != null) {
                                        GroupMemberSelectAdapter groupMemberSelectAdapter6 = this.this$0;
                                        GroupMemberListViewModel groupMemberListViewModelLLLZIL14 = groupMemberSelectAdapter6.LLLZIL();
                                        if (groupMemberListViewModelLLLZIL14 != null) {
                                            groupMemberListViewModelLLLZIL14.wl1(item6);
                                        }
                                        groupMemberSelectAdapter6.notifyItemChanged(iIntValue2);
                                    }
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
    }
}
