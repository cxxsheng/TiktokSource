package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C05I4;
import X.C1704900uMH;
import X.C1705670uNW;
import X.C1705680uNX;
import X.C1711350uWg;
import X.C1748690vUu;
import X.InterfaceC1162704Zy;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class TopicContentCellUI extends AbsCellUI<TopicContentState> {
    public ViewGroup containerView;
    public FlexboxLayoutManager flexboxLayoutManager;
    public boolean hasLogedShow;
    public MaxHeightRecyclerView recyclerView;
    public ImageView titleAfterIcon;
    public TextView titleView;
    public final Lazy formatLoggerServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 734));
    public final Lazy formatPlayServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 735));
    public final Lazy formatInterruptChatServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 733));
    public final Lazy visualTextColor$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 737));
    public final Lazy topicAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 736));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_h_res_0x7f0a194b;
    }

    private final C1705670uNW getTopicAdapter() {
        return (C1705670uNW) this.topicAdapter$delegate.getValue();
    }

    private final int getVisualTextColor() {
        return ((Number) this.visualTextColor$delegate.getValue()).intValue();
    }

    public final FormatInterruptChatServiceLogic getFormatInterruptChatServiceLogic() {
        return (FormatInterruptChatServiceLogic) this.formatInterruptChatServiceLogic$delegate.getValue();
    }

    public final FormatLoggerServiceLogic getFormatLoggerServiceLogic() {
        return (FormatLoggerServiceLogic) this.formatLoggerServiceLogic$delegate.getValue();
    }

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue();
    }

    private final void bindTitle() {
        String title;
        TopicCardStyle style;
        TextView textView;
        TopicContentState mState = getMState();
        String string = null;
        if (mState != null) {
            title = mState.getTitle();
        } else {
            title = null;
        }
        if (title != null && title.length() != 0) {
            TopicContentState mState2 = getMState();
            if (mState2 != null) {
                string = mState2.getTitle();
            }
        } else {
            string = getMHolderContext().getContext().getString(R.string.__res_0x7f1132fb);
        }
        if (C1748690vUu.LIZ(string) && (textView = this.titleView) != null) {
            textView.setText(string);
        }
        TopicContentState mState3 = getMState();
        if (mState3 != null && (style = mState3.getStyle()) != null && C1704900uMH.LIZ[style.ordinal()] == 1) {
            TextView textView2 = this.titleView;
            if (textView2 != null) {
                DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
                Context context = textView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                if (fontSync == null) {
                    fontSync = Typeface.DEFAULT;
                }
                textView2.setTypeface(fontSync);
                textView2.setTextColor(getVisualTextColor());
            }
            ImageView imageView = this.titleAfterIcon;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        C1711350uWg c1711350uWg;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        String avatarUrl;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bey);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.recyclerView = (MaxHeightRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._02x_res_0x7f0ab005);
        this.titleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._0q3_res_0x7f0aae13);
        this.containerView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c_h_res_0x7f0a194b);
        this.titleAfterIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._0mt_res_0x7f0aad69);
        MaxHeightRecyclerView maxHeightRecyclerView = this.recyclerView;
        if (maxHeightRecyclerView != null) {
            maxHeightRecyclerView.setAdapter(getTopicAdapter());
        }
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(parent.getContext());
        this.flexboxLayoutManager = flexboxLayoutManager;
        flexboxLayoutManager.setFlexDirection(0);
        FlexboxLayoutManager flexboxLayoutManager2 = this.flexboxLayoutManager;
        if (flexboxLayoutManager2 != null) {
            flexboxLayoutManager2.setJustifyContent(0);
        }
        FlexboxLayoutManager flexboxLayoutManager3 = this.flexboxLayoutManager;
        if (flexboxLayoutManager3 != null) {
            flexboxLayoutManager3.setAlignItems(0);
        }
        FlexboxLayoutManager flexboxLayoutManager4 = this.flexboxLayoutManager;
        if (flexboxLayoutManager4 != null) {
            flexboxLayoutManager4.setFlexWrap(1);
        }
        MaxHeightRecyclerView maxHeightRecyclerView2 = this.recyclerView;
        if (maxHeightRecyclerView2 != null) {
            maxHeightRecyclerView2.setLayoutManager(this.flexboxLayoutManager);
        }
        MaxHeightRecyclerView maxHeightRecyclerView3 = this.recyclerView;
        if (maxHeightRecyclerView3 != null) {
            maxHeightRecyclerView3.setNestedScrollingEnabled(false);
        }
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null) {
            Owner owner = value.getOwner();
            if (owner != null) {
                avatarUrl = owner.getAvatarUrl();
            } else {
                avatarUrl = null;
            }
            ImFrescoHelper.LIZIZ(simpleDraweeView, avatarUrl, "TopicContentCell");
        }
    }

    /* loaded from: classes13.dex */
    public final class TopicSingleViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final /* synthetic */ TopicContentCellUI b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopicSingleViewHolder(TopicContentCellUI topicContentCellUI, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.b = topicContentCellUI;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 499));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d125c, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TopicContentState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TopicContentState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (C1748690vUu.LIZIZ(state.getTopics())) {
            MaxHeightRecyclerView maxHeightRecyclerView = this.recyclerView;
            if (maxHeightRecyclerView != null) {
                maxHeightRecyclerView.setVisibility(0);
            }
            if (!Intrinsics.areEqual(state.getTopics(), getTopicAdapter().a)) {
                if (state.getStyle() == TopicCardStyle.VISUAL) {
                    MaxHeightRecyclerView maxHeightRecyclerView2 = this.recyclerView;
                    if (maxHeightRecyclerView2 != null) {
                        maxHeightRecyclerView2.setMaxHeight(UnitUtils.dp2px(getItemView().getContext(), 126.0d));
                    }
                } else {
                    MaxHeightRecyclerView maxHeightRecyclerView3 = this.recyclerView;
                    if (maxHeightRecyclerView3 != null) {
                        maxHeightRecyclerView3.setMaxHeight(UnitUtils.dp2px(getItemView().getContext(), 135.0d));
                    }
                }
                C1705670uNW topicAdapter = getTopicAdapter();
                List<C1705680uNX> dataList = state.getTopics();
                Message curMsg = state.getCurMsg();
                topicAdapter.getClass();
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                topicAdapter.b = curMsg;
                ((ArrayList) topicAdapter.a).clear();
                ((ArrayList) topicAdapter.a).addAll(dataList);
                getTopicAdapter().notifyDataSetChanged();
            }
            bindTitle();
            if (!this.hasLogedShow) {
                FormatLoggerServiceLogic formatLoggerServiceLogic = getFormatLoggerServiceLogic();
                if (formatLoggerServiceLogic != null) {
                    KProperty<Object>[] kPropertyArr = FormatLoggerServiceLogic.u;
                    formatLoggerServiceLogic.LJIJ("format_topic_show", null);
                }
                this.hasLogedShow = true;
                return;
            }
            return;
        }
        MaxHeightRecyclerView maxHeightRecyclerView4 = this.recyclerView;
        if (maxHeightRecyclerView4 == null) {
            return;
        }
        maxHeightRecyclerView4.setVisibility(8);
    }
}
