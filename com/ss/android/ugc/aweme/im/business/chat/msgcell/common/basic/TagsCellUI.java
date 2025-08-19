package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1702300uI5;
import X.C1707880uR5;
import X.C1724410urk;
import X.C1724430urm;
import Y.ACListenerS21S0200000_8;
import Y.ACListenerS43S0100000_6;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagCommonModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagsCellUI extends StubCellUI<TagsState> {
    public DmtTextView mActiveInGroupTv;
    public ViewGroup mClubCl;
    public RemoteImageView mClubIconIv;
    public TextView mClubLevelTv;
    public DmtTextView mHighValueTv;
    public DmtTextView mIdentityInGroupTv;
    public RemoteImageView mLiveEcomSubscribeIv;
    public RemoteImageView mNewClubIv;
    public TextView mRoleTagTv;
    public LinearLayout mTagsLl;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_1_res_0x7f0a4caa;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d16cc;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1702300uI5.LIZ(new Runnable() { // from class: X.0Mjy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TagsCellLogic tagsCellLogic;
                CellInteract cellInteractLIZ = this.a.getMHolderContext().LIZ();
                if (cellInteractLIZ != null && (tagsCellLogic = (TagsCellLogic) cellInteractLIZ.LJIJI(TagsCellLogic.class)) != null) {
                    tagsCellLogic.logGroupFansLabelShow();
                }
            }
        }, "TagsCellHolder_onAttachedToWindow");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.mRoleTagTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.wex);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void inflateViewStub() {
        /*
            r3 = this;
            android.widget.LinearLayout r0 = r3.mTagsLl
            if (r0 != 0) goto L8d
            android.view.View r1 = r3.getMMyView()
            r0 = 2131381424(0x7f0a4cb0, float:1.8383165E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            r0 = 0
            if (r1 == 0) goto L9c
            android.view.View r2 = r1.inflate()
            if (r2 == 0) goto L9d
            r1 = 2131405104(0x7f0aa930, float:1.8431194E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
        L23:
            r3.mTagsLl = r1
            if (r2 == 0) goto L9a
            r1 = 2131369458(0x7f0a1df2, float:1.8358895E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L30:
            r3.mClubCl = r1
            if (r2 == 0) goto L98
            r1 = 2131381019(0x7f0a4b1b, float:1.8382343E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
        L3d:
            r3.mIdentityInGroupTv = r1
            if (r2 == 0) goto L96
            r1 = 2131362746(0x7f0a03ba, float:1.8345281E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
        L4a:
            r3.mActiveInGroupTv = r1
            if (r2 == 0) goto L94
            r1 = 2131380277(0x7f0a4835, float:1.8380838E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
        L57:
            r3.mHighValueTv = r1
            if (r2 == 0) goto L92
            r1 = 2131392355(0x7f0a7763, float:1.8405335E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = (com.ss.android.ugc.aweme.base.ui.RemoteImageView) r1
        L64:
            r3.mNewClubIv = r1
            if (r2 == 0) goto L90
            r1 = 2131404251(0x7f0aa5db, float:1.8429463E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = (com.ss.android.ugc.aweme.base.ui.RemoteImageView) r1
        L71:
            r3.mLiveEcomSubscribeIv = r1
            if (r2 == 0) goto L8e
            r1 = 2131369456(0x7f0a1df0, float:1.835889E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = (com.ss.android.ugc.aweme.base.ui.RemoteImageView) r1
        L7e:
            r3.mClubIconIv = r1
            if (r2 == 0) goto L8b
            r0 = 2131369457(0x7f0a1df1, float:1.8358893E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L8b:
            r3.mClubLevelTv = r0
        L8d:
            return
        L8e:
            r1 = r0
            goto L7e
        L90:
            r1 = r0
            goto L71
        L92:
            r1 = r0
            goto L64
        L94:
            r1 = r0
            goto L57
        L96:
            r1 = r0
            goto L4a
        L98:
            r1 = r0
            goto L3d
        L9a:
            r1 = r0
            goto L30
        L9c:
            r2 = r0
        L9d:
            r1 = r0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellUI.inflateViewStub():void");
    }

    private final void bindHighFans(TagsState tagsState) {
        C1724430urm fansValueTag = tagsState.getFansValueTag();
        if (fansValueTag != null && fansValueTag.LIZIZ != null) {
            DmtTextView dmtTextView = this.mHighValueTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.mHighValueTv;
            if (dmtTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS43S0100000_6(tagsState, 490));
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.mHighValueTv;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setVisibility(8);
    }

    private final void bindRoleTag(TagsState tagsState) {
        if (tagsState.getRoleTagText() != null) {
            TextView textView = this.mRoleTagTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.mRoleTagTv;
            if (textView2 != null) {
                textView2.setText(tagsState.getRoleTagText());
                return;
            }
            return;
        }
        TextView textView3 = this.mRoleTagTv;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    private final void bindActiveStatus(TagsState tagsState) {
        DmtTextView dmtTextView;
        if (tagsState.getActiveStatusText() != null) {
            DmtTextView dmtTextView2 = this.mActiveInGroupTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.mActiveInGroupTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(tagsState.getActiveStatusText());
            }
            Pair<Boolean, String> canClickActiveWithCid = tagsState.getCanClickActiveWithCid();
            if (canClickActiveWithCid != null && canClickActiveWithCid.getFirst().booleanValue() && (dmtTextView = this.mActiveInGroupTv) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS21S0200000_8(this, tagsState, 14));
                return;
            }
            return;
        }
        DmtTextView dmtTextView4 = this.mActiveInGroupTv;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(8);
        }
        DmtTextView dmtTextView5 = this.mActiveInGroupTv;
        if (dmtTextView5 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, null);
    }

    private final void bindClubState(final C1724410urk c1724410urk) {
        double dIntValue;
        if (c1724410urk == null) {
            ViewGroup viewGroup = this.mClubCl;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.mClubCl;
        int iIntValue = 0;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        Integer num = c1724410urk.LJ;
        if (num != null) {
            dIntValue = num.intValue();
        } else {
            dIntValue = 0.0d;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UnitUtils.dp2px(dIntValue), UnitUtils.dp2px(14.0d));
        RemoteImageView remoteImageView = this.mClubIconIv;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.mClubIconIv);
        frescoLoadParams.setCallerId("cause_GroupMemberTagHelper");
        frescoLoadParams.LIZLLL = c1724410urk.LIZJ;
        Integer num2 = c1724410urk.LIZLLL;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        frescoLoadParams.LJ = iIntValue;
        frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0urr
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.onFailure(id, throwable);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load clubIcon fail: icon is : ");
                sb.append(c1724410urk.LIZJ);
                sb.append("excep: ");
                sb.append(throwable.getMessage());
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        });
        TextView textView = this.mClubLevelTv;
        if (textView != null) {
            textView.setText(c1724410urk.LIZIZ);
        }
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    private final void bindIdentifyGroup(TagsState tagsState) {
        if (tagsState.getIdentifyGroup() != null && tagsState.getIdentifyGroup().LIZ) {
            DmtTextView dmtTextView = this.mIdentityInGroupTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.mIdentityInGroupTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(tagsState.getIdentifyGroup().LIZIZ);
            }
            Integer num = tagsState.getIdentifyGroup().LIZJ;
            if (num != null) {
                int iIntValue = num.intValue();
                DmtTextView dmtTextView3 = this.mIdentityInGroupTv;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(iIntValue);
                }
            }
            Integer num2 = tagsState.getIdentifyGroup().LIZLLL;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                DmtTextView dmtTextView4 = this.mIdentityInGroupTv;
                if (dmtTextView4 != null) {
                    dmtTextView4.setBackgroundResource(iIntValue2);
                    return;
                }
                return;
            }
            return;
        }
        DmtTextView dmtTextView5 = this.mIdentityInGroupTv;
        if (dmtTextView5 == null) {
            return;
        }
        dmtTextView5.setVisibility(8);
    }

    private final void bindSubscribe(TagsState tagsState) {
        C1724430urm fansValueTag;
        RemoteImageView remoteImageView;
        TagCommonModel tagCommonModel;
        TagCommonModel tagCommonModel2;
        IMLog.i("TagsCell/FindBug, bindSubscribe");
        C1724430urm fansValueTag2 = tagsState.getFansValueTag();
        if (fansValueTag2 != null && (tagCommonModel2 = fansValueTag2.LIZLLL) != null) {
            IMLog.i("TagsCell/FindBug, bindSubscribe in liveSubscribe");
            Integer num = tagCommonModel2.LIZ;
            if (num != null) {
                int iIntValue = num.intValue();
                RemoteImageView remoteImageView2 = this.mLiveEcomSubscribeIv;
                if (remoteImageView2 != null) {
                    remoteImageView2.setBackgroundResource(iIntValue);
                }
            }
            RemoteImageView remoteImageView3 = this.mLiveEcomSubscribeIv;
            if (remoteImageView3 != null) {
                remoteImageView3.setVisibility(0);
                return;
            }
            return;
        }
        C1724430urm fansValueTag3 = tagsState.getFansValueTag();
        if (fansValueTag3 != null && (tagCommonModel = fansValueTag3.LJ) != null) {
            IMLog.i("TagsCell/FindBug, bindSubscribe in ecomSubscribe");
            Integer num2 = tagCommonModel.LIZ;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                RemoteImageView remoteImageView4 = this.mLiveEcomSubscribeIv;
                if (remoteImageView4 != null) {
                    remoteImageView4.setBackgroundResource(iIntValue2);
                }
            }
            RemoteImageView remoteImageView5 = this.mLiveEcomSubscribeIv;
            if (remoteImageView5 != null) {
                remoteImageView5.setVisibility(0);
                return;
            }
            return;
        }
        C1724430urm fansValueTag4 = tagsState.getFansValueTag();
        if ((fansValueTag4 == null || fansValueTag4.LIZLLL == null) && (((fansValueTag = tagsState.getFansValueTag()) == null || fansValueTag.LJ == null) && (remoteImageView = this.mLiveEcomSubscribeIv) != null)) {
            remoteImageView.setVisibility(8);
        }
        IMLog.i("TagsCell/FindBug, bindSubscribe no Subscribe");
    }

    private final void bindClub(final TagCommonModel tagCommonModel, boolean z) {
        Drawable drawable;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, bindClub tagCommonModel = ");
        sb.append(tagCommonModel);
        sb.append(", isNewClub = ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (tagCommonModel != null) {
            RemoteImageView remoteImageView = this.mNewClubIv;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
                ViewExtensionKt.LJII(tagCommonModel.LIZLLL, tagCommonModel.LJ, remoteImageView);
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.mNewClubIv);
            frescoLoadParams.LIZLLL = tagCommonModel.LIZIZ;
            if (z) {
                drawable = ResUtilKt.getDrawable(R.drawable.im_club_tag_default_14);
            } else {
                drawable = ResUtilKt.getDrawable(R.drawable.im_purse_club_tag_default_14);
            }
            frescoLoadParams.LJJIIJ = drawable;
            frescoLoadParams.LJJIIZ = drawable;
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_CENTER;
            frescoLoadParams.LJJIIJZLJL = scaleType;
            frescoLoadParams.LJJIIZI = scaleType;
            frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0urn
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    String str2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load newClubIcon fail: icon is :  ");
                    TagCommonModel tagCommonModel2 = tagCommonModel;
                    String message = null;
                    if (tagCommonModel2 != null) {
                        str2 = tagCommonModel2.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    sb2.append(str2);
                    sb2.append("  excep: ");
                    if (th != null) {
                        message = th.getMessage();
                    }
                    sb2.append(message);
                    IMLog.LIZJ(StringBuilderCache.release(sb2));
                }
            });
            frescoLoadParams.setCallerId("cause_GroupMemberTagHelper4");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        RemoteImageView remoteImageView2 = this.mNewClubIv;
        if (remoteImageView2 == null) {
            return;
        }
        remoteImageView2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TagsState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TagsState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, onBindState position = ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        if (state.getTotalShow()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TagsCell/FindBug, onBindState position = ");
            sb2.append(i);
            sb2.append(", show");
            IMLog.i(StringBuilderCache.release(sb2));
            inflate();
            inflateViewStub();
            LinearLayout linearLayout = this.mTagsLl;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            bindRoleTag(state);
            bindIdentifyGroup(state);
            bindActiveStatus(state);
            bindHighFans(state);
            C1724430urm fansValueTag = state.getFansValueTag();
            if (fansValueTag != null && fansValueTag.LIZJ != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("TagsCell/FindBug, onBindState position = ");
                sb3.append(i);
                sb3.append(", newClub");
                IMLog.i(StringBuilderCache.release(sb3));
                bindClub(state.getFansValueTag().LIZJ, true);
            } else {
                C1724430urm fansValueTag2 = state.getFansValueTag();
                if (fansValueTag2 != null && fansValueTag2.LIZ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("TagsCell/FindBug, onBindState position = ");
                    sb4.append(i);
                    sb4.append(", purseClub");
                    IMLog.i(StringBuilderCache.release(sb4));
                    bindClub(state.getFansValueTag().LIZ, false);
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("TagsCell/FindBug, onBindState position = ");
                    sb5.append(i);
                    sb5.append(", hideClub");
                    IMLog.i(StringBuilderCache.release(sb5));
                    RemoteImageView remoteImageView = this.mNewClubIv;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(8);
                    }
                }
            }
            bindSubscribe(state);
            bindClubState(state.getClubState());
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("TagsCell/FindBug, onBindState position = ");
        sb6.append(i);
        sb6.append(", hide");
        IMLog.i(StringBuilderCache.release(sb6));
        LinearLayout linearLayout2 = this.mTagsLl;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        TextView textView = this.mRoleTagTv;
        if (textView == null) {
            return;
        }
        C1707880uR5.LIZLLL(textView);
    }
}
