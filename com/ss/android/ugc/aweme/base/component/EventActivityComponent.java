package com.ss.android.ugc.aweme.base.component;

import X.C0S8N;
import X.C0TH0;
import X.C1005190c9i;
import X.C16EX;
import X.C277660Anh;
import X.C694602gf;
import Y.AConsumerS193S0000000_42;
import Y.AObjectS129S0000000_38;
import Y.AObjectS42S0000000_38;
import Y.AObjectS516S0100000_38;
import android.content.res.Resources;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyServiceImpl;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.base.component.EventActivityComponent;
import com.ss.android.ugc.aweme.base.component.EventNoLandingSettings;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.festival.christmas.model.FestivalActivityParticipateResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.port.internal.MainActivityCallback;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.model.IAvVideoPublishEditModelService;
import com.ss.android.ugc.aweme.setting.NotShowAfterPublishPopActivityVideoType;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.model.ImageArgsReceiver;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes38.dex */
public final class EventActivityComponent implements GenericLifecycleObserver {
    public static boolean b;
    public final FragmentActivity a;

    /* loaded from: classes13.dex */
    public interface API {
        @FormUrlEncoded
        @POST("/aweme/v1/activity/donation/create/")
        Observable<FestivalActivityParticipateResponse> participateFestivalActivity(@Field("item_id") String str, @Field("donation_type") int i, @Field("activity_type") int i2);
    }

    public EventActivityComponent(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void LIZLLL(C0S8N c0s8n) {
        c0s8n.getClass();
        FragmentActivity fragmentActivity = this.a;
        DmtToast.makeNeutralToast(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11658b), 0).show();
    }

    public static boolean LIZ(C16EX c16ex) {
        CreateBaseAwemeResponse createBaseAwemeResponse;
        if (c16ex == null) {
            return false;
        }
        int i = c16ex.LJIILLIIL;
        ArrayList<String> value = NotShowAfterPublishPopActivityVideoType.INSTANCE.getValue();
        if (value == null || value.isEmpty() || !value.contains(String.valueOf(i)) || (createBaseAwemeResponse = c16ex.LJI) == null || TextUtils.isEmpty(createBaseAwemeResponse.getActivityH5Url())) {
            return false;
        }
        return true;
    }

