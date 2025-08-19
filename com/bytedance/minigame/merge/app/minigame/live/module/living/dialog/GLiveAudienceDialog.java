package com.bytedance.minigame.merge.app.minigame.live.module.living.dialog;

import X.C496360JRv;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.AudienceEntity;
import com.bytedance.minigame.merge.app.minigame.live.module.living.dialog.GLiveAudienceAdapter;
import com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveAudienceDialog extends AbsGLiveBottomDialog implements GLiveAudienceAdapter.OnItemClickListener {
    public static final Companion Companion = new Companion();
    public final Context appCtx;
    public GLiveAudienceAdapter mAdapter;
    public boolean mDataGot;
    public ImageView mEmptyImage;
    public View mEmptyView;
    public boolean mIsLandscape;
    public Dialog mLoading;
    public RecyclerView mRecyclerView;
    public View mSubtitle;
    public final GameLiveServiceImpl service;

    public final Context getAppCtx() {
        return this.appCtx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog
    public int[] getDialogSize() {
        return super.getDialogSize();
    }

    public final void updateDataList() {
        Dialog dialog;
        List<AudienceEntity> audienceList = this.service.getMDataHelper$minigame_ext_live_stream_release().getAudienceList();
        Dialog dialog2 = this.mLoading;
        if (dialog2 != null && dialog2.isShowing() && (dialog = this.mLoading) != null) {
            dialog.dismiss();
        }
        this.mDataGot = true;
        if (audienceList != null && !audienceList.isEmpty()) {
            switchEmpty(false);
            GLiveAudienceAdapter gLiveAudienceAdapter = this.mAdapter;
            if (gLiveAudienceAdapter != null) {
                gLiveAudienceAdapter.setData(new ArrayList(audienceList));
                return;
            }
            return;
        }
        switchEmpty(true);
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "win.attributes");
        if (this.mIsLandscape) {
            getAppContext();
            attributes.width = (int) C496360JRv.LIZIZ(375.0f);
            attributes.height = -1;
            attributes.gravity = 8388613 | attributes.gravity;
        } else {
            attributes.width = -1;
            getAppContext();
            attributes.height = (int) C496360JRv.LIZIZ(450.0f);
        }
        window.setAttributes(attributes);
        BdpPool.postMain(200L, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.dialog.GLiveAudienceDialog.onStart.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Dialog dialog2;
                GLiveAudienceDialog gLiveAudienceDialog = GLiveAudienceDialog.this;
                if (gLiveAudienceDialog.mDataGot) {
                    return;
                }
                Dialog dialog3 = gLiveAudienceDialog.mLoading;
                if (dialog3 != null && dialog3.isShowing() && (dialog2 = GLiveAudienceDialog.this.mLoading) != null) {
                    dialog2.dismiss();
                }
                GLiveAudienceDialog.this.mLoading = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(GLiveAudienceDialog.this.getService().getMActivity$minigame_ext_live_stream_release(), C496360JRv.LJIIJJI(R.string.__res_0x7f1158c4));
                Dialog dialog4 = GLiveAudienceDialog.this.mLoading;
                if (dialog4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog4);
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCancelable(true);
        dialogOnCreateDialog.setOnKeyListener(null);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            z = arguments.getBoolean("key_is_landscape", false);
        }
        this.mIsLandscape = z;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.dialog.GLiveAudienceAdapter.OnItemClickListener
    public void onItemClick(AudienceEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (this.service.getMDataHelper$minigame_ext_live_stream_release().isFollowed(entity)) {
            return;
        }
        this.service.getMDataHelper$minigame_ext_live_stream_release().followAudience(entity);
    }

    private final void switchEmpty(boolean z) {
        if (z) {
            View view = this.mSubtitle;
            if (view != null) {
                view.setVisibility(8);
            }
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            View view2 = this.mEmptyView;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (this.mEmptyImage != null) {
                GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = this.service.getMCfgHelper$minigame_ext_live_stream_release();
                String string = GameSettings.BdpGameLiveConfig.AUDIENCE_EMPTY_ICON.toString();
                Intrinsics.checkNotNullExpressionValue(string, "AUDIENCE_EMPTY_ICON.toString()");
                String string2 = mCfgHelper$minigame_ext_live_stream_release.getString(string, "");
                if (!TextUtils.isEmpty(string2)) {
                    BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                    Application applicationContext = this.service.getAppContext().getApplicationContext();
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(string2);
                    bdpLoadImageOptions.into(this.mEmptyImage);
                    bdpImageService.loadImage(applicationContext, bdpLoadImageOptions);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.mSubtitle;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        View view4 = this.mEmptyView;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        updateDataList();
    }

    public static final class Companion {
        public final GLiveAudienceDialog newInst(GameLiveServiceImpl service, boolean z) {
            Intrinsics.checkNotNullParameter(service, "service");
            GLiveAudienceDialog gLiveAudienceDialog = new GLiveAudienceDialog(service.getAppContext().getApplicationContext(), service);
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_is_landscape", z);
            gLiveAudienceDialog.setArguments(bundle);
            return gLiveAudienceDialog;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveAudienceDialog(Context appCtx, GameLiveServiceImpl service) {
        super(appCtx);
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        Intrinsics.checkNotNullParameter(service, "service");
        this.appCtx = appCtx;
        this.service = service;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2568, null, false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-1);
        float fLIZIZ = C496360JRv.LIZIZ(8.0f);
        if (this.mIsLandscape) {
            gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ});
        } else {
            gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(gradientDrawable);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qzo);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{16579836, 16250871});
        gradientDrawable2.setShape(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable2);
        this.mSubtitle = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qzk);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), 1));
        GLiveAudienceAdapter gLiveAudienceAdapter = new GLiveAudienceAdapter(this.service.getMDataHelper$minigame_ext_live_stream_release(), this);
        this.mAdapter = gLiveAudienceAdapter;
        recyclerView.setAdapter(gLiveAudienceAdapter);
        this.mRecyclerView = recyclerView;
        this.mEmptyView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qzf);
        this.mEmptyImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qzg);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
