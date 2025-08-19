package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C0MFH;
import X.C0MXR;
import X.C1707880uR5;
import X.C1710880uVv;
import X.C1724700usD;
import X.C1732530v4q;
import X.C1746200vQt;
import X.C1754270vdu;
import X.C2234501CQz;
import X.C575930Mbc;
import X.InterfaceC1702770uIq;
import X.InterfaceC1718840uil;
import X.InterfaceC1732500v4n;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayout;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CoverCellUI extends AbsCellUI<CoverState> implements InterfaceC1732500v4n, InterfaceC1702770uIq {
    public DmtTextView diggInfoText;
    public View diggInfoView;
    public ViewStub diggStub;
    public boolean hasReportShow;
    public ImageView mContentPhotoIv;
    public SmartImageView mCoverIv;
    public DmtTextView mHotSpotTopView;
    public View mPlayButton;
    public Drawable newPlaceHolder;
    public final Observer<IMUser> userLiveDataObserver = new AObjectS171S0100000_34(this, 73);

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._4dw_res_0x7f0ac545;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // X.InterfaceC1702770uIq
    public Map<String, String> mobExt() {
        return null;
    }

    @Override // X.InterfaceC1732500v4n
    public View getValidContent() {
        return getMMyView();
    }

    public final void logChatShareVideoShow() {
        this.hasReportShow = true;
        NoticeSessionUtilsKt.LIZJ("logChatShareVideoShow", new ALambdaS865S0100000_34(this, 491), true);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C575930Mbc.LJFF(getSessionInfo(), getMMyView(), this.userLiveDataObserver);
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(CoverCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        CoverCellLogic coverCellLogic;
        String conversationId;
        int msgType;
        BaseContent baseContent;
        C0MXR<?> c0mxr;
        Message message;
        super.onAttachedToWindow();
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo != null && (conversationId = sessionInfo.getConversationId()) != null) {
            InterfaceC1718840uil bullet = PlatformAbility.LIZIZ.getBullet();
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            int type = -1;
            if (cellInteractLIZ != null && (c0mxr = cellInteractLIZ.b) != null && (message = c0mxr.LIZ) != null) {
                msgType = message.getMsgType();
            } else {
                msgType = -1;
            }
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            C0MXR<?> c0mxr2 = null;
            if (cellInteractLIZ2 != null) {
                c0mxr2 = cellInteractLIZ2.b;
            }
            if ((c0mxr2 instanceof SplitDataEx) && c0mxr2 != null && (baseContent = (BaseContent) c0mxr2.LIZIZ) != null) {
                type = baseContent.getType();
            }
            bullet.LIZLLL(msgType, type, conversationId);
        }
        CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
        if (cellInteractLIZ3 != null && (coverCellLogic = (CoverCellLogic) cellInteractLIZ3.LJIJI(CoverCellLogic.class)) != null) {
            coverCellLogic.reportAwemeState();
        }
        this.hasReportShow = false;
        C575930Mbc.LJ(getSessionInfo(), getMMyView(), this.userLiveDataObserver, new ALambdaS865S0100000_34(this, 492));
    }

    private final Drawable getNewPlaceHolder(Context context) {
        if (ABIMExperienceOptPart1.LJFF()) {
            Drawable drawable = this.newPlaceHolder;
            if (drawable == null) {
                Drawable drawableLJIIZILJ = ABIMExperienceOptPart1.LJIIZILJ(context);
                this.newPlaceHolder = drawableLJIIZILJ;
                return drawableLJIIZILJ;
            }
            return drawable;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.e33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mCoverIv = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mHotSpotTopView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._4oo_res_0x7f0ac6f7);
        this.mContentPhotoIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.e5d);
        this.mPlayButton = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.na__res_0x7f0a59ae);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k6l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.diggStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d16cf, itemView, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ);
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16cf, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CoverState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(CoverState state, int i, List<? extends Object> payloads) {
        int iIntValue;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        C1707880uR5.LJFF(getMMyView());
        if (state.getHotSpotTag() != null) {
            DmtTextView dmtTextView = this.mHotSpotTopView;
            if (dmtTextView != null) {
                dmtTextView.setText(state.getHotSpotTag());
            }
            DmtTextView dmtTextView2 = this.mHotSpotTopView;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView3 = this.mHotSpotTopView;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
        }
        DmtTextView dmtTextView4 = null;
        if (ABIMExperienceOptPart1.LJFF()) {
            SmartImageView smartImageView = this.mCoverIv;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverIv");
                smartImageView = null;
            }
            GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
            if (hierarchy != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(ABIMExperienceOptPart1.LJIIL());
                hierarchy.setRoundingParams(roundingParams);
            }
            RecyclerViewGradualItemLayout recyclerViewGradualItemLayout = (RecyclerViewGradualItemLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.rl5);
            if (recyclerViewGradualItemLayout != null) {
                recyclerViewGradualItemLayout.setRoundRadius(ABIMExperienceOptPart1.LJIIL());
                Drawable foreground = recyclerViewGradualItemLayout.getForeground();
                if (foreground != null) {
                    drawableMutate = foreground.mutate();
                } else {
                    drawableMutate = null;
                }
                if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                    gradientDrawable.setCornerRadius(ABIMExperienceOptPart1.LJIIL());
                    recyclerViewGradualItemLayout.setForeground(gradientDrawable);
                }
            }
        }
        Drawable newPlaceHolder = getNewPlaceHolder(getMHolderContext().getContext());
        if (newPlaceHolder == null) {
            Context context = getMHolderContext().getContext();
            Integer placeHolderDrawable = state.getPlaceHolderDrawable();
            if (placeHolderDrawable != null) {
                iIntValue = placeHolderDrawable.intValue();
            } else {
                iIntValue = 0;
            }
            newPlaceHolder = ContextCompat.getDrawable(context, iIntValue);
        }
        if (state.getPreloadData() != null) {
            SmartImageView smartImageView2 = this.mCoverIv;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverIv");
                smartImageView2 = null;
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView2);
            frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
            frescoLoadParams.setCallerId("share_aweme_cover");
            C1746200vQt preloadData = state.getPreloadData();
            SmartImageView smartImageView3 = this.mCoverIv;
            if (smartImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverIv");
                smartImageView3 = null;
            }
            ImFrescoHelper.LJIIIZ(preloadData, smartImageView3, frescoLoadParams, null, newPlaceHolder, false);
        } else if (state.getUrlModel() != null) {
            SmartImageView smartImageView4 = this.mCoverIv;
            if (smartImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverIv");
                smartImageView4 = null;
            }
            FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(smartImageView4);
            frescoLoadParams2.LJFF = C1732530v4q.LIZIZ;
            frescoLoadParams2.LJI = C1732530v4q.LIZ;
            frescoLoadParams2.setUrlModel(state.getUrlModel());
            frescoLoadParams2.setCallerId("share_aweme_cover");
            frescoLoadParams2.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            frescoLoadParams2.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
            try {
                frescoLoadParams2.LJJIIJ = newPlaceHolder;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.CoverCellUI", "obista1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams2);
        } else {
            if (((Boolean) ShareAwemeCoverResetFix.LIZ.getValue()).booleanValue()) {
                SmartImageView smartImageView5 = this.mCoverIv;
                if (smartImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverIv");
                    smartImageView5 = null;
                }
                smartImageView5.setImageURI("");
            }
            SmartImageView smartImageView6 = this.mCoverIv;
            if (smartImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverIv");
                smartImageView6 = null;
            }
            smartImageView6.setBackground(newPlaceHolder);
        }
        View view = this.mPlayButton;
        if (view != null) {
            view.setVisibility(state.getPlayIconVisibility());
        }
        if (state.getPictureIconVisibility() == 0 && state.getPictureIconDrawable() != null) {
            ImageView imageView = this.mContentPhotoIv;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.mContentPhotoIv;
            if (imageView2 != null) {
                imageView2.setImageResource(state.getPictureIconDrawable().intValue());
            }
        } else {
            ImageView imageView3 = this.mContentPhotoIv;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        if (state.getDiggText() != null) {
            if (this.diggInfoView == null) {
                ViewStub viewStub = this.diggStub;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diggStub");
                    viewStub = null;
                }
                this.diggInfoView = viewStub.inflate();
            }
            if (this.diggInfoText == null) {
                View view2 = this.diggInfoView;
                if (view2 != null) {
                    dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f6m);
                }
                this.diggInfoText = dmtTextView4;
            }
            DmtTextView dmtTextView5 = this.diggInfoText;
            if (dmtTextView5 != null) {
                dmtTextView5.setText(state.getDiggText());
            }
            View view3 = this.diggInfoView;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View view4 = this.diggInfoView;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        C0MFH clickListener = state.getClickListener();
        if (clickListener != null) {
            getMHolderContext().LIZLLL(clickListener);
        }
    }

    @Override // X.InterfaceC1702770uIq
    public void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        String string;
        Integer typeForMob;
        Intrinsics.checkNotNullParameter(msg, "msg");
        CoverState mState = getMState();
        if (mState == null || (typeForMob = mState.getTypeForMob()) == null || (string = typeForMob.toString()) == null) {
            string = "";
        }
        C1724700usD.LJIIIIZZ("8", string, String.valueOf(i), String.valueOf(i2));
    }
}
