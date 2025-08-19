package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MFH;
import X.C0MGQ;
import X.C0MGX;
import X.C0MZ2;
import X.C1731290v2q;
import X.C2234501CQz;
import X.C570370MIm;
import X.C570400MIp;
import X.C574480MYh;
import X.InterfaceC558320LoJ;
import X.InterfaceC831030Wc6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo.XPlanOeVideoCellUI;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDoShineMsgSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EventMode;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanOeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog.XDownloadCheckDialog;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayoutX;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class XPlanOeVideoCellUI extends ShareBaseCellUI<XPlanOeVideoState> implements InterfaceC831030Wc6 {
    public static final C570400MIp Companion = new Object() { // from class: X.0MIp
    };
    public static final String TAG = "OeVideoXPlan";
    public static final Map<Long, Boolean> showAnimMap = new LinkedHashMap();
    public AdapterController<Message> adapterController;
    public LinearLayout contentCard;
    public FrameLayout contentCover;
    public TextView coverTitleTv;
    public XPlanOeVideoContent currentContent;
    public RecyclerViewGradualItemLayoutX mRecyclerViewGradualItemLayout;
    public ImageView mStoryPlayableImage;
    public AbstractC1714740uc9 messageModel;
    public SmartImageView storyCoverImage;
    public String preVideoShareState = GeckoXAdapter.INVALID_BUCKET_ID;
    public int curPo = -1;
    public final C570370MIm contentClickListener = new C0MFH() { // from class: X.0MIm
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            StoryVideoContent storyVideoContent;
            List<Message> listEmptyList;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            Message currentMessage = this.a.getCurrentMessage();
            if (currentMessage != null && !CommonExtKt.LJJJLL(currentMessage)) {
                XPlanOeVideoContent xPlanOeVideoContent = this.a.currentContent;
                if (xPlanOeVideoContent != null) {
                    storyVideoContent = xPlanOeVideoContent.getStoryVideoContent();
                } else {
                    storyVideoContent = null;
                }
                Message currentMessage2 = this.a.getCurrentMessage();
                XPlanOeVideoCellUI xPlanOeVideoCellUI = this.a;
                SmartImageView smartImageView = xPlanOeVideoCellUI.storyCoverImage;
                AdapterController<Message> adapterController = xPlanOeVideoCellUI.adapterController;
                if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                XPlanOeVideoCellUI xPlanOeVideoCellUI2 = this.a;
                AbstractC1714740uc9 abstractC1714740uc9 = xPlanOeVideoCellUI2.messageModel;
                boolean z = xPlanOeVideoCellUI2.getItemView().getContext() instanceof FragmentActivity;
                C1732430v4g.LJIIJ(view, storyVideoContent, currentMessage2, smartImageView, false, listEmptyList, abstractC1714740uc9, sessionInfo);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // X.InterfaceC831030Wc6
    public void onAnimStart() {
    }

    public final LinearLayout getContentCard() {
        return this.contentCard;
    }

    public final String getPreVideoShareState() {
        return this.preVideoShareState;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.preVideoShareState = GeckoXAdapter.INVALID_BUCKET_ID;
        this.curPo = -1;
    }

    private final void resetCardData() {
        LinearLayout linearLayout = this.contentCard;
        if (linearLayout != null) {
            linearLayout.setAlpha(1.0f);
        }
        FrameLayout frameLayout = this.contentCover;
        if (frameLayout != null) {
            frameLayout.setAlpha(1.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC831030Wc6
    public void onAnimEnd() {
        SessionInfo sessionInfo;
        setCover(true);
        int i = this.curPo;
        if (i != -1) {
            XPlanOeVideoState xPlanOeVideoState = (XPlanOeVideoState) getMState();
            if (xPlanOeVideoState != null) {
                sessionInfo = xPlanOeVideoState.getSessionInfo();
            } else {
                sessionInfo = null;
            }
            EventBusWrapper.post(new C0MGQ(i, sessionInfo));
        }
    }

    private final void startAnimation() {
        LinearLayout linearLayout = this.contentCard;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        FrameLayout frameLayout = this.contentCover;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        RecyclerViewGradualItemLayoutX recyclerViewGradualItemLayoutX = this.mRecyclerViewGradualItemLayout;
        if (recyclerViewGradualItemLayoutX != null) {
            recyclerViewGradualItemLayoutX.j = this;
            LinearLayout linearLayout2 = this.contentCard;
            Intrinsics.checkNotNull(linearLayout2);
            FrameLayout frameLayout2 = this.contentCover;
            Intrinsics.checkNotNull(frameLayout2);
            LinearLayout linearLayout3 = this.contentCard;
            Intrinsics.checkNotNull(linearLayout3);
            FrameLayout frameLayout3 = this.contentCover;
            Intrinsics.checkNotNull(frameLayout3);
            recyclerViewGradualItemLayoutX.LIZ(linearLayout2, frameLayout2, linearLayout3, frameLayout3);
        }
    }

    public final void setContentCard(LinearLayout linearLayout) {
        this.contentCard = linearLayout;
    }

    public final void setPreVideoShareState(String str) {
        this.preVideoShareState = str;
    }

    private final void measureContentSize(final float f) {
        SmartImageView smartImageView = this.storyCoverImage;
        if (smartImageView != null) {
            TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.0MIn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    SmartImageView smartImageView2 = this.a.storyCoverImage;
                    FrameLayout.LayoutParams layoutParams2 = null;
                    if (smartImageView2 != null) {
                        layoutParams = smartImageView2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                        layoutParams2.width = (int) C0IED.LIZ(this.a.getItemView().getContext(), f * 174.0f);
                        layoutParams2.height = (int) C0IED.LIZ(this.a.getItemView().getContext(), f * 283.0f);
                    }
                    SmartImageView smartImageView3 = this.a.storyCoverImage;
                    if (smartImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams2);
                    }
                }
            });
        }
    }

    private final void setCover(final boolean z) {
        TextView textView = this.coverTitleTv;
        if (textView != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0MIl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView2;
                    TextView textView3;
                    int msgType;
                    String strLIZ;
                    C319880CZb c319880CZbLIZJ;
                    TextView textView4 = this.a.coverTitleTv;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    XPlanOeVideoCellUI xPlanOeVideoCellUI = this.a;
                    TextView textView5 = xPlanOeVideoCellUI.coverTitleTv;
                    if (textView5 != null) {
                        Message currentMessage = xPlanOeVideoCellUI.getCurrentMessage();
                        if (currentMessage != null) {
                            msgType = currentMessage.getMsgType();
                        } else {
                            msgType = -1;
                        }
                        C0MZ4 c0mz4LIZ = ImDoShineMsgSettings.LIZ(msgType);
                        if (c0mz4LIZ == null || (c319880CZbLIZJ = c0mz4LIZ.LIZJ()) == null || (strLIZ = c319880CZbLIZJ.LIZ()) == null) {
                            strLIZ = C0FEA.LIZ(R.string.__res_0x7f114d56);
                        }
                        textView5.setText(strLIZ);
                    }
                    if (z) {
                        TextView textView6 = this.a.coverTitleTv;
                        if (((textView6 != null && textView6.getWidth() == 0) || ((textView2 = this.a.coverTitleTv) != null && textView2.getMeasuredWidth() == 0)) && (textView3 = this.a.coverTitleTv) != null) {
                            textView3.requestLayout();
                        }
                    }
                }
            });
        }
    }

    private final void setShowedAnim(Message message) {
        showAnimMap.put(Long.valueOf(message.getMsgId()), Boolean.TRUE);
    }

    private final boolean getShowedAnim(Message message) {
        return Intrinsics.areEqual(showAnimMap.get(Long.valueOf(message.getMsgId())), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.messageModel = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "message_model");
        this.adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "DelegateAdapter");
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
        getMHolderContext().LIZLLL(new C0MFH() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo.XPlanOeVideoCellUI.onViewCreated.1
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                String eventName;
                EventMode event;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                XPlanOeVideoContent xPlanOeVideoContent = XPlanOeVideoCellUI.this.currentContent;
                if (xPlanOeVideoContent == null || (event = xPlanOeVideoContent.getEvent()) == null || (eventName = event.getEventName()) == null) {
                    eventName = "";
                }
                if (C1731290v2q.LJIIJJI(XPlanOeVideoCellUI.this.getCurrentMessage())) {
                    Message currentMessage = XPlanOeVideoCellUI.this.getCurrentMessage();
                    if (currentMessage != null) {
                        Context context = XPlanOeVideoCellUI.this.getItemView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0MZ2.LIZJ("message_card", context, currentMessage);
                        return;
                    }
                    return;
                }
                C574480MYh c574480MYh = XDownloadCheckDialog.Companion;
                ALambdaS189S1100000_13 aLambdaS189S1100000_13 = new ALambdaS189S1100000_13(XPlanOeVideoCellUI.this, eventName, 3);
                Context context2 = XPlanOeVideoCellUI.this.getItemView().getContext();
                c574480MYh.getClass();
                C574480MYh.LIZ(aLambdaS189S1100000_13, context2);
            }
        });
        this.contentCard = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e3w);
        this.contentCover = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e5s);
        this.mStoryPlayableImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.nl__res_0x7f0a5b6a);
        this.storyCoverImage = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.nl7);
        this.coverTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._3jn_res_0x7f0abfdf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.rl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecyclerViewGradualItemLayoutX) {
            this.mRecyclerViewGradualItemLayout = (RecyclerViewGradualItemLayoutX) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19fa, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public final void loadPoster(StoryVideoContent storyVideoContent, String str) {
        int size;
        UrlModel urlModelLJ = C0MGX.LJ(storyVideoContent.getDisplayPoster(str), storyVideoContent.getLocalPoster());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyVideo url size ");
        List<String> urlList = urlModelLJ.getUrlList();
        if (urlList != null) {
            size = urlList.size();
        } else {
            size = 0;
        }
        sb.append(size);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        List<String> urlList2 = urlModelLJ.getUrlList();
        if (urlList2 != null) {
            for (String str2 : urlList2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("storyVideo url is ");
                sb2.append(str2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.storyCoverImage);
        frescoLoadParams.setUrlModel(urlModelLJ);
        frescoLoadParams.setCallerId("OeVideoXPlan");
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((XPlanOeVideoState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((XPlanOeVideoState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    private final void bindCard(XPlanOeVideoState xPlanOeVideoState, int i, List<? extends Object> list) {
        LinearLayout linearLayout = this.contentCard;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        FrameLayout frameLayout = this.contentCover;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        resetCardData();
        getMState();
        onBindState(xPlanOeVideoState, i, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo.XPlanOeVideoState r5, int r6, java.util.List<? extends java.lang.Object> r7) {
        /*
            r4 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.onBindState(r5, r6, r7)
            com.bytedance.im.core.model.Message r0 = r5.getMsg()
            r4.setCurrentMessage(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanOeVideoContent r3 = r5.getContent()
            r4.currentContent = r3
            if (r3 != 0) goto L1d
            return
        L1d:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r0 = r3.getStoryVideoContent()
            if (r0 == 0) goto L30
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            r2 = 1
            if (r0 == 0) goto L3a
            boolean r0 = X.C1731290v2q.LJIILJJIL(r0)
            if (r0 != 0) goto L3a
        L30:
            r4.bindCard(r5, r6, r7)
        L33:
            java.lang.String r0 = r3.getOeState()
            r4.preVideoShareState = r0
            return
        L3a:
            java.lang.String r1 = r4.preVideoShareState
            java.lang.String r0 = "-1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L52
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            if (r0 == 0) goto L4d
            r4.setShowedAnim(r0)
        L4d:
            r2 = 0
        L4e:
            r4.bindVideo(r5, r6, r2, r7)
            goto L33
        L52:
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            if (r0 == 0) goto L5f
            boolean r0 = r4.getShowedAnim(r0)
            if (r0 != r2) goto L5f
            goto L4d
        L5f:
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            if (r0 == 0) goto L4e
            r4.setShowedAnim(r0)
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo.XPlanOeVideoCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo.XPlanOeVideoState, int, java.util.List):void");
    }

    private final void bindVideo(XPlanOeVideoState xPlanOeVideoState, int i, boolean z, List<? extends Object> list) {
        final StoryVideoContent storyVideoContent;
        onBindState(xPlanOeVideoState, i, list);
        if (z) {
            this.curPo = i;
            startAnimation();
        } else {
            LinearLayout linearLayout = this.contentCard;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            FrameLayout frameLayout = this.contentCover;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            measureContentSize(1.0f);
        }
        setCover(false);
        XPlanOeVideoContent xPlanOeVideoContent = this.currentContent;
        if (xPlanOeVideoContent != null && (storyVideoContent = xPlanOeVideoContent.getStoryVideoContent()) != null) {
            final EncryptUrlModel poster = storyVideoContent.getPoster();
            if (poster != null) {
                if (poster.hasUrlList("")) {
                    loadPoster(storyVideoContent, "");
                } else {
                    poster.fetchUrlList("", new InterfaceC558320LoJ() { // from class: X.0MIo
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            this.LIZ.loadPoster(storyVideoContent, "");
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Failed fetching url_list! oid = ");
                            sb.append(poster.getOid());
                            sb.append(", size = ");
                            sb.append("");
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                }
            }
            getMHolderContext().LIZLLL(this.contentClickListener);
        }
    }
}
