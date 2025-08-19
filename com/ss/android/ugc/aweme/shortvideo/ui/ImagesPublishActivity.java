package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0GHI;
import X.C0QNU;
import X.C0QO7;
import X.C0S9H;
import X.C0SDU;
import X.C0SDW;
import X.C0T4C;
import X.C0T54;
import X.C0T5P;
import X.C0T5Y;
import X.C0TD8;
import X.C0TDB;
import X.C0TES;
import X.C0TIX;
import X.C0TJS;
import X.C0TJT;
import X.C0TKI;
import X.C0TKL;
import X.C0TL8;
import X.C0TQ4;
import X.C0TRM;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1289670jYY;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2311141FRt;
import X.C2317371Fga;
import X.C428320Gk7;
import X.C433820Gsz;
import X.C702660RaX;
import X.C704590Rde;
import X.C714340RtN;
import X.C722060SDx;
import X.C745360T5n;
import X.C748360THb;
import X.C748930TJg;
import X.C749650TMa;
import X.C749710TMg;
import X.C755990TeM;
import X.C756630TfO;
import X.InterfaceC720580S8f;
import Y.ACListenerS53S0100000_16;
import Y.ACallableS113S0200000_18;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.event.CoverInfo;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEImageCacheManager;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.CreationModel;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes11.dex */
public final class ImagesPublishActivity extends AppCompatActivity implements InterfaceC720580S8f, C0TIX {
    public static final /* synthetic */ int n = 0;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public VideoPublishEditModel e;
    public boolean f;
    public int g;
    public ImagesPublishFragment h;
    public boolean i;
    public PublishPageAnimation j;
    public String k;
    public ShareContext l;

    /* renamed from: m, reason: collision with root package name */
    public final Intent f12560m = new Intent();

