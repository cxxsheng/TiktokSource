package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.AbstractC396590Fa2;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.IMCreateGroupPanelDataConfigExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.MultiTabAddManagerViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class RelationMemberListAdapter extends BaseSelectListAdapter<IMContact> {
    public final boolean F;
    public final EnterRelationParams G;
    public final Lazy H;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10799J;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.I;
    }

    public final RelationMemberListViewModel LLLZIL() {
        return (RelationMemberListViewModel) this.H.getValue();
    }

    public final MultiTabAddManagerViewModel LLLZL() {
        return (MultiTabAddManagerViewModel) this.f10799J.getValue();
    }

    public /* synthetic */ RelationMemberListAdapter(LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, false, null);
    }

    public final void LLLZLL(IMContact iMContact, int i) {
        RelationMemberListViewModel relationMemberListViewModelLLLZIL = LLLZIL();
        if (relationMemberListViewModelLLLZIL != null) {
            relationMemberListViewModelLLLZIL.wl1(iMContact);
        }
        notifyItemChanged(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationMemberListAdapter(LifecycleOwner owner, boolean z, EnterRelationParams enterRelationParams) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = z;
        this.G = enterRelationParams;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 17));
        this.I = new ALambdaS996S0100000_8(this, 16);
        this.f10799J = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 290));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, final LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        final Integer numValueOf = null;
        if (this.F) {
            EnterRelationParams enterRelationParams = this.G;
            if (enterRelationParams != null) {
                numValueOf = Integer.valueOf(enterRelationParams.N);
            }
            RelationMemberViewHolder relationMemberViewHolder = new RelationMemberViewHolder(owner, parent, R.layout.__res_0x7f0d1a13, numValueOf, this.F);
            relationMemberViewHolder.v = false;
            return relationMemberViewHolder;
        }
        EnterRelationParams enterRelationParams2 = this.G;
        if (enterRelationParams2 != null) {
            numValueOf = Integer.valueOf(enterRelationParams2.N);
        }
        RelationMemberViewHolder relationMemberViewHolder2 = new RelationMemberViewHolder(owner, parent, numValueOf) { // from class: X.0FOE
            public final LinearLayout E;
            public final DuxTextView F;

            @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder
            public final void p2(IMUser user) {
                RecommendFans.IMUserWithTag iMUserWithTag;
                List<C0FED> tagInfoNew;
                int i2;
                int iDp2px;
                Intrinsics.checkNotNullParameter(user, "user");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.E);
                int i3 = 8;
                if (user.getType() != 2 && user.getType() != 1) {
                    LinearLayout linearLayout = this.E;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                    if ((user instanceof RecommendFans.IMUserWithTag) && (tagInfoNew = (iMUserWithTag = (RecommendFans.IMUserWithTag) user).getTagInfoNew()) != null && !tagInfoNew.isEmpty()) {
                        List<C0FED> tagInfoNew2 = iMUserWithTag.getTagInfoNew();
                        Intrinsics.checkNotNull(tagInfoNew2);
                        int i4 = 0;
                        for (Object obj : tagInfoNew2) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C0FED c0fed = (C0FED) obj;
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            Integer numLIZIZ = c0fed.LIZIZ();
                            String strLIZ = c0fed.LIZ();
                            if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
                                i2 = R.layout.__res_0x7f0d18f6;
                            } else {
                                i2 = R.layout.__res_0x7f0d18f5;
                            }
                            View viewInflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) null);
                            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.dux.tag.DuxTagNew");
                            TextView textView = (TextView) viewInflate;
                            textView.setText(strLIZ);
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                            if (i4 == 0) {
                                iDp2px = 0;
                            } else {
                                iDp2px = (int) DuxUnitExtensionKt.dp2px(4.0f);
                            }
                            marginLayoutParams.setMarginStart(iDp2px);
                            linearLayout.addView(textView, marginLayoutParams);
                            i4 = i5;
                        }
                    }
                    LinearLayout linearLayout2 = this.E;
                    if (linearLayout2.getChildCount() > 0) {
                        i3 = 0;
                    }
                    linearLayout2.setVisibility(i3);
                    return;
                }
                this.E.setVisibility(8);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder, X.AbstractC396590Fa2
            public final /* bridge */ /* synthetic */ void h2(int i2, Object obj, Object obj2) throws Resources.NotFoundException {
                h2((IMContact) obj, (IMContact) obj2, i2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(owner, parent, R.layout.__res_0x7f0d1922, numValueOf, 16);
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.E = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zwz);
                this.F = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jk__res_0x7f0a4195);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder
            /* renamed from: o2 */
            public final void h2(IMContact item, IMContact iMContact, int i2) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(item, "item");
                super.h2(item, iMContact, i2);
                this.F.setVisibility(8);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(q2());
                if (IMCreateGroupPanelDataConfigExp.LIZ() && conversationLJII != null && ConversationExtKt.LLJILLL(conversationLJII) && (item instanceof IMUser)) {
                    C397650Fbk.LIZ((IMUser) item, this.F, false);
                }
            }
        };
        relationMemberViewHolder2.v = false;
        return relationMemberViewHolder2;
    }
}
