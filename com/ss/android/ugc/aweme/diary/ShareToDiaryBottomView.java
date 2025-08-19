package com.ss.android.ugc.aweme.diary;

import X.AbstractC550300LbN;
import X.C0LMC;
import X.C0LML;
import X.C0XNL;
import X.C1093580eSH;
import X.C1318760kJT;
import X.C14BS;
import X.InterfaceC550250LbI;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class ShareToDiaryBottomView extends AbstractC550300LbN implements View.OnClickListener {
    public final boolean q;
    public final AtomicBoolean r;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        C0LMC c0lmcR2;
        C0LML c0lmlLLLLILI;
        final DmtEditText dmtEditTextBu;
        if (this.q && (c0lmcR2 = this.i.r2()) != null && (c0lmlLLLLILI = c0lmcR2.LLLLILI()) != null && (dmtEditTextBu = c0lmlLLLLILI.bu()) != null) {
            TimonTransmit.android_view_View_post(dmtEditTextBu, new Runnable() { // from class: com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView.onShow.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtEditText dmtEditText = dmtEditTextBu;
                    OneShotPreDrawListener.Companion.add(dmtEditText, new ALambdaS287S0300000_13(dmtEditText, this, dmtEditText, 5));
                }
            });
        }
    }

    public final String LJJII() {
        String eventType;
        String eventType2;
        FeedParam feedParam = this.o;
        String eventType3 = null;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "collection_video")) {
            return "collection_video";
        }
        FeedParam feedParam2 = this.o;
        if (feedParam2 != null) {
            eventType2 = feedParam2.getEventType();
        } else {
            eventType2 = null;
        }
        if (!TextUtils.isEmpty(eventType2)) {
            FeedParam feedParam3 = this.o;
            if (feedParam3 != null) {
                eventType3 = feedParam3.getEventType();
            }
            Intrinsics.checkNotNull(eventType3);
            return eventType3;
        }
        FeedParam feedParam4 = this.o;
        if (feedParam4 != null) {
            eventType3 = feedParam4.getEventType();
        }
        if (Intrinsics.areEqual(eventType3, "from_profile_self")) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.i.getViewModel().j.observe(owner, new AObjectS151S0100000_13(this, 33));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIFFI(this, view);
        } else {
            OperateMonitor.onClick(view, ShareToDiaryBottomView.class.getName());
            LJJIFFI(this, view);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        TextView textView;
        TextView textView2;
        if (view == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewLJIILJJIL = LJIILJJIL();
        if ((viewLJIILJJIL instanceof TextView) && (textView2 = (TextView) viewLJIILJJIL) != null) {
            textView2.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f1123c3));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.jo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        LJIILJJIL().setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), this);
        View viewLJIILJJIL2 = LJIILJJIL();
        if ((viewLJIILJJIL2 instanceof TextView) && (textView = (TextView) viewLJIILJJIL2) != null) {
            textView.setText(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJFF());
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        Aweme aweme;
        LJI(videoItemParams);
        LJIILJJIL().setEnabled(true);
        LJIILJJIL().setAlpha(1.0f);
        if (LJIILJJIL().isShown() && (aweme = this.a) != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", LJJII());
            eventMapBuilder.appendParam("from_group_id", aweme.getAid());
            eventMapBuilder.appendParam("enter_method", "share_favourite_video");
            eventMapBuilder.appendParam("from_aweme_type", aweme.getAwemeType());
            String str = ProfileManager.VERSION;
            eventMapBuilder.appendParam("is_enable", ProfileManager.VERSION);
            if (!Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                str = "0";
            }
            eventMapBuilder.appendParam("is_own_video", str);
            eventMapBuilder.appendParam("share_to_story_type", C1093580eSH.LIZIZ.LJFF().LJIIIIZZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_share_to_diary", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView", "com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView", "mobShowShareToDiary", "()V", "0");
        }
    }

    public static void LJJIFFI(final ShareToDiaryBottomView shareToDiaryBottomView, View view) {
        final FragmentActivity fragmentActivity;
        Aweme aweme;
        String str;
        Aweme aweme2 = shareToDiaryBottomView.a;
        if (aweme2 != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", shareToDiaryBottomView.LJJII());
            eventMapBuilder.appendParam("from_group_id", aweme2.getAid());
            eventMapBuilder.appendParam("enter_method", "share_favourite_video");
            eventMapBuilder.appendParam("from_aweme_type", aweme2.getAwemeType());
            if (Intrinsics.areEqual(aweme2.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilder.appendParam("is_own_video", str);
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            eventMapBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(aweme2));
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            c1093580eSH.LJFF().cacheMob(shareToDiaryBottomView.d, mapBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView", "com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView", "mobShareToDiary", "()V", "0");
        }
        Log.i("SharePhotos", "SharePhotos-> ShareToDiaryBottomView onclick");
        Context context = shareToDiaryBottomView.d;
        String simpleName = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (aweme = shareToDiaryBottomView.a) != null) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(fragmentActivity, "share_to_diary_bottom_view", "share_to_diary_bottom_view");
            }
            if (C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
                DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f111c5f).show();
                Log.i("SharePhotos", "SharePhotos-> ShareToDiaryBottomView interception");
            } else {
                final Ref.LongRef longRef = new Ref.LongRef();
                VideoShareToDailyListener videoShareToDailyListener = new VideoShareToDailyListener() { // from class: X.0LlN
                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onStart() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final boolean onAllReady() {
                        return shareToDiaryBottomView.r.get();
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onAnyFail() {
                        DmtToast.makeNeutralToast(fragmentActivity, "出错了，请稍后再试").show();
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onBeforeCompose(Object obj) {
                        VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj);
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onProgress(int i) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Ref.LongRef longRef2 = longRef;
                        if (jCurrentTimeMillis - longRef2.element > 100) {
                            longRef2.element = jCurrentTimeMillis;
                        }
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SharePhotos-> ShareToDiaryBottomView,pos:");
                sb.append(aweme.photosCurPos);
                Log.i("SharePhotos", StringBuilderCache.release(sb));
                if (!ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJIL(fragmentActivity, aweme, aweme.photosCurPos, shareToDiaryBottomView.r, videoShareToDailyListener, shareToDiaryBottomView.LJJII(), "share_favourite_video", false, null)) {
                    IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
                    Context mContext = shareToDiaryBottomView.d;
                    Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                    iToolsExternalBusinessServiceLJJJJZI.LJIIJJI(mContext, aweme, shareToDiaryBottomView.r, videoShareToDailyListener, shareToDiaryBottomView.LJJII(), "share_favourite_video", false, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(shareToDiaryBottomView.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.diary.ShareToDiaryBottomView", "com_ss_android_ugc_aweme_diary_ShareToDiaryBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareToDiaryBottomView(View view, InterfaceC550250LbI managerContext, boolean z) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.q = z;
        this.r = new AtomicBoolean(false);
    }
}
