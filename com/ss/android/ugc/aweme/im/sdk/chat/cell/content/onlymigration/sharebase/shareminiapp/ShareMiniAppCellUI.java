package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp;

import X.C05I4;
import X.C0MFH;
import X.C1746200vQt;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C817760Vvn;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp.ShareMiniAppCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class ShareMiniAppCellUI extends ShareBaseCellUI<ShareMiniAppState> {
    public ShareMiniAppContent currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0168 A[LOOP:0: B:74:0x0162->B:76:0x0168, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01bf  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp.ShareMiniAppCellUI.onAttachedToWindow():void");
    }

    private final int getMaxLinesForTitle(ShareMiniAppContent shareMiniAppContent) {
        String appId;
        if (shareMiniAppContent == null || (appId = shareMiniAppContent.getAppId()) == null || !appId.equals("ttcc3bba865303f6d901")) {
            return 1;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0Mdg
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareMiniAppCellUI shareMiniAppCellUI = this.a;
                ShareMiniAppContent shareMiniAppContent = shareMiniAppCellUI.currentContent;
                if (shareMiniAppContent != null) {
                    C1732430v4g.LJII(shareMiniAppContent, sessionInfo, view, shareMiniAppCellUI.getCurrentMessage());
                }
            }
        });
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
    }

    private final String processTitleEncodeFromContent(ShareMiniAppContent shareMiniAppContent) {
        String generalTitle;
        if (shareMiniAppContent != null) {
            String appId = shareMiniAppContent.getAppId();
            if (appId != null && appId.equals("ttcc3bba865303f6d901")) {
                String generalTitle2 = shareMiniAppContent.getGeneralTitle();
                if (generalTitle2 == null || (generalTitle = StringsKt__StringsJVMKt.replace$default(generalTitle2, "\\\\", "\\", false, 4, (Object) null)) == null) {
                    generalTitle = C817760Vvn.LJFF(R.string.__res_0x7f113b43);
                }
                Intrinsics.checkNotNull(generalTitle);
            } else {
                generalTitle = shareMiniAppContent.getGeneralTitle();
                if (generalTitle == null) {
                    return "";
                }
            }
            return generalTitle;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c9, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareMiniAppState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareMiniAppState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareMiniAppState state, int i, List<? extends Object> payloads) {
        boolean z;
        String title;
        String appName;
        String imageUrl;
        int i2;
        String tag;
        String generalDesc;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((ShareMiniAppCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        this.currentContent = state.getContent();
        DmtTextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setMaxLines(getMaxLinesForTitle(this.currentContent));
        }
        DmtTextView descView = getDescView();
        if (descView != null) {
            descView.setMaxLines(2);
        }
        DmtTextView descView2 = getDescView();
        if (descView2 != null) {
            descView2.setVisibility(0);
        }
        ShareMiniAppContent shareMiniAppContent = this.currentContent;
        if (shareMiniAppContent != null && shareMiniAppContent.getType() == 2403) {
            z = true;
        } else {
            z = false;
        }
        String imageUrl2 = null;
        if (z) {
            DmtTextView titleView2 = getTitleView();
            if (titleView2 != null) {
                titleView2.setText(processTitleEncodeFromContent(this.currentContent));
            }
            DmtTextView descView3 = getDescView();
            if (descView3 != null) {
                ShareMiniAppContent shareMiniAppContent2 = this.currentContent;
                if (shareMiniAppContent2 != null) {
                    generalDesc = shareMiniAppContent2.getGeneralDesc();
                } else {
                    generalDesc = null;
                }
                descView3.setText(generalDesc);
            }
            DmtTextView tagView = getTagView();
            if (tagView != null) {
                ShareMiniAppContent shareMiniAppContent3 = this.currentContent;
                if (shareMiniAppContent3 != null) {
                    tag = shareMiniAppContent3.getTag();
                } else {
                    tag = null;
                }
                tagView.setText(tag);
            }
        } else {
            DmtTextView titleView3 = getTitleView();
            if (titleView3 != null) {
                ShareMiniAppContent shareMiniAppContent4 = this.currentContent;
                if (shareMiniAppContent4 != null) {
                    appName = shareMiniAppContent4.getAppName();
                } else {
                    appName = null;
                }
                titleView3.setText(appName);
            }
            DmtTextView descView4 = getDescView();
            if (descView4 != null) {
                ShareMiniAppContent shareMiniAppContent5 = this.currentContent;
                if (shareMiniAppContent5 != null) {
                    title = shareMiniAppContent5.getTitle();
                } else {
                    title = null;
                }
                descView4.setText(title);
            }
            ShareMiniAppContent shareMiniAppContent6 = this.currentContent;
            if (shareMiniAppContent6 != null && shareMiniAppContent6.isGame()) {
                DmtTextView tagView2 = getTagView();
                if (tagView2 != null) {
                    tagView2.setText(R.string.__res_0x7f114499);
                }
            } else {
                DmtTextView tagView3 = getTagView();
                if (tagView3 != null) {
                    tagView3.setText(R.string.__res_0x7f114496);
                }
            }
        }
        C1746200vQt prePictureData = state.getPrePictureData();
        if (prePictureData != null) {
            ImFrescoHelper.LJIIIZ(prePictureData, getIconView(), null, null, null, false);
            return;
        }
        ShareMiniAppContent shareMiniAppContent7 = this.currentContent;
        if (shareMiniAppContent7 != null) {
            imageUrl = shareMiniAppContent7.getImageUrl();
        } else {
            imageUrl = null;
        }
        if (!TextUtils.isEmpty(imageUrl)) {
            C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            ShareMiniAppContent shareMiniAppContent8 = this.currentContent;
            if (shareMiniAppContent8 != null) {
                imageUrl2 = shareMiniAppContent8.getImageUrl();
            }
            c555440Ljf.LIZ.LIZLLL = imageUrl2;
            c555440Ljf.LIZ("cause_ShareMiniAppViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(getIconView());
        c555440Ljf2.LIZ("cause_ShareMiniAppViewHolder");
        ShareMiniAppContent shareMiniAppContent9 = this.currentContent;
        if (shareMiniAppContent9 != null && shareMiniAppContent9.isGame()) {
            i2 = R.drawable.im_share_mini_game_cover;
        } else {
            i2 = R.drawable.im_share_mini_app_cover;
        }
        FrescoLoadParams frescoLoadParams = c555440Ljf2.LIZ;
        frescoLoadParams.LJ = i2;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    private final void logOnPrivateMessageShow(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
        eventMapBuilderNewBuilder.appendParam("mp_id", str2);
        eventMapBuilderNewBuilder.appendParam("mp_name", str3);
        eventMapBuilderNewBuilder.appendParam("launch_from", "chat");
        eventMapBuilderNewBuilder.appendParam("location", "no_ads_share");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.CHAT);
        eventMapBuilderNewBuilder.appendParam("from_user_id", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp.ShareMiniAppCellUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp.ShareMiniAppCellUI", "logOnPrivateMessageShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
