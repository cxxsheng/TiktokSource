package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply;

import X.C05I4;
import X.C0MFH;
import X.C0MZL;
import X.C1746200vQt;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C2234501CQz;
import X.InterfaceC1710670uVa;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionTipsCellLogic;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaRefCellUI extends AbsCellUI<MediaRefState> {
    public FrameLayout contentView;
    public DuxTextView invalidHIntView;
    public SmartImageView mediaCoverView;
    public View playIconView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.j_s;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    private final void modifyCardLayoutParams() {
        SmartImageView smartImageView = this.mediaCoverView;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            smartImageView = null;
        }
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        if (layoutParams != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = DuxUnitExtensionKt.LIZJ(context, 122);
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.width = (int) DuxUnitExtensionKt.LIZIZ(context2, 91.5f);
        }
        SmartImageView smartImageView3 = this.mediaCoverView;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
        } else {
            smartImageView2 = smartImageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
    }

    private final void updateGravity(MediaRefState mediaRefState) {
        FrameLayout frameLayout = this.contentView;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            frameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            if (Intrinsics.areEqual(mediaRefState.isSender(), Boolean.TRUE)) {
                ((LinearLayout.LayoutParams) layoutParams).gravity = 8388613;
            } else {
                ((LinearLayout.LayoutParams) layoutParams).gravity = 8388611;
            }
        }
        FrameLayout frameLayout3 = this.contentView;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            frameLayout2 = frameLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mediaCoverView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.nbj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.playIconView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._2fd_res_0x7f0ab8e2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.invalidHIntView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        modifyCardLayoutParams();
    }

    private final void updateCoverImage(MediaRefState mediaRefState) {
        UrlModel urlModel;
        UrlModel urlModel2;
        UrlModel urlModel3;
        int iIntValue;
        int iIntValue2;
        SmartImageView smartImageView = this.mediaCoverView;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            smartImageView = null;
        }
        C1746200vQt preloadPicData = mediaRefState.getPreloadPicData();
        int iIntValue3 = 0;
        if (preloadPicData != null) {
            if (!Intrinsics.areEqual(smartImageView.getTag(), preloadPicData.LIZ)) {
                smartImageView.setTag(preloadPicData.LIZ);
                SmartImageView smartImageView3 = this.mediaCoverView;
                if (smartImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
                    smartImageView3 = null;
                }
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView3);
                frescoLoadParams.setCallerId("cause_MediaRefCellHolder1");
                frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMHolderContext().getContext(), R.color.__res_0x7f060040));
                frescoLoadParams.setAutoPlayAnimations(true);
                SmartImageView smartImageView4 = this.mediaCoverView;
                if (smartImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
                    smartImageView4 = null;
                }
                GenericDraweeHierarchy hierarchy = smartImageView4.getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
                Pair<Integer, Integer> contentSize = mediaRefState.getContentSize();
                if (contentSize != null) {
                    iIntValue2 = contentSize.getFirst().intValue();
                } else {
                    iIntValue2 = 0;
                }
                Pair<Integer, Integer> contentSize2 = mediaRefState.getContentSize();
                if (contentSize2 != null) {
                    iIntValue3 = contentSize2.getSecond().intValue();
                }
                if (iIntValue2 > 0 && iIntValue3 > 0) {
                    SmartImageView smartImageView5 = this.mediaCoverView;
                    if (smartImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
                        smartImageView5 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = smartImageView5.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = iIntValue2;
                        layoutParams.height = iIntValue3;
                    }
                    SmartImageView smartImageView6 = this.mediaCoverView;
                    if (smartImageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
                    } else {
                        smartImageView2 = smartImageView6;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
                }
                ImFrescoHelper.LJIIIZ(preloadPicData, smartImageView, frescoLoadParams, null, null, false);
                return;
            }
            return;
        }
        SmartImageView smartImageView7 = this.mediaCoverView;
        if (smartImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            smartImageView7 = null;
        }
        Object tag = smartImageView7.getTag();
        C0MZL coverUrlModel = mediaRefState.getCoverUrlModel();
        if (coverUrlModel != null) {
            urlModel = coverUrlModel.LIZ;
        } else {
            urlModel = null;
        }
        if (Intrinsics.areEqual(tag, urlModel)) {
            return;
        }
        SmartImageView smartImageView8 = this.mediaCoverView;
        if (smartImageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            smartImageView8 = null;
        }
        C0MZL coverUrlModel2 = mediaRefState.getCoverUrlModel();
        if (coverUrlModel2 != null) {
            urlModel2 = coverUrlModel2.LIZ;
        } else {
            urlModel2 = null;
        }
        smartImageView8.setTag(urlModel2);
        SmartImageView smartImageView9 = this.mediaCoverView;
        if (smartImageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            smartImageView9 = null;
        }
        FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(smartImageView9);
        C0MZL coverUrlModel3 = mediaRefState.getCoverUrlModel();
        if (coverUrlModel3 != null) {
            urlModel3 = coverUrlModel3.LIZ;
        } else {
            urlModel3 = null;
        }
        frescoLoadParams2.setUrlModel(urlModel3);
        frescoLoadParams2.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams2.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams2.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMHolderContext().getContext(), R.color.__res_0x7f060040));
        frescoLoadParams2.setAutoPlayAnimations(true);
        frescoLoadParams2.setCallerId("cause_MediaRefCellHolder2");
        SmartImageView smartImageView10 = this.mediaCoverView;
        if (smartImageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            smartImageView10 = null;
        }
        GenericDraweeHierarchy hierarchy2 = smartImageView10.getHierarchy();
        if (hierarchy2 != null) {
            hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        Pair<Integer, Integer> contentSize3 = mediaRefState.getContentSize();
        if (contentSize3 != null) {
            iIntValue = contentSize3.getFirst().intValue();
        } else {
            iIntValue = 0;
        }
        Pair<Integer, Integer> contentSize4 = mediaRefState.getContentSize();
        if (contentSize4 != null) {
            iIntValue3 = contentSize4.getSecond().intValue();
        }
        if (iIntValue > 0 && iIntValue3 > 0) {
            SmartImageView smartImageView11 = this.mediaCoverView;
            if (smartImageView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
                smartImageView11 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = smartImageView11.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = iIntValue;
                layoutParams2.height = iIntValue3;
            }
            SmartImageView smartImageView12 = this.mediaCoverView;
            if (smartImageView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            } else {
                smartImageView2 = smartImageView12;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
        }
        ImFrescoHelper.loadFresco(frescoLoadParams2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1722, itemView, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewLIZIZ;
        this.contentView = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            return null;
        }
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MediaRefState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(MediaRefState state, int i, List<? extends Object> payloads) {
        boolean z;
        CellInteract cellInteractLIZ;
        LikePanelCellLogic likePanelCellLogic;
        View contentView;
        InterfaceC1710670uVa interfaceC1710670uVa;
        View cellView;
        TextView textView;
        AbsCellUI absCellUI;
        Object next;
        MentionTipsCellLogic mentionTipsCellLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        updateGravity(state);
        View view = null;
        if (state.getTips() != null) {
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null && (mentionTipsCellLogic = (MentionTipsCellLogic) cellInteractLIZ2.LJIJI(MentionTipsCellLogic.class)) != null) {
                mentionTipsCellLogic.bindExtraMentionTips(state.getTips(), 11.0f);
            }
            List<InterfaceC1710670uVa<? extends C05I4>> listLJ = getMHolderContext().LJ();
            if (listLJ != null) {
                Iterator<T> it = listLJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof MentionCellUI) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                interfaceC1710670uVa = (InterfaceC1710670uVa) next;
            } else {
                interfaceC1710670uVa = null;
            }
            if ((interfaceC1710670uVa instanceof MentionCellUI) && (absCellUI = (AbsCellUI) interfaceC1710670uVa) != null) {
                cellView = absCellUI.getCellView();
            } else {
                cellView = null;
            }
            if (cellView instanceof DuxTextView) {
                textView = (TextView) cellView;
            } else {
                textView = null;
            }
            EmojiViewHelper.checkEmoji(textView);
        }
        String invalidHint = state.getInvalidHint();
        if (invalidHint != null && C1748690vUu.LIZ(invalidHint)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DuxTextView duxTextView = this.invalidHIntView;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invalidHIntView");
                duxTextView = null;
            }
            ViewExtensionKt.LJI(duxTextView);
            DuxTextView duxTextView2 = this.invalidHIntView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invalidHIntView");
                duxTextView2 = null;
            }
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMHolderContext().getContext(), R.color.__res_0x7f060198));
            DuxTextView duxTextView3 = this.invalidHIntView;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invalidHIntView");
                duxTextView3 = null;
            }
            duxTextView3.setText(state.getInvalidHint());
            View view2 = this.playIconView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playIconView");
                view2 = null;
            }
            ViewExtensionKt.LJFF(view2);
            SmartImageView smartImageView = this.mediaCoverView;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
            } else {
                view = smartImageView;
            }
            ViewExtensionKt.LJFF(view);
        } else {
            DuxTextView duxTextView4 = this.invalidHIntView;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invalidHIntView");
                duxTextView4 = null;
            }
            ViewExtensionKt.LJFF(duxTextView4);
            SmartImageView smartImageView2 = this.mediaCoverView;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCoverView");
                smartImageView2 = null;
            }
            ViewExtensionKt.LJI(smartImageView2);
            C0MZL coverUrlModel = state.getCoverUrlModel();
            if (coverUrlModel != null && coverUrlModel.LIZJ) {
                View view3 = this.playIconView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playIconView");
                } else {
                    view = view3;
                }
                ViewExtensionKt.LJFF(view);
            } else {
                View view4 = this.playIconView;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playIconView");
                } else {
                    view = view4;
                }
                ViewExtensionKt.LJI(view);
            }
            updateCoverImage(state);
        }
        if (state.getContentIsEnable() != null && (contentView = getMHolderContext().getContentView()) != null) {
            contentView.setEnabled(state.getContentIsEnable().booleanValue());
        }
        if (Intrinsics.areEqual(state.getRemoveLikePanel(), Boolean.TRUE) && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
            likePanelCellLogic.forceHide();
        }
        C0MFH clickListener = state.getClickListener();
        if (clickListener != null) {
            getMHolderContext().LIZLLL(clickListener);
        }
    }
}