    @Subscribe(sticky = true)
    public void onNotificationRetry(C0TH0 c0th0) {
        if (MainActivityCallback.isProgressHostActivity(this.a)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c0th0.LIZ);
            new MainActivityCallback(this.a, arrayList, true);
            EventBus.getDefault().removeStickyEvent(c0th0);
        }
    }

    public static boolean LIZIZ(C16EX c16ex) {
        IExternalService orNull;
        if (c16ex == null) {
            return false;
        }
        try {
            ImageArgsReceiver imageArgsReceiver = (ImageArgsReceiver) GsonProtectorUtils.fromJson(C1005190c9i.LIZ(), GsonProtectorUtils.toJson(C1005190c9i.LIZ(), c16ex.LIZLLL), ImageArgsReceiver.class);
            if (imageArgsReceiver != null && imageArgsReceiver.getMIsImageEditMode() && imageArgsReceiver.getImageAlbumData() != null && imageArgsReceiver.getImageAlbumData().getImageAlbumItems() != null && imageArgsReceiver.getImageAlbumData().getImageAlbumItems().size() == 1 && (orNull = IExternalService.Companion.getOrNull()) != null) {
                return orNull.publishService().nextPublishTaskExist();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.com3.eve9", "isphtenot1neesdi", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onQuickSaveLocalEvent(C0S8N c0s8n) {
        if (c0s8n != null) {
            int i = c0s8n.LIZIZ;
            if (i == 2) {
                LIZLLL(c0s8n);
            } else {
                try {
                    IExternalService.Companion.getOrDefault().publishService().createQuickSavePopWithDraft(this.a, c0s8n.LIZ, i, null).show();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.com3.eve9", "squisalocpop1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showQuickSaveLocalPop error ");
                    sb.append(e.getMessage());
                    ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb));
                }
            }
            EventBus.getDefault().removeStickyEvent(c0s8n);
        }
    }

    @Subscribe(priority = -1, sticky = true)
    public void onPublishStatus(final C16EX c16ex) throws Resources.NotFoundException {
        AwemeDraft awemeDraft;
        final FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return;
        }
        if (fragmentActivity instanceof AbsActivity) {
            if (!((AbsActivity) fragmentActivity).isViewValid()) {
                return;
            }
        } else if (fragmentActivity.isDestroyed()) {
            return;
        }
        final IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault().modelService().videoPublishEditModelService();
        b = false;
        int i = c16ex.LIZ;
        if (i == 12) {
            if (fragmentActivity == AppMonitor.INSTANCE.getCurrentActivity()) {
                DmtToast.makeNegativeToast(this.a, R.string.__res_0x7f1130b0).show();
            }
            CrashlyticsWrapper.logException(new Exception(c16ex.toString()));
        } else if (i != 2) {
            if (i == 9) {
                if ((iAvVideoPublishEditModelServiceVideoPublishEditModelService == null || !iAvVideoPublishEditModelServiceVideoPublishEditModelService.needBlockPublishToast(c16ex.LIZLLL)) && ((fragmentActivity == AppMonitor.INSTANCE.getCurrentActivity() || c16ex.LJIIJ) && !c16ex.LJIILL && !c16ex.LJIJI && !c16ex.LJIJJ && ((awemeDraft = c16ex.LJIIZILJ) == null || !TextUtils.equals(awemeDraft.LJLZ(), "close_friends_moment")))) {
                    String string = c16ex.LJ;
                    if (TextUtils.isEmpty(string)) {
                        string = fragmentActivity.getResources().getString(R.string.__res_0x7f1171ef);
                    }
                    DmtToast.makeNegativeToast(this.a, string).show();
                }
                Object obj = c16ex.LIZJ;
                if (obj != null && (obj instanceof CreateAwemeResponse) && ((CreateAwemeResponse) obj).secondVerifyType != null) {
                    AwemeTwiceVerifyServiceImpl.LIZJ().LIZIZ(this.a, ((CreateAwemeResponse) c16ex.LIZJ).secondVerifyType, null).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS193S0000000_42(1), new C694602gf());
                    TrackerAttributionWrapper.LIZLLL("sensitive_dialog_show", "com.ss.android.ugc.aweme.base.component.EventActivityComponent", "com.ss.android.ugc.aweme.base.component.EventActivityComponent", "onPublishStatus", "(Lcom/ss/android/ugc/aweme/shortvideo/event/PublishStatus;)V", "0");
                }
                CrashlyticsWrapper.logException(new Exception(c16ex.toString()));
                return;
            }
            if (i == 10) {
                if (!c16ex.LJIIIZ) {
                    Vibrator vibrator = (Vibrator) this.a.getSystemService("vibrator");
                    if (Build.VERSION.SDK_INT >= 26) {
                        vibrator.vibrate(VibrationEffect.createOneShot(35L, -1));
                    } else {
                        vibrator.vibrate(35L);
                    }
                    new Runnable() { // from class: X.11FT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z;
                            boolean z2;
                            EventActivityComponent eventActivityComponent = this.d;
                            C16EX c16ex2 = c16ex;
                            IAvVideoPublishEditModelService iAvVideoPublishEditModelService = iAvVideoPublishEditModelServiceVideoPublishEditModelService;
                            eventActivityComponent.getClass();
                            if (c16ex2 != null && iAvVideoPublishEditModelService != null) {
                                boolean zIs24Story = iAvVideoPublishEditModelService.is24Story(c16ex2.LIZLLL);
                                if (EzHomePage.getBottomTabAbility().currentShowTab().equals("homepage_familiar") && zIs24Story) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!iAvVideoPublishEditModelService.is24Story(c16ex2.LIZLLL) && !z) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJJIFFI(zIs24Story, z2);
                            }
                            PopViewManager.LJIIIIZZ(this.d.a, new String[]{"CouponGotDialogRegistry"}, new AObjectS516S0100000_38(c16ex, 0));
                            Object[] activityStack = ActivityStack.getActivityStack();
                            int length = activityStack.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                Object obj2 = activityStack[i2];
                                this.d.getClass();
                                if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS129S0000000_38(0))).booleanValue() || iAvVideoPublishEditModelServiceVideoPublishEditModelService.isQuickShareToStory(c16ex.LIZLLL) || ((((Boolean) EventNoLandingSettings.LIZ.getValue()).booleanValue() && iAvVideoPublishEditModelServiceVideoPublishEditModelService.isNoLandingMode(c16ex.LIZLLL)) || (IExternalService.Companion.getOrDefault().storyService().isHasLandedToFamiliarAfterPublish() && StoryExpService.INSTANCE.isNewStoryListEnable()))) {
                                    break;
                                }
                                if (obj2 instanceof MainActivity) {
                                    c16ex.LJIJJLI = true;
                                    PopViewManager.LJIIIIZZ(fragmentActivity, new String[]{"UserMaterialAuthRegistry"}, new AObjectS42S0000000_38(2));
                                    C788130Up6.LIZ.getClass();
                                    ((InterfaceC1347870l4Q) C788130Up6.LJFF(InterfaceC1347870l4Q.class, (LifecycleOwner) obj2)).gL0(c16ex, false);
                                    break;
                                }
                                i2++;
                            }
                            CreateBaseAwemeResponse createBaseAwemeResponse = c16ex.LJI;
                            if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && !((CreateAwemeResponse) createBaseAwemeResponse).checkArgs()) {
                                FragmentActivity fragmentActivity2 = this.d.a;
                                PopViewManager.LJIIJJI(C112J.LIZIZ(fragmentActivity2, fragmentActivity2), PublishSuccessPopViewTrigger.LIZ);
                                return;
                            }
                            PopViewManager.LJIIIIZZ(fragmentActivity, new String[]{"CameraWidgetPopRegistry"}, new AObjectS42S0000000_38(3));
                            FragmentActivity fragmentActivity3 = fragmentActivity;
                            PublishSuccessPopViewTrigger publishSuccessPopViewTrigger = PublishSuccessPopViewTrigger.LIZ;
                            publishSuccessPopViewTrigger.getClass();
                            PopViewManager.LJIIIIZZ(fragmentActivity3, new String[]{C0LNW.LIZ(publishSuccessPopViewTrigger)}, new AObjectS516S0100000_38(c16ex, 1));
                            PopViewManager.LJIIIIZZ(fragmentActivity, new String[]{"ShareCommentPopRegistry"}, new AObjectS516S0100000_38(c16ex, 1));
                            PopViewManager.LJIIIIZZ(fragmentActivity, new String[]{"PrivatePopRegistry", "FirstIMShareDialogRegistry", "SecondIMShareDialogRegistry"}, new AObjectS42S0000000_38(4));
                            FragmentActivity fragmentActivity4 = this.d.a;
                            PopViewManager.LJIIJJI(C112J.LIZIZ(fragmentActivity4, fragmentActivity4), publishSuccessPopViewTrigger);
                        }
                    }.run();
                }
            } else if (i == 5) {
                return;
            }
        }
        Object stickyEvent = EventBus.getDefault().getStickyEvent(C16EX.class);
        if (stickyEvent != null) {
            ToolsLogUtil.LIZ("EventActivityComponent removePublishFinishStickyEventIfNeeded");
            EventBus.getDefault().removeStickyEvent(stickyEvent);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i = C277660Anh.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    EventBusWrapper.unregister(this);
                    return;
                }
                return;
            }
            EventBusWrapper.register(this);
            return;
        }
        if (!(this.a instanceof AnalysisProvider)) {
            return;
        }
        new WeakReference(this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.app.Dialog LIZJ(android.app.Activity r10, com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r11, java.lang.Runnable r12) {
        /*
            r9 = 0
            if (r11 == 0) goto Lc4
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse
            if (r0 == 0) goto Lc4
            r0 = r11
            com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse r0 = (com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse) r0
            com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo r8 = r0.couponInfo
            if (r8 == 0) goto Lc4
            r0 = r11
            com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse r0 = (com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse) r0     // Catch: java.lang.NullPointerException -> L26
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.aweme     // Catch: java.lang.NullPointerException -> L26
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r0.getPoiStruct()     // Catch: java.lang.NullPointerException -> L26
            java.lang.String r7 = r0.getPoiId()     // Catch: java.lang.NullPointerException -> L26
            com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse r11 = (com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse) r11     // Catch: java.lang.NullPointerException -> L24
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.aweme     // Catch: java.lang.NullPointerException -> L24
            com.ss.android.ugc.aweme.poi.model.PoiStruct r9 = r0.getPoiStruct()     // Catch: java.lang.NullPointerException -> L24
            goto L33
        L24:
            r4 = move-exception
            goto L28
        L26:
            r4 = move-exception
            r7 = r9
        L28:
            java.lang.String r3 = "c.s.a.u.aw.ba.com3.eve9"
            java.lang.String r2 = "scou1got1diifava"
            java.lang.String r1 = "java/lang/NullPointerException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L33:
            X.15zx r3 = new X.15zx
            r3.<init>()
            r3.LJI = r7
            java.lang.String r4 = "homepage_follow"
            r3.LIZLLL = r4
            r3.LJIILJJIL = r4
            int r0 = r8.getCouponId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LJIILLIIL = r0
            java.lang.String r1 = "click_publish"
            r3.LJIILL = r1
            int r2 = r8.getStatus()
            r0 = 1
            r6 = r10
            java.lang.String r0 = X.C160P.LIZIZ(r2, r6, r0)
            r3.LJIIZILJ = r0
            java.lang.String r0 = X.C160P.LIZ(r8)
            r3.LJJI = r0
            java.lang.String r0 = r9.getBackendTypeCode()
            r3.LIZ(r0)
            java.lang.String r0 = r9.getCityCode()
            r3.LJJIJ = r0
            com.ss.android.ugc.aweme.poi.service.IPoiMobService r2 = com.ss.android.ugc.aweme.poi.PoiMobServiceImpl.LJJIJIL()
            X.15zy r0 = new X.15zy
            r0.<init>(r3)
            r2.LJIILLIIL(r0)
            java.lang.Class<com.ss.android.ugc.aweme.music.service.IMusicService> r0 = com.ss.android.ugc.aweme.music.service.IMusicService.class
            java.lang.Object r0 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(r0)
            com.ss.android.ugc.aweme.music.service.IMusicService r0 = (com.ss.android.ugc.aweme.music.service.IMusicService) r0
            if (r0 == 0) goto L86
            r0.LJFF()
        L86:
            com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService r5 = com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl.LJIIJJI()
            Y.ADListenerS722S0100000_42 r10 = new Y.ADListenerS722S0100000_42
            r0 = 3
            r10.<init>(r12, r0)
            com.ss.android.ugc.aweme.poi.ui.coupon.GotCouponDialog r3 = r5.LJIIIZ(r6, r7, r8, r9, r10)
            java.lang.String r5 = "show_coupon_toast"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "coupon_id"
            int r0 = r8.getCouponId()
            r2.appendParam(r1, r0)
            java.lang.String r0 = "poi_id"
            r2.appendParam(r0, r7)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.base.component.EventActivityComponent"
            java.lang.String r8 = "com.ss.android.ugc.aweme.base.component.EventActivityComponent"
            java.lang.String r9 = "showCouponGotDialogIfAvailable"
            java.lang.String r10 = "(Landroid/app/Activity;Lcom/ss/android/ugc/aweme/shortvideo/CreateBaseAwemeResponse;Ljava/lang/Runnable;)Landroid/app/Dialog;"
            java.lang.String r11 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return r3
        Lc4:
            if (r12 == 0) goto Lc9
            r12.run()
        Lc9:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.component.EventActivityComponent.LIZJ(android.app.Activity, com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse, java.lang.Runnable):android.app.Dialog");
    }
}
