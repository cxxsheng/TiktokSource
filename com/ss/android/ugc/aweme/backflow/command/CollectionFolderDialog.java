package com.ss.android.ugc.aweme.backflow.command;

import X.C562780LvV;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.impl.FavoritesServiceImpl;
import com.ss.android.ugc.aweme.profile.favorites.IFavoritesService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.CommandCollectionFolder;
import com.ss.android.ugc.aweme.share.command.Schema;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollectionFolderDialog extends AppCompatDialog {
    public static final C562780LvV Companion = new Object() { // from class: X.0LvV
    };
    public final String confirmBtnTxt;
    public View coverContainer;
    public View folderIcon;
    public RemoteImageView imgCollectionFolderCover;
    public final CommandCollectionFolder infoFromCommand;
    public final Schema schema;
    public final String tag;
    public DmtTextView txtFolderName;
    public DmtTextView txtGotoFolderDetail;
    public final String type;

    public final String getConfirmBtnTxt() {
        return this.confirmBtnTxt;
    }

    public final CommandCollectionFolder getInfoFromCommand() {
        return this.infoFromCommand;
    }

    private final void initView() {
        this.coverContainer = findViewById(R.id.e5__res_0x7f0a257a);
        this.folderIcon = findViewById(R.id.lj3);
        this.imgCollectionFolderCover = (RemoteImageView) findViewById(R.id.li9);
        this.txtFolderName = (DmtTextView) findViewById(R.id._3nz_res_0x7f0ac08e);
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id._3n1_res_0x7f0ac090);
        this.txtGotoFolderDetail = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setText(this.confirmBtnTxt);
        }
    }

    private final void inflate() {
        UrlModel cover;
        UrlModel cover2;
        User userInfo;
        RemoteImageView remoteImageView = this.imgCollectionFolderCover;
        CommandCollectionFolder commandCollectionFolder = this.infoFromCommand;
        String nickname = null;
        if (commandCollectionFolder != null) {
            cover = commandCollectionFolder.getCover();
        } else {
            cover = null;
        }
        FrescoHelper.LJIIJJI(cover, remoteImageView);
        CommandCollectionFolder commandCollectionFolder2 = this.infoFromCommand;
        if (commandCollectionFolder2 != null) {
            cover2 = commandCollectionFolder2.getCover();
        } else {
            cover2 = null;
        }
        toggleViewState(cover2);
        CommandCollectionFolder commandCollectionFolder3 = this.infoFromCommand;
        if (commandCollectionFolder3 != null && (userInfo = commandCollectionFolder3.getUserInfo()) != null) {
            nickname = userInfo.getNickname();
        }
        if (TextUtils.isEmpty(nickname)) {
            DmtTextView dmtTextView = this.txtFolderName;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(nickname);
            sb.append(" 的收藏夹");
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, r1.length() - 5, 33);
            DmtTextView dmtTextView2 = this.txtFolderName;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(spannableString);
            }
        }
        DmtTextView dmtTextView3 = this.txtGotoFolderDetail;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS50S0100000_13(this, 18));
        }
    }

    public final void gotoFolderDetail() {
        Long id;
        long jLongValue;
        Long id2;
        C562780LvV c562780LvV = Companion;
        CommandCollectionFolder commandCollectionFolder = this.infoFromCommand;
        c562780LvV.getClass();
        if (commandCollectionFolder != null && (id = commandCollectionFolder.getId()) != null) {
            id.longValue();
            TrackerAttributionWrapper.LIZLLL("share_favourite_folder_reflow_click", "com.ss.android.ugc.aweme.backflow.command.CollectionFolderDialog", "com.ss.android.ugc.aweme.backflow.command.CollectionFolderDialog", "gotoFolderDetail", "()V", "0");
            IFavoritesService iFavoritesServiceLIZ = FavoritesServiceImpl.LIZ();
            if (iFavoritesServiceLIZ != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Bundle bundle = new Bundle();
                bundle.putInt("user_favorites_type_key", 0);
                CommandCollectionFolder commandCollectionFolder2 = this.infoFromCommand;
                if (commandCollectionFolder2 != null && (id2 = commandCollectionFolder2.getId()) != null) {
                    jLongValue = id2.longValue();
                } else {
                    jLongValue = 0;
                }
                bundle.putLong("folder_id", jLongValue);
                bundle.putLong("state_enter_from", 2L);
                bundle.putString("enter_from", "reflow");
                bundle.putBoolean("open_fav_detail", true);
                iFavoritesServiceLIZ.LIZIZ(context, bundle);
            }
            dismiss();
        }
    }

    private final void toggleViewState(UrlModel urlModel) {
        if (urlModel == null) {
            View view = this.coverContainer;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060128));
            }
            RemoteImageView remoteImageView = this.imgCollectionFolderCover;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            View view2 = this.folderIcon;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        RemoteImageView remoteImageView2 = this.imgCollectionFolderCover;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(0);
        }
        View view3 = this.folderIcon;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r7) {
        /*
            r6 = this;
            super.onCreate(r7)
            com.ss.android.ugc.aweme.share.command.CommandCollectionFolder r1 = r6.infoFromCommand
            if (r1 == 0) goto L31
            X.0LvV r0 = com.ss.android.ugc.aweme.backflow.command.CollectionFolderDialog.Companion
            r0.getClass()
            java.lang.Long r0 = r1.getId()
            if (r0 == 0) goto L31
            r0.longValue()
        L15:
            r0 = 2131561333(0x7f0d0b75, float:1.8748064E38)
            r6.setContentView(r0)
            r6.initView()
            r6.inflate()
            java.lang.String r0 = "share_favourite_folder_reflow_show"
            java.lang.String r1 = "com.ss.android.ugc.aweme.backflow.command.CollectionFolderDialog"
            java.lang.String r2 = "com.ss.android.ugc.aweme.backflow.command.CollectionFolderDialog"
            java.lang.String r3 = "onCreate"
            java.lang.String r4 = "(Landroid/os/Bundle;)V"
            java.lang.String r5 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.LIZLLL(r0, r1, r2, r3, r4, r5)
            return
        L31:
            r6.dismiss()
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.CollectionFolderDialog.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionFolderDialog(Context context, Schema schema, String type, String tag, String confirmBtnTxt, CommandCollectionFolder commandCollectionFolder) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(confirmBtnTxt, "confirmBtnTxt");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.confirmBtnTxt = confirmBtnTxt;
        this.infoFromCommand = commandCollectionFolder;
    }
}