    @Override // X.C0TIX
    public final View LLLLLLJ() {
        return this.d;
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.i;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        VideoPublishEditModel videoPublishEditModel;
        String stringExtra;
        String str;
        CreationModel creationModel;
        Integer creationMode;
        String passthoughEffectId;
        CreationModel creationModel2;
        String passthoughOriginalEffectId;
        ArrayList<AVChallenge> arrayList;
        String name = ImagesPublishActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.i = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d019d);
        View viewFindViewById = findViewById(R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.a = textView;
        View viewFindViewById2 = findViewById(R.id.b5b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.b = textView2;
        View viewFindViewById3 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        Intrinsics.checkNotNullParameter(textView3, "<set-?>");
        this.c = textView3;
        this.d = (TextView) findViewById(R.id.f_8_res_0x7f0a2d07);
        C0QNU.LIZ("image_publish_page");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.f12560m;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        Serializable serializableExtra = X3().getSerializableExtra("args");
        if (!(serializableExtra instanceof VideoPublishEditModel) || (videoPublishEditModel = (VideoPublishEditModel) serializableExtra) == null) {
            C0SDW.LIZ("ImagesPublishActivity");
            finish();
            return;
        }
        this.e = videoPublishEditModel;
        Intent intentX3 = X3();
        Creation composerCreationData = IntentExtKt.getComposerCreationData(intentX3);
        if (composerCreationData != null) {
            PublishComposer publish = composerCreationData.getPublish();
            if (publish != null) {
                ComposerExt.LJIIL(publish, getModel());
            }
            BizData bizData = composerCreationData.getBizData();
            if (bizData != null) {
                ComposerExt.LJIIIZ(bizData, getModel());
            }
        }
        this.f = intentX3.getBooleanExtra("enter_record_from_other_platform", false);
        this.g = intentX3.getIntExtra("draft_to_edit_from", 0);
        Serializable serializableExtra2 = intentX3.getSerializableExtra("extra_share_context");
        this.l = serializableExtra2 instanceof ShareContext ? (ShareContext) serializableExtra2 : null;
        this.j = C714340RtN.LIZIZ(intentX3, C0S9H.LIZ());
        this.k = intentX3.getStringExtra("publish_page_launch_point");
        Intent intentX32 = X3();
        if (C433820Gsz.LIZ()) {
            TextView textView4 = this.c;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                textView4 = null;
            }
            textView4.setVisibility(8);
            findViewById(R.id.line).setVisibility(8);
        } else if (intentX32 != null && (stringExtra = intentX32.getStringExtra("image_publish_page_title")) != null && stringExtra.length() != 0) {
            TextView textView5 = this.c;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                textView5 = null;
            }
            textView5.setText(stringExtra);
            TextView textView6 = this.c;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                textView6 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stringExtra);
            sb.append(" 标题");
            textView6.setContentDescription(StringBuilderCache.release(sb));
        }
        int intExtra = intentX32.getIntExtra("fromDraft", 0);
        if (intExtra == 0) {
            if (getModel().fromDraft()) {
                VideoPublishEditModel model = getModel();
                int i = this.g;
                Intrinsics.checkNotNullParameter(model, "model");
                if (!model.isFromCrash() && i != 5 && i != 9 && i != 10) {
                    Y3().setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Y3(), new ACListenerS53S0100000_16(this, 110));
                }
            }
            TextView textView7 = this.a;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBack");
                textView7 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TJU
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (this.d.h != null) {
                        ImagesPublishFragment.uV("back directly without dialog in normal link");
                    }
                    CreativeMonitorExperiment.LJ("back_to_edit");
                    C2268221DjV.LIZ().getPoiService().LIZIZ();
                    this.d.Z3();
                    this.d.finish();
                }
            });
            getModel().tagId = intentX32.getStringExtra("tag_id");
            intExtra = 0;
        } else {
            VideoPublishEditModel model2 = getModel();
            List<ImageEditBean> imageAlbumItems = model2.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
            Iterator<T> it = imageAlbumItems.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ImageEditBean) it.next()).getEditPath());
            }
            C2268221DjV.LIZ().LJJLI().LJIIZILJ(model2.getEditContextModel().getCreationId(), arrayList2);
            TextView textView8 = this.a;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBack");
                textView8 = null;
            }
            textView8.setText(R.string.__res_0x7f110bd5);
            TextView textView9 = this.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBack");
                textView9 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QZA
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (this.d.h != null) {
                        ImagesPublishFragment.uV("back when jumping publish page from draft");
                    }
                    this.d.W3();
                    this.d.finish();
                }
            });
            Y3().setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Y3(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity$continueOnCreate$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ImagesPublishActivity$continueOnCreate$4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ImagesPublishActivity$continueOnCreate$4 imagesPublishActivity$continueOnCreate$4, View view) {
                    String simpleName;
                    if (imagesPublishActivity$continueOnCreate$4.a.h != null) {
                        ImagesPublishFragment.uV("click cancel when jumping publish page from draft");
                    }
                    C2268221DjV.LIZ().LJJLL();
                    C0TQ4.LIZIZ = true;
                    imagesPublishActivity$continueOnCreate$4.a.finish();
                    CreativeMonitorExperiment.LJII("video_post_page_cancel", new ALambdaS900S0100000_16(imagesPublishActivity$continueOnCreate$4.a, 663));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(imagesPublishActivity$continueOnCreate$4.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ImagesPublishActivity$continueOnCreate$4", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishActivity$continueOnCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            getModel().setFromDraft(true);
            Intent intentX33 = X3();
            long longExtra = intentX33.getLongExtra("draft_to_edit_start_time", -1L);
            final long jCurrentTimeMillis = longExtra == -1 ? -1L : System.currentTimeMillis() - longExtra;
            final long longExtra2 = intentX33.getLongExtra("draft_modify_time", -1L);
            final long longExtra3 = intentX33.getLongExtra("draft_file_size", -1L);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 1;
            EditPreviewInfo previewInfo = getModel().getPreviewInfo();
            if (previewInfo != null) {
                intRef.element = previewInfo.getVideoList().size();
            }
            CreativeMonitorExperiment.LJII("tool_performance_draft_to_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity$mobFormDraft$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                    creativeMobEvent.appendParam("video_size", longExtra3);
                    creativeMobEvent.appendParam("video_count", intRef.element);
                    creativeMobEvent.appendParam("music_id", this.getModel().musicId);
                    creativeMobEvent.appendParam("modify_time", longExtra2);
                    return Unit.INSTANCE;
                }
            });
            C1G59.LJIILIIL(C0GHI.LIZIZ, "[Filter Intensity] PicturePublishActivity FromDraftBox mSelectedFilterIntensity:" + getModel().getFilterModel().getFilterIntensity() + " mSelectedId:" + getModel().getFilterModel().getFilter() + " mUseFilter:" + getModel().getIsUseFilter());
        }
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("args", getModel());
        bundle2.putInt("extra_stick_point_type", getModel().getEditImportModel().getClipSourceType());
        bundle2.putBoolean("enter_record_from_other_platform", this.f);
        bundle2.putBoolean("edit_publish_session_end_together", intentX32.getBooleanExtra("edit_publish_session_end_together", false));
        bundle2.putInt("friend_label", intentX32.getIntExtra("friend_label", 0));
        String stringExtra2 = intentX32.getStringExtra("image_publish_page_title");
        if (stringExtra2 != null && stringExtra2.length() != 0) {
            bundle2.putString("image_publish_page_title", stringExtra2);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ImagesPublishFragment imagesPublishFragment = (ImagesPublishFragment) supportFragmentManager.findFragmentById(R.id.hkp);
        this.h = imagesPublishFragment;
        if (imagesPublishFragment == null) {
            ImagesPublishFragment imagesPublishFragment2 = new ImagesPublishFragment();
            this.h = imagesPublishFragment2;
            Intrinsics.checkNotNull(imagesPublishFragment2);
            imagesPublishFragment2.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            ImagesPublishFragment imagesPublishFragment3 = this.h;
            Intrinsics.checkNotNull(imagesPublishFragment3);
            fragmentTransactionBeginTransaction.add(R.id.hkp, imagesPublishFragment3);
            fragmentTransactionBeginTransaction.commit();
        }
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("real_page", "images_post_page");
        eventMapBuilderNewBuilder.appendParam("launch_point", this.k);
        eventMapBuilderNewBuilder.appendParam("creation_id", getModel().getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", getModel().getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", getModel().getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("filter_list", VideoPublishEditModelExtKt.LJJIJIL(getModel()));
        eventMapBuilderNewBuilder.appendParam("filter_id_list", VideoPublishEditModelExtKt.LJJIJIIJIL(getModel()));
        String str2 = getModel().recordFilterEnterMethod;
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("shoot_filter_enter_method", str2);
        Object obj = "0";
        eventMapBuilderNewBuilder.appendParam("is_hardcode", C704590Rde.LIZIZ() ? ProfileManager.VERSION : "0");
        eventMapBuilderNewBuilder.appendParam("bite_rate", String.valueOf(C704590Rde.LJIIIIZZ()));
        eventMapBuilderNewBuilder.appendParam("video_quality", C704590Rde.LJIIIZ());
        eventMapBuilderNewBuilder.appendParam("resolution", getModel().getVideoResolution());
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(getModel()));
        eventMapBuilderNewBuilder.appendParam("improve_status", getModel().autoEnhanceOn ? "on" : "off");
        eventMapBuilderNewBuilder.appendParam("improve_method", getModel().autoEnhanceType == 1 ? "light" : "hdr");
        eventMapBuilderNewBuilder.appendParam("content_source", getModel().getEditReportModel().getContentSource());
        eventMapBuilderNewBuilder.appendParam("is_subtitled", getModel().hasSubtitle() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("location_gps_cnt", getModel().getCoordinateCount());
        eventMapBuilderNewBuilder.appendParam("friend_label", X3().getIntExtra("friend_label", 0));
        eventMapBuilderNewBuilder.appendParam("prop_list", getModel().getStickers() == null ? "" : getModel().getStickers());
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", getModel().getEditReportModel().getShootEnterFrom());
        eventMapBuilderNewBuilder.appendParam("is_draft", intExtra);
        eventMapBuilderNewBuilder.appendParam("is_draft", getModel().fromDraft() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("music_id", getModel().musicId);
        eventMapBuilderNewBuilder.appendParam("photo_music_duration", getModel().mMusicEnd - getModel().mMusicStart);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0TRM.LJIILL(getModel().getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : getModel().getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        if (VideoPublishEditModelExt.LJJJJZ(getModel())) {
            eventMapBuilderNewBuilder.appendParam("upload_type", getModel().getEditImportModel().getFromMultiCut() ? "multiple_content" : "single_content");
        }
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(getModel());
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        StickerInfo stickerInfo = getModel().getStickerInfo();
        if (stickerInfo != null) {
            if (stickerInfo.hasTabOrder()) {
                eventMapBuilderNewBuilder.appendParam("prop_tab_order", stickerInfo.getTabOrder());
            }
            if (stickerInfo.hasImprPosition()) {
                eventMapBuilderNewBuilder.appendParam("prop_impr_position", stickerInfo.getImprPosition());
            }
            if (!TextUtils.isEmpty(stickerInfo.getEffectIntensity())) {
                eventMapBuilderNewBuilder.appendParam("prop_value", stickerInfo.getEffectIntensity());
            }
        }
        String infoStickerFrom = getModel().getInfoStickerFrom();
        Intrinsics.checkNotNullExpressionValue(infoStickerFrom, "getInfoStickerFrom(...)");
        if (!(infoStickerFrom.length() == 0)) {
            eventMapBuilderNewBuilder.appendParam("infosticker_from", getModel().getInfoStickerFrom());
        }
        VideoPublishEditModelExtKt.LJLLLL(getModel(), eventMapBuilderNewBuilder);
        C0TRM.LJIILLIIL(getModel().awemeId, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("video_cnt", iIntValue);
        eventMapBuilderNewBuilder.appendParam("music_selected_from", getModel().getMusicOrigin());
        if (getModel().getEditMusicModel().getMMusicRecType() > -1) {
            eventMapBuilderNewBuilder.appendParam("music_rec_type", getModel().getEditMusicModel().getMMusicRecType());
        }
        eventMapBuilderNewBuilder.appendParam("music_rec_type_auto_load", getModel().getEditMusicModel().getMusicRecTypeAutoLoad());
        eventMapBuilderNewBuilder.appendParam("is_multi_content", iIntValue + iIntValue2 <= 1 ? 0 : 1);
        eventMapBuilderNewBuilder.appendParam("reply_comment_id", CommentUtils.LIZLLL(getModel()) ? getModel().commentVideoModel.getCommentId() : "");
        eventMapBuilderNewBuilder.appendParam("reply_user_id", CommentUtils.LIZLLL(getModel()) ? getModel().commentVideoModel.getUserId() : "");
        eventMapBuilderNewBuilder.appendParam("mv_id", MobUtilsKt.LJJJJZI(getModel()));
        if (!TextUtils.isEmpty(getModel().pic2VideoSource)) {
            StringBuilder sb2 = new StringBuilder();
            String pic2VideoSource = getModel().pic2VideoSource;
            Intrinsics.checkNotNullExpressionValue(pic2VideoSource, "pic2VideoSource");
            String[] strArr = (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(pic2VideoSource, 0).toArray(new String[0]);
            if (strArr.length > 0) {
                for (String str3 : strArr) {
                    if (str3.length() != 0) {
                        if (sb2.length() != 0) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb2.append(str3);
                    }
                }
            }
            if (!TextUtils.isEmpty(sb2)) {
                eventMapBuilderNewBuilder.appendParam("picture_source", sb2.toString());
            }
        }
        if (getModel().isGreenScreen()) {
            eventMapBuilderNewBuilder.appendParam("is_greenscreen", 1);
        }
        C0T4C.LJFF(getModel(), eventMapBuilderNewBuilder);
        if (getModel().infoStickerModel != null) {
            InfoStickerModel infoStickerModel = getModel().infoStickerModel;
            Intrinsics.checkNotNullExpressionValue(infoStickerModel, "infoStickerModel");
            boolean[] zArrLIZ = C0TL8.LIZ(infoStickerModel);
            eventMapBuilderNewBuilder.appendParam("is_diy_prop", zArrLIZ[0] ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("remove_background", zArrLIZ[1] ? 1 : 0);
        }
        eventMapBuilderNewBuilder.appendParam("text_added", getModel().hasTextSticker() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_text_reading", getModel().hasReadTextAudio() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ(getModel()));
        eventMapBuilderNewBuilder.appendParam("brightness", BrightnessKt.LJFF(this));
        if (!TextUtils.isEmpty(getModel().getEditReportModel().getSelectedMethod())) {
            eventMapBuilderNewBuilder.appendParam("new_selected_method", getModel().getEditReportModel().getSelectedMethod());
        }
        if (intExtra == 0) {
            eventMapBuilderNewBuilder.appendParam("at_prop_cnt", C0T5Y.LIZLLL(getModel().getMainBusinessContext(), 0));
            eventMapBuilderNewBuilder.appendParam("tag_prop_cnt", C0T5Y.LIZ(getModel().getMainBusinessContext(), 0));
        }
        if (getModel().aspectRatioContext != null) {
            eventMapBuilderNewBuilder.appendParam("canvas_type", C702660RaX.LIZIZ(getModel().aspectRatioContext.getAspectRatioRatioTag(), getModel()));
            eventMapBuilderNewBuilder.appendParam("original_canvas_type", C702660RaX.LIZ(getModel().aspectRatioContext.getAspectRatioRatioTag()));
        }
        if (getModel().isTextMode) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "text");
            eventMapBuilderNewBuilder.appendParam("content_type", "text");
        }
        if (getModel().isMetaDataUpload()) {
            eventMapBuilderNewBuilder.appendParam("edit_from", getModel().getUploadProductName());
        }
        if (getModel().getImageAlbumData().getImageAlbumItems().size() >= 2) {
            eventMapBuilderNewBuilder.appendParam("mix_type", UGCMonitor.TYPE_PHOTO);
        } else {
            eventMapBuilderNewBuilder.appendParam("mix_type", "none");
        }
        eventMapBuilderNewBuilder.appendParam("pic_cnt", getModel().getImageAlbumData().getImageAlbumItems().size());
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(getModel()));
        eventMapBuilderNewBuilder.appendParam("enter_from", getModel().fromDraft() ? "personal_homepage" : "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("enter_from", getModel().fromDraft() ? "personal_homepage" : "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("prop_list", getModel().getStickers());
        eventMapBuilderNewBuilder.appendParam("zoom_value", getModel().getEditContextModel().getCurrentZoomValue());
        List<String> _segmentsBeautyInfoList = BeautyInfoBuriedPoint.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(_segmentsBeautyInfoList, "_segmentsBeautyInfoList");
        eventMapBuilderNewBuilder.appendParam("beautify_info", _segmentsBeautyInfoList);
        eventMapBuilderNewBuilder.appendParam("beautify_used", BeautyInfoBuriedPoint.LIZJ);
        eventMapBuilderNewBuilder.appendParam("publish_cnt", AVExternalServiceImpl.LIZ().publishService().getPublishTaskSize());
        if (TextUtils.equals(getModel().getEditReportModel().getShootWay(), "mutli_photo_challenge")) {
            ChallengeCenter challengeCenter = getModel().getChallengeCenter();
            if (challengeCenter == null || (arrayList = challengeCenter.getNonRedundantChallenges()) == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.isEmpty()) {
                String str4 = ((AVChallenge) CollectionsKt___CollectionsKt.first((List) arrayList)).cid;
                eventMapBuilderNewBuilder.appendParam("tag_id", str4 != null ? str4 : "");
            }
        }
        C755990TeM.LIZIZ(getModel(), eventMapBuilderNewBuilder);
        if (!TextUtils.isEmpty(getModel().getEditReportModel().getActivityMobJson())) {
            C0TRM.LJIILJJIL(getModel().getEditReportModel().getActivityMobJson(), eventMapBuilderNewBuilder);
        }
        MobUtilsKt.LJJIJLIJ(getModel(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("material_source", getModel().getEditReportModel().getMaterialSource());
        MobUtilsKt.LJIIL(getModel(), eventMapBuilderNewBuilder);
        C0TRM.LJ(getModel(), eventMapBuilderNewBuilder);
        C0TRM.LIZ(getModel(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("publish_content_type", VideoPublishEditModelExtKt.LJJJJIZL(getModel()));
        String stringExtra3 = X3().getStringExtra("extra_perf_pre_page");
        if (stringExtra3 == null) {
            stringExtra3 = "unknown";
        }
        eventMapBuilderNewBuilder.appendParam("pre_page", stringExtra3);
        eventMapBuilderNewBuilder.appendParam("is_music_template", "0");
        MemoriesMobModel memoriesMobModel = getModel().getEditReportModel().getMemoriesMobModel();
        if (memoriesMobModel != null) {
            eventMapBuilderNewBuilder.appendParam(C0T5P.LIZ(memoriesMobModel));
        }
        String todayInPast = getModel().getEditReportModel().getTodayInPast();
        if (todayInPast != null) {
            eventMapBuilderNewBuilder.appendParam("today_in_past", todayInPast);
        }
        AIGCStickerModel aIGCStickerModel = getModel().aigcStickerModel;
        eventMapBuilderNewBuilder.appendParam("aigc_enter_method", aIGCStickerModel != null ? aIGCStickerModel.getFinalGenerator() : null);
        CreationModel creationModel3 = getModel().getEditReportModel().getCreationModel();
        if (creationModel3 == null || (passthoughEffectId = creationModel3.getPassthoughEffectId()) == null || StringsKt__StringsKt.isBlank(passthoughEffectId) || (creationModel2 = getModel().getEditReportModel().getCreationModel()) == null || (passthoughOriginalEffectId = creationModel2.getPassthoughOriginalEffectId()) == null || StringsKt__StringsKt.isBlank(passthoughOriginalEffectId)) {
            str = getModel().isDefaultProp;
            Intrinsics.checkNotNull(str);
        } else {
            CreationModel creationModel4 = getModel().getEditReportModel().getCreationModel();
            String passthoughEffectId2 = creationModel4 != null ? creationModel4.getPassthoughEffectId() : null;
            CreationModel creationModel5 = getModel().getEditReportModel().getCreationModel();
            str = Intrinsics.areEqual(passthoughEffectId2, creationModel5 != null ? creationModel5.getPassthoughOriginalEffectId() : null) ? ProfileManager.VERSION : "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_default_prop", str);
        String str5 = getModel().mShootPreviousPage;
        if (str5 != null) {
            eventMapBuilderNewBuilder.appendParam("shoot_previous_page", str5);
        }
        eventMapBuilderNewBuilder.appendParam("enter_status", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("login_status", CreativeLoginDSLKt.LJI());
        eventMapBuilderNewBuilder.appendParam("sticker_cnt", VideoPublishEditModelExtKt.LJJJJLL(getModel()));
        eventMapBuilderNewBuilder.appendParam("info_sticker_list", VideoPublishEditModelExtKt.LJJIL(getModel()));
        eventMapBuilderNewBuilder.appendParam("infosticker_from", VideoPublishEditModelExtKt.LJJIZ(getModel()));
        eventMapBuilderNewBuilder.appendParam("sticker_type", VideoPublishEditModelExtKt.LJJJLIIL(getModel()));
        eventMapBuilderNewBuilder.appendParam("custom_sticker_from", VideoPublishEditModelExtKt.LJJIIJ(getModel()));
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(getModel()));
        if (Intrinsics.areEqual(VideoPublishEditModelExtKt.LJIJJ(getModel()), "upload")) {
            eventMapBuilderNewBuilder.appendParam("album_mode", C0QO7.LIZ() ? "multiple" : "single");
        }
        eventMapBuilderNewBuilder.appendParam("is_similar_music", VideoPublishEditModelExtKt.LJI(getModel()) ? 1 : 0);
        EditReportModel editReportModel = getModel().getEditReportModel();
        if (editReportModel != null && (creationModel = editReportModel.getCreationModel()) != null && (creationMode = creationModel.getCreationMode()) != null) {
            obj = creationMode;
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", obj);
        eventMapBuilderNewBuilder.appendParam("mic_permission", String.valueOf(CreativePermissionManager.LIZLLL(49, this) ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("lv_previous", getModel().getLvPreviousByUpload());
        eventMapBuilderNewBuilder.appendParam("media_type", C0T54.LJ(C722060SDx.LIZ(getModel())) ? UGCMonitor.TYPE_VIDEO : "graphics");
        Task.callInBackground(new ACallableS113S0200000_18(eventMapBuilderNewBuilder, this, 7)).continueWith(new Continuation() { // from class: X.02dq
            @Override // bolts.Continuation
            public final Object then(Task task) {
                final EventMapBuilder eventMapBuilder = eventMapBuilderNewBuilder;
                CreativeMonitorExperiment.LJII("enter_video_post_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity$mobInformation$6$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder2) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder2;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam(eventMapBuilder.builder());
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        if (getModel().fromDraft() && C2317371Fga.LJJIII.LJLJLLL().LJJJLL()) {
            C2317371Fga.LJJIII.LJLJLLL().LJIJ(false);
            if (VideoPublishEditModelExtKt.LJLLJ(getModel())) {
                C1G59.LJIILJJIL(C0GHI.LIZIZ, "music-invalid", "checkDraftMusicValid: invalid!");
                C2317371Fga.LJJIII.LJLJLLL().LJJIIZ(this, VideoPublishEditModelExtKt.LJII(getModel()), new ALambdaS849S0100000_18(this, 140));
            }
        }
        C2268221DjV.LIZ().LJJIJIIJI();
        CreativeImageTemplateService.LIZ.LJIIJJI();
        AVPerformanceMonitor.a.LJFF("image_publish");
    }

    public final TextView Y3() {
        TextView textView = this.b;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCancel");
        return null;
    }

    @Override // android.app.Activity
    public final void finish() {
        this.i = false;
        super.finish();
        PublishPageAnimation publishPageAnimation = this.j;
        if (publishPageAnimation != null) {
            publishPageAnimation.LIZJ(this);
        }
    }

    @Override // X.C0TIX
    public final View getBackView() {
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBack");
            return null;
        }
        return textView;
    }

    public final VideoPublishEditModel getModel() {
        VideoPublishEditModel videoPublishEditModel = this.e;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // X.C0TIX
    public final void q1() {
        ImagesPublishFragment imagesPublishFragment = this.h;
        if (imagesPublishFragment != null) {
            imagesPublishFragment.f12564Y = true;
            ImagesPublishFragment.XV(imagesPublishFragment);
        }
    }

    public final Intent X3() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.f12560m.getExtras() != null) {
            return this.f12560m;
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNull(intent);
        return intent;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C2311141FRt.LJ(getModel(), "tool_image_publish", "on_pause");
        AVPerformanceMonitor.LJIL("tool_image_publish");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0TIX
    public final View LLLLIIIILLL() {
        if (getModel().fromDraft()) {
            VideoPublishEditModel model = getModel();
            int i = this.g;
            Intrinsics.checkNotNullParameter(model, "model");
            if (!model.isFromCrash() && i != 5 && i != 9 && i != 10) {
                return Y3();
            }
            return null;
        }
        return null;
    }

    public final void W3() {
        if (isFinishing()) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ImagesPublishFragment imagesPublishFragment = (ImagesPublishFragment) supportFragmentManager.findFragmentById(R.id.hkp);
        if (imagesPublishFragment != null) {
            imagesPublishFragment.PV("enter_video_edit_page");
            imagesPublishFragment.VV();
            imagesPublishFragment.startActivity(EditDraftIntentKtxKt.LIZ(this, getModel(), this.g, null, "ImagesPublishActivity.editDraft"));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.i = false;
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("image_publish");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.ImagesPublishActivity", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.ImagesPublishActivity", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        BaseShareContext.EnterIntoType enterIntoType;
        DraftMonitorLog.LIZIZ("VideoPublishActivity [onBackPressed]: finishAndCancelSynthetise");
        if (X3().getIntExtra("fromDraft", 0) == 0) {
            if (this.h != null) {
                ImagesPublishFragment.uV("onBackPressed, fromDraft == 0");
            }
            Z3();
            finish();
            if (getModel().isFromShareLink && this.l != null) {
                if (((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(this.l)) {
                    ShareContext shareContext = this.l;
                    if (shareContext != null) {
                        enterIntoType = shareContext.getEnterIntoType();
                    } else {
                        enterIntoType = null;
                    }
                    if (enterIntoType == BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH) {
                        ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(this, this.l);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.h != null) {
            ImagesPublishFragment.uV("onBackPressed , fromDraft != 0");
        }
        W3();
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ImagesPublishFragment imagesPublishFragment = this.h;
        Intrinsics.checkNotNull(imagesPublishFragment);
        if (imagesPublishFragment.BV().isPoiOrderRate()) {
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                textView = null;
            }
            textView.setText(R.string.__res_0x7f116a79);
        }
        C2311141FRt.LJ(getModel(), "tool_image_publish", "on_resume");
        C2311141FRt.LJII(getModel(), "tool_image_publish");
        VideoPublishEditModel model = getModel();
        if (model != null && model.getEditReportModel() != null) {
            EditReportModel editReportModel = getModel().getEditReportModel();
            Intrinsics.checkNotNull(editReportModel);
            if (editReportModel.getDraftId() > 0) {
                DraftMonitorLog.LJIILL(getModel().getEditContextModel().getCreationId(), "IP");
            }
        }
    }

    public final void Z3() {
        int allowDownloadSetting;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.hkp);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment");
        ImagesPublishFragment imagesPublishFragment = (ImagesPublishFragment) fragmentFindFragmentById;
        VideoPublishEditModel videoPublishEditModelBV = imagesPublishFragment.BV();
        imagesPublishFragment.VV();
        imagesPublishFragment.AV().LIZLLL(C0TES.LIZ(imagesPublishFragment.BV()));
        if (!imagesPublishFragment.j) {
            C749650TMa c749650TMa = C749650TMa.LIZ;
            imagesPublishFragment.getContext();
            c749650TMa.getClass();
            C749650TMa.LIZIZ("onBackPressed");
        }
        if (getModel().getEditPermissionModel().getDownloadType() == null) {
            allowDownloadSetting = getModel().getEditPermissionModel().getAllowDownloadSetting();
        } else if (Intrinsics.areEqual("0", getModel().getEditPermissionModel().getDownloadType())) {
            allowDownloadSetting = 0;
        } else {
            allowDownloadSetting = 3;
        }
        C0TJS c0tjs = new C0TJS();
        c0tjs.LIZ = videoPublishEditModelBV.getPublishModel();
        c0tjs.LIZIZ = videoPublishEditModelBV.isPrivate();
        c0tjs.LIZJ = videoPublishEditModelBV.getPOIModel();
        c0tjs.LJ = videoPublishEditModelBV.getChallenges();
        c0tjs.LIZLLL = videoPublishEditModelBV.defaultSelectStickerPoi;
        CoverInfo.Companion.getClass();
        c0tjs.LJI = C749710TMg.LIZ(videoPublishEditModelBV);
        videoPublishEditModelBV.getStickerChallenge();
        c0tjs.LJII = videoPublishEditModelBV.compileProbeResult;
        c0tjs.LJIILIIL = videoPublishEditModelBV.publishExternalModel;
        c0tjs.LJIILJJIL = videoPublishEditModelBV.nearbyModel;
        c0tjs.LJFF = videoPublishEditModelBV.getEditPermissionModel().getCommentSetting();
        c0tjs.LJIIIIZZ = videoPublishEditModelBV.getCommerceModel();
        c0tjs.LJIIIZ = allowDownloadSetting;
        EditPermissionModel editPermissionModel = videoPublishEditModelBV.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.OLD_IMAGE_PUBLISH_ACTIVITY;
        c0tjs.LJIIJ = C748930TJg.LIZIZ(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModelBV).LIZ), editPermissionModel);
        EditPermissionModel editPermissionModel2 = videoPublishEditModelBV.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        c0tjs.LJIIJJI = C748930TJg.LIZLLL(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModelBV).LIZ), editPermissionModel2);
        c0tjs.LJIIL = videoPublishEditModelBV.getEditPermissionModel().getAllowRecommend();
        c0tjs.LJIILL = videoPublishEditModelBV.getImageAlbumData();
        c0tjs.LJIILLIIL = videoPublishEditModelBV.getMainBusinessContext();
        c0tjs.LJIIZILJ = videoPublishEditModelBV.getEditPermissionModel().getShouldHideInMyWorks();
        c0tjs.LJIJ = videoPublishEditModelBV.getEditPermissionModel().getDuetType();
        c0tjs.LJIJI = videoPublishEditModelBV.getEditPermissionModel().getCommentPermissionStatus();
        c0tjs.LJIJJ = videoPublishEditModelBV.getEditPermissionModel().getShareToDailyType();
        c0tjs.LJIJJLI = videoPublishEditModelBV.getAnchorNoteModel();
        c0tjs.LJIL = videoPublishEditModelBV.getHasCoverChanged();
        c0tjs.LJJ = videoPublishEditModelBV.importInfoList;
        EditShareModel shareModel = videoPublishEditModelBV.getShareModel();
        c0tjs.LJJI = shareModel;
        OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo = videoPublishEditModelBV.microAppExtraInfo;
        c0tjs.LJJIFFI = openPlatformMicroAppExtraInfo;
        C0TJT c0tjt = new C0TJT(c0tjs.LIZ, c0tjs.LIZIZ, c0tjs.LIZJ, c0tjs.LJ, c0tjs.LIZLLL, c0tjs.LJI, c0tjs.LJII, null, null, c0tjs.LJJ, shareModel, openPlatformMicroAppExtraInfo);
        c0tjt.LJIIIIZZ = c0tjs.LJIIIIZZ;
        c0tjt.LJIILLIIL = c0tjs.LJIIL;
        c0tjt.LJIIIZ = c0tjs.LJIIIZ;
        c0tjt.LJFF = c0tjs.LJFF;
        c0tjt.LJIILJJIL = c0tjs.LJIIJ;
        c0tjt.LJIILL = c0tjs.LJIIJJI;
        c0tjt.LJIIZILJ = c0tjs.LJIILIIL;
        c0tjt.LJIJ = c0tjs.LJIILJJIL;
        c0tjt.LJIJI = c0tjs.LJIILL;
        c0tjt.LJIJJ = c0tjs.LJIILLIIL;
        c0tjt.LJIJJLI = c0tjs.LJIIZILJ;
        c0tjt.LJIL = false;
        c0tjt.LJJI = null;
        c0tjt.LJIILIIL = c0tjs.LJIJJ;
        c0tjt.LJIIJ = c0tjs.LJIJ;
        c0tjt.LJIIJJI = c0tjs.LJIJI;
        c0tjt.LJIIL = 0;
        c0tjt.LJJIFFI = c0tjs.LJIJJLI;
        c0tjt.LJJ = c0tjs.LJIL;
        c0tjt.LJJII = c0tjs.LJJ;
        c0tjt.LJJIII = c0tjs.LJJI;
        c0tjt.LJJIIJ = c0tjs.LJJIFFI;
        C0TKI.LIZIZ(getModel(), AnchorStage.START_EDIT, "lose", new C0TKL(getModel().getStickers(), getModel().contributionHotSpot, null, null));
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(getModel().getEditContextModel().getCreationId(), getModel().getEditReportModel().getEnterFrom(), getModel().getEditReportModel().getShootWay(), getModel().getCommerceModel(), getModel().microAppModel, getModel().getPOIModel(), getModel().getEditReportModel().getNonCommerceAnchor(), "back_edit");
        EventBus.getDefault().post(c0tjt);
        C2268221DjV.LIZ().LJIIZILJ().LJIJJLI(BrightnessKt.LJFF(this), videoPublishEditModelBV, null, "image_publish", null);
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Boolean boolValueOf;
        VideoPublishEditModel videoPublishEditModelLIZ;
        View view;
        MutableLiveData<Pair<PermissionWrapper, C1FTD>> mutableLiveData;
        ?? EmptyList;
        List<ImageEditBean> imageAlbumItems;
        Object obj;
        if (EnableLargeTransaction.LIZ()) {
            Intent intent2 = new Intent();
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, null, true);
            if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
                intent = intent2;
            }
        }
        super.onNewIntent(intent);
        if (AppContextManager.INSTANCE.isPreinstall()) {
            if (intent != null) {
                if (intent.hasExtra("target_intent")) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        obj = extras.get("target_intent");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof Intent) {
                        intent = (Intent) obj;
                        if (intent == null) {
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(intent.getBooleanExtra("extra_photo_page_to_publish_page", false));
            }
            boolValueOf = null;
        } else if (intent == null) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("extra_photo_page_to_publish_page", false));
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool) || (videoPublishEditModelLIZ = C428320Gk7.LIZ()) == null) {
            return;
        }
        getModel().setImageAlbumData(new ImageAlbumData(videoPublishEditModelLIZ.getImageAlbumData().getImageAlbumItems(), videoPublishEditModelLIZ.getImageAlbumData().getExtraUploadText(), videoPublishEditModelLIZ.getImageAlbumData().getExtraUploadFrames(), videoPublishEditModelLIZ.getImageAlbumData().getBizModel()));
        getModel().setVideoCoverPath(videoPublishEditModelLIZ.getVideoCoverPath());
        getModel().setEditPermissionModel(videoPublishEditModelLIZ.getEditPermissionModel(), AwemePermissionModifierTag.OLD_IMAGE_PUBLISH_ACTIVITY_ON_NEW_INTENT_FOR_PASS);
        getModel().setPublishModel(videoPublishEditModelLIZ.getPublishModel());
        getModel().setCoverPublishModel(videoPublishEditModelLIZ.getCoverPublishModel());
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            String creationId = getModel().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            VEImageCacheManager vEImageCacheManagerLJIIIIZZ = C0SDU.LJIIIIZZ(creationId);
            if (vEImageCacheManagerLJIIIIZZ != null) {
                ImageAlbumData imageAlbumData = getModel().getImageAlbumData();
                if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                    for (ImageEditBean imageEditBean : imageAlbumItems) {
                        String originFilePath = imageEditBean.getOriginalImageInfo().getOriginFilePath();
                        if (originFilePath == null) {
                            originFilePath = imageEditBean.getOriginalImageInfo().getOriginPath();
                        }
                        EmptyList.add(originFilePath);
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                vEImageCacheManagerLJIIIIZZ.LIZIZ(C0SDU.LJIIL(EmptyList));
            }
        }
        C2268221DjV.LIZ().LJJLI().LJIJ(videoPublishEditModelLIZ.getMainBusinessContext(), getModel());
        ImagesPublishFragment imagesPublishFragment = this.h;
        if (imagesPublishFragment != null && (view = imagesPublishFragment.k) != null) {
            imagesPublishFragment.MV(view, true, getModel());
            C2317371Fga.LJIIL.getClass();
            new C748360THb().LIZ(Boolean.valueOf(PrivacyPermissionService.LIZIZ.LJJIII(Integer.valueOf(getModel().isPrivate()))));
            C0TD8.LIZJ(getModel());
            ImagesPublishFragment imagesPublishFragment2 = this.h;
            if (imagesPublishFragment2 != null && (mutableLiveData = imagesPublishFragment2.h) != null) {
                mutableLiveData.setValue(new Pair<>(getModel().getEditPermissionModel().toPermissionWrapper(C0TDB.LJIILIIL(getModel())), new C1FTD(AwemePermissionModifierTag.OLD_IMAGE_PUBLISH_ACTIVITY_INIT_PERMISSION_ITEM, C0TDB.LJIILIIL(getModel()).LIZ, null)));
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            X3();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImagesPublishActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ImagesPublishActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        ImagesPublishFragment imagesPublishFragment = this.h;
        if (imagesPublishFragment != null) {
            Intrinsics.checkNotNull(imagesPublishFragment);
            if (imagesPublishFragment.isAdded()) {
                ImagesPublishFragment imagesPublishFragment2 = this.h;
                Intrinsics.checkNotNull(imagesPublishFragment2);
                imagesPublishFragment2.onActivityResult(i, i2, intent);
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
