package com.ss.android.ugc.aweme.im.format.rips.personalcard;

import X.C05I4;
import X.C0BDP;
import X.C0BDQ;
import X.C1707510uQU;
import X.C1752906my;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellUIV2;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatPersonalCardCellUIV2 extends AbsCellUI<FormatPersonalCardStateV2> implements InterfaceC1702450uIK {
    public C0BDQ adapter = new C0BDQ(this);
    public AvatarImageView avatar;
    public TextView description;
    public String msgUUid;
    public TextView nickName;
    public RecyclerView tabListView;
    public LinearLayout tagContainer;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellUIV2.bindTag()");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.jgu;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.uwt, false, false, 6);
    }

    private final void setMaxHeight(FormatPersonalCardStateV2 formatPersonalCardStateV2) {
        int size;
        int iIntValue;
        int size2;
        List<C1707510uQU> tags = formatPersonalCardStateV2.getTags();
        if (tags != null) {
            Iterator<T> it = tags.iterator();
            ViewGroup.LayoutParams layoutParams = null;
            if (it.hasNext()) {
                List<String> listLIZ = ((C1707510uQU) it.next()).LIZ();
                if (listLIZ != null) {
                    size = listLIZ.size();
                } else {
                    size = 0;
                }
                Integer numValueOf = Integer.valueOf(size);
                while (it.hasNext()) {
                    List<String> listLIZ2 = ((C1707510uQU) it.next()).LIZ();
                    if (listLIZ2 != null) {
                        size2 = listLIZ2.size();
                    } else {
                        size2 = 0;
                    }
                    Integer numValueOf2 = Integer.valueOf(size2);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                if (numValueOf != null && (iIntValue = numValueOf.intValue()) > 0) {
                    LinearLayout linearLayout = this.tagContainer;
                    if (linearLayout != null) {
                        layoutParams = linearLayout.getLayoutParams();
                    }
                    int iLIZ = (int) C1752906my.LIZ(getMHolderContext().getContext(), 50.0f);
                    if (layoutParams != null) {
                        layoutParams.height = iLIZ * iIntValue;
                    }
                    LinearLayout linearLayout2 = this.tagContainer;
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.avatar = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.avatar);
        this.nickName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.w0m);
        this.description = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._2h4_res_0x7f0ab94f);
        this.tagContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.u6z);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.u7j);
        this.tabListView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(parent.getContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.tabListView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        RecyclerView recyclerView3 = this.tabListView;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        RecyclerView recyclerView4 = this.tabListView;
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLm
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent2, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent2.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        outRect.left = (int) C1752906my.LIZ(parent2.getContext(), 22.0f);
                    } else {
                        outRect.left = (int) C1752906my.LIZ(parent2.getContext(), 8.0f);
                    }
                    if (childAdapterPosition == state.getItemCount() - 1) {
                        outRect.right = (int) C1752906my.LIZ(parent2.getContext(), 22.0f);
                    }
                }
            });
        }
        int iLIZ = (int) C1752906my.LIZ(parent.getContext(), 54.0f);
        Context context = getMHolderContext().getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        this.adapter.d = EmojiColumnsHelper.LJFF(0, 0, context) - (iLIZ * 2);
        if (ABIMExperienceOptPart1.LJIILJJIL() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.jgu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
        }
    }

    public final void bindTags(List<String> list, FormatPersonalCardStateV2 formatPersonalCardStateV2) {
        LinearLayout linearLayout = this.tagContainer;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                bindTag((String) it.next(), formatPersonalCardStateV2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d124c, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void bindTag(String str, FormatPersonalCardStateV2 formatPersonalCardStateV2) {
        GradientDrawable gradientDrawable;
        Drawable drawableMutate = null;
        View viewInflate = LayoutInflater.from(getItemView().getContext()).inflate(R.layout.__res_0x7f0d124f, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kfk);
        android_view_View_fork_by_sceneContext_setId(viewInflate, View.generateViewId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) C1752906my.LIZ(getItemView().getContext(), 38.0f));
        layoutParams.topMargin = (int) C1752906my.LIZ(getItemView().getContext(), 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
        textView.setText(str);
        textView.setTypeface(textView.getTypeface(), 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS29S1100000_2(formatPersonalCardStateV2, str, 26));
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            Drawable background = viewInflate.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.BGInput));
                viewInflate.setBackground(gradientDrawable);
            }
        }
        LinearLayout linearLayout = this.tagContainer;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FormatPersonalCardStateV2) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(final FormatPersonalCardStateV2 state, int i, List<? extends Object> payloads) {
        String uuid;
        String uuid2;
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        String str = this.msgUUid;
        Message msg = state.getMsg();
        List<String> listLIZ = null;
        if (msg != null) {
            uuid = msg.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(str, uuid) && this.msgUUid != null) {
            return;
        }
        Message msg2 = state.getMsg();
        if (msg2 != null) {
            uuid2 = msg2.getUuid();
        } else {
            uuid2 = null;
        }
        this.msgUUid = uuid2;
        ImFrescoHelper.LIZ(this.avatar, state.getAvatar(), "ImFrescoHelper.bindAvatar1");
        TextView textView = this.nickName;
        if (textView != null) {
            textView.setText(state.getNickName());
        }
        TextView textView2 = this.description;
        if (textView2 != null) {
            textView2.setText(state.getDescription());
        }
        List<C1707510uQU> tags = state.getTags();
        if (tags != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
            Iterator<T> it = tags.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1707510uQU) it.next()).LIZIZ());
            }
            setMaxHeight(state);
            C0BDQ c0bdq = this.adapter;
            c0bdq.getClass();
            c0bdq.e = 0;
            ((ArrayList) c0bdq.a).clear();
            ((ArrayList) c0bdq.a).addAll(arrayList);
            if (((ArrayList) c0bdq.a).size() <= 3) {
                z = true;
            } else {
                z = false;
            }
            c0bdq.b = z;
            c0bdq.notifyDataSetChanged();
            C0BDQ c0bdq2 = this.adapter;
            C0BDP c0bdp = new C0BDP() { // from class: X.0uQT
                @Override // X.C0BDP
                public final void LLZZZZ(int i2) {
                    List<String> listLIZ2;
                    FormatPersonalCardCellUIV2 formatPersonalCardCellUIV2 = this.LIZ;
                    C1707510uQU c1707510uQU = (C1707510uQU) CollectionsKt___CollectionsKt.getOrNull(state.getTags(), i2);
                    if (c1707510uQU != null) {
                        listLIZ2 = c1707510uQU.LIZ();
                    } else {
                        listLIZ2 = null;
                    }
                    formatPersonalCardCellUIV2.bindTags(listLIZ2, state);
                }
            };
            c0bdq2.getClass();
            c0bdq2.c = c0bdp;
            C1707510uQU c1707510uQU = (C1707510uQU) CollectionsKt___CollectionsKt.getOrNull(state.getTags(), 0);
            if (c1707510uQU != null) {
                listLIZ = c1707510uQU.LIZ();
            }
            bindTags(listLIZ, state);
        }
    }
}
