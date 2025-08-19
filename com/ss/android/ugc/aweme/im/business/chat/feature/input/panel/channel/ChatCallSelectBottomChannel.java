package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel;

import X.AbstractC1722200uoB;
import X.C1451405fR;
import X.C1711420uWn;
import X.C1838840xqJ;
import X.C1843260xxR;
import X.C1DEC;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.dux.toast.DuxToast;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes29.dex */
public final class ChatCallSelectBottomChannel extends AbstractC1722200uoB {
    public final XrMobParams LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public List<? extends Map<String, String>> LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return -1;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.__res_0x7f082840;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f113bce;
    }

    /* loaded from: classes31.dex */
    public static abstract class InnerAdaptDialog extends BaseBottomShareDialog implements IMPadComponent {
        public Object handle;

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public void executePadAdaptOperation() {
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public float getPadAdaptContentPaddingTop() {
            return 6.0f;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public int getPadAdaptMaxHeight(float f, float f2) {
            return -1;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
            return null;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public InnerAdaptDialog getPointer() {
            return this;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public boolean isNeedTopBar() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public Object getHandle() {
            return this.handle;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public IMPadComponent.Type type() {
            return IMPadComponent.Type.IPadInnerCloseDialogAdapter;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public C1DEC getPadAdaptDialogConfig() {
            return C1843260xxR.LIZ();
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public /* bridge */ /* synthetic */ Object getPointer() {
            getPointer();
            return this;
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            PlatformAbility.LIZIZ.getPad().LJIILL(this);
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        public void onHostPause() {
            if (!PlatformAbility.LIZIZ.getPad().LJI()) {
                super.onHostPause();
            }
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        public void onHostResume() {
            if (!PlatformAbility.LIZIZ.getPad().LJI()) {
                super.onHostResume();
            }
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public void setHandle(Object obj) {
            this.handle = obj;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            PlatformAbility.LIZIZ.getPad().LJIIL(this);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerAdaptDialog(Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatCallSelectBottomChannel(XrMobParams xrMobParams, InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = xrMobParams;
        this.LIZJ = true;
        this.LIZLLL = true;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Map map;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIL(this.LIZ.LIZ.getConversationId())) {
            DuxToast.showToast(context, R.string.__res_0x7f1142c6, 0);
            return false;
        }
        List<? extends Map<String, String>> list = this.LJ;
        if (list != null && (map = (Map) CollectionsKt___CollectionsKt.randomOrNull(list, Random.Default)) != null) {
            String str = (String) map.get("self_sticker_id");
            String str2 = (String) map.get("other_sticker_id");
            this.LJFF = (String) map.get("confirm_tip");
            this.LJI = str;
            this.LJII = str2;
        }
        ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1 chatCallSelectBottomChannel$openChannel$bottomSheetDialog$1 = new ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1(context, this);
        C1451405fR.LIZ(chatCallSelectBottomChannel$openChannel$bottomSheetDialog$1, 11, fragment);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(chatCallSelectBottomChannel$openChannel$bottomSheetDialog$1);
        C1711420uWn.LIZ(this.LIZ.LIZ, null);
        return true;
    }
}
