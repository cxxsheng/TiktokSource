package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.location;

import X.C05I4;
import X.C0MFH;
import X.C0MIR;
import X.C0MZ8;
import X.C1435805cv;
import X.C1746200vQt;
import X.C1754270vdu;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.location.NewLocationCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.location.NewLocationState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewLocationCellUI extends AbsCellUI<NewLocationState> implements InterfaceC1702450uIK {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final C0MIR contentClickListener = new C0MFH() { // from class: X.0MIR
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            ShareLocationContent content;
            Message msg;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            NewLocationState mState = this.a.getMState();
            if (mState != null && (content = mState.getContent()) != null) {
                NewLocationCellUI newLocationCellUI = this.a;
                NewLocationState mState2 = newLocationCellUI.getMState();
                if (mState2 != null) {
                    msg = mState2.getMsg();
                } else {
                    msg = null;
                }
                C1724700usD.LJIILJJIL(msg);
                PlatformAbility.LIZIZ.getLocation().LIZ(newLocationCellUI.getMHolderContext().getContext(), content, null);
            }
        }
    };
    public ConstraintLayout contentView;
    public RemoteImageView coverView;
    public DmtTextView descView;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.content_layout, false, false, 6);
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        int realMaxWidth;
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.lcg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.coverView = remoteImageView;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverView");
            remoteImageView = null;
        }
        if (IMExperienceOpt.LIZ(8)) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLJI = ZoomUtils.LJI(context, ReportExperiment.MASK_REPORT);
            View contentView = getMHolderContext().getContentView();
            if ((contentView instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) contentView) != null) {
                realMaxWidth = fixWidthFrameLayout.getRealMaxWidth();
            } else {
                realMaxWidth = UserPublishActiveness.INVALID_VALUE;
            }
            int iMin = Math.min(iLJI, realMaxWidth);
            ConstraintLayout constraintLayout = this.contentView;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                constraintLayout = null;
            }
            constraintLayout.setMaxWidth(iMin);
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iMin;
            }
            ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
            if (layoutParams2 != null) {
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams2.height = ZoomUtils.LJI(context2, 135);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.lci);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.titleView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.lch);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.descView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (ABIMExperienceOptPart1.LJFF()) {
            RemoteImageView remoteImageView3 = this.coverView;
            if (remoteImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverView");
            } else {
                remoteImageView2 = remoteImageView3;
            }
            GenericDraweeHierarchy hierarchy = remoteImageView2.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19ba, itemView, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewLIZIZ;
        this.contentView = constraintLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            return null;
        }
        return constraintLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((NewLocationState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(NewLocationState state, int i, List<? extends Object> payloads) {
        UrlModel resourceUrl;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ShareLocationContent content = state.getContent();
        DmtTextView dmtTextView = null;
        if (content != null) {
            DmtTextView dmtTextView2 = this.titleView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(content.getPoiName());
            DmtTextView dmtTextView3 = this.descView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView3 = null;
            }
            dmtTextView3.setText(content.getPoiAddress());
            C1746200vQt preloadData = state.getPreloadData();
            if (preloadData != null) {
                RemoteImageView remoteImageView = this.coverView;
                if (remoteImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverView");
                    remoteImageView = null;
                }
                ImFrescoHelper.LJIIIZ(preloadData, remoteImageView, null, null, null, false);
            } else {
                String localPathFromExt = ShareLocationContent.Companion.getLocalPathFromExt(state.getMsg());
                ShareLocationContent.CoverInfo coverInfo = content.getCoverInfo();
                if (coverInfo != null) {
                    resourceUrl = coverInfo.getResourceUrl();
                } else {
                    resourceUrl = null;
                }
                if (localPathFromExt != null && localPathFromExt.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(localPathFromExt);
                    String string = Uri.parse(StringBuilderCache.release(sb)).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    RemoteImageView remoteImageView2 = this.coverView;
                    if (remoteImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                        remoteImageView2 = null;
                    }
                    C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView2);
                    c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf.LIZ("cause_NewLocationCellHolder1");
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LIZLLL = string;
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                } else if (resourceUrl == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("res:///");
                    sb2.append(R.drawable.im_poi_error_img);
                    Uri uri = Uri.parse(StringBuilderCache.release(sb2));
                    RemoteImageView remoteImageView3 = this.coverView;
                    if (remoteImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                        remoteImageView3 = null;
                    }
                    remoteImageView3.setImageURI(uri);
                } else {
                    RemoteImageView remoteImageView4 = this.coverView;
                    if (remoteImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                        remoteImageView4 = null;
                    }
                    C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView4);
                    c555440Ljf2.LIZ.setUrlModel(resourceUrl);
                    c555440Ljf2.LIZ("cause_NewLocationCellHolder2");
                    c555440Ljf2.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                }
            }
            getMHolderContext().LIZLLL(this.contentClickListener);
        }
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            ConstraintLayout constraintLayout = this.contentView;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                constraintLayout = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("位置");
            DmtTextView dmtTextView4 = this.titleView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView4 = null;
            }
            sb3.append((Object) dmtTextView4.getText());
            DmtTextView dmtTextView5 = this.descView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
            } else {
                dmtTextView = dmtTextView5;
            }
            sb3.append((Object) dmtTextView.getText());
            C1435805cv.LIZIZ(constraintLayout, StringBuilderCache.release(sb3));
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }
}
