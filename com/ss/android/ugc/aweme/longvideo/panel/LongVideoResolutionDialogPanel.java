package com.ss.android.ugc.aweme.longvideo.panel;

import X.C05RR;
import X.C08OQ;
import X.C2202108dE;
import X.C2240608jR;
import X.C2240708jS;
import X.C2241008jV;
import X.C2297908sg;
import X.C2314108vI;
import X.InterfaceC23475091q;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.panel.LongVideoResolutionDialogPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LongVideoResolutionDialogPanel extends AbsRightDialogPanel {
    public InterfaceC23475091q activityVM;
    public final C08OQ adapter;
    public C2240708jS fragmentVM;
    public final C05RR itemSpacingDecoration;
    public final C2314108vI panelParams;
    public final VideoItemParams videoItemParams;
    public static final C2241008jV Companion = new Object() { // from class: X.08jV
    };
    public static final int COLOR_SELECTED = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EBA825");
    public static final int COLOR_UNSELECTED = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF");

    @Override // com.ss.android.ugc.aweme.longvideo.panel.AbsRightDialogPanel
    public String getInfoType() {
        return "resolution";
    }

    @Override // com.ss.android.ugc.aweme.longvideo.panel.AbsRightDialogPanel
    public void initTopTitle(FrameLayout topTitleContainer) {
        Intrinsics.checkNotNullParameter(topTitleContainer, "topTitleContainer");
    }

    public final C2314108vI getPanelParams() {
        return this.panelParams;
    }

    public final VideoItemParams getVideoItemParams() {
        return this.videoItemParams;
    }

    private final void bindViewModel() {
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.08jT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<List<String>> qLiveData;
                List<String> value;
                C2240708jS c2240708jS = this.a.fragmentVM;
                if (c2240708jS != null && (qLiveData = c2240708jS.a) != null && (value = qLiveData.getValue()) != null) {
                    LongVideoResolutionDialogPanel longVideoResolutionDialogPanel = this.a;
                    ((ArrayList) longVideoResolutionDialogPanel.adapter.a).clear();
                    ((ArrayList) longVideoResolutionDialogPanel.adapter.a).addAll(value);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("support resolution list = ");
                    sb.append(value);
                    ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
                    longVideoResolutionDialogPanel.updateSelectedItem();
                    longVideoResolutionDialogPanel.adapter.notifyDataSetChanged();
                }
            }
        });
    }

    public final void updateSelectedItem() {
        String first;
        QLiveData<Pair<String, Boolean>> currentResolution;
        Pair<String, Boolean> value;
        List<String> list = this.adapter.a;
        InterfaceC23475091q interfaceC23475091q = this.activityVM;
        if (interfaceC23475091q != null && (currentResolution = interfaceC23475091q.getCurrentResolution()) != null && (value = currentResolution.getValue()) != null) {
            first = value.getFirst();
        } else {
            first = null;
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, first);
        C08OQ c08oq = this.adapter;
        int i = c08oq.b;
        c08oq.b = iIndexOf;
        c08oq.notifyItemChanged(i);
        c08oq.notifyItemChanged(c08oq.b);
    }

    private final void bindRv(View view) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v5c);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(this.itemSpacingDecoration);
    }

    @Override // com.ss.android.ugc.aweme.longvideo.panel.AbsRightDialogPanel
    public void initContent(final FrameLayout contentContainer) throws Throwable {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2c92, contentContainer, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        onBind(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        contentContainer.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        TimonTransmit.android_view_View_post(contentContainer, new Runnable() { // from class: com.ss.android.ugc.aweme.longvideo.panel.LongVideoResolutionDialogPanel.initContent.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2297908sg.LIZLLL(contentContainer, AFLambdaS356S0000000_4.get$arr$(424));
            }
        });
    }

    public final void onBind(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.fragmentVM = C2240608jR.LIZ(this.videoItemParams.feedItemFragment);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.activityVM = C2202108dE.LIZ((FragmentActivity) context, this.videoItemParams.getEventType());
        bindRv(rootView);
        bindViewModel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.05RR] */
    public LongVideoResolutionDialogPanel(C2314108vI panelParams, VideoItemParams videoItemParams) {
        super(panelParams);
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.panelParams = panelParams;
        this.videoItemParams = videoItemParams;
        this.adapter = new C08OQ(this);
        this.itemSpacingDecoration = new RecyclerView.ItemDecoration() { // from class: X.05RR
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                double d;
                Number numberValueOf;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int height = parent.getHeight();
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 1;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(height, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                if (itemCount > 2) {
                    d = 0.18d;
                } else {
                    d = 0.3d;
                    if (itemCount == 1) {
                        numberValueOf = Integer.valueOf((height - view.getMeasuredHeight()) / 2);
                    }
                    outRect.top = numberValueOf.intValue();
                }
                if (childAdapterPosition == 0) {
                    numberValueOf = Double.valueOf(height * d);
                } else {
                    numberValueOf = Double.valueOf(((height * (1 - (d * 2))) - (view.getMeasuredHeight() * itemCount)) / (itemCount - 1));
                }
                outRect.top = numberValueOf.intValue();
            }
        };
    }
}
