package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0FEA;
import X.C0MFH;
import X.C0MNZ;
import X.C1707880uR5;
import X.C1732790v5G;
import X.C1746200vQt;
import X.C1865790yXm;
import X.C2234501CQz;
import X.C558280LoF;
import X.C568660MBx;
import X.C571980MOr;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterStatus;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChapterShareCellUI extends AbsCellUI<ChapterShareState> {
    public IMMsgTextView chapterDetailTextView;
    public TextView chapterHeaderTextView;
    public LinearLayout chapterHeaderTextViewLl;
    public TextView chapterHeaderTextViewRight;
    public IMMsgTextView chapterTitleTextView;
    public SmartImageView coverView;
    public boolean hasReported;
    public TextView invalidAwemeTv;
    public View leftLine;
    public LinearLayout mediaContainer;
    public FrameLayout mediaCoverFl;
    public View myWallPaperMask;
    public View rightLine;
    public final String TAG = "ChapterShareVH";
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 332));
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 333));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void setOnClickListener() {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MOv
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Message message;
                Message message2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                if (C1373505Ja.LIZIZ(view, 500L) || this.a.getAdapterController() == null) {
                    return;
                }
                ChapterShareState mState = this.a.getMState();
                if (mState != null) {
                    message = mState.getMessage();
                } else {
                    message = null;
                }
                C1724700usD.LJIILJJIL(message);
                ChapterShareState mState2 = this.a.getMState();
                if (mState2 != null && (message2 = mState2.getMessage()) != null) {
                    AbstractC1714740uc9 messageModel = this.a.getMessageModel();
                    AdapterController<Message> adapterController = this.a.getAdapterController();
                    Intrinsics.checkNotNull(adapterController);
                    C572060MOz.LIZ(message2, sessionInfo, view, messageModel, CollectionsKt___CollectionsKt.toMutableList((Collection) adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)));
                }
            }
        });
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    public final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    private final void removeDmLikePanel() {
        LikePanelCellLogic likePanelCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
            likePanelCellLogic.forceHide();
        }
    }

    private final boolean isChapterAwemeValid() {
        Message message;
        ChapterShareState mState;
        Message message2;
        ChapterShareState mState2 = getMState();
        if (mState2 != null && (message = mState2.getMessage()) != null && CommonExtKt.LJIJJLI(message) && (mState = getMState()) != null && (message2 = mState.getMessage()) != null && C1732790v5G.LJIIIIZZ(message2)) {
            return true;
        }
        return false;
    }

    private final void updateWallpaperMask() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        boolean z = false;
        if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
            z = true;
        }
        if (enableWallpaperMask(z)) {
            View view = this.myWallPaperMask;
            if (view != null) {
                C1707880uR5.LJFF(view);
                return;
            }
            return;
        }
        View view2 = this.myWallPaperMask;
        if (view2 == null) {
            return;
        }
        C1707880uR5.LIZLLL(view2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        setOnClickListener();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        initViewRefs(parent);
    }

    private final void checkStatus(ChapterShareState chapterShareState) {
        Message message = chapterShareState.getMessage();
        Intrinsics.checkNotNull(message);
        if (!C0MNZ.LIZ(message)) {
            removeDmLikePanel();
        }
    }

    private final boolean enableWallpaperMask(boolean z) {
        String conversationId;
        Message message;
        if (!z) {
            ChapterShareState mState = getMState();
            if (mState != null && (message = mState.getMessage()) != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            if (!C558280LoF.LJFF(conversationId)) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final void updateLineColor(View view) {
        int i;
        if (C1865790yXm.LJIILJJIL()) {
            i = R.drawable.im_bg_ref_msg_line_night;
        } else {
            i = R.drawable.im_bg_ref_msg_line_opt;
        }
        if (view != null) {
            view.setBackgroundResource(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindMediaCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState r4) {
        /*
            r3 = this;
            com.bytedance.im.core.model.Message r0 = r4.getMessage()
            r2 = 0
            if (r0 == 0) goto L36
            boolean r1 = X.C1732790v5G.LJIIIIZZ(r0)
            r0 = 1
            if (r1 != r0) goto L36
        Le:
            r1 = 8
            if (r0 == 0) goto L27
            r3.bindCover(r4)
            android.widget.FrameLayout r0 = r3.mediaCoverFl
            if (r0 == 0) goto L1c
            r0.setVisibility(r2)
        L1c:
            android.widget.TextView r0 = r3.invalidAwemeTv
            if (r0 == 0) goto L23
            r0.setVisibility(r1)
        L23:
            r3.bindLeftRightLine(r4)
            return
        L27:
            android.widget.TextView r0 = r3.invalidAwemeTv
            if (r0 == 0) goto L2e
            r0.setVisibility(r2)
        L2e:
            android.widget.FrameLayout r0 = r3.mediaCoverFl
            if (r0 == 0) goto L23
            r0.setVisibility(r1)
            goto L23
        L36:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareCellUI.bindMediaCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState):void");
    }

    private final void setLocation(ChapterShareState chapterShareState) {
        int i;
        LinearLayout linearLayout = this.mediaContainer;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    Message message = chapterShareState.getMessage();
                    Intrinsics.checkNotNull(message);
                    if (message.isSelf()) {
                        i = 8388613;
                    } else {
                        i = 8388611;
                    }
                    layoutParams2.gravity = i;
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        }
    }

    private final void bindContentText(ChapterShareState chapterShareState) {
        ChapterShareContent content = chapterShareState.getContent();
        if (content != null) {
            TextView textView = this.chapterHeaderTextView;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("分享 @");
                sb.append(content.getAuthorNickName());
                textView.setText(StringBuilderCache.release(sb));
            }
            TextView textView2 = this.chapterHeaderTextViewRight;
            if (textView2 != null) {
                textView2.setText(" 的视频章节:");
            }
        }
        IMMsgTextView iMMsgTextView = this.chapterTitleTextView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setText(getTitleText(chapterShareState));
        }
        String detailText = getDetailText(chapterShareState);
        if (isChapterAwemeValid() && detailText != null && detailText.length() != 0) {
            IMMsgTextView iMMsgTextView2 = this.chapterDetailTextView;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.setText(detailText);
            }
            IMMsgTextView iMMsgTextView3 = this.chapterDetailTextView;
            if (iMMsgTextView3 != null) {
                C1707880uR5.LJFF(iMMsgTextView3);
            }
        } else {
            IMMsgTextView iMMsgTextView4 = this.chapterDetailTextView;
            if (iMMsgTextView4 != null) {
                C1707880uR5.LIZLLL(iMMsgTextView4);
            }
        }
        updateContentTextColor(chapterShareState.getMessage());
    }

    private final void bindLeftRightLine(ChapterShareState chapterShareState) {
        int iLJII;
        Message message = chapterShareState.getMessage();
        Intrinsics.checkNotNull(message);
        if (message.isSelf()) {
            View view = this.rightLine;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.leftLine;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else {
            View view3 = this.rightLine;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.leftLine;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        updateLineColor(this.leftLine);
        updateLineColor(this.rightLine);
        if (C0MNZ.LIZ(chapterShareState.getMessage())) {
            iLJII = DuxUnitExtensionKt.LJII(122.0f);
        } else {
            iLJII = DuxUnitExtensionKt.LJII(24.0f);
        }
        View view5 = this.leftLine;
        ViewGroup.LayoutParams layoutParams = null;
        if (view5 != null) {
            ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = iLJII;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams2);
        }
        View view6 = this.rightLine;
        if (view6 != null) {
            ViewGroup.LayoutParams layoutParams3 = view6.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = iLJII;
                layoutParams = layoutParams3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0048 A[PHI: r0
      0x0048: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v8 java.lang.String) binds: [B:23:0x0045, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getDetailText(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent r0 = r5.getContent()
            r3 = 0
            if (r0 == 0) goto L1a
            java.lang.Integer r2 = r0.getChapterStatus()
            com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterStatus r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterStatus.UPDATE_VALID
            int r1 = r0.getValue()
            if (r2 == 0) goto L1a
            int r0 = r2.intValue()
            if (r0 != r1) goto L1a
            r3 = 1
        L1a:
            java.lang.String r2 = ""
            if (r3 == 0) goto L35
            com.bytedance.im.core.model.Message r0 = r5.getMessage()
            if (r0 == 0) goto L34
            java.util.Map r1 = r0.getLocalExt()
            if (r1 == 0) goto L34
            java.lang.String r0 = "chapter_update_detail"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L48
        L34:
            return r2
        L35:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent r0 = r5.getContent()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterInfo r0 = r0.getChapterInfo()
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.getDetail()
            if (r0 != 0) goto L48
            return r2
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareCellUI.getDetailText(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState):java.lang.String");
    }

    private final void initViewRefs(View view) {
        this.chapterHeaderTextViewLl = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dde);
        this.chapterHeaderTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ddc);
        this.chapterHeaderTextViewRight = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ddf);
        this.chapterTitleTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ded);
        this.chapterDetailTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dc__res_0x7f0a1a56);
        this.invalidAwemeTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6d);
        this.mediaCoverFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_t);
        this.mediaContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qnc);
        this.leftLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qn__res_0x7f0a6e96);
        this.rightLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qn__res_0x7f0a6e97);
        this.coverView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        this.myWallPaperMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.deh);
    }

    private final void bindCover(ChapterShareState chapterShareState) {
        UrlModel coverUrl;
        List<C1746200vQt> listLJIIJJI;
        GenericDraweeHierarchy hierarchy;
        if (this.coverView == null) {
            return;
        }
        ChapterShareContent content = chapterShareState.getContent();
        C1746200vQt c1746200vQt = null;
        if (content != null && (coverUrl = content.getCoverUrl()) != null) {
            SmartImageView smartImageView = this.coverView;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            SmartImageView smartImageView2 = this.coverView;
            if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            SmartImageView smartImageView3 = this.coverView;
            if (smartImageView3 != null) {
                ViewGroup.LayoutParams layoutParams = smartImageView3.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = DuxUnitExtensionKt.LJII(91.5f);
                    layoutParams.height = DuxUnitExtensionKt.LJII(122.0f);
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams);
            }
            C571980MOr splitData = chapterShareState.getSplitData();
            if (splitData != null && (listLJIIJJI = splitData.LJIIJJI()) != null) {
                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
            }
            if (c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.coverView, null, null, new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040)), false);
                return;
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.coverView);
            frescoLoadParams.setUrlModel(coverUrl);
            frescoLoadParams.setCallerId("cause_ChapterShareViewHolder");
            SmartImageView smartImageView4 = this.coverView;
            Intrinsics.checkNotNull(smartImageView4);
            frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView4.getContext(), R.color.__res_0x7f060040));
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    private final String getTitleText(ChapterShareState chapterShareState) {
        String desc;
        String str;
        String desc2 = "";
        if (chapterShareState.getMessage() == null || chapterShareState.getContent() == null) {
            return "";
        }
        if (!C1732790v5G.LJIIIIZZ(chapterShareState.getMessage())) {
            return C0FEA.LIZ(R.string.__res_0x7f114452);
        }
        Integer chapterStatus = chapterShareState.getContent().getChapterStatus();
        int value = ChapterStatus.NO_SEE.getValue();
        if (chapterStatus != null && chapterStatus.intValue() == value) {
            return C0FEA.LIZ(R.string.__res_0x7f114450);
        }
        int value2 = ChapterStatus.UPDATE_INVALID.getValue();
        if (chapterStatus != null && chapterStatus.intValue() == value2) {
            return C0FEA.LIZ(R.string.__res_0x7f114451);
        }
        int value3 = ChapterStatus.UPDATE_VALID.getValue();
        int startTime = 0;
        if (chapterStatus != null && chapterStatus.intValue() == value3) {
            Map<String, String> localExt = chapterShareState.getMessage().getLocalExt();
            if (localExt != null && (str = localExt.get("chapter_update_title")) != null) {
                desc2 = str;
            } else {
                ChapterInfo chapterInfo = chapterShareState.getContent().getChapterInfo();
                if (chapterInfo != null) {
                    desc2 = chapterInfo.getDesc();
                }
            }
            ChapterInfo chapterInfo2 = chapterShareState.getContent().getChapterInfo();
            if (chapterInfo2 != null) {
                startTime = chapterInfo2.getStartTime();
            }
            String strLIZ = C568660MBx.LIZ(C568660MBx.LJ(startTime));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append((char) 183);
            sb.append(desc2);
            return StringBuilderCache.release(sb);
        }
        ChapterInfo chapterInfo3 = chapterShareState.getContent().getChapterInfo();
        if (chapterInfo3 != null) {
            startTime = chapterInfo3.getStartTime();
        }
        String strLIZ2 = C568660MBx.LIZ(C568660MBx.LJ(startTime));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZ2);
        sb2.append((char) 183);
        ChapterInfo chapterInfo4 = chapterShareState.getContent().getChapterInfo();
        if (chapterInfo4 != null) {
            desc = chapterInfo4.getDesc();
        } else {
            desc = null;
        }
        sb2.append(desc);
        return StringBuilderCache.release(sb2);
    }

    private final void updateContentTextColor(Message message) {
        int i;
        int i2;
        if (message == null) {
            return;
        }
        if (message.isSelf()) {
            i = R.color.__res_0x7f060095;
        } else {
            i = R.color.TextPrimary;
        }
        TextView textView = this.chapterHeaderTextView;
        if (textView != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(ImResUtilKt.getColor(context, i));
        }
        TextView textView2 = this.chapterHeaderTextViewRight;
        if (textView2 != null) {
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(ImResUtilKt.getColor(context2, i));
        }
        TextView textView3 = this.chapterHeaderTextView;
        if (textView3 != null) {
            ViewExtensionFunctionsKt.setBold(textView3, true, false);
        }
        TextView textView4 = this.chapterHeaderTextViewRight;
        if (textView4 != null) {
            ViewExtensionFunctionsKt.setBold(textView4, true, false);
        }
        if (isChapterAwemeValid()) {
            if (message.isSelf()) {
                i2 = R.color.__res_0x7f060096;
            } else {
                i2 = R.color.TextSecondary;
            }
        } else if (message.isSelf()) {
            i2 = R.color.__res_0x7f060097;
        } else {
            i2 = R.color.__res_0x7f060198;
        }
        IMMsgTextView iMMsgTextView = this.chapterTitleTextView;
        if (iMMsgTextView != null) {
            Context context3 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iMMsgTextView.setTextColor(ImResUtilKt.getColor(context3, i2));
        }
        IMMsgTextView iMMsgTextView2 = this.chapterDetailTextView;
        if (iMMsgTextView2 != null) {
            Context context4 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iMMsgTextView2.setTextColor(ImResUtilKt.getColor(context4, i2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void mobContentShow(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState r7) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareCellUI.mobContentShow(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19af, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ChapterShareState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ChapterShareState state, int i, List<? extends Object> payloads) {
        Integer numValueOf;
        Message message;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getMessage() == null) {
            return;
        }
        ChapterShareContent content = state.getContent();
        Integer chapterStatus = null;
        if (content != null) {
            ChapterShareState mState = getMState();
            if (mState != null && (message = mState.getMessage()) != null) {
                numValueOf = Integer.valueOf(CommonExtKt.LJIIIIZZ(message));
            } else {
                numValueOf = null;
            }
            content.setChapterStatus(numValueOf);
        }
        updateWallpaperMask();
        bindContentText(state);
        bindMediaCover(state);
        setLocation(state);
        checkStatus(state);
        mobContentShow(state);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new onbind: content_status=");
        ChapterShareContent content2 = state.getContent();
        if (content2 != null) {
            chapterStatus = content2.getChapterStatus();
        }
        sb.append(chapterStatus);
        sb.append(" curMessage is");
        sb.append(state.getMessage());
        sb.append('}');
        Logger.d(str, StringBuilderCache.release(sb));
    }
}
