package com.ss.android.ugc.aweme.applet.publish;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0GHI;
import X.C0TEP;
import X.C0TIA;
import X.C0TIH;
import X.C0TII;
import X.C0TIJ;
import X.C0TL4;
import X.C0XNL;
import X.C1G59;
import X.C20786516Fo;
import X.C20832416Xf;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C426320Ggt;
import X.C427300GiT;
import X.C701690RXo;
import X.C701730RXs;
import X.C702490RaG;
import X.C749650TMa;
import X.C754840TcV;
import X.InterfaceC1760420vnp;
import X.InterfaceC746200T8t;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS55S0100000_18;
import Y.AConsumerS99S0100000_12;
import Y.ATListenerS624S0100000_18;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ixigua.create.publish.video.coverpick.VideoCoverPickActivity;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.publish.Publish;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.poi.POIModel;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class XiguaPublishFragment extends Fragment implements SceneInterface {
    public static int G;
    public static int I;
    public boolean B;
    public Bundle C;
    public DmtTextView c;
    public TextView d;
    public VideoPublishEditModel e;
    public SimpleDraweeView f;
    public SimpleDraweeView g;
    public Button h;
    public Button j;
    public DmtTextView k;
    public OriginalPublishSetting l;

    /* renamed from: m, reason: collision with root package name */
    public AppletEditInfo f8609m;
    public C754840TcV n;
    public ExclusivePublishSettingItem o;
    public AppletPublishEditText p;
    public DmtTextView q;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public String f8610t;
    public boolean v;
    public boolean x;
    public boolean y;
    public long z;
    public static String E = "";
    public static String F = "";
    public static String H = "";
    public final CompositeDisposable r = new CompositeDisposable();
    public final long u = SystemClock.uptimeMillis();
    public String w = "";
    public String A = "none";
    public final ATListenerS624S0100000_18 D = new ATListenerS624S0100000_18(this, 0);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/applet/publish/XiguaPublishFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "XiguaPublishFragment";
    }

    public final ExclusivePublishSettingItem AV() {
        ExclusivePublishSettingItem exclusivePublishSettingItem = this.o;
        if (exclusivePublishSettingItem != null) {
            return exclusivePublishSettingItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("exclusivePublishSettingItem");
        return null;
    }

    public final SimpleDraweeView BV() {
        SimpleDraweeView simpleDraweeView = this.g;
        if (simpleDraweeView != null) {
            return simpleDraweeView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mInitVideoThumbCover");
        return null;
    }

    public final VideoPublishEditModel CV() {
        VideoPublishEditModel videoPublishEditModel = this.e;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mModel");
        return null;
    }

    public final SimpleDraweeView EV() {
        SimpleDraweeView simpleDraweeView = this.f;
        if (simpleDraweeView != null) {
            return simpleDraweeView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mVideoThumbCover");
        return null;
    }

    public final OriginalPublishSetting FV() {
        OriginalPublishSetting originalPublishSetting = this.l;
        if (originalPublishSetting != null) {
            return originalPublishSetting;
        }
        Intrinsics.throwUninitializedPropertyAccessException("originalPublishSetting");
        return null;
    }

    public final Button GV() {
        Button button = this.j;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("publishButton");
        return null;
    }

    public final DmtTextView HV() {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("warnTitle");
        return null;
    }

    public final AppletEditInfo vV() {
        AppletEditInfo appletEditInfo = this.f8609m;
        if (appletEditInfo != null) {
            return appletEditInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appletEditInfo");
        return null;
    }

    public final C754840TcV wV() {
        C754840TcV c754840TcV = this.n;
        if (c754840TcV != null) {
            return c754840TcV;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appletPublishController");
        return null;
    }

    public final AppletPublishEditText xV() {
        AppletPublishEditText appletPublishEditText = this.p;
        if (appletPublishEditText != null) {
            return appletPublishEditText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appletPublishEditText");
        return null;
    }

    public final TextView zV() {
        TextView textView = this.d;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editCover");
        return null;
    }

    public final void uV() {
        Intent intent = new Intent();
        intent.putExtra("publish result", "PublishActivity success");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final class XiguaShortVideoPublishEntrance extends BasePublishEntrance {
        public final /* synthetic */ XiguaPublishFragment LIZ;

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
        public final void realPublish() {
            C701690RXo.LJ().LJIIJ = false;
            this.LIZ.CV().getPublishModel().setText(this.LIZ.xV().getMEditText().getText().toString());
            BasePublishEntrance.saveDraftBeforePublish$default(this, new Runnable() { // from class: X.0T9v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.toMainActivity();
                }
            }, null, null, 6, null);
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
        public final void toMainActivity() {
            Boolean boolValueOf;
            String name;
            boolean z;
            String selectPoiId;
            if (this.LIZ.getActivity() != null) {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    boolValueOf = Boolean.valueOf(activity.isFinishing());
                } else {
                    boolValueOf = null;
                }
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue()) {
                    this.LIZ.getClass();
                    ((C20786516Fo) C2317371Fga.LIZJ).LJIIIZ(this.LIZ.getActivity(), this.LIZ.CV().mStickerID);
                    RuntimeBehaviorManager.LIZIZ();
                    PublishMob.LJJIJ(getContext(), new C0TEP(this.LIZ.CV(), null).LIZ(), "XiguaPublishFragment", false, AFLambdaS375S0000000_18.get$arr$(7));
                    C749650TMa c749650TMa = C749650TMa.LIZ;
                    FragmentActivity activity2 = this.LIZ.getActivity();
                    Intrinsics.checkNotNull(activity2);
                    XiguaPublishFragment xiguaPublishFragment = this.LIZ;
                    C702490RaG.LIZJ(C701730RXs.LIZJ(xiguaPublishFragment.CV()), new C0TL4(xiguaPublishFragment.CV()), Scene.PUBLISH, Scene.SEND_REQUEST);
                    xiguaPublishFragment.CV().userClickPublishTime = xiguaPublishFragment.u;
                    InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(xiguaPublishFragment.CV());
                    interfaceC746200T8tLIZ.LIZJ(false, 0, false, false, false);
                    Bundle bundleBuild = interfaceC746200T8tLIZ.build();
                    Intrinsics.checkNotNull(bundleBuild);
                    c749650TMa.getClass();
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    C1G59.LJIILIIL(c0ghi, "PublishServiceImpl startPublish publish");
                    bundleBuild.getBoolean("enter_record_from_other_platform", false);
                    boolean z2 = bundleBuild.getBoolean("silent_publish", false);
                    Class<? extends FragmentActivity> clsLJ = ((C20786516Fo) C2317371Fga.LIZJ).LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PublishServiceImpl startPublish containerActivityClass:");
                    if (clsLJ == null) {
                        name = "null";
                    } else {
                        name = clsLJ.getName();
                    }
                    sb.append(name);
                    C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                    Intent intent = new Intent(activity2, clsLJ);
                    intent.addFlags(603979776);
                    if (bundleBuild.getSerializable("extra_video_publish_args") != null && (bundleBuild.getSerializable("extra_video_publish_args") instanceof VideoPublishEditModel)) {
                        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) bundleBuild.getSerializable("extra_video_publish_args");
                        intent.putExtra("publish_is_new_story", videoPublishEditModel.getPublishModel().isFromShortCutPublish());
                        boolean zLIZLLL = C0TII.LIZLLL(videoPublishEditModel);
                        if (!C0TII.LIZ(videoPublishEditModel) && !zLIZLLL && !C0TIJ.LIZ(videoPublishEditModel)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        intent.putExtra("nearby_publish_jump_to_nearby_tab", z);
                        if (zLIZLLL) {
                            intent.putExtra("nearby_publish_poi_address_info", C0TIH.LIZLLL(videoPublishEditModel));
                            POIModel pOIModel = videoPublishEditModel.getPOIModel();
                            if (pOIModel == null || (selectPoiId = pOIModel.getSelectPoiId()) == null) {
                                selectPoiId = "";
                            }
                            intent.putExtra("nearby_publish_landing_poi_id", selectPoiId);
                            IPoiService iPoiService = C2317371Fga.LJIIJ;
                            POIModel pOIModel2 = videoPublishEditModel.getPOIModel();
                            if (pOIModel2 != null) {
                                C20832416Xf.LIZIZ(pOIModel2);
                            }
                            iPoiService.LJI();
                            intent.putExtra("nearby_publish_landing_poi_type", 0);
                        }
                    }
                    boolean zLJII = ((C20786516Fo) C2317371Fga.LIZJ).LJII();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PublishServiceImpl startPublish isPublishContainerActivityClassAlive:");
                    sb2.append(zLJII);
                    C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
                    if (!zLJII) {
                        C1G59.LJIILIIL(c0ghi, "PublishServiceImpl startPublish EXTRA_ENABLE_OPTIMIZE_MAIN_NOT_IN_STACK:");
                        intent.putExtra("enable_optimize_main_not_in_stack", true);
                    }
                    Publish.isNeedProcessPublish = !z2;
                    String strStartXiguaPublish = PublishScheduler.startXiguaPublish(bundleBuild);
                    if (strStartXiguaPublish == null) {
                        C1G59.LJI(c0ghi, "Already In publish, can not start new");
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(strStartXiguaPublish);
                    intent.putStringArrayListExtra("multi_publish_id", arrayList);
                    if (SettingsManager.getInstance().getBooleanValue("enable_multi_publish_bundle_remove_error_model", true)) {
                        bundleBuild.remove("extra_video_publish_args");
                    }
                    intent.putExtra("publish_bundle", bundleBuild);
                    intent.putExtra("route_cid", "PublishServiceImpl_startXiguaPublish");
                    intent.setExtrasClassLoader(clsLJ.getClassLoader());
                    if (!z2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
                    }
                    C749650TMa.LJIIIZ(bundleBuild, null, true);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XiguaShortVideoPublishEntrance(XiguaPublishFragment xiguaPublishFragment, FragmentActivity context, VideoPublishEditModel model) {
            super(context, model);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(model, "model");
            this.LIZ = xiguaPublishFragment;
        }
    }

    public final boolean KV() {
        if (!Intrinsics.areEqual(this.w, xV().getMEditText().getText().toString()) || this.y || this.x != AV().getMSwitch().isChecked()) {
            return true;
        }
        return false;
    }

    public final void JV() {
        PublishNoLandingStack publishNoLandingStack;
        if (CV().fromDraft()) {
            uV();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.overridePendingTransition(0, R.anim.bottom_out);
                return;
            }
            return;
        }
        if (CV().getEditReportModel().getPublishNoLanding() && (publishNoLandingStack = CV().getEditReportModel().getPublishNoLandingStack()) != null && publishNoLandingStack.processActivityStack(true, new ALambdaS886S0100000_2(this, 174))) {
            C1G59.LJIILIIL(C0TIA.LIZIZ, "XiguaPublish afterPublish processActivityStack");
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    public final void OV() {
        boolean z = false;
        EditVideoSegment editVideoSegment = CV().getPreviewInfo().getVideoList().get(0);
        Intent intent = new Intent(getActivity(), (Class<?>) VideoCoverPickActivity.class);
        VideoAttachment videoAttachment = new VideoAttachment();
        videoAttachment.e = "0";
        videoAttachment.h = FileAdapterUtils.LJII(editVideoSegment.getVideoPath());
        videoAttachment.f8207m = editVideoSegment.getVideoFileInfo().getHeight();
        videoAttachment.l = editVideoSegment.getVideoFileInfo().getWidth();
        videoAttachment.k = editVideoSegment.getVideoFileInfo().getDuration();
        intent.putExtra("video_attachment", videoAttachment);
        if (videoAttachment.l > videoAttachment.f8207m) {
            z = true;
        }
        intent.putExtra("video_is_landscape", z);
        startActivityForResult(intent, 1000);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void MV(VideoPublishEditModel videoPublishEditModel) {
        BV().setVisibility(0);
        EV().setVisibility(8);
        try {
            final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12((Function1) new ALambdaS485S0200000_12(this, videoPublishEditModel, 38), (Function1<? super Long, Unit>) 133);
            EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
            Intrinsics.checkNotNullExpressionValue(previewInfo, "getPreviewInfo(...)");
            VEUtils.getVideoFrames(EditPageModelExtension.LJIIJJI(previewInfo, false, (long) (videoPublishEditModel.getVideoCoverStartTimeInternal() * 1000)).getFirst().getVideoPath(), new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gl3
                @Override // X.InterfaceC1760420vnp
                public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                    aLambdaS896S0100000_12.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    return false;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app23.pu.xig", "inthuimori", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GHI.LIZIZ, th);
        }
    }

    public final void PV(final DraftSaveFrom draftSaveFrom) {
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        CreativeMonitorExperiment.LJII("micro_app_save_my_draft", new ALambdaS491S0200000_18(this, draftSaveFrom, 4));
        CV().appletXiguaPublishSaveInfo.setOriginalOpen(FV().getMSwitch().isChecked());
        CV().appletXiguaPublishSaveInfo.setExclusiveOpen(AV().getMSwitch().isChecked());
        CV().appletXiguaPublishSaveInfo.setTitle(xV().getMEditText().getText().toString());
        if (this.f8610t != null) {
            AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo = CV().appletXiguaPublishSaveInfo;
            String str = this.f8610t;
            Intrinsics.checkNotNull(str);
            appletXiguaPublishSaveInfo.setCoverPath(str);
        }
        CV().getPublishModel().setText(xV().getMEditText().getText().toString());
        AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(CV(), "createDraft");
        if (!C416000GCt.LIZ()) {
            C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(draftSaveFrom, awemeDraftLIZIZ, CV(), DraftVisibility.VISIBLE);
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.LJIJJLI(true, c426320Ggt, new IDraftSaveCallback() { // from class: X.0GCj
                public final /* synthetic */ boolean LIZIZ = true;

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveSuccess() {
                    CreativeStyleToastFactory.LIZLLL(C2317371Fga.LIZ, this.LIZ.getString(R.string.__res_0x7f117741), CreativeStyleToastFactory.ToastScene.PUBLISH);
                    this.LIZ.JV();
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveFailed(String str2) {
                    boolean z;
                    XiguaPublishFragment xiguaPublishFragment = this.LIZ;
                    boolean z2 = this.LIZIZ;
                    if (draftSaveFrom == DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_PUBLISH) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xiguaPublishFragment.IV(str2, z2, z);
                }
            });
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new XiguaPublishFragment$saveDraft$1(awemeDraftLIZIZ, draftSaveFrom, this, true, null), 2, null);
    }

    public final void NV(View view, View.OnTouchListener onTouchListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof EditText)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, onTouchListener);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                NV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, onTouchListener);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String title;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String title2;
        VideoExclusive videoExclusive;
        VideoExclusive videoExclusive2;
        String thumbUri;
        UploadVideo uploadVideo;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.C = getArguments();
        NV(view, this.D);
        if (this.C == null) {
            return;
        }
        C701690RXo.LJ().LJI(null, false);
        Bundle bundle2 = this.C;
        Intrinsics.checkNotNull(bundle2);
        this.B = bundle2.getBoolean("extra_applet_publish", false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._48g_res_0x7f0aca1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.k = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5b0_res_0x7f0acb4a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.s = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5bu_res_0x7f0acb44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<set-?>");
        this.f = simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(dmtTextView2, "<set-?>");
        this.c = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hfn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wss);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        Button button = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.h = button;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        Button button2 = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(button2, "<set-?>");
        this.j = button2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sqz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        OriginalPublishSetting originalPublishSetting = (OriginalPublishSetting) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(originalPublishSetting, "<set-?>");
        this.l = originalPublishSetting;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h1c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ExclusivePublishSettingItem exclusivePublishSettingItem = (ExclusivePublishSettingItem) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Intrinsics.checkNotNullParameter(exclusivePublishSettingItem, "<set-?>");
        this.o = exclusivePublishSettingItem;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.heu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        AppletPublishEditText appletPublishEditText = (AppletPublishEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        Intrinsics.checkNotNullParameter(appletPublishEditText, "<set-?>");
        this.p = appletPublishEditText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4v_res_0x7f0a0526);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        Intrinsics.checkNotNullParameter(dmtTextView3, "<set-?>");
        this.q = dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5bh_res_0x7f0acb37);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Intrinsics.checkNotNullParameter(simpleDraweeView2, "<set-?>");
        this.g = simpleDraweeView2;
        this.z = System.currentTimeMillis();
        if (this.B) {
            Bundle bundle3 = this.C;
            Intrinsics.checkNotNull(bundle3);
            Serializable serializable = bundle3.getSerializable("extra_applet_modify_model");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.applet.publish.AppletEditInfo");
            AppletEditInfo appletEditInfo = (AppletEditInfo) serializable;
            Intrinsics.checkNotNullParameter(appletEditInfo, "<set-?>");
            this.f8609m = appletEditInfo;
            this.n = new C754840TcV(vV());
            CreativeMonitorExperiment.LJII("micro_app_enter_video_edit_page", new ALambdaS902S0100000_18(this, 10));
            DmtTextView dmtTextViewHV = HV();
            Context context = getContext();
            if (context != null) {
                string6 = context.getString(R.string.__res_0x7f11b923);
            } else {
                string6 = null;
            }
            dmtTextViewHV.setText(string6);
            OriginalPublishSetting originalPublishSettingFV = FV();
            originalPublishSettingFV.setAlpha(0.3f);
            originalPublishSettingFV.h = false;
            GV().setAlpha(0.3f);
            GV().setText(R.string.__res_0x7f11b93b);
            EditText mEditText = xV().getMEditText();
            ExtraParam extra_param = vV().getExtra_param();
            if (extra_param != null) {
                title = extra_param.getTitle();
            } else {
                title = null;
            }
            mEditText.setText(title);
            zV().setText(R.string.__res_0x7f11b910);
            String str = (String) XiguaCoverPrefixSetting.LIZ.getValue();
            if (!TextUtils.isEmpty(str)) {
                SimpleDraweeView simpleDraweeViewEV = EV();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                ExtraParam extra_param2 = wV().LIZ.getExtra_param();
                if (extra_param2 != null && (uploadVideo = extra_param2.getUploadVideo()) != null) {
                    thumbUri = uploadVideo.getThumbUri();
                } else {
                    thumbUri = null;
                }
                sb.append(thumbUri);
                AVFrescoHelper.bindImage(simpleDraweeViewEV, Uri.parse(StringBuilderCache.release(sb)), (int) UIUtils.dip2Px(getContext(), 184.0f), (int) UIUtils.dip2Px(getContext(), 104.0f));
            }
            ExtraParam extra_param3 = vV().getExtra_param();
            if (extra_param3 != null) {
                boolValueOf = Boolean.valueOf(extra_param3.isLandScape());
            } else {
                boolValueOf = null;
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(UIUtils.dip2Px(getContext(), 8.0f));
                EV().getHierarchy().setRoundingParams(roundingParams);
            } else {
                EV().setBackgroundResource(R.drawable.__res_0x7f085724);
            }
            DmtTextView dmtTextView4 = this.q;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("xiguaPublishSelect");
                dmtTextView4 = null;
            }
            dmtTextView4.setVisibility(8);
            ExtraParam extra_param4 = wV().LIZ.getExtra_param();
            if (extra_param4 != null) {
                boolValueOf2 = Boolean.valueOf(extra_param4.isLandScape());
            } else {
                boolValueOf2 = null;
            }
            Intrinsics.checkNotNull(boolValueOf2);
            if (!boolValueOf2.booleanValue()) {
                FV().setVisibility(8);
                AV().setVisibility(8);
            }
            ExtraParam extra_param5 = wV().LIZ.getExtra_param();
            if (extra_param5 != null && extra_param5.getClaimOrigin() == 1) {
                FV().getMSwitch().setChecked(true);
            } else {
                FV().getMSwitch().setChecked(false);
            }
            FV().getMSwitch().setEnableTouch(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(FV().getTouchEvent(), new ACListenerS55S0100000_18(this, 0));
            AuthorPermission authorPermission = wV().LIZ.getAuthorPermission();
            if (authorPermission != null && !authorPermission.isVideoExclusive()) {
                AV().setVisibility(8);
            }
            ExtraParam extra_param6 = wV().LIZ.getExtra_param();
            if (extra_param6 != null && (videoExclusive = extra_param6.getVideoExclusive()) != null && videoExclusive.getType() == 2) {
                AV().getMSwitch().setChecked(true);
                ExtraParam extra_param7 = wV().LIZ.getExtra_param();
                if (extra_param7 != null && (videoExclusive2 = extra_param7.getVideoExclusive()) != null && videoExclusive2.getCanCancelVideoExclusive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(AV().getTouchEvent(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$modifyView$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, XiguaPublishFragment$modifyView$2.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(XiguaPublishFragment$modifyView$2 xiguaPublishFragment$modifyView$2, View view2) {
                            String simpleName;
                            if (xiguaPublishFragment$modifyView$2.a.AV().getMSwitch().isChecked()) {
                                XiguaPublishFragment xiguaPublishFragment = xiguaPublishFragment$modifyView$2.a;
                                if (!xiguaPublishFragment.v) {
                                    FragmentActivity activity = xiguaPublishFragment$modifyView$2.a.getActivity();
                                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                                    Context context2 = xiguaPublishFragment$modifyView$2.a.getContext();
                                    Intrinsics.checkNotNull(context2);
                                    String string7 = context2.getString(R.string.__res_0x7f11b921);
                                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                    Context context3 = xiguaPublishFragment$modifyView$2.a.getContext();
                                    Intrinsics.checkNotNull(context3);
                                    String string8 = context3.getString(R.string.__res_0x7f11b912);
                                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                    Context context4 = xiguaPublishFragment$modifyView$2.a.getContext();
                                    Intrinsics.checkNotNull(context4);
                                    String string9 = context4.getString(R.string.__res_0x7f11b920);
                                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AppletPublishChooseDialog((AppCompatActivity) activity, string7, string8, string9, new ALambdaS886S0100000_2(xiguaPublishFragment$modifyView$2.a, 175)));
                                    xiguaPublishFragment$modifyView$2.a.v = true;
                                } else {
                                    xiguaPublishFragment.AV().getMSwitch().setChecked(false);
                                }
                            } else {
                                xiguaPublishFragment$modifyView$2.a.AV().getMSwitch().setChecked(true);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(xiguaPublishFragment$modifyView$2.toString());
                                    sb2.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$modifyView$2", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$modifyView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                } else {
                    AV().getMSwitch().setEnableTouch(false);
                    ExclusivePublishSettingItem exclusivePublishSettingItemAV = AV();
                    exclusivePublishSettingItemAV.setAlpha(0.3f);
                    exclusivePublishSettingItemAV.h = false;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(AV().getTouchEvent(), new ACListenerS55S0100000_18(this, 1));
                }
            } else {
                AV().getMSwitch().setChecked(false);
                ExclusivePublishSettingItem exclusivePublishSettingItemAV2 = AV();
                exclusivePublishSettingItemAV2.setAlpha(0.3f);
                exclusivePublishSettingItemAV2.h = false;
                AV().getMSwitch().setEnableTouch(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(AV().getTouchEvent(), new ACListenerS55S0100000_18(this, 2));
            }
            DmtTextView dmtTextView5 = this.c;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewButton");
                dmtTextView5 = null;
            }
            dmtTextView5.setVisibility(8);
            Button button3 = this.h;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDraftButton");
                button3 = null;
            }
            button3.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GV(), new ACListenerS55S0100000_18(this, 3));
            ExtraParam extra_param8 = vV().getExtra_param();
            if (extra_param8 == null || (title2 = extra_param8.getTitle()) == null) {
                title2 = "";
            }
            this.w = title2;
            this.y = false;
            this.x = AV().getMSwitch().isChecked();
            this.r.add(Observable.interval(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS902S0100000_18(this, 6), 12)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(zV(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$initModifyListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, XiguaPublishFragment$initModifyListener$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(XiguaPublishFragment$initModifyListener$1 xiguaPublishFragment$initModifyListener$1, View view2) {
                    Boolean boolValueOf3;
                    xiguaPublishFragment$initModifyListener$1.getClass();
                    CreativeMonitorExperiment.LJII("click_edit_my_video_cover", AFLambdaS375S0000000_18.get$arr$(8));
                    XiguaPublishFragment xiguaPublishFragment = xiguaPublishFragment$initModifyListener$1.a;
                    xiguaPublishFragment.getClass();
                    Intent intent = new Intent(xiguaPublishFragment.getActivity(), (Class<?>) VideoCoverPickActivity.class);
                    VideoAttachment videoAttachment = new VideoAttachment();
                    videoAttachment.e = "";
                    intent.putExtra("video_attachment", videoAttachment);
                    ExtraParam extra_param9 = xiguaPublishFragment.wV().LIZ.getExtra_param();
                    String simpleName = null;
                    if (extra_param9 != null) {
                        boolValueOf3 = Boolean.valueOf(extra_param9.isLandScape());
                    } else {
                        boolValueOf3 = null;
                    }
                    intent.putExtra("video_is_landscape", boolValueOf3);
                    xiguaPublishFragment.startActivityForResult(intent, 1000);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(xiguaPublishFragment$initModifyListener$1.toString());
                            sb2.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$initModifyListener$1", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$initModifyListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        Bundle bundle4 = this.C;
        Intrinsics.checkNotNull(bundle4);
        Serializable serializable2 = bundle4.getSerializable("args");
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) serializable2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
        this.e = videoPublishEditModel;
        E = CV().appletXiguaPublishSaveInfo.getXiguaUid();
        F = CV().appletXiguaPublishSaveInfo.getDouyinUid();
        G = CV().appletXiguaPublishSaveInfo.isExclusive();
        if (CV().fromDraft()) {
            H = "draft";
        } else {
            H = "mp_homepage";
        }
        I = CV().appletXiguaPublishSaveInfo.getIncentiveUser();
        CreativeMonitorExperiment.LJII("micro_app_enter_video_edit_page", new ALambdaS902S0100000_18(this, 9));
        VideoPublishEditModel videoPublishEditModelCV = CV();
        if (CV().getTranscodingModel().getOutputWidth() < CV().getTranscodingModel().getOutputHeight()) {
            z = true;
        } else {
            z = false;
        }
        videoPublishEditModelCV.isVertical = z;
        if (!CV().isVertical) {
            RoundingParams roundingParams2 = new RoundingParams();
            roundingParams2.setCornersRadius(UIUtils.dip2Px(getContext(), 8.0f));
            BV().getHierarchy().setRoundingParams(roundingParams2);
            EV().getHierarchy().setRoundingParams(roundingParams2);
        }
        zV().setVisibility(4);
        if (CV().appletXiguaPublishSaveInfo.getIncentiveUser() == 2) {
            if (CV().getPreviewInfo().getPreviewVideoLength() <= 60000) {
                if (CV().isVertical) {
                    DmtTextView dmtTextViewHV2 = HV();
                    Context context2 = getContext();
                    if (context2 != null) {
                        string5 = context2.getString(R.string.__res_0x7f11b95f);
                    } else {
                        string5 = null;
                    }
                    dmtTextViewHV2.setText(string5);
                } else {
                    DmtTextView dmtTextViewHV3 = HV();
                    Context context3 = getContext();
                    if (context3 != null) {
                        string4 = context3.getString(R.string.__res_0x7f11b965);
                    } else {
                        string4 = null;
                    }
                    dmtTextViewHV3.setText(string4);
                }
            } else if (CV().isVertical) {
                DmtTextView dmtTextViewHV4 = HV();
                Context context4 = getContext();
                if (context4 != null) {
                    string3 = context4.getString(R.string.__res_0x7f11b95f);
                } else {
                    string3 = null;
                }
                dmtTextViewHV4.setText(string3);
            } else {
                LinearLayout linearLayout2 = this.s;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(8);
            }
        } else if (CV().getPreviewInfo().getPreviewVideoLength() <= 60000) {
            if (CV().isVertical) {
                DmtTextView dmtTextViewHV5 = HV();
                Context context5 = getContext();
                if (context5 != null) {
                    string2 = context5.getString(R.string.__res_0x7f11b960);
                } else {
                    string2 = null;
                }
                dmtTextViewHV5.setText(string2);
            } else {
                DmtTextView dmtTextViewHV6 = HV();
                Context context6 = getContext();
                if (context6 != null) {
                    string = context6.getString(R.string.__res_0x7f11b964);
                } else {
                    string = null;
                }
                dmtTextViewHV6.setText(string);
            }
        } else if (CV().isVertical) {
            HV().setText(R.string.__res_0x7f11b960);
        } else {
            LinearLayout linearLayout3 = this.s;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
        }
        if (CV().appletXiguaPublishSaveInfo.isOriginal() && !CV().isVertical) {
            FV().setVisibility(0);
            if (CV().appletXiguaPublishSaveInfo.getIncentiveUser() == 2 && CV().appletXiguaPublishSaveInfo.isExclusive() == 1) {
                AV().setVisibility(0);
            } else {
                AV().setVisibility(8);
            }
        } else {
            FV().setVisibility(8);
            AV().setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(FV().getTouchEvent(), new ACListenerS40S0100000_2(this, 1455));
        FV().getMSwitch().setChecked(false);
        AV().getMSwitch().setChecked(false);
        AV().getMSwitch().setEnableTouch(false);
        if (CV().getPreviewInfo().getPreviewVideoLength() < 60000) {
            ExclusivePublishSettingItem exclusivePublishSettingItemAV3 = AV();
            exclusivePublishSettingItemAV3.setAlpha(0.3f);
            exclusivePublishSettingItemAV3.h = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(AV().getTouchEvent(), new ACListenerS55S0100000_18(this, 4));
        if (CV().fromDraft()) {
            xV().getMEditText().setText(CV().appletXiguaPublishSaveInfo.getTitle());
            AV().getMSwitch().setChecked(CV().appletXiguaPublishSaveInfo.getExclusiveOpen());
            FV().getMSwitch().setChecked(CV().appletXiguaPublishSaveInfo.getOriginalOpen());
            if (!TextUtils.isEmpty(CV().appletXiguaPublishSaveInfo.getCoverPath())) {
                EV().setVisibility(0);
                BV().setVisibility(8);
                if (CV().isVertical) {
                    EV().setBackgroundResource(R.drawable.__res_0x7f085724);
                }
                this.f8610t = CV().getVideoCoverPath();
                Fresco.getImagePipeline().evictFromCache(FileAdapterUtils.LJII(this.f8610t));
                AVFrescoHelper.bindImage(EV(), FileAdapterUtils.LJII(this.f8610t), (int) UIUtils.dip2Px(getContext(), 184.0f), (int) UIUtils.dip2Px(getContext(), 104.0f));
                DmtTextView dmtTextView6 = this.q;
                if (dmtTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("xiguaPublishSelect");
                    dmtTextView6 = null;
                }
                dmtTextView6.setVisibility(8);
                zV().setVisibility(0);
            } else {
                MV(CV());
            }
        } else {
            MV(CV());
        }
        if (CV() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(zV(), new ACListenerS40S0100000_2(this, 1454));
        DmtTextView dmtTextView7 = this.q;
        if (dmtTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xiguaPublishSelect");
            dmtTextView7 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView7, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$initPublishListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, XiguaPublishFragment$initPublishListener$2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(XiguaPublishFragment$initPublishListener$2 xiguaPublishFragment$initPublishListener$2, View view2) {
                String simpleName;
                xiguaPublishFragment$initPublishListener$2.getClass();
                CreativeMonitorExperiment.LJII("click_edit_my_video_cover", new ALambdaS902S0100000_18(xiguaPublishFragment$initPublishListener$2.a, 7));
                xiguaPublishFragment$initPublishListener$2.a.OV();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(xiguaPublishFragment$initPublishListener$2.toString());
                        sb2.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$initPublishListener$2", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$initPublishListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Button button4 = this.h;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDraftButton");
            button4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Tgu
            {
                super(1000L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.PV(DraftSaveFrom.XIGUA_CLICK_SAVE);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GV(), new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$initPublishListener$4
            {
                super(1000L);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0142  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x01a3  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x01fe  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x048c  */
            @Override // X.AbstractViewOnClickListenerC693200R0x
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r33) throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 1252
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$initPublishListener$4.LIZ(android.view.View):void");
            }
        });
        DmtTextView dmtTextView8 = this.c;
        if (dmtTextView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewButton");
            dmtTextView8 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView8, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$initPublishListener$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, XiguaPublishFragment$initPublishListener$5.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(XiguaPublishFragment$initPublishListener$5 xiguaPublishFragment$initPublishListener$5, View view2) {
                String simpleName;
                xiguaPublishFragment$initPublishListener$5.getClass();
                CreativeMonitorExperiment.LJII("micro_app_enter_preview_page", new ALambdaS902S0100000_18(xiguaPublishFragment$initPublishListener$5.a, 8));
                FragmentActivity activity = xiguaPublishFragment$initPublishListener$5.a.getActivity();
                Intrinsics.checkNotNull(activity);
                VideoPublishEditModel model = xiguaPublishFragment$initPublishListener$5.a.CV();
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(model, "model");
                Intent intent = new Intent();
                intent.setClass(activity, AppletPublishPreviewActivity.class);
                intent.putExtra("args", (Serializable) model);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(xiguaPublishFragment$initPublishListener$5.toString());
                        sb2.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$initPublishListener$5", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$initPublishListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12cf, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void IV(String str, boolean z, boolean z2) {
        if (z) {
            DraftCopyException.Companion.getClass();
            if (C427300GiT.LIZIZ(str)) {
                CreativeStyleToastFactory.LIZLLL(C2317371Fga.LIZ, getString(R.string.__res_0x7f112673), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                CreativeStyleToastFactory.LIZLLL(C2317371Fga.LIZ, getString(R.string.__res_0x7f112674), CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
        }
        if (z2) {
            JV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        Integer numValueOf;
        String stringExtra;
        String str;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (1000 == i && i2 == -1) {
            DmtTextView dmtTextView = null;
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra("cover_pick_path_abs");
                if (intent != null) {
                    numValueOf = Integer.valueOf(intent.getIntExtra("is_cover_cut", 0));
                    stringExtra = intent.getStringExtra("cover_type");
                } else {
                    numValueOf = null;
                    stringExtra = null;
                }
                if (stringExtra2 != null) {
                    if (stringExtra == null) {
                        str = "none";
                    } else {
                        str = stringExtra;
                    }
                    this.A = str;
                    if (numValueOf != null) {
                        numValueOf.intValue();
                    }
                    BV().setVisibility(8);
                    EV().setVisibility(0);
                    this.f8610t = stringExtra2;
                    if (!this.B) {
                        CV().appletXiguaPublishSaveInfo.setCoverPath(stringExtra2);
                        CV().setVideoCoverPath(stringExtra2);
                        zV().setVisibility(0);
                        if (CV().isVertical) {
                            EV().setBackgroundResource(R.drawable.__res_0x7f085724);
                        }
                    } else {
                        this.y = true;
                    }
                    DmtTextView dmtTextView2 = this.q;
                    if (dmtTextView2 != null) {
                        dmtTextView = dmtTextView2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("xiguaPublishSelect");
                    }
                    dmtTextView.setVisibility(8);
                    AVFrescoHelper.bindImage(EV(), FileAdapterUtils.LJII(this.f8610t), (int) UIUtils.dip2Px(getContext(), 184.0f), (int) UIUtils.dip2Px(getContext(), 104.0f));
                    CreativeMonitorExperiment.LJII("confirm_my_video_cover", new ALambdaS143S1100000_18(numValueOf, stringExtra, 1));
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
