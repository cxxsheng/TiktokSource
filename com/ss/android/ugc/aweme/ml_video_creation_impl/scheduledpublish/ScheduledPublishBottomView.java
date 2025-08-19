package com.ss.android.ugc.aweme.ml_video_creation_impl.scheduledpublish;

import X.AbstractC550300LbN;
import X.C10777043g;
import X.C1312504y8;
import X.C1318760kJT;
import X.C2264081Dcp;
import X.InterfaceC550250LbI;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS0S1300000_2;
import Y.ACListenerS46S0100000_9;
import Y.ACListenerS550S0100000_24;
import Y.ACListenerS7S1300000_24;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class ScheduledPublishBottomView extends AbstractC550300LbN {
    public DuxTextView q;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        String aid;
        String string;
        AwemeStatus status;
        AwemeStatus.ReviewResult reviewResult;
        AwemeStatus.ReviewResult.ExtraEntity extraEntity;
        String strLJ;
        AwemeStatus status2;
        AwemeStatus.ReviewResult reviewResult2;
        LJIILJJIL().setAlpha(1.0f);
        Aweme aweme = this.a;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Aweme aweme2 = this.a;
            String str = "";
            if (aweme2 == null || (status2 = aweme2.getStatus()) == null || (reviewResult2 = status2.getReviewResult()) == null || (string = Integer.valueOf(reviewResult2.getReviewStatus()).toString()) == null) {
                string = "";
            }
            Aweme aweme3 = this.a;
            if (aweme3 != null && (status = aweme3.getStatus()) != null && (reviewResult = status.getReviewResult()) != null && (extraEntity = reviewResult.getExtraEntity()) != null && (strLJ = extraEntity.LJ()) != null) {
                str = strLJ;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("item_id", aid);
            eventMapBuilderNewBuilder.appendParam("reason_brief", str);
            eventMapBuilderNewBuilder.appendParam("review_status", string);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_scheduled_publish_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.DetailFeedStatistics", "com.ss.android.ugc.aweme.DetailFeedStatistics", "mobPersonalHomepageScheduledPublishBarShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.i.getViewModel().f1652m.observe(owner, new C1312504y8(new ALambdaS897S0100000_13(this, 588)));
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        Aweme aweme;
        AwemeStatus status;
        AwemeStatus.ReviewResult reviewResult;
        AwemeStatus.ReviewResult.ExtraEntity extraEntity;
        String strLIZJ;
        DuxTextView duxTextView;
        LJI(videoItemParams);
        if (videoItemParams != null && (aweme = this.a) != null && (status = aweme.getStatus()) != null && (reviewResult = status.getReviewResult()) != null && (extraEntity = reviewResult.getExtraEntity()) != null && (strLIZJ = extraEntity.LIZJ()) != null && (duxTextView = this.q) != null) {
            duxTextView.setText(strLIZJ);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wwt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS46S0100000_9(this, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduledPublishBottomView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJII(String str, boolean z) {
        String strLIZ;
        EditAwemeBarInfo editAwemeBarInfo;
        int i;
        AwemeStatus status;
        AwemeStatus.ReviewResult reviewResult;
        AwemeStatus.ReviewResult.ExtraEntity extraEntity;
        FragmentActivity fragmentActivityLJIILIIL = LJIILIIL(this.d);
        if (fragmentActivityLJIILIIL == null) {
            return;
        }
        Aweme aweme = this.a;
        String str2 = "";
        if (aweme == null || (status = aweme.getStatus()) == null || (reviewResult = status.getReviewResult()) == null || (extraEntity = reviewResult.getExtraEntity()) == null || (strLIZ = extraEntity.LIZ()) == null) {
            strLIZ = "";
        }
        Aweme aweme2 = this.a;
        String str3 = str2;
        if (aweme2 != null) {
            AwemeStatus status2 = aweme2.getStatus();
            str3 = str2;
            if (status2 != null) {
                AwemeStatus.ReviewResult reviewResult2 = status2.getReviewResult();
                str3 = str2;
                if (reviewResult2 != null) {
                    AwemeStatus.ReviewResult.ExtraEntity extraEntity2 = reviewResult2.getExtraEntity();
                    str3 = str2;
                    if (extraEntity2 != null) {
                        String strLIZIZ = extraEntity2.LIZIZ();
                        str3 = str2;
                        if (strLIZIZ != null) {
                            str3 = strLIZIZ;
                        }
                    }
                }
            }
        }
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivityLJIILIIL, null, null, true, false, 22, null);
        String string = fragmentActivityLJIILIIL.getString(R.string.__res_0x7f1177b6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        basicPanelDefaultHeader.setTitle(string, 8388611);
        boolean z2 = true;
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
        Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
        basicPanelDefaultHeader.setTypeface(typefaceDefaultFromStyle);
        C10777043g c10777043g = new C10777043g(fragmentActivityLJIILIIL);
        c10777043g.setTitle(strLIZ);
        int length = str3.length();
        String str4 = str3;
        if (length != 0) {
            str4 = str3;
            if (0 == 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"**"}, false, 0, 6, (Object) null);
                str4 = str3;
                if (listSplit$default.size() == 3) {
                    str4 = str3;
                    if (((CharSequence) listSplit$default.get(1)).length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((String) listSplit$default.get(0));
                        sb.append((String) listSplit$default.get(1));
                        sb.append((String) listSplit$default.get(2));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060156)), ((String) listSplit$default.get(0)).length(), ((String) listSplit$default.get(0)).length() + ((String) listSplit$default.get(1)).length(), 17);
                        str4 = spannableStringBuilder;
                    }
                }
            }
        }
        c10777043g.setDesc(str4);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.content(c10777043g);
        builder.header(basicPanelDefaultHeader);
        builder.autoSwitchDayNight(true);
        builder.adaptNavBarColor(true, null);
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS0S1200000_2(this, duxBasicPanelBuild, str, 23));
        AwemeStatus status3 = this.a.getStatus();
        if (status3 == null || (editAwemeBarInfo = status3.awemeEditInfo) == null || ((i = editAwemeBarInfo.buttonStatus) != 0 && i != 1)) {
            z2 = false;
        }
        if (z2 && z && !this.a.isProhibited()) {
            String string2 = fragmentActivityLJIILIIL.getString(R.string.__res_0x7f1177bb);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = fragmentActivityLJIILIIL.getString(R.string.__res_0x7f1177b5);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ACListenerS0S1300000_2 aCListenerS0S1300000_2 = new ACListenerS0S1300000_2(this, str, fragmentActivityLJIILIIL, duxBasicPanelBuild, 4);
            ACListenerS7S1300000_24 aCListenerS7S1300000_24 = new ACListenerS7S1300000_24(this, fragmentActivityLJIILIIL, str, duxBasicPanelBuild, 2);
            c10777043g.e.setText(string2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10777043g.e, aCListenerS0S1300000_2);
            c10777043g.f.setText(string3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10777043g.f, aCListenerS7S1300000_24);
            ViewExtensionsKt.LJIIIIZZ(c10777043g.d);
            ViewExtensionsKt.makeGone(c10777043g.c);
        } else {
            String string4 = fragmentActivityLJIILIIL.getString(R.string.__res_0x7f1177bb);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            ACListenerS0S1300000_2 aCListenerS0S1300000_22 = new ACListenerS0S1300000_2(this, str, fragmentActivityLJIILIIL, duxBasicPanelBuild, 5);
            c10777043g.c.setText(string4);
            ViewExtensionsKt.LJIIIIZZ(c10777043g.c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10777043g.c, aCListenerS0S1300000_22);
            ViewExtensionsKt.LJIIIIZZ(c10777043g.c);
            ViewExtensionsKt.makeGone(c10777043g.d);
        }
        duxBasicPanelBuild.show(fragmentActivityLJIILIIL.getSupportFragmentManager(), "scheduled_publish_panel");
    }

    public final void LJJIFFI(FragmentActivity fragmentActivity, DuxBasicPanel duxBasicPanel, String str) {
        String aid;
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
        duxAlertDialogBuilder.message(fragmentActivity.getString(R.string.__res_0x7f1177b8));
        duxAlertDialogBuilder.title(fragmentActivity.getString(R.string.__res_0x7f1177ba));
        String string = fragmentActivity.getString(R.string.__res_0x7f1177b9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string, new DialogInterface.OnClickListener() { // from class: X.0e6G
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        String string2 = fragmentActivity.getString(R.string.__res_0x7f1177b7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, string2, new ACListenerS550S0100000_24(this, 6), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.show();
        duxBasicPanel.dismissAllowingStateLoss();
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C2264081Dcp.LIZIZ(aid, str, "cancel");
    }
}
