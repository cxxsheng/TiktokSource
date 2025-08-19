package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor;

import android.graphics.drawable.GradientDrawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.contextservice.video.VideoContextService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.share.ShareExperimentHelper;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MissionAnchorView extends NormalAnchorView {
    public final String LIZLLL;

    static {
        new Companion(0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJII() {
        HostProcessBridge.closeAnchorBaseActivity();
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZLLL() {
        if (Intrinsics.areEqual(this.LIZLLL, ProfileManager.VERSION)) {
            return "mission_publish";
        }
        return "mission_select";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZIZ() {
        if (Intrinsics.areEqual(this.LIZLLL, ProfileManager.VERSION)) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "anchor";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILLIIL() {
        this.LIZJ.setText("推广此页面");
        this.LIZJ.setTextColor(ResUtils.getColor(R.color.__res_0x7f061372));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILJJIL() {
        if (ShareExperimentHelper.INSTANCE.isSpiltEnable()) {
            if (Intrinsics.areEqual(this.LIZLLL, ProfileManager.VERSION)) {
                ((VideoContextService) this.LIZIZ.getService(VideoContextService.class)).sendVideoPublishEventToJsCore("mission_publish");
                InnerEventHelper.mpVideoPublishClick(this.LIZIZ, "mission_publish");
                return;
            } else {
                ((VideoContextService) this.LIZIZ.getService(VideoContextService.class)).sendVideoMountEventToJsCore("mission_select");
                InnerEventHelper.mpVideoPublishClick(this.LIZIZ, "mission_select");
                return;
            }
        }
        LJ();
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILL() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(LJIIIZ(Float.valueOf(27.0f)));
        this.LIZJ.setBackground(gradientDrawable);
        this.LIZJ.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f084629, 0, 0, 0);
        this.LIZJ.setPadding(LJIIIZ(45), 0, LJIIIZ(45), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e A[PHI: r7 r8
      0x003e: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:31:0x0074, B:21:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r8v2 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v3 java.lang.Integer) binds: [B:31:0x0074, B:21:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073 A[PHI: r7
      0x0073: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String), (r7v5 java.lang.String) binds: [B:28:0x0070, B:16:0x002a, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(final com.tt.option.share.ShareInfoModel r11) throws org.json.JSONException {
        /*
            r10 = this;
            if (r11 == 0) goto L77
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r1 = r11.shareExtra
            if (r1 == 0) goto L77
            java.lang.String r0 = "taskbox_modify_custom_title_permission"
            java.lang.Object r0 = r1.getData(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L77
            boolean r1 = java.lang.Boolean.parseBoolean(r0)
            r0 = 1
            if (r1 != r0) goto L77
        L17:
            r2 = 0
            if (r0 == 0) goto L79
            if (r11 == 0) goto L6f
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r1 = r11.shareExtra
            if (r1 == 0) goto L6f
            java.lang.String r0 = "modify_custom_title_description"
            java.lang.Object r7 = r1.getData(r0)
            java.lang.String r7 = (java.lang.String) r7
        L28:
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r1 = r11.shareExtra
            if (r1 == 0) goto L73
            java.lang.String r0 = "modify_custom_title_max_num"
            java.lang.Object r0 = r1.getData(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L73
            java.lang.Integer r8 = kotlin.text.StringsKt.toIntOrNull(r0)
        L3a:
            java.lang.String r6 = r11.title
            if (r6 != 0) goto L40
        L3e:
            java.lang.String r6 = ""
        L40:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.LIZIZ
            android.app.Activity r5 = r0.getCurrentActivity()
            if (r5 == 0) goto L6e
            com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog r3 = new com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog
            com.bytedance.bdp.appbase.context.BdpAppContext r4 = r10.LIZIZ
            com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.MissionAnchorView$onGetShareInfoSuccess$1$1 r9 = new com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.MissionAnchorView$onGetShareInfoSuccess$1$1
            r9.<init>()
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r3)
            com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter r0 = com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter.LIZ
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.getAppContext()
            r0.getClass()
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "mp_video_anchor_self_edit_push_show"
            com.tt.miniapp.event.Event$Builder r0 = com.tt.miniapp.event.Event.builder(r0, r1, r2, r2)
            r0.flush()
        L6e:
            return
        L6f:
            r7 = r2
            if (r11 == 0) goto L73
            goto L28
        L73:
            r8 = r2
            if (r11 == 0) goto L3e
            goto L3a
        L77:
            r0 = 0
            goto L17
        L79:
            r10.LJIIZILJ(r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.MissionAnchorView.LJIIIIZZ(com.tt.option.share.ShareInfoModel):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissionAnchorView(ConstraintLayout container, BdpAppContext appContext) {
        String customField;
        super(container, appContext);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        this.LIZLLL = (schemeInfo == null || (customField = schemeInfo.getCustomField("mission_anchor")) == null) ? "0" : customField;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(20:4|(0)(1:8)|9|(7:13|(1:15)|16|(1:18)|19|(1:23)|24)|25|(1:29)|30|(1:36)|37|(8:39|85|42|45|(1:47)|48|(1:50)|51)|52|89|53|56|(1:58)|59|(1:61)|(1:63)(1:75)|64|(2:66|(2:68|69)(1:91))(3:(1:71)|72|(7:74|87|76|(1:78)(1:80)|79|83|84)(1:92)))(1:40)|41|9|(7:11|13|(0)|16|(0)|19|(3:21|23|24)(0))(0)|25|(2:27|29)|30|(3:32|34|36)|37|(0)|52|89|53|56|(0)|59|(0)|(0)(0)|64|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0108, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.m.bd.se.an.mis3", "anch", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = kotlin.ResultKt.createFailure(r0);
        kotlin.Result.m1866constructorimpl(r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.tt.option.share.ShareInfoModel r13, java.lang.String r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.MissionAnchorView.LJIIZILJ(com.tt.option.share.ShareInfoModel, java.lang.String):void");
    }
}
