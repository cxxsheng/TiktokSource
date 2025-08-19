package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.render;

import X.C1712550uYc;
import X.C1712560uYd;
import X.C1723450uqC;
import X.C1724400urj;
import X.C999403oj;
import X.InterfaceC390790FDu;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes54.dex */
public final class GroupMemberRemoveCellTagRender implements InterfaceC390790FDu {
    public final String LIZ;
    public final Conversation LIZIZ;
    public final C999403oj<TextView> LIZJ;
    public final C999403oj<ConstraintLayout> LIZLLL;
    public final C999403oj<LinearLayout> LJ;
    public final C999403oj<DmtTextView> LJFF;
    public final C999403oj<DmtTextView> LJI;
    public final C999403oj<DmtTextView> LJII;
    public final Lazy LJIIIIZZ;
    public final Set<String> LJIIIZ;

    @Override // X.InterfaceC390790FDu
    public final void LIZJ(IMContact contact, LinearLayout tagContainer) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
    }

    public GroupMemberRemoveCellTagRender(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = C1723450uqC.LIZ().LJII(conversationId);
        this.LIZJ = new C999403oj<>(AFLambdaS353S0000000_1.get$arr$(314));
        this.LIZLLL = new C999403oj<>(AFLambdaS354S0000000_2.get$arr$(138));
        this.LJ = new C999403oj<>(AFLambdaS354S0000000_2.get$arr$(139));
        this.LJFF = new C999403oj<>(AFLambdaS354S0000000_2.get$arr$(140));
        this.LJI = new C999403oj<>(AFLambdaS354S0000000_2.get$arr$(142));
        this.LJII = new C999403oj<>(AFLambdaS354S0000000_2.get$arr$(141));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 210));
        this.LJIIIZ = new LinkedHashSet();
    }

    public final boolean LIZLLL(IMMember iMMember, LinearLayout linearLayout) {
        TextView textView = (TextView) this.LJII.LIZ(linearLayout);
        if (C1724400urj.LIZ(iMMember, this.LIZIZ, textView)) {
            linearLayout.addView(textView);
            return true;
        }
        this.LJII.LIZIZ(textView);
        return false;
    }

    @Override // X.InterfaceC390790FDu
    public final void LIZ(ViewGroup viewGroup, IMContact iMContact) {
        String singleId;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (iMContact != null && (singleId = iMContact.getSingleId()) != null && !this.LJIIIZ.contains(singleId)) {
            this.LJIIIZ.add(singleId);
            for (View view : ViewExtensionKt.LIZ(viewGroup)) {
                if (view instanceof GroupMemberTagContainer) {
                    ((GroupMemberTagContainer) view).LIZJ();
                }
            }
        }
    }

    public final boolean LJ(IMMember iMMember, LinearLayout linearLayout) {
        ViewGroup viewGroup = (ViewGroup) this.LJ.LIZ(linearLayout);
        C1724400urj.LIZIZ(iMMember, this.LIZIZ, 2, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kng), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.r4e), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zev), null);
        linearLayout.addView(viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i).getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC390790FDu
    public final void LIZIZ(IMContact contact, LinearLayout tagContainer) {
        IMMember iMMember;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
        for (View view : ViewExtensionKt.LIZ(tagContainer)) {
            int id = view.getId();
            if (id == R.id.wes) {
                C999403oj<TextView> c999403oj = this.LIZJ;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                c999403oj.LIZIZ(view);
            } else if (id == R.id.dz9) {
                C999403oj<ConstraintLayout> c999403oj2 = this.LIZLLL;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                c999403oj2.LIZIZ(view);
            } else if (id == R.id.h___res_0x7f0a3995) {
                C999403oj<LinearLayout> c999403oj3 = this.LJ;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
                c999403oj3.LIZIZ(view);
            } else if (id == R.id.k3y) {
                C999403oj<DmtTextView> c999403oj4 = this.LJFF;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                c999403oj4.LIZIZ(view);
            } else if (id == R.id.zeu) {
                C999403oj<DmtTextView> c999403oj5 = this.LJI;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                c999403oj5.LIZIZ(view);
            } else if (id == R.id.y1c) {
                C999403oj<DmtTextView> c999403oj6 = this.LJII;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                c999403oj6.LIZIZ(view);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(tagContainer);
        if ((contact instanceof IMMember) && (iMMember = (IMMember) contact) != null) {
            String roleTag = iMMember.getRoleTag();
            int i = 0;
            if (roleTag != null && roleTag.length() > 0) {
                View viewLIZ = this.LIZJ.LIZ(tagContainer);
                ((TextView) viewLIZ).setText(iMMember.getRoleTag());
                tagContainer.addView(viewLIZ);
            }
            if (ConversationExtKt.LLJLLIL(this.LIZIZ)) {
                Context context = tagContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                GroupMemberTagContainer groupMemberTagContainer = new GroupMemberTagContainer(context, null);
                Set<String> set = GroupMemberTagHelper.LIZ;
                List<UserTagModel> listLIZJ = GroupMemberTagHelper.LIZJ(this.LIZ, iMMember, CollectionsKt__CollectionsJVMKt.listOf(GroupMemberTagHelper.TagType.MEMBER_TAG));
                C1712560uYd c1712560uYd = new C1712560uYd();
                c1712560uYd.LIZIZ(GroupMemberTagView.f);
                c1712560uYd.LIZ.LIZJ = true;
                c1712560uYd.LIZ(this.LIZ);
                c1712560uYd.LIZ.LJ = iMMember;
                C1712550uYc c1712550uYc = c1712560uYd.LIZ;
                c1712550uYc.LJFF = "delete_group_member_list";
                groupMemberTagContainer.LIZ(listLIZJ, c1712550uYc);
                tagContainer.addView(groupMemberTagContainer);
                return;
            }
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJIII(this.LIZIZ, 15)) {
                Iterator it = ((List) this.LJIIIIZZ.getValue()).iterator();
                while (it.hasNext()) {
                    if (((Boolean) ((Function2) ((KFunction) it.next())).invoke(iMMember, tagContainer)).booleanValue() && (i = i + 1) >= 2) {
                        return;
                    }
                }
                return;
            }
            if (!ConversationExtKt.LJ(this.LIZIZ) || Intrinsics.areEqual(ConversationExtKt.LJJJLZIJ(this.LIZIZ), "official_group")) {
                return;
            }
            LIZLLL(iMMember, tagContainer);
            if (!ConversationExtKt.LIZJ(this.LIZIZ)) {
                return;
            }
            LJ(iMMember, tagContainer);
        }
    }
}
